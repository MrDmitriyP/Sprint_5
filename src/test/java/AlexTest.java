
import com.example.Alex;
import com.example.Feline;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import java.util.Arrays;

public class AlexTest {

    @Test
    public void testAlexGetFriends() throws Exception {
        Feline felineMock = mock(Feline.class);
        Alex alex = new Alex(felineMock);

        assertEquals(Arrays.asList("Marty", "Gloria", "Melman"), alex.getFriends());
    }

    @Test
    public void testAlexGetPlaceOfLiving() throws Exception {
        Feline felineMock = mock(Feline.class);
        Alex alex = new Alex(felineMock);

        assertEquals("New York Zoo", alex.getPlaceOfLiving());
    }

    @Test
    public void testAlexGetKittens() throws Exception {
        Feline felineMock = mock(Feline.class);
        Alex alex = new Alex(felineMock);

        assertEquals(0, alex.getKittens());
    }
}

