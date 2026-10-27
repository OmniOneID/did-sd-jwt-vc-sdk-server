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

SD-JWT VC SDK Server API
==

- Subject: SD-JWT VC SDK Server API
- Author: Suhyun Forten Lee
- Date: 2026-06-19
- Version: v3.0.0

| Version | Date       | History                 |
| ------- |------------| ----------------------- |
| v3.0.0  | 2026-02-13 | Initial version         |
| v3.0.0  | 2026-06-19 | Reviewed against the v3.0.0 public API source |

<div style="page-break-after: always;"></div>

# Table of Contents

- [1. OID4VCI API List](#1-oid4vci-api-list)
  - [1.1. OID4VCIssuer Constructor (PrivateKey, String)](#11-oid4vcissuer-constructor-privatekey-string)
  - [1.2. OID4VCIssuer Constructor (PrivateKey, String, List)](#12-oid4vcissuer-constructor-privatekey-string-list)
  - [1.3. OID4VCIssuer Constructor (CompactSigner, String, String)](#13-oid4vcissuer-constructor-compactsigner-string-string)
  - [1.4. OID4VCIssuer Constructor (CompactSigner, String, String, String, List)](#14-oid4vcissuer-constructor-compactsigner-string-string-string-list)
  - [1.5. issueCredential (with PublicKey)](#15-issuecredential-with-publickey)
  - [1.6. issueCredential (with DisclosureFrame and PublicKey)](#16-issuecredential-with-disclosureframe-and-publickey)
  - [1.7. issueCredential (with Map DisclosureFrame and PublicKey)](#17-issuecredential-with-map-disclosureframe-and-publickey)
  - [1.8. issueCredential (with x5c chain)](#18-issuecredential-with-x5c-chain)
  - [1.9. issueCredential (with DisclosureFrame and x5c chain)](#19-issuecredential-with-disclosureframe-and-x5c-chain)
  - [1.10. issueCredential (with JWK)](#110-issuecredential-with-jwk)
  - [1.11. issueCredential (with DisclosureFrame and JWK)](#111-issuecredential-with-disclosureframe-and-jwk)
  - [1.12. Issuer-signed non-disclosable claims](#112-issuer-signed-non-disclosable-claims)
- [2. OID4VP API List](#2-oid4vp-api-list)
  - [2.1. createVPToken](#21-createvptoken)
  - [2.2. createVPToken (with x5c chain)](#22-createvptoken-with-x5c-chain)
  - [2.3. createVPTokenWithDcqlId](#23-createvptokenwithdcqlid)
  - [2.4. createVPTokenWithDcqlId (with x5c chain)](#24-createvptokenwithdcqlid-with-x5c-chain)
- [3. Verification API List](#3-verification-api-list)
  - [3.1. SDJWTVerifier Constructor (PublicKey)](#31-sdjwtverifier-constructor-publickey)
  - [3.2. SDJWTVerifier Constructor (PublicKey, PublicKey)](#32-sdjwtverifier-constructor-publickey-publickey)
  - [3.3. verifyWithX5c (String)](#33-verifywithx5c-string)
  - [3.4. verifyWithX5c (String, List)](#34-verifywithx5c-string-list)
  - [3.5. verifyWithX5c (String, String, String)](#35-verifywithx5c-string-string-string)
  - [3.6. verifyWithX5c (String, List, String, String)](#36-verifywithx5c-string-list-string-string)
  - [3.7. clockSkew](#37-clockskew)
  - [3.8. maxKeyBindingJwtAge](#38-maxkeybindingjwtage)
  - [3.9. requireExpiration](#39-requireexpiration)
  - [3.10. requireIssuedAt](#310-requireissuedat)
  - [3.11. requireNotBefore](#311-requirenotbefore)
  - [3.12. requireKeyBinding](#312-requirekeybinding)
  - [3.13. verify (String)](#313-verify-string)
  - [3.14. verify (String, String, String)](#314-verify-string-string-string)
- [4. Builder API List](#4-builder-api-list)
  - [4.1. SDJWTBuilder Constructor ()](#41-sdjwtbuilder-constructor-)
  - [4.2. SDJWTBuilder Constructor (String)](#42-sdjwtbuilder-constructor-string)
  - [4.3. claim](#43-claim)
  - [4.4. claims](#44-claims)
  - [4.5. selectivelyDisclosableClaim (String, Object)](#45-selectivelydisclosableclaim-string-object)
  - [4.6. selectivelyDisclosableClaim (String, String, Object)](#46-selectivelydisclosableclaim-string-string-object)
  - [4.7. selectivelyDisclosableClaims](#47-selectivelydisclosableclaims)
  - [4.8. disclosure](#48-disclosure)
  - [4.9. includeHashAlgorithm](#49-includehashalgorithm)
  - [4.10. decoyDigests](#410-decoydigests)
  - [4.11. issuer](#411-issuer)
  - [4.12. subject](#412-subject)
  - [4.13. audience](#413-audience)
  - [4.14. issuedAtNow](#414-issuedatnow)
  - [4.15. issuedAt](#415-issuedat)
  - [4.16. expirationTime](#416-expirationtime)
  - [4.17. expiresIn](#417-expiresin)
  - [4.18. notBefore](#418-notbefore)
  - [4.19. jwtId](#419-jwtid)
  - [4.20. verifiableCredentialType](#420-verifiablecredentialtype)
  - [4.21. confirmation](#421-confirmation)
  - [4.22. buildWithStructuredFrame](#422-buildwithstructuredframe)
  - [4.23. build](#423-build)
  - [4.24. buildPayload](#424-buildpayload)
  - [4.25. getDisclosures](#425-getdisclosures)
  - [4.26. getClaims](#426-getclaims)
  - [4.27. getHashAlgorithm](#427-gethashalgorithm)
- [5. Key Binding API List](#5-key-binding-api-list)
  - [5.1. KeyBindingJWTBuilder Constructor](#51-keybindingjwtbuilder-constructor)
  - [5.2. audience](#52-audience)
  - [5.3. nonce](#53-nonce)
  - [5.4. issuedAt](#54-issuedat)
  - [5.5. claim](#55-claim)
  - [5.6. x5c](#56-x5c)
  - [5.7. build](#57-build)
  - [5.8. createKeyBindingJWT (PrivateKey, String, String)](#58-createkeybindingjwt-privatekey-string-string)
  - [5.9. createKeyBindingJWT (PrivateKey, String, String, String)](#59-createkeybindingjwt-privatekey-string-string-string)
  - [5.10. createKeyBindingJWT (PrivateKey, List, String, String)](#510-createkeybindingjwt-privatekey-list-string-string)
  - [5.11. createKeyBindingJWT (PrivateKey, List, String, String, String)](#511-createkeybindingjwt-privatekey-list-string-string-string)
- [6. Interface List](#6-interface-list)
  - [6.1. CompactSigner](#61-compactsigner)
  - [6.2. JWSSigner](#62-jwssigner)
  - [6.3. JWSVerifier](#63-jwsverifier)
- [7. Data Models](#7-data-models)
  - [7.1. SDJWT](#71-sdjwt)
  - [7.2. Disclosure](#72-disclosure)
  - [7.3. DisclosureFrame](#73-disclosureframe)
  - [7.4. SDJWTClaimsSet](#74-sdjwtclaimsset)

# 1. OID4VCI API List

## 1.1. OID4VCIssuer Constructor (PrivateKey, String)

### Class Name
`OID4VCIssuer`

### Function Name
`OID4VCIssuer`

### Function Description
`Creates an OID4VCIssuer instance with the issuer's private key and a DID-based key identifier (kid). The issuer identifier (iss) is automatically extracted from the kid by removing query and fragment parts. The JWT header will include the kid parameter.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPrivateKey | PrivateKey | The issuer's private key for signing credentials | **M** | Supports EC (P-256, P-384, P-521) and RSA keys |
| issuerKid | String | The issuer's key identifier in DID URL format | **M** | e.g., "did:omn:issuer#assert" |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);
```

### Function Usage
```java
PrivateKey issuerPrivateKey = // load issuer's EC or RSA private key
String issuerKid = "did:omn:issuer?version=1#assert";

OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);
```

<br>

## 1.2. OID4VCIssuer Constructor (PrivateKey, String, List)

### Class Name
`OID4VCIssuer`

### Function Name
`OID4VCIssuer`

### Function Description
`Creates an OID4VCIssuer instance with a private key and X.509 certificate chain. When the issuerX5cChain is provided, the JWT header will use x5c instead of kid for trust establishment via certificate chains.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPrivateKey | PrivateKey | The issuer's private key for signing | **M** | Must correspond to the first certificate in x5cChain |
| issuer | String | The issuer identifier for the iss claim | **M** | e.g., "did:omn:issuer" or a URL |
| issuerX5cChain | List&lt;String&gt; | The issuer's X.509 certificate chain | **M** | Base64-encoded DER certificates; cannot be empty |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuer, issuerX5cChain);
```

### Function Usage
```java
PrivateKey issuerPrivateKey = // load issuer's private key
String issuer = "did:omn:issuer";
List<String> x5cChain = List.of(base64EncodedLeafCert, base64EncodedCACert);

OID4VCIssuer oid4vcIssuer = new OID4VCIssuer(issuerPrivateKey, issuer, x5cChain);
```

<br>

## 1.3. OID4VCIssuer Constructor (CompactSigner, String, String)

### Class Name
`OID4VCIssuer`

### Function Name
`OID4VCIssuer`

### Function Description
`Creates an OID4VCIssuer instance using a CompactSigner interface for external signing operations (e.g., hardware security module or wallet manager). The key identifier is extracted from the issuerKid by splitting on "#". The JWT header will include the kid parameter.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| compactSigner | CompactSigner | External signer implementation for signing operations | **M** | Functional interface for custom signing |
| issuerKid | String | The issuer's key identifier in DID URL format | **M** | Must contain "#" separator, e.g., "did:omn:issuer#key1" |
| keyAlgorithm | String | The key algorithm identifier | **M** | e.g., "Secp256r1", "Secp256k1" |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
OID4VCIssuer issuer = new OID4VCIssuer(compactSigner, issuerKid, keyAlgorithm);
```

### Function Usage
```java
CompactSigner compactSigner = (keyId, hash) -> {
    // Custom signing logic (e.g., HSM or wallet manager)
    return signatureBytes;
};
String issuerKid = "did:omn:issuer#assert";
String keyAlgorithm = "Secp256r1";

OID4VCIssuer issuer = new OID4VCIssuer(compactSigner, issuerKid, keyAlgorithm);
```

<br>

## 1.4. OID4VCIssuer Constructor (CompactSigner, String, String, String, List)

### Class Name
`OID4VCIssuer`

### Function Name
`OID4VCIssuer`

### Function Description
`Creates an OID4VCIssuer instance using a CompactSigner interface and X.509 certificate chain. When the issuerX5cChain is provided, the JWT header will use x5c instead of kid. This constructor is suitable for external signing modules with certificate-based trust.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| compactSigner | CompactSigner | External signer implementation for signing operations | **M** | Functional interface for custom signing |
| keyId | String | The key identifier for signing operations | **M** | Used internally by the CompactSigner |
| keyAlgorithm | String | The key algorithm identifier | **M** | e.g., "Secp256r1", "Secp256k1" |
| issuer | String | The issuer identifier for the iss claim | **M** | e.g., "did:omn:issuer" |
| issuerX5cChain | List&lt;String&gt; | The issuer's X.509 certificate chain | **M** | Base64-encoded DER certificates; cannot be empty |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
OID4VCIssuer issuer = new OID4VCIssuer(compactSigner, keyId, keyAlgorithm, issuer, issuerX5cChain);
```

### Function Usage
```java
CompactSigner compactSigner = (keyId, hash) -> {
    return walletManager.sign(keyId, hash);
};
String keyId = "signing-key-1";
String keyAlgorithm = "Secp256r1";
String issuer = "did:omn:issuer";
List<String> x5cChain = List.of(base64LeafCert, base64CACert);

OID4VCIssuer oid4vcIssuer = new OID4VCIssuer(compactSigner, keyId, keyAlgorithm, issuer, x5cChain);
```

<br>

## 1.5. issueCredential (with PublicKey)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential where all subject claims are selectively disclosable. The holder's public key is embedded in the cnf (confirmation) claim as a JWK for key binding. The credential includes iss, iat, exp (365 days), and vct claims automatically.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | All claims will be selectively disclosable |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk in the credential |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~<disclosure2>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, holderPublicKey);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("email", "john@example.com");

PublicKey holderPublicKey = // load holder's public key

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, holderPublicKey);
// Result: eyJhbGciOiJFUzI1NiIs...~WyJzYWx0MSIsIm5hbWUiLC...~WyJzYWx0MiIsImFnZSIs...~
```

<br>

## 1.6. issueCredential (with DisclosureFrame and PublicKey)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with structured selective disclosure controlled by a DisclosureFrame. The DisclosureFrame specifies which claims are selectively disclosable and supports nested object structures. Claims not referenced in the frame are included as plain (non-disclosable) claims.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | May contain nested objects |
| disclosureFrame | DisclosureFrame | Frame specifying which claims are selectively disclosable | **M** | Validated against subjectClaims |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, disclosureFrame, holderPublicKey);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("address", Map.of("street", "123 Main St", "city", "Seoul"));

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addSdField("age")
    .addNestedFrame("address", new DisclosureFrame().addSdField("street"));

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, frame, holderPublicKey);
```

<br>

## 1.7. issueCredential (with Map DisclosureFrame and PublicKey)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with selective disclosure controlled by a disclosure frame provided as a Map. The map is internally converted to a DisclosureFrame object. This is a convenience overload for cases where the frame is constructed from JSON or configuration data.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | - |
| disclosureFrameMap | Map&lt;String, Object&gt; | Disclosure frame as a map | **M** | Must follow DisclosureFrame structure with "_sd" key |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, disclosureFrameMap, holderPublicKey);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = Map.of("name", "John Doe", "age", 30);
Map<String, Object> frameMap = Map.of("_sd", List.of("name", "age"));

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, frameMap, holderPublicKey);
```

<br>

## 1.8. issueCredential (with x5c chain)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with holder key binding using an X.509 certificate chain (cnf.jwk with embedded x5c). All subject claims are selectively disclosable. The holder's public key is extracted from the first certificate in the chain.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | All claims will be selectively disclosable |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates for cnf.jwk.x5c |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, holderX5cChain);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerIssuer, issuerX5cChain);

Map<String, Object> claims = Map.of("name", "John Doe", "age", 30);
List<String> holderX5cChain = List.of(base64HolderLeafCert, base64HolderCACert);

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, holderX5cChain);
```

<br>

## 1.9. issueCredential (with DisclosureFrame and x5c chain)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with structured selective disclosure and holder key binding using an X.509 certificate chain. The DisclosureFrame controls which claims are selectively disclosable, and the holder's certificate chain is embedded in cnf.jwk.x5c.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | May contain nested objects |
| disclosureFrame | DisclosureFrame | Frame specifying which claims are selectively disclosable | **M** | Validated against subjectClaims |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, disclosureFrame, holderX5cChain);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerIssuer, issuerX5cChain);

Map<String, Object> claims = Map.of("name", "John Doe", "age", 30, "email", "john@example.com");

DisclosureFrame frame = new DisclosureFrame().addSdField("name").addSdField("email");
List<String> holderX5cChain = List.of(base64HolderLeafCert);

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, frame, holderX5cChain);
```

<br>

## 1.10. issueCredential (with JWK)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with the holder's public key provided directly as a JWK (JSON Web Key) map for key binding (cnf.jwk). All subject claims are selectively disclosable. The JWK must contain at least the "kty" field.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | All claims will be selectively disclosable |
| holderJwk | Map&lt;String, Object&gt; | The holder's public key as a JWK map | **M** | Must contain "kty" field |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, holderJwk);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = Map.of("name", "John Doe", "age", 30);
Map<String, Object> holderJwk = Map.of(
    "kty", "EC",
    "crv", "P-256",
    "x", "base64url-encoded-x",
    "y", "base64url-encoded-y"
);

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, holderJwk);
```

<br>

## 1.11. issueCredential (with DisclosureFrame and JWK)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with structured disclosure frame and the holder's public key provided directly as a JWK (JSON Web Key) map for key binding (cnf.jwk). The disclosure frame controls which claims are selectively disclosable. The JWK must contain at least the "kty" field.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | |
| disclosureFrame | DisclosureFrame | The frame specifying which claims are selectively disclosable | **M** | Must match subjectClaims structure |
| holderJwk | Map&lt;String, Object&gt; | The holder's public key as a JWK map | **M** | Must contain "kty" field |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
String sdJwtVC = issuer.issueCredential(credentialType, subjectClaims, disclosureFrame, holderJwk);
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("address", Map.of("city", "Seoul", "country", "KR"));

DisclosureFrame frame = DisclosureFrame.builder()
    .selectivelyDisclosable("name")
    .selectivelyDisclosable("age")
    .build();

Map<String, Object> holderJwk = Map.of(
    "kty", "EC",
    "crv", "P-256",
    "x", "base64url-encoded-x",
    "y", "base64url-encoded-y"
);

String sdJwtVC = issuer.issueCredential("IdentityCredential", claims, frame, holderJwk);
```

<br>

## 1.12. Issuer-signed non-disclosable claims

`issueCredentialWithIssuerSignedClaims` places selected claims directly in the
issuer-signed JWT while keeping `subjectClaims` selectively disclosable.
Equivalent `issueCredential` overloads accept a `DisclosureFrame` for structured
disclosure. PublicKey, holder JWK, and holder X.509 binding variants are
available.

```java
Map<String, Object> status = Map.of(
    "status_list", Map.of(
        "idx", 42,
        "uri", "https://issuer.example.com/status-lists/1"));

String credential = issuer.issueCredentialWithIssuerSignedClaims(
    credentialType, subjectClaims, Map.of("status", status), holderJwk);
```

Claim names cannot be blank, duplicated between the subject and issuer-signed
maps, or one of the reserved claims: `iss`, `iat`, `exp`, `nbf`, `vct`, `cnf`,
`_sd`, and `_sd_alg`. This makes protocol claims such as `status` verifiable
without disclosure.

# 2. OID4VP API List

## 2.1. createVPToken

### Class Name
`OID4VPHandler`

### Function Name
`createVPToken`

### Function Description
`Creates a Verifiable Presentation (VP) token from an SD-JWT VC by selecting only the requested claim disclosures and appending a Key Binding JWT. The Key Binding JWT is signed by the holder's private key and includes the audience, nonce, and sd_hash claims. This is a static method.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | Must correspond to cnf.jwk in the VC |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The VP token string | **M** | Format: `<issuer-jwt>~<selected-disclosures>~<kb-jwt>` |

### Function Declaration
```java
String vpToken = OID4VPHandler.createVPToken(sdJwtVC, requestedClaims, holderPrivateKey, audience, nonce);
```

### Function Usage
```java
String sdJwtVC = "eyJhbGci...~WyJzYWx0MSIs...~WyJzYWx0MiIs...~";
Set<String> requestedClaims = Set.of("name", "age");
PrivateKey holderPrivateKey = // load holder's private key
String audience = "https://verifier.example.com";
String nonce = "unique-nonce-value";

String vpToken = OID4VPHandler.createVPToken(
    sdJwtVC, requestedClaims, holderPrivateKey, audience, nonce
);
```

<br>

## 2.2. createVPToken (with x5c chain)

### Class Name
`OID4VPHandler`

### Function Name
`createVPToken`

### Function Description
`Creates a VP token with the holder's X.509 certificate chain included in the Key Binding JWT header (x5c). This allows the verifier to validate the holder's identity through the certificate chain in addition to the key binding.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | Must correspond to cnf claim in the VC |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates for KB-JWT header |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The VP token string | **M** | Format: `<issuer-jwt>~<selected-disclosures>~<kb-jwt>` |

### Function Declaration
```java
String vpToken = OID4VPHandler.createVPToken(sdJwtVC, requestedClaims, holderPrivateKey, holderX5cChain, audience, nonce);
```

### Function Usage
```java
String sdJwtVC = "eyJhbGci...~WyJzYWx0MSIs...~";
Set<String> requestedClaims = Set.of("name");
PrivateKey holderPrivateKey = // load holder's private key
List<String> holderX5cChain = List.of(base64HolderLeafCert, base64HolderCACert);

String vpToken = OID4VPHandler.createVPToken(
    sdJwtVC, requestedClaims, holderPrivateKey, holderX5cChain,
    "https://verifier.example.com", "nonce-123"
);
```

<br>

## 2.3. createVPTokenWithDcqlId

### Class Name
`OID4VPHandler`

### Function Name
`createVPTokenWithDcqlId`

### Function Description
`Creates a VP token wrapped with a DCQL (Digital Credentials Query Language) identifier. The result is a JSON string containing the VP token keyed by the DCQL credential ID. This format is used when responding to DCQL-based presentation requests. This is a static method.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| dcqlId | String | The DCQL credential identifier | **M** | Used as JSON key in the response |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | Must correspond to cnf.jwk in the VC |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The DCQL-wrapped VP token JSON string | **M** | Format: `{"dcqlId":["<vp-token>"]}` |

### Function Declaration
```java
String dcqlResponse = OID4VPHandler.createVPTokenWithDcqlId(sdJwtVC, requestedClaims, dcqlId, holderPrivateKey, audience, nonce);
```

### Function Usage
```java
String sdJwtVC = "eyJhbGci...~WyJzYWx0MSIs...~";
Set<String> requestedClaims = Set.of("name", "age");
String dcqlId = "identity_credential";

String dcqlResponse = OID4VPHandler.createVPTokenWithDcqlId(
    sdJwtVC, requestedClaims, dcqlId, holderPrivateKey,
    "https://verifier.example.com", "nonce-456"
);
// Result: {"identity_credential":["eyJhbGci...~WyJz...~eyJhbGci..."]}
```

<br>

## 2.4. createVPTokenWithDcqlId (with x5c chain)

### Class Name
`OID4VPHandler`

### Function Name
`createVPTokenWithDcqlId`

### Function Description
`Creates a VP token wrapped with a DCQL identifier and includes the holder's X.509 certificate chain in the Key Binding JWT header. Combines DCQL response format with certificate-based holder authentication.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| dcqlId | String | The DCQL credential identifier | **M** | Used as JSON key in the response |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | Must correspond to cnf claim in the VC |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates for KB-JWT header |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The DCQL-wrapped VP token JSON string | **M** | Format: `{"dcqlId":["<vp-token>"]}` |

### Function Declaration
```java
String dcqlResponse = OID4VPHandler.createVPTokenWithDcqlId(sdJwtVC, requestedClaims, dcqlId, holderPrivateKey, holderX5cChain, audience, nonce);
```

### Function Usage
```java
String sdJwtVC = "eyJhbGci...~WyJzYWx0MSIs...~";
Set<String> requestedClaims = Set.of("name");
List<String> holderX5cChain = List.of(base64HolderLeafCert);

String dcqlResponse = OID4VPHandler.createVPTokenWithDcqlId(
    sdJwtVC, requestedClaims, "identity_credential",
    holderPrivateKey, holderX5cChain,
    "https://verifier.example.com", "nonce-789"
);
```

<br>

# 3. Verification API List

## 3.1. SDJWTVerifier Constructor (PublicKey)

### Class Name
`SDJWTVerifier`

### Function Name
`SDJWTVerifier`

### Function Description
`Creates an SDJWTVerifier with only the issuer's public key. The holder's public key for Key Binding JWT verification will be automatically extracted from the cnf (confirmation) claim in the credential JWT. Default settings: clock skew 60 seconds, max KB-JWT age 5 minutes, exp required, iat/nbf optional.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPublicKey | PublicKey | The issuer's public key for verifying the credential JWT signature | **M** | Supports EC and RSA public keys |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | A new SDJWTVerifier instance | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);
```

### Function Usage
```java
PublicKey issuerPublicKey = // load or resolve issuer's public key
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);
```

<br>

## 3.2. SDJWTVerifier Constructor (PublicKey, PublicKey)

### Class Name
`SDJWTVerifier`

### Function Name
`SDJWTVerifier`

### Function Description
`Creates an SDJWTVerifier with both the issuer's and holder's public keys. When the holderPublicKey is provided, it will be used for Key Binding JWT verification instead of extracting from the cnf claim. This is useful when the cnf claim contains a key reference (e.g., cnf.kid) or when the holder's key is resolved externally from a DID Document.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPublicKey | PublicKey | The issuer's public key for verifying the credential JWT signature | **M** | Supports EC and RSA public keys |
| holderPublicKey | PublicKey | The holder's public key for verifying the KB-JWT signature | **M** | Overrides cnf.jwk extraction |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | A new SDJWTVerifier instance | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey, holderPublicKey);
```

### Function Usage
```java
PublicKey issuerPublicKey = // load issuer's public key
PublicKey holderPublicKey = // resolve holder's public key from DID Document

SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey, holderPublicKey);
```

<br>

## 3.3. verifyWithX5c (String)

### Class Name
`SDJWTVerifier`

### Function Name
`verifyWithX5c`

### Function Description
`Verifies an SD-JWT by extracting the issuer's public key from the x5c header parameter. This static method is used when the SD-JWT contains an x5c header instead of kid. The certificate chain is validated (validity period and chain linkage) but Root CA validation is not performed.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtString | String | The SD-JWT string to verify | **M** | Must contain x5c in the JWT header |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set containing disclosed claims and disclosures | **M** | - |

### Function Declaration
```java
SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtString);
```

### Function Usage
```java
String sdJwtVC = "eyJhbGciOiJFUzI1NiIsIng1YyI6Wy...~WyJzYWx0MSIs...~";

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtVC);
String issuer = claimsSet.getStringClaim("iss");
```

<br>

## 3.4. verifyWithX5c (String, List)

### Class Name
`SDJWTVerifier`

### Function Name
`verifyWithX5c`

### Function Description
`Verifies an SD-JWT by extracting the issuer's public key from the x5c header parameter, with Root CA validation against the provided trusted root certificates. The certificate chain must terminate at one of the trusted root CAs.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtString | String | The SD-JWT string to verify | **M** | Must contain x5c in the JWT header |
| trustedRootCerts | List&lt;X509Certificate&gt; | Trusted root CA certificates for chain validation | **M** | Chain must terminate at a trusted root |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set | **M** | - |

### Function Declaration
```java
SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtString, trustedRootCerts);
```

### Function Usage
```java
String sdJwtVC = "eyJhbGciOiJFUzI1NiIsIng1YyI6Wy...~WyJzYWx0MSIs...~";
List<X509Certificate> trustedRoots = List.of(rootCACert);

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtVC, trustedRoots);
```

<br>

## 3.5. verifyWithX5c (String, String, String)

### Class Name
`SDJWTVerifier`

### Function Name
`verifyWithX5c`

### Function Description
`Verifies an SD-JWT with x5c header and additionally validates the Key Binding JWT's audience and nonce claims. Root CA validation is not performed.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtString | String | The SD-JWT string to verify | **M** | Must contain x5c in the JWT header |
| expectedAudience | String | The expected audience claim in KB-JWT | **M** | Typically the verifier's identifier |
| expectedNonce | String | The expected nonce claim in KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set | **M** | - |

### Function Declaration
```java
SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtString, expectedAudience, expectedNonce);
```

### Function Usage
```java
String vpToken = "eyJhbGci...~WyJz...~eyJhbGci..."; // VP token with KB-JWT

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(
    vpToken, "https://verifier.example.com", "nonce-123"
);
```

<br>

## 3.6. verifyWithX5c (String, List, String, String)

### Class Name
`SDJWTVerifier`

### Function Name
`verifyWithX5c`

### Function Description
`Verifies an SD-JWT with x5c header, Root CA validation against trusted certificates, and KB-JWT audience/nonce verification. This is the most complete x5c-based verification method.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtString | String | The SD-JWT string to verify | **M** | Must contain x5c in the JWT header |
| trustedRootCerts | List&lt;X509Certificate&gt; | Trusted root CA certificates for chain validation | **M** | Chain must terminate at a trusted root |
| expectedAudience | String | The expected audience claim in KB-JWT | **M** | Typically the verifier's identifier |
| expectedNonce | String | The expected nonce claim in KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set | **M** | - |

### Function Declaration
```java
SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtString, trustedRootCerts, expectedAudience, expectedNonce);
```

### Function Usage
```java
String vpToken = "eyJhbGci...~WyJz...~eyJhbGci...";
List<X509Certificate> trustedRoots = List.of(rootCACert);

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(
    vpToken, trustedRoots, "https://verifier.example.com", "nonce-123"
);
```

<br>

## 3.7. clockSkew

### Class Name
`SDJWTVerifier`

### Function Name
`clockSkew`

### Function Description
`Sets the clock skew tolerance for time-based validations (exp, iat, nbf). This allows for minor clock differences between the issuer/holder and verifier systems. Default is 60 seconds. Returns this verifier for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| clockSkew | Duration | The allowed clock skew duration | **M** | Must be non-negative |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = verifier.clockSkew(clockSkew);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .clockSkew(Duration.ofSeconds(120));
```

<br>

## 3.8. maxKeyBindingJwtAge

### Class Name
`SDJWTVerifier`

### Function Name
`maxKeyBindingJwtAge`

### Function Description
`Sets the maximum age allowed for Key Binding JWT. The iat claim in KB-JWT must not be older than this duration from the current time. This prevents the use of stale VP tokens. Default is 5 minutes. Returns this verifier for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| maxAge | Duration | The maximum age duration for KB-JWT | **M** | Must be non-negative |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = verifier.maxKeyBindingJwtAge(maxAge);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .maxKeyBindingJwtAge(Duration.ofMinutes(10));
```

<br>

## 3.9. requireExpiration

### Class Name
`SDJWTVerifier`

### Function Name
`requireExpiration`

### Function Description
`Sets whether the exp (expiration time) claim is required in the credential JWT. If set to true and the exp claim is missing, verification will fail. Default is true. Returns this verifier for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| require | boolean | true to require the exp claim | **M** | Default: true |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = verifier.requireExpiration(require);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireExpiration(false); // Allow credentials without exp claim
```

<br>

## 3.10. requireIssuedAt

### Class Name
`SDJWTVerifier`

### Function Name
`requireIssuedAt`

### Function Description
`Sets whether the iat (issued at) claim is required in the credential JWT. If set to true and the iat claim is missing, verification will fail. Default is false. Returns this verifier for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| require | boolean | true to require the iat claim | **M** | Default: false |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = verifier.requireIssuedAt(require);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireIssuedAt(true);
```

<br>

## 3.11. requireNotBefore

### Class Name
`SDJWTVerifier`

### Function Name
`requireNotBefore`

### Function Description
`Sets whether the nbf (not before) claim is required in the credential JWT. If set to true and the nbf claim is missing, verification will fail. Default is false. Returns this verifier for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| require | boolean | true to require the nbf claim | **M** | Default: false |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = verifier.requireNotBefore(require);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireNotBefore(true);
```

<br>

## 3.12. requireKeyBinding

### Class Name
`SDJWTVerifier`

### Function Name
`requireKeyBinding`

### Function Description
`Sets whether Key Binding JWT is required for verification. If set to true and the SD-JWT does not contain a Key Binding JWT, verification will fail. Default is false. Returns this verifier for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| require | boolean | true to require Key Binding JWT | **M** | Default: false |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTVerifier verifier = verifier.requireKeyBinding(require);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireKeyBinding(true); // VP tokens must include KB-JWT
```

<br>

## 3.13. verify (String)

### Class Name
`SDJWTVerifier`

### Function Name
`verify`

### Function Description
`Verifies an SD-JWT string. Performs the following verification steps: (1) SD-JWT structure validation, (2) credential JWT signature verification using the issuer's public key, (3) temporal claims validation (exp, iat, nbf), (4) Key Binding JWT verification if present or required, and (5) disclosure integrity verification against the _sd array. Returns the verified claims set with all disclosed claims merged.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtString | String | The SD-JWT string to verify | **M** | Can be an SD-JWT VC or VP token |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set containing merged claims and disclosures | **M** | Base claims + disclosed claims |

### Function Declaration
```java
SDJWTClaimsSet claimsSet = verifier.verify(sdJwtString);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);

String sdJwtVC = "eyJhbGci...~WyJzYWx0MSIs...~";
SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(sdJwtVC);

String issuer = claimsSet.getStringClaim("iss");
String name = claimsSet.getStringClaim("name");
Map<String, Object> allClaims = claimsSet.getClaims();
```

<br>

## 3.14. verify (String, String, String)

### Class Name
`SDJWTVerifier`

### Function Name
`verify`

### Function Description
`Verifies an SD-JWT string with additional audience and nonce validation for Key Binding JWT. In addition to all standard verification steps, this method validates that the KB-JWT's audience and nonce match the expected values. This overload is typically used when verifying VP tokens.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtString | String | The SD-JWT string to verify | **M** | Typically a VP token with KB-JWT |
| expectedAudience | String | The expected audience claim in KB-JWT | **O** | Pass null to skip audience validation |
| expectedNonce | String | The expected nonce claim in KB-JWT | **O** | Pass null to skip nonce validation |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set containing merged claims and disclosures | **M** | Base claims + disclosed claims |

### Function Declaration
```java
SDJWTClaimsSet claimsSet = verifier.verify(sdJwtString, expectedAudience, expectedNonce);
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireKeyBinding(true)
    .maxKeyBindingJwtAge(Duration.ofMinutes(5));

String vpToken = "eyJhbGci...~WyJz...~eyJhbGci...";
SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(
    vpToken, "https://verifier.example.com", "nonce-123"
);

String name = claimsSet.getStringClaim("name");
Long age = claimsSet.getLongClaim("age");
```

<br>

# 4. Builder API List

## 4.1. SDJWTBuilder Constructor ()

### Class Name
`SDJWTBuilder`

### Function Name
`SDJWTBuilder`

### Function Description
`Creates a new SDJWTBuilder instance with the default hash algorithm (SHA-256). The builder follows a fluent API pattern for constructing SD-JWT credentials with selective disclosure support.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | A new SDJWTBuilder instance | **M** | Default hash algorithm: SHA-256 |

### Function Declaration
```java
SDJWTBuilder builder = new SDJWTBuilder();
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder();
```

<br>

## 4.2. SDJWTBuilder Constructor (String)

### Class Name
`SDJWTBuilder`

### Function Name
`SDJWTBuilder`

### Function Description
`Creates a new SDJWTBuilder instance with a specified hash algorithm for computing disclosure digests.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| hashAlgorithm | String | The hash algorithm for disclosure digests | **M** | e.g., "sha-256", "sha-384", "sha-512" |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | A new SDJWTBuilder instance | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = new SDJWTBuilder(hashAlgorithm);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder("sha-256");
```

<br>

## 4.3. claim

### Class Name
`SDJWTBuilder`

### Function Name
`claim`

### Function Description
`Adds a non-disclosable (always visible) claim to the SD-JWT payload. Claims added with this method will be included directly in the JWT payload and cannot be selectively hidden by the holder.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| name | String | The claim name | **M** | Cannot be null or empty |
| value | Object | The claim value | **M** | Any JSON-serializable value |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.claim(name, value);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .claim("iss", "did:omn:issuer")
    .claim("vct", "IdentityCredential");
```

<br>

## 4.4. claims

### Class Name
`SDJWTBuilder`

### Function Name
`claims`

### Function Description
`Adds multiple non-disclosable claims to the SD-JWT payload at once. All claims in the map will be included directly in the JWT payload.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| claims | Map&lt;String, Object&gt; | Map of claim name-value pairs | **M** | Null is safely ignored |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.claims(claims);
```

### Function Usage
```java
Map<String, Object> baseClaims = Map.of("iss", "did:omn:issuer", "vct", "IdentityCredential");
SDJWTBuilder builder = new SDJWTBuilder().claims(baseClaims);
```

<br>

## 4.5. selectivelyDisclosableClaim (String, Object)

### Class Name
`SDJWTBuilder`

### Function Name
`selectivelyDisclosableClaim`

### Function Description
`Adds a selectively disclosable claim to the SD-JWT. The claim will be represented as a hash digest in the _sd array, and a corresponding Disclosure will be created with a randomly generated salt. The holder can choose to reveal or hide this claim during presentation.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| name | String | The claim name | **M** | Cannot be null or empty |
| value | Object | The claim value | **M** | Any JSON-serializable value |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.selectivelyDisclosableClaim(name, value);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaim("name", "John Doe")
    .selectivelyDisclosableClaim("age", 30);
```

<br>

## 4.6. selectivelyDisclosableClaim (String, String, Object)

### Class Name
`SDJWTBuilder`

### Function Name
`selectivelyDisclosableClaim`

### Function Description
`Adds a selectively disclosable claim with a specified salt value. This overload allows deterministic Disclosure creation, useful for testing or when specific salt values are required.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| salt | String | The salt value for the Disclosure | **M** | Cannot be null or empty |
| name | String | The claim name | **M** | Cannot be null or empty |
| value | Object | The claim value | **M** | Any JSON-serializable value |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.selectivelyDisclosableClaim(salt, name, value);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .selectivelyDisclosableClaim("custom-salt-123", "name", "John Doe");
```

<br>

## 4.7. selectivelyDisclosableClaims

### Class Name
`SDJWTBuilder`

### Function Name
`selectivelyDisclosableClaims`

### Function Description
`Adds multiple selectively disclosable claims at once. All claims in the map will be represented as hash digests with corresponding Disclosures. Salts are randomly generated for each claim.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| claims | Map&lt;String, Object&gt; | Map of claim name-value pairs | **M** | Null is safely ignored |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.selectivelyDisclosableClaims(claims);
```

### Function Usage
```java
Map<String, Object> sdClaims = Map.of("name", "John Doe", "age", 30, "email", "john@example.com");
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaims(sdClaims);
```

<br>

## 4.8. disclosure

### Class Name
`SDJWTBuilder`

### Function Name
`disclosure`

### Function Description
`Adds a pre-built Disclosure object to the builder. This allows fine-grained control over the Disclosure creation process. Array element disclosures are not supported in this context.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| disclosure | Disclosure | A pre-built Disclosure object | **M** | Cannot be null; must not be an array element |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.disclosure(disclosure);
```

### Function Usage
```java
Disclosure disclosure = Disclosure.forObjectProperty("name", "John Doe");
SDJWTBuilder builder = new SDJWTBuilder().disclosure(disclosure);
```

<br>

## 4.9. includeHashAlgorithm

### Class Name
`SDJWTBuilder`

### Function Name
`includeHashAlgorithm`

### Function Description
`Controls whether the _sd_alg claim is included in the SD-JWT payload. The _sd_alg claim indicates which hash algorithm was used for computing disclosure digests. Default is false.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| include | boolean | true to include _sd_alg in the payload | **M** | Default: false |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.includeHashAlgorithm(include);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .includeHashAlgorithm(true); // Adds "_sd_alg": "sha-256" to payload
```

<br>

## 4.10. decoyDigests

### Class Name
`SDJWTBuilder`

### Function Name
`decoyDigests`

### Function Description
`Sets the number of decoy (dummy) digests to include in the _sd array. Decoy digests help prevent the verifier from determining the exact number of selectively disclosable claims, enhancing privacy.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| count | int | The number of decoy digests to add | **M** | Must be non-negative |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.decoyDigests(count);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .selectivelyDisclosableClaim("name", "John Doe")
    .decoyDigests(3); // Add 3 decoy digests to the _sd array
```

<br>

## 4.11. issuer

### Class Name
`SDJWTBuilder`

### Function Name
`issuer`

### Function Description
`Sets the iss (issuer) claim in the SD-JWT payload. This is a convenience method equivalent to claim("iss", issuer).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuer | String | The issuer identifier | **M** | Typically a DID or URL |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.issuer(issuer);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder().issuer("did:omn:issuer");
```

<br>

## 4.12. subject

### Class Name
`SDJWTBuilder`

### Function Name
`subject`

### Function Description
`Sets the sub (subject) claim in the SD-JWT payload. This is a convenience method equivalent to claim("sub", subject).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| subject | String | The subject identifier | **M** | Typically a DID or URI |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.subject(subject);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder().subject("did:omn:holder");
```

<br>

## 4.13. audience

### Class Name
`SDJWTBuilder`

### Function Name
`audience`

### Function Description
`Sets the aud (audience) claim in the SD-JWT payload. This is a convenience method equivalent to claim("aud", audience).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| audience | String | The audience identifier | **M** | Typically a URL or identifier |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.audience(audience);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder().audience("https://verifier.example.com");
```

<br>

## 4.14. issuedAtNow

### Class Name
`SDJWTBuilder`

### Function Name
`issuedAtNow`

### Function Description
`Sets the iat (issued at) claim to the current time as epoch seconds. This is a convenience method for setting the issuance timestamp to now.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.issuedAtNow();
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder().issuedAtNow();
```

<br>

## 4.15. issuedAt

### Class Name
`SDJWTBuilder`

### Function Name
`issuedAt`

### Function Description
`Sets the iat (issued at) claim to a specific Instant as epoch seconds.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuedAt | Instant | The issuance time | **M** | Converted to epoch seconds |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.issuedAt(issuedAt);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder().issuedAt(Instant.now());
```

<br>

## 4.16. expirationTime

### Class Name
`SDJWTBuilder`

### Function Name
`expirationTime`

### Function Description
`Sets the exp (expiration time) claim to a specific Instant as epoch seconds. After this time, the credential is no longer valid.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| expirationTime | Instant | The expiration time | **M** | Converted to epoch seconds |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.expirationTime(expirationTime);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .expirationTime(Instant.now().plus(Duration.ofDays(365)));
```

<br>

## 4.17. expiresIn

### Class Name
`SDJWTBuilder`

### Function Name
`expiresIn`

### Function Description
`Sets the exp (expiration time) claim relative to the current time. Calculates the expiration by adding the specified amount and time unit to the current Instant.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| amount | long | The amount of time until expiration | **M** | Must be positive |
| unit | ChronoUnit | The time unit | **M** | e.g., ChronoUnit.DAYS, ChronoUnit.HOURS |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.expiresIn(amount, unit);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .expiresIn(365, ChronoUnit.DAYS); // Expires in 365 days
```

<br>

## 4.18. notBefore

### Class Name
`SDJWTBuilder`

### Function Name
`notBefore`

### Function Description
`Sets the nbf (not before) claim to a specific Instant as epoch seconds. The credential is not valid before this time.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| notBefore | Instant | The not-before time | **M** | Converted to epoch seconds |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.notBefore(notBefore);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .notBefore(Instant.now()); // Valid from now
```

<br>

## 4.19. jwtId

### Class Name
`SDJWTBuilder`

### Function Name
`jwtId`

### Function Description
`Sets the jti (JWT ID) claim for uniquely identifying the SD-JWT. This is a convenience method equivalent to claim("jti", jwtId).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| jwtId | String | The unique JWT identifier | **M** | Typically a UUID |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.jwtId(jwtId);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .jwtId(UUID.randomUUID().toString());
```

<br>

## 4.20. verifiableCredentialType

### Class Name
`SDJWTBuilder`

### Function Name
`verifiableCredentialType`

### Function Description
`Sets the vct (verifiable credential type) claim in the SD-JWT payload. This claim identifies the type of verifiable credential as defined in the SD-JWT VC specification. This is a convenience method equivalent to claim("vct", vct).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| vct | String | The verifiable credential type | **M** | e.g., "IdentityCredential" |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.verifiableCredentialType(vct);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .verifiableCredentialType("IdentityCredential");
```

<br>

## 4.21. confirmation

### Class Name
`SDJWTBuilder`

### Function Name
`confirmation`

### Function Description
`Sets the cnf (confirmation) claim in the SD-JWT payload. The confirmation claim binds the credential to the holder's key, enabling Key Binding JWT verification. This is a convenience method equivalent to claim("cnf", cnf).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| cnf | Map&lt;String, Object&gt; | The confirmation claim map | **M** | Typically contains "jwk" with the holder's public key |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.confirmation(cnf);
```

### Function Usage
```java
Map<String, Object> jwk = Map.of("kty", "EC", "crv", "P-256", "x", "...", "y", "...");
Map<String, Object> cnf = Map.of("jwk", jwk);

SDJWTBuilder builder = new SDJWTBuilder().confirmation(cnf);
```

<br>

## 4.22. buildWithStructuredFrame

### Class Name
`SDJWTBuilder`

### Function Name
`buildWithStructuredFrame`

### Function Description
`Processes subject claims according to a DisclosureFrame, adding selectively disclosable claims and plain claims as specified by the frame structure. Claims referenced in the frame's _sd list become selectively disclosable, nested objects are processed recursively, and remaining claims are added as plain claims. Returns this builder for method chaining.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| subjectClaims | Map&lt;String, Object&gt; | The subject claims to process | **M** | Cannot be null |
| disclosureFrame | DisclosureFrame | The frame defining selective disclosure structure | **M** | Cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
SDJWTBuilder builder = builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);
```

### Function Usage
```java
Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("address", Map.of("street", "123 Main St", "city", "Seoul"));

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addNestedFrame("address", new DisclosureFrame().addSdField("street"));

SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .buildWithStructuredFrame(claims, frame);
```

<br>

## 4.23. build

### Class Name
`SDJWTBuilder`

### Function Name
`build`

### Function Description
`Builds the final SD-JWT by computing disclosure digests, constructing the JWT payload, signing it with the provided signer function, and assembling the SDJWT object. The signer function receives the payload JSON string and must return the signed JWT (compact serialization).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| jwtSigner | Function&lt;String, String&gt; | Function that signs the payload JSON and returns a signed JWT | **M** | Cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWT | The built SD-JWT object | **M** | Contains credential JWT and disclosures |

### Function Declaration
```java
SDJWT sdJwt = builder.build(jwtSigner);
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .issuedAtNow()
    .selectivelyDisclosableClaim("name", "John Doe");

SDJWT sdJwt = builder.build(payloadJson -> {
    // Sign the payload and return compact JWT
    return signedJwtString;
});

String serialized = sdJwt.toString();
```

<br>

## 4.24. buildPayload

### Class Name
`SDJWTBuilder`

### Function Name
`buildPayload`

### Function Description
`Builds and returns the SD-JWT payload as a Map without signing. This is useful for inspecting the payload structure before signing or for custom signing workflows.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| Map&lt;String, Object&gt; | The constructed SD-JWT payload map | **M** | Contains claims, _sd array, and optionally _sd_alg |

### Function Declaration
```java
Map<String, Object> payload = builder.buildPayload();
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaim("name", "John Doe")
    .includeHashAlgorithm(true);

Map<String, Object> payload = builder.buildPayload();
// payload contains: {"iss": "did:omn:issuer", "_sd": [...], "_sd_alg": "sha-256"}
```

<br>

## 4.25. getDisclosures

### Class Name
`SDJWTBuilder`

### Function Name
`getDisclosures`

### Function Description
`Returns an unmodifiable list of all Disclosure objects that have been added to this builder. Useful for inspection or external processing of disclosures.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| List&lt;Disclosure&gt; | Unmodifiable list of disclosures | **M** | - |

### Function Declaration
```java
List<Disclosure> disclosures = builder.getDisclosures();
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .selectivelyDisclosableClaim("name", "John Doe")
    .selectivelyDisclosableClaim("age", 30);

List<Disclosure> disclosures = builder.getDisclosures();
// disclosures.size() == 2
```

<br>

## 4.26. getClaims

### Class Name
`SDJWTBuilder`

### Function Name
`getClaims`

### Function Description
`Returns an unmodifiable map of all non-disclosable claims that have been added to this builder.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| Map&lt;String, Object&gt; | Unmodifiable map of plain claims | **M** | - |

### Function Declaration
```java
Map<String, Object> claims = builder.getClaims();
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .verifiableCredentialType("IdentityCredential");

Map<String, Object> claims = builder.getClaims();
// claims: {"iss": "did:omn:issuer", "vct": "IdentityCredential"}
```

<br>

## 4.27. getHashAlgorithm

### Class Name
`SDJWTBuilder`

### Function Name
`getHashAlgorithm`

### Function Description
`Returns the hash algorithm configured for this builder, used for computing disclosure digests.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The hash algorithm identifier | **M** | e.g., "sha-256" |

### Function Declaration
```java
String hashAlgorithm = builder.getHashAlgorithm();
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder("sha-256");
String algo = builder.getHashAlgorithm(); // "sha-256"
```

<br>

# 5. Key Binding API List

## 5.1. KeyBindingJWTBuilder Constructor

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`KeyBindingJWTBuilder`

### Function Description
`Creates a new KeyBindingJWTBuilder instance with the holder's private key. The builder follows a fluent API pattern for constructing Key Binding JWTs. The issued-at time is set to the current time by default.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| holderKey | PrivateKey | The holder's private key for signing the KB-JWT | **M** | Supports EC and RSA keys; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | A new KeyBindingJWTBuilder instance | **M** | iat defaults to current time |

### Function Declaration
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey);
```

### Function Usage
```java
PrivateKey holderKey = // load holder's private key
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey);
```

<br>

## 5.2. audience

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`audience`

### Function Description
`Sets the aud (audience) claim in the Key Binding JWT. This identifies the intended recipient (verifier) of the VP token.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| audience | String | The audience identifier | **M** | Typically the verifier's URL or identifier |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
KeyBindingJWTBuilder builder = builder.audience(audience);
```

### Function Usage
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .audience("https://verifier.example.com");
```

<br>

## 5.3. nonce

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`nonce`

### Function Description
`Sets the nonce claim in the Key Binding JWT. The nonce provides replay protection by ensuring each presentation is unique.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| nonce | String | The nonce value | **M** | Should be unique per presentation request |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
KeyBindingJWTBuilder builder = builder.nonce(nonce);
```

### Function Usage
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .nonce("unique-nonce-value");
```

<br>

## 5.4. issuedAt

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`issuedAt`

### Function Description
`Sets the iat (issued at) claim in the Key Binding JWT to a specific Instant. By default, the current time is used.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuedAt | Instant | The issuance time | **M** | Converted to epoch seconds |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
KeyBindingJWTBuilder builder = builder.issuedAt(issuedAt);
```

### Function Usage
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .issuedAt(Instant.now());
```

<br>

## 5.5. claim

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`claim`

### Function Description
`Adds a custom claim to the Key Binding JWT payload. This is used for adding additional claims such as sd_hash.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| name | String | The claim name | **M** | - |
| value | Object | The claim value | **M** | Any JSON-serializable value |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
KeyBindingJWTBuilder builder = builder.claim(name, value);
```

### Function Usage
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .claim("sd_hash", "base64url-encoded-hash");
```

<br>

## 5.6. x5c

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`x5c`

### Function Description
`Sets the x5c (X.509 certificate chain) parameter in the Key Binding JWT header. When set, the KB-JWT header will include the holder's certificate chain for certificate-based trust verification.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| x5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
KeyBindingJWTBuilder builder = builder.x5c(x5cChain);
```

### Function Usage
```java
List<String> holderX5cChain = List.of(base64HolderLeafCert, base64HolderCACert);

KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .x5c(holderX5cChain);
```

<br>

## 5.7. build

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`build`

### Function Description
`Builds and signs the Key Binding JWT. Determines the signing algorithm automatically based on the key type (ES256 for EC keys, RS256 for RSA keys). The JWT header includes typ: "kb+jwt" and optionally x5c. Returns the compact serialized JWT string.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed Key Binding JWT in compact serialization | **M** | Format: header.payload.signature |

### Function Declaration
```java
String kbJwt = builder.build();
```

### Function Usage
```java
String kbJwt = new KeyBindingJWTBuilder(holderKey)
    .audience("https://verifier.example.com")
    .nonce("nonce-123")
    .claim("sd_hash", sdHash)
    .build();
```

<br>

## 5.8. createKeyBindingJWT (PrivateKey, String, String)

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`createKeyBindingJWT`

### Function Description
`Static convenience method to create a Key Binding JWT with audience and nonce claims. Creates the KB-JWT without an sd_hash claim. This is a simplified factory method.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| holderKey | PrivateKey | The holder's private key | **M** | Supports EC and RSA keys |
| audience | String | The audience claim value | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim value | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed KB-JWT in compact serialization | **M** | - |

### Function Declaration
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(holderKey, audience, nonce);
```

### Function Usage
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, "https://verifier.example.com", "nonce-123"
);
```

<br>

## 5.9. createKeyBindingJWT (PrivateKey, String, String, String)

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`createKeyBindingJWT`

### Function Description
`Static convenience method to create a Key Binding JWT with audience, nonce, and sd_hash claims. The sd_hash is computed as SHA-256 hash of the provided SD-JWT string (Base64URL-encoded).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| holderKey | PrivateKey | The holder's private key | **M** | Supports EC and RSA keys |
| audience | String | The audience claim value | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim value | **M** | For replay protection |
| sdJwtString | String | The SD-JWT string for computing sd_hash | **M** | Hash is computed over this string |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed KB-JWT in compact serialization | **M** | Includes sd_hash claim |

### Function Declaration
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(holderKey, audience, nonce, sdJwtString);
```

### Function Usage
```java
String sdJwtForHash = "eyJhbGci...~WyJzYWx0MSIs...~";
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, "https://verifier.example.com", "nonce-123", sdJwtForHash
);
```

<br>

## 5.10. createKeyBindingJWT (PrivateKey, List, String, String)

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`createKeyBindingJWT`

### Function Description
`Static convenience method to create a Key Binding JWT with the holder's X.509 certificate chain in the header, and audience and nonce claims. Does not include sd_hash.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| holderKey | PrivateKey | The holder's private key | **M** | Supports EC and RSA keys |
| x5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates |
| audience | String | The audience claim value | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim value | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed KB-JWT in compact serialization | **M** | Header includes x5c |

### Function Declaration
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(holderKey, x5cChain, audience, nonce);
```

### Function Usage
```java
List<String> holderX5cChain = List.of(base64HolderLeafCert);
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, holderX5cChain, "https://verifier.example.com", "nonce-123"
);
```

<br>

## 5.11. createKeyBindingJWT (PrivateKey, List, String, String, String)

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`createKeyBindingJWT`

### Function Description
`Static convenience method to create a Key Binding JWT with the holder's X.509 certificate chain in the header, and audience, nonce, and sd_hash claims. The sd_hash is computed as SHA-256 hash of the provided SD-JWT string. This is the most complete KB-JWT creation method.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| holderKey | PrivateKey | The holder's private key | **M** | Supports EC and RSA keys |
| x5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates |
| audience | String | The audience claim value | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim value | **M** | For replay protection |
| sdJwtString | String | The SD-JWT string for computing sd_hash | **M** | Hash is computed over this string |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed KB-JWT in compact serialization | **M** | Header includes x5c; payload includes sd_hash |

### Function Declaration
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(holderKey, x5cChain, audience, nonce, sdJwtString);
```

### Function Usage
```java
List<String> holderX5cChain = List.of(base64HolderLeafCert);
String sdJwtForHash = "eyJhbGci...~WyJzYWx0MSIs...~";

String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, holderX5cChain,
    "https://verifier.example.com", "nonce-123", sdJwtForHash
);
```

<br>

# 6. Interface List

## 6.1. CompactSigner

### Interface Name
`CompactSigner`

### Package
`org.omnione.did.sdjwt.core.oid4vci`

### Interface Description
`A functional interface for external signing operations. Used to delegate signing to external modules such as hardware security modules (HSM), wallet managers, or secure enclaves. The implementation receives a key identifier and hash bytes, and returns the signature bytes.`

### Methods

| Method | Parameters | Return Type | Description |
|--------|------------|-------------|-------------|
| sign | String keyId, byte[] hash | byte[] | Signs the given hash bytes using the key identified by keyId |

### Interface Declaration
```java
@FunctionalInterface
public interface CompactSigner {
    byte[] sign(String keyId, byte[] hash) throws SDJWTException;
}
```

### Interface Usage
```java
CompactSigner signer = (keyId, hash) -> {
    // Delegate to wallet manager or HSM
    return walletManager.sign(keyId, hash);
};

OID4VCIssuer issuer = new OID4VCIssuer(signer, "did:omn:issuer#key1", "Secp256r1");
```

<br>

## 6.2. JWSSigner

### Interface Name
`JWSSigner`

### Package
`org.omnione.did.sdjwt.crypto`

### Interface Description
`An interface for JWS (JSON Web Signature) signing operations. Implementations include ECDSASigner for EC keys and RSASSASigner for RSA keys. The sign method receives the signing input string (header.payload) and returns the signature bytes.`

### Methods

| Method | Parameters | Return Type | Description |
|--------|------------|-------------|-------------|
| sign | String signingInput | byte[] | Signs the JWS signing input and returns signature bytes |

### Interface Declaration
```java
public interface JWSSigner {
    byte[] sign(String signingInput) throws SDJWTException;
}
```

### Interface Usage
```java
JWSSigner signer = new ECDSASigner(ecPrivateKey);
byte[] signature = signer.sign(headerBase64 + "." + payloadBase64);
```

<br>

## 6.3. JWSVerifier

### Interface Name
`JWSVerifier`

### Package
`org.omnione.did.sdjwt.crypto`

### Interface Description
`An interface for JWS (JSON Web Signature) verification operations. Implementations include ECDSAVerifier for EC keys and RSASSAVerifier for RSA keys. The verify method takes a SignedJWT and returns whether the signature is valid.`

### Methods

| Method | Parameters | Return Type | Description |
|--------|------------|-------------|-------------|
| verify | SignedJWT signedJWT | boolean | Verifies the JWS signature and returns true if valid |

### Interface Declaration
```java
public interface JWSVerifier {
    boolean verify(SignedJWT signedJWT) throws SDJWTException;
}
```

### Interface Usage
```java
JWSVerifier verifier = new ECDSAVerifier(ecPublicKey);
SignedJWT signedJWT = SignedJWT.parse(jwtString);
boolean isValid = verifier.verify(signedJWT);
```

<br>

# 7. Data Models

## 7.1. SDJWT

### Class Name
`SDJWT`

### Package
`org.omnione.did.sdjwt.datamodel`

### Class Description
`Represents an SD-JWT (Selective Disclosure JWT) consisting of a credential JWT, zero or more Disclosures, and an optional Key Binding JWT. Provides parsing from string representation and serialization back to the SD-JWT compact format.`

### Properties

| Property | Type | Description | **M/O** | **Notes** |
|----------|------|-------------|---------|-----------|
| credentialJwt | String | The issuer-signed JWT | **M** | Compact JWS format |
| disclosures | List&lt;Disclosure&gt; | The list of disclosures | **M** | May be empty |
| keyBindingJwt | String | The Key Binding JWT | **O** | Present in VP tokens |

### Constructors

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| SDJWT | String credentialJwt, Collection&lt;Disclosure&gt; disclosures | Creates SD-JWT without KB-JWT |
| SDJWT | String credentialJwt, Collection&lt;Disclosure&gt; disclosures, String keyBindingJwt | Creates SD-JWT with KB-JWT |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| getCredentialJwt() | String | Returns the credential JWT |
| getDisclosures() | List&lt;Disclosure&gt; | Returns unmodifiable list of disclosures |
| getKeyBindingJwt() | String | Returns the KB-JWT or null |
| hasKeyBindingJwt() | boolean | Returns true if KB-JWT is present |
| getDisclosureCount() | int | Returns the number of disclosures |
| hasDisclosures() | boolean | Returns true if disclosures exist |
| static parse(String sdJwtString) | SDJWT | Parses an SD-JWT string into an SDJWT object |
| toString() | String | Serializes to SD-JWT compact format |

### String Format
```
<credential-jwt>~<disclosure1>~<disclosure2>~...~<kb-jwt>
```

<br>

## 7.2. Disclosure

### Class Name
`Disclosure`

### Package
`org.omnione.did.sdjwt.datamodel`

### Class Description
`Represents a single disclosure in an SD-JWT. A disclosure is a Base64URL-encoded JSON array containing a salt, an optional claim name (for object properties), and a claim value. The disclosure can be hashed to produce a digest that appears in the _sd array of the JWT payload.`

### Properties

| Property | Type | Description | **M/O** | **Notes** |
|----------|------|-------------|---------|-----------|
| salt | String | Random salt for the disclosure | **M** | Ensures uniqueness |
| claimName | String | The claim name | **O** | Null for array elements |
| claimValue | Object | The claim value | **M** | Any JSON-serializable value |

### Constructors

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| Disclosure | String salt, String claimName, Object claimValue | Creates object property disclosure with specific salt |
| Disclosure | Object claimValue | Creates array element disclosure with random salt |
| Disclosure | String salt, Object claimValue | Creates array element disclosure with specific salt |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| static forObjectProperty(String claimName, Object claimValue) | Disclosure | Factory method with random salt |
| getSalt() | String | Returns the salt value |
| getClaimName() | String | Returns the claim name (null for array elements) |
| getClaimValue() | Object | Returns the claim value |
| isArrayElement() | boolean | Returns true if claimName is null |
| getDisclosure() | String | Returns Base64URL-encoded disclosure string |
| digest() | String | Computes digest with default hash algorithm |
| digest(String hashAlgorithm) | String | Computes digest with specified hash algorithm |
| static parse(String disclosureString) | Disclosure | Parses a Base64URL-encoded disclosure |

### Disclosure Format (decoded)
```json
["salt", "claimName", claimValue]   // Object property
["salt", claimValue]                 // Array element
```

<br>

## 7.3. DisclosureFrame

### Class Name
`DisclosureFrame`

### Package
`org.omnione.did.sdjwt.datamodel`

### Class Description
`Defines which claims in a subject claims map should be selectively disclosable. The frame uses a structure similar to the claims map, with "_sd" arrays listing field names that should be made selectively disclosable. Nested frames support structured selective disclosure for nested objects.`

### Properties

| Property | Type | Description | **M/O** | **Notes** |
|----------|------|-------------|---------|-----------|
| sdFieldNames | List&lt;String&gt; | List of field names to make selectively disclosable | **M** | Referenced by "_sd" key |
| nestedFrames | Map&lt;String, DisclosureFrame&gt; | Nested frames for sub-objects | **M** | Keyed by nested field name |

### Constructors

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| DisclosureFrame | (none) | Creates empty frame |
| DisclosureFrame | List&lt;String&gt; sdFieldNames | Creates frame with initial SD fields |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| addSdField(String fieldName) | DisclosureFrame | Adds a field to selective disclosure list |
| addSdFields(List&lt;String&gt; fieldNames) | DisclosureFrame | Adds multiple fields |
| addNestedFrame(String fieldName, DisclosureFrame frame) | DisclosureFrame | Adds a nested disclosure frame |
| getSdFieldNames() | List&lt;String&gt; | Returns unmodifiable list of SD field names |
| getNestedFrames() | Map&lt;String, DisclosureFrame&gt; | Returns unmodifiable map of nested frames |
| isSdField(String fieldName) | boolean | Checks if field is selectively disclosable |
| hasNestedFrame(String fieldName) | boolean | Checks if field has a nested frame |
| validate(Map&lt;String, Object&gt; claims) | void | Validates frame against claims map |
| static fromMap(Map&lt;String, Object&gt; frameMap) | DisclosureFrame | Creates frame from a Map |
| static fromJson(String jsonString) | DisclosureFrame | Creates frame from JSON string |
| toMap() | Map&lt;String, Object&gt; | Converts frame to Map representation |
| toJson() | String | Converts frame to JSON string |

### Frame Format Example
```json
{
  "_sd": ["name", "age"],
  "address": {
    "_sd": ["street", "zipCode"]
  }
}
```

<br>

## 7.4. SDJWTClaimsSet

### Class Name
`SDJWTClaimsSet`

### Package
`org.omnione.did.sdjwt.core.oid4vp` (inner class of SDJWTVerifier)

### Class Description
`Represents the result of SD-JWT verification. Contains the merged claims set (base JWT claims plus disclosed claims with _sd and _sd_alg removed) and the list of verified disclosures. Provides convenience methods for accessing claims by type.`

### Properties

| Property | Type | Description | **M/O** | **Notes** |
|----------|------|-------------|---------|-----------|
| claims | Map&lt;String, Object&gt; | Unmodifiable map of all verified claims | **M** | Base claims + disclosed claims |
| disclosures | List&lt;Disclosure&gt; | Unmodifiable list of verified disclosures | **M** | - |

### Constructor

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| SDJWTClaimsSet | Map&lt;String, Object&gt; claims, List&lt;Disclosure&gt; disclosures | Creates claims set with merged claims and disclosures |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| getClaims() | Map&lt;String, Object&gt; | Returns all verified claims |
| getDisclosures() | List&lt;Disclosure&gt; | Returns all verified disclosures |
| getClaim(String name) | Object | Returns a specific claim value |
| getStringClaim(String name) | String | Returns claim as String |
| getLongClaim(String name) | Long | Returns claim as Long |
| getBooleanClaim(String name) | Boolean | Returns claim as Boolean |
| getClaimNames() | Set&lt;String&gt; | Returns all claim names |
| hasClaim(String name) | boolean | Checks if a claim exists |

### Usage Example
```java
SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(sdJwtString);

String issuer = claimsSet.getStringClaim("iss");
String name = claimsSet.getStringClaim("name");
Long age = claimsSet.getLongClaim("age");
boolean hasEmail = claimsSet.hasClaim("email");
Set<String> allNames = claimsSet.getClaimNames();
```
