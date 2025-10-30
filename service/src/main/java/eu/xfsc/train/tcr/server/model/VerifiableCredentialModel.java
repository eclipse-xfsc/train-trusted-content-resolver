package eu.xfsc.train.tcr.server.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import com.google.gson.JsonArray;

import lombok.Getter;


@Getter
public class VerifiableCredentialModel {
	
	private String issuerId;
	private ArrayList<String> type;
	private Set<String> creSubschemaID;
	private String schemaID;
	private Set<String> creSubTypes;
	private String creSubID;
	private String termOfUseType;
	private String parentAccreditation;
	private String rootAuthorisation;
	private String trustFramework;
	private String trustFrameworkId;
	
	
	public void setIssuerId(String issuerId) {
		this.issuerId = issuerId;
	}
	public void setType(JsonArray jsonArray) {
		this.type = new ArrayList<>();
        jsonArray.forEach(element -> this.type.add(element.getAsString()));
	}
	public void setCreSubschemaID(Set<String> creSubschemaID) {
		this.creSubschemaID = creSubschemaID;
	}
	public void setSchemaID(String schemaID) {
		this.schemaID = schemaID;
	}
	public void setCreSubTypes(Set<String> creSubTypes) {
		this.creSubTypes = creSubTypes;
	}
	public void setCreSubID(String creSubID) {
		this.creSubID = creSubID;
	}
	public void setTermOfUseType(String termOfUseType) {
		this.termOfUseType = termOfUseType;
	}
	public void setParentAccreditation(String parentAccreditation) {
		this.parentAccreditation = parentAccreditation;
	}
	public void setRootAuthorisation(String rootAuthorisation) {
		this.rootAuthorisation = rootAuthorisation;
	}
	public void setTrustFramework(String trustFramework) {
		this.trustFramework = trustFramework;
	}
	public void setTrustFrameworkId(String trustFrameworkId) {
		this.trustFrameworkId = trustFrameworkId;
	}	

}


