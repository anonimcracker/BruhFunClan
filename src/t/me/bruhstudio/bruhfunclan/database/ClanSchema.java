package t.me.bruhstudio.bruhfunclan.database;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.HandleConsumer;
import org.jdbi.v3.core.Jdbi;

public final class ClanSchema {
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
   private static final ClanSchema.Column[] CLAN_COLUMNS = new ClanSchema.Column[]{
      new ClanSchema.Column(_str_e36bcd(1, -1996889555), _str_e36bcd(2, 715182879)),
      new ClanSchema.Column(_str_e36bcd(3, -865520042), _str_e36bcd(4, 1846760400)),
      new ClanSchema.Column(_str_e36bcd(5, 31204609), _str_e36bcd(6, -1551731037))
   };
   private static final ClanSchema.Column[] MEMBER_COLUMNS = new ClanSchema.Column[]{
      new ClanSchema.Column(_str_e36bcd(7, 1162589035), _str_e36bcd(4, 1846760400)),
      new ClanSchema.Column(_str_e36bcd(8, -411728272), _str_e36bcd(4, 1846760400)),
      new ClanSchema.Column(_str_e36bcd(9, -1723989093), _str_e36bcd(10, 954513179)),
      new ClanSchema.Column(_str_e36bcd(11, -626194577), _str_e36bcd(10, 954513179)),
      new ClanSchema.Column(_str_e36bcd(5, 31204609), _str_e36bcd(6, -1551731037)),
      new ClanSchema.Column(_str_e36bcd(3, -865520042), _str_e36bcd(4, 1846760400))
   };
   private static String[] _c_eeea0d = new String[18];
   private static byte[][] _b_e7aee7 = new byte[18][];

   private ClanSchema() {
   }

   public static void kolbasa9164320578(Jdbi var0) {
      switch ((5163 * 5164 & 1) != 0 ? 2044668392 : 227192538) {
         case 227192538:
            _jvm_bridge_16(var0, _jvm_bridge_15());
            return;
         case 2044668392:
            throw null;
         default:
            throw null;
      }
   }

   private static void kolbasa4635802791(Connection var0, String var1, ClanSchema.Column[] var2) throws SQLException {
      if ((3925 * 3926 & 1) != 0) {
         throw null;
      } else {
         Set var3 = _jvm_bridge_17(var0, var1);
         ClanSchema.Column[] var4 = var2;
         int var5 = var2.length;

         for (int var6 = -223946480 + 223946480; var6 < var5; var6++) {
            ClanSchema.Column var7 = var4[var6];
            if (!var3.contains(_jvm_bridge_18(var7))) {
               try (Statement var8 = var0.createStatement()) {
                  String var13 = _jvm_bridge_20(var7);
                  String var12 = _jvm_bridge_19(var7);
                  var8.executeUpdate(
                     new String(
                           new char[]{
                              (char)(17342 ^ 17407),
                              (char)(23208 ^ 23268),
                              (char)(24503 ^ 24547),
                              (char)('녣' ^ '넦'),
                              (char)(30327 ^ 30245),
                              (char)('ꑩ' ^ 'ꑉ'),
                              (char)(29180 ^ 29096),
                              (char)(16637 ^ 16572),
                              (char)(13641 ^ 13579),
                              (char)('웭' ^ '욡'),
                              (char)('튤' ^ '틡'),
                              (char)('\udec4' ^ '\udee4')
                           }
                        )
                        + var1
                        + new String(
                           new char[]{
                              (char)(12821 ^ 12853),
                              (char)(15611 ^ 15546),
                              (char)(30863 ^ 30923),
                              (char)(18020 ^ 17952),
                              (char)(4619 ^ 4651),
                              (char)(29552 ^ 29491),
                              (char)(11394 ^ 11469),
                              (char)('\uebaf' ^ '\uebe3'),
                              (char)(11885 ^ 11832),
                              (char)('벅' ^ '볈'),
                              (char)('胀' ^ '肎'),
                              (char)(13720 ^ 13752)
                           }
                        )
                        + var12
                        + _str_e36bcd(0, 382658536)
                        + var13
                  );
               } catch (SQLException var16) {
                  if (!_jvm_bridge_21(var0, var1).contains(_jvm_bridge_22(var7))) {
                     throw var16;
                  }
               }
            }
         }
      }
   }

