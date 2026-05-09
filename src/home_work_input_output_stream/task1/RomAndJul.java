/**
 * @autor igorogadyarov
 * created 08.05.2026
 */
package home_work_input_output_stream.task1;

import java.io.*;

/**
 * В задании приложен файл Ромео и Джульетта на английском, вычитать его в приложении.
 * Проанализировать и записать в другой файл самое длинное слово.
 */
public class RomAndJul {
    public static void main(String[] args) {
        File readRAJ = new File("/Users/igorogadyarov/Desktop/Java-HomeWork-TMS/Java-HomeWork_TMS/src/home_work_input_output_stream/task1/Romeo and Juliet");
        File writeLongWord = new File("/Users/igorogadyarov/Desktop/Java-HomeWork-TMS/Java-HomeWork_TMS/src/home_work_input_output_stream/task1/Long Word");
        String longWord = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(readRAJ))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] words = line.split("[^a-zA-Z]+");
                for (String word : words) {
                    if (word.length() > longWord.length()) {
                        longWord = word;
                    }
                }
            }
            try (FileWriter writer = new FileWriter(writeLongWord)) {
                writer.write("Long word = " + longWord);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
