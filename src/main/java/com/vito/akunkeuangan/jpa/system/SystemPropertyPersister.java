package com.vito.akunkeuangan.jpa.system;

import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.List;
@Component
public class SystemPropertyPersister extends AbstractEntityJPAPersister<SystemPropPO> implements ISystemPropertyPersister {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(SystemPropertyPersister.class);

    public SystemPropertyPersister(EntityManager em) {
        super(em);
    }

    protected Class<SystemPropPO> getEntityClass() {
        return SystemPropPO.class;
    }

    public SystemPropPO fetchDBSystemProp(String propName) {
        Query q = this.createNamedQuery("SystemProp.findByPropName").setParameter("propName", propName);
        List<SystemPropPO> props = this.findListByNamedQuery(q);
        if (props.size() == 1) {
            return (SystemPropPO)props.get(0);
        } else if (props.size() > 1) {
            throw new IllegalStateException("More than one system properties found for " + propName);
        } else {
            return null;
        }
    }

    public List<SystemPropPO> fetchAllDBSystemProp() {
        TypedQuery<SystemPropPO> query = this.createNamedQuery("SystemProp.findAll");
        return query.getResultList();
    }

    public Integer fetchDBSystemPropValueAsInt(String propName) {
        SystemPropPO systemPropPO = this.fetchDBSystemProp(propName);
        Integer result = null;
        if (systemPropPO != null && StringUtils.isNotEmpty(systemPropPO.getPropValue())) {
            try {
                result = Integer.parseInt(systemPropPO.getPropValue());
            } catch (Exception var5) {
                log.error("Failed to parse system property {}", propName, var5);
            }
        }

        return result;
    }

    public Boolean fetchDBSystemPropValueAsBoolean(String propName) {
        SystemPropPO systemPropPO = this.fetchDBSystemProp(propName);
        Boolean result = null;
        if (systemPropPO != null && StringUtils.isNotEmpty(systemPropPO.getPropValue())) {
            try {
                result = Boolean.valueOf(systemPropPO.getPropValue());
            } catch (Exception var5) {
                log.error("Failed to parse system property {}", propName, var5);
            }
        }

        return result;
    }

    public SystemPropPO updateDBSystemProp(String propName, String propValue) {
        SystemPropPO systemProp = this.fetchDBSystemProp(propName);
        systemProp.setPropValue(propValue);
        this.update(systemProp);
        return systemProp;
    }
}

