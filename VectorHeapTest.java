import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class VectorHeapTest {

    @Test
    public void testAdd() {
        VectorHeap<Integer> heap = new VectorHeap<>();

        heap.add(10);
        heap.add(5);
        heap.add(20);

        assertEquals(5, heap.peek());
        assertEquals(3, heap.size());
    }

    @Test
    public void testRemove() {
        VectorHeap<Integer> heap = new VectorHeap<>();

        heap.add(10);
        heap.add(5);
        heap.add(20);

        assertEquals(5, heap.remove());
        assertEquals(10, heap.remove());
        assertEquals(20, heap.remove());
        assertTrue(heap.isEmpty());
    }
}
