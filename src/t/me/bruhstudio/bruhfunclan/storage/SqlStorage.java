package t.me.bruhstudio.bruhfunclan.storage;

import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.logging.Logger;
import javax.sql.DataSource;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.sqlopt.SqlPragmaHelper;

public final class SqlStorage {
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
   private static volatile SqlSettings settings;
   private static final ConcurrentMap<String, SqlStorage.Pool> pools = new ConcurrentHashMap<>();
   private static final ConcurrentMap<String, SqlDialect> dialects = new ConcurrentHashMap<>();
   private static final int MAX_CACHED_DATASETS = 128;
   private static final LinkedHashMap<SqlStorage.DatasetKey, String> datasetIds = new LinkedHashMap<>(16, 0.75F, true);
   private static String[] _c_57c84a = new String[37];
   private static byte[][] _b_6c932e = new byte[37][];

   private static String datasetId(SqlSettings var0, File var1) {
      return _native_api_49(var0, var1);
   }

   private SqlStorage() {
   }

   public static SqlSettings settings() {
      return _native_api_50();
   }

   public static synchronized void install(SqlSettings var0) {
      _native_api_51(var0);
   }

   public static File file(String var0) {
      return _native_api_52(var0);
   }

   public static Connection open(File var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_53(var0));
   }

   public static Connection open(String var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_54(var0));
   }

   public static Connection openUrl(String var0) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_55(var0));
   }

   public static boolean mysql() {
      return _native_api_56();
   }

   public static String url(File var0) {
      return _native_api_57(var0);
   }

   public static String driver() {
      return _native_api_58();
   }

   public static String username() {
      return _native_api_59();
   }

   public static String password() {
      return _native_api_60();
   }

   static SqlDialect dialect(SqlSettings var0, File var1) {
      return _native_api_61(var0, var1);
   }

   public static Connection wrap(Connection var0, String var1) {
      return _native_api_62(var0, var1);
   }

   public static Connection wrap(Connection var0, File var1) {
      return _native_api_63(var0, var1);
   }

   public static File legacyFile(String var0) {
      return _native_api_64(var0);
   }

   public static <T> T configure(T var0) {
      return _native_api_65((T)var0);
   }

   static void set(Object var0, String var1, Class<?> var2, Object var3) throws Exception {
      _native_api_66(var0, var1, var2, var3);
   }

   static Throwable unwrap(Throwable var0) {
      return _native_api_67(var0);
   }

   public static DataSource source(File var0) {
      return _native_api_68(var0);
   }

   public static void close() {
      _native_api_69();
   }

   static Connection raw(SqlSettings var0, File var1) throws SQLException {
      return SqlPragmaHelper.tune(_native_api_70(var0, var1));
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_65e4be();
   }

   private static Function _lambda_bridge_26(SqlSettings var0, File var1) {
      switch ((8101 * 8102 & 1) != 0 ? 1621143470 : -759569376) {
         case -759569376:
            return _jvm_bridge_73(var0, var1);
         case 1621143470:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_27(SqlSettings var0, String var1) {
      switch ((6122 * 6123 & 1) != 0 ? 389782583 : 1760400530) {
         case 389782583:
            throw null;
         case 1760400530:
            return _jvm_bridge_74(var0, var1);
         default:
            throw null;
      }
   }

   private static void _sec_65e4be() {
   }

   private static LinkedHashMap _f_5dd147() {
      return datasetIds;
   }

   private static LinkedHashMap _f_534f92() {
      return datasetIds;
   }

   private static LinkedHashMap _f_fe24ad() {
      return datasetIds;
   }

   private static LinkedHashMap _f_a508ef() {
      return datasetIds;
   }

   private static LinkedHashMap _f_6bf81c() {
      return datasetIds;
   }

   private static LinkedHashMap _f_d8873f() {
      return datasetIds;
   }

   private static SqlSettings _f_9d3aea() {
      return settings;
   }

   private static SqlSettings _f_de5c56() {
      return settings;
   }

   private static SqlSettings _f_694525() {
      return settings;
   }

   private static ConcurrentMap _f_bd7f1b() {
      return pools;
   }

   private static ConcurrentMap _f_887880() {
      return dialects;
   }

   private static ConcurrentMap _f_c76ac9() {
      return pools;
   }

   private static ConcurrentMap _f_503db2() {
      return pools;
   }

   private static ConcurrentMap _f_598161() {
      return dialects;
   }

   private static LinkedHashMap _f_acfb0d() {
      return datasetIds;
   }

   private static LinkedHashMap _f_df55e9() {
      return datasetIds;
   }

   private static String _str_99e3f2(int var0, int var1) {
      String var2 = _c_57c84a[var0];
      switch (var2 != null ? 1973301056 : -762226342) {
         case -762226342:
            byte[] var3 = _b_6c932e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               13,
               64,
               -121,
               -101,
               -28,
               -72,
               54,
               14,
               -115,
               38,
               45,
               10,
               32,
               121,
               -31,
               62,
               79,
               -115,
               -115,
               74,
               116,
               -31,
               -40,
               117,
               -11,
               35,
               -85,
               -12,
               -42,
               -80,
               117,
               -15
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1593076457 : 1398014183) {
                  case -1593076457:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1745097898) {
                        case 1745097898:
                           continue;
                        default:
                           throw null;
                     }
                  case 1398014183:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_57c84a[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1973301056:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6c932e[0] = new byte[]{-128, -90, -3, -120, 57, 73, 95, 18, 3, -48, 80, 64};
      _b_6c932e[1] = new byte[]{-124, 50, -54, 22, 61, -58, 43, -38};
      _b_6c932e[2] = new byte[]{90, -92, -103, -69, -120, 0};
      _b_6c932e[3] = new byte[]{19};
      _b_6c932e[4] = new byte[]{77, -54, 32};
      _b_6c932e[5] = new byte[]{-18, 45, -21, -97, 87, -36, 65, 26, 117, 67, 25};
      _b_6c932e[6] = new byte[]{74, 113, -80, 61, -13, -128, 2, -71, -55, 18, 28, -83, 55};
      _b_6c932e[7] = new byte[]{77, -128, 52};
      _b_6c932e[8] = new byte[]{-108, 58, 87, 123, 123, -62, -31, -22, 94, 89, -21};
      _b_6c932e[9] = new byte[]{-64, -120, 87, 57};
      _b_6c932e[10] = new byte[]{-46, -80, -47, -88, 110, 87, 124, 106};
      _b_6c932e[11] = new byte[]{-75, 39, -120, 70, 22, -38, 47};
      _b_6c932e[12] = new byte[]{
         120,
         100,
         105,
         -32,
         -73,
         -112,
         -62,
         113,
         -118,
         52,
         -2,
         92,
         39,
         109,
         49,
         104,
         72,
         -94,
         110,
         61,
         54,
         -45,
         122,
         14,
         -14,
         6,
         64,
         -120,
         -105,
         -108,
         -123,
         -114,
         68,
         117,
         37,
         -15,
         -81,
         -116,
         -45,
         125,
         -60,
         71,
         -53,
         113,
         115,
         89,
         67,
         66,
         7,
         -96,
         107,
         53,
         33
      };
      _b_6c932e[13] = new byte[]{
         -105,
         68,
         34,
         -126,
         88,
         -80,
         -119,
         19,
         101,
         20,
         -75,
         62,
         -56,
         77,
         122,
         10,
         -89,
         -119,
         55,
         81,
         -35,
         -16,
         116,
         126,
         29,
         43,
         22,
         -1,
         62,
         -95,
         -48,
         -4,
         -94,
         72,
         32,
         -61,
         72,
         -72,
         -117,
         23,
         101,
         33,
         -117,
         30,
         -116,
         125,
         90
      };
      _b_6c932e[14] = new byte[]{-1, 43, -30, 6, 21, -44, 68, -116, 106, 68};
   }

   private static void _str_chunk_1() {
      _b_6c932e[15] = new byte[]{34, 24, -86, -28, -36, -25, 12, 110, -93, 119};
      _b_6c932e[16] = new byte[]{-11, -127, -125, 76, 29, 117, 48, -8, 116, -63, 49, -8, -40, -82, -33, -52, -87, 76};
      _b_6c932e[17] = new byte[]{-78, 16, 75, 63, 91, -24, -4, -111, 32, 126, -16};
      _b_6c932e[18] = new byte[]{-22, 26, 12, -92, 17, -12, -70, 22, 118, 107, -74};
      _b_6c932e[19] = new byte[]{-61, 23, -12, 24, 56, -14, 88, -83, 69, 121, 122, -85, -14, 39, -75, -103, -120, -38};
      _b_6c932e[20] = new byte[]{-77, -34, -67, -6, 64, 45, 17, 79, 53, -80, 42, 66, -127, -25};
      _b_6c932e[21] = new byte[]{-52, 47, 102, 82, 57, -36, -51, -31, 92, 88, -47, -17, -4, 39, 29, -39, -104, -24, 109, -76};
      _b_6c932e[22] = new byte[]{-112, 8, 47, 58, 110, -7, -113, -78, 10, 102, -108, -115, -69, 32};
      _b_6c932e[23] = new byte[]{-3, -15, 16, -112, 6, 20, -103, 33, 104, -105, -70, 37, -50, -56};
      _b_6c932e[24] = new byte[]{
         -60,
         26,
         -62,
         80,
         1,
         -9,
         61,
         -56,
         104,
         115,
         96,
         -58,
         -51,
         55,
         -72,
         -2,
         -27,
         -27,
         -9,
         -93,
         -34,
         -71,
         -100,
         -66,
         17,
         125,
         -29,
         37,
         53,
         -28,
         48,
         116,
         -9,
         20,
         -61,
         82
      };
      _b_6c932e[25] = new byte[]{-75, -49, -76, -33, 65, 36, 100, 111, 16, -120, 38, 86, -68, -51, -2, 88, -56, 37, -117, 116, -83, 12, -102, 70, 45};
      _b_6c932e[26] = new byte[]{-83, -76, 124, -67, 89, 95, -84, 5, 18, -11, -27, 5, -79, -77, 4, 50, -48, 79, 82, 22, -45, 6, 46};
      _b_6c932e[27] = new byte[]{105, 17, 4, 3, -99, -6, -44, -94, -64, 75, -116, -67, 102, 21, 77, -114, 14, -3, 114, -45, 21, -82, 86};
      _b_6c932e[28] = new byte[]{-125, -108, -49, -30, 119, 127, 31, 86, 60, -46, 65, 93, -103, -111, -73, 107, -12, 114, -9, 73, -27, 41};
      _b_6c932e[29] = new byte[]{-6, 22, -72, 105, 63, -5, 71, -3, 73, 116, 18, -74, -9, 33, -34, -60, -110, -35, -87, -92, -91, -78, -87};
   }

   private static void _str_chunk_2() {
      _b_6c932e[30] = new byte[]{2, -73, 126, 21, -86, 73, -49, -121, -57};
      _b_6c932e[31] = new byte[]{-21, -63, 79, -90, 65, 44, -11, 63, 36, -4, -24, 54, -100, -23};
      _b_6c932e[32] = new byte[]{39, -14, 4, 68, -42, 14, -31, -47, -89, -127, -65, -37, 22, -61, 98, -15, 43, 56, 27, -107, 92, 71, 93, -90};
      _b_6c932e[33] = new byte[]{-122, -79, -54, -5, 44, 91, 109, 108, 91};
      _b_6c932e[34] = new byte[]{22, -79, -91, -115, -80, 68, 23};
      _b_6c932e[35] = new byte[]{77, 119, 106, 43, -80};
      _b_6c932e[36] = new byte[]{38, 111, 37, -68, -49, -106};
   }

   private static String _native_api_49(SqlSettings var0, File var1) {
      if ((7606 * 7607 & 1) != 0) {
         throw null;
      } else {
         SqlStorage.DatasetKey var2 = new SqlStorage.DatasetKey(_jvm_bridge_75(var0), var1.toPath().toAbsolutePath().normalize());
         synchronized (_jvm_bridge_76()) {
            String var4 = (String)_jvm_bridge_77().get(var2);
            if (var4 != null) {
               return var4;
            }
         }

         String var3 = _jvm_bridge_78(var0, var1);
         synchronized (_jvm_bridge_79()) {
            _jvm_bridge_80().put(var2, var3);
            if (_jvm_bridge_81().size() > -138743893 + 138744021) {
               Iterator var5 = _jvm_bridge_82().keySet().iterator();
               var5.next();
               var5.remove();
            }

            return var3;
         }
      }
   }

   private static SqlSettings _native_api_50() {
      if ((4146 * 4147 & 1) != 0) {
         throw null;
      } else {
         SqlSettings var0 = _jvm_bridge_83();
         if (var0 == null) {
            synchronized (SqlStorage.class) {
               if (_jvm_bridge_84() == null) {
                  settings = _jvm_bridge_85(JavaPlugin.getProvidingPlugin(SqlStorage.class));
               }

               var0 = _jvm_bridge_86();
            }
         }

         return var0;
      }
   }

   private static void _native_api_51(SqlSettings var0) {
      switch ((7246 * 7247 & 1) != 0 ? 1505688933 : 126788463) {
         case 126788463:
            _jvm_bridge_87();
            settings = Objects.requireNonNull(var0);
            return;
         case 1505688933:
            throw null;
         default:
            throw null;
      }
   }

   private static File _native_api_52(String var0) {
      switch ((3831 * 3832 & 1) != 0 ? -1545956894 : 1060617111) {
         case -1545956894:
            throw null;
         case 1060617111:
            return _jvm_bridge_89(_jvm_bridge_88()).resolve(var0).toFile();
         default:
            throw null;
      }
   }

   private static Connection _native_api_53(File var0) {
      if ((9304 * 9305 & 1) != 0) {
         throw null;
      } else {
         SqlSettings var1 = _jvm_bridge_90();
         String var2 = _jvm_bridge_91(var1, var0);

         try {
            return _jvm_bridge_94((SqlStorage.Pool)_jvm_bridge_92().computeIfAbsent(var2, _jvm_bridge_93(var1, var0)));
         } catch (SqlStorageException var6) {
            if (_jvm_bridge_95(var6) instanceof SQLException var4) {
               throw var4;
            } else {
               throw var6;
            }
         }
      }
   }

   private static Connection _native_api_54(String var0) {
      switch ((5846 * 5847 & 1) != 0 ? -1070613347 : -1881465370) {
         case -1881465370:
            return _jvm_bridge_97(_jvm_bridge_96(var0));
         case -1070613347:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_55(String var0) {
      switch ((7828 * 7829 & 1) != 0 ? 984052218 : -1931948096) {
         case -1931948096:
            return _jvm_bridge_99(_jvm_bridge_98(var0));
         case 984052218:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_56() {
      switch ((5048 * 5049 & 1) != 0 ? 1431126752 : 1925603280) {
         case 1431126752:
            throw null;
         case 1925603280:
            return _jvm_bridge_101(_jvm_bridge_100());
         default:
            throw null;
      }
   }

   private static String _native_api_57(File var0) {
      switch ((2774 * 2775 & 1) != 0 ? 146600349 : -583939584) {
         case -583939584:
            return _jvm_bridge_103(_jvm_bridge_102(), var0);
         case 146600349:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_58() {
      switch ((8988 * 8989 & 1) != 0 ? 1252278933 : 991931849) {
         case 991931849:
            return _jvm_bridge_105(_jvm_bridge_104());
         case 1252278933:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_59() {
      switch ((9175 * 9176 & 1) != 0 ? 1072102771 : 646052818) {
         case 646052818:
            return _jvm_bridge_107(_jvm_bridge_106());
         case 1072102771:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_60() {
      switch ((4575 * 4576 & 1) != 0 ? 1991382523 : -118631974) {
         case -118631974:
            return _jvm_bridge_109(_jvm_bridge_108());
         case 1991382523:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlDialect _native_api_61(SqlSettings var0, File var1) {
      if ((7199 * 7200 & 1) != 0) {
         throw null;
      } else {
         String var2 = _jvm_bridge_110(var0, var1);
         String var5 = _jvm_bridge_111(var0);
         String var3 = var5 + var2 + new String(new char[]{(char)(14821 ^ 14778)});
         if (var3.length() > -23346629 + 23346673) {
            try {
               String var10000 = var3.substring(1028862858 ^ 1028862858, -147308521 + 147308548);
               String var6 = HexFormat.of()
                  .formatHex(
                     MessageDigest.getInstance(
                           new String(
                              new char[]{
                                 (char)(21450 ^ 21401),
                                 (char)(21945 ^ 22001),
                                 (char)(10624 ^ 10689),
                                 (char)(26396 ^ 26417),
                                 (char)(9193 ^ 9179),
                                 (char)(23321 ^ 23340),
                                 (char)('릏' ^ '릹')
                              }
                           )
                        )
                        .digest(var3.getBytes(StandardCharsets.UTF_8)),
                     -153142144 + 153142144,
                     576418040 ^ 576418047
                  );
               var5 = var10000;
               var3 = var5 + new String(new char[]{(char)(31454 ^ 31361)}) + var6 + new String(new char[]{(char)('긋' ^ '깔')});
            } catch (Exception var7) {
               throw new IllegalStateException(var7);
            }
         }

         return (SqlDialect)_jvm_bridge_112().computeIfAbsent(var2, _jvm_bridge_113(var0, var3));
      }
   }

   private static Connection _native_api_62(Connection var0, String var1) {
      switch ((8187 * 8188 & 1) != 0 ? 1909667397 : 1361013270) {
         case 1361013270:
            return _jvm_bridge_117(_jvm_bridge_116(_jvm_bridge_114(), _jvm_bridge_115(var1)), var0);
         case 1909667397:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_63(Connection var0, File var1) {
      switch ((1568 * 1569 & 1) != 0 ? 346500364 : -1190211557) {
         case -1190211557:
            return _jvm_bridge_120(_jvm_bridge_119(_jvm_bridge_118(), var1), var0);
         case 346500364:
            throw null;
         default:
            throw null;
      }
   }

   private static File _native_api_64(String var0) {
      switch ((554 * 555 & 1) != 0 ? -959441408 : -1931283910) {
         case -1931283910:
            label248: {
               String var1 = Objects.toString(var0, "");

               var1_1 = switch (var1.startsWith(_str_99e3f2(0, 1880654567)) ? 1575734176 : -1692266987) {
                  case -1692266987 -> {
                     switch (var1.startsWith(_str_99e3f2(1, -298903837)) ? -308481248 : -1765608865) {
                        case -1765608865:
                           switch (!var1.startsWith(_str_99e3f2(5, 1728973193)) ? 325268175 : -605866346) {
                              case 325268175:
                                 switch (var1.startsWith(_str_99e3f2(6, -984263379)) ? 1601494569 : 72202706) {
                                    case 72202706:
                                    case 1601494569:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -605866346:
                                 String var10000;
                                 int var2 = var1.indexOf(
                                    (168783135 ^ -168783088) + ((168783135 & -168783088) << 1),
                                    var1.indexOf(_str_99e3f2(7, 597487482)) + -220622726 + 220622729
                                 );
                                 label162:
                                 switch (var2 < 0 ? 804280826 : 1781987960) {
                                    case 804280826:
                                       var10000 = _str_99e3f2(8, -2119951363);
                                       switch (885429665) {
                                          case 885429665:
                                             break label162;
                                          default:
                                             throw null;
                                       }
                                    case 1781987960:
                                       String var11 = var1.substring(var2 + (1484040679 ^ 1484040678))
                                          .split(_str_99e3f2(9, -1312874), (176934960 ^ -176934958) + ((176934960 & -176934958) << 1))[(497162 ^ -497162)
                                          + ((497162 & -497162) << 1)];
                                       var10000 = var11 + _str_99e3f2(4, 147189358);
                                       break;
                                    default:
                                       throw null;
                                 }

                                 yield var10000;
                              default:
                                 throw null;
                           }
                        case -308481248:
                           String var7 = var1.substring(-239427776 + 239427784)
                              .replaceFirst(_str_99e3f2(2, 1282900489), "")
                              .split(_str_99e3f2(3, -1430343643), -175667934 + 175667936)[(215766557 ^ -215766557) + ((215766557 & -215766557) << 1)];
                           yield var7 + _str_99e3f2(4, 147189358);
                           switch (728204651) {
                              case 728204651:
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case 1575734176 -> {
                     yield var1.substring((72851659 ^ -72851647) + ((72851659 & -72851647) << 1));
                     switch (-2131216888) {
                        case -2131216888:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
               var1 = switch (!var1.isBlank() ? 1897890838 : 1417265799) {
                  case 1897890838 -> {
                     switch (var1.equals(_str_99e3f2(10, 1580441061)) ? -249464569 : 1980421338) {
                        case -249464569:
                           break;
                        case 1980421338:
                           Path var8 = Path.of(var1).normalize();
                           switch (var8.isAbsolute() ? 1653929467 : 964259946) {
                              case 964259946:
                                 Path var3 = _jvm_bridge_122(_jvm_bridge_121()).toAbsolutePath().normalize();
                                 Path var4 = Path.of("").toAbsolutePath().normalize();
                                 switch (var3.startsWith(var4) ? -1258132815 : -1025524448) {
                                    case -1258132815:
                                       Path var5 = var4.relativize(var3);
                                       switch (!var5.toString().isEmpty() ? -1763272665 : -1492185323) {
                                          case -1763272665:
                                             switch (var8.startsWith(var5) ? 1396912876 : 1082449979) {
                                                case 1082449979:
                                                   break;
                                                case 1396912876:
                                                   return var3.resolve(var5.relativize(var8)).normalize().toFile();
                                                default:
                                                   throw null;
                                             }
                                          case -1492185323:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -1025524448:
                                       Path var9 = var3.getParent();
                                       switch (var9 != null ? 1036011565 : 1922582332) {
                                          case 1036011565:
                                             label133:
                                             switch (var9.getFileName() != null ? 1804045466 : -1627431258) {
                                                case -1627431258:
                                                   break;
                                                case 1804045466:
                                                   switch (var3.getFileName() != null ? 264697628 : -175323497) {
                                                      case -175323497:
                                                         break label133;
                                                      case 264697628:
                                                         String var12 = var9.getFileName().toString();
                                                         String[] var10001 = new String[(250895737 ^ -250895736) + ((250895737 & -250895736) << 1)];
                                                         var10001[99255781 ^ 99255781] = var3.getFileName().toString();
                                                         Path var6 = Path.of(var12, var10001);
                                                         switch (var8.startsWith(var6) ? -376474773 : 1386635098) {
                                                            case -376474773:
                                                               return var3.resolve(var6.relativize(var8)).normalize().toFile();
                                                            case 1386635098:
                                                               switch (var8.getNameCount() > -246212744 + 246212745 ? -1988989460 : 308653364) {
                                                                  case -1988989460:
                                                                     switch (var8.getName(-1482728436 ^ -1482728436)
                                                                           .toString()
                                                                           .equalsIgnoreCase(var9.getFileName().toString())
                                                                        ? -148285969
                                                                        : 200975772) {
                                                                        case -148285969:
                                                                           throw new IllegalArgumentException(_str_99e3f2(12, 444743975));
                                                                        case 200975772:
                                                                           break label133;
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case 308653364:
                                                                     break label133;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case 1922582332:
                                             Path var10 = var3.resolve(var8).normalize();
                                             switch (!var10.startsWith(var3) ? 1111670510 : -1177766183) {
                                                case -1177766183:
                                                   return var10.toFile();
                                                case 1111670510:
                                                   throw new IllegalArgumentException(_str_99e3f2(13, 2026463688));
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1653929467:
                                 return var8.toFile();
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case 1417265799 -> _str_99e3f2(11, -1132788004);
                  default -> throw null;
               };
            }
         case -959441408:
            throw null;
         default:
            throw null;
      }
   }

   private static <T> T _native_api_65(T var0) {
      if ((8905 * 8906 & 1) != 0) {
         throw null;
      } else {
         try {
            String var1 = (String)var0.getClass().getMethod(_str_99e3f2(14, -686748011)).invoke(var0);
            File var2 = _jvm_bridge_123(var1);
            SqlSettings var3 = _jvm_bridge_124();
            if (!_jvm_bridge_125(var3)) {
               Files.createDirectories(_jvm_bridge_126(var3, var2).getParent());
            }

            _jvm_bridge_128(var0, _str_99e3f2(15, 895040860), String.class, _jvm_bridge_127(var3, var2));
            _jvm_bridge_130(var0, _str_99e3f2(16, -1821334389), String.class, _jvm_bridge_129(var3));
            _jvm_bridge_133(var0, _str_99e3f2(17, -239585844), String.class, _jvm_bridge_131(var3) ? _jvm_bridge_132(var3) : "");
            _jvm_bridge_136(var0, _str_99e3f2(18, 1878998932), String.class, _jvm_bridge_134(var3) ? _jvm_bridge_135(var3) : "");
            _jvm_bridge_139(var0, _str_99e3f2(19, -838389059), int.class, _jvm_bridge_137(var3) ? _jvm_bridge_138(var3) : -231505818 + 231505819);
            _jvm_bridge_140(var0, _str_99e3f2(20, 743373773), int.class, (212205578 ^ -212205577) + ((212205578 & -212205577) << 1));
            _jvm_bridge_142(var0, _str_99e3f2(21, -1969943886), long.class, _jvm_bridge_141(var3));
            _jvm_bridge_144(var0, _str_99e3f2(22, -388223506), long.class, _jvm_bridge_143(var3));
            _jvm_bridge_146(var0, _str_99e3f2(23, 1189336195), long.class, _jvm_bridge_145(var3));
            return (T)var0;
         } catch (Exception var4) {
            throw new SqlStorageException(_str_99e3f2(24, -1523893366), _jvm_bridge_147(var4));
         }
      }
   }

   private static void _native_api_66(Object var0, String var1, Class<?> var2, Object var3) {
      switch ((7636 * 7637 & 1) != 0 ? -1130745643 : -955828170) {
         case -1130745643:
            throw null;
         case -955828170:
            Class var10000 = var0.getClass();
            Class[] var10002 = new Class[-674558742 ^ -674558741];
            var10002[-1696350068 ^ -1696350068] = var2;
            Method var4 = var10000.getMethod(var1, var10002);
            Object[] var5 = new Object[(259111355 ^ -259111354) + ((259111355 & -259111354) << 1)];
            var5[(59760076 ^ -59760076) + ((59760076 & -59760076) << 1)] = var3;
            var4.invoke(var0, var5);
            return;
         default:
            throw null;
      }
   }

   private static Throwable _native_api_67(Throwable var0) {
      switch ((7752 * 7753 & 1) != 0 ? 791215904 : -90625035) {
         case -90625035:
            return switch (var0 instanceof InvocationTargetException ? 1568619667 : -663240619) {
               case 1568619667 -> {
                  InvocationTargetException var1 = (InvocationTargetException)var0;
                  switch (var1.getCause() != null ? -1518299123 : -1498985515) {
                     case -1518299123:
                        yield var1.getCause();
                        switch (702378242) {
                           case 702378242:
                           default:
                              throw null;
                        }
                     case -1498985515:
                        break;
                     default:
                        throw null;
                  }
               }
               case -663240619 -> var0;
               default -> throw null;
            };
         case 791215904:
            throw null;
         default:
            throw null;
      }
   }

   private static DataSource _native_api_68(final File var0) {
      switch ((7571 * 7572 & 1) != 0 ? -895534668 : 1787107970) {
         case -895534668:
            throw null;
         case 1787107970:
            return new DataSource() {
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
               private static String[] _c_73931e;
               private static byte[][] _b_4b7182;

               @Override
               public Connection getConnection() throws SQLException {
                  return this._native_api_15();
               }

               @Override
               public Connection getConnection(String var1, String var2) throws SQLException {
                  return this._native_api_16(var1, var2);
               }

               @Override
               public PrintWriter getLogWriter() {
                  return this._native_api_17();
               }

               @Override
               public void setLogWriter(PrintWriter var1) {
                  this._native_api_18(var1);
               }

               @Override
               public void setLoginTimeout(int var1) {
                  this._native_api_19(var1);
               }

               @Override
               public int getLoginTimeout() {
                  return this._native_api_20();
               }

               @Override
               public Logger getParentLogger() {
                  return this._native_api_21();
               }

               @Override
               public <T> T unwrap(Class<T> var1) throws SQLException {
                  return this._native_api_22(var1);
               }

               @Override
               public boolean isWrapperFor(Class<?> var1) {
                  return this._native_api_23(var1);
               }

               private static void _sec_fedc6f() {
               }

               static {
                  _native_clinit_24();
               }

               private static String _str_975fbd(int var0x, int var1) {
                  String var2 = _c_73931e[var0x];
                  switch (var2 != null ? -1623013077 : 1223836277) {
                     case -1623013077:
                        return var2;
                     case 1223836277:
                        byte[] var3 = _b_4b7182[var0x];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           78,
                           -9,
                           44,
                           18,
                           -14,
                           -52,
                           39,
                           46,
                           113,
                           57,
                           -26,
                           -52,
                           -85,
                           -90,
                           -23,
                           57,
                           -27,
                           47,
                           54,
                           -124,
                           -80,
                           11,
                           -95,
                           96,
                           118,
                           -80,
                           -104,
                           -102,
                           115,
                           -113,
                           70,
                           33
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 676114176 : 44177102) {
                              case 44177102:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_73931e[var0x] = var7;
                                 return var7;
                              case 676114176:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (-554684864) {
                                    case -554684864:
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
                  _b_4b7182[0] = new byte[]{90, 103, 125, 46, -91, 73, 125, 30, 42, -14, -70, -15, -27, 39};
                  _b_4b7182[1] = new byte[]{-21, -121, 90, -68, 79, -72, 5, -128, -44, 92, -127, 108, 18, -34, -97, -121, 14, 88, 85, 42, 23, 111, -47, -62};
                  _b_4b7182[2] = new byte[]{42, -100, 7, 2, -43, -75, 26, 60, 72};
                  _b_4b7182[3] = new byte[]{95, -21, -39, -12, -84, -35, -47};
                  _b_4b7182[4] = new byte[]{124, -117, -93, 82, -44};
                  _b_4b7182[5] = new byte[]{-9, -83, 124, 52, 75, -105};
               }

               private Connection _native_api_15() {
                  switch ((8639 * 8640 & 1) != 0 ? 1684004825 : -140509885) {
                     case -140509885:
                        return _jvm_bridge_25(var0);
                     case 1684004825:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private Connection _native_api_16(String var1, String var2) {
                  switch ((2234 * 2235 & 1) != 0 ? 1414239971 : 535360501) {
                     case 535360501:
                        return _jvm_bridge_26(this);
                     case 1414239971:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private PrintWriter _native_api_17() {
                  switch ((4104 * 4105 & 1) != 0 ? -290404283 : 833867033) {
                     case -290404283:
                        throw null;
                     case 833867033:
                        return null;
                     default:
                        throw null;
                  }
               }

               private void _native_api_18(PrintWriter var1) {
               }

               private void _native_api_19(int var1) {
               }

               private int _native_api_20() {
                  switch ((8670 * 8671 & 1) != 0 ? -1676197918 : 1848615571) {
                     case -1676197918:
                        throw null;
                     case 1848615571:
                        return (int)(_jvm_bridge_28(_jvm_bridge_27()) / (-8511835638585948561L ^ -8511835638585948793L));
                     default:
                        throw null;
                  }
               }

               private Logger _native_api_21() {
                  switch ((2298 * 2299 & 1) != 0 ? -1816522759 : 517803069) {
                     case -1816522759:
                        throw null;
                     case 517803069:
                        return Logger.getLogger(
                           new String(
                              new char[]{
                                 (char)(31126 ^ 31188),
                                 (char)(5596 ^ 5550),
                                 (char)(18151 ^ 18066),
                                 (char)('꺁' ^ '껩'),
                                 (char)(21320 ^ 21262),
                                 (char)('莸' ^ '菍'),
                                 (char)(24678 ^ 24584),
                                 (char)(8795 ^ 8728),
                                 (char)('\uedff' ^ '\ued93'),
                                 (char)('鷾' ^ '鶟'),
                                 (char)('顥' ^ '頋'),
                                 (char)('춤' ^ '춉'),
                                 (char)('起' ^ '贤'),
                                 (char)(7738 ^ 7787),
                                 (char)('觍' ^ '要')
                              }
                           )
                        );
                     default:
                        throw null;
                  }
               }

               private <T> T _native_api_22(Class<T> var1) {
                  switch ((4120 * 4121 & 1) != 0 ? -624436288 : -105037234) {
                     case -624436288:
                        throw null;
                     case -105037234:
                        switch (var1.isInstance(this) ? 1123177238 : -2121776456) {
                           case -2121776456:
                              throw new SQLException(
                                 new String(
                                    new char[]{
                                       (char)('\ue51c' ^ '\ue549'),
                                       (char)('둡' ^ '됏'),
                                       (char)(28754 ^ 28705),
                                       (char)('쇢' ^ '솗'),
                                       (char)('ꨞ' ^ 'ꩮ'),
                                       (char)(4453 ^ 4373),
                                       (char)(13349 ^ 13386),
                                       (char)('讒' ^ '诠'),
                                       (char)(25148 ^ 25160),
                                       (char)(26691 ^ 26662),
                                       (char)('턛' ^ '텿'),
                                       (char)(13479 ^ 13447),
                                       (char)('편' ^ '폏'),
                                       (char)(15959 ^ 15909),
                                       (char)('芺' ^ '苛'),
                                       (char)(23386 ^ 23338),
                                       (char)('썿' ^ '쌏'),
                                       (char)(25376 ^ 25413),
                                       (char)('骵' ^ '髇')
                                    }
                                 )
                              );
                           case 1123177238:
                              return (T)var1.cast(this);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }

               private boolean _native_api_23(Class<?> var1) {
                  switch ((3329 * 3330 & 1) != 0 ? 1605757131 : -944225802) {
                     case -944225802:
                        return var1.isInstance(this);
                     case 1605757131:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static void _native_clinit_24() {
                  _c_73931e = new String[6];
                  _b_4b7182 = new byte[6][];
                  _str_chunk_0();
                  _sec_fedc6f();
               }

               private static Connection _jvm_bridge_25(File var0x) {
                  return SqlStorage.open(var0x);
               }

               private static Connection _jvm_bridge_26(DataSource var0x) {
                  return var0x.getConnection();
               }

               private static SqlSettings _jvm_bridge_27() {
                  return SqlStorage.settings();
               }

               private static long _jvm_bridge_28(SqlSettings var0x) {
                  return var0x.connectionTimeout();
               }
            };
         default:
            throw null;
      }
   }

   private static void _native_api_69() {
      if ((7865 * 7866 & 1) != 0) {
         throw null;
      } else {
         for (SqlStorage.Pool var1 : _jvm_bridge_148().values()) {
            _jvm_bridge_149(var1);
         }

         _jvm_bridge_150().clear();
         _jvm_bridge_151().clear();
         synchronized (_jvm_bridge_152()) {
            _jvm_bridge_153().clear();
         }

         _jvm_bridge_154();
      }
   }

   private static Connection _native_api_70(SqlSettings var0, File var1) {
      if ((488 * 489 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_155(var0, var1);
            if (!_jvm_bridge_156(var0)) {
               Files.createDirectories(_jvm_bridge_157(var0, var1).getParent());
            }

            Driver var2 = (Driver)Class.forName(
                  _jvm_bridge_158(var0), (((199218346 ^ -199218345) + ((199218346 & -199218345) << 1)) != 0), SqlStorage.class.getClassLoader()
               )
               .getDeclaredConstructor()
               .newInstance();
            Connection var3 = var2.connect(_jvm_bridge_159(var0, var1), _jvm_bridge_160(var0));
            if (var3 == null) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('쐂' ^ '쑈'),
                        (char)('븜' ^ '빘'),
                        (char)(15110 ^ 15172),
                        (char)(30404 ^ 30343),
                        (char)(30007 ^ 29975),
                        (char)(7976 ^ 8012),
                        (char)(31405 ^ 31455),
                        (char)(9605 ^ 9708),
                        (char)('좦' ^ '죐'),
                        (char)('鐖' ^ '鑳'),
                        (char)(9012 ^ 9030),
                        (char)('쓁' ^ '쓡'),
                        (char)(15290 ^ 15304),
                        (char)(4603 ^ 4510),
                        (char)(5871 ^ 5765),
                        (char)(10662 ^ 10691),
                        (char)(8477 ^ 8574),
                        (char)(12632 ^ 12588),
                        (char)('\ue5de' ^ '\ue5bb'),
                        (char)(10893 ^ 10985),
                        (char)('\udf7c' ^ '\udf5c'),
                        (char)(26324 ^ 26295),
                        (char)('诸' ^ '讗'),
                        (char)('釬' ^ '醂'),
                        (char)('뇞' ^ '놸'),
                        (char)('\udd62' ^ '\udd0b'),
                        (char)('쎷' ^ '쏐'),
                        (char)('덜' ^ '댩'),
                        (char)('鐑' ^ '鑣'),
                        (char)('账' ^ '赃'),
                        (char)(22073 ^ 22109),
                        (char)('썞' ^ '썾'),
                        (char)('Ʂ' ^ 'ꞧ'),
                        (char)('꒪' ^ '\ua4cb'),
                        (char)(29187 ^ 29280),
                        (char)('趆' ^ '跭'),
                        (char)(18264 ^ 18237),
                        (char)('脊' ^ '腤'),
                        (char)(8482 ^ 8518)
                     }
                  )
               );
            } else {
               if (!_jvm_bridge_161(var0)) {
                  try (Statement var4 = var3.createStatement()) {
                     var4.execute(_str_99e3f2(25, 57859560));
                     var4.execute(_str_99e3f2(26, 1639622384));
                     var4.execute(_str_99e3f2(27, -540933324));
                     var4.execute(_str_99e3f2(28, 1040811742));
                  }
               }

               try {
                  _jvm_bridge_162(var0, var1, var3);
                  _jvm_bridge_163(var0, var1);
               } catch (RuntimeException | Error | SQLException var9) {
                  var3.close();
                  throw var9;
               }

               return var3;
            }
         } catch (SQLException var11) {
            throw var11;
         } catch (Exception var12) {
            String var7 = _jvm_bridge_164(var0);
            throw new SQLException(_str_99e3f2(29, -1672398924) + var7 + _str_99e3f2(30, -90664145), var12);
         }
      }
   }

   private static SqlDialect _native_api_71(SqlSettings var0, String var1, String var2) {
      switch ((5986 * 5987 & 1) != 0 ? 2087443103 : -750691840) {
         case -750691840:
            return new SqlDialect(_jvm_bridge_165(var0), var1);
         case 2087443103:
            throw null;
         default:
            throw null;
      }
   }

   private static SqlStorage.Pool _native_api_72(SqlSettings var0, File var1, String var2) {
      switch ((6905 * 6906 & 1) != 0 ? 939939202 : 1652231822) {
         case 939939202:
            throw null;
         case 1652231822:
            return new SqlStorage.Pool(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_73(SqlSettings var0, File var1) {
      return var2 -> _native_api_72(var0, var1, var2);
   }

   private static Function _jvm_bridge_74(SqlSettings var0, String var1) {
      return var2 -> _native_api_71(var0, var1, var2);
   }

   private static Path _jvm_bridge_75(SqlSettings var0) {
      return var0.root();
   }

   private static LinkedHashMap _jvm_bridge_76() {
      return _f_5dd147();
   }

   private static LinkedHashMap _jvm_bridge_77() {
      return _f_534f92();
   }

   private static String _jvm_bridge_78(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static LinkedHashMap _jvm_bridge_79() {
      return _f_fe24ad();
   }

   private static LinkedHashMap _jvm_bridge_80() {
      return _f_a508ef();
   }

   private static LinkedHashMap _jvm_bridge_81() {
      return _f_6bf81c();
   }

   private static LinkedHashMap _jvm_bridge_82() {
      return _f_d8873f();
   }

   private static SqlSettings _jvm_bridge_83() {
      return _f_9d3aea();
   }

   private static SqlSettings _jvm_bridge_84() {
      return _f_de5c56();
   }

   private static SqlSettings _jvm_bridge_85(JavaPlugin var0) {
      return SqlSettings.load(var0);
   }

   private static SqlSettings _jvm_bridge_86() {
      return _f_694525();
   }

   private static void _jvm_bridge_87() {
      close();
   }

   private static SqlSettings _jvm_bridge_88() {
      return settings();
   }

   private static Path _jvm_bridge_89(SqlSettings var0) {
      return var0.root();
   }

   private static SqlSettings _jvm_bridge_90() {
      return settings();
   }

   private static String _jvm_bridge_91(SqlSettings var0, File var1) {
      return datasetId(var0, var1);
   }

   private static ConcurrentMap _jvm_bridge_92() {
      return _f_bd7f1b();
   }

   private static Function _jvm_bridge_93(SqlSettings var0, File var1) {
      return _lambda_bridge_26(var0, var1);
   }

   private static Connection _jvm_bridge_94(SqlStorage.Pool var0) {
      return var0.borrow();
   }

   private static Throwable _jvm_bridge_95(SqlStorageException var0) {
      return var0.getCause();
   }

   private static File _jvm_bridge_96(String var0) {
      return file(var0);
   }

   private static Connection _jvm_bridge_97(File var0) {
      return open(var0);
   }

   private static File _jvm_bridge_98(String var0) {
      return legacyFile(var0);
   }

   private static Connection _jvm_bridge_99(File var0) {
      return open(var0);
   }

   private static SqlSettings _jvm_bridge_100() {
      return settings();
   }

   private static boolean _jvm_bridge_101(SqlSettings var0) {
      return var0.mysql();
   }

   private static SqlSettings _jvm_bridge_102() {
      return settings();
   }

   private static String _jvm_bridge_103(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static SqlSettings _jvm_bridge_104() {
      return settings();
   }

   private static String _jvm_bridge_105(SqlSettings var0) {
      return var0.driver();
   }

   private static SqlSettings _jvm_bridge_106() {
      return settings();
   }

   private static String _jvm_bridge_107(SqlSettings var0) {
      return var0.username();
   }

   private static SqlSettings _jvm_bridge_108() {
      return settings();
   }

   private static String _jvm_bridge_109(SqlSettings var0) {
      return var0.password();
   }

   private static String _jvm_bridge_110(SqlSettings var0, File var1) {
      return datasetId(var0, var1);
   }

   private static String _jvm_bridge_111(SqlSettings var0) {
      return var0.tablePrefix();
   }

   private static ConcurrentMap _jvm_bridge_112() {
      return _f_887880();
   }

   private static Function _jvm_bridge_113(SqlSettings var0, String var1) {
      return _lambda_bridge_27(var0, var1);
   }

   private static SqlSettings _jvm_bridge_114() {
      return settings();
   }

   private static File _jvm_bridge_115(String var0) {
      return legacyFile(var0);
   }

   private static SqlDialect _jvm_bridge_116(SqlSettings var0, File var1) {
      return dialect(var0, var1);
   }

   private static Connection _jvm_bridge_117(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static SqlSettings _jvm_bridge_118() {
      return settings();
   }

   private static SqlDialect _jvm_bridge_119(SqlSettings var0, File var1) {
      return dialect(var0, var1);
   }

   private static Connection _jvm_bridge_120(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static SqlSettings _jvm_bridge_121() {
      return settings();
   }

   private static Path _jvm_bridge_122(SqlSettings var0) {
      return var0.root();
   }

   private static File _jvm_bridge_123(String var0) {
      return legacyFile(var0);
   }

   private static SqlSettings _jvm_bridge_124() {
      return settings();
   }

   private static boolean _jvm_bridge_125(SqlSettings var0) {
      return var0.mysql();
   }

   private static Path _jvm_bridge_126(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_127(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static void _jvm_bridge_128(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_129(SqlSettings var0) {
      return var0.driver();
   }

   private static void _jvm_bridge_130(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_131(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_132(SqlSettings var0) {
      return var0.username();
   }

   private static void _jvm_bridge_133(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_134(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_135(SqlSettings var0) {
      return var0.password();
   }

   private static void _jvm_bridge_136(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_137(SqlSettings var0) {
      return var0.mysql();
   }

   private static int _jvm_bridge_138(SqlSettings var0) {
      return var0.maximumPoolSize();
   }

   private static void _jvm_bridge_139(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_140(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_141(SqlSettings var0) {
      return var0.connectionTimeout();
   }

   private static void _jvm_bridge_142(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_143(SqlSettings var0) {
      return var0.idleTimeout();
   }

   private static void _jvm_bridge_144(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static long _jvm_bridge_145(SqlSettings var0) {
      return var0.maxLifetime();
   }

   private static void _jvm_bridge_146(Object var0, String var1, Class var2, Object var3) {
      set(var0, var1, var2, var3);
   }

   private static Throwable _jvm_bridge_147(Throwable var0) {
      return unwrap(var0);
   }

   private static ConcurrentMap _jvm_bridge_148() {
      return _f_c76ac9();
   }

   private static void _jvm_bridge_149(SqlStorage.Pool var0) {
      var0.close();
   }

   private static ConcurrentMap _jvm_bridge_150() {
      return _f_503db2();
   }

   private static ConcurrentMap _jvm_bridge_151() {
      return _f_598161();
   }

   private static LinkedHashMap _jvm_bridge_152() {
      return _f_acfb0d();
   }

   private static LinkedHashMap _jvm_bridge_153() {
      return _f_df55e9();
   }

   private static void _jvm_bridge_154() {
      SqlDocuments.reset();
   }

   private static void _jvm_bridge_155(SqlSettings var0, File var1) {
      SqlBackendState.check(var0, var1);
   }

   private static boolean _jvm_bridge_156(SqlSettings var0) {
      return var0.mysql();
   }

   private static Path _jvm_bridge_157(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static String _jvm_bridge_158(SqlSettings var0) {
      return var0.driver();
   }

   private static String _jvm_bridge_159(SqlSettings var0, File var1) {
      return var0.url(var1);
   }

   private static Properties _jvm_bridge_160(SqlSettings var0) {
      return var0.properties();
   }

   private static boolean _jvm_bridge_161(SqlSettings var0) {
      return var0.mysql();
   }

   private static void _jvm_bridge_162(SqlSettings var0, File var1, Connection var2) {
      SqlMigration.ensure(var0, var1, var2);
   }

   private static void _jvm_bridge_163(SqlSettings var0, File var1) {
      SqlBackendState.record(var0, var1);
   }

   private static String _jvm_bridge_164(SqlSettings var0) {
      return var0.backend();
   }

   private static boolean _jvm_bridge_165(SqlSettings var0) {
      return var0.mysql();
   }

   private static record DatasetKey(Path root, Path legacy) {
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
      private static String[] _c_c36fdb;
      private static byte[][] _b_f6e76c;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public Path root() {
         return this._native_api_13();
      }

      public Path legacy() {
         return this._native_api_14();
      }

      private static void _sec_6325e5() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_fb1466(int var0, int var1) {
         String var2 = _c_c36fdb[var0];
         switch (var2 != null ? 1472648592 : 2077077200) {
            case 1472648592:
               return var2;
            case 2077077200:
               byte[] var3 = _b_f6e76c[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  94,
                  44,
                  95,
                  105,
                  107,
                  37,
                  97,
                  63,
                  58,
                  -67,
                  48,
                  -116,
                  -87,
                  -16,
                  58,
                  -83,
                  101,
                  -16,
                  2,
                  61,
                  -27,
                  -44,
                  -77,
                  -73,
                  46,
                  -41,
                  -9,
                  -10,
                  -8,
                  36,
                  -77,
                  110
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 723288947 : -1232670183) {
                     case -1232670183:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_c36fdb[var0] = var7;
                        return var7;
                     case 723288947:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (700069312) {
                           case 700069312:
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
         _b_f6e76c[0] = new byte[]{-10, -83, 100, 65, -128, -79, 81, 27, -35, 103, 6, -91, 91, 96};
         _b_f6e76c[1] = new byte[]{73, 121, 71, -45, 100, 116, 45, -123, 45, -3, 57, 56, -94, -83, 34, 7, 60, -94, 15, -121, -16, -107, -83, 1};
         _b_f6e76c[2] = new byte[]{47, 51, 30, 109, 89, 40, 54, 57, 22};
         _b_f6e76c[3] = new byte[]{-122, -128, -64, -101, -4, -124, -3};
         _b_f6e76c[4] = new byte[]{-128, -9, -67, 61, -95};
         _b_f6e76c[5] = new byte[]{-84, -86, 98, 91, -103, -94};
      }

      private String _native_api_10() {
         switch ((7686 * 7687 & 1) != 0 ? -43322023 : 159716377) {
            case -43322023:
               throw null;
            case 159716377:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((7492 * 7493 & 1) != 0 ? 1990394619 : 921545237) {
            case 921545237:
               return _jvm_bridge_17(this);
            case 1990394619:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((9601 * 9602 & 1) != 0 ? 1749330862 : -1031613710) {
            case -1031613710:
               return _jvm_bridge_18(this, var1);
            case 1749330862:
               throw null;
            default:
               throw null;
         }
      }

      private Path _native_api_13() {
         switch ((7981 * 7982 & 1) != 0 ? 1711983135 : 42529046) {
            case 42529046:
               return this.root;
            case 1711983135:
               throw null;
            default:
               throw null;
         }
      }

      private Path _native_api_14() {
         switch ((9837 * 9838 & 1) != 0 ? -1790697537 : -133241561) {
            case -1790697537:
               throw null;
            case -133241561:
               return this.legacy;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_c36fdb = new String[6];
         _b_f6e76c = new byte[6][];
         _str_chunk_0();
         _sec_6325e5();
      }

      private static String _jvm_bridge_16(SqlStorage.DatasetKey var0) {
         return ("SqlStorage.DatasetKey[root=" + (var0).root() + ", legacy=" + (var0).legacy() + "]");
      }

      private static int _jvm_bridge_17(SqlStorage.DatasetKey var0) {
         return java.util.Objects.hash((var0).root(), (var0).legacy());
      }

      private static boolean _jvm_bridge_18(SqlStorage.DatasetKey var0, Object var1) {
         return ((var1) instanceof SqlStorage.DatasetKey _o && java.util.Objects.equals((var0).root(), _o.root()) && java.util.Objects.equals((var0).legacy(), _o.legacy()));
      }
   }

   private static record Entry(Connection connection, long created, long returned) {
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
      private static String[] _c_5119f8;
      private static byte[][] _b_8847ec;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public Connection connection() {
         return this._native_api_14();
      }

      public long created() {
         return this._native_api_15();
      }

      public long returned() {
         return this._native_api_16();
      }

      private static void _sec_f83da3() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_b393ea(int var0, int var1) {
         String var2 = _c_5119f8[var0];
         switch (var2 != null ? 931908130 : -1752147341) {
            case -1752147341:
               byte[] var3 = _b_8847ec[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -70,
                  94,
                  -66,
                  -70,
                  121,
                  -3,
                  -49,
                  40,
                  -52,
                  -96,
                  99,
                  -77,
                  -44,
                  10,
                  84,
                  17,
                  -114,
                  48,
                  -82,
                  -55,
                  57,
                  101,
                  -85,
                  92,
                  -113,
                  18,
                  -23,
                  -97,
                  35,
                  0,
                  -34,
                  90
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1721347994 : -803403557) {
                     case -1721347994:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1886967829) {
                           case -1886967829:
                              continue;
                           default:
                              throw null;
                        }
                     case -803403557:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_5119f8[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 931908130:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_8847ec[0] = new byte[]{-30, -111, -17, -1, 98, 39, -107, 97, -37, 52, 63, -9, -42, -44};
         _b_8847ec[1] = new byte[]{-46, -49, -56, 109, 9, 104, -19, -1, -92, 36, 4, 106, -96, -109, 34, -42, -88, -90, -51, 30, 83, -32, -37, -121};
         _b_8847ec[2] = new byte[]{-1, 123, -105, -45, 127, -54, -16, 67, -44};
         _b_8847ec[3] = new byte[]{-58, -8, 73, 37, 74, 86, 59};
         _b_8847ec[4] = new byte[]{-10, -105, 53, -125, 33};
         _b_8847ec[5] = new byte[]{-85, -111, -22, -27, 104, 51};
      }

      private String _native_api_11() {
         switch ((222 * 223 & 1) != 0 ? -950872168 : 1683905559) {
            case -950872168:
               throw null;
            case 1683905559:
               return _jvm_bridge_18(this);
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((3851 * 3852 & 1) != 0 ? -2096906995 : 1497961867) {
            case -2096906995:
               throw null;
            case 1497961867:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((2359 * 2360 & 1) != 0 ? 880961697 : 122800278) {
            case 122800278:
               return _jvm_bridge_20(this, var1);
            case 880961697:
               throw null;
            default:
               throw null;
         }
      }

      private Connection _native_api_14() {
         switch ((2175 * 2176 & 1) != 0 ? -1453538051 : 754457983) {
            case -1453538051:
               throw null;
            case 754457983:
               return this.connection;
            default:
               throw null;
         }
      }

      private long _native_api_15() {
         switch ((7438 * 7439 & 1) != 0 ? 1884359779 : 1201261035) {
            case 1201261035:
               return this.created;
            case 1884359779:
               throw null;
            default:
               throw null;
         }
      }

      private long _native_api_16() {
         switch ((4214 * 4215 & 1) != 0 ? -2078603069 : -1410701667) {
            case -2078603069:
               throw null;
            case -1410701667:
               return this.returned;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_5119f8 = new String[6];
         _b_8847ec = new byte[6][];
         _str_chunk_0();
         _sec_f83da3();
      }

      private static String _jvm_bridge_18(SqlStorage.Entry var0) {
         return ("SqlStorage.Entry[connection=" + (var0).connection() + ", created=" + (var0).created() + ", returned=" + (var0).returned() + "]");
      }

      private static int _jvm_bridge_19(SqlStorage.Entry var0) {
         return java.util.Objects.hash((var0).connection(), (var0).created(), (var0).returned());
      }

      private static boolean _jvm_bridge_20(SqlStorage.Entry var0, Object var1) {
         return ((var1) instanceof SqlStorage.Entry _o && java.util.Objects.equals((var0).connection(), _o.connection()) && java.util.Objects.equals((var0).created(), _o.created()) && java.util.Objects.equals((var0).returned(), _o.returned()));
      }
   }

   private static final class Pool {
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
      final SqlSettings config;
      final File legacy;
      final SqlDialect dialect;
      final int maximum;
      final BlockingQueue<SqlStorage.Entry> idle = new LinkedBlockingQueue<>();
      final Set<Connection> all = ConcurrentHashMap.newKeySet();
      final AtomicInteger count = new AtomicInteger();
      volatile boolean closed;
      private static String[] _c_2bc34f;
      private static byte[][] _b_c9d821;

      Pool(SqlSettings var1, File var2) {
         this.config = var1;
         this.legacy = var2;
         this.dialect = SqlStorage.dialect(var1, var2);
         this.maximum = var1.mysql() ? var1.maximumPoolSize() : 1;
      }

      Connection borrow() throws SQLException {
         return this._native_api_15();
      }

      boolean expired(SqlStorage.Entry var1) {
         return this._native_api_16(var1);
      }

      Connection lease(SqlStorage.Entry var1) {
         return this._native_api_17(var1);
      }

      void release(SqlStorage.Entry var1) {
         this._native_api_18(var1);
      }

      void discard(Connection var1) {
         this._native_api_19(var1);
      }

      void close() {
         this._native_api_20();
      }

      private static InvocationHandler _lambda_bridge_8(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         switch ((418 * 419 & 1) != 0 ? -1093447388 : -1429564642) {
            case -1429564642:
               return _jvm_bridge_22(var0, var1, var2, var3);
            case -1093447388:
               throw null;
            default:
               throw null;
         }
      }

      private static void _sec_70020b() {
      }

      static {
         _native_clinit_23();
      }

      private static String _str_49c69c(int var0, int var1) {
         String var2 = _c_2bc34f[var0];
         switch (var2 != null ? -356113558 : 2136553154) {
            case -356113558:
               return var2;
            case 2136553154:
               byte[] var3 = _b_c9d821[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  110,
                  44,
                  94,
                  16,
                  -6,
                  -114,
                  -22,
                  -100,
                  90,
                  -11,
                  30,
                  41,
                  -86,
                  56,
                  125,
                  102,
                  -15,
                  105,
                  -106,
                  -37,
                  -68,
                  122,
                  -113,
                  8,
                  38,
                  125,
                  -116,
                  -42,
                  -15,
                  2,
                  -107,
                  34
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 828353376 : -1746957235) {
                     case -1746957235:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2bc34f[var0] = var7;
                        return var7;
                     case 828353376:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-140063340) {
                           case -140063340:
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
         _b_c9d821[0] = new byte[]{
            -69,
            -50,
            -3,
            17,
            20,
            112,
            72,
            -120,
            -78,
            28,
            -83,
            109,
            65,
            -43,
            -61,
            118,
            4,
            -117,
            38,
            -97,
            70,
            -103,
            42,
            76,
            -23,
            -96,
            23,
            -110,
            14,
            -31,
            44,
            40,
            -105,
            -61,
            -3,
            29,
            9,
            108
         };
         _b_c9d821[1] = new byte[]{
            25, -75, -14, -54, -67, 41, 100, 8, 27, 94, -118, -70, -31, -98, -67, -20, -70, -50, 26, 1, -15, -63, 79, -111, 110, -38, 31, 73, -79
         };
         _b_c9d821[2] = new byte[]{-60, -56, -125, 45, 19, 127, 60, -83, -65, 74, -50, 21, 90, -51};
         _b_c9d821[3] = new byte[]{117, -121, 91, -57, -7, 33, -69, 75, 65, 75, 10, -16, -83, -101, 120, -95, -92, -59, -122, 12, -91, -59, -116, -45};
         _b_c9d821[4] = new byte[]{35, 9, 39, 121, -12, -71, -123, -9, 74};
         _b_c9d821[5] = new byte[]{-20, 89, -7, 6, 55, -10, 78};
         _b_c9d821[6] = new byte[]{52, -64, -95, -96, -76};
         _b_c9d821[7] = new byte[]{98, -26, 121, 79, -10, 69};
      }

      private Connection _native_api_15() {
         if ((2722 * 2723 & 1) != 0) {
            throw null;
         } else {
            long var1 = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(_jvm_bridge_24(this.config));

            while (!this.closed) {
               SqlStorage.Entry var3 = this.idle.poll();
               if (var3 != null) {
                  int var13 = -172604040 ^ -172604040;

                  try {
                     var13 = !_jvm_bridge_25(this, var3) && _jvm_bridge_26(var3).isValid(-138873882 + 138873884)
                        ? 1687303921 ^ 1687303920
                        : -106402801 + 106402801;
                  } catch (SQLException var11) {
                  }

                  if (var13 != 0) {
                     return _jvm_bridge_29(this, var3);
                  }

                  _jvm_bridge_28(this, _jvm_bridge_27(var3));
               } else {
                  int var4 = this.count.get();
                  if (var4 < this.maximum && this.count.compareAndSet(var4, var4 + -134328525 + 134328526)) {
                     try {
                        Connection var14 = _jvm_bridge_30(this.config, this.legacy);
                        this.all.add(var14);
                        return _jvm_bridge_31(this, new SqlStorage.Entry(var14, System.currentTimeMillis(), System.currentTimeMillis()));
                     } catch (SQLException var9) {
                        this.count.decrementAndGet();
                        throw var9;
                     }
                  }

                  long var5 = var1 - System.nanoTime();
                  if (var5 <= 0L) {
                     String var8 = _jvm_bridge_32(this.config, this.legacy);
                     throw new SQLTimeoutException(
                        new String(
                              new char[]{
                                 (char)('蓤' ^ '蒷'),
                                 (char)(29247 ^ 29294),
                                 (char)(29547 ^ 29479),
                                 (char)(9265 ^ 9233),
                                 (char)(11453 ^ 11486),
                                 (char)('쨤' ^ '쩋'),
                                 (char)(26280 ^ 26310),
                                 (char)('쎇' ^ '쏩'),
                                 (char)('굈' ^ '괭'),
                                 (char)('꒭' ^ '\ua4ce'),
                                 (char)(5521 ^ 5605),
                                 (char)('趭' ^ '跄'),
                                 (char)('텊' ^ '턥'),
                                 (char)(16810 ^ 16836),
                                 (char)('톿' ^ '톟'),
                                 (char)('롞' ^ '렮'),
                                 (char)('껄' ^ '꺫'),
                                 (char)(31662 ^ 31681),
                                 (char)(11804 ^ 11888),
                                 (char)('ꞷ' ^ 'ꞗ'),
                                 (char)('\udd0a' ^ '\udd7e'),
                                 (char)(7905 ^ 7816),
                                 (char)('삺' ^ '샗'),
                                 (char)('龀' ^ '鿥'),
                                 (char)(24951 ^ 24851),
                                 (char)('\uee33' ^ '\uee13'),
                                 (char)('껜' ^ '꺳'),
                                 (char)('추' ^ '췡'),
                                 (char)(31801 ^ 31821),
                                 (char)('훷' ^ '훗'),
                                 (char)('诺' ^ '讜'),
                                 (char)(18033 ^ 17950),
                                 (char)('裺' ^ '袈'),
                                 (char)(28480 ^ 28512),
                                 (char)(7931 ^ 7839),
                                 (char)(25219 ^ 25314),
                                 (char)(9905 ^ 9925),
                                 (char)(12434 ^ 12531),
                                 (char)(28828 ^ 28911),
                                 (char)(23923 ^ 23830),
                                 (char)('끯' ^ '뀛'),
                                 (char)('꒝' ^ '꒽')
                              }
                           )
                           + var8
                     );
                  }

                  try {
                     var3 = this.idle.poll(var5, TimeUnit.NANOSECONDS);
                  } catch (InterruptedException var10) {
                     Thread.currentThread().interrupt();
                     throw new SQLException(_str_49c69c(0, 1691847836), var10);
                  }

                  if (var3 != null) {
                     if (!_jvm_bridge_33(this, var3)) {
                        return _jvm_bridge_36(this, var3);
                     }

                     _jvm_bridge_35(this, _jvm_bridge_34(var3));
                  }
               }
            }

            throw new SQLException(_str_49c69c(1, -85931996));
         }
      }

      private boolean _native_api_16(SqlStorage.Entry var1) {
         switch ((9558 * 9559 & 1) != 0 ? -623498277 : -1893949639) {
            case -1893949639:
               long var2 = System.currentTimeMillis();

               return ((switch (var2 - _jvm_bridge_37(var1) <= _jvm_bridge_38(this.config) ? 1716127265 : 1882271435) {
                  case 1716127265 -> {
                     switch (var2 - _jvm_bridge_39(var1) > _jvm_bridge_40(this.config) ? 928318325 : 2027854998) {
                        case 928318325:
                           break;
                        case 2027854998:
                           yield -35006717 + 35006717;
                        default:
                           throw null;
                     }
                  }
                  case 1882271435 -> {
                     yield -765469962 ^ -765469961;
                     switch (909294796) {
                        case 909294796:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }) != 0);
            case -623498277:
               throw null;
            default:
               throw null;
         }
      }

      private Connection _native_api_17(SqlStorage.Entry var1) {
         switch ((8348 * 8349 & 1) != 0 ? -1774292510 : 460931031) {
            case -1774292510:
               throw null;
            case 460931031:
               Connection var2 = _jvm_bridge_42(this.dialect, _jvm_bridge_41(var1));
               AtomicBoolean var3 = new AtomicBoolean();
               ClassLoader var10000 = SqlStorage.class.getClassLoader();
               Class[] var10001 = new Class[-96948427 + 96948428];
               var10001[1503190131 ^ 1503190131] = Connection.class;
               return (Connection)Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_43(this, var3, var1, var2));
            default:
               throw null;
         }
      }

      private void _native_api_18(SqlStorage.Entry var1) {
         if ((611 * 612 & 1) != 0) {
            throw null;
         } else {
            try {
               Connection var2 = _jvm_bridge_44(var1);
               if (!var2.getAutoCommit()) {
                  var2.rollback();
                  var2.setAutoCommit(((1805244102 ^ 1805244103) != 0));
               }

               if (var2.isReadOnly()) {
                  var2.setReadOnly(((2109792926 ^ 2109792926) != 0));
               }

               var2.clearWarnings();
               if (!this.closed && !_jvm_bridge_45(this, var1) && !var2.isClosed()) {
                  this.idle.offer(new SqlStorage.Entry(var2, _jvm_bridge_47(var1), System.currentTimeMillis()));
               } else {
                  _jvm_bridge_46(this, var2);
               }
            } catch (SQLException var3) {
               _jvm_bridge_49(this, _jvm_bridge_48(var1));
            }
         }
      }

      private void _native_api_19(Connection var1) {
         if ((4600 * 4601 & 1) != 0) {
            throw null;
         } else {
            if (this.all.remove(var1)) {
               try {
                  var1.close();
               } catch (SQLException var3) {
               }

               this.count.decrementAndGet();
            }
         }
      }

      private void _native_api_20() {
         switch ((5410 * 5411 & 1) != 0 ? -2044870820 : -574957180) {
            case -2044870820:
               throw null;
            case -574957180:
               this.closed = (((24422828 ^ -24422827) + ((24422828 & -24422827) << 1)) != 0);
               Iterator var1 = List.copyOf(this.all).iterator();

               while (true) {
                  switch (var1.hasNext() ? 1772732896 : 1566527299) {
                     case 1566527299:
                        this.idle.clear();
                        return;
                     case 1772732896:
                        Connection var2 = (Connection)var1.next();
                        _jvm_bridge_50(this, var2);
                        switch (-204995445) {
                           case -204995445:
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

      private Object _native_api_21(AtomicBoolean var1, SqlStorage.Entry var2, Connection var3, Object var4, Method var5, Object[] var6) {
         if ((6453 * 6454 & 1) != 0) {
            throw null;
         } else if (var5.getName()
            .equals(new String(new char[]{(char)(9054 ^ 9021), (char)('販' ^ '賅'), (char)('랛' ^ '럴'), (char)(9348 ^ 9463), (char)('뻽' ^ '뺘')}))) {
            if (var1.compareAndSet(((-47340251 + 47340251) != 0), (((169862369 ^ -169862368) + ((169862369 & -169862368) << 1)) != 0))) {
               _jvm_bridge_51(this, var2);
            }

            return null;
         } else if (!var5.getName()
            .equals(
               new String(
                  new char[]{
                     (char)('驹' ^ '騐'),
                     (char)('黆' ^ '麵'),
                     (char)(31303 ^ 31236),
                     (char)(21005 ^ 21089),
                     (char)('즆' ^ '짩'),
                     (char)('붋' ^ '뷸'),
                     (char)(16522 ^ 16623),
                     (char)('\ue09f' ^ '\ue0fb')
                  }
               )
            )) {
            if (var1.get()) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)('轈' ^ '輋'),
                        (char)('蕚' ^ '蔵'),
                        (char)('뀞' ^ '끰'),
                        (char)(7431 ^ 7529),
                        (char)(12196 ^ 12225),
                        (char)('꛴' ^ 'ꚗ'),
                        (char)(29868 ^ 29912),
                        (char)('\ue47e' ^ '\ue417'),
                        (char)('쮚' ^ '쯵'),
                        (char)(6550 ^ 6648),
                        (char)(18166 ^ 18134),
                        (char)('\udd73' ^ '\udd1f'),
                        (char)('웥' ^ '욀'),
                        (char)('퍓' ^ '팲'),
                        (char)(17823 ^ 17900),
                        (char)('ꮰ' ^ 'ꯕ'),
                        (char)('텭' ^ '텍'),
                        (char)('踖' ^ '蹿'),
                        (char)('퉺' ^ '툉'),
                        (char)(15965 ^ 15997),
                        (char)(12455 ^ 12484),
                        (char)('엣' ^ '얏'),
                        (char)(9455 ^ 9344),
                        (char)('먫' ^ '멘'),
                        (char)('訋' ^ '詮'),
                        (char)('胦' ^ '肂')
                     }
                  )
               );
            } else {
               try {
                  return var5.invoke(var3, var6);
               } catch (InvocationTargetException var8) {
                  throw var8.getCause();
               }
            }
         } else {
            return Boolean.valueOf(
               ((!var1.get() && !_jvm_bridge_52(var2).isClosed() ? -216400730 + 216400730 : (103353808 ^ -103353807) + ((103353808 & -103353807) << 1)) != 0)
            );
         }
      }

      private static InvocationHandler _jvm_bridge_22(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         return (var4, var5, var6) -> this._native_api_21(var1, var2, var3, var4, var5, var6);
      }

      private static void _native_clinit_23() {
         _c_2bc34f = new String[8];
         _b_c9d821 = new byte[8][];
         _str_chunk_0();
         _sec_70020b();
      }

      private static long _jvm_bridge_24(SqlSettings var0) {
         return var0.connectionTimeout();
      }

      private static boolean _jvm_bridge_25(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static Connection _jvm_bridge_26(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static Connection _jvm_bridge_27(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_28(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static Connection _jvm_bridge_29(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static Connection _jvm_bridge_30(SqlSettings var0, File var1) {
         return SqlStorage.raw(var0, var1);
      }

      private static Connection _jvm_bridge_31(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static String _jvm_bridge_32(SqlSettings var0, File var1) {
         return var0.dataset(var1);
      }

      private static boolean _jvm_bridge_33(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static Connection _jvm_bridge_34(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_35(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static Connection _jvm_bridge_36(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.lease(var1);
      }

      private static long _jvm_bridge_37(SqlStorage.Entry var0) {
         return var0.created();
      }

      private static long _jvm_bridge_38(SqlSettings var0) {
         return var0.maxLifetime();
      }

      private static long _jvm_bridge_39(SqlStorage.Entry var0) {
         return var0.returned();
      }

      private static long _jvm_bridge_40(SqlSettings var0) {
         return var0.idleTimeout();
      }

      private static Connection _jvm_bridge_41(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static Connection _jvm_bridge_42(SqlDialect var0, Connection var1) {
         return var0.wrap(var1);
      }

      private static InvocationHandler _jvm_bridge_43(SqlStorage.Pool var0, AtomicBoolean var1, SqlStorage.Entry var2, Connection var3) {
         return _lambda_bridge_8(var0, var1, var2, var3);
      }

      private static Connection _jvm_bridge_44(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static boolean _jvm_bridge_45(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         return var0.expired(var1);
      }

      private static void _jvm_bridge_46(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static long _jvm_bridge_47(SqlStorage.Entry var0) {
         return var0.created();
      }

      private static Connection _jvm_bridge_48(SqlStorage.Entry var0) {
         return var0.connection();
      }

      private static void _jvm_bridge_49(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static void _jvm_bridge_50(SqlStorage.Pool var0, Connection var1) {
         var0.discard(var1);
      }

      private static void _jvm_bridge_51(SqlStorage.Pool var0, SqlStorage.Entry var1) {
         var0.release(var1);
      }

      private static Connection _jvm_bridge_52(SqlStorage.Entry var0) {
         return var0.connection();
      }
   }
}
