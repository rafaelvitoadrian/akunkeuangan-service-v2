package com.vito.akunkeuangan.jpa.security;

public interface IAccessLevel {
    long VIEW = 2L;
    long INITIATE = 3L;
    long APPROVE = 4L;
    String VIEW_ACCESS_LEVEL_NAME = "View";
    String INITIATE_ACCESS_LEVEL_NAME = "Initiate";

    long getIdentAccessLevel();

    String getAccessLevelName();
}

