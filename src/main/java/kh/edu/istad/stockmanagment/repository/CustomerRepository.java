package kh.edu.istad.stockmanagment.repository;

import kh.edu.istad.stockmanagment.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository
    extends JpaRepository<Customer, UUID> {
}
