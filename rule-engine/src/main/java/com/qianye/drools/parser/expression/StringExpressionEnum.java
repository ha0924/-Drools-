package com.qianye.drools.parser.expression;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

public enum StringExpressionEnum {
    EQUAL("=="),
    NOT_EQUAL("!="),
    LARGER_THAN(">"),
    LARGER_EQUAL(">="),
    LITTLE_THAN("<"),
    LITTLE_EQUAL("<="),
    START_WITH(".startWith"),
    END_WITH(".endWith");
    @Getter
    private String expression;


    public static StringExpressionEnum getExpression(String value){
        for (StringExpressionEnum expressionEnum:values()){
            if (StringUtils.equals(value,expressionEnum.getExpression())){
                return  expressionEnum;
            }
        }
        throw new RuntimeException("not support");
    }

    StringExpressionEnum(String expression){
        this.expression=expression;
    }
}
