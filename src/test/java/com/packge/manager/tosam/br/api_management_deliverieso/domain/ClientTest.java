package com.packge.manager.tosam.br.api_management_deliverieso.domain;

import com.packge.manager.tosam.br.api_management_deliverieso.service.ClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class ClientTest {

    @Autowired
    private ClientService clientService;

    @Test
    void GetClientId() {
        Client c = new Client();
        c.setClientId("client1");
        c.setClientSecrete("secret1");
        c.setRedirectURI("http://localhost:8080");
        c.setScope("read");
        clientService.save(c);

        Optional<Client> client = clientService.GetByClientId("client1");
        assertTrue(client.isPresent());
        System.out.println(client.get());
    }

}