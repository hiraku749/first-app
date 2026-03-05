public class getaddrequiredXP {
    private int addrequiredXP;
    public static int getaddrequiredxp(int level) {
      int addrequiredXP = level / 100 * 25;
       return addrequiredXP;
    }
  }