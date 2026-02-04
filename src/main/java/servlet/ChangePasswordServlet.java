package servlet;

import dao.UserDAO;
import entity.User;
import utils.SessionUtils;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/change-password")
public class ChangePasswordServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/user/change-password.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = SessionUtils.get(req, "user", User.class);
        String currentPassword = req.getParameter("currentPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");
        
        // Validate
        if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            req.setAttribute("message", "Vui lòng nhập đầy đủ thông tin!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        if (!user.getPassword().equals(currentPassword)) {
            req.setAttribute("message", "Mật khẩu hiện tại không đúng!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            req.setAttribute("message", "Mật khẩu xác nhận không khớp!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        // Update password
        user.setPassword(newPassword);
        userDAO.update(user);
        SessionUtils.set(req, "user", user);
        
        req.setAttribute("message", "Đổi mật khẩu thành công!");
        req.setAttribute("messageType", "success");
        doGet(req, resp);
    }
}