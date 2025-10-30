package eu.xfsc.train.tcr.server.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import eu.xfsc.train.tcr.api.generated.model.CheqdRequest;
import eu.xfsc.train.tcr.api.generated.model.Error;
import eu.xfsc.train.tcr.api.generated.model.ResolvedPointer;
import eu.xfsc.train.tcr.api.generated.model.VerificationResult;
import eu.xfsc.train.tcr.server.exception.VerificationException;
import eu.xfsc.train.tcr.server.model.DNSVerificationResult;
import eu.xfsc.train.tcr.server.model.VerifiableCredentialModel;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class CheqdResolver {
	
	@Autowired 
	private DNSResolver reDNS;
	
	@Value("${tcr.cheqd-resolver.base-uri}")
	private String cheqdResolverURI;
	
	public VerificationResult cheqdDIDResolver(CheqdRequest request){
		//log.debug("cheqdDIDResolver.enter; got VC: {}",verifiableCredential);
		
		VerificationResult verificationResult = new VerificationResult();
		
		//JsonObject termsOfUseJsonObject = vcAsjsonObjct.getAsJsonObject("termsOfUse");
		String termsOfUseType = request.getTermsofuse();
		
		
		if (termsOfUseType.equals("AttestationPolicy")) {
			String parentAccreditationString = request.getParentAccreditation();
			try {
				JsonObject nextItrationVCObject = ResolverUtils.readUrl(cheqdResolverURI + parentAccreditationString);
				VerifiableCredentialModel currentItretion = jsonObject_to_VCmodel(nextItrationVCObject);
				//VerifiableCredentialModel previousItretion = jsonObject_to_VCmodel(vcAsjsonObjct);
				
				VerifiableCredentialModel previousItretion =new VerifiableCredentialModel();
				previousItretion.setIssuerId(request.getIssuer());
				previousItretion.setType(new Gson().toJsonTree(request.getType()).getAsJsonArray());
				previousItretion.setSchemaID(request.getCredentialSchema());
				/*if (requestJsonObject.has("credentialSchema")) {
					previousItretion.setSchemaID(requestJsonObject.get("credentialSchema").getAsString());;
				}*/
				
				if (!currentItretion.getCreSubID().equals(previousItretion.getIssuerId())) {
					log.error("cheqdDIDResolver; Verification failed because of Issuer ID and Given VC Id is mismatch");
					throw new VerificationException("Verifiable Credential resoluation failed, due to ID chain broken");
				}
				if (!currentItretion.getType().contains("VerifiableAccreditationToAttest")) {
					log.error("cheqdDIDResolver; Verification failed because of parentAccreditation does contains 'VerifiableAccreditationToAttest'");
					throw new VerificationException("Verifiable Credential resoluation failed, because of parentAccreditation does contains 'VerifiableAccreditationToAttest'");
				}
				if (!currentItretion.getCreSubTypes().containsAll(previousItretion.getType())) {
					ArrayList<String> notContained = new ArrayList<>();
					for(String value: previousItretion.getType()) {
						if (!currentItretion.getCreSubTypes().contains(value)) {
							notContained.add(value);
						}
					}
					log.error("cheqdDIDResolver; Verification failed because of  {} type VC does not allow for parentAccreditation",notContained);
					throw new VerificationException("Verifiable Credential resoluation failed, because of parentAccreditation does notr allow to issue this Credential");
				}
				if (previousItretion.getSchemaID() != null) {
					if (!currentItretion.getCreSubschemaID().contains(previousItretion.getSchemaID())) {
						log.error("cheqdDIDResolver; Verification failed because of SchemaID varefication failed");
						throw new VerificationException("Verifiable Credential resoluation failed, because of SchemaID varefication failed");
					}
				}
				verificationResult.setAccreditorDIDs(new ArrayList<>(List.of(previousItretion.getIssuerId())));
				
				verificationResult = RecursivePolicyCheck( currentItretion.getParentAccreditation(), nextItrationVCObject, verificationResult );
				
				return verificationResult;
				
			} catch (IOException | VerificationException e) {
				log.error("cheqdDIDResolver.error;", e);
				return new VerificationResult();	
			}
		} else {
			return new VerificationResult();
		}
		
	}
	
	private VerificationResult RecursivePolicyCheck(String url, JsonObject previousObject, VerificationResult verificationResult) throws IOException,VerificationException  {
		
			JsonObject nextItrationVCObject = ResolverUtils.readUrl(cheqdResolverURI + url);
			
			VerifiableCredentialModel currentItretion = jsonObject_to_VCmodel(nextItrationVCObject);
			VerifiableCredentialModel previousItretion = jsonObject_to_VCmodel(previousObject);
			
			if (!currentItretion.getCreSubID().equals(previousItretion.getIssuerId())) {
				log.error("RecursivePolicyCheck; Verification failed because of Issuer ID and Given VC Id is mismatch");
				throw new VerificationException("Verifiable Credential resoluation failed, due to ID chain broken");
			}
			if (!currentItretion.getCreSubTypes().containsAll(previousItretion.getType())) {
				ArrayList<String> notContained = new ArrayList<>();
				for(String value: previousItretion.getType()) {
					if (!currentItretion.getCreSubTypes().contains(value)) {
						notContained.add(value);
					}
				}
				log.error("RecursivePolicyCheck; Verification failed because of  {} type VC does not allow for parentAccreditation",notContained);
				throw new VerificationException("Verifiable Credential resoluation failed, because of parentAccreditation does notr allow to issue this Credential");
			}
			if (previousItretion.getSchemaID() != null) {
				if (!currentItretion.getCreSubschemaID().contains(previousItretion.getSchemaID())) {
					log.error("cheqdDIDResolver; Verification failed because of SchemaID varefication failed");
					throw new VerificationException("Verifiable Credential resoluation failed, because of SchemaID varefication failed");
				}
			}
			verificationResult.getAccreditorDIDs().add(previousItretion.getIssuerId());
			if (currentItretion.getType().contains("VerifiableAccreditationToAccredit")) {
				/*if (!currentItretion.getType().contains("VerifiableAccreditationToAccredit")) {
					log.error("RecursivePolicyCheck; Verification failed because of parentAccreditation does contains 'VerifiableAccreditationToAccredit'");
					throw new VerificationException("Verifiable Credential resoluation failed, because of parentAccreditation does contains 'VerifiableAccreditationToAccredit'");
				}*/
				return RecursivePolicyCheck(currentItretion.getParentAccreditation(), nextItrationVCObject,verificationResult);
				
			} else if (currentItretion.getType().contains("VerifiableAuthorizationForTrustChain")) {
				/*if (!currentItretion.getType().contains("VerifiableAuthorizationForTrustChain")) {
					log.error("RecursivePolicyCheck; Verification failed because of parentAccreditation does contains 'VerifiableAuthorizationForTrustChain'");
					throw new VerificationException("Verifiable Credential resoluation failed, because of parentAccreditation does contains 'VerifiableAuthorizationForTrustChain'");
				}*/
				log.debug("RecursivePolicyCheck; got root did:{}",currentItretion.getIssuerId());
				verificationResult.setFoundRootIssuerDID(currentItretion.getIssuerId());
				if(!verificationResult.getAccreditorDIDs().contains(currentItretion.getIssuerId())) {
					verificationResult.getAccreditorDIDs().add(currentItretion.getIssuerId());
				}
				verificationResult.setTrustFramework(currentItretion.getTrustFramework());
				verificationResult.setTrustFrameworkId(currentItretion.getTrustFrameworkId());
				//return currentItretion.getIssuerId();
				return verificationResult;
				
			} else {
				log.error("RecursivePolicyCheck; Verification failed. Unexpected TermOfUseType encountered during verification.");
				//throw new VerificationException("Verifiable Credential resoluation failed, because of parentAccreditation does contains 'VerifiableAccreditationToAccredit'");
				return new VerificationResult();
			}
		
	}
	
	private VerifiableCredentialModel jsonObject_to_VCmodel(JsonObject object) {
		
		VerifiableCredentialModel vcModel = new VerifiableCredentialModel();
		
		vcModel.setIssuerId(object.getAsJsonObject("issuer").get("id").getAsString());
		
		vcModel.setType(object.getAsJsonArray("type"));
		
		JsonObject credentialSubject = object.getAsJsonObject("credentialSubject");
		JsonObject  termsOfUse= object.getAsJsonObject("termsOfUse");
		vcModel.setCreSubID(credentialSubject.get("id").getAsString());
		JsonArray accreditedForArray = credentialSubject.getAsJsonArray("accreditedFor");
		Set<String> schemaIDSet = new HashSet<>();
		Set<String> typeSet = new HashSet<>();
		
		for (JsonElement accreditedForElement : accreditedForArray) {
			JsonObject accreditedFor =  accreditedForElement.getAsJsonObject();
			if (accreditedFor.has("schemaId")) {
				schemaIDSet.add(accreditedFor.get("schemaId").getAsString());
				//vcModel.setCreSubschemaID(accreditedFor.get("schemaId").getAsString());
			}
			if (accreditedFor.has("types")) {
				JsonArray typeArray = accreditedFor.getAsJsonArray("types");
				typeArray.forEach(element -> typeSet.add(element.getAsString()));
				//vcModel.setCreSubTypes(accreditedFor.getAsJsonArray("types"));
			}
		}
		
		vcModel.setCreSubschemaID(schemaIDSet);
		vcModel.setCreSubTypes(typeSet);
		
		
		
		vcModel.setTermOfUseType(termsOfUse.get("type").getAsString());
		
		if (object.has("credentialSchema")) {
			//vcModel.setSchemaID(object.getAsJsonObject("credentialSchema").get("schemaId").getAsString());
			vcModel.setSchemaID(object.get("credentialSchema").getAsString());
		}else {
			vcModel.setSchemaID(null);
		}
		
		if (termsOfUse.has("parentAccreditation")) {
			vcModel.setParentAccreditation(termsOfUse.get("parentAccreditation").getAsString());
		} else {
			vcModel.setParentAccreditation(null);
		}
		if (termsOfUse.has("rootAuthorisation")) {
			vcModel.setRootAuthorisation(termsOfUse.get("rootAuthorisation").getAsString());
		} else {
			vcModel.setRootAuthorisation(null);
		}
		if (termsOfUse.has("trustFramework")) {
			vcModel.setTrustFramework(termsOfUse.get("trustFramework").getAsString());
		} else {
			vcModel.setTrustFramework(null);
		}
		if (termsOfUse.has("trustFrameworkId")) {
			vcModel.setTrustFrameworkId(termsOfUse.get("trustFrameworkId").getAsString());
		} else {
			vcModel.setTrustFrameworkId(null);
		}
		
		return vcModel;
		
	}
	

}

