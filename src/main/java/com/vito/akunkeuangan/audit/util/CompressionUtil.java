package com.vito.akunkeuangan.audit.util;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterOutputStream;

import com.vito.akunkeuangan.audit.execption.AuditException;
import org.apache.commons.io.output.ByteArrayOutputStream;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

public class CompressionUtil {

    private CompressionUtil() {
    }

    public static byte[] getCompressedData(String data) {
        if (StringUtils.isEmpty(data)) {
            return new byte[0];
        } else {
            ByteArrayOutputStream result = new ByteArrayOutputStream();

            try {
                DeflaterOutputStream compressor = new DeflaterOutputStream(result);

                try {
                    compressor.write(data.getBytes(StandardCharsets.UTF_8));
                } catch (Throwable var6) {
                    try {
                        compressor.close();
                    } catch (Throwable var5) {
                        var6.addSuppressed(var5);
                    }

                    throw var6;
                }

                compressor.close();
            } catch (IOException var7) {
                throw new AuditException(var7.getMessage(), var7);
            }

            return result.toByteArray();
        }
    }

    public static Optional<String> getUncompressedString(byte[] blob) {
        if (ArrayUtils.isEmpty(blob)) {
            return Optional.empty();
        } else {
            ByteArrayOutputStream result = new ByteArrayOutputStream();

            try {
                InflaterOutputStream decompressor = new InflaterOutputStream(result);

                try {
                    decompressor.write(blob);
                } catch (Throwable var6) {
                    try {
                        decompressor.close();
                    } catch (Throwable var5) {
                        var6.addSuppressed(var5);
                    }

                    throw var6;
                }

                decompressor.close();
            } catch (IOException var7) {
                throw new AuditException(var7.getMessage(), var7);
            }

            return Optional.of(new String(result.toByteArray(), StandardCharsets.UTF_8));
        }
    }
}

