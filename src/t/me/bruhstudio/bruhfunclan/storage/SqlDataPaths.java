package t.me.bruhstudio.bruhfunclan.storage;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.regex.Pattern;

public final class SqlDataPaths {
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
   private static final Pattern DATA = Pattern.compile(_str_3097bc(0, 981415596), 2);
   private static String[] _c_b281cc = new String[7];
   private static byte[][] _b_d4d3 = new byte[7][];

   private SqlDataPaths() {
   }

   public static boolean managed(File var0) {
      return _native_api_9(var0);
   }

   static {
      _str_chunk_0();
      _sec_643046();
   }

   private static void _sec_643046() {
   }

   private static Pattern _f_3a6a81() {
      return DATA;
   }

   private static String _str_3097bc(int var0, int var1) {
      String var2 = _c_b281cc[var0];
      switch (var2 != null ? -1680243439 : -1229415557) {
         case -1680243439:
            return var2;
         case -1229415557:
            byte[] var3 = _b_d4d3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               82, 101, 53, -18, 84, 117, 72, -90, -50, -81, 93, 14, -14, 25, 125, -81, 114, 44, 94, 89, 22, -76, 37, -92, 65, 23, -108, 29, -82, 86, 127, -44
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 113489847 : -636921053) {
                  case -636921053:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b281cc[var0] = var7;
                     return var7;
                  case 113489847:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (271725425) {
                        case 271725425:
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
      _b_d4d3[0] = new byte[]{-42, 108, 107, -3};
      _b_d4d3[1] = new byte[]{-110, 115, 27, 47, -41, 118, 109, 107, 65, -30, 126, -50, 104, 30};
      _b_d4d3[2] = new byte[]{-127, 40, 80, -127, -97, 60, 121, -55, 29, -9, 41, 111, 61, 92, 24, -48, -17, 102, 46, 54, -57, -19, 70, -57};
      _b_d4d3[3] = new byte[]{90, -94, -97, 123, 31, -96, -12, 49, -101};
      _b_d4d3[4] = new byte[]{106, 7, -11, -55, 35, 26, -117};
      _b_d4d3[5] = new byte[]{96, -14, 61, -94, 114};
      _b_d4d3[6] = new byte[]{90, 117, 114, 9, 92, 100};
   }

   private static boolean _native_api_9(File var0) {
      switch ((6443 * 6444 & 1) != 0 ? -22978567 : -284344571) {
         case -284344571:
            Path var1 = _jvm_bridge_11(_jvm_bridge_10());
            Path var2 = var0.toPath().toAbsolutePath().normalize();

            return ((switch (var2.startsWith(var1) ? -557596571 : 1712065373) {
               case -557596571 -> {
                  switch (_jvm_bridge_12()
                        .matcher(var1.relativize(var2).toString().replace((char)(-103167440 + 103167532), (char)(-223818434 + 223818481)))
                        .matches()
                     ? -1579783646
                     : -360203377) {
                     case -1579783646:
                        yield -205596897 + 205596898;
                        switch (1987076935) {
                           case 1987076935:
                           default:
                              throw null;
                        }
                     case -360203377:
                        break;
                     default:
                        throw null;
                  }
               }
               case 1712065373 -> -1597921966 ^ -1597921966;
               default -> throw null;
            }) != 0);
         case -22978567:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlSettings _jvm_bridge_10() {
      return SqlStorage.settings();
   }

   private static Path _jvm_bridge_11(SqlSettings var0) {
      return var0.root();
   }

   private static Pattern _jvm_bridge_12() {
      return _f_3a6a81();
   }
}
