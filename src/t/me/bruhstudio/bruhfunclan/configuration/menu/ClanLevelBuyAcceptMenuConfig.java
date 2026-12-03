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
import t.me.bruhstudio.bruhfunclan.menu.ClanLvlBuyAcceptMenu;

public class ClanLevelBuyAcceptMenuConfig extends Config {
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
   private static String[] _c_557946;
   private static byte[][] _b_633b67;

   public ClanLevelBuyAcceptMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)('ꮹ' ^ 'ꯔ'), (char)(27064 ^ 27101), (char)('閩' ^ '闇'), (char)('땷' ^ '딂')})
            + var2
            + new String(
               new char[]{
                  (char)('Ꝏ' ^ '꜂'),
                  (char)('킿' ^ '탉'),
                  (char)(11811 ^ 11855),
                  (char)(25209 ^ 25147),
                  (char)('腵' ^ '脀'),
                  (char)('쮻' ^ '쯂'),
                  (char)(32305 ^ 32380),
                  (char)(17311 ^ 17402),
                  (char)(31444 ^ 31418),
                  (char)(32037 ^ 32080)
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

   public Map<String, Pair<ClanLvlBuyAcceptMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_16();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_17();
   }

   private static void _sec_e5b822() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_222021(int var0, int var1) {
      String var2 = _c_557946[var0];
      switch (var2 != null ? 2024674734 : -235731561) {
         case -235731561:
            byte[] var3 = _b_633b67[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -34, 0, 68, -127, 111, 5, -87, 27, 106, -34, 95, 18, -89, 19, 1, 120, 24, 51, 120, 106, -47, 104, 99, -22, 49, 101, 46, -120, -29, 92, 33, -30
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1409714356 : -673410728) {
                  case -1409714356:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1163000064) {
                        case -1163000064:
                           continue;
                        default:
                           throw null;
                     }
                  case -673410728:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_557946[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 2024674734:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_633b67[0] = new byte[]{-51, 46, 22, -14, 123, 49, -30, 127, 105, -77, 18, 112, -72, 62, 86};
      _b_633b67[1] = new byte[]{107};
      _b_633b67[2] = new byte[]{55};
      _b_633b67[3] = new byte[]{103, 55, -90, 46, -6, 117, 69, -71};
      _b_633b67[4] = new byte[]{-96, 124, 110, 125, -25, -6, -126, -11, -30, 41, 116, -1, 46, -37, 42, -102, -111, -8, 83, -117};
      _b_633b67[5] = new byte[]{82};
      _b_633b67[6] = new byte[]{-65, -26, 76, 65, 40, -92, -81, -42};
      _b_633b67[7] = new byte[]{54, 104, 52, 91, 113, -27, -39, -22, 117, 2, 47, -27, -71, -8, 112, -67, 6, -39, 8, -105, -50, -76, 18, 35};
      _b_633b67[8] = new byte[]{-89};
      _b_633b67[9] = new byte[]{60, 113, -14, 123, -72, 51, 17, -20};
      _b_633b67[10] = new byte[]{-111, -127, -101, 39, -41, 48, 118, -97, -45, -36, -128, -105, 30, 28, -33, -62, -96, 8};
      _b_633b67[11] = new byte[]{-54};
      _b_633b67[12] = new byte[]{-74, 85, -101, -98, 55, 23, 120, 9};
      _b_633b67[13] = new byte[]{56, -75, -57, -6, -114, -86, 51, 119, -100};
      _b_633b67[14] = new byte[]{20, 67, 49, 16, -91, 70, -36, -118, -86, -99, 42, -125, 109, 80, 116, -23, -46};
   }

   private static void _str_chunk_1() {
      _b_633b67[15] = new byte[]{-88, 35, 121, -14, 0, 38, -108, 104, 28, -3, 98, 97, -51, 48, 60, 11, 110};
      _b_633b67[16] = new byte[]{59, 110, 72, 84, -118, 107, -91, -50, -113, -80, 83, -57, 66, 125, 13, -83, -3};
      _b_633b67[17] = new byte[]{7, -106, -88, 115, -11, -122, 78, -27, -4, 19, -66, -31, 36, -108};
      _b_633b67[18] = new byte[]{124, 7, -13, -31, -43, 6, 74, 123, -56, -52, -7, 124, 25, 28, -74, 8, -12, 51, -38, 10, 113, 123, -46, -122};
      _b_633b67[19] = new byte[]{-17, -93, 12, 92, 29, -76, -9, -60, 6};
      _b_633b67[20] = new byte[]{-55, -31, 81, -82, 55, -23, -65};
      _b_633b67[21] = new byte[]{39, -22, -114, 12, -126};
      _b_633b67[22] = new byte[]{20, -39, -48, 103, -91, -35};
   }

   private void _native_api_13() {
      switch ((9686 * 9687 & 1) != 0 ? 1077209409 : 1011610877) {
         case 1011610877:
            ConfigurationSection var1 = this.config.createSection(_str_222021(0, 371474554));
            _jvm_bridge_21(
               _jvm_bridge_20(_jvm_bridge_19(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_222021(1, -2011957099)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_222021(2, 709559217))
            );
            var1.set(_str_222021(3, -863823391), _jvm_bridge_22(ClanLvlBuyAcceptMenu.Action.NONE));
            _jvm_bridge_25(
               _jvm_bridge_24(_jvm_bridge_23(new ItemBuilder(Material.SPECTRAL_ARROW), _str_222021(4, 1861896792)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_222021(5, 20049630))
            );
            var1.set(_str_222021(6, -1553348557), _jvm_bridge_26(ClanLvlBuyAcceptMenu.Action.RETURN));
            _jvm_bridge_29(
               _jvm_bridge_28(_jvm_bridge_27(new ItemBuilder(Material.GREEN_STAINED_GLASS_PANE), _str_222021(7, 1168137934)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_222021(8, -408899016))
            );
            var1.set(_str_222021(9, -1713938525), _jvm_bridge_30(ClanLvlBuyAcceptMenu.Action.ACCEPT));
            _jvm_bridge_33(
               _jvm_bridge_32(_jvm_bridge_31(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_222021(10, 940554089)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_222021(11, -632875696))
            );
            var1.set(_str_222021(12, 2092858156), _jvm_bridge_34(ClanLvlBuyAcceptMenu.Action.DENY));
            return;
         case 1077209409:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((1559 * 1560 & 1) != 0 ? 221967907 : 1071207) {
         case 1071207:
            _jvm_bridge_35(
               this,
               new String(
                  new char[]{
                     (char)('荷' ^ '茚'),
                     (char)('쾂' ^ '쿧'),
                     (char)(17156 ^ 17258),
                     (char)('ꆝ' ^ 'ꇨ'),
                     (char)(15118 ^ 15139),
                     (char)('艵' ^ '舁'),
                     (char)(17825 ^ 17864),
                     (char)('霎' ^ '靺'),
                     (char)('\ue283' ^ '\ue2ef'),
                     (char)(8678 ^ 8579)
                  }
               ),
               new String(
                  new char[]{
                     (char)('\uddf6' ^ '\uddd0'),
                     (char)(25767 ^ 25745),
                     (char)('괶' ^ 'ꤩ'),
                     (char)('\ue842' ^ '\uec7c'),
                     (char)('클' ^ '푀'),
                     (char)('ꮎ' ^ '꿌'),
                     (char)('\ueda0' ^ '\ue992'),
                     (char)('켮' ^ '쬛'),
                     (char)('웖' ^ '슖'),
                     (char)('쓇' ^ '샱'),
                     (char)(9515 ^ 8479),
                     (char)('뺷' ^ '몂'),
                     (char)(15061 ^ 16104),
                     (char)('돯' ^ '럗'),
                     (char)(13154 ^ 14167),
                     (char)('鸑' ^ '鸱'),
                     (char)('곖' ^ '꣩'),
                     (char)(23342 ^ 24336),
                     (char)('莏' ^ '螵'),
                     (char)('뽐' ^ '묓'),
                     (char)(25010 ^ 25997),
                     (char)('闧' ^ '針'),
                     (char)(27972 ^ 27004)
                  }
               )
            );
            switch (!this.config.contains(_str_222021(0, 371474554)) ? -477866863 : -825639389) {
               case -477866863:
                  this.config.createSection(_str_222021(0, 371474554));
               case -825639389:
                  String var10001 = _str_222021(13, 519429007);
                  String[] var10002 = new String[-59492620 + 59492623];
                  var10002[-1604116772 ^ -1604116772] = _str_222021(14, -1322425454);
                  var10002[-27071510 + 27071511] = _str_222021(15, 1399128878);
                  var10002[(113498424 ^ -113498422) + ((113498424 & -113498422) << 1)] = _str_222021(16, -179024195);
                  _jvm_bridge_36(this, var10001, Arrays.asList(var10002));
                  return;
               default:
                  throw null;
            }
         case 221967907:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((1482 * 1483 & 1) != 0 ? -147254234 : -596697690) {
         case -596697690:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('膝' ^ '臰'),
                        (char)('썪' ^ '쌏'),
                        (char)(12997 ^ 12971),
                        (char)('\ue6b8' ^ '\ue6cd'),
                        (char)(30250 ^ 30215),
                        (char)(13147 ^ 13103),
                        (char)('텝' ^ '턴'),
                        (char)(21587 ^ 21543),
                        (char)('\ue38c' ^ '\ue3e0'),
                        (char)('餸' ^ '饝')
                     }
                  )
               );
         case -147254234:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanLvlBuyAcceptMenu.Action, ItemBuilder>> _native_api_16() {
      switch ((9414 * 9415 & 1) != 0 ? -2019586467 : -234245621) {
         case -2019586467:
            throw null;
         case -234245621:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('\ud95d' ^ '\ud934'),
                        (char)('誦' ^ '諈'),
                        (char)('둥' ^ '됓'),
                        (char)('躓' ^ '軶'),
                        (char)('콺' ^ '켔'),
                        (char)(27328 ^ 27316),
                        (char)(27391 ^ 27280),
                        (char)('윁' ^ '읳'),
                        (char)('譗' ^ '謮'),
                        (char)(8882 ^ 8863),
                        (char)('\udb43' ^ '\udb2a'),
                        (char)(7416 ^ 7308),
                        (char)(23703 ^ 23794),
                        (char)(10639 ^ 10722),
                        (char)('萛' ^ '葨')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys((((241189835 ^ -241189835) + ((241189835 & -241189835) << 1)) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 1650948304 : 1607804183) {
                  case 1607804183:
                     return var2;
                  case 1650948304:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_37(var1.getConfigurationSection(var4));
                     ClanLvlBuyAcceptMenu.Action var6 = _jvm_bridge_39(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)(15601 ^ 15583),
                                    (char)('윑' ^ '읰'),
                                    (char)('觷' ^ '覔'),
                                    (char)(32570 ^ 32590),
                                    (char)(16872 ^ 16769),
                                    (char)(19496 ^ 19527),
                                    (char)('\uaac4' ^ 'ꪪ')
                                 }
                              ),
                           _jvm_bridge_38(ClanLvlBuyAcceptMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_40(var6, var5));
                     switch (-1102971670) {
                        case -1102971670:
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
      switch ((7908 * 7909 & 1) != 0 ? 1420974667 : -1158628834) {
         case -1158628834:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('鷧' ^ '鶎'),
                        (char)('ꈯ' ^ 'ꉁ'),
                        (char)(15730 ^ 15620),
                        (char)(13830 ^ 13923),
                        (char)(9521 ^ 9567),
                        (char)('ꢵ' ^ 'ꣁ'),
                        (char)('\ued3b' ^ '\ued54'),
                        (char)(19640 ^ 19658),
                        (char)(25700 ^ 25629)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = -1306032336 ^ -1306032336;

            label44:
            while (true) {
               switch (var3 < var1.size() ? -1963419863 : 725077914) {
                  case -1963419863:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)(14263 ^ 14231)}));
                     int var6 = 1554907648 ^ 1554907648;

                     while (true) {
                        switch (var6 < -213859970 + 213859979 ? 1500386772 : 1598512791) {
                           case 1500386772:
                              int var7 = (-88317094 + 88317103) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (1084090665) {
                                 case 1084090665:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 1598512791:
                              var3++;
                              switch (-1578445917) {
                                 case -1578445917:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case 725077914:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 1420974667:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_18() {
      _c_557946 = new String[23];
      _b_633b67 = new byte[23][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_e5b822();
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

   private static String _jvm_bridge_22(ClanLvlBuyAcceptMenu.Action var0) {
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

   private static String _jvm_bridge_26(ClanLvlBuyAcceptMenu.Action var0) {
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

   private static String _jvm_bridge_30(ClanLvlBuyAcceptMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_31(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_32(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_33(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_34(ClanLvlBuyAcceptMenu.Action var0) {
      return var0.name();
   }

   private static void _jvm_bridge_35(ClanLevelBuyAcceptMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_36(ClanLevelBuyAcceptMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_37(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_38(ClanLvlBuyAcceptMenu.Action var0) {
      return var0.name();
   }

   private static ClanLvlBuyAcceptMenu.Action _jvm_bridge_39(String var0) {
      return ClanLvlBuyAcceptMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_40(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
