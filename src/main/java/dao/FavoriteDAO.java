package dao;

import entity.Favorite;
import entity.User;
import entity.Video;
import utils.JpaUtils;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class FavoriteDAO extends AbstractDAO<Favorite> {
    
    public FavoriteDAO() {
        super(Favorite.class);
    }
    
    // Tìm favorite theo user và video
    public Favorite findByUserAndVideo(String userId, String videoId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT f FROM Favorite f WHERE f.user.id = :userId AND f.video.id = :videoId";
            TypedQuery<Favorite> query = em.createQuery(jpql, Favorite.class);
            query.setParameter("userId", userId);
            query.setParameter("videoId", videoId);
            List<Favorite> list = query.getResultList();
            return list.isEmpty() ? null : list.get(0);
        } finally {
            em.close();
        }
    }
    
    // Lấy danh sách video yêu thích của user
    public List<Video> findVideosByUser(String userId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT f.video FROM Favorite f WHERE f.user.id = :userId ORDER BY f.likeDate DESC";
            TypedQuery<Video> query = em.createQuery(jpql, Video.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Lấy danh sách user yêu thích một video
    public List<User> findUsersByVideo(String videoId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT f.user FROM Favorite f WHERE f.video.id = :videoId ORDER BY f.likeDate DESC";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("videoId", videoId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Xóa favorite theo user và video
    public void deleteByUserAndVideo(String userId, String videoId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            em.getTransaction().begin();
            String jpql = "DELETE FROM Favorite f WHERE f.user.id = :userId AND f.video.id = :videoId";
            em.createQuery(jpql)
                .setParameter("userId", userId)
                .setParameter("videoId", videoId)
                .executeUpdate();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }
    
    // Thống kê số người yêu thích theo video
    public List<Object[]> reportFavoritesByVideo() {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT f.video.id, f.video.title, COUNT(f) FROM Favorite f GROUP BY f.video.id, f.video.title ORDER BY COUNT(f) DESC";
            return em.createQuery(jpql, Object[].class).getResultList();
        } finally {
            em.close();
        }
    }
}
