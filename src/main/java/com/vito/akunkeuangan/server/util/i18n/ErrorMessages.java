package com.vito.akunkeuangan.server.util.i18n;


import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingUser;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class ErrorMessages {
    private static final UTF8Control UTF8_CONTROL = new UTF8Control();
    private static final String DEFAULT_BUNDLE_NAME = "ErrorMessages";

    private ErrorMessages() {
    }

    public static String msg(String key) {
        return msgFromBundle(key, "ErrorMessages");
    }

    public static String msgFromBundle(String key, String bundleName) {
        return getResourceBundle(bundleName).getString(key);
    }

    public static String msg(String key, Object... args) {
        String message = msg(key);
        return args != null && args.length != 0 ? (new MessageFormat(message, getLocale())).format(args) : message;
    }

    private static ResourceBundle getResourceBundle(String bundleName) {
        return ResourceBundle.getBundle(bundleName, getLocale(), UTF8_CONTROL);
    }

    private static Locale getLocale() {
        return !ExecutingContext.exists() ? ExecutingUser.DEFAULT_LOCALE : (Locale)ExecutingContext.get().executingUser().map(ExecutingUser::effectiveLocale).orElse(ExecutingUser.DEFAULT_LOCALE);
    }
}

