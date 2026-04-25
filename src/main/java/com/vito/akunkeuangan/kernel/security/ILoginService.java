package com.vito.akunkeuangan.kernel.security;

public interface ILoginService {
    boolean login(String var1, String var2, String var3, long var4);

    void logoutExecutingUser();
}
