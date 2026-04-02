public interface PriorityQueue<E extends Comparable<E>> {

    void add(E data);

    E remove();

    E peek();

    boolean isEmpty();

    int size();
}