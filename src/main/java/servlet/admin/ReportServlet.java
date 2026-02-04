package servlet.admin;

import dao.FavoriteDAO;
import dao.ShareDAO;
import dao.VideoDAO;
import entity.Share;
import entity.User;
import entity.Video;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/reports")
public class ReportServlet extends HttpServlet {
    private FavoriteDAO favoriteDAO = new FavoriteDAO();
    private ShareDAO shareDAO = new ShareDAO();
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reportType = req.getParameter("type");
        
        if (reportType == null || reportType.isEmpty()) {
            reportType = "favorites";
        }
        
        if ("favorites".equals(reportType)) {
            // Thống kê số người yêu thích từng video
            List<Object[]> report = favoriteDAO.reportFavoritesByVideo();
            req.setAttribute("favoriteReport", report);
            
        } else if ("favoriteUsers".equals(reportType)) {
            // Lọc người yêu thích theo video
            String videoId = req.getParameter("videoId");
            
            List<Video> videos = videoDAO.findAll();
            req.setAttribute("videos", videos);
            
            if (videoId != null && !videoId.isEmpty()) {
                Video selectedVideo = videoDAO.findById(videoId);
                List<User> users = favoriteDAO.findUsersByVideo(videoId);
                req.setAttribute("selectedVideo", selectedVideo);
                req.setAttribute("favoriteUsers", users);
            }
            
        } else if ("shares".equals(reportType)) {
            // Lọc người gửi & nhận theo video
            String videoId = req.getParameter("videoId");
            
            List<Video> videos = videoDAO.findAll();
            req.setAttribute("videos", videos);
            
            if (videoId != null && !videoId.isEmpty()) {
                Video selectedVideo = videoDAO.findById(videoId);
                List<Share> shares = shareDAO.findByVideo(videoId);
                req.setAttribute("selectedVideo", selectedVideo);
                req.setAttribute("shares", shares);
            }
        }
        
        req.setAttribute("reportType", reportType);
        req.getRequestDispatcher("/views/admin/reports.jsp").forward(req, resp);
    }
}
