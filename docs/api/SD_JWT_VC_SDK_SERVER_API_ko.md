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

- 주제: SD-JWT VC SDK Server API
- 작성: 이수현
- 일자: 2026-11-09
- 버전: v3.0.0

| 버전   | 일자         | 변경 내용                 |
| ------ |------------| ------------------------ |
| v3.0.0 | 2026-02-13 | 초안 작성                |
| v3.0.0 | 2026-06-19 | v3.0.0 공개 API 소스 기준 검토 및 누락 메서드 보완 |
| v3.0.0 | 2026-11-09 | 공개 API 전체 문서화, 시그니처 정정 |


<div style="page-break-after: always;"></div>

# 목차
- [1. OID4VCIssuer](#1-oid4vcissuer)
  - [1.1. OID4VCIssuer (Constructor - PrivateKey, KID)](#11-oid4vcissuer-constructor---privatekey-kid)
  - [1.2. OID4VCIssuer (Constructor - PrivateKey, X5C)](#12-oid4vcissuer-constructor---privatekey-x5c)
  - [1.3. OID4VCIssuer (Constructor - CompactSigner, KID)](#13-oid4vcissuer-constructor---compactsigner-kid)
  - [1.4. OID4VCIssuer (Constructor - CompactSigner, X5C)](#14-oid4vcissuer-constructor---compactsigner-x5c)
  - [1.5. issueCredential (All Selectively Disclosable)](#15-issuecredential-all-selectively-disclosable)
  - [1.6. issueCredential (DisclosureFrame)](#16-issuecredential-disclosureframe)
  - [1.7. issueCredential (Map DisclosureFrame)](#17-issuecredential-map-disclosureframe)
  - [1.8. issueCredential (Holder X5C)](#18-issuecredential-holder-x5c)
  - [1.9. issueCredential (DisclosureFrame, Holder X5C)](#19-issuecredential-disclosureframe-holder-x5c)
  - [1.10. issueCredential (JWK)](#110-issuecredential-jwk)
  - [1.11. issueCredential (DisclosureFrame, JWK)](#111-issuecredential-disclosureframe-jwk)
  - [1.12. Issuer-signed 비공개 Claim](#112-issuer-signed-비공개-claim)
  - [1.13. issueCredentialWithIssuerSignedClaims (PublicKey)](#113-issuecredentialwithissuersignedclaims-publickey)
  - [1.14. issueCredentialWithIssuerSignedClaims (JWK)](#114-issuecredentialwithissuersignedclaims-jwk)
  - [1.15. issueCredentialWithIssuerSignedClaims (Holder X5C)](#115-issuecredentialwithissuersignedclaims-holder-x5c)
  - [1.16. issueCredential (DisclosureFrame, Issuer-signed Claim, PublicKey)](#116-issuecredential-disclosureframe-issuer-signed-claim-publickey)
  - [1.17. issueCredential (DisclosureFrame, Issuer-signed Claim, JWK)](#117-issuecredential-disclosureframe-issuer-signed-claim-jwk)
  - [1.18. issueCredential (DisclosureFrame, Issuer-signed Claim, Holder X5C)](#118-issuecredential-disclosureframe-issuer-signed-claim-holder-x5c)
  - [1.19. issueCredential (PublicKey, DID 공개키)](#119-issuecredential-publickey-did-공개키)
  - [1.20. issueCredentialWithIssuerSignedClaims (PublicKey, DID 공개키)](#120-issuecredentialwithissuersignedclaims-publickey-did-공개키)
- [2. OID4VPHandler](#2-oid4vphandler)
  - [2.1. createVPToken](#21-createvptoken)
  - [2.2. createVPToken (X5C)](#22-createvptoken-x5c)
  - [2.3. createVPTokenWithDcqlId](#23-createvptokenwithdcqlid)
  - [2.4. createVPTokenWithDcqlId (X5C)](#24-createvptokenwithdcqlid-x5c)
  - [2.5. filterDisclosures](#25-filterdisclosures)
- [3. SDJWTVerifier](#3-sdjwtverifier)
  - [3.1. SDJWTVerifier (Constructor - IssuerPublicKey)](#31-sdjwtverifier-constructor---issuerpublickey)
  - [3.2. SDJWTVerifier (Constructor - IssuerPublicKey, HolderPublicKey)](#32-sdjwtverifier-constructor---issuerpublickey-holderpublickey)
  - [3.3. verifyWithX5c](#33-verifywithx5c)
  - [3.4. verifyWithX5c (TrustedRootCerts)](#34-verifywithx5c-trustedrootcerts)
  - [3.5. verifyWithX5c (Audience, Nonce)](#35-verifywithx5c-audience-nonce)
  - [3.6. verifyWithX5c (TrustedRootCerts, Audience, Nonce)](#36-verifywithx5c-trustedrootcerts-audience-nonce)
  - [3.7. clockSkew](#37-clockskew)
  - [3.8. maxKeyBindingJwtAge](#38-maxkeybindingjwtage)
  - [3.9. requireExpiration](#39-requireexpiration)
  - [3.10. requireIssuedAt](#310-requireissuedat)
  - [3.11. requireNotBefore](#311-requirenotbefore)
  - [3.12. requireKeyBinding](#312-requirekeybinding)
  - [3.13. verify](#313-verify)
  - [3.14. verify (Audience, Nonce)](#314-verify-audience-nonce)
  - [3.15. validate (SDJWTValidator)](#315-validate-sdjwtvalidator)
  - [3.16. validateDisclosure (SDJWTValidator)](#316-validatedisclosure-sdjwtvalidator)
- [4. SDJWTBuilder](#4-sdjwtbuilder)
  - [4.1. SDJWTBuilder (Constructor)](#41-sdjwtbuilder-constructor)
  - [4.2. SDJWTBuilder (Constructor - HashAlgorithm)](#42-sdjwtbuilder-constructor---hashalgorithm)
  - [4.3. claim](#43-claim)
  - [4.4. claims](#44-claims)
  - [4.5. selectivelyDisclosableClaim](#45-selectivelydisclosableclaim)
  - [4.6. selectivelyDisclosableClaim (Salt)](#46-selectivelydisclosableclaim-salt)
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
  - [4.28. SDObjectBuilder (Constructor)](#428-sdobjectbuilder-constructor)
  - [4.29. putClaim](#429-putclaim)
  - [4.30. putSDClaim](#430-putsdclaim)
  - [4.31. putNestedObject](#431-putnestedobject)
  - [4.32. putDecoyDigest](#432-putdecoydigest)
  - [4.33. putDecoyDigests](#433-putdecoydigests)
  - [4.34. build (SDObjectBuilder)](#434-build-sdobjectbuilder)
- [5. KeyBindingJWTBuilder](#5-keybindingjwtbuilder)
  - [5.1. KeyBindingJWTBuilder (Constructor)](#51-keybindingjwtbuilder-constructor)
  - [5.2. audience](#52-audience)
  - [5.3. nonce](#53-nonce)
  - [5.4. issuedAt](#54-issuedat)
  - [5.5. claim](#55-claim)
  - [5.6. x5c](#56-x5c)
  - [5.7. build](#57-build)
  - [5.8. createKeyBindingJWT (Static)](#58-createkeybindingjwt-static)
  - [5.9. createKeyBindingJWT (Static, SD Hash)](#59-createkeybindingjwt-static-sd-hash)
  - [5.10. createKeyBindingJWT (Static, X5C)](#510-createkeybindingjwt-static-x5c)
  - [5.11. createKeyBindingJWT (Static, X5C, SD Hash)](#511-createkeybindingjwt-static-x5c-sd-hash)
- [인터페이스 목록](#인터페이스-목록)
  - [CompactSigner](#compactsigner)
  - [JWSSigner](#jwssigner)
  - [JWSVerifier](#jwsverifier)
  - [ECDSASigner](#ecdsasigner)
  - [ECDSAVerifier](#ecdsaverifier)
  - [RSASSASigner](#rsassasigner)
  - [RSASSAVerifier](#rsassaverifier)
- [데이터 모델](#데이터-모델)
  - [SDJWT](#sdjwt)
  - [Disclosure](#disclosure)
  - [DisclosureFrame](#disclosureframe)
  - [SDJWTClaimsSet](#sdjwtclaimsset)
  - [SignedJWT](#signedjwt)
  - [SDJWTValidator.ValidationResult](#sdjwtvalidatorvalidationresult)
- [보조 유틸리티](#보조-유틸리티)
  - [Base64UrlUtils](#base64urlutils)
  - [HashUtils](#hashutils)
  - [SaltGenerator](#saltgenerator)
  - [SimpleJWTDecoder](#simplejwtdecoder)

## 1. OID4VCIssuer

OID4VCIssuer 클래스는 SD-JWT VC(Selective Disclosure JSON Web Token Verifiable Credential) 발급을 위한 클래스이다. OID4VCI(OpenID for Verifiable Credential Issuance) 프로토콜에 따라 발급자가 선택적 공개가 가능한 VC를 생성할 수 있다.

### 1.1. OID4VCIssuer (Constructor - PrivateKey, KID)

### 클래스명
`OID4VCIssuer`

### 함수명
`OID4VCIssuer`

### 함수 설명
`발급자의 개인키와 DID 기반 KID(Key Identifier)로 OID4VCIssuer를 생성한다. iss 클레임은 kid에서 쿼리와 프래그먼트를 제거한 값으로 설정된다. ECPrivateKey는 ES256, RSAPrivateKey는 RS256으로 서명하며, JWT 헤더에는 alg, kid, typ "dc+sd-jwt-did"가 포함된다. issuerPrivateKey가 null이거나 issuerKid가 null 또는 빈 값이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPrivateKey | PrivateKey | 발급자의 서명용 개인키 | M | P-256 ECPrivateKey(ES256) 또는 RSAPrivateKey(RS256), 그 밖의 키 타입은 발급 시 실패 |
| issuerKid | String | 발급자의 Key Identifier (DID URL 형식) | M | 예: "did:omn:issuer#assert" |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| OID4VCIssuer | OID4VCIssuer 인스턴스 | M | |

### 함수 선언부
```java
public OID4VCIssuer(PrivateKey issuerPrivateKey, String issuerKid)
```

### 사용 예시
```java
PrivateKey issuerPrivateKey = ...; // 발급자의 EC 또는 RSA 개인키
String issuerKid = "did:omn:issuer?version=1#assert";

OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);
```

<br>

### 1.2. OID4VCIssuer (Constructor - PrivateKey, X5C)

### 클래스명
`OID4VCIssuer`

### 함수명
`OID4VCIssuer`

### 함수 설명
`발급자의 개인키와 X.509 인증서 체인으로 OID4VCIssuer를 생성한다. JWT 헤더에는 kid 대신 alg, x5c, typ "dc+sd-jwt"가 포함되어 인증서 체인으로 신뢰를 확인한다. issuer 값은 쿼리와 프래그먼트를 제거한 뒤 iss 클레임이 된다. 인자가 null이거나 issuer가 빈 값이거나 체인이 비어 있으면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPrivateKey | PrivateKey | 발급자의 서명용 개인키 | M | P-256 ECPrivateKey(ES256) 또는 RSAPrivateKey(RS256), 체인의 첫 번째 인증서와 대응해야 함 |
| issuer | String | 발급자 식별자 (iss 클레임용) | M | 예: "did:omn:issuer" |
| issuerX5cChain | List\<String\> | 발급자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| OID4VCIssuer | OID4VCIssuer 인스턴스 | M | |

### 함수 선언부
```java
public OID4VCIssuer(PrivateKey issuerPrivateKey, String issuer, List<String> issuerX5cChain)
```

### 사용 예시
```java
PrivateKey issuerPrivateKey = ...;
String issuer = "did:omn:issuer";
List<String> x5cChain = List.of(
    "MIIB...", // 엔드 엔티티 인증서
    "MIIC..."  // 루트 CA 인증서
);

OID4VCIssuer vcIssuer = new OID4VCIssuer(issuerPrivateKey, issuer, x5cChain);
```

<br>

### 1.3. OID4VCIssuer (Constructor - CompactSigner, KID)

### 클래스명
`OID4VCIssuer`

### 함수명
`OID4VCIssuer`

### 함수 설명
`CompactSigner를 이용하여 OID4VCIssuer를 생성한다. 외부 서명 모듈(예: HSM, WalletManager)을 활용할 수 있다. issuerKid의 "#" 뒤 프래그먼트가 키 ID로 CompactSigner에 전달되고, "?"나 "#" 앞의 DID가 iss 클레임이 된다. JWT 헤더에는 alg, kid(issuerKid 전체), typ "dc+sd-jwt-did"가 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| compactSigner | CompactSigner | 외부 서명 인터페이스 | M | |
| issuerKid | String | 발급자의 Key Identifier (DID URL 형식) | M | "#" 포함 필수, 예: "did:omn:issuer#key1". null이면 NullPointerException, "#"가 없으면 ArrayIndexOutOfBoundsException 발생 |
| keyAlgorithm | String | 키 알고리즘 | M | "Secp256r1", "P-256", "ES256", "EC"는 ES256, "Secp256k1", "ES256K"는 ES256K로 서명(대소문자, "-", "_" 무시). 그 밖의 값은 발급 시 실패 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| OID4VCIssuer | OID4VCIssuer 인스턴스 | M | |

### 함수 선언부
```java
public OID4VCIssuer(CompactSigner compactSigner, String issuerKid, String keyAlgorithm)
```

### 사용 예시
```java
CompactSigner compactSigner = (keyId, hash) -> {
    // 외부 서명 모듈을 통한 서명 수행
    return walletManager.sign(keyId, hash);
};
String issuerKid = "did:omn:issuer#assert";
String keyAlgorithm = "Secp256r1";

OID4VCIssuer issuer = new OID4VCIssuer(compactSigner, issuerKid, keyAlgorithm);
```

<br>

### 1.4. OID4VCIssuer (Constructor - CompactSigner, X5C)

### 클래스명
`OID4VCIssuer`

### 함수명
`OID4VCIssuer`

### 함수 설명
`CompactSigner와 X.509 인증서 체인으로 OID4VCIssuer를 생성한다. keyId는 그대로 CompactSigner에 전달되고, JWT 헤더에는 alg, x5c, typ "dc+sd-jwt"가 포함된다. 인증서 기반 신뢰를 사용하는 외부 서명 모듈에 적합하다. 인자가 null 또는 빈 값이거나 체인이 비어 있으면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| compactSigner | CompactSigner | 외부 서명 인터페이스 | M | |
| keyId | String | 서명 작업용 키 식별자 | M | |
| keyAlgorithm | String | 키 알고리즘 | M | 1.3과 같은 값 허용 |
| issuer | String | 발급자 식별자 (iss 클레임용) | M | |
| issuerX5cChain | List\<String\> | 발급자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| OID4VCIssuer | OID4VCIssuer 인스턴스 | M | |

### 함수 선언부
```java
public OID4VCIssuer(CompactSigner compactSigner, String keyId, String keyAlgorithm, String issuer, List<String> issuerX5cChain)
```

### 사용 예시
```java
CompactSigner compactSigner = (keyId, hash) -> {
    return walletManager.sign(keyId, hash);
};
String keyId = "key-1";
String keyAlgorithm = "Secp256r1";
String issuer = "did:omn:issuer";
List<String> x5cChain = List.of("MIIB...", "MIIC...");

OID4VCIssuer vcIssuer = new OID4VCIssuer(compactSigner, keyId, keyAlgorithm, issuer, x5cChain);
```

<br>

### 1.5. issueCredential (All Selectively Disclosable)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`모든 클레임을 선택적 공개 가능하게 설정하여 VC를 발급한다. subjectClaims에 포함된 모든 클레임이 Disclosure로 처리된다. 보유자 공개키는 키 바인딩을 위해 cnf.jwk로 포함되며, iss, iat, exp(365일), vct 클레임이 자동으로 추가된다. _sd_alg 클레임은 쓰지 않으므로 검증자는 기본값 sha-256을 사용한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 모든 클레임이 최상위 Disclosure가 됨, null 불가 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | cnf.jwk에 포함됨. EC 키(P-256, P-384, P-521)는 kty, use, crv, x, y가 기록되고 RSA 키는 현재 kty, use만 기록됨. null이면 cnf 클레임을 추가하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~<disclosure2>~...~` |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    PublicKey holderPublicKey) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("address", "Seoul, Korea");

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, holderPublicKey);
// 결과: eyJhbG...~WyJzYWx0...~WyJzYWx0...~WyJzYWx0...~
```

<br>

### 1.6. issueCredential (DisclosureFrame)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`DisclosureFrame을 사용하여 구조화된 선택적 공개로 VC를 발급한다. DisclosureFrame에서 지정한 클레임만 선택적 공개 대상이 되며 중첩 객체 구조를 지원한다. 프레임에서 참조하지 않은 클레임은 일반(비공개 불가) 클레임으로 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 중첩 객체 포함 가능. 프레임에 없는 클레임은 일반 클레임으로 기록되며, iss, iat, exp, vct, cnf와 이름이 같으면 해당 값을 대체함 |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | subjectClaims 기준으로 검증, null 불가 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    PublicKey holderPublicKey) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("email", "john@example.com");

// name과 age만 선택적 공개 대상으로 지정
DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addSdField("age");

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, frame, holderPublicKey);
```

<br>

### 1.7. issueCredential (Map DisclosureFrame)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`Map 기반 DisclosureFrame으로 VC를 발급한다. Map에서 내부적으로 DisclosureFrame 객체를 생성하여 처리한다. JSON이나 설정 데이터로 프레임을 만드는 경우에 쓰는 편의 오버로드이다. 발급 중 발생한 SDJWTException은 "Failed to create disclosure frame from map" 메시지로 감싸서 다시 던진다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | |
| disclosureFrameMap | Map\<String, Object\> | Map 형식의 DisclosureFrame | M | `_sd` 키에 선택적 공개 클레임 목록 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> disclosureFrameMap,
    PublicKey holderPublicKey) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);

Map<String, Object> frameMap = Map.of(
    "_sd", List.of("name", "age")
);

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, frameMap, holderPublicKey);
```

<br>

### 1.8. issueCredential (Holder X5C)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`보유자의 X.509 인증서 체인으로 키 바인딩하여 VC를 발급한다(x5c를 포함한 cnf.jwk). 모든 클레임이 선택적 공개 대상이 되며, 보유자 공개키는 체인의 첫 번째 인증서에서 추출한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 모든 클레임이 선택적 공개 대상 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | 표준 Base64 DER 인증서 리스트. 첫 번째 인증서의 키가 cnf.jwk에 쓰이고 체인은 cnf.jwk.x5c에 복사됨. null이거나 비어 있으면 cnf 클레임을 추가하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    List<String> holderX5cChain) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);

List<String> holderX5c = List.of("MIIB...", "MIIC...");

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, holderX5c);
```

<br>

### 1.9. issueCredential (DisclosureFrame, Holder X5C)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`DisclosureFrame과 보유자의 X.509 인증서 체인을 사용하여 VC를 발급한다. DisclosureFrame이 선택적 공개 대상을 정하고, 보유자의 인증서 체인은 cnf.jwk.x5c에 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | subjectClaims 기준으로 검증 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | 표준 Base64 DER 인증서 리스트, null이거나 비어 있으면 cnf 클레임을 추가하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    List<String> holderX5cChain) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);
claims.put("email", "john@example.com");

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addSdField("age");

List<String> holderX5c = List.of("MIIB...", "MIIC...");

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, frame, holderX5c);
```

<br>

### 1.10. issueCredential (JWK)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`보유자의 JWK(JSON Web Key)로 키 바인딩하여 VC를 발급한다. cnf 클레임에 보유자의 JWK가 포함된다. 모든 클레임이 선택적 공개 대상이 된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 모든 클레임이 선택적 공개 대상 |
| holderJwk | Map\<String, Object\> | 보유자의 공개키 (JWK 형식) | M | 비어 있지 않고 "kty"를 포함해야 함, cnf.jwk에 그대로 기록 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> holderJwk) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("age", 30);

Map<String, Object> holderJwk = Map.of(
    "kty", "EC",
    "crv", "P-256",
    "x", "base64url-encoded-x",
    "y", "base64url-encoded-y"
);

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, holderJwk);
```

<br>

### 1.11. issueCredential (DisclosureFrame, JWK)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`구조화된 DisclosureFrame과 보유자의 JWK(JSON Web Key)로 키 바인딩하여 VC를 발급한다. cnf 클레임에 보유자의 JWK가 포함된다. DisclosureFrame에 따라 선택적 공개 대상이 결정된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | subjectClaims 구조와 일치해야 함 |
| holderJwk | Map\<String, Object\> | 보유자의 공개키 (JWK 형식) | M | 비어 있지 않고 "kty"를 포함해야 함, cnf.jwk에 그대로 기록 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> holderJwk) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, issuerKid);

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

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, frame, holderJwk);
```

<br>

### 1.12. Issuer-signed 비공개 Claim

`issueCredentialWithIssuerSignedClaims`는 지정한 Claim을 issuer-signed JWT에
직접 포함하고 `subjectClaims`는 선택 공개 대상으로 유지합니다.
`DisclosureFrame`을 함께 받는 `issueCredential` 오버로드도 제공되며
PublicKey, Holder JWK, Holder X.509 바인딩 방식을 지원합니다.
각 오버로드는 1.13~1.18과 1.20에서 설명합니다.

```java
Map<String, Object> status = Map.of(
    "status_list", Map.of(
        "idx", 42,
        "uri", "https://issuer.example.com/status-lists/1"));

String credential = issuer.issueCredentialWithIssuerSignedClaims(
    credentialType, subjectClaims, Map.of("status", status), holderJwk);
```

Claim 이름은 비어 있을 수 없고 subject Map과 issuer-signed Map에 중복될 수
없습니다. `iss`, `iat`, `exp`, `nbf`, `vct`, `cnf`, `_sd`, `_sd_alg` 예약
Claim도 사용할 수 없습니다. 이를 통해 `status` 같은 프로토콜 Claim을
Disclosure 없이 검증할 수 있습니다.

<br>

### 1.13. issueCredentialWithIssuerSignedClaims (PublicKey)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredentialWithIssuerSignedClaims`

### 함수 설명
`subject 클레임은 모두 최상위 Disclosure로, issuer-signed 클레임은 발급자 JWT의 일반 클레임으로 기록하여 VC를 발급한다. issuer-signed 클레임은 항상 보이고 발급자 서명으로 보호되므로 상태 참조 같은 값에 적합하다. 보유자 공개키는 cnf.jwk로 포함된다. subjectClaims나 issuerSignedClaims가 null이거나, issuer-signed 클레임 이름이 비어 있거나 예약어(iss, iat, exp, nbf, vct, cnf, _sd, _sd_alg)이거나, 두 Map에 같은 이름이 있으면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | 선택적 공개 대상 subject 클레임 | M | null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | 1.5와 같이 cnf.jwk에 포함, null이면 cnf 클레임을 추가하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    PublicKey holderPublicKey) throws SDJWTException
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

Map<String, Object> claims = Map.of("name", "John Doe", "age", 30);
Map<String, Object> issuerSigned = Map.of(
    "status", Map.of("status_list", Map.of(
        "idx", 42,
        "uri", "https://issuer.example.com/status-lists/1")));

String sdJwtVc = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential", claims, issuerSigned, holderPublicKey);
```

<br>

### 1.14. issueCredentialWithIssuerSignedClaims (JWK)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredentialWithIssuerSignedClaims`

### 함수 설명
`1.13과 같이 선택적 공개 subject 클레임과 비공개 불가 issuer-signed 클레임으로 VC를 발급하되, 보유자 공개키를 JWK Map으로 직접 받아 cnf.jwk에 넣는다. holderJwk가 null이거나 비어 있거나 "kty" 필드가 없으면, 또는 클레임 Map이 1.13의 검사를 통과하지 못하면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | 선택적 공개 대상 subject 클레임 | M | null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderJwk | Map\<String, Object\> | 보유자의 공개키 (JWK 형식) | M | 비어 있지 않고 "kty"를 포함해야 함, cnf.jwk에 그대로 기록 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    Map<String, Object> holderJwk) throws SDJWTException
```

### 사용 예시
```java
Map<String, Object> holderJwk = Map.of(
    "kty", "EC",
    "crv", "P-256",
    "x", "base64url-encoded-x",
    "y", "base64url-encoded-y"
);

String sdJwtVc = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential",
    Map.of("name", "John Doe"),
    Map.of("sub", "did:omn:holder"),
    holderJwk);
```

<br>

### 1.15. issueCredentialWithIssuerSignedClaims (Holder X5C)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredentialWithIssuerSignedClaims`

### 함수 설명
`1.13과 같이 선택적 공개 subject 클레임과 비공개 불가 issuer-signed 클레임으로 VC를 발급하되, 보유자의 X.509 인증서 체인으로 키 바인딩한다. 첫 번째 인증서의 공개키가 cnf.jwk에 기록되고 체인은 cnf.jwk.x5c에 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | 선택적 공개 대상 subject 클레임 | M | null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | 표준 Base64 DER 인증서 리스트, null이거나 비어 있으면 cnf 클레임을 추가하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    List<String> holderX5cChain) throws SDJWTException
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...", "MIIC...");

String sdJwtVc = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential",
    Map.of("name", "John Doe"),
    Map.of("sub", "did:omn:holder"),
    holderX5c);
```

<br>

### 1.16. issueCredential (DisclosureFrame, Issuer-signed Claim, PublicKey)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`DisclosureFrame에 따른 구조화된 선택적 공개(1.6)와 비공개 불가 issuer-signed 클레임(1.13)을 함께 사용하여 VC를 발급한다. 먼저 프레임을 subjectClaims 기준으로 검증한 뒤 issuer-signed 클레임 이름을 검사한다. 같은 클레임 이름이 두 Map에 있으면 안 된다. 검사에 실패하면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | subject 클레임 | M | 프레임에 없는 클레임은 일반 클레임으로 기록 |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | subjectClaims 기준으로 검증, null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | 1.5와 같이 cnf.jwk에 포함 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> issuerSignedClaims,
    PublicKey holderPublicKey) throws SDJWTException
```

### 사용 예시
```java
Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("address", Map.of("street", "123 Main St", "city", "Seoul"));

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addNestedFrame("address", new DisclosureFrame().addSdField("street"));

String sdJwtVc = issuer.issueCredential(
    "IdentityCredential", claims, frame, Map.of("sub", "did:omn:holder"), holderPublicKey);
```

<br>

### 1.17. issueCredential (DisclosureFrame, Issuer-signed Claim, JWK)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`1.16과 같이 DisclosureFrame과 issuer-signed 클레임으로 VC를 발급하되, 보유자 공개키를 JWK Map으로 직접 받아 cnf.jwk에 넣는다. JWK를 먼저 검사한 뒤 프레임과 issuer-signed 클레임 이름을 검사한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | subject 클레임 | M | 프레임에 없는 클레임은 일반 클레임으로 기록 |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | subjectClaims 기준으로 검증, null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderJwk | Map\<String, Object\> | 보유자의 공개키 (JWK 형식) | M | 비어 있지 않고 "kty"를 포함해야 함 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> issuerSignedClaims,
    Map<String, Object> holderJwk) throws SDJWTException
```

### 사용 예시
```java
DisclosureFrame frame = new DisclosureFrame().addSdField("name");

String sdJwtVc = issuer.issueCredential(
    "IdentityCredential",
    Map.of("name", "John Doe", "nationality", "KR"),
    frame,
    Map.of("sub", "did:omn:holder"),
    holderJwk);
```

<br>

### 1.18. issueCredential (DisclosureFrame, Issuer-signed Claim, Holder X5C)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`1.16과 같이 DisclosureFrame과 issuer-signed 클레임으로 VC를 발급하되, 보유자의 X.509 인증서 체인으로 키 바인딩한다(x5c를 포함한 cnf.jwk).`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | subject 클레임 | M | 프레임에 없는 클레임은 일반 클레임으로 기록 |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | subjectClaims 기준으로 검증, null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | 표준 Base64 DER 인증서 리스트, null이거나 비어 있으면 cnf 클레임을 추가하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredential(String credentialType,
    Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame,
    Map<String, Object> issuerSignedClaims,
    List<String> holderX5cChain) throws SDJWTException
```

### 사용 예시
```java
DisclosureFrame frame = new DisclosureFrame().addSdField("name");
List<String> holderX5c = List.of("MIIB...");

String sdJwtVc = issuer.issueCredential(
    "IdentityCredential",
    Map.of("name", "John Doe", "nationality", "KR"),
    frame,
    Map.of("sub", "did:omn:holder"),
    holderX5c);
```

<br>

### 1.19. issueCredential (PublicKey, DID 공개키)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredential`

### 함수 설명
`1.5와 같이 VC를 발급하지만 didPublicKey 인자를 추가로 받는다. didPublicKey는 null 또는 빈 값인지만 검사하며 크리덴셜에 기록되지 않는다. 발급자 JWT 헤더는 발급자를 X.509 체인으로 생성한 경우에도 항상 kid와 typ "dc+sd-jwt-did"를 사용하며, 이때 kid 값은 null이 된다. 선언상 Exception을 던진다. 새 코드에서는 1.5를 사용한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 모든 클레임이 최상위 Disclosure가 됨 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | 1.5와 같이 cnf.jwk에 포함 |
| didPublicKey | String | DID 공개키 값 | M | null 또는 빈 값 불가, 그 밖에는 사용하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredential(String credentialType, Map<String, Object> subjectClaims, PublicKey holderPublicKey, String didPublicKey) throws Exception
```

### 사용 예시
```java
OID4VCIssuer issuer = new OID4VCIssuer(issuerPrivateKey, "did:omn:issuer#assert");

String sdJwtVc = issuer.issueCredential(
    "IdentityCredential", Map.of("name", "John Doe"), holderPublicKey, "z-example-did-public-key");
```

<br>

### 1.20. issueCredentialWithIssuerSignedClaims (PublicKey, DID 공개키)

### 클래스명
`OID4VCIssuer`

### 함수명
`issueCredentialWithIssuerSignedClaims`

### 함수 설명
`1.13과 같이 VC를 발급하지만 didPublicKey 인자를 추가로 받는다. 1.19와 마찬가지로 didPublicKey는 null 또는 빈 값인지만 검사하고, 헤더는 항상 kid와 typ "dc+sd-jwt-did"를 사용하며, 선언상 Exception을 던진다. 새 코드에서는 1.13을 사용한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | 선택적 공개 대상 subject 클레임 | M | null 불가 |
| issuerSignedClaims | Map\<String, Object\> | 발급자 JWT에 직접 들어가는 비공개 불가 클레임 | M | null 불가, 이름은 빈 값·예약어·subjectClaims와 중복 불가 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | 1.5와 같이 cnf.jwk에 포함 |
| didPublicKey | String | DID 공개키 값 | M | null 또는 빈 값 불가, 그 밖에는 사용하지 않음 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 SD-JWT VC 문자열 | M | 형식: `<issuer-jwt>~<disclosure1>~...~` |

### 함수 선언부
```java
public String issueCredentialWithIssuerSignedClaims(String credentialType,
    Map<String, Object> subjectClaims,
    Map<String, Object> issuerSignedClaims,
    PublicKey holderPublicKey,
    String didPublicKey) throws Exception
```

### 사용 예시
```java
String sdJwtVc = issuer.issueCredentialWithIssuerSignedClaims(
    "IdentityCredential",
    Map.of("name", "John Doe"),
    Map.of("sub", "did:omn:holder"),
    holderPublicKey,
    "z-example-did-public-key");
```

<br>

## 2. OID4VPHandler

OID4VPHandler 클래스는 OID4VP(OpenID for Verifiable Presentations) 프로토콜에 따라 VP(Verifiable Presentation) 토큰을 생성하는 클래스이다. SD-JWT VC에서 요청된 클레임만 선택적으로 공개하여 VP 토큰을 생성한다.

### 2.1. createVPToken

### 클래스명
`OID4VPHandler`

### 함수명
`createVPToken`

### 함수 설명
`SD-JWT VC에서 클레임 이름이 requestedClaims와 일치하는 Disclosure만 남기고(2.5 참조) Key Binding JWT를 붙여 VP 토큰을 생성한다. KB-JWT는 보유자의 개인키(EC는 ES256, RSA는 RS256)로 서명하며 aud, nonce, iat(현재 시각), sd_hash("<issuer-jwt>~<선택된 disclosure>~"의 SHA-256 다이제스트)를 포함한다. static 메서드이다. 발생한 SDJWTException은 "Failed to create VP token" 메시지로 감싸서 다시 던진다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | 발급받은 원본 VC |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | 2.5의 규칙으로 일치 여부 판단, null이거나 비어 있으면 Disclosure를 선택하지 않음 |
| holderPrivateKey | PrivateKey | 보유자의 개인키 | M | KB-JWT 서명용 ECPrivateKey(P-256) 또는 RSAPrivateKey, VC의 cnf.jwk와 대응해야 함 |
| audience | String | 검증자 식별자 (aud 클레임) | M | |
| nonce | String | 논스 값 | M | 재전송 방지용 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | VP 토큰 문자열 | M | 형식: `<issuer-jwt>~<disclosure>~...~<kb-jwt>` |

### 함수 선언부
```java
public static String createVPToken(String sdJwtVC,
    Set<String> requestedClaims,
    PrivateKey holderPrivateKey,
    String audience,
    String nonce) throws SDJWTException
```

### 사용 예시
```java
String sdJwtVC = "eyJhbG...~WyJzYWx0...~WyJzYWx0...~";

Set<String> requestedClaims = Set.of("name", "age");

String vpToken = OID4VPHandler.createVPToken(
    sdJwtVC,
    requestedClaims,
    holderPrivateKey,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 2.2. createVPToken (X5C)

### 클래스명
`OID4VPHandler`

### 함수명
`createVPToken`

### 함수 설명
`보유자의 X.509 인증서 체인을 Key Binding JWT 헤더(x5c)에 포함하여 VP 토큰을 생성한다. 검증자는 키 바인딩과 함께 인증서 체인으로 보유자 신원을 확인할 수 있다. 그 밖의 동작은 2.1과 같다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | 발급받은 원본 VC |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| holderPrivateKey | PrivateKey | 보유자의 개인키 | M | KB-JWT 서명용 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | KB-JWT 헤더에 포함되는 Base64 DER 인증서, null이거나 비어 있으면 x5c 생략 |
| audience | String | 검증자 식별자 (aud 클레임) | M | |
| nonce | String | 논스 값 | M | 재전송 방지용 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | VP 토큰 문자열 | M | |

### 함수 선언부
```java
public static String createVPToken(String sdJwtVC,
    Set<String> requestedClaims,
    PrivateKey holderPrivateKey,
    List<String> holderX5cChain,
    String audience,
    String nonce) throws SDJWTException
```

### 사용 예시
```java
String sdJwtVC = "eyJhbG...~WyJzYWx0...~WyJzYWx0...~";

Set<String> requestedClaims = Set.of("name", "age");
List<String> holderX5c = List.of("MIIB...", "MIIC...");

String vpToken = OID4VPHandler.createVPToken(
    sdJwtVC,
    requestedClaims,
    holderPrivateKey,
    holderX5c,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 2.3. createVPTokenWithDcqlId

### 클래스명
`OID4VPHandler`

### 함수명
`createVPTokenWithDcqlId`

### 함수 설명
`DCQL(Digital Credentials Query Language) ID를 포함하여 VP 토큰을 생성한다. 결과는 DCQL 크리덴셜 ID를 키로 하는 JSON 래퍼 형식으로 반환된다. DCQL 기반 제시 요청에 응답할 때 사용하는 static 메서드이다. dcqlId는 JSON 이스케이프 없이 삽입되므로 따옴표나 역슬래시를 포함하면 안 된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| dcqlId | String | DCQL 크리덴셜 ID | M | JSON 키로 사용, 이스케이프하지 않음 |
| holderPrivateKey | PrivateKey | 보유자의 개인키 | M | |
| audience | String | 검증자 식별자 (aud 클레임) | M | |
| nonce | String | 논스 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | DCQL ID가 래핑된 VP 토큰 문자열 | M | 형식: `{"dcqlId":["<vpToken>"]}` |

### 함수 선언부
```java
public static String createVPTokenWithDcqlId(String sdJwtVC,
    Set<String> requestedClaims,
    String dcqlId,
    PrivateKey holderPrivateKey,
    String audience,
    String nonce) throws SDJWTException
```

### 사용 예시
```java
String vpToken = OID4VPHandler.createVPTokenWithDcqlId(
    sdJwtVC,
    Set.of("name", "age"),
    "identity_credential",
    holderPrivateKey,
    "https://verifier.example.com",
    "nonce-12345"
);
// 결과: {"identity_credential":["eyJhbG...~WyJz...~eyJhbG..."]}
```

<br>

### 2.4. createVPTokenWithDcqlId (X5C)

### 클래스명
`OID4VPHandler`

### 함수명
`createVPTokenWithDcqlId`

### 함수 설명
`DCQL ID와 보유자의 x5c 인증서 체인을 포함하여 VP 토큰을 생성한다. DCQL 응답 형식과 인증서 기반 보유자 인증을 함께 사용한다. dcqlId는 JSON 이스케이프 없이 삽입된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| dcqlId | String | DCQL 크리덴셜 ID | M | JSON 키로 사용, 이스케이프하지 않음 |
| holderPrivateKey | PrivateKey | 보유자의 개인키 | M | |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | KB-JWT 헤더에 포함 |
| audience | String | 검증자 식별자 (aud 클레임) | M | |
| nonce | String | 논스 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | DCQL ID가 래핑된 VP 토큰 문자열 | M | 형식: `{"dcqlId":["<vpToken>"]}` |

### 함수 선언부
```java
public static String createVPTokenWithDcqlId(String sdJwtVC,
    Set<String> requestedClaims,
    String dcqlId,
    PrivateKey holderPrivateKey,
    List<String> holderX5cChain,
    String audience,
    String nonce) throws SDJWTException
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...", "MIIC...");

String vpToken = OID4VPHandler.createVPTokenWithDcqlId(
    sdJwtVC,
    Set.of("name", "age"),
    "identity_credential",
    holderPrivateKey,
    holderX5c,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 2.5. filterDisclosures

### 클래스명
`SelectiveDisclosureProcessor`

### 함수명
`filterDisclosures`

### 함수 설명
`클레임 이름이 요청 항목 중 하나와 일치하는 Disclosure를 반환한다. 클레임 이름이 요청 항목과 같거나, 점으로 구분된 경로의 마지막 구간과 같거나(상위 경로는 보지 않으며 대괄호 안 배열 인덱스는 제거하므로 "address.street", "items[0].name"은 각각 "street", "name"과 일치), "*"를 ".*"로 바꾼 요청 항목을 정규식으로 적용했을 때 일치하면 선택된다. 클레임 이름이 없는 배열 요소 Disclosure는 반환하지 않으며, 중첩 클레임의 상위 Disclosure도 자동으로 추가하지 않는다. createVPToken이 사용하는 static 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| disclosures | List\<Disclosure\> | SD-JWT VC의 Disclosure 목록 | M | null이거나 비어 있으면 빈 리스트 반환 |
| requestedClaims | Set\<String\> | 요청 클레임 이름, 점 경로 또는 "*" 패턴 | M | null이거나 비어 있으면 빈 리스트 반환 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| List\<Disclosure\> | 일치하는 Disclosure를 원래 순서대로 담은 리스트 | M | null을 반환하지 않음 |

### 함수 선언부
```java
public static List<Disclosure> filterDisclosures(List<Disclosure> disclosures,
    Set<String> requestedClaims)
```

### 사용 예시
```java
SDJWT sdJwt = SDJWT.parse(sdJwtVC);

List<Disclosure> selected = SelectiveDisclosureProcessor.filterDisclosures(
    sdJwt.getDisclosures(), Set.of("name", "address.street"));
```

<br>

## 3. SDJWTVerifier

SDJWTVerifier 클래스는 SD-JWT의 서명 검증, 시간 기반 클레임 검증, Key Binding JWT 검증, Disclosure 무결성 검증 등을 수행하는 클래스이다. 빌더 패턴을 통해 다양한 검증 옵션을 설정할 수 있다.

### 3.1. SDJWTVerifier (Constructor - IssuerPublicKey)

### 클래스명
`SDJWTVerifier`

### 함수명
`SDJWTVerifier`

### 함수 설명
`발급자의 공개키만으로 검증기를 생성한다. 보유자의 공개키는 크리덴셜 JWT의 cnf 클레임에서 추출한다. 기본 설정은 clock skew 60초, KB-JWT 최대 유효 기간 5분, exp 필수, iat/nbf 선택, Key Binding JWT 선택이다. issuerPublicKey가 null이면 IllegalArgumentException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPublicKey | PublicKey | 발급자의 공개키 | M | 크리덴셜 JWT 서명 검증용 P-256 ECPublicKey(ES256) 또는 RSAPublicKey(RS256) |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 | M | |

### 함수 선언부
```java
public SDJWTVerifier(PublicKey issuerPublicKey)
```

### 사용 예시
```java
PublicKey issuerPublicKey = ...; // 발급자의 공개키
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);
```

<br>

### 3.2. SDJWTVerifier (Constructor - IssuerPublicKey, HolderPublicKey)

### 클래스명
`SDJWTVerifier`

### 함수명
`SDJWTVerifier`

### 함수 설명
`발급자와 보유자의 공개키로 검증기를 생성한다. 보유자의 공개키가 제공되면 cnf 클레임에서 추출하지 않고 이 키를 사용한다. cnf 클레임에 키 참조(cnf.kid)만 있거나 DID Document 등 외부에서 보유자 키를 확인한 경우에 유용하다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPublicKey | PublicKey | 발급자의 공개키 | M | 크리덴셜 JWT 서명 검증용 P-256 ECPublicKey(ES256) 또는 RSAPublicKey(RS256) |
| holderPublicKey | PublicKey | 보유자의 공개키 | O | cnf 대신 KB-JWT 서명 검증에 사용, null이면 cnf.jwk 또는 cnf.x5c에서 추출 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 | M | |

### 함수 선언부
```java
public SDJWTVerifier(PublicKey issuerPublicKey, PublicKey holderPublicKey)
```

### 사용 예시
```java
PublicKey issuerPublicKey = ...;
PublicKey holderPublicKey = ...; // DID Document에서 확인한 보유자 공개키

SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey, holderPublicKey);
```

<br>

### 3.3. verifyWithX5c

### 클래스명
`SDJWTVerifier`

### 함수명
`verifyWithX5c`

### 함수 설명
`x5c 헤더 파라미터의 첫 번째 인증서에서 발급자의 공개키를 추출하여 SD-JWT를 검증한다. 기본 검증 설정(3.1 참조)을 사용하는 static 메서드로, kid 대신 x5c 헤더를 가진 SD-JWT에 사용한다. 각 인증서는 유효 기간 안이어야 하고 다음 인증서로 서명되어 있어야 하며, 마지막 인증서가 자체 서명이면 자신의 키로 검증되어야 한다. 루트 CA 검증은 수행하지 않으므로 체인의 신뢰 여부는 호출자가 확인해야 한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtString | String | 검증할 SD-JWT 문자열 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTClaimsSet | 검증된 클레임 셋 | M | |

### 함수 선언부
```java
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString) throws SDJWTException
```

### 사용 예시
```java
String sdJwtString = "eyJhbG...~WyJz...~";

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtString);
Map<String, Object> claims = claimsSet.getClaims();
```

<br>

### 3.4. verifyWithX5c (TrustedRootCerts)

### 클래스명
`SDJWTVerifier`

### 함수명
`verifyWithX5c`

### 함수 설명
`신뢰 루트 CA 인증서 목록을 포함하여 x5c 기반 검증을 수행한다. 체인의 마지막 인증서가 신뢰 루트와 같거나 신뢰 루트로 서명되어 있어야 한다. 목록이 null이거나 비어 있으면 이 검사를 건너뛴다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtString | String | 검증할 SD-JWT 문자열 | M | |
| trustedRootCerts | List\<X509Certificate\> | 신뢰 루트 CA 인증서 목록 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTClaimsSet | 검증된 클레임 셋 | M | |

### 함수 선언부
```java
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString, List<X509Certificate> trustedRootCerts) throws SDJWTException
```

### 사용 예시
```java
X509Certificate trustedRoot = ...; // 신뢰 루트 CA 인증서
List<X509Certificate> trustedRoots = List.of(trustedRoot);

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(sdJwtString, trustedRoots);
```

<br>

### 3.5. verifyWithX5c (Audience, Nonce)

### 클래스명
`SDJWTVerifier`

### 함수명
`verifyWithX5c`

### 함수 설명
`x5c 기반 검증에 audience와 nonce 검증을 포함한다. Key Binding JWT에 포함된 aud, nonce 클레임의 일치 여부를 확인한다. 루트 CA 검증은 수행하지 않는다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtString | String | 검증할 SD-JWT 문자열 | M | |
| expectedAudience | String | 기대하는 audience 값 | O | null이면 audience 검증 건너뜀 |
| expectedNonce | String | 기대하는 nonce 값 | O | null이면 nonce 검증 건너뜀 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTClaimsSet | 검증된 클레임 셋 | M | |

### 함수 선언부
```java
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString, String expectedAudience, String expectedNonce) throws SDJWTException
```

### 사용 예시
```java
SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(
    vpTokenString,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 3.6. verifyWithX5c (TrustedRootCerts, Audience, Nonce)

### 클래스명
`SDJWTVerifier`

### 함수명
`verifyWithX5c`

### 함수 설명
`모든 검증 옵션을 포함한 x5c 기반 검증을 수행한다. 신뢰 루트 CA 검증, audience 검증, nonce 검증을 모두 수행한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtString | String | 검증할 SD-JWT 문자열 | M | |
| trustedRootCerts | List\<X509Certificate\> | 신뢰 루트 CA 인증서 목록 | M | |
| expectedAudience | String | 기대하는 audience 값 | O | null이면 audience 검증 건너뜀 |
| expectedNonce | String | 기대하는 nonce 값 | O | null이면 nonce 검증 건너뜀 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTClaimsSet | 검증된 클레임 셋 | M | |

### 함수 선언부
```java
public static SDJWTClaimsSet verifyWithX5c(String sdJwtString, List<X509Certificate> trustedRootCerts,
    String expectedAudience, String expectedNonce) throws SDJWTException
```

### 사용 예시
```java
List<X509Certificate> trustedRoots = List.of(trustedRootCert);

SDJWTVerifier.SDJWTClaimsSet claimsSet = SDJWTVerifier.verifyWithX5c(
    vpTokenString,
    trustedRoots,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 3.7. clockSkew

### 클래스명
`SDJWTVerifier`

### 함수명
`clockSkew`

### 함수 설명
`시간 기반 검증(exp, iat, nbf)의 오차 허용 범위(clock skew)를 설정한다. 기본값은 60초이다. 메서드 체이닝을 위해 이 검증기를 반환한다. clockSkew가 null이거나 음수이면 IllegalArgumentException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| clockSkew | Duration | 오차 허용 시간 | M | null 또는 음수 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTVerifier clockSkew(Duration clockSkew)
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .clockSkew(Duration.ofSeconds(120));
```

<br>

### 3.8. maxKeyBindingJwtAge

### 클래스명
`SDJWTVerifier`

### 함수명
`maxKeyBindingJwtAge`

### 함수 설명
`Key Binding JWT의 최대 허용 유효 기간을 설정한다. KB-JWT의 iat 클레임이 이 기간보다 오래된 경우 검증이 실패한다. 기본값은 5분이다. 메서드 체이닝을 위해 이 검증기를 반환한다. maxAge가 null이거나 음수이면 IllegalArgumentException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| maxAge | Duration | 최대 허용 유효 기간 | M | null 또는 음수 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTVerifier maxKeyBindingJwtAge(Duration maxAge)
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .maxKeyBindingJwtAge(Duration.ofMinutes(10));
```

<br>

### 3.9. requireExpiration

### 클래스명
`SDJWTVerifier`

### 함수명
`requireExpiration`

### 함수 설명
`크리덴셜 JWT에 exp(만료 시간) 클레임이 필수인지 여부를 설정한다. 기본값은 true이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| require | boolean | exp 클레임 필수 여부 | M | 기본값: true |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTVerifier requireExpiration(boolean require)
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireExpiration(false); // exp 클레임 선택 사항으로 설정
```

<br>

### 3.10. requireIssuedAt

### 클래스명
`SDJWTVerifier`

### 함수명
`requireIssuedAt`

### 함수 설명
`크리덴셜 JWT에 iat(발급 시간) 클레임이 필수인지 여부를 설정한다. 기본값은 false이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| require | boolean | iat 클레임 필수 여부 | M | 기본값: false |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTVerifier requireIssuedAt(boolean require)
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireIssuedAt(true); // iat 클레임 필수로 설정
```

<br>

### 3.11. requireNotBefore

### 클래스명
`SDJWTVerifier`

### 함수명
`requireNotBefore`

### 함수 설명
`크리덴셜 JWT에 nbf(유효 시작 시간) 클레임이 필수인지 여부를 설정한다. 기본값은 false이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| require | boolean | nbf 클레임 필수 여부 | M | 기본값: false |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTVerifier requireNotBefore(boolean require)
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireNotBefore(true); // nbf 클레임 필수로 설정
```

<br>

### 3.12. requireKeyBinding

### 클래스명
`SDJWTVerifier`

### 함수명
`requireKeyBinding`

### 함수 설명
`Key Binding JWT가 필수인지 여부를 설정한다. true로 설정하면 KB-JWT가 없는 SD-JWT는 검증에 실패한다. false이어도 KB-JWT가 있으면 검증한다. 기본값은 false이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| require | boolean | KB-JWT 필수 여부 | M | 기본값: false |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTVerifier | SDJWTVerifier 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTVerifier requireKeyBinding(boolean require)
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireKeyBinding(true); // KB-JWT 필수로 설정
```

<br>

### 3.13. verify

### 클래스명
`SDJWTVerifier`

### 함수명
`verify`

### 함수 설명
`SD-JWT를 검증한다. 단계: (1) 파싱 후 SDJWTValidator로 구조를 검사한다(오류는 실패, 경고는 무시). (2) 발급자 공개키로 크리덴셜 JWT 서명을 검증한다. (3) clock skew를 적용해 exp, iat, nbf를 확인한다. (4) Key Binding JWT가 있거나 필수이면 보유자 키(생성자, cnf.jwk 또는 cnf.x5c)로 서명을, x5c가 있으면 그 체인을, 그리고 sd_hash 클레임과 iat 경과 시간을 검증한다. (5) 모든 Disclosure 다이제스트가 페이로드나 다른 Disclosure 안의 _sd 배열 또는 배열 요소에 있는지 확인한다. 이 오버로드는 KB-JWT의 aud와 nonce를 확인하지 않는다. JWT 헤더의 alg는 키와 비교하지 않는다. 공개된 객체 속성 클레임은 클레임 이름 기준으로 결과의 최상위에 병합된다. 실패하면 SDJWTException, 지원하지 않는 키 타입이면 IllegalArgumentException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtString | String | 검증할 SD-JWT 문자열 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTClaimsSet | 검증된 클레임 셋 | M | 기본 클레임과 Disclosure 클레임 포함 |

### 함수 선언부
```java
public SDJWTClaimsSet verify(String sdJwtString) throws SDJWTException
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);

SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(sdJwtVc);

// 클레임 접근
String name = claimsSet.getStringClaim("name");
Long age = claimsSet.getLongClaim("age");
Map<String, Object> allClaims = claimsSet.getClaims();
boolean hasEmail = claimsSet.hasClaim("email");
```

<br>

### 3.14. verify (Audience, Nonce)

### 클래스명
`SDJWTVerifier`

### 함수명
`verify`

### 함수 설명
`audience와 nonce 검증을 포함하여 SD-JWT를 검증한다. Key Binding JWT에 포함된 aud, nonce 클레임이 기대값과 일치하는지 확인한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtString | String | 검증할 SD-JWT 문자열 | M | |
| expectedAudience | String | 기대하는 audience 값 | O | null이면 audience 검증 건너뜀 |
| expectedNonce | String | 기대하는 nonce 값 | O | null이면 nonce 검증 건너뜀 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTClaimsSet | 검증된 클레임 셋 | M | |

### 함수 선언부
```java
public SDJWTClaimsSet verify(String sdJwtString, String expectedAudience, String expectedNonce)
    throws SDJWTException
```

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey)
    .requireKeyBinding(true)
    .clockSkew(Duration.ofSeconds(30))
    .maxKeyBindingJwtAge(Duration.ofMinutes(10));

SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(
    vpTokenString,
    "https://verifier.example.com",
    "nonce-12345"
);

String name = claimsSet.getStringClaim("name");
Boolean over18 = claimsSet.getBooleanClaim("is_over_18");
Set<String> claimNames = claimsSet.getClaimNames();
```

<br>

### 3.15. validate (SDJWTValidator)

### 클래스명
`SDJWTValidator`

### 함수명
`validate`

### 함수 설명
`서명은 검증하지 않고 파싱된 SD-JWT의 구조만 검사하여 ValidationResult(SDJWTValidator.ValidationResult 참조)를 반환한다. SDJWTVerifier.verify가 가장 먼저 호출한다. 크리덴셜 JWT가 세 부분이 아니거나 헤더에 alg가 없을 때, _sd_alg가 지원되지 않거나 _sd가 배열이 아닐 때, Disclosure의 salt가 비어 있거나 Base64URL이 아니거나 객체 속성 Disclosure에 이름이 없을 때, Key Binding JWT가 세 부분이 아니거나 alg가 없을 때 오류를 기록한다. typ이 "dc+sd-jwt", "dc+sd-jwt-did", "JWT"가 아닐 때(KB-JWT는 "kb+jwt", "JWT"), _sd_alg가 없을 때, Disclosure 이름이 중복될 때, 최상위 _sd 다이제스트와 Disclosure가 맞지 않을 때는 경고를 기록한다. 인자가 null이면 유효하지 않은 결과를 반환한다. 크리덴셜 JWT의 헤더나 페이로드가 올바른 JSON이 아니면 SDJWTException이 발생한다. SDJWTValidator에는 기본 생성자만 있다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdjwt | SDJWT | 검사할 파싱된 SD-JWT | M | null이면 유효하지 않은 결과 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTValidator.ValidationResult | 유효 여부, 오류, 경고, 메타데이터 | M | SDJWTValidator.ValidationResult 참조 |

### 함수 선언부
```java
public ValidationResult validate(SDJWT sdjwt)
```

### 사용 예시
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

### 3.16. validateDisclosure (SDJWTValidator)

### 클래스명
`SDJWTValidator`

### 함수명
`validateDisclosure`

### 함수 설명
`Disclosure 하나를 검사한다. salt는 비어 있지 않은 올바른 Base64URL이어야 하고, 객체 속성 Disclosure는 클레임 이름이 있어야 하며, Disclosure 문자열과 sha-256 다이제스트를 계산할 수 있어야 한다. 메타데이터에는 disclosureString, disclosureLength, digest, isArrayElement, claimName, saltLength가 들어간다. 인자가 null이면 유효하지 않은 결과를 반환한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| disclosure | Disclosure | 검사할 Disclosure | M | null이면 유효하지 않은 결과 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTValidator.ValidationResult | 유효 여부, 오류, 경고, 메타데이터 | M | SDJWTValidator.ValidationResult 참조 |

### 함수 선언부
```java
public ValidationResult validateDisclosure(Disclosure disclosure)
```

### 사용 예시
```java
SDJWTValidator.ValidationResult result = new SDJWTValidator()
    .validateDisclosure(Disclosure.forObjectProperty("name", "John Doe"));

boolean valid = result.isValid();
String digest = (String) result.getMetadata().get("digest");
```

<br>

## 4. SDJWTBuilder

SDJWTBuilder 클래스는 SD-JWT를 구성하고 빌드하는 빌더 클래스이다. 일반 클레임과 선택적 공개 클레임을 설정하고, JWT 서명 함수를 통해 최종 SD-JWT를 생성한다. SDObjectBuilder는 SDJWTBuilder가 내부에서 사용하는 객체 단위 빌더이다.

### 4.1. SDJWTBuilder (Constructor)

### 클래스명
`SDJWTBuilder`

### 함수명
`SDJWTBuilder`

### 함수 설명
`기본 해시 알고리즘(sha-256)으로 SDJWTBuilder 인스턴스를 생성한다. includeHashAlgorithm(true)를 설정하지 않으면 _sd_alg 클레임을 쓰지 않는다. 플루언트 API 방식으로 선택적 공개를 지원하는 SD-JWT 크리덴셜을 구성한다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 | M | 기본 해시 알고리즘: sha-256 |

### 함수 선언부
```java
public SDJWTBuilder()
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder();
```

<br>

### 4.2. SDJWTBuilder (Constructor - HashAlgorithm)

### 클래스명
`SDJWTBuilder`

### 함수명
`SDJWTBuilder`

### 함수 설명
`Disclosure 다이제스트 계산에 사용할 해시 알고리즘을 지정하여 SDJWTBuilder 인스턴스를 생성한다. 여기서는 값을 검증하지 않으며, 지원하지 않는 알고리즘이면 build()와 buildPayload()에서 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| hashAlgorithm | String | Disclosure 다이제스트용 해시 알고리즘 | M | sha-1, sha-256, sha-384, sha-512, sha3-256, sha3-384, sha3-512 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 | M | |

### 함수 선언부
```java
public SDJWTBuilder(String hashAlgorithm)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder("sha-256");
```

<br>

### 4.3. claim

### 클래스명
`SDJWTBuilder`

### 함수명
`claim`

### 함수 설명
`선택적 공개 대상이 아닌(항상 보이는) 일반 클레임을 SD-JWT 페이로드에 추가한다. 이 메서드로 추가한 클레임은 JWT 페이로드에 그대로 포함되어 보유자가 숨길 수 없다. 같은 이름의 클레임은 이전 값을 대체하며, _sd와 _sd_alg 이름은 빌드 시 거부된다. name이 null이거나 빈 값이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| name | String | 클레임 이름 | M | null 또는 빈 값 불가 |
| value | Object | 클레임 값 | M | JSON 직렬화 가능한 값 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder claim(String name, Object value)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .claim("iss", "did:omn:issuer")
    .claim("vct", "IdentityCredential");
```

<br>

### 4.4. claims

### 클래스명
`SDJWTBuilder`

### 함수명
`claims`

### 함수 설명
`여러 개의 일반 클레임을 한 번에 SD-JWT 페이로드에 추가한다. Map의 모든 클레임이 JWT 페이로드에 그대로 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| claims | Map\<String, Object\> | 클레임 이름과 값의 Map | M | null이면 무시 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder claims(Map<String, Object> claims)
```

### 사용 예시
```java
Map<String, Object> baseClaims = Map.of("iss", "did:omn:issuer", "vct", "IdentityCredential");
SDJWTBuilder builder = new SDJWTBuilder().claims(baseClaims);
```

<br>

### 4.5. selectivelyDisclosableClaim

### 클래스명
`SDJWTBuilder`

### 함수명
`selectivelyDisclosableClaim`

### 함수 설명
`선택적 공개 클레임을 SD-JWT에 추가한다. 클레임은 _sd 배열의 해시 다이제스트로 표현되며, 16바이트 난수 salt(Base64URL)로 Disclosure가 즉시 생성된다. 보유자는 제시 시 이 클레임의 공개 여부를 선택할 수 있다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| name | String | 클레임 이름 | M | null 또는 빈 값 불가 |
| value | Object | 클레임 값 | M | JSON 직렬화 가능한 값 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder selectivelyDisclosableClaim(String name, Object value)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaim("name", "John Doe")
    .selectivelyDisclosableClaim("age", 30);
```

<br>

### 4.6. selectivelyDisclosableClaim (Salt)

### 클래스명
`SDJWTBuilder`

### 함수명
`selectivelyDisclosableClaim`

### 함수 설명
`salt 값을 직접 지정하여 선택적 공개 클레임을 추가한다. 테스트처럼 특정 salt 값이 필요한 경우 결정적으로 Disclosure를 만들 수 있다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| salt | String | Disclosure에 사용할 salt 값 | M | null 또는 빈 값 불가 |
| name | String | 클레임 이름 | M | null 또는 빈 값 불가 |
| value | Object | 클레임 값 | M | JSON 직렬화 가능한 값 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder selectivelyDisclosableClaim(String salt, String name, Object value)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .selectivelyDisclosableClaim("custom-salt-123", "name", "John Doe");
```

<br>

### 4.7. selectivelyDisclosableClaims

### 클래스명
`SDJWTBuilder`

### 함수명
`selectivelyDisclosableClaims`

### 함수 설명
`여러 개의 선택적 공개 클레임을 한 번에 추가한다. Map의 모든 클레임이 해시 다이제스트와 대응하는 Disclosure로 표현되며, salt는 클레임마다 무작위로 생성된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| claims | Map\<String, Object\> | 클레임 이름과 값의 Map | M | null이면 무시 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder selectivelyDisclosableClaims(Map<String, Object> claims)
```

### 사용 예시
```java
Map<String, Object> sdClaims = Map.of("name", "John Doe", "age", 30, "email", "john@example.com");
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaims(sdClaims);
```

<br>

### 4.8. disclosure

### 클래스명
`SDJWTBuilder`

### 함수명
`disclosure`

### 함수 설명
`미리 생성한 Disclosure 객체를 Builder에 추가한다. Disclosure 생성 과정을 세밀하게 제어할 수 있다. 배열 요소 Disclosure는 지원하지 않는다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| disclosure | Disclosure | 미리 생성한 Disclosure 객체 | M | null 불가, 배열 요소 Disclosure 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder disclosure(Disclosure disclosure)
```

### 사용 예시
```java
Disclosure disclosure = Disclosure.forObjectProperty("name", "John Doe");
SDJWTBuilder builder = new SDJWTBuilder().disclosure(disclosure);
```

<br>

### 4.9. includeHashAlgorithm

### 클래스명
`SDJWTBuilder`

### 함수명
`includeHashAlgorithm`

### 함수 설명
`SD-JWT 페이로드에 _sd_alg 클레임을 포함할지 설정한다. _sd_alg 클레임은 Disclosure 다이제스트 계산에 사용한 해시 알고리즘을 나타낸다. 기본값은 false이다. true이면 buildWithStructuredFrame으로 만든 중첩 객체에도 _sd_alg가 기록된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| include | boolean | 페이로드에 _sd_alg 포함 여부 | M | 기본값: false |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder includeHashAlgorithm(boolean include)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .includeHashAlgorithm(true); // 페이로드에 "_sd_alg": "sha-256" 추가
```

<br>

### 4.10. decoyDigests

### 클래스명
`SDJWTBuilder`

### 함수명
`decoyDigests`

### 함수 설명
`_sd 배열에 넣을 가짜(decoy) 다이제스트 개수를 설정한다. 검증자가 선택적 공개 클레임의 정확한 개수를 알 수 없게 하여 프라이버시를 높인다. decoy는 최상위 _sd 배열에만 추가된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| count | int | 추가할 decoy 다이제스트 개수 | M | 음수이면 SDJWTException 발생 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder decoyDigests(int count)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .selectivelyDisclosableClaim("name", "John Doe")
    .decoyDigests(3); // _sd 배열에 decoy 다이제스트 3개 추가
```

<br>

### 4.11. issuer

### 클래스명
`SDJWTBuilder`

### 함수명
`issuer`

### 함수 설명
`SD-JWT 페이로드의 iss(발급자) 클레임을 설정한다. claim("iss", issuer)와 같은 편의 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuer | String | 발급자 식별자 | M | 보통 DID 또는 URL |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder issuer(String issuer)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder().issuer("did:omn:issuer");
```

<br>

### 4.12. subject

### 클래스명
`SDJWTBuilder`

### 함수명
`subject`

### 함수 설명
`SD-JWT 페이로드의 sub(주체) 클레임을 설정한다. claim("sub", subject)와 같은 편의 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| subject | String | 주체 식별자 | M | 보통 DID 또는 URI |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder subject(String subject)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder().subject("did:omn:holder");
```

<br>

### 4.13. audience

### 클래스명
`SDJWTBuilder`

### 함수명
`audience`

### 함수 설명
`SD-JWT 페이로드의 aud(대상) 클레임을 설정한다. claim("aud", audience)와 같은 편의 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| audience | String | 대상 식별자 | M | 보통 URL 또는 식별자 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder audience(String audience)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder().audience("https://verifier.example.com");
```

<br>

### 4.14. issuedAtNow

### 클래스명
`SDJWTBuilder`

### 함수명
`issuedAtNow`

### 함수 설명
`iat(발급 시각) 클레임을 현재 시각의 epoch 초로 설정한다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder issuedAtNow()
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder().issuedAtNow();
```

<br>

### 4.15. issuedAt

### 클래스명
`SDJWTBuilder`

### 함수명
`issuedAt`

### 함수 설명
`iat(발급 시각) 클레임을 지정한 Instant의 epoch 초로 설정한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuedAt | Instant | 발급 시각 | M | epoch 초로 변환, null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder issuedAt(Instant issuedAt)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder().issuedAt(Instant.now());
```

<br>

### 4.16. expirationTime

### 클래스명
`SDJWTBuilder`

### 함수명
`expirationTime`

### 함수 설명
`exp(만료 시각) 클레임을 지정한 Instant의 epoch 초로 설정한다. 이 시각 이후에는 크리덴셜이 유효하지 않다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| expirationTime | Instant | 만료 시각 | M | epoch 초로 변환, null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder expirationTime(Instant expirationTime)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .expirationTime(Instant.now().plus(Duration.ofDays(365)));
```

<br>

### 4.17. expiresIn

### 클래스명
`SDJWTBuilder`

### 함수명
`expiresIn`

### 함수 설명
`현재 시각을 기준으로 exp(만료 시각) 클레임을 설정한다. 현재 Instant에 지정한 양과 시간 단위를 더해 만료 시각을 계산한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| amount | long | 만료까지의 시간 양 | M | 검증하지 않음, 음수이면 과거 시각의 exp가 됨 |
| unit | ChronoUnit | 시간 단위 | M | 예: ChronoUnit.DAYS, ChronoUnit.HOURS |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder expiresIn(long amount, ChronoUnit unit)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .expiresIn(365, ChronoUnit.DAYS); // 365일 후 만료
```

<br>

### 4.18. notBefore

### 클래스명
`SDJWTBuilder`

### 함수명
`notBefore`

### 함수 설명
`nbf(유효 시작 시각) 클레임을 지정한 Instant의 epoch 초로 설정한다. 이 시각 이전에는 크리덴셜이 유효하지 않다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| notBefore | Instant | 유효 시작 시각 | M | epoch 초로 변환, null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder notBefore(Instant notBefore)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .notBefore(Instant.now()); // 지금부터 유효
```

<br>

### 4.19. jwtId

### 클래스명
`SDJWTBuilder`

### 함수명
`jwtId`

### 함수 설명
`SD-JWT를 고유하게 식별하는 jti(JWT ID) 클레임을 설정한다. claim("jti", jwtId)와 같은 편의 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| jwtId | String | 고유 JWT 식별자 | M | 보통 UUID |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder jwtId(String jwtId)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .jwtId(UUID.randomUUID().toString());
```

<br>

### 4.20. verifiableCredentialType

### 클래스명
`SDJWTBuilder`

### 함수명
`verifiableCredentialType`

### 함수 설명
`SD-JWT 페이로드의 vct(VC 타입) 클레임을 설정한다. SD-JWT VC 규격에서 정의하는 크리덴셜 타입을 나타낸다. claim("vct", vct)와 같은 편의 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| vct | String | VC 타입 | M | 예: "IdentityCredential" |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder verifiableCredentialType(String vct)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .verifiableCredentialType("IdentityCredential");
```

<br>

### 4.21. confirmation

### 클래스명
`SDJWTBuilder`

### 함수명
`confirmation`

### 함수 설명
`SD-JWT 페이로드의 cnf(확인) 클레임을 설정한다. cnf 클레임은 크리덴셜을 보유자 키에 바인딩하여 Key Binding JWT 검증을 가능하게 한다. claim("cnf", cnf)와 같은 편의 메서드이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| cnf | Map\<String, Object\> | cnf 클레임 Map | M | 보통 보유자 공개키를 담은 "jwk" 포함 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder confirmation(Map<String, Object> cnf)
```

### 사용 예시
```java
Map<String, Object> jwk = Map.of("kty", "EC", "crv", "P-256", "x", "...", "y", "...");
Map<String, Object> cnf = Map.of("jwk", jwk);

SDJWTBuilder builder = new SDJWTBuilder().confirmation(cnf);
```

<br>

### 4.22. buildWithStructuredFrame

### 클래스명
`SDJWTBuilder`

### 함수명
`buildWithStructuredFrame`

### 함수 설명
`DisclosureFrame에 따라 subject 클레임을 처리한다. 프레임의 _sd 목록에 있는 필드는 최상위 Disclosure가 된다. 중첩 프레임마다 중첩 객체는 일반 클레임으로 남고, 목록에 있는 하위 필드는 Disclosure가 되어 그 다이제스트가 중첩 객체의 _sd 배열에 들어간다. 프레임에서 참조하지 않은 클레임은 일반 클레임으로 추가된다. 중첩은 한 단계까지만 적용된다. 인자가 null이거나, 참조한 클레임이 없거나, 중첩 클레임이 Map이 아니면 SDJWTException이 발생한다. 메서드 체이닝을 위해 현재 Builder를 반환한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| subjectClaims | Map\<String, Object\> | 처리할 subject 클레임 | M | null 불가 |
| disclosureFrame | DisclosureFrame | 선택적 공개 구조를 정의하는 프레임 | M | null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDJWTBuilder buildWithStructuredFrame(Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame)
```

### 사용 예시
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

### 4.23. build

### 클래스명
`SDJWTBuilder`

### 함수명
`build`

### 함수 설명
`Disclosure 다이제스트를 계산해 JWT 페이로드를 구성하고, 전달받은 서명 함수로 서명하여 SDJWT 객체를 만든다. 서명 함수는 페이로드 JSON 문자열을 받아 서명된 JWT(compact 직렬화)를 반환해야 한다. 반환되는 SDJWT에는 Key Binding JWT가 없다. jwtSigner가 null이거나 페이로드를 직렬화할 수 없으면 SDJWTException이 발생하며, jwtSigner가 던진 예외는 그대로 전달된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| jwtSigner | Function\<String, String\> | 페이로드 JSON에 서명하여 서명된 JWT를 반환하는 함수 | M | null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWT | 생성된 SD-JWT 객체 | M | 크리덴셜 JWT와 Disclosure 포함 |

### 함수 선언부
```java
public SDJWT build(Function<String, String> jwtSigner)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .issuedAtNow()
    .selectivelyDisclosableClaim("name", "John Doe");

SDJWT sdJwt = builder.build(payloadJson -> {
    // 페이로드에 서명하여 compact JWT 반환
    return signedJwtString;
});

String serialized = sdJwt.toString();
```

<br>

### 4.24. buildPayload

### 클래스명
`SDJWTBuilder`

### 함수명
`buildPayload`

### 함수 설명
`서명하지 않고 SD-JWT 페이로드를 Map으로 만들어 반환한다. 서명 전에 페이로드 구조를 확인하거나 별도 서명 흐름에 사용할 수 있다. buildWithStructuredFrame으로 설정한 중첩 프레임은 적용되지 않으며, decoy 다이제스트는 호출할 때마다 새로 만들어지고 _sd 순서는 섞인다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| Map\<String, Object\> | 구성된 SD-JWT 페이로드 Map | M | 클레임, _sd 배열, 선택적으로 _sd_alg 포함 |

### 함수 선언부
```java
public Map<String, Object> buildPayload()
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaim("name", "John Doe")
    .includeHashAlgorithm(true);

Map<String, Object> payload = builder.buildPayload();
// payload: {"iss": "did:omn:issuer", "_sd": [...], "_sd_alg": "sha-256"}
```

<br>

### 4.25. getDisclosures

### 클래스명
`SDJWTBuilder`

### 함수명
`getDisclosures`

### 함수 설명
`Builder에 추가된 모든 Disclosure 객체를 읽기 전용 리스트로 반환한다. 중첩 필드의 Disclosure도 포함된다. Disclosure를 확인하거나 외부에서 처리할 때 사용한다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| List\<Disclosure\> | 읽기 전용 Disclosure 리스트 | M | |

### 함수 선언부
```java
public List<Disclosure> getDisclosures()
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .selectivelyDisclosableClaim("name", "John Doe")
    .selectivelyDisclosableClaim("age", 30);

List<Disclosure> disclosures = builder.getDisclosures();
// disclosures.size() == 2
```

<br>

### 4.26. getClaims

### 클래스명
`SDJWTBuilder`

### 함수명
`getClaims`

### 함수 설명
`Builder에 추가된 모든 일반 클레임을 읽기 전용 Map으로 반환한다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| Map\<String, Object\> | 읽기 전용 일반 클레임 Map | M | |

### 함수 선언부
```java
public Map<String, Object> getClaims()
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .verifiableCredentialType("IdentityCredential");

Map<String, Object> claims = builder.getClaims();
// claims: {"iss": "did:omn:issuer", "vct": "IdentityCredential"}
```

<br>

### 4.27. getHashAlgorithm

### 클래스명
`SDJWTBuilder`

### 함수명
`getHashAlgorithm`

### 함수 설명
`Disclosure 다이제스트 계산에 사용하도록 설정된 해시 알고리즘을 반환한다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 해시 알고리즘 식별자 | M | 예: "sha-256" |

### 함수 선언부
```java
public String getHashAlgorithm()
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder("sha-256");
String algo = builder.getHashAlgorithm(); // "sha-256"
```

<br>

### 4.28. SDObjectBuilder (Constructor)

### 클래스명
`SDObjectBuilder`

### 함수명
`SDObjectBuilder`

### 함수 설명
`SD-JWT 페이로드의 JSON 객체 하나(일반 클레임, _sd 다이제스트 배열, 중첩 객체)를 구성하는 빌더를 생성한다. SDJWTBuilder가 내부에서 사용하며, 페이로드를 직접 조립할 때만 직접 사용한다. 인자 없는 생성자는 sha-256을 사용한다. 지원하지 않는 hashAlgorithm이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| hashAlgorithm | String | Disclosure 다이제스트용 해시 알고리즘 | O | 4.2와 같은 값, 인자 없는 생성자는 sha-256 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDObjectBuilder | SDObjectBuilder 인스턴스 | M | |

### 함수 선언부
```java
public SDObjectBuilder()
public SDObjectBuilder(String hashAlgorithm)
```

### 사용 예시
```java
SDObjectBuilder objectBuilder = new SDObjectBuilder("sha-256");
```

<br>

### 4.29. putClaim

### 클래스명
`SDObjectBuilder`

### 함수명
`putClaim`

### 함수 설명
`객체에 일반 클레임을 추가한다. 같은 이름의 클레임은 이전 값을 대체한다. claimName이 null, 빈 값, "_sd", "_sd_alg"이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| claimName | String | 클레임 이름 | M | null, 빈 값, "_sd", "_sd_alg" 불가 |
| claimValue | Object | 클레임 값 | M | JSON 직렬화 가능한 값 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDObjectBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDObjectBuilder putClaim(String claimName, Object claimValue)
```

### 사용 예시
```java
objectBuilder.putClaim("iss", "did:omn:issuer");
```

<br>

### 4.30. putSDClaim

### 클래스명
`SDObjectBuilder`

### 함수명
`putSDClaim`

### 함수 설명
`객체 속성 Disclosure의 다이제스트를 이 빌더의 해시 알고리즘으로 계산하여 객체의 _sd 배열에 추가한다. Disclosure 자체는 저장하지 않으므로 호출자가 SD-JWT용으로 보관해야 한다. disclosure가 null이거나 배열 요소 Disclosure이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| disclosure | Disclosure | 객체 속성 Disclosure | M | null 또는 배열 요소 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDObjectBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDObjectBuilder putSDClaim(Disclosure disclosure)
```

### 사용 예시
```java
Disclosure nameDisclosure = Disclosure.forObjectProperty("name", "John Doe");
objectBuilder.putSDClaim(nameDisclosure);
```

<br>

### 4.31. putNestedObject

### 클래스명
`SDObjectBuilder`

### 함수명
`putNestedObject`

### 함수 설명
`fieldName 아래에 중첩 객체를 추가한다. 중첩 객체는 같은 해시 알고리즘의 새 SDObjectBuilder로 만든다. nestedClaims 중 중첩 Disclosure와 이름이 같은 항목은 빠지고, 나머지는 일반 클레임이 되며, nestedDisclosures의 다이제스트는 중첩 _sd 배열에 들어간다. 같은 이름의 중첩 객체는 이전 것을 대체하고, 빌드 시 같은 이름의 일반 클레임도 대체한다. fieldName이 null, 빈 값, 예약어이거나 nestedClaims가 null이거나 중첩 Disclosure가 배열 요소이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| fieldName | String | 중첩 객체 이름 | M | null, 빈 값, "_sd", "_sd_alg" 불가 |
| nestedClaims | Map\<String, Object\> | 중첩 객체의 전체 클레임 | M | null 불가 |
| nestedDisclosures | List\<Disclosure\> | 선택적 공개 중첩 클레임의 Disclosure | O | null 가능 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDObjectBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDObjectBuilder putNestedObject(String fieldName, Map<String, Object> nestedClaims,
    List<Disclosure> nestedDisclosures)
```

### 사용 예시
```java
Map<String, Object> address = Map.of("street", "123 Main St", "city", "Seoul");
Disclosure streetDisclosure = Disclosure.forObjectProperty("street", "123 Main St");

objectBuilder.putNestedObject("address", address, List.of(streetDisclosure));
// "address": {"city": "Seoul", "_sd": ["<street 다이제스트>"]}
```

<br>

### 4.32. putDecoyDigest

### 클래스명
`SDObjectBuilder`

### 함수명
`putDecoyDigest`

### 함수 설명
`객체의 _sd 배열에 decoy 다이제스트 하나를 추가한다. 다이제스트는 반환되지 않는 임의의 Disclosure로 계산하므로 공개될 수 없다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDObjectBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDObjectBuilder putDecoyDigest()
```

### 사용 예시
```java
objectBuilder.putDecoyDigest();
```

<br>

### 4.33. putDecoyDigests

### 클래스명
`SDObjectBuilder`

### 함수명
`putDecoyDigests`

### 함수 설명
`putDecoyDigest를 반복 호출하여 지정한 개수의 decoy 다이제스트를 객체의 _sd 배열에 추가한다. count가 음수이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| count | int | decoy 다이제스트 개수 | M | 음수이면 SDJWTException 발생 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDObjectBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public SDObjectBuilder putDecoyDigests(int count)
```

### 사용 예시
```java
objectBuilder.putDecoyDigests(3);
```

<br>

### 4.34. build (SDObjectBuilder)

### 클래스명
`SDObjectBuilder`

### 함수명
`build`

### 함수 설명
`일반 클레임, 같은 플래그로 재귀 빌드한 중첩 객체, 다이제스트가 하나 이상이면 순서를 섞은 _sd 배열, includeHashAlg가 true이면 _sd_alg를 담은 새 Map을 반환한다. build()는 build(false)와 같다. 플래그가 true이면 중첩 객체에도 _sd_alg가 들어간다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| includeHashAlg | boolean | _sd_alg 기록 여부 | O | build()에서는 생략, 기본값 false |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| Map\<String, Object\> | 객체 페이로드 | M | 호출할 때마다 새 Map |

### 함수 선언부
```java
public Map<String, Object> build()
public Map<String, Object> build(boolean includeHashAlg)
```

### 사용 예시
```java
Disclosure nameDisclosure = Disclosure.forObjectProperty("name", "John Doe");

Map<String, Object> payload = new SDObjectBuilder()
    .putClaim("iss", "did:omn:issuer")
    .putSDClaim(nameDisclosure)
    .putDecoyDigests(2)
    .build(true);
// {"iss": "did:omn:issuer", "_sd": [다이제스트 3개], "_sd_alg": "sha-256"}
```

<br>

## 5. KeyBindingJWTBuilder

KeyBindingJWTBuilder 클래스는 Key Binding JWT(KB-JWT)를 생성하는 빌더 클래스이다. VP(Verifiable Presentation) 생성 시 보유자가 키 소유를 증명하기 위해 사용한다.

### 5.1. KeyBindingJWTBuilder (Constructor)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`KeyBindingJWTBuilder`

### 함수 설명
`보유자의 개인키로 KeyBindingJWTBuilder 인스턴스를 생성한다. 플루언트 API 방식으로 Key Binding JWT를 구성한다. 발급 시각(iat)의 기본값은 Builder를 생성한 시각이다. 키 타입은 build()에서 확인하며, ECPrivateKey는 ES256(P-256), RSAPrivateKey는 RS256으로 서명한다. holderKey가 null이면 SDJWTException이 발생한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | KB-JWT 서명용 보유자 개인키 | M | ECPrivateKey(P-256) 또는 RSAPrivateKey, null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | KeyBindingJWTBuilder 인스턴스 | M | iat 기본값은 생성 시각 |

### 함수 선언부
```java
public KeyBindingJWTBuilder(PrivateKey holderKey)
```

### 사용 예시
```java
PrivateKey holderKey = ...; // 보유자의 개인키
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey);
```

<br>

### 5.2. audience

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`audience`

### 함수 설명
`Key Binding JWT의 aud(대상) 클레임을 설정한다. VP 토큰을 받을 검증자를 나타낸다. null이면 aud를 생략한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| audience | String | 대상 식별자 | M | 보통 검증자의 URL 또는 식별자 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder audience(String audience)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .audience("https://verifier.example.com");
```

<br>

### 5.3. nonce

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`nonce`

### 함수 설명
`Key Binding JWT의 nonce 클레임을 설정한다. 제시마다 고유한 값을 사용하여 재전송을 방지한다. null이면 nonce를 생략한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| nonce | String | 논스 값 | M | 제시 요청마다 고유해야 함 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder nonce(String nonce)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .nonce("unique-nonce-value");
```

<br>

### 5.4. issuedAt

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`issuedAt`

### 함수 설명
`Key Binding JWT의 iat(발급 시각) 클레임을 지정한 Instant로 설정한다. 기본값은 Builder 생성 시각이다. null이면 iat를 생략하며, 이 경우 검증자는 KB-JWT를 거부한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuedAt | Instant | 발급 시각 | M | epoch 초로 변환 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder issuedAt(Instant issuedAt)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .issuedAt(Instant.now());
```

<br>

### 5.5. claim

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`claim`

### 함수 설명
`Key Binding JWT 페이로드에 사용자 정의 클레임을 추가한다. sd_hash 같은 추가 클레임을 넣을 때 사용한다. 사용자 정의 클레임은 마지막에 기록되므로 같은 이름의 aud, nonce, iat를 대체한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| name | String | 클레임 이름 | M | |
| value | Object | 클레임 값 | M | JSON 직렬화 가능한 값 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder claim(String name, Object value)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .claim("sd_hash", "base64url-encoded-hash");
```

<br>

### 5.6. x5c

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`x5c`

### 함수 설명
`Key Binding JWT 헤더의 x5c(X.509 인증서 체인) 파라미터를 설정한다. 설정하면 인증서 기반 신뢰 검증을 위해 보유자의 인증서 체인이 KB-JWT 헤더에 포함된다. null이거나 비어 있으면 x5c를 생략한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| x5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | 메서드 체이닝을 위한 현재 Builder | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder x5c(List<String> x5cChain)
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...", "MIIC...");

KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderKey)
    .x5c(holderX5c);
```

<br>

### 5.7. build

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`build`

### 함수 설명
`Key Binding JWT를 생성하고 서명한다. 키 타입에 따라 서명 알고리즘을 자동으로 정한다(EC 키는 ES256, RSA 키는 RS256). JWT 헤더에는 typ "kb+jwt"와 선택적으로 x5c가 포함된다. compact 직렬화된 JWT 문자열을 반환한다. 지원하지 않는 키 타입이면 SDJWTException이 발생한다.`

### 입력 파라미터
없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | compact 직렬화된 서명된 Key Binding JWT | M | 형식: header.payload.signature |

### 함수 선언부
```java
public String build() throws SDJWTException
```

### 사용 예시
```java
String kbJwt = new KeyBindingJWTBuilder(holderKey)
    .audience("https://verifier.example.com")
    .nonce("nonce-123")
    .claim("sd_hash", sdHash)
    .build();
```

<br>

### 5.8. createKeyBindingJWT (Static)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`audience와 nonce 클레임을 가진 Key Binding JWT를 생성하는 static 편의 메서드이다. sd_hash 클레임은 포함하지 않는다. SDJWTVerifier는 sd_hash가 없는 KB-JWT를 거부하므로 이 SDK로 검증할 제시에는 5.9를 사용한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | EC 또는 RSA 키 |
| audience | String | aud 클레임 값 | M | 보통 검증자 식별자 |
| nonce | String | nonce 클레임 값 | M | 재전송 방지용 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | compact 직렬화된 서명된 KB-JWT | M | |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, String audience, String nonce)
    throws SDJWTException
```

### 사용 예시
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, "https://verifier.example.com", "nonce-123"
);
```

<br>

### 5.9. createKeyBindingJWT (Static, SD Hash)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`audience, nonce, sd_hash 클레임을 가진 Key Binding JWT를 생성하는 static 편의 메서드이다. sd_hash는 전달한 SD-JWT 문자열의 SHA-256 해시를 Base64URL로 인코딩한 값이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | EC 또는 RSA 키 |
| audience | String | aud 클레임 값 | M | 보통 검증자 식별자 |
| nonce | String | nonce 클레임 값 | M | 재전송 방지용 |
| sdJwtString | String | sd_hash 계산용 SD-JWT 문자열 | M | 주어진 문자열 그대로 해시, 보통 `<issuer-jwt>~<disclosures>~`, null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | compact 직렬화된 서명된 KB-JWT | M | sd_hash 클레임 포함 |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, String audience, String nonce,
    String sdJwtString) throws SDJWTException
```

### 사용 예시
```java
String sdJwtForHash = "eyJhbG...~WyJzYWx0...~";
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, "https://verifier.example.com", "nonce-123", sdJwtForHash
);
```

<br>

### 5.10. createKeyBindingJWT (Static, X5C)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`헤더에 보유자의 X.509 인증서 체인을 넣고 audience, nonce 클레임을 가진 Key Binding JWT를 생성하는 static 편의 메서드이다. sd_hash는 포함하지 않는다. SDJWTVerifier는 sd_hash가 없는 KB-JWT를 거부하므로 이 SDK로 검증할 제시에는 5.11을 사용한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | EC 또는 RSA 키 |
| x5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |
| audience | String | aud 클레임 값 | M | 보통 검증자 식별자 |
| nonce | String | nonce 클레임 값 | M | 재전송 방지용 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | compact 직렬화된 서명된 KB-JWT | M | 헤더에 x5c 포함 |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, List<String> x5cChain,
    String audience, String nonce) throws SDJWTException
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...");
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, holderX5c, "https://verifier.example.com", "nonce-123"
);
```

<br>

### 5.11. createKeyBindingJWT (Static, X5C, SD Hash)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`헤더에 보유자의 X.509 인증서 체인을 넣고 audience, nonce, sd_hash 클레임을 가진 Key Binding JWT를 생성하는 static 편의 메서드이다. sd_hash는 전달한 SD-JWT 문자열의 SHA-256 해시이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | EC 또는 RSA 키 |
| x5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |
| audience | String | aud 클레임 값 | M | 보통 검증자 식별자 |
| nonce | String | nonce 클레임 값 | M | 재전송 방지용 |
| sdJwtString | String | sd_hash 계산용 SD-JWT 문자열 | M | 주어진 문자열 그대로 해시, 보통 `<issuer-jwt>~<disclosures>~`, null 불가 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | compact 직렬화된 서명된 KB-JWT | M | 헤더에 x5c, 페이로드에 sd_hash 포함 |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, List<String> x5cChain,
    String audience, String nonce, String sdJwtString) throws SDJWTException
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...");
String sdJwtForHash = "eyJhbG...~WyJzYWx0...~";

String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey, holderX5c,
    "https://verifier.example.com", "nonce-123", sdJwtForHash
);
```

<br>

# 인터페이스 목록

## CompactSigner

### 인터페이스명
`CompactSigner`

### 패키지
`org.omnione.did.sdjwt.core.oid4vci`

### 설명
`외부 서명 모듈과 연동하기 위한 함수형 인터페이스이다. HSM, WalletManager, 보안 영역 같은 외부 모듈에 서명을 위임할 때 사용한다. 구현체는 키 식별자와 해시 바이트를 받아 서명 바이트를 반환한다. ECDSASigner는 JWS 서명 입력의 32바이트 SHA-256 다이제스트를 전달한다. 반환 서명은 64바이트 R||S 값, 첫 바이트가 0x1f 또는 0x20이고 뒤에 R||S가 오는 65바이트 값, DER 인코딩된 ECDSA 서명 중 하나여야 하며, 그 밖의 형식이면 SDJWTException이 발생한다.`

### 메서드

| Method | Parameters | Return | Description |
|--------|-----------|--------|-------------|
| sign | String keyId, byte[] hash | byte[] | keyId로 식별되는 키로 주어진 해시에 서명한다 |

### 선언부
```java
@FunctionalInterface
public interface CompactSigner {
    byte[] sign(String keyId, byte[] hash) throws SDJWTException;
}
```

### 사용 예시
```java
CompactSigner signer = (keyId, hash) -> {
    // WalletManager나 HSM에 서명 위임
    return walletManager.sign(keyId, hash);
};

OID4VCIssuer issuer = new OID4VCIssuer(signer, "did:omn:issuer#key1", "Secp256r1");
```

<br>

## JWSSigner

### 인터페이스명
`JWSSigner`

### 패키지
`org.omnione.did.sdjwt.crypto`

### 설명
`JWS(JSON Web Signature) 서명을 위한 인터페이스이다. EC 키용 ECDSASigner와 RSA 키용 RSASSASigner가 이 인터페이스를 구현한다. sign 메서드는 서명 입력 문자열(header.payload)을 받아 서명 바이트를 반환한다. ECDSASigner와 RSASSASigner 절을 참조한다.`

### 메서드

| Method | Parameters | Return | Description |
|--------|-----------|--------|-------------|
| sign | String signingInput | byte[] | JWS 서명 입력에 서명하고 서명 바이트를 반환한다 |

### 선언부
```java
public interface JWSSigner {
    byte[] sign(String signingInput) throws SDJWTException;
}
```

### 사용 예시
```java
JWSSigner signer = new ECDSASigner(ecPrivateKey);
byte[] signature = signer.sign(headerBase64 + "." + payloadBase64);
```

<br>

## JWSVerifier

### 인터페이스명
`JWSVerifier`

### 패키지
`org.omnione.did.sdjwt.crypto`

### 설명
`JWS(JSON Web Signature) 서명 검증을 위한 인터페이스이다. EC 키용 ECDSAVerifier와 RSA 키용 RSASSAVerifier가 이 인터페이스를 구현한다. verify 메서드는 SignedJWT를 받아 서명이 유효한지 반환한다. ECDSAVerifier와 RSASSAVerifier 절을 참조한다.`

### 메서드

| Method | Parameters | Return | Description |
|--------|-----------|--------|-------------|
| verify | SignedJWT signedJWT | boolean | JWS 서명을 검증하고 유효하면 true를 반환한다 |

### 선언부
```java
public interface JWSVerifier {
    boolean verify(SignedJWT signedJWT) throws SDJWTException;
}
```

### 사용 예시
```java
JWSVerifier verifier = new ECDSAVerifier(ecPublicKey);
SignedJWT signedJWT = SignedJWT.parse(jwtString);
boolean isValid = verifier.verify(signedJWT);
```

<br>

## ECDSASigner

### 클래스명
`ECDSASigner`

### 패키지
`org.omnione.did.sdjwt.crypto.impl`

### 설명
`ECDSASigner는 JWSSigner를 구현한다. sign 메서드는 JWSSigner 절을 참조한다. ES256 서명을 64바이트 R||S 값으로 만든다. ECPrivateKey를 사용하면 서명 입력을 SHA256withECDSA로 서명하므로 P-256 키만 지원한다. CompactSigner를 사용하면 키 ID와 서명 입력의 SHA-256 다이제스트를 CompactSigner.sign에 전달하고, 반환된 서명을 CompactSigner 절에 설명한 대로 변환한다.`

### 생성자

| Constructor | Description |
|-------------|-------------|
| `public ECDSASigner(ECPrivateKey privateKey)` | 주어진 EC 개인키로 서명한다. 여기서는 키를 검사하지 않으며, null이거나 잘못된 키는 sign에서 SDJWTException으로 실패한다 |
| `public ECDSASigner(CompactSigner compactSigner, String keyId)` | 외부 서명 모듈에 서명을 위임한다. compactSigner가 null이거나 keyId가 null 또는 빈 값이면 SDJWTException이 발생한다 |

### 선언부
```java
public class ECDSASigner implements JWSSigner {
    public ECDSASigner(ECPrivateKey privateKey)
    public ECDSASigner(CompactSigner compactSigner, String keyId)
    public byte[] sign(String signingInput) throws SDJWTException
}
```

### 사용 예시
```java
ECPrivateKey ecPrivateKey = ...; // P-256 개인키

SignedJWT jwt = new SignedJWT(
    Map.of("alg", "ES256", "typ", "JWT"),
    Map.of("iss", "did:omn:issuer"));
jwt.sign(new ECDSASigner(ecPrivateKey));
String compactJwt = jwt.serialize();
```

<br>

## ECDSAVerifier

### 클래스명
`ECDSAVerifier`

### 패키지
`org.omnione.did.sdjwt.crypto.impl`

### 설명
`ECDSAVerifier는 JWSVerifier를 구현한다. verify 메서드는 JWSVerifier 절을 참조한다. 서명 입력을 SHA256withECDSA로 검증한다. 64바이트 R||S 서명은 검증 전에 DER로 변환하고, 다른 길이의 서명은 DER로 간주하여 그대로 사용한다. JWT 헤더의 alg는 확인하지 않는다. 형식이 잘못된 서명이나 잘못된 키는 false를 반환하지 않고 SDJWTException을 던진다.`

### 생성자

| Constructor | Description |
|-------------|-------------|
| `public ECDSAVerifier(ECPublicKey publicKey)` | 주어진 EC 공개키(P-256)로 검증한다. 여기서는 키를 검사하지 않으며, null이거나 잘못된 키는 verify에서 SDJWTException으로 실패한다 |

### 선언부
```java
public class ECDSAVerifier implements JWSVerifier {
    public ECDSAVerifier(ECPublicKey publicKey)
    public boolean verify(SignedJWT signedJWT) throws SDJWTException
}
```

### 사용 예시
```java
SignedJWT jwt = SignedJWT.parse(compactJwt);
boolean valid = jwt.verify(new ECDSAVerifier(ecPublicKey));
```

<br>

## RSASSASigner

### 클래스명
`RSASSASigner`

### 패키지
`org.omnione.did.sdjwt.crypto.impl`

### 설명
`RSASSASigner는 JWSSigner를 구현한다. sign 메서드는 JWSSigner 절을 참조한다. RS256 서명(SHA256withRSA, RSASSA-PKCS1-v1_5)을 만들며, 서명 길이는 키 모듈러스의 바이트 길이와 같다.`

### 생성자

| Constructor | Description |
|-------------|-------------|
| `public RSASSASigner(RSAPrivateKey privateKey)` | 주어진 RSA 개인키로 서명한다. 여기서는 키를 검사하지 않으며, null이거나 잘못된 키는 sign에서 SDJWTException으로 실패한다 |

### 선언부
```java
public class RSASSASigner implements JWSSigner {
    public RSASSASigner(RSAPrivateKey privateKey)
    public byte[] sign(String signingInput) throws SDJWTException
}
```

### 사용 예시
```java
SignedJWT jwt = new SignedJWT(
    Map.of("alg", "RS256", "typ", "JWT"),
    Map.of("iss", "did:omn:issuer"));
jwt.sign(new RSASSASigner(rsaPrivateKey));
```

<br>

## RSASSAVerifier

### 클래스명
`RSASSAVerifier`

### 패키지
`org.omnione.did.sdjwt.crypto.impl`

### 설명
`RSASSAVerifier는 JWSVerifier를 구현한다. verify 메서드는 JWSVerifier 절을 참조한다. RS256 서명을 SHA256withRSA로 검증한다. 모듈러스 길이보다 짧은 서명은 앞쪽을 0으로 채운 뒤 검증한다. JWT 헤더의 alg는 확인하지 않는다. 형식이 잘못된 서명은 형식에 따라 false를 반환하거나 SDJWTException을 던진다.`

### 생성자

| Constructor | Description |
|-------------|-------------|
| `public RSASSAVerifier(RSAPublicKey publicKey)` | 주어진 RSA 공개키로 검증한다. 여기서는 키를 검사하지 않으며, null 키는 verify에서 실패한다 |

### 선언부
```java
public class RSASSAVerifier implements JWSVerifier {
    public RSASSAVerifier(RSAPublicKey publicKey)
    public boolean verify(SignedJWT signedJWT) throws SDJWTException
}
```

### 사용 예시
```java
SignedJWT jwt = SignedJWT.parse(compactJwt);
boolean valid = jwt.verify(new RSASSAVerifier(rsaPublicKey));
```

<br>

# 데이터 모델

## SDJWT

### 클래스명
`SDJWT`

### 패키지
`org.omnione.did.sdjwt.datamodel`

### 설명
`SD-JWT(Selective Disclosure JWT)의 전체 구조를 표현하는 데이터 모델이다. 크리덴셜 JWT, 0개 이상의 Disclosure, Key Binding JWT(선택)로 구성된다. 문자열에서 파싱하고 SD-JWT compact 형식으로 다시 직렬화할 수 있다.`

### 필드

| Field | Type | Description | **M/O** | **비고** |
|-------|------|-------------|---------|----------|
| credentialJwt | String | 발급자가 서명한 크리덴셜 JWT | M | compact JWS 형식 |
| disclosures | List\<Disclosure\> | Disclosure 목록 | M | 비어 있을 수 있음 |
| keyBindingJwt | String | 보유자가 서명한 Key Binding JWT | O | VP 토큰에 포함 |

### 생성자

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| SDJWT | String credentialJwt, Collection\<Disclosure\> disclosures | KB-JWT 없이 SD-JWT를 생성한다. credentialJwt가 null이거나 빈 값이면 SDJWTException이 발생한다 |
| SDJWT | String credentialJwt, Collection\<Disclosure\> disclosures, String keyBindingJwt | KB-JWT를 포함한 SD-JWT를 생성한다. keyBindingJwt가 null이거나 공백이면 없는 것으로 처리한다 |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| getCredentialJwt() | String | 크리덴셜 JWT를 반환한다 |
| getDisclosures() | List\<Disclosure\> | 읽기 전용 Disclosure 목록을 반환한다 |
| getKeyBindingJwt() | String | Key Binding JWT를 반환한다(없으면 null) |
| hasKeyBindingJwt() | boolean | KB-JWT 포함 여부를 반환한다 |
| getDisclosureCount() | int | Disclosure 개수를 반환한다 |
| hasDisclosures() | boolean | Disclosure가 있으면 true를 반환한다 |
| static parse(String sdJwtString) | SDJWT | SD-JWT 문자열을 파싱한다. 빈 구성 요소는 건너뛰고, JWT 형식인 마지막 구성 요소는 KB-JWT가 된다. 입력이 null 또는 빈 값이거나 크리덴셜 JWT나 Disclosure가 잘못되면 SDJWTException이 발생한다 |
| toString() | String | SD-JWT compact 형식으로 직렬화하며, KB-JWT가 없으면 "~"로 끝난다. Disclosure는 getDisclosure()로 다시 인코딩된다 |

### 직렬화 형식
```
<credential-jwt>~<disclosure1>~<disclosure2>~...~<key-binding-jwt>
```

<br>

## Disclosure

### 클래스명
`Disclosure`

### 패키지
`org.omnione.did.sdjwt.datamodel`

### 설명
`SD-JWT에서 선택적으로 공개 가능한 개별 클레임을 표현하는 데이터 모델이다. salt, 클레임 이름(객체 속성인 경우), 클레임 값을 담은 JSON 배열을 Base64URL로 인코딩한 형식이다. Disclosure를 해시하면 JWT 페이로드의 _sd 배열에 들어가는 다이제스트가 된다.`

### 필드

| Field | Type | Description | **M/O** | **비고** |
|-------|------|-------------|---------|----------|
| salt | String | 랜덤 salt 값 | M | 고유성 보장 |
| claimName | String | 클레임 이름 | O | 배열 요소의 경우 null |
| claimValue | Object | 클레임 값 | M | JSON 직렬화 가능한 값 |

### 생성자

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| Disclosure | String salt, String claimName, Object claimValue | salt를 지정하여 객체 속성 Disclosure를 생성한다. salt와 claimName은 null 또는 빈 값 불가 |
| Disclosure | Object claimValue | 무작위 salt로 배열 요소 Disclosure를 생성한다 |
| Disclosure | String salt, Object claimValue | salt를 지정하여 배열 요소 Disclosure를 생성한다. salt는 null 또는 빈 값 불가 |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| static forObjectProperty(String claimName, Object claimValue) | Disclosure | 무작위 salt로 객체 속성 Disclosure를 생성하는 팩토리 메서드 |
| getSalt() | String | salt 값을 반환한다 |
| getClaimName() | String | 클레임 이름을 반환한다(배열 요소는 null) |
| getClaimValue() | Object | 클레임 값을 반환한다 |
| isArrayElement() | boolean | claimName이 null이면 true를 반환한다 |
| getDisclosure() | String | salt, 이름, 값을 compact JSON으로 다시 인코딩한 Base64URL Disclosure를 반환한다(파싱한 Disclosure의 원래 문자열을 반환하지 않음) |
| digest() | String | 기본 해시 알고리즘으로 다이제스트를 계산한다 |
| digest(String hashAlgorithm) | String | 지정한 알고리즘으로 다이제스트를 계산한다. 파싱한 Disclosure는 원래 문자열로 해시한다. 지원하지 않는 알고리즘이면 SDJWTException이 발생한다 |
| toArrayElement() | Map\<String, Object\> | sha-256으로 계산한 {"...": 다이제스트}를 반환한다 |
| toArrayElement(String hashAlgorithm) | Map\<String, Object\> | 지정한 알고리즘으로 계산한 {"...": 다이제스트}를 반환한다 |
| static parse(String disclosureString) | Disclosure | 배열 요소가 2개 또는 3개인 Base64URL Disclosure를 파싱한다. 올바른 Disclosure가 아니면 SDJWTException이 발생한다 |

### Disclosure 형식(디코딩)
```json
["salt", "claimName", claimValue]   // 객체 속성
["salt", claimValue]                 // 배열 요소
```

<br>

## DisclosureFrame

### 클래스명
`DisclosureFrame`

### 패키지
`org.omnione.did.sdjwt.datamodel`

### 설명
`subject 클레임 Map에서 선택적 공개 대상 클레임을 지정하는 프레임 구조이다. 클레임 Map과 비슷한 구조로, "_sd" 배열에 선택적 공개할 필드 이름을 나열한다. 중첩 프레임으로 중첩 객체의 구조화된 선택적 공개를 지원한다.`

### 필드

| Field | Type | Description | **M/O** | **비고** |
|-------|------|-------------|---------|----------|
| sdFieldNames | List\<String\> | 선택적 공개 대상 필드 이름 목록 | M | "_sd" 키로 표현 |
| nestedFrames | Map\<String, DisclosureFrame\> | 하위 객체용 중첩 프레임 | M | 중첩 필드 이름이 키 |

### 생성자

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| DisclosureFrame | (없음) | 빈 프레임을 생성한다 |
| DisclosureFrame | List\<String\> sdFieldNames | 초기 선택적 공개 필드로 프레임을 생성한다 |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| addSdField(String fieldName) | DisclosureFrame | 선택적 공개 대상 필드를 추가한다. 중복은 무시한다. 이름이 null, 빈 값, "_sd"이면 SDJWTException이 발생한다 |
| addSdFields(List\<String\> fieldNames) | DisclosureFrame | 여러 선택적 공개 대상 필드를 추가한다 |
| addNestedFrame(String nestedFieldName, DisclosureFrame nestedFrame) | DisclosureFrame | 중첩 DisclosureFrame을 추가하거나 대체한다. 이름이 null, 빈 값, "_sd"이거나 프레임이 null이면 SDJWTException이 발생한다 |
| getSdFieldNames() | List\<String\> | 읽기 전용 선택적 공개 필드 목록을 반환한다 |
| getNestedFrames() | Map\<String, DisclosureFrame\> | 읽기 전용 중첩 프레임 Map을 반환한다 |
| isSdField(String fieldName) | boolean | 선택적 공개 대상 필드인지 확인한다 |
| hasNestedFrame(String fieldName) | boolean | 중첩 프레임이 있는 필드인지 확인한다 |
| getNestedFrame(String fieldName) | DisclosureFrame | 중첩 프레임을 반환한다(없으면 null) |
| hasSelectiveDisclosures() | boolean | 선택적 공개 필드나 중첩 프레임이 있으면 true를 반환한다 |
| validate(Map\<String, Object\> claims) | void | 참조한 클레임이 모두 있고 중첩 프레임이 Map을 가리키는지 확인한다. 아니면 SDJWTException이 발생한다 |
| static fromMap(Map\<String, Object\> frameMap) | DisclosureFrame | Map에서 프레임을 생성한다. "_sd"는 문자열 리스트, 그 밖의 값은 Map이어야 한다. null이면 빈 프레임을 반환한다 |
| static fromJson(String jsonString) | DisclosureFrame | JSON 문자열에서 프레임을 생성한다. null, 빈 값, 잘못된 JSON이면 SDJWTException이 발생한다 |
| toMap() | Map\<String, Object\> | Map 형태로 변환한다 |
| toJson() | String | JSON 문자열로 변환한다 |

### JSON 형식 예시
```json
{
  "_sd": ["name", "age"],
  "address": {
    "_sd": ["street", "zipCode"]
  }
}
```

<br>

## SDJWTClaimsSet

### 클래스명
`SDJWTClaimsSet`

### 패키지
`org.omnione.did.sdjwt.core.oid4vp` (SDJWTVerifier의 static 중첩 클래스, SDJWTVerifier.SDJWTClaimsSet으로 참조)

### 설명
`SD-JWT 검증 결과를 표현하는 데이터 모델이다. 병합된 클레임 셋(_sd와 _sd_alg를 제거한 기본 JWT 클레임과 공개된 클레임)과 검증된 Disclosure 목록을 담는다. 타입별로 클레임에 접근하는 편의 메서드를 제공한다.`

### 필드

| Field | Type | Description | **M/O** | **비고** |
|-------|------|-------------|---------|----------|
| claims | Map\<String, Object\> | 검증된 전체 클레임의 읽기 전용 Map | M | 기본 클레임 + 공개된 클레임 |
| disclosures | List\<Disclosure\> | 검증된 Disclosure의 읽기 전용 목록 | M | |

### 생성자

| Constructor | Parameters | Description |
|-------------|------------|-------------|
| SDJWTClaimsSet | Map\<String, Object\> claims, List\<Disclosure\> disclosures | 병합된 클레임과 Disclosure로 클레임 셋을 생성한다. 두 인자는 복사되며 null 불가 |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| getClaims() | Map\<String, Object\> | 검증된 전체 클레임을 반환한다 |
| getDisclosures() | List\<Disclosure\> | 검증된 전체 Disclosure를 반환한다 |
| getClaim(String name) | Object | 특정 클레임 값을 반환한다 |
| getStringClaim(String name) | String | 클레임의 toString() 값을 반환한다(없으면 null) |
| getLongClaim(String name) | Long | 클레임이 숫자이면 Long으로, 아니면 null을 반환한다 |
| getBooleanClaim(String name) | Boolean | 클레임이 Boolean이면 그 값을, 아니면 null을 반환한다 |
| getClaimNames() | Set\<String\> | 전체 클레임 이름을 반환한다 |
| hasClaim(String name) | boolean | 클레임이 있는지 확인한다 |

### 사용 예시
```java
SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(sdJwtString);

String issuer = claimsSet.getStringClaim("iss");
String name = claimsSet.getStringClaim("name");
Long age = claimsSet.getLongClaim("age");
boolean hasEmail = claimsSet.hasClaim("email");
Set<String> allNames = claimsSet.getClaimNames();
```

<br>

## SignedJWT

### 클래스명
`SignedJWT`

### 패키지
`org.omnione.did.sdjwt.crypto`

### 설명
`compact JWS(header.payload.signature)를 표현한다. OID4VCIssuer, KeyBindingJWTBuilder, SDJWTVerifier가 내부에서 사용하며 JWSVerifier 구현체가 전달받는다. compact 문자열에서 파싱하거나, 헤더와 페이로드 Map으로 만든 뒤 JWSSigner로 서명할 수 있다. alg 헤더를 서명기나 검증기와 비교하지 않는다.`

### 필드

| Field | Type | Description | **M/O** | **비고** |
|-------|------|-------------|---------|----------|
| header | String | Base64URL로 인코딩된 헤더 | M | getHeader()에서 필요할 때 디코딩 |
| payload | String | Base64URL로 인코딩된 페이로드 | M | getJWTClaimsSet()에서 필요할 때 디코딩 |
| signature | String | Base64URL로 인코딩된 서명 | O | Map으로 만든 JWT는 sign() 호출 전까지 null |

### 생성자

| Constructor | Description |
|-------------|-------------|
| `public SignedJWT(String header, String payload, String signature)` | 이미 인코딩된 구성 요소를 디코딩이나 검증 없이 감싼다 |
| `public SignedJWT(Map<String, Object> headerMap, Map<String, Object> payloadMap) throws SDJWTException` | Map을 Base64URL JSON으로 인코딩한다. Map을 직렬화할 수 없으면 SDJWTException이 발생한다. serialize() 전에 sign()을 호출해야 한다 |

### 주요 메서드

| Method | Description |
|--------|-------------|
| `public static SignedJWT parse(String jwtString) throws SDJWTException` | 문자열을 "."으로 나누며 정확히 세 부분이 아니면 SDJWTException이 발생한다. 여기서는 디코딩하지 않는다 |
| `public Map<String, Object> getJWTClaimsSet() throws SDJWTException` | 디코딩한 페이로드 JSON을 Map으로 반환한다. 디코딩할 수 없으면 SDJWTException이 발생한다 |
| `public Map<String, Object> getHeader() throws SDJWTException` | 디코딩한 헤더 JSON을 Map으로 반환한다. 디코딩할 수 없으면 SDJWTException이 발생한다 |
| `public String getSigningInput()` | header + "." + payload를 반환한다 |
| `public byte[] getSignatureBytes()` | 디코딩한 서명의 복사본을 반환한다(서명이 없으면 null) |
| `public void sign(JWSSigner signer) throws SDJWTException` | 서명 입력에 서명하고 서명을 저장한다 |
| `public String serialize()` | compact JWS를 반환한다. Map으로 만들고 서명하지 않은 JWT는 null을 반환한다 |
| `public boolean verify(JWSVerifier verifier) throws SDJWTException` | verifier.verify(this)를 반환한다 |

### 사용 예시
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

## SDJWTValidator.ValidationResult

### 클래스명
`SDJWTValidator.ValidationResult`

### 패키지
`org.omnione.did.sdjwt.core.validator` (SDJWTValidator의 static 중첩 클래스)

### 설명
`SDJWTValidator.validate와 SDJWTValidator.validateDisclosure가 반환하는 결과이다. 리스트와 Map은 생성 시 복사되며 읽기 전용 뷰로 반환된다. validate 후 메타데이터에는 credentialJwtAlgorithm, credentialJwtType, sdHashAlgorithm, sdArraySize, hasIssuer, hasSubject, hasAudience, hasExpiration, hasIssuedAt, validDisclosures, arrayElementDisclosures, objectPropertyDisclosures, uniqueClaimNames, keyBindingJwtAlgorithm, keyBindingJwtHasAudience, keyBindingJwtHasNonce, keyBindingJwtHasIssuedAt, sdArrayDigests, disclosureDigests, digestsMatch, credentialJwtPresent, disclosureCount, keyBindingJwtPresent가 들어갈 수 있다.`

### 필드

| Field | Type | Description | **M/O** | **비고** |
|-------|------|-------------|---------|----------|
| valid | boolean | 오류가 없으면 true | M | |
| errors | List\<String\> | 오류 메시지 | M | 비어 있을 수 있음 |
| warnings | List\<String\> | 경고 메시지 | M | 비어 있을 수 있음 |
| metadata | Map\<String, Object\> | 검사 중 수집한 값 | M | 키는 위 설명 참조 |

### 생성자

| Constructor | Description |
|-------------|-------------|
| `public ValidationResult(boolean valid, List<String> errors, List<String> warnings, Map<String, Object> metadata)` | 리스트와 Map을 복사한다. 인자는 null 불가 |

### 주요 메서드

| Method | Description |
|--------|-------------|
| `public boolean isValid()` | 유효 여부를 반환한다 |
| `public List<String> getErrors()` | 오류 메시지를 반환한다 |
| `public List<String> getWarnings()` | 경고 메시지를 반환한다 |
| `public Map<String, Object> getMetadata()` | 메타데이터를 반환한다 |
| `public boolean hasErrors()` | 오류가 하나 이상 있으면 true를 반환한다 |
| `public boolean hasWarnings()` | 경고가 하나 이상 있으면 true를 반환한다 |

### 사용 예시
```java
SDJWTValidator.ValidationResult result = new SDJWTValidator().validate(SDJWT.parse(sdJwtVC));

if (!result.isValid()) {
    throw new IllegalStateException(String.join(", ", result.getErrors()));
}
Object disclosureCount = result.getMetadata().get("disclosureCount");
```

<br>

# 보조 유틸리티

SDK 구현을 돕는 보조 클래스다. 같은 일을 하는 주요 API가 있으면 주요 API를 쓰는 것을 권장한다. 클래스의 메서드는 static이며, Base64UrlUtils, HashUtils, SaltGenerator는 인스턴스를 만들 수 없다.

## Base64UrlUtils

패키지: `org.omnione.did.sdjwt.util`. 패딩 없이 인코딩하고 URL 안전 알파벳으로 디코딩한다.

| Method | Description |
|--------|-------------|
| `public static String encode(byte[] data)` | 바이트를 패딩 없는 Base64URL로 인코딩한다. data가 null이면 SDJWTException이 발생한다 |
| `public static String encode(String data)` | 문자열의 UTF-8 바이트를 인코딩한다. data가 null이면 SDJWTException이 발생한다 |
| `public static byte[] decode(String encoded)` | Base64URL 문자열을 패딩 유무와 관계없이 디코딩한다. encoded가 null이거나 잘못되면 SDJWTException이 발생한다 |
| `public static String decodeToString(String encoded)` | Base64URL 문자열을 디코딩하여 UTF-8 텍스트로 반환한다. 예외는 decode와 같다 |
| `public static boolean isValid(String encoded)` | 문자열이 비어 있지 않고 디코딩할 수 있으면 true를 반환한다 |
| `public static void validate(String encoded)` | isValid가 false이면 SDJWTException을 던진다 |

## HashUtils

패키지: `org.omnione.did.sdjwt.util`. 지원 알고리즘은 sha-1, sha-256, sha-384, sha-512, sha3-256, sha3-384, sha3-512이며 대소문자를 구분하지 않는다. 상수 `DEFAULT_HASH_ALGORITHM`은 "sha-256"이다. 다이제스트는 입력의 US-ASCII 바이트로 계산한 패딩 없는 Base64URL 값이다.

| Method | Description |
|--------|-------------|
| `public static String getDefaultHashAlgorithm()` | "sha-256"을 반환한다 |
| `public static boolean isSupportedHashAlgorithm(String algorithm)` | 지원 알고리즘이면 true, null이면 false를 반환한다 |
| `public static Set<String> getSupportedAlgorithms()` | 변경할 수 없는 지원 알고리즘 이름 집합을 반환한다 |
| `public static String computeDigest(String input, String algorithm)` | input의 다이제스트를 반환한다. input이 null이거나 지원하지 않는 알고리즘이면 SDJWTException이 발생한다 |
| `public static String computeDigest(String input)` | computeDigest(input, "sha-256")과 같다 |
| `public static String[] computeDigests(String[] inputs, String algorithm)` | 각 입력의 다이제스트를 반환한다. inputs가 null이면 SDJWTException이 발생한다 |
| `public static String[] computeDigests(String[] inputs)` | computeDigests(inputs, "sha-256")과 같다 |
| `public static boolean verifyDigest(String input, String expectedDigest, String algorithm)` | input의 다이제스트가 expectedDigest와 같으면 true를 반환한다. expectedDigest가 null이면 SDJWTException이 발생한다 |
| `public static boolean verifyDigest(String input, String expectedDigest)` | "sha-256"을 사용하는 verifyDigest와 같다 |
| `public static int getHashLength(String algorithm)` | 다이제스트 길이(바이트)를 반환한다. 지원하지 않는 알고리즘이면 SDJWTException이 발생한다 |
| `public static int getSecurityStrength(String algorithm)` | 보안 강도(비트, sha-1은 80)를 반환한다. 지원하지 않는 알고리즘이면 SDJWTException이 발생한다 |
| `public static String getRecommendedAlgorithm(int securityLevel)` | 80, 128, 192, 256에 대해 sha-1, sha-256, sha-384, sha-512를 반환한다. 다른 값이면 SDJWTException이 발생한다 |
| `public static boolean isSecureAlgorithm(String algorithm)` | sha-1이 아닌 지원 알고리즘이면 true를 반환한다 |
| `public static void validateSecureAlgorithm(String algorithm)` | 지원하지 않는 알고리즘이거나 sha-1이면 SDJWTException을 던진다 |

## SaltGenerator

패키지: `org.omnione.did.sdjwt.util`. salt는 SecureRandom으로 만든 난수 바이트를 패딩 없는 Base64URL로 인코딩한 값이다. 상수 `DEFAULT_SALT_LENGTH`, `MIN_SALT_LENGTH`, `MAX_SALT_LENGTH`는 각각 16, 8, 64바이트이다.

| Method | Description |
|--------|-------------|
| `public static String generate()` | 16바이트 salt를 반환한다 |
| `public static String generate(int lengthInBytes)` | 지정한 길이의 salt를 반환한다. 길이가 8 미만이거나 64를 넘으면 SDJWTException이 발생한다 |
| `public static String[] generateMultiple(int count)` | 16바이트 salt를 count개 반환한다. count가 음수이면 SDJWTException이 발생한다 |
| `public static String[] generateMultiple(int count, int lengthInBytes)` | 지정한 길이의 salt를 count개 반환한다. count가 음수이거나 길이가 범위를 벗어나면 SDJWTException이 발생한다 |
| `public static boolean isValid(String salt)` | salt를 디코딩한 길이가 8~64바이트이면 true를 반환한다 |
| `public static void validateSalt(String salt)` | salt가 null, 빈 값, Base64URL이 아니거나 길이가 8~64바이트가 아니면 SDJWTException을 던진다 |

## SimpleJWTDecoder

패키지: `org.omnione.did.sdjwt.util`. compact JWT를 확인용으로만 디코딩한다. 서명을 검증하지 않으므로 신뢰 판단에는 SDJWTVerifier 또는 JWSVerifier와 SignedJWT를 사용한다.

| Method | Description |
|--------|-------------|
| `public static SimpleJWT parse(String jwtString)` | 헤더와 페이로드 JSON을 디코딩한다. 문자열이 null, 빈 값이거나 세 부분이 아니거나 올바른 JSON이 아니면 SDJWTException이 발생한다. 잘못된 Base64URL이면 IllegalArgumentException이 발생한다 |
| `public static boolean isJWTFormat(String input)` | 입력이 세 부분이고 헤더를 디코딩할 수 있으며 alg와 typ이 있으면 true를 반환한다. 헤더가 올바른 JSON이 아니면 SDJWTException이 발생한다 |

### SimpleJWTDecoder.SimpleJWT

parse가 반환하는 디코딩 결과이다.

| Method | Description |
|--------|-------------|
| `public SimpleJWT(JsonNode header, JsonNode payload, String signature)` | 디코딩된 구성 요소로 결과를 생성한다 |
| `public JsonNode getHeader()` | 헤더 JSON을 반환한다 |
| `public JsonNode getPayload()` | 페이로드 JSON을 반환한다 |
| `public String getSignature()` | Base64URL 서명 부분을 그대로 반환한다 |
| `public Map<String, Object> getPayloadAsMap()` | 페이로드를 Map으로 변환하여 반환한다 |
| `public Object getClaim(String claimName)` | 클레임을 JsonNode로 반환한다(없으면 null) |
| `public String getStringClaim(String claimName)` | 클레임을 텍스트로 반환한다(없으면 null) |
| `public Long getLongClaim(String claimName)` | 클레임을 long으로 변환하여 반환한다(변환할 수 없으면 0, 없으면 null) |
