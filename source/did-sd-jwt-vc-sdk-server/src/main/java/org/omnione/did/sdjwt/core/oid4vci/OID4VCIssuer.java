/*
 * Copyright 2026 OmniOne.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.omnione.did.sdjwt.core.oid4vci;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.ECParameterSpec;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.omnione.did.sdjwt.exception.SDJWTException;
import org.omnione.did.sdjwt.core.builder.SDJWTBuilder;
import org.omnione.did.sdjwt.crypto.JWSSigner;
import org.omnione.did.sdjwt.crypto.SignedJWT;
import org.omnione.did.sdjwt.crypto.impl.ECDSASigner;
import org.omnione.did.sdjwt.crypto.impl.RSASSASigner;
import org.omnione.did.sdjwt.datamodel.DisclosureFrame;
import org.omnione.did.sdjwt.datamodel.SDJWT;

public class OID4VCIssuer {

  private static final String HEADER_TYPE = "dc+sd-jwt";
  private static final String HEADER_TYPE_DID = "dc+sd-jwt-did";
  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
  private static final Set<String> RESERVED_ISSUER_CLAIMS =
      Set.of("iss", "iat", "exp", "nbf", "vct", "cnf", "_sd", "_sd_alg");

  private final PrivateKey issuerPrivateKey;
  private final String keyId;
  private final String keyAlgorithm;
  private final String issuer;
  private final String issuerKid;
  private final CompactSigner compactSigner;
  private final List<String> issuerX5cChain;

  public OID4VCIssuer(PrivateKey issuerPrivateKey, String issuerKid) {
    validateNotNull(issuerPrivateKey, "Issuer private key");
    validateNotEmpty(issuerKid, "Issuer KID");

    this.issuerPrivateKey = issuerPrivateKey;
    this.compactSigner = null;
    this.keyId = null;
    this.keyAlgorithm = null;
    this.issuer = extractPureDid(issuerKid);
    this.issuerKid = issuerKid;
    this.issuerX5cChain = null;
  }

  /**
   * Creates an OID4VCIssuer with a private key and X.509 certificate chain.
   * When issuerX5cChain is provided, JWT header will use x5c instead of kid.
   *
   * @param issuerPrivateKey the issuer's private key for signing
   * @param issuer the issuer identifier for the iss claim
   * @param issuerX5cChain the issuer's X.509 certificate chain (Base64-encoded DER certificates)
   */
  public OID4VCIssuer(PrivateKey issuerPrivateKey, String issuer, List<String> issuerX5cChain) {
    validateNotNull(issuerPrivateKey, "Issuer private key");
    validateNotEmpty(issuer, "Issuer");
    validateNotNull(issuerX5cChain, "Issuer X5C chain");
    if (issuerX5cChain.isEmpty()) {
      throw new SDJWTException("Issuer X5C chain cannot be empty");
    }

    this.issuerPrivateKey = issuerPrivateKey;
    this.compactSigner = null;
    this.keyId = null;
    this.keyAlgorithm = null;
    this.issuer = extractPureDid(issuer);
    this.issuerKid = null;
    this.issuerX5cChain = issuerX5cChain;
  }

  public OID4VCIssuer(CompactSigner compactSigner, String issuerKid, String keyAlgorithm) {
    String splitKeyId = issuerKid.split("#")[1];

    validateNotNull(compactSigner, "CompactSigner");
    validateNotEmpty(splitKeyId, "Key ID");
    validateNotEmpty(keyAlgorithm, "Key Algorithm");
    validateNotEmpty(issuerKid, "Issuer KID");

    this.issuerPrivateKey = null;
    this.compactSigner = compactSigner;
    this.keyId = splitKeyId;
    this.keyAlgorithm = keyAlgorithm;
    this.issuer = extractPureDid(issuerKid);
    this.issuerKid = issuerKid;
    this.issuerX5cChain = null;
  }

  /**
   * Creates an OID4VCIssuer with a CompactSigner and X.509 certificate chain.
   * When issuerX5cChain is provided, JWT header will use x5c instead of kid.
   *
   * @param compactSigner the compact signer for signing operations
   * @param keyId the key identifier for signing operations
   * @param keyAlgorithm the key algorithm (e.g., "Secp256r1", "Secp256k1")
   * @param issuer the issuer identifier for the iss claim
   * @param issuerX5cChain the issuer's X.509 certificate chain (Base64-encoded DER certificates)
   */
  public OID4VCIssuer(CompactSigner compactSigner, String keyId, String keyAlgorithm, String issuer, List<String> issuerX5cChain) {
    validateNotNull(compactSigner, "CompactSigner");
    validateNotEmpty(keyId, "Key ID");
    validateNotEmpty(keyAlgorithm, "Key Algorithm");
    validateNotEmpty(issuer, "Issuer");
    validateNotNull(issuerX5cChain, "Issuer X5C chain");
    if (issuerX5cChain.isEmpty()) {
      throw new SDJWTException("Issuer X5C chain cannot be empty");
    }

    this.issuerPrivateKey = null;
    this.compactSigner = compactSigner;
    this.keyId = keyId;
    this.keyAlgorithm = keyAlgorithm;
    this.issuer = extractPureDid(issuer);
    this.issuerKid = null;
    this.issuerX5cChain = issuerX5cChain;
  }

  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      PublicKey holderPublicKey) throws SDJWTException {

    SDJWTBuilder builder = createBaseBuilder(credentialType, holderPublicKey);
    subjectClaims.forEach(builder::selectivelyDisclosableClaim);

    return buildAndSerialize(builder, null);
  }

  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      DisclosureFrame disclosureFrame,
      PublicKey holderPublicKey) throws SDJWTException {

    validateDisclosureFrame(disclosureFrame, subjectClaims);

    SDJWTBuilder builder = createBaseBuilder(credentialType, holderPublicKey);
    builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);

    return buildAndSerialize(builder, null);
  }

  /**
   * Issues a credential while keeping the supplied issuer-signed claims always visible in the
   * issuer JWT. Issuer-signed claims never produce disclosures and therefore are suitable for
   * status references and other claims that must remain covered by the issuer signature.
   *
   * @param credentialType the type of verifiable credential
   * @param subjectClaims selectively disclosable subject claims
   * @param issuerSignedClaims non-disclosable claims placed directly in the issuer JWT
   * @param holderPublicKey the holder public key used for key binding
   * @return the serialized SD-JWT credential
   */
  public String issueCredentialWithIssuerSignedClaims(String credentialType,
      Map<String, Object> subjectClaims,
      Map<String, Object> issuerSignedClaims,
      PublicKey holderPublicKey) throws SDJWTException {

    SDJWTBuilder builder = createBaseBuilder(credentialType, holderPublicKey);
    addIssuerSignedAndDisclosableClaims(builder, subjectClaims, issuerSignedClaims);
    return buildAndSerialize(builder, null);
  }

  /**
   * Issues a structured-disclosure credential with additional non-disclosable issuer-signed
   * claims. Claim names must not occur in both maps.
   */
  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      DisclosureFrame disclosureFrame,
      Map<String, Object> issuerSignedClaims,
      PublicKey holderPublicKey) throws SDJWTException {

    validateDisclosureFrame(disclosureFrame, subjectClaims);
    validateIssuerSignedClaims(subjectClaims, issuerSignedClaims);
    SDJWTBuilder builder = createBaseBuilder(credentialType, holderPublicKey);
    builder.claims(issuerSignedClaims);
    builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);
    return buildAndSerialize(builder, null);
  }

  /**
   * Issues an SD-JWT Verifiable Credential where all subject claims are selectively disclosable.
   * The holder's public key is provided directly as a JWK map for key binding (cnf.jwk).
   *
   * @param credentialType the type of verifiable credential
   * @param subjectClaims the claims to include in the credential (all selectively disclosable)
   * @param holderJwk the holder's public key as a JWK map (must contain at least "kty")
   * @return the serialized SD-JWT credential
   * @throws SDJWTException if credential issuance fails
   */
  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      Map<String, Object> holderJwk) throws SDJWTException {

    validateJwk(holderJwk);

    SDJWTBuilder builder = createBaseBuilderWithJwk(credentialType, holderJwk);
    subjectClaims.forEach(builder::selectivelyDisclosableClaim);

    return buildAndSerialize(builder, null);
  }

  public String issueCredentialWithIssuerSignedClaims(String credentialType,
      Map<String, Object> subjectClaims,
      Map<String, Object> issuerSignedClaims,
      Map<String, Object> holderJwk) throws SDJWTException {

    validateJwk(holderJwk);
    SDJWTBuilder builder = createBaseBuilderWithJwk(credentialType, holderJwk);
    addIssuerSignedAndDisclosableClaims(builder, subjectClaims, issuerSignedClaims);
    return buildAndSerialize(builder, null);
  }

  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      DisclosureFrame disclosureFrame,
      Map<String, Object> issuerSignedClaims,
      Map<String, Object> holderJwk) throws SDJWTException {

    validateJwk(holderJwk);
    validateDisclosureFrame(disclosureFrame, subjectClaims);
    validateIssuerSignedClaims(subjectClaims, issuerSignedClaims);
    SDJWTBuilder builder = createBaseBuilderWithJwk(credentialType, holderJwk);
    builder.claims(issuerSignedClaims);
    builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);
    return buildAndSerialize(builder, null);
  }

  public String issueCredential(String credentialType, Map<String, Object> subjectClaims, PublicKey holderPublicKey, String didPublicKey) throws Exception {

    validateNotEmpty(didPublicKey, "DID public key");

    SDJWTBuilder builder = createBaseBuilder(credentialType, holderPublicKey);
    subjectClaims.forEach(builder::selectivelyDisclosableClaim);

    return buildAndSerialize(builder);
  }

  public String issueCredentialWithIssuerSignedClaims(String credentialType,
      Map<String, Object> subjectClaims,
      Map<String, Object> issuerSignedClaims,
      PublicKey holderPublicKey,
      String didPublicKey) throws Exception {

    validateNotEmpty(didPublicKey, "DID public key");
    SDJWTBuilder builder = createBaseBuilder(credentialType, holderPublicKey);
    addIssuerSignedAndDisclosableClaims(builder, subjectClaims, issuerSignedClaims);
    return buildAndSerialize(builder);
  }



  /**
   * Issues an SD-JWT Verifiable Credential with structured disclosure frame and holder's JWK
   * for key binding (cnf.jwk).
   *
   * @param credentialType the type of verifiable credential
   * @param subjectClaims the claims to include in the credential
   * @param disclosureFrame the disclosure frame specifying which claims are selectively disclosable
   * @param holderJwk the holder's public key as a JWK map (must contain at least "kty")
   * @return the serialized SD-JWT credential
   * @throws SDJWTException if credential issuance fails
   */
  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      DisclosureFrame disclosureFrame,
      Map<String, Object> holderJwk) throws SDJWTException {

    validateJwk(holderJwk);
    validateDisclosureFrame(disclosureFrame, subjectClaims);

    SDJWTBuilder builder = createBaseBuilderWithJwk(credentialType, holderJwk);
    builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);

    return buildAndSerialize(builder, null);
  }

  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      Map<String, Object> disclosureFrameMap,
      PublicKey holderPublicKey) throws SDJWTException {

    try {
      DisclosureFrame disclosureFrame = DisclosureFrame.fromMap(disclosureFrameMap);
      return issueCredential(credentialType, subjectClaims, disclosureFrame, holderPublicKey);
    } catch (SDJWTException e) {
      throw new SDJWTException("Failed to create disclosure frame from map", e);
    }
  }

  /**
   * Issues a credential with holder's x5c certificate chain for key binding (cnf.x5c).
   *
   * @param credentialType the type of verifiable credential
   * @param subjectClaims the claims to include in the credential (all selectively disclosable)
   * @param holderX5cChain the holder's X.509 certificate chain for key binding
   * @return the serialized SD-JWT credential
   * @throws SDJWTException if credential issuance fails
   */
  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      List<String> holderX5cChain) throws SDJWTException {

    SDJWTBuilder builder = createBaseBuilder(credentialType, null, holderX5cChain);
    subjectClaims.forEach(builder::selectivelyDisclosableClaim);

    return buildAndSerialize(builder, null);
  }

  public String issueCredentialWithIssuerSignedClaims(String credentialType,
      Map<String, Object> subjectClaims,
      Map<String, Object> issuerSignedClaims,
      List<String> holderX5cChain) throws SDJWTException {

    SDJWTBuilder builder = createBaseBuilder(credentialType, null, holderX5cChain);
    addIssuerSignedAndDisclosableClaims(builder, subjectClaims, issuerSignedClaims);
    return buildAndSerialize(builder, null);
  }

  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      DisclosureFrame disclosureFrame,
      Map<String, Object> issuerSignedClaims,
      List<String> holderX5cChain) throws SDJWTException {

    validateDisclosureFrame(disclosureFrame, subjectClaims);
    validateIssuerSignedClaims(subjectClaims, issuerSignedClaims);
    SDJWTBuilder builder = createBaseBuilder(credentialType, null, holderX5cChain);
    builder.claims(issuerSignedClaims);
    builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);
    return buildAndSerialize(builder, null);
  }

  /**
   * Issues a credential with structured disclosure frame and holder's x5c certificate chain
   * for key binding (cnf.x5c).
   *
   * @param credentialType the type of verifiable credential
   * @param subjectClaims the claims to include in the credential
   * @param disclosureFrame the disclosure frame specifying which claims are selectively disclosable
   * @param holderX5cChain the holder's X.509 certificate chain for key binding
   * @return the serialized SD-JWT credential
   * @throws SDJWTException if credential issuance fails
   */
  public String issueCredential(String credentialType,
      Map<String, Object> subjectClaims,
      DisclosureFrame disclosureFrame,
      List<String> holderX5cChain) throws SDJWTException {

    validateDisclosureFrame(disclosureFrame, subjectClaims);

    SDJWTBuilder builder = createBaseBuilder(credentialType, null, holderX5cChain);
    builder.buildWithStructuredFrame(subjectClaims, disclosureFrame);

    return buildAndSerialize(builder, null);
  }

  private SDJWTBuilder createBaseBuilder(String credentialType, PublicKey holderPublicKey) {
    return createBaseBuilder(credentialType, holderPublicKey, null);
  }

  private void addIssuerSignedAndDisclosableClaims(SDJWTBuilder builder,
      Map<String, Object> subjectClaims, Map<String, Object> issuerSignedClaims) {
    validateNotNull(subjectClaims, "Subject claims");
    validateIssuerSignedClaims(subjectClaims, issuerSignedClaims);
    builder.claims(issuerSignedClaims);
    builder.selectivelyDisclosableClaims(subjectClaims);
  }

  private void validateIssuerSignedClaims(Map<String, Object> subjectClaims,
      Map<String, Object> issuerSignedClaims) {
    validateNotNull(subjectClaims, "Subject claims");
    validateNotNull(issuerSignedClaims, "Issuer-signed claims");
    for (String claimName : issuerSignedClaims.keySet()) {
      if (claimName == null || claimName.trim().isEmpty()) {
        throw new SDJWTException("Issuer-signed claim name cannot be null or empty");
      }
      if (RESERVED_ISSUER_CLAIMS.contains(claimName)) {
        throw new SDJWTException("Issuer-signed claim cannot replace reserved claim: " + claimName);
      }
      if (subjectClaims.containsKey(claimName)) {
        throw new SDJWTException(
            "Claim '" + claimName + "' cannot be both issuer-signed and selectively disclosable");
      }
    }
  }

  private SDJWTBuilder createBaseBuilderWithJwk(String credentialType, Map<String, Object> holderJwk) {
    SDJWTBuilder builder = new SDJWTBuilder()
        .issuer(issuer)
        .issuedAtNow()
        .expiresIn(365, ChronoUnit.DAYS)
        .verifiableCredentialType(credentialType);

    if (holderJwk != null && !holderJwk.isEmpty()) {
      builder.confirmation(Map.of("jwk", holderJwk));
    }

    return builder;
  }

  private SDJWTBuilder createBaseBuilder(String credentialType, PublicKey holderPublicKey,
      List<String> holderX5cChain) {
    SDJWTBuilder builder = new SDJWTBuilder()
        .issuer(issuer)
        .issuedAtNow()
        .expiresIn(365, ChronoUnit.DAYS)
        .verifiableCredentialType(credentialType);

    if (holderX5cChain != null && !holderX5cChain.isEmpty()) {
      builder.confirmation(createConfirmationClaimWithX5c(holderX5cChain));
    } else if (holderPublicKey != null) {
      builder.confirmation(createConfirmationClaim(holderPublicKey));
    }

    return builder;
  }

  private String buildAndSerialize(SDJWTBuilder builder, List<String> x5cChain) throws SDJWTException {
    List<String> effectiveX5cChain = (x5cChain != null) ? x5cChain : this.issuerX5cChain;
    SDJWT sdJwt = builder.build(payload -> signJWT(payload, effectiveX5cChain));
    return sdJwt.toString();
  }

  private String buildAndSerialize(SDJWTBuilder builder) {
    SDJWT sdJwt = builder.build(this::signJWT);
    return sdJwt.toString();
  }

  private void validateDisclosureFrame(DisclosureFrame disclosureFrame, Map<String, Object> subjectClaims)
      throws SDJWTException {
    try {
      disclosureFrame.validate(subjectClaims);
    } catch (SDJWTException e) {
      throw new SDJWTException("Invalid disclosure frame for given claims", e);
    }
  }

  private Map<String, Object> createConfirmationClaim(PublicKey holderPublicKey) {
    Map<String, Object> jwkMap = createJwkMap(holderPublicKey, null);
    return Map.of("jwk", jwkMap);
  }

  /**
   * Creates a confirmation claim with JWK containing x5c certificate chain (RFC 7517).
   * Extracts the public key from the first certificate in x5c chain and includes
   * the x5c array within the JWK object.
   *
   * @param holderX5cChain the holder's X.509 certificate chain (Base64-encoded DER certificates)
   * @return the cnf claim map containing jwk with embedded x5c
   */
  private Map<String, Object> createConfirmationClaimWithX5c(List<String> holderX5cChain) {
    if (holderX5cChain == null || holderX5cChain.isEmpty()) {
      throw new SDJWTException("Holder x5c chain cannot be null or empty");
    }

    // Extract public key from the first certificate in the chain
    PublicKey holderPublicKey = extractPublicKeyFromX5c(holderX5cChain.get(0));

    // Create JWK with x5c embedded
    Map<String, Object> jwkMap = createJwkMap(holderPublicKey, holderX5cChain);
    return Map.of("jwk", jwkMap);
  }

  /**
   * Extracts the public key from a Base64-encoded X.509 certificate.
   *
   * @param base64Cert the Base64-encoded DER certificate
   * @return the public key from the certificate
   */
  private PublicKey extractPublicKeyFromX5c(String base64Cert) {
    try {
      byte[] certBytes = Base64.getDecoder().decode(base64Cert);
      java.security.cert.CertificateFactory cf = java.security.cert.CertificateFactory.getInstance("X.509");
      java.security.cert.X509Certificate cert = (java.security.cert.X509Certificate)
          cf.generateCertificate(new java.io.ByteArrayInputStream(certBytes));
      return cert.getPublicKey();
    } catch (Exception e) {
      throw new SDJWTException("Failed to extract public key from x5c certificate", e);
    }
  }

  private Map<String, Object> createJwkMap(PublicKey holderPublicKey, List<String> x5cChain) {
    String algorithm = holderPublicKey.getAlgorithm();

    if ("EC".equals(algorithm)) {
      return createECJwkMap((ECPublicKey) holderPublicKey, x5cChain);
    }

    if ("RSA".equals(algorithm)) {
      // TODO: RSA implementation with x5c support
      Map<String, Object> jwk = new LinkedHashMap<>();
      jwk.put("kty", "RSA");
      jwk.put("use", "sig");
      if (x5cChain != null && !x5cChain.isEmpty()) {
        jwk.put("x5c", x5cChain);
      }
      return jwk;
    }

    throw new SDJWTException("Unsupported key type: " + algorithm);
  }

  private Map<String, Object> createECJwkMap(ECPublicKey ecPublicKey, List<String> x5cChain) {
    try {
      String crv = getCurveNameFromECKey(ecPublicKey);
      BigInteger x = ecPublicKey.getW().getAffineX();
      BigInteger y = ecPublicKey.getW().getAffineY();

      Map<String, Object> jwk = new LinkedHashMap<>();
      jwk.put("kty", "EC");
      jwk.put("use", "sig");
      jwk.put("crv", crv);
      jwk.put("x", base64UrlEncode(x));
      jwk.put("y", base64UrlEncode(y));

      // Include x5c if provided (RFC 7517)
      if (x5cChain != null && !x5cChain.isEmpty()) {
        jwk.put("x5c", x5cChain);
      }

      return jwk;
    } catch (SDJWTException e) {
      throw e;
    } catch (Exception e) {
      throw new SDJWTException("Failed to extract EC key parameters", e);
    }
  }

  private String base64UrlEncode(BigInteger value) {
    return Base64.getUrlEncoder()
        .withoutPadding()
        .encodeToString(value.toByteArray());
  }

  private String getCurveNameFromECKey(ECPublicKey ecPublicKey) {
    ECParameterSpec ecParams = ecPublicKey.getParams();
    int keySize = ecParams.getOrder().bitLength();

    return switch (keySize) {
      case 256 -> "P-256";
      case 384 -> "P-384";
      case 521 -> "P-521";
      default -> throw new SDJWTException("Unsupported EC key size: " + keySize);
    };
  }

  private String signJWT(String payloadJson, List<String> x5cChain) throws SDJWTException {
    try {
      SignerInfo signerInfo = createSignerInfo();
      return signAndSerialize(payloadJson, signerInfo, x5cChain);
    } catch (SDJWTException e) {
      throw new SDJWTException("Failed to sign JWT", e);
    } catch (JsonProcessingException e) {
      throw new SDJWTException("Failed to parse payload JSON", e);
    }
  }

  private String signJWT(String payloadJson) {
    try {
      SignerInfo signerInfo = createSignerInfo();
      return signAndSerialize(payloadJson, signerInfo, null);
    } catch (SDJWTException e) {
      throw new SDJWTException("Failed to sign JWT", e);
    } catch (JsonProcessingException e) {
      throw new SDJWTException("Failed to parse payload JSON", e);
    }
  }

  private SignerInfo createSignerInfo() {
    if (compactSigner != null) {
      return createSignerInfoFromCompactSigner();
    }
    return createSignerInfoFromPrivateKey();
  }

  private SignerInfo createSignerInfoFromCompactSigner() {
    if (keyAlgorithm.contains("RSA")) {
      throw new SDJWTException("RSA with WalletManager not yet implemented");
    }

    return new SignerInfo(resolveJwsAlgorithm(keyAlgorithm), new ECDSASigner(compactSigner, keyId));
  }

  private SignerInfo createSignerInfoFromPrivateKey() {
    if (issuerPrivateKey instanceof RSAPrivateKey rsaKey) {
      return new SignerInfo("RS256", new RSASSASigner(rsaKey));
    }

    if (issuerPrivateKey instanceof ECPrivateKey ecKey) {
      return new SignerInfo("ES256", new ECDSASigner(ecKey));
    }

    throw new SDJWTException("Unsupported private key type");
  }

  private String signAndSerialize(String payloadJson, SignerInfo signerInfo, List<String> x5cChain)
      throws JsonProcessingException, SDJWTException {

    Map<String, Object> header = buildJwtHeader(signerInfo, x5cChain);

    Map<String, Object> payloadMap = OBJECT_MAPPER.readValue(
        payloadJson,
        new TypeReference<>() {}
    );

    SignedJWT signedJWT = new SignedJWT(header, payloadMap);
    signedJWT.sign(signerInfo.signer());

    return signedJWT.serialize();
  }

  /**
   * Builds JWT header with either kid or x5c based on the provided certificate chain.
   *
   * @param signerInfo the signer information containing algorithm
   * @param x5cChain the X.509 certificate chain, or null to use kid
   * @return the JWT header map
   */
  private Map<String, Object> buildJwtHeader(SignerInfo signerInfo, List<String> x5cChain) {
    Map<String, Object> header = new LinkedHashMap<>();
    header.put("alg", signerInfo.algorithm());

    if (x5cChain != null && !x5cChain.isEmpty()) {
      header.put("x5c", x5cChain);
      header.put("typ", HEADER_TYPE);
    } else {
      header.put("kid", issuerKid);
      header.put("typ", HEADER_TYPE_DID);
    }

    return header;
  }

  private String resolveJwsAlgorithm(String keyAlgorithm) {
    validateNotEmpty(keyAlgorithm, "Key Algorithm");

    String normalized = keyAlgorithm
        .replace("-", "")
        .replace("_", "")
        .toUpperCase(Locale.ROOT);

    // Exact matches: substring checks would map "SECP256K1" (contains "P256") and
    // "ES256K" (contains "ES256") to ES256, and "SECP384R1" (contains "EC") to ES256.
    return switch (normalized) {
      case "SECP256K1", "ES256K" -> "ES256K";
      case "SECP256R1", "P256", "ES256", "EC" -> "ES256";
      default -> throw new SDJWTException("Unsupported key algorithm: " + keyAlgorithm);
    };
  }

  private static void validateJwk(Map<String, Object> jwk) {
    validateNotNull(jwk, "Holder JWK");
    if (jwk.isEmpty()) {
      throw new SDJWTException("Holder JWK cannot be empty");
    }
    if (!jwk.containsKey("kty")) {
      throw new SDJWTException("Holder JWK must contain 'kty' field");
    }
  }

  private static void validateNotNull(Object value, String fieldName) {
    if (value == null) {
      throw new SDJWTException(fieldName + " cannot be null");
    }
  }

  private static void validateNotEmpty(String value, String fieldName) {
    if (value == null || value.trim().isEmpty()) {
      throw new SDJWTException(fieldName + " cannot be null or empty");
    }
  }

  /**
   * Extracts pure DID from a DID URL.
   * Examples:
   *   - "did:omn:issuer?version=1#assert" -> "did:omn:issuer"
   *   - "did:omn:issuer#assert" -> "did:omn:issuer"
   *   - "did:omn:issuer" -> "did:omn:issuer"
   *
   * @param didUrl the DID URL which may contain query and/or fragment
   * @return the pure DID without query or fragment
   */
  private static String extractPureDid(String didUrl) {
    if (didUrl == null) {
      return null;
    }
    return didUrl.split("[?#]")[0];
  }

  private record SignerInfo(String algorithm, JWSSigner signer) {}
}
