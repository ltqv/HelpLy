package filter;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entity.User;

@WebFilter("/admin/*")
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");

        if (user == null) { 
            // Chưa đăng nhập → bắt login
            session.setAttribute("redirect", req.getRequestURI());
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Không phải admin → không cho vào
        if (!user.getAdmin()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, 
                           "Bạn không có quyền truy cập trang Admin!");
            return;
        }

        chain.doFilter(request, response);
    }
}
