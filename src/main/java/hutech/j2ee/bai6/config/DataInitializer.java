package hutech.j2ee.bai6.config;

import hutech.j2ee.bai6.model.Account;
import hutech.j2ee.bai6.model.Category;
import hutech.j2ee.bai6.model.Product;
import hutech.j2ee.bai6.model.Role;
import hutech.j2ee.bai6.repository.AccountRepository;
import hutech.j2ee.bai6.repository.CategoryRepository;
import hutech.j2ee.bai6.repository.ProductRepository;
import hutech.j2ee.bai6.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

/**
 * Khoi tao du lieu mau demo (2 role + 2 tai khoan demo + san pham mau)
 * chi khi CSDL chua co du lieu. Mat khau duoc bam bang BCrypt truoc khi luu.
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDemoData(
            RoleRepository roleRepository,
            AccountRepository accountRepository,
            CategoryRepository categoryRepository,
            ProductRepository productRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN")));
            Role userRole = roleRepository.findByName("ROLE_USER")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_USER")));

            if (accountRepository.findByLoginName("admin").isEmpty()) {
                Account admin = new Account();
                admin.setLogin_name("admin");
                // Mat khau demo (khong dung mat khau that), luon bam BCrypt
                admin.setPassword(passwordEncoder.encode("demoAdmin@123"));
                admin.setRoles(Set.of(adminRole));
                accountRepository.save(admin);
            }

            if (accountRepository.findByLoginName("user1").isEmpty()) {
                Account user1 = new Account();
                user1.setLogin_name("user1");
                user1.setPassword(passwordEncoder.encode("demoUser@123"));
                user1.setRoles(Set.of(userRole));
                accountRepository.save(user1);
            }

            if (categoryRepository.count() == 0) {
                Category laptop = categoryRepository.save(new Category(null, "Laptop"));
                Category phone = categoryRepository.save(new Category(null, "Dien thoai"));

                if (productRepository.count() == 0) {
                    Product p1 = new Product();
                    p1.setName("Dell Vostro 3520 15.6 FHD");
                    p1.setPrice(14990000L);
                    p1.setImage("https://via.placeholder.com/120x80?text=Dell+Vostro");
                    p1.setCategory(laptop);
                    productRepository.save(p1);

                    Product p2 = new Product();
                    p2.setName("Samsung Galaxy S24");
                    p2.setPrice(18990000L);
                    p2.setImage("https://via.placeholder.com/120x80?text=Galaxy+S24");
                    p2.setCategory(phone);
                    productRepository.save(p2);
                }
            }
        };
    }
}
