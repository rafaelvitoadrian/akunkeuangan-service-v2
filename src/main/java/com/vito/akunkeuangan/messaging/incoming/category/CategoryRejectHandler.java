package com.vito.akunkeuangan.messaging.incoming.category;

import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuanganCreate;
import com.vito.akun.xemp.generated.category.CategoryCreate;
import com.vito.akunkeuangan.jpa.fileupload.IRejectedUploadEntryPersister;
import com.vito.akunkeuangan.kernel.resolver.IDNFileUploadDetailHelper;
import com.vito.akunkeuangan.messaging.incoming.akunkeuangan.AkunKeuanganRejectHandler;
import com.vito.akunkeuangan.messaging.incoming.xemp.IMessageRejectHandler;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoryRejectHandler implements IMessageRejectHandler<CategoryCreate> {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AkunKeuanganRejectHandler.class);
    @Autowired
    private IRejectedUploadEntryPersister rejectedUploadEntryPersister;
    @Autowired
    private IDNFileUploadDetailHelper fileUploadDetailHelper;

    public CategoryRejectHandler() {
    }

    public void rejectMessage(CategoryCreate message, Exception e) {
        if (this.hasFileUploadDetails(message)) {
            this.createRejectedUploadEntry(message, e.getMessage());
        }

    }

    private boolean hasFileUploadDetails(CategoryCreate message) {
        return message.hasFileUploadDetails();
    }

    private void createRejectedUploadEntry(CategoryCreate message, String rejectReason) {
        try {
            this.rejectedUploadEntryPersister.createRejectedUploadEntry(this.fileUploadDetailHelper.createRejectedUploadEntry(rejectReason, message, (m) -> {
                return m.getFileUploadDetails();
            }));
        } catch (Exception var4) {
            log.warn("Failed to create a rejected upload entry record", var4);
        }

    }
}
