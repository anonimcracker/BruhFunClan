package t.me.bruhstudio.bruhfunclan.storage;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.UnaryOperator;

public final class SqlDocuments {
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
   private static final Object schemaLock = new Object();
   private static volatile boolean ready;
   private static final String TABLE = "sql_documents";
   private static String[] _c_32e5db = new String[32];
   private static byte[][] _b_569e76 = new byte[32][];

   private SqlDocuments() {
   }

   static void reset() {
      _native_api_41();
   }

   static Connection connection() throws SQLException {
      return _native_api_42();
   }

   static String hash(String var0) {
      return _native_api_43(var0);
   }

   public static String read(String var0) {
      return _native_api_44(var0);
   }

   public static byte[] readBytes(String var0) {
      return _native_api_45(var0);
   }

   static Boolean state(String var0) {
      return _native_api_46(var0);
   }

   public static boolean exists(String var0) {
      return _native_api_47(var0);
   }

   public static boolean known(String var0) {
      return _native_api_48(var0);
   }

   public static void write(String var0, String var1) {
      _native_api_49(var0, var1);
   }

   public static void writeBytes(String var0, byte[] var1) {
      _native_api_50(var0, var1);
   }

   static boolean writeRecord(String var0, byte[] var1, boolean var2, boolean var3) {
      return _native_api_51(var0, var1, var2, var3);
   }

   public static boolean importBytes(String var0, byte[] var1) {
      return _native_api_52(var0, var1);
   }

   public static void delete(String var0) {
      _native_api_53(var0);
   }

   public static void move(String var0, String var1, byte[] var2, boolean var3) {
      _native_api_54(var0, var1, var2, var3);
   }

   public static Set<String> list(String var0) {
      return _native_api_55(var0);
   }

   public static String update(String var0, UnaryOperator<String> var1) {
      return _native_api_56(var0, var1);
   }

   public static String key(File var0) {
      return _native_api_57(var0);
   }

   public static boolean fileExists(File var0) {
      return _native_api_58(var0);
   }

   public static byte[] readFile(File var0) throws IOException {
      return _native_api_59(var0);
   }

   public static String readText(File var0) throws IOException {
      return _native_api_60(var0);
   }

   public static void writeFile(File var0, byte[] var1) {
      _native_api_61(var0, var1);
   }

   public static void writeText(File var0, String var1) {
      _native_api_62(var0, var1);
   }

