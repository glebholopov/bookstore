package com.holopov.bookstoreauth.model;

import lombok.Value;

@Value
public class User {
    String clientId;
    String clientSecret;
}
