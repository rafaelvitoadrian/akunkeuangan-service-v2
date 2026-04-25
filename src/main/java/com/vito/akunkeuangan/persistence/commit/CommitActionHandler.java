package com.vito.akunkeuangan.persistence.commit;

public interface CommitActionHandler {
    boolean validFor(CommitAction var1);

    void handle(CommitAction var1);
}
