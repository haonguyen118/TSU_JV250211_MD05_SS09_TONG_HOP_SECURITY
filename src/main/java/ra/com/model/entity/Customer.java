package ra.com.model.entity;

import jakarta.persistence.*;
import lombok.*;
import ra.com.model.constant.ROLE;

import javax.management.relation.Role;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    @Enumerated(EnumType.STRING)
    private ROLE role;


}
