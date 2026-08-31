package com.packge.manager.tosam.br.api_management_deliverieso.service;

import com.packge.manager.tosam.br.api_management_deliverieso.domain.Address;
import com.packge.manager.tosam.br.api_management_deliverieso.domain.Customer;
import com.packge.manager.tosam.br.api_management_deliverieso.exceptions.OperationNotPermitted;
import com.packge.manager.tosam.br.api_management_deliverieso.repository.AddressRepository;
import com.packge.manager.tosam.br.api_management_deliverieso.repository.CustomerRepository;
import com.packge.manager.tosam.br.api_management_deliverieso.repository.OrdersRepository;
import com.packge.manager.tosam.br.api_management_deliverieso.validations.CustomerValidation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerValidation customerValidation;

    @Mock
    private OrdersRepository ordersRepository;

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void delete_WhenHasOrders_ShouldThrowException() {
        UUID customerId = UUID.randomUUID();
        when(ordersRepository.existsByCustomerId(customerId)).thenReturn(true);

        assertThrows(OperationNotPermitted.class, () -> customerService.Delete(customerId));

        verify(ordersRepository).existsByCustomerId(customerId);
        verifyNoInteractions(addressRepository);
        verify(customerRepository, never()).deleteById(any());
    }

    @Test
    void delete_WhenNoOrdersAndCustomerExists_ShouldDeleteAddressAndCustomer() {
        UUID customerId = UUID.randomUUID();
        Customer customer = new Customer();
        customer.setId(customerId);
        Address address = new Address();
        customer.setAddress(address);

        when(ordersRepository.existsByCustomerId(customerId)).thenReturn(false);
        when(customerRepository.findByIdWithAddress(customerId)).thenReturn(Optional.of(customer));

        customerService.Delete(customerId);

        verify(ordersRepository).existsByCustomerId(customerId);
        verify(customerRepository).findByIdWithAddress(customerId);
        verify(addressRepository).delete(address);
        verify(customerRepository).deleteById(customerId);
    }

    @Test
    void delete_WhenCustomerHasNoAddress_ShouldOnlyDeleteCustomer() {
        UUID customerId = UUID.randomUUID();
        Customer customer = new Customer();
        customer.setId(customerId);
        customer.setAddress(null);

        when(ordersRepository.existsByCustomerId(customerId)).thenReturn(false);
        when(customerRepository.findByIdWithAddress(customerId)).thenReturn(Optional.of(customer));

        customerService.Delete(customerId);

        verify(customerRepository).findByIdWithAddress(customerId);
        verifyNoInteractions(addressRepository);
        verify(customerRepository).deleteById(customerId);
    }
}
