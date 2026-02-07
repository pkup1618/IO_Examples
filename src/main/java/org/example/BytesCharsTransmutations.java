package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class BytesCharsTransmutations {
    static InputStream bytesStream = new ByteArrayInputStream("Привет, мир!".getBytes(StandardCharsets.UTF_8));
    static Reader characterReader = new CharArrayReader("Привет, мир!".toCharArray());

    public static void main(String[] args) throws IOException {
        convertByteStreamToReader(bytesStream);
    }

    public static void convertByteStreamToReader(InputStream stream) throws IOException {
        InputStreamReader characterStream = new InputStreamReader(stream, StandardCharsets.UTF_8);
        readCharactersSeparately(characterStream);
    }

    public static void readCharactersSeparately(Reader reader) throws IOException {
        try (reader) {
            int c;
            while ((c = reader.read() ) != -1) {
                System.out.println((char) c);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public static void convertReaderToByteStream(Reader reader) {
        // todo no ready way without Apache IO ReaderInputStream
    }

    public static void readBytesSeparately(InputStream stream) throws IOException {
        try (stream) {
            int b;
            while ((b = stream.read()) != -1) {
                System.out.println(b);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
