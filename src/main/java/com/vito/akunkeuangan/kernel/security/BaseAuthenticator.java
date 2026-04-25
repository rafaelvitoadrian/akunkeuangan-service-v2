package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.util.BeanResolver;
import com.vito.akunkeuangan.util.CdiBeanResolver;

public abstract class BaseAuthenticator implements IAuthenticator {
    private BeanResolver beanResolver;
    protected boolean useFirstPass = true;

    public BaseAuthenticator() {
    }

    public boolean getUseFirstPass() {
        return this.useFirstPass;
    }

    protected BeanResolver beanResolver() {
        if (this.beanResolver == null) {
            this.beanResolver = new CdiBeanResolver();
        }

        return this.beanResolver;
    }
}
