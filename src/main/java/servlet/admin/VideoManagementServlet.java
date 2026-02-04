package servlet.admin;

import dao.VideoDAO;
import entity.Video;
import utils.XRequest;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/videos")
public class VideoManagementServlet extends HttpServlet {
    private VideoDAO videoDAO = new VideoDAO();
    private static final int PAGE_SIZE = 10;
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("edit".equals(action)) {
            String id = req.getParameter("id");
            Video video = videoDAO.findById(id);
            req.setAttribute("video", video);
        }
        
        int page = 1;
        try {
            page = Integer.parseInt(req.getParameter("page"));
        } catch (Exception e) {}
        
        List<Video> videos = videoDAO.findAll(page, PAGE_SIZE);
        long totalVideos = videoDAO.count();
        int totalPages = (int) Math.ceil((double) totalVideos / PAGE_SIZE);
        
        req.setAttribute("videos", videos);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages", totalPages);
        
        req.getRequestDispatcher("/views/admin/video-management.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        String action = req.getParameter("action");
        XRequest xReq = new XRequest(req);
        
        try {
            if ("create".equals(action)) {
                Video video = new Video();
                video.setId(xReq.getParameter("id"));
                video.setTitle(xReq.getParameter("title"));
                video.setPoster(xReq.getParameter("poster"));
                video.setDescription(xReq.getParameter("description"));
                video.setViews(0);
                video.setActive(true);  // Luôn active khi tạo mới
                
                videoDAO.create(video);
                req.setAttribute("message", "Thêm video thành công!");
                req.setAttribute("messageType", "success");
                
            } else if ("update".equals(action)) {
                String oldId = xReq.getParameter("oldId");  // ID cũ từ hidden field
                String newId = xReq.getParameter("id");     // ID mới từ input
                Video oldVideo = videoDAO.findById(oldId);  // Tìm video cũ
                
                if (oldVideo != null) {
                    String title = xReq.getParameter("title");
                    String poster = xReq.getParameter("poster");
                    String description = xReq.getParameter("description");
                    boolean isActive = xReq.getBoolean("active", true);
                    
                    if (!newId.equals(oldId)) {  // Nếu ID thay đổi: Xóa cũ + Tạo mới
                        // Xóa video cũ (mất favorites/shares liên kết)
                        videoDAO.delete(oldId);
                        
                        // Tạo video mới với ID mới
                        Video newVideo = new Video();
                        newVideo.setId(newId);
                        newVideo.setTitle(title);
                        newVideo.setPoster(poster);
                        newVideo.setDescription(description);
                        newVideo.setViews(oldVideo.getViews());  // Giữ views cũ
                        newVideo.setActive(isActive);
                        
                        videoDAO.create(newVideo);
                        
                        req.setAttribute("message", "Đã đổi ID: Xóa video cũ và tạo mới thành công! (Views được giữ nguyên)");
                        req.setAttribute("messageType", "success");
                        req.setAttribute("video", newVideo);  // Reload video mới
                        
                        // Debug log
                        System.out.println("DEBUG: Changed ID from " + oldId + " to " + newId + ", Active=" + isActive);
                    } else {  // Update bình thường (ID không đổi)
                        oldVideo.setTitle(title);
                        oldVideo.setPoster(poster);
                        oldVideo.setDescription(description);
                        oldVideo.setActive(isActive);
                        
                        // Debug log
                        System.out.println("DEBUG: Updating video ID=" + oldId + ", Title='" + oldVideo.getTitle() + "', Active=" + isActive);
                        
                        videoDAO.update(oldVideo);
                        req.setAttribute("message", "Cập nhật video thành công!");
                        req.setAttribute("messageType", "success");
                        req.setAttribute("video", oldVideo);
                    }
                    
                    // Thêm warning nếu set inactive
                    if (!isActive) {
                        req.setAttribute("warning", "Video đã được đặt inactive - không hiển thị ở trang chủ!");
                    }
                } else {
                    req.setAttribute("message", "Không tìm thấy video để cập nhật!");
                    req.setAttribute("messageType", "error");
                }
                
            } else if ("delete".equals(action)) {
                String id = xReq.getParameter("id");
                videoDAO.delete(id);
                req.setAttribute("message", "Xóa video thành công!");
                req.setAttribute("messageType", "success");
            }
        } catch (Exception e) {
            req.setAttribute("message", "Lỗi: " + e.getMessage());
            req.setAttribute("messageType", "error");
            e.printStackTrace();  // Log lỗi chi tiết vào console
        }
        
        doGet(req, resp);
    }
}