package restaurant.entity;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Data;
import java.util.Set;
import java.util.HashSet;
import java.time.LocalDateTime;

@Entity
@Table(name="comments")
@Data


public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name="blog_id", nullable = false)
    private Blogs blogs;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name="parent_comment_id")
    private Comment parent;

    @OneToMany(mappedBy = "parent")
    private Set<Comment> replies =  new HashSet<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
