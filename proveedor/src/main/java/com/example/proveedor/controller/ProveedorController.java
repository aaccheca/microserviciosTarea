package com.example.proveedor.controller;

import com.example.proveedor.dto.ProveedorCreateDTO;
import com.example.proveedor.dto.ProveedorDTO;
import com.example.proveedor.dto.ProveedorPatchDTO;
import com.example.proveedor.dto.ProveedorUpdateDTO;
import com.example.proveedor.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    private final ProveedorService service;

    public ProveedorController(ProveedorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<ProveedorDTO>> getAll(Pageable pageable) {
        return ResponseEntity.ok(service.getAllProveedores(pageable));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProveedorDTO>> search(
            @RequestParam String razonSocial, 
            Pageable pageable) {
        return ResponseEntity.ok(service.searchByRazonSocial(razonSocial, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProveedorById(id));
    }

    @PostMapping
    public ResponseEntity<ProveedorDTO> create(@Valid @RequestBody ProveedorCreateDTO createDTO) {
        ProveedorDTO created = service.createProveedor(createDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProveedorDTO> update(
            @PathVariable Long id, 
            @Valid @RequestBody ProveedorUpdateDTO updateDTO) {
        return ResponseEntity.ok(service.updateProveedor(id, updateDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProveedorDTO> patch(
            @PathVariable Long id, 
            @RequestBody ProveedorPatchDTO patchDTO) {
        return ResponseEntity.ok(service.patchProveedor(id, patchDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteProveedor(id);
        return ResponseEntity.noContent().build();
    }
}
