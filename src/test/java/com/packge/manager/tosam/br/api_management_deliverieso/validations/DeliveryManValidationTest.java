package com.packge.manager.tosam.br.api_management_deliverieso.validations;

import com.packge.manager.tosam.br.api_management_deliverieso.domain.DeliveryMan;
import com.packge.manager.tosam.br.api_management_deliverieso.exceptions.DuplicateRecordException;
import com.packge.manager.tosam.br.api_management_deliverieso.repository.DeliveryManRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeliveryManValidationTest {

    @Mock
    private DeliveryManRepository deliveryManRepository;

    @InjectMocks
    private DeliveryManValidation deliveryManValidation;

    private UUID id1;
    private UUID id2;
    private String cpf;

    @BeforeEach
    void setUp() {
        id1 = UUID.randomUUID();
        id2 = UUID.randomUUID();
        cpf = "12345678900";
    }

    @Test
    void validate_NewDeliveryMan_CpfNotFound_ShouldPass() {
        DeliveryMan newDm = new DeliveryMan();
        newDm.setCpf(cpf);

        when(deliveryManRepository.findByCpf(cpf)).thenReturn(Optional.empty());

        assertDoesNotThrow(() -> deliveryManValidation.validate(newDm));
    }

    @Test
    void validate_NewDeliveryMan_CpfAlreadyExists_ShouldThrowException() {
        DeliveryMan newDm = new DeliveryMan();
        newDm.setCpf(cpf);

        DeliveryMan existingDm = new DeliveryMan();
        existingDm.setId(id1);
        existingDm.setCpf(cpf);

        when(deliveryManRepository.findByCpf(cpf)).thenReturn(Optional.of(existingDm));

        assertThrows(DuplicateRecordException.class, () -> deliveryManValidation.validate(newDm));
    }

    @Test
    void validate_UpdateDeliveryMan_SameId_ShouldPass() {
        DeliveryMan dmToUpdate = new DeliveryMan();
        dmToUpdate.setId(id1);
        dmToUpdate.setCpf(cpf);

        DeliveryMan existingDm = new DeliveryMan();
        existingDm.setId(id1);
        existingDm.setCpf(cpf);

        when(deliveryManRepository.findByCpf(cpf)).thenReturn(Optional.of(existingDm));

        assertDoesNotThrow(() -> deliveryManValidation.validate(dmToUpdate));
    }

    @Test
    void validate_UpdateDeliveryMan_DifferentId_ShouldThrowException() {
        DeliveryMan dmToUpdate = new DeliveryMan();
        dmToUpdate.setId(id1);
        dmToUpdate.setCpf(cpf);

        DeliveryMan existingDm = new DeliveryMan();
        existingDm.setId(id2);
        existingDm.setCpf(cpf);

        when(deliveryManRepository.findByCpf(cpf)).thenReturn(Optional.of(existingDm));

        assertThrows(DuplicateRecordException.class, () -> deliveryManValidation.validate(dmToUpdate));
    }

    @Test
    void benchmarkDirectLogicComparison() {
        DeliveryMan dmToUpdate = new DeliveryMan();
        dmToUpdate.setId(id1);
        dmToUpdate.setCpf(cpf);

        DeliveryMan existingDm = new DeliveryMan();
        existingDm.setId(id1);
        existingDm.setCpf(cpf);

        Optional<DeliveryMan> existing = Optional.of(existingDm);

        int iterations = 10_000_000;

        // Warmup
        for (int i = 0; i < 100_000; i++) {
            boolean r1 = existing.map(DeliveryMan::getId).stream().anyMatch(id -> !id.equals(dmToUpdate.getId()));
            boolean r2 = existing.isPresent() && !dmToUpdate.getId().equals(existing.get().getId());
        }

        // Stream version benchmark
        long startStream = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            boolean r = existing.map(DeliveryMan::getId).stream().anyMatch(id -> !id.equals(dmToUpdate.getId()));
        }
        long streamTime = (System.nanoTime() - startStream) / 1_000_000;

        // Direct version benchmark
        long startDirect = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            boolean r = existing.isPresent() && !dmToUpdate.getId().equals(existing.get().getId());
        }
        long directTime = (System.nanoTime() - startDirect) / 1_000_000;

        System.out.println("Stream logic time for " + iterations + " iterations: " + streamTime + " ms");
        System.out.println("Direct logic time for " + iterations + " iterations: " + directTime + " ms");
    }
}
