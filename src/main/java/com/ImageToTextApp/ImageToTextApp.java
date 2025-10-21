package com.ImageToTextApp;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageToTextApp {
    private final String tessDataPath;
    private final String language;

    public ImageToTextApp(String tessDataPath, String language) throws IOException {
        this.tessDataPath = tessDataPath;
        this.language = language;
    }

    public String extractText(File imageFile) throws Exception {
        BufferedImage img = ImageIO.read(imageFile);
        if (img == null) {
            throw new IllegalArgumentException("Invalid Image : " + imageFile.getName());
        }
        ITesseract tesseract = new Tesseract();
        tesseract.setDatapath(tessDataPath);
        tesseract.setLanguage(language);

        try {
            return tesseract.doOCR(imageFile);
        } catch (TesseractException ex) {
            throw new RuntimeException(ex + imageFile.getName());
        }
    }
}

