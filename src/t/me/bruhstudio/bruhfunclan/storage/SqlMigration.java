package t.me.bruhstudio.bruhfunclan.storage;

import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Driver;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class SqlMigration {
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
   private static final Object lock = new Object();
   private static final Map<String, SqlMigration.H2Source> h2Sources = new ConcurrentHashMap<>();
   private static String[] _c_e65b0a = new String[120];
   private static byte[][] _b_e828bb = new byte[120][];

   private SqlMigration() {
   }

   public static void registerH2(File var0, File var1) {
      _native_api_35(var0, var1);
   }

   public static void registerH2(File var0, File var1, String var2, String var3) {
      _native_api_36(var0, var1, var2, var3);
   }

   static void ensure(SqlSettings var0, File var1, Connection var2) throws SQLException {
      _native_api_37(var0, var1, var2);
   }

   static Connection driver(String var0, String var1) throws SQLException {
      return _native_api_38(var0, var1);
   }

   static Connection driver(String var0, String var1, Properties var2) throws SQLException {
      return _native_api_39(var0, var1, var2);
   }

   static String hex(byte[] var0) {
      return _native_api_40(var0);
   }

   static String quote(String var0) {
      return _native_api_41(var0);
   }

   static long copyTables(Connection var0, Connection var1, boolean var2) throws SQLException {
      return _native_api_42(var0, var1, var2);
   }

   static String type(SqlMigration.Column var0, boolean var1, boolean var2) {
      return _native_api_43(var0, var1, var2);
   }

   static String portableDefault(String var0, boolean var1, boolean var2) throws SQLException {
      return _native_api_44(var0, var1, var2);
   }

   static Object value(ResultSet var0, int var1, SqlMigration.Column var2) throws SQLException {
      return _native_api_45(var0, var1, var2);
   }

   static byte[] rowHash(ResultSet var0, List<SqlMigration.Column> var1) throws SQLException {
      return _native_api_46(var0, var1);
   }

   static void accumulate(byte[] var0, byte[] var1) {
      _native_api_47(var0, var1);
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
      _sec_87d0d5();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_50();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_51();
   }

   private static Function _lambda_bridge_19() {
      return _jvm_bridge_52();
   }

   private static Function _lambda_bridge_20() {
      return _jvm_bridge_53();
   }

   private static void _sec_87d0d5() {
   }

   private static Map _f_6d5585() {
      return h2Sources;
   }

   private static Map _f_b196cb() {
      return h2Sources;
   }

   private static Object _f_162a10() {
      return lock;
   }

   private static String _str_29a28e(int var0, int var1) {
      String var2 = _c_e65b0a[var0];
      switch (var2 != null ? 1518327343 : -1797974345) {
         case -1797974345:
            byte[] var3 = _b_e828bb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -25,
               81,
               5,
               -127,
               46,
               -40,
               -123,
               -65,
               -47,
               63,
               -97,
               -19,
               -51,
               10,
               -93,
               89,
               -128,
               -101,
               -16,
               -115,
               -27,
               -72,
               -109,
               106,
               -116,
               80,
               50,
               -29,
               10,
               68,
               -50,
               16
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -988716441 : -1128928782) {
                  case -1128928782:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e65b0a[var0] = var7;
                     return var7;
                  case -988716441:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1468356438) {
                        case 1468356438:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1518327343:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_e828bb[0] = new byte[]{83, 92, 25, -77, -18, -60, -40, -101, 119, 126, -101, -102, 56, 76, -77, 62, 120, -53, -84, -78};
      _b_e828bb[1] = new byte[]{-123, -106, 55, 42, 6, 16};
      _b_e828bb[2] = new byte[]{-78, 24, 114, -7, 97, -115, -18, -9, -123, 115, -37, -96, -124, 71, -54, 16, -57, -49};
      _b_e828bb[3] = new byte[]{125, -122, -109, 1, -93, 24, 118, 42, 73, -8, 0, 105, 52, -58, 54, -72, 23, 81, 119, 108, 121, 101, 9, -8, 1, -122, -63};
      _b_e828bb[4] = new byte[]{
         126,
         -118,
         -61,
         -105,
         -19,
         19,
         73,
         -125,
         9,
         -13,
         22,
         -40,
         61,
         -16,
         73,
         114,
         112,
         97,
         113,
         -40,
         96,
         57,
         26,
         89,
         111,
         -79,
         -42,
         -63,
         -23,
         -75,
         71,
         56,
         19,
         -96,
         -128,
         -111,
         -16,
         5,
         94,
         -65,
         5,
         -56,
         94,
         -17,
         15,
         -54,
         42,
         108,
         112,
         97,
         26,
         -90,
         21,
         66,
         18,
         63,
         9,
         -47,
         -69,
         -50,
         -12,
         -72,
         71,
         61,
         3,
         -75,
         -32,
         -50,
         -19,
         31,
         91,
         -81,
         63,
         -2,
         91,
         -2,
         19,
         -48,
         126,
         95,
         85,
         19,
         27,
         -89,
         19,
         89,
         116,
         93,
         29,
         -74,
         -44,
         -44,
         -101,
         -94,
         50,
         63,
         26,
         -43,
         -49,
         -115,
         -14,
         0,
         64,
         -71,
         20,
         -14,
         82,
         -47,
         29,
         -42,
         42,
         120,
         120,
         116,
         16,
         -96,
         0,
         48,
         116,
         70,
         105,
         -40,
         -43,
         -43,
         -9,
         -96,
         78
      };
      _b_e828bb[5] = new byte[]{122, -51};
      _b_e828bb[6] = new byte[]{-111, -122, 81, 70, 95, 27};
      _b_e828bb[7] = new byte[]{36};
      _b_e828bb[8] = new byte[]{91, -15, -122, 46, -126, 105, 106, 38, 81, -81, 34, 100, 71, -80, 5, -41, 79, 56, 109, 40, 71, 125};
      _b_e828bb[9] = new byte[]{78, -110, -59, 80, -11, 9, 45, 88, 55, -34, 101, 26, 33, -63, 66, -87, 41, 70, 54, 57, 68, 19, 55, -63, 44};
      _b_e828bb[10] = new byte[]{123, -115, 8, -15, -87, 30, -5, -61, 74, -7, -114, -8};
   }

   private static void _str_chunk_1() {
      _b_e828bb[11] = new byte[]{
         -43,
         38,
         125,
         35,
         70,
         -65,
         -9,
         55,
         -94,
         95,
         -92,
         73,
         -72,
         123,
         -58,
         -19,
         -1,
         -64,
         -113,
         59,
         -116,
         -44,
         -88,
         -49,
         -7,
         35,
         86,
         107,
         121,
         45,
         -87,
         -88,
         -113,
         33,
         119,
         50,
         24,
         -65,
         -3,
         5,
         -69,
         87,
         -19,
         78,
         -78,
         106,
         -21,
         -17,
         -18,
         -74,
         -57,
         9,
         -70,
         -16,
         -63,
         -2,
         -62,
         116,
         26,
         24,
         99,
         47,
         -84,
         -75,
         -98,
         48,
         77,
         62,
         85,
         -81,
         -6,
         68,
         -71,
         84,
         -1,
         73,
         -120,
         103,
         -39,
         -2,
         -11,
         -19,
         -109,
         63,
         -101,
         -112,
         -25,
         -46,
         -5,
         36,
         73,
         81,
         100,
         37,
         -67,
         -104,
         -100,
         33,
         50,
         16,
         102,
         -109,
         -33,
         72
      };
      _b_e828bb[12] = new byte[]{-66, 24, -96, -75, 5, -125, 72, -67, -57, 84, 0, -1, -47, 75, 39, 76, -60, -70};
      _b_e828bb[13] = new byte[]{
         -3,
         84,
         -60,
         -13,
         27,
         -63,
         3,
         -1,
         -42,
         19,
         25,
         -102,
         -6,
         30,
         100,
         106,
         -77,
         -125,
         63,
         -19,
         -57,
         -85,
         14,
         89,
         -73,
         89,
         -13,
         -126,
         61,
         80,
         1,
         108,
         -33,
         31,
         -54,
         -1,
         8,
         -41,
         81,
         -40,
         -86,
         51,
         92,
         -103,
         -6,
         9,
         124,
         119,
         -80,
         -102,
         58,
         -19,
         -42,
         -10,
         21,
         43,
         -65,
         86,
         -31,
         -125,
         53,
         74,
         15,
         35,
         -59,
         94,
         -125,
         -5,
         22,
         -47,
         87,
         -59,
         -26,
         51,
         80,
         -124,
         -2,
         74,
         100,
         36,
         -10,
         -98,
         59,
         -18,
         -57,
         -95,
         21,
         11,
         -65,
         64,
         -8,
         -111,
         63,
         65,
         5,
         102,
         -33,
         69,
         -125,
         -10,
         25,
         -52,
         66,
         -33,
         -30,
         43,
         23
      };
      _b_e828bb[14] = new byte[]{-75, -62, 8, 81, 127, 81, -108, 115, -62, -83, -105};
      _b_e828bb[15] = new byte[]{69, 24, 82};
      _b_e828bb[16] = new byte[]{97, 89, 97, 87, -76, -45, -22, 46, 76, 32, -78, 95, 96, 50, -29};
      _b_e828bb[17] = new byte[]{-95, 97, -69, 120, 56, -1, 40, 73, -108, 31, 38, 77, -121, 55, 19, -90, -106};
      _b_e828bb[18] = new byte[]{-18, -65, -8, -31, 125, 102, 101, -44};
      _b_e828bb[19] = new byte[]{51};
      _b_e828bb[20] = new byte[]{81, -48};
      _b_e828bb[21] = new byte[]{106, 3, -65, 53, -96, -122, 92, 23, 68, 120, 41, 44, 49};
   }

   private static void _str_chunk_2() {
      _b_e828bb[22] = new byte[]{93, -71, -39, 116, -108, 48, 80, 94, 19};
      _b_e828bb[23] = new byte[]{123, 34, -9, -49, -30, -89, 39, -88, 65, 65, 99, -91, 1};
      _b_e828bb[24] = new byte[]{
         -79,
         56,
         14,
         12,
         6,
         -93,
         -98,
         46,
         -15,
         88,
         -109,
         102,
         -1,
         102,
         -86,
         -61,
         -84,
         -114,
         -54,
         120,
         -63,
         -42,
         -98,
         -4,
         -88,
         43,
         46,
         126,
         90,
         56,
         -44,
         -117,
         -49,
         66,
         9,
         14,
         23,
         -79,
         -113,
         48,
         -17,
         82,
         -120,
         119,
         -17,
         125,
         -66,
         -57,
         -67,
         -10,
         -22,
         126,
         -18,
         -15,
         -73,
         -41,
         -124
      };
      _b_e828bb[25] = new byte[]{-104, 45, 127, -101};
      _b_e828bb[26] = new byte[]{-106, -100, -95, -8, 88, 27, 32, -47};
      _b_e828bb[27] = new byte[]{119, 64, -52, 27, -71, -119, 5, 79, 92, 53, 71, 60, 64};
      _b_e828bb[28] = new byte[]{
         35,
         57,
         12,
         -95,
         -80,
         -96,
         -122,
         -75,
         84,
         64,
         -43,
         -53,
         78,
         100,
         -73,
         111,
         9,
         -33,
         -2,
         -71,
         122,
         -53,
         -39,
         77,
         15,
         60,
         39,
         -23,
         -113,
         50,
         -40,
         42,
         121,
         62,
         6,
         -80,
         -18,
         -96,
         -116,
         -121,
         77,
         72,
         -100,
         -52,
         68,
         117,
         -102,
         109,
         24,
         -87,
         -74,
         -114,
         72,
         -17,
         -96,
         122,
         51,
         99,
         107,
         -102,
         -39,
         115,
         -105,
         105,
         52,
         99
      };
      _b_e828bb[29] = new byte[]{
         -1,
         125,
         86,
         24,
         26,
         -31,
         -104,
         43,
         -8,
         23,
         -61,
         110,
         -13,
         103,
         -18,
         -36,
         -78,
         -96,
         -84,
         14,
         -37,
         -43,
         -62,
         -8,
         -80,
         124,
         108,
         109,
         113,
         90,
         -94,
         -85,
         -100,
         117,
         85,
         6,
         26,
         -25,
         -52,
         104,
         -23,
         29,
         -46,
         99
      };
      _b_e828bb[30] = new byte[]{29};
      _b_e828bb[31] = new byte[]{-124, -88, -124, -2, 92};
      _b_e828bb[32] = new byte[]{-111, -122, -37, 16, 73, 17, 74, 33, -69, -20, 78};
      _b_e828bb[33] = new byte[]{-80, -49, 21, -77, 104, 88, -103, -128, -97, -91};
      _b_e828bb[34] = new byte[]{-27, -114, 105, -42, 55, 4, -18, -13, -45, -31, -5, -86, -43, -40, -63, 4, -122, 75};
      _b_e828bb[35] = new byte[]{98, 24, -73};
      _b_e828bb[36] = new byte[]{-35, -103, -48, -52, 19, 4, 99};
   }

   private static void _str_chunk_3() {
      _b_e828bb[37] = new byte[]{-125, 26, 45, 27, 82, -109, -91};
      _b_e828bb[38] = new byte[]{28, 44, 0, -77, -37, -92, -109, -106, 40, 64, -109};
      _b_e828bb[39] = new byte[]{27, 35};
      _b_e828bb[40] = new byte[]{
         3,
         -21,
         -106,
         103,
         -38,
         115,
         122,
         95,
         41,
         -116,
         21,
         3,
         52,
         -86,
         50,
         -69,
         122,
         33,
         3,
         109,
         29,
         11,
         25,
         -124,
         117,
         -16,
         -94,
         14,
         -30,
         -18,
         65,
         -9,
         17,
         -6,
         -97,
         2,
         -33,
         117,
         21,
         81,
         70,
         -119,
         14,
         8,
         53,
         -89,
         49,
         -69,
         99,
         45,
         96,
         96,
         13,
         20,
         15,
         -127,
         126,
         -30,
         -84,
         110,
         -2,
         -12,
         93,
         -26,
         29,
         -32,
         -119,
         2,
         -50,
         111,
         31,
         78,
         35,
         -32,
         20,
         15,
         56,
         -71,
         57,
         -91,
         100,
         39,
         103,
         107,
         31,
         6,
         113,
         -10,
         27,
         -18,
         -93,
         4,
         -99,
         -17,
         80,
         -15,
         28,
         -21,
         -123,
         108,
         -40,
         106,
         31,
         33,
         89
      };
      _b_e828bb[41] = new byte[]{110, -91, -58, -115, -68, 57, 75, -94, 89};
      _b_e828bb[42] = new byte[]{-53, -103, 56, 42, 9, 7, -87, 28, -20};
      _b_e828bb[43] = new byte[]{58, -67, 108, 75};
      _b_e828bb[44] = new byte[]{64, -50, -73, -22, -103, 87, 89, -39, 117, -69, 36, -126, 8, -109, 29, 57, 32, 14, 88};
      _b_e828bb[45] = new byte[]{110, 4, -30, 23, -72, -126, 113, 57, 87};
      _b_e828bb[46] = new byte[]{-9, 108, -56, -74, 46, -11, 38, -97, -62, 25, 69, -46, -47, 57};
      _b_e828bb[47] = new byte[]{82, 117, 23, -41, -117, -20};
      _b_e828bb[48] = new byte[]{-79, 108, 89, 114};
      _b_e828bb[49] = new byte[]{111, 63, -74, -122};
      _b_e828bb[50] = new byte[]{-40, -31, -24, 41, 31, 105, 123, 17, -28, -102, 123};
      _b_e828bb[51] = new byte[]{-49, -58, 63, 86, 15, 75, -80, 126, -7, -92, -95, 58, -11, -117};
   }

   private static void _str_chunk_4() {
      _b_e828bb[52] = new byte[]{-9, -69, 121, -11, 49, 37, -7, -62};
      _b_e828bb[53] = new byte[]{-108, -112, 95};
      _b_e828bb[54] = new byte[]{126, -71, -99, -124, -85, 55, 13, -78, 79, -57, 10, -20, 80, -12, 42, 73};
      _b_e828bb[55] = new byte[]{89, -96, -42, 50, -98, 40, 69, 29, 105, -57};
      _b_e828bb[56] = new byte[]{-73, -10, 23, 67, 111, 110, -99, 121, -123, -109};
      _b_e828bb[57] = new byte[]{-67, 56, 110, -23, 117, -94, -26, -63, -108, 75, -29, -123, -116, 120, -61, 54};
      _b_e828bb[58] = new byte[]{-105, -64, -82, 29, 69, 72, 41, 45, -70, -92};
      _b_e828bb[59] = new byte[]{98, 127, -4, -91, -89, -21, 27, -109, 67, 12, 110, -33, 67, 35, 94, 102, 2, -79, 11, -82, 118};
      _b_e828bb[60] = new byte[]{
         19,
         -43,
         37,
         -54,
         -44,
         87,
         -93,
         -111,
         60,
         -89,
         -94,
         -82,
         49,
         -110,
         -114,
         119,
         118,
         20,
         -35,
         -93,
         25,
         39,
         -77,
         43,
         120,
         -44,
         5,
         -65,
         -14,
         -61,
         -1,
         80,
         14
      };
      _b_e828bb[61] = new byte[]{16, 13, 7, 125, -39, -124, -99, 91, 74};
      _b_e828bb[62] = new byte[]{7};
      _b_e828bb[63] = new byte[]{-22};
      _b_e828bb[64] = new byte[]{-50, -107, -25, 90, 22, 28, 119, 9, -29, -20, 109, 83};
      _b_e828bb[65] = new byte[]{-53};
      _b_e828bb[66] = new byte[]{-35};
   }

   private static void _str_chunk_5() {
      _b_e828bb[67] = new byte[]{-49, 116, -72, -73, 22, -20, 84, -113, -27, 10, 32, -54, -98, 64, 123, 10, -67, -87, 78, -77, -66};
      _b_e828bb[68] = new byte[]{
         -116,
         12,
         -85,
         -3,
         106,
         -103,
         108,
         -53,
         -101,
         119,
         57,
         -126,
         -98,
         18,
         30,
         37,
         -43,
         -60,
         92,
         -28,
         -30,
         -23,
         41,
         87,
         -59,
         7,
         -113,
         -34,
         72,
         17,
         119,
         121,
         -71,
         83,
         -20
      };
      _b_e828bb[69] = new byte[]{
         50,
         116,
         -64,
         95,
         -69,
         -88,
         108,
         108,
         10,
         87,
         114,
         32,
         81,
         106,
         11,
         -113,
         8,
         -66,
         10,
         87,
         111,
         -56,
         114,
         -89,
         18,
         49,
         -127,
         124,
         -97,
         46,
         102,
         -35,
         115,
         35,
         -2,
         30,
         -70,
         -85,
         104,
         114,
         93,
         72,
         126,
         38,
         66,
         106,
         69,
         -56
      };
      _b_e828bb[70] = new byte[]{52, -60, 42, -122};
      _b_e828bb[71] = new byte[]{20, -58, 90, 42, -35, 68, -77};
      _b_e828bb[72] = new byte[]{105, -125, -81, -92, -73, 29, 74};
      _b_e828bb[73] = new byte[]{-93, 91, -28, -62, 123, -68, 105, -1, -4, 53, 117, -65, -32, 11, 94, 22, -34, -117, 6, -85};
      _b_e828bb[74] = new byte[]{18, -79, 54, 6};
      _b_e828bb[75] = new byte[]{
         56, -99, 86, -95, -34, 8, -111, -105, 44, -14, -50, -44, 126, -54, -6, 104, 124, 64, -80, -20, 16, 112, -50, 71, 122, -99, 60, -126
      };
      _b_e828bb[76] = new byte[]{-48, 31, 40};
      _b_e828bb[77] = new byte[]{102, 78, -110, 73, -65, -42, 126};
      _b_e828bb[78] = new byte[]{53, -50, -60, -31, -111, 33};
      _b_e828bb[79] = new byte[]{88};
      _b_e828bb[80] = new byte[]{-21, -43, 112, -86, 71, 41, -29, -122, -36};
      _b_e828bb[81] = new byte[]{
         -68,
         43,
         -104,
         -12,
         90,
         -66,
         95,
         -62,
         -85,
         80,
         10,
         -117,
         -82,
         53,
         47,
         44,
         -5,
         -19,
         110,
         -8,
         -122,
         -50,
         6,
         16,
         -69,
         41,
         -87,
         -98,
         113,
         62,
         80,
         36,
         -106,
         33,
         -115,
         -75
      };
   }

   private static void _str_chunk_6() {
      _b_e828bb[82] = new byte[]{
         37, 110, -41, 88, -93, -87, 64, 38, 95, 65, 66, 46, 80, 53, 113, -121, 29, -25, 42, 72, 104, -54, 2, -79, 29, 60, -18, 52, -122, 56, 23
      };
      _b_e828bb[83] = new byte[]{-98, -52, -61, -99, 80, 75, 66};
      _b_e828bb[84] = new byte[]{-107, -102, 22, 53, 82, 24, -112};
      _b_e828bb[85] = new byte[]{-83, -67, 98, 91, 104, 41};
      _b_e828bb[86] = new byte[]{76, 94, -121, -2, -115, -35};
      _b_e828bb[87] = new byte[]{-46, -94, -23, 23, 18, 47, 102, 72};
      _b_e828bb[88] = new byte[]{-116, 63, 49, -69, 90, -71, -94, -107, -75, 56};
      _b_e828bb[89] = new byte[]{9, 46, 105, -39, -33, -88, -6, -9, 48, 41, -112, -50, 68, 29};
      _b_e828bb[90] = new byte[]{-15, 102, -65, 66, 54, -20, 62, 121};
      _b_e828bb[91] = new byte[]{111, -94, -100, -30};
      _b_e828bb[92] = new byte[]{37, 33, -45, 4, -112, -41, 55};
      _b_e828bb[93] = new byte[]{32, -67, 27, -91};
      _b_e828bb[94] = new byte[]{-81, -4, 123, -57, 118, 125, -30, -7, -11, -27, -100};
      _b_e828bb[95] = new byte[]{-123, 93, -85, 105, 75, -55, 39, 95, -73};
      _b_e828bb[96] = new byte[]{4, 119, -18, -115, -45, -2, 110, -40};
   }

   private static void _str_chunk_7() {
      _b_e828bb[97] = new byte[]{-27, 112, 37, 42, 50, -7, -91, 127, -76, 102, -36, 44};
      _b_e828bb[98] = new byte[]{-13, -103, 3, 76, 34, 26, -107, 97};
      _b_e828bb[99] = new byte[]{
         -118,
         -56,
         109,
         -100,
         40,
         43,
         -42,
         -39,
         -47,
         -41,
         -54,
         -122,
         -36,
         -27,
         -17,
         40,
         -106,
         105,
         -80,
         -12,
         -16,
         54,
         -83,
         100,
         -107,
         -123,
         25,
         -117,
         103,
         -66,
         -68,
         14,
         -2,
         -109,
         46,
         -23,
         24,
         84,
         -40,
         -94,
         -67,
         -90
      };
      _b_e828bb[100] = new byte[]{
         -14,
         5,
         -87,
         34,
         30,
         -110,
         53,
         27,
         -27,
         96,
         36,
         27,
         -18,
         95,
         17,
         -1,
         -75,
         -43,
         74,
         63,
         -123,
         -51,
         2,
         -100,
         -103,
         58,
         -87,
         116,
         30,
         59,
         49,
         -93,
         -33,
         27,
         -88,
         50,
         29,
         -111,
         51,
         6,
         -1,
         37,
         41,
         85,
         -83,
         92,
         25,
         -24,
         -95,
         -62,
         86,
         123,
         -42,
         -31,
         36,
         -39,
         -95,
         11
      };
      _b_e828bb[101] = new byte[]{-104, -116, -45, -47, 36, 26, 89, -114, -38, -24, 39};
      _b_e828bb[102] = new byte[]{-113, 0, 56, -62, 64, -110, -66, -15, -82, 114, -67, -71, -75, 90, -115, 5, -5};
      _b_e828bb[103] = new byte[]{-47, 115, 101, 116, 121, -21, -20, 88, -25};
      _b_e828bb[104] = new byte[]{116, -22, -110, -11, -42, 9, 41, -80, 47, -11, 53, -17, 94, -79, 103, 64, 122, 75, 75, -84, 10, 117, 32, 114, 30};
      _b_e828bb[105] = new byte[]{-113, -32, -40, 87, 32, 3, 125, 12, -19, -27, 121, 71, -56, -8, 81, -25, -116, 70, 1};
      _b_e828bb[106] = new byte[]{
         -53,
         -107,
         -92,
         69,
         102,
         31,
         54,
         28,
         -6,
         -76,
         56,
         92,
         -123,
         -33,
         115,
         -18,
         -85,
         16,
         86,
         61,
         -83,
         43,
         67,
         -35,
         -89,
         -37,
         -107,
         83,
         85,
         -108,
         120,
         -46,
         -11,
         -5,
         -44,
         67,
         114,
         26,
         84,
         25,
         -6,
         -76,
         56,
         93,
         -123
      };
      _b_e828bb[107] = new byte[]{-89, -110, 97, -127, 110, 20, -94, -34, -24, -13, -103, -2, -128, -58};
      _b_e828bb[108] = new byte[]{-69, 2, 46, 31, 114, -127, -19, 64, -15, 102, -42, 96, -103, 83};
      _b_e828bb[109] = new byte[]{66, -45};
      _b_e828bb[110] = new byte[]{34};
      _b_e828bb[111] = new byte[]{65, 60, 58, 70, -23, -92, -77, 106, 119, 49};
   }

   private static void _str_chunk_8() {
      _b_e828bb[112] = new byte[]{-111, 88, 94, -117, 40, -55, -20, -84, -94, 48, -52, -29, -11, 97, -69, 93};
      _b_e828bb[113] = new byte[]{
         -128,
         25,
         126,
         57,
         108,
         -114,
         -30,
         0,
         -105,
         124,
         -13,
         0,
         -100,
         67,
         -58,
         -28,
         -57,
         -55,
         -99,
         36,
         -9,
         -6,
         -2,
         -63,
         -33,
         3,
         86,
         90,
         24,
         11,
         -88,
         -3,
         -71,
         18,
         106,
         45,
         127,
         -121,
         -83,
         1,
         -128,
         113,
         -14,
         77,
         -98,
         23,
         -117,
         -6,
         -35,
         -99,
         -100,
         33,
         -93,
         -1,
         -69,
         -50,
         -45,
         6,
         85,
         92,
         76,
         7,
         -94
      };
      _b_e828bb[114] = new byte[]{-90, 0, -93, -117, 44, -100, 40, -71, -33, 53, 52, -26, -42, 74};
      _b_e828bb[115] = new byte[]{77, 7, -18, -31, -100, -118, 58, -33, 123, 124, 101, -125, 123, 84, 72, 41, 100, -54, 14, -19, 77, -6, 126, 6};
      _b_e828bb[116] = new byte[]{86, 44, 47, 94, -36, -73, -71, 98, 61};
      _b_e828bb[117] = new byte[]{-76, -68, 79, -80, 50, 56, -52};
      _b_e828bb[118] = new byte[]{1, -115, -128, 22, -36};
      _b_e828bb[119] = new byte[]{80, 94, -52, 121, -103, -42};
   }

   private static void _native_api_35(File var0, File var1) {
      switch ((240 * 241 & 1) != 0 ? -1084812469 : 1572482857) {
         case -1084812469:
            throw null;
         case 1572482857:
            _jvm_bridge_54(var0, var1, "", "");
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_36(File var0, File var1, String var2, String var3) {
      switch ((9245 * 9246 & 1) != 0 ? 1521314155 : -541773827) {
         case -541773827:
            _jvm_bridge_55()
               .put(
                  var0.toPath().toAbsolutePath().normalize().toString(),
                  new SqlMigration.H2Source(var1, Objects.toString(var2, ""), Objects.toString(var3, ""))
               );
            return;
         case 1521314155:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_37(SqlSettings var0, File var1, Connection var2) {
      if ((8099 * 8100 & 1) != 0) {
         throw null;
      } else {
         Path var3 = _jvm_bridge_56(var0, var1);
         SqlMigration.H2Source var4 = (SqlMigration.H2Source)_jvm_bridge_57().get(var1.toPath().toAbsolutePath().normalize().toString());
         File var5 = var4 == null ? null : _jvm_bridge_58(var4);
         if (var5 == null) {
            String var6 = var1.getName();
            File var10002 = var1.getParentFile();
            String var28 = var6.replaceFirst(_str_29a28e(0, 460665500), "");
            var5 = new File(var10002, var28 + _str_29a28e(1, -2059097524));
         }

         Path var50 = _jvm_bridge_59(var0) && Files.isRegularFile(var3) ? var3 : var5.toPath();
         if (Files.isRegularFile(var50) && (_jvm_bridge_60(var0) || !var50.equals(var3))) {
            synchronized (_jvm_bridge_61()) {
               SqlDialect var8 = _jvm_bridge_62(var0, var1);
               Connection var9 = _jvm_bridge_63(var8, var2);
               String var10 = _str_29a28e(2, 656095270);

               try (Statement var11 = var9.createStatement()) {
                  var11.execute(_str_29a28e(3, -1043102247) + var10 + _str_29a28e(4, 1672063153));
               }

               String var10000 = _jvm_bridge_64(var0, var1);
               String var29 = var50.getFileName().toString().endsWith(_str_29a28e(1, -2059097524)) ? _str_29a28e(5, 207793909) : _str_29a28e(6, -1372019195);
               String var57 = var10000;
               String var51 = var57 + _str_29a28e(7, 1223814380) + var29;
               String var12 = _jvm_bridge_65(var51.getBytes(StandardCharsets.UTF_8));
               String var13 = _jvm_bridge_66(
                  var50.toAbsolutePath()
                     .normalize()
                     .toString()
                     .replace((char)(-213013697 + 213013789), (char)(-1942396119 ^ -1942396154))
                     .getBytes(StandardCharsets.UTF_8)
               );
               int var14 = 1439947259 ^ 1439947259;

               try (PreparedStatement var15 = var9.prepareStatement(_str_29a28e(8, -355473937) + var10 + _str_29a28e(9, -1802988407))) {
                  var15.setString(342476984 ^ 342476985, var12);
                  var15.setString(589887421 ^ 589887423, var13);

                  try (ResultSet var16 = var15.executeQuery()) {
                     while (var16.next()) {
                        if (var12.equals(var16.getString(-29833379 + 29833380))) {
                           return;
                        }

                        var14 = (26415725 ^ -26415724) + ((26415725 & -26415724) << 1);
                     }
                  }
               }

               if (var14 != 0) {
                  try (PreparedStatement var53 = var9.prepareStatement(
                        _str_29a28e(10, 895390421) + var10 + _str_29a28e(11, -686357478) + var10 + _str_29a28e(12, 1911365241)
                     )) {
                     var53.setString((138460036 ^ -138460035) + ((138460036 & -138460035) << 1), var12);
                     var53.setString(-97626831 + 97626833, var13);
                     var53.executeUpdate();
                  }
               } else if (!_jvm_bridge_67(var0)) {
                  throw new SQLException(_str_29a28e(13, 329670742));
               } else {
                  try {
                     Path var52 = _jvm_bridge_68(var0).resolve(_str_29a28e(14, -1132666756));
                     Files.createDirectories(var52);
                     boolean var54 = var50.getFileName().toString().endsWith(_str_29a28e(1, -2059097524));
                     String var10001 = var12.substring((211043888 ^ -211043888) + ((211043888 & -211043888) << 1), 1932238738 ^ 1932238722);
                     var29 = var54 ? _str_29a28e(1, -2059097524) : _str_29a28e(15, 1580543372);
                     var57 = var10001;
                     Path var17 = var52.resolve(var57 + var29);
                     Files.deleteIfExists(var17);
                     if (var54) {
                        Files.copy(var50, var17);
                     } else {
                        var10000 = _str_29a28e(16, -133989655);
                        var57 = var50.toAbsolutePath()
                           .toString()
                           .replace((char)((157309160 ^ -157309068) + ((157309160 & -157309068) << 1)), (char)(-22574786 + 22574833));

                        try (
                           Connection var18 = _jvm_bridge_69(var10000, _str_29a28e(17, -1696836564) + var57 + _str_29a28e(18, 76710710));
                           Statement var19 = var18.createStatement();
                        ) {
                           var57 = var17.toAbsolutePath()
                              .toString()
                              .replace((char)(-1344037694 ^ -1344037730), (char)(-199974774 + 199974821))
                              .replace(_str_29a28e(19, -1519680525), _str_29a28e(20, 1193387665));
                           var19.execute(_str_29a28e(21, -503770149) + var57 + _str_29a28e(19, -1519680525));
                        }
                     }

                     String var55 = _jvm_bridge_70(Files.readAllBytes(var17));
                     if (var54) {
                        var57 = var17.toAbsolutePath()
                           .toString()
                           .replace(
                              (char)((77647032 ^ -77646940) + ((77647032 & -77646940) << 1)),
                              (char)((116762421 ^ -116762374) + ((116762421 & -116762374) << 1))
                           )
                           .replaceFirst(_str_29a28e(22, -2085501210), "");
                        var10000 = _str_29a28e(23, 764418038) + var57 + _str_29a28e(24, -834131859);
                     } else {
                        var57 = var17.toAbsolutePath()
                           .toString()
                           .replace((char)((205743562 ^ -205743470) + ((205743562 & -205743470) << 1)), (char)(-186287089 ^ -186287072));
                        var10000 = _str_29a28e(17, -1696836564) + var57 + _str_29a28e(18, 76710710);
                     }

                     String var56 = var10000;
                     Properties var20 = new Properties();
                     if (var54 && var4 != null) {
                        var20.setProperty(_str_29a28e(25, 1746865930), _jvm_bridge_71(var4));
                        var20.setProperty(_str_29a28e(26, 181906433), _jvm_bridge_72(var4));
                     }

                     try (Connection var21 = _jvm_bridge_73(var54 ? _str_29a28e(27, -1263639553) : _str_29a28e(16, -133989655), var56, var20)) {
                        long var22 = _jvm_bridge_75(var21, var9, _jvm_bridge_74(var0));

                        try (PreparedStatement var24 = var9.prepareStatement(_str_29a28e(10, 895390421) + var10 + _str_29a28e(28, 1432755180))) {
                           var24.setString((96960207 ^ -96960206) + ((96960207 & -96960206) << 1), var12);
                           var24.setString(463619548 ^ 463619550, var55);
                           var24.setLong(-229124440 + 229124443, var22);
                           var24.setLong(-40528654 ^ -40528650, System.currentTimeMillis());
                           var24.executeUpdate();
                        }

                        var9.commit();
                        var9.setAutoCommit(((-888563144 ^ -888563143) != 0));
                     } catch (RuntimeException | SQLException var45) {
                        try {
                           var9.rollback();
                           var9.setAutoCommit(((-1871172411 ^ -1871172412) != 0));
                        } catch (SQLException var30) {
                           var45.addSuppressed(var30);
                        }

                        throw var45;
                     }
                  } catch (IOException var46) {
                     throw new SQLException(_str_29a28e(29, -146977445), var46);
                  }
               }
            }
         }
      }
   }

   private static Connection _native_api_38(String var0, String var1) {
      switch ((8602 * 8603 & 1) != 0 ? 547910416 : 232997327) {
         case 232997327:
            return _jvm_bridge_76(var0, var1, new Properties());
         case 547910416:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_39(String var0, String var1, Properties var2) {
      if ((2229 * 2230 & 1) != 0) {
         throw null;
      } else {
         try {
            Driver var3 = (Driver)Class.forName(var0, ((-208796274 + 208796275) != 0), SqlMigration.class.getClassLoader())
               .getDeclaredConstructor()
               .newInstance();
            Connection var4 = var3.connect(var1, var2);
            if (var4 == null) {
               throw new SQLException(
                  new String(
                     new char[]{
                        (char)(19847 ^ 19918),
                        (char)(10049 ^ 10028),
                        (char)(23601 ^ 23617),
                        (char)('뾛' ^ '뿴'),
                        (char)(7147 ^ 7065),
                        (char)(7647 ^ 7595),
                        (char)(6414 ^ 6446),
                        (char)('\ue703' ^ '\ue767'),
                        (char)(15430 ^ 15412),
                        (char)('賙' ^ '貰'),
                        (char)('천' ^ '쳪'),
                        (char)(25068 ^ 24969),
                        (char)(32627 ^ 32513),
                        (char)('\ued21' ^ '\ued01'),
                        (char)('쏸' ^ '쎊'),
                        (char)('譩' ^ '謌'),
                        (char)('\uee4b' ^ '\uee21'),
                        (char)(28763 ^ 28734),
                        (char)(24963 ^ 25056),
                        (char)('\uef2c' ^ '\uef58'),
                        (char)(31252 ^ 31345),
                        (char)('뙼' ^ '똘'),
                        (char)(23662 ^ 23630),
                        (char)(9259 ^ 9342),
                        (char)(28834 ^ 28912),
                        (char)(30825 ^ 30757)
                     }
                  )
               );
            } else {
               return var4;
            }
         } catch (SQLException var6) {
            throw var6;
         } catch (Exception var7) {
            throw new SQLException(
               new String(
                     new char[]{
                        (char)(10009 ^ 10069),
                        (char)('즑' ^ '짴'),
                        (char)(8064 ^ 8167),
                        (char)('\ua7db' ^ 'Ꞻ'),
                        (char)('좫' ^ '죈'),
                        (char)('윴' ^ '읍'),
                        (char)('뎿' ^ '뎟'),
                        (char)(8968 ^ 9057),
                        (char)('\uec73' ^ '\uec1e'),
                        (char)('쎍' ^ '쏽'),
                        (char)('왓' ^ '옼'),
                        (char)(30590 ^ 30476),
                        (char)(18116 ^ 18096),
                        (char)('ꢑ' ^ 'ꢱ'),
                        (char)('쟆' ^ '잴'),
                        (char)(30808 ^ 30781),
                        (char)('貧' ^ '賖'),
                        (char)(4160 ^ 4149),
                        (char)('벺' ^ '볓'),
                        (char)(4214 ^ 4100),
                        (char)(22436 ^ 22465),
                        (char)('\ue5eb' ^ '\ue598'),
                        (char)(22441 ^ 22409),
                        (char)(7768 ^ 7698),
                        (char)(21963 ^ 21903),
                        (char)('Ꝗ' ^ '꜔'),
                        (char)(9141 ^ 9206),
                        (char)(6084 ^ 6116),
                        (char)('\ue078' ^ '\ue01c'),
                        (char)('꺝' ^ '껯'),
                        (char)(12313 ^ 12400),
                        (char)(18953 ^ 19071),
                        (char)(6871 ^ 6834),
                        (char)('갱' ^ '걃'),
                        (char)('\udba2' ^ '\udb82')
                     }
                  )
                  + var0,
               var7
            );
         }
      }
   }

   private static String _native_api_40(byte[] var0) {
      if ((9998 * 9999 & 1) != 0) {
         throw null;
      } else {
         try {
            return HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)(7657 ^ 7610),
                              (char)(30313 ^ 30241),
                              (char)(9738 ^ 9803),
                              (char)(10097 ^ 10076),
                              (char)('\uead7' ^ '\ueae5'),
                              (char)('ꪃ' ^ 'ꪶ'),
                              (char)('辵' ^ '较')
                           }
                        )
                     )
                     .digest(var0)
               );
         } catch (NoSuchAlgorithmException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   private static String _native_api_41(String var0) {
      switch ((7528 * 7529 & 1) != 0 ? 1901787675 : -1569886335) {
         case -1569886335:
            String var1 = var0.replace(new String(new char[]{(char)(32121 ^ 32025)}), new String(new char[]{(char)('츪' ^ '칊'), (char)(5270 ^ 5366)}));
            return new String(new char[]{(char)('钵' ^ '铕')}) + var1 + new String(new char[]{(char)('鶡' ^ '鷁')});
         case 1901787675:
            throw null;
         default:
            throw null;
      }
   }

   private static long _native_api_42(Connection var0, Connection var1, boolean var2) {
      if ((1889 * 1890 & 1) != 0) {
         throw null;
      } else {
         DatabaseMetaData var3 = var0.getMetaData();
         ArrayList var4 = new ArrayList();
         String var10003 = _str_29a28e(30, -1846209825);
         String[] var10004 = new String[(109970984 ^ -109970983) + ((109970984 & -109970983) << 1)];
         var10004[-117532001 + 117532001] = _str_29a28e(31, 868464695);

         try (ResultSet var5 = var3.getTables(null, null, var10003, var10004)) {
            while (var5.next()) {
               String var6 = var5.getString(_str_29a28e(32, -576940510));
               String var7 = var5.getString(_str_29a28e(33, 2119360259));
               if ((var6 == null || !var6.equalsIgnoreCase(_str_29a28e(34, 405442891)) && !var6.equalsIgnoreCase(_str_29a28e(35, -1159655210)))
                  && !var7.startsWith(_str_29a28e(36, 616151369))
                  && !var7.equalsIgnoreCase(_str_29a28e(2, 656095270))) {
                  ArrayList var8 = new ArrayList();
                  ArrayList var9 = new ArrayList();

                  try (ResultSet var10 = var3.getPrimaryKeys(null, var6, var7)) {
                     TreeMap var11 = new TreeMap();

                     while (var10.next()) {
                        var11.put(var10.getShort(_str_29a28e(37, -982446545)), var10.getString(_str_29a28e(38, 1732850360)));
                     }

                     var9.addAll(var11.values());
                  }

                  HashMap var66 = new HashMap();
                  if (var3.getDatabaseProductName().equalsIgnoreCase(_str_29a28e(39, 17252532))) {
                     try (PreparedStatement var72 = var0.prepareStatement(_str_29a28e(40, -1545601097))) {
                        var72.setString(-262534092 + 262534093, var6);
                        var72.setString((83895175 ^ -83895173) + ((83895175 & -83895173) << 1), var7);

                        try (ResultSet var12 = var72.executeQuery()) {
                           while (var12.next()) {
                              var66.put(var12.getString((178405112 ^ -178405111) + ((178405112 & -178405111) << 1)), var12.getString(-263252828 + 263252830));
                           }
                        }
                     }
                  }

                  try (ResultSet var73 = var3.getColumns(null, var6, var7, _str_29a28e(30, -1846209825))) {
                     while (var73.next()) {
                        int var80 = var73.getInt(_str_29a28e(41, 1301788109));
                        String var13 = Objects.toString(var73.getString(_str_29a28e(42, -294809224)), "").toUpperCase(Locale.ROOT);
                        if (var13.contains(_str_29a28e(43, -2010734433)) || var13.contains(_str_29a28e(44, 721213157))) {
                           var80 = -20751927 + 20753931;
                        } else if (var13.startsWith(_str_29a28e(45, -726330145)) || var13.startsWith(_str_29a28e(46, 1988326482))) {
                           var80 = (83499662 ^ -83499665) + ((83499662 & -83499665) << 1);
                        } else if (var13.startsWith(_str_29a28e(47, 391933431))) {
                           var80 = 1180244196 ^ -1180244198;
                        } else if (var13.contains(_str_29a28e(48, -1324125931)) || var13.equals(_str_29a28e(49, 1407921116))) {
                           var80 = (94236945 ^ -94234940) + ((94236945 & -94234940) << 1);
                        }

                        var8.add(
                           new SqlMigration.Column(
                              var73.getString(_str_29a28e(38, 1732850360)),
                              var80,
                              var73.getInt(_str_29a28e(50, -39714948)),
                              var73.getInt(_str_29a28e(51, -1636183444)),
                              ((var73.getInt(_str_29a28e(52, 942718814)) != 0
                                 ? (155169274 ^ -155169273) + ((155169274 & -155169273) << 1)
                                 : (239527204 ^ -239527204) + ((239527204 & -239527204) << 1)) != 0),
                              _str_29a28e(53, -636910550).equalsIgnoreCase(var73.getString(_str_29a28e(54, 1153940432))),
                              var73.getString(_str_29a28e(55, -425738499)),
                              (String)var66.get(var73.getString(_str_29a28e(38, 1732850360)))
                           )
                        );
                     }
                  }

                  LinkedHashMap var74 = new LinkedHashMap();
                  HashMap var81 = new HashMap();

                  try (ResultSet var85 = var3.getIndexInfo(
                        null, var6, var7, ((-727076048 ^ -727076048) != 0), (((138997393 ^ -138997393) + ((138997393 & -138997393) << 1)) != 0)
                     )) {
                     while (var85.next()) {
                        String var14 = var85.getString(_str_29a28e(56, -2024347367));
                        String var15 = var85.getString(_str_29a28e(38, 1732850360));
                        if (var14 != null && var15 != null) {
                           ((TreeMap)var74.computeIfAbsent(var14, _jvm_bridge_77())).put(var85.getShort(_str_29a28e(57, 556743445)), var15);
                           var81.put(
                              var14,
                              Boolean.valueOf(
                                 ((!var85.getBoolean(_str_29a28e(58, -1008345538))
                                    ? (18318370 ^ -18318369) + ((18318370 & -18318369) << 1)
                                    : 1520101872 ^ 1520101872) != 0)
                              )
                           );
                        }
                     }
                  }

                  ArrayList var86 = new ArrayList();

                  for (Entry var93 : var74.entrySet()) {
                     List var16 = List.copyOf(((TreeMap)var93.getValue()).values());
                     boolean var17 = (Boolean)var81.get(var93.getKey());
                     if (!var17 || !var16.equals(var9)) {
                        var86.add(new SqlMigration.Index((String)var93.getKey(), var16, var17));
                     }
                  }

                  var4.add(new SqlMigration.Table(var6, var7, var8, var9, var86));
               }
            }
         }

         for (SqlMigration.Table var59 : var4) {
            ArrayList var60 = new ArrayList();
            int var62 = (259045546 ^ -259045546) + ((259045546 & -259045546) << 1);
            HashSet var64 = new HashSet(_jvm_bridge_78(var59));

            for (SqlMigration.Index var75 : _jvm_bridge_79(var59)) {
               var64.addAll(_jvm_bridge_80(var75));
            }

            for (SqlMigration.Column var76 : _jvm_bridge_81(var59)) {
               int var82 = _jvm_bridge_82(var76)
                     && _jvm_bridge_83(var59).size() == (-45832368 ^ -45832367)
                     && _jvm_bridge_84(var59).contains(_jvm_bridge_85(var76))
                  ? -258163978 + 258163979
                  : -1625716647 ^ -1625716647;
               String var87 = _jvm_bridge_87(var76, var2, var64.contains(_jvm_bridge_86(var76)));
               if (var82 != 0) {
                  var87 = var2 ? _str_29a28e(59, 1841194951) : _str_29a28e(60, 242535101);
                  var62 = !var2 ? -34710106 + 34710107 : (195171035 ^ -195171035) + ((195171035 & -195171035) << 1);
               }

               String var90 = var82 != 0 ? "" : _jvm_bridge_89(_jvm_bridge_88(var76), var2, ((-189192779 + 189192779) != 0));
               String var94 = _jvm_bridge_90(var76) == null ? "" : _jvm_bridge_92(_jvm_bridge_91(var76), var2, ((-268358351 + 268358352) != 0));
               String var10001 = _jvm_bridge_94(_jvm_bridge_93(var76));
               String var25 = _jvm_bridge_95(var76) ? "" : _str_29a28e(61, -1471343913);
               String var23 = var10001;
               var60.add(var23 + _str_29a28e(62, 1243370176) + var87 + var25 + var90 + var94);
            }

            if (var62 == 0 && !_jvm_bridge_96(var59).isEmpty()) {
               String var102 = String.join(_str_29a28e(63, -187484383), _jvm_bridge_97(var59).stream().map(_jvm_bridge_98()).toList());
               var60.add(_str_29a28e(64, -1767139719) + var102 + _str_29a28e(65, 929132549));
            }

            try (Statement var69 = var1.createStatement()) {
               String var120 = _jvm_bridge_100(_jvm_bridge_99(var59));
               String var24 = String.join(_str_29a28e(63, -187484383), var60);
               String var103 = var120;
               var69.execute(_str_29a28e(3, -1043102247) + var103 + _str_29a28e(66, -784732142) + var24 + _str_29a28e(65, 929132549));
               var103 = _jvm_bridge_102(_jvm_bridge_101(var59));

               try (ResultSet var77 = var69.executeQuery(_str_29a28e(67, 1945198715) + var103)) {
                  if (var77.next() && var77.getLong(-84689722 + 84689723) != 0L) {
                     var103 = _jvm_bridge_103(var59);
                     throw new SQLException(_str_29a28e(68, 499726375) + var103 + _str_29a28e(69, -1081604613));
                  }
               }
            }

            for (SqlMigration.Index var78 : _jvm_bridge_104(var59)) {
               String var10000 = _jvm_bridge_105(var59);
               String var112 = _jvm_bridge_106(var78);
               String var105 = var10000;
               var105 = _jvm_bridge_107((var105 + _str_29a28e(7, 1223814380) + var112).getBytes(StandardCharsets.UTF_8))
                  .substring(-17687156 + 17687156, (36875886 ^ -36875862) + ((36875886 & -36875862) << 1));
               String var83 = _str_29a28e(70, 1482684602) + var105;
               var10000 = _jvm_bridge_108(var78) ? _str_29a28e(71, -99165786) : "";
               String var121 = _jvm_bridge_109(var83);
               String var10002 = _jvm_bridge_111(_jvm_bridge_110(var59));
               String var26 = String.join(_str_29a28e(63, -187484383), _jvm_bridge_112(var78).stream().map(_jvm_bridge_113()).toList());
               String var116 = var10002;
               var112 = var121;
               var105 = var10000;
               String var88 = _str_29a28e(72, 1693417677)
                  + var105
                  + _str_29a28e(73, 111494157)
                  + var112
                  + _str_29a28e(74, -1484935211)
                  + var116
                  + _str_29a28e(66, -784732142)
                  + var26
                  + _str_29a28e(65, 929132549);

               try (Statement var91 = var1.createStatement()) {
                  var91.execute(var88);
               } catch (SQLException var43) {
                  var10002 = _jvm_bridge_114(var59);
                  var116 = String.valueOf(_jvm_bridge_116(var78));
                  var112 = _jvm_bridge_115(var78);
                  var105 = var10002;
                  throw new SQLException(
                     _str_29a28e(75, 1093970323) + var105 + _str_29a28e(76, -485662441) + var112 + _str_29a28e(76, -485662441) + var116, var43
                  );
               }
            }
         }

         var1.setAutoCommit(((-25250102 + 25250102) != 0));
         long var58 = 0L;

         for (SqlMigration.Table var63 : var4) {
            String var65 = String.join(_str_29a28e(63, -187484383), _jvm_bridge_117(var63).stream().map(_jvm_bridge_118()).toList());
            String var115 = _jvm_bridge_120(_jvm_bridge_119(var63));
            String var71 = _str_29a28e(77, -1915004206) + var65 + _str_29a28e(78, 798218738) + var115;
            String var118 = String.join(_str_29a28e(63, -187484383), Collections.nCopies(_jvm_bridge_123(var63).size(), _str_29a28e(79, -932550528)));
            String var110 = _jvm_bridge_122(_jvm_bridge_121(var63));
            String var79 = _str_29a28e(10, 895390421)
               + var110
               + _str_29a28e(66, -784732142)
               + var65
               + _str_29a28e(80, 1780720677)
               + var118
               + _str_29a28e(65, 929132549);
            long var84 = 0L;
            byte[] var92 = new byte[(45216030 ^ -45215998) + ((45216030 & -45215998) << 1)];

            try (
               Statement var95 = var0.createStatement();
               ResultSet var97 = var95.executeQuery(var71);
               PreparedStatement var98 = var1.prepareStatement(var79);
            ) {
               while (var97.next()) {
                  for (int var18 = (19175580 ^ -19175580) + ((19175580 & -19175580) << 1); var18 < _jvm_bridge_124(var63).size(); var18++) {
                     SqlMigration.Column var19 = (SqlMigration.Column)_jvm_bridge_125(var63).get(var18);
                     Object var20 = _jvm_bridge_126(var97, var18 + (-1907450753 ^ -1907450754), var19);
                     if (var20 == null) {
                        var98.setNull(var18 + (-368551822 ^ -368551821), _jvm_bridge_127(var19));
                     } else if (var20 instanceof byte[] var21) {
                        var98.setBytes(var18 + (80905717 ^ -80905716) + ((80905717 & -80905716) << 1), var21);
                     } else if (var20 instanceof Timestamp var22) {
                        var98.setString(var18 + -68906549 + 68906550, var22.toString());
                     } else {
                        var98.setObject(var18 + -48722819 + 48722820, var20);
                     }
                  }

                  var98.executeUpdate();
                  _jvm_bridge_130(var92, _jvm_bridge_129(var97, _jvm_bridge_128(var63)));
                  var84++;
               }
            }

            long var96 = 0L;
            byte[] var99 = new byte[(157267356 ^ -157267324) + ((157267356 & -157267324) << 1)];

            try (
               Statement var100 = var1.createStatement();
               ResultSet var101 = var100.executeQuery(var71);
            ) {
               while (var101.next()) {
                  _jvm_bridge_133(var99, _jvm_bridge_132(var101, _jvm_bridge_131(var63)));
                  var96++;
               }
            }

            if (var96 != var84 || !Arrays.equals(var92, var99)) {
               var110 = _jvm_bridge_134(var63);
               throw new SQLException(_str_29a28e(81, 351936279) + var110 + _str_29a28e(82, -1229905928));
            }

            var58 += var84;
         }

         return var58;
      }
   }

   private static String _native_api_43(SqlMigration.Column var0, boolean var1, boolean var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.StackOverflowError
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.VarExprent.toJava(VarExprent.java:120)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1153)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:902)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:154)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:110)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:185)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:166)
      //
      // Bytecode:
      // 000: ldc_w 9271
      // 003: ldc_w 9272
      // 006: imul
      // 007: ldc_w 1
      // 00a: iand
      // 00b: ifeq 014
      // 00e: ldc_w -769542318
      // 011: goto 017
      // 014: ldc_w -1642473293
      // 017: lookupswitch 25 2 -1642473293 29 -769542318 27
      // 030: aconst_null
      // 031: athrow
      // 032: aconst_null
      // 033: athrow
      // 034: aload 0
      // 035: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_135 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 038: lookupswitch 1838 23 -15 1458 -9 1458 -7 196 -6 230 -5 366 -4 1002 -3 582 -2 582 1 1458 2 430 3 430 4 262 5 230 6 398 7 398 8 398 12 1458 16 196 91 1218 92 1250 93 1354 2004 1002 2014 1354
      // 0fc: ldc_w 83
      // 0ff: ldc_w 1351209531
      // 102: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 105: ldc_w -758041059
      // 108: lookupswitch 20 1 -758041059 1851
      // 11c: aconst_null
      // 11d: athrow
      // 11e: ldc_w 84
      // 121: ldc_w -246971077
      // 124: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 127: ldc_w -6132974
      // 12a: lookupswitch 18 1 -6132974 1817
      // 13c: aconst_null
      // 13d: athrow
      // 13e: iload 1
      // 13f: ifeq 148
      // 142: ldc_w 462323006
      // 145: goto 14b
      // 148: ldc_w 1599742393
      // 14b: lookupswitch 25 2 462323006 27 1599742393 59
      // 164: aconst_null
      // 165: athrow
      // 166: ldc_w 85
      // 169: ldc_w -1826577144
      // 16c: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 16f: ldc_w -1570717300
      // 172: lookupswitch 18 1 -1570717300 1745
      // 184: aconst_null
      // 185: athrow
      // 186: ldc_w 84
      // 189: ldc_w -246971077
      // 18c: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 18f: ldc_w 1983587825
      // 192: lookupswitch 18 1 1983587825 1713
      // 1a4: aconst_null
      // 1a5: athrow
      // 1a6: ldc_w 85
      // 1a9: ldc_w -1826577144
      // 1ac: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 1af: ldc_w 546102239
      // 1b2: lookupswitch 18 1 546102239 1681
      // 1c4: aconst_null
      // 1c5: athrow
      // 1c6: ldc_w 86
      // 1c9: ldc_w 1037517039
      // 1cc: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 1cf: ldc_w -353404632
      // 1d2: lookupswitch 18 1 -353404632 1649
      // 1e4: aconst_null
      // 1e5: athrow
      // 1e6: ldc_w -87412805
      // 1e9: ldc_w 87412806
      // 1ec: iadd
      // 1ed: ldc_w 19335920
      // 1f0: ldc_w -19335855
      // 1f3: ixor
      // 1f4: ldc_w 19335920
      // 1f7: ldc_w -19335855
      // 1fa: iand
      // 1fb: ldc_w 1
      // 1fe: ishl
      // 1ff: iadd
      // 200: aload 0
      // 201: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_136 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 204: invokestatic java/lang/Math.min (II)I
      // 207: invokestatic java/lang/Math.max (II)I
      // 20a: ldc_w -64496908
      // 20d: ldc_w 64496908
      // 210: iadd
      // 211: ldc_w 37881063
      // 214: ldc_w -37881033
      // 217: ixor
      // 218: ldc_w 37881063
      // 21b: ldc_w -37881033
      // 21e: iand
      // 21f: ldc_w 1
      // 222: ishl
      // 223: iadd
      // 224: aload 0
      // 225: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_137 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 228: invokestatic java/lang/Math.min (II)I
      // 22b: invokestatic java/lang/Math.max (II)I
      // 22e: istore 4
      // 230: istore 3
      // 231: new java/lang/StringBuilder
      // 234: dup
      // 235: invokespecial java/lang/StringBuilder.<init> ()V
      // 238: ldc_w 87
      // 23b: ldc_w -542132623
      // 23e: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 241: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 244: iload 3
      // 245: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 248: ldc_w 63
      // 24b: ldc_w -187484383
      // 24e: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 251: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 254: iload 4
      // 256: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 259: ldc_w 65
      // 25c: ldc_w 929132549
      // 25f: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 262: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 265: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 268: ldc_w -1023219834
      // 26b: lookupswitch 17 1 -1023219834 1496
      // 27c: aconst_null
      // 27d: athrow
      // 27e: iload 1
      // 27f: ifeq 288
      // 282: ldc_w 1809813250
      // 285: goto 28b
      // 288: ldc_w -469727018
      // 28b: lookupswitch 25 2 -469727018 191 1809813250 27
      // 2a4: aconst_null
      // 2a5: athrow
      // 2a6: aload 0
      // 2a7: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_138 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 2aa: ifle 2b3
      // 2ad: ldc_w 1122906495
      // 2b0: goto 2b6
      // 2b3: ldc_w -958601615
      // 2b6: lookupswitch 26 2 -958601615 148 1122906495 28
      // 2d0: aconst_null
      // 2d1: athrow
      // 2d2: aload 0
      // 2d3: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_139 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 2d6: ldc_w -646248137
      // 2d9: ldc_w -646236472
      // 2dc: ixor
      // 2dd: if_icmpgt 2e6
      // 2e0: ldc_w -976769193
      // 2e3: goto 2e9
      // 2e6: ldc_w -1884196439
      // 2e9: lookupswitch 27 2 -1884196439 97 -976769193 29
      // 304: aconst_null
      // 305: athrow
      // 306: aload 0
      // 307: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_140 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 30a: istore 3
      // 30b: new java/lang/StringBuilder
      // 30e: dup
      // 30f: invokespecial java/lang/StringBuilder.<init> ()V
      // 312: ldc_w 88
      // 315: ldc_w 2019962685
      // 318: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 31b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 31e: iload 3
      // 31f: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 322: ldc_w 65
      // 325: ldc_w 929132549
      // 328: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 32b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 32e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 331: ldc_w 1843866122
      // 334: lookupswitch 20 1 1843866122 1295
      // 348: aconst_null
      // 349: athrow
      // 34a: iload 1
      // 34b: ifeq 354
      // 34e: ldc_w 931356786
      // 351: goto 357
      // 354: ldc_w -1248555574
      // 357: lookupswitch 25 2 -1248555574 99 931356786 27
      // 370: aconst_null
      // 371: athrow
      // 372: iload 2
      // 373: ifeq 37c
      // 376: ldc_w -301197675
      // 379: goto 37f
      // 37c: ldc_w 594230084
      // 37f: lookupswitch 25 2 -301197675 27 594230084 59
      // 398: aconst_null
      // 399: athrow
      // 39a: ldc_w 89
      // 39d: ldc_w 440286904
      // 3a0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 3a3: ldc_w -1710121849
      // 3a6: lookupswitch 18 1 -1710121849 1181
      // 3b8: aconst_null
      // 3b9: athrow
      // 3ba: iload 1
      // 3bb: ifeq 3c4
      // 3be: ldc_w 1039635669
      // 3c1: goto 3c7
      // 3c4: ldc_w 1343538485
      // 3c7: lookupswitch 25 2 1039635669 27 1343538485 59
      // 3e0: aconst_null
      // 3e1: athrow
      // 3e2: ldc_w 90
      // 3e5: ldc_w -2064353190
      // 3e8: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 3eb: ldc_w 2116514575
      // 3ee: lookupswitch 18 1 2116514575 1109
      // 400: aconst_null
      // 401: athrow
      // 402: ldc_w 43
      // 405: ldc_w -2010734433
      // 408: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 40b: ldc_w 949327589
      // 40e: lookupswitch 18 1 949327589 1077
      // 420: aconst_null
      // 421: athrow
      // 422: iload 1
      // 423: ifeq 42c
      // 426: ldc_w 1534721822
      // 429: goto 42f
      // 42c: ldc_w -1209404504
      // 42f: lookupswitch 25 2 -1209404504 99 1534721822 27
      // 448: aconst_null
      // 449: athrow
      // 44a: iload 2
      // 44b: ifeq 454
      // 44e: ldc_w -838918493
      // 451: goto 457
      // 454: ldc_w -1290442866
      // 457: lookupswitch 25 2 -1290442866 59 -838918493 27
      // 470: aconst_null
      // 471: athrow
      // 472: ldc_w 89
      // 475: ldc_w 440286904
      // 478: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 47b: ldc_w 561977366
      // 47e: lookupswitch 18 1 561977366 965
      // 490: aconst_null
      // 491: athrow
      // 492: iload 1
      // 493: ifeq 49c
      // 496: ldc_w 398949992
      // 499: goto 49f
      // 49c: ldc_w 154049287
      // 49f: lookupswitch 25 2 154049287 59 398949992 27
      // 4b8: aconst_null
      // 4b9: athrow
      // 4ba: ldc_w 90
      // 4bd: ldc_w -2064353190
      // 4c0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 4c3: ldc_w 1873239828
      // 4c6: lookupswitch 18 1 1873239828 893
      // 4d8: aconst_null
      // 4d9: athrow
      // 4da: ldc_w 43
      // 4dd: ldc_w -2010734433
      // 4e0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 4e3: ldc_w -1411022935
      // 4e6: lookupswitch 18 1 -1411022935 861
      // 4f8: aconst_null
      // 4f9: athrow
      // 4fa: ldc_w 91
      // 4fd: ldc_w 651014860
      // 500: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 503: ldc_w 837617360
      // 506: lookupswitch 18 1 837617360 829
      // 518: aconst_null
      // 519: athrow
      // 51a: iload 1
      // 51b: ifeq 524
      // 51e: ldc_w -284687685
      // 521: goto 527
      // 524: ldc_w 961901611
      // 527: lookupswitch 25 2 -284687685 27 961901611 59
      // 540: aconst_null
      // 541: athrow
      // 542: ldc_w 92
      // 545: ldc_w -1063569002
      // 548: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 54b: ldc_w 1072443211
      // 54e: lookupswitch 18 1 1072443211 757
      // 560: aconst_null
      // 561: athrow
      // 562: ldc_w 93
      // 565: ldc_w 1632871827
      // 568: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 56b: ldc_w -1523918202
      // 56e: lookupswitch 18 1 -1523918202 725
      // 580: aconst_null
      // 581: athrow
      // 582: iload 1
      // 583: ifeq 58c
      // 586: ldc_w -2085397555
      // 589: goto 58f
      // 58c: ldc_w 1848412305
      // 58f: lookupswitch 25 2 -2085397555 27 1848412305 59
      // 5a8: aconst_null
      // 5a9: athrow
      // 5aa: ldc_w 94
      // 5ad: ldc_w 53144588
      // 5b0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 5b3: ldc_w -153746978
      // 5b6: lookupswitch 18 1 -153746978 653
      // 5c8: aconst_null
      // 5c9: athrow
      // 5ca: ldc_w 95
      // 5cd: ldc_w -1377614538
      // 5d0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 5d3: ldc_w -1245996227
      // 5d6: lookupswitch 18 1 -1245996227 621
      // 5e8: aconst_null
      // 5e9: athrow
      // 5ea: iload 1
      // 5eb: ifeq 5f4
      // 5ee: ldc_w 1172462630
      // 5f1: goto 5f7
      // 5f4: ldc_w -1258881686
      // 5f7: lookupswitch 25 2 -1258881686 191 1172462630 27
      // 610: aconst_null
      // 611: athrow
      // 612: aload 0
      // 613: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_141 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 616: ifle 61f
      // 619: ldc_w 748512353
      // 61c: goto 622
      // 61f: ldc_w -1575197547
      // 622: lookupswitch 26 2 -1575197547 148 748512353 28
      // 63c: aconst_null
      // 63d: athrow
      // 63e: aload 0
      // 63f: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_142 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 642: ldc_w -68951779
      // 645: ldc_w 68968162
      // 648: iadd
      // 649: if_icmpgt 652
      // 64c: ldc_w 1460642028
      // 64f: goto 655
      // 652: ldc_w 1063983207
      // 655: lookupswitch 27 2 1063983207 97 1460642028 29
      // 670: aconst_null
      // 671: athrow
      // 672: aload 0
      // 673: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_143 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 676: istore 3
      // 677: new java/lang/StringBuilder
      // 67a: dup
      // 67b: invokespecial java/lang/StringBuilder.<init> ()V
      // 67e: ldc_w 96
      // 681: ldc_w 1337550773
      // 684: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 687: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 68a: iload 3
      // 68b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 68e: ldc_w 65
      // 691: ldc_w 929132549
      // 694: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 697: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 69a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 69d: ldc_w 835932375
      // 6a0: lookupswitch 20 1 835932375 419
      // 6b4: aconst_null
      // 6b5: athrow
      // 6b6: iload 2
      // 6b7: ifeq 6c0
      // 6ba: ldc_w 1702111140
      // 6bd: goto 6c3
      // 6c0: ldc_w -1417906632
      // 6c3: lookupswitch 25 2 -1417906632 59 1702111140 27
      // 6dc: aconst_null
      // 6dd: athrow
      // 6de: ldc_w 97
      // 6e1: ldc_w -395157420
      // 6e4: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 6e7: ldc_w -708716032
      // 6ea: lookupswitch 18 1 -708716032 345
      // 6fc: aconst_null
      // 6fd: athrow
      // 6fe: iload 1
      // 6ff: ifeq 708
      // 702: ldc_w 1357314787
      // 705: goto 70b
      // 708: ldc_w -1430094193
      // 70b: lookupswitch 25 2 -1430094193 59 1357314787 27
      // 724: aconst_null
      // 725: athrow
      // 726: ldc_w 98
      // 729: ldc_w -1974958248
      // 72c: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 72f: ldc_w 2016240166
      // 732: lookupswitch 18 1 2016240166 273
      // 744: aconst_null
      // 745: athrow
      // 746: ldc_w 49
      // 749: ldc_w 1407921116
      // 74c: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 74f: ldc_w -778136392
      // 752: lookupswitch 18 1 -778136392 241
      // 764: aconst_null
      // 765: athrow
      // 766: iload 2
      // 767: ifeq 770
      // 76a: ldc_w -1485778406
      // 76d: goto 773
      // 770: ldc_w 1560811212
      // 773: lookupswitch 25 2 -1485778406 27 1560811212 127
      // 78c: aconst_null
      // 78d: athrow
      // 78e: ldc_w 42954227
      // 791: ldc_w -42954226
      // 794: ixor
      // 795: ldc_w 42954227
      // 798: ldc_w -42954226
      // 79b: iand
      // 79c: ldc_w 1
      // 79f: ishl
      // 7a0: iadd
      // 7a1: ldc_w -213195856
      // 7a4: ldc_w 213196047
      // 7a7: iadd
      // 7a8: aload 0
      // 7a9: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._jvm_bridge_144 (Lt/me/bruhstudio/bruhfunclan/storage/SqlMigration$Column;)I
      // 7ac: invokestatic java/lang/Math.min (II)I
      // 7af: invokestatic java/lang/Math.max (II)I
      // 7b2: istore 3
      // 7b3: new java/lang/StringBuilder
      // 7b6: dup
      // 7b7: invokespecial java/lang/StringBuilder.<init> ()V
      // 7ba: ldc_w 96
      // 7bd: ldc_w 1337550773
      // 7c0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 7c3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7c6: iload 3
      // 7c7: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 7ca: ldc_w 65
      // 7cd: ldc_w 929132549
      // 7d0: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 7d3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7d6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7d9: ldc_w 1218381934
      // 7dc: lookupswitch 20 1 1218381934 103
      // 7f0: aconst_null
      // 7f1: athrow
      // 7f2: iload 1
      // 7f3: ifeq 7fc
      // 7f6: ldc_w 1831909011
      // 7f9: goto 7ff
      // 7fc: ldc_w -1678192576
      // 7ff: lookupswitch 25 2 -1678192576 59 1831909011 27
      // 818: aconst_null
      // 819: athrow
      // 81a: ldc_w 98
      // 81d: ldc_w -1974958248
      // 820: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 823: ldc_w 331475920
      // 826: lookupswitch 18 1 331475920 29
      // 838: aconst_null
      // 839: athrow
      // 83a: ldc_w 49
      // 83d: ldc_w 1407921116
      // 840: invokestatic t/me/bruhstudio/bruhfunclan/storage/SqlMigration._str_29a28e (II)Ljava/lang/String;
      // 843: areturn
   }

   private static String _native_api_44(String var0, boolean var1, boolean var2) {
      switch ((5038 * 5039 & 1) != 0 ? -630216933 : -1447801556) {
         case -1447801556:
            switch (var0 != null ? -1376038974 : 1459414331) {
               case -1376038974:
                  switch (var0.isBlank() ? 87590139 : 1335320290) {
                     case 87590139:
                        break;
                     case 1335320290:
                        String var3 = var0.trim();

                        while (true) {
                           switch (var3.startsWith(_str_29a28e(66, -784732142)) ? -171473053 : 207384025) {
                              case -171473053:
                                 switch (var3.endsWith(_str_29a28e(65, 929132549)) ? -1504248512 : 1915499067) {
                                    case -1504248512:
                                       var3 = var3.substring(-1311175242 ^ -1311175241, var3.length() - (-32782098 + 32782099)).trim();
                                       switch (707561653) {
                                          case 707561653:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1915499067:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 207384025:
                                 boolean var4 = var3.matches(_str_29a28e(99, 872523333));
                                 switch (var2 ? -117087150 : 846799661) {
                                    case -117087150:
                                       switch (!var4 ? 666412326 : 1418570306) {
                                          case 666412326:
                                             throw new SQLException(_str_29a28e(100, -690013632));
                                          case 1418570306:
                                             return switch (var1 ? 1999964169 : -368744449) {
                                                case -368744449 -> "";
                                                case 1999964169 -> {
                                                   yield _str_29a28e(101, 1889047135) + var3;
                                                   switch (1588102100) {
                                                      case 1588102100:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                default -> throw null;
                                             };
                                          default:
                                             throw null;
                                       }
                                    case 846799661:
                                       switch (var4 ? 900348163 : -85024184) {
                                          case -85024184:
                                             switch (var3.matches(_str_29a28e(104, 1576961211)) ? 314518368 : -1210146313) {
                                                case -1210146313:
                                                   switch (!var3.matches(_str_29a28e(105, -4944320)) ? 86115211 : 1660105835) {
                                                      case 86115211:
                                                         switch (var3.matches(_str_29a28e(106, -1718816905)) ? 1299960848 : 1657957574) {
                                                            case 1299960848:
                                                               break;
                                                            case 1657957574:
                                                               switch (var3.matches(_str_29a28e(107, 979102567)) ? -239352918 : -673172785) {
                                                                  case -673172785:
                                                                     switch (var3.matches(_str_29a28e(108, -1542161538)) ? -769329665 : 758105847) {
                                                                        case -769329665:
                                                                           String var8 = var3.substring(
                                                                                 (99665810 ^ -99665809) + ((99665810 & -99665809) << 1),
                                                                                 var3.length() - ((123369787 ^ -123369786) + ((123369787 & -123369786) << 1))
                                                                              )
                                                                              .replace(_str_29a28e(109, 1189781639), _str_29a28e(110, -526158617))
                                                                              .replace(_str_29a28e(19, -1519680525), _str_29a28e(20, 1193387665));
                                                                           return _str_29a28e(111, -2122700410) + var8 + _str_29a28e(19, -1519680525);
                                                                        case 758105847:
                                                                           switch (var3.matches(_str_29a28e(112, 590493278)) ? -902665240 : -1690814726) {
                                                                              case -1690814726:
                                                                                 throw new SQLException(_str_29a28e(113, -855103950));
                                                                              case -902665240:
                                                                                 String var7 = switch (var1 ? 1402343140 : 1531475351) {
                                                                                    case 1402343140 -> {
                                                                                       yield _str_29a28e(66, -784732142) + var3 + _str_29a28e(65, 929132549);
                                                                                       switch (666016095) {
                                                                                          case 666016095:
                                                                                          default:
                                                                                             throw null;
                                                                                       }
                                                                                    }
                                                                                    case 1531475351 -> var3;
                                                                                    default -> throw null;
                                                                                 };
                                                                                 return _str_29a28e(103, -1289394666) + var7;
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case -239352918:
                                                                     return _str_29a28e(103, -1289394666) + var3;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1660105835:
                                                         return _str_29a28e(103, -1289394666) + var3;
                                                      default:
                                                         throw null;
                                                   }
                                                case 314518368:
                                                   String var6 = switch (var1 ? -1741152296 : 775898752) {
                                                      case -1741152296 -> {
                                                         yield _str_29a28e(66, -784732142) + var3 + _str_29a28e(65, 929132549);
                                                         switch (-480930457) {
                                                            case -480930457:
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      case 775898752 -> var3;
                                                      default -> throw null;
                                                   };
                                                   return _str_29a28e(103, -1289394666) + var6;
                                                default:
                                                   throw null;
                                             }
                                          case 900348163:
                                             String var5 = switch (var1 ? -1460663411 : 1027957894) {
                                                case -1460663411 -> {
                                                   yield var3;
                                                   switch (704217486) {
                                                      case 704217486:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case 1027957894 -> _str_29a28e(102, 292488235);
                                                default -> throw null;
                                             };
                                             return _str_29a28e(103, -1289394666) + var5;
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
               case 1459414331:
                  return "";
               default:
                  throw null;
            }
         case -630216933:
            throw null;
         default:
            throw null;
      }
   }

   private static Object _native_api_45(ResultSet var0, int var1, SqlMigration.Column var2) {
      if ((4877 * 4878 & 1) != 0) {
         throw null;
      } else if (var0.getObject(var1) == null) {
         return null;
      } else {
         return switch (_jvm_bridge_145(var2)) {
            case -16, -1, 2005, 2011 -> {
               String var11 = var0.getString(var1);
               yield var11;
            }
            case -7, 16 -> {
               Boolean var10 = var0.getBoolean(var1);
               yield var10;
            }
            case -4, -3, -2, 2004 -> {
               byte[] var9 = var0.getBytes(var1);
               yield var9;
            }
            case 6, 7, 8 -> {
               Double var8 = var0.getDouble(var1);
               yield var8;
            }
            case 93, 2014 -> {
               Timestamp var7;
               try {
                  var7 = Timestamp.valueOf(
                     var0.getString(var1).replace((char)(-182329124 + 182329208), (char)((161239055 ^ -161239023) + ((161239055 & -161239023) << 1)))
                  );
               } catch (IllegalArgumentException var5) {
                  var7 = var0.getTimestamp(var1);
                  yield var7;
               }

               yield var7;
            }
            default -> {
               Object var3 = var0.getObject(var1);
               yield var3;
            }
         };
      }
   }

   private static byte[] _native_api_46(ResultSet var0, List<SqlMigration.Column> var1) {
      if ((65 * 66 & 1) != 0) {
         throw null;
      } else {
         try {
            MessageDigest var2 = MessageDigest.getInstance(
               new String(
                  new char[]{
                     (char)('뀶' ^ '끥'),
                     (char)(17595 ^ 17651),
                     (char)('\uef15' ^ '\uef54'),
                     (char)(13382 ^ 13419),
                     (char)(6832 ^ 6786),
                     (char)('钀' ^ '钵'),
                     (char)(17767 ^ 17745)
                  }
               )
            );

            for (int var3 = (147018716 ^ -147018716) + ((147018716 & -147018716) << 1); var3 < var1.size(); var3++) {
               SqlMigration.Column var4 = (SqlMigration.Column)var1.get(var3);
               Object var5 = _jvm_bridge_146(var0, var3 + (198599169 ^ -198599168) + ((198599169 & -198599168) << 1), var4);
               if (var5 == null) {
                  var2.update((byte)(1028220506 ^ 1028220506));
               } else {
                  var2.update((byte)(-68696004 + 68696005));
                  byte[] var6;
                  if (var5 instanceof byte[] var7) {
                     var6 = var7;
                  } else if (!(var5 instanceof Number)
                     || _jvm_bridge_147(var4) != (984215038 ^ 984215032)
                        && _jvm_bridge_148(var4) != (-1647117350 ^ -1647117358)
                        && _jvm_bridge_149(var4) != (75856758 ^ -75856751) + ((75856758 & -75856751) << 1)) {
                     if (var5 instanceof Number) {
                        var6 = var0.getBigDecimal(var3 + (768570354 ^ 768570355)).stripTrailingZeros().toPlainString().getBytes(StandardCharsets.UTF_8);
                     } else {
                        var6 = var5.toString().getBytes(StandardCharsets.UTF_8);
                     }
                  } else {
                     var6 = ByteBuffer.allocate(-238699680 ^ -238699672)
                        .putLong(Double.doubleToLongBits(var0.getDouble(var3 + -169077743 + 169077744)))
                        .array();
                  }

                  var2.update(ByteBuffer.allocate((259527603 ^ -259527599) + ((259527603 & -259527599) << 1)).putInt(var6.length).array());
                  var2.update(var6);
               }
            }

            return var2.digest();
         } catch (NoSuchAlgorithmException var8) {
            throw new AssertionError(var8);
         }
      }
   }

   private static void _native_api_47(byte[] var0, byte[] var1) {
      switch ((4050 * 4051 & 1) != 0 ? -1811004710 : 1328064810) {
         case -1811004710:
            throw null;
         case 1328064810:
            int var2 = (233375832 ^ -233375832) + ((233375832 & -233375832) << 1);
            int var3 = (81385500 ^ -81385500) + ((81385500 & -81385500) << 1);

            while (true) {
               switch (var3 < var0.length ? -164567027 : -382355695) {
                  case -382355695:
                     return;
                  case -164567027:
                     int var4 = (var0[var3] & (-1741278712 ^ -1741278473)) + (var1[var3] & -59096771 + 59097026) + var2;
                     var0[var3] = (byte)var4;
                     var2 = var4 >>> (132225172 ^ -132225164) + ((132225172 & -132225164) << 1);
                     var3++;
                     switch (-1572181555) {
                        case -1572181555:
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

   private static String _native_api_48(SqlMigration.Column var0) {
      switch ((5754 * 5755 & 1) != 0 ? -166674800 : 207348849) {
         case -166674800:
            throw null;
         case 207348849:
            return _jvm_bridge_151(_jvm_bridge_150(var0));
         default:
            throw null;
      }
   }

   private static TreeMap _native_api_49(String var0) {
      switch ((7066 * 7067 & 1) != 0 ? -456931647 : -536810958) {
         case -536810958:
            return new TreeMap();
         case -456931647:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_50() {
      return var0 -> _native_api_49(var0);
   }

   private static Function _jvm_bridge_51() {
      return SqlMigration::quote;
   }

   private static Function _jvm_bridge_52() {
      return SqlMigration::quote;
   }

   private static Function _jvm_bridge_53() {
      return var0 -> _native_api_48(var0);
   }

   private static void _jvm_bridge_54(File var0, File var1, String var2, String var3) {
      registerH2(var0, var1, var2, var3);
   }

   private static Map _jvm_bridge_55() {
      return _f_6d5585();
   }

   private static Path _jvm_bridge_56(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static Map _jvm_bridge_57() {
      return _f_b196cb();
   }

   private static File _jvm_bridge_58(SqlMigration.H2Source var0) {
      return var0.file();
   }

   private static boolean _jvm_bridge_59(SqlSettings var0) {
      return var0.mysql();
   }

   private static boolean _jvm_bridge_60(SqlSettings var0) {
      return var0.mysql();
   }

   private static Object _jvm_bridge_61() {
      return _f_162a10();
   }

   private static SqlDialect _jvm_bridge_62(SqlSettings var0, File var1) {
      return SqlStorage.dialect(var0, var1);
   }

   private static Connection _jvm_bridge_63(SqlDialect var0, Connection var1) {
      return var0.wrap(var1);
   }

   private static String _jvm_bridge_64(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_65(byte[] var0) {
      return hex(var0);
   }

   private static String _jvm_bridge_66(byte[] var0) {
      return hex(var0);
   }

   private static boolean _jvm_bridge_67(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static Path _jvm_bridge_68(SqlSettings var0) {
      return var0.root();
   }

   private static Connection _jvm_bridge_69(String var0, String var1) {
      return driver(var0, var1);
   }

   private static String _jvm_bridge_70(byte[] var0) {
      return hex(var0);
   }

   private static String _jvm_bridge_71(SqlMigration.H2Source var0) {
      return var0.username();
   }

   private static String _jvm_bridge_72(SqlMigration.H2Source var0) {
      return var0.password();
   }

   private static Connection _jvm_bridge_73(String var0, String var1, Properties var2) {
      return driver(var0, var1, var2);
   }

   private static boolean _jvm_bridge_74(SqlSettings var0) {
      return var0.mysql();
   }

   private static long _jvm_bridge_75(Connection var0, Connection var1, boolean var2) {
      return copyTables(var0, var1, var2);
   }

   private static Connection _jvm_bridge_76(String var0, String var1, Properties var2) {
      return driver(var0, var1, var2);
   }

   private static Function _jvm_bridge_77() {
      return _lambda_bridge_17();
   }

   private static List _jvm_bridge_78(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_79(SqlMigration.Table var0) {
      return var0.indexes();
   }

   private static List _jvm_bridge_80(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_81(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static boolean _jvm_bridge_82(SqlMigration.Column var0) {
      return var0.generated();
   }

   private static List _jvm_bridge_83(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_84(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static String _jvm_bridge_85(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_86(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_87(SqlMigration.Column var0, boolean var1, boolean var2) {
      return type(var0, var1, var2);
   }

   private static String _jvm_bridge_88(SqlMigration.Column var0) {
      return var0.defaultValue();
   }

   private static String _jvm_bridge_89(String var0, boolean var1, boolean var2) {
      return portableDefault(var0, var1, var2);
   }

   private static String _jvm_bridge_90(SqlMigration.Column var0) {
      return var0.onUpdate();
   }

   private static String _jvm_bridge_91(SqlMigration.Column var0) {
      return var0.onUpdate();
   }

   private static String _jvm_bridge_92(String var0, boolean var1, boolean var2) {
      return portableDefault(var0, var1, var2);
   }

   private static String _jvm_bridge_93(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_94(String var0) {
      return quote(var0);
   }

   private static boolean _jvm_bridge_95(SqlMigration.Column var0) {
      return var0.nullable();
   }

   private static List _jvm_bridge_96(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static List _jvm_bridge_97(SqlMigration.Table var0) {
      return var0.primary();
   }

   private static Function _jvm_bridge_98() {
      return _lambda_bridge_18();
   }

   private static String _jvm_bridge_99(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_100(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_101(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_102(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_103(SqlMigration.Table var0) {
      return var0.name();
   }

   private static List _jvm_bridge_104(SqlMigration.Table var0) {
      return var0.indexes();
   }

   private static String _jvm_bridge_105(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_106(SqlMigration.Index var0) {
      return var0.name();
   }

   private static String _jvm_bridge_107(byte[] var0) {
      return hex(var0);
   }

   private static boolean _jvm_bridge_108(SqlMigration.Index var0) {
      return var0.unique();
   }

   private static String _jvm_bridge_109(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_110(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_111(String var0) {
      return quote(var0);
   }

   private static List _jvm_bridge_112(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static Function _jvm_bridge_113() {
      return _lambda_bridge_19();
   }

   private static String _jvm_bridge_114(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_115(SqlMigration.Index var0) {
      return var0.name();
   }

   private static List _jvm_bridge_116(SqlMigration.Index var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_117(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static Function _jvm_bridge_118() {
      return _lambda_bridge_20();
   }

   private static String _jvm_bridge_119(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_120(String var0) {
      return quote(var0);
   }

   private static String _jvm_bridge_121(SqlMigration.Table var0) {
      return var0.name();
   }

   private static String _jvm_bridge_122(String var0) {
      return quote(var0);
   }

   private static List _jvm_bridge_123(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_124(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static List _jvm_bridge_125(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static Object _jvm_bridge_126(ResultSet var0, int var1, SqlMigration.Column var2) {
      return value(var0, var1, var2);
   }

   private static int _jvm_bridge_127(SqlMigration.Column var0) {
      return var0.type();
   }

   private static List _jvm_bridge_128(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static byte[] _jvm_bridge_129(ResultSet var0, List var1) {
      return rowHash(var0, var1);
   }

   private static void _jvm_bridge_130(byte[] var0, byte[] var1) {
      accumulate(var0, var1);
   }

   private static List _jvm_bridge_131(SqlMigration.Table var0) {
      return var0.columns();
   }

   private static byte[] _jvm_bridge_132(ResultSet var0, List var1) {
      return rowHash(var0, var1);
   }

   private static void _jvm_bridge_133(byte[] var0, byte[] var1) {
      accumulate(var0, var1);
   }

   private static String _jvm_bridge_134(SqlMigration.Table var0) {
      return var0.name();
   }

   private static int _jvm_bridge_135(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_136(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_137(SqlMigration.Column var0) {
      return var0.scale();
   }

   private static int _jvm_bridge_138(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_139(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_140(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_141(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_142(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_143(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_144(SqlMigration.Column var0) {
      return var0.size();
   }

   private static int _jvm_bridge_145(SqlMigration.Column var0) {
      return var0.type();
   }

   private static Object _jvm_bridge_146(ResultSet var0, int var1, SqlMigration.Column var2) {
      return value(var0, var1, var2);
   }

   private static int _jvm_bridge_147(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_148(SqlMigration.Column var0) {
      return var0.type();
   }

   private static int _jvm_bridge_149(SqlMigration.Column var0) {
      return var0.type();
   }

   private static String _jvm_bridge_150(SqlMigration.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_151(String var0) {
      return quote(var0);
   }

   private static record Column(String name, int type, int size, int scale, boolean nullable, boolean generated, String defaultValue, String onUpdate) {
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
      private static String[] _c_e5a18c;
      private static byte[][] _b_8bfe00;

      @Override
      public final String toString() {
         return this._native_api_16();
      }

      @Override
      public final int hashCode() {
         return this._native_api_17();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_18(var1);
      }

      public String name() {
         return this._native_api_19();
      }

      public int type() {
         return this._native_api_20();
      }

      public int size() {
         return this._native_api_21();
      }

      public int scale() {
         return this._native_api_22();
      }

      public boolean nullable() {
         return this._native_api_23();
      }

      public boolean generated() {
         return this._native_api_24();
      }

      public String defaultValue() {
         return this._native_api_25();
      }

      public String onUpdate() {
         return this._native_api_26();
      }

      private static void _sec_636d4b() {
      }

      static {
         _native_clinit_27();
      }

      private static String _str_d24fef(int var0, int var1) {
         String var2 = _c_e5a18c[var0];
         switch (var2 != null ? 410858254 : -1091781884) {
            case -1091781884:
               byte[] var3 = _b_8bfe00[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -22,
                  -94,
                  23,
                  4,
                  0,
                  -53,
                  -91,
                  -110,
                  -104,
                  -103,
                  117,
                  -126,
                  -120,
                  -33,
                  -31,
                  -97,
                  124,
                  -115,
                  -64,
                  -21,
                  67,
                  -45,
                  66,
                  -27,
                  99,
                  -41,
                  -109,
                  45,
                  105,
                  -51,
                  -119,
                  -16
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1503772594 : -1892387164) {
                     case -1892387164:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_e5a18c[var0] = var7;
                        return var7;
                     case 1503772594:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1072396540) {
                           case 1072396540:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 410858254:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_8bfe00[0] = new byte[]{97, 112, 60, 63, -56, 12, -123, -91, 92, 16, 83, -72, 89, 28};
         _b_8bfe00[1] = new byte[]{37, -102, 31, -83, -41, -9, -7, 59, 87, -76, 108, 37, 91, -17, -23, 38, -3, -78, -35, 66, -114, -1, 76, 64};
         _b_8bfe00[2] = new byte[]{-58, 25, 70, 19, 111, 98, -30, -121, -23};
         _b_8bfe00[3] = new byte[]{-44, -7, -104, -27, 113, -99, 41};
         _b_8bfe00[4] = new byte[]{-35, -121, -26, 67, 35};
         _b_8bfe00[5] = new byte[]{121, -54, 57, 37, -109, -94};
      }

      private String _native_api_16() {
         switch ((5852 * 5853 & 1) != 0 ? -2034235635 : -1549951534) {
            case -2034235635:
               throw null;
            case -1549951534:
               return _jvm_bridge_28(this);
            default:
               throw null;
         }
      }

      private int _native_api_17() {
         switch ((4898 * 4899 & 1) != 0 ? -857872488 : -59510182) {
            case -857872488:
               throw null;
            case -59510182:
               return _jvm_bridge_29(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_18(Object var1) {
         switch ((6140 * 6141 & 1) != 0 ? 1665432247 : 1918605951) {
            case 1665432247:
               throw null;
            case 1918605951:
               return _jvm_bridge_30(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_19() {
         switch ((8070 * 8071 & 1) != 0 ? 1791184890 : 1321356349) {
            case 1321356349:
               return this.name;
            case 1791184890:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_20() {
         switch ((4259 * 4260 & 1) != 0 ? -2107555094 : 875403498) {
            case -2107555094:
               throw null;
            case 875403498:
               return this.type;
            default:
               throw null;
         }
      }

      private int _native_api_21() {
         switch ((4830 * 4831 & 1) != 0 ? -720999127 : -615202198) {
            case -720999127:
               throw null;
            case -615202198:
               return this.size;
            default:
               throw null;
         }
      }

      private int _native_api_22() {
         switch ((7290 * 7291 & 1) != 0 ? -630240510 : 930725431) {
            case -630240510:
               throw null;
            case 930725431:
               return this.scale;
            default:
               throw null;
         }
      }

      private boolean _native_api_23() {
         switch ((7509 * 7510 & 1) != 0 ? -1385944362 : 1235495505) {
            case -1385944362:
               throw null;
            case 1235495505:
               return this.nullable;
            default:
               throw null;
         }
      }

      private boolean _native_api_24() {
         switch ((9327 * 9328 & 1) != 0 ? -585453238 : -554684683) {
            case -585453238:
               throw null;
            case -554684683:
               return this.generated;
            default:
               throw null;
         }
      }

      private String _native_api_25() {
         switch ((3872 * 3873 & 1) != 0 ? -2042175803 : -242970942) {
            case -2042175803:
               throw null;
            case -242970942:
               return this.defaultValue;
            default:
               throw null;
         }
      }

      private String _native_api_26() {
         switch ((9464 * 9465 & 1) != 0 ? 1895770142 : -2101826033) {
            case -2101826033:
               return this.onUpdate;
            case 1895770142:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_27() {
         _c_e5a18c = new String[6];
         _b_8bfe00 = new byte[6][];
         _str_chunk_0();
         _sec_636d4b();
      }

      private static String _jvm_bridge_28(SqlMigration.Column var0) {
         return ("SqlMigration.Column[name=" + (var0).name() + ", type=" + (var0).type() + ", size=" + (var0).size() + ", scale=" + (var0).scale() + ", nullable=" + (var0).nullable() + ", generated=" + (var0).generated() + ", defaultValue=" + (var0).defaultValue() + ", onUpdate=" + (var0).onUpdate() + "]");
      }

      private static int _jvm_bridge_29(SqlMigration.Column var0) {
         return java.util.Objects.hash((var0).name(), (var0).type(), (var0).size(), (var0).scale(), (var0).nullable(), (var0).generated(), (var0).defaultValue(), (var0).onUpdate());
      }

      private static boolean _jvm_bridge_30(SqlMigration.Column var0, Object var1) {
         return ((var1) instanceof SqlMigration.Column _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).type(), _o.type()) && java.util.Objects.equals((var0).size(), _o.size()) && java.util.Objects.equals((var0).scale(), _o.scale()) && java.util.Objects.equals((var0).nullable(), _o.nullable()) && java.util.Objects.equals((var0).generated(), _o.generated()) && java.util.Objects.equals((var0).defaultValue(), _o.defaultValue()) && java.util.Objects.equals((var0).onUpdate(), _o.onUpdate()));
      }
   }

   private static record H2Source(File file, String username, String password) {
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
      private static String[] _c_76261e;
      private static byte[][] _b_f8a202;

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

      public File file() {
         return this._native_api_14();
      }

      public String username() {
         return this._native_api_15();
      }

      public String password() {
         return this._native_api_16();
      }

      private static void _sec_1186() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_468955(int var0, int var1) {
         String var2 = _c_76261e[var0];
         switch (var2 != null ? -1509616663 : -553907343) {
            case -1509616663:
               return var2;
            case -553907343:
               byte[] var3 = _b_f8a202[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  122,
                  -80,
                  71,
                  -70,
                  -79,
                  -24,
                  -115,
                  96,
                  -111,
                  5,
                  34,
                  18,
                  51,
                  -93,
                  -23,
                  21,
                  -76,
                  -12,
                  6,
                  17,
                  94,
                  -4,
                  -99,
                  -52,
                  -46,
                  119,
                  -114,
                  -124,
                  108,
                  39,
                  -114,
                  106
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1834950553 : -836746181) {
                     case -1834950553:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1301216542) {
                           case 1301216542:
                              continue;
                           default:
                              throw null;
                        }
                     case -836746181:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_76261e[var0] = var7;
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
         _b_f8a202[0] = new byte[]{-34, -48, -37, -118, 86, -99, 26, 92, 122, 62, -77, 35, -51, -46};
         _b_f8a202[1] = new byte[]{-37, -83, -3, 24, 8, -15, 99, -62, 48, 13, -119, -66, -114, -74, 83, -89, 91, -18, -87, -77, -3, -11, 33, 98};
         _b_f8a202[2] = new byte[]{-13, 17, -95, -90, 123, 91, 125, 126, 69};
         _b_f8a202[3] = new byte[]{4, 73, 126, 80, -128, 28, -73};
         _b_f8a202[4] = new byte[]{-60, 101, 3, -10, 27};
         _b_f8a202[5] = new byte[]{37, -74, -61, -112, -18, -17};
      }

      private String _native_api_11() {
         switch ((1221 * 1222 & 1) != 0 ? 1547446752 : 214262425) {
            case 214262425:
               return _jvm_bridge_18(this);
            case 1547446752:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((2960 * 2961 & 1) != 0 ? -629553983 : 224269936) {
            case -629553983:
               throw null;
            case 224269936:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((822 * 823 & 1) != 0 ? -721233141 : 850209514) {
            case -721233141:
               throw null;
            case 850209514:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private File _native_api_14() {
         switch ((7375 * 7376 & 1) != 0 ? -1903940372 : 800722307) {
            case -1903940372:
               throw null;
            case 800722307:
               return this.file;
            default:
               throw null;
         }
      }

      private String _native_api_15() {
         switch ((8219 * 8220 & 1) != 0 ? 1247720606 : -105503131) {
            case -105503131:
               return this.username;
            case 1247720606:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((5844 * 5845 & 1) != 0 ? 1171918064 : 1115043239) {
            case 1115043239:
               return this.password;
            case 1171918064:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_76261e = new String[6];
         _b_f8a202 = new byte[6][];
         _str_chunk_0();
         _sec_1186();
      }

      private static String _jvm_bridge_18(SqlMigration.H2Source var0) {
         return ("SqlMigration.H2Source[file=" + (var0).file() + ", username=" + (var0).username() + ", password=" + (var0).password() + "]");
      }

      private static int _jvm_bridge_19(SqlMigration.H2Source var0) {
         return java.util.Objects.hash((var0).file(), (var0).username(), (var0).password());
      }

      private static boolean _jvm_bridge_20(SqlMigration.H2Source var0, Object var1) {
         return ((var1) instanceof SqlMigration.H2Source _o && java.util.Objects.equals((var0).file(), _o.file()) && java.util.Objects.equals((var0).username(), _o.username()) && java.util.Objects.equals((var0).password(), _o.password()));
      }
   }

   private static record Index(String name, List<String> columns, boolean unique) {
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
      private static String[] _c_b9ec63;
      private static byte[][] _b_63ec66;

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

      public String name() {
         return this._native_api_14();
      }

      public List<String> columns() {
         return this._native_api_15();
      }

      public boolean unique() {
         return this._native_api_16();
      }

      private static void _sec_ee1199() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_f30938(int var0, int var1) {
         String var2 = _c_b9ec63[var0];
         switch (var2 != null ? -234312719 : 605160076) {
            case -234312719:
               return var2;
            case 605160076:
               byte[] var3 = _b_63ec66[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  1,
                  -76,
                  34,
                  90,
                  124,
                  -122,
                  -81,
                  -39,
                  64,
                  108,
                  -47,
                  -82,
                  -109,
                  -123,
                  52,
                  -83,
                  -20,
                  -121,
                  24,
                  -68,
                  -63,
                  -84,
                  43,
                  86,
                  34,
                  79,
                  -61,
                  68,
                  61,
                  37,
                  -36,
                  -36
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 463546926 : 925173024) {
                     case 463546926:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1146818336) {
                           case 1146818336:
                              continue;
                           default:
                              throw null;
                        }
                     case 925173024:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_b9ec63[var0] = var7;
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
         _b_63ec66[0] = new byte[]{31, 100, -65, 10, 33, 67, 57, -123, 17, -25, 65, -1, -41, 68};
         _b_63ec66[1] = new byte[]{-104, 29, -104, -104, -3, 43, 65, 27, -39, -48, 122, 98, 22, 36, -114, 127, 59, 41, -73, 126, 90, 17, -105, -104};
         _b_63ec66[2] = new byte[]{20, 117, -60, 38, 42, 85, 95, -89, 8};
         _b_63ec66[3] = new byte[]{-100, 58, 26, -48, -82, 5, -108};
         _b_63ec66[4] = new byte[]{12, 112, 102, 118, 101};
         _b_63ec66[5] = new byte[]{-72, 50, -71, 16, -59, 1};
      }

      private String _native_api_11() {
         switch ((3663 * 3664 & 1) != 0 ? 1768439828 : -526648923) {
            case -526648923:
               return _jvm_bridge_18(this);
            case 1768439828:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((8281 * 8282 & 1) != 0 ? -934717117 : -1229806180) {
            case -1229806180:
               return _jvm_bridge_19(this);
            case -934717117:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((3645 * 3646 & 1) != 0 ? 1296812575 : -807479721) {
            case -807479721:
               return _jvm_bridge_20(this, var1);
            case 1296812575:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((9378 * 9379 & 1) != 0 ? 1330307165 : 518433502) {
            case 518433502:
               return this.name;
            case 1330307165:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_15() {
         switch ((3664 * 3665 & 1) != 0 ? 1647230316 : 299770083) {
            case 299770083:
               return this.columns;
            case 1647230316:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_16() {
         switch ((7477 * 7478 & 1) != 0 ? -1361352166 : -13670032) {
            case -1361352166:
               throw null;
            case -13670032:
               return this.unique;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_b9ec63 = new String[6];
         _b_63ec66 = new byte[6][];
         _str_chunk_0();
         _sec_ee1199();
      }

      private static String _jvm_bridge_18(SqlMigration.Index var0) {
         return ("SqlMigration.Index[name=" + (var0).name() + ", columns=" + (var0).columns() + ", unique=" + (var0).unique() + "]");
      }

      private static int _jvm_bridge_19(SqlMigration.Index var0) {
         return java.util.Objects.hash((var0).name(), (var0).columns(), (var0).unique());
      }

      private static boolean _jvm_bridge_20(SqlMigration.Index var0, Object var1) {
         return ((var1) instanceof SqlMigration.Index _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).columns(), _o.columns()) && java.util.Objects.equals((var0).unique(), _o.unique()));
      }
   }

   private static record Table(String schema, String name, List<SqlMigration.Column> columns, List<String> primary, List<SqlMigration.Index> indexes) {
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
      private static String[] _c_1091bc;
      private static byte[][] _b_8b04e6;

      @Override
      public final String toString() {
         return this._native_api_13();
      }

      @Override
      public final int hashCode() {
         return this._native_api_14();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_15(var1);
      }

      public String schema() {
         return this._native_api_16();
      }

      public String name() {
         return this._native_api_17();
      }

      public List<SqlMigration.Column> columns() {
         return this._native_api_18();
      }

      public List<String> primary() {
         return this._native_api_19();
      }

      public List<SqlMigration.Index> indexes() {
         return this._native_api_20();
      }

      private static void _sec_abccee() {
      }

      static {
         _native_clinit_21();
      }

      private static String _str_d88bfa(int var0, int var1) {
         String var2 = _c_1091bc[var0];
         switch (var2 != null ? 832270686 : 246473222) {
            case 246473222:
               byte[] var3 = _b_8b04e6[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  23, 44, 37, 54, 54, 78, 0, -59, -64, 19, -96, -65, 19, -8, 70, -7, 82, 13, 78, 71, 101, -9, -112, -20, 83, 116, -124, 109, 59, -115, 92, 34
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2049960301 : -2108997465) {
                     case -2108997465:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_1091bc[var0] = var7;
                        return var7;
                     case -2049960301:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1499635181) {
                           case 1499635181:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 832270686:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_8b04e6[0] = new byte[]{38, 111, 6, 4, 68, 24, 40, -5, -66, 11, -114, -116, 120, -86};
         _b_8b04e6[1] = new byte[]{94, 33, 36, -106, 103, 71, 85, 101, -119, 11, -80, 17, 70, -3, 71, 73, 85, 7, 90, -25, 46, -18, -105, 64};
         _b_8b04e6[2] = new byte[]{121, -46, 122, 40, 27, -94, 73, -39, -13};
         _b_8b04e6[3] = new byte[]{-29, 9, -89, -34, -115, 102, -127};
         _b_8b04e6[4] = new byte[]{90, 80, -40, 120, 111};
         _b_8b04e6[5] = new byte[]{-13, 79, 6, 30, -46, 44};
      }

      private String _native_api_13() {
         switch ((5857 * 5858 & 1) != 0 ? 967953847 : 479247200) {
            case 479247200:
               return _jvm_bridge_22(this);
            case 967953847:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((6835 * 6836 & 1) != 0 ? -447214382 : -2075829379) {
            case -2075829379:
               return _jvm_bridge_23(this);
            case -447214382:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_15(Object var1) {
         switch ((9710 * 9711 & 1) != 0 ? 1451807819 : 1597168806) {
            case 1451807819:
               throw null;
            case 1597168806:
               return _jvm_bridge_24(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((3212 * 3213 & 1) != 0 ? 1430168862 : -557337643) {
            case -557337643:
               return this.schema;
            case 1430168862:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_17() {
         switch ((9953 * 9954 & 1) != 0 ? -1767608520 : 231787647) {
            case -1767608520:
               throw null;
            case 231787647:
               return this.name;
            default:
               throw null;
         }
      }

      private List<SqlMigration.Column> _native_api_18() {
         switch ((3676 * 3677 & 1) != 0 ? -772860017 : -1299511258) {
            case -1299511258:
               return this.columns;
            case -772860017:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_19() {
         switch ((1432 * 1433 & 1) != 0 ? 390843547 : -1207841204) {
            case -1207841204:
               return this.primary;
            case 390843547:
               throw null;
            default:
               throw null;
         }
      }

      private List<SqlMigration.Index> _native_api_20() {
         switch ((8227 * 8228 & 1) != 0 ? -1899687231 : 665397830) {
            case -1899687231:
               throw null;
            case 665397830:
               return this.indexes;
            default:
               throw null;
         }
      }

      private static void _native_clinit_21() {
         _c_1091bc = new String[6];
         _b_8b04e6 = new byte[6][];
         _str_chunk_0();
         _sec_abccee();
      }

      private static String _jvm_bridge_22(SqlMigration.Table var0) {
         return ("SqlMigration.Table[schema=" + (var0).schema() + ", name=" + (var0).name() + ", columns=" + (var0).columns() + ", primary=" + (var0).primary() + ", indexes=" + (var0).indexes() + "]");
      }

      private static int _jvm_bridge_23(SqlMigration.Table var0) {
         return java.util.Objects.hash((var0).schema(), (var0).name(), (var0).columns(), (var0).primary(), (var0).indexes());
      }

      private static boolean _jvm_bridge_24(SqlMigration.Table var0, Object var1) {
         return ((var1) instanceof SqlMigration.Table _o && java.util.Objects.equals((var0).schema(), _o.schema()) && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).columns(), _o.columns()) && java.util.Objects.equals((var0).primary(), _o.primary()) && java.util.Objects.equals((var0).indexes(), _o.indexes()));
      }
   }
}
