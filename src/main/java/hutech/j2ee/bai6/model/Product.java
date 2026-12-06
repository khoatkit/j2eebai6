package hutech.j2ee.bai6.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Ten san pham khong duoc de trong")
    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 500)
    private String image;

    @NotNull(message = "Gia khong duoc de trong")
    @Min(value = 1, message = "Gia phai lon hon 0")
    @Column(nullable = false)
    private Long price;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
