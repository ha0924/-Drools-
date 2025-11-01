package com.qianye.drools.parser;

public class FactorParserFactory {
    public static <T extends BaseParser> T findParserByFactoryType(ParseTypeEnum typeEnum) {
        if (typeEnum == ParseTypeEnum.INTEGER) {
            return (T) new IntegerParser();
        }
        if (typeEnum == ParseTypeEnum.STRING) {
            return (T) new StringParser();
        }
        if (typeEnum == ParseTypeEnum.COLLECTION) {
            return (T) new CollectionParser();
        }
        throw new RuntimeException("not support");
    }
}
