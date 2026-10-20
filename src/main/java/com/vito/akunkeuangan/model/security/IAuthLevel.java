package com.vito.akunkeuangan.model.security;

public interface IAuthLevel {
    long NONE = 1L;
    long SINGLE = 2L;
    long DOUBLE = 3L;

    long getIdentAuthLevel();

    String getAuthLevelName();
}
