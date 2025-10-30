# CheqdResponse

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**VerificationStatus** | **bool** |  | [default to false]
**VerificationResult** | [**VerificationResult**](VerificationResult.md) |  | 

## Methods

### NewCheqdResponse

`func NewCheqdResponse(verificationStatus bool, verificationResult VerificationResult, ) *CheqdResponse`

NewCheqdResponse instantiates a new CheqdResponse object
This constructor will assign default values to properties that have it defined,
and makes sure properties required by API are set, but the set of arguments
will change when the set of required properties is changed

### NewCheqdResponseWithDefaults

`func NewCheqdResponseWithDefaults() *CheqdResponse`

NewCheqdResponseWithDefaults instantiates a new CheqdResponse object
This constructor will only assign default values to properties that have it defined,
but it doesn't guarantee that properties required by API are set

### GetVerificationStatus

`func (o *CheqdResponse) GetVerificationStatus() bool`

GetVerificationStatus returns the VerificationStatus field if non-nil, zero value otherwise.

### GetVerificationStatusOk

`func (o *CheqdResponse) GetVerificationStatusOk() (*bool, bool)`

GetVerificationStatusOk returns a tuple with the VerificationStatus field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetVerificationStatus

`func (o *CheqdResponse) SetVerificationStatus(v bool)`

SetVerificationStatus sets VerificationStatus field to given value.


### GetVerificationResult

`func (o *CheqdResponse) GetVerificationResult() VerificationResult`

GetVerificationResult returns the VerificationResult field if non-nil, zero value otherwise.

### GetVerificationResultOk

`func (o *CheqdResponse) GetVerificationResultOk() (*VerificationResult, bool)`

GetVerificationResultOk returns a tuple with the VerificationResult field if it's non-nil, zero value otherwise
and a boolean to check if the value has been set.

### SetVerificationResult

`func (o *CheqdResponse) SetVerificationResult(v VerificationResult)`

SetVerificationResult sets VerificationResult field to given value.



[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


