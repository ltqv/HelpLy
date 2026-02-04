package servlet.user;

import dao.VideoDAO;
import entity.User;
import entity.Video;
import utils.SessionUtils;
import utils.XRequest;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/user/videos")
public class UserVideoServlet extends HttpServlet {
    private VideoDAO videoDAO = new VideoDAO();
    private static final int PAGE_SIZE = 10;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = SessionUtils.get(req, "user", User.class);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String action = req.getParameter("action");

        if ("edit".equals(action)) {
            String id = req.getParameter("id");
            Video video = videoDAO.findById(id);
            // Check chỉ edit video của mình
            if (video != null && !video.getUser().getId().equals(user.getId())) {
                req.setAttribute("message", "Bạn không có quyền chỉnh sửa video này!");
                req.setAttribute("messageType", "error");
                action = null;  // Không set video
            } else {
                req.setAttribute("video", video);
            }
        }

        int page = 1;
        try {
            page = Integer.parseInt(req.getParameter("page"));
        } catch (Exception e) {}

        // Lấy video của user
        List<Video> videos = videoDAO.findByUser(user, page, PAGE_SIZE);
        long totalVideos = videoDAO.countByUser(user);
        int totalPages = (int) Math.ceil((double) totalVideos / PAGE_SIZE);

        req.setAttribute("videos", videos);
        req.setAttribute("currentPage", page);
        req.setAttribute("totalPages", totalPages);

        req.getRequestDispatcher("/views/user/video-management.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = SessionUtils.get(req, "user", User.class);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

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
                video.setActive(true);
                video.setUser(user);  // Set chủ sở hữu là user hiện tại

                videoDAO.create(video);
                req.setAttribute("message", "Thêm video thành công!");
                req.setAttribute("messageType", "success");

            } else if ("update".equals(action)) {
                String id = xReq.getParameter("id");
                Video video = videoDAO.findById(id);

                // Check quyền: Chỉ edit video của mình
                if (video == null || !video.getUser().getId().equals(user.getId())) {
                    req.setAttribute("message", "Bạn không có quyền chỉnh sửa video này!");
                    req.setAttribute("messageType", "error");
                } else {
                    video.setTitle(xReq.getParameter("title"));
                    video.setPoster(xReq.getParameter("poster"));
                    video.setDescription(xReq.getParameter("description"));
                    video.setActive(xReq.getBoolean("active", true));

                    videoDAO.update(video);
                    req.setAttribute("message", "Cập nhật video thành công!");
                    req.setAttribute("messageType", "success");
                    req.setAttribute("video", video);

                    if (!video.getActive()) {
                        req.setAttribute("warning", "Video đã được đặt inactive - không hiển thị ở trang chủ!");
                    }
                }

            } else if ("delete".equals(action)) {
                String id = xReq.getParameter("id");
                Video video = videoDAO.findById(id);

                // Check quyền: Chỉ delete video của mình
                if (video == null || !video.getUser().getId().equals(user.getId())) {
                    req.setAttribute("message", "Bạn không có quyền xóa video này!");
                    req.setAttribute("messageType", "error");
                } else {
                    videoDAO.delete(id);
                    req.setAttribute("message", "Xóa video thành công!");
                    req.setAttribute("messageType", "success");
                }
            }
        } catch (Exception e) {
            req.setAttribute("message", "Lỗi: " + e.getMessage());
            req.setAttribute("messageType", "error");
            e.printStackTrace();
        }

        doGet(req, resp);
    }
}