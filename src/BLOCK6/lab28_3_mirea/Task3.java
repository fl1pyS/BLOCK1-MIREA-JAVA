package BLOCK6.lab28_3_mirea;

public class Task3 {
    public static void main(String[] args) {
        DoubleHashTable table = new DoubleHashTable();
        table.put(1.5, "первое");
        table.put(-2.75, "второе");
        System.out.println(table.get(-2.75));
        System.out.println(table.remove(-2.75));
        System.out.println(table.get(-2.75));
    }
}
