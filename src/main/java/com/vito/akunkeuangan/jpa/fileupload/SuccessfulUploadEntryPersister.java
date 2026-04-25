package com.vito.akunkeuangan.jpa.fileupload;

import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import com.vito.akunkeuangan.model.fileupload.ISuccessfulUploadEntry;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;

@Component
public class SuccessfulUploadEntryPersister extends AbstractEntityJPAPersister<SuccessfulUploadEntryPO> implements ISuccessfulUploadEntryPersister {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(SuccessfulUploadEntryPersister.class);

    public SuccessfulUploadEntryPersister(EntityManager em) {
        super(em);
    }

    public ISuccessfulUploadEntry createSuccessfulUploadEntry(SuccessfulUploadEntryPO successfulUploadEntry) {
        try {
            return (ISuccessfulUploadEntry) this.createAndFlush(successfulUploadEntry);
        } catch (Exception var3) {
//            throw ExceptionUtil.sanitizeSQLException(var3);
            return null;
        }
    }

    protected Class<SuccessfulUploadEntryPO> getEntityClass() {
        return SuccessfulUploadEntryPO.class;
    }
}
