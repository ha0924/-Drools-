package com.qianye.drools.parser;

import com.qianye.drools.constant.DrlConstant;
import com.qianye.drools.parser.expression.StringExpressionEnum;
import lombok.Data;

/**
 * 字符型解析
 */
@Data
public class StringParser extends BaseParser{
    private String attributeValue;
    private StringExpressionEnum expression;

    @Override
    public ParseTypeEnum support() {
        return ParseTypeEnum.STRING;
    }

    /**
     * StringParser(attributeName=="年龄" && attributeValue=="30")
     * @return
     */
    @Override
    public String buildAttributeCondition() {
        StringBuilder builder = CommonUtil.appendClassName(this.getClass());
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
                .append(DrlConstant.QUOTATION)
                .append(this.getAttributeValue())
                .append(DrlConstant.QUOTATION)

                .append(DrlConstant.RIGHT_BRACKET);

        return attributeCondition.toString();
    }
}
