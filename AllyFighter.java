import java.util.List;

public abstract class AllyFighter extends Fighter {
    protected int xp; //getterメソッドまだsetterメソッドはいらない
    protected boolean usesmp; //getterメソッド記述済み　setterメソッドはいらない
    
    public boolean getusesmp() {
        return this.usesmp;
    }
    
    public void computeXPamount(List<Enemy> enemies) {
        int xpamount = 0;
        for (Enemy enemy : enemies) {
            xpamount += enemy.getXP();
        }
        gainxp(xpamount);
    }
    
    //バトルで出たXPを集めるメソッド。その後gainxpに送られる。ここでの処理はXPを集めて、そのままレベルアップして、ステータスを上げること
    public void gainxp(int xpamount) {
        //XPをゲットし、それをためて一定溜まったら開放してレベルにするメソッド。StatusGrowthに送られる。
        this.xp += xpamount;
        while (this.xp >= getaddrequiredXP.getaddrequiredxp(level)) {
            xp -= getaddrequiredXP.getaddrequiredxp(level);
            level++;
            skillpoint += 5;
            StatusGrowth(level);
        }
    }
    
    public abstract void StatusGrowth(int level);
    //レベルアップした際に、ステータスを上げるメソッド。MPがないキャラクターは、最後にMP=0になるようにオーバライドしてください。
    //Fighterに追加すると、孫クラスであるAllyfighterの下の、抽象ではないクラスがオーバーライドできないため、ここに記述します
    
    public abstract void use(String name, Item item);
    //アイテムを使う(未実装)
    //これから実装する際は、Itemインスタンスを作成し、それぞれのメソッドを使う感じでよいかと
}
