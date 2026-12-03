package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.configuration.Config;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.menu.ClanKickConfirmationMenu;

public class ClanKickConfirmationMenuConfig extends Config {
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
   private static String[] _c_566c2c;
   private static byte[][] _b_5d19f0;

   public ClanKickConfirmationMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)('錛' ^ '鍶'), (char)('봊' ^ '뵯'), (char)('ꘈ' ^ 'Ꙧ'), (char)('裴' ^ '袁')})
            + var2
            + new String(
               new char[]{
                  (char)(20871 ^ 20940),
                  (char)('쳞' ^ '첷'),
                  (char)(31696 ^ 31667),
                  (char)('覯' ^ '规'),
                  (char)('ꎅ' ^ 'ꏆ'),
                  (char)('묵' ^ '뭚'),
                  (char)('띾' ^ '뜐'),
                  (char)('얔' ^ '엲'),
                  (char)('觎' ^ '覧'),
                  (char)('뾦' ^ '뿔'),
                  (char)('鑹' ^ '鐔'),
                  (char)(8677 ^ 8580),
                  (char)('讚' ^ '诮'),
                  (char)(20694 ^ 20671),
                  (char)(24180 ^ 24091),
                  (char)('계' ^ '겪'),
                  (char)(14602 ^ 14663),
                  (char)('뷥' ^ '부'),
                  (char)('鰀' ^ '鱮'),
                  (char)(31450 ^ 31407)
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_13();
   }

   @Override
   protected void checkDefault() {
      this._native_api_14();
   }

   public String getMenuTitle() {
      return this._native_api_15();
   }

   public Map<String, Pair<ClanKickConfirmationMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_16();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_17();
   }

   private static void _sec_d7e05f() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_b23ed1(int var0, int var1) {
      String var2 = _c_566c2c[var0];
      switch (var2 != null ? 845551816 : 532725860) {
         case 532725860:
            byte[] var3 = _b_5d19f0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               72,
               -119,
               -43,
               55,
               -26,
               -52,
               -74,
               -25,
               -20,
               -124,
               96,
               62,
               15,
               -24,
               34,
               55,
               -66,
               101,
               88,
               95,
               -122,
               -76,
               -67,
               -104,
               -102,
               77,
               -39,
               92,
               -113,
               120,
               83,
               2
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1583998894 : 413449348) {
                  case 413449348:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_566c2c[var0] = var7;
                     return var7;
                  case 1583998894:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-902535566) {
                        case -902535566:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 845551816:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_5d19f0[0] = new byte[]{-20, -78, -119, 120, 69, -19, -13, -65, 88, -4, 35, 96, -89, -48, 123};
      _b_5d19f0[1] = new byte[]{-4, -82, 27, 28, -92, 52, 120, -25, -81, 64, -82, 56, 77, 27, -19, 3, -4, -105, -106, 83, -59, 112, 114, -96};
      _b_5d19f0[2] = new byte[]{74};
      _b_5d19f0[3] = new byte[]{5, 10, 59, -92, -98, 8, 86, 121};
      _b_5d19f0[4] = new byte[]{57};
      _b_5d19f0[5] = new byte[]{-14};
      _b_5d19f0[6] = new byte[]{-84, -84, -46, -53, 46, -82, -65, 22};
      _b_5d19f0[7] = new byte[]{-62, -64, -85, -48, -101, 100, -56, 34, -112, 27, 30, -6, 115, 122, 93, -52, -61, -61};
      _b_5d19f0[8] = new byte[]{118};
      _b_5d19f0[9] = new byte[]{-53, 25, 110, -15, 85, 27, 3, 44};
      _b_5d19f0[10] = new byte[]{-34, 92, -96, 86, 119, 3, -38, -111, 106};
      _b_5d19f0[11] = new byte[]{-8, 121, -33, -15, 86, 60, -91, 33, 69, 116, 115, -8, -70, 24, 45, -15, 11};
      _b_5d19f0[12] = new byte[]{-49, -13, 3, 18, 34, -93, 107, -50, 36, -91, -69, 26, -46, -125};
      _b_5d19f0[13] = new byte[]{106, -56, 88, 124, -36, -119, 111, -84, -50, -48, -4, 123, 49, -95, -81, 108, -46, 35, -64, 20, -90, -31, 54, -33};
      _b_5d19f0[14] = new byte[]{48, -1, -123, -49, -35, -88, -16, 29, -55};
   }

   private static void _str_chunk_1() {
      _b_5d19f0[15] = new byte[]{55, -68, -37, 61, -42, -12, -69};
      _b_5d19f0[16] = new byte[]{-106, -122, -23, -97, 44};
      _b_5d19f0[17] = new byte[]{-48, -7, 38, -12, 126, -67};
   }

   private void _native_api_13() {
      switch ((2334 * 2335 & 1) != 0 ? -2099826149 : -679061452) {
         case -2099826149:
            throw null;
         case -679061452:
            ConfigurationSection var1 = this.config.createSection(_str_b23ed1(0, 707417549));
            _jvm_bridge_21(
               _jvm_bridge_20(_jvm_bridge_19(new ItemBuilder(Material.LIME_STAINED_GLASS_PANE), _str_b23ed1(1, -1273084270)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_b23ed1(2, 373824835))
            );
            var1.set(_str_b23ed1(3, -259019508), _jvm_bridge_22(ClanKickConfirmationMenu.Action.ACCEPT));
            _jvm_bridge_25(
               _jvm_bridge_24(_jvm_bridge_23(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_b23ed1(4, 1391798609)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_b23ed1(5, 1027391458))
            );
            var1.set(_str_b23ed1(6, -1620702276), _jvm_bridge_26(ClanKickConfirmationMenu.Action.NONE));
            _jvm_bridge_29(
               _jvm_bridge_28(_jvm_bridge_27(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_b23ed1(7, 2041457324)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_b23ed1(8, -611138694))
            );
            var1.set(_str_b23ed1(9, -1512390969), _jvm_bridge_30(ClanKickConfirmationMenu.Action.DENY));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((4387 * 4388 & 1) != 0 ? -765397018 : -653681740) {
         case -765397018:
            throw null;
         case -653681740:
            _jvm_bridge_31(
               this,
               new String(
                  new char[]{
                     (char)('ꒁ' ^ 'ꓬ'),
                     (char)('헧' ^ '햂'),
                     (char)('銸' ^ '鋖'),
                     (char)(5102 ^ 5019),
                     (char)(8558 ^ 8515),
                     (char)('\uecdf' ^ '\uecab'),
                     (char)(30379 ^ 30402),
                     (char)('ꦩ' ^ '\ua9dd'),
                     (char)('Ꜹ' ^ 'Ꝕ'),
                     (char)('鳑' ^ '鲴')
                  }
               ),
               new String(
                  new char[]{
                     (char)('\uda12' ^ '\uda34'),
                     (char)(28718 ^ 28747),
                     (char)(22883 ^ 23932),
                     (char)(15532 ^ 14482),
                     (char)(32313 ^ 31245),
                     (char)('阕' ^ '鉗'),
                     (char)(28962 ^ 29968),
                     (char)('꣪' ^ '곟'),
                     (char)(32179 ^ 31219),
                     (char)(25013 ^ 25987),
                     (char)(11121 ^ 12101),
                     (char)('\ue352' ^ '\ue767'),
                     (char)(6548 ^ 7593),
                     (char)(6900 ^ 7884),
                     (char)('\ue73e' ^ '\ue30b'),
                     (char)(11681 ^ 11649),
                     (char)(25677 ^ 24695),
                     (char)('숽' ^ '옅'),
                     (char)(8673 ^ 9691),
                     (char)('뿷' ^ '믇'),
                     (char)('菐' ^ '菰'),
                     (char)(17770 ^ 17740),
                     (char)(14948 ^ 14930),
                     (char)(30264 ^ 30237),
                     (char)('ꪉ' ^ '\uaaf9'),
                     (char)('젦' ^ '졊'),
                     (char)('틲' ^ '튓'),
                     (char)('싦' ^ '슟'),
                     (char)(8879 ^ 8906),
                     (char)(20522 ^ 20568),
                     (char)(7049 ^ 7126),
                     (char)(25465 ^ 25367),
                     (char)(28809 ^ 28904),
                     (char)(7094 ^ 7131),
                     (char)(7486 ^ 7515),
                     (char)(20382 ^ 20411)
                  }
               )
            );
            switch (!this.config.contains(_str_b23ed1(0, 707417549)) ? 1137893292 : -1276801857) {
               case 1137893292:
                  this.config.createSection(_str_b23ed1(0, 707417549));
               case -1276801857:
                  String var10001 = _str_b23ed1(10, 67353599);
                  String[] var10002 = new String[(148855241 ^ -148855238) + ((148855241 & -148855238) << 1)];
                  var10002[(146038859 ^ -146038859) + ((146038859 & -146038859) << 1)] = _str_b23ed1(11, -431238927);
                  var10002[-11191603 + 11191604] = _str_b23ed1(11, -431238927);
                  var10002[(56163541 ^ -56163539) + ((56163541 & -56163539) << 1)] = _str_b23ed1(11, -431238927);
                  _jvm_bridge_32(this, var10001, Arrays.asList(var10002));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((6885 * 6886 & 1) != 0 ? 718663832 : 2013816130) {
         case 718663832:
            throw null;
         case 2013816130:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(28119 ^ 28090),
                        (char)('麲' ^ '黗'),
                        (char)(19796 ^ 19770),
                        (char)('蓒' ^ '蒧'),
                        (char)(28085 ^ 28056),
                        (char)('옌' ^ '외'),
                        (char)(30140 ^ 30165),
                        (char)('\ue565' ^ '\ue511'),
                        (char)(6772 ^ 6680),
                        (char)('鴯' ^ '鵊')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanKickConfirmationMenu.Action, ItemBuilder>> _native_api_16() {
      switch ((9616 * 9617 & 1) != 0 ? 629424180 : 903540182) {
         case 629424180:
            throw null;
         case 903540182:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('ꦮ' ^ '꧇'),
                        (char)('鸧' ^ '鹉'),
                        (char)('贮' ^ '赘'),
                        (char)('\ue22e' ^ '\ue24b'),
                        (char)('\uab2f' ^ 'ꭁ'),
                        (char)(12518 ^ 12434),
                        (char)(28343 ^ 28376),
                        (char)('ꩧ' ^ 'ꨕ'),
                        (char)(13157 ^ 13084),
                        (char)('遠' ^ '遍'),
                        (char)(22801 ^ 22904),
                        (char)('굪' ^ '괞'),
                        (char)('읻' ^ '윞'),
                        (char)(18374 ^ 18347),
                        (char)('꣮' ^ 'ꢝ')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys((((91503226 ^ -91503226) + ((91503226 & -91503226) << 1)) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 1500332414 : 1192250037) {
                  case 1192250037:
                     return var2;
                  case 1500332414:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_33(var1.getConfigurationSection(var4));
                     ClanKickConfirmationMenu.Action var6 = _jvm_bridge_35(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)(18564 ^ 18602),
                                    (char)('\ud87d' ^ '\ud81c'),
                                    (char)('\udb4b' ^ '\udb28'),
                                    (char)(28760 ^ 28716),
                                    (char)('ꩈ' ^ 'ꨡ'),
                                    (char)('덨' ^ '댇'),
                                    (char)('뙼' ^ '똒')
                                 }
                              ),
                           _jvm_bridge_34(ClanKickConfirmationMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_36(var6, var5));
                     switch (770418549) {
                        case 770418549:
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

   private Map<Integer, String> _native_api_17() {
      switch ((2602 * 2603 & 1) != 0 ? 1443655324 : -1052631337) {
         case -1052631337:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('윿' ^ '읖'),
                        (char)('跬' ^ '趂'),
                        (char)('\uefa5' ^ '\uefd3'),
                        (char)('\ude0f' ^ '\ude6a'),
                        (char)('ꀼ' ^ 'ꁒ'),
                        (char)('꧸' ^ 'ꦌ'),
                        (char)('녫' ^ '넄'),
                        (char)(23899 ^ 23849),
                        (char)(8745 ^ 8784)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = -181091698 ^ -181091698;

            label44:
            while (true) {
               switch (var3 < var1.size() ? 116992995 : -1048772271) {
                  case -1048772271:
                     return var2;
                  case 116992995:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)('魉' ^ '魩')}));
                     int var6 = -185381071 + 185381071;

                     while (true) {
                        switch (var6 < (208913232 ^ -208913223) + ((208913232 & -208913223) << 1) ? 976185764 : -692778289) {
                           case -692778289:
                              var3++;
                              switch (546424452) {
                                 case 546424452:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           case 976185764:
                              int var7 = (-1897336680 ^ -1897336687) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (792173048) {
                                 case 792173048:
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
         case 1443655324:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_18() {
      _c_566c2c = new String[18];
      _b_5d19f0 = new byte[18][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_d7e05f();
   }

   private static ItemBuilder _jvm_bridge_19(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_20(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_21(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_22(ClanKickConfirmationMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_23(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_24(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_25(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_26(ClanKickConfirmationMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_27(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_28(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_29(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_30(ClanKickConfirmationMenu.Action var0) {
      return var0.name();
   }

   private static void _jvm_bridge_31(ClanKickConfirmationMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_32(ClanKickConfirmationMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_33(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_34(ClanKickConfirmationMenu.Action var0) {
      return var0.name();
   }

   private static ClanKickConfirmationMenu.Action _jvm_bridge_35(String var0) {
      return ClanKickConfirmationMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_36(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
