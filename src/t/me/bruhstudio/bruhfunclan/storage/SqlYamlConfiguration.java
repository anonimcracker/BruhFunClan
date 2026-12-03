package t.me.bruhstudio.bruhfunclan.storage;

import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public class SqlYamlConfiguration extends BoostedConfiguration {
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
   private static String[] _c_5bb6d8;
   private static byte[][] _b_6f2f95;

   public static YamlConfiguration loadConfiguration(File var0) {
      return _native_api_10(var0);
   }

   public static YamlConfiguration loadConfiguration(Reader var0) {
      return _native_api_11(var0);
   }

   public void load(File var1) throws IOException, InvalidConfigurationException {
      this._native_api_12(var1);
   }

   public void save(File var1) throws IOException {
      this._native_api_13(var1);
   }

   private static void _sec_698ad2() {
   }

   static {
      _native_clinit_14();
   }

   private static String _str_601573(int var0, int var1) {
      String var2 = _c_5bb6d8[var0];
      switch (var2 != null ? -270185445 : 793759328) {
         case -270185445:
            return var2;
         case 793759328:
            byte[] var3 = _b_6f2f95[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -16,
               -79,
               -78,
               -120,
               -51,
               -49,
               -40,
               119,
               -84,
               24,
               -80,
               -15,
               -65,
               101,
               74,
               61,
               -88,
               -32,
               77,
               -1,
               63,
               68,
               3,
               -83,
               -121,
               81,
               94,
               -65,
               -86,
               -33,
               95,
               111
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1771889634 : -90086262) {
                  case -90086262:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5bb6d8[var0] = var7;
                     return var7;
                  case 1771889634:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (986933212) {
                        case 986933212:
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
      _b_6f2f95[0] = new byte[]{-90, -33, 98, -76, -40, -76, 3, 71, -75, 45, 109, -52, -77, 26};
      _b_6f2f95[1] = new byte[]{94, 18, 71, 38, 123, 104, 121, -39, 2, -82, 84, 81, 13, -50, -65, -125, 72, 68, -83, 81, -109, -13, -16, 15};
      _b_6f2f95[2] = new byte[]{68, 93, 24, -104, 58, 49, 100, 101, 69};
      _b_6f2f95[3] = new byte[]{-56, 19, -58, 110, -70, 96, -81};
      _b_6f2f95[4] = new byte[]{-35, 58, -70, -56, -12};
      _b_6f2f95[5] = new byte[]{89, -1, 98, -82, 100, -128};
   }

   private static YamlConfiguration _native_api_10(File var0) {
      if ((8548 * 8549 & 1) != 0) {
         throw null;
      } else if (!_jvm_bridge_15(var0)) {
         return _jvm_bridge_16(var0);
      } else {
         SqlYamlConfiguration var1 = new SqlYamlConfiguration();

         try {
            _jvm_bridge_17(var1, var0);
            return var1;
         } catch (InvalidConfigurationException | IOException var4) {
            String var3 = var0.getName();
            throw new SqlStorageException(
               new String(
                     new char[]{
                        (char)('蘥' ^ '虦'),
                        (char)('뙛' ^ '똺'),
                        (char)('꼧' ^ '꽉'),
                        (char)('룇' ^ '뢩'),
                        (char)(29381 ^ 29354),
                        (char)('풄' ^ '퓰'),
                        (char)(16301 ^ 16269),
                        (char)(28467 ^ 28481),
                        (char)('譜' ^ '謹'),
                        (char)('갸' ^ '걙'),
                        (char)(20420 ^ 20384),
                        (char)(15213 ^ 15181),
                        (char)('뱀' ^ '밤'),
                        (char)('\ue587' ^ '\ue5e6'),
                        (char)(32523 ^ 32639),
                        (char)(21571 ^ 21538),
                        (char)(30163 ^ 30195),
                        (char)(6518 ^ 6418),
                        (char)(6575 ^ 6592),
                        (char)('쩋' ^ '쨨'),
                        (char)('ퟏ' ^ 'ힺ'),
                        (char)(25062 ^ 24971),
                        (char)('뙬' ^ '똉'),
                        (char)('먉' ^ '멧'),
                        (char)(5766 ^ 5874),
                        (char)(12387 ^ 12355)
                     }
                  )
                  + var3,
               var4
            );
         }
      }
   }

   private static YamlConfiguration _native_api_11(Reader var0) {
      if ((8847 * 8848 & 1) != 0) {
         throw null;
      } else {
         SqlYamlConfiguration var1 = new SqlYamlConfiguration();

         try {
            _jvm_bridge_18(var1, var0);
            return var1;
         } catch (InvalidConfigurationException | IOException var3) {
            throw new SqlStorageException(
               new String(
                  new char[]{
                     (char)(16943 ^ 17004),
                     (char)('藕' ^ '薴'),
                     (char)(8078 ^ 8160),
                     (char)(15272 ^ 15302),
                     (char)(22156 ^ 22243),
                     (char)(11131 ^ 11023),
                     (char)('镉' ^ '镩'),
                     (char)('븱' ^ '빕'),
                     (char)('\ue32b' ^ '\ue34e'),
                     (char)('髌' ^ '骯'),
                     (char)(13476 ^ 13515),
                     (char)('ꊬ' ^ 'ꋈ'),
                     (char)(31453 ^ 31416),
                     (char)('ꂿ' ^ 'ꂟ'),
                     (char)(30270 ^ 30298),
                     (char)(15404 ^ 15437),
                     (char)('\udaf7' ^ '\uda83'),
                     (char)('튧' ^ '틆'),
                     (char)(12222 ^ 12190),
                     (char)('퓴' ^ '풐'),
                     (char)(15094 ^ 15001),
                     (char)('휜' ^ '흿'),
                     (char)(15446 ^ 15395),
                     (char)('셾' ^ '섓'),
                     (char)(32483 ^ 32390),
                     (char)(13105 ^ 13151),
                     (char)(19170 ^ 19094)
                  }
               ),
               var3
            );
         }
      }
   }

   private void _native_api_12(File var1) {
      switch ((7113 * 7114 & 1) != 0 ? -954374604 : -455002909) {
         case -954374604:
            throw null;
         case -455002909:
            switch (!_jvm_bridge_19(var1) ? -178503897 : -1031721954) {
               case -1031721954:
                  String var2 = _jvm_bridge_20(var1);

                  _jvm_bridge_21(this, switch (var2 == null ? -282325126 : -1084473354) {
                     case -1084473354 -> var2;
                     case -282325126 -> {
                        yield "";
                        switch (1043875590) {
                           case 1043875590:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  });
                  return;
               case -178503897:
                  super.load(var1);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_13(File var1) {
      switch ((9674 * 9675 & 1) != 0 ? -2059006766 : 505569553) {
         case -2059006766:
            throw null;
         case 505569553:
            switch (!_jvm_bridge_22(var1) ? -1318825168 : -879956257) {
               case -1318825168:
                  super.save(var1);
                  return;
               case -879956257:
                  _jvm_bridge_24(var1, _jvm_bridge_23(this));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_14() {
      _c_5bb6d8 = new String[6];
      _b_6f2f95 = new byte[6][];
      _str_chunk_0();
      _sec_698ad2();
   }

   private static boolean _jvm_bridge_15(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static YamlConfiguration _jvm_bridge_16(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static void _jvm_bridge_17(SqlYamlConfiguration var0, File var1) {
      var0.load(var1);
   }

   private static void _jvm_bridge_18(SqlYamlConfiguration var0, Reader var1) {
      var0.load(var1);
   }

   private static boolean _jvm_bridge_19(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static String _jvm_bridge_20(File var0) {
      return SqlDocuments.readText(var0);
   }

   private static void _jvm_bridge_21(SqlYamlConfiguration var0, String var1) {
      var0.loadFromString(var1);
   }

   private static boolean _jvm_bridge_22(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static String _jvm_bridge_23(SqlYamlConfiguration var0) {
      return var0.saveToString();
   }

   private static void _jvm_bridge_24(File var0, String var1) {
      SqlDocuments.writeText(var0, var1);
   }
}
