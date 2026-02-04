package servlet.admin;

import dao.UserDAO;
import entity.User;
import utils.XRequest;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class UserManagementServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private static final int PAGE_SIZE = 10;
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("edit".equals(action)) {
            String id = req.getParameter("id");
            User user = userDAO.findById(id);
            req.setAttribute("editUser", user);
        }
        
        int page = 1;
        try {
            page = Integer.parseInt(req.getParameter("page"));
        } catch (Exception e) {}
        
        List<User> users = userDAO.findAll(page, PAGE_SIZE);
        long totalUsers = userDAO.count();
        int totalPages = (int) Math.ceil((double) totalUsers / PAGE_SIZE);
        
        req.setAttribute("users", users);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages", totalPages);
        
        req.getRequestDispatcher("/views/admin/user-management.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        String action = req.getParameter("action");
        XRequest xReq = new XRequest(req);
        
        try {
            if ("update".equals(action)) {
                String id = xReq.getParameter("id");
                User user = userDAO.findById(id);
                
                if (user != null) {
                    user.setEmail(xReq.getParameter("email"));
                    user.setFullname(xReq.getParameter("fullname"));
                    user.setAdmin(xReq.getBoolean("admin", false));
                    user.setActive(xReq.getBoolean("active", true));
                    
                    userDAO.update(user);
                    req.setAttribute("message", "Cập nhật người dùng thành công!");
                    req.setAttribute("messageType", "success");
                    req.setAttribute("editUser", user);
                }
                
            } else if ("delete".equals(action)) {
                String id = xReq.getParameter("id");
                userDAO.delete(id);
                req.setAttribute("message", "Xóa người dùng thành công!");
                req.setAttribute("messageType", "success");
            }
        } catch (Exception e) {
            req.setAttribute("message", "Lỗi: " + e.getMessage());
            req.setAttribute("messageType", "error");
        }
        
        doGet(req, resp);
    }
}
