package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.server.context.ExecutingUser;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Component
public class ExecutingUserCache {
    private ExecutingUserCache self;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ExecutingUserCache.class);

    private static final Map<String, ExecutingUser> USER_CACHE = Collections.synchronizedMap(new HashMap());

    public void clear() {
        USER_CACHE.clear();
    }

    public ExecutingUser get(String name) {
        return (ExecutingUser)USER_CACHE.get(name);
    }

    public void put(UserPO userPO){
        USER_CACHE.put(userPO.getEmail(), ExecutingUser.create(userPO));
        log.info("Caching User Session [{}] to Server","AKN/"+userPO.getEmail().toUpperCase());
    }

    public void getSize(){
        log.info("Size USER_CACHE [{}]",USER_CACHE.size());
    }
}
