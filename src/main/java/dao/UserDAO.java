package dao;

import entity.User;
import utils.JpaUtils;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserDAO extends AbstractDAO<User> {
    
    public UserDAO() {
        super(User.class);
    }
    
    // Tìm user theo username và password
    public User findByUsernameAndPassword(String username, String password) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.id = :username AND u.password = :password";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("username", username);
            query.setParameter("password", password);
            List<User> users = query.getResultList();
            return users.isEmpty() ? null : users.get(0);
        } finally {
            em.close();
        }
    }
    
    // Tìm user theo email
    public User findByEmail(String email) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.email = :email";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("email", email);
            List<User> users = query.getResultList();
            return users.isEmpty() ? null : users.get(0);
        } finally {
            em.close();
        }
    }
    
    // Tìm user theo username
    public User findByUsername(String username) {
        return findById(username);
    }
    
    // Kiểm tra username đã tồn tại
    public boolean existsUsername(String username) {
        return findByUsername(username) != null;
    }
    
    // Kiểm tra email đã tồn tại
    public boolean existsEmail(String email) {
        return findByEmail(email) != null;
    }
}
