package com.vito.akunkeuangan.messaging.outgoing;

import com.vito.akun.xemp.KseiXempObjectModelFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class AkunXempConverter extends XempConverter {
    public AkunXempConverter() {
        super(KseiXempObjectModelFactory.createObjectModel());
    }
}

