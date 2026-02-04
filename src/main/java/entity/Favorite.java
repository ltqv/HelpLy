package entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "Favorites", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"UserId", "VideoId"})
})
public class Favorite implements Serializable {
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
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LikeDate")
    private Date likeDate = new Date();
    
    // Constructors
    public Favorite() {}
    
    public Favorite(User user, Video video) {
        this.user = user;
        this.video = video;
        this.likeDate = new Date();
    }
    
    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Video getVideo() { return video; }
    public void setVideo(Video video) { this.video = video; }
    
    public Date getLikeDate() { return likeDate; }
    public void setLikeDate(Date likeDate) { this.likeDate = likeDate; }
}
