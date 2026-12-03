package t.me.bruhstudio.bruhfunclan.menu;

import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.menu.Menu;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.fun.FunUi;

public class ClanMenuManager {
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
   private ClanMemberMenu clanMemberMenu;
   private ClanMainMenu mainMenu;
   private static String[] _c_67e65e;
   private static byte[][] _b_9030eb;

   public ClanMenuManager(ClanMainMenu var1, ClanMemberMenu var2) {
      this.mainMenu = var1;
      this.clanMemberMenu = var2;
   }

   public void reload(ClanMainMenu var1, ClanMemberMenu var2) {
      this._native_api_10(var1, var2);
   }

   public Menu createMainMenu(Clan var1, boolean var2, Player var3) {
      return this._native_api_11(var1, var2, var3);
   }

   public Menu createMainMenu(Clan var1, boolean var2) {
      return this._native_api_12(var1, var2);
   }

   public Menu createMemberMenu(Clan var1, Supplier<Menu> var2) {
      return this._native_api_13(var1, var2);
   }

   private static void _sec_50e4d4() {
   }

   static {
      _native_clinit_14();
   }

   private static String _str_18a28e(int var0, int var1) {
      String var2 = _c_67e65e[var0];
      switch (var2 != null ? -80318446 : 1068219670) {
         case -80318446:
            return var2;
         case 1068219670:
            byte[] var3 = _b_9030eb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               7, 127, 5, 0, 0, 93, -48, -51, -110, 41, -111, 59, -87, -5, 48, 73, -67, 15, 93, 53, 62, 49, -121, 64, 72, 63, 97, 102, -76, 47, -50, -108
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2010167834 : 557386529) {
                  case 557386529:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_67e65e[var0] = var7;
                     return var7;
                  case 2010167834:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1530455440) {
                        case -1530455440:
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
      _b_9030eb[0] = new byte[]{99, -121, 99, 4, 39, -80, -67, -59, -71, -118, -6, 62, -105, 18};
      _b_9030eb[1] = new byte[]{-72, 54, 73, -106, -89, 16, -56, 91, 45, 117, -52, -93, 10, -70, 124, -49, 76, 65, 4, -93, -125, 108, -51, -38};
      _b_9030eb[2] = new byte[]{-104, 35, 25, 40, -36, 19, -38, -25, 80};
      _b_9030eb[3] = new byte[]{97, -21, -57, -34, 41, -60, 17};
      _b_9030eb[4] = new byte[]{-90, -104, -69, 120, -75};
      _b_9030eb[5] = new byte[]{0, -40, 100, 30, 7, -5};
   }

   private void _native_api_10(ClanMainMenu var1, ClanMemberMenu var2) {
      switch ((2794 * 2795 & 1) != 0 ? -1217863466 : 458531997) {
         case -1217863466:
            throw null;
         case 458531997:
            this.mainMenu = var1;
            this.clanMemberMenu = var2;
            return;
         default:
            throw null;
      }
   }

   private Menu _native_api_11(Clan var1, boolean var2, Player var3) {
      switch ((410 * 411 & 1) != 0 ? -241278774 : -1848764159) {
         case -1848764159:
            return _jvm_bridge_15(Fun.I.ui, var3, var1, var2);
         case -241278774:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_12(Clan var1, boolean var2) {
      switch ((7198 * 7199 & 1) != 0 ? 123394085 : -304189254) {
         case -304189254:
            return _jvm_bridge_16(this.mainMenu, var1, var2);
         case 123394085:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_13(Clan var1, Supplier<Menu> var2) {
      switch ((7020 * 7021 & 1) != 0 ? -1282809243 : -64211900) {
         case -1282809243:
            throw null;
         case -64211900:
            return _jvm_bridge_17(this.clanMemberMenu, var1, var2);
         default:
            throw null;
      }
   }

   private static void _native_clinit_14() {
      _c_67e65e = new String[6];
      _b_9030eb = new byte[6][];
      _str_chunk_0();
      _sec_50e4d4();
   }

   private static Menu _jvm_bridge_15(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }

   private static Menu _jvm_bridge_16(ClanMainMenu var0, Clan var1, Boolean var2) {
      return var0.create(var1, var2);
   }

   private static Menu _jvm_bridge_17(ClanMemberMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }
}
