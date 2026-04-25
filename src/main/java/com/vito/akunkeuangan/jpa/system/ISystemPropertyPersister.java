package com.vito.akunkeuangan.jpa.system;

import com.vito.akunkeuangan.jpa.IEntityPersisterActions;

public interface ISystemPropertyPersister extends IEntityPersisterActions<SystemPropPO> {
    SystemPropPO updateDBSystemProp(String var1, String var2);

    SystemPropPO fetchDBSystemProp(String var1);

    Integer fetchDBSystemPropValueAsInt(String var1);

    Boolean fetchDBSystemPropValueAsBoolean(String var1);
}

