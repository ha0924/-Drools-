package com.qianye.drools.parser;

import com.qianye.drools.constant.DrlConstant;
import com.qianye.drools.parser.expression.CollectionExpressionEnum;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 集合解析器
 */
@Data
public class CollectionParser extends BaseParser {
    private Set<String> attributeValue;
    private CollectionExpressionEnum expression;

    @Override
    public ParseTypeEnum support() {
        return ParseTypeEnum.COLLECTION;
    }

    /**
     *  CollectionParser(attributeName=="国家" && ((attributeValue contains "中国")||(attributeValue contains "印度")))
     *
     * @return
     */
    @Override
    public String buildAttributeCondition() {

        return new StringBuilder(CommonUtil.appendClassName(this.getClass()))
                .append(DrlConstant.LEFT_BRACKET)
                .append(CommonUtil.appendAttributeName(this.getAttributeName()))
                .append(DrlConstant.BLANK)
                .append(DrlConstant.AND)
                .append(DrlConstant.BLANK)
                .append(DrlConstant.LEFT_BRACKET)
                .append(appendMultiValue())
                .append(DrlConstant.RIGHT_BRACKET)
                .append(DrlConstant.RIGHT_BRACKET)
                .toString();

    }

    private String appendMultiValue() {
        Set<String> values = this.getAttributeValue();
        List<StringBuilder> valueCondition = new ArrayList<>();
        for (String value : values) {
            valueCondition.add(new StringBuilder()
                    .append(DrlConstant.ATTRIBUTE_VALUE)
                    .append(DrlConstant.BLANK)
                    .append(this.getExpression().getExpression())
                    .append(DrlConstant.BLANK)
                    .append(DrlConstant.QUOTATION)
                    .append(value)
                    .append(DrlConstant.QUOTATION));
        }
        return valueCondition.stream().map(data ->
                        new StringBuilder(DrlConstant.LEFT_BRACKET)
                                .append(data)
                                .append(DrlConstant.RIGHT_BRACKET))
                .collect(Collectors.joining(DrlConstant.OR));

    }
}
