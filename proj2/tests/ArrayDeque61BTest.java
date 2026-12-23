import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static com.google.common.truth.Truth.assertThat;

public class ArrayDeque61BTest {
    @Test
    public void testFirst() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B<>();
        assertThat(ad1.getFirst()).isNull();
        assertThat(ad1.isEmpty()).isTrue();

        for (int i = 0; i < 10; i++) {
            ad1.addFirst(i);
            assertThat(ad1.getFirst()).isEqualTo(i);
            assertThat(ad1.size()).isEqualTo(i + 1);
        }

        // [9, 8, 7, 6, 5, 4, 3, 2, 1, 0]

        for (int i = 0; i < 10; i++) {
            assertThat(ad1.getFirst()).isEqualTo(9 - i);
            assertThat(ad1.size()).isEqualTo(10 - i);
            assertThat(ad1.removeFirst()).isEqualTo(9 - i);
        }

        assertThat(ad1.isEmpty()).isTrue();
    }

    @Test
    public void testLast() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B();
        assertThat(ad1.getLast()).isNull();
        assertThat(ad1.isEmpty()).isTrue();

        for (int i = 0; i < 10; i++) {
            ad1.addLast(i);
            assertThat(ad1.getLast()).isEqualTo(i);
            assertThat(ad1.size()).isEqualTo(i + 1);
        }

        // [0, 1, 2, 3, 4, 5, 6, 7, 8, 9]

        for (int i = 0; i < 10; i++) {
            assertThat(ad1.getLast()).isEqualTo(9 - i);
            assertThat(ad1.size()).isEqualTo(10 - i);
            assertThat(ad1.removeLast()).isEqualTo(9 - i);
        }

        assertThat(ad1.isEmpty()).isTrue();
    }

    @Test
    public void testCicular() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B<>();

        assertThat(ad1.getFirst()).isNull();
        assertThat(ad1.getLast()).isNull();

        ad1.addFirst(1);     // [1]
        assertThat(ad1.getLast()).isEqualTo(1);

        ad1.removeFirst();      // []
        ad1.addLast(2);      // [2]
        assertThat(ad1.getFirst()).isEqualTo(2);
    }

    @Test
    public void testGet() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B<>();
        for (int i = 0; i < 20; i++) {
            ad1.addLast(i);
        }

        for (int i = 5; i < 15; i++) {
            assertThat(ad1.get(i)).isEqualTo(i);
        }

        // [0, 1, 2, 3, 4, ..., 19]

        assertThat(ad1.get(-1)).isEqualTo(19);
        assertThat(ad1.get(-20)).isEqualTo(0);
        assertThat(ad1.get(20)).isNull();
        assertThat(ad1.get(-21)).isNull();
    }

    @Test
    public void testToList() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B<>();
        for (int i = 0; i <= 9; i++) {
            ad1.addLast(i);
        }

        assertThat(ad1.toList()).containsExactly(0, 1, 2, 3, 4, 5, 6, 7, 8, 9).inOrder();
    }

    @Test
    public void testResize() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B<>();
        for (int i = 0; i < 33; i++) {
            ad1.addLast(i);
        }
        // size == 33, length == 64

        assertThat(ad1.testResizeHelper()).isEqualTo(64);

        for (int i = 0; i < 16; i++) {
            ad1.removeLast();
        }
        // size == 17, length == 64
        assertThat(ad1.testResizeHelper()).isEqualTo(64);

        ad1.removeLast();
        ad1.removeLast();
        // size == 15, length == 32
        assertThat(ad1.testResizeHelper()).isEqualTo(32);

        for (int i = 0; i < 8; i++) {
            ad1.removeLast();
        }
        // size == 7, length == 32
        assertThat(ad1.testResizeHelper()).isEqualTo(32);
    }

    @Test
    public void testRemove() {
        ArrayDeque61B<Integer> ad1 = new ArrayDeque61B<>();

        for (int i = 0; i < 100; i++) {
            ad1.removeLast();
            ad1.removeFirst();
        }

        assertThat(ad1.removeFirst()).isNull();
        assertThat(ad1.removeLast()).isNull();
        assertThat(ad1.size()).isEqualTo(0);
    }
}
