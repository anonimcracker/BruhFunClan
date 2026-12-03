package t.me.bruhstudio.bruhfunclan.fun;

import java.nio.charset.StandardCharsets;
import me.arial.api.clan.Clan;

final class QuestExperience {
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
   private static String[] _c_273499;
   private static byte[][] _b_1fc4c0;

   private QuestExperience() {
   }

   static int reward(Fun var0, Clan var1, int var2) {
      return _native_api_8(var0, var1, var2);
   }

   private static void _sec_ff35ae() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_601201(int var0, int var1) {
      String var2 = _c_273499[var0];
      switch (var2 != null ? -2053411803 : -722163619) {
         case -2053411803:
            return var2;
         case -722163619:
            byte[] var3 = _b_1fc4c0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -84, 83, -125, 23, 8, 11, 102, 61, -34, -127, 2, 41, -91, 44, 69, 34, 6, 58, 68, 4, -45, -101, -38, 104, -44, -9, -110, -61, -66, 118, -124, 112
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 599111130 : -649220066) {
                  case -649220066:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_273499[var0] = var7;
                     return var7;
                  case 599111130:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (695086060) {
                        case 695086060:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_1fc4c0[0] = new byte[]{
         -34,
         22,
         -20,
         -72,
         122,
         73,
         9,
         -103,
         -83,
         -7,
         108,
         -77,
         -41,
         97,
         42,
         -126,
         117,
         64,
         43,
         -93,
         -95,
         -45,
         -76,
         -3,
         86,
         -33,
         -112,
         9,
         -84,
         94,
         -120,
         -69,
         -114,
         123,
         -116,
         -35,
         30,
         35,
         105,
         7,
         -84,
         -57,
         109,
         -116,
         -42,
         95,
         43,
         -70,
         116,
         114,
         -37,
         -50,
         -53,
         -77,
         -34,
         -94,
         -58,
         -33,
         -112,
         9,
         -84
      };
      _b_1fc4c0[1] = new byte[]{75, 54, 109, -10, -84, 123, -125, -48, 118, -65, -31, -55, 24, 88};
      _b_1fc4c0[2] = new byte[]{-31, 83, 37, 88, 93, 15, -108, 114, -109, -108, -75, 104, -12, 36, -29, 125, 5, 61, -9, 75, -100, -113, 122, 43};
      _b_1fc4c0[3] = new byte[]{-60, 116, -24, -94, 35, 62, 27, -118, -21};
      _b_1fc4c0[4] = new byte[]{-14, 111, -124, 16, 25, 58, 98};
      _b_1fc4c0[5] = new byte[]{66, 44, 75, 123, -14};
      _b_1fc4c0[6] = new byte[]{-127, 4, 3, -48, 37, 93};
   }

   private static int _native_api_8(Fun var0, Clan var1, int var2) {
      switch ((2691 * 2692 & 1) != 0 ? -625593459 : 780258524) {
         case -625593459:
            throw null;
         case 780258524:
            double var3 = _jvm_bridge_10(var0, var1);
            switch (var2 >= 0 ? -698569533 : -533972376) {
               case -698569533:
                  switch (Double.isFinite(var3) ? -790886943 : -1897789394) {
                     case -1897789394:
                        break;
                     case -790886943:
                        switch (!(var3 < 0.0) ? 1409057788 : 675883313) {
                           case 675883313:
                              throw new IllegalStateException(_str_601201(0, 448788642));
                           case 1409057788:
                              double var5 = (double)var2 * var3;
                              switch (Double.isFinite(var5) ? -1869232084 : -576114405) {
                                 case -1869232084:
                                    switch (!(var5 > 2.147483647E9) ? 832990961 : 142859079) {
                                       case 142859079:
                                          break;
                                       case 832990961:
                                          int var7 = Math.toIntExact(Math.round(var5));
                                          Math.addExact(var1.getExp(), var7);
                                          return var7;
                                       default:
                                          throw null;
                                    }
                                 case -576114405:
                                    throw new IllegalStateException(
                                       new String(
                                          new char[]{
                                             (char)(20000 ^ 19041),
                                             (char)(55676 ^ 56647),
                                             (char)(23456 ^ 24472),
                                             (char)(43055 ^ 44135),
                                             (char)(35885 ^ 34839),
                                             (char)(57312 ^ 56286),
                                             (char)(11445 ^ 10377),
                                             (char)(18863 ^ 18831),
                                             (char)(17308 ^ 18349),
                                             (char)(56058 ^ 57028),
                                             (char)(27201 ^ 28282),
                                             (char)(28957 ^ 30033),
                                             (char)(11944 ^ 10976),
                                             (char)(7329 ^ 6289),
                                             (char)(50041 ^ 50998),
                                             (char)(46748 ^ 46780),
                                             (char)(34667 ^ 33622),
                                             (char)(34042 ^ 32970),
                                             (char)(55112 ^ 54139),
                                             (char)(15666 ^ 14706),
                                             (char)(8443 ^ 9419),
                                             (char)(48078 ^ 49146),
                                             (char)(23878 ^ 22902),
                                             (char)(33642 ^ 33610),
                                             (char)(22628 ^ 23642),
                                             (char)(27822 ^ 26769),
                                             (char)(31101 ^ 32054),
                                             (char)(38130 ^ 37040),
                                             (char)(41472 ^ 42544),
                                             (char)(39814 ^ 39846),
                                             (char)(43828 ^ 44814),
                                             (char)(56015 ^ 57076),
                                             (char)(6022 ^ 5046),
                                             (char)(29684 ^ 30665),
                                             (char)(42620 ^ 41548)
                                          }
                                       )
                                    );
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -533972376:
                  throw new IllegalStateException(_str_601201(0, 448788642));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_9() {
      _c_273499 = new String[7];
      _b_1fc4c0 = new byte[7][];
      _str_chunk_0();
      _sec_ff35ae();
   }

   private static double _jvm_bridge_10(Fun var0, Clan var1) {
      return var0.expMultiplier(var1);
   }
}
