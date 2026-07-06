package com.testangola.testangola.service;

import com.testangola.testangola.models.ClientDepartment;
import com.testangola.testangola.repository.ClientDepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientDepartmentService {

    private final ClientDepartmentRepository clientDepartmentRepository;

    public ClientDepartmentService(ClientDepartmentRepository clientDepartmentRepository) {
        this.clientDepartmentRepository = clientDepartmentRepository;
    }

    public List<ClientDepartment> findAll() {
        return clientDepartmentRepository.findAll();
    }

    public List<ClientDepartment> findByClientId(Long clientId) {
        return clientDepartmentRepository.findByClientId(clientId);
    }

    public Optional<ClientDepartment> findById(Long id) {
        return clientDepartmentRepository.findById(id);
    }

    public ClientDepartment save(ClientDepartment clientDepartment) {
        return clientDepartmentRepository.save(clientDepartment);
    }

    public void deleteById(Long id) {
        clientDepartmentRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return clientDepartmentRepository.existsById(id);
    }
}
