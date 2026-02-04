package servlet;

import dao.VideoDAO;
import entity.Video;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet({"/", "/home"})
public class HomeServlet extends HttpServlet {
    private VideoDAO videoDAO = new VideoDAO();
    private static final int PAGE_SIZE = 6;
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int page = 1;
        try {
            page = Integer.parseInt(req.getParameter("page"));
        } catch (Exception e) {}
        
        List<Video> videos = videoDAO.findAllOrderByViews(page, PAGE_SIZE);
        long totalVideos = videoDAO.countActive();
        int totalPages = (int) Math.ceil((double) totalVideos / PAGE_SIZE);
        
        req.setAttribute("videos", videos);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages", totalPages);
        
        req.getRequestDispatcher("/views/user/home.jsp").forward(req, resp);
    }
}
