package com.holopov.bookstoreauth.service;

public interface TokenService {
    String generateToken(String clientId);
}
