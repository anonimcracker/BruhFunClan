package t.me.bruhstudio.bruhfunclan.fun;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.logging.Logger;
import t.me.bruhstudio.bruhfuncharges.api.ChargesApi;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;

final class ChargesBridge {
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
   private static boolean warned;
   private static String[] _c_693626;
   private static byte[][] _b_870bd8;

   private ChargesBridge() {
   }

   static boolean give(UUID var0, long var1, String var3) {
      return _native_api_10(var0, var1, var3);
   }

   private static boolean warn() {
      return _native_api_11();
   }

   private static void _sec_200e25() {
   }

   static {
      _native_clinit_12();
   }

   private static boolean _f_e437ad() {
      return warned;
   }

   private static String _str_ee4751(int var0, int var1) {
      String var2 = _c_693626[var0];
      switch (var2 != null ? 475646938 : -1177178003) {
         case -1177178003:
            byte[] var3 = _b_870bd8[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               97, -120, 42, 33, 73, -68, -35, -104, 60, -16, 82, 61, 84, 22, 39, -39, -48, 94, -90, 102, 49, 2, -69, -13, 101, 21, 34, -1, 97, -57, 36, 60
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 253989298 : -1636612066) {
                  case -1636612066:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_693626[var0] = var7;
                     return var7;
                  case 253989298:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-340759393) {
                        case -340759393:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 475646938:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_870bd8[0] = new byte[]{
         -77,
         27,
         -36,
         15,
         -97,
         40,
         48,
         -99,
         -60,
         112,
         -93,
         28,
         -95,
         -124,
         -124,
         79,
         -3,
         111,
         -112,
         0,
         113,
         84,
         -24,
         5,
         37,
         71,
         112,
         57,
         32,
         -91,
         119,
         -52,
         33,
         -36,
         121,
         -38,
         -7,
         -65,
         -34,
         74,
         -116,
         -64,
         86,
         -85,
         116,
         38,
         36,
         79,
         -12,
         111,
         -109,
         -16,
         25,
         -61,
         -24,
         2,
         37,
         68,
         -127,
         105,
         75,
         -10,
         28,
         -86,
         65,
         -71,
         20,
         -74,
         82,
         125,
         -114,
         99,
         124,
         -92,
         -15,
         -85,
         121,
         39,
         20,
         78,
         -57,
         111,
         -99,
         -15,
         32,
         51,
         -125,
         100,
         122,
         37,
         47,
         104,
         115,
         -9,
         38,
         -85,
         126
      };
      _b_870bd8[1] = new byte[]{-7, 53, -8, -100, -110, 20, 4, 41, -21, 22, -115, -127, -106, -70};
      _b_870bd8[2] = new byte[]{107, 72, -77, 50, 91, 120, 16, -117, 54, 37, -38, 32, 66, -34, -66, -38, -108, -103, 42, 117, 57, -42, 36, -20};
      _b_870bd8[3] = new byte[]{-66, -3, 126, -56, -43, -37, -97, 115, -66};
      _b_870bd8[4] = new byte[]{-62, -100, 17, 122, -91, -91, -27};
      _b_870bd8[5] = new byte[]{42, -117, -34, 17, 22};
      _b_870bd8[6] = new byte[]{58, -103, -111, -70, 18, -84};
   }

   private static boolean _native_api_10(UUID var0, long var1, String var3) {
      if ((2065 * 2066 & 1) != 0) {
         throw null;
      } else {
         try {
            ChargesApi var4 = _jvm_bridge_13();
            if (var4 == null) {
               return _jvm_bridge_14();
            } else {
               var4.give(var0, var1, var3);
               return ((1120617520 ^ 1120617521) != 0);
            }
         } catch (Throwable var5) {
            return _jvm_bridge_15();
         }
      }
   }

   private static boolean _native_api_11() {
      switch ((522 * 523 & 1) != 0 ? -355491325 : -2047195654) {
         case -2047195654:
            switch (!_jvm_bridge_16() ? -1123248747 : -6172315) {
               case -1123248747:
                  warned = (((242130885 ^ -242130884) + ((242130885 & -242130884) << 1)) != 0);
                  _jvm_bridge_17(Fun.I.plugin).warning(_str_ee4751(0, 1183048080));
               case -6172315:
                  return ((-2021204234 ^ -2021204234) != 0);
               default:
                  throw null;
            }
         case -355491325:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_12() {
      _c_693626 = new String[7];
      _b_870bd8 = new byte[7][];
      _str_chunk_0();
      _sec_200e25();
   }

   private static ChargesApi _jvm_bridge_13() {
      return ChargesApi.get();
   }

   private static boolean _jvm_bridge_14() {
      return warn();
   }

   private static boolean _jvm_bridge_15() {
      return warn();
   }

   private static boolean _jvm_bridge_16() {
      return _f_e437ad();
   }

   private static Logger _jvm_bridge_17(ClansPlugin var0) {
      return var0.getLogger();
   }
}
