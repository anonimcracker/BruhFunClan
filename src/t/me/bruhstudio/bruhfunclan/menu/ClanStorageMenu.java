package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import me.arial.api.clan.Clan;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.menu.MenuManagerImpl;
import me.arial.util.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanStorageMenuConfig;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.fun.FunUi;
import t.me.bruhstudio.bruhfunclan.theme.SharedClanMenuTheme;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanStorageMenu {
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
   private String menuTitle;
   private Map<String, Pair<ClanStorageMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private ItemStack blockSlotItem;
   private List<Integer> freeSlots;
   private Supplier<ClanMenuManager> clanMenuManager;
   private Collection<String> bannedMaterialNamePatterns;
   private Plugin plugin;
   private LangConfig lang;
   private static String[] _c_3fa442;
   private static byte[][] _b_e31f78;

   public ClanStorageMenu(Plugin var1, ClanStorageMenuConfig var2, MenuManager var3, Supplier<ClanMenuManager> var4, LangConfig var5) {
      this.menuManager = var3;
      this.menuTitle = var2.getMenuTitle();
      this.itemsMap = var2.getItemMap();
      this.inventoryItemSlotsMap = var2.getInventoryItemSlotsMap();
      this.blockSlotItem = var2.getBlockSlotItem();
      this.freeSlots = new ArrayList<>();
      this.inventoryItemSlotsMap.forEach(_lambda_bridge_28(this));
      if (Fun.I != null) {
         this.freeSlots = new ArrayList<>(
            Fun.I
               .cfg
               .getIntegerList(
                  new String(
                     new char[]{
                        (char)(30325 ^ 30214),
                        (char)('욞' ^ '웪'),
                        (char)(18774 ^ 18745),
                        (char)('胅' ^ '肷'),
                        (char)('蝰' ^ '蜑'),
                        (char)(29391 ^ 29352),
                        (char)(5215 ^ 5178),
                        (char)('찮' ^ '찀'),
                        (char)(20137 ^ 20170),
                        (char)('ꘄ' ^ 'ꙡ'),
                        (char)('飯' ^ '颃'),
                        (char)('껕' ^ '꺹'),
                        (char)(30195 ^ 30080)
                     }
                  )
               )
         );
      }

      this.clanMenuManager = var4;
      this.bannedMaterialNamePatterns = var2.getBannedMaterialNamePatterns();
      this.plugin = var1;
      this.lang = var5;
   }

   private boolean isBanned(ItemStack var1) {
      return this._native_api_56(var1);
   }

   private ItemStack hotbarItem(InventoryClickEvent var1) {
      return this._native_api_57(var1);
   }

   private ItemStack offHandItem(InventoryClickEvent var1) {
      return this._native_api_58(var1);
   }

   public static void dispose(Menu var0) {
      _native_api_59(var0);
   }

   public Menu create(Clan var1, Map<Integer, ItemStack> var2) {
      return this._native_api_60(var1, var2);
   }

   public void refresh(Menu var1, Clan var2) {
      this._native_api_61(var1, var2);
   }

   private void applyLayout(Menu var1, Clan var2) {
      this._native_api_62(var1, var2);
   }

   private Map<Integer, ItemStack> allSimilar(Inventory var1, ItemStack var2) {
      return this._native_api_63(var1, var2);
   }

   private static BiConsumer _lambda_bridge_28(ClanStorageMenu var0) {
      return _jvm_bridge_83(var0);
   }

   private static Runnable _lambda_bridge_29(Menu var0) {
      return _jvm_bridge_84(var0);
   }

   private static Supplier _lambda_bridge_30(ClanStorageMenu var0, Clan var1) {
      switch ((3974 * 3975 & 1) != 0 ? 27259128 : -1694872965) {
         case -1694872965:
            return _jvm_bridge_85(var0, var1);
         case 27259128:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_31(ClanStorageMenu var0) {
      return _jvm_bridge_86(var0);
   }

   private static Consumer _lambda_bridge_32(ClanStorageMenu var0, Supplier var1, Clan var2, Menu var3) {
      switch ((1683 * 1684 & 1) != 0 ? 1164671543 : -324553217) {
         case -324553217:
            return _jvm_bridge_87(var0, var1, var2, var3);
         case 1164671543:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_33(ClanStorageMenu var0, Menu var1, Supplier var2, Clan var3) {
      switch ((1574 * 1575 & 1) != 0 ? 395252332 : 205232560) {
         case 205232560:
            return _jvm_bridge_88(var0, var1, var2, var3);
         case 395252332:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_34(ClanStorageMenu var0, Clan var1, Menu var2) {
      switch ((3289 * 3290 & 1) != 0 ? -986588183 : 839841862) {
         case -986588183:
            throw null;
         case 839841862:
            return _jvm_bridge_89(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_35(ClanStorageMenu var0, Pair var1, Clan var2) {
      switch ((7122 * 7123 & 1) != 0 ? -1569463641 : -1554724500) {
         case -1569463641:
            throw null;
         case -1554724500:
            return _jvm_bridge_90(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_36(Menu var0) {
      return _jvm_bridge_91(var0);
   }

   private static BiConsumer _lambda_bridge_37(Menu var0, List var1, InventoryDragEvent var2, Clan var3) {
      switch ((6407 * 6408 & 1) != 0 ? 1245668007 : 423374669) {
         case 423374669:
            return _jvm_bridge_92(var0, var1, var2, var3);
         case 1245668007:
            throw null;
         default:
            throw null;
      }
   }

   private static ToIntFunction _lambda_bridge_38() {
      return _jvm_bridge_93();
   }

   private static Predicate _lambda_bridge_39(List var0) {
      return _jvm_bridge_94(var0);
   }

   private static Predicate _lambda_bridge_40() {
      return _jvm_bridge_95();
   }

   private static Function _lambda_bridge_41() {
      return _jvm_bridge_96();
   }

   private static Function _lambda_bridge_42() {
      return _jvm_bridge_97();
   }

   private static Predicate _lambda_bridge_43(Menu var0) {
      return _jvm_bridge_98(var0);
   }

   private static BiConsumer _lambda_bridge_44(ItemStack var0, Menu var1, Clan var2) {
      switch ((3124 * 3125 & 1) != 0 ? 1651386403 : -1605874084) {
         case -1605874084:
            return _jvm_bridge_99(var0, var1, var2);
         case 1651386403:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_45(List var0) {
      return _jvm_bridge_100(var0);
   }

   private static Predicate _lambda_bridge_46() {
      return _jvm_bridge_101();
   }

   private static ToIntFunction _lambda_bridge_47() {
      return _jvm_bridge_102();
   }

   private static BiConsumer _lambda_bridge_48(ItemStack var0, HashMap var1, Clan var2) {
      switch ((2927 * 2928 & 1) != 0 ? 888899514 : 1204737164) {
         case 888899514:
            throw null;
         case 1204737164:
            return _jvm_bridge_103(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_49(InventoryCloseEvent var0) {
      return _jvm_bridge_104(var0);
   }

   private static void _sec_5c2fc1() {
   }

   static {
      _native_clinit_105();
   }

   private static String _str_d21f66(int var0, int var1) {
      String var2 = _c_3fa442[var0];
      switch (var2 != null ? 849715194 : 1986974849) {
         case 849715194:
            return var2;
         case 1986974849:
            byte[] var3 = _b_e31f78[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               86,
               -24,
               -16,
               -7,
               -105,
               32,
               104,
               -70,
               65,
               -118,
               93,
               28,
               -112,
               82,
               103,
               -114,
               62,
               37,
               -80,
               80,
               -106,
               114,
               96,
               127,
               23,
               -118,
               -4,
               9,
               21,
               61,
               -20,
               -3
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -656927336 : -550852162) {
                  case -656927336:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-986806539) {
                        case -986806539:
                           continue;
                        default:
                           throw null;
                     }
                  case -550852162:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3fa442[var0] = var7;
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
      _b_e31f78[0] = new byte[]{-112, -32, 38, -23, 91, 60};
      _b_e31f78[1] = new byte[]{-98, -26, 23, 106, 68};
      _b_e31f78[2] = new byte[]{-65, -97, 66, -55, 108, 68, -48, -42, -87, -20, -18, 42, 39, 34, -42, -93, -48, 85};
      _b_e31f78[3] = new byte[]{
         -65, -126, -117, 40, 61, 92, 9, 113, -73, -28, 47, -35, 58, 62, 19, 68, -50, 7, -48, -121, 119, 80, 1, -77, -6, -10, -60, -60, -27, 87, -108
      };
      _b_e31f78[4] = new byte[]{80, 46, -8, -102, -46, -13, 107, -43, 8, 23, 88, 126, -52, -123};
      _b_e31f78[5] = new byte[]{30, -116, 44, -7, -57, 64, -32, -70, 9, -5, -112, 18, -60, 62, -69, -98, 56, 70, 121, 80, -36, 2, -70, 115};
      _b_e31f78[6] = new byte[]{52, 65, 124, 71, -74, -101, -14, 6, 126};
      _b_e31f78[7] = new byte[]{-66, -56, -93, -79, 48, 13, 56};
      _b_e31f78[8] = new byte[]{101, 76, -102, 23, -80};
      _b_e31f78[9] = new byte[]{-43, -43, -58, 96, 20, 28};
   }

   private boolean _native_api_56(ItemStack var1) {
      switch ((9709 * 9710 & 1) != 0 ? 1855659650 : -1002757340) {
         case -1002757340:
            switch (var1 == null ? 626068020 : 625315661) {
               case 625315661:
                  String var2 = var1.getType().name();
                  Iterator var3 = this.bannedMaterialNamePatterns.iterator();

                  while (true) {
                     switch (var3.hasNext() ? 785231223 : -165878796) {
                        case -165878796:
                           return (((216996835 ^ -216996835) + ((216996835 & -216996835) << 1)) != 0);
                        case 785231223:
                           String var4 = (String)var3.next();
                           switch (var2.contains(var4) ? 84899182 : 1100027347) {
                              case 84899182:
                                 return ((1979288331 ^ 1979288330) != 0);
                              case 1100027347:
                                 switch (227633418) {
                                    case 227633418:
                                       continue;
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
               case 626068020:
                  return ((1776701382 ^ 1776701382) != 0);
               default:
                  throw null;
            }
         case 1855659650:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_57(InventoryClickEvent var1) {
      switch ((5427 * 5428 & 1) != 0 ? -1602237426 : -211522168) {
         case -1602237426:
            throw null;
         case -211522168:
            return switch (var1.getHotbarButton() == (197323654 ^ -197323655) + ((197323654 & -197323655) << 1) ? -2014988521 : 1120401267) {
               case -2014988521 -> {
                  yield null;
                  switch (1489351157) {
                     case 1489351157:
                     default:
                        throw null;
                  }
               }
               case 1120401267 -> var1.getWhoClicked().getInventory().getItem(var1.getHotbarButton());
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private ItemStack _native_api_58(InventoryClickEvent var1) {
      switch ((6427 * 6428 & 1) != 0 ? 342587365 : -1219229663) {
         case -1219229663:
            return switch (var1.getClick() == ClickType.SWAP_OFFHAND ? -21038461 : 574137533) {
               case -21038461 -> {
                  yield var1.getWhoClicked().getInventory().getItemInOffHand();
                  switch (1195104797) {
                     case 1195104797:
                     default:
                        throw null;
                  }
               }
               case 574137533 -> null;
               default -> throw null;
            };
         case 342587365:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_59(Menu var0) {
      switch ((2015 * 2016 & 1) != 0 ? -487922332 : 162212452) {
         case -487922332:
            throw null;
         case 162212452:
            switch (!Bukkit.isPrimaryThread() ? -1559268843 : 114233383) {
               case -1559268843:
                  Bukkit.getScheduler().runTask(_jvm_bridge_106(), _jvm_bridge_107(var0));
                  switch (1755888478) {
                     case 1755888478:
                        return;
                     default:
                        throw null;
                  }
               case 114233383:
                  _jvm_bridge_110((MenuManagerImpl)_jvm_bridge_109(_jvm_bridge_108()), var0);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Menu _native_api_60(Clan var1, Map<Integer, ItemStack> var2) {
      switch ((4812 * 4813 & 1) != 0 ? -300555405 : -1623614332) {
         case -1623614332:
            Menu var3 = this.menuManager.createMenu(_jvm_bridge_111(Fun.I.ui, null), (158467757 ^ -158467703) + ((158467757 & -158467703) << 1));
            var3.setData(
               new String(
                  new char[]{
                     (char)('\uef96' ^ '\uefe5'),
                     (char)(17998 ^ 17958),
                     (char)('阥' ^ '附'),
                     (char)('飡' ^ '颓'),
                     (char)('莣' ^ '菆'),
                     (char)('腿' ^ '脛'),
                     (char)(21014 ^ 21051),
                     (char)(31817 ^ 31805),
                     (char)(17810 ^ 17914),
                     (char)(9690 ^ 9663),
                     (char)(8924 ^ 8881),
                     (char)('쵩' ^ '촌')
                  }
               ),
               Boolean.valueOf(((-19676767 ^ -19676768) != 0))
            );
            var3.setData(
               new String(
                  new char[]{
                     (char)(12664 ^ 12574),
                     (char)(18794 ^ 18712),
                     (char)('赴' ^ '贑'),
                     (char)(17081 ^ 17116),
                     (char)(22181 ^ 22230),
                     (char)('\udfef' ^ '\udf83'),
                     (char)(9573 ^ 9482),
                     (char)(22874 ^ 22830),
                     (char)('왝' ^ '옮')
                  }
               ),
               new ArrayList<>(this.freeSlots)
            );
            var3.setData(
               new String(new char[]{(char)('麱' ^ '黂'), (char)(29932 ^ 29848), (char)(10146 ^ 10179), (char)(19339 ^ 19448), (char)(26983 ^ 26895)}),
               new HashMap()
            );
            var3.setData(_str_d21f66(0, 2125691049), new HashSet());
            Supplier var4 = _jvm_bridge_112(this, var1);
            var3.onClose(_jvm_bridge_113(this));
            var3.onClick(_jvm_bridge_114(this, var4, var1, var3));
            var3.onDrag(_jvm_bridge_115(this, var3, var4, var1));
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_116(this, var1, var3));
            Map var5 = (Map)var3.getData(_str_d21f66(1, -528057669));
            var5.putAll(var2);
            _jvm_bridge_117(this, var3, var1);
            return var3;
         case -300555405:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_61(Menu var1, Clan var2) {
      switch ((2142 * 2143 & 1) != 0 ? 1176437658 : -922877248) {
         case -922877248:
            _jvm_bridge_118(this, var1, var2);
            return;
         case 1176437658:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_62(Menu var1, Clan var2) {
      switch ((8087 * 8088 & 1) != 0 ? 295511281 : 1488849106) {
         case 295511281:
            throw null;
         case 1488849106:
            Map var3 = (Map)var1.getData(
               new String(new char[]{(char)('\ueb57' ^ '\ueb24'), (char)(25808 ^ 25764), (char)('飊' ^ '颫'), (char)('\uee03' ^ '\uee70'), (char)('햀' ^ '헨')})
            );
            Set var4 = (Set)var1.getData(
               new String(
                  new char[]{
                     (char)('멱' ^ '먞'), (char)('\ue087' ^ '\ue0f7'), (char)('\ue07c' ^ '\ue019'), (char)('뗧' ^ '떉'), (char)('黱' ^ '麔'), (char)(27032 ^ 27132)
                  }
               )
            );
            int var5 = Math.min(this.freeSlots.size(), _jvm_bridge_119(Fun.I, var2));
            List var6 = Fun.I
               .cfg
               .getIntegerList(
                  new String(
                     new char[]{
                        (char)(4892 ^ 4975),
                        (char)('떭' ^ '뗙'),
                        (char)(32569 ^ 32598),
                        (char)('鰄' ^ '鱶'),
                        (char)('鳄' ^ '鲥'),
                        (char)('늰' ^ '닗'),
                        (char)('膼' ^ '臙'),
                        (char)('뫠' ^ '뫎'),
                        (char)(18345 ^ 18395),
                        (char)('舁' ^ '艤'),
                        (char)('諵' ^ '誛'),
                        (char)('쑵' ^ '쐁'),
                        (char)(6445 ^ 6400),
                        (char)(19225 ^ 19306),
                        (char)('듎' ^ '뒢'),
                        (char)(26680 ^ 26711),
                        (char)(21078 ^ 21026),
                        (char)(5862 ^ 5781)
                     }
                  )
               );
            int var7 = (170457588 ^ -170457588) + ((170457588 & -170457588) << 1);

            while (true) {
               switch (var7 < this.freeSlots.size() ? 417517656 : -443974935) {
                  case -443974935:
                     _jvm_bridge_122(var1);
                     return;
                  case 417517656:
                     int var8 = this.freeSlots.get(var7);
                     label78:
                     switch (var7 < var5 ? -402626450 : 1710017993) {
                        case -402626450:
                           switch (!var4.contains(var8) ? -792557181 : 1400060587) {
                              case -792557181:
                                 var4.add(var8);
                                 var1.getInventory().setItem(var8, (ItemStack)var3.remove(var8));
                                 switch (1457407569) {
                                    case 1457407569:
                                       break label78;
                                    default:
                                       throw null;
                                 }
                              case 1400060587:
                                 break label78;
                              default:
                                 throw null;
                           }
                        case 1710017993:
                           switch (var4.remove(var8) ? -1622458861 : -1594808587) {
                              case -1622458861:
                                 ItemStack var9 = var1.getInventory().getItem(var8);
                                 switch (var9 != null ? -592263448 : 833033512) {
                                    case -592263448:
                                       var3.put(var8, var9);
                                    case 833033512:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -1594808587:
                                 var1.getInventory().setItem(var8, switch (var6.contains(var8) ? -812112363 : -736312421) {
                                    case -812112363 -> {
                                       yield _jvm_bridge_120(Fun.I.ui);
                                       switch (2125619231) {
                                          case 2125619231:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case -736312421 -> _jvm_bridge_121(Fun.I.ui);
                                    default -> throw null;
                                 });
                                 break label78;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var7++;
                     switch (1450608882) {
                        case 1450608882:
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

   private Map<Integer, ItemStack> _native_api_63(Inventory var1, ItemStack var2) {
      switch ((3367 * 3368 & 1) != 0 ? 1172512639 : 18037149) {
         case 18037149:
            TreeMap var3 = new TreeMap();
            switch (var2 != null ? 1603917123 : 515782439) {
               case 515782439:
                  return var3;
               case 1603917123:
                  ItemStack[] var4 = var1.getContents();
                  int var5 = -74084418 + 74084418;

                  while (true) {
                     switch (var5 < var4.length ? 141083162 : 1532374133) {
                        case 141083162:
                           switch (var2.isSimilar(var4[var5]) ? -443274765 : -721578765) {
                              case -443274765:
                                 var3.put(var5, var4[var5]);
                              case -721578765:
                                 var5++;
                                 switch (-861260483) {
                                    case -861260483:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1532374133:
                           return var3;
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case 1172512639:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_64(Clan var1, Menu var2, Integer var3, String var4) {
      switch ((3630 * 3631 & 1) != 0 ? 1307039605 : -286040494) {
         case -286040494:
            Pair var5 = this.itemsMap.get(var4);
            switch (var5 != null ? -1666811407 : -1982486863) {
               case -1666811407:
                  ItemStack var6 = switch (_jvm_bridge_123(var5) == ClanStorageMenu.Action.RETURN ? -421169047 : 730258844) {
                     case -421169047 -> {
                        yield _jvm_bridge_124(Fun.I.ui);
                        switch (-1583116297) {
                           case -1583116297:
                           default:
                              throw null;
                        }
                     }
                     case 730258844 -> _jvm_bridge_125(Fun.I.ui);
                     default -> throw null;
                  };
                  MenuItem var7 = this.menuManager.createItem(var6, _jvm_bridge_126(this, var5, var1));
                  var2.setItem(var3, var7);
               case -1982486863:
                  return;
               default:
                  throw null;
            }
         case 1307039605:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_65(Pair var1, Clan var2, InventoryClickEvent var3) {
      switch ((184 * 185 & 1) != 0 ? 931027985 : 1259605768) {
         case 931027985:
            throw null;
         case 1259605768:
            switch (_jvm_bridge_128((ClanStorageMenu.Action)_jvm_bridge_127(var1))) {
               case 1:
                  _jvm_bridge_129(this.clanMenuManager.get(), var2, ((-1053137072 ^ -1053137072) != 0), (Player)var3.getWhoClicked())
                     .open((Player)var3.getWhoClicked());
               default:
                  return;
            }
         default:
            throw null;
      }
   }

   private void _native_api_66(Menu var1, Supplier var2, Clan var3, InventoryDragEvent var4) {
      switch ((4571 * 4572 & 1) != 0 ? -1539342734 : -1853449863) {
         case -1853449863:
            switch (!var4.isCancelled() ? 147916351 : 1606089296) {
               case 147916351:
                  switch (_jvm_bridge_130(this, var4.getOldCursor()) ? -440750545 : -1711583399) {
                     case -440750545:
                        switch (var4.getRawSlots().stream().anyMatch(_jvm_bridge_131(var1)) ? -480858070 : 1607850421) {
                           case -480858070:
                              var4.setCancelled(((-37270904 + 37270905) != 0));
                              _jvm_bridge_133(
                                 var4.getWhoClicked(),
                                 _jvm_bridge_132(
                                    this.lang,
                                    new String(
                                       new char[]{
                                          (char)(10370 ^ 10479),
                                          (char)('\ue768' ^ '\ue70d'),
                                          (char)(22745 ^ 22711),
                                          (char)(4420 ^ 4401),
                                          (char)('\ue875' ^ '\ue85b'),
                                          (char)('\ueb71' ^ '\ueb02'),
                                          (char)('픆' ^ '핲'),
                                          (char)('ꫲ' ^ 'ꪝ'),
                                          (char)('띢' ^ '뜐'),
                                          (char)(11290 ^ 11387),
                                          (char)('衁' ^ '蠦'),
                                          (char)('聱' ^ '耔'),
                                          (char)(6907 ^ 6869),
                                          (char)(10856 ^ 10763),
                                          (char)('韐' ^ '鞱'),
                                          (char)('踌' ^ '蹢'),
                                          (char)('쮷' ^ '쯃'),
                                          (char)('著' ^ '葺'),
                                          (char)(11197 ^ 11208),
                                          (char)(19262 ^ 19277),
                                          (char)(15181 ^ 15144),
                                          (char)(19362 ^ 19343),
                                          (char)('몛' ^ '뫯'),
                                          (char)(25697 ^ 25609),
                                          (char)('쉦' ^ '숏'),
                                          (char)(12248 ^ 12203),
                                          (char)('\udbd7' ^ '\udbfa'),
                                          (char)('韐' ^ '鞹'),
                                          (char)(12122 ^ 12078),
                                          (char)(27173 ^ 27200),
                                          (char)(9898 ^ 9927)
                                       }
                                    )
                                 )
                              );
                              switch (1853167263) {
                                 case 1853167263:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1607850421:
                              break;
                           default:
                              throw null;
                        }
                     case -1711583399:
                        List var5 = (List)var2.get();
                        var4.getNewItems().forEach(_jvm_bridge_134(var1, var5, var4, var3));
                        break;
                     default:
                        throw null;
                  }
               case 1606089296:
                  break;
               default:
                  throw null;
            }

            return;
         case -1539342734:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_67(Menu var0, List var1, InventoryDragEvent var2, Clan var3, Integer var4, ItemStack var5) {
      switch ((4064 * 4065 & 1) != 0 ? 1512231313 : -1933751880) {
         case -1933751880:
            switch (var0.getSize() > var4 ? 672971503 : -450870681) {
               case 672971503:
                  switch (!var1.contains(var4) ? -1671489752 : 2114728766) {
                     case -1671489752:
                        var2.setCancelled(((884042251 ^ 884042250) != 0));
                        switch (1644541824) {
                           case 1644541824:
                              return;
                           default:
                              throw null;
                        }
                     case 2114728766:
                        break;
                     default:
                        throw null;
                  }
               case -450870681:
                  switch (var1.contains(var4) ? 1368497246 : -121391950) {
                     case -121391950:
                        return;
                     case 1368497246:
                        var3.saveStorageItem(var4, var5);
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1512231313:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_68(Menu var0, Integer var1) {
      switch ((2900 * 2901 & 1) != 0 ? -1901561952 : -878860800) {
         case -1901561952:
            throw null;
         case -878860800:
            return ((switch (var1 < var0.getSize() ? -1410245677 : -1259640952) {
               case -1410245677 -> {
                  yield -240832452 + 240832453;
                  switch (1453981775) {
                     case 1453981775:
                     default:
                        throw null;
                  }
               }
               case -1259640952 -> (139851245 ^ -139851245) + ((139851245 & -139851245) << 1);
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_69(Supplier var1, Clan var2, Menu var3, InventoryClickEvent var4) {
      switch ((2054 * 2055 & 1) != 0 ? 1780299556 : -595944103) {
         case -595944103:
            switch (!var4.isCancelled() ? 1999293440 : -28362624) {
               case -28362624:
                  break;
               case 1999293440:
                  switch (!_jvm_bridge_135(this, var4.getCurrentItem()) ? -2118043956 : -1944840727) {
                     case -2118043956:
                        switch (!_jvm_bridge_137(this, _jvm_bridge_136(this, var4)) ? -1384643741 : 1899546496) {
                           case -1384643741:
                              label380:
                              switch (!_jvm_bridge_139(this, _jvm_bridge_138(this, var4)) ? 1707275001 : -126710645) {
                                 case -126710645:
                                    break;
                                 case 1707275001:
                                    switch (var4.getClickedInventory() == var4.getView().getTopInventory() ? 514736136 : 894569172) {
                                       case 514736136:
                                          switch (!_jvm_bridge_140(this, var4.getCursor()) ? 2146780945 : 104604238) {
                                             case 104604238:
                                                break label380;
                                             case 2146780945:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 894569172:
                                          switch (var4.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY ? -1739409756 : 1319847104) {
                                             case -1739409756:
                                                ItemStack var13 = var4.getCurrentItem().clone();
                                                int var15 = var4.getSlot();
                                                label348:
                                                switch (var4.getClickedInventory() == var4.getView().getTopInventory() ? -688496570 : 1155955849) {
                                                   case -688496570:
                                                      List var18 = (List)var1.get();
                                                      switch (!var18.contains(var15) ? 964696209 : -306852803) {
                                                         case -306852803:
                                                            Inventory var21 = var4.getView().getBottomInventory();
                                                            switch (var21.firstEmpty() != (222891527 ^ -222891528) + ((222891527 & -222891528) << 1)
                                                               ? -937404464
                                                               : 1061295151) {
                                                               case -937404464:
                                                                  var2.saveStorageItem(var15, null);
                                                                  return;
                                                               case 1061295151:
                                                                  int var24 = _jvm_bridge_141(this, var21, var13)
                                                                     .values()
                                                                     .stream()
                                                                     .mapToInt(_jvm_bridge_142())
                                                                     .sum();
                                                                  switch (var24 >= var13.getAmount() ? -234015754 : -574428457) {
                                                                     case -574428457:
                                                                        var13.setAmount(var13.getAmount() - var24);
                                                                        var2.saveStorageItem(var15, var13);
                                                                        switch (-86204777) {
                                                                           case -86204777:
                                                                              break label348;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case -234015754:
                                                                        var2.saveStorageItem(var15, null);
                                                                        return;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 964696209:
                                                            var4.setCancelled(((-1119263571 ^ -1119263572) != 0));
                                                            return;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1155955849:
                                                      var4.setCancelled(((-1631867709 ^ -1631867710) != 0));
                                                      Inventory var17 = var4.getView().getTopInventory();
                                                      List var20 = (List)var1.get();
                                                      Map var23 = _jvm_bridge_143(this, var17, var13)
                                                         .entrySet()
                                                         .stream()
                                                         .filter(_jvm_bridge_144(var20))
                                                         .filter(_jvm_bridge_145())
                                                         .collect(Collectors.toMap(_jvm_bridge_146(), _jvm_bridge_147()));
                                                      int var26 = var20.stream().filter(_jvm_bridge_148(var3)).findFirst().orElse(-57344509 + 57344508);
                                                      switch (var23.isEmpty() ? 1659322210 : 7269895) {
                                                         case 1659322210:
                                                            switch (var26 == (77305197 ^ -77305198) + ((77305197 & -77305198) << 1) ? -1732150677 : 1572526928) {
                                                               case -1732150677:
                                                                  return;
                                                               case 1572526928:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 7269895:
                                                            switch (var23.isEmpty() ? -1626798437 : -232469468) {
                                                               case -1626798437:
                                                                  var2.saveStorageItem(var26, var13);
                                                                  var4.getClickedInventory().setItem(var15, null);
                                                                  var3.getInventory().setItem(var26, var13);
                                                                  return;
                                                               case -232469468:
                                                                  var23.forEach(_jvm_bridge_149(var13, var3, var2));
                                                                  switch (var13.getAmount() > 0 ? -453491687 : 447446285) {
                                                                     case -453491687:
                                                                        switch (var26 != -59981909 + 59981908 ? 1151396303 : 772007057) {
                                                                           case 772007057:
                                                                              var4.getClickedInventory().setItem(var15, var13);
                                                                              switch (323479542) {
                                                                                 case 323479542:
                                                                                    break label348;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           case 1151396303:
                                                                              var3.getInventory().setItem(var26, var13);
                                                                              var4.getClickedInventory().setItem(var15, null);
                                                                              var2.saveStorageItem(var26, var13);
                                                                              switch (504076835) {
                                                                                 case 504076835:
                                                                                    break label348;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 447446285:
                                                                        var4.getClickedInventory().setItem(var15, null);
                                                                        break label348;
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

                                                switch (-1581369732) {
                                                   case -1581369732:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case 1319847104:
                                                switch (var4.getAction() == InventoryAction.COLLECT_TO_CURSOR ? -156041446 : -2113864223) {
                                                   case -2113864223:
                                                      switch (var4.getClickedInventory() == var4.getView().getTopInventory() ? 1952469672 : -1906726766) {
                                                         case -1906726766:
                                                            return;
                                                         case 1952469672:
                                                            List var12 = (List)var1.get();
                                                            int var14 = var4.getSlot();
                                                            switch (!var12.contains(var14) ? -403559842 : -855420083) {
                                                               case -855420083:
                                                                  ItemStack var16 = var4.getCurrentItem();
                                                                  switch (var16 != null ? 603138157 : 579600103) {
                                                                     case 603138157:
                                                                        var16 = var4.getCurrentItem().clone();
                                                                     case 579600103:
                                                                        ItemStack var19 = var4.getCursor();
                                                                        switch (var19 != null ? 1654697444 : 1313683771) {
                                                                           case 1654697444:
                                                                              var19 = var4.getCursor().clone();
                                                                           case 1313683771:
                                                                              ItemStack var22 = new ItemStack(Material.AIR);
                                                                              switch (var4.getHotbarButton() != (-2045243278 ^ 2045243277)
                                                                                 ? 82969267
                                                                                 : 240735113) {
                                                                                 case 82969267:
                                                                                    var22 = var4.getWhoClicked().getInventory().getItem(var4.getHotbarButton());
                                                                                 case 240735113:
                                                                                    label269:
                                                                                    switch (<unrepresentable>.$SwitchMap$org$bukkit$event$inventory$InventoryAction[var4.getAction()
                                                                                       .ordinal()]) {
                                                                                       case 1:
                                                                                       case 2:
                                                                                          var2.saveStorageItem(var14, null);
                                                                                          switch (73675741) {
                                                                                             case 73675741:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 3:
                                                                                          var2.saveStorageItem(
                                                                                             var14,
                                                                                             _jvm_bridge_158(
                                                                                                _jvm_bridge_157(
                                                                                                   new ItemBuilder(var16),
                                                                                                   var16.getAmount() - (-158529275 + 158529276)
                                                                                                )
                                                                                             )
                                                                                          );
                                                                                          switch (1607092511) {
                                                                                             case 1607092511:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 4:
                                                                                          var2.saveStorageItem(var14, var22);
                                                                                          switch (-706047846) {
                                                                                             case -706047846:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 5:
                                                                                          var2.saveStorageItem(var14, var19);
                                                                                          switch (425760457) {
                                                                                             case 425760457:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 6:
                                                                                          ItemBuilder var10002 = new ItemBuilder(var19);

                                                                                          var2.saveStorageItem(
                                                                                             var14,
                                                                                             _jvm_bridge_160(
                                                                                                _jvm_bridge_159(
                                                                                                   var10002,
                                                                                                   switch (var16 == null ? -1645758559 : 1415397319) {
                                                                                                      case -1645758559 -> {
                                                                                                         yield 662137446 ^ 662137447;
                                                                                                         switch (-1253273987) {
                                                                                                            case -1253273987:
                                                                                                            default:
                                                                                                               throw null;
                                                                                                         }
                                                                                                      }
                                                                                                      case 1415397319 -> var16.getAmount()
                                                                                                      + -65779001
                                                                                                      + 65779002;
                                                                                                      default -> throw null;
                                                                                                   }
                                                                                                )
                                                                                             )
                                                                                          );
                                                                                          switch (1509937282) {
                                                                                             case 1509937282:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 7:
                                                                                          var2.saveStorageItem(
                                                                                             var14,
                                                                                             _jvm_bridge_162(
                                                                                                _jvm_bridge_161(new ItemBuilder(var19), var19.getMaxStackSize())
                                                                                             )
                                                                                          );
                                                                                          switch (1502005011) {
                                                                                             case 1502005011:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 8:
                                                                                          byte var25;
                                                                                          var2.saveStorageItem(
                                                                                             var14,
                                                                                             _jvm_bridge_164(_jvm_bridge_163(new ItemBuilder(var19), var25))
                                                                                          );
                                                                                          switch (-1499271421) {
                                                                                             case -1499271421:
                                                                                                break label269;
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 9:
                                                                                          int var27 = (int)Math.ceil(
                                                                                             (double)(var16.getAmount() / (1593916923 ^ 1593916921))
                                                                                          );
                                                                                          var2.saveStorageItem(
                                                                                             var14,
                                                                                             _jvm_bridge_166(_jvm_bridge_165(new ItemBuilder(var16), var27))
                                                                                          );
                                                                                    }

                                                                                    switch (-1061283608) {
                                                                                       case -1061283608:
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
                                                               case -403559842:
                                                                  var4.setCancelled(((-1609912948 ^ -1609912947) != 0));
                                                                  switch (this.freeSlots.contains(var14) ? 1750426156 : 1625316214) {
                                                                     case 1750426156:
                                                                        switch (Fun.I.cfg.getIntegerList(_str_d21f66(2, 1121780634)).contains(var14)
                                                                           ? 381074317
                                                                           : 485650360) {
                                                                           case 381074317:
                                                                              _jvm_bridge_156(Fun.I.ui, (Player)var4.getWhoClicked(), var2);
                                                                           case 485650360:
                                                                              break;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 1625316214:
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
                                                   case -156041446:
                                                      switch (var4.getCurrentItem() == null ? 1786932501 : 1594269972) {
                                                         case 1594269972:
                                                            return;
                                                         case 1786932501:
                                                            Map var5 = _jvm_bridge_150(this, var3.getInventory(), var4.getCursor());
                                                            switch (!var5.isEmpty() ? -234240550 : 1663753307) {
                                                               case -234240550:
                                                                  List var6 = (List)var1.get();
                                                                  label302:
                                                                  switch (var5.keySet().stream().filter(_jvm_bridge_151(var6)).count() > 0L
                                                                     ? 1577803268
                                                                     : 155294678) {
                                                                     case 155294678:
                                                                        int var7 = _jvm_bridge_152(this, var4.getView().getBottomInventory(), var4.getCursor())
                                                                           .values()
                                                                           .stream()
                                                                           .filter(_jvm_bridge_153())
                                                                           .mapToInt(_jvm_bridge_154())
                                                                           .sum();
                                                                        HashMap var8 = new HashMap();
                                                                        ItemStack var9 = var4.getCursor().clone();
                                                                        var5.forEach(_jvm_bridge_155(var9, var8, var2));
                                                                        switch (var9.getAmount() < var9.getMaxStackSize() ? 373552007 : -889496667) {
                                                                           case -889496667:
                                                                              break label302;
                                                                           case 373552007:
                                                                              switch (var9.getAmount() + var7 >= var9.getMaxStackSize()
                                                                                 ? -1718782006
                                                                                 : 241390934) {
                                                                                 case -1718782006:
                                                                                    return;
                                                                                 case 241390934:
                                                                                    switch (var8.size() == 0 ? -1503199957 : 430130352) {
                                                                                       case -1503199957:
                                                                                          return;
                                                                                       case 430130352:
                                                                                          Entry var10 = (Entry)var8.entrySet().iterator().next();
                                                                                          var9.setAmount(var9.getAmount() + var7);
                                                                                          ItemStack var11 = ((ItemStack)var10.getValue()).clone();
                                                                                          var11.setAmount(
                                                                                             var11.getAmount() - (var9.getMaxStackSize() - var9.getAmount())
                                                                                          );
                                                                                          var2.saveStorageItem((Integer)var10.getKey(), var11);
                                                                                          break label302;
                                                                                       default:
                                                                                          throw null;
                                                                                    }
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 1577803268:
                                                                        var4.setCancelled(((1725837778 ^ 1725837779) != 0));
                                                                        switch (-850580444) {
                                                                           case -850580444:
                                                                              break label302;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 1663753307:
                                                                  switch (1951859883) {
                                                                     case 1951859883:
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
                           case 1899546496:
                              break;
                           default:
                              throw null;
                        }
                     case -1944840727:
                        break;
                     default:
                        throw null;
                  }

                  var4.setCancelled(((-1123103882 ^ -1123103881) != 0));
                  _jvm_bridge_168(var4.getWhoClicked(), _jvm_bridge_167(this.lang, _str_d21f66(3, -1542123644)));
                  break;
               default:
                  throw null;
            }

            return;
         case 1780299556:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_70(ItemStack var0, HashMap var1, Clan var2, Integer var3, ItemStack var4) {
      switch ((7462 * 7463 & 1) != 0 ? -1456376341 : -298708878) {
         case -1456376341:
            throw null;
         case -298708878:
            switch (var0.getAmount() < var0.getMaxStackSize() ? -794575918 : -1888809526) {
               case -794575918:
                  switch (var4.getAmount() >= var4.getMaxStackSize() ? 2050724656 : -1011801555) {
                     case -1011801555:
                        ItemStack var5 = var4.clone();
                        switch (var0.getAmount() + var5.getAmount() > var0.getMaxStackSize() ? 1907943299 : 468659534) {
                           case 468659534:
                              var0.setAmount(var0.getAmount() + var5.getAmount());
                              var2.saveStorageItem(var3, null);
                              return;
                           case 1907943299:
                              var5.setAmount(var5.getAmount() - (var0.getMaxStackSize() - var0.getAmount()));
                              var0.setAmount(var0.getMaxStackSize());
                              var2.saveStorageItem(var3, var5);
                              switch (1089889410) {
                                 case 1089889410:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2050724656:
                        var1.put(var3, var4);
                        switch (1161143549) {
                           case 1161143549:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1888809526:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_71(ItemStack var0) {
      switch ((3796 * 3797 & 1) != 0 ? 815817308 : -416056835) {
         case -416056835:
            return ((switch (var0.getAmount() < var0.getMaxStackSize() ? -1017170018 : -1934196370) {
               case -1934196370 -> -70765327 + 70765327;
               case -1017170018 -> {
                  yield -5409276 + 5409277;
                  switch (1401689848) {
                     case 1401689848:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 815817308:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_72(List var0, Integer var1) {
      switch ((3069 * 3070 & 1) != 0 ? 197030445 : -1065506756) {
         case -1065506756:
            return ((switch (!var0.contains(var1) ? 452358913 : -899802945) {
               case -899802945 -> (181827512 ^ -181827512) + ((181827512 & -181827512) << 1);
               case 452358913 -> {
                  yield 1615075538 ^ 1615075539;
                  switch (-1348519672) {
                     case -1348519672:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 197030445:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_73(ItemStack var0, Menu var1, Clan var2, Integer var3, ItemStack var4) {
      switch ((3862 * 3863 & 1) != 0 ? -1114888147 : -95997655) {
         case -1114888147:
            throw null;
         case -95997655:
            switch (var0.getAmount() >= (174569774 ^ -174569773) + ((174569774 & -174569773) << 1) ? -1602100992 : -945355882) {
               case -1602100992:
                  switch (var4.getAmount() + var0.getAmount() > var4.getMaxStackSize() ? -601099614 : -282800697) {
                     case -601099614:
                        ItemStack var6 = _jvm_bridge_170(_jvm_bridge_169(new ItemBuilder(var4.clone()), var4.getMaxStackSize()));
                        var1.getInventory().setItem(var3, var6);
                        var2.saveStorageItem(var3, var6);
                        var0.setAmount(var0.getAmount() - var4.getMaxStackSize() + var4.getAmount());
                        switch (-1940346968) {
                           case -1940346968:
                              return;
                           default:
                              throw null;
                        }
                     case -282800697:
                        ItemStack var5 = _jvm_bridge_172(_jvm_bridge_171(new ItemBuilder(var4), var4.getAmount() + var0.getAmount()));
                        var1.getInventory().setItem(var3, var5);
                        var0.setAmount(1569836356 ^ 1569836356);
                        var2.saveStorageItem(var3, var5);
                        break;
                     default:
                        throw null;
                  }
               case -945355882:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_74(Menu var0, Integer var1) {
      switch ((9129 * 9130 & 1) != 0 ? -700059051 : -161111370) {
         case -700059051:
            throw null;
         case -161111370:
            return ((switch (var0.getInventory().getItem(var1) == null ? 628915538 : 2068276268) {
               case 628915538 -> {
                  yield -34755918 + 34755919;
                  switch (1384611771) {
                     case 1384611771:
                     default:
                        throw null;
                  }
               }
               case 2068276268 -> -872054199 ^ -872054199;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static boolean _native_api_75(Entry var0) {
      switch ((4217 * 4218 & 1) != 0 ? 801698173 : -532114652) {
         case -532114652:
            return ((switch (((ItemStack)var0.getValue()).getAmount() < ((ItemStack)var0.getValue()).getMaxStackSize() ? 1810875878 : -831362484) {
               case -831362484 -> (148820477 ^ -148820477) + ((148820477 & -148820477) << 1);
               case 1810875878 -> {
                  yield (232785894 ^ -232785893) + ((232785894 & -232785893) << 1);
                  switch (1808100551) {
                     case 1808100551:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 801698173:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_76(List var0, Entry var1) {
      switch ((159 * 160 & 1) != 0 ? 390728847 : 191743352) {
         case 191743352:
            return var0.contains(var1.getKey());
         case 390728847:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_77(ItemStack var0) {
      switch ((7645 * 7646 & 1) != 0 ? 208844374 : -455423181) {
         case -455423181:
            return var0.getMaxStackSize() - var0.getAmount();
         case 208844374:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_78(InventoryCloseEvent var1) {
      switch ((9545 * 9546 & 1) != 0 ? -486279242 : -989464633) {
         case -989464633:
            Bukkit.getScheduler().runTaskLater(this.plugin, _jvm_bridge_173(var1), 1L);
            return;
         case -486279242:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_79(InventoryCloseEvent var0) {
      switch ((3598 * 3599 & 1) != 0 ? 149525832 : -478831955) {
         case -478831955:
            ((Player)var0.getPlayer()).updateInventory();
            return;
         case 149525832:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_80(Clan var1) {
      switch ((6068 * 6069 & 1) != 0 ? -926187920 : -2129518385) {
         case -2129518385:
            int var2 = Math.min(this.freeSlots.size(), _jvm_bridge_174(Fun.I, var1));
            ArrayList var3 = new ArrayList(var2);
            int var4 = -164828391 + 164828391;

            while (true) {
               switch (var4 < var2 ? 744190527 : 1764013024) {
                  case 744190527:
                     var3.add(this.freeSlots.get(var4));
                     var4++;
                     switch (1809833169) {
                        case 1809833169:
                           continue;
                        default:
                           throw null;
                     }
                  case 1764013024:
                     return var3;
                  default:
                     throw null;
               }
            }
         case -926187920:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_81(Menu var0) {
      switch ((5337 * 5338 & 1) != 0 ? -309876343 : 741372688) {
         case -309876343:
            throw null;
         case 741372688:
            _jvm_bridge_175(var0);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_82(Integer var1, String var2) {
      switch ((2275 * 2276 & 1) != 0 ? 2133106629 : -150354270) {
         case -150354270:
            switch (!this.itemsMap.containsKey(var2) ? -1213334411 : 232996837) {
               case -1213334411:
                  this.freeSlots.add(var1);
               case 232996837:
                  return;
               default:
                  throw null;
            }
         case 2133106629:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_83(ClanStorageMenu var0) {
      return (var1, var2) -> this._native_api_82(var1, var2);
   }

   private static Runnable _jvm_bridge_84(Menu var0) {
      return () -> _native_api_81(var0);
   }

   private static Supplier _jvm_bridge_85(ClanStorageMenu var0, Clan var1) {
      return () -> this._native_api_80(var1);
   }

   private static Consumer _jvm_bridge_86(ClanStorageMenu var0) {
      return var1 -> this._native_api_78(var1);
   }

   private static Consumer _jvm_bridge_87(ClanStorageMenu var0, Supplier var1, Clan var2, Menu var3) {
      return var4 -> this._native_api_69(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_88(ClanStorageMenu var0, Menu var1, Supplier var2, Clan var3) {
      return var4 -> this._native_api_66(var1, var2, var3, var4);
   }

   private static BiConsumer _jvm_bridge_89(ClanStorageMenu var0, Clan var1, Menu var2) {
      return (var3, var4) -> this._native_api_64(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_90(ClanStorageMenu var0, Pair var1, Clan var2) {
      return var3 -> this._native_api_65(var1, var2, var3);
   }

   private static Predicate _jvm_bridge_91(Menu var0) {
      return var1 -> _native_api_68(var0, var1);
   }

   private static BiConsumer _jvm_bridge_92(Menu var0, List var1, InventoryDragEvent var2, Clan var3) {
      return (var4, var5) -> _native_api_67(var0, var1, var2, var3, var4, var5);
   }

   private static ToIntFunction _jvm_bridge_93() {
      return var0 -> _native_api_77(var0);
   }

   private static Predicate _jvm_bridge_94(List var0) {
      return var1 -> _native_api_76(var0, var1);
   }

   private static Predicate _jvm_bridge_95() {
      return var0 -> _native_api_75(var0);
   }

   private static Function _jvm_bridge_96() {
      return Entry::getKey;
   }

   private static Function _jvm_bridge_97() {
      return Entry::getValue;
   }

   private static Predicate _jvm_bridge_98(Menu var0) {
      return var1 -> _native_api_74(var0, var1);
   }

   private static BiConsumer _jvm_bridge_99(ItemStack var0, Menu var1, Clan var2) {
      return (var3, var4) -> _native_api_73(var0, var1, var2, var3, var4);
   }

   private static Predicate _jvm_bridge_100(List var0) {
      return var1 -> _native_api_72(var0, var1);
   }

   private static Predicate _jvm_bridge_101() {
      return var0 -> _native_api_71(var0);
   }

   private static ToIntFunction _jvm_bridge_102() {
      return ItemStack::getAmount;
   }

   private static BiConsumer _jvm_bridge_103(ItemStack var0, HashMap var1, Clan var2) {
      return (var3, var4) -> _native_api_70(var0, var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_104(InventoryCloseEvent var0) {
      return () -> _native_api_79(var0);
   }

   private static void _native_clinit_105() {
      _c_3fa442 = new String[10];
      _b_e31f78 = new byte[10][];
      _str_chunk_0();
      _sec_5c2fc1();
   }

   private static ClansPlugin _jvm_bridge_106() {
      return ClansPlugin.getInstance();
   }

   private static Runnable _jvm_bridge_107(Menu var0) {
      return _lambda_bridge_29(var0);
   }

   private static ClansPlugin _jvm_bridge_108() {
      return ClansPlugin.getInstance();
   }

   private static MenuManager _jvm_bridge_109(ClansPlugin var0) {
      return var0.getMenuManager();
   }

   private static void _jvm_bridge_110(MenuManagerImpl var0, Menu var1) {
      var0.dispose(var1);
   }

   private static Component _jvm_bridge_111(FunUi var0, Player var1) {
      return var0.storageTitle(var1);
   }

   private static Supplier _jvm_bridge_112(ClanStorageMenu var0, Clan var1) {
      return _lambda_bridge_30(var0, var1);
   }

   private static Consumer _jvm_bridge_113(ClanStorageMenu var0) {
      return _lambda_bridge_31(var0);
   }

   private static Consumer _jvm_bridge_114(ClanStorageMenu var0, Supplier var1, Clan var2, Menu var3) {
      return _lambda_bridge_32(var0, var1, var2, var3);
   }

   private static Consumer _jvm_bridge_115(ClanStorageMenu var0, Menu var1, Supplier var2, Clan var3) {
      return _lambda_bridge_33(var0, var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_116(ClanStorageMenu var0, Clan var1, Menu var2) {
      return _lambda_bridge_34(var0, var1, var2);
   }

   private static void _jvm_bridge_117(ClanStorageMenu var0, Menu var1, Clan var2) {
      var0.applyLayout(var1, var2);
   }

   private static void _jvm_bridge_118(ClanStorageMenu var0, Menu var1, Clan var2) {
      var0.applyLayout(var1, var2);
   }

   private static int _jvm_bridge_119(Fun var0, Clan var1) {
      return var0.storageOpen(var1);
   }

   private static ItemStack _jvm_bridge_120(FunUi var0) {
      return var0.storageRent();
   }

   private static ItemStack _jvm_bridge_121(FunUi var0) {
      return var0.storageLocked();
   }

   private static void _jvm_bridge_122(Menu var0) {
      SharedClanMenuTheme.refresh(var0);
   }

   private static Object _jvm_bridge_123(Pair var0) {
      return var0.getFirst();
   }

   private static ItemStack _jvm_bridge_124(FunUi var0) {
      return var0.storageBack();
   }

   private static ItemStack _jvm_bridge_125(FunUi var0) {
      return var0.storageFiller();
   }

   private static Consumer _jvm_bridge_126(ClanStorageMenu var0, Pair var1, Clan var2) {
      return _lambda_bridge_35(var0, var1, var2);
   }

   private static Object _jvm_bridge_127(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_128(ClanStorageMenu.Action var0) {
      return var0.ordinal();
   }

   private static Menu _jvm_bridge_129(ClanMenuManager var0, Clan var1, boolean var2, Player var3) {
      return var0.createMainMenu(var1, var2, var3);
   }

   private static boolean _jvm_bridge_130(ClanStorageMenu var0, ItemStack var1) {
      return var0.isBanned(var1);
   }

   private static Predicate _jvm_bridge_131(Menu var0) {
      return _lambda_bridge_36(var0);
   }

   private static String _jvm_bridge_132(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_133(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static BiConsumer _jvm_bridge_134(Menu var0, List var1, InventoryDragEvent var2, Clan var3) {
      return _lambda_bridge_37(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_135(ClanStorageMenu var0, ItemStack var1) {
      return var0.isBanned(var1);
   }

   private static ItemStack _jvm_bridge_136(ClanStorageMenu var0, InventoryClickEvent var1) {
      return var0.hotbarItem(var1);
   }

   private static boolean _jvm_bridge_137(ClanStorageMenu var0, ItemStack var1) {
      return var0.isBanned(var1);
   }

   private static ItemStack _jvm_bridge_138(ClanStorageMenu var0, InventoryClickEvent var1) {
      return var0.offHandItem(var1);
   }

   private static boolean _jvm_bridge_139(ClanStorageMenu var0, ItemStack var1) {
      return var0.isBanned(var1);
   }

   private static boolean _jvm_bridge_140(ClanStorageMenu var0, ItemStack var1) {
      return var0.isBanned(var1);
   }

   private static Map _jvm_bridge_141(ClanStorageMenu var0, Inventory var1, ItemStack var2) {
      return var0.allSimilar(var1, var2);
   }

   private static ToIntFunction _jvm_bridge_142() {
      return _lambda_bridge_38();
   }

   private static Map _jvm_bridge_143(ClanStorageMenu var0, Inventory var1, ItemStack var2) {
      return var0.allSimilar(var1, var2);
   }

   private static Predicate _jvm_bridge_144(List var0) {
      return _lambda_bridge_39(var0);
   }

   private static Predicate _jvm_bridge_145() {
      return _lambda_bridge_40();
   }

   private static Function _jvm_bridge_146() {
      return _lambda_bridge_41();
   }

   private static Function _jvm_bridge_147() {
      return _lambda_bridge_42();
   }

   private static Predicate _jvm_bridge_148(Menu var0) {
      return _lambda_bridge_43(var0);
   }

   private static BiConsumer _jvm_bridge_149(ItemStack var0, Menu var1, Clan var2) {
      return _lambda_bridge_44(var0, var1, var2);
   }

   private static Map _jvm_bridge_150(ClanStorageMenu var0, Inventory var1, ItemStack var2) {
      return var0.allSimilar(var1, var2);
   }

   private static Predicate _jvm_bridge_151(List var0) {
      return _lambda_bridge_45(var0);
   }

   private static Map _jvm_bridge_152(ClanStorageMenu var0, Inventory var1, ItemStack var2) {
      return var0.allSimilar(var1, var2);
   }

   private static Predicate _jvm_bridge_153() {
      return _lambda_bridge_46();
   }

   private static ToIntFunction _jvm_bridge_154() {
      return _lambda_bridge_47();
   }

   private static BiConsumer _jvm_bridge_155(ItemStack var0, HashMap var1, Clan var2) {
      return _lambda_bridge_48(var0, var1, var2);
   }

   private static void _jvm_bridge_156(FunUi var0, Player var1, Clan var2) {
      var0.openRentConfirm(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_157(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_158(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemBuilder _jvm_bridge_159(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_160(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemBuilder _jvm_bridge_161(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_162(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemBuilder _jvm_bridge_163(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_164(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemBuilder _jvm_bridge_165(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_166(ItemBuilder var0) {
      return var0.build();
   }

   private static String _jvm_bridge_167(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_168(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ItemBuilder _jvm_bridge_169(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_170(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemBuilder _jvm_bridge_171(ItemBuilder var0, int var1) {
      return var0.amount(var1);
   }

   private static ItemStack _jvm_bridge_172(ItemBuilder var0) {
      return var0.build();
   }

   private static Runnable _jvm_bridge_173(InventoryCloseEvent var0) {
      return _lambda_bridge_49(var0);
   }

   private static int _jvm_bridge_174(Fun var0, Clan var1) {
      return var0.storageOpen(var1);
   }

   private static void _jvm_bridge_175(Menu var0) {
      dispose(var0);
   }

   public static enum Action {
      NONE,
      RETURN;

      private static final ClanStorageMenu.Action[] $VALUES = $values();
      private static String[] _c_749f37 = new String[2];
      private static byte[][] _b_efc27c = new byte[2][];

      private static ClanStorageMenu.Action[] $values() {
         return _native_api_14();
      }

      static {
         _str_chunk_0();
      }

      private static ClanStorageMenu.Action[] _f_35a822() {
         return $VALUES;
      }

      private static ClanStorageMenu.Action _f_d98500() {
         return NONE;
      }

      private static ClanStorageMenu.Action _f_2b7b6b() {
         return RETURN;
      }

      private static String _str_4831b0(int var0, int var1) {
         String var2 = _c_749f37[var0];
         switch (var2 != null ? 1422243124 : 220517506) {
            case 220517506:
               byte[] var3 = _b_efc27c[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -95,
                  -73,
                  74,
                  68,
                  29,
                  -83,
                  37,
                  -12,
                  57,
                  -100,
                  107,
                  49,
                  -4,
                  -32,
                  62,
                  116,
                  -128,
                  114,
                  16,
                  5,
                  72,
                  -85,
                  -28,
                  -124,
                  -56,
                  0,
                  -104,
                  -67,
                  -114,
                  -45,
                  -7,
                  46
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -269742522 : -1440760515) {
                     case -1440760515:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_749f37[var0] = var7;
                        return var7;
                     case -269742522:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-531052519) {
                           case -531052519:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1422243124:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_efc27c[0] = new byte[]{125, -123, -39, 69};
         _b_efc27c[1] = new byte[]{-39, 91, -12, -53, 101, 74};
      }

      private static ClanStorageMenu.Action[] _native_api_12() {
         switch ((4003 * 4004 & 1) != 0 ? -1157569149 : -1978556442) {
            case -1978556442:
               return (ClanStorageMenu.Action[])_jvm_bridge_15().clone();
            case -1157569149:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanStorageMenu.Action _native_api_13(String var0) {
         switch ((1074 * 1075 & 1) != 0 ? -384818523 : -1825401041) {
            case -1825401041:
               return Enum.valueOf(ClanStorageMenu.Action.class, var0);
            case -384818523:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanStorageMenu.Action[] _native_api_14() {
         switch ((82 * 83 & 1) != 0 ? 1914928641 : -2126720947) {
            case -2126720947:
               ClanStorageMenu.Action[] var10000 = new ClanStorageMenu.Action[-242856364 + 242856366];
               var10000[-1192777592 ^ -1192777592] = _jvm_bridge_16();
               var10000[-2056472016 ^ -2056472015] = _jvm_bridge_17();
               return var10000;
            case 1914928641:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanStorageMenu.Action[] _jvm_bridge_15() {
         return _f_35a822();
      }

      private static ClanStorageMenu.Action _jvm_bridge_16() {
         return _f_d98500();
      }

      private static ClanStorageMenu.Action _jvm_bridge_17() {
         return _f_2b7b6b();
      }
   }
}
