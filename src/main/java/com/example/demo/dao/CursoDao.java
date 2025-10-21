package com.example.demo.dao;

import com.example.demo.models.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoDao extends CrudRepository<Curso, Integer> {
    // Hereda todos los métodos CRUD básicos de CrudRepository
}