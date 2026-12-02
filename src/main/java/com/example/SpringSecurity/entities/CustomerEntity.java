package com.example.SpringSecurity.entities;

import com.example.SpringSecurity.enums.BankPermissions;
import com.example.SpringSecurity.enums.Permissions;
import com.example.SpringSecurity.enums.UserRoles;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Audited
@ToString(exclude = {
        "password",
        "aadhaarCard",
        "transactions"//because Lombok recursively prints both sides of the relationship. causing StackOverflowError
})
@EqualsAndHashCode(
        callSuper = true,
        exclude = {
                "aadhaarCard",
                "transactions"
        }//Collections and bidirectional relationships should not participate in equality checks.
)
public class CustomerEntity extends AuditableBaseEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(nullable = false, unique = true)
    private String customerNumber;

    @Column(nullable = false, unique = true)
    private String username;

    /**
     * BCrypt Encoded Password
     */
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String mobileNumber;

    /**
     * CUSTOMER
     * ADMIN
     * MANAGER
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @ElementCollection(fetch = FetchType.EAGER)
    private List<UserRoles> role;


    @Override
    public Collection<? extends GrantedAuthority>
    getAuthorities() {

        List<GrantedAuthority> authorities =
                new ArrayList<>();

        authorities= role.stream().map(
                                        a-> new SimpleGrantedAuthority("ROLE_"+a.name()))
                                  .collect(Collectors.toList());

        List<GrantedAuthority> finalAuthorities = authorities;
        role.forEach(a->{
            List<Permissions> permissions= (BankPermissions.getAuthorities(a));

            List<GrantedAuthority> authorities1= permissions.stream().map(c -> new SimpleGrantedAuthority(c.name())).collect(Collectors.toList());
                    finalAuthorities.addAll(authorities1);

        }
        );



        return finalAuthorities;

    }

    @Builder.Default
    private boolean enabled = true;

    /**
     * =====================================================
     * ONE CUSTOMER -> ONE AADHAAR CARD
     *
     * Bidirectional Mapping
     *
     * CustomerEntity
     *      ↔
     * AadhaarCardEntity
     * =====================================================
     */
    @OneToOne(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private AadhaarCardEntity aadhaarCard;

    /**
     * =====================================================
     * ONE CUSTOMER -> MANY TRANSACTIONS
     *
     * Bidirectional Mapping
     *
     * CustomerEntity
     *      ↔
     * TransactionEntity
     * =====================================================
     */
    @OneToMany(
            mappedBy = "customer",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<TransactionEntity> transactions;

   /* @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of( new SimpleGrantedAuthority(
                "ROLE_" + role));
    }*/

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}