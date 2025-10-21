package com.example.demo.view;

import com.example.demo.models.Curso;
import com.itextpdf.text.Document;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component("listar.pdf")
public class CursoPdfView extends AbstractITextPdfView {

    @Override
    protected void buildPdfDocument(Map<String, ?> model, Document document, PdfWriter writer,
                                   HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        @SuppressWarnings("unchecked")
        List<Curso> cursos = (List<Curso>) model.get("cursos");
        
        PdfPTable tabla = new PdfPTable(3);
        tabla.setWidths(new float[] {1, 3, 1});
        tabla.setSpacingBefore(20);
        
        PdfPCell cell = new PdfPCell(new Phrase("Listado de Cursos"));
        cell.setColspan(3);
        cell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
        cell.setPadding(10);
        tabla.addCell(cell);
        
        tabla.addCell("ID");
        tabla.addCell("Nombre");
        tabla.addCell("Créditos");
        
        for(Curso curso: cursos) {
            tabla.addCell(String.valueOf(curso.getId()));
            tabla.addCell(curso.getNombre());
            tabla.addCell(String.valueOf(curso.getCreditos()));
        }
        
        document.add(tabla);
    }
}