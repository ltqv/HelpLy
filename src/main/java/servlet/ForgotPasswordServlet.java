package servlet;

import dao.UserDAO;
import entity.User;
import utils.EmailUtils;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
   
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/user/forgot-password.jsp").forward(req, resp);
    }
   
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
       
        if (email.isEmpty()) {
            req.setAttribute("message", "Vui lòng nhập email!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
       
        User user = userDAO.findByEmail(email);
        if (user == null) {
            req.setAttribute("message", "Email không tồn tại trong hệ thống!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
       
        // Gửi email với username, fullname và password
        EmailUtils.sendForgotPasswordEmail(email, user.getFullname(), user.getId(), user.getPassword());
        req.setAttribute("message", "Tên đăng nhập và mật khẩu đã được gửi đến email của bạn!");
        req.setAttribute("messageType", "success");
        doGet(req, resp);
    }
}