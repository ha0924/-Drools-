package com.qianye.drools.request;

import lombok.Data;

import java.util.List;
@Data
public class ExecuteRuleRequest {
    private String tenantId;
    private List<FactorRequest> factorRequests;

}
