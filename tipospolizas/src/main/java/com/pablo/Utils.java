package com.pablo;

import io.micronaut.core.beans.BeanWrapper;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Utils {

    public static <T,R>void copy(T src, R dest, Boolean ignoreNulls, String... ignoreProperties){
        Set<String> ignoredProperties = new HashSet<>();
        Collections.addAll(ignoredProperties, ignoreProperties);
        BeanWrapper<T> srcWrapper = BeanWrapper.getWrapper(src);
        BeanWrapper<R> destWrapper = BeanWrapper.getWrapper(dest);
        srcWrapper.getBeanProperties().forEach(b -> {
            if(!ignoredProperties.contains(b.getName())) {
                Object value = srcWrapper.getProperty(b.getName(), b.getType()).orElse(null);
                if (!(value == null && ignoreNulls))
                    destWrapper.setProperty(b.getName(), value);
            }
        });
    }
}
