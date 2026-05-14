/**
 * @autor igorogadyarov
 * created 08.05.2026
 */
package home_work_input_output_stream.task2;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Допустим есть txt файл с номерами документов. Номером документа является строка,
 * состоящая из букв и цифр(без служебных символов). Пусть этот файл содержит каждый
 * номер документа с новой строки и в строке никакой другой информации, только номер
 * документа. Валидный номер документа должен иметь длину 15 символов и начинаться с
 * последовательности docnum(далее любая последовательность букв/цифр) или
 * contract(далее любая последовательность букв/цифр). Написать программу для чтения
 * информации из входного файла - путь к входному файлу должен задаваться через
 * консоль. Программа должна проверять номера документов на валидность. Валидные
 * номера документов следует записать в один файл-отчет. Невалидные номера документов
 * следует записать в другой файл-отчет, но после номеров документов следует добавить
 * информацию о том, почему этот документ не валиден.
 */

public class CheckDocnumAndContract {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите относительный или абсолютный путь к файлу : ");
            String filePathString = scanner.nextLine();
            Path path = Paths.get(filePathString);
            ArrayList<String> arrayListValid = new ArrayList<>();
            ArrayList<String> arrayListInvalid = new ArrayList<>();
            if (Files.exists(path) && !Files.isDirectory(path)) {
                System.out.println("--- Содержимое файла ---");
                List<String> arrayListDoc = new ArrayList<>(Files.readAllLines(path));
                for (String s : arrayListDoc) {
                    if (s.startsWith("docnum") || s.startsWith("contract")) {
                        if (s.matches("^[a-zA-Z0-9]+$")) {
                            arrayListValid.add(s);
                        } else {
                            arrayListInvalid.add(s + " Валидный номер документа должен иметь длину 15 символов");
                        }
                    } else {
                        arrayListInvalid.add(s + " валидный номер документа должна начинаться с последовательности docnum или contract");
                    }
                }
                Path pathValid = Paths.get("/Users/igorogadyarov/Desktop/Java-HomeWork" +
                        "-TMS/Java-HomeWork_TMS/src/home_work_input_output_stream/task2/Valid report file");
                Files.write(pathValid, arrayListValid);
                Path pathInvalid = Paths.get("/Users/igorogadyarov/Desktop/Java-HomeWork-TMS" +
                        "/Java-HomeWork_TMS/src/home_work_input_output_stream/task2/Invalid report file");
                Files.write(pathInvalid, arrayListInvalid);
                System.out.println("--- Конец файла ---");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
