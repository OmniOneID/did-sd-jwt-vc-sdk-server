/*
 * Copyright 2026 OmniOne.
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
package org.omnione.did.sdjwt.core.oid4vci;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.omnione.did.sdjwt.crypto.SignedJWT;
import org.omnione.did.sdjwt.exception.SDJWTException;

import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OID4VCIssuerKeyAlgorithmTest {

  private static final String ISSUER_KID = "did:example:issuer#key-1";
  private static final CompactSigner FIXED_SIGNER = (keyId, hash) -> new byte[64];

  @ParameterizedTest
  @CsvSource({
      "Secp256k1, ES256K",
      "SECP256K1, ES256K",
      "secp256k1, ES256K",
      "Secp_256k1, ES256K",
      "ES256K, ES256K",
      "es256k, ES256K",
      "ES-256K, ES256K",
      "Secp256r1, ES256",
      "SECP256R1, ES256",
      "secp256r1, ES256",
      "Secp-256r1, ES256",
      "P-256, ES256",
      "p-256, ES256",
      "P256, ES256",
      "P_256, ES256",
      "ES256, ES256",
      "es256, ES256",
      "EC, ES256",
      "ec, ES256"
  })
  void keyAlgorithmMapsToJwsAlgorithm(String keyAlgorithm, String expectedAlg) throws Exception {
    OID4VCIssuer issuer = new OID4VCIssuer(FIXED_SIGNER, ISSUER_KID, keyAlgorithm);

    String credential = issuer.issueCredential(
        "IdentityCredential", Map.of("given_name", "Alice"), holderPublicKey());

    SignedJWT issuerJwt = SignedJWT.parse(credential.split("~")[0]);
    assertEquals(expectedAlg, issuerJwt.getHeader().get("alg"));
  }

  @ParameterizedTest
  @ValueSource(strings = {"Secp384r1", "secp521r1", "P-384", "ES384", "Ed25519"})
  void unsupportedKeyAlgorithmIsRejected(String keyAlgorithm) throws Exception {
    OID4VCIssuer issuer = new OID4VCIssuer(FIXED_SIGNER, ISSUER_KID, keyAlgorithm);
    PublicKey holderPublicKey = holderPublicKey();

    SDJWTException exception = assertThrows(SDJWTException.class, () -> issuer.issueCredential(
        "IdentityCredential", Map.of("given_name", "Alice"), holderPublicKey));

    assertTrue(hasMessageInCauseChain(exception, "Unsupported key algorithm: " + keyAlgorithm),
        "Expected 'Unsupported key algorithm' in cause chain of: " + exception);
  }

  private static PublicKey holderPublicKey() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("EC");
    generator.initialize(new ECGenParameterSpec("secp256r1"));
    return generator.generateKeyPair().getPublic();
  }

  private static boolean hasMessageInCauseChain(Throwable throwable, String message) {
    for (Throwable current = throwable; current != null; current = current.getCause()) {
      if (current.getMessage() != null && current.getMessage().contains(message)) {
        return true;
      }
    }
    return false;
  }
}
