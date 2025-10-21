package com.example.demo.dao;

import com.example.demo.models.Auditoria;
import org.springframework.data.repository.CrudRepository;

public interface AuditoriaDao extends CrudRepository<Auditoria, Long> {
    // Hereda todos los métodos CRUD básicos de CrudRepository
}