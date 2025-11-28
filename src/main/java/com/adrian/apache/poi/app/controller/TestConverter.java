package com.adrian.apache.poi.app.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import org.xhtmlrenderer.pdf.ITextRenderer;

import com.adrian.apache.poi.app.FileCreatorApplication;

public class TestConverter {
    private static final String PDF_SUFFIX = ".pdf";
    private static final Class<FileCreatorApplication> app = FileCreatorApplication.class;
    

    public static void generatePdfFromHtml(String htmlContent, String outputFilePath) {
        
        String path = "c:/java-files/";
        String fileName = outputFilePath + TestConverter.PDF_SUFFIX;
        String fullPath = path + fileName;
        try{
            System.out.println("[FILE PATH] - "+fullPath);
            File file = new File(path);
            file.mkdirs();
            file = new File(fullPath);
            file.createNewFile();
            OutputStream outputStream = new FileOutputStream(fullPath);
            
            ITextRenderer render = new ITextRenderer();
            render.setDocumentFromString(htmlContent, path);
            
            render.layout();
    
            render.createPDF(outputStream);
            System.out.println("[Document created] at path {"+fullPath+"}");
        }catch(IOException e){
            System.err.println("[ERROR] failed when creating the document");
            e.printStackTrace();
        }
    }

}
