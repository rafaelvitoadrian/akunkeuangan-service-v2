package com.vito.akunkeuangan.common;

import java.io.Serializable;

public class ExceptionTracking implements Serializable {
    private boolean logged = false;
    private String id = "";

    public ExceptionTracking() {
    }

    public boolean isLogged() {
        return this.logged;
    }

    public void setLogged(boolean logged) {
        this.logged = logged;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
