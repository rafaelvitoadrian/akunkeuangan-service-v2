package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.generated.base.XempMessage;
import java.lang.reflect.ParameterizedType;

public interface XempMessageObserver<T extends XempMessage> extends XempGenericMessageObserver<T> {
    default Class<T> getMessageClass() {
        ParameterizedType superclass = (ParameterizedType)getClass().getGenericInterfaces()[0];
        return (Class<T>)superclass.getActualTypeArguments()[0];
    }
    default boolean shouldRetryBeforeHandlingError(T observable, Exception exception) {
        return false;
    }
    default void handleError(T observable, Exception exception) {}
}
