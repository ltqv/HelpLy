package servlet;

import dao.VideoDAO;
import entity.Video;
import utils.CookieUtils;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/detail")
public class DetailServlet extends HttpServlet {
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
        
        // Tăng số lượt xem
        videoDAO.incrementViews(videoId);
        
        // Ghi nhận video đã xem vào cookie
        String viewedVideos = CookieUtils.getValue(req, "viewedVideos", "");
        List<String> videoList = new ArrayList<>();
        if (!viewedVideos.isEmpty()) {
            videoList = new ArrayList<>(Arrays.asList(viewedVideos.split(",")));
        }
        if (!videoList.contains(videoId)) {
            videoList.add(0, videoId);
            if (videoList.size() > 10) {
                videoList = videoList.subList(0, 10);
            }
            CookieUtils.add("viewedVideos", String.join(",", videoList), 24 * 7, resp);
        }
        
        // Lấy danh sách video đã xem
        List<Video> viewedVideosList = new ArrayList<>();
        for (String id : videoList) {
            Video v = videoDAO.findById(id);
            if (v != null) {
                viewedVideosList.add(v);
            }
        }
        
        req.setAttribute("video", video);
        req.setAttribute("viewedVideos", viewedVideosList);
        
        req.getRequestDispatcher("/views/user/detail.jsp").forward(req, resp);
    }
}
