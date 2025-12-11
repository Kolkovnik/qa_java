import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)

public class LionParamTest {
private final String sex;
private final boolean expectedHasMane;
private final Feline feline;

public LionParamTest(String sex, boolean expectedHasMane) {
    this.sex = sex;
    this.expectedHasMane = expectedHasMane;
    this.feline = new  Feline();
}

    @Parameterized.Parameters(name = "Пол: {0}")
    public static Object[][] getLionSex() {
    return new Object[][] {
        {"Самка", false},
        {"Самец", true}
        };
    }

    @Test
    public void checkLionSexTest() throws Exception {
    Lion lion = new Lion(sex, feline);
    assertEquals(expectedHasMane, lion.doesHaveMane());
    }
}