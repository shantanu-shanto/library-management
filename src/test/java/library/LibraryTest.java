package library;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LibraryTest {
    private final Library library = new Library();
    private final Member rahim = new Member("Rahim");
    private final Member karim = new Member("Karim");

    @BeforeEach
    void setUp() {
        library.add(new Book("B1", "Clean Code"));
        library.add(new Magazine("M1", "Java Monthly"));
    }

    @Test
    void loanPeriodDependsOnItemType() {
        library.lend("B1", rahim);
        library.lend("M1", rahim);
        assertEquals(LocalDate.now().plusDays(14), library.find("B1").getDueDate());
        assertEquals(LocalDate.now().plusDays(7), library.find("M1").getDueDate());
    }

    @Test
    void cannotLendAnItemThatIsOut() {
        library.lend("B1", rahim);
        assertThrows(IllegalStateException.class, () -> library.lend("B1", karim));
    }

    @Test
    void onlyTheHolderCanReturnIt() {
        library.lend("B1", rahim);
        assertThrows(IllegalStateException.class, () -> library.takeBack("B1", karim));
        library.takeBack("B1", rahim);
        assertTrue(library.find("B1").isAvailable());
    }
}
