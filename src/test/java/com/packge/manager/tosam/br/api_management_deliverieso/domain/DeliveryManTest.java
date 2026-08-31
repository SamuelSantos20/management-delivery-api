package com.packge.manager.tosam.br.api_management_deliverieso.domain;


import com.packge.manager.tosam.br.api_management_deliverieso.service.DeliveryManService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class DeliveryManTest {

    @Autowired
    private  DeliveryManService deliveryManService;

    @Test
     void saveTest() {

         DeliveryMan deliveryMan = new DeliveryMan();

         deliveryMan.setName("Samuel Santos Miranda ");
         deliveryMan.setStatusDeliveryMan(StatusDeliveryMan.ACTIVE);
         deliveryMan.setCpf("17246724796");
         deliveryMan.setTelephone("21978954224");

         deliveryManService.save(deliveryMan);


    }

    @Test
    void GetDetailsTest(){
        DeliveryMan dm = new DeliveryMan();
        dm.setName("Test DeliveryMan Get");
        dm.setStatusDeliveryMan(StatusDeliveryMan.ACTIVE);
        dm.setCpf("11111111111");
        dm.setTelephone("21911111111");
        deliveryManService.save(dm);

        var delivery = deliveryManService.GetDetails(dm.getId());

        List<DeliveryMan> deliveryMEN = new ArrayList<>();

        deliveryMEN.add(delivery.get());

        deliveryMEN.forEach(System.out::println);

    }

    @Test
    void UpdateTest(){
        DeliveryMan dm = new DeliveryMan();
        dm.setName("Test DeliveryMan Update");
        dm.setStatusDeliveryMan(StatusDeliveryMan.ACTIVE);
        dm.setCpf("22222222222");
        dm.setTelephone("21922222222");
        deliveryManService.save(dm);

        var delivery = deliveryManService.GetDetails(dm.getId());

        delivery.get().setStatusDeliveryMan(StatusDeliveryMan.INACTIVE);

        deliveryManService.save(delivery.get());

    }





}