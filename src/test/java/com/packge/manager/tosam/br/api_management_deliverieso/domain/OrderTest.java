package com.packge.manager.tosam.br.api_management_deliverieso.domain;

import com.packge.manager.tosam.br.api_management_deliverieso.service.CustomerService;
import com.packge.manager.tosam.br.api_management_deliverieso.service.OrdersService;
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
class OrderTest {

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private CustomerService customerService;

    @Test
    void saveTest(){
        Customer customer = createCustomer("55566677788", "21955555555");
        customerService.save(customer);

        Orders orders = new Orders();
        Address address = new Address();
        address.setCity("Nova York");
        address.setComplement("Casa 1");
        address.setStreet("street 2");
        address.setNeighborhood("California");
        address.setNumber(123);
        address.setAddressType(AddressType.DELIVERY_ORIGIN);

        orders.setCustomer(customer);
        orders.setWeight(7.0);
        orders.setOrderStatus(OrderStatus.IN_ROAD);
        orders.setOrigin(address);

        ordersService.save(orders);
    }

    @Test
    void GetDetailsTest(){
        Customer customer = createCustomer("66677788899", "21966666666");
        customerService.save(customer);

        Orders orders = createOrder(customer);
        ordersService.save(orders);

        Optional<Orders> found = ordersService.GetDetails(orders.getId());

        List<Orders> ordersList = new ArrayList<>();
        ordersList.add(found.get());
        ordersList.forEach(System.out::println);
    }

    @Test
    void Update(){
        Customer customer = createCustomer("77788899900", "21977777777");
        customerService.save(customer);

        Orders orders = createOrder(customer);
        ordersService.save(orders);

        Optional<Orders> ordersOptional = ordersService.GetDetails(orders.getId());

        Address address = ordersOptional.get().getOrigin();
        address.setCity("Boston");

        Orders ord = ordersOptional.get();
        ord.setOrderStatus(OrderStatus.DELIVERED);
        ord.setOrigin(address);

        ordersService.Update(ord);
    }

    @Test
    void DeleteTest(){
        Customer customer = createCustomer("88899900011", "21988888888");
        customerService.save(customer);

        Orders orders = createOrder(customer);
        ordersService.save(orders);

        ordersService.Delete(orders.getId());
    }

    private Customer createCustomer(String cpf, String tel) {
        Customer customer = new Customer();
        customer.setName("Order Customer");
        customer.setCpf(cpf);
        customer.setTelephone(tel);

        Address address = new Address();
        address.setCity("City");
        address.setComplement("Comp");
        address.setStreet("Street");
        address.setNeighborhood("Neigh");
        address.setAddressType(AddressType.CUSTOMER_LOCATION);
        address.setNumber(100);

        customer.setAddress(address);
        return customer;
    }

    private Orders createOrder(Customer customer) {
        Orders orders = new Orders();
        Address address = new Address();
        address.setCity("Nova York");
        address.setComplement("Casa 1");
        address.setStreet("street 2");
        address.setNeighborhood("California");
        address.setNumber(123);
        address.setAddressType(AddressType.DELIVERY_ORIGIN);

        orders.setCustomer(customer);
        orders.setWeight(7.0);
        orders.setOrderStatus(OrderStatus.IN_ROAD);
        orders.setOrigin(address);
        return orders;
    }




}