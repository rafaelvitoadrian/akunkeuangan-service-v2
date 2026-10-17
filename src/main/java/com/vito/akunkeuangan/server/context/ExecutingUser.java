package com.vito.akunkeuangan.server.context;

import com.vito.akunkeuangan.jpa.user.UserPO;
import lombok.Generated;
import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Locale;
import java.util.Optional;

public class ExecutingUser implements Cloneable{
    public static final Locale DEFAULT_LOCALE;
    private boolean anonymous;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ExecutingUser.class);
    public static final String ANONYMOUS_USER_NAME = "ANONYMOUS";
    private Optional<Locale> locale;
    private UserPO authenticatedUser;

    public static ExecutingUser create(UserPO authenticatedUser) {
        Validate.notNull(authenticatedUser);
        return new ExecutingUser(authenticatedUser, Optional.empty(), false);
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public void setAnonymous(boolean anonymous) {
        this.anonymous = anonymous;
    }
    public ExecutingUser clone() {
        try {
            return (ExecutingUser)super.clone();
        } catch (CloneNotSupportedException var2) {
            log.trace("Object.clone() not supported", var2);
            return new ExecutingUser(this.authenticatedUser, this.locale, this.anonymous);
        }
    }
    public Locale effectiveLocale() {
        return (Locale)this.locale.orElse(DEFAULT_LOCALE);
    }
    public Optional<Locale> getLocale() {
        return locale;
    }

    public void setLocale(Optional<Locale> locale) {
        this.locale = locale;
    }

    public UserPO getAuthenticatedUser() {
        return authenticatedUser;
    }

    public void setAuthenticatedUser(UserPO authenticatedUser) {
        this.authenticatedUser = authenticatedUser;
    }

    @Generated
    private ExecutingUser(UserPO authenticatedUser, Optional<Locale> locale, boolean anonymous) {
        this.authenticatedUser = authenticatedUser;
        this.locale = locale;
        this.anonymous = anonymous;
    }

    static {
        DEFAULT_LOCALE = Locale.US;
    }
}
