package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.configuration.Config;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.menu.ClanStorageMenu;

public class ClanStorageMenuConfig extends Config {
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
   private static String[] _c_a2b664;
   private static byte[][] _b_fc8bec;

   public ClanStorageMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)(12664 ^ 12565), (char)('芐' ^ '苵'), (char)('쌎' ^ '썠'), (char)(13234 ^ 13255)})
            + var2
            + new String(
               new char[]{
                  (char)('\ue883' ^ '\ue8d0'),
                  (char)('ꂗ' ^ 'ꃣ'),
                  (char)(16097 ^ 16014),
                  (char)('강' ^ '걧'),
                  (char)('\uefe9' ^ '\uef88'),
                  (char)('\ue976' ^ '\ue911'),
                  (char)('\uda29' ^ '\uda4c'),
                  (char)(12442 ^ 12503),
                  (char)(30601 ^ 30700),
                  (char)(31083 ^ 30981),
                  (char)(14619 ^ 14702)
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_15();
   }

   @Override
   protected void checkDefault() {
      this._native_api_16();
   }

   public String getMenuTitle() {
      return this._native_api_17();
   }

   public Map<String, Pair<ClanStorageMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_18();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_19();
   }

   public ItemStack getBlockSlotItem() {
      return this._native_api_20();
   }

   public Collection<String> getBannedMaterialNamePatterns() {
      return this._native_api_21();
   }

   private static void _sec_e66ef() {
   }

   static {
      _native_clinit_22();
   }

   private static String _str_1387bb(int var0, int var1) {
      String var2 = _c_a2b664[var0];
      switch (var2 != null ? 1434680847 : 1724152925) {
         case 1434680847:
            return var2;
         case 1724152925:
            byte[] var3 = _b_fc8bec[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               84, 60, 89, -6, -103, 61, 70, -86, -84, -21, 65, -86, -24, 45, -55, 63, -5, -38, -7, -56, 61, 0, -57, -63, -63, -104, -82, -82, -6, 11, 7, -112
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -645682091 : 1363320784) {
                  case -645682091:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1247046720) {
                        case 1247046720:
                           continue;
                        default:
                           throw null;
                     }
                  case 1363320784:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a2b664[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_fc8bec[0] = new byte[]{-80};
      _b_fc8bec[1] = new byte[]{29, 16, -113, 120, -10, 86, -98, 37};
      _b_fc8bec[2] = new byte[]{-44, 14, -57, -52, 89, 30, -33, -99, 45, -39};
      _b_fc8bec[3] = new byte[]{-27, 11, -95, -28, 40, 32, -66, -78, -9, 102, -72, -118, 88, 0, 49, 42, 74, -54, 1, -43, -116, 22, 63, -36, 113, -68, 86, -66};
      _b_fc8bec[4] = new byte[]{-115, -106, 106, -98, 73, -42, 105, -63, 120, 89, 48, -60, 39, -114, -8};
      _b_fc8bec[5] = new byte[]{
         -67,
         -6,
         28,
         51,
         -122,
         35,
         3,
         124,
         -78,
         -52,
         -12,
         18,
         -112,
         88,
         -20,
         -121,
         -123,
         -81,
         -41,
         112,
         76,
         117,
         -24,
         121,
         -74,
         -20,
         -69,
         22,
         -117,
         126,
         32,
         40,
         43,
         73,
         113
      };
      _b_fc8bec[6] = new byte[]{-76, -21, -30, 85, 126, -16, -28, 18, 92, 127, -27, 20, 4, -7, 119};
      _b_fc8bec[7] = new byte[]{81, -116, 42, -77, -101, -105, 44, -12, -71};
      _b_fc8bec[8] = new byte[]{124, 124, 59, 84, -79, 125, 36, 4, -114, -85, 35, 4, -64, 109, -85, -111, -45};
      _b_fc8bec[9] = new byte[]{-5, -89, 101, 42, 33, -90, 122, 122, 20, 112, 125, 122, 80, -74, -11, -17, 84};
      _b_fc8bec[10] = new byte[]{-119, 66, -86, -117, 68, 67, -75, -37, 113, -107, -78, -37, 53, 83, 58, 78, 38};
      _b_fc8bec[11] = new byte[]{
         12, -86, -44, 39, -58, -82, -120, 116, -9, 104, -57, 107, -69, -69, 70, -95, -81, 76, 119, 30, 42, -121, 69, 6, -113, 10, 63, 115, -77
      };
      _b_fc8bec[12] = new byte[]{-61, -49, 38, -118, 77, -37, 50, -42, 116, 67, 51, -37, 37, -49};
      _b_fc8bec[13] = new byte[]{-31, -40, 124, -28, 52, -35, 55, -76, 25, 26, 117, -70, 65, -63, -20, 49, 0, 57, -55, -42, -118, -16, -28, -45};
      _b_fc8bec[14] = new byte[]{104, 93, -95, 87, -26, 78, -88, 5, -51};
   }

   private static void _str_chunk_1() {
      _b_fc8bec[15] = new byte[]{-63, 91, -1, -91, 67, 87, -29};
      _b_fc8bec[16] = new byte[]{-20, 29, -52, 7, 53};
      _b_fc8bec[17] = new byte[]{-19, -1, 3, 108, 32, -1};
   }

   private void _native_api_15() {
      switch ((1257 * 1258 & 1) != 0 ? 374861696 : -2037451483) {
         case -2037451483:
            ConfigurationSection var1 = this.config
               .createSection(
                  new String(
                     new char[]{
                        (char)(20382 ^ 20471),
                        (char)('쁘' ^ '쀶'),
                        (char)('膘' ^ '臮'),
                        (char)('錮' ^ '鍋'),
                        (char)(6889 ^ 6791),
                        (char)(16471 ^ 16419),
                        (char)('蕭' ^ '蔂'),
                        (char)('\ue67c' ^ '\ue60e'),
                        (char)('퉊' ^ '툳'),
                        (char)(18708 ^ 18745),
                        (char)('颶' ^ '食'),
                        (char)('\uef19' ^ '\uef6d'),
                        (char)('\udfd7' ^ '\udfb2'),
                        (char)('蒣' ^ '蓎'),
                        (char)(15397 ^ 15446)
                     }
                  )
               );
            _jvm_bridge_25(
               _jvm_bridge_24(
                  _jvm_bridge_23(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), new String(new char[]{(char)('컭' ^ '컍')})), Sound.UI_BUTTON_CLICK
               ),
               var1.createSection(new String(new char[]{(char)('\ue03a' ^ '\ue062')}))
            );
            var1.set(
               new String(
                  new char[]{
                     (char)(16646 ^ 16734),
                     (char)(6831 ^ 6785),
                     (char)('싸' ^ '슙'),
                     (char)(19352 ^ 19451),
                     (char)('\ue5a2' ^ '\ue5d6'),
                     (char)(27774 ^ 27671),
                     (char)('馀' ^ '駯'),
                     (char)('뛎' ^ '뚠')
                  }
               ),
               _jvm_bridge_26(ClanStorageMenu.Action.NONE)
            );
            _jvm_bridge_29(
               _jvm_bridge_28(
                  _jvm_bridge_27(
                     new ItemBuilder(Material.TIPPED_ARROW),
                     new String(
                        new char[]{
                           (char)(7839 ^ 7865),
                           (char)(30204 ^ 30154),
                           (char)(31918 ^ 30908),
                           (char)('\ue000' ^ '\ue435'),
                           (char)('\uef23' ^ '\ueb63'),
                           (char)(10420 ^ 11401),
                           (char)('삢' ^ '쓡'),
                           (char)(11569 ^ 10611),
                           (char)(30051 ^ 28975),
                           (char)('釹' ^ '閸'),
                           (char)(4780 ^ 5859)
                        }
                     )
                  ),
                  Sound.UI_BUTTON_CLICK
               ),
               var1.createSection(_str_1387bb(0, 2139263670))
            );
            var1.set(_str_1387bb(1, -508100069), _jvm_bridge_30(ClanStorageMenu.Action.RETURN));
            return;
         case 374861696:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16() {
      switch ((8388 * 8389 & 1) != 0 ? -2047279241 : 1339019681) {
         case -2047279241:
            throw null;
         case 1339019681:
            _jvm_bridge_31(this, _str_1387bb(2, 1139824621), _str_1387bb(3, -1524060831));
            switch (!this.config.contains(_str_1387bb(4, 123520699)) ? -558772773 : -2089934255) {
               case -558772773:
                  _jvm_bridge_33(
                     _jvm_bridge_32(new ItemBuilder(Material.RED_DYE), _str_1387bb(5, 1754637775)), this.config.createSection(_str_1387bb(4, 123520699))
                  );
               case -2089934255:
                  switch (!this.config.contains(_str_1387bb(6, -892487287)) ? -1631332969 : -255621243) {
                     case -1631332969:
                        this.config.createSection(_str_1387bb(6, -892487287));
                     case -255621243:
                        String var10001 = _str_1387bb(7, 738582124);
                        String[] var10002 = new String[1266977718 ^ 1266977715];
                        var10002[1437717719 ^ 1437717719] = _str_1387bb(8, -1908776848);
                        var10002[767140540 ^ 767140541] = _str_1387bb(9, -260850697);
                        var10002[(178117239 ^ -178117237) + ((178117239 & -178117237) << 1)] = _str_1387bb(9, -260850697);
                        var10002[-2113467673 ^ -2113467676] = _str_1387bb(9, -260850697);
                        var10002[-1728960367 ^ -1728960363] = _str_1387bb(10, 1370185349);
                        _jvm_bridge_34(this, var10001, Arrays.asList(var10002));
                        var10001 = _str_1387bb(11, -1276905670);
                        var10002 = new String[-55451155 + 55451156];
                        var10002[1060944273 ^ 1060944273] = Material.SHULKER_BOX.name();
                        _jvm_bridge_35(this, var10001, Arrays.asList(var10002));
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
   }

   private String _native_api_17() {
      switch ((8254 * 8255 & 1) != 0 ? -621513747 : 1016714058) {
         case -621513747:
            throw null;
         case 1016714058:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('컜' ^ '캱'),
                        (char)(28635 ^ 28606),
                        (char)('銋' ^ '鋥'),
                        (char)(29905 ^ 29860),
                        (char)('酏' ^ '酢'),
                        (char)('\ud9fc' ^ '\ud988'),
                        (char)('듰' ^ '뒙'),
                        (char)('\ud873' ^ '\ud807'),
                        (char)(13544 ^ 13444),
                        (char)(27288 ^ 27389)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanStorageMenu.Action, ItemBuilder>> _native_api_18() {
      switch ((4665 * 4666 & 1) != 0 ? -1912406445 : 914456050) {
         case -1912406445:
            throw null;
         case 914456050:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(19597 ^ 19684),
                        (char)('뾑' ^ '뿿'),
                        (char)(5651 ^ 5733),
                        (char)('鋭' ^ '銈'),
                        (char)(5779 ^ 5885),
                        (char)(22410 ^ 22526),
                        (char)('둝' ^ '됲'),
                        (char)(12925 ^ 12815),
                        (char)('踓' ^ '蹪'),
                        (char)(13699 ^ 13742),
                        (char)(26262 ^ 26367),
                        (char)(13579 ^ 13695),
                        (char)('낹' ^ '냜'),
                        (char)('\udaa8' ^ '\udac5'),
                        (char)('菶' ^ '莅')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys((((230373559 ^ -230373559) + ((230373559 & -230373559) << 1)) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? -1385629767 : 1379064191) {
                  case -1385629767:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_36(var1.getConfigurationSection(var4));
                     ClanStorageMenu.Action var6 = _jvm_bridge_38(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)('ꩰ' ^ '꩞'),
                                    (char)(23863 ^ 23894),
                                    (char)(21955 ^ 21920),
                                    (char)(22895 ^ 22811),
                                    (char)(17323 ^ 17346),
                                    (char)('ꀳ' ^ 'ꁜ'),
                                    (char)(14621 ^ 14707)
                                 }
                              ),
                           _jvm_bridge_37(ClanStorageMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_39(var6, var5));
                     switch (-343848831) {
                        case -343848831:
                           continue;
                        default:
                           throw null;
                     }
                  case 1379064191:
                     return var2;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_19() {
      switch ((4482 * 4483 & 1) != 0 ? 154559977 : 149695603) {
         case 149695603:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('숫' ^ '쉂'),
                        (char)(5196 ^ 5154),
                        (char)(31586 ^ 31508),
                        (char)('\uee27' ^ '\uee42'),
                        (char)(15048 ^ 15014),
                        (char)('팆' ^ '퍲'),
                        (char)('꩗' ^ '\uaa38'),
                        (char)(12743 ^ 12725),
                        (char)(9785 ^ 9792)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = -1778988999 ^ -1778988999;

            label44:
            while (true) {
               switch (var3 < var1.size() ? -1854143839 : -1583500122) {
                  case -1854143839:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)('\uab1f' ^ 'ꬿ')}));
                     int var6 = -213675944 + 213675944;

                     while (true) {
                        switch (var6 < (-791485206 ^ -791485213) ? -1733523898 : 2084676422) {
                           case -1733523898:
                              int var7 = (-2025222328 ^ -2025222335) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (549607635) {
                                 case 549607635:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 2084676422:
                              var3++;
                              switch (-1955474805) {
                                 case -1955474805:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case -1583500122:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 154559977:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_20() {
      switch ((969 * 970 & 1) != 0 ? -1062781081 : -819513686) {
         case -1062781081:
            throw null;
         case -819513686:
            return _jvm_bridge_41(
               _jvm_bridge_40(
                  this.config
                     .getConfigurationSection(
                        new String(
                           new char[]{
                              (char)('섪' ^ '셈'),
                              (char)('蓀' ^ '蒬'),
                              (char)(24835 ^ 24940),
                              (char)(11177 ^ 11210),
                              (char)(21729 ^ 21642),
                              (char)(30262 ^ 30235),
                              (char)('良' ^ '舜'),
                              (char)(23063 ^ 23163),
                              (char)('聤' ^ '耋'),
                              (char)('耾' ^ '聊'),
                              (char)('륮' ^ '륃'),
                              (char)(31726 ^ 31623),
                              (char)('ꡋ' ^ '\ua83f'),
                              (char)(26047 ^ 26074),
                              (char)('ꦜ' ^ '꧱')
                           }
                        )
                     )
               )
            );
         default:
            throw null;
      }
   }

   private Collection<String> _native_api_21() {
      switch ((5285 * 5286 & 1) != 0 ? -1375866321 : 1762705825) {
         case -1375866321:
            throw null;
         case 1762705825:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(27667 ^ 27761),
                        (char)('끲' ^ '뀓'),
                        (char)('끉' ^ '뀧'),
                        (char)('駼' ^ '馒'),
                        (char)(28619 ^ 28590),
                        (char)('\ud99d' ^ '\ud9f9'),
                        (char)(8217 ^ 8244),
                        (char)('퍼' ^ '팑'),
                        (char)(9843 ^ 9746),
                        (char)('흟' ^ '휫'),
                        (char)('\ue1ca' ^ '\ue1af'),
                        (char)(17209 ^ 17227),
                        (char)('찢' ^ '챋'),
                        (char)(18085 ^ 18116),
                        (char)('압' ^ '씹'),
                        (char)('ꄓ' ^ 'ꄾ'),
                        (char)(27154 ^ 27260),
                        (char)(8045 ^ 7948),
                        (char)(32243 ^ 32158),
                        (char)('ꋪ' ^ 'ꊏ'),
                        (char)(16547 ^ 16526),
                        (char)(9255 ^ 9303),
                        (char)(4115 ^ 4210),
                        (char)('\ud9e8' ^ '\ud99c'),
                        (char)('鋕' ^ '銡'),
                        (char)(16395 ^ 16494),
                        (char)(32227 ^ 32145),
                        (char)('륖' ^ '뤸'),
                        (char)(20913 ^ 20930)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private static void _native_clinit_22() {
      _c_a2b664 = new String[18];
      _b_fc8bec = new byte[18][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_e66ef();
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

   private static String _jvm_bridge_26(ClanStorageMenu.Action var0) {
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

   private static String _jvm_bridge_30(ClanStorageMenu.Action var0) {
      return var0.name();
   }

   private static void _jvm_bridge_31(ClanStorageMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_32(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_33(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static void _jvm_bridge_34(ClanStorageMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_35(ClanStorageMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_36(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_37(ClanStorageMenu.Action var0) {
      return var0.name();
   }

   private static ClanStorageMenu.Action _jvm_bridge_38(String var0) {
      return ClanStorageMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_39(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }

   private static ItemBuilder _jvm_bridge_40(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemStack _jvm_bridge_41(ItemBuilder var0) {
      return var0.build();
   }
}
