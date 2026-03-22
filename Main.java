import java.sql.SQLOutput;
import java.util.Scanner;
class  Main{
  public static  void main(String[] args){
    System.out.println("------Welcome To ABC Account------");
    System.out.println(" ");
    System.out.print("Enter Your Five Digit Account number ");
    double ac_no;double password;
    Scanner scacno = new Scanner(System.in);
    ac_no = scacno.nextDouble();
    System.out.print("Enter Your Four Digit Password ");
    Scanner scpass = new Scanner(System.in);
    password = scpass.nextDouble();
    Atm cf = new Atm();//cf is for calling of function
    cf.getAc_no( ac_no,password);

  }
}
