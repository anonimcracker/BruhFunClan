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
import t.me.bruhstudio.bruhfunclan.menu.ClanGlowMemberSelectorMenu;

public class ClanGlowMemberSelectorMenuConfig extends Config {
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
   private static String[] _c_5394e8;
   private static byte[][] _b_f63de3;

   public ClanGlowMemberSelectorMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)(14105 ^ 14196), (char)(25001 ^ 25036), (char)('ꤿ' ^ 'ꥑ'), (char)(6834 ^ 6855)})
            + var2
            + new String(
               new char[]{
                  (char)(19156 ^ 19091),
                  (char)(6314 ^ 6342),
                  (char)(6519 ^ 6424),
                  (char)(20656 ^ 20679),
                  (char)(12433 ^ 12508),
                  (char)(20449 ^ 20356),
                  (char)(7124 ^ 7097),
                  (char)('걱' ^ '갓'),
                  (char)('謹' ^ '譜'),
                  (char)(18345 ^ 18395),
                  (char)(28673 ^ 28754),
                  (char)(5224 ^ 5133),
                  (char)(23771 ^ 23735),
                  (char)(8502 ^ 8531),
                  (char)(6676 ^ 6775),
                  (char)(24660 ^ 24608),
                  (char)('횚' ^ '훵'),
                  (char)(18487 ^ 18501),
                  (char)('豆' ^ '谋'),
                  (char)(7552 ^ 7653),
                  (char)(31501 ^ 31587),
                  (char)('钔' ^ '铡')
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_20();
   }

   @Override
   protected void checkDefault() {
      this._native_api_21();
   }

   public ItemBuilder getNextPageExist() {
      return this._native_api_22();
   }

   public ItemBuilder getNextPageNotExist() {
      return this._native_api_23();
   }

   public ItemBuilder getPreviousPageExist() {
      return this._native_api_24();
   }

   public ItemBuilder getPreviousPageNotExist() {
      return this._native_api_25();
   }

   public String getMenuTitle() {
      return this._native_api_26();
   }

   public Map<String, Pair<ClanGlowMemberSelectorMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_27();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_28();
   }

   public String getPlayerItemName() {
      return this._native_api_29();
   }

   public List<String> getPlayerItemLore() {
      return this._native_api_30();
   }

   private static void _sec_a3ce7() {
   }

   static {
      _native_clinit_31();
   }

   private static String _str_c41de6(int var0, int var1) {
      String var2 = _c_5394e8[var0];
      switch (var2 != null ? -2143507057 : -1314976579) {
         case -2143507057:
            return var2;
         case -1314976579:
            byte[] var3 = _b_f63de3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -84,
               -122,
               100,
               -35,
               -24,
               -113,
               100,
               125,
               -70,
               122,
               -66,
               70,
               79,
               1,
               40,
               117,
               5,
               -33,
               12,
               -61,
               -35,
               -47,
               -44,
               -14,
               -11,
               58,
               3,
               112,
               14,
               -117,
               47,
               45
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 746182554 : -2132631261) {
                  case -2132631261:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5394e8[var0] = var7;
                     return var7;
                  case 746182554:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-2071386154) {
                        case -2071386154:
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
      _b_f63de3[0] = new byte[]{-33, -126, 79, -60, -100, -111, 86, 115, -39, 61, -118, 78, 48, 6, 6};
      _b_f63de3[1] = new byte[]{104};
      _b_f63de3[2] = new byte[]{-31};
      _b_f63de3[3] = new byte[]{72, 15, -2, 24, 32, 65, -16, -75};
      _b_f63de3[4] = new byte[]{-110, -23, 54, 75, 32, 99, 55, -7, 114, -98, -19, -63, -122, -38, 123, -3, -52, 7, 95, 72};
      _b_f63de3[5] = new byte[]{119};
      _b_f63de3[6] = new byte[]{-33, 93, 21, 119, -67, 19, 27, -38};
      _b_f63de3[7] = new byte[]{-46};
      _b_f63de3[8] = new byte[]{6, 55, -30, 51, 116, 121, -20, -98};
      _b_f63de3[9] = new byte[]{54};
      _b_f63de3[10] = new byte[]{-115, -29, 114, -20, -13, -83, 124, 65};
      _b_f63de3[11] = new byte[]{-74, 19, -117, -1, 4, -109, -117, 120, 87, 89, 81, 67, -93, 22};
      _b_f63de3[12] = new byte[]{77, -68, -58, -82, 10, -6, -49, 14, 83, 85, 85, 53, -90, 51, -98, 23};
      _b_f63de3[13] = new byte[]{-60, -116, -115, -52, -125, -54, -124, 108, -38, 101, 30, 92, 56, 30, -117, 100, 101, -35, -15, -61};
      _b_f63de3[14] = new byte[]{18, 103, -32, -101, -96, -24, -32, 17, -14, 29, 58, 41};
   }

   private static void _str_chunk_1() {
      _b_f63de3[15] = new byte[]{123, 94, 31, -127, 60, 24, 8, 54, 120, -75, -53, 16, -99, -53, 26, 41, -38, 15, 99, -114};
      _b_f63de3[16] = new byte[]{52, 89, 40, 39, 115, 31, 63, -112, 55, -78, -4, -74, -46, -52, 45, -124, -126, 21, 10, 57, 77, 6, -116, 25};
      _b_f63de3[17] = new byte[]{104, -110, -2, 85, 108, -118, -7, -12, 127, 110};
      _b_f63de3[18] = new byte[]{
         38,
         38,
         14,
         44,
         -107,
         -110,
         14,
         -81,
         -58,
         89,
         -43,
         -91,
         51,
         47,
         67,
         -108,
         121,
         -4,
         -106,
         113,
         -14,
         -106,
         -23,
         65,
         -23,
         125,
         56,
         -62,
         32,
         -51,
         40,
         -98,
         -72,
         -64,
         100,
         110,
         -12
      };
      _b_f63de3[19] = new byte[]{-31, 84, 80, 122, -94, 71, 73, -51, -25};
      _b_f63de3[20] = new byte[]{11, 78, 53, -35, 79, 71, 53, 125, 29, -78, -17, 70, -24, -55, 121, 117, -94};
      _b_f63de3[21] = new byte[]{109, 87, -5, 123, 62, 94, -5, -37, 108, -85, 33, -32, -103, -48, -73, -45, -60};
      _b_f63de3[22] = new byte[]{-117, -39, -91, 25, -43, -48, -91, -71, -115, 37, 127, -126, 114, 94, -23, -79, 46};
      _b_f63de3[23] = new byte[]{121, -104, -94, -18, 40, -113, -18, 94, 107, 109, 116, 34, -124, 18, -30, 90};
      _b_f63de3[24] = new byte[]{
         -13, 6, 79, 81, -31, 74, 113, -78, -86, -75, -21, -55, 1, -21, 120, -6, 74, 77, 12, 6, -59, 31, -63, 41, -45, -29, 18, -76, 18, 25
      };
      _b_f63de3[25] = new byte[]{-85, -50, 50, -85, -6, -39, 126, 27, -71, 59, -28, 103, 84, 74, 109, 31};
      _b_f63de3[26] = new byte[]{69, 0, -3, -43, 66, 28, -10, 121, 28, -89, 42, 79, -4, -106};
      _b_f63de3[27] = new byte[]{69, 81, -107, 103, 25, 92, -63, -57, 83, -72, 94, -14, -70, -34, -39, -33, -94, 15, -24, 121, 54, 18, 35, 68};
      _b_f63de3[28] = new byte[]{-68, -58, 88, -102, -69, -35, 78, 56, -9};
      _b_f63de3[29] = new byte[]{-96, 113, 20, 40, -85, 117, 23};
   }

   private static void _str_chunk_2() {
      _b_f63de3[30] = new byte[]{-14, 60, -37, 74, -94};
      _b_f63de3[31] = new byte[]{36, 104, -5, -31, 96, 96};
   }

   private void _native_api_20() {
      switch ((3713 * 3714 & 1) != 0 ? 276128145 : -456146945) {
         case -456146945:
            ConfigurationSection var1 = this.config.createSection(_str_c41de6(0, 2086496794));
            _jvm_bridge_34(
               _jvm_bridge_33(_jvm_bridge_32(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_c41de6(1, -496239132)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_c41de6(2, 1077086997))
            );
            var1.set(_str_c41de6(3, -1493456964), _jvm_bridge_35(ClanGlowMemberSelectorMenu.Action.NONE));
            _jvm_bridge_38(
               _jvm_bridge_37(_jvm_bridge_36(new ItemBuilder(Material.SPECTRAL_ARROW), _str_c41de6(4, 75651352)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_c41de6(5, 1800037001))
            );
            var1.set(_str_c41de6(6, -921635551), _jvm_bridge_39(ClanGlowMemberSelectorMenu.Action.RETURN));
            _jvm_bridge_40(new ItemBuilder(Material.AIR), var1.createSection(_str_c41de6(7, 802756668)));
            var1.set(_str_c41de6(8, -1914200088), _jvm_bridge_41(ClanGlowMemberSelectorMenu.Action.BACK));
            _jvm_bridge_42(new ItemBuilder(Material.AIR), var1.createSection(_str_c41de6(9, -206543148)));
            var1.set(_str_c41de6(10, 1383549807), _jvm_bridge_43(ClanGlowMemberSelectorMenu.Action.NEXT));
            _jvm_bridge_46(
               _jvm_bridge_45(_jvm_bridge_44(new ItemBuilder(Material.ARROW), _str_c41de6(11, -1338006724)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_c41de6(12, 382032785))
            );
            _jvm_bridge_49(
               _jvm_bridge_48(_jvm_bridge_47(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_c41de6(1, -496239132)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_c41de6(13, 1955490584))
            );
            _jvm_bridge_52(
               _jvm_bridge_51(_jvm_bridge_50(new ItemBuilder(Material.ARROW), _str_c41de6(14, -615196776)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_c41de6(15, 958183847))
            );
            _jvm_bridge_55(
               _jvm_bridge_54(_jvm_bridge_53(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_c41de6(1, -496239132)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_c41de6(16, -1624523032))
            );
            return;
         case 276128145:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_21() {
      switch ((7486 * 7487 & 1) != 0 ? -1122806415 : -893315808) {
         case -1122806415:
            throw null;
         case -893315808:
            _jvm_bridge_56(this, _str_c41de6(17, -34311767), _str_c41de6(18, 1673172652));
            switch (!this.config.contains(_str_c41de6(0, 2086496794)) ? -1126273210 : -124380028) {
               case -1126273210:
                  this.config.createSection(_str_c41de6(0, 2086496794));
               case -124380028:
                  String var10001 = _str_c41de6(19, -1035813852);
                  String[] var10002 = new String[(9004580 ^ -9004576) + ((9004580 & -9004576) << 1)];
                  var10002[926173686 ^ 926173686] = _str_c41de6(20, 537520383);
                  var10002[-1094571840 ^ -1094571839] = _str_c41de6(21, -2033127015);
                  var10002[-89458227 + 89458229] = _str_c41de6(21, -2033127015);
                  var10002[-368568215 ^ -368568214] = _str_c41de6(22, -459702427);
                  _jvm_bridge_57(this, var10001, Arrays.asList(var10002));
                  _jvm_bridge_58(this, _str_c41de6(23, 1252487845), _str_c41de6(24, -1452230791));
                  _jvm_bridge_59(this, _str_c41de6(25, 255272055), Arrays.asList());
                  switch (!this.config.contains(_str_c41de6(12, 382032785)) ? 343680946 : 1764045029) {
                     case 343680946:
                        _jvm_bridge_62(
                           _jvm_bridge_61(_jvm_bridge_60(new ItemBuilder(Material.ARROW), _str_c41de6(11, -1338006724)), Sound.UI_BUTTON_CLICK),
                           this.config.createSection(_str_c41de6(12, 382032785))
                        );
                     case 1764045029:
                        switch (!this.config.contains(_str_c41de6(13, 1955490584)) ? -905826832 : 473584813) {
                           case -905826832:
                              _jvm_bridge_65(
                                 _jvm_bridge_64(
                                    _jvm_bridge_63(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_c41de6(1, -496239132)), Sound.UI_BUTTON_CLICK
                                 ),
                                 this.config.createSection(_str_c41de6(13, 1955490584))
                              );
                           case 473584813:
                              switch (!this.config.contains(_str_c41de6(15, 958183847)) ? 1509127782 : 1639718527) {
                                 case 1509127782:
                                    _jvm_bridge_68(
                                       _jvm_bridge_67(_jvm_bridge_66(new ItemBuilder(Material.ARROW), _str_c41de6(14, -615196776)), Sound.UI_BUTTON_CLICK),
                                       this.config.createSection(_str_c41de6(15, 958183847))
                                    );
                                 case 1639718527:
                                    switch (!this.config.contains(_str_c41de6(16, -1624523032)) ? -1145322447 : 222978575) {
                                       case -1145322447:
                                          _jvm_bridge_71(
                                             _jvm_bridge_70(
                                                _jvm_bridge_69(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_c41de6(1, -496239132)),
                                                Sound.UI_BUTTON_CLICK
                                             ),
                                             this.config.createSection(_str_c41de6(16, -1624523032))
                                          );
                                       case 222978575:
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
   }

   private ItemBuilder _native_api_22() {
      switch ((1812 * 1813 & 1) != 0 ? -1759105302 : -1860763939) {
         case -1860763939:
            return _jvm_bridge_72(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(15626 ^ 15738),
                           (char)('ꔆ' ^ 'ꕧ'),
                           (char)(24570 ^ 24477),
                           (char)(9696 ^ 9605),
                           (char)('룍' ^ '뢾'),
                           (char)(22580 ^ 22554),
                           (char)('킨' ^ '탆'),
                           (char)(25159 ^ 25122),
                           (char)(18640 ^ 18600),
                           (char)('ꁧ' ^ 'ꀓ'),
                           (char)('쳨' ^ '쳆'),
                           (char)(13739 ^ 13774),
                           (char)(7532 ^ 7444),
                           (char)('藼' ^ '薕'),
                           (char)('ꋢ' ^ 'ꊑ'),
                           (char)('쩅' ^ '쨱')
                        }
                     )
                  )
            );
         case -1759105302:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_23() {
      switch ((3824 * 3825 & 1) != 0 ? -1866756876 : -930979862) {
         case -1866756876:
            throw null;
         case -930979862:
            return _jvm_bridge_73(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('\udef8' ^ '\ude88'),
                           (char)(15518 ^ 15615),
                           (char)('뎚' ^ '돽'),
                           (char)('\ue28e' ^ '\ue2eb'),
                           (char)(8984 ^ 9067),
                           (char)(18175 ^ 18129),
                           (char)(17068 ^ 17090),
                           (char)(13731 ^ 13766),
                           (char)('뽃' ^ '뼻'),
                           (char)(6745 ^ 6701),
                           (char)(31158 ^ 31128),
                           (char)('譗' ^ '謹'),
                           (char)('루' ^ '뢇'),
                           (char)(22096 ^ 22052),
                           (char)('鎤' ^ '鎉'),
                           (char)('葢' ^ '萇'),
                           (char)(6186 ^ 6226),
                           (char)('륢' ^ '뤋'),
                           (char)('곈' ^ '겻'),
                           (char)('魒' ^ '鬦')
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_24() {
      switch ((1818 * 1819 & 1) != 0 ? 745087867 : -498340308) {
         case -498340308:
            return _jvm_bridge_74(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(24968 ^ 25080),
                           (char)('ꠂ' ^ 'ꡣ'),
                           (char)(23565 ^ 23658),
                           (char)('헭' ^ '했'),
                           (char)(27730 ^ 27681),
                           (char)('\ueefd' ^ '\ueed3'),
                           (char)(9582 ^ 9502),
                           (char)(25926 ^ 25908),
                           (char)('鵟' ^ '鴺'),
                           (char)('\ue647' ^ '\ue631'),
                           (char)(11150 ^ 11239),
                           (char)(28015 ^ 27904),
                           (char)('쁾' ^ '쀋'),
                           (char)(30798 ^ 30781),
                           (char)(27393 ^ 27439),
                           (char)(18445 ^ 18536),
                           (char)('蚪' ^ '蛒'),
                           (char)('\uee31' ^ '\uee58'),
                           (char)('짹' ^ '즊'),
                           (char)('뫬' ^ '몘')
                        }
                     )
                  )
            );
         case 745087867:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_25() {
      switch ((5719 * 5720 & 1) != 0 ? 229749369 : 827478240) {
         case 229749369:
            throw null;
         case 827478240:
            return _jvm_bridge_75(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('ꄊ' ^ 'ꅺ'),
                           (char)('鿚' ^ '龻'),
                           (char)(30849 ^ 30950),
                           (char)('엽' ^ '얘'),
                           (char)(26607 ^ 26524),
                           (char)('곔' ^ '곺'),
                           (char)(17262 ^ 17182),
                           (char)(25629 ^ 25711),
                           (char)('궞' ^ '귻'),
                           (char)(4216 ^ 4110),
                           (char)('뚅' ^ '뛬'),
                           (char)('줨' ^ '쥇'),
                           (char)(18132 ^ 18081),
                           (char)(29958 ^ 30069),
                           (char)('葊' ^ '葤'),
                           (char)('蚾' ^ '蛐'),
                           (char)(23526 ^ 23433),
                           (char)(23088 ^ 23108),
                           (char)(11654 ^ 11691),
                           (char)(26691 ^ 26662),
                           (char)('躛' ^ '軣'),
                           (char)(25626 ^ 25715),
                           (char)('\uee89' ^ '\ueefa'),
                           (char)(20188 ^ 20136)
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private String _native_api_26() {
      switch ((4819 * 4820 & 1) != 0 ? -1874104404 : -301211223) {
         case -1874104404:
            throw null;
         case -301211223:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(14410 ^ 14375),
                        (char)('거' ^ '강'),
                        (char)('\uda8e' ^ '\udae0'),
                        (char)('軯' ^ '躚'),
                        (char)(30279 ^ 30314),
                        (char)('\ue6b0' ^ '\ue6c4'),
                        (char)(11876 ^ 11789),
                        (char)(30896 ^ 30916),
                        (char)(30297 ^ 30261),
                        (char)('붾' ^ '뷛')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanGlowMemberSelectorMenu.Action, ItemBuilder>> _native_api_27() {
      switch ((6118 * 6119 & 1) != 0 ? 888606196 : -1736774701) {
         case -1736774701:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(11464 ^ 11425),
                        (char)(26971 ^ 26933),
                        (char)(8122 ^ 8140),
                        (char)('\uead8' ^ '\ueabd'),
                        (char)('闥' ^ '開'),
                        (char)('賄' ^ '貰'),
                        (char)('鑄' ^ '鐫'),
                        (char)(23225 ^ 23243),
                        (char)('艸' ^ '舁'),
                        (char)('ꃺ' ^ 'ꃗ'),
                        (char)('쌎' ^ '썧'),
                        (char)('鱋' ^ '鰿'),
                        (char)(18646 ^ 18611),
                        (char)(31860 ^ 31769),
                        (char)('죻' ^ '좈')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys((((97186111 ^ -97186111) + ((97186111 & -97186111) << 1)) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? -700052124 : 1752944643) {
                  case -700052124:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_76(var1.getConfigurationSection(var4));
                     ClanGlowMemberSelectorMenu.Action var6 = _jvm_bridge_78(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)(28919 ^ 28889),
                                    (char)(19806 ^ 19775),
                                    (char)('\ue989' ^ '\ue9ea'),
                                    (char)(25734 ^ 25842),
                                    (char)(26410 ^ 26435),
                                    (char)(27792 ^ 27903),
                                    (char)(14518 ^ 14552)
                                 }
                              ),
                           _jvm_bridge_77(ClanGlowMemberSelectorMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_79(var6, var5));
                     switch (-340708377) {
                        case -340708377:
                           continue;
                        default:
                           throw null;
                     }
                  case 1752944643:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 888606196:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_28() {
      switch ((2168 * 2169 & 1) != 0 ? 1540971501 : 24780201) {
         case 24780201:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('뷙' ^ '붰'),
                        (char)(6461 ^ 6483),
                        (char)(13442 ^ 13556),
                        (char)(15127 ^ 15218),
                        (char)('豸' ^ '谖'),
                        (char)(19870 ^ 19946),
                        (char)(28180 ^ 28283),
                        (char)(7298 ^ 7408),
                        (char)('\uddf0' ^ '\udd89')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = (72750211 ^ -72750211) + ((72750211 & -72750211) << 1);

            label44:
            while (true) {
               switch (var3 < var1.size() ? 1956366049 : 1788738239) {
                  case 1788738239:
                     return var2;
                  case 1956366049:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)(6299 ^ 6331)}));
                     int var6 = -246241340 + 246241340;

                     while (true) {
                        switch (var6 < (101258958 ^ -101258949) + ((101258958 & -101258949) << 1) ? -1119921007 : 1435569622) {
                           case -1119921007:
                              int var7 = ((84280832 ^ -84280823) + ((84280832 & -84280823) << 1)) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (-1666306816) {
                                 case -1666306816:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 1435569622:
                              var3++;
                              switch (448381989) {
                                 case 448381989:
                                    continue label44;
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
         case 1540971501:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_29() {
      switch ((2890 * 2891 & 1) != 0 ? 1972374346 : 1657881537) {
         case 1657881537:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('轙' ^ '輩'),
                        (char)(21393 ^ 21501),
                        (char)(29612 ^ 29645),
                        (char)(15292 ^ 15301),
                        (char)(7509 ^ 7472),
                        (char)(11172 ^ 11222),
                        (char)(29363 ^ 29342),
                        (char)(14281 ^ 14240),
                        (char)('\ue010' ^ '\ue064'),
                        (char)('艿' ^ '舚'),
                        (char)('츷' ^ '칚'),
                        (char)('\uea55' ^ '\uea7b'),
                        (char)('鎁' ^ '鏯'),
                        (char)(24001 ^ 23968),
                        (char)(17106 ^ 17087),
                        (char)('芔' ^ '英')
                     }
                  )
               );
         case 1972374346:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_30() {
      switch ((2721 * 2722 & 1) != 0 ? 1639503695 : -565805248) {
         case -565805248:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('雏' ^ '隿'),
                        (char)(5998 ^ 5890),
                        (char)('쮦' ^ '쯇'),
                        (char)(6358 ^ 6319),
                        (char)('띻' ^ '뜞'),
                        (char)('촀' ^ '쵲'),
                        (char)('휤' ^ '휉'),
                        (char)(11811 ^ 11850),
                        (char)('芌' ^ '苸'),
                        (char)('閦' ^ '闃'),
                        (char)('\ue03a' ^ '\ue057'),
                        (char)('\ue7cf' ^ '\ue7e1'),
                        (char)('뢋' ^ '룧'),
                        (char)(32571 ^ 32596),
                        (char)('\udf28' ^ '\udf5a'),
                        (char)('봭' ^ '뵈')
                     }
                  )
               );
         case 1639503695:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_31() {
      _c_5394e8 = new String[32];
      _b_f63de3 = new byte[32][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_a3ce7();
   }

   private static ItemBuilder _jvm_bridge_32(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_33(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_34(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_35(ClanGlowMemberSelectorMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_36(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_37(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_38(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_39(ClanGlowMemberSelectorMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_40(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_41(ClanGlowMemberSelectorMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_42(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_43(ClanGlowMemberSelectorMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_44(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_45(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_46(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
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

   private static ItemBuilder _jvm_bridge_50(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_51(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_52(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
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

   private static void _jvm_bridge_56(ClanGlowMemberSelectorMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_57(ClanGlowMemberSelectorMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_58(ClanGlowMemberSelectorMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_59(ClanGlowMemberSelectorMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_60(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_61(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_62(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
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

   private static ItemBuilder _jvm_bridge_66(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_67(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_68(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_69(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_70(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_71(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_72(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_73(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_74(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_75(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_76(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_77(ClanGlowMemberSelectorMenu.Action var0) {
      return var0.name();
   }

   private static ClanGlowMemberSelectorMenu.Action _jvm_bridge_78(String var0) {
      return ClanGlowMemberSelectorMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_79(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
