package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.generated.base.XempMessage;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.apache.deltaspike.core.api.exception.control.ExceptionHandler;

@ExceptionHandler
public abstract class AbstractXempMessageObserver<T extends XempMessage> implements XempMessageObserver<T> {
    public Class<T> getMessageClass() {
        Type genericSuperClass = getClass().getGenericSuperclass();
        ParameterizedType parametrizedType = null;
        while (parametrizedType == null) {
            if (genericSuperClass instanceof ParameterizedType) {
                parametrizedType = (ParameterizedType)genericSuperClass;
                continue;
            }
            genericSuperClass = ((Class)genericSuperClass).getGenericSuperclass();
        }
        return (Class<T>)parametrizedType.getActualTypeArguments()[0];
    }
}
