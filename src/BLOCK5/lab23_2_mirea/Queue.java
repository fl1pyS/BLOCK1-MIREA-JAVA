package BLOCK5.lab23_2_mirea;
public interface Queue {
    // добавляет элемент в конец очереди
    void enqueue(Object value);
    // Возвращает первый элемент без удаления
    Object element();
    // Удаляет и возвращает первый элемент
    Object dequeue();
    int size();
    boolean isEmpty();
    void clear();
}
