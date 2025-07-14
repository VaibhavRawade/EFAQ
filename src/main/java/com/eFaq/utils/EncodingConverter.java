package com.eFaq.utils;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class EncodingConverter {

    public static void convertEncoding(String inputFilePath, String outputFilePath) {
        Charset inputCharset = Charset.forName("Shift_JIS");
        Charset outputCharset = StandardCharsets.UTF_8;

        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(inputFilePath), inputCharset));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFilePath), outputCharset))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Encoding conversion completed successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error during encoding conversion.");
        }
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java EncodingConverter <inputFilePath> <outputFilePath>");
            System.exit(1);
        }

        String inputFilePath = args[0];
        String outputFilePath = args[1];

        convertEncoding(inputFilePath, outputFilePath);
    }
}
