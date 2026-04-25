package com.vito.akunkeuangan.model.business.format;

import com.vito.akunkeuangan.jpa.system.EntityExtension;
import com.vito.akunkeuangan.model.business.BusinessProperties;
import org.springframework.stereotype.Component;

@Component
public class EntityExtensionFormatter implements BusinessProperties.ValueFormatter {
    public EntityExtensionFormatter() {
    }

    public String asString(Object businessProperty) {
        return "";
    }

    public boolean canFormat(Object businessProperty) {
        return businessProperty instanceof EntityExtension;
    }
}
