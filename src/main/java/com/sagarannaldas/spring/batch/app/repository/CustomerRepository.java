package com.sagarannaldas.spring.batch.app.repository;

import com.sagarannaldas.spring.batch.app.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
