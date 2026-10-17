package com.vito.akunkeuangan.kernel.akunkeuangan.validation;


import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.kernel.validation.ValidationContext;
import lombok.Generated;

public class AkunKeuanganContext implements ValidationContext {
    private AkunKeuanganPO storedAkunKeuangan;
    private AkunKeuanganPO newAkunKeuangan;

    @Generated
    public static AkunKeuanganContextBuilder builder() {
        return new AkunKeuanganContextBuilder();
    }

    @Generated
    public AkunKeuanganPO getStoredAkunKeuangan() {
        return this.storedAkunKeuangan;
    }

    @Generated
    public AkunKeuanganPO getNewAkunKeuangan() {
        return this.newAkunKeuangan;
    }

    @Generated
    public AkunKeuanganContext(AkunKeuanganPO storedAkunKeuangan, AkunKeuanganPO newAkunKeuangan) {
        this.storedAkunKeuangan = storedAkunKeuangan;
        this.newAkunKeuangan = newAkunKeuangan;
    }

    @Generated
    public static class AkunKeuanganContextBuilder {
        @Generated
        private AkunKeuanganPO storedAkunKeuangan;
        @Generated
        private AkunKeuanganPO newAkunKeuangan;

        @Generated
        AkunKeuanganContextBuilder() {
        }

        @Generated
        public AkunKeuanganContextBuilder storedAkunKeuangan(AkunKeuanganPO storedAkunKeuangan) {
            this.storedAkunKeuangan = storedAkunKeuangan;
            return this;
        }

        @Generated
        public AkunKeuanganContextBuilder newAkunKeuangan(AkunKeuanganPO newAkunKeuangan) {
            this.newAkunKeuangan = newAkunKeuangan;
            return this;
        }

        @Generated
        public AkunKeuanganContext build() {
            return new AkunKeuanganContext(this.storedAkunKeuangan, this.newAkunKeuangan);
        }

        @Generated
        public String toString() {
            return "AkunKeuanganContext.AkunKeuanganContextBuilder(storedAkunKeuangan=" + this.storedAkunKeuangan + ", newAkunKeuangan=" + this.newAkunKeuangan + ")";
        }
    }
}
