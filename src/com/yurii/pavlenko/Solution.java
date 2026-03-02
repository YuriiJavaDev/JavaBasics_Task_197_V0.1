package com.yurii.pavlenko;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Modern image downloader using stream piping.
 */
public class Solution {

    public static void main(String[] args) {
        // URL to be clean and valid
        String spec = "https://httpbin.org/image/jpeg";
        Path path = Path.of("image02.jpg");

        try {
            URL url = new URL(spec);

            // Open network stream and file stream simultaneously
            try (InputStream input = url.openStream();
                 OutputStream output = Files.newOutputStream(path)) {

                // Directly pipe input stream to output stream
                input.transferTo(output);

                System.out.println("Image successfully saved to " + path.getFileName());
            }
        } catch (IOException e) {
            System.out.println("File transfer failed: " + e.getMessage());
        }
    }
}