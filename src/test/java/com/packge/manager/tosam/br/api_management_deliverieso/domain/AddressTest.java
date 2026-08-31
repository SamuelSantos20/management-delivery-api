package com.packge.manager.tosam.br.api_management_deliverieso.domain;

import com.packge.manager.tosam.br.api_management_deliverieso.service.AddressService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class AddressTest {

    @Autowired
    private AddressService addressService;

    @Test
    void Delete(){
        Address address = new Address();
        address.setCity("Test City");
        address.setStreet("Test Street");
        address.setNeighborhood("Test Neighborhood");
        address.setComplement("Test Complement");
        address.setNumber(100);
        address.setAddressType(AddressType.DELIVERY_ORIGIN);
        addressService.save(address);

        Optional<Address> addressOptional = addressService.GetDetails(address.getId());
        assertTrue(addressOptional.isPresent());

        addressService.Delete(addressOptional.get());
    }

}