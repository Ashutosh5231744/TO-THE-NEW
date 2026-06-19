public class Switch {
  public static void main(String[] args) {
    int day=12;
    switch (day) {
      case 1:
        System.out.println("monday");
        
        break;
        case 2:
          System.out.println("tuesday");
          break;
           case 3:
          System.out.println("Wednesday");
          break;

           case 4:
          System.out.println("thrusday");
          break;

           case 5:
          System.out.println("friday");
          break;

           case 6:
          System.out.println("satarday");
          break;

           case 7:
          System.out.println("sunday");
          break;
      default:
        System.err.println("out of week number ");
        break;
    }
  }
}
