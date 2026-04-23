package com.minimarket.msproveedores.service.impl;


import com.minimarket.msproveedores.entity.Proveedor;
import com.minimarket.msproveedores.repository.ProveedorRepository;
import com.minimarket.msproveedores.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProveedorServiceImpl implements ProveedorService {
    @Autowired
    private ProveedorRepository repository;

    @Override
    public List<Proveedor> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Proveedor> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Proveedor guardar(Proveedor proveedor) {
        return repository.save(proveedor);
    }

    @Override
    public Proveedor actualizar(Long id, Proveedor proveedorDetalles) {
        return repository.findById(id).map(proveedorExistente -> {
            proveedorExistente.setRuc(proveedorDetalles.getRuc());
            proveedorExistente.setRazonSocial(proveedorDetalles.getRazonSocial());
            proveedorExistente.setContacto(proveedorDetalles.getContacto());
            proveedorExistente.setTelefono(proveedorDetalles.getTelefono());
            return repository.save(proveedorExistente);
        }).orElseThrow(() -> new RuntimeException("Proveedor no encontrado con ID: " + id));
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}