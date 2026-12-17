package com.ecommerce.user_service.security.signing;

import com.ecommerce.user_service.security.jwt.JwtSigningProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

@Component
@Profile("local")
public class LocalRsaSigningProvider implements JwtSigningProvider {

    private final PrivateKey privateKey;
    private final String keyId;

    public LocalRsaSigningProvider(@Value("${security.jwt.local.private-key-path}") String privateKeyPath, @Value("${security.jwt.local.key-id}")String keyId) {
        this.privateKey = loadPrivateKey(privateKeyPath);
        this.keyId = keyId;
    }

    private PrivateKey loadPrivateKey(String privateKeyPath) {

        try {
            String pem = Files.readString(Path.of(privateKeyPath));

            String base64Key = pem
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s", "");

            byte[] keyBytes = Base64.getDecoder().decode(base64Key);

            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);

            KeyFactory keyFactory = KeyFactory.getInstance("RSA");

            return keyFactory.generatePrivate(keySpec);
        }
        catch (IOException e) {
            throw new IllegalStateException("Cannot read private key from file: " + privateKeyPath, e);
        }
        catch (NoSuchAlgorithmException e){
            throw new IllegalStateException("RSA algorithm not available", e);
        }
        catch (InvalidKeySpecException e) {
            throw new IllegalStateException("Invalid RSA private key format", e);
        }
        catch (IllegalArgumentException e) {
            throw new IllegalStateException("Invalid base64Key", e);
        }
    }

    @Override
    public byte[] sign(byte[] data) {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");

            signature.initSign(privateKey);

            signature.update(data);

            return signature.sign();
        }
        catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA256withRSA algorithm not available", e);
        } catch (InvalidKeyException e) {
            throw new IllegalStateException("Invalid RSA private key", e);
        } catch (SignatureException e) {
            throw new IllegalStateException("Invalid RSA signature", e);
        }

    }

    @Override
    public String getKeyId(){
        return keyId;
    }



}
