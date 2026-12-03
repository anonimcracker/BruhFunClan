package t.me.bruhstudio.bruhfunclan.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public record SqlSettings(
   Path root,
   boolean mysql,
   String host,
   int port,
   String database,
   String username,
   String password,
   String sslMode,
   String tablePrefix,
   Path sqliteDirectory,
   Map<String, String> sqliteFiles,
   int maximumPoolSize,
   long connectionTimeout,
   long idleTimeout,
   long maxLifetime,
   boolean importLegacy
) {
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
   private static String[] _c_a496ad;
   private static byte[][] _b_a678ec;

   public static SqlSettings load(JavaPlugin var0) {
      return _native_api_36(var0);
   }

   public String backend() {
      return this._native_api_37();
   }

   public String dataset(File var1) {
      return this._native_api_38(var1);
   }

   public Path sqliteFile(File var1) {
      return this._native_api_39(var1);
   }

   public String url(File var1) {
      return this._native_api_40(var1);
   }

   public Properties properties() {
      return this._native_api_41();
   }

   public String driver() {
      return this._native_api_42();
   }

   @Override
   public final String toString() {
      return this._native_api_43();
   }

   @Override
   public final int hashCode() {
      return this._native_api_44();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_45(var1);
   }

   public Path root() {
      return this._native_api_46();
   }

   public boolean mysql() {
      return this._native_api_47();
   }

   public String host() {
      return this._native_api_48();
   }

   public int port() {
      return this._native_api_49();
   }

   public String database() {
      return this._native_api_50();
   }

   public String username() {
      return this._native_api_51();
   }

   public String password() {
      return this._native_api_52();
   }

   public String sslMode() {
      return this._native_api_53();
   }

   public String tablePrefix() {
      return this._native_api_54();
   }

   public Path sqliteDirectory() {
      return this._native_api_55();
   }

   public Map<String, String> sqliteFiles() {
      return this._native_api_56();
   }

   public int maximumPoolSize() {
      return this._native_api_57();
   }

   public long connectionTimeout() {
      return this._native_api_58();
   }

   public long idleTimeout() {
      return this._native_api_59();
   }

   public long maxLifetime() {
      return this._native_api_60();
   }

   public boolean importLegacy() {
      return this._native_api_61();
   }

   private static void _sec_843aff() {
   }

   static {
      _native_clinit_62();
   }

   private static String _str_2f93e5(int var0, int var1) {
      String var2 = _c_a496ad[var0];
      switch (var2 != null ? 1003345684 : 1498609341) {
         case 1003345684:
            return var2;
         case 1498609341:
            byte[] var3 = _b_a678ec[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -95,
               -51,
               -97,
               96,
               -102,
               80,
               23,
               -119,
               71,
               -72,
               -101,
               -121,
               107,
               79,
               68,
               -95,
               6,
               66,
               0,
               41,
               -9,
               -20,
               -26,
               -49,
               2,
               -44,
               88,
               114,
               17,
               -128,
               -126,
               -103
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1966529440 : 37203802) {
                  case 37203802:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a496ad[var0] = var7;
                     return var7;
                  case 1966529440:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1226989331) {
                        case 1226989331:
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
      _b_a678ec[0] = new byte[]{94, -55, -45, 1, 101, 64, 67, -79, -94, -93, -36, -72, -55, 67, 9, -127};
      _b_a678ec[1] = new byte[]{77, 49, -21, -39, 113, -93, 100};
      _b_a678ec[2] = new byte[]{-43, 39, -68, 121, -23, -82};
      _b_a678ec[3] = new byte[]{9, -77, 106, -121, 51};
      _b_a678ec[4] = new byte[]{
         -104,
         -43,
         13,
         121,
         -93,
         92,
         -99,
         -55,
         100,
         -65,
         2,
         -64,
         15,
         95,
         -41,
         -7,
         118,
         11,
         -100,
         124,
         -34,
         -18,
         125,
         -107,
         44,
         -99,
         -53,
         51,
         40,
         -99,
         92,
         -49,
         -114,
         -124,
         18,
         37,
         -68,
         80,
         -99,
         -40,
         45,
         -66,
         23,
         -109,
         76,
         95,
         -55,
         -28,
         32
      };
      _b_a678ec[5] = new byte[]{-72, 31, -39, 74, -126, -43, 74, -67, 64, 103};
      _b_a678ec[6] = new byte[]{70, -106, -59, -73, 124, 23, 74, 94, -96};
      _b_a678ec[7] = new byte[]{71, 98, 72, 14, 125, -88, -61, -7, -66, 26};
      _b_a678ec[8] = new byte[]{-39, -17, 112, -84, -29, 37, -17, 85, 38, -126, 101, 91, 13, 113};
      _b_a678ec[9] = new byte[]{45, -77, 56, -46, 23, 121, -73, 43, -60, -45, 42, 105, -6, 58, -11, 4, -114, 61};
      _b_a678ec[10] = new byte[]{-78};
      _b_a678ec[11] = new byte[]{33, 119, -16, -102, 0, -90, 15, 57, -79, 90, -9, 61, -20, -49, 90, 124, -126, -76, 31, -126};
      _b_a678ec[12] = new byte[]{-23, -75, 8, 60, -56, 100, -9, -97, 121, -104, 126, -123, 85, 11, -123, -74, 57, 109, -114, 114};
      _b_a678ec[13] = new byte[]{-122, -32, 67, 94, -89, 49, -68, -3, 22, -51, 53, -98, 108, 51, -103, -42, 72, 115};
      _b_a678ec[14] = new byte[]{
         -36,
         -39,
         -38,
         -90,
         -25,
         80,
         74,
         22,
         32,
         -77,
         -43,
         31,
         75,
         83,
         0,
         38,
         50,
         7,
         64,
         -84,
         -113,
         -24,
         -93,
         77,
         104,
         -111,
         60,
         -32,
         76,
         -76,
         -25,
         82,
         -57,
         -57,
         -59,
         -1,
         -72,
         21,
         78,
         13,
         59,
         -87,
         -98,
         76,
         1,
         75,
         25,
         43,
         106,
         70,
         90,
         -89,
         -39,
         -26,
         -67,
         4,
         120,
         -48,
         19,
         -11,
         122,
         -56,
         -37,
         0,
         -54,
         -50,
         -33,
         -13
      };
   }

   private static void _str_chunk_1() {
      _b_a678ec[15] = new byte[]{70, -71, -115, 24, 124, 115, 5, -13, -95, -104, -105, -31, -123, 39};
      _b_a678ec[16] = new byte[]{70, -8, -108, -114, 123, 96, 10, 98};
      _b_a678ec[17] = new byte[]{-15, 19, 85, -21, -33, -114, -54, 1, 3};
      _b_a678ec[18] = new byte[]{33, -65, 9, 102, 1, 53, -107, -98};
      _b_a678ec[19] = new byte[]{9, -121, -14, -37, 34, 6, 119, 56, -8};
      _b_a678ec[20] = new byte[]{99, -113, -69, 57, 72, 14, 62, -48, -105, -6, -93, -61, -74, 28, 107};
      _b_a678ec[21] = new byte[]{
         104,
         -76,
         94,
         -5,
         83,
         61,
         -50,
         75,
         -108,
         -34,
         81,
         66,
         -1,
         62,
         -124,
         123,
         -122,
         106,
         -60,
         -15,
         59,
         -123,
         39,
         16,
         -36,
         -4,
         -122,
         -73,
         -57,
         -91,
         66,
         64,
         127,
         -96
      };
      _b_a678ec[22] = new byte[]{-35, -66, 22, -35, -31, 55, -36, 57, 33, -56, 27, 48, 16, 34, -45, 12};
      _b_a678ec[23] = new byte[]{69};
      _b_a678ec[24] = new byte[]{-35, 83, -32, -112, -31, -38, 42, 118, 33, 59, -19, 109};
      _b_a678ec[25] = new byte[]{-91, 119, -90, 46, -97, -67, 40, -59, 75, 9, -65, -39, 111, -23};
      _b_a678ec[26] = new byte[]{4, 42, 110, 76, 62, -32, -27, -75, -4, 85, 110, -75, -47, -75};
      _b_a678ec[27] = new byte[]{-85, -51, 10, -17, -50, 82, -116, 18, 84, -70, 20, 9, 60, 83, -41, 56, 25};
      _b_a678ec[28] = new byte[]{25, -127, -62, 14, 124, 16, 74, -27, -31, -2, -54, -15, -54, 3, 24, -114, -70, 8, 95, 78, 80, -70, -96, -32, -89, -124};
      _b_a678ec[29] = new byte[]{78, 33, -103, -84, 43, -70, 26, 69, -67, 22, -122, 78, -103, -87, 66, 116, -19, -20, 4, -6};
   }

   private static void _str_chunk_2() {
      _b_a678ec[30] = new byte[]{-99, 54, 80, -54, -8, -87, -42, 55, 98, 65, 78, 44, 10, -73, -115, 1, 47, -94, -55, -126, -34, 85, 43, 122};
      _b_a678ec[31] = new byte[]{-119, -27, 96, 118, -66, 101, -26, -126, 108, -41, 106, -114, 94, 97, -82, -79, 110, 111, -3, 42, -45, -50, 7};
      _b_a678ec[32] = new byte[]{-20, -63, 62, -124, -5, 73, -8, 111, 38, -76, 48, 45, 22, 83, -25, 6, 123, 74, -69, -41, -112, -17, 78, 54, 34, -64, -6, -108};
      _b_a678ec[33] = new byte[]{100, -88, -7, 100, 126, 42, 61, -6, -23, -82, -91, -13, -34};
      _b_a678ec[34] = new byte[]{-38, 124, -54, 83, -32, -107, 77};
      _b_a678ec[35] = new byte[]{-93, 78, 104, -96, -7, -82, -105};
      _b_a678ec[36] = new byte[]{
         114,
         -43,
         26,
         114,
         29,
         74,
         -103,
         -114,
         -41,
         -79,
         51,
         -102,
         -3,
         91,
         -51,
         -69,
         -99,
         94,
         -48,
         15,
         86,
         -47,
         38,
         -124,
         -47,
         -52,
         -38,
         111,
         -118,
         -98,
         12,
         -98,
         61,
         -39,
         28,
         80,
         0,
         71,
         -106,
         -101,
         -58,
         -86,
         25,
         -102,
         -93,
         65,
         -35,
         -76,
         -53,
         84,
         -113,
         110,
         93,
         -11,
         98,
         -46,
         -47,
         -52,
         -38,
         111,
         -118,
         -98,
         12,
         -98,
         0,
         -33,
         31,
         118,
         0,
         94,
         -114,
         -57
      };
      _b_a678ec[37] = new byte[]{80, -127, -43, -111, 38, 10, 70, 79, -7, -22, -37, 122, -55, 4, 92};
      _b_a678ec[38] = new byte[]{-106, 122, -17, 60, -28, -15, 70, -52, 58, 26, -18, -26, 15, -4, 42, -8, 114, -25, 33, 127, -121, 86, -119, -102};
      _b_a678ec[39] = new byte[]{26, 99, -66, 83};
      _b_a678ec[40] = new byte[]{53, 67, 115, -15, 77, -53, -16, 20, -100, 109, 122, 23, -91, -48};
      _b_a678ec[41] = new byte[]{60, -34, 41, 19, 31, 71, -11, -6, -38, -66, 60, -6, -22, 84, -14, -62, -43, 86, -93, 90, 104, -21, 86, -80};
      _b_a678ec[42] = new byte[]{-107, -70, -41, -84, -19, 53, 73, 71, 46};
      _b_a678ec[43] = new byte[]{70, -50, -118, -38, 50, 94, 1};
      _b_a678ec[44] = new byte[]{18, 40, 85, 124, 61};
   }

   private static void _str_chunk_3() {
      _b_a678ec[45] = new byte[]{65, -39, 11, -117, 122, 69};
   }

   private static SqlSettings _native_api_36(JavaPlugin var0) {
      if ((9677 * 9678 & 1) != 0) {
         throw null;
      } else {
         Path var1 = var0.getDataFolder().toPath().toAbsolutePath().normalize();

         try {
            Files.createDirectories(var1);
            Path var2 = var1.resolve(_str_2f93e5(0, 1277195660));
            if (!Files.exists(var2)) {
               var0.saveResource(_str_2f93e5(0, 1277195660), ((-211005245 + 211005245) != 0));
            }

            YamlConfiguration var3 = _jvm_bridge_63(var2.toFile());
            String var4 = var3.getString(_str_2f93e5(1, -770204274), _str_2f93e5(2, 1884265223)).toLowerCase(Locale.ROOT);
            if (!Set.of(_str_2f93e5(2, 1884265223), _str_2f93e5(3, -1769601083)).contains(var4)) {
               throw new IllegalArgumentException(_str_2f93e5(4, 889088330));
            } else {
               String var5 = var3.getString(_str_2f93e5(5, 1530243956), _str_2f93e5(6, -110269994));
               int var6 = var3.getInt(_str_2f93e5(7, 530896523), -201579066 + 201582372);
               String var7 = var3.getString(_str_2f93e5(8, -1113826539), var0.getName().toLowerCase(Locale.ROOT));
               String var10001 = _str_2f93e5(9, -1009514527);
               String var16 = var0.getName().toLowerCase(Locale.ROOT);
               String var8 = var3.getString(var10001, var16 + _str_2f93e5(10, 1644889164));
               if (var5.matches(_str_2f93e5(11, -2143101989))
                  && var6 >= -228684406 + 228684407
                  && var6 <= (-569368851 ^ -569319150)
                  && var7.matches(_str_2f93e5(12, 649730323))
                  && var8.matches(_str_2f93e5(13, 1156664444))) {
                  String var9 = var3.getString(_str_2f93e5(15, 157355402), _str_2f93e5(16, -1353155421)).toUpperCase(Locale.ROOT);
                  if (!Set.of(
                        _str_2f93e5(16, -1353155421),
                        _str_2f93e5(17, -846230528),
                        _str_2f93e5(18, 1405564882),
                        _str_2f93e5(19, -230748162),
                        _str_2f93e5(20, 276170644)
                     )
                     .contains(var9)) {
                     throw new IllegalArgumentException(_str_2f93e5(21, -1230174022));
                  } else {
                     String var10 = var3.getString(_str_2f93e5(22, -723189233), _str_2f93e5(23, 2061254602));
                     Path var11 = Path.of(var10);
                     if (!var11.isAbsolute()) {
                        var11 = var1.resolve(var11);
                     }

                     var11 = var11.normalize();
                     LinkedHashMap var12 = new LinkedHashMap();
                     ConfigurationSection var13 = var3.getConfigurationSection(_str_2f93e5(24, -1726746865));
                     if (var13 != null) {
                        for (String var15 : var13.getKeys(((-1672195830 ^ -1672195830) != 0))) {
                           var12.put(var15, var13.getString(var15));
                        }
                     }

                     return new SqlSettings(
                        var1,
                        var4.equals(_str_2f93e5(3, -1769601083)),
                        var5,
                        var6,
                        var7,
                        var3.getString(_str_2f93e5(25, 1061864297), ""),
                        var3.getString(_str_2f93e5(26, 1568841416), ""),
                        var9,
                        var8,
                        var11,
                        Map.copyOf(var12),
                        Math.max(
                           -159979542 ^ -159979541,
                           Math.min(
                              1730878089 ^ 1730878153, var3.getInt(_str_2f93e5(27, -470126726), (187030467 ^ -187030463) + ((187030467 & -187030463) << 1))
                           )
                        ),
                        Math.max(
                           7365482942299022563L ^ 7365482942299023115L, var3.getLong(_str_2f93e5(28, 36840392), 6804622051017987518L ^ 6804622051017994926L)
                        ),
                        Math.max(
                           3350286215740905801L ^ 3350286215740915289L, var3.getLong(_str_2f93e5(29, -1603697761), -548917807370560469L ^ -548917807371011093L)
                        ),
                        Math.max(
                           -1294293853055384580L ^ -1294293853055355188L,
                           var3.getLong(_str_2f93e5(30, -962554804), 7477407138397017233L ^ 7477407138395235281L)
                        ),
                        var3.getBoolean(_str_2f93e5(31, 1687699781), ((-160910631 + 160910632) != 0))
                     );
                  }
               } else {
                  throw new IllegalArgumentException(_str_2f93e5(14, -349608690));
               }
            }
         } catch (IOException var17) {
            throw new SqlStorageException(_str_2f93e5(32, -1966117618), var17);
         }
      }
   }

   private String _native_api_37() {
      switch ((9043 * 9044 & 1) != 0 ? -882704033 : 1334568227) {
         case -882704033:
            throw null;
         case 1334568227:
            return switch (this.mysql ? -1186404398 : -1100437741) {
               case -1186404398 -> {
                  yield new String(new char[]{(char)('ꉓ' ^ 'ꈾ'), (char)(16479 ^ 16422), (char)(23159 ^ 23044), (char)('\ue2ee' ^ '\ue29f'), (char)('뒣' ^ '듏')});
                  switch (-745344704) {
                     case -745344704:
                     default:
                        throw null;
                  }
               }
               case -1100437741 -> new String(
               new char[]{
                  (char)(29240 ^ 29259), (char)(25077 ^ 24964), (char)(24937 ^ 24837), (char)(27111 ^ 27022), (char)(14105 ^ 14189), (char)(26734 ^ 26635)
               }
            );
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private String _native_api_38(File var1) {
      if ((257 * 258 & 1) != 0) {
         throw null;
      } else {
         Path var2 = var1.toPath().toAbsolutePath().normalize();
         String var3 = var2.startsWith(this.root) ? this.root.relativize(var2).toString() : var2.getFileName().toString();
         var3 = var3.replace((char)(-265837314 + 265837406), (char)(-60602534 + 60602581)).toLowerCase(Locale.ROOT);
         String var4 = var3.replaceFirst(
               new String(
                  new char[]{
                     (char)('덚' ^ '덲'),
                     (char)('ꎱ' ^ 'ꎎ'),
                     (char)('薦' ^ '藏'),
                     (char)(6475 ^ 6498),
                     (char)(32051 ^ 32111),
                     (char)('ꋓ' ^ 'ꋽ'),
                     (char)(31611 ^ 31571),
                     (char)(14257 ^ 14293),
                     (char)('\ued2c' ^ '\ued4e'),
                     (char)(8039 ^ 7963),
                     (char)('\ue79b' ^ '\ue7e8'),
                     (char)('쯄' ^ '쮵'),
                     (char)('쿊' ^ '쾦'),
                     (char)(16397 ^ 16484),
                     (char)(31592 ^ 31516),
                     (char)('讏' ^ '诪'),
                     (char)('\uee6d' ^ '\uee11'),
                     (char)(31044 ^ 31031),
                     (char)('쫷' ^ '쪆'),
                     (char)(27474 ^ 27454),
                     (char)('\ue55a' ^ '\ue533'),
                     (char)('ꐮ' ^ 'ꑚ'),
                     (char)('\ued74' ^ '\ued11'),
                     (char)(4608 ^ 4659),
                     (char)(11720 ^ 11700),
                     (char)('ꞻ' ^ 'Ꟗ'),
                     (char)('ꚋ' ^ '\ua6fd'),
                     (char)(15820 ^ 15760),
                     (char)('隝' ^ '隳'),
                     (char)(21549 ^ 21577),
                     (char)(5367 ^ 5269),
                     (char)(24870 ^ 24847),
                     (char)('駲' ^ '駖')
                  }
               ),
               ""
            )
            .replaceAll(_str_2f93e5(33, 688339870), _str_2f93e5(10, 1644889164))
            .replaceAll(_str_2f93e5(34, 1333718565), "");

         try {
            String var5 = HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(_str_2f93e5(35, -306787503)).digest(var3.getBytes(StandardCharsets.UTF_8)),
                  (100231975 ^ -100231975) + ((100231975 & -100231975) << 1),
                  (211390484 ^ -211390478) + ((211390484 & -211390478) << 1)
               );
            String var6 = var4.substring((78700917 ^ -78700917) + ((78700917 & -78700917) << 1), Math.min(292863079 ^ 292863103, var4.length()));
            return var6 + _str_2f93e5(10, 1644889164) + var5;
         } catch (Exception var8) {
            throw new IllegalStateException(var8);
         }
      }
   }

   private Path _native_api_39(File var1) {
      switch ((6026 * 6027 & 1) != 0 ? -889923810 : -1353282233) {
         case -1353282233:
            String var2 = _jvm_bridge_64(this, var1);
            String var3 = this.sqliteFiles.get(var2);
            switch (var3 != null ? 785034925 : -1107512199) {
               case 785034925:
                  switch (!var3.isBlank() ? -1102518655 : -970150232) {
                     case -1102518655:
                        Path var6 = Path.of(var3);

                        return (switch (var6.isAbsolute() ? 618145188 : -1866313621) {
                           case -1866313621 -> this.sqliteDirectory.resolve(var6);
                           case 618145188 -> {
                              yield var6;
                              switch (1827619373) {
                                 case 1827619373:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        }).normalize();
                     case -970150232:
                        break;
                     default:
                        throw null;
                  }
               case -1107512199:
                  Path var4 = var1.toPath().toAbsolutePath().normalize();

                  Path var5 = switch (var4.startsWith(this.root) ? -1306672312 : -1764073047) {
                     case -1764073047 -> var4.getFileName();
                     case -1306672312 -> {
                        yield this.root.relativize(var4);
                        switch (-1124003420) {
                           case -1124003420:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  return this.sqliteDirectory.resolve(var5).normalize();
               default:
                  throw null;
            }
         case -889923810:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_40(File var1) {
      switch ((7151 * 7152 & 1) != 0 ? 836142279 : -1841082026) {
         case -1841082026:
            switch (!this.mysql ? 681512406 : 53727716) {
               case 53727716:
                  String var10000 = this.host;
                  int var10001 = this.port;
                  String var10002 = this.database;
                  String var10003 = this.sslMode;
                  long var10004 = this.connectionTimeout;
                  long var8 = Math.max(this.connectionTimeout, -5135535104715822679L ^ -5135535104715842407L);
                  long var6 = var10004;
                  String var5 = var10003;
                  String var4 = var10002;
                  int var3 = var10001;
                  String var10 = var10000;
                  return new String(
                        new char[]{
                           (char)(9986 ^ 10088),
                           (char)(18487 ^ 18515),
                           (char)('뽤' ^ '뼆'),
                           (char)(31302 ^ 31269),
                           (char)('꠨' ^ 'ꠒ'),
                           (char)('詨' ^ '訅'),
                           (char)(26964 ^ 26925),
                           (char)('뷉' ^ '붺'),
                           (char)('\uef4c' ^ '\uef3d'),
                           (char)(21598 ^ 21554),
                           (char)(32164 ^ 32158),
                           (char)('\ueaf1' ^ '\ueade'),
                           (char)('뀟' ^ '뀰')
                        }
                     )
                     + var10
                     + new String(new char[]{(char)('뱢' ^ '뱘')})
                     + var3
                     + new String(new char[]{(char)(6696 ^ 6663)})
                     + var4
                     + new String(
                        new char[]{
                           (char)('뉪' ^ '뉕'),
                           (char)('쫤' ^ '쪗'),
                           (char)('\ueb4e' ^ '\ueb3d'),
                           (char)(29031 ^ 28939),
                           (char)(12030 ^ 11955),
                           (char)('훃' ^ '횬'),
                           (char)(27700 ^ 27728),
                           (char)('쎯' ^ '쏊'),
                           (char)(5533 ^ 5536)
                        }
                     )
                     + var5
                     + _str_2f93e5(36, 1944943605)
                     + var6
                     + _str_2f93e5(37, -1843052585)
                     + var8
                     + _str_2f93e5(38, 807196177);
               case 681512406:
                  String var2 = String.valueOf(_jvm_bridge_65(this, var1));
                  return new String(
                        new char[]{
                           (char)('镁' ^ '锫'),
                           (char)(10443 ^ 10415),
                           (char)(30119 ^ 30149),
                           (char)('휿' ^ '흜'),
                           (char)(24280 ^ 24290),
                           (char)(14238 ^ 14317),
                           (char)('閚' ^ '闫'),
                           (char)('춲' ^ '췞'),
                           (char)('鵆' ^ '鴯'),
                           (char)('ꃛ' ^ 'ꂯ'),
                           (char)('蛵' ^ '蚐'),
                           (char)(15195 ^ 15201)
                        }
                     )
                     + var2;
               default:
                  throw null;
            }
         case 836142279:
            throw null;
         default:
            throw null;
      }
   }

   private Properties _native_api_41() {
      switch ((9473 * 9474 & 1) != 0 ? -2104905556 : -135895206) {
         case -2104905556:
            throw null;
         case -135895206:
            Properties var1 = new Properties();
            switch (this.mysql ? -1743906753 : 1046240464) {
               case -1743906753:
                  var1.setProperty(
                     new String(new char[]{(char)('\ueb77' ^ '\ueb02'), (char)(5092 ^ 5015), (char)('돿' ^ '뎚'), (char)(19280 ^ 19234)}), this.username
                  );
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)('벼' ^ '볌'),
                           (char)('ꁷ' ^ 'ꀖ'),
                           (char)('\ue4a4' ^ '\ue4d7'),
                           (char)('죤' ^ '좗'),
                           (char)('젵' ^ '졂'),
                           (char)(20118 ^ 20217),
                           (char)('평' ^ '펻'),
                           (char)('躏' ^ '軫')
                        }
                     ),
                     this.password
                  );
                  switch (-1172857008) {
                     case -1172857008:
                        return var1;
                     default:
                        throw null;
                  }
               case 1046240464:
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)('餀' ^ '饢'),
                           (char)(17896 ^ 17821),
                           (char)('鏅' ^ '鎶'),
                           (char)(8333 ^ 8436),
                           (char)('\ue126' ^ '\ue179'),
                           (char)(17580 ^ 17624),
                           (char)(25200 ^ 25113),
                           (char)('鑘' ^ '鐵'),
                           (char)(17087 ^ 17114),
                           (char)('쓞' ^ '쒱'),
                           (char)(26564 ^ 26545),
                           (char)(8849 ^ 8933)
                        }
                     ),
                     new String(new char[]{(char)(16548 ^ 16533), (char)('\uee9c' ^ '\ueeac'), (char)(17607 ^ 17655), (char)('렓' ^ '렣'), (char)(6310 ^ 6294)})
                  );
                  var1.setProperty(
                     new String(
                        new char[]{
                           (char)('裑' ^ '袷'),
                           (char)(29312 ^ 29423),
                           (char)(32009 ^ 32123),
                           (char)(8837 ^ 8928),
                           (char)('艤' ^ '舍'),
                           (char)('铷' ^ '钐'),
                           (char)('鍋' ^ '錥'),
                           (char)('밽' ^ '뱢'),
                           (char)('믆' ^ '뮭'),
                           (char)(30227 ^ 30326),
                           (char)(4573 ^ 4516),
                           (char)(12751 ^ 12732)
                        }
                     ),
                     _str_2f93e5(39, 1448402127)
                  );
                  return var1;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_42() {
      switch ((9958 * 9959 & 1) != 0 ? 722874946 : -1672277207) {
         case -1672277207:
            return switch (this.mysql ? 1103839296 : 615402879) {
               case 615402879 -> new String(
               new char[]{
                  (char)(19494 ^ 19529),
                  (char)(27244 ^ 27166),
                  (char)('샆' ^ '삡'),
                  (char)(9815 ^ 9849),
                  (char)(7391 ^ 7340),
                  (char)(24657 ^ 24608),
                  (char)(12705 ^ 12749),
                  (char)(19438 ^ 19335),
                  (char)(13977 ^ 14061),
                  (char)('쑳' ^ '쐖'),
                  (char)('錃' ^ '錭'),
                  (char)(32333 ^ 32263),
                  (char)('ꐓ' ^ 'ꑗ'),
                  (char)('鳽' ^ '鲿'),
                  (char)(22383 ^ 22316)
               }
            );
               case 1103839296 -> {
                  yield new String(
                     new char[]{
                        (char)(10818 ^ 10785),
                        (char)('辸' ^ '迗'),
                        (char)('잹' ^ '쟔'),
                        (char)('퐭' ^ '퐃'),
                        (char)('똼' ^ '뙑'),
                        (char)(9058 ^ 8987),
                        (char)('軙' ^ '躪'),
                        (char)('쐯' ^ '쑞'),
                        (char)(18990 ^ 19010),
                        (char)('씮' ^ '씀'),
                        (char)(13120 ^ 13091),
                        (char)('鱻' ^ '鰑'),
                        (char)(23176 ^ 23206),
                        (char)(16205 ^ 16167),
                        (char)(11889 ^ 11797),
                        (char)(30630 ^ 30660),
                        (char)('蔬' ^ '蕏'),
                        (char)('뺣' ^ '뺍'),
                        (char)(19437 ^ 19369),
                        (char)('\ue352' ^ '\ue320'),
                        (char)('\ue1bd' ^ '\ue1d4'),
                        (char)('풮' ^ '퓘'),
                        (char)(10194 ^ 10167),
                        (char)(30799 ^ 30781)
                     }
                  );
                  switch (1120289004) {
                     case 1120289004:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 722874946:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((3020 * 3021 & 1) != 0 ? -779924452 : 1478172369) {
         case -779924452:
            throw null;
         case 1478172369:
            return _jvm_bridge_66(this);
         default:
            throw null;
      }
   }

   private int _native_api_44() {
      switch ((1882 * 1883 & 1) != 0 ? 293926676 : -904516650) {
         case -904516650:
            return _jvm_bridge_67(this);
         case 293926676:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_45(Object var1) {
      switch ((324 * 325 & 1) != 0 ? 583579572 : -926221093) {
         case -926221093:
            return _jvm_bridge_68(this, var1);
         case 583579572:
            throw null;
         default:
            throw null;
      }
   }

   private Path _native_api_46() {
      switch ((729 * 730 & 1) != 0 ? -132606238 : -1264448356) {
         case -1264448356:
            return this.root;
         case -132606238:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_47() {
      switch ((7816 * 7817 & 1) != 0 ? 31633965 : -516895859) {
         case -516895859:
            return this.mysql;
         case 31633965:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_48() {
      switch ((4877 * 4878 & 1) != 0 ? -130437894 : -846522441) {
         case -846522441:
            return this.host;
         case -130437894:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_49() {
      switch ((110 * 111 & 1) != 0 ? -253120557 : -152123849) {
         case -253120557:
            throw null;
         case -152123849:
            return this.port;
         default:
            throw null;
      }
   }

   private String _native_api_50() {
      switch ((5472 * 5473 & 1) != 0 ? 1769157077 : 1766238143) {
         case 1766238143:
            return this.database;
         case 1769157077:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_51() {
      switch ((5901 * 5902 & 1) != 0 ? 1220536722 : -1191007588) {
         case -1191007588:
            return this.username;
         case 1220536722:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_52() {
      switch ((177 * 178 & 1) != 0 ? -721113194 : -775017958) {
         case -775017958:
            return this.password;
         case -721113194:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_53() {
      switch ((1993 * 1994 & 1) != 0 ? 1916566216 : -1492684104) {
         case -1492684104:
            return this.sslMode;
         case 1916566216:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_54() {
      switch ((2742 * 2743 & 1) != 0 ? -170163369 : -209836812) {
         case -209836812:
            return this.tablePrefix;
         case -170163369:
            throw null;
         default:
            throw null;
      }
   }

   private Path _native_api_55() {
      switch ((8426 * 8427 & 1) != 0 ? 4081082 : 297955239) {
         case 4081082:
            throw null;
         case 297955239:
            return this.sqliteDirectory;
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_56() {
      switch ((4695 * 4696 & 1) != 0 ? -22662398 : -869922104) {
         case -869922104:
            return this.sqliteFiles;
         case -22662398:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_57() {
      switch ((2882 * 2883 & 1) != 0 ? 815762854 : 26696167) {
         case 26696167:
            return this.maximumPoolSize;
         case 815762854:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_58() {
      switch ((1638 * 1639 & 1) != 0 ? -203757054 : 1117119427) {
         case -203757054:
            throw null;
         case 1117119427:
            return this.connectionTimeout;
         default:
            throw null;
      }
   }

   private long _native_api_59() {
      switch ((9918 * 9919 & 1) != 0 ? -1275225216 : -1406445453) {
         case -1406445453:
            return this.idleTimeout;
         case -1275225216:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_60() {
      switch ((6976 * 6977 & 1) != 0 ? -192790530 : -873658354) {
         case -873658354:
            return this.maxLifetime;
         case -192790530:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_61() {
      switch ((1042 * 1043 & 1) != 0 ? -1966657677 : 1236373665) {
         case -1966657677:
            throw null;
         case 1236373665:
            return this.importLegacy;
         default:
            throw null;
      }
   }

   private static void _native_clinit_62() {
      _c_a496ad = new String[46];
      _b_a678ec = new byte[46][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_843aff();
   }

   private static YamlConfiguration _jvm_bridge_63(File var0) {
      return ConfigApi.loadConfiguration(var0);
   }

   private static String _jvm_bridge_64(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static Path _jvm_bridge_65(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_66(SqlSettings var0) {
      return ("SqlSettings[root=" + (var0).root() + ", mysql=" + (var0).mysql() + ", host=" + (var0).host() + ", port=" + (var0).port() + ", database=" + (var0).database() + ", username=" + (var0).username() + ", password=" + (var0).password() + ", sslMode=" + (var0).sslMode() + ", tablePrefix=" + (var0).tablePrefix() + ", sqliteDirectory=" + (var0).sqliteDirectory() + ", sqliteFiles=" + (var0).sqliteFiles() + ", maximumPoolSize=" + (var0).maximumPoolSize() + ", connectionTimeout=" + (var0).connectionTimeout() + ", idleTimeout=" + (var0).idleTimeout() + ", maxLifetime=" + (var0).maxLifetime() + ", importLegacy=" + (var0).importLegacy() + "]");
   }

   private static int _jvm_bridge_67(SqlSettings var0) {
      return java.util.Objects.hash((var0).root(), (var0).mysql(), (var0).host(), (var0).port(), (var0).database(), (var0).username(), (var0).password(), (var0).sslMode(), (var0).tablePrefix(), (var0).sqliteDirectory(), (var0).sqliteFiles(), (var0).maximumPoolSize(), (var0).connectionTimeout(), (var0).idleTimeout(), (var0).maxLifetime(), (var0).importLegacy());
   }

   private static boolean _jvm_bridge_68(SqlSettings var0, Object var1) {
      return ((var1) instanceof SqlSettings _o && java.util.Objects.equals((var0).root(), _o.root()) && java.util.Objects.equals((var0).mysql(), _o.mysql()) && java.util.Objects.equals((var0).host(), _o.host()) && java.util.Objects.equals((var0).port(), _o.port()) && java.util.Objects.equals((var0).database(), _o.database()) && java.util.Objects.equals((var0).username(), _o.username()) && java.util.Objects.equals((var0).password(), _o.password()) && java.util.Objects.equals((var0).sslMode(), _o.sslMode()) && java.util.Objects.equals((var0).tablePrefix(), _o.tablePrefix()) && java.util.Objects.equals((var0).sqliteDirectory(), _o.sqliteDirectory()) && java.util.Objects.equals((var0).sqliteFiles(), _o.sqliteFiles()) && java.util.Objects.equals((var0).maximumPoolSize(), _o.maximumPoolSize()) && java.util.Objects.equals((var0).connectionTimeout(), _o.connectionTimeout()) && java.util.Objects.equals((var0).idleTimeout(), _o.idleTimeout()) && java.util.Objects.equals((var0).maxLifetime(), _o.maxLifetime()) && java.util.Objects.equals((var0).importLegacy(), _o.importLegacy()));
   }
}
