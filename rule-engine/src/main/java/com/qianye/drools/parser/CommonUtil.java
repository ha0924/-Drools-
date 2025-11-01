package com.qianye.drools.parser;

import com.qianye.drools.constant.DrlConstant;

public class CommonUtil {
    public static StringBuilder appendClassName(Class clazz) {
        String className = clazz.getSimpleName();
        return new StringBuilder(Character.toUpperCase(className.charAt(0))
                + className.substring(1));
    }

    public static StringBuilder appendAttributeName(String value) {
        return new StringBuilder()
                .append(DrlConstant.ATTRIBUTE_NAME)
                .append(DrlConstant.EQUAL)
                .append(DrlConstant.QUOTATION)
                .append(value)
                .append(DrlConstant.QUOTATION);
    }
}
