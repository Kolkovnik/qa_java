import com.example.Cat;
import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)

public class CatTests {

@Mock
Feline feline;

@Test
    public void getSoundTest() {
    Cat cat = new Cat(feline);
    assertEquals("Мяу", cat.getSound());
}

@Test
    public void catGetFood() throws Exception {
    Cat cat = new Cat(feline);
    List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
    Mockito.when(feline.eatMeat()).thenReturn(expectedFood);
    assertEquals(expectedFood, cat.getFood());
}

@Test
    public void catGetFoodFromFeline() throws Exception {
    Cat cat = new Cat(feline);
    cat.getFood();
    verify(feline).eatMeat();
}
}