   private static Set<String> kolbasa6845739012(Connection var0, String var1) throws SQLException {
      if ((4106 * 4107 & 1) != 0) {
         throw null;
      } else {
         HashSet var12;
         try (
            Statement var2 = var0.createStatement();
            ResultSet var3 = var2.executeQuery(
               new String(
                     new char[]{
                        (char)(19488 ^ 19571),
                        (char)(18706 ^ 18775),
                        (char)(8238 ^ 8290),
                        (char)('ꡦ' ^ 'ꠣ'),
                        (char)('鵢' ^ '鴡'),
                        (char)('\udb9f' ^ '\udbcb'),
                        (char)('ꐨ' ^ 'ꐈ'),
                        (char)(29633 ^ 29675),
                        (char)(5537 ^ 5505),
                        (char)('턶' ^ '텰'),
                        (char)(18623 ^ 18669),
                        (char)('閐' ^ '闟'),
                        (char)(18302 ^ 18227),
                        (char)('\ue8fb' ^ '\ue8db')
                     }
                  )
                  + var1
                  + new String(
                     new char[]{
                        (char)(10821 ^ 10853),
                        (char)(10624 ^ 10711),
                        (char)('酸' ^ '鄰'),
                        (char)('韋' ^ '鞎'),
                        (char)('\ud8d6' ^ '\ud884'),
                        (char)('軪' ^ '躯'),
                        (char)(16079 ^ 16111),
                        (char)('Ꚓ' ^ 'ꚣ'),
                        (char)('\uea87' ^ '\ueaa7'),
                        (char)(27262 ^ 27203),
                        (char)('잹' ^ '잙'),
                        (char)(7642 ^ 7658)
                     }
                  )
            );
         ) {
            ResultSetMetaData var4 = var3.getMetaData();
            HashSet var5 = new HashSet();

            for (int var6 = -718793954 ^ -718793953; var6 <= var4.getColumnCount(); var6++) {
               var5.add(var4.getColumnName(var6).toLowerCase(Locale.ROOT));
            }

            var12 = var5;
         }

         return var12;
      }
   }

   private static void kolbasa2631054879(Handle var0) throws RuntimeException {
      if ((2396 * 2397 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_25(
               _jvm_bridge_23(var0),
               new String(new char[]{(char)('貹' ^ '賚'), (char)('鵓' ^ '鴿'), (char)(24423 ^ 24326), (char)('\udf0c' ^ '\udf62'), (char)(6229 ^ 6182)}),
               _jvm_bridge_24()
            );
            _jvm_bridge_28(
               _jvm_bridge_26(var0),
               new String(
                  new char[]{
                     (char)(31440 ^ 31411),
                     (char)(32398 ^ 32482),
                     (char)(12224 ^ 12193),
                     (char)('\udc3b' ^ '\udc55'),
                     (char)(9002 ^ 9077),
                     (char)('쵭' ^ '촀'),
                     (char)(24648 ^ 24621),
                     (char)(9926 ^ 9899),
                     (char)(5288 ^ 5322),
                     (char)(14344 ^ 14445),
                     (char)('鲧' ^ '鳕'),
                     (char)('ꀊ' ^ 'ꁹ')
                  }
               ),
               _jvm_bridge_27()
            );
         } catch (SQLException var2) {
            throw new IllegalStateException(
               new String(
                  new char[]{
                     (char)(11230 ^ 12227),
                     (char)(19408 ^ 20453),
                     (char)('씻' ^ '씛'),
                     (char)('頯' ^ '鱬'),
                     (char)('\udbaf' ^ '\udf9b'),
                     (char)(5859 ^ 4819),
                     (char)('놤' ^ '떟'),
                     (char)('\ued60' ^ '\ue95e'),
                     (char)(28716 ^ 29805),
                     (char)(12390 ^ 13354),
                     (char)('ꪰ' ^ 'ꪐ'),
                     (char)('薄' ^ '膺'),
                     (char)(13191 ^ 14262),
                     (char)(13701 ^ 12728),
                     (char)('\uda24' ^ '\ude1a'),
                     (char)('\ueb56' ^ '\uef64'),
                     (char)('\udc1e' ^ '\ud826'),
                     (char)('\ueb9b' ^ '\uefd9'),
                     (char)('켮' ^ '쭢'),
                     (char)('\ue667' ^ '\ue647'),
                     (char)(9719 ^ 8630),
                     (char)('衐' ^ '谒'),
                     (char)('쾌' ^ '쯌'),
                     (char)('\ued0b' ^ '\ue948'),
                     (char)('킖' ^ '풬'),
                     (char)('ꜜ' ^ 'ꍞ'),
                     (char)('잇' ^ '쏄'),
                     (char)('묨' ^ '뽨'),
                     (char)(30192 ^ 29107),
                     (char)('\udf91' ^ '\udfb1'),
                     (char)('鿰' ^ '鯁'),
                     (char)(4910 ^ 5918),
                     (char)('럘' ^ '돯'),
                     (char)(16772 ^ 17871),
                     (char)('텤' ^ '텄'),
                     (char)(30286 ^ 29300),
                     (char)(19481 ^ 18466),
                     (char)(13208 ^ 14248),
                     (char)('퍥' ^ '흘'),
                     (char)('큖' ^ '푨'),
                     (char)('\udb61' ^ '\udf53')
                  }
               ),
               var2
            );
         }
      }
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_7c09a9();
   }

