package servlet;

import dao.ShareDAO;
import dao.VideoDAO;
import entity.Share;
import entity.User;
import entity.Video;
import utils.EmailUtils;
import utils.SessionUtils;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/share")
public class ShareServlet extends HttpServlet {
    private ShareDAO shareDAO = new ShareDAO();
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String videoId = req.getParameter("id");
        
        if (videoId == null || videoId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        
        Video video = videoDAO.findById(videoId);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        
        req.setAttribute("video", video);
        req.getRequestDispatcher("/views/user/share.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        User user = SessionUtils.get(req, "user", User.class);
        String videoId = req.getParameter("videoId");
        String emails = req.getParameter("emails");
        
        if (videoId == null || emails == null || emails.isEmpty()) {
            req.setAttribute("message", "Vui lòng nhập email người nhận!");
            req.setAttribute("messageType", "error");
            doGet(req, resp);
            return;
        }
        
        Video video = videoDAO.findById(videoId);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        
        // Lưu thông tin chia sẻ
        Share share = new Share(user, video, emails);
        shareDAO.create(share);
        
        // Gửi email đến từng người nhận
        String[] emailList = emails.split("[,;]");
        for (String email : emailList) {
            email = email.trim();
            if (!email.isEmpty()) {
                try {
                    EmailUtils.sendShareEmail(email, user.getFullname(), video.getTitle(), video.getId());
                } catch (Exception e) {
                    System.err.println("Failed to send email to: " + email);
                }
            }
        }
        
        req.setAttribute("message", "Chia sẻ video thành công!");
        req.setAttribute("messageType", "success");
        req.setAttribute("video", video);
        req.getRequestDispatcher("/views/user/share.jsp").forward(req, resp);
    }
}
