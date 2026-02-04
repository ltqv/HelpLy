package entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "Shares")
public class Share implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "UserId")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "VideoId")
    private Video video;
    
    @Column(name = "Emails")
    private String emails;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ShareDate")
    private Date shareDate = new Date();
    
    // Constructors
    public Share() {}
    
    public Share(User user, Video video, String emails) {
        this.user = user;
        this.video = video;
        this.emails = emails;
        this.shareDate = new Date();
    }
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Video getVideo() { return video; }
    public void setVideo(Video video) { this.video = video; }
    
    public String getEmails() { return emails; }
    public void setEmails(String emails) { this.emails = emails; }
    
    public Date getShareDate() { return shareDate; }
    public void setShareDate(Date shareDate) { this.shareDate = shareDate; }
}
