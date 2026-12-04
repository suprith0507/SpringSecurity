package com.example.SpringSecurity.services;

import com.example.SpringSecurity.configs.MapstructUtility;
import com.example.SpringSecurity.dtos.CustomerRequestDTO;
import com.example.SpringSecurity.dtos.CustomerResponseDTO;
import com.example.SpringSecurity.entities.CustomerEntity;
import com.example.SpringSecurity.enums.UserRoles;
import com.example.SpringSecurity.exceptions.CustomerNotFoundException;
import com.example.SpringSecurity.repositories.CustomerRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.management.modelmbean.ModelMBean;

import java.util.List;
import java.util.Optional;


import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    CustomerRepository customerRepository;

    @Spy
    ModelMapper modelMapper;

    @Spy
    PasswordEncoder passwordEncoder;

    @Spy
    MapstructUtility mapstructUtility;

    @InjectMocks
    CustomerServiceImpl customerService;

    @Captor
    ArgumentCaptor<CustomerEntity> customerCaptor;

    private CustomerEntity customerEntityMock;
    private CustomerResponseDTO customerResponseDTOMock;
    private CustomerRequestDTO customerRequestDTOMock;

    @BeforeEach
     void  setUp() {
        customerEntityMock =CustomerEntity.builder().customerNumber("C123").username("suprith").password("s&^%$#@!").fullName("suppu mama").email("su@email.com").mobileNumber("9876543210").role(List.of(UserRoles.ADMIN)).build();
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
        customerRequestDTOMock=CustomerRequestDTO.builder().customerNumber("C123").username("suprith").password("s&^%$#@!").fullName("suppu mama").email("su@email.com").mobileNumber("9876543210").role(List.of(UserRoles.ADMIN)).build();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getAllCustomers() {

        //assign
        when(customerRepository.findAll()).thenReturn(List.of(customerEntityMock));
        when(modelMapper.map(customerEntityMock, CustomerResponseDTO.class)).thenReturn(customerResponseDTOMock);
        //act
        List<CustomerResponseDTO> result = customerService.getAllCustomers();

        //assert

        assertThat(result).isNotNull().hasSize(1);

        verify(customerRepository, times(1)).findAll();
        verify(modelMapper,times(1)).map(customerEntityMock, CustomerResponseDTO.class);
    }

    @Test
    void getCustomerById_whenfound() {
        //assign

        when(customerRepository.findById(anyLong())).thenReturn(Optional.ofNullable(customerEntityMock));
        when(modelMapper.map(customerEntityMock,CustomerResponseDTO.class)).thenReturn(customerResponseDTOMock);

        //act
        CustomerResponseDTO returnedResponse=  customerService.getCustomerById(1L);

        //assert
        assertThat(returnedResponse.getCustomerId()).isEqualTo(1L);
        assertThat(returnedResponse).isNotNull();
        assertThat(returnedResponse.getUsername()).isEqualTo("suprith");
        assertThat(returnedResponse.getCustomerNumber()).isEqualTo("C123");

        verify(customerRepository,times(1)).findById(1L);
        verify(modelMapper,times(1)).map(customerEntityMock,CustomerResponseDTO.class);




    }

    @Test
    void getCustomerById_when_not_found(){

        //assign
        Long customerId=1L;

        when(customerRepository.findById(anyLong())).thenReturn(Optional.empty());


        //act
        //assert
        assertThatThrownBy(()->customerService.getCustomerById(1L)).isInstanceOf(CustomerNotFoundException.class).hasMessage("Customer Not Found With Id : "
                + customerId);
        verify(customerRepository ,times(1)).findById(1L);
        verify(modelMapper,never()).map(customerEntityMock,CustomerResponseDTO.class);
    }

    @Test
    void insertCustomer_when_not_found() {
        //assign
        when(customerRepository.existsByUsername(anyString())).thenReturn(false);
        when(mapstructUtility.toEntity(customerRequestDTOMock)).thenReturn(customerEntityMock);
        when(passwordEncoder.encode(customerRequestDTOMock.getPassword())).thenReturn("P123456");
        when(customerRepository.save(customerEntityMock)).thenReturn(customerEntityMock);
        when(modelMapper.map(customerEntityMock,CustomerResponseDTO.class)).thenReturn(customerResponseDTOMock);
        //act
        CustomerResponseDTO savedEntity=customerService.insertCustomer(customerRequestDTOMock);

        assertThat(savedEntity).isNotNull();
        assertThat(savedEntity.getCustomerNumber()).isEqualTo("C123");
        assertThat(customerEntityMock.getPassword()).isEqualTo("P123456");

        verify(customerRepository,times(1)).existsByUsername(customerRequestDTOMock.getUsername());
        verify(mapstructUtility,times(1)).toEntity(customerRequestDTOMock);
        verify(customerRepository,times(1)).save(customerCaptor.capture());

        CustomerEntity savedCustomer = customerCaptor.getValue();
        assertThat(savedCustomer.getUsername()).isEqualTo("suprith");
        assertThat(savedCustomer.getCustomerNumber()).isEqualTo("C123");
        assertThat(savedCustomer.getPassword()).isEqualTo("P123456");


        verify(passwordEncoder,times(1)).encode(customerRequestDTOMock.getPassword());
        verify(modelMapper,times(1)).map(customerEntityMock, CustomerResponseDTO.class);
    }

    @Test
    void updateCustomerDetails() {
    }

    @Test
    void deleteCustomerById() {
    }
}