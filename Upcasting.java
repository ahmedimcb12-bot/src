class A{
    void show1(){
        System.out.println("in the A");
    }
}
class B extends A{
    void show2(){
        System.out.println("in the B");
    }
}

public class Upcasting {
   public static void main(String[] args) {
        A obj = (A) new B();
        obj.show1();

        B obje = (B) obj;
        obje.show2();
      obje.show1();
    }

}
