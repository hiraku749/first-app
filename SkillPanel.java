import java.util.Scanner;

public class SkillPanel {
    Scanner sc = new Scanner(System.in);
    private int attackpoint;
    private int hppoint;
    private int defancepoint;
    private int or;
    private int degree;
    public void setor(int a) {
      if ( isvaildor(a) == true ) {
        this.or = a;
      }
    }
    public boolean isvaildor(int a) {
      if ( a == 1 || a == 2 || a == 3 ) {
         System.out.print("承認されました");
         return true;
      } else {
         System.out.print("無効な入力です");
         return false;
      }
    }
    public void attackpoint(int degree) {
      this.attackpoint += degree;
      //ここにFighter.setpowerって書く。まだsetpowerが未定なためここでは未記述
    }
    public void judgeusesmp(AllyFighter fighter) {
      //ここで、Allyfighterクラスをfighterにしているので、後の記述はfighter.()でよい
        if (fighter.getusesmp() == false) {
          SkillPanelnotusemp(fighter.getskillpoint());
        }
    }
    public void SkillPanelnotusemp(int skillponint) {
        System.out.print("何にスキルポイントを振りますか？");
        System.out.print("1: アタックポイント 2: HPポイント 3: ガードポイント ");
         setor(sc.nextInt());
        System.out.print("何ポイント振りますか？");
        System.out.print("現在のスキルポイントは" + skillponint + "です");
        //import文でFighterを記述したらいけるはず
         setdegree(sc.nextInt());
        //まだsetgegree作ってないから、作ったら

    }
    public void setdegree(int d) {
      this.degree = d;
    }
    public void setskillpoint(int h, int j ) {
      switch (h) {
        case 1:
        case 2:
          // Fighter\u30a4\u30f3\u30b9\u30bf\u30f3\u30b9\u304c\u5fc5\u8981\u3067\u3059\u3002
        case 3:
         
      }
    }
}