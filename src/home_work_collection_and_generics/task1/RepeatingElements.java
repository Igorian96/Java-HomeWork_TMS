/**
 * @autor igorogadyarov
 * created 09.05.2026
 */
package home_work_collection_and_generics.task1;

import java.util.*;

/**
 * Пользователь вводит набор чисел в виде одной строки с клавиатуры. Например: "1, 2, 3,
 * 4, 4, 5". Избавиться от повторяющихся элементов в строке. Вывести результат на экран.
 * При решении использовать коллекции.
 */
public class RepeatingElements {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)){
            String setOfNumbers = scanner.nextLine();
            HashSet<String> hashSetOfNumbers = new HashSet<>(List.of(setOfNumbers.split(",\\s*")));
            System.out.println(hashSetOfNumbers);
        }
    }
}
