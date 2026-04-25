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
import com.vito.akunkeuangan.model.fileupload.IRejectedUploadEntry;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;

@BusinessEntity("RejectedUploadEntry")
@Entity(
        name = "RejectedUploadEntry"
)
@Table(
        name = "RejectedUploadEntry"
)
@Access(AccessType.FIELD)
public class RejectedUploadEntryPO extends EditableJpaEntity implements IRejectedUploadEntry {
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
    @BusinessProperty("RejectReason")
    @Column(
            name = "REJECTREASON"
    )
    private String rejectReason;
    @BusinessProperty("Timestamp")
    @Column(
            name = "TIMESTAMP"
    )
    private LocalDateTime timestamp;
    @BusinessProperty("InternalReference")
    @Column(
            name = "INTERNALREFERENCE"
    )
    private String internalReference;

    @Id
    @GeneratedValue(
            generator = "seq",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "seq",
            sequenceName = "seq_rejecteduploadentry",
            allocationSize = 50
    )
    @Column(
            name = "IDENT_REJECTEDUPLOADENTRY",
            nullable = false,
            precision = 13
    )
    @Access(AccessType.PROPERTY)
    public long getIdentRejectedUploadEntry() {
        return this.getEntityIdent();
    }

    public void setIdentRejectedUploadEntry(long id) {
        this.setEntityIdent(id);
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.getIdentRejectedUploadEntry()).build();
    }

    @Generated
    public static RejectedUploadEntryPOBuilder builder() {
        return new RejectedUploadEntryPOBuilder();
    }

    @Generated
    public RejectedUploadEntryPO() {
    }

    @Generated
    public RejectedUploadEntryPO(String sender, String extendedFileName, String fileName, String rejectReason, LocalDateTime timestamp, String internalReference) {
        this.sender = sender;
        this.extendedFileName = extendedFileName;
        this.fileName = fileName;
        this.rejectReason = rejectReason;
        this.timestamp = timestamp;
        this.internalReference = internalReference;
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
    public String getRejectReason() {
        return this.rejectReason;
    }

    @Generated
    public LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    @Generated
    public String getInternalReference() {
        return this.internalReference;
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
    public void setRejectReason(String rejectReason) {
        this.rejectReason = rejectReason;
    }

    @Generated
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Generated
    public void setInternalReference(String internalReference) {
        this.internalReference = internalReference;
    }

    @Generated
    public static class RejectedUploadEntryPOBuilder {
        @Generated
        private String sender;
        @Generated
        private String extendedFileName;
        @Generated
        private String fileName;
        @Generated
        private String rejectReason;
        @Generated
        private LocalDateTime timestamp;
        @Generated
        private String internalReference;

        @Generated
        RejectedUploadEntryPOBuilder() {
        }

        @Generated
        public RejectedUploadEntryPOBuilder sender(String sender) {
            this.sender = sender;
            return this;
        }

        @Generated
        public RejectedUploadEntryPOBuilder extendedFileName(String extendedFileName) {
            this.extendedFileName = extendedFileName;
            return this;
        }

        @Generated
        public RejectedUploadEntryPOBuilder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        @Generated
        public RejectedUploadEntryPOBuilder rejectReason(String rejectReason) {
            this.rejectReason = rejectReason;
            return this;
        }

        @Generated
        public RejectedUploadEntryPOBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        @Generated
        public RejectedUploadEntryPOBuilder internalReference(String internalReference) {
            this.internalReference = internalReference;
            return this;
        }

        @Generated
        public RejectedUploadEntryPO build() {
            return new RejectedUploadEntryPO(this.sender, this.extendedFileName, this.fileName, this.rejectReason, this.timestamp, this.internalReference);
        }

        @Generated
        public String toString() {
            return "RejectedUploadEntryPO.RejectedUploadEntryPOBuilder(sender=" + this.sender + ", extendedFileName=" + this.extendedFileName + ", fileName=" + this.fileName + ", rejectReason=" + this.rejectReason + ", timestamp=" + this.timestamp + ", internalReference=" + this.internalReference + ")";
        }
    }
}

