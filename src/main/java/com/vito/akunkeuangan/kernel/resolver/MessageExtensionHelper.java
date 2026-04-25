package com.vito.akunkeuangan.kernel.resolver;

import com.vito.akun.xemp.generated.base_ksei.FileUploadDetails;
import com.vito.akunkeuangan.jpa.fileupload.ISuccessfulUploadEntryPersister;
import com.vito.akunkeuangan.jpa.fileupload.SuccessfulUploadEntryPO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MessageExtensionHelper {
    @Autowired
    private ISuccessfulUploadEntryPersister successfulUploadEntryPersister;
    @Autowired
    private  IDNFileUploadDetailHelper fileUploadDetailHelper;
    public void processExtensionInformation(FileUploadDetails fileUploadDetails) {
        if (fileUploadDetails != null) {
            SuccessfulUploadEntryPO successfulUploadEntry = new SuccessfulUploadEntryPO();
            this.fileUploadDetailHelper.resolveFileUploadDetails(successfulUploadEntry, fileUploadDetails);
            this.successfulUploadEntryPersister.createSuccessfulUploadEntry(successfulUploadEntry);
        }

    }
}
