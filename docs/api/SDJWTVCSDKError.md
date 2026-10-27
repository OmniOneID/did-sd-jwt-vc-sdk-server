---
puppeteer:
    pdf:
        format: A4
        displayHeaderFooter: true
        landscape: false
        scale: 0.8
        margin:
            top: 1.2cm
            right: 1cm
            bottom: 1cm
            left: 1cm
    image:
        quality: 100
        fullPage: false
---

SD-JWT VC SDK Error
==

- Subject: SDJWTVCSDKError
- Author: Suhyun Forten Lee
- Date: 2026-02-13
- Version: v3.0.0

| Version | Date       | Changes         |
| ------- |------------| --------------- |
| v3.0.0  | 2026-02-13 | Initial version |

<div style="page-break-after: always;"></div>

# Table of Contents
- [Model](#model)
  - [Error Response](#error-response)
- [Error Code](#error-code)
  - [1. SD-JWT VC SDK](#1-sd-jwt-vc-sdk)
    - [1.1. General (00xxx)](#11-general-00xxx)
    - [1.2. Crypto (01xxx)](#12-crypto-01xxx)
    - [1.3. JWT (02xxx)](#13-jwt-02xxx)
    - [1.4. SD-JWT (03xxx)](#14-sd-jwt-03xxx)
    - [1.5. Disclosure (04xxx)](#15-disclosure-04xxx)
    - [1.6. Disclosure Frame (05xxx)](#16-disclosure-frame-05xxx)
    - [1.7. Key Binding (06xxx)](#17-key-binding-06xxx)
    - [1.8. JSON Processing (07xxx)](#18-json-processing-07xxx)
    - [1.9. Encoding (08xxx)](#19-encoding-08xxx)
    - [1.10. Hash (09xxx)](#110-hash-09xxx)
    - [1.11. Salt (10xxx)](#111-salt-10xxx)
    - [1.12. Validation (11xxx)](#112-validation-11xxx)
    - [1.13. OID4VCI (12xxx)](#113-oid4vci-12xxx)

# Model

## Error Response

### Description

`SDJWTException` is a runtime exception class thrown when an error occurs within the SD-JWT VC SDK. It extends `RuntimeException` and carries an error message describing the failure. Error codes are defined in the `SDJWTErrorCode` enum, which implements the `SDJWTErrorCodeInterface`.

### Declaration

```java
public class SDJWTException extends RuntimeException {
    public SDJWTException(String message);
    public SDJWTException(String message, Throwable cause);
    public SDJWTException(Throwable cause);
}
```

### Property

| Name    | Type   | Description                            | **M/O** | **Note**                                      |
| ------- | ------ | -------------------------------------- | ------- | --------------------------------------------- |
| code    | String | Error code                             | M       | Error code (e.g., "SSDKSDJ00001")               |
| message | String | Error message                          | M       | Human-readable description of the error        |

### Error Code Format

The error code is composed of a prefix and a numeric code:

> **Format:** `{prefix}{code}` (e.g., `SSDKSDJ00001`)

| Component | Description                          | Example  |
| --------- | ------------------------------------ | -------- |
| prefix    | Module identifier                    | `SSDKSDJ`  |
| code      | 5-digit numeric error code           | `00001`  |

<div style="page-break-after: always;"></div>

# Error Code

## 1. SD-JWT VC SDK

### 1.1. General (00xxx)

General errors related to parameter validation and unsupported operations.

| Error Code   | Error Message              | Description                                                   | Action Required                                              |
| ------------ | -------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ00001   | Invalid parameter          | A provided parameter is invalid or does not meet the expected format or constraints. | Verify the parameter value and format before passing it to the SDK. |
| SSDKSDJ00002   | Parameter cannot be null   | A required parameter was passed as null.                      | Ensure all required parameters are non-null before calling the method. |
| SSDKSDJ00003   | Parameter cannot be empty  | A required parameter was passed as an empty value.            | Provide a non-empty value for the required parameter.        |
| SSDKSDJ00004   | Unsupported operation      | The requested operation is not supported by this implementation. | Check the SDK documentation for supported operations and use an appropriate alternative. |

### 1.2. Crypto (01xxx)

Errors related to cryptographic operations including key management, signing, and verification.

| Error Code   | Error Message                    | Description                                                   | Action Required                                              |
| ------------ | -------------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ01001   | Invalid key                      | The provided cryptographic key is invalid or malformed.       | Verify the key format, length, and encoding. Ensure the key is a valid key for the intended algorithm. |
| SSDKSDJ01002   | Signature operation failed       | The digital signature operation failed during execution.      | Check that the signing key is correct and properly formatted. Review the cause exception for specific details. |
| SSDKSDJ01003   | Signature verification failed    | The signature verification process did not succeed.           | Ensure the correct public key is used for verification and that the signed data has not been tampered with. |
| SSDKSDJ01004   | Unsupported algorithm            | The specified cryptographic algorithm is not supported.       | Use a supported algorithm. Refer to SDK documentation for the list of supported algorithms. |
| SSDKSDJ01005   | Unsupported key type             | The provided key type is not supported by the SDK.            | Use a supported key type. Refer to SDK documentation for supported key types. |
| SSDKSDJ01006   | Algorithm not available          | The requested algorithm is not available in the current runtime environment. | Ensure the required security provider is installed and properly configured. |
| SSDKSDJ01007   | Invalid signature format         | The signature data is in an invalid or unrecognized format.   | Verify that the signature is properly encoded and matches the expected format for the algorithm used. |

### 1.3. JWT (02xxx)

Errors related to JSON Web Token (JWT) processing, parsing, and signing.

| Error Code   | Error Message         | Description                                                   | Action Required                                              |
| ------------ | --------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ02001   | Invalid JWT format    | The JWT string does not conform to the expected format (header.payload.signature). | Verify that the JWT is properly formatted with three Base64URL-encoded parts separated by dots. |
| SSDKSDJ02002   | JWT parse failed      | Failed to parse the JWT from its serialized form.             | Ensure the JWT string is valid and not corrupted. Check that all parts are properly Base64URL encoded. |
| SSDKSDJ02003   | JWT header missing    | The JWT header part is missing or could not be extracted.     | Provide a complete JWT that includes a valid header component. |
| SSDKSDJ02004   | JWT payload missing   | The JWT payload part is missing or could not be extracted.    | Provide a complete JWT that includes a valid payload component. |
| SSDKSDJ02005   | JWT sign failed       | The JWT signing operation failed.                             | Check the signing key and algorithm configuration. Ensure the key is appropriate for the specified algorithm. |

### 1.4. SD-JWT (03xxx)

Errors specific to Selective Disclosure JWT (SD-JWT) operations.

| Error Code   | Error Message           | Description                                                   | Action Required                                              |
| ------------ | ----------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ03001   | Invalid SD-JWT format   | The SD-JWT string does not conform to the expected format.    | Verify the SD-JWT format. An SD-JWT consists of an issuer-signed JWT, followed by tildes (~) and disclosures, and optionally a key binding JWT. |
| SSDKSDJ03002   | SD-JWT parse failed     | Failed to parse the SD-JWT from its serialized form.          | Ensure the SD-JWT string is valid. Check individual components (JWT, disclosures, key binding) for correctness. |
| SSDKSDJ03003   | SD-JWT build failed     | Failed to build or construct the SD-JWT.                      | Verify that all required components (claims, keys, disclosure frame) are properly configured before building. |

### 1.5. Disclosure (04xxx)

Errors related to selective disclosure creation, parsing, and verification.

| Error Code   | Error Message                                                    | Description                                                   | Action Required                                              |
| ------------ | ---------------------------------------------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ04001   | Invalid disclosure format                                        | The disclosure string does not conform to the expected Base64URL-encoded JSON array format. | Ensure the disclosure is a valid Base64URL-encoded JSON array with the structure [salt, claim_name, claim_value]. |
| SSDKSDJ04002   | Disclosure parse failed                                          | Failed to parse the disclosure from its serialized form.      | Check that the disclosure is properly Base64URL encoded and contains valid JSON. |
| SSDKSDJ04003   | Disclosure create failed                                         | Failed to create a new disclosure.                            | Verify the salt, claim name, and claim value are all valid and properly formatted. |
| SSDKSDJ04004   | Disclosure hash mismatch                                         | The computed hash of the disclosure does not match the expected hash in the SD-JWT. | Ensure the disclosure has not been tampered with and that the correct hash algorithm is being used. |
| SSDKSDJ04005   | Invalid disclosure salt                                          | The salt value in the disclosure is invalid.                  | Provide a valid salt value that meets the minimum length requirements. |
| SSDKSDJ04006   | Invalid disclosure claim name                                    | The claim name in the disclosure is invalid or empty.         | Provide a valid, non-empty claim name for the disclosure.    |
| SSDKSDJ04007   | Array element disclosure not supported in this context           | Array element selective disclosure is not supported in the current operation context. | Use object property disclosure instead, or ensure the operation context supports array element disclosures. |

### 1.6. Disclosure Frame (05xxx)

Errors related to disclosure frame definition and processing.

| Error Code   | Error Message                                    | Description                                                   | Action Required                                              |
| ------------ | ------------------------------------------------ | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ05001   | Invalid disclosure frame format                  | The disclosure frame does not conform to the expected format. | Verify the disclosure frame structure. It should be a JSON object specifying which claims to make selectively disclosable. |
| SSDKSDJ05002   | Disclosure frame parse failed                    | Failed to parse the disclosure frame.                         | Ensure the disclosure frame is valid JSON and follows the expected schema. |
| SSDKSDJ05003   | Invalid field in disclosure frame                | A field in the disclosure frame is invalid or contains an unexpected value. | Review the disclosure frame fields and ensure they contain valid values (true/false for leaf claims, nested objects for sub-claims). |
| SSDKSDJ05004   | Reserved field name in disclosure frame          | The disclosure frame uses a reserved field name.              | Avoid using reserved field names (e.g., `_sd`, `_sd_alg`, `...`) as claim names in the disclosure frame. |
| SSDKSDJ05005   | Disclosure frame references non-existent claim   | The disclosure frame references a claim that does not exist in the original payload. | Ensure all claims referenced in the disclosure frame exist in the payload being processed. |
| SSDKSDJ05006   | Invalid nested type in disclosure frame          | A nested value in the disclosure frame has an invalid type.   | Ensure nested values in the disclosure frame are either boolean or valid nested disclosure frame objects. |

### 1.7. Key Binding (06xxx)

Errors related to Key Binding JWT (KB-JWT) operations.

| Error Code   | Error Message                     | Description                                                   | Action Required                                              |
| ------------ | --------------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ06001   | Invalid key binding JWT format    | The Key Binding JWT does not conform to the expected format.  | Verify the KB-JWT format. It should be a valid JWT appended after the last tilde (~) in the SD-JWT. |
| SSDKSDJ06002   | Key binding JWT build failed      | Failed to build or construct the Key Binding JWT.             | Ensure the holder key, nonce, audience, and SD-JWT hash are properly configured before building. |
| SSDKSDJ06003   | Invalid holder key                | The holder's key used for key binding is invalid.             | Provide a valid holder key that matches the key type referenced in the `cnf` claim of the SD-JWT. |

### 1.8. JSON Processing (07xxx)

Errors related to JSON serialization, deserialization, and general processing.

| Error Code   | Error Message                 | Description                                                   | Action Required                                              |
| ------------ | ----------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ07001   | JSON processing failed        | A general JSON processing error occurred.                     | Verify the JSON data is well-formed and review the cause exception for specific details. |
| SSDKSDJ07002   | JSON mapping failed           | Failed to map JSON data to the target object or structure.    | Ensure the JSON structure matches the expected object schema. Check for missing or extra fields. |
| SSDKSDJ07003   | JSON serialization failed     | Failed to serialize an object to its JSON representation.     | Ensure the object does not contain circular references or unsupported types for JSON serialization. |
| SSDKSDJ07004   | JSON deserialization failed   | Failed to deserialize JSON data into the target object.       | Verify the JSON string is valid and compatible with the expected target type. |

### 1.9. Encoding (08xxx)

Errors related to data encoding and decoding operations.

| Error Code   | Error Message                   | Description                                                   | Action Required                                              |
| ------------ | ------------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ08001   | Base64 encoding/decoding failed | A Base64 or Base64URL encoding/decoding operation failed.     | Verify the input data is properly formatted for the encoding operation. Ensure Base64URL encoding is used where required. |
| SSDKSDJ08002   | Unsupported encoding            | The specified character encoding is not supported.            | Use a supported encoding format (e.g., UTF-8).              |
| SSDKSDJ08003   | Invalid encoding format         | The encoded data is in an invalid format.                     | Verify the data encoding and ensure it matches the expected format. |

### 1.10. Hash (09xxx)

Errors related to hash computation and hash algorithm selection.

| Error Code   | Error Message                  | Description                                                   | Action Required                                              |
| ------------ | ------------------------------ | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ09001   | Hash algorithm not available   | The requested hash algorithm is not available in the current runtime environment. | Ensure the required security provider is installed. Common algorithms: SHA-256, SHA-384, SHA-512. |
| SSDKSDJ09002   | Unsupported hash algorithm     | The specified hash algorithm is not supported by the SDK.     | Use a supported hash algorithm. Refer to SDK documentation for the list of supported algorithms. |
| SSDKSDJ09003   | Hash computation failed        | The hash computation operation failed.                        | Verify the input data is not null and review the cause exception for specific details. |

### 1.11. Salt (10xxx)

Errors related to salt generation and validation for selective disclosure.

| Error Code   | Error Message           | Description                                                   | Action Required                                              |
| ------------ | ----------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ10001   | Invalid salt length     | The provided salt does not meet the required minimum length.  | Ensure the salt meets the minimum length requirement (typically 128 bits / 16 bytes). |
| SSDKSDJ10002   | Salt generation failed  | Failed to generate a random salt value.                       | Check that the secure random number generator is properly initialized and available. |

### 1.12. Validation (11xxx)

Errors related to data validation and claim verification.

| Error Code   | Error Message              | Description                                                   | Action Required                                              |
| ------------ | -------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ11001   | Validation failed          | A general validation check failed.                            | Review the validation requirements and ensure all conditions are met. Check the error message for specific validation details. |
| SSDKSDJ11002   | Required claim not found   | A required claim is missing from the JWT payload or disclosed claims. | Ensure all required claims are present in the payload or included in the disclosed claims. |

### 1.13. OID4VCI (12xxx)

Errors related to OpenID for Verifiable Credential Issuance (OID4VCI) operations.

| Error Code   | Error Message                | Description                                                   | Action Required                                              |
| ------------ | ---------------------------- | ------------------------------------------------------------- | ------------------------------------------------------------ |
| SSDKSDJ12001   | Credential issuance failed   | The credential issuance process failed.                       | Verify the issuance request parameters, issuer configuration, and credential format. Review the cause exception for specific details. |
| SSDKSDJ12002   | Credential signing failed    | Failed to sign the credential during issuance.                | Check the issuer's signing key configuration and ensure the key is valid and the algorithm is supported. |
