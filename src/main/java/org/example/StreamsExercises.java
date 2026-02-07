package org.example;

import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;

public class StreamsExercises {

    public static InputStream streamFromString() {
        String data = "Привет, мир!";

        return new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));
    }

    public static InputStream streamFromWebpage() throws URISyntaxException, IOException {
        return new URI("https://ya.ru").toURL().openStream();
    }

    public static InputStream fileInputStream() throws FileNotFoundException {
        return new FileInputStream("C:\\Users\\andrey\\ideaProjects\\IO Examples\\src\\main\\resources\\in.txt");
    }

    public static void readBytesSeparately(InputStream stream) throws IOException {
        try (stream) {
            int a;
            while ((a = stream.read()) != -1) {
                System.out.println(a);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws URISyntaxException, IOException {
        readBytesSeparately(streamFromWebpage());
    }
}
