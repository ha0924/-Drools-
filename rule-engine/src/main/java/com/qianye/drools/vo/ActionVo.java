package com.qianye.drools.vo;

import lombok.Data;

import java.util.Map;
@Data
public class ActionVo {
    private ResultEnum result;
    private Map<String,String> extInfo;
}
