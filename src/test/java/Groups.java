import org.testng.annotations.Test;
@Test (groups = {"all"})
public class Groups {
    @Test (groups = {"smoke"})
    public void Test1(){
        System.out.println("test1");
    }
    @Test(groups = {"smoke","functional","sanity"})
    public void Test2 (){
        System.out.println("test2");
    }
    @Test(groups = {"smoke","functional","sanity","regression"})
    public void Test3(){
        System.out.println("test3");

    }

}
