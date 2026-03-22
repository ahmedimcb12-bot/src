
//    Design a class named Person and its two subclasses named Student and Employee. Make
//    Faculty and Staff subclasses of Employee.
//    A person has a name, address, phone number, and email address. A student has a cla
//    ss status (freshman, sophomore, junior, or senior). An employee has an office, salary,
//    and date hired. A faculty member has office hours and a rank. A staff member has a title
//    Create the classes and implement them in java. Write a test program that creates a Person,
//    Student, Employee, Faculty, and Staff objects.
//import java.util.Scanner;
public class Person {
 String pn ;//phone number.
 String address ;
 String name ;
 String email ;
     Person(String phone,String adres,String nam,String mail){
         pn = phone;
         address = adres;
         name = nam;
         email = mail;
     }
}
class Student extends Person {
    String status;
    Student(String phone, String adres, String nam, String mail, String status) {
        super(phone, adres, nam, mail);
        this.status = status;
    }
}
class Employee extends Person{
    String office;
    int salary;
    String hireddate;
    Employee(String phone, String adres, String nam, String mail,String office,int salary,String date){
            super(phone, adres, nam, mail);
        this.office=office;
        this.salary = salary;
        this.hireddate = date;
    }

}
class Faculty extends Employee{
    String office_hrs;
    String scale;//scale is used for rank
    Faculty(String phone,String adres,String nam,String mail,String office,int salary,String date,String office_hrs,String scale){
        super( phone, adres, nam, mail,office,salary,date);
        this.office_hrs = office_hrs;
        this.scale = scale;
    }
}
class Staff extends Employee {
    String title;

    Staff(String phone, String adres, String nam, String mail, String office, int salary, String date, String title) {
        super(phone, adres, nam, mail, office, salary, date);
        this.title = title;
    }
}