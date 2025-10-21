package com.example.demo.aspect;

import com.example.demo.dao.AuditoriaDao;
import com.example.demo.models.Auditoria;
import com.example.demo.models.Curso;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;

@Aspect
@Component
public class LogginAspecto {

    @Autowired
    private AuditoriaDao auditoriaDao;

    @After("execution(* com.example.demo.services.CursoServiceImpl.save(..))")
    public void logAfterSave(JoinPoint joinPoint) {
        Curso curso = (Curso) joinPoint.getArgs()[0];
        String operacion = curso.getId() > 0 ? "ACTUALIZAR" : "CREAR";
        Auditoria auditoria = new Auditoria(operacion, "cursos", new Date(), 
                "Curso: " + curso.getNombre() + ", Créditos: " + curso.getCreditos());
        auditoriaDao.save(auditoria);
    }

    @After("execution(* com.example.demo.services.CursoServiceImpl.delete(..))")
    public void logAfterDelete(JoinPoint joinPoint) {
        Integer id = (Integer) joinPoint.getArgs()[0];
        Auditoria auditoria = new Auditoria("ELIMINAR", "cursos", new Date(), 
                "Curso con ID: " + id);
        auditoriaDao.save(auditoria);
    }
}