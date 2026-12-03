package t.me.bruhstudio.bruhfunclan.storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Properties;

final class SqlBackendState {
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
   private static String[] _c_d36011;
   private static byte[][] _b_1712ad;

   private SqlBackendState() {
   }

   static Path file(SqlSettings var0) {
      return _native_api_12(var0);
   }

   static String value(SqlSettings var0, File var1) {
      return _native_api_13(var0, var1);
   }

   static Properties read(SqlSettings var0) throws IOException {
      return _native_api_14(var0);
   }

   static synchronized void check(SqlSettings var0, File var1) throws SQLException {
      _native_api_15(var0, var1);
   }

   static synchronized void record(SqlSettings var0, File var1) throws SQLException {
      _native_api_16(var0, var1);
   }

   private static void _sec_df1e11() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_23db14(int var0, int var1) {
      String var2 = _c_d36011[var0];
      switch (var2 != null ? -1710798547 : -1808254338) {
         case -1808254338:
            byte[] var3 = _b_1712ad[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -118,
               127,
               122,
               26,
               -94,
               6,
               114,
               -62,
               -79,
               121,
               113,
               -26,
               -68,
               100,
               78,
               -85,
               -122,
               -109,
               2,
               105,
               -4,
               -44,
               -25,
               53,
               -83,
               -56,
               -116,
               -18,
               -34,
               7,
               41,
               71
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -850255610 : -285572496) {
                  case -850255610:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1326581494) {
                        case 1326581494:
                           continue;
                        default:
                           throw null;
                     }
                  case -285572496:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d36011[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -1710798547:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_1712ad[0] = new byte[]{
         16,
         57,
         117,
         15,
         123,
         16,
         82,
         -35,
         113,
         122,
         29,
         -3,
         40,
         116,
         103,
         -93,
         91,
         -109,
         39,
         118,
         44,
         -110,
         -60,
         41,
         127,
         -62,
         -87,
         -6,
         15,
         65,
         8,
         84,
         89,
         107,
         87,
         20,
         127,
         15,
         80,
         -104,
         103,
         122,
         91,
         -13,
         122,
         103,
         34,
         -94,
         69,
         -100,
         58,
         112,
         32,
         -37,
         -59,
         40,
         57,
         -38,
         -88,
         -3,
         25,
         65,
         17,
         92,
         76,
         126,
         83,
         20,
         45,
         64,
         76,
         -35,
         99,
         106,
         78,
         -11,
         102,
         101,
         34,
         -91,
         93,
         -43,
         60,
         118,
         41,
         -47,
         -33,
         38,
         111,
         -49,
         -76,
         -15,
         74,
         18,
         17,
         92,
         82,
         124,
         22,
         15,
         100,
         64,
         91,
         -43,
         117,
         107,
         68,
         -68,
         108,
         99,
         118,
         -80,
         28
      };
      _b_1712ad[1] = new byte[]{
         106, -101, 111, -112, 110, -9, 41, 84, 119, -99, 110, 34, 76, -80, 121, 111, 81, 119, 11, -22, 58, 37, -68, -68, 107, 57, -106, 110, 28, -10, 51
      };
      _b_1712ad[2] = new byte[]{
         102,
         99,
         21,
         124,
         126,
         36,
         63,
         -22,
         107,
         87,
         38,
         -55,
         108,
         71,
         77,
         -103,
         88,
         -84,
         70,
         74,
         55,
         -22,
         -28,
         28,
         124,
         -23,
         -42,
         -109,
         65,
         36,
         101,
         33,
         69,
         94,
         56,
         37,
         120,
         57,
         113,
         -32,
         111,
         64,
         51,
         -128,
         108,
         91,
         77,
         -114,
         75,
         -69,
         69,
         74,
         45,
         -19,
         -83,
         18,
         126,
         -10
      };
      _b_1712ad[3] = new byte[]{
         107, -71, -2, -44, 111, -43, -72, 16, 118, -67, -12, 52, 122, -29, -9, 90, 104, 20, -100, -88, 44, 20, 104, -31, 47, 2, 3, 58, 29, -60, -94, -109, 73
      };
      _b_1712ad[4] = new byte[]{69, 6, -113, 125, 46, 106, -116, -87, 49, 91, -119, -128, 41, 12};
      _b_1712ad[5] = new byte[]{108, -78, 87, 30, 92, -49, 11, -58, 87, -95, 77, -20, 70, -95, 99, -65, 46, 89, 58, 109, 24, 13, -52, 61};
      _b_1712ad[6] = new byte[]{-53, -5, 8, -96, -96, -112, 22, 122, -83};
      _b_1712ad[7] = new byte[]{-43, -125, -42, 86, -78, -9, -35};
      _b_1712ad[8] = new byte[]{-36, 81, -31, -16, -32};
      _b_1712ad[9] = new byte[]{42, 69, -50, -121, 2, 61};
   }

   private static Path _native_api_12(SqlSettings var0) {
      switch ((5075 * 5076 & 1) != 0 ? 1538360842 : 1355828169) {
         case 1355828169:
            return _jvm_bridge_18(var0)
               .resolve(
                  new String(
                     new char[]{
                        (char)(6208 ^ 6254),
                        (char)(5808 ^ 5827),
                        (char)('銡' ^ '鋐'),
                        (char)('\udcd2' ^ '\udcbe'),
                        (char)('꪿' ^ 'ꪒ'),
                        (char)(23891 ^ 23857),
                        (char)('\ue370' ^ '\ue311'),
                        (char)('諩' ^ '誊'),
                        (char)(11512 ^ 11411),
                        (char)(18685 ^ 18584),
                        (char)(6022 ^ 6120),
                        (char)('픟' ^ '핻'),
                        (char)('颀' ^ '颭'),
                        (char)('ꌰ' ^ 'ꍃ'),
                        (char)(30698 ^ 30622),
                        (char)(9334 ^ 9239),
                        (char)('칃' ^ '츷'),
                        (char)(13942 ^ 13843),
                        (char)('魜' ^ '魲'),
                        (char)(19548 ^ 19500),
                        (char)(21949 ^ 21967),
                        (char)('쪃' ^ '쫬'),
                        (char)(24490 ^ 24538),
                        (char)(21398 ^ 21491),
                        (char)('겹' ^ '곋'),
                        (char)('횳' ^ '훇'),
                        (char)(21917 ^ 22004),
                        (char)(7204 ^ 7233),
                        (char)(32378 ^ 32265)
                     }
                  )
               );
         case 1538360842:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_13(SqlSettings var0, File var1) {
      if ((9726 * 9727 & 1) != 0) {
         throw null;
      } else {
         Path var2 = _jvm_bridge_19(var0, var1).toAbsolutePath().normalize();
         String var3 = (var2.startsWith(_jvm_bridge_20(var0)) ? _jvm_bridge_21(var0).relativize(var2) : var2)
            .toString()
            .replace((char)((144997691 ^ -144997599) + ((144997691 & -144997599) << 1)), (char)((129298297 ^ -129298250) + ((129298297 & -129298250) << 1)))
            .toLowerCase(Locale.ROOT);
         String var13;
         if (_jvm_bridge_22(var0)) {
            var13 = _jvm_bridge_23(var0).toLowerCase(Locale.ROOT);
            int var10001 = _jvm_bridge_24(var0);
            String var9 = _jvm_bridge_26(var0);
            String var8 = _jvm_bridge_25(var0);
            int var7 = var10001;
            String var6 = var13;
            var13 = var6
               + new String(new char[]{(char)('錁' ^ '錻')})
               + var7
               + new String(new char[]{(char)('閜' ^ '閳')})
               + var8
               + new String(new char[]{(char)('蚮' ^ '蚁')})
               + var9;
         } else {
            var13 = var3;
         }

         String var4 = var13;

         try {
            var13 = _jvm_bridge_27(var0);
            String var12 = HexFormat.of()
               .formatHex(
                  MessageDigest.getInstance(
                        new String(
                           new char[]{
                              (char)('볲' ^ '벡'),
                              (char)('꜄' ^ 'Ꝍ'),
                              (char)('벑' ^ '볐'),
                              (char)(5281 ^ 5260),
                              (char)(12181 ^ 12199),
                              (char)('舊' ^ '舿'),
                              (char)(7053 ^ 7099)
                           }
                        )
                     )
                     .digest(var4.getBytes(StandardCharsets.UTF_8))
               );
            String var11 = var13;
            return var11 + new String(new char[]{(char)(6570 ^ 6544)}) + var12;
         } catch (NoSuchAlgorithmException var10) {
            throw new AssertionError(var10);
         }
      }
   }

   private static Properties _native_api_14(SqlSettings var0) {
      if ((8165 * 8166 & 1) != 0) {
         throw null;
      } else {
         Properties var1 = new Properties();
         Path var2 = _jvm_bridge_28(var0);
         if (Files.isRegularFile(var2)) {
            try (BufferedReader var3 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
               var1.load(var3);
            }
         }

         return var1;
      }
   }

   private static void _native_api_15(SqlSettings var0, File var1) {
      if ((7567 * 7568 & 1) != 0) {
         throw null;
      } else {
         try {
            String var2 = _jvm_bridge_29(var0).getProperty(_jvm_bridge_30(var0, var1));
            String var3 = _jvm_bridge_31(var0, var1);
            if (var2 != null && !var2.equals(var3)) {
               if (!var2.startsWith(
                     new String(
                        new char[]{
                           (char)(30117 ^ 30166),
                           (char)('舖' ^ '艧'),
                           (char)('\ue2de' ^ '\ue2b2'),
                           (char)('쯭' ^ '쮄'),
                           (char)(17861 ^ 17841),
                           (char)('큪' ^ '퀏'),
                           (char)(18234 ^ 18176)
                        }
                     )
                  )
                  || !_jvm_bridge_32(var0)) {
                  String var4 = _jvm_bridge_33(var0, var1);
                  throw new SQLException(
                     new String(
                           new char[]{
                              (char)(6458 ^ 6505),
                              (char)('魩' ^ '鬸'),
                              (char)(32397 ^ 32449),
                              (char)('츨' ^ '츈'),
                              (char)(13861 ^ 13905),
                              (char)(23311 ^ 23406),
                              (char)(31601 ^ 31491),
                              (char)('둈' ^ '됯'),
                              (char)(6695 ^ 6722),
                              (char)('\uea07' ^ '\uea73'),
                              (char)(29423 ^ 29391),
                              (char)('쨽' ^ '쩞'),
                              (char)('쁟' ^ '쀷'),
                              (char)(11755 ^ 11658),
                              (char)('ꡑ' ^ '\ua83f'),
                              (char)('얡' ^ '없'),
                              (char)(21765 ^ 21856),
                              (char)(32096 ^ 32004),
                              (char)('줰' ^ '줐'),
                              (char)(21406 ^ 21496),
                              (char)('낑' ^ '냾'),
                              (char)(25643 ^ 25689),
                              (char)(15901 ^ 15933),
                              (char)('\ue301' ^ '\ue365'),
                              (char)(7896 ^ 7865),
                              (char)('錜' ^ '鍨'),
                              (char)('겺' ^ '곛'),
                              (char)('꒪' ^ 'ꓙ'),
                              (char)('鸾' ^ '鹛'),
                              (char)(19312 ^ 19204),
                              (char)(26954 ^ 26986)
                           }
                        )
                        + var4
                        + _str_23db14(0, 2051827380)
                  );
               }
            }
         } catch (IOException var5) {
            throw new SQLException(_str_23db14(1, -461666909), var5);
         }
      }
   }

   private static void _native_api_16(SqlSettings var0, File var1) {
      if ((1465 * 1466 & 1) != 0) {
         throw null;
      } else {
         try {
            Properties var2 = _jvm_bridge_34(var0);
            String var3 = _jvm_bridge_35(var0, var1);
            String var4 = _jvm_bridge_36(var0, var1);
            if (!var4.equals(var2.getProperty(var3))) {
               var2.setProperty(var3, var4);
               Files.createDirectories(_jvm_bridge_37(var0));
               Path var5 = _jvm_bridge_38(var0)
                  .resolveSibling(
                     new String(
                        new char[]{
                           (char)('ꡏ' ^ 'ꡡ'),
                           (char)('\ue195' ^ '\ue1e6'),
                           (char)(19423 ^ 19374),
                           (char)(11308 ^ 11328),
                           (char)('퉥' ^ '퉈'),
                           (char)(5626 ^ 5528),
                           (char)('耩' ^ '聈'),
                           (char)(32320 ^ 32291),
                           (char)(10162 ^ 10201),
                           (char)(26924 ^ 26953),
                           (char)(6885 ^ 6795),
                           (char)('跼' ^ '趘'),
                           (char)('蝼' ^ '蝑'),
                           (char)(22084 ^ 22071),
                           (char)('餠' ^ '饔'),
                           (char)(12895 ^ 12862),
                           (char)('锵' ^ '镁'),
                           (char)(31867 ^ 31774),
                           (char)('\ud997' ^ '\ud9b9'),
                           (char)(32022 ^ 32102),
                           (char)('铒' ^ '钠'),
                           (char)('軃' ^ '躬'),
                           (char)('킥' ^ '탕'),
                           (char)(10153 ^ 10188),
                           (char)('这' ^ '辫'),
                           (char)('콄' ^ '켰'),
                           (char)(17508 ^ 17421),
                           (char)(10254 ^ 10347),
                           (char)(9350 ^ 9461),
                           (char)(4456 ^ 4422),
                           (char)('\ue809' ^ '\ue87d'),
                           (char)('\ud9fb' ^ '\ud996'),
                           (char)('\ud9f7' ^ '\ud987')
                        }
                     )
                  );

               try (BufferedWriter var6 = Files.newBufferedWriter(var5, StandardCharsets.UTF_8)) {
                  var2.store(var6, _str_23db14(2, 1176718783));
               }

               try {
                  Path var13 = _jvm_bridge_39(var0);
                  CopyOption[] var14 = new CopyOption[-158968868 + 158968870];
                  var14[695216568 ^ 695216568] = StandardCopyOption.ATOMIC_MOVE;
                  var14[985238035 ^ 985238034] = StandardCopyOption.REPLACE_EXISTING;
                  Files.move(var5, var13, var14);
               } catch (AtomicMoveNotSupportedException var10) {
                  Path var10001 = _jvm_bridge_40(var0);
                  CopyOption[] var10002 = new CopyOption[-194462771 + 194462772];
                  var10002[(176961210 ^ -176961210) + ((176961210 & -176961210) << 1)] = StandardCopyOption.REPLACE_EXISTING;
                  Files.move(var5, var10001, var10002);
               }
            }
         } catch (IOException var12) {
            throw new SQLException(_str_23db14(3, -1595234398), var12);
         }
      }
   }

   private static void _native_clinit_17() {
      _c_d36011 = new String[10];
      _b_1712ad = new byte[10][];
      _str_chunk_0();
      _sec_df1e11();
   }

   private static Path _jvm_bridge_18(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_19(SqlSettings var0, File var1) {
      return var0.sqliteFile(var1);
   }

   private static Path _jvm_bridge_20(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_21(SqlSettings var0) {
      return var0.root();
   }

   private static boolean _jvm_bridge_22(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_23(SqlSettings var0) {
      return var0.host();
   }

   private static int _jvm_bridge_24(SqlSettings var0) {
      return var0.port();
   }

   private static String _jvm_bridge_25(SqlSettings var0) {
      return var0.database();
   }

   private static String _jvm_bridge_26(SqlSettings var0) {
      return var0.tablePrefix();
   }

   private static String _jvm_bridge_27(SqlSettings var0) {
      return var0.backend();
   }

   private static Path _jvm_bridge_28(SqlSettings var0) {
      return file(var0);
   }

   private static Properties _jvm_bridge_29(SqlSettings var0) {
      return read(var0);
   }

   private static String _jvm_bridge_30(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_31(SqlSettings var0, File var1) {
      return value(var0, var1);
   }

   private static boolean _jvm_bridge_32(SqlSettings var0) {
      return var0.mysql();
   }

   private static String _jvm_bridge_33(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static Properties _jvm_bridge_34(SqlSettings var0) {
      return read(var0);
   }

   private static String _jvm_bridge_35(SqlSettings var0, File var1) {
      return var0.dataset(var1);
   }

   private static String _jvm_bridge_36(SqlSettings var0, File var1) {
      return value(var0, var1);
   }

   private static Path _jvm_bridge_37(SqlSettings var0) {
      return var0.root();
   }

   private static Path _jvm_bridge_38(SqlSettings var0) {
      return file(var0);
   }

   private static Path _jvm_bridge_39(SqlSettings var0) {
      return file(var0);
   }

   private static Path _jvm_bridge_40(SqlSettings var0) {
      return file(var0);
   }
}
