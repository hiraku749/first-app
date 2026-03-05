import java.util.Scanner;

 public class Main {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("勇者の名前を入力してください。");
     String name = sc.nextLine();
       Hero h1 = new Hero(name);
       King king = new King();
       king.synopsis(name);
       sc.close();

       

       

    
  
   


    
      



    
 }
}