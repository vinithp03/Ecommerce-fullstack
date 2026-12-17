package com.ecommerce.user_service.security.jwt;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class JwtService {
    final private JwtSigningProvider jwtSigningProvider;

    public JwtService(JwtSigningProvider jwtSigningProvider) {
        this.jwtSigningProvider = jwtSigningProvider;
    }

    private String encode(String value){
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String createHeader() {
        String headerJson = """
            {
                "alg": "RS256",
                "typ": "JWT",
                "kid": "%s"
            }
            """.formatted(jwtSigningProvider.getKeyId());

        return encode(headerJson);
    }
}
