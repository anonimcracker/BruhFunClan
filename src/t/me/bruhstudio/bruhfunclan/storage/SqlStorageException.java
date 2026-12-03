package t.me.bruhstudio.bruhfunclan.storage;

import java.nio.charset.StandardCharsets;

public final class SqlStorageException extends IllegalStateException {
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
   private static String[] _c_a43658;
   private static byte[][] _b_7df039;

   public SqlStorageException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public SqlStorageException(String var1) {
      super(var1);
   }

   private static void _sec_9f54ff() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_a46b99(int var0, int var1) {
      String var2 = _c_a43658[var0];
      switch (var2 != null ? 761807688 : 1491416734) {
         case 761807688:
            return var2;
         case 1491416734:
            byte[] var3 = _b_7df039[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               82,
               103,
               -37,
               77,
               -94,
               -99,
               101,
               -37,
               -67,
               82,
               68,
               6,
               -20,
               -24,
               69,
               -18,
               44,
               -104,
               -102,
               55,
               43,
               9,
               -96,
               107,
               117,
               -101,
               114,
               -55,
               -112,
               93,
               -31,
               79
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1635189211 : -692116716) {
                  case -1635189211:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (806530144) {
                        case 806530144:
                           continue;
                        default:
                           throw null;
                     }
                  case -692116716:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a43658[var0] = var7;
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
      _b_7df039[0] = new byte[]{5, -28, -53, 58, -74, 11, 126, -96, -91, -118, 89, 112, -31, 122};
      _b_7df039[1] = new byte[]{-75, -121, -18, -88, 93, 121, 4, 62, 90, -89, 96, -19, 23, 0, 112, 27, -123, 127, -70, -46, -50, -3, -109, -126};
      _b_7df039[2] = new byte[]{-6, -85, -80, 22, 73, 67, 24, -126, 72};
      _b_7df039[3] = new byte[]{59, 111, 109, -32, -124, -104, -48};
      _b_7df039[4] = new byte[]{-116, -14, 18, 70, 104};
      _b_7df039[5] = new byte[]{55, -5, -51, 32, -57, 0};
   }

   private static void _native_clinit_5() {
      _c_a43658 = new String[6];
      _b_7df039 = new byte[6][];
      _str_chunk_0();
      _sec_9f54ff();
   }
}
