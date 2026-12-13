package BLOCK6.lab27_4_mirea;

import java.util.Arrays;
import java.util.TreeSet;

public class Task4 {
    public static void main(String[] args) {
        TreeSet<Integer> queue = new TreeSet<>(Arrays.asList(7, 4, 10, 2, 8, 1, 5, 9, 3, 6, 3, 3, 1));
        for (int i = 0; i < 3; i++) {
            System.out.println(queue.pollFirst());
        }
    }
}