package entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "Users")
public class User implements Serializable {
    @Id
    @Column(name = "Id")
    private String id;
    
    @Column(name = "Password")
    private String password;
    
    @Column(name = "Email")
    private String email;
    
    @Column(name = "Fullname")
    private String fullname;
    
    @Column(name = "Admin")
    private Boolean admin = false;
    
    @Column(name = "Active")
    private Boolean active = true;
    
    @OneToMany(mappedBy = "user")
    private List<Favorite> favorites;
    
    @OneToMany(mappedBy = "user")
    private List<Share> shares;
    
    // Constructors
    public User() {}
    
    public User(String id, String password, String email, String fullname) {
        this.id = id;
        this.password = password;
        this.email = email;
        this.fullname = fullname;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    
    public Boolean getAdmin() { return admin; }
    public void setAdmin(Boolean admin) { this.admin = admin; }
    
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    
    public List<Favorite> getFavorites() { return favorites; }
    public void setFavorites(List<Favorite> favorites) { this.favorites = favorites; }
    
    public List<Share> getShares() { return shares; }
    public void setShares(List<Share> shares) { this.shares = shares; }
}