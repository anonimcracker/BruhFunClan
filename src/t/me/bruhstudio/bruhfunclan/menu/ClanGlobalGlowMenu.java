package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanGlobalGlowMenuConfig;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.theme.ThemedMenuContent;

public class ClanGlobalGlowMenu {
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
   private MenuManager menuManager;
   private ClanPlayerManager playerManager;
   private String menuTitle;
   private Map<String, Pair<ClanGlobalGlowMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private List<Color> colors;
   private ItemBuilder switcherEnabled;
   private ItemBuilder switcherDisabled;
   private List<Integer> freeSlots;
   private String colorIconNameBase;
   private List<String> colorIconLoreBase;
   private String colorIconNameSelected;
   private List<String> colorIconLoreSelected;
   private ItemBuilder nextPageExist;
   private ItemBuilder nextPageNotExist;
   private ItemBuilder previousPageExist;
   private ItemBuilder previousPageNotExist;
   private GlowUpdater glowUpdater;
   private ClanGlowMemberSelectorMenu glowMemberSelectorMenu;
   private static String[] _c_a44aa3;
   private static byte[][] _b_b5162a;

   public ClanGlobalGlowMenu(ClanGlobalGlowMenuConfig var1, ClanGlowMemberSelectorMenu var2, MenuManager var3, ClanPlayerManager var4, GlowUpdater var5) {
      this.menuManager = var3;
      this.playerManager = var4;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.colors = var1.getColors();
      this.switcherDisabled = var1.getSwitcherDisabled();
      this.switcherEnabled = var1.getSwitcherEnabled();
      this.colorIconNameBase = var1.getColorIconNameBase();
      this.colorIconLoreBase = var1.getColorIconLoreBase();
      this.colorIconNameSelected = var1.getColorIconNameSelected();
      this.colorIconLoreSelected = var1.getColorIconLoreSelected();
      this.nextPageExist = var1.getNextPageExist();
      this.nextPageNotExist = var1.getNextPageNotExist();
      this.previousPageExist = var1.getPreviousPageExist();
      this.previousPageNotExist = var1.getPreviousPageNotExist();
      this.glowUpdater = var5;
      this.glowMemberSelectorMenu = var2;
      this.freeSlots = new ArrayList<>();
      this.inventoryItemSlotsMap.forEach(_lambda_bridge_17(this));
      Collections.sort(this.freeSlots);
   }

   public void reload(ClanGlobalGlowMenuConfig var1, ClanGlowMemberSelectorMenu var2, MenuManager var3, ClanPlayerManager var4, GlowUpdater var5) {
      this._native_api_33(var1, var2, var3, var4, var5);
   }

   public Menu create(Clan var1, Supplier<Menu> var2) {
      return this._native_api_34(var1, var2);
   }

   private void refreshPages(Menu var1) {
      this._native_api_35(var1);
   }

   private void fillColorIcons(Menu var1, Clan var2) {
      this._native_api_36(var1, var2);
   }

   private boolean hasNextPage(Menu var1) {
      return this._native_api_37(var1);
   }

   private boolean hasPreviousPage(Menu var1) {
      return this._native_api_38(var1);
   }

   private static BiConsumer _lambda_bridge_17(ClanGlobalGlowMenu var0) {
      return _jvm_bridge_49(var0);
   }

   private static BiConsumer _lambda_bridge_18(ClanGlobalGlowMenu var0) {
      return _jvm_bridge_50(var0);
   }

   private static Consumer _lambda_bridge_19() {
      return _jvm_bridge_51();
   }

