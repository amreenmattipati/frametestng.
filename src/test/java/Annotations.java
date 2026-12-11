import org.testng.annotations.*;

public class Annotations {
    @Test
    public void testmethod(){
        System.out.println("one");

    }
    @BeforeSuite
    public void beforesuitemethod(){
        System.out.println("two");


    }
    @AfterSuite
    public void aftersuitemethod(){
        System.out.println("three");

    }
    @BeforeClass
    public void beforeclassmethod(){
        System.out.println("four");

    }
    @AfterClass
    public void afterclassmethod(){
        System.out.println("five");

    }
    @BeforeMethod
    public void beforemethod(){
        System.out.println("six");

    }
    @AfterMethod
    public void aftermethod(){
        System.out.println("seven");

    }
    @BeforeTest
    public void beforetest(){
        System.out.println("eight");

    }
    @AfterTest
    public void aftertest(){
        System.out.println("nine");

    }

}
