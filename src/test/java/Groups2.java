import org.testng.annotations.Test;

public class Groups2 {
    @Test(groups={"smoke","functional","sanity"})
            public void test4(){
        System.out.println("test4");

    }
    @Test(groups = {"sanity"})
    public void test5(){
        System.out.println("test5");

    }
    @Test
    public void test6() {
        System.out.println("test6");
    }
    @Test(groups = {"regression"})
    public void test7() {
        System.out.println("test7");
    }


}
