package servlet;

import dao.UserDAO;
import entity.User;
import utils.EmailUtils;
import utils.XRequest;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/user/register.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        
        XRequest xReq = new XRequest(req);
        String username = xReq.getParameter("username");
        String password = xReq.getParameter("password");
        String confirmPassword = xReq.getParameter("confirmPassword");
        String email = xReq.getParameter("email");
        String fullname = xReq.getParameter("fullname");
        
        // Validate
        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || fullname.isEmpty()) {
            req.setAttribute("message", "Vui lòng nhập đầy đủ thông tin!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            req.setAttribute("message", "Mật khẩu xác nhận không khớp!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        if (userDAO.existsUsername(username)) {
            req.setAttribute("message", "Tên đăng nhập đã tồn tại!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        if (userDAO.existsEmail(email)) {
            req.setAttribute("message", "Email đã được sử dụng!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        // Create user
        User user = new User();
        user.setId(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setFullname(fullname);
        user.setAdmin(false);
        
        try {
            userDAO.create(user);
            EmailUtils.sendWelcomeEmail(email, fullname);
            req.setAttribute("message", "Đăng ký thành công! Vui lòng đăng nhập.");
            req.setAttribute("messageType", "success");
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (Exception e) {
            req.setAttribute("message", "Đăng ký thất bại: " + e.getMessage());
            req.setAttribute("messageType", "error");
            doGet(req, resp);
        }
    }
}