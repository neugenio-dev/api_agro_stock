package br.com.agrostock.api.repository;

import br.com.agrostock.api.domain.store.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StoreRepository extends JpaRepository<Store, UUID> {
}

