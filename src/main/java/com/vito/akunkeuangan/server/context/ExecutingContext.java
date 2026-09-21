package com.vito.akunkeuangan.server.context;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Predicate;

import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.util.Misc;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

public class ExecutingContext implements Cloneable {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ExecutingContext.class);
    private static final ThreadLocal<ExecutingContext> CURRENT = new ThreadLocal();
    public static final String SYSTEM_USER_NAME = "AKN-SYSTEM";
    public static final String SWIFT_USER_NAME = "swiftuser";
    private ExecutingEvent event;
    private ExecutingUser user;

    public static ExecutingContext get() {
        ExecutingContext current = (ExecutingContext) CURRENT.get();
        return current == null ? null : current.clone();
    }

    public static boolean exists() {
        return CURRENT.get() != null;
    }

    public static synchronized void set(ExecutingContext ctx) {
        if (ctx != null) {
            if (ctx.user == null) {
                MDC.put("user", "AKN-SYSTEM");
            } else if (ctx.user.isAnonymous()) {
                MDC.put("user", "ANONYMOUS");
            } else if (ctx.user.getAuthenticatedUser() != null) {
                MDC.put("user", "AKN/" + ctx.user.getAuthenticatedUser().getEmail().toUpperCase());
            }
        } else {
            MDC.remove("user");
        }
        CURRENT.set(ctx);
    }

    public static ExecutingContext create(ExecutingEvent event, ExecutingUser userInfo) {
        return new ExecutingContext(event, userInfo);
    }

    public static ExecutingContext createSystemContext(ExecutingEvent event) {
        return new ExecutingContext(event, (ExecutingUser) null);
    }

    public static void updateEvent(ExecutingEvent event) {
        ExecutingContext ctx = get();
        if (ctx != null) {
            ctx.event = event;
            set(ctx);
        }

    }

    public static void updateUser(ExecutingUser user) {
        ExecutingContext ctx = get();
        if (ctx != null) {
            ctx.user = user;
            set(ctx);
        }

    }

    public static void clear() {
        set((ExecutingContext) null);
    }

    protected ExecutingContext clone() {
        try {
            ExecutingContext clone = (ExecutingContext)super.clone();
            clone.event = this.event();
            clone.user = (ExecutingUser)this.executingUser().orElse(null);
            return clone;
        } catch (CloneNotSupportedException var2) {
            log.trace("Object.clone() not supported", var2);
            return new ExecutingContext(this.event(), (ExecutingUser)this.executingUser().orElse(null));
        }
    }

    public static Locale getLocale() {
        return ExecutingUser.DEFAULT_LOCALE;
    }

    public static String getLocaleLanguageCode() {
        Locale locale = getLocale();
        String var10000 = locale.getLanguage();
        return var10000 + "-" + locale.getCountry();
    }

    public ExecutingEvent event() {
        return this.event.clone();
    }

    public ExecutingUser runningAs() {
        return this.isRunningAsSystem() ? null : this.user.clone();
    }


    public Optional<ExecutingUser> executingUser() {
        return this.isRunningAsSystem() ? Optional.empty() : Optional.ofNullable(this.user.clone());
    }

    public static boolean isSystem() {
        return (Boolean) Optional.ofNullable(get()).map(ExecutingContext::isRunningAsSystem).orElse(false);
    }

    public static boolean isSystemOrCSDUserActive() {
        return (Boolean) Optional.ofNullable(get()).map(ExecutingContext::isSystemOrCSDUser).orElse(false);
    }

    public static boolean isNonCSDUserActive() {
        return (Boolean) Optional.ofNullable(get()).map((ctx) -> {
            return !ctx.isSystemOrCSDUser();
        }).orElse(false);
    }

    public static boolean isCSDUserActive() {
        return (Boolean) Optional.ofNullable(get()).map(ExecutingContext::isCSDUserInternal).orElse(false);
    }

    public static boolean effectiveStakeholderMatches(long identStakeholder) {
        return true;
    }

    public boolean isRunningAsSystem() {
        return this.user == null;
    }

    public boolean isSystemOrCSDUser() {
        return this.isRunningAsSystem() || this.isCSDUserInternal();
    }

    /**
     * @deprecated
     */
    @Deprecated(
            since = "2020-04-03"
    )
    public boolean isCSDUser() {
        return this.isCSDUserInternal();
    }

    private boolean isCSDUserInternal() {
        return true;
    }

    public boolean isSwiftUser() {
        return true;
    }

    public String effectiveUserName() {
        return this.isRunningAsSystem() ? "AKN-SYSTEM" : "AKN/"+
                (String)this.executingUser().map(ExecutingUser::getAuthenticatedUser).map(UserPO::getEmail).orElse(null).toUpperCase();
    }

    public Long effectiveUserIdent() {
        return (Long)this.executingUser().map(ExecutingUser::getAuthenticatedUser).map(UserPO::getId).orElse(null);
    }

    public static Runnable wrapInSystemContext(ExecutingEvent executingEvent, Runnable runnable) {
        return wrapInSystemContext(executingEvent, runnable, (String) null);
    }

    public static Runnable wrapInSystemContext(ExecutingEvent executingEvent, Runnable runnable, String temporaryThreadName) {
        return () -> {
            set(createSystemContext(executingEvent));
            String oldThreadName = Misc.renameThread(temporaryThreadName);

            try {
                runnable.run();
            } finally {
                clear();
                Misc.renameThread(oldThreadName);
            }

        };
    }

    @Generated
    private ExecutingContext(ExecutingEvent event, ExecutingUser user) {
        this.event = event;
        this.user = user;
    }
}

