package t.me.bruhstudio.bruhfunclan.database.entity;

import java.beans.ConstructorProperties;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;

public record TopEntry(int top, String clanName, String ownerId, int exp) {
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
   private static String[] _c_a139ab;
   private static byte[][] _b_1d3df3;

   @ConstructorProperties({"top", "name", "clan_id", "exp"})
   public TopEntry(int top, String clanName, String ownerId, int exp) {
      this.top = top;
      this.clanName = clanName;
      this.ownerId = ownerId;
      this.exp = exp;
   }

   @Override
   public final String toString() {
      return this._native_api_12();
   }

   @Override
   public final int hashCode() {
      return this._native_api_13();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_14(var1);
   }

   public int top() {
      return this._native_api_15();
   }

   public String clanName() {
      return this._native_api_16();
   }

   public String ownerId() {
      return this._native_api_17();
   }

   public int exp() {
      return this._native_api_18();
   }

   private static void _sec_9a4b2c() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_173eb(int var0, int var1) {
      String var2 = _c_a139ab[var0];
      switch (var2 != null ? -1544408997 : 713507414) {
         case -1544408997:
            return var2;
         case 713507414:
            byte[] var3 = _b_1d3df3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -53,
               -15,
               -99,
               -5,
               -86,
               59,
               -23,
               -7,
               -6,
               127,
               -125,
               -81,
               59,
               -116,
               -120,
               40,
               -85,
               -71,
               -2,
               -74,
               -69,
               -6,
               -88,
               81,
               97,
               -89,
               27,
               -109,
               -86,
               8,
               6,
               58
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 495866537 : -1164031859) {
                  case -1164031859:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a139ab[var0] = var7;
                     return var7;
                  case 495866537:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1100905048) {
                        case 1100905048:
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
      _b_1d3df3[0] = new byte[]{3, -69, 5, -30, 33, 100, 122, -20, 125, 110, 22, -73, -87, -41};
      _b_1d3df3[1] = new byte[]{-25, 14, 35, 112, -98, -64, 3, 114, -42, -107, 44, 42, 11, 123, 54, -77, -55, 65, 85, 61, -107, 17, 16, -42};
      _b_1d3df3[2] = new byte[]{-68, -33, 127, -50, -98, 7, 29, -50, -48};
      _b_1d3df3[3] = new byte[]{-68, -50, -96, 56, -110, 9, -41};
      _b_1d3df3[4] = new byte[]{111, 109, -35, -98, 26};
      _b_1d3df3[5] = new byte[]{-82, -53, 5, -8, -49, 0};
   }

   private String _native_api_12() {
      switch ((1505 * 1506 & 1) != 0 ? 479189182 : 415290180) {
         case 415290180:
            return _jvm_bridge_20(this);
         case 479189182:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_13() {
      switch ((5403 * 5404 & 1) != 0 ? 1784491548 : 755417635) {
         case 755417635:
            return _jvm_bridge_21(this);
         case 1784491548:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_14(Object var1) {
      switch ((889 * 890 & 1) != 0 ? 1082291973 : 456128161) {
         case 456128161:
            return _jvm_bridge_22(this, var1);
         case 1082291973:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_15() {
      switch ((8628 * 8629 & 1) != 0 ? 618359971 : 100876999) {
         case 100876999:
            return this.top;
         case 618359971:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_16() {
      switch ((3897 * 3898 & 1) != 0 ? -1674814485 : -1945583490) {
         case -1945583490:
            return this.clanName;
         case -1674814485:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17() {
      switch ((5305 * 5306 & 1) != 0 ? -1052548370 : 1469403378) {
         case -1052548370:
            throw null;
         case 1469403378:
            return this.ownerId;
         default:
            throw null;
      }
   }

   private int _native_api_18() {
      switch ((7495 * 7496 & 1) != 0 ? 468476018 : 730943836) {
         case 468476018:
            throw null;
         case 730943836:
            return this.exp;
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_a139ab = new String[6];
      _b_1d3df3 = new byte[6][];
      _str_chunk_0();
      _sec_9a4b2c();
   }

   private static String _jvm_bridge_20(TopEntry var0) {
      return ("TopEntry[top=" + (var0).top() + ", clanName=" + (var0).clanName() + ", ownerId=" + (var0).ownerId() + ", exp=" + (var0).exp() + "]");
   }

   private static int _jvm_bridge_21(TopEntry var0) {
      return java.util.Objects.hash((var0).top(), (var0).clanName(), (var0).ownerId(), (var0).exp());
   }

   private static boolean _jvm_bridge_22(TopEntry var0, Object var1) {
      return ((var1) instanceof TopEntry _o && java.util.Objects.equals((var0).top(), _o.top()) && java.util.Objects.equals((var0).clanName(), _o.clanName()) && java.util.Objects.equals((var0).ownerId(), _o.ownerId()) && java.util.Objects.equals((var0).exp(), _o.exp()));
   }
}
