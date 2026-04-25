package com.vito.akunkeuangan.util;

import java.lang.annotation.Annotation;
import org.apache.deltaspike.core.api.provider.BeanProvider;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class CdiBeanResolver implements BeanResolver {

    @Autowired
    private ApplicationContext applicationContext;

    @Override
    public <T> T beanInCurrentContext(Class<T> clazz) {
        return applicationContext.getBean(clazz);
    }

    @Override
    public Object beanInCurrentContextByName(String name) {
        return applicationContext.getBean(name);
    }
}
