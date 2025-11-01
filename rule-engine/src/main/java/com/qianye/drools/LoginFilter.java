package com.qianye.drools;

import com.qianye.drools.cache.CacheClient;
import com.qianye.drools.entity.DroolsUser;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.*;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

@Service
public class LoginFilter implements Filter {
    private static final String COOKIE_NAME="DROOLS_USER_CODE";
    private static final String LOGIN_PAGE= "/login/login.html";
    @Resource
    private CacheClient cacheClient;
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request= (HttpServletRequest) servletRequest;
        if (isAuthenticated(request)){
            filterChain.doFilter(servletRequest,servletResponse);
        }else {
            HttpServletResponse response= (HttpServletResponse) servletResponse;
            response.sendRedirect(LOGIN_PAGE);
        }
    }
    private boolean isAuthenticated(HttpServletRequest request){
        Cookie[] cookies = request.getCookies();
        if (Objects.isNull(cookies)){
            return false;
        }
        for (Cookie cookie:cookies){
            if (StringUtils.equals(cookie.getName(),COOKIE_NAME)){
                String userCode = cookie.getValue();
                DroolsUser droolsUser = cacheClient.get(userCode, DroolsUser.class);
                return Objects.isNull(droolsUser);
            }
        }
        return false;
    }
    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
