package t.me.bruhstudio.bruhfunclan.storage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SqlDialect {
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
   private final boolean mysql;
   private final String prefix;
   private final Map<String, Set<String>> textColumns = new ConcurrentHashMap<>();
   private static final Pattern TABLE = Pattern.compile(_str_dc7194(50, -1278130584));
   private static final Pattern INDEX_IF_NOT_EXISTS_PARSE = Pattern.compile(_str_dc7194(51, -804700958));
   private static final Pattern MYSQL_DUPLICATE_UPDATE = Pattern.compile(_str_dc7194(52, 1984001102));
   private static final Pattern CREATE_INDEX_COLUMNS = Pattern.compile(_str_dc7194(53, -1803940861));
   private static final Pattern UPDATE_TABLE = Pattern.compile(_str_dc7194(54, 179744214));
   private static final Pattern SQLITE_CONFLICT_UPDATE = Pattern.compile(_str_dc7194(55, -1460728606));
   private static final Pattern QUOTED_IDENTIFIER = Pattern.compile(_str_dc7194(56, -920125579));
   private static final Pattern SQL_STRING_LITERAL = Pattern.compile(_str_dc7194(57, 1868556993));
   private static final Pattern PRAGMA_TABLE_INFO = Pattern.compile(_str_dc7194(58, -1919622221));
   private static final Pattern CREATE_TABLE_NAME = Pattern.compile(_str_dc7194(59, 600626964));
   private static final Pattern INDEXED_COLUMN_NAMES = Pattern.compile(_str_dc7194(60, 1074093406));
   private static final Pattern CREATE_INDEX_IF_NOT_EXISTS = Pattern.compile(_str_dc7194(61, -432157930));
   private static final Pattern PRAGMA_TABLE_INFO_PREFIX = Pattern.compile(_str_dc7194(62, 74152338));
   private static final Pattern NOW_FUNCTION = Pattern.compile(_str_dc7194(63, -1163667498));
   private static final Pattern FOR_UPDATE_SUFFIX = Pattern.compile(_str_dc7194(64, -656620672));
   private static final Pattern LAST_INSERT_ID_FUNCTION = Pattern.compile(_str_dc7194(65, 2031135406));
   private static final Pattern VALUES_COLUMN_FUNCTION = Pattern.compile(_str_dc7194(66, -1622605410));
   private static final Pattern INSERT_IGNORE = Pattern.compile(_str_dc7194(67, 1031895879));
   private static final Pattern NOCASE_COLLATION = Pattern.compile(_str_dc7194(68, 1404756880));
   private static final Pattern INDEX_IF_NOT_EXISTS_CLAUSE = Pattern.compile(_str_dc7194(69, -235450373));
   private static final Pattern CREATE_INDEX = Pattern.compile(_str_dc7194(70, 372238241));
   private static final Pattern BEGIN_IMMEDIATE = Pattern.compile(_str_dc7194(71, -1268223865));
   private static final Pattern LAST_INSERT_ROWID_FUNCTION = Pattern.compile(_str_dc7194(72, 715108313));
   private static final Pattern CONFLICT_SUFFIX = Pattern.compile(_str_dc7194(73, 1221868194));
   private static final Pattern CONFLICT_DO_NOTHING = Pattern.compile(_str_dc7194(74, -385043089));
   private static final Pattern EXCLUDED_COLUMN = Pattern.compile(_str_dc7194(75, 256250193));
   private static final Pattern INSERT_OR_IGNORE = Pattern.compile(_str_dc7194(76, -1384255473));
   private static final Pattern MYSQL_TABLE_OPTIONS = Pattern.compile(_str_dc7194(77, -1012219088));
   private static final Pattern UNSIGNED_TYPE = Pattern.compile(_str_dc7194(78, 1642281814));
   private static final Pattern MYSQL_TEXT_OR_JSON_TYPE = Pattern.compile(_str_dc7194(79, -2044990622));
   private static final Pattern MYSQL_BINARY_TYPE = Pattern.compile(_str_dc7194(80, 609526116));
   private static final Pattern AUTO_INCREMENT_KEYWORD = Pattern.compile(_str_dc7194(81, 1518931234));
   private static final Pattern MYSQL_UNIQUE_KEY = Pattern.compile(_str_dc7194(82, -121509677));
   private static final Pattern MYSQL_INDEX_DECLARATION = Pattern.compile(_str_dc7194(83, 519729122));
   private static final Pattern CURRENT_TIMESTAMP_PRECISION = Pattern.compile(_str_dc7194(84, -1086929406));
   private static final Pattern MYSQL_ON_UPDATE_TIMESTAMP = Pattern.compile(_str_dc7194(85, -579892704));
   private static final Pattern INTEGER_TYPE = Pattern.compile(_str_dc7194(86, 1940353776));
   private static final Pattern TEXT_DEFAULT_LITERAL = Pattern.compile(_str_dc7194(87, -1847555853));
   private static final Pattern BLOB_TYPE = Pattern.compile(_str_dc7194(88, 907339590));
   private static final Pattern LONG_TEXT_TYPE = Pattern.compile(_str_dc7194(89, 1414345099));
   private static final Pattern CONTAINS_TEXT_TYPE = Pattern.compile(_str_dc7194(90, -897211536));
   private static final Pattern INTEGER_COLUMN_TYPE = Pattern.compile(_str_dc7194(91, 1757302578));
   private static final Pattern AUTOINCREMENT_KEYWORD = Pattern.compile(_str_dc7194(92, -1897200944));
   private static final Pattern TABLE_CONSTRAINT = Pattern.compile(_str_dc7194(93, 790810688));
   private static final Pattern WHITESPACE = Pattern.compile(_str_dc7194(94, 1297869159));
   private static final Pattern AUTO_INCREMENT_COLUMN = Pattern.compile(_str_dc7194(95, -476839963));
   private static final Pattern KEY_CONSTRAINT = Pattern.compile(_str_dc7194(96, 29905633));
   private static final Pattern INDEXED_COLUMN = Pattern.compile(_str_dc7194(97, -1509877495));
   private static final Pattern INDEX_COLUMN_LENGTH_SUFFIX = Pattern.compile(_str_dc7194(98, -1002827588));
   private static final Pattern COMMA = Pattern.compile(_str_dc7194(21, -1349899511));
   private static final Pattern CREATE_TABLE = Pattern.compile(_str_dc7194(99, 2054314278));
   private static final Pattern INSERT_PREFIX = Pattern.compile(_str_dc7194(100, -1733380317));
   private static final Pattern INSERT_OR_REPLACE = Pattern.compile(_str_dc7194(101, 1055343975));
   private static final int MAX_CACHED_SQL = 256;
   private static final int MAX_CACHED_CHARACTERS = 65536;
   private static final int MAX_CACHEABLE_SQL_LENGTH = 8192;
   private final LinkedHashMap<String, String> sqlCache = new LinkedHashMap<>(32, 0.75F, true);
   private int cachedCharacters;
   private static String[] _c_70e205 = new String[108];
   private static byte[][] _b_bbb637 = new byte[108][];

   public String sql(String var1) {
      return this._native_api_104(var1);
   }

   private static boolean cacheable(String var0) {
      return _native_api_105(var0);
   }

   private static boolean startsKeyword(String var0, int var1, String var2) {
      return _native_api_106(var0, var1, var2);
   }

   public SqlDialect(boolean var1, String var2) {
      this.mysql = var1;
      this.prefix = var1 ? var2 : "";
   }

   public boolean mysql() {
      return this._native_api_107();
   }

   public String table(String var1) {
      return this._native_api_108(var1);
   }

   static List<String> split(String var0) {
      return _native_api_109(var0);
   }

   String create(String var1) {
      return this._native_api_110(var1);
   }

   private String translate(String var1) {
      return this._native_api_111(var1);
   }

   boolean ignore(String var1) {
      return this._native_api_112(var1);
   }

   boolean indexExists(Connection var1, String var2) throws SQLException {
      return this._native_api_113(var1, var2);
   }

   public Connection wrap(Connection var1) {
      return this._native_api_114(var1);
   }

   Object metadata(DatabaseMetaData var1) {
      return this._native_api_115(var1);
   }

   Object statement(Statement var1, Connection var2, String var3) {
      return this._native_api_116(var1, var2, var3);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _str_chunk_9();
      _str_chunk_10();
      _str_chunk_11();
      _sec_f37700();
   }

   private static Function _lambda_bridge_24(List var0) {
      return _jvm_bridge_126(var0);
   }

   private static Function _lambda_bridge_25() {
      return _jvm_bridge_127();
   }

   private static Function _lambda_bridge_26(SqlDialect var0) {
      return _jvm_bridge_128(var0);
   }

   private static Function _lambda_bridge_27(SqlDialect var0) {
      return _jvm_bridge_129(var0);
   }

   private static Function _lambda_bridge_28(SqlDialect var0) {
      return _jvm_bridge_130(var0);
   }

   private static InvocationHandler _lambda_bridge_29(SqlDialect var0, Connection var1) {
      switch ((9058 * 9059 & 1) != 0 ? -143803203 : 1507204229) {
         case -143803203:
            throw null;
         case 1507204229:
            return _jvm_bridge_131(var0, var1);
         default:
            throw null;
      }
   }

   private static InvocationHandler _lambda_bridge_30(SqlDialect var0, DatabaseMetaData var1) {
      switch ((1649 * 1650 & 1) != 0 ? -1786224673 : -10532890) {
         case -1786224673:
            throw null;
         case -10532890:
            return _jvm_bridge_132(var0, var1);
         default:
            throw null;
      }
   }

   private static InvocationHandler _lambda_bridge_31(SqlDialect var0, String var1, Connection var2, Statement var3) {
      switch ((3137 * 3138 & 1) != 0 ? -1256341344 : 176366564) {
         case -1256341344:
            throw null;
         case 176366564:
            return _jvm_bridge_133(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_32(Set var0) {
      return _jvm_bridge_134(var0);
   }

   private static void _sec_f37700() {
   }

   private static Pattern _f_75f753() {
      return CREATE_TABLE;
   }

   private static Pattern _f_c649d9() {
      return INDEXED_COLUMN_NAMES;
   }

   private static Pattern _f_e732d() {
      return COMMA;
   }

   private static Pattern _f_13c075() {
      return INDEX_COLUMN_LENGTH_SUFFIX;
   }

   private static Pattern _f_77e51e() {
      return INDEXED_COLUMN;
   }

   private static Pattern _f_282ad1() {
      return KEY_CONSTRAINT;
   }

   private static Pattern _f_52753a() {
      return WHITESPACE;
   }

   private static Pattern _f_21374a() {
      return AUTO_INCREMENT_COLUMN;
   }

   private static Pattern _f_44d0e() {
      return WHITESPACE;
   }

   private static Pattern _f_16369a() {
      return WHITESPACE;
   }

   private static Pattern _f_727a4() {
      return TABLE_CONSTRAINT;
   }

   private static Pattern _f_ee9e24() {
      return AUTOINCREMENT_KEYWORD;
   }

   private static Pattern _f_c5d794() {
      return INTEGER_COLUMN_TYPE;
   }

   private static Pattern _f_216df() {
      return CONTAINS_TEXT_TYPE;
   }

   private static Pattern _f_1737f8() {
      return LONG_TEXT_TYPE;
   }

   private static Pattern _f_3cc5f7() {
      return BLOB_TYPE;
   }

   private static Pattern _f_59042c() {
      return TEXT_DEFAULT_LITERAL;
   }

   private static Pattern _f_4523b1() {
      return INTEGER_TYPE;
   }

   private static Pattern _f_f20369() {
      return MYSQL_ON_UPDATE_TIMESTAMP;
   }

   private static Pattern _f_7a10ab() {
      return CURRENT_TIMESTAMP_PRECISION;
   }

   private static Pattern _f_a6f097() {
      return MYSQL_INDEX_DECLARATION;
   }

   private static Pattern _f_8e5c48() {
      return MYSQL_UNIQUE_KEY;
   }

   private static Pattern _f_cddcf0() {
      return AUTO_INCREMENT_KEYWORD;
   }

   private static Pattern _f_d59d93() {
      return MYSQL_BINARY_TYPE;
   }

   private static Pattern _f_7f853a() {
      return MYSQL_TEXT_OR_JSON_TYPE;
   }

   private static Pattern _f_11dd57() {
      return UNSIGNED_TYPE;
   }

   private static Pattern _f_b5ccf3() {
      return CREATE_TABLE_NAME;
   }

   private static Pattern _f_7d6752() {
      return MYSQL_TABLE_OPTIONS;
   }

   private static Pattern _f_d6bb68() {
      return PRAGMA_TABLE_INFO;
   }

   private static Pattern _f_b1090f() {
      return SQL_STRING_LITERAL;
   }

   private static Pattern _f_37bb68() {
      return QUOTED_IDENTIFIER;
   }

   private static Pattern _f_297e7e() {
      return INSERT_OR_IGNORE;
   }

   private static Pattern _f_eaeca2() {
      return INSERT_OR_REPLACE;
   }

   private static Pattern _f_55e591() {
      return SQLITE_CONFLICT_UPDATE;
   }

   private static Pattern _f_c31aca() {
      return EXCLUDED_COLUMN;
   }

   private static Pattern _f_2ea998() {
      return CONFLICT_DO_NOTHING;
   }

   private static Pattern _f_664fbd() {
      return CONFLICT_SUFFIX;
   }

   private static Pattern _f_823158() {
      return INSERT_PREFIX;
   }

   private static Pattern _f_5a4fc0() {
      return LAST_INSERT_ROWID_FUNCTION;
   }

   private static Pattern _f_79824c() {
      return BEGIN_IMMEDIATE;
   }

   private static Pattern _f_86a38b() {
      return TABLE;
   }

   private static Pattern _f_ec152f() {
      return UPDATE_TABLE;
   }

   private static Pattern _f_f84404() {
      return CREATE_INDEX;
   }

   private static Pattern _f_f19ebb() {
      return INDEX_IF_NOT_EXISTS_CLAUSE;
   }

   private static Pattern _f_6ec107() {
      return CREATE_INDEX_COLUMNS;
   }

   private static Pattern _f_df4997() {
      return NOCASE_COLLATION;
   }

   private static Pattern _f_e04b51() {
      return INSERT_IGNORE;
   }

   private static Pattern _f_d864c4() {
      return MYSQL_DUPLICATE_UPDATE;
   }

   private static Pattern _f_751f2f() {
      return VALUES_COLUMN_FUNCTION;
   }

   private static Pattern _f_c475ca() {
      return LAST_INSERT_ID_FUNCTION;
   }

   private static Pattern _f_7654d5() {
      return FOR_UPDATE_SUFFIX;
   }

   private static Pattern _f_10834d() {
      return NOW_FUNCTION;
   }

   private static Pattern _f_13a762() {
      return PRAGMA_TABLE_INFO_PREFIX;
   }

   private static Pattern _f_7b36bf() {
      return CREATE_INDEX_IF_NOT_EXISTS;
   }

   private static Pattern _f_4cc33b() {
      return INDEX_IF_NOT_EXISTS_PARSE;
   }

   private static String _str_dc7194(int var0, int var1) {
      String var2 = _c_70e205[var0];
      switch (var2 != null ? 327188101 : -176187819) {
         case -176187819:
            byte[] var3 = _b_bbb637[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -35,
               108,
               71,
               -13,
               24,
               103,
               -97,
               -22,
               75,
               101,
               -10,
               -12,
               -45,
               58,
               -70,
               -108,
               -16,
               -28,
               -112,
               -110,
               94,
               -41,
               -111,
               87,
               116,
               48,
               91,
               5,
               120,
               -113,
               -101,
               92
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 181152796 : 101488458) {
                  case 101488458:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_70e205[var0] = var7;
                     return var7;
                  case 181152796:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1304918681) {
                        case -1304918681:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 327188101:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_bbb637[0] = new byte[]{19, -5, 36, -55, -51, -13, -5, -53, -123, -13, -99, -2, 7, -96, -41, -92, 58, 124};
      _b_bbb637[1] = new byte[]{-13, -36, 7, 94, 41, -64, -64, 64, 123, -45, -95, 96, -2, -116, -32, 58, -61, 80};
      _b_bbb637[2] = new byte[]{27, 81, 88, -21, -33};
      _b_bbb637[3] = new byte[]{78, -102, -94, 81, -22, -20, 13};
      _b_bbb637[4] = new byte[]{-28};
      _b_bbb637[5] = new byte[]{-59};
      _b_bbb637[6] = new byte[]{56};
      _b_bbb637[7] = new byte[]{-72, 87, -111, -70, 99, 64, 83, -81, 61, 78, 57, -73, -71, 0};
      _b_bbb637[8] = new byte[]{53, 67, -70, 30, -109, 48, 110, 26};
      _b_bbb637[9] = new byte[]{-14, -97, -30, 106, 41, -108, 58, 24, 3, -18, 48, 7};
      _b_bbb637[10] = new byte[]{72, -97, 38, -49, -107, -98, -24, -59};
      _b_bbb637[11] = new byte[]{111, 81, 97, 45, -92, 89, -72, 49};
      _b_bbb637[12] = new byte[]{108, -57, -99, -115, -72, -59, 87, -11, -106, -81, 91, -30};
      _b_bbb637[13] = new byte[]{3, 49, -43, -25, -54, 39};
      _b_bbb637[14] = new byte[]{110, -68, 24, 83, -83, -84, -58, 71, -17, -87, -74, 67, 112, -21, -10, 43, 80};
   }

   private static void _str_chunk_1() {
      _b_bbb637[15] = new byte[]{
         33, 49, 104, -112, -27, 85, -117, -77, -46, 70, -30, -67, 91, 43, -41, -49, 97, -33, -118, -15, -96, -23, -1, 27, -45, 120, 70, 117, -114, -80, -30
      };
      _b_bbb637[16] = new byte[]{-107, -123, 23, 24, 52, -78, -98, 118, 4, -59};
      _b_bbb637[17] = new byte[]{67, 126, -91, 118, -122, 126, 20, 22};
      _b_bbb637[18] = new byte[]{
         120, 9, -19, -19, -40, 12, 62, -14, -18, 25, 64, -9, 27, 87, 12, -121, 85, -125, 49, -127, -5, -70, 32, 73, -66, 85, -15, 12, -81, -26, 50, 83, 22, 20
      };
      _b_bbb637[19] = new byte[]{-90, 42, 20, 90};
      _b_bbb637[20] = new byte[]{-8, -120, 79, -82};
      _b_bbb637[21] = new byte[]{-8};
      _b_bbb637[22] = new byte[]{64};
   }

   private static void _str_chunk_2() {
      _b_bbb637[23] = new byte[]{
         31,
         92,
         -11,
         -43,
         -54,
         70,
         65,
         -58,
         -120,
         84,
         65,
         -39,
         3,
         3,
         27,
         -89,
         46,
         -62,
         39,
         -91,
         -122,
         -19,
         33,
         25,
         -44,
         101,
         -28,
         53,
         -55,
         -103,
         12,
         91,
         96,
         90,
         -10,
         -36,
         -36,
         95,
         47,
         -42,
         -108,
         81,
         69,
         -46,
         98,
         14,
         23,
         -41,
         15,
         -16,
         3,
         -108,
         -29,
         -31,
         32,
         120,
         -80,
         8,
         -21,
         57,
         -67,
         -93,
         53,
         122,
         108,
         88,
         -22,
         -80,
         -3,
         107,
         17,
         -20,
         -10,
         89,
         78,
         -65,
         11,
         28,
         27,
         -71,
         52,
         -35,
         34,
         -80,
         -115,
         -18,
         42,
         9,
         -62,
         11,
         -22,
         65,
         -59,
         -53,
         73,
         15,
         101,
         57,
         -8,
         -61,
         -87,
         114,
         15,
         -26,
         -82,
         126,
         125,
         -5,
         46,
         47,
         104,
         -76,
         46,
         -35,
         59,
         -68,
         -127,
         -3,
         43,
         113,
         -93,
         4,
         -16,
         42,
         -67,
         -38,
         36,
         108,
         108,
         125,
         -33,
         -4,
         -3,
         77,
         23,
         -24,
         -74,
         101,
         109,
         -69,
         11,
         9,
         108,
         -76,
         46,
         -35,
         59,
         -68,
         -127,
         -3,
         36,
         113,
         -68,
         120,
         -126,
         54,
         -69,
         -77,
         66,
         19,
         125,
         53,
         -119,
         -71,
         -87,
         83,
         50,
         -87,
         -86,
         123,
         40,
         -47,
         16,
         0,
         9,
         -41,
         8,
         -1,
         8,
         -98,
         -67,
         -49,
         14,
         64,
         -116,
         42,
         -53,
         57,
         -102,
         -103,
         13,
         90,
         33,
         120,
         -105,
         -45,
         -58,
         94,
         52,
         -60,
         -108,
         67,
         40,
         -64,
         10,
         10,
         22,
         -78,
         65,
         -59,
         47,
         -77,
         -125,
         -25,
         48,
         103,
         -90,
         13,
         -32,
         43,
         -88,
         -57,
         33,
         126,
         24,
         88,
         -5,
         -47,
         -38,
         87,
         73,
         -96,
         -6,
         81,
         70,
         -45,
         98,
         27,
         5,
         -75,
         45,
         -44,
         49,
         -65,
         -114,
         -17,
         42,
         9,
         -62
      };
      _b_bbb637[24] = new byte[]{115, -68, 62, 33, -43, -46, -5, 74, -128, -52, -32, 59, 8, -114, -59, 90, 56, 88, -7, 66, -104, 116, -18, -125, -76, -113, 35};
      _b_bbb637[25] = new byte[]{38, 64, 120, -103, -16, 77, -75};
      _b_bbb637[26] = new byte[]{90, 60, -68, -14, -124, 45, 23, -25, -62, 53, 17, -30, 88};
   }

   private static void _str_chunk_3() {
      _b_bbb637[27] = new byte[]{21, 8, -42, 92, -61, 17, 106, 112, -15, 114, 75, 39};
      _b_bbb637[28] = new byte[]{49, 29, 28, -56, -112, 12, -38, -67, -50, 24, -94, -69, 90, 36, -28, -54, 101, -6, -48, -39, -42, -88, -48, 9, -104};
      _b_bbb637[29] = new byte[]{-94, -76, 89, 15, 124, -91, -14, 26, 58, -67, -12, 31, -96, -116};
      _b_bbb637[30] = new byte[]{106, -113, -110, 120, -68, -116, 87, 102, -11, -107, 36, 116, 97, -36, 20, 98};
      _b_bbb637[31] = new byte[]{16, -77, -76, -36, -46, -52, 121, -59, -108, -96, 23, -56, 14, -27, 65, -90, 32};
      _b_bbb637[32] = new byte[]{19, -91, -24, 37, -57, -64};
      _b_bbb637[33] = new byte[]{4, -70, 40, -113, -61, -86, -7, -6, -92, -120, -77, -4, 36, -63, -83, -5, 31, 19, -38, -63, -85, 42, -41, 56, -115, -64};
      _b_bbb637[34] = new byte[]{-49, -102, 79, -32, 17, -117, -28, -13, 66, -3, -28, -27, -58, -51, -77, -121};
      _b_bbb637[35] = new byte[]{-42, 20, -75, 107, 3, 3, 107, 122, 11, 65, 86, 36, -113, 30, 26};
      _b_bbb637[36] = new byte[]{58, -114, -81, -38, -1, -123, 17, -52, -86, -118, 106, -66, 63, -39, 82, -85, 8, 12, 25, -84, -77, 91, 10, 120, -120};
      _b_bbb637[37] = new byte[]{69, 58, 53, 12, -77, 57, -16, 18, -38, 32, -125, 32, 85, 98, -52, 118, 96, -5, -72};
      _b_bbb637[38] = new byte[]{-69, 88, 46, -117, 109, 83, -23, -118, 38, 75, -98, -100, -90, 14};
      _b_bbb637[39] = new byte[]{-88, 35};
      _b_bbb637[40] = new byte[]{-126, 83, -100, 74, 65, 95, 92, 98, 0};
      _b_bbb637[41] = new byte[]{45};
   }

   private static void _str_chunk_4() {
      _b_bbb637[42] = new byte[]{58, 13, 46, 16, -9, 15, -9, 39, -91, 18};
      _b_bbb637[43] = new byte[]{96, 45, 102, 101, -80, 42, -89, 77, -29, 56, -24, 87, 112, 109};
      _b_bbb637[44] = new byte[]{-21, -68, -66, -34, 39, -74, 119, -10, 83, -66, 29, -1};
      _b_bbb637[45] = new byte[]{-20, 84, -11, 32, 35, 74, 54, 2, 105, 93, 84, 37, -32, 30, 15};
      _b_bbb637[46] = new byte[]{-32, 35, -64, -114, 58, 61, 3, -96, 101, 42, 97, -121, -20, 105, 58};
      _b_bbb637[47] = new byte[]{84, 96, 24, -4, -109, 124, -57, -38, -54, 98, -98, -62, 81, 38, -4, -93, 109};
      _b_bbb637[48] = new byte[]{-67, 8, 70, 124, 105, 3, -98, 86, 58, 31, -2};
      _b_bbb637[49] = new byte[]{-5, -45, -112, -85, 46, -55, 36, -58};
      _b_bbb637[50] = new byte[]{
         -99,
         21,
         -1,
         105,
         88,
         125,
         44,
         113,
         28,
         25,
         97,
         21,
         -12,
         49,
         23,
         109,
         -41,
         -21,
         15,
         93,
         127,
         -33,
         20,
         -85,
         96,
         34,
         -53,
         -12,
         92,
         -116,
         54,
         -67,
         -16,
         108,
         -45,
         18,
         53,
         111,
         13,
         28,
         112,
         10,
         123,
         52,
         -112,
         84,
         84,
         29,
         -47,
         -28,
         29,
         82,
         29,
         -71,
         127,
         -34,
         82,
         57,
         -34,
         -22,
         99,
         -30,
         99,
         -48,
         -16,
         114,
         -33,
         19,
         36,
         114,
         18,
         42,
         8,
         10,
         24,
         110,
         -109,
         39,
         11,
         5,
         -59,
         -99,
         104,
         9,
         109,
         -16,
         109,
         -98,
         93,
         91,
         -48,
         -23,
         77,
         -110,
         43,
         -62,
         -49,
         107,
         -69,
         26,
         64,
         12,
         119,
         6,
         126,
         9,
         14,
         111,
         -32,
         28,
         73,
         122,
         -89,
         -117
      };
      _b_bbb637[51] = new byte[]{
         23,
         111,
         39,
         10,
         -77,
         21,
         -46,
         127,
         -15,
         5,
         -116,
         15,
         120,
         64,
         -17,
         55,
         57,
         -106,
         -42,
         22,
         -32,
         -104,
         -77,
         -62,
         -50,
         69,
         1,
         -127,
         -55,
         -17,
         -31,
         -89,
         100,
         48,
         108,
         126,
         -59,
         115,
         -54,
         77,
         -126,
         112,
         -92,
         68,
         19,
         91,
         -116,
         24,
         97,
         -13,
         -42,
         12,
         -32,
         -104,
         -77,
         -36,
         -10,
         46,
         15,
         -22,
         -78,
         -17,
         -27,
         -89,
         22
      };
   }

   private static void _str_chunk_5() {
      _b_bbb637[52] = new byte[]{
         -69,
         39,
         111,
         -84,
         10,
         113,
         -111,
         -46,
         89,
         98,
         -100,
         -58,
         -56,
         30,
         -73,
         -85,
         -3,
         -47,
         -123,
         -95,
         76,
         -48,
         -5,
         106,
         127,
         29,
         70,
         0,
         29,
         -82,
         -118,
         110,
         -46,
         76,
         67,
         -39,
         52
      };
      _b_bbb637[53] = new byte[]{
         -10,
         95,
         84,
         78,
         51,
         55,
         -121,
         49,
         6,
         53,
         -1,
         75,
         -7,
         109,
         -96,
         34,
         -82,
         -41,
         -62,
         90,
         42,
         -16,
         -62,
         -104,
         23,
         30,
         124,
         -82,
         83,
         -33,
         -110,
         -30,
         -126,
         72,
         20,
         79,
         64,
         53,
         -52,
         35,
         98,
         64,
         -92,
         60,
         -7,
         31
      };
      _b_bbb637[54] = new byte[]{
         35,
         -2,
         -104,
         -48,
         -112,
         -30,
         117,
         -109,
         -73,
         -99,
         16,
         -70,
         68,
         -61,
         73,
         -62,
         85,
         98,
         15,
         -80,
         -45,
         26,
         5,
         0,
         -99,
         -76,
         -59,
         83,
         -39,
         9,
         4,
         126,
         80,
         -95,
         -45,
         -92,
         -15,
         -29
      };
      _b_bbb637[55] = new byte[]{
         23,
         95,
         -63,
         40,
         -45,
         55,
         3,
         105,
         -26,
         39,
         69,
         47,
         26,
         117,
         26,
         114,
         84,
         -92,
         54,
         121,
         -24,
         -13,
         65,
         -59,
         -54,
         79,
         -98,
         -15,
         -78,
         -40,
         42,
         -35,
         98,
         74,
         -12,
         114,
         -45,
         84,
         44,
         49,
         -126,
         45,
         86,
         0,
         66,
         29,
         0,
         108,
         86,
         -87,
         43,
         127,
         -32,
         -88,
         85,
         -84,
         -45,
         104,
         -24,
         -34,
         -79,
         -85,
         90,
         -33,
         22,
         68
      };
      _b_bbb637[56] = new byte[]{-118, -69, 72, 5, 87, -70, -102, 95, 101, -60, -13, 96, -113, -17, -76, 127};
      _b_bbb637[57] = new byte[]{59, -82, 39, -90, -2, -86, -68, -39, -42, -95, -43, -64, 76, -9, -71, -89, 108, 39, -27, -38};
      _b_bbb637[58] = new byte[]{
         70,
         -80,
         -70,
         13,
         -126,
         -38,
         91,
         53,
         -71,
         -63,
         47,
         56,
         60,
         -86,
         5,
         109,
         34,
         101,
         104,
         122,
         -78,
         93,
         107,
         -68,
         -88,
         -113,
         -68,
         -94,
         -105,
         68,
         83,
         -94,
         68,
         -44,
         -77,
         92,
         -116,
         -39,
         52,
         79,
         -92,
         -15,
         73,
         80,
         59,
         -71,
         12,
         62,
         30,
         56,
         88,
         108,
         -57,
         104,
         44,
         -122,
         -76,
         -7,
         -12,
         -73,
         -17
      };
   }

   private static void _str_chunk_6() {
      _b_bbb637[59] = new byte[]{
         -31,
         -124,
         -30,
         -7,
         79,
         -30,
         22,
         -120,
         11,
         -9,
         102,
         -92,
         -20,
         -71,
         55,
         -11,
         -88,
         118,
         0,
         -62,
         97,
         40,
         98,
         78,
         41,
         -95,
         -53,
         85,
         71,
         22,
         24,
         43,
         -107,
         -56,
         -96,
         -107,
         84,
         -7,
         0,
         -99,
         12,
         -18,
         73,
         -4,
         -18,
         -46,
         45,
         -41,
         -58,
         110,
         99,
         -103,
         22,
         119,
         118,
         93
      };
      _b_bbb637[60] = new byte[]{
         -85,
         14,
         43,
         -102,
         110,
         5,
         -96,
         -6,
         71,
         113,
         -66,
         -11,
         -33,
         62,
         -29,
         -89,
         -123,
         -14,
         -48,
         -117,
         124,
         -33,
         -38,
         94,
         123,
         56,
         27,
         109,
         25,
         -24,
         -62,
         111,
         -88,
         122,
         7,
         -22,
         26,
         73,
         -79,
         -10,
         98,
         19,
         -38,
         -117,
         -15,
         46,
         -15,
         -112,
         -21,
         -31,
         -67,
         -19,
         58,
         -42,
         -25,
         60,
         118,
         26,
         117,
         108,
         25,
         -5,
         -62,
         111,
         -87,
         109,
         106,
         -101,
         29,
         100,
         -77,
         -9,
         62,
         17,
         -81,
         -99
      };
      _b_bbb637[61] = new byte[]{
         -29,
         -104,
         19,
         102,
         39,
         -14,
         -2,
         127,
         119,
         -19,
         -103,
         87,
         -124,
         -91,
         -62,
         46,
         -107,
         4,
         -123,
         75,
         114,
         73,
         -30,
         -8,
         51,
         -82,
         35,
         -65,
         29,
         111,
         -113,
         -123,
         -126,
         -23,
         62,
         80,
         86,
         -16,
         -47,
         39,
         20,
         -24,
         -105,
         97,
         -18,
         -65,
         -56,
         38,
         -70,
         92,
         -122,
         49,
         16,
         85,
         -1,
         -27,
         49,
         -43,
         76
      };
      _b_bbb637[62] = new byte[]{
         103, 42, 69, -124, -93, 64, -88, -99, -13, 76, -49, -79, 6, 14, -112, -52, 17, -74, -113, -9, -82, -62, -97, 12, -113, 39, 86, 110, -60, -36
      };
      _b_bbb637[63] = new byte[]{35, -124, -115, 96, -110, -46, 114, 31, -54, -18, 38, 100, 89, -59, 69, 93, 12, 111, 26};
      _b_bbb637[64] = new byte[]{117, -112, -14, 2, -60, -41, 104, 116, -124, -12, 118, 95, 120, -84, 54, 8, 49, 115, 9, 22, -83, 62, 105};
      _b_bbb637[65] = new byte[]{
         91, -7, 62, -93, -22, -81, -61, -46, -74, -101, -71, -60, 51, -61, -17, -65, 10, 17, -55, -81, -84, 14, -85, 114, -14, -58, 56, 86, -118, 12
      };
   }

   private static void _str_chunk_7() {
      _b_bbb637[66] = new byte[]{
         107,
         82,
         103,
         69,
         -48,
         39,
         -102,
         32,
         -112,
         55,
         -29,
         24,
         103,
         103,
         -37,
         87,
         29,
         -49,
         -15,
         86,
         -96,
         -12,
         -123,
         -9,
         -61,
         25,
         73,
         -5,
         -53,
         -12,
         -109,
         -18,
         25,
         50,
         83,
         48,
         -15,
         76,
         -1,
         41,
         -28,
         56,
         -52,
         65,
         17,
         18
      };
      _b_bbb637[67] = new byte[]{-78, 40, -81, -25, 3, 126, 87, -103, 95, 91, 37, -99, -56, 50, 16, -32, -16, -47, 94, -3, 92, -16, 114};
      _b_bbb637[68] = new byte[]{101, -80, -108, -119, -53, -53, 105, -11, -102, -46, 9, -5, 48, -14, 78, -120, 35, 70, 121, -124};
      _b_bbb637[69] = new byte[]{
         14, 28, -39, 43, -86, 102, 44, 94, -24, 118, 114, 46, 97, 51, 17, 22, 32, -27, 40, 55, -7, -21, 77, -29, -41, 54, -1, -96, -48, -100, 31, -122
      };
      _b_bbb637[70] = new byte[]{
         84,
         -76,
         1,
         -106,
         -112,
         -34,
         -13,
         -82,
         -81,
         -61,
         -115,
         -89,
         46,
         -82,
         -66,
         -86,
         110,
         57,
         -22,
         -54,
         -74,
         97,
         -21,
         4,
         -119,
         -92,
         95,
         58,
         -26,
         33,
         -6,
         14,
         57,
         -45,
         70,
         -49
      };
      _b_bbb637[71] = new byte[]{114, 35, 70, 110, -61, 117, -75, 27, -117, 92, -48, 28, 39, 97, -101, 109, 58, -47, -68, 111, -104, -13, -68, -65, -111};
      _b_bbb637[72] = new byte[]{
         44, -4, -79, -16, -99, -86, 108, -95, -31, -66, 54, -73, 100, -26, 64, -52, 93, 20, 125, -41, -16, 17, 106, 33, -34, -75, -104, 7, -3, 83, 46, 42, 45
      };
      _b_bbb637[73] = new byte[]{87, 105, -6, -56, -109, 1, 56, -119, -90, 17, 126, -49, 90, 67, 33, -110, 20, -110, 13, -103, -88, -61, 111, 59};
      _b_bbb637[74] = new byte[]{
         -102,
         -26,
         34,
         105,
         94,
         -4,
         -71,
         95,
         87,
         -97,
         -76,
         65,
         -49,
         -92,
         -11,
         50,
         -47,
         23,
         -48,
         50,
         114,
         54,
         -75,
         -127,
         33,
         -39,
         36,
         -58,
         75,
         18,
         -52,
         -21,
         -101,
         -124,
         97,
         70,
         94,
         -5,
         -84,
         95,
         87,
         -5,
         -66,
         82,
         -32,
         -4,
         -99,
         51,
         -48,
         5,
         -44,
         50,
         127,
         37,
         -63,
         -51,
         49,
         -66,
         104,
         -56
      };
   }

   private static void _str_chunk_8() {
      _b_bbb637[75] = new byte[]{
         -92, 66, 104, -43, 21, 20, -68, -99, 121, 24, -59, -97, -25, 79, -96, -75, -119, -82, -74, -65, 82, -7, -2, 112, 121, 86, 54, 35, 117, -81
      };
      _b_bbb637[76] = new byte[]{
         -6, -93, 83, 119, 75, -11, -85, 9, 23, -48, -39, 13, -128, -71, -20, 118, -83, 72, -98, 20, 24, 96, -94, -75, 41, -123, 122, -54
      };
      _b_bbb637[77] = new byte[]{
         -59,
         -112,
         -124,
         25,
         116,
         -41,
         31,
         1,
         68,
         -100,
         25,
         121,
         -92,
         -80,
         94,
         18,
         -68,
         117,
         117,
         6,
         49,
         82,
         116,
         -58,
         9,
         -78,
         -91,
         -70,
         11,
         4,
         112,
         -51,
         -66,
         -22,
         -71,
         76,
         107,
         -20,
         116,
         123,
         58,
         -27,
         8,
         114,
         -79,
         -91,
         99,
         124,
         -109,
         98,
         110,
         45,
         45,
         91,
         119,
         -40,
         5,
         -89,
         -76,
         -17,
         20,
         63,
         27,
         -94,
         -46,
         -13,
         -98,
         26,
         115,
         -59,
         24,
         83,
         58,
         -117,
         6,
         7,
         -50,
         -64,
         79,
         10,
         -21
      };
      _b_bbb637[78] = new byte[]{-93, 104, -51, -69, 18, 62, 41, -59, 78, 23, 82, -37, -64, 69, 5, -105};
      _b_bbb637[79] = new byte[]{
         -105, -72, 53, 92, 38, -18, -84, 83, 19, -62, -94, 60, -10, -123, -28, 74, -58, 115, -63, 71, 115, 114, -10, -110, 90, -108, 2, -86, 70, 6
      };
      _b_bbb637[80] = new byte[]{
         -111,
         -14,
         122,
         -2,
         32,
         -92,
         -29,
         -15,
         21,
         -119,
         -25,
         -108,
         -2,
         -50,
         -93,
         -14,
         -40,
         10,
         -122,
         -54,
         118,
         57,
         -117,
         52,
         82,
         -35,
         64,
         99,
         96,
         108,
         -122,
         54,
         -8,
         -97,
         74,
         -117,
         15,
         -20,
         -105,
         -26,
         115,
         -96,
         -119,
         -116,
         -98,
         -25,
         -72,
         -15,
         -58,
         7,
         -115,
         -8,
         123,
         36,
         -100,
         47,
         99,
         -69,
         83,
         9,
         64,
         74,
         -28,
         36,
         -112,
         -28,
         79,
         -75
      };
      _b_bbb637[81] = new byte[]{-41, 94, -89, -128, 102, 8, 87, -27, 61, 39, 32, -25, -65, 116, 97, -117, -97, -84, 87, -100, 32, -72};
   }

   private static void _str_chunk_9() {
      _b_bbb637[82] = new byte[]{
         38,
         -69,
         -17,
         34,
         -107,
         -38,
         16,
         91,
         -55,
         -40,
         114,
         80,
         115,
         -7,
         48,
         41,
         122,
         80,
         34,
         65,
         -42,
         95,
         114,
         -14,
         -104,
         -124,
         -19,
         -42,
         -16,
         7,
         120,
         -7,
         49,
         -40,
         -11,
         33,
         -105,
         -89
      };
      _b_bbb637[83] = new byte[]{23, 60, -44, -98, -45, 86, 77, -53, -109, 67, 66, -82, 116, 13, 60, -63, 87, -46, 67, -48, -34, -106, 65};
      _b_bbb637[84] = new byte[]{
         -9,
         -107,
         24,
         101,
         70,
         -61,
         -22,
         0,
         27,
         -15,
         -123,
         5,
         -123,
         -93,
         -40,
         98,
         -65,
         103,
         -11,
         121,
         29,
         92,
         -9,
         -76,
         5,
         -36,
         49,
         -110,
         38,
         58,
         -121,
         -65,
         -69,
         -128,
         45,
         63,
         48,
         -3,
         -128
      };
      _b_bbb637[85] = new byte[]{
         -43,
         -39,
         65,
         7,
         100,
         -98,
         -37,
         120,
         37,
         -77,
         -22,
         2,
         -90,
         -32,
         -111,
         8,
         -124,
         43,
         -93,
         60,
         85,
         30,
         -85,
         -40,
         6,
         -1,
         122,
         -116,
         7,
         81,
         -67,
         -52,
         -72,
         -75,
         124,
         111,
         117,
         -67,
         -40,
         8,
         81,
         -77,
         -22,
         3,
         -81,
         -104,
         -119,
         58,
         -6,
         50,
         -101,
         101,
         34,
         46,
         -44,
         -42,
         125,
         -109,
         11
      };
      _b_bbb637[86] = new byte[]{5, 33, -119, -87, -76, 119, 16, -90, -127, 94, 31, -45, 102, 15, 88, -75, 124, -33, 121, -75, -121, -7, 84};
      _b_bbb637[87] = new byte[]{
         6, -37, -50, 75, -81, -86, 57, 58, -19, -95, 66, 57, 83, -103, 114, 34, 43, 83, 74, 36, -118, 35, 42, -104, -96, -27, -110, -66, -84, 46
      };
      _b_bbb637[88] = new byte[]{-77, -76, 58, -20, 2, -30, -55, -112, 66, -64, -66, -96};
      _b_bbb637[89] = new byte[]{
         126, 98, 99, -114, -49, 52, -6, -127, -6, 0, -2, -8, 12, 119, -76, -116, 52, -105, -95, -118, -102, -88, -101, 87, -70, 89, 66, 120, -81, -36
      };
      _b_bbb637[90] = new byte[]{
         -123,
         -16,
         -85,
         74,
         65,
         -22,
         48,
         124,
         89,
         -18,
         76,
         4,
         -9,
         -36,
         103,
         10,
         -4,
         4,
         89,
         23,
         108,
         8,
         88,
         -46,
         74,
         -44,
         -118,
         -118,
         80,
         120,
         55,
         -54,
         -49,
         -31,
         -24
      };
   }

   private static void _str_chunk_10() {
      _b_bbb637[91] = new byte[]{
         -57,
         28,
         -112,
         -78,
         116,
         0,
         9,
         -67,
         67,
         74,
         19,
         -62,
         -127,
         40,
         47,
         -100,
         -66,
         -119,
         117,
         -92,
         78,
         -59,
         4,
         29,
         58,
         36,
         -124,
         64,
         48,
         -127,
         8,
         110,
         -80,
         126,
         -91,
         -20,
         0,
         1,
         125,
         -15,
         82,
         3,
         96,
         -93,
         -37,
         60,
         74,
         -88,
         -121,
         -20,
         107,
         -88,
         16,
         -47,
         97,
         107,
         111,
         35,
         -121
      };
      _b_bbb637[92] = new byte[]{37, 81, -59, 84, -108, 7, 53, 49, -49, 40, 84, 52, 64, 106, 20, 87, 101, -88, 47, 64, -20};
      _b_bbb637[93] = new byte[]{
         -75,
         -125,
         12,
         -81,
         113,
         -23,
         -107,
         -6,
         49,
         -27,
         -122,
         -110,
         -34,
         -85,
         -54,
         -30,
         -52,
         97,
         -4,
         -12,
         79,
         82,
         -10,
         4,
         119,
         -81,
         55,
         121,
         108,
         13,
         -8,
         58,
         -45,
         -24,
         25,
         -107,
         22,
         -13,
         -8,
         -99,
         119,
         -2,
         -111,
         -126,
         -17,
         -84,
         -41,
         -23,
         -11,
         125,
         -11,
         -13,
         98,
         68,
         -5,
         61,
         119,
         -85,
         80,
         118,
         90,
         113,
         -109
      };
      _b_bbb637[94] = new byte[]{-26, -10, 55};
      _b_bbb637[95] = new byte[]{
         16,
         -84,
         -67,
         99,
         -44,
         -74,
         38,
         85,
         -52,
         -78,
         90,
         45,
         119,
         -112,
         125,
         56,
         92,
         85,
         64,
         35,
         -2,
         101,
         71,
         -6,
         -59,
         -77,
         -119,
         -77,
         -55,
         63,
         87,
         -10,
         118,
         -48,
         -122,
         85,
         -80,
         -35,
         66,
         93,
         -121,
         -58,
         7,
         57,
         28
      };
      _b_bbb637[96] = new byte[]{
         20,
         1,
         -26,
         -127,
         -48,
         107,
         127,
         -44,
         -112,
         103,
         108,
         -68,
         127,
         41,
         32,
         -52,
         109,
         -29,
         22,
         -38,
         -18,
         -48,
         28,
         42,
         -42,
         45,
         -35,
         87,
         -51,
         -113,
         18,
         20,
         114,
         106,
         -13,
         -69,
         -73,
         113,
         18,
         -77,
         -42,
         124,
         123,
         -84,
         27,
         52,
         16,
         -69,
         59
      };
      _b_bbb637[97] = new byte[]{
         -4,
         74,
         47,
         38,
         56,
         80,
         -76,
         16,
         32,
         84,
         -56,
         104,
         -118,
         113,
         -14,
         127,
         -72,
         -81,
         -56,
         104,
         36,
         -27,
         -37,
         -76,
         36,
         85,
         15,
         -19,
         56,
         -57,
         -49,
         -65,
         -3,
         41,
         36,
         123,
         59
      };
      _b_bbb637[98] = new byte[]{61, 84, 83, 29};
   }

   private static void _str_chunk_11() {
      _b_bbb637[99] = new byte[]{-45, 10, 92, -6, 23, 96, -82, -62, 40, 125, -48, -53, -87, 16, -29, -70, -105, -1, -82, -83, 36, -20, -51, 7};
      _b_bbb637[100] = new byte[]{-42, -28, -128, 66, 101, -103, 127, 33, 45, -128, 12, 48, -125, -90};
      _b_bbb637[101] = new byte[]{
         -110, 22, -55, -28, 35, 64, 49, -102, 127, 101, 67, -98, -24, 12, 118, -27, -59, -3, 4, -121, 107, -41, 38, 37, 82, 54, -7, 103, 125
      };
      _b_bbb637[102] = new byte[]{-70, -70, 0, -55, 60, -92, -45, -36, 99, -24, -68, -49, -18, -3};
      _b_bbb637[103] = new byte[]{50, -61, 103, 103, -17, -52, -21, 126, -92, -33, -57, 110, 32, -99, -102, 16, 81, 76, -91, 6, -77, 108, -73, -49};
      _b_bbb637[104] = new byte[]{-67, 112, -72, -107, 59, 105, 118, -114, 118};
      _b_bbb637[105] = new byte[]{-70, -80, -26, 39, 48, -74, 61};
      _b_bbb637[106] = new byte[]{126, 26, -38, 69, -81};
      _b_bbb637[107] = new byte[]{51, 18, 24, -17, -10, 24};
   }

   private String _native_api_104(String var1) {
      if ((3538 * 3539 & 1) != 0) {
         throw null;
      } else if (!_jvm_bridge_135(var1)) {
         return _jvm_bridge_136(this, var1);
      } else {
         synchronized (this.sqlCache) {
            String var3 = this.sqlCache.get(var1);
            if (var3 != null) {
               return var3;
            }
         }

         String var11 = _jvm_bridge_137(this, var1);
         int var12 = var1.length() + var11.length();
         if (var12 <= -100092235 + 100108619) {
            synchronized (this.sqlCache) {
               String var5 = this.sqlCache.put(var1, var11);
               if (var5 != null) {
                  this.cachedCharacters = this.cachedCharacters - (var1.length() + var5.length());
               }

               this.cachedCharacters += var12;
               Iterator var6 = this.sqlCache.entrySet().iterator();

               while (
                  (this.sqlCache.size() > -251113439 + 251113695 || this.cachedCharacters > (63521753 ^ -63456217) + ((63521753 & -63456217) << 1))
                     && var6.hasNext()
               ) {
                  Entry var7 = (Entry)var6.next();
                  this.cachedCharacters = this.cachedCharacters - (((String)var7.getKey()).length() + ((String)var7.getValue()).length());
                  var6.remove();
               }
            }
         }

         return var11;
      }
   }

   private static boolean _native_api_105(String var0) {
      switch ((5301 * 5302 & 1) != 0 ? -1836298822 : 1132646784) {
         case -1836298822:
            throw null;
         case 1132646784:
            switch (var0.length() > (1320874646 ^ 1320866454) ? 1947321559 : -1051877868) {
               case -1051877868:
                  int var1 = -217494461 + 217494461;

                  while (true) {
                     switch (var1 < var0.length() ? 1861386627 : -437439396) {
                        case 1861386627:
                           switch (var0.charAt(var1) <= -35460516 + 35460548 ? -1995585788 : -1028492935) {
                              case -1995585788:
                                 var1++;
                                 switch (-514220943) {
                                    case -514220943:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case -1028492935:
                                 break;
                              default:
                                 throw null;
                           }
                        case -437439396:
                           return ((switch (!_jvm_bridge_138(
                                 var0,
                                 var1,
                                 new String(
                                    new char[]{
                                       (char)(5943 ^ 5988),
                                       (char)('\uda91' ^ '\udad4'),
                                       (char)(30640 ^ 30716),
                                       (char)('諉' ^ '誌'),
                                       (char)(22345 ^ 22282),
                                       (char)('콸' ^ '켬')
                                    }
                                 )
                              )
                              ? -1596656425
                              : -1519923771) {
                              case -1596656425 -> {
                                 label94:
                                 switch (!_jvm_bridge_139(
                                       var0,
                                       var1,
                                       new String(
                                          new char[]{
                                             (char)(27815 ^ 27886),
                                             (char)(10834 ^ 10780),
                                             (char)('ꇪ' ^ 'ꆹ'),
                                             (char)('\udc2a' ^ '\udc6f'),
                                             (char)(12441 ^ 12491),
                                             (char)('蓾' ^ '蒪')
                                          }
                                       )
                                    )
                                    ? 1186629789
                                    : 942281279) {
                                    case 942281279:
                                       break;
                                    case 1186629789:
                                       switch (!_jvm_bridge_140(
                                             var0,
                                             var1,
                                             new String(
                                                new char[]{
                                                   (char)(26167 ^ 26210),
                                                   (char)('욏' ^ '웟'),
                                                   (char)(5868 ^ 5800),
                                                   (char)('ꅮ' ^ 'ꄯ'),
                                                   (char)(23935 ^ 23851),
                                                   (char)('霻' ^ '靾')
                                                }
                                             )
                                          )
                                          ? 1212958274
                                          : -1661372504) {
                                          case -1661372504:
                                             break label94;
                                          case 1212958274:
                                             switch (!_jvm_bridge_141(
                                                   var0,
                                                   var1,
                                                   new String(
                                                      new char[]{
                                                         (char)('\ue468' ^ '\ue42c'),
                                                         (char)('鯧' ^ '鮢'),
                                                         (char)(22312 ^ 22372),
                                                         (char)('鍱' ^ '錴'),
                                                         (char)('졧' ^ '젳'),
                                                         (char)('슀' ^ '싅')
                                                      }
                                                   )
                                                )
                                                ? 140293357
                                                : -89878157) {
                                                case -89878157:
                                                   break label94;
                                                case 140293357:
                                                   switch (_jvm_bridge_142(
                                                         var0,
                                                         var1,
                                                         new String(
                                                            new char[]{
                                                               (char)('빩' ^ '븻'),
                                                               (char)('\udc72' ^ '\udc37'),
                                                               (char)(22235 ^ 22155),
                                                               (char)('쉬' ^ '술'),
                                                               (char)(29495 ^ 29558),
                                                               (char)(7450 ^ 7513),
                                                               (char)(10098 ^ 10039)
                                                            }
                                                         )
                                                      )
                                                      ? 1455090812
                                                      : -72349579) {
                                                      case -72349579:
                                                         yield 1346119988 ^ 1346119988;
                                                      case 1455090812:
                                                         break label94;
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
                              }
                              case -1519923771 -> {
                                 yield -62721279 + 62721280;
                                 switch (230150299) {
                                    case 230150299:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           }) != 0);
                        default:
                           throw null;
                     }
                  }
               case 1947321559:
                  return ((-67042980 ^ -67042980) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_106(String var0, int var1, String var2) {
      switch ((8614 * 8615 & 1) != 0 ? 2000558920 : -1278419380) {
         case -1278419380:
            int var3 = var1 + var2.length();

            return ((switch (var3 < var0.length() ? 800047913 : 879665842) {
               case 800047913 -> {
                  label44:
                  switch (var0.charAt(var3) <= -250703606 + 250703638 ? 1544948876 : -272365169) {
                     case -272365169:
                        break;
                     case 1544948876:
                        switch (var0.regionMatches(((-167171175 + 167171176) != 0), var1, var2, 2040429571 ^ 2040429571, var2.length())
                           ? -1237201434
                           : -686507495) {
                           case -1237201434:
                              yield (129470699 ^ -129470698) + ((129470699 & -129470698) << 1);
                              switch (-1573927257) {
                                 case -1573927257:
                                 default:
                                    throw null;
                              }
                           case -686507495:
                              break label44;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 879665842 -> (106383542 ^ -106383542) + ((106383542 & -106383542) << 1);
               default -> throw null;
            }) != 0);
         case 2000558920:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_107() {
      switch ((3771 * 3772 & 1) != 0 ? 1864652470 : 976239487) {
         case 976239487:
            return this.mysql;
         case 1864652470:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_108(String var1) {
      if ((9681 * 9682 & 1) != 0) {
         throw null;
      } else if (this.mysql
         && !this.prefix.isEmpty()
         && !var1.startsWith(this.prefix)
         && !Set.of(
               new String(
                  new char[]{
                     (char)('ꨃ' ^ 'ꩰ'),
                     (char)(29858 ^ 29907),
                     (char)('\ue14d' ^ '\ue121'),
                     (char)('首' ^ '駿'),
                     (char)('譶' ^ '謂'),
                     (char)('铙' ^ '钼'),
                     (char)(9696 ^ 9663),
                     (char)(19621 ^ 19656),
                     (char)('蕩' ^ '蔈'),
                     (char)(11449 ^ 11466),
                     (char)('訵' ^ '詁'),
                     (char)('졺' ^ '젟'),
                     (char)('腔' ^ '脦')
                  }
               ),
               new String(
                  new char[]{
                     (char)(4708 ^ 4631),
                     (char)(17545 ^ 17656),
                     (char)(14684 ^ 14640),
                     (char)(10472 ^ 10369),
                     (char)('ꘜ' ^ 'Ꙩ'),
                     (char)(25654 ^ 25683),
                     (char)(7096 ^ 7143),
                     (char)('겓' ^ '고'),
                     (char)(15962 ^ 15929),
                     (char)(11345 ^ 11321),
                     (char)(25544 ^ 25517),
                     (char)(6123 ^ 6022),
                     (char)('\uea6a' ^ '\uea0b')
                  }
               ),
               _str_dc7194(0, 1426454951),
               _str_dc7194(1, -885861026),
               _str_dc7194(2, 1768703147)
            )
            .contains(var1.toLowerCase(Locale.ROOT))) {
         String var10000 = this.prefix;
         String var5 = var1.toLowerCase(Locale.ROOT);
         String var4 = var10000;
         String var2 = var4 + var5;
         if (var2.length() <= (174552811 ^ -174552747) + ((174552811 & -174552747) << 1)) {
            return var2;
         } else {
            try {
               byte[] var3 = MessageDigest.getInstance(_str_dc7194(3, -1885028672)).digest(var2.getBytes(StandardCharsets.UTF_8));
               var10000 = var2.substring(2103956613 ^ 2103956613, (237942714 ^ -237942667) + ((237942714 & -237942667) << 1));
               var5 = HexFormat.of()
                  .formatHex(var3, (133113607 ^ -133113607) + ((133113607 & -133113607) << 1), (115351678 ^ -115351670) + ((115351678 & -115351670) << 1));
               var4 = var10000;
               return var4 + _str_dc7194(4, 769178470) + var5;
            } catch (Exception var6) {
               throw new IllegalStateException(var6);
            }
         }
      } else {
         return var1;
      }
   }

   private static List<String> _native_api_109(String var0) {
      switch ((8214 * 8215 & 1) != 0 ? 1677652062 : -1808072425) {
         case -1808072425:
            ArrayList var1 = new ArrayList();
            int var2 = 1148946890 ^ 1148946890;
            int var3 = 2087032093 ^ 2087032093;
            int var4 = -1489725280 ^ -1489725280;
            int var5 = (131091902 ^ -131091902) + ((131091902 & -131091902) << 1);

            while (true) {
               switch (var5 < var0.length() ? 1033512500 : -725371688) {
                  case -725371688:
                     var1.add(var0.substring(var3).trim());
                     return var1;
                  case 1033512500:
                     char var6 = var0.charAt(var5);
                     label155:
                     switch (var4 != 0 ? 762956273 : 1258949581) {
                        case 762956273:
                           switch (var6 == var4 ? -596312768 : 635781581) {
                              case -596312768:
                                 switch (var5 != 0 ? -2054009132 : 1180891750) {
                                    case -2054009132:
                                       switch (var0.charAt(var5 - ((2993037 ^ -2993036) + ((2993037 & -2993036) << 1))) != (858734825 ^ 858734773)
                                          ? 1440214374
                                          : -348506116) {
                                          case -348506116:
                                             break label155;
                                          case 1440214374:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 1180891750:
                                       var4 = 483093496 ^ 483093496;
                                       switch (688364150) {
                                          case 688364150:
                                             break label155;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 635781581:
                                 break label155;
                              default:
                                 throw null;
                           }
                        case 1258949581:
                           switch (var6 != -171648818 + 171648857 ? 1874399325 : 1981226121) {
                              case 1874399325:
                                 label136:
                                 switch (var6 != -119807547 + 119807581 ? 1771803544 : 1170377220) {
                                    case 1170377220:
                                       break;
                                    case 1771803544:
                                       switch (var6 == (144505690 ^ 144505658) ? -2130365504 : -54537489) {
                                          case -2130365504:
                                             break label136;
                                          case -54537489:
                                             switch (var6 == (980684483 ^ 980684523) ? 1761773570 : -368757691) {
                                                case -368757691:
                                                   switch (var6 == -217134974 + 217135015 ? 1414507009 : 213267429) {
                                                      case 213267429:
                                                         switch (var6 == (-7560392 ^ -7560428) ? -1393114278 : 1384214870) {
                                                            case -1393114278:
                                                               switch (var2 == 0 ? -2025922860 : -1347467029) {
                                                                  case -2025922860:
                                                                     var1.add(var0.substring(var3, var5).trim());
                                                                     var3 = var5 + (1803439209 ^ 1803439208);
                                                                  case -1347467029:
                                                                     break label155;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1384214870:
                                                               break label155;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1414507009:
                                                         var2--;
                                                         switch (2003331363) {
                                                            case 2003331363:
                                                               break label155;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 1761773570:
                                                   var2++;
                                                   switch (-722133767) {
                                                      case -722133767:
                                                         break label155;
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
                              case 1981226121:
                                 var4 = var6;
                                 switch (1742306872) {
                                    case 1742306872:
                                       break label155;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-1110068727) {
                        case -1110068727:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1677652062:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_110(String var1) {
      switch ((6354 * 6355 & 1) != 0 ? 1685041490 : -814997190) {
         case -814997190:
            switch (!_jvm_bridge_143().matcher(var1.stripLeading()).matches() ? 1462715788 : -2122238452) {
               case -2122238452:
                  int var2 = var1.indexOf(-233035804 + 233035844);
                  int var3 = var1.lastIndexOf(-260149968 + 260150009);
                  switch (var2 >= 0 ? -1379221312 : -1497914773) {
                     case -1379221312:
                        switch (var3 < var2 ? 806746487 : -583262944) {
                           case -583262944:
                              List var4 = _jvm_bridge_144(var1.substring(var2 + -91276805 + 91276806, var3));
                              HashSet var5 = new HashSet();
                              String var6 = null;
                              Iterator var7 = var4.iterator();

                              label322:
                              while (true) {
                                 switch (var7.hasNext() ? -2024279850 : 353080453) {
                                    case -2024279850:
                                       String var18 = (String)var7.next();
                                       Matcher var21 = _jvm_bridge_145().matcher(var18);

                                       label319:
                                       while (true) {
                                          switch (var21.find() ? -547144182 : -1424902943) {
                                             case -1424902943:
                                                switch (_jvm_bridge_148().matcher(var18).matches() ? -1906572598 : -709953712) {
                                                   case -1906572598:
                                                      switch (!_jvm_bridge_149().matcher(var18).matches() ? -1252156147 : -119558173) {
                                                         case -1252156147:
                                                            var5.add(
                                                               _jvm_bridge_150().split(var18, -77562932 + 77562934)[(139986614 ^ -139986614)
                                                                     + ((139986614 & -139986614) << 1)]
                                                                  .replace(_str_dc7194(5, 1108446584), "")
                                                                  .replace(_str_dc7194(6, -532025913), "")
                                                                  .toLowerCase(Locale.ROOT)
                                                            );
                                                         case -119558173:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -709953712:
                                                      switch (_jvm_bridge_151().matcher(var18).matches() ? -945867622 : -1014911577) {
                                                         case -945867622:
                                                            var6 = _jvm_bridge_152().split(var18, -18120441 + 18120443)[(53259852 ^ -53259852)
                                                                  + ((53259852 & -53259852) << 1)]
                                                               .replace(_str_dc7194(5, 1108446584), "")
                                                               .replace(_str_dc7194(6, -532025913), "");
                                                         case -1014911577:
                                                            switch (-452535399) {
                                                               case -452535399:
                                                                  continue label322;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case -547144182:
                                                String[] var30 = _jvm_bridge_146().split(var21.group((59179189 ^ -59179188) + ((59179189 & -59179188) << 1)));
                                                int var31 = var30.length;
                                                int var32 = -231123467 + 231123467;

                                                while (true) {
                                                   switch (var32 < var31 ? 1695136662 : -1041273796) {
                                                      case -1041273796:
                                                         switch (-656279962) {
                                                            case -656279962:
                                                               continue label319;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1695136662:
                                                         String var33 = var30[var32];
                                                         var5.add(
                                                            _jvm_bridge_147()
                                                               .matcher(
                                                                  var33.trim().replace(_str_dc7194(5, 1108446584), "").replace(_str_dc7194(6, -532025913), "")
                                                               )
                                                               .replaceAll("")
                                                               .toLowerCase(Locale.ROOT)
                                                         );
                                                         var32++;
                                                         switch (-1187572676) {
                                                            case -1187572676:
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
                                    case 353080453:
                                       ArrayList var17 = new ArrayList();
                                       HashSet var8 = new HashSet();
                                       Iterator var9 = var4.iterator();

                                       while (true) {
                                          switch (var9.hasNext() ? -686598866 : 411736644) {
                                             case -686598866:
                                                String var10 = (String)var9.next();
                                                String var11 = _jvm_bridge_153().split(var10, 2025642965 ^ 2025642967)[-18058278 + 18058278]
                                                   .replace(_str_dc7194(5, 1108446584), "")
                                                   .replace(_str_dc7194(6, -532025913), "");

                                                int var35 = switch (!_jvm_bridge_154().matcher(var10).matches() ? 2137731203 : 2032255597) {
                                                   case 2032255597 -> 688711100 ^ 688711100;
                                                   case 2137731203 -> {
                                                      yield (43123107 ^ -43123106) + ((43123107 & -43123106) << 1);
                                                      switch (-1810988477) {
                                                         case -1810988477:
                                                         default:
                                                            throw null;
                                                      }
                                                   }
                                                   default -> throw null;
                                                };

                                                String var22;
                                                int var12 = var35;
                                                label297:
                                                switch (this.mysql ? 1513814088 : -255084892) {
                                                   case -255084892:
                                                      var22 = _jvm_bridge_162().matcher(var10).replaceAll("");
                                                      var22 = _jvm_bridge_163().matcher(var22).replaceAll(_str_dc7194(14, -233994768));
                                                      switch (var12 == 0 ? 1626003838 : -1061552614) {
                                                         case 1626003838:
                                                            switch (var6 != null ? -601067530 : 379273086) {
                                                               case -601067530:
                                                                  String var34 = Pattern.quote(var6);
                                                                  switch (var22.matches(_str_dc7194(15, 273048276) + var34 + _str_dc7194(16, -1234007789))
                                                                     ? -321180611
                                                                     : -115827815) {
                                                                     case -321180611:
                                                                        switch (1737225133) {
                                                                           case 1737225133:
                                                                              continue;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case -115827815:
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 379273086:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -1061552614:
                                                            switch (_jvm_bridge_164().matcher(var22).matches() ? 1055713586 : 1343395528) {
                                                               case 1055713586:
                                                                  switch (-952377015) {
                                                                     case -952377015:
                                                                        continue;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 1343395528:
                                                                  var22 = _jvm_bridge_165().matcher(var22).replaceAll(_str_dc7194(17, -726967093));

                                                                  var22 = _jvm_bridge_167().matcher(switch (var12 != 0 ? 650385873 : 581596833) {
                                                                     case 650385873 -> {
                                                                        switch (var11.equals(var6) ? -2006580796 : -1166162656) {
                                                                           case -2006580796:
                                                                              yield var11 + _str_dc7194(18, 1256467589);
                                                                              switch (837934913) {
                                                                                 case 837934913:
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           case -1166162656:
                                                                              break;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     case 581596833 -> _jvm_bridge_166().matcher(var22).replaceAll("");
                                                                     default -> throw null;
                                                                  }).replaceAll(_str_dc7194(19, -350483911));
                                                                  var22 = _jvm_bridge_168().matcher(var22).replaceAll(_str_dc7194(20, 156279153));
                                                                  var22 = _jvm_bridge_169().matcher(var22).replaceAll("");
                                                                  break label297;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1513814088:
                                                      var22 = _jvm_bridge_155().matcher(var10).replaceAll(_str_dc7194(7, 109211172));
                                                      switch (var12 != 0 ? -76897763 : 1241859462) {
                                                         case -76897763:
                                                            var22 = _jvm_bridge_156().matcher(var22).replaceFirst(_str_dc7194(8, -1530978612));
                                                            boolean var13 = var5.contains(var11.toLowerCase(Locale.ROOT));
                                                            switch (_jvm_bridge_157().matcher(var22).matches() ? 1635373859 : -2129963986) {
                                                               case 1635373859:
                                                                  Matcher var36 = _jvm_bridge_158().matcher(var22);
                                                                  String var10001 = switch (var13 ? 1817724487 : -92632321) {
                                                                     case -92632321 -> _str_dc7194(10, 2066726105);
                                                                     case 1817724487 -> {
                                                                        yield _str_dc7194(9, -621301127);
                                                                        switch (1199199027) {
                                                                           case 1199199027:
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     default -> throw null;
                                                                  };

                                                                  var22 = var36.replaceAll(var10001);
                                                                  switch (!var13 ? -1525815649 : 1024002055) {
                                                                     case -1525815649:
                                                                        var8.add(var11.toLowerCase(Locale.ROOT));
                                                                     case 1024002055:
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case -2129963986:
                                                                  var22 = _jvm_bridge_159().matcher(var22).replaceAll(_str_dc7194(11, -1721208066));
                                                                  switch (var22.contains(_str_dc7194(10, 2066726105)) ? -734469982 : -1591003399) {
                                                                     case -734469982:
                                                                        var22 = _jvm_bridge_160().matcher(var22).replaceAll(_str_dc7194(12, 1067249397));
                                                                     case -1591003399:
                                                                        switch (var11.equals(var6) ? -438672019 : -351954893) {
                                                                           case -438672019:
                                                                              var22 = _jvm_bridge_161().matcher(var22).replaceAll(_str_dc7194(13, 1574245532));
                                                                           case -351954893:
                                                                              switch (1286472018) {
                                                                                 case 1286472018:
                                                                                    break label297;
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
                                                         case 1241859462:
                                                            break label297;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }

                                                var17.add(var22);
                                                switch (-708452279) {
                                                   case -708452279:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case 411736644:
                                                switch (this.mysql ? 1583834004 : -670671172) {
                                                   case 1583834004:
                                                      Matcher var19 = _jvm_bridge_170().matcher(var1);
                                                      switch (var19.find() ? -451777042 : 602784130) {
                                                         case -451777042:
                                                            this.textColumns.put(var19.group(-233871585 + 233871586).toLowerCase(Locale.ROOT), var8);
                                                         case 602784130:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -670671172:
                                                      String var20 = var1.substring(var3 + (133585920 ^ -133585919) + ((133585920 & -133585919) << 1));
                                                      switch (!this.mysql ? 279052875 : 757631471) {
                                                         case 279052875:
                                                            var20 = _jvm_bridge_171().matcher(var20).replaceAll("");
                                                         case 757631471:
                                                            String var10000 = var1.substring(
                                                               (228792314 ^ -228792314) + ((228792314 & -228792314) << 1), var2 + (59631613 ^ 59631612)
                                                            );
                                                            String var15 = String.join(_str_dc7194(21, -1349899511), var17);
                                                            String var14 = var10000;
                                                            return var14 + var15 + _str_dc7194(22, -842885964) + var20;
                                                         default:
                                                            throw null;
                                                      }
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
                           case 806746487:
                              break;
                           default:
                              throw null;
                        }
                     case -1497914773:
                        return var1;
                     default:
                        throw null;
                  }
               case 1462715788:
                  return var1;
               default:
                  throw null;
            }
         case 1685041490:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_111(String var1) {
      switch ((672 * 673 & 1) != 0 ? -1205513990 : -2144109220) {
         case -2144109220:
            String var2 = var1.trim();
            Matcher var3 = _jvm_bridge_172().matcher(var2);
            switch (this.mysql ? -657862854 : 507128549) {
               case -657862854:
                  switch (var3.matches() ? -302582868 : 1470578613) {
                     case -302582868:
                        String var25 = _jvm_bridge_173(this, var3.group(-1942955047 ^ -1942955048));
                        return _str_dc7194(23, 1677620625) + var25 + _str_dc7194(24, -2143883127);
                     case 1470578613:
                        break;
                     default:
                        throw null;
                  }
               case 507128549:
                  ArrayList var4;
                  var2 = _jvm_bridge_174(this, var2);
                  var4 = new ArrayList();
                  var2 = _jvm_bridge_175().matcher(var2).replaceAll(_jvm_bridge_176(var4));
                  label85:
                  switch (this.mysql ? -979519877 : -132449533) {
                     case -979519877:
                        var2 = _jvm_bridge_177().matcher(var2).replaceAll(_jvm_bridge_178());
                        var2 = _jvm_bridge_179()
                           .matcher(_jvm_bridge_180().matcher(var2).replaceAll(_str_dc7194(25, 644835753)))
                           .replaceAll(_str_dc7194(26, 1151868622));
                        Matcher var22 = _jvm_bridge_181().matcher(var2);
                        switch (var22.find() ? -585728116 : 514735743) {
                           case -585728116:
                              String var6 = _jvm_bridge_182().matcher(var22.group(1251059452 ^ 1251059453)).replaceAll(_str_dc7194(27, -86170210));
                              String var24 = var2.substring(-56076939 + 56076939, var22.start());
                              var2 = var24 + _str_dc7194(28, 454377164) + var6;
                           case 514735743:
                              switch (_jvm_bridge_183().matcher(var2).matches() ? -572125277 : 550575581) {
                                 case -572125277:
                                    var2 = _jvm_bridge_184()
                                       .matcher(_jvm_bridge_185().matcher(var2).replaceFirst(_str_dc7194(29, -1186097610)))
                                       .replaceFirst("");
                                 case 550575581:
                                    var2 = _jvm_bridge_186().matcher(var2).replaceAll(_str_dc7194(30, -544824581));
                                    var2 = _jvm_bridge_187().matcher(var2).replaceAll(_str_dc7194(31, 2108853150));
                                    var2 = _jvm_bridge_188().matcher(var2).replaceAll(_jvm_bridge_189(this));
                                    var2 = _jvm_bridge_190().matcher(var2).replaceFirst(_jvm_bridge_191(this));
                                    switch (_jvm_bridge_192().matcher(var2).matches() ? -692256608 : 643131494) {
                                       case -692256608:
                                          var2 = _jvm_bridge_193().matcher(var2).replaceFirst(_str_dc7194(32, -1813280889));
                                          var2 = _jvm_bridge_194().matcher(var2).replaceFirst(_jvm_bridge_195(this));
                                       case 643131494:
                                          var2 = _jvm_bridge_196().matcher(var2).replaceAll(_str_dc7194(33, 807639450));
                                          switch (2039192937) {
                                             case 2039192937:
                                                break label85;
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
                     case -132449533:
                        var2 = _jvm_bridge_197().matcher(var2).replaceAll(_str_dc7194(34, 1448851547));
                        Matcher var5 = _jvm_bridge_198().matcher(var2);
                        switch (var5.find() ? 1305790890 : 1535966255) {
                           case 1305790890:
                              String var10000 = var2.substring(-90677676 + 90677676, var5.start());
                              String var8 = _jvm_bridge_199().matcher(var2.substring(var5.end())).replaceAll(_str_dc7194(35, -191823762));
                              String var7 = var10000;
                              var2 = var7 + _str_dc7194(36, 1791536296) + var8;
                           case 1535966255:
                              var2 = _jvm_bridge_200().matcher(var2).replaceAll(_str_dc7194(37, -1962854412));
                              var2 = _jvm_bridge_201().matcher(var2).replaceAll("");
                              var2 = _jvm_bridge_202().matcher(var2).replaceAll(_str_dc7194(14, -233994768));
                              break label85;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }

                  int var23 = -18800281 + 18800281;

                  while (true) {
                     switch (var23 < var4.size() ? 275167040 : 1338259842) {
                        case 275167040:
                           var2 = var2.replace(_str_dc7194(38, 691694393) + var23 + _str_dc7194(39, 1333202986), (CharSequence)var4.get(var23));
                           var23++;
                           switch (-1859775560) {
                              case -1859775560:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1338259842:
                           return var2;
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case -1205513990:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_112(String var1) {
      switch ((3442 * 3443 & 1) != 0 ? 1994648166 : -1444059828) {
         case -1444059828:
            return ((switch (this.mysql ? 425270020 : -1946797314) {
               case 425270020 -> {
                  switch (var1.stripLeading()
                        .regionMatches(
                           (((229289783 ^ -229289782) + ((229289783 & -229289782) << 1)) != 0),
                           -72287247 + 72287247,
                           new String(
                              new char[]{
                                 (char)(13877 ^ 13925),
                                 (char)(31266 ^ 31344),
                                 (char)(6907 ^ 6842),
                                 (char)(7018 ^ 6957),
                                 (char)('\ue672' ^ '\ue63f'),
                                 (char)(9366 ^ 9431),
                                 (char)('롺' ^ '롚')
                              }
                           ),
                           -202868189 + 202868189,
                           263013235 ^ 263013236
                        )
                     ? 333166970
                     : 341749815) {
                     case 333166970:
                        switch (!_jvm_bridge_203().matcher(var1).matches() ? -562993538 : -2070252283) {
                           case -2070252283:
                              break;
                           case -562993538:
                              yield -266184526 + 266184527;
                              switch (1907167277) {
                                 case 1907167277:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 341749815:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1946797314 -> (27528014 ^ -27528014) + ((27528014 & -27528014) << 1);
               default -> throw null;
            }) != 0);
         case 1994648166:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_113(Connection var1, String var2) {
      if ((7900 * 7901 & 1) != 0) {
         throw null;
      } else if (this.mysql && _jvm_bridge_204().matcher(var2).matches()) {
         Matcher var3 = _jvm_bridge_205().matcher(var2);
         if (!var3.find()) {
            return ((1449391135 ^ 1449391135) != 0);
         } else {
            try (ResultSet var4 = var1.getMetaData()
                  .getIndexInfo(
                     var1.getCatalog(),
                     null,
                     _jvm_bridge_206(this, var3.group((202681883 ^ -202681881) + ((202681883 & -202681881) << 1))),
                     ((-206980355 ^ -206980355) != 0),
                     ((-72318412 + 72318412) != 0)
                  )) {
               while (var4.next()) {
                  if (var3.group(-425279350 ^ -425279349)
                     .equalsIgnoreCase(
                        var4.getString(
                           new String(
                              new char[]{
                                 (char)('邋' ^ '郂'),
                                 (char)(28963 ^ 29037),
                                 (char)(21664 ^ 21732),
                                 (char)('졗' ^ '젒'),
                                 (char)(7916 ^ 7860),
                                 (char)('ꙍ' ^ 'ꘒ'),
                                 (char)('\ue83a' ^ '\ue874'),
                                 (char)('뉙' ^ '눘'),
                                 (char)(21770 ^ 21831),
                                 (char)(32710 ^ 32643)
                              }
                           )
                        )
                     )) {
                     return ((2051134482 ^ 2051134483) != 0);
                  }
               }
            }

            return (((133335736 ^ -133335736) + ((133335736 & -133335736) << 1)) != 0);
         }
      } else {
         return ((-188007868 + 188007868) != 0);
      }
   }

   private Connection _native_api_114(Connection var1) {
      switch ((9663 * 9664 & 1) != 0 ? -1345196396 : 1868452134) {
         case -1345196396:
            throw null;
         case 1868452134:
            ClassLoader var10000 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[-106053551 ^ -106053552];
            var10001[(3940006 ^ -3940006) + ((3940006 & -3940006) << 1)] = Connection.class;
            return (Connection)Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_207(this, var1));
         default:
            throw null;
      }
   }

   private Object _native_api_115(DatabaseMetaData var1) {
      switch ((6500 * 6501 & 1) != 0 ? 817094192 : -870133185) {
         case -870133185:
            ClassLoader var10000 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[1977746102 ^ 1977746103];
            var10001[-91533253 + 91533253] = DatabaseMetaData.class;
            return Proxy.newProxyInstance(var10000, var10001, _jvm_bridge_208(this, var1));
         case 817094192:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_116(Statement var1, Connection var2, String var3) {
      switch ((4547 * 4548 & 1) != 0 ? 344660174 : 322885528) {
         case 322885528:
            Class<CallableStatement> var4 = switch (var1 instanceof CallableStatement ? -630228880 : -1109322415) {
               case -1109322415 -> {
                  switch (var1 instanceof PreparedStatement ? 341427560 : -1527129212) {
                     case -1527129212:
                        yield Statement.class;
                     case 341427560:
                        yield PreparedStatement.class;
                        switch (-1374828229) {
                           case -1374828229:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -630228880 -> {
                  yield CallableStatement.class;
                  switch (-1597763232) {
                     case -1597763232:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            ClassLoader var5 = SqlDialect.class.getClassLoader();
            Class[] var10001 = new Class[-47208700 + 47208701];
            var10001[-234404188 + 234404188] = var4;
            return Proxy.newProxyInstance(var5, var10001, _jvm_bridge_209(this, var3, var2, var1));
         case 344660174:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_117(String var1, Connection var2, Statement var3, Object var4, Method var5, Object[] var6) {
      if ((1812 * 1813 & 1) != 0) {
         throw null;
      } else {
         Object[] var7 = var6 == null ? null : (Object[])var6.clone();
         String var8 = var1;

         try {
            if (var7 != null
               && var7.length > 0
               && var7[-193762773 ^ -193762773] instanceof String var9
               && (
                  var5.getName()
                        .startsWith(
                           new String(
                              new char[]{
                                 (char)('\ue760' ^ '\ue705'),
                                 (char)('ꏌ' ^ 'ꎴ'),
                                 (char)(28844 ^ 28873),
                                 (char)(26185 ^ 26154),
                                 (char)(6262 ^ 6147),
                                 (char)(9635 ^ 9687),
                                 (char)(5952 ^ 5925)
                              }
                           )
                        )
                     || var5.getName()
                        .equals(
                           new String(
                              new char[]{
                                 (char)(4193 ^ 4096),
                                 (char)('\ued49' ^ '\ued2d'),
                                 (char)(21212 ^ 21176),
                                 (char)('驅' ^ '騇'),
                                 (char)('ꖤ' ^ 'ꗅ'),
                                 (char)(17442 ^ 17494),
                                 (char)(19704 ^ 19611),
                                 (char)(14608 ^ 14712)
                              }
                           )
                        )
               )) {
               var8 = var9;
               var7[(19749275 ^ -19749275) + ((19749275 & -19749275) << 1)] = _jvm_bridge_210(this, var9);
            }

            if (var5.getName()
                  .startsWith(
                     new String(
                        new char[]{
                           (char)('\ue669' ^ '\ue60c'),
                           (char)(6258 ^ 6154),
                           (char)('阽' ^ '陘'),
                           (char)(24604 ^ 24703),
                           (char)('骺' ^ '髏'),
                           (char)('鍠' ^ '錔'),
                           (char)('髿' ^ '骚')
                        }
                     )
                  )
               && var8 != null
               && (_jvm_bridge_211(this, var8) || _jvm_bridge_212(this, var2, var8))) {
               Class var12 = var5.getReturnType();
               if (var12 == boolean.class) {
                  return Boolean.FALSE;
               } else if (var12 == long.class) {
                  return 0L;
               } else {
                  return var12 == int.class ? -13670886 ^ -13670886 : null;
               }
            } else {
               return var5.invoke(var3, var7);
            }
         } catch (InvocationTargetException var11) {
            throw var11.getCause();
         }
      }
   }

   private Object _native_api_118(DatabaseMetaData var1, Object var2, Method var3, Object[] var4) {
      if ((122 * 123 & 1) != 0) {
         throw null;
      } else {
         Object[] var5 = var4 == null ? null : (Object[])var4.clone();
         if (this.mysql
            && var5 != null
            && var5.length >= (83464495 ^ -83464492) + ((83464495 & -83464492) << 1)
            && var3.getName().equals(_str_dc7194(40, -307275208))) {
            String var6 = var5[(76402249 ^ -76402247) + ((76402249 & -76402247) << 1)] instanceof String var7 ? var7 : _str_dc7194(41, 65568213);
            int var10001 = -122825946 + 122825948;
            String var10002;
            if (var6.equals(_str_dc7194(41, 65568213))) {
               String var9 = this.prefix;
               var10002 = var9 + _str_dc7194(41, 65568213);
            } else {
               var10002 = _jvm_bridge_213(this, var6);
            }

            var5[var10001] = var10002;
         }

         if (this.mysql
            && var5 != null
            && var5.length >= -156020660 + 156020663
            && Set.of(
                  _str_dc7194(42, -1608711040),
                  _str_dc7194(43, -967498534),
                  _str_dc7194(44, 1687008593),
                  _str_dc7194(45, -1698276010),
                  _str_dc7194(46, 955460186),
                  _str_dc7194(47, 1496017390)
               )
               .contains(var3.getName())
            && var5[(146401584 ^ -146401582) + ((146401584 & -146401582) << 1)] instanceof String var11) {
            var5[-2050429192 ^ -2050429190] = _jvm_bridge_214(this, var11);
         }

         try {
            return var3.invoke(var1, var5);
         } catch (InvocationTargetException var10) {
            throw var10.getCause();
         }
      }
   }

   private Object _native_api_119(Connection var1, Object var2, Method var3, Object[] var4) {
      if ((9702 * 9703 & 1) != 0) {
         throw null;
      } else {
         String var5 = var3.getName();

         try {
            if (var5.equals(
                  new String(
                     new char[]{
                        (char)('꣣' ^ 'ꢖ'), (char)(9310 ^ 9264), (char)(32304 ^ 32327), (char)('ꈐ' ^ 'ꉢ'), (char)('\ueeea' ^ '\uee8b'), (char)(12067 ^ 12115)
                     }
                  )
               )
               && var4[(263472247 ^ -263472247) + ((263472247 & -263472247) << 1)] == Connection.class) {
               return var1;
            } else if (var5.equals(
               new String(
                  new char[]{
                     (char)(28255 ^ 28216),
                     (char)(14818 ^ 14727),
                     (char)('裺' ^ '袎'),
                     (char)(29922 ^ 29871),
                     (char)(6698 ^ 6735),
                     (char)('鷮' ^ '鶚'),
                     (char)('뼡' ^ '뽀'),
                     (char)('迚' ^ '辞'),
                     (char)('\ue77c' ^ '\ue71d'),
                     (char)(25764 ^ 25808),
                     (char)('펬' ^ '폍')
                  }
               )
            )) {
               return _jvm_bridge_215(this, var1.getMetaData());
            } else if (!var5.equals(
                  new String(
                     new char[]{
                        (char)('ꑩ' ^ 'ꐙ'),
                        (char)(26206 ^ 26156),
                        (char)('\ud862' ^ '\ud807'),
                        (char)(8809 ^ 8729),
                        (char)(26568 ^ 26537),
                        (char)('켪' ^ '콘'),
                        (char)('邥' ^ '郀'),
                        (char)(9156 ^ 9111),
                        (char)(23548 ^ 23432),
                        (char)(20394 ^ 20427),
                        (char)('脏' ^ '腻'),
                        (char)(18650 ^ 18623),
                        (char)('\ue6f6' ^ '\ue69b'),
                        (char)(29315 ^ 29414),
                        (char)('탻' ^ '킕'),
                        (char)(11586 ^ 11574)
                     }
                  )
               )
               && !var5.equals(_str_dc7194(48, -10217968))) {
               Object var9 = var3.invoke(var1, var4);
               return var9 instanceof Statement var10 ? _jvm_bridge_219(this, var10, var1, null) : var9;
            } else {
               Object[] var6 = (Object[])var4.clone();
               String var7 = (String)var4[-48950672 + 48950672];
               var6[(5371051 ^ -5371051) + ((5371051 & -5371051) << 1)] = _jvm_bridge_216(this, var7)
                  ? _str_dc7194(49, 496761461)
                  : _jvm_bridge_217(this, var7);
               return _jvm_bridge_218(this, (Statement)var3.invoke(var1, var6), var1, var7);
            }
         } catch (InvocationTargetException var8) {
            throw var8.getCause();
         }
      }
   }

   private String _native_api_120(MatchResult var1) {
      switch ((8231 * 8232 & 1) != 0 ? 1678673510 : 117107739) {
         case 117107739:
            String var2 = _jvm_bridge_220(this, var1.group(-163896486 + 163896488));
            Set var3 = this.textColumns.getOrDefault(var1.group(-39406043 + 39406045).toLowerCase(Locale.ROOT), Set.of());
            String var4 = String.join(
               new String(new char[]{(char)(11943 ^ 11915)}), _jvm_bridge_221(var1.group(1136494206 ^ 1136494202)).stream().map(_jvm_bridge_222(var3)).toList()
            );
            String var10000 = var1.group(-78280170 + 78280171);
            String var10002 = var1.group((133494297 ^ -133494294) + ((133494297 & -133494294) << 1));
            String var9 = var1.group((76599625 ^ -76599620) + ((76599625 & -76599620) << 1));
            String var7 = var10002;
            String var5 = var10000;
            return var5 + new String(new char[]{(char)(21472 ^ 21376)}) + var2 + new String(new char[]{(char)(6615 ^ 6583)}) + var7 + var4 + var9;
         case 1678673510:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_121(Set var0, String var1) {
      switch ((1879 * 1880 & 1) != 0 ? 941929708 : 2011299110) {
         case 941929708:
            throw null;
         case 2011299110:
            return switch (var0.contains(var1.trim().replace(new String(new char[]{(char)('퉱' ^ '툑')}), "").toLowerCase(Locale.ROOT)) ? -1654994021 : 394878784) {
               case -1654994021 -> {
                  yield var1
                     + new String(new char[]{(char)('騖' ^ '騾'), (char)(7047 ^ 7094), (char)(7087 ^ 7062), (char)('\ue3cb' ^ '\ue3fa'), (char)('蟫' ^ '蟂')});
                  switch (-390649356) {
                     case -390649356:
                     default:
                        throw null;
                  }
               }
               case 394878784 -> var1;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private String _native_api_122(MatchResult var1) {
      switch ((5590 * 5591 & 1) != 0 ? -544554947 : 1630048854) {
         case -544554947:
            throw null;
         case 1630048854:
            String var10000 = var1.group((16868525 ^ -16868524) + ((16868525 & -16868524) << 1));
            String var3 = _jvm_bridge_223(this, var1.group(-2369453 + 2369456));
            String var2 = var10000;
            return var2 + new String(new char[]{(char)('雏' ^ '隯')}) + var3 + new String(new char[]{(char)('飪' ^ '颊')});
         default:
            throw null;
      }
   }

   private String _native_api_123(MatchResult var1) {
      switch ((8966 * 8967 & 1) != 0 ? 936774328 : -549055506) {
         case -549055506:
            String var2 = var1.group(-118592756 + 118592759);
            String var10000 = var1.group(-64642156 + 64642157);
            String var4 = _jvm_bridge_224(this, var2);
            String var3 = var10000;
            return Matcher.quoteReplacement(var3 + new String(new char[]{(char)('螥' ^ '蟅')}) + var4 + new String(new char[]{(char)('됸' ^ '둘')}));
         case 936774328:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_124(MatchResult var0) {
      switch ((1300 * 1301 & 1) != 0 ? -787932973 : -1052850998) {
         case -1052850998:
            String var1 = var0.group((76760624 ^ -76760623) + ((76760624 & -76760623) << 1))
               .replace(new String(new char[]{(char)(25797 ^ 25831), (char)('额' ^ '颿')}), new String(new char[]{(char)(16120 ^ 16090)}))
               .replace(new String(new char[]{(char)(6668 ^ 6764)}), new String(new char[]{(char)(14493 ^ 14589), (char)(6513 ^ 6417)}));
            return Matcher.quoteReplacement(new String(new char[]{(char)('빧' ^ '븇')}) + var1 + _str_dc7194(5, 1108446584));
         case -787932973:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_125(List var0, MatchResult var1) {
      switch ((7706 * 7707 & 1) != 0 ? 521800036 : 151368989) {
         case 151368989:
            var0.add(var1.group());
            int var2 = var0.size() - ((113356610 ^ -113356609) + ((113356610 & -113356609) << 1));
            return new String(
                  new char[]{
                     (char)('跥' ^ '趺'),
                     (char)('쓸' ^ '쒧'),
                     (char)(26322 ^ 26241),
                     (char)(24551 ^ 24502),
                     (char)('踪' ^ '蹦'),
                     (char)(7186 ^ 7245),
                     (char)(14987 ^ 15047),
                     (char)(18121 ^ 18048),
                     (char)(23665 ^ 23589),
                     (char)('쟠' ^ '장'),
                     (char)(10623 ^ 10541),
                     (char)(26295 ^ 26358),
                     (char)(27349 ^ 27289),
                     (char)(28641 ^ 28606)
                  }
               )
               + var2
               + new String(new char[]{(char)(13135 ^ 13072), (char)('迹' ^ '辦')});
         case 521800036:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_126(List var0) {
      return var1 -> _native_api_125(var0, var1);
   }

   private static Function _jvm_bridge_127() {
      return var0 -> _native_api_124(var0);
   }

   private static Function _jvm_bridge_128(SqlDialect var0) {
      return var1 -> this._native_api_123(var1);
   }

   private static Function _jvm_bridge_129(SqlDialect var0) {
      return var1 -> this._native_api_122(var1);
   }

   private static Function _jvm_bridge_130(SqlDialect var0) {
      return var1 -> this._native_api_120(var1);
   }

   private static InvocationHandler _jvm_bridge_131(SqlDialect var0, Connection var1) {
      return (var2, var3, var4) -> this._native_api_119(var1, var2, var3, var4);
   }

   private static InvocationHandler _jvm_bridge_132(SqlDialect var0, DatabaseMetaData var1) {
      return (var2, var3, var4) -> this._native_api_118(var1, var2, var3, var4);
   }

   private static InvocationHandler _jvm_bridge_133(SqlDialect var0, String var1, Connection var2, Statement var3) {
      return (var4, var5, var6) -> this._native_api_117(var1, var2, var3, var4, var5, var6);
   }

   private static Function _jvm_bridge_134(Set var0) {
      return var1 -> _native_api_121(var0, var1);
   }

   private static boolean _jvm_bridge_135(String var0) {
      return cacheable(var0);
   }

   private static String _jvm_bridge_136(SqlDialect var0, String var1) {
      return var0.translate(var1);
   }

   private static String _jvm_bridge_137(SqlDialect var0, String var1) {
      return var0.translate(var1);
   }

   private static boolean _jvm_bridge_138(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_139(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_140(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_141(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static boolean _jvm_bridge_142(String var0, int var1, String var2) {
      return startsKeyword(var0, var1, var2);
   }

   private static Pattern _jvm_bridge_143() {
      return _f_75f753();
   }

   private static List _jvm_bridge_144(String var0) {
      return split(var0);
   }

   private static Pattern _jvm_bridge_145() {
      return _f_c649d9();
   }

   private static Pattern _jvm_bridge_146() {
      return _f_e732d();
   }

   private static Pattern _jvm_bridge_147() {
      return _f_13c075();
   }

   private static Pattern _jvm_bridge_148() {
      return _f_77e51e();
   }

   private static Pattern _jvm_bridge_149() {
      return _f_282ad1();
   }

   private static Pattern _jvm_bridge_150() {
      return _f_52753a();
   }

   private static Pattern _jvm_bridge_151() {
      return _f_21374a();
   }

   private static Pattern _jvm_bridge_152() {
      return _f_44d0e();
   }

   private static Pattern _jvm_bridge_153() {
      return _f_16369a();
   }

   private static Pattern _jvm_bridge_154() {
      return _f_727a4();
   }

   private static Pattern _jvm_bridge_155() {
      return _f_ee9e24();
   }

   private static Pattern _jvm_bridge_156() {
      return _f_c5d794();
   }

   private static Pattern _jvm_bridge_157() {
      return _f_216df();
   }

   private static Pattern _jvm_bridge_158() {
      return _f_1737f8();
   }

   private static Pattern _jvm_bridge_159() {
      return _f_3cc5f7();
   }

   private static Pattern _jvm_bridge_160() {
      return _f_59042c();
   }

   private static Pattern _jvm_bridge_161() {
      return _f_4523b1();
   }

   private static Pattern _jvm_bridge_162() {
      return _f_f20369();
   }

   private static Pattern _jvm_bridge_163() {
      return _f_7a10ab();
   }

   private static Pattern _jvm_bridge_164() {
      return _f_a6f097();
   }

   private static Pattern _jvm_bridge_165() {
      return _f_8e5c48();
   }

   private static Pattern _jvm_bridge_166() {
      return _f_cddcf0();
   }

   private static Pattern _jvm_bridge_167() {
      return _f_d59d93();
   }

   private static Pattern _jvm_bridge_168() {
      return _f_7f853a();
   }

   private static Pattern _jvm_bridge_169() {
      return _f_11dd57();
   }

   private static Pattern _jvm_bridge_170() {
      return _f_b5ccf3();
   }

   private static Pattern _jvm_bridge_171() {
      return _f_7d6752();
   }

   private static Pattern _jvm_bridge_172() {
      return _f_d6bb68();
   }

   private static String _jvm_bridge_173(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_174(SqlDialect var0, String var1) {
      return var0.create(var1);
   }

   private static Pattern _jvm_bridge_175() {
      return _f_b1090f();
   }

   private static Function _jvm_bridge_176(List var0) {
      return _lambda_bridge_24(var0);
   }

   private static Pattern _jvm_bridge_177() {
      return _f_37bb68();
   }

   private static Function _jvm_bridge_178() {
      return _lambda_bridge_25();
   }

   private static Pattern _jvm_bridge_179() {
      return _f_297e7e();
   }

   private static Pattern _jvm_bridge_180() {
      return _f_eaeca2();
   }

   private static Pattern _jvm_bridge_181() {
      return _f_55e591();
   }

   private static Pattern _jvm_bridge_182() {
      return _f_c31aca();
   }

   private static Pattern _jvm_bridge_183() {
      return _f_2ea998();
   }

   private static Pattern _jvm_bridge_184() {
      return _f_664fbd();
   }

   private static Pattern _jvm_bridge_185() {
      return _f_823158();
   }

   private static Pattern _jvm_bridge_186() {
      return _f_5a4fc0();
   }

   private static Pattern _jvm_bridge_187() {
      return _f_79824c();
   }

   private static Pattern _jvm_bridge_188() {
      return _f_86a38b();
   }

   private static Function _jvm_bridge_189(SqlDialect var0) {
      return _lambda_bridge_26(var0);
   }

   private static Pattern _jvm_bridge_190() {
      return _f_ec152f();
   }

   private static Function _jvm_bridge_191(SqlDialect var0) {
      return _lambda_bridge_27(var0);
   }

   private static Pattern _jvm_bridge_192() {
      return _f_f84404();
   }

   private static Pattern _jvm_bridge_193() {
      return _f_f19ebb();
   }

   private static Pattern _jvm_bridge_194() {
      return _f_6ec107();
   }

   private static Function _jvm_bridge_195(SqlDialect var0) {
      return _lambda_bridge_28(var0);
   }

   private static Pattern _jvm_bridge_196() {
      return _f_df4997();
   }

   private static Pattern _jvm_bridge_197() {
      return _f_e04b51();
   }

   private static Pattern _jvm_bridge_198() {
      return _f_d864c4();
   }

   private static Pattern _jvm_bridge_199() {
      return _f_751f2f();
   }

   private static Pattern _jvm_bridge_200() {
      return _f_c475ca();
   }

   private static Pattern _jvm_bridge_201() {
      return _f_7654d5();
   }

   private static Pattern _jvm_bridge_202() {
      return _f_10834d();
   }

   private static Pattern _jvm_bridge_203() {
      return _f_13a762();
   }

   private static Pattern _jvm_bridge_204() {
      return _f_7b36bf();
   }

   private static Pattern _jvm_bridge_205() {
      return _f_4cc33b();
   }

   private static String _jvm_bridge_206(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static InvocationHandler _jvm_bridge_207(SqlDialect var0, Connection var1) {
      return _lambda_bridge_29(var0, var1);
   }

   private static InvocationHandler _jvm_bridge_208(SqlDialect var0, DatabaseMetaData var1) {
      return _lambda_bridge_30(var0, var1);
   }

   private static InvocationHandler _jvm_bridge_209(SqlDialect var0, String var1, Connection var2, Statement var3) {
      return _lambda_bridge_31(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_210(SqlDialect var0, String var1) {
      return var0.sql(var1);
   }

   private static boolean _jvm_bridge_211(SqlDialect var0, String var1) {
      return var0.ignore(var1);
   }

   private static boolean _jvm_bridge_212(SqlDialect var0, Connection var1, String var2) {
      return var0.indexExists(var1, var2);
   }

   private static String _jvm_bridge_213(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_214(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static Object _jvm_bridge_215(SqlDialect var0, DatabaseMetaData var1) {
      return var0.metadata(var1);
   }

   private static boolean _jvm_bridge_216(SqlDialect var0, String var1) {
      return var0.ignore(var1);
   }

   private static String _jvm_bridge_217(SqlDialect var0, String var1) {
      return var0.sql(var1);
   }

   private static Object _jvm_bridge_218(SqlDialect var0, Statement var1, Connection var2, String var3) {
      return var0.statement(var1, var2, var3);
   }

   private static Object _jvm_bridge_219(SqlDialect var0, Statement var1, Connection var2, String var3) {
      return var0.statement(var1, var2, var3);
   }

   private static String _jvm_bridge_220(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static List _jvm_bridge_221(String var0) {
      return split(var0);
   }

   private static Function _jvm_bridge_222(Set var0) {
      return _lambda_bridge_32(var0);
   }

   private static String _jvm_bridge_223(SqlDialect var0, String var1) {
      return var0.table(var1);
   }

   private static String _jvm_bridge_224(SqlDialect var0, String var1) {
      return var0.table(var1);
   }
}
