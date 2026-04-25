package com.vito.akunkeuangan.messaging.incoming.vcip;

import com.vito.vcip.api.messages.BaseGatewayTargetingMsg;
import com.vito.akun.xemp.observers.IncomingMessageObserver;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public interface  VcipMessageObserver <T extends BaseGatewayTargetingMsg> extends IncomingMessageObserver<T> {
    default Class<T> getMessageClass() {
        Type genericInterface = this.getClass().getGenericInterfaces()[0];
        ParameterizedType type;

        if (genericInterface instanceof ParameterizedType) {
            type = (ParameterizedType) genericInterface;
        } else {
            type = (ParameterizedType) this.getClass().getSuperclass().getGenericInterfaces()[0];
        }

        return (Class<T>) type.getActualTypeArguments()[0];
    }
}
