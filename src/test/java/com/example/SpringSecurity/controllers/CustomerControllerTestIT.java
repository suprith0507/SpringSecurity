package com.example.SpringSecurity.controllers;

import com.example.SpringSecurity.TestConfiguration;
import com.example.SpringSecurity.dtos.CustomerRequestDTO;
import com.example.SpringSecurity.dtos.CustomerResponseDTO;
import com.example.SpringSecurity.entities.CustomerEntity;
import com.example.SpringSecurity.enums.UserRoles;
import com.example.SpringSecurity.modelbeans.APIResponse;
import com.example.SpringSecurity.profilesdemo.DataService;
import com.example.SpringSecurity.profilesdemo.DevDataService;
import com.example.SpringSecurity.repositories.CustomerRepository;
import com.example.SpringSecurity.services.CustomerService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.context.annotation.Import;
import static org.assertj.core.api.Assertions.*;


import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.List;


@Import(TestConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class CustomerControllerTestIT {


    @Autowired
    RestTestClient restTestClient;

    @Autowired
    CustomerService customerService;

    @Autowired
    CustomerRepository customerRepository;

    private CustomerEntity customerEntityMock;
    private CustomerResponseDTO customerResponseDTOMock;
    private CustomerRequestDTO customerRequestDTOMock;

    @BeforeEach
    void setUp() {

        customerEntityMock = CustomerEntity.builder().customerNumber("C123").username("suprith").password("s&^%$#@!").fullName("suppu mama").email("su@email.com").mobileNumber("9876543210").role(List.of(UserRoles.ADMIN)).build();
        customerResponseDTOMock = CustomerResponseDTO.builder()
                .customerId(1L)
                .customerNumber("C123")
                .username("suprith")
                .fullName("Suppu Mama")
                .email("su@email.com")
                .mobileNumber("9876543210")
                .role(List.of(UserRoles.ADMIN))
                .enabled(true)
                .build();
        customerRequestDTOMock= CustomerRequestDTO.builder().customerNumber("C123").username("suprith").password("s&^%$#@!").fullName("suppu mama").email("su@email.com").mobileNumber("9876543210").role(List.of(UserRoles.ADMIN)).build();
        customerRepository.deleteAll();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getAllCustomers() {
        customerRepository.save(customerEntityMock);
        restTestClient.get().uri("/customers/getAllCustomers").exchange().expectStatus().isOk().expectBody(APIResponse.class)
       .value(
                a->{
                    assertThat(a.getData()).toString().contains("C123");
                    }
        );
    }

    @Test
    void getCustomerById() {
    }

    @Test
    void insertCustomer() {
    }

    @Test
    void updateCustomerDetails() {
    }

    @Test
    void deleteCustomerById() {
    }
}