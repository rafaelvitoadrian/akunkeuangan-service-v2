package com.vito.akunkeuangan.kernel.security;

import java.util.ArrayDeque;
import java.util.Deque;

public class AuthenticatorDequeFactory {
    private AuthenticatorDequeFactory() {
    }

    public static Deque<IAuthenticator> newStack() {
        return newStack(authenticationType());
    }

    private static Deque<IAuthenticator> newStack(AuthenticationDeque stackType) {
        Deque<IAuthenticator> deque = new ArrayDeque();
        switch (stackType) {
            case STANDARD:
                deque.push(new StandardAuthentication());
                break;
            case RSA:
//                deque.push(new RSAAuthentication());
                break;
            default:
                throw new RuntimeException("Unknown stack type: " + stackType);
        }

        return deque;
    }

    public static AuthenticationDeque authenticationType() {
        boolean useRSA = false;
//        if (System.getProperty("condico.rsa.use") != null && Boolean.valueOf(System.getProperty("condico.rsa.use"))) {
//            useRSA = true;
//        }

//        if (!useRSA) {
            return AuthenticationDeque.STANDARD;
//        } else {
//            switch (userApplicationType) {
//                case CCS:
//                case CMSDataDownloader:
//                case ECHManager:
//                    return AuthenticationDeque.RSA;
//                default:
//                    return AuthenticationDeque.STANDARD;
//            }
//        }
    }
}
