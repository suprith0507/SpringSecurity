package com.example.SpringSecurity.dtos;

import com.example.SpringSecurity.enums.UserRoles;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponseDTO {

    private Long customerId;

    private String customerNumber;

    private String username;
    ///

    private String fullName;

    private String email;

    private String mobileNumber;

    private List<UserRoles> role;

    private boolean enabled;
}
