public class printNumber{
  static void printName(int n){
    if (n==0)
      return;
    System.out.println("sukanya");
    printName(n-1);
  }
  public static void main (string [] args){
    printName(5);
  }
