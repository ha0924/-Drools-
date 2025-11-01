package com.qianye.drools.config.thread;

public class TheadLocalContext {
    private static ThreadLocal<String> tenantIdContext=new ThreadLocal<>();

    public static void setTenant(String tenant){
        tenantIdContext.set(tenant);
    }
    public static String getTenant(){
       return tenantIdContext.get();
    }
    public static void  clearTenant(){
        tenantIdContext.remove();
    }
}
