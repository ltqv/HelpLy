package filter;

import entity.User;
import utils.SessionUtils;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebFilter(urlPatterns = {"/favorite", "/share", "/change-password", "/edit-profile", "/admin/*", "/user/videos"})  // ✅ Thêm /user/videos
public class AuthFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        
        User user = SessionUtils.get(req, "user", User.class);
        String uri = req.getRequestURI();
        
        // Kiểm tra đăng nhập
        if (user == null) {
            SessionUtils.set(req, "securityUri", uri);
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        
        // Kiểm tra quyền admin cho /admin/*
        if (uri.contains("/admin/") && !user.getAdmin()) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        
        chain.doFilter(request, response);
    }
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void destroy() {}
}