package BLOCK6.lab28_2_mirea;
import java.util.Map;
public class Task2Tester {
    public static void main(String[] args) {
        Map<String, String> map = Task2.createMap();
        check(map.size() == 10, "В словаре должно быть 10 записей.");
        check(Task2.getSameFirstNameCount(map, "Иван") == 3, "Должно быть три Ивана.");
        check(Task2.getSameFirstNameCount(map, "Максим") == 0, "Имени Максим в словаре нет.");
        check(Task2.getSameLastNameCount(map, "Иванов") == 1, "Фамилия Иванов встречается один раз.");
        check(Task2.getSameLastNameCount(map, "Козлов") == 0, "Фамилии Козлов в словаре нет.");
    }
    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
