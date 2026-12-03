package t.me.bruhstudio.bruhfunclan.storage;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import t.me.bruhstudio.sqlopt.SqlPragmaHelper;

public final class SqlHikariDataSource extends HikariDataSource {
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
   private final File dataset = SqlStorage.file(
      new String(
         new char[]{
            (char)(4751 ^ 4812),
            (char)(18615 ^ 18651),
            (char)('\ue2d1' ^ '\ue2b0'),
            (char)(23951 ^ 24033),
            (char)('\ue725' ^ '\ue756'),
            (char)('芯' ^ '苫'),
            (char)(31862 ^ 31767),
            (char)(9121 ^ 9173),
            (char)('蒧' ^ '蓆'),
            (char)(15707 ^ 15673),
            (char)(10111 ^ 10014),
            (char)('덐' ^ '댣'),
            (char)('\uedcd' ^ '\ueda8'),
            (char)('뚓' ^ '뚽'),
            (char)('飀' ^ '颤'),
            (char)(15342 ^ 15244)
         }
      )
   );
   private volatile boolean stopped;
   private static String[] _c_fa0e58;
   private static byte[][] _b_cad053;

   public SqlHikariDataSource(HikariConfig var1) {
   }

   public Connection getConnection() throws SQLException {
      return SqlPragmaHelper.tune(this._native_api_11());
   }

   public Connection getConnection(String var1, String var2) throws SQLException {
      return SqlPragmaHelper.tune(this._native_api_12(var1, var2));
   }

   public boolean isClosed() {
      return this._native_api_13();
   }

   public void close() {
      this._native_api_14();
   }

   public String getJdbcUrl() {
      return this._native_api_15();
   }

   private static void _sec_d8241a() {
   }

   static {
      _native_clinit_16();
   }

   private static String _str_7c174d(int var0, int var1) {
      String var2 = _c_fa0e58[var0];
      switch (var2 != null ? -1531064438 : 1823726470) {
         case -1531064438:
            return var2;
         case 1823726470:
            byte[] var3 = _b_cad053[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               108,
               55,
               30,
               -54,
               104,
               15,
               94,
               -91,
               109,
               -6,
               -124,
               -66,
               107,
               -113,
               -12,
               -29,
               42,
               94,
               -50,
               59,
               95,
               -114,
               -103,
               -109,
               -116,
               64,
               20,
               -38,
               -20,
               5,
               88,
               44
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 839219674 : -359851110) {
                  case -359851110:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fa0e58[var0] = var7;
                     return var7;
                  case 839219674:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1425664236) {
                        case 1425664236:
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
      _b_cad053[0] = new byte[]{48, 41, 119, -106, 119, 4, 60, -11, 126, -65, -32, -29, 109, -128};
      _b_cad053[1] = new byte[]{-37, -21, 83, 4, -57, -41, 71, 107, -38, 51, -40, 126, -64, 91, -71, 61, -45, -123, -106, -11, -22, 70, -46, 81};
      _b_cad053[2] = new byte[]{-118, -126, 13, -70, -51, -88, 91, -41, -42};
      _b_cad053[3] = new byte[]{-58, 3, -45, 76, -115, 54, -112};
      _b_cad053[4] = new byte[]{94, -43, -87, -22, 78};
      _b_cad053[5] = new byte[]{81, 81, 118, -116, 85, 104};
   }

   private Connection _native_api_11() {
      switch ((1988 * 1989 & 1) != 0 ? 1549710561 : -528510372) {
         case -528510372:
            switch (this.stopped ? -270470879 : 1200043265) {
               case -270470879:
                  throw new SQLException(
                     new String(
                        new char[]{
                           (char)('둃' ^ '됐'),
                           (char)(9104 ^ 9153),
                           (char)('鷅' ^ '鶉'),
                           (char)(12482 ^ 12514),
                           (char)('\uda9a' ^ '\udafe'),
                           (char)('\ue660' ^ '\ue601'),
                           (char)('ꌨ' ^ 'ꍜ'),
                           (char)('\uee56' ^ '\uee37'),
                           (char)(16176 ^ 16144),
                           (char)('왏' ^ '옼'),
                           (char)(22877 ^ 22834),
                           (char)(30385 ^ 30404),
                           (char)('졐' ^ '젢'),
                           (char)(24783 ^ 24748),
                           (char)(24662 ^ 24627),
                           (char)('鳡' ^ '鳁'),
                           (char)('蔇' ^ '蕤'),
                           (char)('썚' ^ '쌶'),
                           (char)(21215 ^ 21168),
                           (char)('샟' ^ '사'),
                           (char)(13678 ^ 13579),
                           (char)('픳' ^ '핗')
                        }
                     )
                  );
               case 1200043265:
                  return _jvm_bridge_17(this.dataset);
               default:
                  throw null;
            }
         case 1549710561:
            throw null;
         default:
            throw null;
      }
   }

   private Connection _native_api_12(String var1, String var2) {
      switch ((8060 * 8061 & 1) != 0 ? 1186178564 : -881189672) {
         case -881189672:
            return _jvm_bridge_18(this);
         case 1186178564:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_13() {
      switch ((4437 * 4438 & 1) != 0 ? -245197730 : 139885970) {
         case -245197730:
            throw null;
         case 139885970:
            return this.stopped;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((1860 * 1861 & 1) != 0 ? -1160982577 : -165156174) {
         case -1160982577:
            throw null;
         case -165156174:
            this.stopped = ((699294378 ^ 699294379) != 0);
            _jvm_bridge_19();
            return;
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((5017 * 5018 & 1) != 0 ? -47134511 : -1347267242) {
         case -1347267242:
            return _jvm_bridge_20(this.dataset);
         case -47134511:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_16() {
      _c_fa0e58 = new String[6];
      _b_cad053 = new byte[6][];
      _str_chunk_0();
      _sec_d8241a();
   }

   private static Connection _jvm_bridge_17(File var0) {
      return SqlStorage.open(var0);
   }

   private static Connection _jvm_bridge_18(SqlHikariDataSource var0) {
      return var0.getConnection();
   }

   private static void _jvm_bridge_19() {
      SqlStorage.close();
   }

   private static String _jvm_bridge_20(File var0) {
      return SqlStorage.url(var0);
   }
}
