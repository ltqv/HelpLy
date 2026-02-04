package servlet;

import dao.UserDAO;
import entity.User;
import utils.SessionUtils;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/edit-profile")
public class EditProfileServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/user/edit-profile.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        User user = SessionUtils.get(req, "user", User.class);
        String email = req.getParameter("email");
        String fullname = req.getParameter("fullname");
        
        // Validate
        if (email.isEmpty() || fullname.isEmpty()) {
            req.setAttribute("message", "Vui lòng nhập đầy đủ thông tin!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        // Check email exists for other user
        User existingUser = userDAO.findByEmail(email);
        if (existingUser != null && !existingUser.getId().equals(user.getId())) {
            req.setAttribute("message", "Email đã được sử dụng bởi tài khoản khác!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        // Update
        user.setEmail(email);
        user.setFullname(fullname);
        userDAO.update(user);
        SessionUtils.set(req, "user", user);
        
        req.setAttribute("message", "Cập nhật thông tin thành công!");
        req.setAttribute("messageType", "success");
        doGet(req, resp);
    }
}