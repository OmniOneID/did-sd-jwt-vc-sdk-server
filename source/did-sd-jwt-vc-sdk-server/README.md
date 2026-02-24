# SD-JWT VC Server SDK Guide
This document is a guide for using the OpenDID SD-JWT VC Server SDK, providing functionality to issue, verify, and present SD-JWT based Verifiable Credentials (VC) and Verifiable Presentations (VP) required by Open DID.


## S/W Specifications
| Category | Details                |
|------|----------------------------|
| Language  | Java 21|
| Build System  | Gradle 8.8 |

<br>

## Build Instructions
: Since this SDK is a Gradle project, Gradle must be installed
1. Open the `build.gradle` file of the project and add the following content:
```groovy
plugins {
    id 'java-library'
}

repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

group = 'com.omnione.did'

jar {
    archiveBaseName.set('did-sd-jwt-vc-sdk-server')
    archiveVersion.set('3.0.0')
    archiveClassifier.set('')
}

java {
    sourceCompatibility = '21'
    targetCompatibility = '21'
}

dependencies {
    implementation 'com.fasterxml.jackson.core:jackson-core:2.15.2'
    implementation 'com.fasterxml.jackson.core:jackson-databind:2.15.2'
    implementation 'org.slf4j:slf4j-api:2.0.9'
}
```

2. In the IDE, open the `Gradle task` window and execute the `build > build` task for the project, or run `./gradlew clean build` in a terminal.
3. Once the execution is complete, the `did-sd-jwt-vc-sdk-server-3.0.0.jar` file will be generated in the `{projectPath}/build/libs/` folder.

<br>

## SDK Integration Instructions
1. Copy the `did-sd-jwt-vc-sdk-server-3.0.0.jar` file to the `libs` directory of your app project.
2. Add the following dependencies to the build.gradle file of your app project:

```groovy
    implementation 'com.fasterxml.jackson.core:jackson-core:2.15.2'
    implementation 'com.fasterxml.jackson.core:jackson-databind:2.15.2'
    implementation 'org.slf4j:slf4j-api:2.0.9'

    implementation files('libs/did-sd-jwt-vc-sdk-server-3.0.0.jar')
```

3. Synchronize `Gradle` to ensure that the dependencies are added correctly.

<br>

## API Specification
| Category | API Documentation Link |
|------|----------------------------|
| OID4VCIssuer  | [SD-JWT VC SDK Server - OID4VCIssuer API](../../docs/api/SD_JWT_VC_SDK_SERVER_API.md) |
| OID4VPHandler  | [SD-JWT VC SDK Server - OID4VPHandler API](../../docs/api/SD_JWT_VC_SDK_SERVER_API.md) |
| SDJWTVerifier  | [SD-JWT VC SDK Server - SDJWTVerifier API](../../docs/api/SD_JWT_VC_SDK_SERVER_API.md) |
| SDJWTBuilder  | [SD-JWT VC SDK Server - SDJWTBuilder API](../../docs/api/SD_JWT_VC_SDK_SERVER_API.md) |
| KeyBindingJWTBuilder  | [SD-JWT VC SDK Server - KeyBindingJWTBuilder API](../../docs/api/SD_JWT_VC_SDK_SERVER_API.md) |

### OID4VCIssuer
The OID4VCIssuer provides functionality for issuing SD-JWT based Verifiable Credentials via the OID4VCI protocol.<br>
Key features include:

* <b>Issue Credential</b>: Issues an SD-JWT VC with selective disclosure support.
* <b>Issue Credential with JWK</b>: Issues an SD-JWT VC with JWK-based key binding.
* <b>X.509 Certificate Chain</b>: Supports issuing credentials with x5c certificate chain in the JWT header.
* <b>Disclosure Frame</b>: Supports structured selective disclosure via DisclosureFrame.

### OID4VPHandler
The OID4VPHandler provides functionality for creating Verifiable Presentation tokens via the OID4VP protocol.<br>
Key features include:

* <b>Create VP Token</b>: Creates a VP token with selected disclosures and optional key binding.
* <b>Create VP Token with DCQL ID</b>: Creates a VP token with a DCQL (Digital Credentials Query Language) identifier.
* <b>X.509 Certificate Chain</b>: Supports creating VP tokens with x5c certificate chain.

### SDJWTVerifier
The SDJWTVerifier provides functionality for verifying SD-JWT tokens.<br>
Key features include:

* <b>Verify SD-JWT</b>: Verifies the signature and claims of an SD-JWT.
* <b>Verify with X.509</b>: Verifies an SD-JWT using x5c certificate chain validation.
* <b>Key Binding Verification</b>: Verifies the key binding JWT attached to the SD-JWT.
* <b>Claims Validation</b>: Validates expiration, issued-at, not-before, and other standard claims.
* <b>Clock Skew Configuration</b>: Configures allowed clock skew for time-based claim validation.

### SDJWTBuilder
The SDJWTBuilder provides a builder pattern for constructing SD-JWT tokens.<br>
Key features include:

* <b>Add Claims</b>: Adds standard and custom claims to the SD-JWT payload.
* <b>Selective Disclosure</b>: Marks specific claims as selectively disclosable.
* <b>Standard Claims</b>: Sets standard JWT claims (iss, sub, aud, iat, exp, nbf, jti).
* <b>VC Type</b>: Sets the Verifiable Credential type (vct).
* <b>Confirmation</b>: Sets the confirmation claim (cnf) for key binding.
* <b>Structured Frame</b>: Builds with structured disclosure frame.

### KeyBindingJWTBuilder
The KeyBindingJWTBuilder provides functionality for building Key Binding JWTs.<br>
Key features include:

* <b>Build KB-JWT</b>: Builds a Key Binding JWT with audience, nonce, and issued-at claims.
* <b>Create KB-JWT</b>: Static factory methods for creating Key Binding JWTs with PrivateKey or CompactSigner.

<br/>

## Data Class
These are the Data classes used in the OpenDID SD-JWT VC Server SDK, and their main functions are as follows:
* <b>SDJWT</b>: Represents the SD-JWT structure containing the issuer-signed JWT, disclosures, and optional key binding JWT.
* <b>Disclosure</b>: Represents an individual selective disclosure containing salt, claim name, and claim value.
* <b>DisclosureFrame</b>: Defines the disclosure frame that specifies which claims should be selectively disclosable.
