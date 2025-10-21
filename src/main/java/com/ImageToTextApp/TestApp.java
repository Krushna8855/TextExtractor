package com.ImageToTextApp;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class TestApp {

    private static final String TESSDATA_PATH = "C:/Program Files/Tesseract-OCR/tessdata";
    private static final String LANGUAGE = "eng";
    private static final String IMAGE_FOLDER = "C:/Users/ACER/Desktop/Krushna/TextExtractor/Image";

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        ImageToTextApp imageToTextApp = new ImageToTextApp(TESSDATA_PATH, LANGUAGE);

        System.out.println("-------Image to Text Extractor--------");

        while (true) {
            System.out.println("\nPress 0 to exit or any other key to continue...");
            String choice = sc.nextLine().trim();
            if (choice.equals("0")) {
                System.out.println("Exiting...");
                break;
            }

            System.out.println("Enter image name : ");
            String imagePath = sc.nextLine().trim().toLowerCase();

            File folder = new File(IMAGE_FOLDER);
            if (!folder.exists() || !folder.isDirectory()) {
                System.out.println("File Does not exist : " + folder.getName());
                return;
            }

            List<File> matchedFiles = Arrays.stream(folder.listFiles())
                    .filter(File::isFile)
                    .filter(f -> f.getName().toLowerCase().startsWith(imagePath))
                    .filter(f -> f.getName().toLowerCase().matches("(?i).*\\.(jpg|jpeg|png|bmp|tif|tiff)$"))
                    .collect(Collectors.toList());

            if (matchedFiles.isEmpty()) {
                System.out.println("No matching image found : " + imagePath);
                continue;
            }

            matchedFiles.forEach(file1 -> {
                System.out.println("\n------------------------------");
                System.out.println("Processing : " + file1.getName());

                try {
                    String text = imageToTextApp.extractText(file1);
                    System.out.println("\nExtracted Text:\n" + text);

                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        }

    }
}
