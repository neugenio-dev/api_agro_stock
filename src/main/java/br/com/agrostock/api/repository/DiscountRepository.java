package br.com.agrostock.api.repository;

import br.com.agrostock.api.domain.discount.Discount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DiscountRepository extends JpaRepository<Discount, UUID> {
}
