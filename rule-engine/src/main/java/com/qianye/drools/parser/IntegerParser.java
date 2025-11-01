package com.qianye.drools.parser;

import com.qianye.drools.constant.DrlConstant;
import com.qianye.drools.parser.expression.IntegerExpressionEnum;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 整形，长整形解析
 */
@Data
public class IntegerParser extends BaseParser{
    private BigDecimal attributeValue;
    private IntegerExpressionEnum expression;

    @Override
    public ParseTypeEnum support() {
        return ParseTypeEnum.INTEGER;
    }

    @Override
    public String buildAttributeCondition() {
        String className = this.getClass().getSimpleName();
        StringBuilder builder = new StringBuilder(Character.toUpperCase(className.charAt(0))
                + className.substring(1));
        StringBuilder attributeCondition = builder.append(DrlConstant.LEFT_BRACKET)
                .append(DrlConstant.ATTRIBUTE_NAME)
                .append(DrlConstant.EQUAL)
                .append(DrlConstant.QUOTATION)
                .append(this.getAttributeName())
                .append(DrlConstant.QUOTATION)
                .append(DrlConstant.BLANK)

                .append(DrlConstant.AND)
                .append(DrlConstant.BLANK)

                .append(DrlConstant.ATTRIBUTE_VALUE)
                .append(this.getExpression().getExpression())
                .append(this.getAttributeValue())

                .append(DrlConstant.RIGHT_BRACKET);

        return attributeCondition.toString();
    }
}
