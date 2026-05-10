package com.example.proveedor.service;

import com.example.proveedor.dto.ProveedorCreateDTO;
import com.example.proveedor.dto.ProveedorDTO;
import com.example.proveedor.dto.ProveedorPatchDTO;
import com.example.proveedor.dto.ProveedorUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProveedorService {
    Page<ProveedorDTO> getAllProveedores(Pageable pageable);
    Page<ProveedorDTO> searchByRazonSocial(String razonSocial, Pageable pageable);
    ProveedorDTO getProveedorById(Long id);
    ProveedorDTO createProveedor(ProveedorCreateDTO createDTO);
    ProveedorDTO updateProveedor(Long id, ProveedorUpdateDTO updateDTO);
    ProveedorDTO patchProveedor(Long id, ProveedorPatchDTO patchDTO);
    void deleteProveedor(Long id);
}
