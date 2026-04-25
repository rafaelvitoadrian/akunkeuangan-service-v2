package com.vito.akunkeuangan.jpa.query;

import java.util.Iterator;
import java.util.List;
import javax.persistence.Query;

public class Parameter<T> {
    private T value;
    private String name;

    public Parameter(String name, T value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return this.name;
    }

    public T getValue() {
        return this.value;
    }

    public static <T> void setAll(Query q, List<Parameter<T>> params) {
        Iterator var2 = params.iterator();

        while(var2.hasNext()) {
            Parameter<T> p = (Parameter)var2.next();
            q.setParameter(p.name, p.value);
        }

    }
}
