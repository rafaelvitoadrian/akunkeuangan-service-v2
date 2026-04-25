package com.vito.akunkeuangan.kernel.resolver;

import com.vito.akun.xemp.generated.base_ksei.FileUploadDetails;
import com.vito.akunkeuangan.jpa.fileupload.SuccessfulUploadEntryPO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class IDNFileUploadDetailHelper extends FileUploadDetailHelper{
    public void resolveFileUploadDetails(SuccessfulUploadEntryPO successfulUploadEntry, FileUploadDetails uploadDetails) {
        successfulUploadEntry.setFileName(resolveOriginalFileName(uploadDetails.getFileName()));
        successfulUploadEntry.setSender(this.resolveSender(uploadDetails.getSendingParticipant()));
        successfulUploadEntry.setExtendedFileName(uploadDetails.getFileName());
        successfulUploadEntry.setTimestamp(LocalDateTime.now());
    }
}
