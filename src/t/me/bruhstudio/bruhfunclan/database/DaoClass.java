package t.me.bruhstudio.bruhfunclan.database;

import java.nio.charset.StandardCharsets;

public class DaoClass {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   public Class<? extends ClansDao> clazz;
   private static String[] _c_92d8b6;
   private static byte[][] _b_5b4874;

   private static void _sec_d28495() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_ca0362(int var0, int var1) {
      String var2 = _c_92d8b6[var0];
      switch (var2 != null ? 1014261486 : 2088231431) {
         case 1014261486:
            return var2;
         case 2088231431:
            byte[] var3 = _b_5b4874[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -95,
               -101,
               -49,
               127,
               125,
               -21,
               30,
               -113,
               -5,
               -64,
               43,
               -97,
               87,
               -47,
               20,
               49,
               82,
               97,
               78,
               76,
               75,
               -113,
               -72,
               25,
               -112,
               -97,
               23,
               106,
               75,
               -20,
               84,
               -5
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1935632176 : -1736528460) {
                  case -1935632176:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (646328381) {
                        case 646328381:
                           continue;
                        default:
                           throw null;
                     }
                  case -1736528460:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_92d8b6[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_5b4874[0] = new byte[]{59, 74, 79, 80, -92, 47, -107, -84, 46, 74, -90, -79, -105, 17};
      _b_5b4874[1] = new byte[]{20, 102, 105, -62, -48, 18, -20, 50, 78, 40, -100, 44, -2, 36, -78, -100, -87, -101, -3, -15, -4, 102, 24, -88};
      _b_5b4874[2] = new byte[]{-116, 18, 53, 124, 19, 112, -14, -114, -117};
      _b_5b4874[3] = new byte[]{69, -84, -22, -118, -42, -47, 56};
      _b_5b4874[4] = new byte[]{-1, -113, -105, 44, 55};
      _b_5b4874[5] = new byte[]{-10, -76, 79, 74, 42, -59};
   }

   private static void _native_clinit_5() {
      _c_92d8b6 = new String[6];
      _b_5b4874 = new byte[6][];
      _str_chunk_0();
      _sec_d28495();
   }
}
