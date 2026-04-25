package com.vito.akunkeuangan.operation.domain.dailyschedule.eventdefinition;

import com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution.EventExecution;
import com.vito.akunkeuangan.util.BeanResolver;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EventExecutionResolver {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(EventExecutionResolver.class);
    @Autowired
    private BeanResolver beanResolver;

    public EventExecutionResolver() {
    }

    public EventExecution resolve(String beanName) {
        Object obj = this.beanResolver.beanInCurrentContextByName(beanName);
        if (obj instanceof EventExecution) {
            return (EventExecution)obj;
        } else {
            throw new IllegalStateException("Bean[" + beanName + "] is not a correct EventActionExecution implementation: " + (obj == null ? null : obj.getClass().getName()));
        }
    }
}