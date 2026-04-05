package restaurant.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;


@Entity
@Data
@Table(name="ranks")

public class Rank {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer rankId;

    @Column(nullable = false, unique = true)
    private String rankName;

    @Column(nullable = false)
    private Integer minPoints;

    @Column(nullable = false)
    private Double discountPercent;
    @OneToMany(mappedBy = "rank")
    private Set<User> users = new HashSet<>();
}
