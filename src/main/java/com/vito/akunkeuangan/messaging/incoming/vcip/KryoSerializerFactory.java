package com.vito.akunkeuangan.messaging.incoming.vcip;

import com.vito.kryo.KryoSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class KryoSerializerFactory {

    @Bean
    public KryoSerializer createKryoSerializer() {
        return KryoSerializer.newInstance();
    }
}

