import org.junit.Assert;
import org.junit.Test;

import static org.example.Main.getAgeCategory;

public class MainTest {
    @Test
    public void getAgeCategoryTest(){
        Assert.assertEquals("некорректный возраст",getAgeCategory(-5));
        Assert.assertEquals("ребенок",getAgeCategory(5));
        Assert.assertEquals("взрослый",getAgeCategory(55));
        Assert.assertEquals("дедус",getAgeCategory(68));
    }
}
