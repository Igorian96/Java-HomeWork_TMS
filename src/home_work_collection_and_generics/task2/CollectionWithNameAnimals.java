/**
 * @autor igorogadyarov
 * created 09.05.2026
 */
package home_work_collection_and_generics.task2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

/**
 * Создать класс, который будет хранить в себе коллекцию с названиями животных.
 * Реализовать методы удаления и добавления животных по следующим правилам:
 * добавляется всегда в начало коллекции, а удаляется всегда из конца. Показать работу
 * объекта этого класса в main методе другого класса.
 */
public class CollectionWithNameAnimals {
    Path path = Paths.get("/Users/igorogadyarov/Desktop/Java-HomeWork-TMS/Java-HomeWork_TMS" +
            "/src/home_work_collection_and_generics/task2/name animals");
    private ArrayList<String> animalsCollection;
    {
        try {
            animalsCollection = new ArrayList<>(Files.readAllLines(path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void addWithNameAnimal (String animal) {
        animalsCollection.addFirst(animal);
    }
    public void deleteWithNameAnimal () {
            animalsCollection.remove(animalsCollection.size() - 1);
    }

    public ArrayList<String> getAnimalsCollection () {
        return animalsCollection;
    }

}
