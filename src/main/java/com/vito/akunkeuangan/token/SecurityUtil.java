package com.vito.akunkeuangan.token;

import com.vito.akunkeuangan.config.AkunConfigurationCache;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.impl.crypto.MacProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Component
public class SecurityUtil {
    private static final Logger log = LoggerFactory.getLogger(SecurityUtil.class);
    public static final String BEARER = "Bearer";
    @Autowired
    private AkunConfigurationCache akunConfigurationCache;
    private SecretKey securityKey;

    @PostConstruct
    private void init() {
        if(akunConfigurationCache.getIsTest()){
            log.info("Application is in Test Mode, with Static SecureKey");
            byte[] keyBytes = "1234567890123456".getBytes(StandardCharsets.UTF_8); // 16 byte
            securityKey = new SecretKeySpec(keyBytes, "AES");
        }else{
            securityKey = generateKey();
        }
    }

    public Date toDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    private SecretKey generateKey() {
        return MacProvider.generateKey(SignatureAlgorithm.HS512);
    }

    public SecretKey getSecurityKey() {
        return securityKey;
    }
}

