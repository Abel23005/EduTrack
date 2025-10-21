package com.example.demo.view;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.web.servlet.View;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.util.Map;

/**
 * Clase base para vistas PDF usando iText 5.x
 */
public abstract class AbstractITextPdfView implements View {
    private String contentType = "application/pdf";

    public AbstractITextPdfView() {
    }

    @Override
    public String getContentType() {
        return contentType;
    }

    protected boolean generatesDownloadContent() {
        return true;
    }

    @Override
    public void render(Map<String, ?> model, HttpServletRequest request,
                      HttpServletResponse response) throws Exception {
        // IE workaround: write into byte array first.
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        // Apply preferences and build metadata.
        Document document = new Document(PageSize.A4);
        PdfWriter writer = PdfWriter.getInstance(document, baos);
        prepareWriter(model, writer, request);
        buildPdfMetadata(model, document, request);

        // Build PDF document.
        document.open();
        buildPdfDocument(model, document, writer, request, response);
        document.close();

        // Flush to HTTP response.
        writeToResponse(response, baos);
    }
    
    protected void writeToResponse(HttpServletResponse response, ByteArrayOutputStream baos) throws Exception {
        response.setContentLength(baos.size());
        response.setContentType(getContentType());
        
        if (generatesDownloadContent()) {
            response.setHeader("Content-Disposition", "attachment");
        }
        
        baos.writeTo(response.getOutputStream());
        response.getOutputStream().flush();
    }

    protected void prepareWriter(Map<String, ?> model, PdfWriter writer, HttpServletRequest request) throws DocumentException {
        writer.setViewerPreferences(getViewerPreferences());
    }

    protected int getViewerPreferences() {
        return PdfWriter.ALLOW_PRINTING | PdfWriter.PageLayoutSinglePage;
    }

    protected void buildPdfMetadata(Map<String, ?> model, Document document, HttpServletRequest request) {
    }

    protected abstract void buildPdfDocument(Map<String, ?> model, Document document, PdfWriter writer,
                                           HttpServletRequest request, HttpServletResponse response) throws Exception;
}