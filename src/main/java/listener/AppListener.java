package listener;

import utils.JpaUtils;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("=== OE Entertainment Application Started ===");
        // JPA EntityManagerFactory được khởi tạo trong JpaUtils
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("=== OE Entertainment Application Stopped ===");
        JpaUtils.shutdown();
    }
}