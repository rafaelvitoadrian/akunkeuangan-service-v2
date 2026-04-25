package com.vito.akunkeuangan.kernel.security;

public enum AuthenticationDeque {
    STANDARD("standard"),
    RSA("rsa");

    private String value;

    private AuthenticationDeque(String value) {
        this.value = value;
    }

    public String value() {
        return this.value;
    }
}
