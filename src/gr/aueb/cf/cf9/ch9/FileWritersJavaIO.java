package gr.aueb.cf.cf9.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileWritersJavaIO {

    public static void main(String[] args) {
        File file = new File("C:\\Users\\fivos\\Desktop\\tsakalos.txt");

        try {
            fileWriter(file.getAbsolutePath());
            bufferedWriter(file.getAbsolutePath());
            printStream(file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("File not created");
            return;
        }

        System.out.println("File successfully created");
    }

    public static void fileWriter(String file) throws IOException {
        try (FileWriter fw = new FileWriter(file, StandardCharsets.UTF_8, true)) {
            fw.write("Hello World (FileWriter)");
            fw.write(System.lineSeparator());
        }
    }

    public static void bufferedWriter(String file) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            bw.write("Hello World (BufferedWriter)");
            bw.newLine();
        }
    }

    public static void printStream(String file) throws IOException {
        try (PrintStream ps = new PrintStream(new FileOutputStream(file, true), true, StandardCharsets.UTF_8)) {
            ps.println("Hello World (PrintStream)");
        }
    }
}
