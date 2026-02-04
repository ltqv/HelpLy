package servlet;

import dao.UserDAO;
import entity.User;
import utils.CookieUtils;
import utils.SessionUtils;
import utils.JpaUtils;
import javax.persistence.EntityManager;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
   
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Hiển thị username/password đã ghi nhớ
        String username = CookieUtils.getValue(req, "username", "");
        String password = CookieUtils.getValue(req, "password", "");
        req.setAttribute("username", username);
        req.setAttribute("password", password);
        req.getRequestDispatcher("/views/user/login.jsp").forward(req, resp);
    }
   
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");  // Thêm để hỗ trợ UTF-8
        
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        boolean remember = "on".equals(req.getParameter("remember"));
       
        // Validate
        if (username.isEmpty() || password.isEmpty()) {
            // Ghi log thất bại vào DB
            logLoginAttempt(username, req.getRemoteAddr(), "FAILED - Empty credentials", false);
            req.setAttribute("message", "Vui lòng nhập đầy đủ thông tin!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
       
        // Check user
        User user = userDAO.findByUsernameAndPassword(username, password);
        if (user == null) {
            // Ghi log thất bại vào DB
            logLoginAttempt(username, req.getRemoteAddr(), "FAILED - Invalid credentials", false);
            req.setAttribute("message", "Sai tên đăng nhập hoặc mật khẩu!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
       
        // Ghi log thành công vào DB
        logLoginAttempt(username, req.getRemoteAddr(), "SUCCESS", true);
       
        // Lưu user vào session
        SessionUtils.set(req, "user", user);
       
        // Ghi nhớ/Xóa cookie
        if (remember) {
            CookieUtils.add("username", username, 24 * 7, resp);
            CookieUtils.add("password", password, 24 * 7, resp);
        } else {
            CookieUtils.remove("username", resp);
            CookieUtils.remove("password", resp);
        }
       
        // Redirect về trang được yêu cầu bảo mật trước đó
        String securityUri = (String) SessionUtils.get(req, "securityUri");
        if (securityUri != null && !securityUri.isEmpty()) {
            SessionUtils.remove(req, "securityUri");
            resp.sendRedirect(securityUri);
        } else {
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }
    
    // Phương thức helper để ghi log vào bảng LoginLogs (sử dụng JPA trực tiếp)
    private void logLoginAttempt(String username, String ipAddress, String message, boolean success) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            em.getTransaction().begin();
            
            // Giả sử bạn đã tạo entity LoginLog (xem note bên dưới)
            entity.LoginLog log = new entity.LoginLog();
            log.setUsername(username);
            log.setIpAddress(ipAddress);
            log.setStatus(success ? "SUCCESS" : "FAILED");
            log.setMessage(message.isEmpty() ? null : message);
            // LoginTime sẽ auto từ DEFAULT GETDATE() trong DB
            
            em.persist(log);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();  // Log lỗi vào console
        } finally {
            em.close();
        }
    }
}