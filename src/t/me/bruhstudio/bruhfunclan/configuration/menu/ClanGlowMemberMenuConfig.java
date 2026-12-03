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
import t.me.bruhstudio.bruhfunclan.menu.ClanGlowMemberMenu;

public class ClanGlowMemberMenuConfig extends Config {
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
   private static String[] _c_6a35a1;
   private static byte[][] _b_826d86;

   public ClanGlowMemberMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)('뷫' ^ '붆'), (char)(27530 ^ 27631), (char)('覺' ^ '觔'), (char)('貱' ^ '賄')})
            + var2
            + new String(
               new char[]{
                  (char)('艕' ^ '舒'),
                  (char)(14889 ^ 14917),
                  (char)('꼰' ^ '꽟'),
                  (char)(18760 ^ 18751),
                  (char)('\uefaa' ^ '\uefe7'),
                  (char)(25326 ^ 25227),
                  (char)('駡' ^ '馌'),
                  (char)(6416 ^ 6514),
                  (char)('쎝' ^ '쏸'),
                  (char)('\ue4f9' ^ '\ue48b'),
                  (char)('\uaad5' ^ 'ꪘ'),
                  (char)('\ue2f3' ^ '\ue296'),
                  (char)(5274 ^ 5364),
                  (char)(15585 ^ 15508)
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_28();
   }

   @Override
   protected void checkDefault() {
      this._native_api_29();
   }

   public ItemBuilder getNextPageExist() {
      return this._native_api_30();
   }

   public ItemBuilder getNextPageNotExist() {
      return this._native_api_31();
   }

   public ItemBuilder getPreviousPageExist() {
      return this._native_api_32();
   }

   public ItemBuilder getPreviousPageNotExist() {
      return this._native_api_33();
   }

   public ItemBuilder getSwitcherEnabled() {
      return this._native_api_34();
   }

   public ItemBuilder getSwitcherDisabled() {
      return this._native_api_35();
   }

   public String getMenuTitle() {
      return this._native_api_36();
   }

   public Map<String, Pair<ClanGlowMemberMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_37();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_38();
   }

   public List<Color> getColors() {
      return this._native_api_39();
   }

   public String getColorIconNameBase() {
      return this._native_api_40();
   }

   public List<String> getColorIconLoreBase() {
      return this._native_api_41();
   }

   public String getColorIconNameSelected() {
      return this._native_api_42();
   }

   public List<String> getColorIconLoreSelected() {
      return this._native_api_43();
   }

   public String getPlayerHeadName() {
      return this._native_api_44();
   }

   public List<String> getPlayerHeadLore() {
      return this._native_api_45();
   }

   private static void _sec_f29de7() {
   }

   static {
      _native_clinit_46();
   }

   private static String _str_181155(int var0, int var1) {
      String var2 = _c_6a35a1[var0];
      switch (var2 != null ? 752742341 : -1417812188) {
         case -1417812188:
            byte[] var3 = _b_826d86[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               91, 74, -42, 73, -90, 60, -21, -64, 8, -28, -115, -76, 50, 82, 42, 11, 76, -86, -75, -98, -11, 2, 83, -106, -45, -36, -122, 16, 106, 5, -43, 50
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -449901225 : 1664833797) {
                  case -449901225:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1610749844) {
                        case 1610749844:
                           continue;
                        default:
                           throw null;
                     }
                  case 1664833797:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6a35a1[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 752742341:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_826d86[0] = new byte[]{-85, -36, -91, 15, 81, -80, -127, -111, -24, 49, -31, -29, -50, -57, 92};
      _b_826d86[1] = new byte[]{84};
      _b_826d86[2] = new byte[]{-88};
      _b_826d86[3] = new byte[]{-105, 3, 19, -45, 70, 50, 32, 87};
      _b_826d86[4] = new byte[]{80};
      _b_826d86[5] = new byte[]{39, 80, -90, 30, -6, 97, -107, -102};
      _b_826d86[6] = new byte[]{18};
      _b_826d86[7] = new byte[]{48, -36, 54, 90, -15, -19, 5, -34};
      _b_826d86[8] = new byte[]{
         76, -109, -72, 58, 71, 55, -124, -110, -23, -32, -30, -25, -45, 80, 69, 91, -84, -100, 43, -99, 66, 104, 95, -108, 87, -73, -70
      };
      _b_826d86[9] = new byte[]{
         65, 54, -15, 70, 75, -94, -51, -18, -28, 75, -86, -91, -34, -13, 13, 21, -96, 13, -109, -80, 24, -111, -124, -21, 105, 19, -61, 108, -29, -53, -96
      };
      _b_826d86[10] = new byte[]{-126, -88, 41, -5, -119, 3, -28, 28, 116, -75, 30, 105, 115, 3, -66, -41, 52, -5, 42, 67, -73, 83, -60, 74, -94};
      _b_826d86[11] = new byte[]{110};
      _b_826d86[12] = new byte[]{37, -69, 43, 99, -24, -118, 24, -25};
      _b_826d86[13] = new byte[]{120, -60, -45, -16, 115, 49, -17, 107, -35, -31, -119, 28, -26, 104, 46, -84, -104, -109, -79, 58};
      _b_826d86[14] = new byte[]{-88};
   }

   private static void _str_chunk_1() {
      _b_826d86[15] = new byte[]{64, 16, -15, 76, -101, 33, -62, -56};
      _b_826d86[16] = new byte[]{37};
      _b_826d86[17] = new byte[]{-98, -45, 28, -120, 85, -30, 47, 12};
      _b_826d86[18] = new byte[]{-39};
      _b_826d86[19] = new byte[]{14, 26, -85, -73, -55, 43, -104, 51};
      _b_826d86[20] = new byte[]{7, -14, 86, -92, 12, 13, 107, 10, -93, -22, 13, 126, -104, 104};
      _b_826d86[21] = new byte[]{93, 108, 56, -11, -93, 85, 12, 124, 6, -41, 42, 8, 60, 124, -48, -90};
      _b_826d86[22] = new byte[]{-40, -32, 112, -105, 38, -39, 68, 30, -125, 91, 98, 97, -82, -19, -58, -43, -57, 8, 7, 81};
      _b_826d86[23] = new byte[]{65, 56, -8, -63, 74, -56, -59, 98, -28, 16, -93, 21};
      _b_826d86[24] = new byte[]{107, 101, -122, -38, -107, 92, -84, 68, 45, -36, -45, 45, 7, 111, 51, -104, 116, -115, -15, 28};
      _b_826d86[25] = new byte[]{56, -81, -34, 124, -58, -106, -12, -30, 126, 22, -117, -117, 84, -91, 107, 53, 48, 90, -9, -85, -98, -17, 79, -78};
      _b_826d86[26] = new byte[]{-27, 66, 18, 20, 9, 40};
      _b_826d86[27] = new byte[]{-97, 15, 100, -80, 34, 104, 94, 56, -51, -95};
      _b_826d86[28] = new byte[]{
         -97,
         -126,
         18,
         -74,
         -107,
         26,
         47,
         28,
         58,
         -9,
         72,
         89,
         -16,
         46,
         -72,
         -74,
         28,
         -41,
         20,
         34,
         -107,
         127,
         -9,
         -37,
         -31,
         -59,
         66,
         -58,
         89,
         39,
         -31,
         121,
         -113,
         -62,
         -78,
         72,
         37,
         -24,
         -102,
         -33,
         -75,
         39,
         -8,
         -76,
         -75,
         -38
      };
      _b_826d86[29] = new byte[]{-31, 6, -19, -29, 27, 106, -55, 125, -94};
   }

   private static void _str_chunk_2() {
      _b_826d86[30] = new byte[]{-50, 0, 8, -64, 51, 118, 57, 73, -127, -82, 67, 61, -89, 24, -12, -126, -39};
      _b_826d86[31] = new byte[]{12, 51, 42, 98, -26, 69, 23, -21, 72, -99, 113, -97, 114, 43, -42, 32, 27};
      _b_826d86[32] = new byte[]{96, 90, 101, -116, -121, 44, 88, 5, 35, -12, 62, 113, 19, 66, -103, -50, 123};
      _b_826d86[33] = new byte[]{33, -105, -102, 120, -106, -2, -65, -17, 97, 54, -58, -105, 93, -51, 108, 35, 48, 121, -6, -67, -116};
      _b_826d86[34] = new byte[]{-14, -40, 90, -5, -7, 117, 103, 91, 86, -103, 0, 19, 109, 20, -90, -106, 19, -25};
      _b_826d86[35] = new byte[]{-77, 8, 40, -68, 4, 97, 13, 43, -13, -87, 116, 83, -49, 82, -33, -32, -80, -27, 70, 112, 31, 72};
      _b_826d86[36] = new byte[]{-92, -97, -49, -57, -82, 1, -14, 102, 1, -23, -107, 38, 58, 99, 51, -94, 69, -95, -84, 60};
      _b_826d86[37] = new byte[]{-11, 120, -69, -37, 25, 76, -125, 94, -86, -41, -95, 39, -98, 98, 78, -40, -29, -106, -57, 6};
      _b_826d86[38] = new byte[]{-4, -125, 63, -124, -10, 72, 2, 46, 88, -101, 100, 91, 98, 47, -62, -40, -19, -124, 10, 17, -58, 45, -33, 24, -48};
      _b_826d86[39] = new byte[]{-123, -11, -52, 31, 105, -63, -12, -102, -38, 90, -42, -31, -32, -16, 57, 28, -109, 27, -80, -62};
      _b_826d86[40] = new byte[]{-43, 52, 21, -67, 57, 0, 45, 56, -118, -101, 15, 65, -66, 46, -32, -66, -46, -34, 118, 96, 123, 103, -103, 105};
      _b_826d86[41] = new byte[]{-122, 100, -18, -82, -115, -108, -46, 61, -45, 45, -29, 17, 123, -102, 119, -81, 53};
      _b_826d86[42] = new byte[]{111, 0, -89, -16, -125, 52, -97, 117, 48, -81, -67, 14, 10, 5, 82, -13, 104, -22, -60, 45, -63, 83, 43, 36};
      _b_826d86[43] = new byte[]{42, 8, 83, 107, 32, -112, 110, -63, -114, 67, 8, -76, -75, -56, -81, 5};
      _b_826d86[44] = new byte[]{26, -117, 58, 34, -14, -29, 75, -69, 77, 44, 109, -120, 109, -98, -54, 124};
   }

   private static void _str_chunk_3() {
      _b_826d86[45] = new byte[]{
         4, 74, -64, 61, 15, -22, -4, -84, -95, 63, -101, -30, 109, 81, -42, -57, 19, -7, 86, 2, -32, 6, -20, 31, -40, -26, 46, -99, 126, 5, 54
      };
      _b_826d86[46] = new byte[]{36, 34, 69, 126, -52, 74, 52, -25, 115, -123, 18, -44, 81, 57, -86, 32};
      _b_826d86[47] = new byte[]{-2, -85, -112, 9, 18, -63, -17};
      _b_826d86[48] = new byte[]{45, -60};
      _b_826d86[49] = new byte[]{121, 48, 45, 71, -57, 83, 27, -62, 101, -59, 123, -69, 74, 57};
      _b_826d86[50] = new byte[]{61, -77, 114, -27, -40, -63, 27, 108, 110, 8, 56, 22, 72, -93, -114, -73, 100, 84, 4, 50, -111, -17, -15, 54};
      _b_826d86[51] = new byte[]{97, -102, -83, -102, -33, -2, -122, 17, 111};
      _b_826d86[52] = new byte[]{-17, -11, -13, 44, 93, -114, -51};
      _b_826d86[53] = new byte[]{-125, -80, -49, -54, 106};
      _b_826d86[54] = new byte[]{77, 16, 21, 93, -80, 103};
   }

   private void _native_api_28() {
      switch ((5383 * 5384 & 1) != 0 ? 1323242452 : 1024430798) {
         case 1024430798:
            ConfigurationSection var1 = this.config.createSection(_str_181155(0, 587593881));
            _jvm_bridge_49(
               _jvm_bridge_48(_jvm_bridge_47(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_181155(1, -1120731857)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_181155(2, 527171499))
            );
            var1.set(_str_181155(3, -106666092), _jvm_bridge_50(ClanGlowMemberMenu.Action.NONE));
            _jvm_bridge_52(_jvm_bridge_51(new ItemBuilder(Material.AIR), Sound.UI_BUTTON_CLICK), var1.createSection(_str_181155(4, 1540936543)));
            var1.set(_str_181155(5, 873542696), _jvm_bridge_53(ClanGlowMemberMenu.Action.TOGGLE_STATE));
            _jvm_bridge_56(
               _jvm_bridge_55(_jvm_bridge_54(new ItemBuilder(Material.AIR), ""), Sound.UI_BUTTON_CLICK), var1.createSection(_str_181155(6, -1773561599))
            );
            var1.set(_str_181155(7, 1887549475), _jvm_bridge_57(ClanGlowMemberMenu.Action.PLAYER_HEAD));
            ItemBuilder var10000 = _jvm_bridge_58(new ItemBuilder(Material.LEATHER_CHESTPLATE), _str_181155(8, -759252431));
            String[] var10001 = new String[1740376392 ^ 1740376394];
            var10001[2078471069 ^ 2078471069] = _str_181155(9, -1393090756);
            var10001[548274711 ^ 548274710] = _str_181155(10, 221217279);
            _jvm_bridge_61(
               _jvm_bridge_60(_jvm_bridge_59(var10000, Arrays.asList(var10001)), Sound.UI_BUTTON_CLICK), var1.createSection(_str_181155(11, -278381199))
            );
            var1.set(_str_181155(12, 1235017530), _jvm_bridge_62(ClanGlowMemberMenu.Action.DROP_COLOR));
            _jvm_bridge_65(
               _jvm_bridge_64(_jvm_bridge_63(new ItemBuilder(Material.SPECTRAL_ARROW), _str_181155(13, 735426565)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_181155(14, -2079458143))
            );
            var1.set(_str_181155(15, 1715893321), _jvm_bridge_66(ClanGlowMemberMenu.Action.RETURN));
            _jvm_bridge_67(new ItemBuilder(Material.AIR), var1.createSection(_str_181155(16, -1066195140)));
            var1.set(_str_181155(17, -1565804665), _jvm_bridge_68(ClanGlowMemberMenu.Action.BACK));
            _jvm_bridge_69(new ItemBuilder(Material.AIR), var1.createSection(_str_181155(18, 1021555148)));
            var1.set(_str_181155(19, -1659077093), _jvm_bridge_70(ClanGlowMemberMenu.Action.NEXT));
            _jvm_bridge_73(
               _jvm_bridge_72(_jvm_bridge_71(new ItemBuilder(Material.ARROW), _str_181155(20, 2135985786)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_181155(21, -645314698))
            );
            _jvm_bridge_76(
               _jvm_bridge_75(_jvm_bridge_74(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_181155(1, -1120731857)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_181155(22, -1144927245))
            );
            _jvm_bridge_79(
               _jvm_bridge_78(_jvm_bridge_77(new ItemBuilder(Material.ARROW), _str_181155(23, 368985148)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_181155(24, -164147648))
            );
            _jvm_bridge_82(
               _jvm_bridge_81(_jvm_bridge_80(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_181155(1, -1120731857)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_181155(25, 1349485587))
            );
            ConfigurationSection var2 = this.config.createSection(_str_181155(26, 849897437));
            _jvm_bridge_83(var2);
            return;
         case 1323242452:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_29() {
      switch ((6683 * 6684 & 1) != 0 ? -864931260 : -1608825050) {
         case -1608825050:
            _jvm_bridge_84(this, _str_181155(27, -1931730775), _str_181155(28, 1830071778));
            switch (!this.config.contains(_str_181155(0, 587593881)) ? 1323310757 : -238567565) {
               case 1323310757:
                  this.config.createSection(_str_181155(0, 587593881));
               case -238567565:
                  switch (!this.config.contains(_str_181155(26, 849897437)) ? 1179001005 : 416619234) {
                     case 1179001005:
                        this.config.createSection(_str_181155(26, 849897437));
                     case 416619234:
                        String var10001 = _str_181155(29, -817028397);
                        String[] var10002 = new String[-418127 + 418131];
                        var10002[-19538784 + 19538784] = _str_181155(30, -1450808627);
                        var10002[-150007105 + 150007106] = _str_181155(31, 196303119);
                        var10002[-215210395 + 215210397] = _str_181155(31, 196303119);
                        var10002[-452980000 ^ -452979997] = _str_181155(32, -437571463);
                        _jvm_bridge_85(this, var10001, Arrays.asList(var10002));
                        switch (!this.config.contains(_str_181155(33, 1176744221)) ? 1932736059 : -1625161202) {
                           case 1932736059:
                              _jvm_bridge_89(
                                 _jvm_bridge_88(
                                    _jvm_bridge_87(
                                       _jvm_bridge_86(new ItemBuilder(Material.LIME_DYE), _str_181155(34, 542962575)),
                                       (((202329204 ^ -202329203) + ((202329204 & -202329203) << 1)) != 0)
                                    ),
                                    Sound.UI_BUTTON_CLICK
                                 ),
                                 this.config.createSection(_str_181155(33, 1176744221))
                              );
                           case -1625161202:
                              switch (!this.config.contains(_str_181155(35, -2104414577)) ? 580744531 : 309762243) {
                                 case 580744531:
                                    _jvm_bridge_92(
                                       _jvm_bridge_91(_jvm_bridge_90(new ItemBuilder(Material.RED_DYE), _str_181155(36, 482981593)), Sound.UI_BUTTON_CLICK),
                                       this.config.createSection(_str_181155(35, -2104414577))
                                    );
                                 case 309762243:
                                    _jvm_bridge_93(this, _str_181155(37, -50242099), _str_181155(38, 1597636481));
                                    var10001 = _str_181155(39, 964087997);
                                    var10002 = new String[-2081582878 ^ -2081582877];
                                    var10002[-20340062 + 20340062] = "";
                                    _jvm_bridge_94(this, var10001, Arrays.asList(var10002));
                                    _jvm_bridge_95(this, _str_181155(40, -1683025427), _str_181155(41, 1978145019));
                                    var10001 = _str_181155(42, -702732969);
                                    var10002 = new String[-181391581 + 181391582];
                                    var10002[-168546433 + 168546433] = _str_181155(43, -1336596649);
                                    _jvm_bridge_96(this, var10001, Arrays.asList(var10002));
                                    _jvm_bridge_97(this, _str_181155(44, 311274801), _str_181155(45, -322542215));
                                    var10001 = _str_181155(46, 1324483599);
                                    var10002 = new String[(172427462 ^ -172427461) + ((172427462 & -172427461) << 1)];
                                    var10002[894696736 ^ 894696736] = "";
                                    _jvm_bridge_98(this, var10001, Arrays.asList(var10002));
                                    switch (!this.config.contains(_str_181155(21, -645314698)) ? -1520320185 : -569895183) {
                                       case -1520320185:
                                          _jvm_bridge_101(
                                             _jvm_bridge_100(
                                                _jvm_bridge_99(new ItemBuilder(Material.ARROW), _str_181155(20, 2135985786)), Sound.UI_BUTTON_CLICK
                                             ),
                                             this.config.createSection(_str_181155(21, -645314698))
                                          );
                                       case -569895183:
                                          switch (!this.config.contains(_str_181155(22, -1144927245)) ? 570591134 : 1178556497) {
                                             case 570591134:
                                                _jvm_bridge_104(
                                                   _jvm_bridge_103(
                                                      _jvm_bridge_102(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_181155(1, -1120731857)),
                                                      Sound.UI_BUTTON_CLICK
                                                   ),
                                                   this.config.createSection(_str_181155(22, -1144927245))
                                                );
                                             case 1178556497:
                                                switch (!this.config.contains(_str_181155(24, -164147648)) ? -1360629163 : -1787807298) {
                                                   case -1360629163:
                                                      _jvm_bridge_107(
                                                         _jvm_bridge_106(
                                                            _jvm_bridge_105(new ItemBuilder(Material.ARROW), _str_181155(23, 368985148)), Sound.UI_BUTTON_CLICK
                                                         ),
                                                         this.config.createSection(_str_181155(24, -164147648))
                                                      );
                                                   case -1787807298:
                                                      switch (!this.config.contains(_str_181155(25, 1349485587)) ? -1706241572 : 1557427414) {
                                                         case -1706241572:
                                                            _jvm_bridge_110(
                                                               _jvm_bridge_109(
                                                                  _jvm_bridge_108(
                                                                     new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_181155(1, -1120731857)
                                                                  ),
                                                                  Sound.UI_BUTTON_CLICK
                                                               ),
                                                               this.config.createSection(_str_181155(25, 1349485587))
                                                            );
                                                         case 1557427414:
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
         case -864931260:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_30() {
      switch ((527 * 528 & 1) != 0 ? -597173345 : -430519462) {
         case -597173345:
            throw null;
         case -430519462:
            return _jvm_bridge_111(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('궔' ^ '귤'),
                           (char)('됡' ^ '둀'),
                           (char)(18349 ^ 18378),
                           (char)('ꋊ' ^ 'ꊯ'),
                           (char)('쑇' ^ '쐴'),
                           (char)(6670 ^ 6688),
                           (char)('럢' ^ '람'),
                           (char)('\ud819' ^ '\ud87c'),
                           (char)(18462 ^ 18534),
                           (char)('鳻' ^ '鲏'),
                           (char)(30953 ^ 30919),
                           (char)('詋' ^ '訮'),
                           (char)(14477 ^ 14581),
                           (char)(17213 ^ 17236),
                           (char)('鸳' ^ '鹀'),
                           (char)(20525 ^ 20569)
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_31() {
      switch ((2618 * 2619 & 1) != 0 ? 1995486248 : 1745595652) {
         case 1745595652:
            return _jvm_bridge_112(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('굹' ^ '괉'),
                           (char)('꾞' ^ '꿿'),
                           (char)(28625 ^ 28598),
                           (char)(22220 ^ 22185),
                           (char)(18948 ^ 19063),
                           (char)('\uda37' ^ '\uda19'),
                           (char)('髖' ^ '骸'),
                           (char)('듭' ^ '뒈'),
                           (char)('\ue458' ^ '\ue420'),
                           (char)(4864 ^ 4980),
                           (char)('鈗' ^ '鈹'),
                           (char)('쓓' ^ '쒽'),
                           (char)(10992 ^ 10911),
                           (char)('\ue1c5' ^ '\ue1b1'),
                           (char)(6455 ^ 6426),
                           (char)(13504 ^ 13477),
                           (char)(26070 ^ 26030),
                           (char)('韯' ^ '鞆'),
                           (char)(13877 ^ 13894),
                           (char)('讵' ^ '证')
                        }
                     )
                  )
            );
         case 1995486248:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_32() {
      switch ((3789 * 3790 & 1) != 0 ? 1372674025 : 1575994125) {
         case 1372674025:
            throw null;
         case 1575994125:
            return _jvm_bridge_113(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(12465 ^ 12481),
                           (char)('냋' ^ '낪'),
                           (char)('茫' ^ '荌'),
                           (char)('먙' ^ '멼'),
                           (char)(8252 ^ 8271),
                           (char)('\ueac2' ^ '\ueaec'),
                           (char)('螻' ^ '蟋'),
                           (char)(25059 ^ 24977),
                           (char)('뾂' ^ '뿧'),
                           (char)('꯬' ^ 'ꮚ'),
                           (char)('깲' ^ '긛'),
                           (char)(15411 ^ 15452),
                           (char)('謪' ^ '譟'),
                           (char)('\udc02' ^ '\udc71'),
                           (char)('胉' ^ '胧'),
                           (char)(27726 ^ 27691),
                           (char)('鍩' ^ '錑'),
                           (char)(17326 ^ 17351),
                           (char)('銹' ^ '鋊'),
                           (char)(24442 ^ 24334)
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_33() {
      switch ((5557 * 5558 & 1) != 0 ? -673188960 : 179162621) {
         case -673188960:
            throw null;
         case 179162621:
            return _jvm_bridge_114(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(7426 ^ 7538),
                           (char)('꾻' ^ '꿚'),
                           (char)(12994 ^ 12965),
                           (char)(14471 ^ 14562),
                           (char)(5056 ^ 5043),
                           (char)('킲' ^ '킜'),
                           (char)('ꪅ' ^ 'ꫵ'),
                           (char)('\uabfc' ^ 'ꮎ'),
                           (char)(19229 ^ 19320),
                           (char)(29903 ^ 29881),
                           (char)('츀' ^ '칩'),
                           (char)('촮' ^ '쵁'),
                           (char)(29092 ^ 29137),
                           (char)('펕' ^ '폦'),
                           (char)('ꒅ' ^ '꒫'),
                           (char)(14306 ^ 14220),
                           (char)('\ud945' ^ '\ud92a'),
                           (char)(6980 ^ 6960),
                           (char)('힏' ^ '힢'),
                           (char)(19826 ^ 19735),
                           (char)(31356 ^ 31236),
                           (char)(4243 ^ 4346),
                           (char)('쩅' ^ '쨶'),
                           (char)('띠' ^ '뜔')
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_34() {
      switch ((3566 * 3567 & 1) != 0 ? -339622545 : -301784279) {
         case -339622545:
            throw null;
         case -301784279:
            return _jvm_bridge_115(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(17697 ^ 17734),
                           (char)(12143 ^ 12035),
                           (char)(17535 ^ 17424),
                           (char)(17427 ^ 17508),
                           (char)('\ue267' ^ '\ue24a'),
                           (char)('팻' ^ '퍈'),
                           (char)('쌂' ^ '썵'),
                           (char)('訋' ^ '詢'),
                           (char)(20465 ^ 20357),
                           (char)('턲' ^ '텑'),
                           (char)('鬩' ^ '魁'),
                           (char)(12909 ^ 12808),
                           (char)(29364 ^ 29382),
                           (char)(29813 ^ 29787),
                           (char)(32753 ^ 32660),
                           (char)(30226 ^ 30332),
                           (char)('묡' ^ '뭀'),
                           (char)(8637 ^ 8671),
                           (char)('褴' ^ '襘'),
                           (char)('胲' ^ '肗'),
                           (char)(12985 ^ 13021)
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_35() {
      switch ((7501 * 7502 & 1) != 0 ? 1404296458 : -28964928) {
         case -28964928:
            return _jvm_bridge_116(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(30786 ^ 30757),
                           (char)('躁' ^ '軭'),
                           (char)('較' ^ '转'),
                           (char)(21821 ^ 21834),
                           (char)(17538 ^ 17583),
                           (char)('萈' ^ '葻'),
                           (char)('\ue796' ^ '\ue7e1'),
                           (char)(16625 ^ 16536),
                           (char)(5781 ^ 5857),
                           (char)(8976 ^ 9075),
                           (char)('뮬' ^ '믄'),
                           (char)('贖' ^ '赳'),
                           (char)('쁉' ^ '쀻'),
                           (char)(21729 ^ 21711),
                           (char)(21972 ^ 21936),
                           (char)(25330 ^ 25243),
                           (char)('썊' ^ '쌹'),
                           (char)(7007 ^ 6974),
                           (char)('팑' ^ '퍳'),
                           (char)('걅' ^ '갩'),
                           (char)(23707 ^ 23806),
                           (char)('醲' ^ '釖')
                        }
                     )
                  )
            );
         case 1404296458:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_36() {
      switch ((8132 * 8133 & 1) != 0 ? 30371376 : -1890166792) {
         case -1890166792:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('\uea6d' ^ '\uea00'),
                        (char)('\udc17' ^ '\udc72'),
                        (char)(25313 ^ 25231),
                        (char)('곓' ^ '겦'),
                        (char)(6010 ^ 5975),
                        (char)('고' ^ '겔'),
                        (char)('踪' ^ '蹃'),
                        (char)('놾' ^ '뇊'),
                        (char)('\udb0e' ^ '\udb62'),
                        (char)('큤' ^ '퀁')
                     }
                  )
               );
         case 30371376:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanGlowMemberMenu.Action, ItemBuilder>> _native_api_37() {
      switch ((9370 * 9371 & 1) != 0 ? -1983868281 : -333563798) {
         case -1983868281:
            throw null;
         case -333563798:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(20855 ^ 20766),
                        (char)(11915 ^ 12005),
                        (char)(19058 ^ 18948),
                        (char)('쎋' ^ '쏮'),
                        (char)(5626 ^ 5524),
                        (char)(14840 ^ 14732),
                        (char)(21816 ^ 21847),
                        (char)('\ud84c' ^ '\ud83e'),
                        (char)(19866 ^ 19939),
                        (char)(18537 ^ 18500),
                        (char)(9508 ^ 9549),
                        (char)('貗' ^ '賣'),
                        (char)('ꐔ' ^ 'ꑱ'),
                        (char)(6572 ^ 6593),
                        (char)('\ueb93' ^ '\uebe0')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys(((-1699607860 ^ -1699607860) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 407513173 : -1872268767) {
                  case -1872268767:
                     return var2;
                  case 407513173:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_117(var1.getConfigurationSection(var4));
                     ClanGlowMemberMenu.Action var6 = _jvm_bridge_119(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)('节' ^ '芬'),
                                    (char)(32107 ^ 32010),
                                    (char)(4331 ^ 4232),
                                    (char)(13504 ^ 13492),
                                    (char)(31708 ^ 31669),
                                    (char)('\ue469' ^ '\ue406'),
                                    (char)(22794 ^ 22884)
                                 }
                              ),
                           _jvm_bridge_118(ClanGlowMemberMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_120(var6, var5));
                     switch (-876468776) {
                        case -876468776:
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

   private Map<Integer, String> _native_api_38() {
      switch ((3261 * 3262 & 1) != 0 ? 1085488705 : 293315219) {
         case 293315219:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('읠' ^ '윉'),
                        (char)('釈' ^ '醦'),
                        (char)('裸' ^ '袎'),
                        (char)('\uda4b' ^ '\uda2e'),
                        (char)('鞷' ^ '韙'),
                        (char)(13967 ^ 14075),
                        (char)('萷' ^ '葘'),
                        (char)('諌' ^ '誾'),
                        (char)('횻' ^ '훂')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = (60116270 ^ -60116270) + ((60116270 & -60116270) << 1);

            label44:
            while (true) {
               switch (var3 < var1.size() ? -1044721774 : -181726769) {
                  case -1044721774:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)('\uda80' ^ '\udaa0')}));
                     int var6 = (144546381 ^ -144546381) + ((144546381 & -144546381) << 1);

                     while (true) {
                        switch (var6 < (8449085 ^ -8449076) + ((8449085 & -8449076) << 1) ? -465826941 : -1495444093) {
                           case -1495444093:
                              var3++;
                              switch (347235198) {
                                 case 347235198:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           case -465826941:
                              int var7 = ((86466600 ^ -86466591) + ((86466600 & -86466591) << 1)) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (429102944) {
                                 case 429102944:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case -181726769:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 1085488705:
            throw null;
         default:
            throw null;
      }
   }

   private List<Color> _native_api_39() {
      switch ((1010 * 1011 & 1) != 0 ? 1919456864 : -1410706617) {
         case -1410706617:
            ArrayList var1 = new ArrayList();
            Iterator var2 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{(char)('짷' ^ '즔'), (char)('뛯' ^ '뚀'), (char)('꼭' ^ '꽁'), (char)(19122 ^ 19165), (char)(23167 ^ 23053), (char)(20617 ^ 20730)}
                  )
               )
               .getKeys(((-143288592 ^ -143288592) != 0))
               .iterator();

            while (true) {
               switch (var2.hasNext() ? 1968468458 : 55831120) {
                  case 55831120:
                     return var1;
                  case 1968468458:
                     String var3 = (String)var2.next();
                     int var4 = this.config
                        .getInt(
                           new String(
                                 new char[]{
                                    (char)('쟶' ^ '잕'),
                                    (char)('닽' ^ '늒'),
                                    (char)(7364 ^ 7336),
                                    (char)('鄀' ^ '酯'),
                                    (char)('값' ^ '걠'),
                                    (char)(9709 ^ 9630),
                                    (char)('輞' ^ '輰')
                                 }
                              )
                              + var3
                              + new String(new char[]{(char)(5411 ^ 5389), (char)(29008 ^ 28962)})
                        );
                     int var5 = this.config
                        .getInt(
                           new String(
                                 new char[]{
                                    (char)(16487 ^ 16388),
                                    (char)(8815 ^ 8704),
                                    (char)('ꎱ' ^ 'ꏝ'),
                                    (char)('\uda4e' ^ '\uda21'),
                                    (char)(27403 ^ 27513),
                                    (char)('\ue3ec' ^ '\ue39f'),
                                    (char)(10582 ^ 10616)
                                 }
                              )
                              + var3
                              + new String(new char[]{(char)(30780 ^ 30738), (char)('푘' ^ '퐿')})
                        );
                     int var6 = this.config.getInt(_str_181155(47, 791318214) + var3 + _str_181155(48, -1989940136));
                     var1.add(Color.fromRGB(var4, var5, var6));
                     switch (1040281178) {
                        case 1040281178:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1919456864:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_40() {
      switch ((6066 * 6067 & 1) != 0 ? -966058010 : 517183033) {
         case -966058010:
            throw null;
         case 517183033:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(21930 ^ 21961),
                        (char)('쀼' ^ '쁓'),
                        (char)('핽' ^ '픑'),
                        (char)('긾' ^ '깑'),
                        (char)('쏪' ^ '쎘'),
                        (char)(16012 ^ 16033),
                        (char)('\ueec4' ^ '\ueead'),
                        (char)(20459 ^ 20360),
                        (char)('찫' ^ '채'),
                        (char)(20820 ^ 20794),
                        (char)(18062 ^ 18083),
                        (char)('왗' ^ '옹'),
                        (char)(15632 ^ 15729),
                        (char)('薏' ^ '藢'),
                        (char)(7806 ^ 7707),
                        (char)('黼' ^ '黒'),
                        (char)(19650 ^ 19616),
                        (char)(22723 ^ 22690),
                        (char)(27978 ^ 27961),
                        (char)('ꆘ' ^ 'ꇽ')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private List<String> _native_api_41() {
      switch ((313 * 314 & 1) != 0 ? 1455372040 : -961461508) {
         case -961461508:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('럀' ^ '랣'),
                        (char)('톣' ^ '퇌'),
                        (char)(19466 ^ 19558),
                        (char)(22777 ^ 22678),
                        (char)(13788 ^ 13742),
                        (char)('聄' ^ '聩'),
                        (char)('\ud861' ^ '\ud808'),
                        (char)(6842 ^ 6873),
                        (char)(27294 ^ 27377),
                        (char)(17950 ^ 18032),
                        (char)(14364 ^ 14385),
                        (char)(4667 ^ 4695),
                        (char)('혭' ^ '홂'),
                        (char)(18551 ^ 18437),
                        (char)('\ue84a' ^ '\ue82f'),
                        (char)(5616 ^ 5598),
                        (char)('\udc1a' ^ '\udc78'),
                        (char)('ꮬ' ^ 'ꯍ'),
                        (char)(17076 ^ 17095),
                        (char)('\uded9' ^ '\udebc')
                     }
                  )
               );
         case 1455372040:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_42() {
      switch ((9883 * 9884 & 1) != 0 ? -186932380 : -1753690497) {
         case -1753690497:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('떘' ^ '뗻'),
                        (char)(17252 ^ 17163),
                        (char)(12848 ^ 12892),
                        (char)('뺲' ^ '뻝'),
                        (char)('\ud867' ^ '\ud815'),
                        (char)('ꔜ' ^ 'ꔱ'),
                        (char)(21078 ^ 21055),
                        (char)(28557 ^ 28654),
                        (char)('럪' ^ '랅'),
                        (char)('ꉰ' ^ 'ꈞ'),
                        (char)('鴰' ^ '鴝'),
                        (char)('魘' ^ '鬶'),
                        (char)('隠' ^ '雁'),
                        (char)(24601 ^ 24692),
                        (char)('훘' ^ '횽'),
                        (char)('쐺' ^ '쐔'),
                        (char)(16943 ^ 16988),
                        (char)('\ue45b' ^ '\ue43e'),
                        (char)('쇞' ^ '솲'),
                        (char)('걪' ^ '갏'),
                        (char)(13128 ^ 13099),
                        (char)(13921 ^ 13845),
                        (char)('鋁' ^ '銤'),
                        (char)(29155 ^ 29063)
                     }
                  )
               );
         case -186932380:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_43() {
      switch ((2676 * 2677 & 1) != 0 ? 1983141180 : 502089435) {
         case 502089435:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(16485 ^ 16390),
                        (char)(23737 ^ 23766),
                        (char)('黉' ^ '麥'),
                        (char)('룺' ^ '뢕'),
                        (char)('아' ^ '씶'),
                        (char)('螩' ^ '螄'),
                        (char)(24591 ^ 24678),
                        (char)('饍' ^ '餮'),
                        (char)(6297 ^ 6390),
                        (char)(11709 ^ 11731),
                        (char)('횉' ^ '횤'),
                        (char)(19807 ^ 19763),
                        (char)(17072 ^ 17119),
                        (char)('釅' ^ '醷'),
                        (char)('\udbbf' ^ '\udbda'),
                        (char)('뜨' ^ '뜆'),
                        (char)(16290 ^ 16337),
                        (char)(11553 ^ 11588),
                        (char)('聴' ^ '耘'),
                        (char)(30579 ^ 30486),
                        (char)('蚵' ^ '蛖'),
                        (char)('\ued1d' ^ '\ued69'),
                        (char)('꣏' ^ 'ꢪ'),
                        (char)(19043 ^ 18951)
                     }
                  )
               );
         case 1983141180:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_44() {
      switch ((7276 * 7277 & 1) != 0 ? -309614279 : 434082174) {
         case -309614279:
            throw null;
         case 434082174:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('ꢰ' ^ 'ꣀ'),
                        (char)('삐' ^ '샼'),
                        (char)('\udc98' ^ '\udcf9'),
                        (char)(28521 ^ 28432),
                        (char)(12822 ^ 12915),
                        (char)('\uda75' ^ '\uda07'),
                        (char)('ꚷ' ^ 'Ꚛ'),
                        (char)(16203 ^ 16162),
                        (char)('퉜' ^ '툨'),
                        (char)('\udfc4' ^ '\udfa1'),
                        (char)('엵' ^ '얘'),
                        (char)(23614 ^ 23568),
                        (char)('蹎' ^ '踠'),
                        (char)('\uebf7' ^ '\ueb96'),
                        (char)(15310 ^ 15267),
                        (char)('푝' ^ '퐸')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private List<String> _native_api_45() {
      switch ((6758 * 6759 & 1) != 0 ? -883093813 : -1070902134) {
         case -1070902134:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(17753 ^ 17705),
                        (char)(6661 ^ 6761),
                        (char)('\uea2f' ^ '\uea4e'),
                        (char)(13639 ^ 13630),
                        (char)(20694 ^ 20659),
                        (char)('삶' ^ '샄'),
                        (char)(10175 ^ 10130),
                        (char)(29347 ^ 29386),
                        (char)('鹶' ^ '鸂'),
                        (char)(4842 ^ 4751),
                        (char)('뜮' ^ '띃'),
                        (char)('뱸' ^ '뱖'),
                        (char)('꤅' ^ 'ꥩ'),
                        (char)('\ueffb' ^ '\uef94'),
                        (char)('듺' ^ '뒈'),
                        (char)(8345 ^ 8444)
                     }
                  )
               );
         case -883093813:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_46() {
      _c_6a35a1 = new String[55];
      _b_826d86 = new byte[55][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_f29de7();
   }

   private static ItemBuilder _jvm_bridge_47(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_48(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_49(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_50(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_51(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_52(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_53(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_54(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_55(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_56(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_57(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_58(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_59(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_60(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_61(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_62(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_63(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_64(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_65(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_66(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_67(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_68(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_69(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_70(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_71(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_72(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_73(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_74(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_75(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_76(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_77(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_78(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_79(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_80(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_81(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_82(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static void _jvm_bridge_83(ConfigurationSection var0) {
      ClanGlobalGlowMenuConfig.setColors(var0);
   }

   private static void _jvm_bridge_84(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_85(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_86(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_87(ItemBuilder var0, boolean var1) {
      return var0.glow(var1);
   }

   private static ItemBuilder _jvm_bridge_88(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_89(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_90(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_91(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_92(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static void _jvm_bridge_93(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_94(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_95(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_96(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_97(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_98(ClanGlowMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_99(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_100(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_101(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_102(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_103(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_104(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_105(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_106(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_107(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_108(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_109(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_110(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_111(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_112(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_113(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_114(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_115(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_116(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_117(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_118(ClanGlowMemberMenu.Action var0) {
      return var0.name();
   }

   private static ClanGlowMemberMenu.Action _jvm_bridge_119(String var0) {
      return ClanGlowMemberMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_120(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
