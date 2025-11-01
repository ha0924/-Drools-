package com.qianye.drools.parser.expression;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * 集合表达式
 */
public enum CollectionExpressionEnum {
    CONTAINS("contains"),

    NOT_CONTAINS("not contains");
    @Getter
    private String expression;

    public static CollectionExpressionEnum getExpression(String value){
        for (CollectionExpressionEnum expressionEnum:values()){
            if (StringUtils.equals(value,expressionEnum.getExpression())){
                return  expressionEnum;
            }
        }
        throw new RuntimeException("not support");
    }

    CollectionExpressionEnum(String expression){
        this.expression=expression;
    }
}
