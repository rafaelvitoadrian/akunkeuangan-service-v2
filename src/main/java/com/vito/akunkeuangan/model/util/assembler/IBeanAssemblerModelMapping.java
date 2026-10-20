package com.vito.akunkeuangan.model.util.assembler;

import java.util.Map;

public interface IBeanAssemblerModelMapping {
    Mapping getMapping(String var1);

    Map<String, Mapping> getAllMappings();
}
