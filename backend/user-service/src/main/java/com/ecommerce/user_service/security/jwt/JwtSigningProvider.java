package com.ecommerce.user_service.security.jwt;

public interface JwtSigningProvider {
    byte[] sign(byte[] data);

    String getKeyId();
}