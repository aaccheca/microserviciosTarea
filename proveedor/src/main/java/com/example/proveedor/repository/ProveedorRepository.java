package com.example.proveedor.repository;

import com.example.proveedor.entity.Proveedor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    Page<Proveedor> findByRazonSocialContainingIgnoreCase(String razonSocial, Pageable pageable);
    boolean existsByRuc(String ruc);
}
