package com.qianye.drools.parser.expression;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

public enum IntegerExpressionEnum {
    EQUAL("=="),
    NOT_EQUAL("!="),
    LARGER_THAN(">"),
    LARGER_EQUAL(">="),
    LITTLE_THAN("<"),
    LITTLE_EQUAL("<=");
    @Getter
    private String expression;

    public static IntegerExpressionEnum getExpression(String value){
        for (IntegerExpressionEnum expressionEnum:values()){
            if (StringUtils.equals(value,expressionEnum.getExpression())){
                return  expressionEnum;
            }
        }
        throw new RuntimeException("not support");
    }

    IntegerExpressionEnum(String expression){
        this.expression=expression;
    }
}
