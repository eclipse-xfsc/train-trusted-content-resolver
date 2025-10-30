# CheqdRequest

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Issuer** | **string** |  | 
**Type** | **[]string** |  | 
**Termsofuse** | **string** |  | 
**ParentAccreditation** | **string** |  | 
**CredentialSchema** | Pointer to **string** |  | [optional] 
**DNSTrustFrameworkPointers** | **[]string** | list of DNSTrustFramework Pointers | 

## Methods

### NewCheqdRequest

`func NewCheqdRequest(issuer string, type_ []string, termsofuse string, parentAccreditation string, dNSTrustFrameworkPointers []string, ) *CheqdRequest`

NewCheqdRequest instantiates a new CheqdRequest object
This constructor will assign default values to properties that have it defined,
and makes sure properties required by API are set, but the set of arguments
will change when the set of required properties is changed

### NewCheqdRequestWithDefaults

`func NewCheqdRequestWithDefaults() *CheqdRequest`

NewCheqdRequestWithDefaults instantiates a new CheqdRequest object
This constructor will only assign default values to properties that have it defined,
but it doesn't guarantee that properties required by API are set

### GetIssuer

`func (o *CheqdRequest) GetIssuer() string`

GetIssuer returns the Issuer field if non-nil, zero value otherwise.

### GetIssuerOk

`func (o *CheqdRequest) GetIssuerOk() (*string, bool)`

GetIssuerOk returns a tuple with the Issuer field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetIssuer

`func (o *CheqdRequest) SetIssuer(v string)`

SetIssuer sets Issuer field to given value.


### GetType

`func (o *CheqdRequest) GetType() []string`

GetType returns the Type field if non-nil, zero value otherwise.

### GetTypeOk

`func (o *CheqdRequest) GetTypeOk() (*[]string, bool)`

GetTypeOk returns a tuple with the Type field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetType

`func (o *CheqdRequest) SetType(v []string)`

SetType sets Type field to given value.


### GetTermsofuse

`func (o *CheqdRequest) GetTermsofuse() string`

GetTermsofuse returns the Termsofuse field if non-nil, zero value otherwise.

### GetTermsofuseOk

`func (o *CheqdRequest) GetTermsofuseOk() (*string, bool)`

GetTermsofuseOk returns a tuple with the Termsofuse field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetTermsofuse

`func (o *CheqdRequest) SetTermsofuse(v string)`

SetTermsofuse sets Termsofuse field to given value.


### GetParentAccreditation

`func (o *CheqdRequest) GetParentAccreditation() string`

GetParentAccreditation returns the ParentAccreditation field if non-nil, zero value otherwise.

### GetParentAccreditationOk

`func (o *CheqdRequest) GetParentAccreditationOk() (*string, bool)`

GetParentAccreditationOk returns a tuple with the ParentAccreditation field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetParentAccreditation

`func (o *CheqdRequest) SetParentAccreditation(v string)`

SetParentAccreditation sets ParentAccreditation field to given value.


### GetCredentialSchema

`func (o *CheqdRequest) GetCredentialSchema() string`

GetCredentialSchema returns the CredentialSchema field if non-nil, zero value otherwise.

### GetCredentialSchemaOk

`func (o *CheqdRequest) GetCredentialSchemaOk() (*string, bool)`

GetCredentialSchemaOk returns a tuple with the CredentialSchema field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetCredentialSchema

`func (o *CheqdRequest) SetCredentialSchema(v string)`

SetCredentialSchema sets CredentialSchema field to given value.

### HasCredentialSchema

`func (o *CheqdRequest) HasCredentialSchema() bool`

HasCredentialSchema returns a boolean if a field has been set.

### GetDNSTrustFrameworkPointers

`func (o *CheqdRequest) GetDNSTrustFrameworkPointers() []string`

GetDNSTrustFrameworkPointers returns the DNSTrustFrameworkPointers field if non-nil, zero value otherwise.

### GetDNSTrustFrameworkPointersOk

`func (o *CheqdRequest) GetDNSTrustFrameworkPointersOk() (*[]string, bool)`

GetDNSTrustFrameworkPointersOk returns a tuple with the DNSTrustFrameworkPointers field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetDNSTrustFrameworkPointers

`func (o *CheqdRequest) SetDNSTrustFrameworkPointers(v []string)`

SetDNSTrustFrameworkPointers sets DNSTrustFrameworkPointers field to given value.



[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


