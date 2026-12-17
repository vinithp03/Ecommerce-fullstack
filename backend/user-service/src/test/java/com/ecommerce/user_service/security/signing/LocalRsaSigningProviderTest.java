
package com.ecommerce.user_service.security.signing;

import com.ecommerce.user_service.security.jwt.JwtSigningProvider;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LocalRsaSigningProviderTest {

    @Test
    void shouldSignDataAndVerifyWithPublicKey() throws Exception {

        // 1. Create signing provider using private key
        JwtSigningProvider provider =
                new LocalRsaSigningProvider("secrets/jwt-private.pem","ecommerce-local-rsa-2026");

        // 2. Data that we want to sign
        byte[] data = "Hello JWT".getBytes(StandardCharsets.UTF_8);

        // 3. Generate digital signature
        byte[] signedData = provider.sign(data);

        // 4. Load public key
        String pem = Files.readString(Path.of("secrets/jwt-public.pem"));

        String base64Key = pem
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        byte[] keyBytes = Base64.getDecoder().decode(base64Key);

        PublicKey publicKey = KeyFactory.getInstance("RSA")
                .generatePublic(new X509EncodedKeySpec(keyBytes));

        // 5. Verify signature
        Signature verifier = Signature.getInstance("SHA256withRSA");
        verifier.initVerify(publicKey);
        verifier.update(data);

        assertTrue(verifier.verify(signedData));
    }
}
