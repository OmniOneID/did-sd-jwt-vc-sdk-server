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
- Date: 2026-11-09
- Version: v3.0.0

| Version | Date       | History                 |
| ------- |------------| ----------------------- |
| v3.0.0  | 2026-02-13 | Initial version         |
| v3.0.0  | 2026-06-19 | Reviewed against the v3.0.0 public API source |
| v3.0.0  | 2026-11-09 | Documented all public APIs and corrected signatures |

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
  - [1.13. issueCredentialWithIssuerSignedClaims (with PublicKey)](#113-issuecredentialwithissuersignedclaims-with-publickey)
  - [1.14. issueCredentialWithIssuerSignedClaims (with JWK)](#114-issuecredentialwithissuersignedclaims-with-jwk)
  - [1.15. issueCredentialWithIssuerSignedClaims (with x5c chain)](#115-issuecredentialwithissuersignedclaims-with-x5c-chain)
  - [1.16. issueCredential (with DisclosureFrame, issuer-signed claims and PublicKey)](#116-issuecredential-with-disclosureframe-issuer-signed-claims-and-publickey)
  - [1.17. issueCredential (with DisclosureFrame, issuer-signed claims and JWK)](#117-issuecredential-with-disclosureframe-issuer-signed-claims-and-jwk)
  - [1.18. issueCredential (with DisclosureFrame, issuer-signed claims and x5c chain)](#118-issuecredential-with-disclosureframe-issuer-signed-claims-and-x5c-chain)
  - [1.19. issueCredential (with PublicKey and DID public key)](#119-issuecredential-with-publickey-and-did-public-key)
  - [1.20. issueCredentialWithIssuerSignedClaims (with PublicKey and DID public key)](#120-issuecredentialwithissuersignedclaims-with-publickey-and-did-public-key)
- [2. OID4VP API List](#2-oid4vp-api-list)
  - [2.1. createVPToken](#21-createvptoken)
  - [2.2. createVPToken (with x5c chain)](#22-createvptoken-with-x5c-chain)
  - [2.3. createVPTokenWithDcqlId](#23-createvptokenwithdcqlid)
  - [2.4. createVPTokenWithDcqlId (with x5c chain)](#24-createvptokenwithdcqlid-with-x5c-chain)
  - [2.5. filterDisclosures](#25-filterdisclosures)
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
  - [3.15. validate (SDJWTValidator)](#315-validate-sdjwtvalidator)
  - [3.16. validateDisclosure (SDJWTValidator)](#316-validatedisclosure-sdjwtvalidator)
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
  - [4.28. SDObjectBuilder Constructor](#428-sdobjectbuilder-constructor)
  - [4.29. putClaim](#429-putclaim)
  - [4.30. putSDClaim](#430-putsdclaim)
  - [4.31. putNestedObject](#431-putnestedobject)
  - [4.32. putDecoyDigest](#432-putdecoydigest)
  - [4.33. putDecoyDigests](#433-putdecoydigests)
  - [4.34. build (SDObjectBuilder)](#434-build-sdobjectbuilder)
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
  - [6.4. ECDSASigner](#64-ecdsasigner)
  - [6.5. ECDSAVerifier](#65-ecdsaverifier)
  - [6.6. RSASSASigner](#66-rsassasigner)
  - [6.7. RSASSAVerifier](#67-rsassaverifier)
- [7. Data Models](#7-data-models)
  - [7.1. SDJWT](#71-sdjwt)
  - [7.2. Disclosure](#72-disclosure)
  - [7.3. DisclosureFrame](#73-disclosureframe)
  - [7.4. SDJWTClaimsSet](#74-sdjwtclaimsset)
  - [7.5. SignedJWT](#75-signedjwt)
  - [7.6. SDJWTValidator.ValidationResult](#76-sdjwtvalidatorvalidationresult)
- [8. Auxiliary Utilities](#8-auxiliary-utilities)
  - [8.1. Base64UrlUtils](#81-base64urlutils)
  - [8.2. HashUtils](#82-hashutils)
  - [8.3. SaltGenerator](#83-saltgenerator)
  - [8.4. SimpleJWTDecoder](#84-simplejwtdecoder)

# 1. OID4VCI API List

## 1.1. OID4VCIssuer Constructor (PrivateKey, String)

### Class Name
`OID4VCIssuer`

### Function Name
`OID4VCIssuer`

### Function Description
`Creates an OID4VCIssuer instance with the issuer's private key and a DID-based key identifier (kid). The issuer identifier (iss) is extracted from the kid by removing the query and fragment parts. Credentials are signed with ES256 for an ECPrivateKey and RS256 for an RSAPrivateKey, and the JWT header contains alg, kid, and typ "dc+sd-jwt-did". Throws SDJWTException if issuerPrivateKey is null or issuerKid is null or empty.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPrivateKey | PrivateKey | The issuer's private key for signing credentials | **M** | ECPrivateKey on P-256 (ES256) or RSAPrivateKey (RS256); other key types fail at issuance |
| issuerKid | String | The issuer's key identifier in DID URL format | **M** | e.g., "did:omn:issuer#assert" |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
public OID4VCIssuer(PrivateKey issuerPrivateKey, String issuerKid)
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
`Creates an OID4VCIssuer instance with a private key and X.509 certificate chain. The JWT header contains alg, x5c, and typ "dc+sd-jwt" instead of kid, so trust is established through the certificate chain. The issuer value becomes the iss claim after any query or fragment part is removed. Throws SDJWTException if an argument is null, issuer is empty, or the chain is empty.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPrivateKey | PrivateKey | The issuer's private key for signing | **M** | ECPrivateKey on P-256 (ES256) or RSAPrivateKey (RS256); must correspond to the first certificate in the chain |
| issuer | String | The issuer identifier for the iss claim | **M** | e.g., "did:omn:issuer" or a URL |
| issuerX5cChain | List&lt;String&gt; | The issuer's X.509 certificate chain | **M** | Base64-encoded DER certificates; cannot be empty |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
public OID4VCIssuer(PrivateKey issuerPrivateKey, String issuer, List<String> issuerX5cChain)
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
`Creates an OID4VCIssuer instance using a CompactSigner interface for external signing operations (e.g., hardware security module or wallet manager). The fragment after "#" in issuerKid is passed to the CompactSigner as the key ID, and the DID part before "?" or "#" becomes the iss claim. The JWT header contains alg, kid (the full issuerKid), and typ "dc+sd-jwt-did".`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| compactSigner | CompactSigner | External signer implementation for signing operations | **M** | Functional interface for custom signing |
| issuerKid | String | The issuer's key identifier in DID URL format | **M** | Must contain "#", e.g., "did:omn:issuer#key1". A null value throws NullPointerException and a value without "#" throws ArrayIndexOutOfBoundsException |
| keyAlgorithm | String | The key algorithm identifier | **M** | "Secp256r1", "P-256", "ES256", "EC" sign with ES256; "Secp256k1", "ES256K" sign with ES256K (case, "-" and "_" ignored). Other values fail at issuance |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
public OID4VCIssuer(CompactSigner compactSigner, String issuerKid, String keyAlgorithm)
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
`Creates an OID4VCIssuer instance using a CompactSigner interface and X.509 certificate chain. When the issuerX5cChain is provided, the JWT header will use x5c instead of kid. The keyId is passed to the CompactSigner unchanged, and the JWT header contains alg, x5c, and typ "dc+sd-jwt". This constructor is suitable for external signing modules with certificate-based trust. Throws SDJWTException if an argument is null or empty or the chain is empty.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| compactSigner | CompactSigner | External signer implementation for signing operations | **M** | Functional interface for custom signing |
| keyId | String | The key identifier for signing operations | **M** | Used internally by the CompactSigner |
| keyAlgorithm | String | The key algorithm identifier | **M** | Same accepted values as in 1.3 |
| issuer | String | The issuer identifier for the iss claim | **M** | e.g., "did:omn:issuer" |
| issuerX5cChain | List&lt;String&gt; | The issuer's X.509 certificate chain | **M** | Base64-encoded DER certificates; cannot be empty |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| OID4VCIssuer | A new OID4VCIssuer instance | **M** | - |

### Function Declaration
```java
public OID4VCIssuer(CompactSigner compactSigner, String keyId, String keyAlgorithm, String issuer, List<String> issuerX5cChain)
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
`Issues an SD-JWT Verifiable Credential where all subject claims are selectively disclosable. The holder's public key is embedded in the cnf (confirmation) claim as a JWK for key binding. The credential includes iss, iat, exp (365 days), and vct claims automatically. The _sd_alg claim is not written, so verifiers use the default sha-256.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | All claims become top-level disclosures; cannot be null |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk. EC keys (P-256, P-384, P-521) give kty, use, crv, x, and y; RSA keys currently give only kty and use. If null, no cnf claim is added |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~<disclosure2>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    PublicKey holderPublicKey) throws SDJWTException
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
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | May contain nested objects. Claims outside the frame are written as plain claims and replace iss, iat, exp, vct, or cnf if they use those names |
| disclosureFrame | DisclosureFrame | Frame specifying which claims are selectively disclosable | **M** | Validated against subjectClaims; cannot be null |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    PublicKey holderPublicKey) throws SDJWTException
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
`Issues an SD-JWT Verifiable Credential with selective disclosure controlled by a disclosure frame provided as a Map. The map is internally converted to a DisclosureFrame object. This is a convenience overload for cases where the frame is constructed from JSON or configuration data. Any SDJWTException thrown during issuance is wrapped with the message "Failed to create disclosure frame from map".`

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
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> disclosureFrameMap,
    PublicKey holderPublicKey) throws SDJWTException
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
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Standard Base64 DER certificates. The first certificate supplies the cnf.jwk key and the chain is copied to cnf.jwk.x5c. If null or empty, no cnf claim is added |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    List<String> holderX5cChain) throws SDJWTException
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
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Standard Base64 DER certificates; if null or empty, no cnf claim is added |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    List<String> holderX5cChain) throws SDJWTException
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
| holderJwk | Map&lt;String, Object&gt; | The holder's public key as a JWK map | **M** | Must be non-empty and contain "kty"; written to cnf.jwk as given |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> holderJwk) throws SDJWTException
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
| holderJwk | Map&lt;String, Object&gt; | The holder's public key as a JWK map | **M** | Must be non-empty and contain "kty"; written to cnf.jwk as given |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> holderJwk) throws SDJWTException
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("address", Map.of("city", "Seoul", "country", "KR"));

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addSdField("age");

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
available. Each overload is described in 1.13 to 1.18 and 1.20.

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

<br>

## 1.13. issueCredentialWithIssuerSignedClaims (with PublicKey)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredentialWithIssuerSignedClaims`

### Function Description
`Issues an SD-JWT Verifiable Credential where every subject claim is a top-level disclosure and every issuer-signed claim is written as a plain claim of the issuer JWT, so it is always visible and covered by the issuer signature (for example, a status reference). The holder's public key is embedded as cnf.jwk. Throws SDJWTException if subjectClaims or issuerSignedClaims is null, an issuer-signed claim name is blank or reserved (iss, iat, exp, nbf, vct, cnf, _sd, _sd_alg), or a name appears in both maps.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | Selectively disclosable subject claims | **M** | Cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk as in 1.5; if null, no cnf claim is added |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    PublicKey holderPublicKey) throws SDJWTException
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = Map.of("name", "John Doe", "age", 30);
Map<String, Object> issuerSigned = Map.of(
    "status", Map.of("status_list", Map.of(
        "idx", 42,
        "uri", "https://issuer.example.com/status-lists/1")));

String sdJwtVC = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential", claims, issuerSigned, holderPublicKey);
```

<br>

## 1.14. issueCredentialWithIssuerSignedClaims (with JWK)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredentialWithIssuerSignedClaims`

### Function Description
`Issues an SD-JWT Verifiable Credential with selectively disclosable subject claims and non-disclosable issuer-signed claims, as in 1.13, with the holder's public key provided directly as a JWK map for cnf.jwk. Throws SDJWTException if holderJwk is null, empty, or has no "kty" field, or if the claim maps fail the checks described in 1.13.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | Selectively disclosable subject claims | **M** | Cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderJwk | Map&lt;String, Object&gt; | The holder's public key as a JWK map | **M** | Must be non-empty and contain "kty"; written to cnf.jwk as given |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    Map<String, Object> holderJwk) throws SDJWTException
```

### Function Usage
```java
Map<String, Object> holderJwk = Map.of(
    "kty", "EC",
    "crv", "P-256",
    "x", "base64url-encoded-x",
    "y", "base64url-encoded-y"
);

String sdJwtVC = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential",
    Map.of("name", "John Doe"),
    Map.of("sub", "did:omn:holder"),
    holderJwk);
```

<br>

## 1.15. issueCredentialWithIssuerSignedClaims (with x5c chain)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredentialWithIssuerSignedClaims`

### Function Description
`Issues an SD-JWT Verifiable Credential with selectively disclosable subject claims and non-disclosable issuer-signed claims, as in 1.13, with holder key binding through an X.509 certificate chain. The public key of the first certificate is written to cnf.jwk together with the chain in cnf.jwk.x5c.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | Selectively disclosable subject claims | **M** | Cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Standard Base64 DER certificates; if null or empty, no cnf claim is added |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    List<String> holderX5cChain) throws SDJWTException
```

### Function Usage
```java
List<String> holderX5cChain = List.of(base64HolderLeafCert, base64HolderCACert);

String sdJwtVC = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential",
    Map.of("name", "John Doe"),
    Map.of("sub", "did:omn:holder"),
    holderX5cChain);
```

<br>

## 1.16. issueCredential (with DisclosureFrame, issuer-signed claims and PublicKey)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with structured selective disclosure controlled by a DisclosureFrame (as in 1.6) and additional non-disclosable issuer-signed claims (as in 1.13). The frame is validated against subjectClaims first, then the issuer-signed claim names are checked. A claim name must not occur in both maps. Throws SDJWTException if a check fails.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The subject claims | **M** | Claims outside the frame are written as plain claims |
| disclosureFrame | DisclosureFrame | Frame specifying which claims are selectively disclosable | **M** | Validated against subjectClaims; cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk as in 1.5 |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> issuerSignedClaims,
    PublicKey holderPublicKey) throws SDJWTException
```

### Function Usage
```java
Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("address", Map.of("street", "123 Main St", "city", "Seoul"));

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addNestedFrame("address", new DisclosureFrame().addSdField("street"));

String sdJwtVC = issuer.issueCredential(
    "IdentityCredential", claims, frame, Map.of("sub", "did:omn:holder"), holderPublicKey);
```

<br>

## 1.17. issueCredential (with DisclosureFrame, issuer-signed claims and JWK)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with a DisclosureFrame and issuer-signed claims as in 1.16, with the holder's public key provided directly as a JWK map for cnf.jwk. The JWK is checked first, then the frame and the issuer-signed claim names.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The subject claims | **M** | Claims outside the frame are written as plain claims |
| disclosureFrame | DisclosureFrame | Frame specifying which claims are selectively disclosable | **M** | Validated against subjectClaims; cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderJwk | Map&lt;String, Object&gt; | The holder's public key as a JWK map | **M** | Must be non-empty and contain "kty" |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> issuerSignedClaims,
    Map<String, Object> holderJwk) throws SDJWTException
```

### Function Usage
```java
DisclosureFrame frame = new DisclosureFrame().addSdField("name");

String sdJwtVC = issuer.issueCredential(
    "IdentityCredential",
    Map.of("name", "John Doe", "nationality", "KR"),
    frame,
    Map.of("sub", "did:omn:holder"),
    holderJwk);
```

<br>

## 1.18. issueCredential (with DisclosureFrame, issuer-signed claims and x5c chain)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential with a DisclosureFrame and issuer-signed claims as in 1.16, with holder key binding through an X.509 certificate chain (cnf.jwk with embedded x5c).`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The subject claims | **M** | Claims outside the frame are written as plain claims |
| disclosureFrame | DisclosureFrame | Frame specifying which claims are selectively disclosable | **M** | Validated against subjectClaims; cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Standard Base64 DER certificates; if null or empty, no cnf claim is added |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> issuerSignedClaims,
    List<String> holderX5cChain) throws SDJWTException
```

### Function Usage
```java
DisclosureFrame frame = new DisclosureFrame().addSdField("name");
List<String> holderX5cChain = List.of(base64HolderLeafCert);

String sdJwtVC = issuer.issueCredential(
    "IdentityCredential",
    Map.of("name", "John Doe", "nationality", "KR"),
    frame,
    Map.of("sub", "did:omn:holder"),
    holderX5cChain);
```

<br>

## 1.19. issueCredential (with PublicKey and DID public key)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredential`

### Function Description
`Issues an SD-JWT Verifiable Credential like 1.5, but takes an additional didPublicKey argument. The didPublicKey value is only checked for null or empty and is not written to the credential. The issuer JWT header always uses kid and typ "dc+sd-jwt-did", even when the issuer was created with an X.509 chain, in which case the kid value is null. The method is declared to throw Exception. Use 1.5 for new code.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | The claims to include in the credential | **M** | All claims become top-level disclosures |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk as in 1.5 |
| didPublicKey | String | A DID public key value | **M** | Must not be null or empty; not used otherwise |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredential(String credentialType, Map<String, Object> subjectClaims, PublicKey holderPublicKey, String didPublicKey) throws Exception
```

### Function Usage
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

String sdJwtVC = issuer.issueCredential(
    "IdentityCredential", Map.of("name", "John Doe"), holderPublicKey, "z-example-did-public-key");
```

<br>

## 1.20. issueCredentialWithIssuerSignedClaims (with PublicKey and DID public key)

### Class Name
`OID4VCIssuer`

### Function Name
`issueCredentialWithIssuerSignedClaims`

### Function Description
`Issues an SD-JWT Verifiable Credential like 1.13, but takes an additional didPublicKey argument. As in 1.19, didPublicKey is only checked for null or empty, the header always uses kid and typ "dc+sd-jwt-did", and the method is declared to throw Exception. Use 1.13 for new code.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| credentialType | String | The verifiable credential type (vct claim) | **M** | e.g., "IdentityCredential" |
| subjectClaims | Map&lt;String, Object&gt; | Selectively disclosable subject claims | **M** | Cannot be null |
| issuerSignedClaims | Map&lt;String, Object&gt; | Non-disclosable claims placed directly in the issuer JWT | **M** | Cannot be null; names cannot be blank, reserved, or present in subjectClaims |
| holderPublicKey | PublicKey | The holder's public key for key binding | **M** | Embedded as cnf.jwk as in 1.5 |
| didPublicKey | String | A DID public key value | **M** | Must not be null or empty; not used otherwise |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The serialized SD-JWT VC string | **M** | Format: `<issuer-jwt>~<disclosure1>~...~` |

### Function Declaration
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    PublicKey holderPublicKey,
    String didPublicKey) throws Exception
```

### Function Usage
```java
String sdJwtVC = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential",
    Map.of("name", "John Doe"),
    Map.of("sub", "did:omn:holder"),
    holderPublicKey,
    "z-example-did-public-key");
```

<br>

# 2. OID4VP API List

## 2.1. createVPToken

### Class Name
`OID4VPHandler`

### Function Name
`createVPToken`

### Function Description
`Creates a Verifiable Presentation (VP) token from an SD-JWT VC by keeping only the disclosures whose claim names match requestedClaims (see 2.5) and appending a Key Binding JWT. The KB-JWT is signed with the holder's private key (ES256 for EC, RS256 for RSA) and contains aud, nonce, iat (current time), and sd_hash, the SHA-256 digest of "<issuer-jwt>~<selected-disclosures>~". This is a static method. Any SDJWTException is rethrown with the message "Failed to create VP token".`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Matched as described in 2.5; null or empty selects no disclosures |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | ECPrivateKey (P-256) or RSAPrivateKey; must correspond to cnf.jwk in the VC |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The VP token string | **M** | Format: `<issuer-jwt>~<selected-disclosures>~<kb-jwt>` |

### Function Declaration
```java
public static String createVPToken(String sdJwtVC,
    Set<String> requestedClaims,
    PrivateKey holderPrivateKey,
    String audience,
    String nonce) throws SDJWTException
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
`Creates a VP token with the holder's X.509 certificate chain included in the Key Binding JWT header (x5c). This allows the verifier to validate the holder's identity through the certificate chain in addition to the key binding. Otherwise identical to 2.1.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | Must correspond to cnf claim in the VC |
| holderX5cChain | List&lt;String&gt; | The holder's X.509 certificate chain | **M** | Base64-encoded DER certificates for the KB-JWT header; null or empty omits x5c |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The VP token string | **M** | Format: `<issuer-jwt>~<selected-disclosures>~<kb-jwt>` |

### Function Declaration
```java
public static String createVPToken(String sdJwtVC,
    Set<String> requestedClaims,
    PrivateKey holderPrivateKey,
    List<String> holderX5cChain,
    String audience,
    String nonce) throws SDJWTException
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
`Creates a VP token wrapped with a DCQL (Digital Credentials Query Language) identifier. The result is a JSON string containing the VP token keyed by the DCQL credential ID. This format is used when responding to DCQL-based presentation requests. This is a static method. The dcqlId is inserted without JSON escaping, so it must not contain quotes or backslashes.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| dcqlId | String | The DCQL credential identifier | **M** | Used as the JSON key; not escaped |
| holderPrivateKey | PrivateKey | The holder's private key for signing KB-JWT | **M** | Must correspond to cnf.jwk in the VC |
| audience | String | The audience claim for the KB-JWT | **M** | Typically the verifier's identifier |
| nonce | String | The nonce claim for the KB-JWT | **M** | For replay protection |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The DCQL-wrapped VP token JSON string | **M** | Format: `{"dcqlId":["<vp-token>"]}` |

### Function Declaration
```java
public static String createVPTokenWithDcqlId(String sdJwtVC,
    Set<String> requestedClaims,
    String dcqlId,
    PrivateKey holderPrivateKey,
    String audience,
    String nonce) throws SDJWTException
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
`Creates a VP token wrapped with a DCQL identifier and includes the holder's X.509 certificate chain in the Key Binding JWT header. Combines DCQL response format with certificate-based holder authentication. The dcqlId is inserted without JSON escaping.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdJwtVC | String | The original SD-JWT VC string | **M** | Must be a valid SD-JWT format |
| requestedClaims | Set&lt;String&gt; | The set of claim names to disclose | **M** | Only matching disclosures are included |
| dcqlId | String | The DCQL credential identifier | **M** | Used as the JSON key; not escaped |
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
public static String createVPTokenWithDcqlId(String sdJwtVC,
    Set<String> requestedClaims,
    String dcqlId,
    PrivateKey holderPrivateKey,
    List<String> holderX5cChain,
    String audience,
    String nonce) throws SDJWTException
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

## 2.5. filterDisclosures

### Class Name
`SelectiveDisclosureProcessor`

### Function Name
`filterDisclosures`

### Function Description
`Returns the disclosures whose claim name matches one of the requested entries. A disclosure matches when its claim name equals an entry, equals the last segment of a dotted path regardless of its parent (array indexes in brackets are removed, so "address.street" and "items[0].name" match "street" and "name"), or matches the entry used as a regular expression in which "*" is replaced by ".*". Array element disclosures, which have no claim name, are never returned, and the parent disclosure of a nested claim is not added automatically. This is a static method used by createVPToken.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| disclosures | List&lt;Disclosure&gt; | The disclosures of the SD-JWT VC | **M** | null or empty returns an empty list |
| requestedClaims | Set&lt;String&gt; | Requested claim names, dotted paths, or "*" patterns | **M** | null or empty returns an empty list |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| List&lt;Disclosure&gt; | The matching disclosures in their original order | **M** | Never null |

### Function Declaration
```java
public static List<Disclosure> filterDisclosures(List<Disclosure> disclosures,
    Set<String> requestedClaims)
```

### Function Usage
```java
SDJWT sdJwt = SDJWT.parse(sdJwtVC);

List<Disclosure> selected = SelectiveDisclosureProcessor.filterDisclosures(
    sdJwt.getDisclosures(), Set.of("name", "address.street"));
```

<br>

# 3. Verification API List

## 3.1. SDJWTVerifier Constructor (PublicKey)

### Class Name
`SDJWTVerifier`

### Function Name
`SDJWTVerifier`

### Function Description
`Creates an SDJWTVerifier with only the issuer's public key. The holder's public key for Key Binding JWT verification will be automatically extracted from the cnf (confirmation) claim in the credential JWT. Default settings: clock skew 60 seconds, max KB-JWT age 5 minutes, exp required, iat/nbf optional, Key Binding JWT optional. Throws IllegalArgumentException if issuerPublicKey is null.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| issuerPublicKey | PublicKey | The issuer's public key for verifying the credential JWT signature | **M** | ECPublicKey on P-256 (ES256) or RSAPublicKey (RS256) |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | A new SDJWTVerifier instance | **M** | - |

### Function Declaration
```java
public SDJWTVerifier(PublicKey issuerPublicKey)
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
| issuerPublicKey | PublicKey | The issuer's public key for verifying the credential JWT signature | **M** | ECPublicKey on P-256 (ES256) or RSAPublicKey (RS256) |
| holderPublicKey | PublicKey | The holder's public key for verifying the KB-JWT signature | **O** | Used instead of cnf; null falls back to cnf.jwk or cnf.x5c |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | A new SDJWTVerifier instance | **M** | - |

### Function Declaration
```java
public SDJWTVerifier(PublicKey issuerPublicKey, PublicKey holderPublicKey)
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
`Verifies an SD-JWT by extracting the issuer's public key from the first certificate in the x5c header parameter. This static method uses the default verifier settings (see 3.1) and is used when the SD-JWT contains an x5c header instead of kid. Each certificate must be within its validity period and signed by the next certificate, and a self-signed last certificate must verify with its own key. Root CA validation is not performed, so the caller must check that the chain is trusted.`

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
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString) throws SDJWTException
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
`Verifies an SD-JWT by extracting the issuer's public key from the x5c header parameter, with Root CA validation against the provided trusted root certificates. The last certificate in the chain must equal a trusted root or be signed by one. A null or empty list skips this check.`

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
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString, List<X509Certificate> trustedRootCerts) throws SDJWTException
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
| expectedAudience | String | The expected audience claim in KB-JWT | **O** | Pass null to skip audience validation |
| expectedNonce | String | The expected nonce claim in KB-JWT | **O** | Pass null to skip nonce validation |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set | **M** | - |

### Function Declaration
```java
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString, String expectedAudience, String expectedNonce) throws SDJWTException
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
| expectedAudience | String | The expected audience claim in KB-JWT | **O** | Pass null to skip audience validation |
| expectedNonce | String | The expected nonce claim in KB-JWT | **O** | Pass null to skip nonce validation |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTClaimsSet | The verified claims set | **M** | - |

### Function Declaration
```java
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString, List<X509Certificate> trustedRootCerts,
    String expectedAudience, String expectedNonce) throws SDJWTException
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
`Sets the clock skew tolerance for time-based validations (exp, iat, nbf). This allows for minor clock differences between the issuer/holder and verifier systems. Default is 60 seconds. Returns this verifier for method chaining. Throws IllegalArgumentException if clockSkew is null or negative.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| clockSkew | Duration | The allowed clock skew duration | **M** | Cannot be null or negative |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTVerifier clockSkew(Duration clockSkew)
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
`Sets the maximum age allowed for Key Binding JWT. The iat claim in KB-JWT must not be older than this duration from the current time. This prevents the use of stale VP tokens. Default is 5 minutes. Returns this verifier for method chaining. Throws IllegalArgumentException if maxAge is null or negative.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| maxAge | Duration | The maximum age duration for KB-JWT | **M** | Cannot be null or negative |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTVerifier | This verifier instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTVerifier maxKeyBindingJwtAge(Duration maxAge)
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
public SDJWTVerifier requireExpiration(boolean require)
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
public SDJWTVerifier requireIssuedAt(boolean require)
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
public SDJWTVerifier requireNotBefore(boolean require)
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
`Sets whether Key Binding JWT is required for verification. If set to true and the SD-JWT does not contain a Key Binding JWT, verification will fail. When false, a Key Binding JWT that is present is still verified. Default is false. Returns this verifier for method chaining.`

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
public SDJWTVerifier requireKeyBinding(boolean require)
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
`Verifies an SD-JWT string. Steps: (1) parse and validate the structure with SDJWTValidator (errors fail, warnings are ignored), (2) verify the credential JWT signature with the issuer's public key, (3) check exp, iat, and nbf with the clock skew, (4) if a Key Binding JWT is present or required, verify its signature with the holder key (constructor, cnf.jwk, or cnf.x5c), its x5c chain if present, the sd_hash claim, and the iat age, and (5) check that every disclosure digest appears in an _sd array or array element of the payload or of another disclosure. KB-JWT aud and nonce are not checked by this overload. The JWT header alg is not compared with the key. Disclosed object-property claims are merged at the top level of the result by claim name. Throws SDJWTException on failure and IllegalArgumentException for unsupported key types.`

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
public SDJWTClaimsSet verify(String sdJwtString) throws SDJWTException
```

### Function Usage
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);

String sdJwtVC = "eyJhbGci...~WyJzYWx0MSIs...~";
SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(sdJwtVC);

String issuer = claimsSet.getStringClaim("iss");
String name = claimsSet.getStringClaim("name");
Map<String, Object> allClaims = claimsSet.getClaims();
boolean hasEmail = claimsSet.hasClaim("email");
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
public SDJWTClaimsSet verify(String sdJwtString, String expectedAudience, String expectedNonce)
    throws SDJWTException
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
Boolean over18 = claimsSet.getBooleanClaim("is_over_18");
Set<String> claimNames = claimsSet.getClaimNames();
```

<br>

## 3.15. validate (SDJWTValidator)

### Class Name
`SDJWTValidator`

### Function Name
`validate`

### Function Description
`Checks the structure of a parsed SD-JWT without verifying any signature and returns a ValidationResult (see 7.6). SDJWTVerifier.verify calls this method first. Errors are recorded when the credential JWT does not have three parts or its header has no alg, when _sd_alg is unsupported or _sd is not an array, when a disclosure has an empty or non-Base64URL salt or an object disclosure has no name, and when the Key Binding JWT does not have three parts or has no alg. Warnings are recorded for a typ other than "dc+sd-jwt", "dc+sd-jwt-did", or "JWT" ("kb+jwt" or "JWT" for the KB-JWT), a missing _sd_alg, duplicate disclosure names, and top-level _sd digests that do not match the disclosures. A null argument returns an invalid result. Throws SDJWTException if the credential JWT header or payload is not valid JSON. SDJWTValidator has only the default constructor.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| sdjwt | SDJWT | The parsed SD-JWT to check | **M** | null gives an invalid result |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTValidator.ValidationResult | Validity flag, errors, warnings, and metadata | **M** | See 7.6 |

### Function Declaration
```java
public ValidationResult validate(SDJWT sdjwt)
```

### Function Usage
```java
SDJWTValidator validator = new SDJWTValidator();
SDJWTValidator.ValidationResult result = validator.validate(SDJWT.parse(sdJwtVC));

if (result.hasErrors()) {
    List<String> errors = result.getErrors();
}
if (result.hasWarnings()) {
    List<String> warnings = result.getWarnings();
}
```

<br>

## 3.16. validateDisclosure (SDJWTValidator)

### Class Name
`SDJWTValidator`

### Function Name
`validateDisclosure`

### Function Description
`Checks a single disclosure: the salt must be non-empty and valid Base64URL, an object property disclosure must have a claim name, and the disclosure string and its sha-256 digest must be computable. The metadata contains disclosureString, disclosureLength, digest, isArrayElement, claimName, and saltLength. A null argument returns an invalid result.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| disclosure | Disclosure | The disclosure to check | **M** | null gives an invalid result |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTValidator.ValidationResult | Validity flag, errors, warnings, and metadata | **M** | See 7.6 |

### Function Declaration
```java
public ValidationResult validateDisclosure(Disclosure disclosure)
```

### Function Usage
```java
SDJWTValidator.ValidationResult result = new SDJWTValidator()
    .validateDisclosure(Disclosure.forObjectProperty("name", "John Doe"));

boolean valid = result.isValid();
String digest = (String) result.getMetadata().get("digest");
```

<br>

# 4. Builder API List

## 4.1. SDJWTBuilder Constructor ()

### Class Name
`SDJWTBuilder`

### Function Name
`SDJWTBuilder`

### Function Description
`Creates a new SDJWTBuilder instance with the default hash algorithm (sha-256). The _sd_alg claim is not written unless includeHashAlgorithm(true) is set. The builder follows a fluent API pattern for constructing SD-JWT credentials with selective disclosure support.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | A new SDJWTBuilder instance | **M** | Default hash algorithm: sha-256 |

### Function Declaration
```java
public SDJWTBuilder()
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
`Creates a new SDJWTBuilder instance with a specified hash algorithm for computing disclosure digests. The value is not validated here; build() and buildPayload() throw SDJWTException for an unsupported algorithm.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| hashAlgorithm | String | The hash algorithm for disclosure digests | **M** | sha-1, sha-256, sha-384, sha-512, sha3-256, sha3-384, sha3-512 |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | A new SDJWTBuilder instance | **M** | - |

### Function Declaration
```java
public SDJWTBuilder(String hashAlgorithm)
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
`Adds a non-disclosable (always visible) claim to the SD-JWT payload. Claims added with this method will be included directly in the JWT payload and cannot be selectively hidden by the holder. A claim with the same name replaces the earlier value, and the names _sd and _sd_alg are rejected at build time. Throws SDJWTException if name is null or empty.`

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
public SDJWTBuilder claim(String name, Object value)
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
public SDJWTBuilder claims(Map<String, Object> claims)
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
`Adds a selectively disclosable claim to the SD-JWT. The claim will be represented as a hash digest in the _sd array, and a corresponding Disclosure will be created immediately with a random 16-byte salt (Base64URL). The holder can choose to reveal or hide this claim during presentation.`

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
public SDJWTBuilder selectivelyDisclosableClaim(String name, Object value)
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
public SDJWTBuilder selectivelyDisclosableClaim(String salt, String name, Object value)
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
public SDJWTBuilder selectivelyDisclosableClaims(Map<String, Object> claims)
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
public SDJWTBuilder disclosure(Disclosure disclosure)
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
`Controls whether the _sd_alg claim is included in the SD-JWT payload. The _sd_alg claim indicates which hash algorithm was used for computing disclosure digests. Default is false. When true, _sd_alg is also written into nested objects created by buildWithStructuredFrame.`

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
public SDJWTBuilder includeHashAlgorithm(boolean include)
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
`Sets the number of decoy (dummy) digests to include in the _sd array. Decoy digests help prevent the verifier from determining the exact number of selectively disclosable claims, enhancing privacy. Decoys are added to the top-level _sd array only.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| count | int | The number of decoy digests to add | **M** | A negative value throws SDJWTException |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTBuilder decoyDigests(int count)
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
public SDJWTBuilder issuer(String issuer)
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
public SDJWTBuilder subject(String subject)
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
public SDJWTBuilder audience(String audience)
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
public SDJWTBuilder issuedAtNow()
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
| issuedAt | Instant | The issuance time | **M** | Converted to epoch seconds; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTBuilder issuedAt(Instant issuedAt)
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
| expirationTime | Instant | The expiration time | **M** | Converted to epoch seconds; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTBuilder expirationTime(Instant expirationTime)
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
| amount | long | The amount of time until expiration | **M** | Not validated; a negative value gives a past exp |
| unit | ChronoUnit | The time unit | **M** | e.g., ChronoUnit.DAYS, ChronoUnit.HOURS |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTBuilder expiresIn(long amount, ChronoUnit unit)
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
| notBefore | Instant | The not-before time | **M** | Converted to epoch seconds; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDJWTBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDJWTBuilder notBefore(Instant notBefore)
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
public SDJWTBuilder jwtId(String jwtId)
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
public SDJWTBuilder verifiableCredentialType(String vct)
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
public SDJWTBuilder confirmation(Map<String, Object> cnf)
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
`Processes subject claims according to a DisclosureFrame. Fields in the frame's _sd list become top-level disclosures. For each nested frame, the nested object stays a plain claim and its listed fields become disclosures whose digests are placed in the nested object's _sd array. Claims not referenced in the frame are added as plain claims. Only one nesting level is applied. Throws SDJWTException if an argument is null, a referenced claim is missing, or a nested claim is not a Map. Returns this builder for method chaining.`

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
public SDJWTBuilder buildWithStructuredFrame(Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame)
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
`Builds the final SD-JWT by computing disclosure digests, constructing the JWT payload, signing it with the provided signer function, and assembling the SDJWT object. The signer function receives the payload JSON string and must return the signed JWT (compact serialization). The returned SDJWT has no Key Binding JWT. Throws SDJWTException if jwtSigner is null or the payload cannot be serialized; exceptions thrown by jwtSigner propagate.`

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
public SDJWT build(Function<String, String> jwtSigner)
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
`Builds and returns the SD-JWT payload as a Map without signing. This is useful for inspecting the payload structure before signing or for custom signing workflows. Nested frames set by buildWithStructuredFrame are not applied, decoy digests are regenerated on each call, and the _sd order is shuffled.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| Map&lt;String, Object&gt; | The constructed SD-JWT payload map | **M** | Contains claims, _sd array, and optionally _sd_alg |

### Function Declaration
```java
public Map<String, Object> buildPayload()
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
`Returns an unmodifiable list of all Disclosure objects that have been added to this builder, including disclosures for nested fields. Useful for inspection or external processing of disclosures.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| List&lt;Disclosure&gt; | Unmodifiable list of disclosures | **M** | - |

### Function Declaration
```java
public List<Disclosure> getDisclosures()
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
public Map<String, Object> getClaims()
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
public String getHashAlgorithm()
```

### Function Usage
```java
SDJWTBuilder builder = new SDJWTBuilder("sha-256");
String algo = builder.getHashAlgorithm(); // "sha-256"
```

<br>

## 4.28. SDObjectBuilder Constructor

### Class Name
`SDObjectBuilder`

### Function Name
`SDObjectBuilder`

### Function Description
`Creates a builder for one JSON object of an SD-JWT payload, holding plain claims, an _sd digest array, and nested objects. SDJWTBuilder uses this class internally; use it directly only when assembling a payload by hand. The no-argument constructor uses sha-256. Throws SDJWTException if hashAlgorithm is not supported.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| hashAlgorithm | String | The hash algorithm for disclosure digests | **O** | Values as in 4.2; omitted in the no-argument constructor (sha-256) |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDObjectBuilder | A new SDObjectBuilder instance | **M** | - |

### Function Declaration
```java
public SDObjectBuilder()
public SDObjectBuilder(String hashAlgorithm)
```

### Function Usage
```java
SDObjectBuilder objectBuilder = new SDObjectBuilder("sha-256");
```

<br>

## 4.29. putClaim

### Class Name
`SDObjectBuilder`

### Function Name
`putClaim`

### Function Description
`Adds a plain claim to the object. A claim with the same name replaces the earlier value. Throws SDJWTException if claimName is null, empty, "_sd", or "_sd_alg".`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| claimName | String | The claim name | **M** | Cannot be null, empty, "_sd", or "_sd_alg" |
| claimValue | Object | The claim value | **M** | Any JSON-serializable value |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDObjectBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDObjectBuilder putClaim(String claimName, Object claimValue)
```

### Function Usage
```java
objectBuilder.putClaim("iss", "did:omn:issuer");
```

<br>

## 4.30. putSDClaim

### Class Name
`SDObjectBuilder`

### Function Name
`putSDClaim`

### Function Description
`Computes the digest of an object property disclosure with this builder's hash algorithm and adds it to the object's _sd array. The disclosure itself is not stored, so the caller must keep it for the SD-JWT. Throws SDJWTException if disclosure is null or is an array element disclosure.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| disclosure | Disclosure | An object property disclosure | **M** | Cannot be null or an array element |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDObjectBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDObjectBuilder putSDClaim(Disclosure disclosure)
```

### Function Usage
```java
Disclosure nameDisclosure = Disclosure.forObjectProperty("name", "John Doe");
objectBuilder.putSDClaim(nameDisclosure);
```

<br>

## 4.31. putNestedObject

### Class Name
`SDObjectBuilder`

### Function Name
`putNestedObject`

### Function Description
`Adds a nested object under fieldName. The nested object is built by a new SDObjectBuilder with the same hash algorithm: entries of nestedClaims whose names match a nested disclosure are left out, the other entries become plain claims, and the digests of nestedDisclosures go into the nested _sd array. A nested object with the same name replaces the earlier one and, at build time, replaces a plain claim with the same name. Throws SDJWTException if fieldName is null, empty, or reserved, if nestedClaims is null, or if a nested disclosure is an array element disclosure.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| fieldName | String | The name of the nested object | **M** | Cannot be null, empty, "_sd", or "_sd_alg" |
| nestedClaims | Map&lt;String, Object&gt; | All claims of the nested object | **M** | Cannot be null |
| nestedDisclosures | List&lt;Disclosure&gt; | Disclosures for the selectively disclosable nested claims | **O** | May be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDObjectBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDObjectBuilder putNestedObject(String fieldName, Map<String, Object> nestedClaims,
    List<Disclosure> nestedDisclosures)
```

### Function Usage
```java
Map<String, Object> address = Map.of("street", "123 Main St", "city", "Seoul");
Disclosure streetDisclosure = Disclosure.forObjectProperty("street", "123 Main St");

objectBuilder.putNestedObject("address", address, List.of(streetDisclosure));
// "address": {"city": "Seoul", "_sd": ["<digest of street>"]}
```

<br>

## 4.32. putDecoyDigest

### Class Name
`SDObjectBuilder`

### Function Name
`putDecoyDigest`

### Function Description
`Adds one decoy digest to the object's _sd array. The digest is computed from a random disclosure that is not returned, so it cannot be disclosed.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDObjectBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDObjectBuilder putDecoyDigest()
```

### Function Usage
```java
objectBuilder.putDecoyDigest();
```

<br>

## 4.33. putDecoyDigests

### Class Name
`SDObjectBuilder`

### Function Name
`putDecoyDigests`

### Function Description
`Adds the given number of decoy digests to the object's _sd array by calling putDecoyDigest repeatedly. Throws SDJWTException if count is negative.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| count | int | The number of decoy digests | **M** | A negative value throws SDJWTException |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| SDObjectBuilder | This builder instance for method chaining | **M** | - |

### Function Declaration
```java
public SDObjectBuilder putDecoyDigests(int count)
```

### Function Usage
```java
objectBuilder.putDecoyDigests(3);
```

<br>

## 4.34. build (SDObjectBuilder)

### Class Name
`SDObjectBuilder`

### Function Name
`build`

### Function Description
`Returns a new map with the plain claims, the nested objects (built recursively with the same flag), a shuffled _sd array when at least one digest exists, and _sd_alg when includeHashAlg is true. build() is the same as build(false). When the flag is true, nested objects also receive _sd_alg.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| includeHashAlg | boolean | Whether to write _sd_alg | **O** | Omitted in build(); default false |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| Map&lt;String, Object&gt; | The object payload | **M** | A new map on each call |

### Function Declaration
```java
public Map<String, Object> build()
public Map<String, Object> build(boolean includeHashAlg)
```

### Function Usage
```java
Disclosure nameDisclosure = Disclosure.forObjectProperty("name", "John Doe");

Map<String, Object> payload = new SDObjectBuilder()
    .putClaim("iss", "did:omn:issuer")
    .putSDClaim(nameDisclosure)
    .putDecoyDigests(2)
    .build(true);
// {"iss": "did:omn:issuer", "_sd": [3 digests], "_sd_alg": "sha-256"}
```

<br>

# 5. Key Binding API List

## 5.1. KeyBindingJWTBuilder Constructor

### Class Name
`KeyBindingJWTBuilder`

### Function Name
`KeyBindingJWTBuilder`

### Function Description
`Creates a new KeyBindingJWTBuilder instance with the holder's private key. The builder follows a fluent API pattern for constructing Key Binding JWTs. The issued-at time defaults to the time the builder is created. The key type is checked in build(): an ECPrivateKey signs with ES256 (P-256) and an RSAPrivateKey with RS256. Throws SDJWTException if holderKey is null.`

### Input Parameters
| Parameter | Type | Description | **M/O** | **Notes** |
|-----------|------|-------------|---------|-----------|
| holderKey | PrivateKey | The holder's private key for signing the KB-JWT | **M** | ECPrivateKey (P-256) or RSAPrivateKey; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| KeyBindingJWTBuilder | A new KeyBindingJWTBuilder instance | **M** | iat defaults to the creation time |

### Function Declaration
```java
public KeyBindingJWTBuilder(PrivateKey holderKey)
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
`Sets the aud (audience) claim in the Key Binding JWT. This identifies the intended recipient (verifier) of the VP token. If null, aud is omitted.`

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
public KeyBindingJWTBuilder audience(String audience)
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
`Sets the nonce claim in the Key Binding JWT. The nonce provides replay protection by ensuring each presentation is unique. If null, nonce is omitted.`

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
public KeyBindingJWTBuilder nonce(String nonce)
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
`Sets the iat (issued at) claim in the Key Binding JWT to a specific Instant. By default, the builder creation time is used. If null, iat is omitted and verifiers reject the KB-JWT.`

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
public KeyBindingJWTBuilder issuedAt(Instant issuedAt)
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
`Adds a custom claim to the Key Binding JWT payload. This is used for adding additional claims such as sd_hash. Custom claims are written last and replace aud, nonce, or iat with the same name.`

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
public KeyBindingJWTBuilder claim(String name, Object value)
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
`Sets the x5c (X.509 certificate chain) parameter in the Key Binding JWT header. When set, the KB-JWT header will include the holder's certificate chain for certificate-based trust verification. A null or empty list omits x5c.`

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
public KeyBindingJWTBuilder x5c(List<String> x5cChain)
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
`Builds and signs the Key Binding JWT. Determines the signing algorithm automatically based on the key type (ES256 for EC keys, RS256 for RSA keys). The JWT header includes typ: "kb+jwt" and optionally x5c. Returns the compact serialized JWT string. Throws SDJWTException for unsupported key types.`

### Input Parameters
None

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed Key Binding JWT in compact serialization | **M** | Format: header.payload.signature |

### Function Declaration
```java
public String build() throws SDJWTException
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
`Static convenience method to create a Key Binding JWT with audience and nonce claims. Creates the KB-JWT without an sd_hash claim. This is a simplified factory method. SDJWTVerifier rejects a KB-JWT without sd_hash, so use 5.9 for presentations verified by this SDK.`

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
public static String createKeyBindingJWT(PrivateKey holderKey, String audience, String nonce)
    throws SDJWTException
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
| sdJwtString | String | The SD-JWT string for computing sd_hash | **M** | Hashed exactly as given, normally `<issuer-jwt>~<disclosures>~`; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed KB-JWT in compact serialization | **M** | Includes sd_hash claim |

### Function Declaration
```java
public static String createKeyBindingJWT(PrivateKey holderKey, String audience, String nonce,
    String sdJwtString) throws SDJWTException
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
`Static convenience method to create a Key Binding JWT with the holder's X.509 certificate chain in the header, and audience and nonce claims. Does not include sd_hash. SDJWTVerifier rejects a KB-JWT without sd_hash, so use 5.11 for presentations verified by this SDK.`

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
public static String createKeyBindingJWT(PrivateKey holderKey, List<String> x5cChain,
    String audience, String nonce) throws SDJWTException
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
| sdJwtString | String | The SD-JWT string for computing sd_hash | **M** | Hashed exactly as given, normally `<issuer-jwt>~<disclosures>~`; cannot be null |

### Output Parameters
| Type | Description | **M/O** | **Notes** |
|------|-------------|---------|-----------|
| String | The signed KB-JWT in compact serialization | **M** | Header includes x5c; payload includes sd_hash |

### Function Declaration
```java
public static String createKeyBindingJWT(PrivateKey holderKey, List<String> x5cChain,
    String audience, String nonce, String sdJwtString) throws SDJWTException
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
`A functional interface for external signing operations. Used to delegate signing to external modules such as hardware security modules (HSM), wallet managers, or secure enclaves. The implementation receives a key identifier and hash bytes, and returns the signature bytes. ECDSASigner passes the 32-byte SHA-256 digest of the JWS signing input. The returned signature may be a 64-byte R||S value, a 65-byte value whose first byte is 0x1f or 0x20 followed by R||S, or a DER-encoded ECDSA signature; other formats cause SDJWTException.`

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
`An interface for JWS (JSON Web Signature) signing operations. Implementations include ECDSASigner for EC keys and RSASSASigner for RSA keys. The sign method receives the signing input string (header.payload) and returns the signature bytes. See 6.4 and 6.6.`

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
`An interface for JWS (JSON Web Signature) verification operations. Implementations include ECDSAVerifier for EC keys and RSASSAVerifier for RSA keys. The verify method takes a SignedJWT and returns whether the signature is valid. See 6.5 and 6.7.`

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

## 6.4. ECDSASigner

### Class Name
`ECDSASigner`

### Package
`org.omnione.did.sdjwt.crypto.impl`

### Class Description
`ECDSASigner implements JWSSigner; see 6.2 JWSSigner for the sign method. It produces ES256 signatures as 64-byte R||S values. With an ECPrivateKey it signs the signing input with SHA256withECDSA, so only P-256 keys are supported. With a CompactSigner it passes the key ID and the SHA-256 digest of the signing input to CompactSigner.sign and converts the returned signature as described in 6.1.`

### Constructors

| Constructor | Description |
|-------------|-------------|
| `public ECDSASigner(ECPrivateKey privateKey)` | Signs with the given EC private key. The key is not checked here; a null or invalid key fails in sign with SDJWTException |
| `public ECDSASigner(CompactSigner compactSigner, String keyId)` | Delegates signing to an external signer. Throws SDJWTException if compactSigner is null or keyId is null or empty |

### Class Declaration
```java
public class ECDSASigner implements JWSSigner {
    public ECDSASigner(ECPrivateKey privateKey)
    public ECDSASigner(CompactSigner compactSigner, String keyId)
    public byte[] sign(String signingInput) throws SDJWTException
}
```

### Class Usage
```java
ECPrivateKey ecPrivateKey = // load a P-256 private key

SignedJWT jwt = new SignedJWT(
    Map.of("alg", "ES256", "typ", "JWT"),
    Map.of("iss", "did:omn:issuer"));
jwt.sign(new ECDSASigner(ecPrivateKey));
String compactJwt = jwt.serialize();
```

<br>

## 6.5. ECDSAVerifier

### Class Name
`ECDSAVerifier`

### Package
`org.omnione.did.sdjwt.crypto.impl`

### Class Description
`ECDSAVerifier implements JWSVerifier; see 6.3 JWSVerifier for the verify method. It verifies the signing input with SHA256withECDSA. A 64-byte R||S signature is converted to DER before verification, and a signature of any other length is passed on as DER. The JWT header alg is not checked. A malformed signature or an invalid key throws SDJWTException instead of returning false.`

### Constructors

| Constructor | Description |
|-------------|-------------|
| `public ECDSAVerifier(ECPublicKey publicKey)` | Verifies with the given EC public key (P-256). The key is not checked here; a null or invalid key fails in verify with SDJWTException |

### Class Declaration
```java
public class ECDSAVerifier implements JWSVerifier {
    public ECDSAVerifier(ECPublicKey publicKey)
    public boolean verify(SignedJWT signedJWT) throws SDJWTException
}
```

### Class Usage
```java
SignedJWT jwt = SignedJWT.parse(compactJwt);
boolean valid = jwt.verify(new ECDSAVerifier(ecPublicKey));
```

<br>

## 6.6. RSASSASigner

### Class Name
`RSASSASigner`

### Package
`org.omnione.did.sdjwt.crypto.impl`

### Class Description
`RSASSASigner implements JWSSigner; see 6.2 JWSSigner for the sign method. It produces RS256 signatures (SHA256withRSA, RSASSA-PKCS1-v1_5) whose length equals the key modulus length in bytes.`

### Constructors

| Constructor | Description |
|-------------|-------------|
| `public RSASSASigner(RSAPrivateKey privateKey)` | Signs with the given RSA private key. The key is not checked here; a null or invalid key fails in sign with SDJWTException |

### Class Declaration
```java
public class RSASSASigner implements JWSSigner {
    public RSASSASigner(RSAPrivateKey privateKey)
    public byte[] sign(String signingInput) throws SDJWTException
}
```

### Class Usage
```java
SignedJWT jwt = new SignedJWT(
    Map.of("alg", "RS256", "typ", "JWT"),
    Map.of("iss", "did:omn:issuer"));
jwt.sign(new RSASSASigner(rsaPrivateKey));
```

<br>

## 6.7. RSASSAVerifier

### Class Name
`RSASSAVerifier`

### Package
`org.omnione.did.sdjwt.crypto.impl`

### Class Description
`RSASSAVerifier implements JWSVerifier; see 6.3 JWSVerifier for the verify method. It verifies RS256 signatures with SHA256withRSA. A signature shorter than the modulus length is left-padded with zeros before verification. The JWT header alg is not checked. Depending on the signature format, a malformed signature returns false or throws SDJWTException.`

### Constructors

| Constructor | Description |
|-------------|-------------|
| `public RSASSAVerifier(RSAPublicKey publicKey)` | Verifies with the given RSA public key. The key is not checked here; a null key fails in verify |

### Class Declaration
```java
public class RSASSAVerifier implements JWSVerifier {
    public RSASSAVerifier(RSAPublicKey publicKey)
    public boolean verify(SignedJWT signedJWT) throws SDJWTException
}
```

### Class Usage
```java
SignedJWT jwt = SignedJWT.parse(compactJwt);
boolean valid = jwt.verify(new RSASSAVerifier(rsaPublicKey));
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
| SDJWT | String credentialJwt, Collection&lt;Disclosure&gt; disclosures | Creates SD-JWT without KB-JWT. Throws SDJWTException if credentialJwt is null or empty |
| SDJWT | String credentialJwt, Collection&lt;Disclosure&gt; disclosures, String keyBindingJwt | Creates SD-JWT with KB-JWT; a null or blank keyBindingJwt is treated as absent |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| getCredentialJwt() | String | Returns the credential JWT |
| getDisclosures() | List&lt;Disclosure&gt; | Returns unmodifiable list of disclosures |
| getKeyBindingJwt() | String | Returns the KB-JWT or null |
| hasKeyBindingJwt() | boolean | Returns true if KB-JWT is present |
| getDisclosureCount() | int | Returns the number of disclosures |
| hasDisclosures() | boolean | Returns true if disclosures exist |
| static parse(String sdJwtString) | SDJWT | Parses an SD-JWT string. Empty components are skipped and a JWT-shaped last component becomes the KB-JWT. Throws SDJWTException for null or empty input, an invalid credential JWT, or an invalid disclosure |
| toString() | String | Serializes to SD-JWT compact format, ending with "~" when there is no KB-JWT. Disclosures are re-encoded with getDisclosure() |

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
| Disclosure | String salt, String claimName, Object claimValue | Creates object property disclosure with specific salt; salt and claimName cannot be null or empty |
| Disclosure | Object claimValue | Creates array element disclosure with random salt |
| Disclosure | String salt, Object claimValue | Creates array element disclosure with specific salt; salt cannot be null or empty |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| static forObjectProperty(String claimName, Object claimValue) | Disclosure | Factory method with random salt |
| getSalt() | String | Returns the salt value |
| getClaimName() | String | Returns the claim name (null for array elements) |
| getClaimValue() | Object | Returns the claim value |
| isArrayElement() | boolean | Returns true if claimName is null |
| getDisclosure() | String | Returns the Base64URL disclosure, re-encoded from salt, name, and value as compact JSON (a parsed disclosure is not returned in its original form) |
| digest() | String | Computes digest with default hash algorithm |
| digest(String hashAlgorithm) | String | Computes the digest with the given algorithm; a parsed disclosure is hashed in its original form. Throws SDJWTException for an unsupported algorithm |
| toArrayElement() | Map&lt;String, Object&gt; | Returns {"...": digest} computed with sha-256 |
| toArrayElement(String hashAlgorithm) | Map&lt;String, Object&gt; | Returns {"...": digest} computed with the given algorithm |
| static parse(String disclosureString) | Disclosure | Parses a Base64URL disclosure with two or three array elements. Throws SDJWTException if it is not a valid disclosure |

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
| addSdField(String fieldName) | DisclosureFrame | Adds a field to the selective disclosure list; duplicates are ignored. Throws SDJWTException if the name is null, empty, or "_sd" |
| addSdFields(List&lt;String&gt; fieldNames) | DisclosureFrame | Adds multiple fields |
| addNestedFrame(String nestedFieldName, DisclosureFrame nestedFrame) | DisclosureFrame | Adds or replaces a nested disclosure frame. Throws SDJWTException if the name is null, empty, or "_sd", or the frame is null |
| getSdFieldNames() | List&lt;String&gt; | Returns unmodifiable list of SD field names |
| getNestedFrames() | Map&lt;String, DisclosureFrame&gt; | Returns unmodifiable map of nested frames |
| isSdField(String fieldName) | boolean | Checks if field is selectively disclosable |
| hasNestedFrame(String fieldName) | boolean | Checks if field has a nested frame |
| getNestedFrame(String fieldName) | DisclosureFrame | Returns the nested frame, or null |
| hasSelectiveDisclosures() | boolean | Returns true if the frame has SD fields or nested frames |
| validate(Map&lt;String, Object&gt; claims) | void | Checks that every referenced claim exists and every nested frame points to a Map. Throws SDJWTException otherwise |
| static fromMap(Map&lt;String, Object&gt; frameMap) | DisclosureFrame | Creates a frame from a Map; "_sd" must be a list of strings and other values must be maps. A null map gives an empty frame |
| static fromJson(String jsonString) | DisclosureFrame | Creates a frame from a JSON string. Throws SDJWTException for null, empty, or invalid JSON |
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
`org.omnione.did.sdjwt.core.oid4vp` (static nested class of SDJWTVerifier; refer to it as SDJWTVerifier.SDJWTClaimsSet)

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
| SDJWTClaimsSet | Map&lt;String, Object&gt; claims, List&lt;Disclosure&gt; disclosures | Creates claims set with merged claims and disclosures; both arguments are copied and cannot be null |

### Key Methods

| Method | Return Type | Description |
|--------|-------------|-------------|
| getClaims() | Map&lt;String, Object&gt; | Returns all verified claims |
| getDisclosures() | List&lt;Disclosure&gt; | Returns all verified disclosures |
| getClaim(String name) | Object | Returns a specific claim value |
| getStringClaim(String name) | String | Returns the claim's toString() value, or null |
| getLongClaim(String name) | Long | Returns the claim as Long if it is a number, otherwise null |
| getBooleanClaim(String name) | Boolean | Returns the claim if it is a Boolean, otherwise null |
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

<br>

## 7.5. SignedJWT

### Class Name
`SignedJWT`

### Package
`org.omnione.did.sdjwt.crypto`

### Class Description
`A compact JWS (header.payload.signature). OID4VCIssuer, KeyBindingJWTBuilder, and SDJWTVerifier use it internally, and JWSVerifier implementations receive it. It can be parsed from a compact string, or built from header and payload maps and signed with a JWSSigner. It does not check the alg header against the signer or verifier.`

### Properties

| Property | Type | Description | **M/O** | **Notes** |
|----------|------|-------------|---------|-----------|
| header | String | The Base64URL-encoded header | **M** | Decoded on demand by getHeader() |
| payload | String | The Base64URL-encoded payload | **M** | Decoded on demand by getJWTClaimsSet() |
| signature | String | The Base64URL-encoded signature | **O** | null for a JWT built from maps until sign() is called |

### Constructors

| Constructor | Description |
|-------------|-------------|
| `public SignedJWT(String header, String payload, String signature)` | Wraps already encoded parts without decoding or validating them |
| `public SignedJWT(Map<String, Object> headerMap, Map<String, Object> payloadMap) throws SDJWTException` | Encodes the maps as Base64URL JSON. Throws SDJWTException if a map cannot be serialized. Call sign() before serialize() |

### Key Methods

| Method | Description |
|--------|-------------|
| `public static SignedJWT parse(String jwtString) throws SDJWTException` | Splits the string on "." and throws SDJWTException unless there are exactly three parts. The parts are not decoded here |
| `public Map<String, Object> getJWTClaimsSet() throws SDJWTException` | Returns the decoded payload JSON as a map. Throws SDJWTException if it cannot be decoded |
| `public Map<String, Object> getHeader() throws SDJWTException` | Returns the decoded header JSON as a map. Throws SDJWTException if it cannot be decoded |
| `public String getSigningInput()` | Returns header + "." + payload |
| `public byte[] getSignatureBytes()` | Returns a copy of the decoded signature, or null if there is no signature |
| `public void sign(JWSSigner signer) throws SDJWTException` | Signs the signing input with the signer and stores the signature |
| `public String serialize()` | Returns the compact JWS. Returns null for a JWT built from maps that has not been signed |
| `public boolean verify(JWSVerifier verifier) throws SDJWTException` | Returns verifier.verify(this) |

### Usage Example
```java
SignedJWT jwt = new SignedJWT(
    Map.of("alg", "ES256", "typ", "JWT"),
    Map.of("iss", "did:omn:issuer", "iat", 1767225600L));
jwt.sign(new ECDSASigner(ecPrivateKey));
String compactJwt = jwt.serialize();

SignedJWT parsed = SignedJWT.parse(compactJwt);
boolean valid = parsed.verify(new ECDSAVerifier(ecPublicKey));
Map<String, Object> claims = parsed.getJWTClaimsSet();
```

<br>

## 7.6. SDJWTValidator.ValidationResult

### Class Name
`SDJWTValidator.ValidationResult`

### Package
`org.omnione.did.sdjwt.core.validator` (static nested class of SDJWTValidator)

### Class Description
`The result returned by SDJWTValidator.validate and SDJWTValidator.validateDisclosure. The lists and the map are copied when the result is created and are returned as unmodifiable views. After validate, the metadata can contain credentialJwtAlgorithm, credentialJwtType, sdHashAlgorithm, sdArraySize, hasIssuer, hasSubject, hasAudience, hasExpiration, hasIssuedAt, validDisclosures, arrayElementDisclosures, objectPropertyDisclosures, uniqueClaimNames, keyBindingJwtAlgorithm, keyBindingJwtHasAudience, keyBindingJwtHasNonce, keyBindingJwtHasIssuedAt, sdArrayDigests, disclosureDigests, digestsMatch, credentialJwtPresent, disclosureCount, and keyBindingJwtPresent.`

### Properties

| Property | Type | Description | **M/O** | **Notes** |
|----------|------|-------------|---------|-----------|
| valid | boolean | true when no error was recorded | **M** | - |
| errors | List&lt;String&gt; | Error messages | **M** | May be empty |
| warnings | List&lt;String&gt; | Warning messages | **M** | May be empty |
| metadata | Map&lt;String, Object&gt; | Values collected during validation | **M** | Keys listed above |

### Constructor

| Constructor | Description |
|-------------|-------------|
| `public ValidationResult(boolean valid, List<String> errors, List<String> warnings, Map<String, Object> metadata)` | Copies the lists and the map. The arguments cannot be null |

### Key Methods

| Method | Description |
|--------|-------------|
| `public boolean isValid()` | Returns the validity flag |
| `public List<String> getErrors()` | Returns the error messages |
| `public List<String> getWarnings()` | Returns the warning messages |
| `public Map<String, Object> getMetadata()` | Returns the metadata |
| `public boolean hasErrors()` | Returns true if at least one error exists |
| `public boolean hasWarnings()` | Returns true if at least one warning exists |

### Usage Example
```java
SDJWTValidator.ValidationResult result = new SDJWTValidator().validate(SDJWT.parse(sdJwtVC));

if (!result.isValid()) {
    throw new IllegalStateException(String.join(", ", result.getErrors()));
}
Object disclosureCount = result.getMetadata().get("disclosureCount");
```

<br>

# 8. Auxiliary Utilities

These are auxiliary classes that support the SDK implementation. When a main API performs the same task, using the main API is recommended. The class methods are static, and Base64UrlUtils, HashUtils, and SaltGenerator cannot be instantiated.

## 8.1. Base64UrlUtils

Package: `org.omnione.did.sdjwt.util`. Encodes without padding and decodes with the URL-safe alphabet.

| Method | Description |
|--------|-------------|
| `public static String encode(byte[] data)` | Encodes bytes as Base64URL without padding. Throws SDJWTException if data is null |
| `public static String encode(String data)` | Encodes the UTF-8 bytes of a string. Throws SDJWTException if data is null |
| `public static byte[] decode(String encoded)` | Decodes a Base64URL string, with or without padding. Throws SDJWTException if encoded is null or invalid |
| `public static String decodeToString(String encoded)` | Decodes a Base64URL string and returns it as UTF-8 text. Throws SDJWTException like decode |
| `public static boolean isValid(String encoded)` | Returns true if the string is non-empty and can be decoded |
| `public static void validate(String encoded)` | Throws SDJWTException if isValid returns false |

## 8.2. HashUtils

Package: `org.omnione.did.sdjwt.util`. Supported algorithms are sha-1, sha-256, sha-384, sha-512, sha3-256, sha3-384, and sha3-512, compared case-insensitively. The constant `DEFAULT_HASH_ALGORITHM` is "sha-256". Digests are Base64URL without padding, computed over the US-ASCII bytes of the input.

| Method | Description |
|--------|-------------|
| `public static String getDefaultHashAlgorithm()` | Returns "sha-256" |
| `public static boolean isSupportedHashAlgorithm(String algorithm)` | Returns true if the algorithm is supported; false for null |
| `public static Set<String> getSupportedAlgorithms()` | Returns the immutable set of supported algorithm names |
| `public static String computeDigest(String input, String algorithm)` | Returns the digest of input. Throws SDJWTException if input is null or the algorithm is not supported |
| `public static String computeDigest(String input)` | Same as computeDigest(input, "sha-256") |
| `public static String[] computeDigests(String[] inputs, String algorithm)` | Returns the digest of each input. Throws SDJWTException if inputs is null |
| `public static String[] computeDigests(String[] inputs)` | Same as computeDigests(inputs, "sha-256") |
| `public static boolean verifyDigest(String input, String expectedDigest, String algorithm)` | Returns true if the digest of input equals expectedDigest. Throws SDJWTException if expectedDigest is null |
| `public static boolean verifyDigest(String input, String expectedDigest)` | Same as verifyDigest with "sha-256" |
| `public static int getHashLength(String algorithm)` | Returns the digest length in bytes. Throws SDJWTException for an unsupported algorithm |
| `public static int getSecurityStrength(String algorithm)` | Returns the security strength in bits (80 for sha-1). Throws SDJWTException for an unsupported algorithm |
| `public static String getRecommendedAlgorithm(int securityLevel)` | Returns sha-1, sha-256, sha-384, or sha-512 for 80, 128, 192, or 256. Throws SDJWTException for other values |
| `public static boolean isSecureAlgorithm(String algorithm)` | Returns true for a supported algorithm other than sha-1 |
| `public static void validateSecureAlgorithm(String algorithm)` | Throws SDJWTException if the algorithm is not supported or is sha-1 |

## 8.3. SaltGenerator

Package: `org.omnione.did.sdjwt.util`. Salts are random bytes from SecureRandom, Base64URL-encoded without padding. The constants `DEFAULT_SALT_LENGTH`, `MIN_SALT_LENGTH`, and `MAX_SALT_LENGTH` are 16, 8, and 64 bytes.

| Method | Description |
|--------|-------------|
| `public static String generate()` | Returns a 16-byte salt |
| `public static String generate(int lengthInBytes)` | Returns a salt of the given length. Throws SDJWTException if the length is below 8 or above 64 |
| `public static String[] generateMultiple(int count)` | Returns count 16-byte salts. Throws SDJWTException if count is negative |
| `public static String[] generateMultiple(int count, int lengthInBytes)` | Returns count salts of the given length. Throws SDJWTException if count is negative or the length is out of range |
| `public static boolean isValid(String salt)` | Returns true if the salt decodes to 8 to 64 bytes |
| `public static void validateSalt(String salt)` | Throws SDJWTException if the salt is null, empty, not Base64URL, or not 8 to 64 bytes long |

## 8.4. SimpleJWTDecoder

Package: `org.omnione.did.sdjwt.util`. Decodes a compact JWT for inspection only. It does not verify the signature, so use SDJWTVerifier or SignedJWT with a JWSVerifier for any trust decision.

| Method | Description |
|--------|-------------|
| `public static SimpleJWT parse(String jwtString)` | Decodes the header and payload JSON. Throws SDJWTException if the string is null, empty, not three parts, or not valid JSON. Invalid Base64URL throws IllegalArgumentException |
| `public static boolean isJWTFormat(String input)` | Returns true if the input has three parts and a decodable header with alg and typ. Throws SDJWTException if the header is not valid JSON |

### SimpleJWTDecoder.SimpleJWT

The decoded result returned by parse.

| Method | Description |
|--------|-------------|
| `public SimpleJWT(JsonNode header, JsonNode payload, String signature)` | Creates a result from decoded parts |
| `public JsonNode getHeader()` | Returns the header JSON |
| `public JsonNode getPayload()` | Returns the payload JSON |
| `public String getSignature()` | Returns the Base64URL signature part as given |
| `public Map<String, Object> getPayloadAsMap()` | Returns the payload converted to a map |
| `public Object getClaim(String claimName)` | Returns the claim as a JsonNode, or null |
| `public String getStringClaim(String claimName)` | Returns the claim as text, or null |
| `public Long getLongClaim(String claimName)` | Returns the claim converted to a long (0 if it cannot be converted), or null if absent |
