package com.vito.akunkeuangan.jpa.fileupload;

import java.time.LocalDateTime;
import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.vito.akunkeuangan.jpa.EditableJpaEntity;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.fileupload.ISuccessfulUploadEntry;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;

@BusinessEntity("SuccessfulUploadEntry")
@Entity(
        name = "SuccessfulUploadEntry"
)
@Table(
        name = "SuccessfulUploadEntry"
)
@Access(AccessType.FIELD)
public class SuccessfulUploadEntryPO extends EditableJpaEntity implements ISuccessfulUploadEntry {
    @BusinessProperty("Sender")
    @Column(
            name = "SENDER"
    )
    private String sender;
    @BusinessProperty("ExtendedFileName")
    @Column(
            name = "EXTENDEDFILENAME"
    )
    private String extendedFileName;
    @BusinessProperty("FileName")
    @Column(
            name = "FILENAME"
    )
    private String fileName;
    @BusinessProperty("Timestamp")
    @Column(
            name = "TIMESTAMP"
    )
    private LocalDateTime timestamp;

    @Id
    @GeneratedValue(
            generator = "seq_successfuluploadentry",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "seq_successfuluploadentry",
            sequenceName = "SEQ_SUCCESSFULUPLOADENTRY",
            allocationSize = 50
    )
    @Column(
            name = "IDENT_SUCCESSFULUPLOADENTRY",
            nullable = false
    )
    @Access(AccessType.PROPERTY)
    public long getIdentSuccessfulUploadEntry() {
        return this.getEntityIdent();
    }

    public void setIdentSuccessfulUploadEntry(long id) {
        this.setEntityIdent(id);
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.getIdentSuccessfulUploadEntry()).build();
    }

    @Generated
    public SuccessfulUploadEntryPO() {
    }

    @Generated
    public String getSender() {
        return this.sender;
    }

    @Generated
    public String getExtendedFileName() {
        return this.extendedFileName;
    }

    @Generated
    public String getFileName() {
        return this.fileName;
    }

    @Generated
    public LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    @Generated
    public void setSender(String sender) {
        this.sender = sender;
    }

    @Generated
    public void setExtendedFileName(String extendedFileName) {
        this.extendedFileName = extendedFileName;
    }

    @Generated
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    @Generated
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}

