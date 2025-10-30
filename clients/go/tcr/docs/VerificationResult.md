# VerificationResult

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**AccreditorDIDs** | **[]string** |  | 
**FoundRootIssuerDID** | **string** |  | 
**TrustFramework** | **string** |  | 
**TrustFrameworkId** | **string** |  | 
**FindingCorrespondingDNSTrustFrameworkInitiated** | **bool** |  | [default to false]
**VerifyRootIssuerDIDinDNS** | **bool** |  | [default to false]

## Methods

### NewVerificationResult

`func NewVerificationResult(accreditorDIDs []string, foundRootIssuerDID string, trustFramework string, trustFrameworkId string, findingCorrespondingDNSTrustFrameworkInitiated bool, verifyRootIssuerDIDinDNS bool, ) *VerificationResult`

NewVerificationResult instantiates a new VerificationResult object
This constructor will assign default values to properties that have it defined,
and makes sure properties required by API are set, but the set of arguments
will change when the set of required properties is changed

### NewVerificationResultWithDefaults

`func NewVerificationResultWithDefaults() *VerificationResult`

NewVerificationResultWithDefaults instantiates a new VerificationResult object
This constructor will only assign default values to properties that have it defined,
but it doesn't guarantee that properties required by API are set

### GetAccreditorDIDs

`func (o *VerificationResult) GetAccreditorDIDs() []string`

GetAccreditorDIDs returns the AccreditorDIDs field if non-nil, zero value otherwise.

### GetAccreditorDIDsOk

`func (o *VerificationResult) GetAccreditorDIDsOk() (*[]string, bool)`

GetAccreditorDIDsOk returns a tuple with the AccreditorDIDs field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetAccreditorDIDs

`func (o *VerificationResult) SetAccreditorDIDs(v []string)`

SetAccreditorDIDs sets AccreditorDIDs field to given value.


### GetFoundRootIssuerDID

`func (o *VerificationResult) GetFoundRootIssuerDID() string`

GetFoundRootIssuerDID returns the FoundRootIssuerDID field if non-nil, zero value otherwise.

### GetFoundRootIssuerDIDOk

`func (o *VerificationResult) GetFoundRootIssuerDIDOk() (*string, bool)`

GetFoundRootIssuerDIDOk returns a tuple with the FoundRootIssuerDID field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetFoundRootIssuerDID

`func (o *VerificationResult) SetFoundRootIssuerDID(v string)`

SetFoundRootIssuerDID sets FoundRootIssuerDID field to given value.


### GetTrustFramework

`func (o *VerificationResult) GetTrustFramework() string`

GetTrustFramework returns the TrustFramework field if non-nil, zero value otherwise.

### GetTrustFrameworkOk

`func (o *VerificationResult) GetTrustFrameworkOk() (*string, bool)`

GetTrustFrameworkOk returns a tuple with the TrustFramework field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetTrustFramework

`func (o *VerificationResult) SetTrustFramework(v string)`

SetTrustFramework sets TrustFramework field to given value.


### GetTrustFrameworkId

`func (o *VerificationResult) GetTrustFrameworkId() string`

GetTrustFrameworkId returns the TrustFrameworkId field if non-nil, zero value otherwise.

### GetTrustFrameworkIdOk

`func (o *VerificationResult) GetTrustFrameworkIdOk() (*string, bool)`

GetTrustFrameworkIdOk returns a tuple with the TrustFrameworkId field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetTrustFrameworkId

`func (o *VerificationResult) SetTrustFrameworkId(v string)`

SetTrustFrameworkId sets TrustFrameworkId field to given value.


### GetFindingCorrespondingDNSTrustFrameworkInitiated

`func (o *VerificationResult) GetFindingCorrespondingDNSTrustFrameworkInitiated() bool`

GetFindingCorrespondingDNSTrustFrameworkInitiated returns the FindingCorrespondingDNSTrustFrameworkInitiated field if non-nil, zero value otherwise.

### GetFindingCorrespondingDNSTrustFrameworkInitiatedOk

`func (o *VerificationResult) GetFindingCorrespondingDNSTrustFrameworkInitiatedOk() (*bool, bool)`

GetFindingCorrespondingDNSTrustFrameworkInitiatedOk returns a tuple with the FindingCorrespondingDNSTrustFrameworkInitiated field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetFindingCorrespondingDNSTrustFrameworkInitiated

`func (o *VerificationResult) SetFindingCorrespondingDNSTrustFrameworkInitiated(v bool)`

SetFindingCorrespondingDNSTrustFrameworkInitiated sets FindingCorrespondingDNSTrustFrameworkInitiated field to given value.


### GetVerifyRootIssuerDIDinDNS

`func (o *VerificationResult) GetVerifyRootIssuerDIDinDNS() bool`

GetVerifyRootIssuerDIDinDNS returns the VerifyRootIssuerDIDinDNS field if non-nil, zero value otherwise.

### GetVerifyRootIssuerDIDinDNSOk

`func (o *VerificationResult) GetVerifyRootIssuerDIDinDNSOk() (*bool, bool)`

GetVerifyRootIssuerDIDinDNSOk returns a tuple with the VerifyRootIssuerDIDinDNS field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetVerifyRootIssuerDIDinDNS

`func (o *VerificationResult) SetVerifyRootIssuerDIDinDNS(v bool)`

SetVerifyRootIssuerDIDinDNS sets VerifyRootIssuerDIDinDNS field to given value.



[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


