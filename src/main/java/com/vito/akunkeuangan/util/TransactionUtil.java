package com.vito.akunkeuangan.util;

import java.util.function.Consumer;
import javax.annotation.Resource;
import javax.transaction.NotSupportedException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

@Component
public class TransactionUtil {

    private static final Logger log = LoggerFactory.getLogger(TransactionUtil.class);

    @Autowired
    private PlatformTransactionManager txManager;

    public TransactionStatus startTransaction(int timeout) {
        DefaultTransactionDefinition def = new DefaultTransactionDefinition();
        def.setTimeout(timeout);
        def.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);

        return txManager.getTransaction(def);
    }

    public void commit(TransactionStatus status) {
        if (status != null && !status.isCompleted()) {
            txManager.commit(status);
        }
    }

    public static void rollbackTransaction(PlatformTransactionManager txManager,
                                           TransactionStatus status,
                                           Consumer<Exception> handler) {
        if (status != null && !status.isCompleted()) {
            try {
                txManager.rollback(status);
            } catch (Exception e) {
                handler.accept(e);
            }
        } else {
            log.warn("There is no active transaction to rollback");
        }
    }

    public PlatformTransactionManager getTxManager() {
        return txManager;
    }
}
