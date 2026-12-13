package BLOCK6.lab28_2_mirea;
import java.util.HashMap;
import java.util.Map;

public class Task2 {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Пётр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Алексей");
        map.put("Кузнецов", "Сергей");
        map.put("Попов", "Алексей");
        map.put("Волков", "Павел");
        map.put("Орлов", "Пётр");
        map.put("Морозов", "Илья");
        map.put("Соколов", "Иван");
        return map;
    }
    public static int getSameFirstNameCount(Map<String, String> map, String firstName) {
        int count = 0;

        for (String name : map.values()) {
            if (name.equals(firstName)) {
                count++;
            }
        }

        return count;
    }
    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        if (map.containsKey(lastName)) {
            return 1;
        }
        return 0;
    }
}