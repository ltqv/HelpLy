package dao;

import entity.Video;
import entity.User;
import utils.JpaUtils;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class VideoDAO extends AbstractDAO<Video> {

    public VideoDAO() {
        super(Video.class);
    }

    // Lấy video sắp xếp theo views giảm dần (chỉ active, cho home)
    public List<Video> findAllOrderByViews() {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT v FROM Video v WHERE v.active = true ORDER BY v.views DESC";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setMaxResults(50); // Giới hạn để tối ưu
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Lấy video với phân trang, sắp xếp theo views (chỉ active, cho home)
    public List<Video> findAllOrderByViews(int page, int size) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT v FROM Video v WHERE v.active = true ORDER BY v.views DESC";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setFirstResult((page - 1) * size);
            query.setMaxResults(size);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // ✅ THÊM: Lấy video của user cụ thể (cho user management) – Đúng, filter theo UserId
    public List<Video> findByUser(User user, int page, int size) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT v FROM Video v WHERE v.user.id = :userId ORDER BY v.views DESC";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setParameter("userId", user.getId());
            query.setFirstResult((page - 1) * size);
            query.setMaxResults(size);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // ✅ THÊM: Đếm video của user – Đúng, dùng cho pagination
    public long countByUser(User user) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT COUNT(v) FROM Video v WHERE v.user.id = :userId";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("userId", user.getId());
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }

    // Tăng số lượt xem (chỉ nếu active) – Tốt, tránh views "lãng phí" cho video ẩn
    public void incrementViews(String videoId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            em.getTransaction().begin();
            Video video = em.find(Video.class, videoId);
            if (video != null && video.getActive()) {
                video.setViews(video.getViews() + 1);
                em.merge(video);
            } else if (video == null) {
                throw new RuntimeException("Video không tồn tại: " + videoId);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Lỗi increment views cho video " + videoId + ": " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    // Đếm số video active (toàn bộ) – OK cho admin/home
    public long countActive() {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT COUNT(v) FROM Video v WHERE v.active = true";
            return em.createQuery(jpql, Long.class).getSingleResult();
        } finally {
            em.close();
        }
    }
}