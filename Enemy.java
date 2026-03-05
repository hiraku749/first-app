public abstract class Enemy extends Fighter {
   private int xp;
   public Enemy() {}

   public int getXP() {
      return xp;
   }

   public void setXP(int xp) {
      this.xp = xp;
   }
   public abstract void StatusGrowth(int level);
  //レベルアップした際に、ステータスを上げるメソッド。MPがないキャラクターは、最後にMP=0になるようにオーバライドしてください。

}