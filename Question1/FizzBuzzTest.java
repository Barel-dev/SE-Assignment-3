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

    // First multiple of 3
    @Test
    void testThree() {
        assertEquals("1,2,Fizz", FizzBuzz.generate(3));
    }

    // First multiple of 5
    @Test
    void testFive() {
        assertEquals("1,2,Fizz,4,Buzz", FizzBuzz.generate(5));
    }

    // First multiple of both 3 and 5
    @Test
    void testFifteen() {
        assertEquals("1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz",
                FizzBuzz.generate(15));
    }
}