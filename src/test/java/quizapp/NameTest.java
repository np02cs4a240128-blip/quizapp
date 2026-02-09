package quizapp;

import org.junit.jupiter.api.Test;
import quizapp.model.Name;

import static org.junit.jupiter.api.Assertions.*;

public class NameTest {

    @Test
    void initialsWithMiddleName() {
        Name n = new Name("Keith", "John", "Talbot");
        assertEquals("KJT", n.getInitials());
    }

    @Test
    void initialsWithoutMiddleName() {
        Name n = new Name("Alice", null, "Green");
        assertEquals("AG", n.getInitials());
    }
}