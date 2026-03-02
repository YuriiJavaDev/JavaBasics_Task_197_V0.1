# Streamlined Image Downloader (JavaBasics_Task_197_V0.1)

## 📖 Description
This project demonstrates the most modern and efficient way to transfer data between streams in Java. By using the `transferTo()` method, we can pipe data from a network `InputStream` directly into a file `OutputStream` without manual buffer management or intermediate byte arrays.

## 📋 Requirements Compliance
- **Source**: Download from `https://httpbin.org/image/jpeg`.
- **Target**: Save as `image02.jpg`.
- **Connection**: Use `URL.openStream()`.
- **Output**: Create file stream using `Files.newOutputStream()`.
- **Transfer**: Implement `transferTo()` for zero-manual-loop copying.
- **Goal**: Master high-level stream piping in Java 9+.

## 🚀 Architectural Stack
- Java 11+ (NIO.2 and Stream API)

## 🏗️ Implementation Details
The `transferTo(OutputStream)` method is a powerful addition to the `InputStream` class. It reads all bytes from the input stream and writes them to the output stream in the order they are read. Combined with `try-with-resources`, it ensures that both the network connection and the file handle are closed automatically and safely.

## 📋 Expected result
A file named `image02.jpg` is created in the working directory, containing a valid JPEG image downloaded from the server.

```text
Image successfully saved to image02.jpg
```

## 💻 Code Example

Project Structure:

    ├── image02.jpg
    └── src src/com/yurii/pavlenko/
                            └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {

    public static void main(String[] args) {

        String spec = "https://httpbin.org/image/jpeg";
        Path path = Path.of("image02.jpg");

        try {
            URL url = new URL(spec);

            try (InputStream input = url.openStream();
                OutputStream output = Files.newOutputStream(path)) {
                input.transferTo(output);
                System.out.println("Image successfully saved to " + path.getFileName());
            }
        } catch (IOException e) {
            System.out.println("File transfer failed: " + e.getMessage());
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
