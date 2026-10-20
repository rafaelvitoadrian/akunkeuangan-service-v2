package com.vito.akunkeuangan.model.resolvers;

import java.util.Collection;
import java.util.List;
import javax.inject.Inject;

import com.vito.akunkeuangan.jpa.JpaEntityResolver;
import com.vito.akunkeuangan.model.util.assembler.*;
import com.vito.akunkeuangan.util.Misc;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BeanAssemblerFactory implements IBeanAssemblerFactory {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(BeanAssemblerFactory.class);
    @Inject
    private IPropertyTypeMapperProvider propertyTypeMapperProvider;
    @Inject
    private JpaEntityResolver jpaEntityResolver;
    private List<IBeanAssemblerModelMapping> modelMappings;
    private IBeanAssemblerModelMapping effectiveModelMapping;

    @Autowired
    void initModelMappings(List<IBeanAssemblerModelMapping> modelMappings) {
        this.modelMappings = modelMappings;
    }

    public BeanAssemblerFactory(IBeanAssemblerModelMapping modelMapping) {
        if (!Misc.isJUnitTest()) {
            throw new IllegalStateException("BeanAssemblerFactory constructors may be used only for testing! Use CDI injection instead.");
        } else {
            this.effectiveModelMapping = modelMapping;
        }
    }

    public BeanAssemblerFactory(List<IBeanAssemblerModelMapping> modelMappings) {
        if (!Misc.isJUnitTest()) {
            throw new IllegalStateException("BeanAssemblerFactory constructors may be used only for testing! Use CDI injection instead.");
        } else {
            this.effectiveModelMapping = new AggregatedModelMapping(modelMappings);
        }
    }

    public IBeanAssembler newInstance(int relationResolveLevel) {
        return new BeanAssembler(relationResolveLevel, this.propertyTypeMapperProvider, this.modelMappings(), this.jpaEntityResolver);
    }

    private IBeanAssemblerModelMapping modelMappings() {
        if (this.effectiveModelMapping == null) {
            if (this.modelMappings == null) {
                throw new IllegalStateException("No bean assembler mappings in system");
            }

            this.effectiveModelMapping = new AggregatedModelMapping(this.modelMappings);
        }

        return this.effectiveModelMapping;
    }

    @Generated
    public BeanAssemblerFactory() {
    }

    public static class AggregatedModelMapping extends BaseModelMapping {
        public AggregatedModelMapping(Collection<IBeanAssemblerModelMapping> modelMappings) {
            if (modelMappings != null) {
                modelMappings.forEach((m) -> {
                    this.getMapper().putAll(m.getAllMappings());
                });
            }

        }
    }
}
