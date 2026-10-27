/*
 * Copyright 2026 OmniOne.
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
package org.omnione.did.sdjwt.core.oid4vci;

import org.junit.jupiter.api.Test;
import org.omnione.did.sdjwt.crypto.SignedJWT;
import org.omnione.did.sdjwt.crypto.impl.ECDSAVerifier;
import org.omnione.did.sdjwt.exception.SDJWTException;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OID4VCIssuerIssuerSignedClaimsTest {

  @Test
  void issuerSignedStatusIsNotDisclosedAndSignatureIsValid() throws Exception {
    KeyPair issuerKeys = generateKeyPair();
    KeyPair holderKeys = generateKeyPair();
    OID4VCIssuer issuer = new OID4VCIssuer(
        issuerKeys.getPrivate(), "did:example:issuer#key-1");
    Map<String, Object> status = Map.of("status_list", Map.of(
        "uri", "https://issuer.example/status/1", "idx", 12L));

    String credential = issuer.issueCredentialWithIssuerSignedClaims(
        "IdentityCredential", Map.of("given_name", "Alice"),
        Map.of("status", status), holderKeys.getPublic());

    String[] parts = credential.split("~");
    SignedJWT issuerJwt = SignedJWT.parse(parts[0]);
    Map<String, Object> payload = issuerJwt.getJWTClaimsSet();
    @SuppressWarnings("unchecked")
    Map<String, Object> signedStatus = (Map<String, Object>) payload.get("status");
    @SuppressWarnings("unchecked")
    Map<String, Object> signedStatusList =
        (Map<String, Object>) signedStatus.get("status_list");
    assertEquals("https://issuer.example/status/1", signedStatusList.get("uri"));
    assertEquals(12L, ((Number) signedStatusList.get("idx")).longValue());
    assertNotNull(payload.get("_sd"));
    assertTrue(issuerJwt.verify(new ECDSAVerifier((ECPublicKey) issuerKeys.getPublic())));

    assertTrue(parts.length > 1);
    for (int index = 1; index < parts.length; index++) {
      String disclosure = new String(Base64.getUrlDecoder().decode(parts[index]),
          StandardCharsets.UTF_8);
      assertFalse(disclosure.contains("status"));
      assertFalse(disclosure.contains("status_list"));
    }
  }

  @Test
  void claimCannotBeIssuerSignedAndDisclosableAtTheSameTime() throws Exception {
    KeyPair issuerKeys = generateKeyPair();
    KeyPair holderKeys = generateKeyPair();
    OID4VCIssuer issuer = new OID4VCIssuer(
        issuerKeys.getPrivate(), "did:example:issuer#key-1");

    assertThrows(SDJWTException.class, () -> issuer.issueCredentialWithIssuerSignedClaims(
        "IdentityCredential", Map.of("status", Map.of()),
        Map.of("status", Map.of()), holderKeys.getPublic()));
  }

  @Test
  void issuerSignedClaimsCannotReplaceReservedClaims() throws Exception {
    KeyPair issuerKeys = generateKeyPair();
    KeyPair holderKeys = generateKeyPair();
    OID4VCIssuer issuer = new OID4VCIssuer(
        issuerKeys.getPrivate(), "did:example:issuer#key-1");

    assertThrows(SDJWTException.class, () -> issuer.issueCredentialWithIssuerSignedClaims(
        "IdentityCredential", Map.of(), Map.of("iss", "did:example:attacker"),
        holderKeys.getPublic()));
  }

  private static KeyPair generateKeyPair() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
    generator.initialize(new ECGenParameterSpec("secp256r1"));
    return generator.generateKeyPair();
  }
}
