package com.vito.akunkeuangan.persistence.commit;

import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akunkeuangan.messaging.incoming.XempMessageObserver;
import com.vito.akunkeuangan.util.StreamUtils;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;
@Component
public class ActionHandlerResolver {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ActionHandlerResolver.class);
    private List<CommitActionHandler> commitActionHandlers;
    @Autowired
    private List<CommitActionHandler> observerBeans;
    public ActionHandlerResolver() {
    }

    @PostConstruct
    void initCommitActionHandlers() {
        this.commitActionHandlers = (List) StreamUtils.streamOf(observerBeans).collect(Collectors.toList());
    }

    public CommitActionHandler actionHandlerFor(CommitAction action) {
        return (CommitActionHandler)this.commitActionHandlers.stream().filter((c) -> {
            return c.validFor(action);
        }).findFirst().orElseThrow(() -> {
            return new IllegalStateException("No action handler for " + action);
        });
    }
}
