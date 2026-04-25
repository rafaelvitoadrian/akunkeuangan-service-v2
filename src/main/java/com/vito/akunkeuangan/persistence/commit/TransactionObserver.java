package com.vito.akunkeuangan.persistence.commit;

import java.io.Serializable;
import java.util.Iterator;
import javax.inject.Inject;
import javax.transaction.Synchronization;
import javax.transaction.TransactionSynchronizationRegistry;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.persistence.crud.CrudActionFactory;
import com.vito.akunkeuangan.server.context.Preferred;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Component
public class TransactionObserver {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(TransactionObserver.class);
//    @Inject
//    @Preferred
//    private TransactionSynchronizationRegistry txRegistry;
    @Autowired
    private ActionHandlerResolver actionHandlerResolver;
    @Autowired
    private CrudActionFactory crudActionFactory;
    static final String COMMIT_ACTIONS_KEY = TransactionObserver.class.getSimpleName() + "_COMMIT_ACTIONS";

    public TransactionObserver() {
    }

    public <E extends EntityObject> void registerCreate(E entity) {
        this.register(this.crudActionFactory.aCreateActionFor(entity));
    }

    public <E extends EntityObject> void registerUpdate(E entity) {
        this.register(this.crudActionFactory.anUpdateActionFor(entity));
    }

    public <E extends EntityObject> void registerDelete(E entity) {
        this.register(this.crudActionFactory.aDeleteActionFor(entity));
    }

    public void register(CommitAction commitAction) {
        if (this.isNotInTransaction()) {
            this.actionHandlerResolver.actionHandlerFor(commitAction).handle(commitAction);
        } else {
            this.registerForAfterCommit(commitAction);
        }

    }

    private boolean isNotInTransaction() {
        return !TransactionSynchronizationManager.isActualTransactionActive();
    }

    private void registerForAfterCommit(CommitAction commitAction) {
        CommitActions commitActions =
                (CommitActions) TransactionSynchronizationManager.getResource(COMMIT_ACTIONS_KEY);
        if (commitActions == null) {
            commitActions = new CommitActions();
//            Object transactionKey = this.txRegistry.getTransactionKey();
            if (log.isDebugEnabled()) {
                log.debug("adding TX afterCompletion listener for {}", commitAction.getClass().getSimpleName());
            }

            TransactionSynchronizationManager.registerSynchronization(new OnCommitCompletionListener(this.actionHandlerResolver, commitActions));
            TransactionSynchronizationManager.bindResource(COMMIT_ACTIONS_KEY, commitActions);
        }

        commitActions.addAction(commitAction);
    }

    public class OnCommitCompletionListener implements TransactionSynchronization {

        private final ActionHandlerResolver actionHandlerResolver;
        private final CommitActions commitActions;

        OnCommitCompletionListener(ActionHandlerResolver actionHandlerResolver,
                                   CommitActions commitActions) {
            this.actionHandlerResolver = actionHandlerResolver;
            this.commitActions = commitActions;
        }

        @Override
        public void afterCompletion(int status) {
            if (status == STATUS_COMMITTED) {
                if (log.isDebugEnabled()) {
                    log.debug("afterCompletion COMMIT with {} actions",
                            commitActions.getActions().size());
                }

                for (CommitAction action : commitActions.getActions()) {
                    actionHandlerResolver.actionHandlerFor(action).handle(action);
                }
            } else {
                log.warn("Transaction rolled back, actions ignored: {}",
                        commitActions.getActions().size());
            }

            // cleanup biar gak memory leak
            TransactionSynchronizationManager.unbindResourceIfPossible(COMMIT_ACTIONS_KEY);
        }
    }
}

