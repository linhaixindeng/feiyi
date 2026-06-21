package edu.ytu.houduan.interceptor;

import edu.ytu.houduan.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        // 跨域预检请求(OPTIONS)直接放行：它不带 token，交给 Spring 的 CORS 处理
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String token = request.getHeader("token");
//        System.out.println("🔍 拦截器收到的 token = [" + token + "]");

        if (token == null || token.isEmpty()) {
            writeUnauthorized(response);
            return false;
        }

        try {
            io.jsonwebtoken.Claims claims = JwtUtil.parseToken(token);
            Integer userId = claims.get("adminId", Integer.class);
            request.setAttribute("userId", userId);
            return true;
        } catch (Exception e) {
//            System.out.println("❌ token校验失败: " + e.getClass().getSimpleName() + " — " + e.getMessage());
//            System.out.println("❌ 实际收到的token = [" + token + "]");
            writeUnauthorized(response);
            return false;
        }
    }
    private void writeUnauthorized(HttpServletResponse response) throws Exception {
        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401,\"msg\":\"未登录或token已失效\",\"data\":null}");
    }
}