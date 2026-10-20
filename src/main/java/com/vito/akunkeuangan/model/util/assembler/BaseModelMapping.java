package com.vito.akunkeuangan.model.util.assembler;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BaseModelMapping implements IBeanAssemblerModelMapping {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(BaseModelMapping.class);
    private Map<String, Mapping> mapper = new HashMap();

    protected BaseModelMapping(Map<String, Class> objectMap) {
        objectMap.keySet().stream().map(this::loadClass).filter(Optional::isPresent).map(Optional::get).forEach((src) -> {
            ArrayList<Method> getters = new ArrayList();
            ArrayList<Method> setters = new ArrayList();
            Class dest = (Class)objectMap.get(src.getName());
            Method[] var6 = src.getMethods();
            int var7 = var6.length;

            for(int var8 = 0; var8 < var7; ++var8) {
                Method srcMethod = var6[var8];
                String srcMethodName = srcMethod.getName();
                Arrays.stream(dest.getMethods()).filter(hasMatchingSetter(srcMethodName, this.readMethodPrefix(srcMethodName))).findFirst().ifPresent((destMethod) -> {
                    getters.add(srcMethod);
                    setters.add(destMethod);
                });
            }

            this.mapper.put(src.getName(), new Mapping(src, dest, (Method[])getters.toArray(new Method[0]), (Method[])setters.toArray(new Method[0])));
        });
    }

    private Optional<Class> loadClass(String className) {
        try {
            return Optional.of(Class.forName(className));
        } catch (ClassNotFoundException var3) {
            log.debug(var3.getMessage(), var3);
            return Optional.empty();
        }
    }

    private BeanMethodPrefix readMethodPrefix(String srcMethodName) {
        if (!StringUtils.isEmpty(srcMethodName)) {
            if (srcMethodName.startsWith(BaseModelMapping.BeanMethodPrefix.GET.prefix())) {
                return BaseModelMapping.BeanMethodPrefix.GET;
            }

            if (srcMethodName.startsWith(BaseModelMapping.BeanMethodPrefix.IS.prefix())) {
                return BaseModelMapping.BeanMethodPrefix.IS;
            }
        }

        return BaseModelMapping.BeanMethodPrefix.OTHER;
    }

    private static Predicate<Method> hasMatchingSetter(String srcMethodName, BeanMethodPrefix matchedPrefix) {
        return (destMethod) -> {
            return !StringUtils.isEmpty(srcMethodName) && !BaseModelMapping.BeanMethodPrefix.OTHER.equals(matchedPrefix) && destMethod.getName().startsWith(BaseModelMapping.BeanMethodPrefix.SET.prefix()) && srcMethodName.substring(matchedPrefix.prefix().length()).equals(destMethod.getName().substring(BaseModelMapping.BeanMethodPrefix.SET.prefix().length()));
        };
    }

    public Mapping getMapping(String name) {
        return (Mapping)this.mapper.get(name);
    }

    public Map<String, Mapping> getAllMappings() {
        return this.mapper;
    }

    @Generated
    protected BaseModelMapping() {
    }

    @Generated
    protected Map<String, Mapping> getMapper() {
        return this.mapper;
    }

    private static enum BeanMethodPrefix {
        GET,
        IS,
        SET,
        OTHER;

        public String prefix() {
            return this.name().toLowerCase();
        }

        @Generated
        private BeanMethodPrefix() {
        }
    }
}

