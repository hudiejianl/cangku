package com.shujuku.cangku.interceptor;

import com.shujuku.cangku.context.BaseContext;
import com.shujuku.cangku.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenInterceptor implements HandlerInterceptor {
    private final JwtUtil jwtUtil;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("进行登录验证");
        log.info("ServeletPath = {}", request.getServletPath());
        log.info("RequestURI = {}", request.getRequestURI());
        log.info("RequestURL = {}", request.getRequestURL());
        
        //1. 获取token
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.warn("Authorization header is missing or invalid");
            response.setStatus(401);
            return false;
        }
        
        String token = authHeader.substring(7);
        log.info("token = {}", token);
        
        //2. 校验token
        try {
            log.info("开始校验");
            Long id = jwtUtil.getUserIdFromToken(token);
            log.info("当前用户id:{}", id);

            //3. 设置当前用户id并放行
            BaseContext.setCurrentId(id);
            return true;

        } catch (Exception e) {
            log.error("Token验证失败: {}", e.getMessage());
            //4. 不通过设置401
            response.setStatus(401);
            return false;
        }
    }

}
