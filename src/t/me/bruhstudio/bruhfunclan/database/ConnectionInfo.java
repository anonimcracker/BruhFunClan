package t.me.bruhstudio.bruhfunclan.database;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record ConnectionInfo(boolean isMySQL, String host, int port, String database, String user, String password) {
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
   private static String[] _c_55f1ed;
   private static byte[][] _b_8550a3;

   @Override
   public final String toString() {
      return this._native_api_14();
   }

   @Override
   public final int hashCode() {
      return this._native_api_15();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_16(var1);
   }

   public boolean isMySQL() {
      return this._native_api_17();
   }

   public String host() {
      return this._native_api_18();
   }

   public int port() {
      return this._native_api_19();
   }

   public String database() {
      return this._native_api_20();
   }

   public String user() {
      return this._native_api_21();
   }

   public String password() {
      return this._native_api_22();
   }

   private static void _sec_3d35ca() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_2c1503(int var0, int var1) {
      String var2 = _c_55f1ed[var0];
      switch (var2 != null ? 1933978648 : 1669982148) {
         case 1669982148:
            byte[] var3 = _b_8550a3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               68,
               50,
               27,
               -25,
               91,
               95,
               -18,
               24,
               -18,
               90,
               60,
               -78,
               71,
               -53,
               69,
               -34,
               -62,
               31,
               -47,
               -86,
               -114,
               73,
               44,
               100,
               121,
               -108,
               -48,
               -123,
               101,
               -15,
               32,
               16
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1343031904 : -1966241741) {
                  case -1966241741:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_55f1ed[var0] = var7;
                     return var7;
                  case 1343031904:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-893482671) {
                        case -893482671:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1933978648:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8550a3[0] = new byte[]{-113, 97, 23, -16, -45, 25, -23, 3, 106, 82, 61, -92, -42, -119};
      _b_8550a3[1] = new byte[]{-2, -10, 49, 98, -7, -97, -112, -99, 84, -117, 7, 57, -31, 7, 111, 75, 54, -36, -18, 47, 54, -103, 0, -19};
      _b_8550a3[2] = new byte[]{120, -44, 109, -36, 36, -85, -114, 33, -113};
      _b_8550a3[3] = new byte[]{30, -84, -77, 42, 78, -52, 69};
      _b_8550a3[4] = new byte[]{13, -124, -49, -116, 6};
      _b_8550a3[5] = new byte[]{-116, -69, 16, -22, -109, -41};
   }

   private String _native_api_14() {
      switch ((6155 * 6156 & 1) != 0 ? 1042342946 : -616381902) {
         case -616381902:
            return _jvm_bridge_24(this);
         case 1042342946:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_15() {
      switch ((4285 * 4286 & 1) != 0 ? 2004456484 : -97384612) {
         case -97384612:
            return _jvm_bridge_25(this);
         case 2004456484:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_16(Object var1) {
      switch ((942 * 943 & 1) != 0 ? -604754893 : 734549301) {
         case -604754893:
            throw null;
         case 734549301:
            return _jvm_bridge_26(this, var1);
         default:
            throw null;
      }
   }

   private boolean _native_api_17() {
      switch ((5546 * 5547 & 1) != 0 ? -827451468 : 233158225) {
         case -827451468:
            throw null;
         case 233158225:
            return this.isMySQL;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((1634 * 1635 & 1) != 0 ? -1280859890 : -407089877) {
         case -1280859890:
            throw null;
         case -407089877:
            return this.host;
         default:
            throw null;
      }
   }

   private int _native_api_19() {
      switch ((5090 * 5091 & 1) != 0 ? -1765387456 : -2094393216) {
         case -2094393216:
            return this.port;
         case -1765387456:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_20() {
      switch ((3647 * 3648 & 1) != 0 ? 2052187422 : -129796941) {
         case -129796941:
            return this.database;
         case 2052187422:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_21() {
      switch ((9669 * 9670 & 1) != 0 ? -564943832 : -816585987) {
         case -816585987:
            return this.user;
         case -564943832:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_22() {
      switch ((2635 * 2636 & 1) != 0 ? 1299090804 : 1711270505) {
         case 1299090804:
            throw null;
         case 1711270505:
            return this.password;
         default:
            throw null;
      }
   }

   private static void _native_clinit_23() {
      _c_55f1ed = new String[6];
      _b_8550a3 = new byte[6][];
      _str_chunk_0();
      _sec_3d35ca();
   }

   private static String _jvm_bridge_24(ConnectionInfo var0) {
      return ("ConnectionInfo[isMySQL=" + (var0).isMySQL() + ", host=" + (var0).host() + ", port=" + (var0).port() + ", database=" + (var0).database() + ", user=" + (var0).user() + ", password=" + (var0).password() + "]");
   }

   private static int _jvm_bridge_25(ConnectionInfo var0) {
      return java.util.Objects.hash((var0).isMySQL(), (var0).host(), (var0).port(), (var0).database(), (var0).user(), (var0).password());
   }

   private static boolean _jvm_bridge_26(ConnectionInfo var0, Object var1) {
      return ((var1) instanceof ConnectionInfo _o && java.util.Objects.equals((var0).isMySQL(), _o.isMySQL()) && java.util.Objects.equals((var0).host(), _o.host()) && java.util.Objects.equals((var0).port(), _o.port()) && java.util.Objects.equals((var0).database(), _o.database()) && java.util.Objects.equals((var0).user(), _o.user()) && java.util.Objects.equals((var0).password(), _o.password()));
   }
}
