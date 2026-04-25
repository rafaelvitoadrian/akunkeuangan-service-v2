package com.vito.akunkeuangan.persistence.commit;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommitActions {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(CommitActions.class);
    private final Map<Object, CommitAction> actionsMap = new LinkedHashMap();

    public void addAction(CommitAction action) {
        Object hashKey = action.getHashKey();
        CommitAction existingAction = (CommitAction)this.actionsMap.putIfAbsent(hashKey, action);
        if (existingAction != null) {
            log.debug("Action with the hash-key {} already exists and will be merged", hashKey);
            existingAction.mergeWith(action);
        }

    }

    public Collection<CommitAction> getActions() {
        return this.actionsMap.values();
    }

    @Generated
    public CommitActions() {
    }
}
