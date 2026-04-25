package com.vito.akunkeuangan.persistence.commit;

import java.io.Serializable;

public interface CommitAction extends Serializable {
    default void mergeWith(CommitAction other) {
    }

    default Object getHashKey() {
        return this;
    }
}
