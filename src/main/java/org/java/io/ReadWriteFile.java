package org.java.io;

import java.io.*;

public class ReadWriteFile {

    public static void main(String[] args) {
        //copyFile(false);
        copyBinaryFile(true);
    }

    public static void copyFile(boolean buffering) {

        File read = new File("C:\\Users\\Marko\\Desktop\\Crear_contenido.txt") ;
        File write = new File("C:\\Users\\Marko\\Desktop\\Crear_contenido_copy.txt");

        try(var rdr = new BufferedReader(new FileReader(read));
            var wtr = new BufferedWriter(new FileWriter(write))) {

            if (buffering) {
                // Using BufferedReader adn BufferedWriter
                String str = null;
                // readLine is specific to BufferedReader
                while ((str = rdr.readLine()) != null) {
                    wtr.write(str);
                    wtr.newLine();
                }
            } else {
                // no buffering i.e. read one byte at time; an int is used because Java uses -1 to signal
                // the end of the stream
                int b;
                while ((b = rdr.read()) != -1) {
                    wtr.write(b);
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void copyBinaryFile(boolean buffering) {

        File inputFile = new File("C:\\Users\\Marko\\Desktop\\java_img.jpg");
        File outputFile = new File("C:\\Users\\Marko\\Desktop\\java_img_copy.jpg");

        try (var bis = new BufferedInputStream(new FileInputStream(inputFile));
             var bos = new BufferedOutputStream(new FileOutputStream(outputFile))) {
            if (buffering) {
                var buffer =  new byte[1024];
                int numBytesRead = 0;
                while ((numBytesRead = bis.read(buffer)) > 0) {
                    // As the file is unlikely to be an exact multiple of 2024 bytes, 'numBytesRead' help us to write
                    // out exactly the number of extra bytes above that multiple
                    // e.g. 2058 = 1024 + 1024 + 10
                    // write(byte[], int, int) is in FileOutputStream and BufferedOutputStream
                    bos.write(buffer,0,numBytesRead);
                    bos.flush();
                }
            } else {
                // no buffering i.e. read one byte at a time; an int is used because Java uses -1 to signal the
                // end of the stream
                int read;
                while ((read = bis.read()) != -1) {
                    bos.write(read);
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
