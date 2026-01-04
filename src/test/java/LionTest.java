import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class LionTest {

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    public void testLionHasMane(String sex) throws Exception {
        Feline felineMock = mock(Feline.class);
        Lion lion = new Lion(felineMock, sex);
        if ("Самец".equals(sex)) {
            assertTrue(lion.doesHaveMane());
        } else {
            assertFalse(lion.doesHaveMane());
        }
    }

    @Test
    public void testLionGetFood() throws Exception {
        Feline felineMock = mock(Feline.class);
        when(felineMock.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Lion lion = new Lion(felineMock, "Самец");
        assertEquals(3, lion.getFood().size());
    }

    @Test
    public void testLionGetKittens() throws Exception {
        Feline felineMock = mock(Feline.class);
        when(felineMock.getKittens()).thenReturn(1);
        Lion lion = new Lion(felineMock, "Самец");
        assertEquals(1, lion.getKittens());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Хищник", "Травоядное"})
    public void testLionFood(String animalKind) throws Exception {
        Feline felineMock = mock(Feline.class);
        Lion lion = new Lion(felineMock, "Самец");
        assertNotNull(lion.getFood());
    }

    @Test
    public void testLionInvalidSex() {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion(new Feline(), "Неизвестный");
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }
}
