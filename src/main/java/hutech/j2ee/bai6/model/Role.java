package hutech.j2ee.bai6.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Luu y: Spring Security yeu cau prefix "ROLE_" khi dung hasRole("ADMIN")
    @Column(nullable = false, unique = true, length = 50)
    private String name;
}
