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
- 일자: 2026-06-19
- 버전: v3.0.0

| 버전   | 일자         | 변경 내용                 |
| ------ |------------| ------------------------ |
| v3.0.0 | 2026-02-13 | 초안 작성                |
| v3.0.0 | 2026-06-19 | v3.0.0 공개 API 소스 기준 검토 및 누락 메서드 보완 |


<div style="page-break-after: always;"></div>

# 목차
- [APIs](#apis)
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
  - [2. OID4VPHandler](#2-oid4vphandler)
    - [2.1. createVPToken](#21-createvptoken)
    - [2.2. createVPToken (X5C)](#22-createvptoken-x5c)
    - [2.3. createVPTokenWithDcqlId](#23-createvptokenwithdcqlid)
    - [2.4. createVPTokenWithDcqlId (X5C)](#24-createvptokenwithdcqlid-x5c)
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
  - [4. SDJWTBuilder](#4-sdjwtbuilder)
    - [4.1. SDJWTBuilder (Constructor)](#41-sdjwtbuilder-constructor)
    - [4.2. claim](#42-claim)
    - [4.3. claims](#43-claims)
    - [4.4. selectivelyDisclosableClaim](#44-selectivelydisclosableclaim)
    - [4.5. selectivelyDisclosableClaims](#45-selectivelydisclosableclaims)
    - [4.6. issuer](#46-issuer)
    - [4.7. subject](#47-subject)
    - [4.8. verifiableCredentialType](#48-verifiablecredentialtype)
    - [4.9. confirmation](#49-confirmation)
    - [4.10. buildWithStructuredFrame](#410-buildwithstructuredframe)
    - [4.11. build](#411-build)
    - [4.12. 기타 공개 Builder API](#412-기타-공개-builder-api)
  - [5. KeyBindingJWTBuilder](#5-keybindingjwtbuilder)
    - [5.1. KeyBindingJWTBuilder (Constructor)](#51-keybindingjwtbuilder-constructor)
    - [5.2. audience](#52-audience)
    - [5.3. nonce](#53-nonce)
    - [5.4. build](#54-build)
    - [5.5. createKeyBindingJWT (Static)](#55-createkeybindingjwt-static)
    - [5.6. createKeyBindingJWT (Static, SD Hash)](#56-createkeybindingjwt-static-sd-hash)
    - [5.7. createKeyBindingJWT (Static, X5C)](#57-createkeybindingjwt-static-x5c)
    - [5.8. createKeyBindingJWT (Static, X5C, SD Hash)](#58-createkeybindingjwt-static-x5c-sd-hash)
    - [5.9. 기타 공개 Builder API](#59-기타-공개-builder-api)
- [인터페이스 목록](#인터페이스-목록)
  - [CompactSigner](#compactsigner)
  - [JWSSigner](#jwssigner)
  - [JWSVerifier](#jwsverifier)
- [데이터 모델](#데이터-모델)
  - [SDJWT](#sdjwt)
  - [Disclosure](#disclosure)
  - [DisclosureFrame](#disclosureframe)
  - [SDJWTClaimsSet](#sdjwtclaimsset)

# APIs

## 1. OID4VCIssuer

OID4VCIssuer 클래스는 SD-JWT VC(Selective Disclosure JSON Web Token Verifiable Credential) 발급을 위한 클래스이다. OID4VCI(OpenID for Verifiable Credential Issuance) 프로토콜에 따라 발급자가 선택적 공개가 가능한 VC를 생성할 수 있다.

### 1.1. OID4VCIssuer (Constructor - PrivateKey, KID)

### 클래스명
`OID4VCIssuer`

### 함수명
`OID4VCIssuer`

### 함수 설명
`발급자의 개인키와 KID(Key Identifier)로 OID4VCIssuer를 생성한다. JWT 헤더에 kid 필드가 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPrivateKey | PrivateKey | 발급자의 서명용 개인키 | M | ECPrivateKey 또는 RSAPrivateKey |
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
`발급자의 개인키와 X.509 인증서 체인으로 OID4VCIssuer를 생성한다. JWT 헤더에 kid 대신 x5c 필드가 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPrivateKey | PrivateKey | 발급자의 서명용 개인키 | M | ECPrivateKey 또는 RSAPrivateKey |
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
`CompactSigner를 이용하여 OID4VCIssuer를 생성한다. 외부 서명 모듈(예: WalletManager)을 활용할 수 있다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| compactSigner | CompactSigner | 외부 서명 인터페이스 | M | |
| issuerKid | String | 발급자의 Key Identifier (DID URL 형식) | M | "#" 구분자 포함 필수 |
| keyAlgorithm | String | 키 알고리즘 | M | 예: "Secp256r1", "Secp256k1" |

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
`CompactSigner와 X.509 인증서 체인으로 OID4VCIssuer를 생성한다. JWT 헤더에 kid 대신 x5c 필드가 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| compactSigner | CompactSigner | 외부 서명 인터페이스 | M | |
| keyId | String | 서명 작업용 키 식별자 | M | |
| keyAlgorithm | String | 키 알고리즘 | M | 예: "Secp256r1", "Secp256k1" |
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
`모든 클레임을 선택적 공개 가능하게 설정하여 VC를 발급한다. subjectClaims에 포함된 모든 클레임이 Disclosure로 처리된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | 예: "IdentityCredential" |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 모든 클레임이 선택적 공개 대상 |
| holderPublicKey | PublicKey | 보유자의 공개키 (키 바인딩용) | M | cnf.jwk에 포함됨 |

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
`DisclosureFrame을 사용하여 구조화된 선택적 공개로 VC를 발급한다. DisclosureFrame에서 지정한 클레임만 선택적 공개 대상이 된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | |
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
`Map 기반 DisclosureFrame으로 VC를 발급한다. Map에서 내부적으로 DisclosureFrame 객체를 생성하여 처리한다.`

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
`보유자의 x5c 인증서 체인으로 키 바인딩하여 VC를 발급한다. cnf 클레임에 보유자의 인증서 체인 정보가 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | 모든 클레임이 선택적 공개 대상 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |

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
`DisclosureFrame과 보유자의 x5c 인증서 체인을 사용하여 VC를 발급한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| credentialType | String | VC 타입 (vct 클레임) | M | |
| subjectClaims | Map\<String, Object\> | VC에 포함할 클레임 | M | |
| disclosureFrame | DisclosureFrame | 선택적 공개 대상 지정 프레임 | M | |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | Base64 인코딩된 DER 인증서 리스트 |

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
| holderJwk | Map\<String, Object\> | 보유자의 공개키 (JWK 형식) | M | "kty" 필드 필수 포함 |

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
    "x", "f83OJ3D2xF1Bg8vub9tLe1gHMzV76e8Tus9uPHvRVEU",
    "y", "x_FEzRu9m36HLN_tue659LNpXW6pCyStikYjKIWI5a0"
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
| holderJwk | Map\<String, Object\> | 보유자의 공개키 (JWK 형식) | M | "kty" 필드 필수 포함 |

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

DisclosureFrame frame = DisclosureFrame.builder()
    .selectivelyDisclosable("name")
    .selectivelyDisclosable("age")
    .build();

Map<String, Object> holderJwk = Map.of(
    "kty", "EC",
    "crv", "P-256",
    "x", "f83OJ3D2xF1Bg8vub9tLe1gHMzV76e8Tus9uPHvRVEU",
    "y", "x_FEzRu9m36HLN_tue659LNpXW6pCyStikYjKIWI5a0"
);

String sdJwtVc = issuer.issueCredential("IdentityCredential", claims, frame, holderJwk);
```

<br>

### 1.12. Issuer-signed 비공개 Claim

`issueCredentialWithIssuerSignedClaims`는 지정한 Claim을 issuer-signed JWT에
직접 포함하고 `subjectClaims`는 선택 공개 대상으로 유지합니다.
`DisclosureFrame`을 함께 받는 `issueCredential` 오버로드도 제공되며
PublicKey, Holder JWK, Holder X.509 바인딩 방식을 지원합니다.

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

## 2. OID4VPHandler

OID4VPHandler 클래스는 OID4VP(OpenID for Verifiable Presentations) 프로토콜에 따라 VP(Verifiable Presentation) 토큰을 생성하는 클래스이다. SD-JWT VC에서 요청된 클레임만 선택적으로 공개하여 VP 토큰을 생성한다.

### 2.1. createVPToken

### 클래스명
`OID4VPHandler`

### 함수명
`createVPToken`

### 함수 설명
`SD-JWT VC에서 요청된 클레임만 포함하여 VP 토큰을 생성한다. 보유자의 개인키로 Key Binding JWT를 서명하고 sd_hash를 포함한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | 발급받은 원본 VC |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| holderPrivateKey | PrivateKey | 보유자의 개인키 | M | KB-JWT 서명용 |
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
`보유자의 x5c 인증서 체인을 Key Binding JWT 헤더에 포함하여 VP 토큰을 생성한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | 발급받은 원본 VC |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| holderPrivateKey | PrivateKey | 보유자의 개인키 | M | KB-JWT 서명용 |
| holderX5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | KB-JWT 헤더에 포함 |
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
`DCQL(Digital Credentials Query Language) ID를 포함하여 VP 토큰을 생성한다. 결과는 JSON 래퍼 형식으로 반환된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| dcqlId | String | DCQL 크리덴셜 ID | M | |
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
`DCQL ID와 보유자의 x5c 인증서 체인을 포함하여 VP 토큰을 생성한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| sdJwtVC | String | SD-JWT VC 문자열 | M | |
| requestedClaims | Set\<String\> | 공개할 클레임 이름 집합 | M | |
| dcqlId | String | DCQL 크리덴셜 ID | M | |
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

## 3. SDJWTVerifier

SDJWTVerifier 클래스는 SD-JWT의 서명 검증, 시간 기반 클레임 검증, Key Binding JWT 검증, Disclosure 무결성 검증 등을 수행하는 클래스이다. 빌더 패턴을 통해 다양한 검증 옵션을 설정할 수 있다.

### 3.1. SDJWTVerifier (Constructor - IssuerPublicKey)

### 클래스명
`SDJWTVerifier`

### 함수명
`SDJWTVerifier`

### 함수 설명
`발급자의 공개키만으로 검증기를 생성한다. 보유자의 공개키는 크리덴셜 JWT의 cnf 클레임에서 추출한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPublicKey | PublicKey | 발급자의 공개키 | M | 크리덴셜 JWT 서명 검증용 |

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
`발급자와 보유자의 공개키로 검증기를 생성한다. 보유자의 공개키가 제공되면 cnf 클레임에서 추출하지 않고 이 키를 사용한다. DID Document 등 외부에서 보유자 키를 확인한 경우에 유용하다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuerPublicKey | PublicKey | 발급자의 공개키 | M | 크리덴셜 JWT 서명 검증용 |
| holderPublicKey | PublicKey | 보유자의 공개키 | M | KB-JWT 서명 검증용 |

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
`x5c 헤더 파라미터에서 발급자의 공개키를 추출하여 SD-JWT를 검증한다. 루트 CA 검증은 수행하지 않는다.`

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
`신뢰 루트 CA 인증서 목록을 포함하여 x5c 기반 검증을 수행한다. 인증서 체인이 신뢰할 수 있는 루트 CA로 종료되는지 검증한다.`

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
| expectedAudience | String | 기대하는 audience 값 | M | |
| expectedNonce | String | 기대하는 nonce 값 | M | |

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
| expectedAudience | String | 기대하는 audience 값 | M | |
| expectedNonce | String | 기대하는 nonce 값 | M | |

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
`시간 기반 검증(exp, iat, nbf)의 오차 허용 범위(clock skew)를 설정한다. 기본값은 60초이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| clockSkew | Duration | 오차 허용 시간 | M | 음수 불가 |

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
`Key Binding JWT의 최대 허용 유효 기간을 설정한다. KB-JWT의 iat 클레임이 이 기간보다 오래된 경우 검증이 실패한다. 기본값은 5분이다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| maxAge | Duration | 최대 허용 유효 기간 | M | 음수 불가 |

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
`Key Binding JWT가 필수인지 여부를 설정한다. true로 설정하면 KB-JWT가 없는 SD-JWT는 검증에 실패한다. 기본값은 false이다.`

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
`SD-JWT를 검증한다. 크리덴셜 JWT 서명 검증, 시간 기반 클레임 검증, Key Binding JWT 검증(있는 경우), Disclosure 무결성 검증을 수행한다.`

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
```

<br>

## 4. SDJWTBuilder

SDJWTBuilder 클래스는 SD-JWT를 구성하고 빌드하는 빌더 클래스이다. 일반 클레임과 선택적 공개 클레임을 설정하고, JWT 서명 함수를 통해 최종 SD-JWT를 생성한다.

### 4.1. SDJWTBuilder (Constructor)

### 클래스명
`SDJWTBuilder`

### 함수명
`SDJWTBuilder`

### 함수 설명
`SDJWTBuilder 인스턴스를 생성한다. 기본 해시 알고리즘은 sha-256이며, 사용자 지정 해시 알고리즘을 지정할 수도 있다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| - | - | 파라미터 없음 (기본 생성자) | - | 기본 해시 알고리즘: sha-256 |
| hashAlgorithm | String | 해시 알고리즘 | O | 예: "sha-256", "sha-384" |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 | M | |

### 함수 선언부
```java
public SDJWTBuilder()
public SDJWTBuilder(String hashAlgorithm)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder();

// 또는 사용자 지정 해시 알고리즘
SDJWTBuilder builder = new SDJWTBuilder("sha-384");
```

<br>

### 4.2. claim

### 클래스명
`SDJWTBuilder`

### 함수명
`claim`

### 함수 설명
`일반(비공개가 아닌) 클레임을 추가한다. 이 클레임은 항상 공개되며 선택적 공개 대상이 아니다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| name | String | 클레임 이름 | M | null 또는 빈 문자열 불가 |
| value | Object | 클레임 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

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

### 4.3. claims

### 클래스명
`SDJWTBuilder`

### 함수명
`claims`

### 함수 설명
`여러 일반 클레임을 한번에 추가한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| claims | Map\<String, Object\> | 클레임 맵 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder claims(Map<String, Object> claims)
```

### 사용 예시
```java
Map<String, Object> baseClaims = Map.of(
    "iss", "did:omn:issuer",
    "vct", "IdentityCredential"
);

SDJWTBuilder builder = new SDJWTBuilder()
    .claims(baseClaims);
```

<br>

### 4.4. selectivelyDisclosableClaim

### 클래스명
`SDJWTBuilder`

### 함수명
`selectivelyDisclosableClaim`

### 함수 설명
`선택적 공개 가능한 클레임을 추가한다. 이 클레임은 Disclosure로 변환되어 _sd 배열에 해시값으로 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| name | String | 클레임 이름 | M | |
| value | Object | 클레임 값 | M | |

또는

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| salt | String | 사용자 지정 솔트 값 | M | |
| name | String | 클레임 이름 | M | |
| value | Object | 클레임 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder selectivelyDisclosableClaim(String name, Object value)
public SDJWTBuilder selectivelyDisclosableClaim(String salt, String name, Object value)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaim("name", "John Doe")
    .selectivelyDisclosableClaim("age", 30);

// 사용자 지정 솔트 사용
builder.selectivelyDisclosableClaim("custom-salt-123", "email", "john@example.com");
```

<br>

### 4.5. selectivelyDisclosableClaims

### 클래스명
`SDJWTBuilder`

### 함수명
`selectivelyDisclosableClaims`

### 함수 설명
`여러 선택적 공개 가능한 클레임을 한번에 추가한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| claims | Map\<String, Object\> | 선택적 공개 클레임 맵 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder selectivelyDisclosableClaims(Map<String, Object> claims)
```

### 사용 예시
```java
Map<String, Object> sdClaims = Map.of(
    "name", "John Doe",
    "age", 30,
    "email", "john@example.com"
);

SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaims(sdClaims);
```

<br>

### 4.6. issuer

### 클래스명
`SDJWTBuilder`

### 함수명
`issuer`

### 함수 설명
`iss(발급자) 클레임을 설정한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| issuer | String | 발급자 식별자 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder issuer(String issuer)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer");
```

<br>

### 4.7. subject

### 클래스명
`SDJWTBuilder`

### 함수명
`subject`

### 함수 설명
`sub(주체) 클레임을 설정한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| subject | String | 주체 식별자 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder subject(String subject)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .subject("did:omn:holder");
```

<br>

### 4.8. verifiableCredentialType

### 클래스명
`SDJWTBuilder`

### 함수명
`verifiableCredentialType`

### 함수 설명
`vct(Verifiable Credential Type) 클레임을 설정한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| vct | String | VC 타입 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder verifiableCredentialType(String vct)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .verifiableCredentialType("IdentityCredential");
```

<br>

### 4.9. confirmation

### 클래스명
`SDJWTBuilder`

### 함수명
`confirmation`

### 함수 설명
`cnf(확인) 클레임을 설정한다. 보유자의 공개키 또는 인증서 체인 정보를 포함한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| cnf | Map\<String, Object\> | cnf 클레임 맵 | M | "jwk" 또는 "kid" 포함 |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder confirmation(Map<String, Object> cnf)
```

### 사용 예시
```java
Map<String, Object> cnf = Map.of(
    "jwk", Map.of(
        "kty", "EC",
        "crv", "P-256",
        "x", "f83OJ3D...",
        "y", "x_FEzR..."
    )
);

SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .confirmation(cnf);
```

<br>

### 4.10. buildWithStructuredFrame

### 클래스명
`SDJWTBuilder`

### 함수명
`buildWithStructuredFrame`

### 함수 설명
`DisclosureFrame을 사용하여 구조화된 선택적 공개를 설정한다. 중첩 객체에 대한 부분적 선택적 공개를 지원한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| subjectClaims | Map\<String, Object\> | 전체 클레임 맵 | M | |
| disclosureFrame | DisclosureFrame | 선택적 공개 프레임 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWTBuilder | SDJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public SDJWTBuilder buildWithStructuredFrame(Map<String, Object> subjectClaims,
    DisclosureFrame disclosureFrame)
```

### 사용 예시
```java
Map<String, Object> claims = new LinkedHashMap<>();
claims.put("name", "John Doe");
claims.put("address", Map.of(
    "street", "123 Main St",
    "city", "Seoul",
    "country", "Korea"
));

DisclosureFrame frame = new DisclosureFrame()
    .addSdField("name")
    .addNestedFrame("address", new DisclosureFrame()
        .addSdField("street")
        .addSdField("city")
    );

SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .buildWithStructuredFrame(claims, frame);
```

<br>

### 4.11. build

### 클래스명
`SDJWTBuilder`

### 함수명
`build`

### 함수 설명
`설정된 클레임과 Disclosure로 SD-JWT를 빌드한다. JWT 서명 함수를 통해 페이로드를 서명하고 최종 SDJWT 객체를 반환한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| jwtSigner | Function\<String, String\> | JWT 서명 함수 | M | 입력: 페이로드 JSON, 출력: 서명된 JWT |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| SDJWT | 빌드된 SDJWT 객체 | M | |

### 함수 선언부
```java
public SDJWT build(Function<String, String> jwtSigner)
```

### 사용 예시
```java
SDJWTBuilder builder = new SDJWTBuilder()
    .issuer("did:omn:issuer")
    .selectivelyDisclosableClaim("name", "John Doe")
    .selectivelyDisclosableClaim("age", 30);

SDJWT sdJwt = builder.build(payloadJson -> {
    // JWT 서명 로직
    return signJwt(payloadJson, privateKey);
});

String serialized = sdJwt.toString();
```

<br>

### 4.12. 기타 공개 Builder API

다음 메서드도 v3.0.0 `SDJWTBuilder`의 공개 API입니다. 모든 설정 메서드는 별도 표기가 없으면 현재 Builder를 반환합니다.

| 선언 | 설명 |
|------|------|
| `SDJWTBuilder(String hashAlgorithm)` | 사용할 해시 알고리즘을 지정하여 Builder 생성 |
| `selectivelyDisclosableClaim(String salt, String name, Object value)` | Salt를 직접 지정한 선택 공개 Claim 추가 |
| `disclosure(Disclosure disclosure)` | 미리 생성한 Disclosure 추가 |
| `includeHashAlgorithm(boolean include)` | Payload에 `_sd_alg` 포함 여부 설정 |
| `decoyDigests(int count)` | Decoy digest 개수 설정 |
| `audience(String audience)` | `aud` Claim 설정 |
| `issuedAtNow()` | 현재 시각으로 `iat` Claim 설정 |
| `issuedAt(Instant issuedAt)` | 지정 시각으로 `iat` Claim 설정 |
| `expirationTime(Instant expirationTime)` | `exp` Claim 설정 |
| `expiresIn(long amount, ChronoUnit unit)` | 현재 시각 기준 만료 시각 설정 |
| `notBefore(Instant notBefore)` | `nbf` Claim 설정 |
| `jwtId(String jwtId)` | `jti` Claim 설정 |
| `Map<String, Object> buildPayload()` | 서명 전 Payload 생성 |
| `List<Disclosure> getDisclosures()` | 읽기 전용 Disclosure 목록 반환 |
| `Map<String, Object> getClaims()` | 읽기 전용 Claim Map 반환 |
| `String getHashAlgorithm()` | 현재 해시 알고리즘 반환 |

<br>

## 5. KeyBindingJWTBuilder

KeyBindingJWTBuilder 클래스는 Key Binding JWT(KB-JWT)를 생성하는 빌더 클래스이다. VP(Verifiable Presentation) 생성 시 보유자가 키 소유를 증명하기 위해 사용한다.

### 5.1. KeyBindingJWTBuilder (Constructor)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`KeyBindingJWTBuilder`

### 함수 설명
`보유자의 개인키로 KeyBindingJWTBuilder를 생성한다. 발급 시간(iat)은 현재 시간으로 자동 설정된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | ECPrivateKey 또는 RSAPrivateKey |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | KeyBindingJWTBuilder 인스턴스 | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder(PrivateKey holderKey)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderPrivateKey);
```

<br>

### 5.2. audience

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`audience`

### 함수 설명
`aud(대상자) 클레임을 설정한다. 검증자의 식별자를 지정한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| audience | String | 검증자 식별자 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | KeyBindingJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder audience(String audience)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderPrivateKey)
    .audience("https://verifier.example.com");
```

<br>

### 5.3. nonce

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`nonce`

### 함수 설명
`nonce 클레임을 설정한다. 재전송 공격 방지를 위해 사용한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| nonce | String | 논스 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| KeyBindingJWTBuilder | KeyBindingJWTBuilder 인스턴스 (메서드 체이닝) | M | |

### 함수 선언부
```java
public KeyBindingJWTBuilder nonce(String nonce)
```

### 사용 예시
```java
KeyBindingJWTBuilder builder = new KeyBindingJWTBuilder(holderPrivateKey)
    .audience("https://verifier.example.com")
    .nonce("nonce-12345");
```

<br>

### 5.4. build

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`build`

### 함수 설명
`설정된 클레임으로 Key Binding JWT를 빌드하고 서명한다. JWT 헤더에 typ: "kb+jwt"가 포함된다.`

### 입력 파라미터

없음

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 Key Binding JWT 문자열 | M | |

### 함수 선언부
```java
public String build() throws SDJWTException
```

### 사용 예시
```java
String kbJwt = new KeyBindingJWTBuilder(holderPrivateKey)
    .audience("https://verifier.example.com")
    .nonce("nonce-12345")
    .claim("sd_hash", sdHash)
    .build();
```

<br>

### 5.5. createKeyBindingJWT (Static)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`정적 팩토리 메서드로 Key Binding JWT를 생성한다. audience와 nonce만 포함한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | |
| audience | String | 검증자 식별자 | M | |
| nonce | String | 논스 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 Key Binding JWT 문자열 | M | |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, String audience, String nonce)
    throws SDJWTException
```

### 사용 예시
```java
String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 5.6. createKeyBindingJWT (Static, SD Hash)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`SD Hash를 포함하여 Key Binding JWT를 생성한다. SD-JWT 문자열의 SHA-256 해시가 sd_hash 클레임에 포함된다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | |
| audience | String | 검증자 식별자 | M | |
| nonce | String | 논스 값 | M | |
| sdJwtString | String | SD-JWT 문자열 (해시 계산용) | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 Key Binding JWT 문자열 | M | sd_hash 클레임 포함 |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, String audience, String nonce,
    String sdJwtString) throws SDJWTException
```

### 사용 예시
```java
String sdJwtForHash = "eyJhbG...~WyJz...~";

String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey,
    "https://verifier.example.com",
    "nonce-12345",
    sdJwtForHash
);
```

<br>

### 5.7. createKeyBindingJWT (Static, X5C)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`보유자의 x5c 인증서 체인을 JWT 헤더에 포함하여 Key Binding JWT를 생성한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | |
| x5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | |
| audience | String | 검증자 식별자 | M | |
| nonce | String | 논스 값 | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 Key Binding JWT 문자열 | M | x5c 헤더 포함 |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, List<String> x5cChain,
    String audience, String nonce) throws SDJWTException
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...", "MIIC...");

String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey,
    holderX5c,
    "https://verifier.example.com",
    "nonce-12345"
);
```

<br>

### 5.8. createKeyBindingJWT (Static, X5C, SD Hash)

### 클래스명
`KeyBindingJWTBuilder`

### 함수명
`createKeyBindingJWT`

### 함수 설명
`보유자의 x5c 인증서 체인과 SD Hash를 모두 포함하여 Key Binding JWT를 생성한다.`

### 입력 파라미터

| Parameter | Type | Description | **M/O** | **비고** |
|-----------|------|-------------|---------|----------|
| holderKey | PrivateKey | 보유자의 개인키 | M | |
| x5cChain | List\<String\> | 보유자의 X.509 인증서 체인 | M | |
| audience | String | 검증자 식별자 | M | |
| nonce | String | 논스 값 | M | |
| sdJwtString | String | SD-JWT 문자열 (해시 계산용) | M | |

### 출력 파라미터

| Type | Description | **M/O** | **비고** |
|------|-------------|---------|----------|
| String | 직렬화된 Key Binding JWT 문자열 | M | x5c 헤더, sd_hash 클레임 포함 |

### 함수 선언부
```java
public static String createKeyBindingJWT(PrivateKey holderKey, List<String> x5cChain,
    String audience, String nonce, String sdJwtString) throws SDJWTException
```

### 사용 예시
```java
List<String> holderX5c = List.of("MIIB...", "MIIC...");
String sdJwtForHash = "eyJhbG...~WyJz...~";

String kbJwt = KeyBindingJWTBuilder.createKeyBindingJWT(
    holderPrivateKey,
    holderX5c,
    "https://verifier.example.com",
    "nonce-12345",
    sdJwtForHash
);
```

<br>

### 5.9. 기타 공개 Builder API

| 선언 | 설명 |
|------|------|
| `KeyBindingJWTBuilder issuedAt(Instant issuedAt)` | KB-JWT의 `iat` 설정 |
| `KeyBindingJWTBuilder claim(String name, Object value)` | 추가 Claim 설정 |
| `KeyBindingJWTBuilder x5c(List<String> x5cChain)` | Holder 인증서 체인 설정 |

<br>

# 인터페이스 목록

## CompactSigner

### 설명
외부 서명 모듈(예: WalletManager)과의 연동을 위한 함수형 인터페이스이다.

### 패키지
`org.omnione.did.sdjwt.core.oid4vci`

### 메서드

| Method | Parameters | Return | Description |
|--------|-----------|--------|-------------|
| sign | String keyId, byte[] hash | byte[] | 주어진 키 ID와 해시로 서명을 수행한다 |

### 선언부
```java
@FunctionalInterface
public interface CompactSigner {
    byte[] sign(String keyId, byte[] hash) throws SDJWTException;
}
```

<br>

## JWSSigner

### 설명
JWS(JSON Web Signature) 서명을 위한 인터페이스이다. 내부 서명 로직에서 사용된다.

### 패키지
`org.omnione.did.sdjwt.crypto`

### 메서드

| Method | Parameters | Return | Description |
|--------|-----------|--------|-------------|
| sign | String signingInput | byte[] | 서명 입력 데이터를 서명한다 |

### 선언부
```java
public interface JWSSigner {
    byte[] sign(String signingInput) throws SDJWTException;
}
```

<br>

## JWSVerifier

### 설명
JWS(JSON Web Signature) 서명 검증을 위한 인터페이스이다.

### 패키지
`org.omnione.did.sdjwt.crypto`

### 메서드

| Method | Parameters | Return | Description |
|--------|-----------|--------|-------------|
| verify | SignedJWT signedJWT | boolean | 서명된 JWT의 서명을 검증한다 |

### 선언부
```java
public interface JWSVerifier {
    boolean verify(SignedJWT signedJWT) throws SDJWTException;
}
```

<br>

# 데이터 모델

## SDJWT

### 설명
SD-JWT의 전체 구조를 표현하는 데이터 모델이다. 크리덴셜 JWT, Disclosure 목록, Key Binding JWT(선택)로 구성된다.

### 패키지
`org.omnione.did.sdjwt.datamodel`

### 필드

| Field | Type | Description | **M/O** |
|-------|------|-------------|---------|
| credentialJwt | String | 발급자가 서명한 크리덴셜 JWT | M |
| disclosures | List\<Disclosure\> | 선택적 공개 Disclosure 목록 | M |
| keyBindingJwt | String | 보유자가 서명한 Key Binding JWT | O |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| getCredentialJwt() | String | 크리덴셜 JWT를 반환한다 |
| getDisclosures() | List\<Disclosure\> | Disclosure 목록을 반환한다 |
| getKeyBindingJwt() | String | Key Binding JWT를 반환한다 |
| hasKeyBindingJwt() | boolean | KB-JWT 포함 여부를 반환한다 |
| getDisclosureCount() | int | Disclosure 개수를 반환한다 |
| parse(String) | SDJWT | SD-JWT 문자열을 파싱한다 (static) |
| toString() | String | SD-JWT를 직렬화한다 |

### 직렬화 형식
```
<credential-jwt>~<disclosure1>~<disclosure2>~...~<key-binding-jwt>
```

<br>

## Disclosure

### 설명
SD-JWT에서 선택적으로 공개 가능한 개별 클레임을 표현하는 데이터 모델이다. [salt, claim_name, claim_value] 배열의 Base64url 인코딩 형식이다.

### 패키지
`org.omnione.did.sdjwt.datamodel`

### 필드

| Field | Type | Description | **M/O** |
|-------|------|-------------|---------|
| salt | String | 랜덤 솔트 값 | M |
| claimName | String | 클레임 이름 (배열 요소의 경우 null) | O |
| claimValue | Object | 클레임 값 | M |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| getSalt() | String | 솔트 값을 반환한다 |
| getClaimName() | String | 클레임 이름을 반환한다 |
| getClaimValue() | Object | 클레임 값을 반환한다 |
| isArrayElement() | boolean | 배열 요소 여부를 반환한다 |
| getDisclosure() | String | Base64url 인코딩된 Disclosure를 반환한다 |
| digest() | String | 기본 해시 알고리즘으로 다이제스트를 계산한다 |
| digest(String) | String | 지정된 해시 알고리즘으로 다이제스트를 계산한다 |
| forObjectProperty(String, Object) | Disclosure | 객체 속성 Disclosure를 생성한다 (static) |
| parse(String) | Disclosure | Disclosure 문자열을 파싱한다 (static) |

<br>

## DisclosureFrame

### 설명
SD-JWT에서 선택적 공개 대상 클레임을 지정하는 프레임 구조이다. 중첩 객체에 대한 부분적 선택적 공개를 지원한다.

### 패키지
`org.omnione.did.sdjwt.datamodel`

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| addSdField(String) | DisclosureFrame | 선택적 공개 대상 필드를 추가한다 |
| addSdFields(List\<String\>) | DisclosureFrame | 여러 선택적 공개 대상 필드를 추가한다 |
| addNestedFrame(String, DisclosureFrame) | DisclosureFrame | 중첩 DisclosureFrame을 추가한다 |
| getSdFieldNames() | List\<String\> | 선택적 공개 필드 목록을 반환한다 |
| getNestedFrames() | Map\<String, DisclosureFrame\> | 중첩 프레임 맵을 반환한다 |
| isSdField(String) | boolean | 선택적 공개 대상 필드인지 확인한다 |
| validate(Map\<String, Object\>) | void | 클레임에 대한 프레임 유효성을 검증한다 |
| fromMap(Map\<String, Object\>) | DisclosureFrame | Map에서 DisclosureFrame을 생성한다 (static) |
| fromJson(String) | DisclosureFrame | JSON 문자열에서 DisclosureFrame을 생성한다 (static) |
| toMap() | Map\<String, Object\> | Map 형태로 변환한다 |
| toJson() | String | JSON 문자열로 변환한다 |

### JSON 형식 예시
```json
{
  "_sd": ["name", "age"],
  "address": {
    "_sd": ["street", "city"]
  }
}
```

<br>

## SDJWTClaimsSet

### 설명
검증 완료된 SD-JWT의 클레임 셋을 표현하는 데이터 모델이다. SDJWTVerifier 내부 클래스로 정의되어 있다.

### 패키지
`org.omnione.did.sdjwt.core.oid4vp` (SDJWTVerifier.SDJWTClaimsSet)

### 필드

| Field | Type | Description | **M/O** |
|-------|------|-------------|---------|
| claims | Map\<String, Object\> | 검증된 클레임 맵 (기본 + Disclosure) | M |
| disclosures | List\<Disclosure\> | 포함된 Disclosure 목록 | M |

### 주요 메서드

| Method | Return | Description |
|--------|--------|-------------|
| getClaims() | Map\<String, Object\> | 전체 클레임 맵을 반환한다 |
| getDisclosures() | List\<Disclosure\> | Disclosure 목록을 반환한다 |
| getClaim(String) | Object | 특정 클레임 값을 반환한다 |
| getStringClaim(String) | String | 문자열 클레임을 반환한다 |
| getLongClaim(String) | Long | 숫자 클레임을 반환한다 |
| getBooleanClaim(String) | Boolean | 부울 클레임을 반환한다 |
| getClaimNames() | Set\<String\> | 클레임 이름 집합을 반환한다 |
| hasClaim(String) | boolean | 특정 클레임 존재 여부를 반환한다 |

### 사용 예시
```java
SDJWTVerifier verifier = new SDJWTVerifier(issuerPublicKey);
SDJWTVerifier.SDJWTClaimsSet claimsSet = verifier.verify(sdJwtString);

// 개별 클레임 접근
String name = claimsSet.getStringClaim("name");
Long age = claimsSet.getLongClaim("age");

// 전체 클레임 접근
Map<String, Object> allClaims = claimsSet.getClaims();

// 클레임 존재 여부 확인
boolean hasEmail = claimsSet.hasClaim("email");
```
