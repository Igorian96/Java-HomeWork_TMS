/**
 * @autor igorogadyarov
 * created 11.04.2026
 */
package home_work_string;

import java.util.*;


public class ClassString {
    /**
     * 1. Ввести 3 строки с консоли, найти самую короткую и самую длинную строки. Вывести
     * найденные строки и их длину.
     * 2. Ввести 3 строки с консоли. Упорядочить и вывести строки в порядке возрастания
     * значений их длины.
     * 3. Ввести 3 строки с консоли. Вывести на консоль те строки, длина которых меньше
     * средней, а также их длину
     * 4. Ввести 3 строки с консоли. Найти слово, состоящее только из различных символов.
     * Если таких слов несколько, найти первое из них.
     * 5. Вывести на консоль новую строку, которой задублирована каждая буква из
     * начальной строки. Например, "Hello" -> "HHeelllloo".
     */
    public static void main(String[] args) {
        ArrayList<String> listString = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
//        listString.add(scanner.next());
//        listString.add(scanner.next());
//        listString.add(scanner.next());
        listString.add("Igor Ogadyarov");
        listString.add("Sergey Osipovish");
        listString.add("Marina Trusov");
        listString.add("Trusove");
        listString.add("Trusoqqweve");


        ClassString classString = new ClassString();

        classString.task6();


    }

    /**
     * 1. Ввести 3 строки с консоли, найти самую короткую и самую длинную строки. Вывести
     * найденные строки и их длину.
     */
    public void task1(ArrayList<String> list) {
        String max = list.getFirst();
        String min = list.getFirst();
        for (String str : list) {
            if (max.length() < str.length()) max = str;
            else if (min.length() > str.length()) min = str;
        }
        System.out.println("Короткая строка = " + min + ", длинная срока = " + max);
    }

    /**
     * 2. Ввести 3 строки с консоли. Упорядочить и вывести строки в порядке возрастания
     * значений их длины
     */
    public void task2(ArrayList<String> list) {
        ArrayList<String> toSort = null;
        for (String str : list) {
            toSort = new ArrayList<>();
            for (String s : str.split("")) {
                toSort.add(s);
            }
            toSort.sort(null);
            StringBuilder sb = new StringBuilder();
            for (String s : toSort) {
                sb.append(s);
            }
            System.out.println(sb);
        }
    }

    /**
     * 3. Ввести 3 строки с консоли. Вывести на консоль те строки, длина которых меньше
     * средней, а также их длину.
     *
     * @param list
     */
    public void task3(ArrayList<String> list) {
        int lenght = 0;
        for (String str : list) {
            lenght += str.length();
        }
        lenght = lenght / list.size();
        for (String string : list) {
            if (string.length() < lenght) {
                System.out.println("Длина " + string + ". Строка " + string.length());
            }
        }
    }

    /**
     * 4. Ввести 3 строки с консоли. Найти слово, состоящее только из различных символов.
     * Если таких слов несколько, найти первое из них
     */
    public void task4(ArrayList<String> list) {
        String resultWord = null;

        // Обрабатываем каждую строку
        for (String line : list) {
            String[] words = line.split("[\\s.,!?]+");

            for (String word : words) {
                if (word.isEmpty()) continue;

                if (hasUniqueCharacters(word)) {
                    resultWord = word;
                    break;
                }
            }
            if (resultWord != null) break;
        }

        if (resultWord != null) {
            System.out.println("Первое слово с различными символами: " + resultWord);
        } else {
            System.out.println("Таких слов не найдено.");
        }
    }

    public static boolean hasUniqueCharacters(String word) {
        Set<Character> charSet = new HashSet<>();
        for (char c : word.toCharArray()) {
            if (!charSet.add(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Вывести на консоль новую строку, которой задублирована каждая буква из
     * начальной строки. Например, "Hello" -> "HHeelllloo".
     */
    public void task5(ArrayList<String> list) {
        StringBuilder doubled = new StringBuilder();

        // Проходим по каждому символу в строке
        for (int i = 0; i < list.size(); i++) {
            char c = list.get(i).charAt(i);
            doubled.append(c);
            doubled.append(c);
        }

        System.out.println("Оригинал: " + list);
        System.out.println("Результат: " + doubled.toString());
    }

    public void task6() {
        /**
         * Дана строка произвольной длины с произвольными словами. Написать программу для
         * проверки является ли любое выбранное слово в строке палиндромом.
         * Например, есть строка, вводится число 3, значит необходимо проверить является ли 3-е
         * слово в этой строке палиндромом.
         * Предусмотреть предупреждающие сообщения на случаи ошибочных ситуаций: например,
         * в строке 5 слов, а на вход программе передали число 500.
         */
        Scanner scanner = new Scanner(System.in);
        String inputString = scanner.nextLine();

        if (inputString == null || inputString.trim().isEmpty()) {
            System.out.println("Строка пустая ");
        }
        ArrayList<String> arrayString = new ArrayList<>(List.of(inputString.trim().split("\\s+")));

        System.out.println("Введите число: ");
        int number = scanner.nextInt();
        if (number > arrayString.size()) {
            System.out.println("Вы передали число больше чем размер массива");
        }
        String stringForArray = arrayString.get(number - 1).toLowerCase();

        StringBuilder palindrome = new StringBuilder(stringForArray.toLowerCase()).reverse();
        String string = String.valueOf(palindrome);
        if (string.equals(stringForArray)) {
            System.out.println("это слово палиндром");
        } else System.out.println("это слово не палиндром");

    }

}
