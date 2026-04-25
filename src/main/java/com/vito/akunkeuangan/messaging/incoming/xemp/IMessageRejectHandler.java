package com.vito.akunkeuangan.messaging.incoming.xemp;

import com.vito.akun.xemp.generated.base.XempMessage;

public interface IMessageRejectHandler<T extends XempMessage> {
    void rejectMessage(T var1, Exception var2);
}
