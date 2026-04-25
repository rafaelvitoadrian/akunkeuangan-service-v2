package com.vito.akunkeuangan.config;

import com.google.common.collect.Maps;
import com.vito.akunkeuangan.jpa.system.SystemPropPO;
import com.vito.akunkeuangan.jpa.system.SystemPropertyPersister;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Map;

@Component
public class AkunConfigurationCache {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AkunConfigurationCache.class);
    @Autowired
    private SystemPropertyPersister systemPropertyPersister;
    private final Map<String, String> propertiesByName = Maps.newHashMap();
    private int maximumOptimizationTimeInSeconds;
    private int maxPartialOptimizationRounds;

    public AkunConfigurationCache() {
    }

    @PostConstruct
    public void init() {
        systemPropertyPersister.fetchAllDBSystemProp().forEach(this::put);
    }

    public boolean put(SystemPropPO systemPropPO) {
        this.log.info("System property {} loaded with value [{}]", systemPropPO.getPropName(), systemPropPO.getPropValue());
        this.propertiesByName.put(systemPropPO.getPropName(), systemPropPO.getPropValue());
        return true;
    }

    public void clear() {
        this.log.info("clearing cache (current size: {})", this.getCacheSize());
        this.propertiesByName.clear();
    }

    public int getCacheSize() {
        return this.propertiesByName.size();
    }

    public void resync(){
        clear();
        systemPropertyPersister.fetchAllDBSystemProp().forEach(this::put);
    }

    private String getPropertyByName(String name) {
        return (String)this.propertiesByName.get(name);
    }

    private boolean getBooleanPropertyByName(String name) {
        String propertyValue = this.getPropertyByName(name);
        return Boolean.parseBoolean(propertyValue);
    }

    public String getSiServerUrl() {
        return this.getPropertyByName("si.server.url");
    }

    public Boolean getIsTest() {
        return this.getBooleanPropertyByName("is.test");
    }

    private Integer getIntegerPropertyByName(String name) {
        String propertyValue = this.getPropertyByName(name);
        return propertyValue != null ? Integer.valueOf(this.getPropertyByName(name)) : null;
    }


}
