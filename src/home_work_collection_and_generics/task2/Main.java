/**
 * @autor igorogadyarov
 * created 09.05.2026
 */
package home_work_collection_and_generics.task2;

public class Main {
    public static void main(String[] args) {
        CollectionWithNameAnimals animals = new CollectionWithNameAnimals();
        System.out.println(animals.getAnimalsCollection());
        animals.deleteWithNameAnimal();
        animals.addWithNameAnimal("Cow");
        System.out.println(animals.getAnimalsCollection());
    }
}
