
public abstract class Fighter implements Character {
  private String name;
  protected int hp;               //setterは完了getterがまだ
  protected int maxhp;            //setterは完了getterがまだ
  protected int level;            //setterはいらないgetterも未定
  protected int power;            //setterもgetterも未定
  protected int maxpower;         //setterもgetterも未定
  protected int defancepower;     //setterもgetterも未定
  protected int maxdefancepower;  //setterもgetterも未定
  protected int mp;               //setterもgetterも未定
  protected int maxmp;            //setterもgetterも未定
  protected int skillpoint;       //setterはまだgetterが完了

  public boolean setName(String name) {
    if (isValidFighterName(name) == true) {
      System.out.println("設定完了");
      this.name = name;
      return true;
    } else {
      System.out.println("名前は二文字以上八文字以下で、ひらがなでお願いします");
      return false;
    }
  }

  public boolean isValidFighterName(String name) {
    return name != null && name.matches("^[ぁ-ん]{2,8}$");
  }

  public String getName() {
    return this.name;
  }

  public boolean sethp(int hp) {
    boolean a = isvaildFighterHP(hp);
    if (a == true) {
      this.hp = hp;
      return true;
    } else {
      return false;
    }
  }

  public boolean isvaildFighterHP(int hp) {
    if (hp <= 1 || hp >= maxhp) {
      System.out.print("無効な入力です");
      return false;
    } else {
      System.out.print("承認されました");
      return true;
    }
  }

  public boolean setmaxhp(int j) {
    boolean a = isvaildFightermaxhp(j);
    if (a == true) {
      maxhp += j * 30;
      return true;
    } else {
      return false;
    }
  }

  public boolean isvaildFightermaxhp(int j) {
    if (j <= 0) {
      System.out.print("無効な入力です");
      return false;
    } else {
      return true;
    }
  }

  public int getskillpoint() {
    return this.skillpoint;
  }

  public boolean setpower(int i) {
    boolean a = isvaildFighterpower(i);
    if (a == true) {
      this.power = i;
      return true;
    } else {
      return false;
    }
  }

  public boolean isvaildFighterpower(int i) {
    if (i <= 0 || i >= maxpower) {
      return false;
    } else {
      return true;
    }
  }

  public abstract void attack(Enemy enemy, String name, String enemyname, int power);
  //攻撃する
  
  public abstract void run(String name);
  //逃げる
}
