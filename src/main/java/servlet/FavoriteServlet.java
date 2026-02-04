package servlet;

import dao.FavoriteDAO;
import dao.VideoDAO;
import entity.Favorite;
import entity.User;
import entity.Video;
import utils.SessionUtils;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/favorite")
public class FavoriteServlet extends HttpServlet {
    private FavoriteDAO favoriteDAO = new FavoriteDAO();
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = SessionUtils.get(req, "user", User.class);
        List<Video> favoriteVideos = favoriteDAO.findVideosByUser(user.getId());
        
        req.setAttribute("videos", favoriteVideos);
        req.getRequestDispatcher("/views/user/favorite.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = SessionUtils.get(req, "user", User.class);
        String videoId = req.getParameter("videoId");
        String action = req.getParameter("action"); // like or unlike
        
        if (videoId == null || videoId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        
        Video video = videoDAO.findById(videoId);
        if (video == null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }
        
        if ("like".equals(action)) {
            // Kiểm tra đã like chưa
            Favorite existing = favoriteDAO.findByUserAndVideo(user.getId(), videoId);
            if (existing == null) {
                Favorite favorite = new Favorite(user, video);
                favoriteDAO.create(favorite);
            }
        } else if ("unlike".equals(action)) {
            favoriteDAO.deleteByUserAndVideo(user.getId(), videoId);
        }
        
        // Redirect về trang trước đó
        String referer = req.getHeader("Referer");
        if (referer != null && !referer.isEmpty()) {
            resp.sendRedirect(referer);
        } else {
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }
}