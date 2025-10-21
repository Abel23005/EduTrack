package com.example.demo.services;

import com.example.demo.models.Curso;
import java.util.List;

public interface CursoService {
    List<Curso> findAll();
    Curso findById(int id);
    void save(Curso curso);
    void delete(int id);
}