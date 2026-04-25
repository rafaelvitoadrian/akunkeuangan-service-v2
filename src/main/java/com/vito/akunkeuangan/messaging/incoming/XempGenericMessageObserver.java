package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.generated.base.XempMessage;

/**
 *
 * @author Vito
 */
public interface XempGenericMessageObserver<T extends XempMessage> {
    void observe(T paramT);
}
