package com.vito.akunkeuangan.convert.users;

import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.security.Function;
import com.vito.akunkeuangan.model.security.IFunction;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FunctionConverter {
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;

    public FunctionConverter() {
    }

    public Function[] mapFunctionToModel(IFunction[] from) {
        Function[] res = new Function[from.length];
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(2);

        for(int i = 0; i < from.length; ++i) {
            res[i] = (Function)assembler.assemble(from[i], 0);
        }

        return res;
    }
}