   private static BiConsumer _lambda_bridge_20(ClanGlobalGlowMenu var0, Clan var1, Menu var2, Supplier var3) {
      switch ((1957 * 1958 & 1) != 0 ? 1659805598 : -739910431) {
         case -739910431:
            return _jvm_bridge_52(var0, var1, var2, var3);
         case 1659805598:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_21(ClanGlobalGlowMenu var0, Menu var1) {
      switch ((31 * 32 & 1) != 0 ? 994044171 : 751164703) {
         case 751164703:
            return _jvm_bridge_53(var0, var1);
         case 994044171:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_22(Menu var0) {
      return _jvm_bridge_54(var0);
   }

   private static Consumer _lambda_bridge_23(ClanGlobalGlowMenu var0, Color var1, Clan var2, Menu var3) {
      switch ((4750 * 4751 & 1) != 0 ? 1208057077 : 859822771) {
         case 859822771:
            return _jvm_bridge_55(var0, var1, var2, var3);
         case 1208057077:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_24() {
      return _jvm_bridge_56();
   }

   private static Consumer _lambda_bridge_25(ClanGlobalGlowMenu var0, Pair var1, Clan var2, Menu var3, Integer var4, Supplier var5) {
      switch ((3203 * 3204 & 1) != 0 ? 1855315568 : -1444398735) {
         case -1444398735:
            return _jvm_bridge_57(var0, var1, var2, var3, var4, var5);
         case 1855315568:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_26(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      switch ((966 * 967 & 1) != 0 ? 715485153 : -1454242472) {
         case -1454242472:
            return _jvm_bridge_58(var0, var1, var2);
         case 715485153:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_936ede() {
   }

   static {
      _native_clinit_59();
   }

   private static String _str_45362f(int var0, int var1) {
      String var2 = _c_a44aa3[var0];
      switch (var2 != null ? 740841640 : 1675364874) {
         case 740841640:
            return var2;
         case 1675364874:
            byte[] var3 = _b_b5162a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               125,
               116,
               -57,
               -52,
               116,
               44,
               -113,
               121,
               -109,
               51,
               -75,
               80,
               88,
               -51,
               1,
               46,
               126,
               30,
               -117,
               124,
               -114,
               4,
               -16,
               83,
               4,
               30,
               105,
               -107,
               -75,
               126,
               -43,
               22
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1378293550 : 1935819874) {
                  case 1378293550:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1996451003) {
                        case -1996451003:
                           continue;
                        default:
                           throw null;
                     }
                  case 1935819874:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a44aa3[var0] = var7;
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
      _b_b5162a[0] = new byte[]{65, -109, 69, -109};
      _b_b5162a[1] = new byte[]{27, -62, 114, 13, 81, -113, 49, -76, -70, -34, 13, -112, 100, 106};
      _b_b5162a[2] = new byte[]{-25, 111, 63, -93, -10, 51, 35, 22, 9, 61, 92, 49, -34, -34, -7, 81, -86, 2, 102, 19, 22, 11, 14, 48};
      _b_b5162a[3] = new byte[]{-126, 106, -10, 89, -56, 32, -88, -18, 49};
      _b_b5162a[4] = new byte[]{-8, -100, -102, -21, -66, -55, -47};
      _b_b5162a[5] = new byte[]{-87, -22, 84, -128, -76};
      _b_b5162a[6] = new byte[]{-128, -94, 25, 43, -119, -5};
   }

   private void _native_api_33(ClanGlobalGlowMenuConfig var1, ClanGlowMemberSelectorMenu var2, MenuManager var3, ClanPlayerManager var4, GlowUpdater var5) {
      switch ((4459 * 4460 & 1) != 0 ? -1862357683 : -2099435939) {
         case -2099435939:
            this.menuManager = var3;
            this.playerManager = var4;
            this.menuTitle = _jvm_bridge_60(var1);
            this.itemsMap = _jvm_bridge_61(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_62(var1);
            this.colors = _jvm_bridge_63(var1);
            this.switcherDisabled = _jvm_bridge_64(var1);
            this.switcherEnabled = _jvm_bridge_65(var1);
            this.colorIconNameBase = _jvm_bridge_66(var1);
            this.colorIconLoreBase = _jvm_bridge_67(var1);
            this.colorIconNameSelected = _jvm_bridge_68(var1);
            this.colorIconLoreSelected = _jvm_bridge_69(var1);
            this.nextPageExist = _jvm_bridge_70(var1);
            this.nextPageNotExist = _jvm_bridge_71(var1);
            this.previousPageExist = _jvm_bridge_72(var1);
            this.previousPageNotExist = _jvm_bridge_73(var1);
            this.glowUpdater = var5;
            this.glowMemberSelectorMenu = var2;
            this.freeSlots = new ArrayList<>();
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_74(this));
            Collections.sort(this.freeSlots);
            return;
         case -1862357683:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_34(Clan var1, Supplier<Menu> var2) {
      switch ((6244 * 6245 & 1) != 0 ? -1374235433 : 794975423) {
         case -1374235433:
            throw null;
         case 794975423:
            Menu var3 = _jvm_bridge_75(
               this.menuManager,
               new String(new char[]{(char)('\uab1d' ^ 'ꭺ'), (char)('\ude10' ^ '\ude7c'), (char)(8384 ^ 8367), (char)(29831 ^ 29936)}),
               "",
               this.menuTitle
                  .replace(
                     new String(
                        new char[]{
                           (char)('\uefee' ^ '\uefcb'),
                           (char)(17197 ^ 17230),
                           (char)('걡' ^ '갍'),
                           (char)(9966 ^ 9871),
                           (char)(29996 ^ 30018),
                           (char)('양' ^ '엎'),
                           (char)(31925 ^ 31963),
                           (char)(13948 ^ 13853),
                           (char)('\uea49' ^ '\uea24'),
                           (char)(18074 ^ 18175),
                           (char)('꽖' ^ '꽳')
                        }
                     ),
                     var1.getName()
                  ),
               this.inventoryItemSlotsMap.size()
            );
            var3.setData(
               new String(
                  new char[]{
                     (char)(9335 ^ 9219),
                     (char)(26464 ^ 26376),
                     (char)('\ue4e2' ^ '\ue487'),
                     (char)('\udb8c' ^ '\udbe1'),
                     (char)('\ueebc' ^ '\ueed9'),
                     (char)(15812 ^ 15849),
                     (char)(31258 ^ 31347),
                     (char)('컏' ^ '캻'),
                     (char)('遱' ^ '途'),
                     (char)(13660 ^ 13617),
                     (char)(23484 ^ 23503)
                  }
               ),
               Boolean.valueOf((((111299007 ^ -111299006) + ((111299007 & -111299006) << 1)) != 0))
            );
            var3.setData(
               new String(
                  new char[]{
                     (char)('胣' ^ '肄'),
                     (char)('뼻' ^ '뽗'),
                     (char)(22439 ^ 22472),
                     (char)(14760 ^ 14815),
                     (char)('ꍬ' ^ 'ꍁ'),
                     (char)(19513 ^ 19536),
                     (char)('Ꟶ' ^ 'ꞁ'),
                     (char)('ꩪ' ^ 'ꨏ'),
                     (char)(11031 ^ 11130),
                     (char)(16146 ^ 16225)
                  }
               ),
               Boolean.valueOf(((-139729013 + 139729014) != 0))
            );
            var3.removeOnClose(((727266045 ^ 727266044) != 0));
            var3.onClick(_jvm_bridge_76());
            var3.setData(_str_45362f(0, 988120652), (252003168 ^ -252003167) + ((252003168 & -252003167) << 1));
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_77(this, var1, var3, var2));
            _jvm_bridge_78(this, var3, var1);
            return var3;
         default:
            throw null;
      }
   }

   private void _native_api_35(Menu var1) {
      switch ((9413 * 9414 & 1) != 0 ? -18263451 : -1628882768) {
         case -1628882768:
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_79(this, var1));
            return;
         case -18263451:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_36(Menu var1, Clan var2) {
      switch ((8109 * 8110 & 1) != 0 ? 1096170141 : -1475043383) {
         case -1475043383:
            this.freeSlots.forEach(_jvm_bridge_80(var1));
            int var3 = (Integer)var1.getData(new String(new char[]{(char)('魌' ^ '鬼'), (char)(32731 ^ 32698), (char)(27335 ^ 27296), (char)(17967 ^ 17994)}));
            int var4 = this.freeSlots.size() * (var3 - (-28836428 + 28836429));
            int var5 = var4 + Math.min(this.colors.size() - var4, this.freeSlots.size());
            AtomicInteger var6 = new AtomicInteger(1026857426 ^ 1026857426);
            int var7 = var4;

            while (true) {
               switch (var7 < var5 ? -2041515758 : 1776226499) {
                  case -2041515758:
                     Color var8 = this.colors.get(var7);
                     boolean var9 = var8.equals(var2.getColor());

                     String var10002 = switch (var9 ? -2000771210 : -1952537567) {
                        case -2000771210 -> {
                           yield this.colorIconNameSelected;
                           switch (1667934138) {
                              case 1667934138:
                              default:
                                 throw null;
                           }
                        }
                        case -1952537567 -> this.colorIconNameBase;
                        default -> throw null;
                     };

                     List var10003 = switch (var9 ? -1039718590 : 1906449604) {
                        case -1039718590 -> {
                           yield this.colorIconLoreSelected;
                           switch (901270862) {
                              case 901270862:
                              default:
                                 throw null;
                           }
                        }
                        case 1906449604 -> this.colorIconLoreBase;
                        default -> throw null;
                     };

                     ItemStack var10 = _jvm_bridge_81(var8, var9, var10002, var10003);
                     MenuItem var11 = this.menuManager.createItem(var10, _jvm_bridge_82(this, var8, var2, var1));
                     var1.setItem(this.freeSlots.get(var6.getAndIncrement()), var11);
                     var7++;
                     switch (-451696325) {
                        case -451696325:
                           continue;
                        default:
                           throw null;
                     }
                  case 1776226499:
                     return;
                  default:
                     throw null;
               }
            }
         case 1096170141:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_37(Menu var1) {
      switch ((357 * 358 & 1) != 0 ? 590318523 : 522450497) {
         case 522450497:
            int var2 = (Integer)var1.getData(new String(new char[]{(char)(31515 ^ 31595), (char)(28954 ^ 29051), (char)('莏' ^ '菨'), (char)('颡' ^ '飄')}));
            int var3 = (int)Math.ceil(Double.valueOf((double)this.colors.size()) / Double.valueOf((double)this.freeSlots.size()));

            return ((switch (var2 < var3 ? -1691590720 : 373171896) {
               case -1691590720 -> {
                  yield -2122449221 ^ -2122449222;
                  switch (1163246746) {
                     case 1163246746:
                     default:
                        throw null;
                  }
               }
               case 373171896 -> 2035219067 ^ 2035219067;
               default -> throw null;
            }) != 0);
         case 590318523:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_38(Menu var1) {
      switch ((276 * 277 & 1) != 0 ? -968495731 : -512325071) {
         case -968495731:
            throw null;
         case -512325071:
            int var2 = (Integer)var1.getData(
               new String(new char[]{(char)('\ued0e' ^ '\ued7e'), (char)('\uee95' ^ '\ueef4'), (char)('\udeed' ^ '\ude8a'), (char)('茽' ^ '荘')})
            );

            return ((switch (var2 > (-1833724348 ^ -1833724347) ? 1162396762 : -1174810326) {
               case -1174810326 -> -255109857 ^ -255109857;
               case 1162396762 -> {
                  yield -644164445 ^ -644164446;
                  switch (577989218) {
                     case 577989218:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_39(Color var1, Clan var2, Menu var3, InventoryClickEvent var4) {
      switch ((4624 * 4625 & 1) != 0 ? 1915648869 : 992039247) {
         case 992039247:
            switch (!var1.equals(var2.getColor()) ? -290706216 : -474528739) {
               case -290706216:
                  switch (_jvm_bridge_83((Player)var4.getWhoClicked(), var2, this.playerManager, null) ? 2141586894 : 1403069150) {
                     case 1403069150:
                        break;
                     case 2141586894:
                        var2.setColor(var1);
                        _jvm_bridge_84(this, var3, var2);
                        _jvm_bridge_85(this.glowUpdater, var2);
                        break;
                     default:
                        throw null;
                  }
               case -474528739:
                  return;
               default:
                  throw null;
            }
         case 1915648869:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_40(Menu var0, Integer var1) {
      switch ((4391 * 4392 & 1) != 0 ? -380468138 : -265336070) {
         case -380468138:
            throw null;
         case -265336070:
            var0.setItem(var1, null);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_41(Menu var1, Integer var2, String var3) {
      switch ((8997 * 8998 & 1) != 0 ? 1011966712 : -1988939615) {
         case -1988939615:
            Pair var4 = this.itemsMap.get(var3);
            switch (var4 != null ? -808026949 : -1322737897) {
               case -808026949:
                  ItemStack var5 = _jvm_bridge_87((ItemBuilder)_jvm_bridge_86(var4));
                  switch (var5 == null ? 1374252114 : -1521554904) {
                     case 1374252114:
                        var5 = new ItemStack(Material.AIR);
                     case -1521554904:
                        MenuItem var6 = this.menuManager.createItem(var5, _jvm_bridge_88());
                        switch (_jvm_bridge_89(var4) == ClanGlobalGlowMenu.Action.NEXT ? 526721747 : -363846903) {
                           case 526721747:
                              ItemBuilder var7 = switch (_jvm_bridge_90(this, var1) ? -1931987792 : -1864518208) {
                                 case -1931987792 -> {
                                    yield this.nextPageExist;
                                    switch (254338071) {
                                       case 254338071:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case -1864518208 -> this.nextPageNotExist;
                                 default -> throw null;
                              };
                              _jvm_bridge_92(var1, var2, _jvm_bridge_91(var7).clone());
                              switch (_jvm_bridge_93(var7) != null ? 225066796 : -1303432327) {
                                 case -1303432327:
                                    break;
                                 case 225066796:
                                    var6.clickSound(_jvm_bridge_94(var7));
                                    break;
                                 default:
                                    throw null;
                              }
                           case -363846903:
                              switch (_jvm_bridge_95(var4) == ClanGlobalGlowMenu.Action.BACK ? -1089172808 : -513433660) {
                                 case -1089172808:
                                    ItemBuilder var8 = switch (_jvm_bridge_96(this, var1) ? -1855797904 : -728801674) {
                                       case -1855797904 -> {
                                          yield this.previousPageExist;
                                          switch (-1167155898) {
                                             case -1167155898:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -728801674 -> this.previousPageNotExist;
                                       default -> throw null;
                                    };
                                    _jvm_bridge_98(var1, var2, _jvm_bridge_97(var8).clone());
                                    switch (_jvm_bridge_99(var8) != null ? -177361952 : -257935750) {
                                       case -257935750:
                                          return;
                                       case -177361952:
                                          var6.clickSound(_jvm_bridge_100(var8));
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case -513433660:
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
               case -1322737897:
                  return;
               default:
                  throw null;
            }
         case 1011966712:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_42(InventoryClickEvent var0) {
   }

   private void _native_api_43(Clan var1, Menu var2, Supplier var3, Integer var4, String var5) {
      switch ((6475 * 6476 & 1) != 0 ? 760509795 : 1521601537) {
         case 760509795:
            throw null;
         case 1521601537:
            Pair var6 = this.itemsMap.get(var5);
            switch (var6 != null ? 1470159037 : -97402406) {
               case 1470159037:
                  Sound var7 = _jvm_bridge_102((ItemBuilder)_jvm_bridge_101(var6));
                  ItemStack var8 = _jvm_bridge_104((ItemBuilder)_jvm_bridge_103(var6));
                  switch (var8 == null ? -449340669 : -1987183959) {
                     case -449340669:
                        var8 = new ItemStack(Material.AIR);
                     case -1987183959:
                        MenuItem var9 = this.menuManager.createItem(var8, _jvm_bridge_105(this, var6, var1, var2, var4, var3));
                        switch (var7 != null ? -690771024 : -214242591) {
                           case -690771024:
                              var9.clickSound(var7);
                           case -214242591:
                              switch (_jvm_bridge_106(var6) == ClanGlobalGlowMenu.Action.TOGGLE_STATE ? 53684087 : 25564566) {
                                 case 53684087:
                                    var9.item(switch (var1.isGlow() ? 1138565211 : 1867563389) {
                                       case 1138565211 -> {
                                          yield _jvm_bridge_107(this.switcherEnabled).clone();
                                          switch (-683345507) {
                                             case -683345507:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 1867563389 -> _jvm_bridge_108(this.switcherDisabled).clone();
                                       default -> throw null;
                                    });
                                 case 25564566:
                                    var2.setItem(var4, var9);
                                    _jvm_bridge_109(this, var2);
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
               case -97402406:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_44(Pair var1, Clan var2, Menu var3, Integer var4, Supplier var5, InventoryClickEvent var6) {
      switch ((7647 * 7648 & 1) != 0 ? 1156895839 : -1419713159) {
         case -1419713159:
            ClanGlobalGlowMenu.Action var7 = (ClanGlobalGlowMenu.Action)_jvm_bridge_110(var1);
            label127:
            switch (var7 != ClanGlobalGlowMenu.Action.TOGGLE_STATE ? 1996767655 : -29463924) {
               case 1996767655:
                  switch (var7 == ClanGlobalGlowMenu.Action.DROP_COLOR ? -90178842 : 683590902) {
                     case -90178842:
                        break;
                     case 683590902:
                        break label127;
                     default:
                        throw null;
                  }
               case -29463924:
                  switch (_jvm_bridge_111((Player)var6.getWhoClicked(), var2, this.playerManager, null) ? 1720439824 : 26375052) {
                     case 26375052:
                        return;
                     case 1720439824:
                        break label127;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            label104:
            switch (_jvm_bridge_113((ClanGlobalGlowMenu.Action)_jvm_bridge_112(var1))) {
               case 1:
                  var2.setGlow(((switch (!var2.isGlow() ? 693031520 : -1933993278) {
                     case -1933993278 -> (130555370 ^ -130555370) + ((130555370 & -130555370) << 1);
                     case 693031520 -> {
                        yield -116038872 + 116038873;
                        switch (-1966692733) {
                           case -1966692733:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }) != 0));

                  int var11 = var4;

                  _jvm_bridge_116(var3, var11, switch (var2.isGlow() ? 371320399 : 1103959714) {
                     case 371320399 -> {
                        yield _jvm_bridge_114(this.switcherEnabled).clone();
                        switch (-1941485578) {
                           case -1941485578:
                           default:
                              throw null;
                        }
                     }
                     case 1103959714 -> _jvm_bridge_115(this.switcherDisabled).clone();
                     default -> throw null;
                  });
                  _jvm_bridge_117(this.glowUpdater, var2);
                  switch (-1936590484) {
                     case -1936590484:
                        break label104;
                     default:
                        throw null;
                  }
               case 2:
                  _jvm_bridge_119(this.glowMemberSelectorMenu, var2, _jvm_bridge_118(this, var2, var5)).open((Player)var6.getWhoClicked());
                  switch (684808130) {
                     case 684808130:
                        break label104;
                     default:
                        throw null;
                  }
               case 3:
                  var2.setColor(null);
                  _jvm_bridge_120(this, var3, var2);
                  _jvm_bridge_121(this.glowUpdater, var2);
                  switch (-1605887355) {
                     case -1605887355:
                        break label104;
                     default:
                        throw null;
                  }
               case 4:
                  switch (var5 != null ? -1647540586 : -2109289105) {
                     case -2109289105:
                        break label104;
                     case -1647540586:
                        ((Menu)var5.get()).open((Player)var6.getWhoClicked());
                        switch (1919601103) {
                           case 1919601103:
                              break label104;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 5:
                  int var8 = (int)Math.ceil(Double.valueOf((double)this.colors.size()) / Double.valueOf((double)this.freeSlots.size()));
                  int var9 = (Integer)var3.getData(new String(new char[]{(char)(29814 ^ 29702), (char)(20128 ^ 20161), (char)('茛' ^ '荼'), (char)('헾' ^ '햛')}));
                  switch (var9 >= var8 ? -1016439635 : 1518436015) {
                     case -1016439635:
                        return;
                     case 1518436015:
                        var3.setData(
                           new String(new char[]{(char)('\ue0b9' ^ '\ue0c9'), (char)(21208 ^ 21177), (char)('픙' ^ '핾'), (char)('\ue659' ^ '\ue63c')}),
                           var9 + -125888920 + 125888921
                        );
                        _jvm_bridge_122(this, var3, var2);
                        switch (-1972733824) {
                           case -1972733824:
                              break label104;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 6:
                  int var10 = (Integer)var3.getData(_str_45362f(0, 988120652));
                  switch (var10 == -81629468 + 81629469 ? 1519119610 : 83282709) {
                     case 83282709:
                        var3.setData(_str_45362f(0, 988120652), var10 - (-240166588 + 240166589));
                        _jvm_bridge_123(this, var3, var2);
                        break;
                     case 1519119610:
                        return;
                     default:
                        throw null;
                  }
            }

            _jvm_bridge_124(this, var3);
            return;
         case 1156895839:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_45(Clan var1, Supplier var2) {
      switch ((318 * 319 & 1) != 0 ? -50605500 : 919006882) {
         case -50605500:
            throw null;
         case 919006882:
            return _jvm_bridge_125(this, var1, var2);
         default:
            throw null;
      }
   }

   private static void _native_api_46(InventoryClickEvent var0) {
      switch ((4548 * 4549 & 1) != 0 ? -1424457537 : 1682085672) {
         case -1424457537:
            throw null;
         case 1682085672:
            var0.setCancelled(((-176401359 + 176401360) != 0));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_47(Integer var1, String var2) {
      switch ((6637 * 6638 & 1) != 0 ? 558913922 : 1808641919) {
         case 558913922:
            throw null;
         case 1808641919:
            switch (!this.itemsMap.containsKey(var2) ? 365474453 : 118580080) {
               case 365474453:
                  this.freeSlots.add(var1);
               case 118580080:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_48(Integer var1, String var2) {
      switch ((4898 * 4899 & 1) != 0 ? 729741823 : -499236533) {
         case -499236533:
            switch (!this.itemsMap.containsKey(var2) ? -1211032011 : 967196662) {
               case -1211032011:
                  this.freeSlots.add(var1);
               case 967196662:
                  return;
               default:
                  throw null;
            }
         case 729741823:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_49(ClanGlobalGlowMenu var0) {
      return (var1, var2) -> this._native_api_48(var1, var2);
   }

   private static BiConsumer _jvm_bridge_50(ClanGlobalGlowMenu var0) {
      return (var1, var2) -> this._native_api_47(var1, var2);
   }

   private static Consumer _jvm_bridge_51() {
      return var0 -> _native_api_46(var0);
   }

   private static BiConsumer _jvm_bridge_52(ClanGlobalGlowMenu var0, Clan var1, Menu var2, Supplier var3) {
      return (var4, var5) -> this._native_api_43(var1, var2, var3, var4, var5);
   }

   private static BiConsumer _jvm_bridge_53(ClanGlobalGlowMenu var0, Menu var1) {
      return (var2, var3) -> this._native_api_41(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_54(Menu var0) {
      return var1 -> _native_api_40(var0, var1);
   }

   private static Consumer _jvm_bridge_55(ClanGlobalGlowMenu var0, Color var1, Clan var2, Menu var3) {
      return var4 -> this._native_api_39(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_56() {
      return var0 -> _native_api_42(var0);
   }

   private static Consumer _jvm_bridge_57(ClanGlobalGlowMenu var0, Pair var1, Clan var2, Menu var3, Integer var4, Supplier var5) {
      return var6 -> this._native_api_44(var1, var2, var3, var4, var5, var6);
   }

   private static Supplier _jvm_bridge_58(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      return () -> this._native_api_45(var1, var2);
   }

   private static void _native_clinit_59() {
      _c_a44aa3 = new String[7];
      _b_b5162a = new byte[7][];
      _str_chunk_0();
      _sec_936ede();
   }

   private static String _jvm_bridge_60(ClanGlobalGlowMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_61(ClanGlobalGlowMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_62(ClanGlobalGlowMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static List _jvm_bridge_63(ClanGlobalGlowMenuConfig var0) {
      return var0.getColors();
   }

   private static ItemBuilder _jvm_bridge_64(ClanGlobalGlowMenuConfig var0) {
      return var0.getSwitcherDisabled();
   }

   private static ItemBuilder _jvm_bridge_65(ClanGlobalGlowMenuConfig var0) {
      return var0.getSwitcherEnabled();
   }

   private static String _jvm_bridge_66(ClanGlobalGlowMenuConfig var0) {
      return var0.getColorIconNameBase();
   }

   private static List _jvm_bridge_67(ClanGlobalGlowMenuConfig var0) {
      return var0.getColorIconLoreBase();
   }

   private static String _jvm_bridge_68(ClanGlobalGlowMenuConfig var0) {
      return var0.getColorIconNameSelected();
   }

   private static List _jvm_bridge_69(ClanGlobalGlowMenuConfig var0) {
      return var0.getColorIconLoreSelected();
   }

   private static ItemBuilder _jvm_bridge_70(ClanGlobalGlowMenuConfig var0) {
      return var0.getNextPageExist();
   }

   private static ItemBuilder _jvm_bridge_71(ClanGlobalGlowMenuConfig var0) {
      return var0.getNextPageNotExist();
   }

   private static ItemBuilder _jvm_bridge_72(ClanGlobalGlowMenuConfig var0) {
      return var0.getPreviousPageExist();
   }

   private static ItemBuilder _jvm_bridge_73(ClanGlobalGlowMenuConfig var0) {
      return var0.getPreviousPageNotExist();
   }

   private static BiConsumer _jvm_bridge_74(ClanGlobalGlowMenu var0) {
      return _lambda_bridge_18(var0);
   }

   private static Menu _jvm_bridge_75(MenuManager var0, String var1, String var2, String var3, int var4) {
      return Fun.menu(var0, var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_76() {
      return _lambda_bridge_19();
   }

   private static BiConsumer _jvm_bridge_77(ClanGlobalGlowMenu var0, Clan var1, Menu var2, Supplier var3) {
      return _lambda_bridge_20(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_78(ClanGlobalGlowMenu var0, Menu var1, Clan var2) {
      var0.fillColorIcons(var1, var2);
   }

   private static BiConsumer _jvm_bridge_79(ClanGlobalGlowMenu var0, Menu var1) {
      return _lambda_bridge_21(var0, var1);
   }

   private static Consumer _jvm_bridge_80(Menu var0) {
      return _lambda_bridge_22(var0);
   }

   private static ItemStack _jvm_bridge_81(Color var0, boolean var1, String var2, List var3) {
      return GlowMenuSupport.icon(var0, var1, var2, var3);
   }

   private static Consumer _jvm_bridge_82(ClanGlobalGlowMenu var0, Color var1, Clan var2, Menu var3) {
      return _lambda_bridge_23(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_83(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      return GlowMenuSupport.kolbasa4915863270(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_84(ClanGlobalGlowMenu var0, Menu var1, Clan var2) {
      var0.fillColorIcons(var1, var2);
   }

   private static void _jvm_bridge_85(GlowUpdater var0, Clan var1) {
      var0.updateClanGlow(var1);
   }

   private static Object _jvm_bridge_86(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_87(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_88() {
      return _lambda_bridge_24();
   }

   private static Object _jvm_bridge_89(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_90(ClanGlobalGlowMenu var0, Menu var1) {
      return var0.hasNextPage(var1);
   }

   private static ItemStack _jvm_bridge_91(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_92(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Sound _jvm_bridge_93(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_94(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_95(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_96(ClanGlobalGlowMenu var0, Menu var1) {
      return var0.hasPreviousPage(var1);
   }

   private static ItemStack _jvm_bridge_97(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_98(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Sound _jvm_bridge_99(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_100(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_101(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_102(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_103(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_104(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_105(ClanGlobalGlowMenu var0, Pair var1, Clan var2, Menu var3, Integer var4, Supplier var5) {
      return _lambda_bridge_25(var0, var1, var2, var3, var4, var5);
   }

   private static Object _jvm_bridge_106(Pair var0) {
      return var0.getFirst();
   }

   private static ItemStack _jvm_bridge_107(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemStack _jvm_bridge_108(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_109(ClanGlobalGlowMenu var0, Menu var1) {
      var0.refreshPages(var1);
   }

   private static Object _jvm_bridge_110(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_111(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      return GlowMenuSupport.kolbasa4915863270(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_112(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_113(ClanGlobalGlowMenu.Action var0) {
      return var0.ordinal();
   }

   private static ItemStack _jvm_bridge_114(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemStack _jvm_bridge_115(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_116(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static void _jvm_bridge_117(GlowUpdater var0, Clan var1) {
      var0.updateClanGlow(var1);
   }

   private static Supplier _jvm_bridge_118(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      return _lambda_bridge_26(var0, var1, var2);
   }

   private static Menu _jvm_bridge_119(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static void _jvm_bridge_120(ClanGlobalGlowMenu var0, Menu var1, Clan var2) {
      var0.fillColorIcons(var1, var2);
   }

   private static void _jvm_bridge_121(GlowUpdater var0, Clan var1) {
      var0.updateClanGlow(var1);
   }

   private static void _jvm_bridge_122(ClanGlobalGlowMenu var0, Menu var1, Clan var2) {
      var0.fillColorIcons(var1, var2);
   }

   private static void _jvm_bridge_123(ClanGlobalGlowMenu var0, Menu var1, Clan var2) {
      var0.fillColorIcons(var1, var2);
   }

   private static void _jvm_bridge_124(ClanGlobalGlowMenu var0, Menu var1) {
      var0.refreshPages(var1);
   }

   private static Menu _jvm_bridge_125(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   public static enum Action {
      NONE,
      TOGGLE_STATE,
      OPEN_PLAYER_SELECTOR,
      DROP_COLOR,
      RETURN,
      NEXT,
      BACK;

      private static final ClanGlobalGlowMenu.Action[] $VALUES = $values();
      private static String[] _c_235b8b = new String[7];
      private static byte[][] _b_523892 = new byte[7][];

      private static ClanGlobalGlowMenu.Action[] $values() {
         return _native_api_19();
      }

      static {
         _str_chunk_0();
      }

      private static ClanGlobalGlowMenu.Action[] _f_4de690() {
         return $VALUES;
      }

      private static ClanGlobalGlowMenu.Action _f_f8313() {
         return NONE;
      }

      private static ClanGlobalGlowMenu.Action _f_eebe5f() {
         return TOGGLE_STATE;
      }

      private static ClanGlobalGlowMenu.Action _f_fad8b4() {
         return OPEN_PLAYER_SELECTOR;
      }

      private static ClanGlobalGlowMenu.Action _f_1f92() {
         return DROP_COLOR;
      }

      private static ClanGlobalGlowMenu.Action _f_189fc7() {
         return RETURN;
      }

      private static ClanGlobalGlowMenu.Action _f_f091f3() {
         return NEXT;
      }

      private static ClanGlobalGlowMenu.Action _f_d2ba2e() {
         return BACK;
      }

      private static String _str_964610(int var0, int var1) {
         String var2 = _c_235b8b[var0];
         switch (var2 != null ? -633814622 : 1688369951) {
            case -633814622:
               return var2;
            case 1688369951:
               byte[] var3 = _b_523892[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -24,
                  -115,
                  -13,
                  -51,
                  59,
                  108,
                  84,
                  -59,
                  106,
                  -10,
                  -11,
                  -45,
                  92,
                  90,
                  -110,
                  34,
                  -84,
                  -31,
                  72,
                  82,
                  -119,
                  74,
                  28,
                  -8,
                  43,
                  -77,
                  91,
                  12,
                  56,
                  88,
                  122,
                  97
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1276108290 : 1781141942) {
                     case 1276108290:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2062331728) {
                           case -2062331728:
                              continue;
                           default:
                              throw null;
                        }
                     case 1781141942:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_235b8b[var0] = var7;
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
         _b_523892[0] = new byte[]{93, -27, -20, -90};
         _b_523892[1] = new byte[]{92, 70, -36, 58, -105, -83, 99, 38, -34, 51, -55, 38};
         _b_523892[2] = new byte[]{121, 75, -120, -111, -70, -86, 38, -106, -19, 37, -103, -98, -47, -119, -32, 117, 49, 35, 57, 18};
         _b_523892[3] = new byte[]{58, 31, 74, 105, -14, -17, -19, 125, -77, 100};
         _b_523892[4] = new byte[]{69, 34, 42, -50, -106, -56};
         _b_523892[5] = new byte[]{-84, 83, -18, -96};
         _b_523892[6] = new byte[]{-10, -35, -83, 29};
      }

      private static ClanGlobalGlowMenu.Action[] _native_api_17() {
         switch ((7753 * 7754 & 1) != 0 ? 463383388 : 1919451978) {
            case 463383388:
               throw null;
            case 1919451978:
               return (ClanGlobalGlowMenu.Action[])_jvm_bridge_20().clone();
            default:
               throw null;
         }
      }

      private static ClanGlobalGlowMenu.Action _native_api_18(String var0) {
         switch ((6804 * 6805 & 1) != 0 ? -842229700 : -550699394) {
            case -842229700:
               throw null;
            case -550699394:
               return Enum.valueOf(ClanGlobalGlowMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanGlobalGlowMenu.Action[] _native_api_19() {
         switch ((6693 * 6694 & 1) != 0 ? -2033624917 : -1123469065) {
            case -2033624917:
               throw null;
            case -1123469065:
               ClanGlobalGlowMenu.Action[] var10000 = new ClanGlobalGlowMenu.Action[-28855843 + 28855850];
               var10000[-180352604 + 180352604] = _jvm_bridge_21();
               var10000[-231111726 + 231111727] = _jvm_bridge_22();
               var10000[531253624 ^ 531253626] = _jvm_bridge_23();
               var10000[-168474306 + 168474309] = _jvm_bridge_24();
               var10000[(37794892 ^ -37794888) + ((37794892 & -37794888) << 1)] = _jvm_bridge_25();
               var10000[(138822541 ^ -138822536) + ((138822541 & -138822536) << 1)] = _jvm_bridge_26();
               var10000[-149972927 + 149972933] = _jvm_bridge_27();
               return var10000;
            default:
               throw null;
         }
      }

      private static ClanGlobalGlowMenu.Action[] _jvm_bridge_20() {
         return _f_4de690();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_21() {
         return _f_f8313();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_22() {
         return _f_eebe5f();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_23() {
         return _f_fad8b4();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_24() {
         return _f_1f92();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_25() {
         return _f_189fc7();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_26() {
         return _f_f091f3();
      }

      private static ClanGlobalGlowMenu.Action _jvm_bridge_27() {
         return _f_d2ba2e();
      }
   }
}
