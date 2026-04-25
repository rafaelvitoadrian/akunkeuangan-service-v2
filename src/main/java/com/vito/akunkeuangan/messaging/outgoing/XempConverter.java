package com.vito.akunkeuangan.messaging.outgoing;

import com.pantor.blink.DefaultObjectModel;
import com.vito.akun.xemp.convert.basic.BasicXempDecoder;
import com.vito.akun.xemp.convert.basic.BasicXempEncoder;
import com.vito.akun.xemp.execption.XempException;
import com.vito.akun.xemp.generated.base.XempMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 *
 * @author Vito
 */
@Component
public class XempConverter {
    private final BasicXempDecoder xempDecoder;
    private final BasicXempEncoder xempEncoder;

    public XempConverter() {
        this.xempDecoder = new BasicXempDecoder();
        this.xempEncoder = new BasicXempEncoder();
    }

    public XempConverter(DefaultObjectModel objectModel) {
        this.xempDecoder = new BasicXempDecoder(objectModel);
        this.xempEncoder = new BasicXempEncoder(objectModel);
    }

    public XempConverter(BasicXempDecoder xempDecoder, BasicXempEncoder xempEncoder) {
        this.xempDecoder = xempDecoder;
        this.xempEncoder = xempEncoder;
    }

    public XempMessage decode(byte[] blinkBytes) throws XempException {
        return this.xempDecoder.decode(blinkBytes);
    }

    public byte[] encode(XempMessage msg) throws XempException {
        return this.xempEncoder.encode(msg);
    }
}