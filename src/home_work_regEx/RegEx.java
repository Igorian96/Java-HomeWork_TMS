/**
 * @autor igorogadyarov
 * created 05.05.2026
 */
package home_work_regEx;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegEx {
    public static void main(String[] args) {
        try {

            task2();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Вывести в консоль из строки которую пользователь вводит с клавиатуры все
     * аббревиатуры. Аббревиатурой будем считать слово от 2 до 6 символов, состоящее
     * только из прописных букв, без чисел.
     */
    public static void task1() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите текст: ");
        String input = scanner.nextLine();
        Pattern pattern = Pattern.compile("\\b\\p{Lu}{2,6}\\b");
        Matcher matcher = pattern.matcher(input);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
        scanner.close();
    }

    /**
     * Программа на вход получает произвольный текст. В этом тексте может быть номер
     * документа(один или несколько), емейл и номер телефона. Номер документа в формате:
     * xxxx-xxxx-xx, где x - это любая цифра; номер телефона в формате: +(xx)xxxxxxx. Документ
     * может содержать не всю информацию, т.е. например, может не содержать номер
     * телефона, или другое. Необходимо найти эту информацию и вывести в консоль в
     * формате:
     * email: teachmeskills@gmail.com
     * document number: 1423-1512-51
     * и т.д
     */
    public static void task2() throws IOException {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            FileInputStream fileInputStream = new FileInputStream("src/home_work_regEx/Txt_email_doсuments");
            int i = -1;
            while ((i = fileInputStream.read()) != -1) {
                stringBuffer.append((char) i);
            }
            String text = stringBuffer.toString();

            extract(text, "[\\w.-]+@[\\w.-]+\\.[a-z]{2,}", "email: ");

            extract(text, "\\d{4}-\\d{4}-\\d{2}", "document number: ");

            extract(text, "\\+\\(\\d{2}\\)\\d{7}", "phone number: ");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static void extract(String text, String regex, String label) {
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            System.out.println(label + matcher.group());
        }
    }
}
