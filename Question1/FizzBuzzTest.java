import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FizzBuzzTest {

    // Lower boundary: 1 is the smallest valid input
    @Test
    void testOne() {
        assertEquals("1", FizzBuzz.generate(1));
    }

    // Checks multiple numbers separated by a comma without spaces
    @Test
    void testTwo() {
    assertEquals("1,2", FizzBuzz.generate(2));
}
}