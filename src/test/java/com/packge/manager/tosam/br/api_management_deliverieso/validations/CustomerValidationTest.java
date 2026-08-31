package com.packge.manager.tosam.br.api_management_deliverieso.validations;

import com.packge.manager.tosam.br.api_management_deliverieso.domain.Customer;
import com.packge.manager.tosam.br.api_management_deliverieso.exceptions.DuplicateRecordException;
import com.packge.manager.tosam.br.api_management_deliverieso.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerValidationTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerValidation customerValidation;

    private Customer inputCustomer;
    private Customer existingCustomerSameId;
    private Customer existingCustomerDiffId;

    private final UUID id1 = UUID.randomUUID();
    private final UUID id2 = UUID.randomUUID();

    @BeforeEach
    void setUp() {
        inputCustomer = new Customer();
        inputCustomer.setCpf("12345678900");

        existingCustomerSameId = new Customer();
        existingCustomerSameId.setId(id1);
        existingCustomerSameId.setCpf("12345678900");

        existingCustomerDiffId = new Customer();
        existingCustomerDiffId.setId(id2);
        existingCustomerDiffId.setCpf("12345678900");
    }

    @Test
    void testNewCustomer_NoDuplicate_ValidationPasses() {
        inputCustomer.setId(null);
        when(customerRepository.findByCpf("12345678900")).thenReturn(Optional.empty());

        assertDoesNotThrow(() -> customerValidation.validate(inputCustomer));
    }

    @Test
    void testNewCustomer_DuplicateCpf_ThrowsException() {
        inputCustomer.setId(null);
        when(customerRepository.findByCpf("12345678900")).thenReturn(Optional.of(existingCustomerSameId));

        assertThrows(DuplicateRecordException.class, () -> customerValidation.validate(inputCustomer));
    }

    @Test
    void testExistingCustomer_SameId_ValidationPasses() {
        inputCustomer.setId(id1);
        when(customerRepository.findByCpf("12345678900")).thenReturn(Optional.of(existingCustomerSameId));

        assertDoesNotThrow(() -> customerValidation.validate(inputCustomer));
    }

    @Test
    void testExistingCustomer_DifferentId_ThrowsException() {
        inputCustomer.setId(id1);
        when(customerRepository.findByCpf("12345678900")).thenReturn(Optional.of(existingCustomerDiffId));

        assertThrows(DuplicateRecordException.class, () -> customerValidation.validate(inputCustomer));
    }

    @Test
    void benchmarkValidation() {
        inputCustomer.setId(id1);
        Optional<Customer> foundOptional = Optional.of(existingCustomerSameId);

        CustomerRepository stubRepo = new StubCustomerRepository(foundOptional);
        CustomerValidation validation = new CustomerValidation();
        ReflectionTestUtils.setField(validation, "customerRepository", stubRepo);

        // Warmup
        for (int i = 0; i < 1_000_000; i++) {
            validation.validate(inputCustomer);
        }

        // Benchmark
        int iterations = 10_000_000;
        long startTime = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            validation.validate(inputCustomer);
        }
        long endTime = System.nanoTime();

        long durationMs = (endTime - startTime) / 1_000_000;
        System.out.println("BENCHMARK_RESULT: executed " + iterations + " iterations in " + durationMs + " ms");
    }

    private static class StubCustomerRepository implements CustomerRepository {
        private final Optional<Customer> returnVal;

        public StubCustomerRepository(Optional<Customer> returnVal) {
            this.returnVal = returnVal;
        }

        @Override
        public Optional<Customer> findByCpf(String cpf) {
            return returnVal;
        }

        @Override public void flush() {}
        @Override public <S extends Customer> S saveAndFlush(S entity) { return null; }
        @Override public <S extends Customer> List<S> saveAllAndFlush(Iterable<S> entities) { return null; }
        @Override public void deleteAllInBatch(Iterable<Customer> entities) {}
        @Override public void deleteAllByIdInBatch(Iterable<UUID> uuids) {}
        @Override public void deleteAllInBatch() {}
        @Override public Customer getOne(UUID uuid) { return null; }
        @Override public Customer getById(UUID uuid) { return null; }
        @Override public Customer getReferenceById(UUID uuid) { return null; }
        @Override public <S extends Customer> List<S> findAll(Example<S> example) { return null; }
        @Override public <S extends Customer> List<S> findAll(Example<S> example, Sort sort) { return null; }
        @Override public <S extends Customer> List<S> saveAll(Iterable<S> entities) { return null; }
        @Override public List<Customer> findAll() { return null; }
        @Override public List<Customer> findAllById(Iterable<UUID> uuids) { return null; }
        @Override public <S extends Customer> S save(S entity) { return null; }
        @Override public Optional<Customer> findById(UUID uuid) { return null; }
        @Override public boolean existsById(UUID uuid) { return false; }
        @Override public long count() { return 0; }
        @Override public void deleteById(UUID uuid) {}
        @Override public void delete(Customer entity) {}
        @Override public void deleteAllById(Iterable<? extends UUID> uuids) {}
        @Override public void deleteAll(Iterable<? extends Customer> entities) {}
        @Override public void deleteAll() {}
        @Override public List<Customer> findAll(Sort sort) { return null; }
        @Override public Page<Customer> findAll(Pageable pageable) { return null; }
        @Override public <S extends Customer> Optional<S> findOne(Example<S> example) { return null; }
        @Override public <S extends Customer> Page<S> findAll(Example<S> example, Pageable pageable) { return null; }
        @Override public <S extends Customer> long count(Example<S> example) { return 0; }
        @Override public <S extends Customer> boolean exists(Example<S> example) { return false; }
        @Override public <S extends Customer, R> R findBy(Example<S> example, java.util.function.Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) { return null; }
    }
}
