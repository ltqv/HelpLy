package dao;

import entity.Share;
import utils.JpaUtils;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class ShareDAO extends AbstractDAO<Share> {
    
    public ShareDAO() {
        super(Share.class);
    }
    
    // Lấy danh sách share theo user
    public List<Share> findByUser(String userId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT s FROM Share s WHERE s.user.id = :userId ORDER BY s.shareDate DESC";
            TypedQuery<Share> query = em.createQuery(jpql, Share.class);
            query.setParameter("userId", userId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Lấy danh sách share theo video
    public List<Share> findByVideo(String videoId) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT s FROM Share s WHERE s.video.id = :videoId ORDER BY s.shareDate DESC";
            TypedQuery<Share> query = em.createQuery(jpql, Share.class);
            query.setParameter("videoId", videoId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}