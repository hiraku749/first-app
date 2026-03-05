public class Sword {
  String swordname;
  int damage;
  public Sword(String name) { 
   name = this.swordname;  //メソッドで呼び出すとき、剣の名前を入れて、それをそのままswordnameとして扱えるようにした奴
   switch (this.swordname) { //これは剣の名前によってダメージを定義するやつ)
    case "木の剣":
        damage = 2;
        break;
    case "石の剣":
        damage = 3;
        break;
    case "練習用の剣":
        damage = 4;
        break;
    case "くすんだ短剣":
        damage = 6;
        break;
    case "鉄のナイフ":
        damage = 9;
        break;
    case "旅人の剣":
        damage = 11;
        break;
    case "アイアンソード":
        damage = 14;
        break;
    case "兵士の制式剣":
        damage = 17;
        break;
    case "鋼鉄のロングソード":
        damage = 20;
        break;
    case "黒鉄の剣":
        damage = 24;
        break;
    case "白銀の剣":
        damage = 27;
        break;
    case "王都製の剣":
        damage = 31;
        break;
    case "名工の剣":
        damage = 36;
        break;
    // 個性的枠
    case "ちょっと欠けてる剣":
        damage = 38;
        break;
    case "ほうき":
        damage = 30;
        break;
    case "えんぴつ":
        damage = 2;
        break;
    case "太古の大剣":
        damage = 52;
        break;
    case "百円玉":
        damage = 14;
        break;
    case "たんすのかど":
        damage = 32;
        break;
    case "ぶんちん":
        damage = 67;
        break;
    default:
        damage = 1; 
        break;
}
  }
}