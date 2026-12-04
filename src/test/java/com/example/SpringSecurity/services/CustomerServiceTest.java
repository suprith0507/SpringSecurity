package com.example.SpringSecurity.services;

import com.example.SpringSecurity.dtos.CustomerRequestDTO;
import com.example.SpringSecurity.dtos.CustomerResponseDTO;
import com.example.SpringSecurity.entities.CustomerEntity;
import com.example.SpringSecurity.enums.UserRoles;
import com.example.SpringSecurity.repositories.CustomerRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import javax.management.modelmbean.ModelMBean;

import java.util.List;


import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    CustomerRepository customerRepository;

    @Spy
    ModelMapper modelMapper;

    @InjectMocks
    CustomerServiceImpl customerService;

    private CustomerEntity customerEntity;
    private CustomerResponseDTO customerResponseDTO;

    @BeforeEach
     void  setUp() {
        customerEntity =customerEntity.builder().customerNumber("C123").username("suprith").password("s&^%$#@!").fullName("suppu mama").email("su@email.com").mobileNumber("9876543210").role(List.of(UserRoles.ADMIN)).build();
        customerResponseDTO = CustomerResponseDTO.builder()
                .customerId(1L)
                .customerNumber("C123")
                .username("suprith")
                .fullName("Suppu Mama")
                .email("su@email.com")
                .mobileNumber("9876543210")
                .role(List.of(UserRoles.ADMIN))
                .enabled(true)
                .build();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getAllCustomers() {

        //assign
        when(customerRepository.findAll()).thenReturn(List.of(customerEntity));
        when(modelMapper.map(customerEntity, CustomerResponseDTO.class)).thenReturn(customerResponseDTO);
        //act
        List<CustomerResponseDTO> result = customerService.getAllCustomers();

        //assert

        assertThat(result).isNotNull().hasSize(1);

        verify(customerRepository, times(1)).findAll();
        verify(modelMapper,times(1)).map(customerEntity, CustomerResponseDTO.class);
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