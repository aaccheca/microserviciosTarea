package com.example.proveedor.service;

import com.example.proveedor.dto.ProveedorCreateDTO;
import com.example.proveedor.dto.ProveedorDTO;
import com.example.proveedor.dto.ProveedorPatchDTO;
import com.example.proveedor.dto.ProveedorUpdateDTO;
import com.example.proveedor.entity.Proveedor;
import com.example.proveedor.exception.ResourceNotFoundException;
import com.example.proveedor.repository.ProveedorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository repository;
    private final ModelMapper modelMapper;

    public ProveedorServiceImpl(ProveedorRepository repository, ModelMapper modelMapper) {
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProveedorDTO> getAllProveedores(Pageable pageable) {
        return repository.findAll(pageable)
                .map(proveedor -> modelMapper.map(proveedor, ProveedorDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProveedorDTO> searchByRazonSocial(String razonSocial, Pageable pageable) {
        return repository.findByRazonSocialContainingIgnoreCase(razonSocial, pageable)
                .map(proveedor -> modelMapper.map(proveedor, ProveedorDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public ProveedorDTO getProveedorById(Long id) {
        Proveedor proveedor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con id: " + id));
        return modelMapper.map(proveedor, ProveedorDTO.class);
    }

    @Override
    @Transactional
    public ProveedorDTO createProveedor(ProveedorCreateDTO createDTO) {
        if (repository.existsByRuc(createDTO.getRuc())) {
            throw new IllegalArgumentException("Ya existe un proveedor con el RUC especificado.");
        }
        Proveedor proveedor = modelMapper.map(createDTO, Proveedor.class);
        Proveedor savedProveedor = repository.save(proveedor);
        return modelMapper.map(savedProveedor, ProveedorDTO.class);
    }

    @Override
    @Transactional
    public ProveedorDTO updateProveedor(Long id, ProveedorUpdateDTO updateDTO) {
        Proveedor proveedor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con id: " + id));
        
        modelMapper.map(updateDTO, proveedor);
        Proveedor updatedProveedor = repository.save(proveedor);
        return modelMapper.map(updatedProveedor, ProveedorDTO.class);
    }

    @Override
    @Transactional
    public ProveedorDTO patchProveedor(Long id, ProveedorPatchDTO patchDTO) {
        Proveedor proveedor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con id: " + id));

        if (patchDTO.getRazonSocial() != null) proveedor.setRazonSocial(patchDTO.getRazonSocial());
        if (patchDTO.getEmail() != null) proveedor.setEmail(patchDTO.getEmail());
        if (patchDTO.getTelefono() != null) proveedor.setTelefono(patchDTO.getTelefono());
        if (patchDTO.getDireccion() != null) proveedor.setDireccion(patchDTO.getDireccion());

        Proveedor updatedProveedor = repository.save(proveedor);
        return modelMapper.map(updatedProveedor, ProveedorDTO.class);
    }

    @Override
    @Transactional
    public void deleteProveedor(Long id) {
        Proveedor proveedor = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con id: " + id));
        repository.delete(proveedor);
    }
}
