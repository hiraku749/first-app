import java.util.Scanner;
public class King {
 public void synopsis(String name) {    Scanner sc = new Scanner(System.in);    System.out.println("よくきた勇者 " + name + "殿");
     System.out.println("ここはひらたす王国です。遠い遠い昔、ひらたす王国では多くの人が住んでいた。");
     System.out.println("スキップしますか？ YES or NO");
       String skip = sc.nextLine();
      if (skip.equals("YES")) {
        System.out.println("それじゃあ、頼むぞぉ");         
      } else {
        System.out.print("しかし魔王たすくが台頭してから、急激に魔物の量が増え、もはや王国は魔賢者なしでは人が住めない状況になってしまったのだ。");
        System.out.print("そこでおぬしに魔王討伐を願いたいのじゃ。");
        System.out.print("これがおぬしの武器じゃ。受け取るがよい。");
        Sword sword1 = new Sword("木の剣");
        
      }
         }
  }  