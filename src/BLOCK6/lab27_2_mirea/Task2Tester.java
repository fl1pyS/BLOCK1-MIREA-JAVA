package BLOCK6.lab27_2_mirea;

public class Task2Tester {
    public static void main(String[] args) {
        hashtab dictionary = new hashtab();

        for (int i = 1; i <= 10; i++) {
            dictionary.hashtabAdd("key" + i, "value" + i);
        }

        for (int i = 1; i <= 10; i++) {
            String key = "key" + i;
            String value = dictionary.hashtabLookup(key);

            if (!("value" + i).equals(value)) {
                throw new AssertionError(key);
            }

            System.out.println(key + " = " + value);
        }
    }
}