import com.example.Feline;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class FelineTests {
    private Feline feline;

    @Before
    //Так же можно сделать? Или мало ли что потом изменится и лучше создавать объекты внутри каждого теста?
public void newFeline() {
   feline = new Feline();
}

    @Test
public void eatMeatTest() throws Exception {
    List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
    List<String> actualFood = feline.eatMeat();
        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void getFamilyTest() {
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void getKittensDefaultCountTest() {
        assertEquals(1, feline.getKittens());
    }

    @Test
    public void getKittensWithNotDefaultCountTest() {
        assertEquals(10, feline.getKittens(10));
    }
}