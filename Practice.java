public class Practice{
  public static void main(String[] args) {

    String day = "Monday";
    String result = "";
    result = switch(day){//switch returning a value
//      case "Monday","Tuesday" -> System.out.println("hello 6 am");
//      case "Wednesday" -> System.out.println("bye 12 am");
//      default -> System.out.println("Happy");

      case "Monday","Tuesday":yield "6am";
      case "Wednesday":yield   "2 am";
      default :yield  "5pm";
    };
    System.out.println(result);
  }
}