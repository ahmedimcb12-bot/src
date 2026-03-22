import java.util.Scanner;
public class Atm {
    private String[] name = {"Ali","Zia","Umer","Hassan","Shah"};//name of users
    private double[]c_amount = {50000,40000,30000,20000,45000};//amount in current account
    private double[]s_amount = {70000,90000,80000,85000,95000};//amount in saving account
    private double [] acn = {12345,34218,94898,76901,91923};//it is account no.
    private double [] pass={1234,3421,9489,7960,9192};//it is account password
    //now we show here some getter
    //which get values of account no. and password
    byte i;byte opt;int count=0;
    public void getAc_no(double ac_no,double password) {
        //now match with existing account numbers and passwords.


        for (i = 0; i < 5; i++) {

                if (acn[i] == ac_no && pass[i] == password) {
                    System.out.println("------Transaction---------");
                    System.out.println(name[i]);
                    System.out.println("Enter Account Type: ");
                    System.out.println("1.Current\n2.Savings");

                    Scanner scop = new Scanner(System.in);
                    opt = scop.nextByte();

                    switch (opt) {
                        case 1:
                            cwithdrawl();
                            break;
                        case 2:
                            swithdrawl();
                            break;
                        default:

                            System.out.println("Invalid Entry");
                    }
                    break;
                }
            }

    }
    private void swithdrawl(){//swithdrawl means withdrawl for Savings account
        double amount;
        System.out.println("Enter your amount to be withdraw from savings account ");

        do {

            Scanner saving = new Scanner(System.in);
            amount = saving.nextDouble();
            if (amount<s_amount[i]){

                s_amount[i] = s_amount[i]-amount;
            System.out.println("Here is your money!");
            System.out.println("------Current Balance--------");
            System.out.println("Your balance in savings is "+s_amount[i]);
            }
            else
                System.out.println("invalid Amount");

        }while(true);

    }
    private void cwithdrawl(){//cwithdrawl means withdrawl for current account
        double amount;
        System.out.println("Enter your amount to be withdraw from current account ");
        do {


            Scanner current = new Scanner(System.in);
            amount = current.nextDouble();
            if(amount < c_amount[i]){
                c_amount[i] = c_amount[i] - amount;
                System.out.println("Here is your money!");
                System.out.println("------Current Balance--------");
                System.out.println("Your balance in current is " + c_amount[i]);
                break;
            }
            else
                System.out.println("invalid Amount");


        }while (true);
    }
}
