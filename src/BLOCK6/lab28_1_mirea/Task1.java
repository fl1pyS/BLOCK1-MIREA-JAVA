package BLOCK6.lab28_1_mirea;

import java.util.Arrays;
import java.util.HashSet;
import java.util.TreeSet;

public class Task1 {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>(
                Arrays.asList("груша", "яблоко", "банан")
        );

        TreeSet<String> treeSet = new TreeSet<>(hashSet);
        System.out.println(treeSet);
    }
}