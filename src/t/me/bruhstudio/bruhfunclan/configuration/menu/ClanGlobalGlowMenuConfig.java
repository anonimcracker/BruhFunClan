package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.configuration.Config;
import me.arial.util.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlobalGlowMenu;

public class ClanGlobalGlowMenuConfig extends Config {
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
   private static String[] _c_71df54;
   private static byte[][] _b_983f7b;

   public ClanGlobalGlowMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)(26074 ^ 26039), (char)('\udc65' ^ '\udc00'), (char)('췔' ^ '춺'), (char)(19193 ^ 19084)})
            + var2
            + new String(
               new char[]{
                  (char)(7503 ^ 7432),
                  (char)(31092 ^ 31000),
                  (char)(20372 ^ 20475),
                  (char)('錱' ^ '鍆'),
                  (char)(7195 ^ 7260),
                  (char)('鵽' ^ '鴑'),
                  (char)(20818 ^ 20797),
                  (char)(16785 ^ 16883),
                  (char)('\ude55' ^ '\ude34'),
                  (char)(11651 ^ 11759),
                  (char)('뉻' ^ '눶'),
                  (char)(11872 ^ 11781),
                  (char)('ꎥ' ^ 'ꏋ'),
                  (char)(22009 ^ 21900)
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_28();
   }

   public static void setColors(ConfigurationSection var0) {
      _native_api_29(var0);
   }

   @Override
   protected void checkDefault() {
      this._native_api_30();
   }

   public ItemBuilder getNextPageExist() {
      return this._native_api_31();
   }

   public ItemBuilder getNextPageNotExist() {
      return this._native_api_32();
   }

   public ItemBuilder getPreviousPageExist() {
      return this._native_api_33();
   }

   public ItemBuilder getPreviousPageNotExist() {
      return this._native_api_34();
   }

   public ItemBuilder getSwitcherEnabled() {
      return this._native_api_35();
   }

   public ItemBuilder getSwitcherDisabled() {
      return this._native_api_36();
   }

   public String getMenuTitle() {
      return this._native_api_37();
   }

   public Map<String, Pair<ClanGlobalGlowMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_38();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_39();
   }

   public List<Color> getColors() {
      return this._native_api_40();
   }

   public String getColorIconNameBase() {
      return this._native_api_41();
   }

   public List<String> getColorIconLoreBase() {
      return this._native_api_42();
   }

   public String getColorIconNameSelected() {
      return this._native_api_43();
   }

   public List<String> getColorIconLoreSelected() {
      return this._native_api_44();
   }

   private static void _sec_380c2c() {
   }

   static {
      _native_clinit_45();
   }

   private static String _str_e19d07(int var0, int var1) {
      String var2 = _c_71df54[var0];
      switch (var2 != null ? 409646521 : 401513183) {
         case 401513183:
            byte[] var3 = _b_983f7b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -78,
               50,
               -56,
               42,
               -57,
               -94,
               120,
               -8,
               -128,
               -4,
               -88,
               -107,
               56,
               25,
               -95,
               77,
               -66,
               -47,
               -1,
               61,
               84,
               -80,
               125,
               99,
               83,
               -107,
               -95,
               -104,
               46,
               -48,
               -80,
               -120
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 664243074 : -172648925) {
                  case -172648925:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_71df54[var0] = var7;
                     return var7;
                  case 664243074:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-658657660) {
                        case -658657660:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 409646521:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_983f7b[0] = new byte[]{-19, 61, -8, 41, -97, -73, 81, -20, -49, -80, -121, -121, 107, 21, -108};
      _b_983f7b[1] = new byte[]{-45};
      _b_983f7b[2] = new byte[]{-46};
      _b_983f7b[3] = new byte[]{-102, 123, 77, -11, -61, -84, -13, 42};
      _b_983f7b[4] = new byte[]{22};
      _b_983f7b[5] = new byte[]{55, -104, -8, 56, 98, 79, 70, -25};
      _b_983f7b[6] = new byte[]{
         25,
         56,
         17,
         100,
         -102,
         125,
         -96,
         -86,
         -36,
         17,
         112,
         -58,
         101,
         -56,
         120,
         39,
         -29,
         4,
         38,
         94,
         -7,
         14,
         -9,
         97,
         89,
         42,
         24,
         -102,
         34,
         110,
         59,
         -117,
         -126,
         -115,
         121,
         41,
         -16,
         29,
         -49,
         -5,
         -65
      };
      _b_983f7b[7] = new byte[]{10};
      _b_983f7b[8] = new byte[]{-6, -83, 87, -34, -88, 122, -23, 1};
      _b_983f7b[9] = new byte[]{
         -85, -108, -81, 98, 40, -42, 30, -111, 111, -121, -50, -3, -41, 100, -57, 38, 80, -104, 104, 5, -19, -91, 120, 90, -39, -127, -108
      };
      _b_983f7b[10] = new byte[]{
         64, 47, 119, -63, -62, 88, -58, 50, -124, 55, 23, 96, 60, -36, 30, -73, -70, 18, 65, -9, 81, 71, 50, -6, 1, 62, 124, 0, 79, 122, 93
      };
      _b_983f7b[11] = new byte[]{41, -85, 63, 63, -86, -29, 127, -125, -66, -45, 51, -17, 59, 54, 61, 54, -124, -2, 104, 71, 84, -97, -30, 24, 96};
      _b_983f7b[12] = new byte[]{-75};
      _b_983f7b[13] = new byte[]{-9, 78, 60, 39, -78, -103, -126, -8};
      _b_983f7b[14] = new byte[]{94, 104, 85, 121, -35, 123, -28, -71, -102, 45, 52, -41, 35, -9, 61, 0, -91, 60, 99, 115};
   }

   private static void _str_chunk_1() {
      _b_983f7b[15] = new byte[]{-49};
      _b_983f7b[16] = new byte[]{-38, -63, -101, -52, -119, 22, 37, 19};
      _b_983f7b[17] = new byte[]{20};
      _b_983f7b[18] = new byte[]{29, -22, 10, 48, 94, 61, -76, -17};
      _b_983f7b[19] = new byte[]{-82};
      _b_983f7b[20] = new byte[]{17, 32, -71, 115, 94, -9, 7, -84};
      _b_983f7b[21] = new byte[]{-12, 35, -46, 36, 119, 58, 98, -47, 49, 91, -78, -68, -120, -118};
      _b_983f7b[22] = new byte[]{94, 125, 45, -79, 40, -94, -108, 99, 100, -90, 4, 14, -36, 94, 80, -57};
      _b_983f7b[23] = new byte[]{126, 127, 16, 31, 8, -96, -87, -51, 68, -92, 57, -85, -21, 65, 51, 120, 122, -108, 51, 25};
      _b_983f7b[24] = new byte[]{-116, -92, 111, 4, 15, -78, -33, -4, 72, -20, 15, -110};
      _b_983f7b[25] = new byte[]{-23, -73, -128, 90, -97, 104, 39, -97, -50, 110, -18, -17, 102, -114, -96, 61, -19, 92, -93, 92};
      _b_983f7b[26] = new byte[]{-84, -62, 71, 56, -38, 29, -32, -3, -117, 27, 41, -115, 35, -5, 103, 84, -65, 52, 58, 47, 66, 72, -26, 96};
      _b_983f7b[27] = new byte[]{-73, 64, 57, -116, -45, -52};
      _b_983f7b[28] = new byte[]{-122};
      _b_983f7b[29] = new byte[]{-36};
   }

   private static void _str_chunk_2() {
      _b_983f7b[30] = new byte[]{45};
      _b_983f7b[31] = new byte[]{-119};
      _b_983f7b[32] = new byte[]{-75};
      _b_983f7b[33] = new byte[]{-74};
      _b_983f7b[34] = new byte[]{71};
      _b_983f7b[35] = new byte[]{111};
      _b_983f7b[36] = new byte[]{66};
      _b_983f7b[37] = new byte[]{41};
      _b_983f7b[38] = new byte[]{-68};
      _b_983f7b[39] = new byte[]{119};
      _b_983f7b[40] = new byte[]{84};
      _b_983f7b[41] = new byte[]{103, -108};
      _b_983f7b[42] = new byte[]{-71, 16};
      _b_983f7b[43] = new byte[]{7, -122};
      _b_983f7b[44] = new byte[]{-16, -127};
   }

   private static void _str_chunk_3() {
      _b_983f7b[45] = new byte[]{10, -87, 35, -10, 63, 40, -108, 37, 57, 103};
      _b_983f7b[46] = new byte[]{
         -21,
         70,
         -85,
         -77,
         105,
         107,
         27,
         66,
         47,
         0,
         -54,
         30,
         103,
         -118,
         -108,
         -106,
         115,
         67,
         -7,
         -25,
         -87,
         34,
         126,
         72,
         -4,
         102,
         -61,
         19,
         -127,
         44,
         -45,
         62,
         29,
         -56
      };
      _b_983f7b[47] = new byte[]{-115, -76, -43, 37, -1, 62, 124, -32, -81};
      _b_983f7b[48] = new byte[]{-109, 0, -76, -58, -26, -112, 8, 20, -67, -50, -33, 121, 25, 43, -35, -95, -97};
      _b_983f7b[49] = new byte[]{-44, -46, 91, 36, -74, 66, -21, -10, -15, 28, 59, -101, 73, -7, 50, 67, -40};
      _b_983f7b[50] = new byte[]{69, 37, 1, -118, 42, -75, -79, 88, 103, -21, 97, 53, -43, 14, 104, -19, 69};
      _b_983f7b[51] = new byte[]{-41, -4, -17, -66, -24, 115, 71, 114, -10, 61, -120, 19, 72, -107, -116, -64, -35, 17, -37, -69, 50};
      _b_983f7b[52] = new byte[]{112, -8, 25, -3, -13, -77, -87, 6, -75, -39, 120, 87, 12, 7, 112, -75, -118, -60};
      _b_983f7b[53] = new byte[]{46, -28, -98, -6, 17, 107, 54, 54, 15, 37, -7, 87, -79, -115, -4, -125, 54, 10, -92, -10, -54, 110};
      _b_983f7b[54] = new byte[]{-86, 62, -18, -127, 40, 70, 94, 123, 110, 40, -113, 34, -41, -15, -121, -63, 80, 3, -39, -70};
      _b_983f7b[55] = new byte[]{-16, -89, 10, -34, -108, 117, -65, 0, -50, 104, 43, 96, 120, -114, 106, -8, -3, 74, 34, -61};
      _b_983f7b[56] = new byte[]{4, 6, 112, 66, -122, 43, -64, -77, -63, 126, 16, -33, 121, -103, 24, 59, 14, 2, 17, 23, 118, 98, -96, 72, 65};
      _b_983f7b[57] = new byte[]{-66, -34, -124, 25, -38, 12, 49, -57, -128, 17, -91, -91, 56, -24, -28, 63, -77, 51, -84, 4};
      _b_983f7b[58] = new byte[]{126, 1, 112, -5, 26, -45, -59, 37, 64, -50, 81, 69, -10, 40, 16, -35, 98, -24, 71, -26, -104, -104, -52, -71};
      _b_983f7b[59] = new byte[]{-69, -103, -107, -88, 56, -113, 36, 96, -113, -80, -93, 85, -91, 84, -103, -116, 19};
   }

   private static void _str_chunk_4() {
      _b_983f7b[60] = new byte[]{-29, 119, -30, 54, -121, -91, 87, -24, -35, -72, -61, -118, 101, 65, -126, 16, -1, -98, -43, 43, 5, -18, 94, 116};
      _b_983f7b[61] = new byte[]{-96, -116, 101, 109, 34, -14, -43, -100, 101, -89, 5, -16, -36, 127, 12, 38};
      _b_983f7b[62] = new byte[]{-32, -68, -114, 114, -124, 48, 124};
      _b_983f7b[63] = new byte[]{-105, 75};
      _b_983f7b[64] = new byte[]{77, 10, 51, -92, 123, -113, -120, 122, 48, -97, 94, 26, -99, 48};
      _b_983f7b[65] = new byte[]{82, 15, -20, 9, 63, -101, 8, -37, 96, -44, -99, -72, -60, 44, -123, 126, 16, -21, -50, 30, -74, -103, 95, 76};
      _b_983f7b[66] = new byte[]{-42, -65, -78, -13, -32, 61, 20, 35, -71};
      _b_983f7b[67] = new byte[]{-22, -54, 109, 65, -48, 87, -34};
      _b_983f7b[68] = new byte[]{-20, 96, 81, 43, -115};
      _b_983f7b[69] = new byte[]{121, -85, 10, -128, 12, 58};
   }

   private void _native_api_28() {
      switch ((6026 * 6027 & 1) != 0 ? 754792723 : -1960871961) {
         case -1960871961:
            ConfigurationSection var1 = this.config.createSection(_str_e19d07(0, 1715888438));
            _jvm_bridge_48(
               _jvm_bridge_47(_jvm_bridge_46(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_e19d07(1, -126679999)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_e19d07(2, 1512830008))
            );
            var1.set(_str_e19d07(3, -1125882000), _jvm_bridge_49(ClanGlobalGlowMenu.Action.NONE));
            _jvm_bridge_51(_jvm_bridge_50(new ItemBuilder(Material.AIR), Sound.UI_BUTTON_CLICK), var1.createSection(_str_e19d07(4, 513324016)));
            var1.set(_str_e19d07(5, 1901167825), _jvm_bridge_52(ClanGlobalGlowMenu.Action.TOGGLE_STATE));
            _jvm_bridge_55(
               _jvm_bridge_54(_jvm_bridge_53(new ItemBuilder(Material.PLAYER_HEAD), _str_e19d07(6, -754356339)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_e19d07(7, 901938923))
            );
            var1.set(_str_e19d07(8, -1744916197), _jvm_bridge_56(ClanGlobalGlowMenu.Action.OPEN_PLAYER_SELECTOR));
            ItemBuilder var10000 = _jvm_bridge_57(new ItemBuilder(Material.LEATHER_CHESTPLATE), _str_e19d07(9, -373832385));
            String[] var10001 = new String[-1294285118 ^ -1294285120];
            var10001[1915128812 ^ 1915128812] = _str_e19d07(10, 1215265748);
            var10001[-206056306 + 206056307] = _str_e19d07(11, -1440219203);
            _jvm_bridge_60(
               _jvm_bridge_59(_jvm_bridge_58(var10000, Arrays.asList(var10001)), Sound.UI_BUTTON_CLICK), var1.createSection(_str_e19d07(12, 215748419))
            );
            var1.set(_str_e19d07(13, 1855279617), _jvm_bridge_61(ClanGlobalGlowMenu.Action.DROP_COLOR));
            _jvm_bridge_64(
               _jvm_bridge_63(_jvm_bridge_62(new ItemBuilder(Material.SPECTRAL_ARROW), _str_e19d07(14, -1051890486)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_e19d07(15, 587582511))
            );
            var1.set(_str_e19d07(16, -2060264134), _jvm_bridge_65(ClanGlobalGlowMenu.Action.RETURN));
            _jvm_bridge_66(new ItemBuilder(Material.AIR), var1.createSection(_str_e19d07(17, -404015132)));
            var1.set(_str_e19d07(18, 2040788717), _jvm_bridge_67(ClanGlobalGlowMenu.Action.BACK));
            _jvm_bridge_68(new ItemBuilder(Material.AIR), var1.createSection(_str_e19d07(19, -665058222)));
            var1.set(_str_e19d07(20, 974142701), _jvm_bridge_69(ClanGlobalGlowMenu.Action.NEXT));
            _jvm_bridge_72(
               _jvm_bridge_71(_jvm_bridge_70(new ItemBuilder(Material.ARROW), _str_e19d07(21, -1664473248)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_e19d07(22, -25022820))
            );
            _jvm_bridge_75(
               _jvm_bridge_74(_jvm_bridge_73(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_e19d07(1, -126679999)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_e19d07(23, 1354706108))
            );
            _jvm_bridge_78(
               _jvm_bridge_77(_jvm_bridge_76(new ItemBuilder(Material.ARROW), _str_e19d07(24, -1284005864)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_e19d07(25, 355460139))
            );
            _jvm_bridge_81(
               _jvm_bridge_80(_jvm_bridge_79(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_e19d07(1, -126679999)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_e19d07(26, 2011730286))
            );
            ConfigurationSection var2 = this.config.createSection(_str_e19d07(27, -912450202));
            _jvm_bridge_82(var2);
            return;
         case 754792723:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_29(ConfigurationSection var0) {
      switch ((2842 * 2843 & 1) != 0 ? 594356741 : 339926386) {
         case 339926386:
            ConfigurationSection var1 = var0.createSection(_str_e19d07(28, 676686084));
            var1.set(_str_e19d07(29, -1978809060), -1909498101 ^ -1909497868);
            var1.set(_str_e19d07(30, -322563336), -147254269 + 147254269);
            var1.set(_str_e19d07(31, 1324549977), 1477865691 ^ 1477865691);
            ConfigurationSection var2 = var0.createSection(_str_e19d07(32, -1599405770));
            var2.set(_str_e19d07(29, -1978809060), (113398902 ^ -113398647) + ((113398902 & -113398647) << 1));
            var2.set(_str_e19d07(30, -322563336), (72973807 ^ -72973705) + ((72973807 & -72973705) << 1));
            var2.set(_str_e19d07(31, 1324549977), (177274575 ^ -177274575) + ((177274575 & -177274575) << 1));
            ConfigurationSection var3 = var0.createSection(_str_e19d07(33, 56853302));
            var3.set(_str_e19d07(29, -1978809060), (163443919 ^ -163443684) + ((163443919 & -163443684) << 1));
            var3.set(_str_e19d07(30, -322563336), -1404995529 ^ -1404995384);
            var3.set(_str_e19d07(31, 1324549977), -84314999 + 84314999);
            ConfigurationSection var4 = var0.createSection(_str_e19d07(34, 1696348358));
            var4.set(_str_e19d07(29, -1978809060), 734285812 ^ 734285677);
            var4.set(_str_e19d07(30, -322563336), -2079872474 ^ -2079872295);
            var4.set(_str_e19d07(31, 1324549977), (260528326 ^ -260528326) + ((260528326 & -260528326) << 1));
            ConfigurationSection var5 = var0.createSection(_str_e19d07(35, -942650391));
            var5.set(_str_e19d07(29, -1978809060), 1988751455 ^ 1988751455);
            var5.set(_str_e19d07(30, -322563336), 2006951108 ^ 2006950971);
            var5.set(_str_e19d07(31, 1324549977), (170851292 ^ -170851292) + ((170851292 & -170851292) << 1));
            ConfigurationSection var6 = var0.createSection(_str_e19d07(36, 1502164677));
            var6.set(_str_e19d07(29, -1978809060), (19062139 ^ -19062139) + ((19062139 & -19062139) << 1));
            var6.set(_str_e19d07(30, -322563336), -80608599 + 80608854);
            var6.set(_str_e19d07(31, 1324549977), -2137810716 ^ -2137810917);
            ConfigurationSection var7 = var0.createSection(_str_e19d07(37, -1203647571));
            var7.set(_str_e19d07(29, -1978809060), (249830870 ^ -249830870) + ((249830870 & -249830870) << 1));
            var7.set(_str_e19d07(30, -322563336), 2000311247 ^ 2000311126);
            var7.set(_str_e19d07(31, 1324549977), 40119300 ^ 40119547);
            ConfigurationSection var8 = var0.createSection(_str_e19d07(38, 444184121));
            var8.set(_str_e19d07(29, -1978809060), 1060908761 ^ 1060908761);
            var8.set(_str_e19d07(30, -322563336), 1244716894 ^ 1244716894);
            var8.set(_str_e19d07(31, 1324549977), -159965064 + 159965319);
            ConfigurationSection var9 = var0.createSection(_str_e19d07(39, 2083955453));
            var9.set(_str_e19d07(29, -1978809060), -145900222 ^ -145900252);
            var9.set(_str_e19d07(30, -322563336), (185071231 ^ -185071231) + ((185071231 & -185071231) << 1));
            var9.set(_str_e19d07(31, 1324549977), -35748608 + 35748863);
            ConfigurationSection var10 = var0.createSection(_str_e19d07(40, -554755617));
            var10.set(_str_e19d07(29, -1978809060), 1722969631 ^ 1722969811);
            var10.set(_str_e19d07(30, -322563336), -4694040 + 4694040);
            var10.set(_str_e19d07(31, 1324549977), 1427500228 ^ 1427500091);
            ConfigurationSection var11 = var0.createSection(_str_e19d07(41, 816355044));
            var11.set(_str_e19d07(29, -1978809060), -1903469781 ^ -1903469612);
            var11.set(_str_e19d07(30, -322563336), -239271810 + 239272065);
            var11.set(_str_e19d07(31, 1324549977), (75658678 ^ -75658423) + ((75658678 & -75658423) << 1));
            ConfigurationSection var12 = var0.createSection(_str_e19d07(42, -1822616774));
            var12.set(_str_e19d07(29, -1978809060), -102650324 + 102650503);
            var12.set(_str_e19d07(30, -322563336), -256229359 + 256229538);
            var12.set(_str_e19d07(31, 1324549977), -123698083 + 123698262);
            ConfigurationSection var13 = var0.createSection(_str_e19d07(43, -183138684));
            var13.set(_str_e19d07(29, -1978809060), 815656837 ^ 815656904);
            var13.set(_str_e19d07(30, -322563336), -158623252 + 158623329);
            var13.set(_str_e19d07(31, 1324549977), -49865822 + 49865899);
            ConfigurationSection var14 = var0.createSection(_str_e19d07(44, 1473085555));
            var14.set(_str_e19d07(29, -1978809060), (134329776 ^ -134329776) + ((134329776 & -134329776) << 1));
            var14.set(_str_e19d07(30, -322563336), -231978797 + 231978797);
            var14.set(_str_e19d07(31, 1324549977), -132818714 + 132818714);
            return;
         case 594356741:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30() {
      switch ((3664 * 3665 & 1) != 0 ? -1633991382 : -1444603172) {
         case -1633991382:
            throw null;
         case -1444603172:
            _jvm_bridge_83(this, _str_e19d07(45, -1450836267), _str_e19d07(46, 196297343));
            switch (!this.config.contains(_str_e19d07(0, 1715888438)) ? 314120685 : 576879333) {
               case 314120685:
                  this.config.createSection(_str_e19d07(0, 1715888438));
               case 576879333:
                  switch (!this.config.contains(_str_e19d07(27, -912450202)) ? -760692062 : -1922493560) {
                     case -760692062:
                        this.config.createSection(_str_e19d07(27, -912450202));
                     case -1922493560:
                        String var10001 = _str_e19d07(47, 1785456726);
                        String[] var10002 = new String[1429656182 ^ 1429656178];
                        var10002[(14148767 ^ -14148767) + ((14148767 & -14148767) << 1)] = _str_e19d07(48, -870051207);
                        var10002[948627318 ^ 948627319] = _str_e19d07(49, 786219070);
                        var10002[-42125319 + 42125321] = _str_e19d07(49, 786219070);
                        var10002[(235611928 ^ -235611925) + ((235611928 & -235611925) << 1)] = _str_e19d07(50, -2137966667);
                        _jvm_bridge_84(this, var10001, Arrays.asList(var10002));
                        switch (!this.config.contains(_str_e19d07(51, -481779198)) ? 172366362 : -542854920) {
                           case 172366362:
                              _jvm_bridge_87(
                                 _jvm_bridge_86(
                                    _jvm_bridge_85(new ItemBuilder(Material.LIME_DYE), _str_e19d07(52, 1157737444)), ((-127025296 + 127025297) != 0)
                                 ),
                                 this.config.createSection(_str_e19d07(51, -481779198))
                              );
                           case -542854920:
                              switch (!this.config.contains(_str_e19d07(53, -1489388805)) ? 784961707 : -1453208066) {
                                 case 784961707:
                                    _jvm_bridge_89(
                                       _jvm_bridge_88(new ItemBuilder(Material.RED_DYE), _str_e19d07(54, 972451646)),
                                       this.config.createSection(_str_e19d07(53, -1489388805))
                                    );
                                 case -1453208066:
                                    _jvm_bridge_90(this, _str_e19d07(55, -1683031519), _str_e19d07(56, -93846896));
                                    var10001 = _str_e19d07(57, 1545634671);
                                    var10002 = new String[(110134519 ^ -110134518) + ((110134519 & -110134518) << 1)];
                                    var10002[-1064253236 ^ -1064253236] = "";
                                    _jvm_bridge_91(this, var10001, Arrays.asList(var10002));
                                    _jvm_bridge_92(this, _str_e19d07(58, -1093378897), _str_e19d07(59, 277716271));
                                    var10001 = _str_e19d07(60, 1933978162);
                                    var10002 = new String[2086249994 ^ 2086249995];
                                    var10002[-1478398200 ^ -1478398200] = _str_e19d07(61, -713172172);
                                    _jvm_bridge_93(this, var10001, Arrays.asList(var10002));
                                    switch (!this.config.contains(_str_e19d07(22, -25022820)) ? -1120207626 : 1077799141) {
                                       case -1120207626:
                                          _jvm_bridge_96(
                                             _jvm_bridge_95(
                                                _jvm_bridge_94(new ItemBuilder(Material.ARROW), _str_e19d07(21, -1664473248)), Sound.UI_BUTTON_CLICK
                                             ),
                                             this.config.createSection(_str_e19d07(22, -25022820))
                                          );
                                       case 1077799141:
                                          switch (!this.config.contains(_str_e19d07(23, 1354706108)) ? -998464306 : 410965613) {
                                             case -998464306:
                                                _jvm_bridge_99(
                                                   _jvm_bridge_98(
                                                      _jvm_bridge_97(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_e19d07(1, -126679999)),
                                                      Sound.UI_BUTTON_CLICK
                                                   ),
                                                   this.config.createSection(_str_e19d07(23, 1354706108))
                                                );
                                             case 410965613:
                                                switch (!this.config.contains(_str_e19d07(25, 355460139)) ? -1923955453 : 555636021) {
                                                   case -1923955453:
                                                      _jvm_bridge_102(
                                                         _jvm_bridge_101(
                                                            _jvm_bridge_100(new ItemBuilder(Material.ARROW), _str_e19d07(24, -1284005864)),
                                                            Sound.UI_BUTTON_CLICK
                                                         ),
                                                         this.config.createSection(_str_e19d07(25, 355460139))
                                                      );
                                                   case 555636021:
                                                      switch (!this.config.contains(_str_e19d07(26, 2011730286)) ? -13273965 : -691729071) {
                                                         case -13273965:
                                                            _jvm_bridge_105(
                                                               _jvm_bridge_104(
                                                                  _jvm_bridge_103(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_e19d07(1, -126679999)),
                                                                  Sound.UI_BUTTON_CLICK
                                                               ),
                                                               this.config.createSection(_str_e19d07(26, 2011730286))
                                                            );
                                                         case -691729071:
                                                            return;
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
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_31() {
      switch ((4806 * 4807 & 1) != 0 ? 2143607967 : -436934747) {
         case -436934747:
            return _jvm_bridge_106(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('켏' ^ '콿'),
                           (char)('酋' ^ '鄪'),
                           (char)(31504 ^ 31607),
                           (char)('\ue1ab' ^ '\ue1ce'),
                           (char)('퉯' ^ '툜'),
                           (char)('깍' ^ '깣'),
                           (char)('첪' ^ '쳄'),
                           (char)('벡' ^ '별'),
                           (char)(31920 ^ 31944),
                           (char)('\ue59a' ^ '\ue5ee'),
                           (char)('\udd50' ^ '\udd7e'),
                           (char)('\uab6d' ^ '\uab08'),
                           (char)(31243 ^ 31347),
                           (char)('\ue96b' ^ '\ue902'),
                           (char)(8540 ^ 8495),
                           (char)('쓞' ^ '쒪')
                        }
                     )
                  )
            );
         case 2143607967:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_32() {
      switch ((3417 * 3418 & 1) != 0 ? 1044698694 : 1008988558) {
         case 1008988558:
            return _jvm_bridge_107(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(13851 ^ 13931),
                           (char)(4804 ^ 4773),
                           (char)('윦' ^ '읁'),
                           (char)('첋' ^ '쳮'),
                           (char)('꾌' ^ '꿿'),
                           (char)('\ude78' ^ '\ude56'),
                           (char)('촚' ^ '쵴'),
                           (char)(32180 ^ 32209),
                           (char)('\uebf9' ^ '\ueb81'),
                           (char)('봆' ^ '뵲'),
                           (char)('쐇' ^ '쐩'),
                           (char)('\ue673' ^ '\ue61d'),
                           (char)(24149 ^ 24122),
                           (char)(32358 ^ 32274),
                           (char)(30604 ^ 30625),
                           (char)('ꚬ' ^ 'ꛉ'),
                           (char)(10757 ^ 10877),
                           (char)('\ud8a9' ^ '\ud8c0'),
                           (char)(6877 ^ 6830),
                           (char)('떿' ^ '뗋')
                        }
                     )
                  )
            );
         case 1044698694:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_33() {
      switch ((8884 * 8885 & 1) != 0 ? -1160404948 : 1585829138) {
         case -1160404948:
            throw null;
         case 1585829138:
            return _jvm_bridge_108(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(6807 ^ 6887),
                           (char)('蒛' ^ '蓺'),
                           (char)('엟' ^ '언'),
                           (char)(17723 ^ 17758),
                           (char)(4601 ^ 4490),
                           (char)(9677 ^ 9699),
                           (char)(24722 ^ 24802),
                           (char)(25402 ^ 25416),
                           (char)(15450 ^ 15423),
                           (char)('픁' ^ '핷'),
                           (char)(7832 ^ 7921),
                           (char)(5832 ^ 5799),
                           (char)(30772 ^ 30785),
                           (char)('딿' ^ '때'),
                           (char)(6873 ^ 6903),
                           (char)(15033 ^ 15068),
                           (char)('픆' ^ '핾'),
                           (char)(27479 ^ 27454),
                           (char)(27655 ^ 27764),
                           (char)('텅' ^ '턱')
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_34() {
      switch ((8376 * 8377 & 1) != 0 ? 448663210 : -367117359) {
         case -367117359:
            return _jvm_bridge_109(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('쬬' ^ '쭜'),
                           (char)('蹔' ^ '踵'),
                           (char)('蓁' ^ '蒦'),
                           (char)('꽎' ^ '꼫'),
                           (char)(17105 ^ 17058),
                           (char)('텐' ^ '텾'),
                           (char)(22025 ^ 22137),
                           (char)('ꓺ' ^ 'ꒈ'),
                           (char)('蘣' ^ '虆'),
                           (char)('롥' ^ '렓'),
                           (char)(8914 ^ 8891),
                           (char)(32744 ^ 32647),
                           (char)('\uefd8' ^ '\uefad'),
                           (char)(13270 ^ 13221),
                           (char)('鮳' ^ '鮝'),
                           (char)('뚈' ^ '뛦'),
                           (char)('떑' ^ '뗾'),
                           (char)(17119 ^ 17067),
                           (char)('ꌹ' ^ 'ꌔ'),
                           (char)(15084 ^ 14985),
                           (char)('쥎' ^ '줶'),
                           (char)(29475 ^ 29514),
                           (char)(6451 ^ 6464),
                           (char)(13591 ^ 13667)
                        }
                     )
                  )
            );
         case 448663210:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_35() {
      switch ((9036 * 9037 & 1) != 0 ? 1306582373 : 973560330) {
         case 973560330:
            return _jvm_bridge_110(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(17626 ^ 17597),
                           (char)(32393 ^ 32485),
                           (char)(11152 ^ 11263),
                           (char)('\udebf' ^ '\udec8'),
                           (char)(9953 ^ 9932),
                           (char)(32177 ^ 32194),
                           (char)('\ue8c5' ^ '\ue8b2'),
                           (char)(5635 ^ 5738),
                           (char)(8253 ^ 8265),
                           (char)(18608 ^ 18643),
                           (char)(26620 ^ 26516),
                           (char)(26488 ^ 26397),
                           (char)('\udb2e' ^ '\udb5c'),
                           (char)('鑍' ^ '鑣'),
                           (char)('퍖' ^ '팳'),
                           (char)('髟' ^ '骱'),
                           (char)(20202 ^ 20107),
                           (char)(11183 ^ 11213),
                           (char)(21519 ^ 21603),
                           (char)(27139 ^ 27238),
                           (char)(18452 ^ 18544)
                        }
                     )
                  )
            );
         case 1306582373:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_36() {
      switch ((8423 * 8424 & 1) != 0 ? 1964602621 : -1471193954) {
         case -1471193954:
            return _jvm_bridge_111(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('赡' ^ '贆'),
                           (char)('챀' ^ '찬'),
                           (char)(20151 ^ 20184),
                           (char)('뙳' ^ '똄'),
                           (char)('鰼' ^ '鰑'),
                           (char)(8195 ^ 8304),
                           (char)('趉' ^ '跾'),
                           (char)('촣' ^ '쵊'),
                           (char)(9426 ^ 9382),
                           (char)('\udcd9' ^ '\udcba'),
                           (char)('썥' ^ '쌍'),
                           (char)('\udca9' ^ '\udccc'),
                           (char)('\ue086' ^ '\ue0f4'),
                           (char)('跾' ^ '跐'),
                           (char)('쫅' ^ '쪡'),
                           (char)('띧' ^ '뜎'),
                           (char)(28735 ^ 28748),
                           (char)(11476 ^ 11445),
                           (char)('\uedba' ^ '\uedd8'),
                           (char)('덂' ^ '댮'),
                           (char)('\ue221' ^ '\ue244'),
                           (char)(20077 ^ 19977)
                        }
                     )
                  )
            );
         case 1964602621:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_37() {
      switch ((171 * 172 & 1) != 0 ? 957863770 : 1511710605) {
         case 957863770:
            throw null;
         case 1511710605:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('퍇' ^ '팪'),
                        (char)('荕' ^ '茰'),
                        (char)('뜁' ^ '띯'),
                        (char)('삆' ^ '샳'),
                        (char)(28712 ^ 28677),
                        (char)('\udd12' ^ '\udd66'),
                        (char)('菥' ^ '莌'),
                        (char)(25856 ^ 25972),
                        (char)('職' ^ '耛'),
                        (char)('ꐫ' ^ 'ꑎ')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanGlobalGlowMenu.Action, ItemBuilder>> _native_api_38() {
      switch ((2671 * 2672 & 1) != 0 ? 327641804 : -784936927) {
         case -784936927:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('铇' ^ '钮'),
                        (char)('\ua83d' ^ 'ꡓ'),
                        (char)(7906 ^ 7828),
                        (char)('\ueaa9' ^ '\ueacc'),
                        (char)('깇' ^ '긩'),
                        (char)('膠' ^ '臔'),
                        (char)(19557 ^ 19466),
                        (char)(18944 ^ 19058),
                        (char)('넊' ^ '녳'),
                        (char)(4381 ^ 4400),
                        (char)(25136 ^ 25177),
                        (char)(22473 ^ 22461),
                        (char)(18531 ^ 18438),
                        (char)(31774 ^ 31859),
                        (char)('뻢' ^ '뺑')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys(((-132972885 + 132972885) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 2051576647 : -1604416216) {
                  case -1604416216:
                     return var2;
                  case 2051576647:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_112(var1.getConfigurationSection(var4));
                     ClanGlobalGlowMenu.Action var6 = _jvm_bridge_114(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)('돔' ^ '돺'),
                                    (char)(24608 ^ 24641),
                                    (char)(28584 ^ 28619),
                                    (char)(25807 ^ 25787),
                                    (char)('즉' ^ '짠'),
                                    (char)(4694 ^ 4665),
                                    (char)(5153 ^ 5199)
                                 }
                              ),
                           _jvm_bridge_113(ClanGlobalGlowMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_115(var6, var5));
                     switch (110494336) {
                        case 110494336:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 327641804:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_39() {
      switch ((930 * 931 & 1) != 0 ? -845588130 : 1288962353) {
         case -845588130:
            throw null;
         case 1288962353:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('츄' ^ '칭'),
                        (char)('\udd23' ^ '\udd4d'),
                        (char)('빊' ^ '븼'),
                        (char)('죙' ^ '좼'),
                        (char)(13612 ^ 13634),
                        (char)('굸' ^ '괌'),
                        (char)('裂' ^ '袭'),
                        (char)('욢' ^ '원'),
                        (char)('괽' ^ '굄')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = 640195859 ^ 640195859;

            label44:
            while (true) {
               switch (var3 < var1.size() ? 1151220830 : -553947884) {
                  case -553947884:
                     return var2;
                  case 1151220830:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)('례' ^ '론')}));
                     int var6 = 750454159 ^ 750454159;

                     while (true) {
                        switch (var6 < (64678587 ^ -64678578) + ((64678587 & -64678578) << 1) ? 2061782310 : 1462508588) {
                           case 1462508588:
                              var3++;
                              switch (-667750413) {
                                 case -667750413:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           case 2061782310:
                              int var7 = ((176790053 ^ -176790044) + ((176790053 & -176790044) << 1)) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (1565722122) {
                                 case 1565722122:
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
         default:
            throw null;
      }
   }

   private List<Color> _native_api_40() {
      switch ((6458 * 6459 & 1) != 0 ? 1598980534 : 443484213) {
         case 443484213:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('ꦆ' ^ 'ꧥ'), (char)('\ue12b' ^ '\ue144'), (char)(7885 ^ 7841), (char)('\ue201' ^ '\ue26e'), (char)('땙' ^ '딫'), (char)('묽' ^ '뭎')
                     }
                  )
               )
               .getKeys((((141364205 ^ -141364205) + ((141364205 & -141364205) << 1)) != 0))
               .iterator();

            while (true) {
               switch (var2.hasNext() ? 1774429472 : 18627622) {
                  case 18627622:
                     return var1;
                  case 1774429472:
                     String var3 = (String)var2.next();
                     int var4 = this.config
                        .getInt(
                           new String(
                                 new char[]{
                                    (char)('\ue569' ^ '\ue50a'),
                                    (char)(22438 ^ 22473),
                                    (char)('뷐' ^ '붼'),
                                    (char)('쒷' ^ '쓘'),
                                    (char)(16821 ^ 16839),
                                    (char)('藏' ^ '薼'),
                                    (char)('鱋' ^ '鱥')
                                 }
                              )
                              + var3
                              + new String(new char[]{(char)('鐂' ^ '鐬'), (char)(15854 ^ 15772)})
                        );
                     int var5 = this.config
                        .getInt(
                           new String(
                                 new char[]{
                                    (char)(22805 ^ 22902),
                                    (char)(18031 ^ 17920),
                                    (char)('엞' ^ '얲'),
                                    (char)('존' ^ '젛'),
                                    (char)('ꮇ' ^ '꯵'),
                                    (char)('ꘗ' ^ 'Ꙥ'),
                                    (char)(23535 ^ 23489)
                                 }
                              )
                              + var3
                              + new String(new char[]{(char)(22374 ^ 22344), (char)(20723 ^ 20628)})
                        );
                     int var6 = this.config.getInt(_str_e19d07(62, 925557041) + var3 + _str_e19d07(63, -1981539573));
                     var1.add(Color.fromRGB(var4, var5, var6));
                     switch (296593497) {
                        case 296593497:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1598980534:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_41() {
      switch ((6725 * 6726 & 1) != 0 ? -2033895334 : 1544397206) {
         case -2033895334:
            throw null;
         case 1544397206:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(24146 ^ 24113),
                        (char)(29768 ^ 29735),
                        (char)('썟' ^ '쌳'),
                        (char)(13733 ^ 13770),
                        (char)('긐' ^ '깢'),
                        (char)(4859 ^ 4822),
                        (char)(20274 ^ 20315),
                        (char)(25125 ^ 25158),
                        (char)(13753 ^ 13782),
                        (char)('찼' ^ '챒'),
                        (char)(20742 ^ 20779),
                        (char)('\ue678' ^ '\ue616'),
                        (char)(16337 ^ 16304),
                        (char)('꽬' ^ '꼁'),
                        (char)(6351 ^ 6314),
                        (char)(20264 ^ 20230),
                        (char)(6844 ^ 6878),
                        (char)(28265 ^ 28168),
                        (char)('텶' ^ '턅'),
                        (char)('끺' ^ '뀟')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private List<String> _native_api_42() {
      switch ((6548 * 6549 & 1) != 0 ? -204403643 : 110123834) {
         case -204403643:
            throw null;
         case 110123834:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(23589 ^ 23622),
                        (char)(25516 ^ 25539),
                        (char)('\uddf8' ^ '\udd94'),
                        (char)('릷' ^ '맘'),
                        (char)(10554 ^ 10568),
                        (char)(29067 ^ 29094),
                        (char)(9307 ^ 9266),
                        (char)('蜶' ^ '蝕'),
                        (char)(27412 ^ 27515),
                        (char)('롭' ^ '렃'),
                        (char)('萙' ^ '萴'),
                        (char)(4995 ^ 5103),
                        (char)(26660 ^ 26699),
                        (char)('\uab1d' ^ '\uab6f'),
                        (char)(30764 ^ 30793),
                        (char)(32478 ^ 32496),
                        (char)('\udfdf' ^ '\udfbd'),
                        (char)('뎈' ^ '돩'),
                        (char)(19112 ^ 19163),
                        (char)('\ue9c6' ^ '\ue9a3')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((6052 * 6053 & 1) != 0 ? -1451938021 : 1817568368) {
         case -1451938021:
            throw null;
         case 1817568368:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('흖' ^ '휵'),
                        (char)('\udb14' ^ '\udb7b'),
                        (char)('\ue953' ^ '\ue93f'),
                        (char)(7080 ^ 7111),
                        (char)('꜖' ^ 'Ꝥ'),
                        (char)('위' ^ '윩'),
                        (char)(15758 ^ 15847),
                        (char)('褥' ^ '襆'),
                        (char)(16406 ^ 16505),
                        (char)('꜒' ^ 'ꝼ'),
                        (char)(24009 ^ 24036),
                        (char)(16263 ^ 16361),
                        (char)(30353 ^ 30448),
                        (char)('薗' ^ '藺'),
                        (char)('ꍀ' ^ 'ꌥ'),
                        (char)(11023 ^ 11041),
                        (char)('\uea62' ^ '\uea11'),
                        (char)(19050 ^ 18959),
                        (char)(24116 ^ 24152),
                        (char)('ꐡ' ^ 'ꑄ'),
                        (char)('钞' ^ '铽'),
                        (char)('빫' ^ '븟'),
                        (char)(20052 ^ 20017),
                        (char)('\ue97f' ^ '\ue91b')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private List<String> _native_api_44() {
      switch ((7955 * 7956 & 1) != 0 ? -2141754056 : 386482510) {
         case -2141754056:
            throw null;
         case 386482510:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('鱸' ^ '鰛'),
                        (char)(6821 ^ 6858),
                        (char)(19324 ^ 19216),
                        (char)('鳕' ^ '鲺'),
                        (char)(22598 ^ 22580),
                        (char)(21909 ^ 21944),
                        (char)('\uea80' ^ '\ueae9'),
                        (char)(13864 ^ 13899),
                        (char)(7041 ^ 7150),
                        (char)('議' ^ '謞'),
                        (char)(9089 ^ 9132),
                        (char)('겋' ^ '곧'),
                        (char)(4933 ^ 4906),
                        (char)('쓠' ^ '쒒'),
                        (char)('급' ^ '깬'),
                        (char)('赇' ^ '赩'),
                        (char)('\udd7e' ^ '\udd0d'),
                        (char)(10827 ^ 10798),
                        (char)(13723 ^ 13815),
                        (char)(8211 ^ 8310),
                        (char)('씵' ^ '앖'),
                        (char)('\ue805' ^ '\ue871'),
                        (char)(12533 ^ 12432),
                        (char)('\uefbe' ^ '\uefda')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private static void _native_clinit_45() {
      _c_71df54 = new String[70];
      _b_983f7b = new byte[70][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_380c2c();
   }

   private static ItemBuilder _jvm_bridge_46(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_47(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_48(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_49(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_50(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_51(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_52(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_53(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_54(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_55(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_56(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_57(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_58(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_59(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_60(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_61(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_62(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_63(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_64(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_65(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_66(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_67(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_68(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_69(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_70(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_71(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_72(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_73(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_74(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_75(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_76(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_77(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_78(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_79(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_80(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_81(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static void _jvm_bridge_82(ConfigurationSection var0) {
      setColors(var0);
   }

   private static void _jvm_bridge_83(ClanGlobalGlowMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_84(ClanGlobalGlowMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_85(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_86(ItemBuilder var0, boolean var1) {
      return var0.glow(var1);
   }

   private static ItemBuilder _jvm_bridge_87(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_88(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_89(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static void _jvm_bridge_90(ClanGlobalGlowMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_91(ClanGlobalGlowMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_92(ClanGlobalGlowMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_93(ClanGlobalGlowMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_94(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_95(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_96(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_97(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_98(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_99(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_100(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_101(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_102(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_103(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_104(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_105(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_106(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_107(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_108(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_109(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_110(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_111(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_112(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_113(ClanGlobalGlowMenu.Action var0) {
      return var0.name();
   }

   private static ClanGlobalGlowMenu.Action _jvm_bridge_114(String var0) {
      return ClanGlobalGlowMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_115(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
