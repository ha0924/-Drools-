package com.qianye.drools.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 描述：封装规则执行传参对象
 */
@Data
public class RuleFactObject {
    //fact集合
    private List<Object> factObjectList = new ArrayList<>();
    //是否全部执行（默认全部）
    private boolean executeAll = true;
    //根据名称过滤要执行的规则
    private String ruleName;
}