   private static HandleConsumer _lambda_bridge_6() {
      return _jvm_bridge_29();
   }

   private static void _sec_7c09a9() {
   }

   private static ClanSchema.Column[] _f_fb9bf9() {
      return CLAN_COLUMNS;
   }

   private static ClanSchema.Column[] _f_c8085() {
      return MEMBER_COLUMNS;
   }

   private static String _str_e36bcd(int var0, int var1) {
      String var2 = _c_eeea0d[var0];
      switch (var2 != null ? -1511795891 : 96383097) {
         case -1511795891:
            return var2;
         case 96383097:
            byte[] var3 = _b_e7aee7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -10,
               0,
               119,
               -7,
               -24,
               11,
               -106,
               -49,
               -122,
               73,
               -104,
               7,
               -44,
               -59,
               -113,
               99,
               -32,
               87,
               95,
               -109,
               -15,
               74,
               -93,
               108,
               88,
               -19,
               70,
               72,
               59,
               95,
               -10,
               -94
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -78608562 : -2109052599) {
                  case -2109052599:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_eeea0d[var0] = var7;
                     return var7;
                  case -78608562:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (931125020) {
                        case 931125020:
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
      _b_e7aee7[0] = new byte[]{62};
      _b_e7aee7[1] = new byte[]{-70, -114, -30, 8, -102, -115, 14, 42, -54, -52, 4};
      _b_e7aee7[2] = new byte[]{-67, -102, -103, -118, -66, -106, 98, -59, -41, -43, 108, 13, -123, 67, 99, 5, -33, -64, -70, -1, -81, -52, 79, 18, 103, 14};
      _b_e7aee7[3] = new byte[]{-57, 90, 113, 66};
      _b_e7aee7[4] = new byte[]{114, 26, 42, -50, 113, 22, -47, -127, 24, 85, -33, 73, 74, -61, -48, 65, 16, 64, 9, -69, 96, 76, -4, 86, -88, -113};
      _b_e7aee7[5] = new byte[]{-108, 74, -57, -105, -101};
      _b_e7aee7[6] = new byte[]{3, 55, -89, 25, 3, 60, 70, 68, 20, 13, 51, -124, 51, -10, 75, -127, 22, 109, -119, 16, 28, 105, 109, -125};
      _b_e7aee7[7] = new byte[]{-2, -33, 93, -46, -36, -37, -75, -21, -103, -91, -66, 39, -52, 5, -91, 65, -18};
      _b_e7aee7[8] = new byte[]{-27, -22, 99, 112, -57, -18, -117, 73, -126, -112, -101, -119, -63, 52};
      _b_e7aee7[9] = new byte[]{12, 117, 40, 9, 31, 105, -54, 58, 120, 21, -50, -15, 34, -93, -62};
      _b_e7aee7[10] = new byte[]{-71, -14, -53, -107};
      _b_e7aee7[11] = new byte[]{-23, 117, -65, 69, -18, 116};
      _b_e7aee7[12] = new byte[]{-16, 37, 71, -32, -83, 59, -83, -38, -49, 55, -91, 31, -120, -15};
      _b_e7aee7[13] = new byte[]{-116, 106, 35, -114, -118, 101, -106, -72, -4, 54, -35, 126, -78, -89, -37, 4, -44, 58, 30, -28, -119, 52, -15, 23};
      _b_e7aee7[14] = new byte[]{-32, -10, -61, 61, -67, -17, 52, 9, -51};
   }

   private static void _str_chunk_1() {
      _b_e7aee7[15] = new byte[]{-1, 39, -100, -49, -82, 33, 126};
      _b_e7aee7[16] = new byte[]{108, 66, -82, 109, 102};
      _b_e7aee7[17] = new byte[]{32, -112, 98, 6, 62, -102};
   }

   private static HandleConsumer _jvm_bridge_15() {
      return _lambda_bridge_6();
   }

   private static void _jvm_bridge_16(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static Set _jvm_bridge_17(Connection var0, String var1) {
      return kolbasa6845739012(var0, var1);
   }

   private static String _jvm_bridge_18(ClanSchema.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_19(ClanSchema.Column var0) {
      return var0.name();
   }

   private static String _jvm_bridge_20(ClanSchema.Column var0) {
      return var0.type();
   }

   private static Set _jvm_bridge_21(Connection var0, String var1) {
      return kolbasa6845739012(var0, var1);
   }

   private static String _jvm_bridge_22(ClanSchema.Column var0) {
      return var0.name();
   }

   private static Connection _jvm_bridge_23(Handle var0) {
      return var0.getConnection();
   }

   private static ClanSchema.Column[] _jvm_bridge_24() {
      return _f_fb9bf9();
   }

   private static void _jvm_bridge_25(Connection var0, String var1, ClanSchema.Column[] var2) {
      kolbasa4635802791(var0, var1, var2);
   }

   private static Connection _jvm_bridge_26(Handle var0) {
      return var0.getConnection();
   }

   private static ClanSchema.Column[] _jvm_bridge_27() {
      return _f_c8085();
   }

   private static void _jvm_bridge_28(Connection var0, String var1, ClanSchema.Column[] var2) {
      kolbasa4635802791(var0, var1, var2);
   }

   private static HandleConsumer _jvm_bridge_29() {
      return ClanSchema::kolbasa2631054879;
   }

   private static record Column(String name, String type) {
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
      private static String[] _c_a3a510;
      private static byte[][] _b_1477ef;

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

      public String name() {
         return this._native_api_13();
      }

      public String type() {
         return this._native_api_14();
      }

      private static void _sec_6bfc12() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_243bdf(int var0, int var1) {
         String var2 = _c_a3a510[var0];
         switch (var2 != null ? 2094473149 : 1437063514) {
            case 1437063514:
               byte[] var3 = _b_1477ef[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -124,
                  -97,
                  93,
                  42,
                  -30,
                  106,
                  58,
                  100,
                  109,
                  -110,
                  17,
                  58,
                  104,
                  -5,
                  -53,
                  -15,
                  109,
                  59,
                  -103,
                  43,
                  -74,
                  8,
                  -72,
                  -103,
                  -121,
                  126,
                  -16,
                  -18,
                  68,
                  79,
                  -5,
                  -99
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1222596841 : 1671103366) {
                     case -1222596841:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (48720239) {
                           case 48720239:
                              continue;
                           default:
                              throw null;
                        }
                     case 1671103366:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_a3a510[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 2094473149:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_1477ef[0] = new byte[]{-1, 117, -28, 42, -38, -107, -120, 104, 89, 35, -91, 59, 73, 0};
         _b_1477ef[1] = new byte[]{67, -62, -62, -72, 61, 51, -15, -10, -86, -38, -97, -90, -77, -82, 84, 115, -28, 97, 19, -71, 115, 65, 33, 7};
         _b_1477ef[2] = new byte[]{111, -119, -100, 6, 74, 110, -19, 74, -37};
         _b_1477ef[3] = new byte[]{81, -124, 69, -16, 120, 124, 33};
         _b_1477ef[4] = new byte[]{11, -29, 62, 86, 121};
         _b_1477ef[5] = new byte[]{38, -111, -32, 48, 64, 101};
      }

      private String _native_api_10() {
         switch ((1639 * 1640 & 1) != 0 ? -2084815591 : -617363384) {
            case -2084815591:
               throw null;
            case -617363384:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((3478 * 3479 & 1) != 0 ? 442602628 : -1030082239) {
            case -1030082239:
               return _jvm_bridge_17(this);
            case 442602628:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((3647 * 3648 & 1) != 0 ? -177075039 : -1955608792) {
            case -1955608792:
               return _jvm_bridge_18(this, var1);
            case -177075039:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_13() {
         switch ((8744 * 8745 & 1) != 0 ? 856656857 : -1107090972) {
            case -1107090972:
               return this.name;
            case 856656857:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((5600 * 5601 & 1) != 0 ? 1153680478 : 668981688) {
            case 668981688:
               return this.type;
            case 1153680478:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_a3a510 = new String[6];
         _b_1477ef = new byte[6][];
         _str_chunk_0();
         _sec_6bfc12();
      }

      private static String _jvm_bridge_16(ClanSchema.Column var0) {
         return ("ClanSchema.Column[name=" + (var0).name() + ", type=" + (var0).type() + "]");
      }

      private static int _jvm_bridge_17(ClanSchema.Column var0) {
         return java.util.Objects.hash((var0).name(), (var0).type());
      }

      private static boolean _jvm_bridge_18(ClanSchema.Column var0, Object var1) {
         return ((var1) instanceof ClanSchema.Column _o && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).type(), _o.type()));
      }
   }
}
