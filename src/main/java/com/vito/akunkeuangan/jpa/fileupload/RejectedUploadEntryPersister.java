package com.vito.akunkeuangan.jpa.fileupload;

import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import com.vito.akunkeuangan.model.fileupload.IRejectedUploadEntry;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
@Component
public class RejectedUploadEntryPersister extends AbstractEntityJPAPersister<RejectedUploadEntryPO> implements IRejectedUploadEntryPersister {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(RejectedUploadEntryPersister.class);

    public RejectedUploadEntryPersister(EntityManager entityManager) {
        super(entityManager);
    }

    public IRejectedUploadEntry createRejectedUploadEntry(RejectedUploadEntryPO rejectedUploadEntry) {
        return (IRejectedUploadEntry) this.createAndFlush(rejectedUploadEntry);
    }

    protected Class<RejectedUploadEntryPO> getEntityClass() {
        return RejectedUploadEntryPO.class;
    }
}
