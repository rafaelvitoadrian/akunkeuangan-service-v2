package com.vito.akunkeuangan.kernel.resolver;

import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akun.xemp.generated.base_ksei.FileUploadDetails;
import com.vito.akunkeuangan.jpa.fileupload.RejectedUploadEntryPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
@Component
public class FileUploadDetailHelper {
    public static final int MAX_REJECT_REASON_LENGTH = 500;
    private static final String DEFAULT_SENDER = "CSD";
    private static final String EXTENDED_FILE_NAME_PATTERN = "(.*)_[0-9]+_[A-Za-z0-9]+(\\.[^.]+)";

    public FileUploadDetailHelper() {
    }

//    public RejectedUploadEntryPO convertToRejectedUploadEntryPO(FormatError formatError) {
//        return this.createRejectedUploadEntry(formatError.getRejectionReason(), formatError, FormatError::getFileDetails);
//    }

    public <T extends XempMessage> RejectedUploadEntryPO createRejectedUploadEntry(String rejectReason, T message, Function<T, FileUploadDetails> uploadDetailsProducer) {
        RejectedUploadEntryPO rejectedUploadEntry = new RejectedUploadEntryPO();
        rejectedUploadEntry.setRejectReason(truncateRejectReason(rejectReason));
        rejectedUploadEntry.setTimestamp(LocalDateTime.now());
        FileUploadDetails uploadDetails = (FileUploadDetails)uploadDetailsProducer.apply(message);
        rejectedUploadEntry.setFileName(resolveOriginalFileName(uploadDetails.getFileName()));
        rejectedUploadEntry.setSender(this.resolveSender(uploadDetails.getSendingParticipant()));
        rejectedUploadEntry.setExtendedFileName(uploadDetails.getFileName());
        return rejectedUploadEntry;
    }

    public static String truncateRejectReason(String rejectReason) {
        return StringUtils.abbreviate(rejectReason, 500);
    }

    public static String resolveOriginalFileName(String extendedFileName) {
        Pattern pattern = Pattern.compile("(.*)_[0-9]+_[A-Za-z0-9]+(\\.[^.]+)");
        Matcher matcher = pattern.matcher(extendedFileName);
        if (matcher.matches()) {
            String var10000 = matcher.group(1);
            return var10000 + matcher.group(2);
        } else {
            return extendedFileName;
        }
    }

    protected String resolveSender(String sender) {
        return StringUtils.isEmpty(sender) ? this.getDefaultSender() : sender;
    }

    protected String getDefaultSender() {
        return "CSD";
    }
}

