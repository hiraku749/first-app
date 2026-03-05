public class Hero extends Fighter {
 public Hero(String name) {
   this.setName(name);
 }
 
 @Override
 public void talk() {
   System.out.println("こんにちは！");
 }
 
 @Override
 public void attack(Enemy enemy, String name, String enemyname, int power) {
   System.out.println(name + "が" + enemyname + "に攻撃した！");
 }
 
 @Override
 public void run(String name) {
   System.out.println(name + "が逃げた！");
 }
}