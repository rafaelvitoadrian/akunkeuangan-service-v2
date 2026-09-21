package com.vito.akunkeuangan;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class BeanInitializationLogger implements BeanPostProcessor {

    private Map<String, Long> startTime = new HashMap<>();

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        startTime.put(beanName, System.currentTimeMillis());
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        long time = System.currentTimeMillis() - startTime.get(beanName);
        if (time > 100) { // threshold
//            System.out.println("Bean " + beanName + " init time: " + time + " ms");
        }
        return bean;
    }
}
