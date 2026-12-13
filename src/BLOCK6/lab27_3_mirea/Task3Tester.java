package BLOCK6.lab27_3_mirea;

public class Task3Tester {
    public static void main(String[] args) {
        hashtab dictionary = new hashtab();
        dictionary.hashtabAdd("java", "язык программирования");

        System.out.println(dictionary.hashtabLookup("java"));
        System.out.println(dictionary.hashtabDelete("java"));
        System.out.println(dictionary.hashtabLookup("java"));
    }
}
