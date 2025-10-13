package fileStream;

import java.io.*;
import tryCatch.CustomIOException;

public class FileIOProgram {

    public static void main(String[] args) {
        try {
            writeToFile();
            readFromFile();
        } catch (CustomIOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void writeToFile() throws CustomIOException {
        try {
            FileWriter writer = new FileWriter("src/fileStream/1.txt");
            writer.write("Это первая строка\n");
            writer.write("Это вторая строка\n");
            writer.write("Это третья строка\n");
            writer.close();

            System.out.println("Запись успешна");
        } catch (IOException e) {
            throw new CustomIOException("Ошибка при записи в файл", e);
        }
    }

    private static void readFromFile() throws CustomIOException {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("src/fileStream/1.txt"));
            String line;

            System.out.println("Содержимое файла:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
        } catch (IOException e) {
            throw new CustomIOException("Ошибка при чтении файла", e);
        }
    }
}