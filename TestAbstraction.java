public class TestAbstraction extends Abstraction{

 @Override   void area(double length,double height){
        System.out.println("The Area is "+length * height);
    }

   public static void main(String[] args) {
        TestAbstraction t = new TestAbstraction();
        t.area(3,4);
    }
}

