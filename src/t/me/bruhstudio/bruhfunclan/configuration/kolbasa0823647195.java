package t.me.bruhstudio.bruhfunclan.configuration;

import java.nio.charset.StandardCharsets;
import me.arial.api.configuration.Config;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.database.ConnectionInfo;
import t.me.bruhstudio.bruhfunclan.storage.SqlSettings;
import t.me.bruhstudio.bruhfunclan.storage.SqlStorage;

public class kolbasa0823647195 extends Config {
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
   private static String[] _c_77dc77;
   private static byte[][] _b_19e95f;

   public kolbasa0823647195(Plugin var1) {
      super(
         var1,
         new String(
            new char[]{
               (char)('騟' ^ '驛'),
               (char)('땜' ^ '딽'),
               (char)('콢' ^ '켖'),
               (char)('킿' ^ '탞'),
               (char)('鐦' ^ '鑄'),
               (char)(23448 ^ 23545),
               (char)(21076 ^ 21031),
               (char)(8499 ^ 8534),
               (char)(22085 ^ 22022),
               (char)(30789 ^ 30762),
               (char)('뺔' ^ '뻺'),
               (char)('몾' ^ '뫘'),
               (char)('덽' ^ '댔'),
               (char)(8934 ^ 8833)
            }
         )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_10();
   }

   @Override
   protected void checkDefault() {
      this._native_api_11();
   }

   public ConnectionInfo kolbasa6835749210() {
      switch ((2639 * 2640 & 1) != 0 ? 1207288047 : -694346439) {
         case -694346439:
            SqlSettings var1 = _jvm_bridge_12();
            return new ConnectionInfo(
               _jvm_bridge_13(var1), _jvm_bridge_14(var1), _jvm_bridge_15(var1), _jvm_bridge_16(var1), _jvm_bridge_17(var1), _jvm_bridge_18(var1)
            );
         case 1207288047:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_f2e306() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_785e27(int var0, int var1) {
      String var2 = _c_77dc77[var0];
      switch (var2 != null ? 1583779123 : -200749392) {
         case -200749392:
            byte[] var3 = _b_19e95f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               34, -126, -12, 84, 66, 35, -18, 6, 37, 88, -127, -90, -38, 31, -13, 30, 86, 80, -39, 121, -124, 97, 12, 64, 55, 89, -4, -80, -25, 69, -1, 2
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 232456078 : 298833167) {
                  case 232456078:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (769574041) {
                        case 769574041:
                           continue;
                        default:
                           throw null;
                     }
                  case 298833167:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_77dc77[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1583779123:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_19e95f[0] = new byte[]{127, -97, 69, 47, 92, 43, 84, 113, 55, 30, 61, -36, -35, 19};
      _b_19e95f[1] = new byte[]{104, -11, 99, -67, 16, 80, 45, -17, 111, 58, 7, 65, -116, 96, 100, -25, 82, 32, 91, -112, -52, 2, -99, -91};
      _b_19e95f[2] = new byte[]{87, -51, 58, 3, 116, 126, 54, 83, 13};
      _b_19e95f[3] = new byte[]{74, 78, -28, -11, 101, -30, -3};
      _b_19e95f[4] = new byte[]{-56, 116, -97, 83, -68};
      _b_19e95f[5] = new byte[]{19, 9, 65, 53, 115, -87};
   }

   private void _native_api_10() {
   }

   private void _native_api_11() {
      switch ((5332 * 5333 & 1) != 0 ? -2011219920 : -327843802) {
         case -2011219920:
            throw null;
         case -327843802:
            _jvm_bridge_20(
               this,
               new String(
                  new char[]{
                     (char)(10637 ^ 10720),
                     (char)(11831 ^ 11862),
                     (char)(22095 ^ 22049),
                     (char)('훞' ^ '횿'),
                     (char)('엸' ^ '얟'),
                     (char)('뿘' ^ '뾽'),
                     (char)('\ua636' ^ 'Ꙓ'),
                     (char)(22838 ^ 22811),
                     (char)(10291 ^ 10321),
                     (char)(13502 ^ 13511)
                  }
               ),
               new String(
                  new char[]{
                     (char)(17653 ^ 17542),
                     (char)('ꔃ' ^ 'ꕲ'),
                     (char)('볉' ^ '벥'),
                     (char)(11423 ^ 11442),
                     (char)('ꛝ' ^ 'ꚮ'),
                     (char)(16276 ^ 16369),
                     (char)('괲' ^ '굆'),
                     (char)('艔' ^ '舠'),
                     (char)('렝' ^ '롴'),
                     (char)(8684 ^ 8578),
                     (char)('뙙' ^ '똾'),
                     (char)('붶' ^ '뷅'),
                     (char)(13848 ^ 13878),
                     (char)('예' ^ '왱'),
                     (char)('\ue719' ^ '\ue774'),
                     (char)('\ue120' ^ '\ue14c')
                  }
               )
            );
            return;
         default:
            throw null;
      }
   }

   private static SqlSettings _jvm_bridge_12() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_13(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_14(SqlSettings var0) {
      return var0.host();
   }

   private static int _jvm_bridge_15(SqlSettings var0) {
      return var0.port();
   }

   private static String _jvm_bridge_16(SqlSettings var0) {
      return var0.database();
   }

   private static String _jvm_bridge_17(SqlSettings var0) {
      return var0.username();
   }

   private static String _jvm_bridge_18(SqlSettings var0) {
      return var0.password();
   }

   private static void _native_clinit_19() {
      _c_77dc77 = new String[6];
      _b_19e95f = new byte[6][];
      _str_chunk_0();
      _sec_f2e306();
   }

   private static void _jvm_bridge_20(kolbasa0823647195 var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }
}
