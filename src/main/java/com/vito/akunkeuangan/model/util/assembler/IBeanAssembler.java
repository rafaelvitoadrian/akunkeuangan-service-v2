package com.vito.akunkeuangan.model.util.assembler;

public interface IBeanAssembler {
    Object assemble(Object var1);

    Object assemble(Object var1, int var2);

    Object[] assemble(Object[] var1);

    Object[] assemble(Object[] var1, int var2);

    Object assembleAttachingDetachedEntities(Object var1, int var2);
}
