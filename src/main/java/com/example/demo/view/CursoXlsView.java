package com.example.demo.view;

import com.example.demo.models.Curso;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.document.AbstractXlsView;

import java.util.List;
import java.util.Map;

@Component("listar.xlsx")
public class CursoXlsView extends AbstractXlsView {

    @Override
    protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
                                     HttpServletResponse response) throws Exception {
        
        response.setHeader("Content-Disposition", "attachment; filename=\"listado-cursos.xlsx\"");
        
        @SuppressWarnings("unchecked")
        List<Curso> cursos = (List<Curso>) model.get("cursos");
        
        Sheet sheet = workbook.createSheet("Cursos");
        
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombre");
        header.createCell(2).setCellValue("Créditos");
        
        int rowNum = 1;
        for(Curso curso: cursos) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(curso.getId());
            row.createCell(1).setCellValue(curso.getNombre());
            row.createCell(2).setCellValue(curso.getCreditos());
        }
    }
}