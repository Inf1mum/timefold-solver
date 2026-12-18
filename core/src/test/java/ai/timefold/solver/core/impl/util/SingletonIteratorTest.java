package ai.timefold.solver.core.impl.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.util.ListIterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class SingletonIteratorTest {

    @Test
    void freshIteratorSitsBeforeTheElement() {
        var iterator = new SingletonIterator<>("test");

        assertThat(iterator.hasNext()).isTrue();
        assertThat(iterator.hasPrevious()).isFalse();
        assertThat(iterator.nextIndex()).isEqualTo(0);
        assertThat(iterator.previousIndex()).isEqualTo(-1);
    }

    @Test
    void previousBeforeNextThrows() {
        ListIterator<String> iterator = new SingletonIterator<>("test");

        assertThatExceptionOfType(NoSuchElementException.class)
                .isThrownBy(iterator::previous);
    }

    @Test
    void nextReturnsElementOnce() {
        var iterator = new SingletonIterator<>("test");

        assertThat(iterator.next()).isEqualTo("test");
        assertThat(iterator.hasNext()).isFalse();
        assertThat(iterator.nextIndex()).isEqualTo(1);
        assertThat(iterator.previousIndex()).isEqualTo(0);
        assertThatExceptionOfType(NoSuchElementException.class)
                .isThrownBy(iterator::next);
    }

    @Test
    void previousAfterNextReturnsElementOnce() {
        var iterator = new SingletonIterator<>("test");
        assertThat(iterator.next()).isEqualTo("test");

        assertThat(iterator.hasPrevious()).isTrue();
        assertThat(iterator.previous()).isEqualTo("test");
        assertThat(iterator.hasPrevious()).isFalse();
        assertThat(iterator.previousIndex()).isEqualTo(-1);
        assertThatExceptionOfType(NoSuchElementException.class)
                .isThrownBy(iterator::previous);
    }

    @Test
    void nextAfterPreviousKeepsElementAvailable() {
        var iterator = new SingletonIterator<>("test");
        assertThat(iterator.next()).isEqualTo("test");
        assertThat(iterator.previous()).isEqualTo("test");

        assertThat(iterator.next()).isEqualTo("test");
        assertThat(iterator.hasNext()).isFalse();
    }
}
