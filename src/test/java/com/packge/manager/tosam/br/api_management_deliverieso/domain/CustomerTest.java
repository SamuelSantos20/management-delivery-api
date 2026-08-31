package com.packge.manager.tosam.br.api_management_deliverieso.domain;

import com.packge.manager.tosam.br.api_management_deliverieso.dto.CustomerDTO;
import com.packge.manager.tosam.br.api_management_deliverieso.mappers.CustomerMapper;
import com.packge.manager.tosam.br.api_management_deliverieso.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class CustomerTest {

    @Autowired
    CustomerService customerService;

    @Autowired
    private CustomerMapper customerMapper;

    @Test
    void saveTest() {

        Customer customer = new Customer();

        customer.setName("Fabricio Bruno");
        customer.setCpf("17246724796");
        customer.setTelephone("21978954224");

        Address address = new Address();

        List<Customer> customers = new ArrayList<>();

        customers.add(customer);

        address.setCity("Nova York");
        address.setComplement("US");
        address.setStreet("street 1");
        address.setNeighborhood("Brooklin");
        address.setCustomers(customers);
        address.setAddressType(AddressType.CUSTOMER_LOCATION);
        address.setNumber(123);



        customer.setAddress(address);

        customerService.save(customer);


    }

    @Test
    void GetDetailsTest() {
        Customer customer = createDummyCustomer("11122233344", "21999999999");
        customerService.save(customer);

        Optional<Customer> found = customerService.GetDetails(customer.getId());

        var dto = customerMapper.toDTO(found.get());

        List<CustomerDTO> customerDTOS = new ArrayList<>();
        customerDTOS.add(dto);

        customerDTOS.forEach(System.out::println);
    }


    @Test
    void UpdateTest() {
        Customer customer = createDummyCustomer("22233344455", "21888888888");
        customerService.save(customer);

        Optional<Customer> customerOpt = customerService.GetDetails(customer.getId());

        Address address = customerOpt.get().getAddress();

        address.setCity("Nova Iguaçu");

        customerOpt.get().setAddress(address);

        customerService.save(customerOpt.get());
    }

    @Test
    void Delete() {
        Customer customer = createDummyCustomer("33344455566", "21777777777");
        customerService.save(customer);

        customerService.Delete(customer.getId());
    }

    private Customer createDummyCustomer(String cpf, String tel) {
        Customer customer = new Customer();
        customer.setName("Fabricio Bruno");
        customer.setCpf(cpf);
        customer.setTelephone(tel);

        Address address = new Address();
        address.setCity("Nova York");
        address.setComplement("US");
        address.setStreet("street 1");
        address.setNeighborhood("Brooklin");
        address.setAddressType(AddressType.CUSTOMER_LOCATION);
        address.setNumber(123);

        customer.setAddress(address);
        return customer;
    }


}