package com.vito.akunkeuangan.jpa.fileupload;

import com.vito.akunkeuangan.model.fileupload.IRejectedUploadEntry;

public interface IRejectedUploadEntryPersister {
    IRejectedUploadEntry createRejectedUploadEntry(RejectedUploadEntryPO var1);
}
