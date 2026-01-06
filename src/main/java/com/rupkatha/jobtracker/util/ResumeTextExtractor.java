package com.rupkatha.jobtracker.util;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public class ResumeTextExtractor {

    public static String extractText(MultipartFile file) {
        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new RuntimeException("Invalid file");
        }

        try (InputStream is = file.getInputStream()) {

            if (filename.endsWith(".pdf")) {
                PDDocument document = PDDocument.load(is);
                PDFTextStripper stripper = new PDFTextStripper();
                String text = stripper.getText(document);
                document.close();
                return text;

            } else if (filename.endsWith(".docx")) {
                XWPFDocument document = new XWPFDocument(is);
                XWPFWordExtractor extractor = new XWPFWordExtractor(document);
                return extractor.getText();

            } else {
                throw new RuntimeException("Unsupported file type");
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to extract resume text", e);
        }
    }
}
