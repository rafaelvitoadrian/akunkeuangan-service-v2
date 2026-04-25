package com.vito.akunkeuangan.messaging.incoming.util;

import com.vito.akunkeuangan.jpa.fileupload.IRejectedUploadEntryPersister;
import com.vito.akunkeuangan.jpa.fileupload.RejectedUploadEntryPO;
import com.vito.akunkeuangan.kernel.resolver.FileUploadDetailHelper;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class FailedFileUploadHandler {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(FailedFileUploadHandler.class);
    private static final String FILE_UPLOAD_REJECT_ENTRY_CREATION_FAILED = "Failed to create a rejected upload entry record";
    private static final Pattern FILE_UPLOAD_RECORD_NUMBER_PATTERN = Pattern.compile("_([0-9]+$)");
    @Autowired
    private IRejectedUploadEntryPersister rejectedUploadEntryPersister;
    @Inject
    private FileUploadDetailHelper fileUploadDetailHelper;

    public FailedFileUploadHandler() {
    }


    private void persist(RejectedUploadEntryPO rejectedUploadEntry) {
        try {
            this.rejectedUploadEntryPersister.createRejectedUploadEntry(rejectedUploadEntry);
        } catch (Exception var3) {
            log.error("Failed to create a rejected upload entry record", var3);
        }

    }

//    public void persistFailedFileUploadGetRecordNumber(FileUploadableMessage fileUploadableMessage, String message) {
//        this.persistFailedFileUpload(fileUploadableMessage, ErrorMessages.msg("file.upload.message.rejected.due.to.row", new Object[]{this.getRejectedRecordNumber(fileUploadableMessage), message}));
//    }
//
//    public String getRejectedRecordNumber(FileUploadableMessage fileUploadableMessage) {
//        String fileName = fileUploadableMessage.getHeader().getBusinessMessageIdentifier();
//        Matcher recordNumberMatcher = FILE_UPLOAD_RECORD_NUMBER_PATTERN.matcher(fileName);
//        if (recordNumberMatcher.find()) {
//            return recordNumberMatcher.group(1);
//        } else {
//            log.warn("Failed to get record number from file " + fileName);
//            return "(not found)";
//        }
//    }
//
//    public Optional<String> extractRecordNumberFromFileName(FileUploadableMessage fileUploadableMessage) {
//        Matcher recordNumberMatcher = FILE_UPLOAD_RECORD_NUMBER_PATTERN.matcher(fileUploadableMessage.getHeader().getBusinessMessageIdentifier());
//        return recordNumberMatcher.find() ? Optional.of(recordNumberMatcher.group(1)) : Optional.empty();
//    }
}
