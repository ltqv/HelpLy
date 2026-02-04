package entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "LoginLogs")
public class LoginLog implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;

    @Column(name = "Username")
    private String username;

    @Column(name = "IPAddress")
    private String ipAddress;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LoginTime")
    private Date loginTime = new Date();  // Auto set khi tạo

    @Column(name = "Status")
    private String status;

    @Column(name = "Message")
    private String message;

    // Constructors
    public LoginLog() {}

    public LoginLog(String username, String ipAddress, String status, String message) {
        this.username = username;
        this.ipAddress = ipAddress;
        this.status = status;
        this.message = message;
        this.loginTime = new Date();  // Set thời gian hiện tại
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public Date getLoginTime() { return loginTime; }
    public void setLoginTime(Date loginTime) { this.loginTime = loginTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}