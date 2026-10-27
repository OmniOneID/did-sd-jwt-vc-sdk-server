/*
 * Copyright 2026 OmniOne.
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
package org.omnione.did.sdjwt.core.validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.omnione.did.sdjwt.core.oid4vci.OID4VCIssuer;
import org.omnione.did.sdjwt.datamodel.SDJWT;
import org.omnione.did.sdjwt.util.Base64UrlUtils;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.spec.ECGenParameterSpec;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SDJWTValidatorTypHeaderTest {

  private static final String TYPE_WARNING_PREFIX = "Credential JWT type is not";

  private final SDJWTValidator validator = new SDJWTValidator();

  @ParameterizedTest
  @ValueSource(strings = {"dc+sd-jwt", "dc+sd-jwt-did", "JWT"})
  void acceptedTypDoesNotProduceTypeWarning(String typ) {
    SDJWTValidator.ValidationResult result = validator.validate(
        credentialWithHeader("{\"alg\":\"ES256\",\"typ\":\"" + typ + "\"}"));

    assertTrue(typeWarnings(result).isEmpty(), "Unexpected warnings: " + result.getWarnings());
    assertEquals(typ, result.getMetadata().get("credentialJwtType"));
  }

  @Test
  void unexpectedTypIsReportedByTypValueNotAlg() {
    SDJWTValidator.ValidationResult result = validator.validate(
        credentialWithHeader("{\"alg\":\"ES256\",\"typ\":\"vc+sd-jwt\"}"));

    List<String> typeWarnings = typeWarnings(result);
    assertEquals(1, typeWarnings.size());
    assertTrue(typeWarnings.get(0).endsWith(": vc+sd-jwt"), typeWarnings.get(0));
  }

  @Test
  void typWithoutAlgIsReportedAsErrorInsteadOfThrowing() {
    SDJWTValidator.ValidationResult result = validator.validate(
        credentialWithHeader("{\"typ\":\"dc+sd-jwt\"}"));

    assertFalse(result.isValid());
    assertTrue(result.getErrors().contains("Credential JWT header missing 'alg' claim"),
        "Errors: " + result.getErrors());
  }

  @Test
  void kidBasedIssuerCredentialHasNoTypeWarning() throws Exception {
    KeyPair issuerKeys = generateKeyPair();
    OID4VCIssuer issuer = new OID4VCIssuer(issuerKeys.getPrivate(), "did:example:issuer#key-1");
    String credential = issuer.issueCredential(
        "IdentityCredential", Map.of("given_name", "Alice"), generateKeyPair().getPublic());

    SDJWTValidator.ValidationResult result = validator.validate(SDJWT.parse(credential));

    assertTrue(result.isValid(), "Errors: " + result.getErrors());
    assertEquals("dc+sd-jwt-did", result.getMetadata().get("credentialJwtType"));
    assertTrue(typeWarnings(result).isEmpty(), "Unexpected warnings: " + result.getWarnings());
  }

  private static SDJWT credentialWithHeader(String headerJson) {
    String jwt = Base64UrlUtils.encode(headerJson)
        + "." + Base64UrlUtils.encode("{\"_sd_alg\":\"sha-256\"}")
        + "." + Base64UrlUtils.encode("signature");
    return new SDJWT(jwt, List.of());
  }

  private static List<String> typeWarnings(SDJWTValidator.ValidationResult result) {
    return result.getWarnings().stream()
        .filter(warning -> warning.startsWith(TYPE_WARNING_PREFIX))
        .toList();
  }

  private static KeyPair generateKeyPair() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
    generator.initialize(new ECGenParameterSpec("secp256r1"));
    return generator.generateKeyPair();
  }
}