   public static void appendText(File var0, String var1) throws IOException {
      _native_api_63(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_2a5677();
   }

   private static UnaryOperator _lambda_bridge_26(String var0) {
      return _jvm_bridge_65(var0);
   }

   private static void _sec_2a5677() {
   }

   private static boolean _f_c5e0f6() {
      return ready;
   }

   private static Object _f_28fbf() {
      return schemaLock;
   }

   private static boolean _f_b8a2c() {
      return ready;
   }

   private static Object _f_3c873a() {
      return lock;
   }

   private static Object _f_c8c9cf() {
      return lock;
   }

   private static String _str_436b34(int var0, int var1) {
      String var2 = _c_32e5db[var0];
      switch (var2 != null ? -1696433205 : -448583360) {
         case -1696433205:
            return var2;
         case -448583360:
            byte[] var3 = _b_569e76[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -51,
               96,
               -57,
               -74,
               83,
               -86,
               -78,
               38,
               72,
               -116,
               42,
               -107,
               104,
               68,
               18,
               -24,
               99,
               -34,
               31,
               48,
               -61,
               -119,
               -48,
               38,
               111,
               -65,
               65,
               -21,
               -84,
               -23,
               14,
               -24
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1367885877 : 806599420) {
                  case -1367885877:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1065675988) {
                        case 1065675988:
                           continue;
                        default:
                           throw null;
                     }
                  case 806599420:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_32e5db[var0] = var7;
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
      _b_569e76[0] = new byte[]{
         67,
         -51,
         10,
         -27,
         -54,
         16,
         26,
         96,
         -60,
         49,
         -18,
         -62,
         -123,
         -14,
         -36,
         -38,
         -32,
         110,
         -61,
         2,
         75,
         46,
         17,
         103,
         -10,
         19,
         -23,
         -118,
         16,
         122,
         -39,
         -98,
         111,
         -4,
         58,
         -55,
         -5,
         59,
         78,
         71,
         -83,
         23,
         -51,
         -28,
         -48,
         -42,
         -1,
         -108,
         -38,
         126,
         -1,
         67,
         125,
         30,
         120,
         98,
         -29,
         18,
         -118,
         -79,
         32,
         68,
         -82,
         -52,
         52,
         -74,
         111,
         -22,
         -47,
         1,
         26,
         122,
         -48,
         63,
         -18,
         -89,
         -11,
         -23,
         -45,
         -73,
         -17,
         115,
         -50,
         2,
         69,
         51,
         1,
         24,
         -58,
         47,
         -86,
         -116,
         12,
         115,
         -24,
         -114,
         95,
         -12,
         42,
         -35,
         -66,
         1,
         127,
         108,
         -47,
         83,
         -20,
         -56,
         -15,
         -101,
         -44,
         -81,
         -30,
         109,
         -69,
         82,
         111,
         15,
         52,
         91,
         -61,
         36,
         -23,
         -69,
         45,
         89,
         -60,
         -38,
         78,
         -48,
         27,
         -124,
         -48,
         0,
         118,
         120,
         -87,
         23,
         -57,
         -21,
         -64,
         -49,
         -1,
         -98,
         -114,
         104,
         -39,
         118,
         75,
         49,
         29,
         102,
         -126,
         14,
         -122,
         -83,
         65,
         88,
         -45,
         -74,
         76,
         -77,
         58,
         -44,
         -6,
         52,
         78,
         81,
         -31,
         44,
         -61,
         -13,
         -123,
         -7,
         -45,
         -67,
         -25,
         111,
         -61,
         2,
         64,
         57,
         12,
         20,
         -20,
         21,
         -123,
         -75,
         72
      };
      _b_569e76[1] = new byte[]{
         -107,
         75,
         52,
         127,
         27,
         -112,
         45,
         -50,
         44,
         -127,
         -32,
         116,
         6,
         68,
         -39,
         59,
         3,
         -43,
         -39,
         -112,
         -72,
         -122,
         22,
         -58,
         11,
         -80,
         -102,
         75,
         -61,
         -30,
         -35,
         1,
         -78,
         107,
         28,
         26,
         30,
         -106,
         66,
         -25,
         99,
         -111,
         -28,
         117,
         60,
         78,
         -62,
         7,
         29,
         -35,
         -59,
         -46,
         -68,
         -108,
         79,
         -3,
         44,
         -108,
         -84,
         34,
         -121,
         -29,
         -34,
         7,
         -77,
         99,
         29,
         84,
         44,
         -101,
         101,
         -53,
         48,
         -118,
         -88,
         38
      };
      _b_569e76[2] = new byte[]{-124, -36, 79, -10, 54, 3, 116, 122, 39, 48, -88, -101, 49, -56, -72, -26, 13, 108, -102, 107, -92, 49, 88, 124, 69};
   }

   private static void _str_chunk_1() {
      _b_569e76[3] = new byte[]{
         -106,
         105,
         -92,
         59,
         24,
         -78,
         -67,
         -118,
         47,
         -93,
         112,
         48,
         5,
         102,
         73,
         127,
         0,
         -9,
         73,
         -44,
         -81,
         -96,
         -109,
         -117,
         19,
         -106,
         10,
         3,
         -30,
         -9,
         110,
         109,
         -27,
         95,
         -103,
         18,
         4,
         -126,
         -14,
         -115,
         53,
         -83,
         96,
         51,
         20,
         123,
         29,
         119,
         35,
         -41,
         98,
         -67,
         -21,
         -95,
         -112,
         -115,
         18,
         -98,
         11,
         77,
         -48,
         -6,
         73,
         65,
         -74,
         68,
         -43,
         65
      };
      _b_569e76[4] = new byte[]{-46, -43, -4, -78, 96, 10, -57, 61, 97, 61, 13, -122, 20, -61, 22, -50, 31, 110, 37, 57, -22, 48, -32, 34, 71, 75};
      _b_569e76[5] = new byte[]{
         105,
         94,
         122,
         -9,
         -19,
         -118,
         99,
         106,
         -32,
         -67,
         -29,
         -43,
         -93,
         127,
         -54,
         -76,
         -88,
         -5,
         -46,
         113,
         105,
         -83,
         8,
         3,
         -32,
         -96,
         -65,
         -101,
         42,
         -4,
         -3,
         -103,
         121,
         120,
         59,
         -64,
         -48,
         -25,
         75,
         76,
         -64,
         -119,
         -38,
         -11,
         -19,
         64,
         -48,
         -123,
         -23,
         -35,
         -22
      };
      _b_569e76[6] = new byte[]{
         83,
         19,
         81,
         84,
         -42,
         -61,
         87,
         -56,
         -47,
         -27,
         -96,
         18,
         -52,
         8,
         -69,
         16,
         -48,
         -116,
         -71,
         -30,
         121,
         -47,
         123,
         -11,
         -53,
         -86,
         -32,
         35,
         24,
         -95,
         -90,
         42,
         116,
         41,
         93,
         121,
         -27,
         -28,
         31,
         -83,
         -5,
         -34,
         -116,
         71,
         -46,
         28,
         -71,
         59,
         -21,
         -120,
         -65,
         -18,
         56,
         -60,
         116,
         -8,
         -44,
         -19,
         -27,
         40,
         87,
         -80,
         -82,
         35,
         127,
         41,
         103,
         117,
         -88,
         -30,
         7,
         -27,
         -2,
         -59,
         -118,
         86,
         -32,
         24,
         -93,
         102,
         -108,
         -75,
         -101,
         -37,
         65,
         -15,
         70,
         -87,
         -121,
         -82,
         -69,
         96,
         68,
         -8,
         -12,
         99,
         37,
         116,
         34
      };
   }

   private static void _str_chunk_2() {
      _b_569e76[7] = new byte[]{
         -127,
         -28,
         -104,
         -78,
         4,
         52,
         -98,
         46,
         3,
         18,
         105,
         -12,
         30,
         -1,
         114,
         -10,
         2,
         123,
         112,
         4,
         -85,
         38,
         -78,
         19,
         25,
         93,
         41,
         -59,
         -54,
         86,
         111,
         -52,
         -90,
         -34,
         -108,
         -97,
         55,
         19,
         -42,
         75,
         41,
         41,
         69,
         -95,
         0,
         -21,
         112,
         -35,
         57,
         127,
         118,
         8,
         -22,
         51,
         -67,
         30,
         6,
         26,
         44,
         -50,
         -123,
         71,
         103,
         -59,
         -83,
         -34,
         -82,
         -109,
         122,
         21,
         -50,
         3,
         44,
         50,
         67,
         -80,
         50,
         -17,
         106,
         -128,
         70,
         66,
         82,
         61,
         -109,
         6,
         -113,
         79,
         85,
         89,
         114,
         -122,
         -106,
         15,
         61,
         -123,
         -9,
         -125,
         -21,
         -72,
         24,
         64,
         -3,
         40,
         3,
         0,
         106,
         -99,
         46,
         -38,
         54,
         -51,
         9,
         119,
         102,
         28,
         -93,
         45,
         -88,
         56,
         2,
         20,
         62,
         -62,
         -128,
         3,
         70,
         -26,
         -24,
         -1,
         -101,
         -77,
         23,
         52,
         -5,
         71,
         30,
         3,
         114,
         -12,
         9,
         -31,
         125,
         -36,
         11,
         113,
         125,
         5,
         -103,
         40,
         -71,
         30,
         87,
         16,
         53,
         -55,
         -59,
         86,
         102,
         -52,
         -84,
         -124,
         -81,
         -104,
         53,
         21,
         -45,
         2,
         35,
         50,
         121,
         -65,
         8,
         -9,
         50,
         -39,
         7,
         109,
         127,
         30,
         -89,
         39,
         -31,
         2,
         18,
         22,
         33,
         -33,
         -51,
         70,
         102,
         -121,
         -72,
         -53,
         -78,
         -101,
         57,
         1,
         -38,
         75,
         41,
         35,
         74,
         -79,
         25,
         -21,
         122,
         -108,
         3,
         108,
         112,
         29,
         -77,
         39,
         -71,
         3,
         68,
         17,
         40,
         -58,
         -52,
         87,
         103,
         -51,
         -28,
         -33,
         -69,
         -109,
         55,
         20,
         -37,
         3,
         18,
         39,
         82,
         -23,
         8,
         -10,
         125,
         -59,
         19,
         112,
         118,
         21,
         -24,
         54,
         -84,
         3,
         11,
         1,
         40,
         -50,
         -10,
         66,
         118
      };
      _b_569e76[8] = new byte[]{-40, -41, -99, 59, 106, 8, -90, -78, 108, 51, 106, 19, 30, -63, 119, 71, 21, 108, 68, -80, -32, 50, -127, -85, 77, 73};
      _b_569e76[9] = new byte[]{18, 21, -12, 121, -116, -52, -98, -1, -10, -21, 19};
   }

   private static void _str_chunk_3() {
      _b_569e76[10] = new byte[]{
         107,
         23,
         40,
         -49,
         -27,
         -52,
         49,
         126,
         -40,
         -46,
         -20,
         -35,
         -8,
         18,
         -111,
         -110,
         -60,
         -93,
         -15,
         44,
         69,
         -54,
         31,
         69,
         -2,
         -30,
         -127,
         -94,
         52,
         -66,
         -61,
         -96,
         75,
         114,
         51,
         -62,
         -29,
         -54,
         84,
         58,
         -39,
         -47,
         -22,
         -36,
         -16,
         19,
         -33,
         -96,
         -55,
         -124,
         -35,
         127,
         94,
         -122,
         76
      };
      _b_569e76[11] = new byte[]{5, 75, 95, 15, -86, -108, 120, -100, -69, -91, -75, 38, -111, 96, -116, 22, -102, -20, -100, -99, 43, -80};
      _b_569e76[12] = new byte[]{
         -99, -71, -72, -96, 47, 102, -125, 51, 52, 66, 94, -51, 40, -83, 79, -80, 20, 7, 122, 41, -16, 85, -82, 61, 9, 106, 53, -3, -53
      };
      _b_569e76[13] = new byte[]{
         120,
         22,
         -46,
         -23,
         -10,
         -51,
         -53,
         88,
         -63,
         -36,
         6,
         -30,
         -21,
         25,
         63,
         -83,
         -18,
         -120,
         63,
         10,
         99,
         -24,
         -58,
         113,
         -87,
         -1,
         105,
         -99,
         21,
         -66,
         56,
         -111,
         94,
         62,
         -5,
         -62,
         -63,
         -22,
         -53,
         107,
         -26,
         -6,
         33,
         -54,
         -82,
         19,
         46,
         -98,
         -32,
         -103,
         35,
         78,
         24,
         -118,
         -87,
         125,
         -57,
         -56,
         56,
         -107,
         37,
         -71,
         34,
         -97,
         78,
         61,
         -22,
         -13,
         -34,
         -4,
         -110,
         28,
         -30,
         -10,
         56,
         -54,
         -82,
         72,
         107,
         -73,
         -42,
         -82,
         7,
         122,
         96,
         -102,
         -82,
         29,
         -82,
         -84,
         87,
         -93,
         14,
         -97,
         5,
         -46,
         105,
         10,
         -66,
         -56,
         -38,
         -6,
         -98,
         81,
         -53,
         -47,
         7,
         -48,
         -27,
         18,
         50
      };
      _b_569e76[14] = new byte[]{56};
      _b_569e76[15] = new byte[]{-128, 106};
      _b_569e76[16] = new byte[]{31};
      _b_569e76[17] = new byte[]{-14, -22};
      _b_569e76[18] = new byte[]{-100};
      _b_569e76[19] = new byte[]{87, -2};
      _b_569e76[20] = new byte[]{28, -75, 116, -106, -82, 106, 79, 4, -77, 75, -125, -5, -87, -95, -125, -122, -107, 5, -95, 11, 60, 88, 99, 28, -114};
      _b_569e76[21] = new byte[]{
         -51,
         -46,
         -29,
         29,
         83,
         24,
         -16,
         -126,
         78,
         51,
         122,
         85,
         67,
         -41,
         117,
         117,
         65,
         71,
         117,
         -84,
         -45,
         29,
         -75,
         -67,
         72,
         106,
         101,
         71,
         -84,
         53,
         68,
         79,
         -42,
         -44,
         -118,
         16,
         91
      };
   }

   private static void _str_chunk_4() {
      _b_569e76[22] = new byte[]{
         -17, 74, -57, 28, 70, -66, -99, -39, 84, -110, 8, 107, 57, 86, 58, 7, 124, -47, 58, -50, -53, -46, -15, -59, 109, -87, 108, 21, -66, -6
      };
      _b_569e76[23] = new byte[]{
         -98,
         2,
         -9,
         -45,
         1,
         -35,
         -26,
         113,
         63,
         -46,
         1,
         -43,
         1,
         21,
         19,
         -95,
         0,
         -126,
         31,
         103,
         -27,
         -24,
         -31,
         86,
         73,
         -3,
         84,
         -74,
         -58,
         -76,
         27,
         -88,
         -10,
         109,
         -97,
         -10,
         48,
         -12,
         -93,
         118,
         43,
         -38,
         99,
         -114,
         66,
         3,
         22,
         -88,
         4,
         -104,
         14,
         112,
         -102,
         -38,
         -48,
         63,
         86,
         -83,
         98,
         -121,
         -17,
         -119,
         63,
         -20,
         -81,
         61,
         -48,
         -25,
         56,
         -3,
         -88,
         118,
         17,
         -42,
         63,
         -62,
         6,
         75,
         89
      };
      _b_569e76[24] = new byte[]{
         43, 103, 18, 31, -103, -72, 41, -108, -99, -114, -16, 38, -88, 2, -6, 126, -118, -104, -64, -104, 5, -102, 6, -124, -92, -83, -38
      };
      _b_569e76[25] = new byte[]{-43, -7, 73, -78, 94, 117};
      _b_569e76[26] = new byte[]{32, 4, -117, -48, -3, -37, -11, 76, -22, -77, 107, -14, -33, 49};
      _b_569e76[27] = new byte[]{-33, 88, -31, 98, 89, -106, -64, -14, 90, -95, 29, 79, 102, 116, 52, 44, 63, -31, 44, -28, -45, -91, -16, -2};
      _b_569e76[28] = new byte[]{111, 44, 47, -97, -78, -12, 76, 13, -73};
      _b_569e76[29] = new byte[]{-41, 117, 98, 45, 6, -78, 20};
      _b_569e76[30] = new byte[]{-97, 94, -83, 79, 21};
      _b_569e76[31] = new byte[]{44, 39, -13, -28, -78, -20};
   }

   private static void _native_api_41() {
      switch ((9966 * 9967 & 1) != 0 ? 1787332930 : 1105710073) {
         case 1105710073:
            ready = ((-1883303 + 1883303) != 0);
            return;
         case 1787332930:
            throw null;
         default:
            throw null;
      }
   }

   private static Connection _native_api_42() {
      if ((5284 * 5285 & 1) != 0) {
         throw null;
      } else {
         Connection var0 = _jvm_bridge_66(
            new String(
               new char[]{
                  (char)(15551 ^ 15564),
                  (char)('냥' ^ '낑'),
                  (char)('읃' ^ '윬'),
                  (char)('딒' ^ '땠'),
                  (char)(9818 ^ 9787),
                  (char)('쎿' ^ '쏘'),
                  (char)(11250 ^ 11159),
                  (char)('\ue13d' ^ '\ue110'),
                  (char)(20385 ^ 20421),
                  (char)('詗' ^ '訸'),
                  (char)('\ud8db' ^ '\ud8b8'),
                  (char)('薱' ^ '藄'),
                  (char)(20449 ^ 20364),
                  (char)(19191 ^ 19090),
                  (char)(30952 ^ 30854),
                  (char)('韏' ^ '鞻'),
                  (char)('鰊' ^ '鱹'),
                  (char)(24176 ^ 24158),
                  (char)(26019 ^ 26055),
                  (char)(18991 ^ 19021)
               }
            )
         );

         try {
            if (!_jvm_bridge_67()) {
               synchronized (_jvm_bridge_68()) {
                  if (!_jvm_bridge_69()) {
                     try (Statement var2 = var0.createStatement()) {
                        var2.execute(_str_436b34(0, 310968269));
                     }

                     ready = ((-1593146221 ^ -1593146222) != 0);
                  }
               }
            }

            return var0;
         } catch (RuntimeException | Error | SQLException var9) {
            var0.close();
            throw var9;
         }
      }
   }

   private static String _native_api_43(String var0) {
      if ((4164 * 4165 & 1) != 0) {
         throw null;
      } else if (var0 != null
         && !var0.isEmpty()
         && var0.length() <= (142416563 ^ 142424755)
         && var0.indexOf((259664147 ^ -259664147) + ((259664147 & -259664147) << 1)) < 0) {
         try {
            return HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)(28242 ^ 28161),
                              (char)('걯' ^ '갧'),
                              (char)('逃' ^ '遂'),
                              (char)(7499 ^ 7526),
                              (char)(24980 ^ 24998),
                              (char)(11224 ^ 11245),
                              (char)(25685 ^ 25699)
                           }
                        )
                     )
                     .digest(var0.getBytes(StandardCharsets.UTF_8))
               );
         } catch (NoSuchAlgorithmException var2) {
            throw new AssertionError(var2);
         }
      } else {
         throw new IllegalArgumentException(
            new String(
               new char[]{
                  (char)(20344 ^ 20273),
                  (char)(24867 ^ 24909),
                  (char)('쥟' ^ '줩'),
                  (char)('鄧' ^ '酆'),
                  (char)(24688 ^ 24604),
                  (char)(24477 ^ 24564),
                  (char)('됈' ^ '둬'),
                  (char)(15631 ^ 15663),
                  (char)('鳘' ^ '鲋'),
                  (char)(19928 ^ 19849),
                  (char)(30096 ^ 30172),
                  (char)('쉴' ^ '쉔'),
                  (char)('꒒' ^ 'ꓶ'),
                  (char)('뚍' ^ '뛢'),
                  (char)(28151 ^ 28052),
                  (char)(21846 ^ 21795),
                  (char)('\ue4a0' ^ '\ue4cd'),
                  (char)('\udd89' ^ '\uddec'),
                  (char)(4350 ^ 4240),
                  (char)(26774 ^ 26850),
                  (char)('앗' ^ '앷'),
                  (char)(12931 ^ 13032),
                  (char)('걊' ^ '갯'),
                  (char)('\uda7e' ^ '\uda07')
               }
            )
         );
      }
   }

   private static String _native_api_44(String var0) {
      switch ((5225 * 5226 & 1) != 0 ? -1921866996 : -838400508) {
         case -1921866996:
            throw null;
         case -838400508:
            byte[] var1 = _jvm_bridge_70(var0);

            return switch (var1 == null ? 130341778 : -102219422) {
               case -102219422 -> new String(var1, StandardCharsets.UTF_8);
               case 130341778 -> {
                  yield null;
                  switch (897855482) {
                     case 897855482:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static byte[] _native_api_45(String var0) {
      if ((9169 * 9170 & 1) != 0) {
         throw null;
      } else {
         try {
            Object var4;
            try (
               Connection var1 = _jvm_bridge_71();
               PreparedStatement var2 = var1.prepareStatement(_str_436b34(1, -1933611509));
            ) {
               var2.setString(-255445357 + 255445358, _jvm_bridge_72(var0));

               try (ResultSet var3 = var2.executeQuery()) {
                  if (var3.next() && var3.getInt(1749227571 ^ 1749227568) == 0) {
                     if (!var0.equals(var3.getString((14356654 ^ -14356653) + ((14356654 & -14356653) << 1)))) {
                        throw new SQLException(
                           new String(
                              new char[]{
                                 (char)('렘' ^ '롋'),
                                 (char)('鯹' ^ '鮨'),
                                 (char)(16735 ^ 16659),
                                 (char)('뒳' ^ '뒓'),
                                 (char)('豪' ^ '谎'),
                                 (char)(6592 ^ 6575),
                                 (char)('둔' ^ '됷'),
                                 (char)(9569 ^ 9492),
                                 (char)('ꦶ' ^ '\ua9db'),
                                 (char)('밠' ^ '뱅'),
                                 (char)(23394 ^ 23308),
                                 (char)(18737 ^ 18757),
                                 (char)(20950 ^ 20982),
                                 (char)(29852 ^ 29940),
                                 (char)(27347 ^ 27314),
                                 (char)(8702 ^ 8589),
                                 (char)('픱' ^ '학'),
                                 (char)(8924 ^ 8956),
                                 (char)('챡' ^ '찂'),
                                 (char)(26111 ^ 26000),
                                 (char)('쯕' ^ '쮹'),
                                 (char)('鸎' ^ '鹢'),
                                 (char)(18791 ^ 18702),
                                 (char)(18357 ^ 18374),
                                 (char)('ꦺ' ^ '꧓'),
                                 (char)(21335 ^ 21304),
                                 (char)('輚' ^ '轴')
                              }
                           )
                        );
                     }

                     return var3.getBytes(-97582886 + 97582888);
                  }

                  var4 = null;
               }
            }

            return (byte[])var4;
         } catch (SQLException var13) {
            throw new SqlStorageException(_str_436b34(2, 786881802) + var0, var13);
         }
      }
   }

   private static Boolean _native_api_46(String var0) {
      if ((238 * 239 & 1) != 0) {
         throw null;
      } else {
         try {
            Boolean var4;
            try (
               Connection var1 = _jvm_bridge_73();
               PreparedStatement var2 = var1.prepareStatement(_str_436b34(3, -936424440));
            ) {
               var2.setString(-1171532346 ^ -1171532345, _jvm_bridge_74(var0));

               try (ResultSet var3 = var2.executeQuery()) {
                  if (!var3.next()) {
                     return null;
                  }

                  if (!var0.equals(var3.getString(-1034541652 ^ -1034541651))) {
                     throw new SQLException(
                        new String(
                           new char[]{
                              (char)(27394 ^ 27473),
                              (char)('頲' ^ '顣'),
                              (char)('荓' ^ '茟'),
                              (char)(31818 ^ 31850),
                              (char)('领' ^ '飢'),
                              (char)('驏' ^ '騠'),
                              (char)('\ueb9f' ^ '\uebfc'),
                              (char)('겈' ^ '곽'),
                              (char)(21186 ^ 21167),
                              (char)(23113 ^ 23084),
                              (char)('뮶' ^ '믘'),
                              (char)(19283 ^ 19239),
                              (char)(6344 ^ 6376),
                              (char)(12713 ^ 12737),
                              (char)(28638 ^ 28607),
                              (char)('홑' ^ '혢'),
                              (char)('팅' ^ '퍭'),
                              (char)(5686 ^ 5654),
                              (char)(16291 ^ 16320),
                              (char)('뼊' ^ '뽥'),
                              (char)('뱥' ^ '밉'),
                              (char)(14781 ^ 14801),
                              (char)('鏴' ^ '鎝'),
                              (char)(11418 ^ 11497),
                              (char)('툞' ^ '퉷'),
                              (char)(24593 ^ 24702),
                              (char)(13402 ^ 13364)
                           }
                        )
                     );
                  }

                  var4 = Boolean.valueOf(
                     ((var3.getInt((33307149 ^ -33307147) + ((33307149 & -33307147) << 1)) == 0
                        ? (50193840 ^ -50193839) + ((50193840 & -50193839) << 1)
                        : -359838609 ^ -359838609) != 0)
                  );
               }
            }

            return var4;
         } catch (SQLException var13) {
            throw new SqlStorageException(_str_436b34(4, 1784009820) + var0, var13);
         }
      }
   }

   private static boolean _native_api_47(String var0) {
      switch ((3845 * 3846 & 1) != 0 ? 728205438 : 1827563233) {
         case 728205438:
            throw null;
         case 1827563233:
            return Boolean.TRUE.equals(_jvm_bridge_75(var0));
         default:
            throw null;
      }
   }

   private static boolean _native_api_48(String var0) {
      switch ((4475 * 4476 & 1) != 0 ? -1463306420 : -1426994158) {
         case -1463306420:
            throw null;
         case -1426994158:
            return ((switch (_jvm_bridge_76(var0) != null ? -1515970477 : 414811138) {
               case -1515970477 -> {
                  yield -261659881 + 261659882;
                  switch (1727859837) {
                     case 1727859837:
                     default:
                        throw null;
                  }
               }
               case 414811138 -> -943937315 ^ -943937315;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static void _native_api_49(String var0, String var1) {
      switch ((9254 * 9255 & 1) != 0 ? -1995357715 : 197719078) {
         case -1995357715:
            throw null;
         case 197719078:
            switch (var1 == null ? -1804650657 : 765841944) {
               case -1804650657:
                  _jvm_bridge_77(var0);
                  return;
               case 765841944:
                  _jvm_bridge_78(var0, var1.getBytes(StandardCharsets.UTF_8));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_50(String var0, byte[] var1) {
      switch ((4607 * 4608 & 1) != 0 ? -1897285747 : 1123564725) {
         case -1897285747:
            throw null;
         case 1123564725:
            _jvm_bridge_79(
               var0,
               Objects.requireNonNull(var1),
               (((186285792 ^ -186285792) + ((186285792 & -186285792) << 1)) != 0),
               (((181638890 ^ -181638890) + ((181638890 & -181638890) << 1)) != 0)
            );
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_51(String var0, byte[] var1, boolean var2, boolean var3) {
      if ((1849 * 1850 & 1) != 0) {
         throw null;
      } else {
         String var10000;
         if (var3) {
            String var9 = _jvm_bridge_80()
               ? _str_436b34(5, 94204139)
               : new String(
                  new char[]{
                     (char)('詚' ^ '訕'),
                     (char)('앮' ^ '씠'),
                     (char)('鲴' ^ '鲔'),
                     (char)(10159 ^ 10220),
                     (char)(24707 ^ 24780),
                     (char)('퉘' ^ '툖'),
                     (char)('\ue683' ^ '\ue6c5'),
                     (char)(17388 ^ 17312),
                     (char)('草' ^ '茀'),
                     (char)(11997 ^ 11934),
                     (char)('\ue87e' ^ '\ue82a'),
                     (char)(16446 ^ 16406),
                     (char)('첀' ^ '쳤'),
                     (char)('흚' ^ '휵'),
                     (char)('\ue2b9' ^ '\ue2da'),
                     (char)(30190 ^ 30107),
                     (char)('薵' ^ '藘'),
                     (char)(14094 ^ 14187),
                     (char)('쐽' ^ '쑓'),
                     (char)(5906 ^ 5990),
                     (char)('뇭' ^ '놲'),
                     (char)('Ꚋ' ^ 'ꛢ'),
                     (char)(9403 ^ 9434),
                     (char)(17551 ^ 17660),
                     (char)('蹼' ^ '踔'),
                     (char)('\ue41e' ^ '\ue437'),
                     (char)('퀷' ^ '퀗'),
                     (char)(20965 ^ 20897),
                     (char)(30992 ^ 31071),
                     (char)('췚' ^ '췺'),
                     (char)('\ude13' ^ '\ude5d'),
                     (char)(24081 ^ 24158),
                     (char)('馲' ^ '駦'),
                     (char)(14698 ^ 14626),
                     (char)('釪' ^ '醣'),
                     (char)('詔' ^ '訚'),
                     (char)(5363 ^ 5300)
                  }
               );
            var10000 = _str_436b34(6, -1480245801) + var9;
         } else {
            var10000 = _str_436b34(7, 1091357189);
         }

         String var4 = var10000;

         try {
            int var7;
            try (
               Connection var5 = _jvm_bridge_81();
               PreparedStatement var6 = var5.prepareStatement(var4);
            ) {
               var6.setString(-121662812 + 121662813, _jvm_bridge_82(var0));
               var6.setString((193217377 ^ -193217375) + ((193217377 & -193217375) << 1), var0);
               var6.setBytes((96455463 ^ -96455460) + ((96455463 & -96455460) << 1), var1);
               var6.setInt(-42819342 + 42819346, var2 ? (84003269 ^ -84003268) + ((84003269 & -84003268) << 1) : 96458334 ^ 96458334);
               var6.setLong(52137933 ^ 52137928, System.currentTimeMillis());
               var7 = var6.executeUpdate() > 0 ? (15976826 ^ -15976825) + ((15976826 & -15976825) << 1) : -224512631 + 224512631;
            }

            return (boolean)var7;
         } catch (SQLException var14) {
            throw new SqlStorageException(_str_436b34(8, -483076522) + var0, var14);
         }
      }
   }

   private static boolean _native_api_52(String var0, byte[] var1) {
      switch ((7111 * 7112 & 1) != 0 ? 526886367 : -975763090) {
         case -975763090:
            return _jvm_bridge_83(var0, Objects.requireNonNull(var1), ((-63428324 + 63428324) != 0), ((40957527 ^ 40957526) != 0));
         case 526886367:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_53(String var0) {
      switch ((9091 * 9092 & 1) != 0 ? -1805340813 : 706940021) {
         case -1805340813:
            throw null;
         case 706940021:
            _jvm_bridge_84(
               var0,
               new byte[(135306162 ^ -135306162) + ((135306162 & -135306162) << 1)],
               ((-233590662 + 233590663) != 0),
               (((31519505 ^ -31519505) + ((31519505 & -31519505) << 1)) != 0)
            );
            return;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void _native_api_54(String var0, String var1, byte[] var2, boolean var3) {
      if ((5828 * 5829 & 1) != 0) {
         throw null;
      } else if (!var0.equals(var1)) {
         synchronized (_jvm_bridge_85()) {
            try (Connection var5 = _jvm_bridge_86()) {
               var5.setAutoCommit(((-201396587 ^ -201396587) != 0));
               boolean var26 = false /* VF: Semaphore variable */;

               try {
                  var26 = true;
                  if (!var3) {
                     String var12 = _jvm_bridge_87() ? _str_436b34(9, -1652804609) : "";

                     try (PreparedStatement var6 = var5.prepareStatement(_str_436b34(10, 1017328373) + var12)) {
                        var6.setString(-144762257 + 144762258, _jvm_bridge_88(var1));

                        try (ResultSet var7 = var6.executeQuery()) {
                           if (var7.next() && var7.getInt((246902702 ^ -246902701) + ((246902702 & -246902701) << 1)) == 0) {
                              throw new SQLException(_str_436b34(11, -555070820));
                           }
                        }
                     }
                  }

                  String var40 = _str_436b34(7, 1091357189);

                  try (PreparedStatement var41 = var5.prepareStatement(var40)) {
                     var41.setString((254360616 ^ -254360615) + ((254360616 & -254360615) << 1), _jvm_bridge_89(var1));
                     var41.setString(-142613678 ^ -142613680, var1);
                     var41.setBytes((23657604 ^ -23657601) + ((23657604 & -23657601) << 1), var2);
                     var41.setInt(1714396963 ^ 1714396967, 1654864028 ^ 1654864028);
                     var41.setLong(-823946357 ^ -823946354, System.currentTimeMillis());
                     var41.executeUpdate();
                     var41.setString((15030672 ^ -15030671) + ((15030672 & -15030671) << 1), _jvm_bridge_90(var0));
                     var41.setString(-1955092909 ^ -1955092911, var0);
                     var41.setBytes(1238767937 ^ 1238767938, new byte[-243517783 + 243517783]);
                     var41.setInt(1949828368 ^ 1949828372, -1226014576 ^ -1226014575);
                     var41.setLong(-207053837 + 207053842, System.currentTimeMillis());
                     var41.executeUpdate();
                  }

                  var5.commit();
                  var26 = false;
               } catch (RuntimeException | Error | SQLException var35) {
                  try {
                     var5.rollback();
                  } catch (SQLException var28) {
                     var35.addSuppressed(var28);
                  }

                  throw var35;
               } finally {
                  if (var26) {
                     var5.setAutoCommit(((-75583452 + 75583453) != 0));
                  }
               }

               var5.setAutoCommit((((69275563 ^ -69275562) + ((69275563 & -69275562) << 1)) != 0));
            } catch (SQLException var38) {
               throw new SqlStorageException(_str_436b34(12, 2014427155), var38);
            }
         }
      }
   }

   private static Set<String> _native_api_55(String var0) {
      if ((8471 * 8472 & 1) != 0) {
         throw null;
      } else {
         Objects.requireNonNull(var0);
         LinkedHashSet var1 = new LinkedHashSet();

         try {
            LinkedHashSet var15;
            try (
               Connection var2 = _jvm_bridge_91();
               PreparedStatement var3 = var2.prepareStatement(_str_436b34(13, 442053606));
            ) {
               int var10001 = (29881341 ^ -29881340) + ((29881341 & -29881340) << 1);
               String var7 = var0.replace(_str_436b34(14, -1249844012), _str_436b34(15, 1472736108))
                  .replace(_str_436b34(16, -234880009), _str_436b34(17, -1826115810))
                  .replace(_str_436b34(18, 225388302), _str_436b34(19, -1399406149));
               var3.setString(var10001, var7 + _str_436b34(16, -234880009));

               try (ResultSet var4 = var3.executeQuery()) {
                  while (var4.next()) {
                     var1.add(var4.getString(-212437145 + 212437146));
                  }
               }

               var15 = var1;
            }

            return var15;
         } catch (SQLException var14) {
            throw new SqlStorageException(_str_436b34(20, 1323152530), var14);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String _native_api_56(String var0, UnaryOperator<String> var1) {
      if ((2191 * 2192 & 1) != 0) {
         throw null;
      } else {
         Objects.requireNonNull(var1);
         String var2 = _jvm_bridge_92(var0);
         synchronized (_jvm_bridge_93()) {
            String var47;
            try (Connection var4 = _jvm_bridge_94()) {
               var4.setAutoCommit(((129528691 ^ 129528691) != 0));
               boolean var28 = false /* VF: Semaphore variable */;

               try {
                  var28 = true;
                  String var12 = _jvm_bridge_95() ? _str_436b34(5, 94204139) : _str_436b34(21, -402326449);

                  try (PreparedStatement var5 = var4.prepareStatement(_str_436b34(6, -1480245801) + var12)) {
                     var5.setString(-116620890 + 116620891, var2);
                     var5.setString((17835897 ^ -17835895) + ((17835897 & -17835895) << 1), var0);
                     var5.setBytes((123460964 ^ -123460961) + ((123460964 & -123460961) << 1), new byte[-178935195 + 178935195]);
                     var5.setInt(-190907682 + 190907686, -128260968 + 128260969);
                     var5.setLong(-268127302 + 268127307, 0L);
                     var5.executeUpdate();
                  }

                  var12 = _jvm_bridge_96() ? _str_436b34(9, -1652804609) : "";

                  String var44;
                  try (PreparedStatement var6 = var4.prepareStatement(_str_436b34(1, -1933611509) + var12)) {
                     var6.setString((54432065 ^ -54432064) + ((54432065 & -54432064) << 1), var2);

                     try (ResultSet var7 = var6.executeQuery()) {
                        if (!var7.next() || !var0.equals(var7.getString(-1453300561 ^ -1453300562))) {
                           throw new SQLException(_str_436b34(22, -1974699151));
                        }

                        var44 = var7.getInt((77821722 ^ -77821719) + ((77821722 & -77821719) << 1)) != 0
                           ? null
                           : new String(var7.getBytes(-1036639153 ^ -1036639155), StandardCharsets.UTF_8);
                     }
                  }

                  String var45 = var1.apply(var44);

                  try (PreparedStatement var46 = var4.prepareStatement(_str_436b34(23, 611594758))) {
                     var46.setBytes(
                        -203662180 + 203662181,
                        var45 == null ? new byte[(36826878 ^ -36826878) + ((36826878 & -36826878) << 1)] : var45.getBytes(StandardCharsets.UTF_8)
                     );
                     var46.setInt(-634804994 ^ -634804996, var45 == null ? (75406207 ^ -75406206) + ((75406207 & -75406206) << 1) : 1287234041 ^ 1287234041);
                     var46.setLong(-140364676 + 140364679, System.currentTimeMillis());
                     var46.setString(1659313871 ^ 1659313867, var2);
                     var46.executeUpdate();
                  }

                  var4.commit();
                  var47 = var45;
                  var28 = false;
               } catch (RuntimeException | Error | SQLException var39) {
                  try {
                     var4.rollback();
                  } catch (SQLException var30) {
                     var39.addSuppressed(var30);
                  }

                  throw var39;
               } finally {
                  if (var28) {
                     var4.setAutoCommit((((74689510 ^ -74689509) + ((74689510 & -74689509) << 1)) != 0));
                  }
               }

               var4.setAutoCommit(((-189358030 + 189358031) != 0));
            } catch (SQLException var42) {
               throw new SqlStorageException(_str_436b34(24, -944019803) + var0, var42);
            }

            return var47;
         }
      }
   }

   private static String _native_api_57(File var0) {
      switch ((8602 * 8603 & 1) != 0 ? -375406219 : 916179728) {
         case -375406219:
            throw null;
         case 916179728:
            Path var1 = _jvm_bridge_98(_jvm_bridge_97());
            Path var2 = var0.toPath().toAbsolutePath().normalize();
            switch (!var2.startsWith(var1) ? 933529025 : 1890385942) {
               case 933529025:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(15824 ^ 15764),
                           (char)(8693 ^ 8596),
                           (char)(14254 ^ 14298),
                           (char)('\udedf' ^ '\udebe'),
                           (char)(4192 ^ 4160),
                           (char)('싒' ^ '슶'),
                           (char)('\ueb90' ^ '\uebff'),
                           (char)(27456 ^ 27427),
                           (char)('鴶' ^ '鵃'),
                           (char)('멺' ^ '먗'),
                           (char)('賮' ^ '貋'),
                           (char)(27875 ^ 27789),
                           (char)(26625 ^ 26741),
                           (char)('\uedf2' ^ '\uedd2'),
                           (char)(8731 ^ 8822),
                           (char)('鷥' ^ '鶐'),
                           (char)('\ue066' ^ '\ue015'),
                           (char)(8258 ^ 8246),
                           (char)(17121 ^ 17089),
                           (char)(31118 ^ 31229),
                           (char)(5864 ^ 5788),
                           (char)(24821 ^ 24724),
                           (char)('\ue5f6' ^ '\ue58f'),
                           (char)('锷' ^ '锗'),
                           (char)('\uedc4' ^ '\uedad'),
                           (char)(17413 ^ 17515),
                           (char)('떲' ^ '뗁'),
                           (char)(26523 ^ 26610),
                           (char)(6296 ^ 6396),
                           (char)(13633 ^ 13604),
                           (char)('\ud9f3' ^ '\ud9d3'),
                           (char)('겝' ^ '곭'),
                           (char)('ퟆ' ^ '\ud7aa'),
                           (char)('蒣' ^ '蓖'),
                           (char)('뤎' ^ '륩'),
                           (char)(14319 ^ 14214),
                           (char)('룝' ^ '뢳'),
                           (char)('踢' ^ '踂'),
                           (char)(24030 ^ 23992),
                           (char)(22754 ^ 22669),
                           (char)('裙' ^ '袵'),
                           (char)(14194 ^ 14102),
                           (char)('릋' ^ '맮'),
                           (char)(7874 ^ 7856)
                        }
                     )
                  );
               case 1890385942:
                  String var3 = var1.relativize(var2)
                     .toString()
                     .replace(
                        (char)((30953625 ^ -30953533) + ((30953625 & -30953533) << 1)), (char)((161837595 ^ -161837548) + ((161837595 & -161837548) << 1))
                     );
                  return _str_436b34(25, 1642262654) + var3;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_58(File var0) {
      switch ((7098 * 7099 & 1) != 0 ? -261016265 : 625109182) {
         case -261016265:
            throw null;
         case 625109182:
            Boolean var1 = _jvm_bridge_100(_jvm_bridge_99(var0));

            return ((switch (var1 != null ? 1055769267 : -2088174864) {
               case -2088174864 -> {
                  switch (_jvm_bridge_102(_jvm_bridge_101()) ? 471916675 : 515340213) {
                     case 471916675:
                        switch (var0.isFile() ? -1416533326 : -542833464) {
                           case -1416533326:
                              yield (14406691 ^ -14406690) + ((14406691 & -14406690) << 1);
                              switch (-1834960424) {
                                 case -1834960424:
                                 default:
                                    throw null;
                              }
                           case -542833464:
                              break;
                           default:
                              throw null;
                        }
                     case 515340213:
                        yield 360948206 ^ 360948206;
                     default:
                        throw null;
                  }
               }
               case 1055769267 -> {
                  yield var1;
                  switch (-1163172425) {
                     case -1163172425:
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

   private static byte[] _native_api_59(File var0) {
      switch ((9282 * 9283 & 1) != 0 ? -1744838997 : 719457775) {
         case -1744838997:
            throw null;
         case 719457775:
            String var1 = _jvm_bridge_103(var0);
            byte[] var2 = _jvm_bridge_104(var1);
            switch (var2 == null ? 1598877031 : -172864499) {
               case 1598877031:
                  switch (_jvm_bridge_105(var1) == null ? 1548402852 : 1195502611) {
                     case 1195502611:
                        break;
                     case 1548402852:
                        switch (_jvm_bridge_107(_jvm_bridge_106()) ? 1095061845 : 820560491) {
                           case 820560491:
                              return var2;
                           case 1095061845:
                              switch (var0.isFile() ? -370624107 : 981063345) {
                                 case -370624107:
                                    var2 = Files.readAllBytes(var0.toPath());
                                    _jvm_bridge_108(var1, var2);
                                    var2 = _jvm_bridge_109(var1);
                                    return var2;
                                 case 981063345:
                                    return var2;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -172864499:
                  return var2;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_60(File var0) {
      switch ((6862 * 6863 & 1) != 0 ? 2027761049 : 1810430829) {
         case 1810430829:
            byte[] var1 = _jvm_bridge_110(var0);

            return switch (var1 == null ? 510270347 : 620467821) {
               case 510270347 -> {
                  yield null;
                  switch (537140386) {
                     case 537140386:
                     default:
                        throw null;
                  }
               }
               case 620467821 -> new String(var1, StandardCharsets.UTF_8);
               default -> throw null;
            };
         case 2027761049:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_61(File var0, byte[] var1) {
      switch ((3868 * 3869 & 1) != 0 ? 2058877175 : 86105590) {
         case 86105590:
            _jvm_bridge_112(_jvm_bridge_111(var0), var1);
            return;
         case 2058877175:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_62(File var0, String var1) {
      switch ((4206 * 4207 & 1) != 0 ? 1829963061 : 1825045758) {
         case 1825045758:
            _jvm_bridge_114(_jvm_bridge_113(var0), var1);
            return;
         case 1829963061:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_63(File var0, String var1) {
      switch ((3465 * 3466 & 1) != 0 ? 66923547 : -1706112170) {
         case -1706112170:
            _jvm_bridge_115(var0);
            _jvm_bridge_118(_jvm_bridge_116(var0), _jvm_bridge_117(var1));
            return;
         case 66923547:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_64(String var0, String var1) {
      switch ((8665 * 8666 & 1) != 0 ? 1160086140 : 1519013710) {
         case 1160086140:
            throw null;
         case 1519013710:
            String var2 = Objects.toString(var1, "");
            return var2 + var0;
         default:
            throw null;
      }
   }

   private static UnaryOperator _jvm_bridge_65(String var0) {
      return var1 -> _native_api_64(var0, var1);
   }

   private static Connection _jvm_bridge_66(String var0) {
      return SqlStorage.open(var0);
   }

   private static boolean _jvm_bridge_67() {
      return _f_c5e0f6();
   }

   private static Object _jvm_bridge_68() {
      return _f_28fbf();
   }

   private static boolean _jvm_bridge_69() {
      return _f_b8a2c();
   }

   private static byte[] _jvm_bridge_70(String var0) {
      return readBytes(var0);
   }

   private static Connection _jvm_bridge_71() {
      return connection();
   }

   private static String _jvm_bridge_72(String var0) {
      return hash(var0);
   }

   private static Connection _jvm_bridge_73() {
      return connection();
   }

   private static String _jvm_bridge_74(String var0) {
      return hash(var0);
   }

   private static Boolean _jvm_bridge_75(String var0) {
      return state(var0);
   }

   private static Boolean _jvm_bridge_76(String var0) {
      return state(var0);
   }

   private static void _jvm_bridge_77(String var0) {
      delete(var0);
   }

   private static void _jvm_bridge_78(String var0, byte[] var1) {
      writeBytes(var0, var1);
   }

   private static boolean _jvm_bridge_79(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_80() {
      return SqlStorage.mysql();
   }

   private static Connection _jvm_bridge_81() {
      return connection();
   }

   private static String _jvm_bridge_82(String var0) {
      return hash(var0);
   }

   private static boolean _jvm_bridge_83(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_84(String var0, byte[] var1, boolean var2, boolean var3) {
      return writeRecord(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_85() {
      return _f_3c873a();
   }

   private static Connection _jvm_bridge_86() {
      return connection();
   }

   private static boolean _jvm_bridge_87() {
      return SqlStorage.mysql();
   }

   private static String _jvm_bridge_88(String var0) {
      return hash(var0);
   }

   private static String _jvm_bridge_89(String var0) {
      return hash(var0);
   }

   private static String _jvm_bridge_90(String var0) {
      return hash(var0);
   }

   private static Connection _jvm_bridge_91() {
      return connection();
   }

   private static String _jvm_bridge_92(String var0) {
      return hash(var0);
   }

   private static Object _jvm_bridge_93() {
      return _f_c8c9cf();
   }

   private static Connection _jvm_bridge_94() {
      return connection();
   }

   private static boolean _jvm_bridge_95() {
      return SqlStorage.mysql();
   }

   private static boolean _jvm_bridge_96() {
      return SqlStorage.mysql();
   }

   private static SqlSettings _jvm_bridge_97() {
      return SqlStorage.settings();
   }

   private static Path _jvm_bridge_98(SqlSettings var0) {
      return var0.root();
   }

   private static String _jvm_bridge_99(File var0) {
      return key(var0);
   }

   private static Boolean _jvm_bridge_100(String var0) {
      return state(var0);
   }

   private static SqlSettings _jvm_bridge_101() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_102(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static String _jvm_bridge_103(File var0) {
      return key(var0);
   }

   private static byte[] _jvm_bridge_104(String var0) {
      return readBytes(var0);
   }

   private static Boolean _jvm_bridge_105(String var0) {
      return state(var0);
   }

   private static SqlSettings _jvm_bridge_106() {
      return SqlStorage.settings();
   }

   private static boolean _jvm_bridge_107(SqlSettings var0) {
      return var0.importLegacy();
   }

   private static boolean _jvm_bridge_108(String var0, byte[] var1) {
      return importBytes(var0, var1);
   }

   private static byte[] _jvm_bridge_109(String var0) {
      return readBytes(var0);
   }

   private static byte[] _jvm_bridge_110(File var0) {
      return readFile(var0);
   }

   private static String _jvm_bridge_111(File var0) {
      return key(var0);
   }

   private static void _jvm_bridge_112(String var0, byte[] var1) {
      writeBytes(var0, var1);
   }

   private static String _jvm_bridge_113(File var0) {
      return key(var0);
   }

   private static void _jvm_bridge_114(String var0, String var1) {
      write(var0, var1);
   }

   private static byte[] _jvm_bridge_115(File var0) {
      return readFile(var0);
   }

   private static String _jvm_bridge_116(File var0) {
      return key(var0);
   }

   private static UnaryOperator _jvm_bridge_117(String var0) {
      return _lambda_bridge_26(var0);
   }

   private static String _jvm_bridge_118(String var0, UnaryOperator var1) {
      return update(var0, var1);
   }
}
