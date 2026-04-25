package com.vito.akunkeuangan.jpa.fileupload;

import com.vito.akunkeuangan.model.fileupload.ISuccessfulUploadEntry;

public interface ISuccessfulUploadEntryPersister {
    ISuccessfulUploadEntry createSuccessfulUploadEntry(SuccessfulUploadEntryPO var1);
}
