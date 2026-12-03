package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanLevelMenuConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;

public class ClanLevelMenu {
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
   private Map<String, Pair<ClanLevelMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private Map<Integer, String> clansTopLines;
   private JdbiExecutor executor;
   private List<ClanSetting> settings;
   private List<Integer> freeSlots;
   private Map<Integer, Integer> levelPassPrices;
   private Map<Integer, ItemStack> passedLevelIcons;
   private Map<Integer, ItemStack> notPassedLevelIcons;
   private ClanTradeResourceMenu tradeResourceMenu;
   private ClanLvlBuyAcceptMenu lvlBuyAcceptMenu;
   private ItemBuilder nextPageExist;
   private ItemBuilder nextPageNotExist;
   private ItemBuilder previousPageExist;
   private ItemBuilder previousPageNotExist;
   private static String[] _c_ed78cb;
   private static byte[][] _b_ed85d4;

   public ClanLevelMenu(
      ClanLevelMenuConfig var1, ClanTradeResourceMenu var2, ClanLvlBuyAcceptMenu var3, MenuManager var4, JdbiExecutor var5, Collection<ClanSetting> var6
   ) {
      this.menuManager = var4;
      this.executor = var5;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.clansTopLines = var1.getTopLinesMap();
      this.settings = var6.stream().sorted(Comparator.comparing(_lambda_bridge_26())).collect(Collectors.toList());
      this.freeSlots = new ArrayList<>();
      this.inventoryItemSlotsMap.forEach(_lambda_bridge_27(this));
      this.levelPassPrices = var1.getLevelPassPrices();
      this.passedLevelIcons = var1.getPassedLevelIcons();
      this.notPassedLevelIcons = var1.getNotPassedLevelIcons();
      this.tradeResourceMenu = var2;
      this.lvlBuyAcceptMenu = var3;
      this.nextPageExist = var1.getNextPageExist();
      this.nextPageNotExist = var1.getNextPageNotExist();
      this.previousPageExist = var1.getPreviousPageExist();
      this.previousPageNotExist = var1.getPreviousPageNotExist();
   }

   public void reload(
      ClanLevelMenuConfig var1, ClanTradeResourceMenu var2, ClanLvlBuyAcceptMenu var3, MenuManager var4, JdbiExecutor var5, Collection<ClanSetting> var6
   ) {
      this._native_api_51(var1, var2, var3, var4, var5, var6);
   }

   public Menu create(Clan var1, Supplier<Menu> var2) {
      return this._native_api_52(var1, var2);
   }

   private void refreshPages(Menu var1) {
      this._native_api_53(var1);
   }

   private void fillLevelIcons(Menu var1, Clan var2, Supplier<Menu> var3) {
      this._native_api_54(var1, var2, var3);
   }

   private ItemStack applyLevelIconPlaceholder(ItemStack var1, Clan var2, ClanSetting var3) {
      return this._native_api_55(var1, var2, var3);
   }

   private ItemStack applyPlaceholders(ItemStack var1, Clan var2, Map<Integer, TopEntry> var3) {
      return this._native_api_56(var1, var2, var3);
   }

   private boolean hasNextPage(Menu var1) {
      return this._native_api_57(var1);
   }

   private boolean hasPreviousPage(Menu var1) {
      return this._native_api_58(var1);
   }

   private static Function _lambda_bridge_26() {
      return _jvm_bridge_76();
   }

   private static BiConsumer _lambda_bridge_27(ClanLevelMenu var0) {
      return _jvm_bridge_77(var0);
   }

   private static Function _lambda_bridge_28() {
      return _jvm_bridge_78();
   }

   private static BiConsumer _lambda_bridge_29(ClanLevelMenu var0) {
      return _jvm_bridge_79(var0);
   }

   private static Consumer _lambda_bridge_30() {
      return _jvm_bridge_80();
   }

   private static ExtensionConsumer _lambda_bridge_31(ClanLevelMenu var0, Clan var1, Supplier var2, Menu var3) {
      switch ((5119 * 5120 & 1) != 0 ? -2067304500 : -1051313772) {
         case -2067304500:
            throw null;
         case -1051313772:
            return _jvm_bridge_81(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_32() {
      return _jvm_bridge_82();
   }

   private static BiConsumer _lambda_bridge_33(ClanLevelMenu var0, Menu var1) {
      switch ((1456 * 1457 & 1) != 0 ? -640629244 : 1239657396) {
         case -640629244:
            throw null;
         case 1239657396:
            return _jvm_bridge_83(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_34(Menu var0) {
      return _jvm_bridge_84(var0);
   }

   private static Consumer _lambda_bridge_35(ClanLevelMenu var0, Clan var1, Supplier var2, ClanSetting var3) {
      switch ((6833 * 6834 & 1) != 0 ? -1227242387 : -1783563381) {
         case -1783563381:
            return _jvm_bridge_85(var0, var1, var2, var3);
         case -1227242387:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_36(ClanLevelMenu var0, ClanSetting var1, Clan var2) {
      switch ((967 * 968 & 1) != 0 ? 1472835930 : -1817180446) {
         case -1817180446:
            return _jvm_bridge_86(var0, var1, var2);
         case 1472835930:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_37(Function var0) {
      return _jvm_bridge_87(var0);
   }

   private static BiConsumer _lambda_bridge_38(ClanLevelMenu var0, ArrayList var1) {
      switch ((5674 * 5675 & 1) != 0 ? 1890514644 : 1811925149) {
         case 1811925149:
            return _jvm_bridge_88(var0, var1);
         case 1890514644:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_39(ClanLevelMenu var0, Clan var1, Supplier var2) {
      switch ((4631 * 4632 & 1) != 0 ? 165110672 : 944385412) {
         case 165110672:
            throw null;
         case 944385412:
            return _jvm_bridge_89(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_40() {
      return _jvm_bridge_90();
   }

   private static Consumer _lambda_bridge_41(HashMap var0, ClansDao var1) {
      switch ((5970 * 5971 & 1) != 0 ? -627754087 : -1947632858) {
         case -1947632858:
            return _jvm_bridge_91(var0, var1);
         case -627754087:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_42(ClanLevelMenu var0, Clan var1, HashMap var2, Supplier var3, Menu var4) {
      switch ((5894 * 5895 & 1) != 0 ? -217939487 : -1728247183) {
         case -1728247183:
            return _jvm_bridge_92(var0, var1, var2, var3, var4);
         case -217939487:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_43(ClanLevelMenu var0, Pair var1, Supplier var2, Menu var3, Clan var4) {
      switch ((3987 * 3988 & 1) != 0 ? 121487495 : -2050440270) {
         case -2050440270:
            return _jvm_bridge_93(var0, var1, var2, var3, var4);
         case 121487495:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_44(ClanLevelMenu var0, Clan var1, Supplier var2) {
      switch ((190 * 191 & 1) != 0 ? 924400324 : 2045086290) {
         case 924400324:
            throw null;
         case 2045086290:
            return _jvm_bridge_94(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static void _sec_50913c() {
   }

   static {
      _native_clinit_95();
   }

   private static String _str_7e76e1(int var0, int var1) {
      String var2 = _c_ed78cb[var0];
      switch (var2 != null ? -1070562839 : 1206036800) {
         case -1070562839:
            return var2;
         case 1206036800:
            byte[] var3 = _b_ed85d4[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -126,
               -109,
               46,
               111,
               -56,
               25,
               103,
               124,
               54,
               -124,
               106,
               -66,
               -38,
               -22,
               18,
               -24,
               111,
               73,
               -24,
               84,
               -28,
               60,
               59,
               -46,
               20,
               -95,
               -106,
               9,
               10,
               96,
               -99,
               18
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1942672995 : 954515934) {
                  case -1942672995:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1906256961) {
                        case -1906256961:
                           continue;
                        default:
                           throw null;
                     }
                  case 954515934:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ed78cb[var0] = var7;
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
      _b_ed85d4[0] = new byte[]{-98, 40, -8, 36, -105, -73, -70, 59, 101, 100, -79, -12, -100, 64};
      _b_ed85d4[1] = new byte[]{-48, 96, -35, -74, -126, -18, -64, -91, 100, 98, -120, 105, -108, 17, -31, 33, 115, -67, 14, -115, -76, -37, -50, 7};
      _b_ed85d4[2] = new byte[]{-96, -86, -68, 8, -87, 50, -29, 25, 73};
      _b_ed85d4[3] = new byte[]{53, 127, 82, -2, 48, -8, 24};
      _b_ed85d4[4] = new byte[]{59, 91, 33, 88, 101};
      _b_ed85d4[5] = new byte[]{-11, 75, -1, 62, -65, -64};
   }

   private void _native_api_51(
      ClanLevelMenuConfig var1, ClanTradeResourceMenu var2, ClanLvlBuyAcceptMenu var3, MenuManager var4, JdbiExecutor var5, Collection<ClanSetting> var6
   ) {
      switch ((7273 * 7274 & 1) != 0 ? 1927566326 : -166496055) {
         case -166496055:
            this.menuManager = var4;
            this.executor = var5;
            this.menuTitle = _jvm_bridge_96(var1);
            this.itemsMap = _jvm_bridge_97(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_98(var1);
            this.clansTopLines = _jvm_bridge_99(var1);
            this.settings = var6.stream().sorted(Comparator.comparing(_jvm_bridge_100())).collect(Collectors.toList());
            this.freeSlots = new ArrayList<>();
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_101(this));
            this.levelPassPrices = _jvm_bridge_102(var1);
            this.passedLevelIcons = _jvm_bridge_103(var1);
            this.notPassedLevelIcons = _jvm_bridge_104(var1);
            this.tradeResourceMenu = var2;
            this.lvlBuyAcceptMenu = var3;
            this.nextPageExist = _jvm_bridge_105(var1);
            this.nextPageNotExist = _jvm_bridge_106(var1);
            this.previousPageExist = _jvm_bridge_107(var1);
            this.previousPageNotExist = _jvm_bridge_108(var1);
            return;
         case 1927566326:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_52(Clan var1, Supplier<Menu> var2) {
      switch ((249 * 250 & 1) != 0 ? 1801033573 : 1608223690) {
         case 1608223690:
            Menu var3 = this.menuManager
               .createMenu(
                  this.menuTitle
                     .replace(
                        new String(
                           new char[]{
                              (char)('깓' ^ '깶'),
                              (char)(25946 ^ 25913),
                              (char)('\uddcd' ^ '\udda1'),
                              (char)('褟' ^ '襾'),
                              (char)('\udaa5' ^ '\udacb'),
                              (char)(7933 ^ 7842),
                              (char)('뎿' ^ '돑'),
                              (char)('ꉇ' ^ 'ꈦ'),
                              (char)(14132 ^ 14169),
                              (char)(29840 ^ 29941),
                              (char)('ꀵ' ^ 'ꀐ')
                           }
                        ),
                        var1.getName()
                     ),
                  this.inventoryItemSlotsMap.size()
               );
            var3.removeOnClose(((-413200251 ^ -413200252) != 0));
            var3.onClick(_jvm_bridge_109());
            var3.setData(
               new String(new char[]{(char)(30787 ^ 30771), (char)(29559 ^ 29462), (char)(29314 ^ 29413), (char)(13235 ^ 13270)}), -1132043268 ^ -1132043267
            );
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_110(this, var1, var2, var3)).exceptionally(_jvm_bridge_111());
            _jvm_bridge_112(this, var3, var1, var2);
            return var3;
         case 1801033573:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_53(Menu var1) {
      switch ((1702 * 1703 & 1) != 0 ? -1396547489 : 91111769) {
         case -1396547489:
            throw null;
         case 91111769:
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_113(this, var1));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_54(Menu var1, Clan var2, Supplier<Menu> var3) {
      switch ((3815 * 3816 & 1) != 0 ? -691594023 : 478119270) {
         case -691594023:
            throw null;
         case 478119270:
            this.freeSlots.forEach(_jvm_bridge_114(var1));
            int var4 = (Integer)var1.getData(new String(new char[]{(char)(5039 ^ 5087), (char)('끆' ^ '뀧'), (char)('ꪅ' ^ 'ꫢ'), (char)('\ue2bb' ^ '\ue2de')}));
            int var5 = this.freeSlots.size() * (var4 - (1446473499 ^ 1446473498));
            int var6 = var5 + Math.min(this.settings.size() - var5, this.freeSlots.size());
            int var7 = -160898538 + 160898538;
            int var8 = var5;

            while (true) {
               switch (var8 < var6 ? 1176640608 : 1378107360) {
                  case 1176640608:
                     ClanSetting var9 = this.settings.get(var8);

                     int var10000 = switch (_jvm_bridge_115(var2.getSetting()) >= _jvm_bridge_116(var9) ? 1911841561 : 940406459) {
                        case 940406459 -> 296036654 ^ 296036654;
                        case 1911841561 -> {
                           yield (251918355 ^ -251918354) + ((251918355 & -251918354) << 1);
                           switch (-1539200904) {
                              case -1539200904:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     int var10 = var10000;

                     ItemStack var14 = switch (var10 != 0 ? -416063829 : -1651309594) {
                        case -1651309594 -> (ItemStack)this.notPassedLevelIcons.get(_jvm_bridge_118(var9));
                        case -416063829 -> {
                           yield this.passedLevelIcons.get(_jvm_bridge_117(var9));
                           switch (-572182221) {
                              case -572182221:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     ItemStack var11 = var14;
                     var11 = _jvm_bridge_119(this, var11, var2, var9);
                     MenuItem var12 = this.menuManager.createItem(var11);
                     switch (var10 == 0 ? 2098004506 : -663910842) {
                        case 2098004506:
                           var12.onClick(_jvm_bridge_120(this, var2, var3, var9));
                        case -663910842:
                           var1.setItem(this.freeSlots.get(var7++), var12);
                           var8++;
                           switch (-1668913380) {
                              case -1668913380:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1378107360:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private ItemStack _native_api_55(ItemStack var1, Clan var2, ClanSetting var3) {
      switch ((4236 * 4237 & 1) != 0 ? -101690129 : 2041326860) {
         case -101690129:
            throw null;
         case 2041326860:
            ItemBuilder var4 = new ItemBuilder(var1);
            Function var5 = _jvm_bridge_121(this, var3, var2);
            _jvm_bridge_123(var4, (String)var5.apply(_jvm_bridge_122(var4)));
            _jvm_bridge_126(var4, _jvm_bridge_124(var4).stream().map(_jvm_bridge_125(var5)).collect(Collectors.toList()));
            return _jvm_bridge_127(var4);
         default:
            throw null;
      }
   }

   private ItemStack _native_api_56(ItemStack var1, Clan var2, Map<Integer, TopEntry> var3) {
      switch ((6452 * 6453 & 1) != 0 ? 808076776 : 1306891632) {
         case 808076776:
            throw null;
         case 1306891632:
            ItemBuilder var4 = new ItemBuilder(var1);
            ArrayList var5 = new ArrayList();
            Iterator var6 = _jvm_bridge_128(var4).iterator();

            while (true) {
               switch (var6.hasNext() ? -2062678591 : -1984223031) {
                  case -2062678591:
                     String var7 = (String)var6.next();
                     label37:
                     switch (var7.equals(
                           new String(
                              new char[]{
                                 (char)('뼱' ^ '뼔'),
                                 (char)(4845 ^ 4751),
                                 (char)('벽' ^ '볏'),
                                 (char)('鯟' ^ '鮪'),
                                 (char)('隕' ^ '雽'),
                                 (char)(14347 ^ 14445),
                                 (char)('휪' ^ '흟'),
                                 (char)('짬' ^ '즂'),
                                 (char)('뛕' ^ '뚶'),
                                 (char)(15736 ^ 15636),
                                 (char)(10664 ^ 10697),
                                 (char)(9023 ^ 9041),
                                 (char)('쮼' ^ '쯣'),
                                 (char)(17708 ^ 17752),
                                 (char)(27593 ^ 27558),
                                 (char)(7370 ^ 7354),
                                 (char)(24852 ^ 24881)
                              }
                           )
                        )
                        ? -350407414
                        : 1121288987) {
                        case -350407414:
                           var3.forEach(_jvm_bridge_129(this, var5));
                           switch (573223215) {
                              case 573223215:
                                 break label37;
                              default:
                                 throw null;
                           }
                        case 1121288987:
                           var5.add(var7);
                           break;
                        default:
                           throw null;
                     }

                     switch (-932089861) {
                        case -932089861:
                           continue;
                        default:
                           throw null;
                     }
                  case -1984223031:
                     _jvm_bridge_131(_jvm_bridge_130(var4, var5));
                     return _jvm_bridge_132(var4);
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_57(Menu var1) {
      switch ((6562 * 6563 & 1) != 0 ? -2026643525 : -1777693077) {
         case -2026643525:
            throw null;
         case -1777693077:
            int var2 = (Integer)var1.getData(new String(new char[]{(char)(31748 ^ 31860), (char)(8864 ^ 8897), (char)('ꔾ' ^ 'ꕙ'), (char)('髞' ^ '骻')}));
            int var3 = (int)Math.ceil(Double.valueOf((double)this.settings.size()) / Double.valueOf((double)this.freeSlots.size()));

            return ((switch (var2 < var3 ? 1727572803 : 1013921359) {
               case 1013921359 -> (119256051 ^ -119256051) + ((119256051 & -119256051) << 1);
               case 1727572803 -> {
                  yield -234685161 + 234685162;
                  switch (-1650604913) {
                     case -1650604913:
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

   private boolean _native_api_58(Menu var1) {
      switch ((7457 * 7458 & 1) != 0 ? 385442003 : 2017409452) {
         case 385442003:
            throw null;
         case 2017409452:
            int var2 = (Integer)var1.getData(new String(new char[]{(char)('\ue5d6' ^ '\ue5a6'), (char)('겔' ^ '공'), (char)('ꐈ' ^ 'ꑯ'), (char)('頛' ^ '顾')}));

            return ((switch (var2 > -265341703 + 265341704 ? -58858631 : -1314581776) {
               case -1314581776 -> (155274186 ^ -155274186) + ((155274186 & -155274186) << 1);
               case -58858631 -> {
                  yield -189623093 + 189623094;
                  switch (1967661166) {
                     case 1967661166:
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

   private void _native_api_59(ArrayList var1, Integer var2, TopEntry var3) {
      switch ((4976 * 4977 & 1) != 0 ? 99059728 : 270434150) {
         case 99059728:
            throw null;
         case 270434150:
            switch (var3 != null ? 249438370 : -271122544) {
               case 249438370:
                  Object var4 = Bukkit.getPlayer(_jvm_bridge_133(var3));
                  switch (var4 == null ? -387593008 : 694705491) {
                     case -387593008:
                        var4 = Bukkit.getOfflinePlayer(_jvm_bridge_134(var3));
                     case 694705491:
                        String var5 = Optional.ofNullable(var4.getName())
                           .orElse(
                              new String(
                                 new char[]{
                                    (char)(8488 ^ 8541),
                                    (char)('덵' ^ '댛'),
                                    (char)(26661 ^ 26702),
                                    (char)('낶' ^ '냘'),
                                    (char)(11811 ^ 11852),
                                    (char)(21762 ^ 21877),
                                    (char)(18595 ^ 18637)
                                 }
                              )
                           );
                        var1.add(
                           this.clansTopLines
                              .get(var2)
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)('됄' ^ '됡'),
                                       (char)('텏' ^ '턬'),
                                       (char)(24362 ^ 24390),
                                       (char)(7614 ^ 7647),
                                       (char)('톛' ^ '퇵'),
                                       (char)(9235 ^ 9292),
                                       (char)(20019 ^ 20061),
                                       (char)(18490 ^ 18523),
                                       (char)('\uea72' ^ '\uea1f'),
                                       (char)('턱' ^ '텔'),
                                       (char)(25292 ^ 25321)
                                    }
                                 ),
                                 _jvm_bridge_135(var3)
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)(5605 ^ 5568),
                                       (char)('숖' ^ '쉹'),
                                       (char)(10691 ^ 10676),
                                       (char)('덪' ^ '댄'),
                                       (char)('\ue3d1' ^ '\ue3b4'),
                                       (char)('\udbb3' ^ '\udbc1'),
                                       (char)(30684 ^ 30595),
                                       (char)('韗' ^ '鞹'),
                                       (char)(26979 ^ 26882),
                                       (char)('깡' ^ '긌'),
                                       (char)('ꆛ' ^ 'ꇾ'),
                                       (char)(26726 ^ 26691)
                                    }
                                 ),
                                 var5
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)(21686 ^ 21651),
                                       (char)('\uded8' ^ '\udeac'),
                                       (char)(23851 ^ 23876),
                                       (char)('종' ^ '죱'),
                                       (char)(22970 ^ 23003),
                                       (char)(16562 ^ 16606),
                                       (char)('ꆳ' ^ 'ꇬ'),
                                       (char)(21162 ^ 21199),
                                       (char)('\ueedc' ^ '\ueea4'),
                                       (char)('ꆅ' ^ 'ꇵ'),
                                       (char)('\ue7fd' ^ '\ue7d8')
                                    }
                                 ),
                                 String.valueOf(_jvm_bridge_136(var3))
                              )
                        );
                        break;
                     default:
                        throw null;
                  }
               case -271122544:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_60(Function var0, String var1) {
      switch ((354 * 355 & 1) != 0 ? -1462345851 : -1170578005) {
         case -1462345851:
            throw null;
         case -1170578005:
            return (String)var0.apply(var1);
         default:
            throw null;
      }
   }

   private String _native_api_61(ClanSetting var1, Clan var2, String var3) {
      switch ((1796 * 1797 & 1) != 0 ? -564184473 : 814825266) {
         case -564184473:
            throw null;
         case 814825266:
            return var3.replace(
                  new String(
                     new char[]{
                        (char)(25941 ^ 25968),
                        (char)(16384 ^ 16492),
                        (char)(23269 ^ 23168),
                        (char)('룳' ^ '뢅'),
                        (char)(22103 ^ 22066),
                        (char)('뒷' ^ '듛'),
                        (char)(16615 ^ 16578)
                     }
                  ),
                  String.valueOf(_jvm_bridge_137(var1))
               )
               .replace(
                  new String(
                     new char[]{
                        (char)(29454 ^ 29483),
                        (char)('픤' ^ '핇'),
                        (char)(31853 ^ 31745),
                        (char)('迌' ^ '辭'),
                        (char)('\udb9c' ^ '\udbf2'),
                        (char)(6807 ^ 6856),
                        (char)(30124 ^ 30153),
                        (char)('\ud9b8' ^ '\ud9c0'),
                        (char)('\ue09a' ^ '\ue0ea'),
                        (char)('\udcf3' ^ '\udcd6')
                     }
                  ),
                  String.valueOf(var2.getExp())
               )
               .replace(
                  new String(
                     new char[]{
                        (char)('邕' ^ '邰'),
                        (char)('틐' ^ '튼'),
                        (char)('逢' ^ '遇'),
                        (char)(14960 ^ 14854),
                        (char)(12167 ^ 12258),
                        (char)('뫠' ^ '몌'),
                        (char)('퉓' ^ '툌'),
                        (char)('쇁' ^ '솤'),
                        (char)(18093 ^ 18133),
                        (char)('퇫' ^ '톛'),
                        (char)(17406 ^ 17371)
                     }
                  ),
                  String.valueOf(_jvm_bridge_138(var1))
               )
               .replace(
                  new String(
                     new char[]{
                        (char)('\ud898' ^ '\ud8bd'),
                        (char)(22271 ^ 22159),
                        (char)(19707 ^ 19610),
                        (char)(8783 ^ 8764),
                        (char)(20137 ^ 20186),
                        (char)(31476 ^ 31403),
                        (char)(14607 ^ 14719),
                        (char)(23305 ^ 23419),
                        (char)(27439 ^ 27462),
                        (char)('\ue205' ^ '\ue266'),
                        (char)(24042 ^ 23951),
                        (char)('뢷' ^ '뢒')
                     }
                  ),
                  String.valueOf(this.levelPassPrices.get(_jvm_bridge_139(var1)))
               );
         default:
            throw null;
      }
   }

   private void _native_api_62(Clan var1, Supplier var2, ClanSetting var3, InventoryClickEvent var4) {
      switch ((2380 * 2381 & 1) != 0 ? 554831211 : -1959453579) {
         case -1959453579:
            _jvm_bridge_142(this.lvlBuyAcceptMenu, var1, _jvm_bridge_140(this, var1, var2), this.levelPassPrices.get(_jvm_bridge_141(var3)), var3)
               .open((Player)var4.getWhoClicked());
            return;
         case 554831211:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_63(Clan var1, Supplier var2) {
      switch ((5917 * 5918 & 1) != 0 ? -2096770906 : 2145502034) {
         case -2096770906:
            throw null;
         case 2145502034:
            return _jvm_bridge_143(this, var1, var2);
         default:
            throw null;
      }
   }

   private static void _native_api_64(Menu var0, Integer var1) {
      switch ((2618 * 2619 & 1) != 0 ? 1032839882 : -699706492) {
         case -699706492:
            var0.setItem(var1, null);
            return;
         case 1032839882:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_65(Menu var1, Integer var2, String var3) {
      switch ((7625 * 7626 & 1) != 0 ? -1860395468 : 1396228176) {
         case -1860395468:
            throw null;
         case 1396228176:
            Pair var4 = this.itemsMap.get(var3);
            switch (var4 != null ? -574887948 : 1009130358) {
               case -574887948:
                  ItemStack var5 = _jvm_bridge_145((ItemBuilder)_jvm_bridge_144(var4));
                  switch (var5 == null ? -1976946838 : 2095516143) {
                     case -1976946838:
                        var5 = new ItemStack(Material.AIR);
                     case 2095516143:
                        MenuItem var6 = this.menuManager.createItem(var5, _jvm_bridge_146());
                        switch (_jvm_bridge_147(var4) == ClanLevelMenu.Action.NEXT ? -1035558655 : 658948953) {
                           case -1035558655:
                              ItemBuilder var7 = switch (_jvm_bridge_148(this, var1) ? -162643982 : -1428228) {
                                 case -162643982 -> {
                                    yield this.nextPageExist;
                                    switch (-271525363) {
                                       case -271525363:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case -1428228 -> this.nextPageNotExist;
                                 default -> throw null;
                              };
                              var1.getInventory().setItem(var2, _jvm_bridge_149(var7).clone());
                              switch (_jvm_bridge_150(var7) != null ? -2035078416 : 1442588052) {
                                 case -2035078416:
                                    var6.clickSound(_jvm_bridge_151(var7));
                                 case 1442588052:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 658948953:
                              switch (_jvm_bridge_152(var4) == ClanLevelMenu.Action.BACK ? 38974999 : -376326733) {
                                 case -376326733:
                                    return;
                                 case 38974999:
                                    ItemBuilder var8 = switch (_jvm_bridge_153(this, var1) ? -551654049 : 2144646744) {
                                       case -551654049 -> {
                                          yield this.previousPageExist;
                                          switch (-528243804) {
                                             case -528243804:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 2144646744 -> this.previousPageNotExist;
                                       default -> throw null;
                                    };
                                    var1.getInventory().setItem(var2, _jvm_bridge_154(var8).clone());
                                    switch (_jvm_bridge_155(var8) != null ? -281978534 : -1477803262) {
                                       case -1477803262:
                                          return;
                                       case -281978534:
                                          var6.clickSound(_jvm_bridge_156(var8));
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
               case 1009130358:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_66(InventoryClickEvent var0) {
   }

   private static Void _native_api_67(Throwable var0) {
      switch ((3618 * 3619 & 1) != 0 ? -1019479532 : 1510638835) {
         case -1019479532:
            throw null;
         case 1510638835:
            _jvm_bridge_158(_jvm_bridge_157())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('쭚' ^ '콤'),
                        (char)('\ue8e3' ^ '\uecab'),
                        (char)('읷' ^ '썏'),
                        (char)(23202 ^ 24211),
                        (char)('馗' ^ '鶭'),
                        (char)(7005 ^ 8045),
                        (char)(22420 ^ 22452),
                        (char)(5363 ^ 4303),
                        (char)('谸' ^ '蠍'),
                        (char)('ꉀ' ^ '꙽'),
                        (char)('먞' ^ '빐'),
                        (char)('뫒' ^ '뫲'),
                        (char)('颼' ^ '鲆'),
                        (char)('\ue77b' ^ '\ue340'),
                        (char)(17379 ^ 18387),
                        (char)(26535 ^ 25498),
                        (char)(22421 ^ 21413)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_68(Clan var1, Supplier var2, Menu var3, ClansDao var4) {
      switch ((5672 * 5673 & 1) != 0 ? 691326019 : -607660036) {
         case -607660036:
            HashMap var5 = new HashMap();
            this.clansTopLines.keySet().forEach(_jvm_bridge_159(var5, var4));
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_160(this, var1, var5, var2, var3));
            return;
         case 691326019:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_69(Clan var1, HashMap var2, Supplier var3, Menu var4, Integer var5, String var6) {
      switch ((619 * 620 & 1) != 0 ? 1555973826 : -192806598) {
         case -192806598:
            Pair var7 = this.itemsMap.get(var6);
            switch (var7 != null ? 1456333937 : -1553916882) {
               case 1456333937:
                  Sound var8 = _jvm_bridge_162((ItemBuilder)_jvm_bridge_161(var7));
                  ItemStack var9 = _jvm_bridge_164((ItemBuilder)_jvm_bridge_163(var7));
                  switch (var9 == null ? -286400294 : -612468599) {
                     case -286400294:
                        var9 = new ItemStack(Material.AIR);
                     case -612468599:
                        var9 = _jvm_bridge_165(this, var9, var1, var2);
                        MenuItem var10 = this.menuManager.createItem(var9, _jvm_bridge_166(this, var7, var3, var4, var1));
                        switch (var8 != null ? -323060942 : -1522330466) {
                           case -323060942:
                              var10.clickSound(var8);
                           case -1522330466:
                              var4.setItem(var5, var10);
                              _jvm_bridge_167(this, var4);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1553916882:
                  return;
               default:
                  throw null;
            }
         case 1555973826:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_70(Pair var1, Supplier var2, Menu var3, Clan var4, InventoryClickEvent var5) {
      switch ((1422 * 1423 & 1) != 0 ? -38866282 : 1350475421) {
         case -38866282:
            throw null;
         case 1350475421:
            label52:
            switch (_jvm_bridge_169((ClanLevelMenu.Action)_jvm_bridge_168(var1))) {
               case 1:
                  switch (var2 != null ? 1017229864 : -62001477) {
                     case -62001477:
                        break label52;
                     case 1017229864:
                        ((Menu)var2.get()).open((Player)var5.getWhoClicked());
                        switch (-565715559) {
                           case -565715559:
                              break label52;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2:
                  int var6 = (int)Math.ceil(Double.valueOf((double)this.settings.size()) / Double.valueOf((double)this.freeSlots.size()));
                  int var7 = (Integer)var3.getData(
                     new String(new char[]{(char)(27401 ^ 27513), (char)(31506 ^ 31603), (char)(16282 ^ 16381), (char)(27853 ^ 27816)})
                  );
                  switch (var7 >= var6 ? -1849586721 : 973981962) {
                     case -1849586721:
                        return;
                     case 973981962:
                        var3.setData(
                           new String(new char[]{(char)(30032 ^ 29984), (char)('\ud91c' ^ '\ud97d'), (char)('\ude1d' ^ '\ude7a'), (char)(22687 ^ 22778)}),
                           var7 + (399214924 ^ 399214925)
                        );
                        _jvm_bridge_170(this, var3, var4, var2);
                        switch (-199934358) {
                           case -199934358:
                              break label52;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 3:
                  int var8 = (Integer)var3.getData(
                     new String(new char[]{(char)('訖' ^ '試'), (char)('\ueadb' ^ '\ueaba'), (char)(19054 ^ 18953), (char)('饮' ^ '餋')})
                  );
                  switch (var8 == (154594501 ^ -154594500) + ((154594501 & -154594500) << 1) ? -1705034959 : 1450834359) {
                     case -1705034959:
                        return;
                     case 1450834359:
                        var3.setData(
                           new String(new char[]{(char)('訞' ^ '詮'), (char)(28364 ^ 28333), (char)('\udbff' ^ '\udb98'), (char)('酓' ^ '鄶')}),
                           var8 - (-237126658 + 237126659)
                        );
                        _jvm_bridge_171(this, var3, var4, var2);
                        switch (-2052655697) {
                           case -2052655697:
                              break label52;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 4:
                  _jvm_bridge_173(this.tradeResourceMenu, var4, _jvm_bridge_172(this, var4, var2)).open((Player)var5.getWhoClicked());
            }

            _jvm_bridge_174(this, var3);
            return;
         default:
            throw null;
      }
   }

   private Menu _native_api_71(Clan var1, Supplier var2) {
      switch ((4896 * 4897 & 1) != 0 ? -457374388 : 113012932) {
         case -457374388:
            throw null;
         case 113012932:
            return _jvm_bridge_175(this, var1, var2);
         default:
            throw null;
      }
   }

   private static void _native_api_72(HashMap var0, ClansDao var1, Integer var2) {
      switch ((2586 * 2587 & 1) != 0 ? -570760158 : 1132526671) {
         case -570760158:
            throw null;
         case 1132526671:
            var0.put(var2, var1.getTop(var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_73(InventoryClickEvent var0) {
      switch ((3662 * 3663 & 1) != 0 ? 1100662453 : -1816770326) {
         case -1816770326:
            var0.setCancelled((((258725500 ^ -258725499) + ((258725500 & -258725499) << 1)) != 0));
            return;
         case 1100662453:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_74(Integer var1, String var2) {
      switch ((5945 * 5946 & 1) != 0 ? -76606011 : 1490599558) {
         case -76606011:
            throw null;
         case 1490599558:
            switch (!this.itemsMap.containsKey(var2) ? -831671146 : -969318396) {
               case -831671146:
                  this.freeSlots.add(var1);
               case -969318396:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_75(Integer var1, String var2) {
      switch ((9546 * 9547 & 1) != 0 ? 917671584 : 1842793944) {
         case 917671584:
            throw null;
         case 1842793944:
            switch (!this.itemsMap.containsKey(var2) ? 492696185 : -1473626015) {
               case 492696185:
                  this.freeSlots.add(var1);
               case -1473626015:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_76() {
      return ClanSetting::lvl;
   }

   private static BiConsumer _jvm_bridge_77(ClanLevelMenu var0) {
      return (var1, var2) -> this._native_api_75(var1, var2);
   }

   private static Function _jvm_bridge_78() {
      return ClanSetting::lvl;
   }

   private static BiConsumer _jvm_bridge_79(ClanLevelMenu var0) {
      return (var1, var2) -> this._native_api_74(var1, var2);
   }

   private static Consumer _jvm_bridge_80() {
      return var0 -> _native_api_73(var0);
   }

   private static ExtensionConsumer _jvm_bridge_81(ClanLevelMenu var0, Clan var1, Supplier var2, Menu var3) {
      return var4 -> this._native_api_68(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_82() {
      return var0 -> _native_api_67(var0);
   }

   private static BiConsumer _jvm_bridge_83(ClanLevelMenu var0, Menu var1) {
      return (var2, var3) -> this._native_api_65(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_84(Menu var0) {
      return var1 -> _native_api_64(var0, var1);
   }

   private static Consumer _jvm_bridge_85(ClanLevelMenu var0, Clan var1, Supplier var2, ClanSetting var3) {
      return var4 -> this._native_api_62(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_86(ClanLevelMenu var0, ClanSetting var1, Clan var2) {
      return var3 -> this._native_api_61(var1, var2, var3);
   }

   private static Function _jvm_bridge_87(Function var0) {
      return var1 -> _native_api_60(var0, var1);
   }

   private static BiConsumer _jvm_bridge_88(ClanLevelMenu var0, ArrayList var1) {
      return (var2, var3) -> this._native_api_59(var1, var2, var3);
   }

   private static Supplier _jvm_bridge_89(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return () -> this._native_api_63(var1, var2);
   }

   private static Consumer _jvm_bridge_90() {
      return var0 -> _native_api_66(var0);
   }

   private static Consumer _jvm_bridge_91(HashMap var0, ClansDao var1) {
      return var2 -> _native_api_72(var0, var1, var2);
   }

   private static BiConsumer _jvm_bridge_92(ClanLevelMenu var0, Clan var1, HashMap var2, Supplier var3, Menu var4) {
      return (var5, var6) -> this._native_api_69(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_93(ClanLevelMenu var0, Pair var1, Supplier var2, Menu var3, Clan var4) {
      return var5 -> this._native_api_70(var1, var2, var3, var4, var5);
   }

   private static Supplier _jvm_bridge_94(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return () -> this._native_api_71(var1, var2);
   }

   private static void _native_clinit_95() {
      _c_ed78cb = new String[6];
      _b_ed85d4 = new byte[6][];
      _str_chunk_0();
      _sec_50913c();
   }

   private static String _jvm_bridge_96(ClanLevelMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_97(ClanLevelMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_98(ClanLevelMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static Map _jvm_bridge_99(ClanLevelMenuConfig var0) {
      return var0.getTopLinesMap();
   }

   private static Function _jvm_bridge_100() {
      return _lambda_bridge_28();
   }

   private static BiConsumer _jvm_bridge_101(ClanLevelMenu var0) {
      return _lambda_bridge_29(var0);
   }

   private static Map _jvm_bridge_102(ClanLevelMenuConfig var0) {
      return var0.getLevelPassPrices();
   }

   private static Map _jvm_bridge_103(ClanLevelMenuConfig var0) {
      return var0.getPassedLevelIcons();
   }

   private static Map _jvm_bridge_104(ClanLevelMenuConfig var0) {
      return var0.getNotPassedLevelIcons();
   }

   private static ItemBuilder _jvm_bridge_105(ClanLevelMenuConfig var0) {
      return var0.getNextPageExist();
   }

   private static ItemBuilder _jvm_bridge_106(ClanLevelMenuConfig var0) {
      return var0.getNextPageNotExist();
   }

   private static ItemBuilder _jvm_bridge_107(ClanLevelMenuConfig var0) {
      return var0.getPreviousPageExist();
   }

   private static ItemBuilder _jvm_bridge_108(ClanLevelMenuConfig var0) {
      return var0.getPreviousPageNotExist();
   }

   private static Consumer _jvm_bridge_109() {
      return _lambda_bridge_30();
   }

   private static ExtensionConsumer _jvm_bridge_110(ClanLevelMenu var0, Clan var1, Supplier var2, Menu var3) {
      return _lambda_bridge_31(var0, var1, var2, var3);
   }

   private static Function _jvm_bridge_111() {
      return _lambda_bridge_32();
   }

   private static void _jvm_bridge_112(ClanLevelMenu var0, Menu var1, Clan var2, Supplier var3) {
      var0.fillLevelIcons(var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_113(ClanLevelMenu var0, Menu var1) {
      return _lambda_bridge_33(var0, var1);
   }

   private static Consumer _jvm_bridge_114(Menu var0) {
      return _lambda_bridge_34(var0);
   }

   private static int _jvm_bridge_115(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_116(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_117(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_118(ClanSetting var0) {
      return var0.lvl();
   }

   private static ItemStack _jvm_bridge_119(ClanLevelMenu var0, ItemStack var1, Clan var2, ClanSetting var3) {
      return var0.applyLevelIconPlaceholder(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_120(ClanLevelMenu var0, Clan var1, Supplier var2, ClanSetting var3) {
      return _lambda_bridge_35(var0, var1, var2, var3);
   }

   private static Function _jvm_bridge_121(ClanLevelMenu var0, ClanSetting var1, Clan var2) {
      return _lambda_bridge_36(var0, var1, var2);
   }

   private static String _jvm_bridge_122(ItemBuilder var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_123(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static List _jvm_bridge_124(ItemBuilder var0) {
      return var0.lore();
   }

   private static Function _jvm_bridge_125(Function var0) {
      return _lambda_bridge_37(var0);
   }

   private static ItemBuilder _jvm_bridge_126(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemStack _jvm_bridge_127(ItemBuilder var0) {
      return var0.build();
   }

   private static List _jvm_bridge_128(ItemBuilder var0) {
      return var0.lore();
   }

   private static BiConsumer _jvm_bridge_129(ClanLevelMenu var0, ArrayList var1) {
      return _lambda_bridge_38(var0, var1);
   }

   private static ItemBuilder _jvm_bridge_130(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_131(ItemBuilder var0) {
      return var0.hideFlags();
   }

   private static ItemStack _jvm_bridge_132(ItemBuilder var0) {
      return var0.build();
   }

   private static String _jvm_bridge_133(TopEntry var0) {
      return var0.ownerId();
   }

   private static String _jvm_bridge_134(TopEntry var0) {
      return var0.ownerId();
   }

   private static String _jvm_bridge_135(TopEntry var0) {
      return var0.clanName();
   }

   private static int _jvm_bridge_136(TopEntry var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_137(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_138(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_139(ClanSetting var0) {
      return var0.lvl();
   }

   private static Supplier _jvm_bridge_140(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return _lambda_bridge_39(var0, var1, var2);
   }

   private static int _jvm_bridge_141(ClanSetting var0) {
      return var0.lvl();
   }

   private static Menu _jvm_bridge_142(ClanLvlBuyAcceptMenu var0, Clan var1, Supplier var2, int var3, ClanSetting var4) {
      return var0.create(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_143(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static Object _jvm_bridge_144(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_145(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_146() {
      return _lambda_bridge_40();
   }

   private static Object _jvm_bridge_147(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_148(ClanLevelMenu var0, Menu var1) {
      return var0.hasNextPage(var1);
   }

   private static ItemStack _jvm_bridge_149(ItemBuilder var0) {
      return var0.build();
   }

   private static Sound _jvm_bridge_150(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_151(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_152(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_153(ClanLevelMenu var0, Menu var1) {
      return var0.hasPreviousPage(var1);
   }

   private static ItemStack _jvm_bridge_154(ItemBuilder var0) {
      return var0.build();
   }

   private static Sound _jvm_bridge_155(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_156(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static ClansPlugin _jvm_bridge_157() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_158(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static Consumer _jvm_bridge_159(HashMap var0, ClansDao var1) {
      return _lambda_bridge_41(var0, var1);
   }

   private static BiConsumer _jvm_bridge_160(ClanLevelMenu var0, Clan var1, HashMap var2, Supplier var3, Menu var4) {
      return _lambda_bridge_42(var0, var1, var2, var3, var4);
   }

   private static Object _jvm_bridge_161(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_162(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_163(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_164(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemStack _jvm_bridge_165(ClanLevelMenu var0, ItemStack var1, Clan var2, Map var3) {
      return var0.applyPlaceholders(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_166(ClanLevelMenu var0, Pair var1, Supplier var2, Menu var3, Clan var4) {
      return _lambda_bridge_43(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_167(ClanLevelMenu var0, Menu var1) {
      var0.refreshPages(var1);
   }

   private static Object _jvm_bridge_168(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_169(ClanLevelMenu.Action var0) {
      return var0.ordinal();
   }

   private static void _jvm_bridge_170(ClanLevelMenu var0, Menu var1, Clan var2, Supplier var3) {
      var0.fillLevelIcons(var1, var2, var3);
   }

   private static void _jvm_bridge_171(ClanLevelMenu var0, Menu var1, Clan var2, Supplier var3) {
      var0.fillLevelIcons(var1, var2, var3);
   }

   private static Supplier _jvm_bridge_172(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return _lambda_bridge_44(var0, var1, var2);
   }

   private static Menu _jvm_bridge_173(ClanTradeResourceMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static void _jvm_bridge_174(ClanLevelMenu var0, Menu var1) {
      var0.refreshPages(var1);
   }

   private static Menu _jvm_bridge_175(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   public static enum Action {
      NONE,
      RETURN,
      NEXT,
      BACK,
      OPEN_INVEST_ITEMS_MENU;

      private static final ClanLevelMenu.Action[] $VALUES = $values();
      private static String[] _c_304f4e = new String[5];
      private static byte[][] _b_64f35b = new byte[5][];

      private static ClanLevelMenu.Action[] $values() {
         return _native_api_17();
      }

      static {
         _str_chunk_0();
      }

      private static ClanLevelMenu.Action[] _f_33ae6a() {
         return $VALUES;
      }

      private static ClanLevelMenu.Action _f_bdaf58() {
         return NONE;
      }

      private static ClanLevelMenu.Action _f_a4971f() {
         return RETURN;
      }

      private static ClanLevelMenu.Action _f_bdd7af() {
         return NEXT;
      }

      private static ClanLevelMenu.Action _f_259758() {
         return BACK;
      }

      private static ClanLevelMenu.Action _f_b801fe() {
         return OPEN_INVEST_ITEMS_MENU;
      }

      private static String _str_43db7c(int var0, int var1) {
         String var2 = _c_304f4e[var0];
         switch (var2 != null ? 825838729 : -8646143) {
            case -8646143:
               byte[] var3 = _b_64f35b[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  10,
                  -34,
                  113,
                  -70,
                  24,
                  -14,
                  -31,
                  -95,
                  -68,
                  67,
                  9,
                  118,
                  46,
                  125,
                  118,
                  -57,
                  -20,
                  117,
                  41,
                  -16,
                  44,
                  126,
                  -24,
                  -124,
                  -119,
                  17,
                  48,
                  85,
                  104,
                  106,
                  -94,
                  123
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1527195987 : -503517983) {
                     case -503517983:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_304f4e[var0] = var7;
                        return var7;
                     case 1527195987:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1263921920) {
                           case -1263921920:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 825838729:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_64f35b[0] = new byte[]{27, 54, 119, -96};
         _b_64f35b[1] = new byte[]{93, -114, -91, 46, 79, -87};
         _b_64f35b[2] = new byte[]{-24, -33, 14, -115};
         _b_64f35b[3] = new byte[]{104, 8, -35, 116};
         _b_64f35b[4] = new byte[]{93, -113, -94, -45, 95, -70, 57, -48, -31, 17, -53, 14, 127, 40, -91, -83, -89, 43, -14, -110, 122, 42};
      }

      private static ClanLevelMenu.Action[] _native_api_15() {
         switch ((9627 * 9628 & 1) != 0 ? 743518843 : -1262949012) {
            case -1262949012:
               return (ClanLevelMenu.Action[])_jvm_bridge_18().clone();
            case 743518843:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanLevelMenu.Action _native_api_16(String var0) {
         switch ((1939 * 1940 & 1) != 0 ? 1389888627 : 484826448) {
            case 484826448:
               return Enum.valueOf(ClanLevelMenu.Action.class, var0);
            case 1389888627:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanLevelMenu.Action[] _native_api_17() {
         switch ((6280 * 6281 & 1) != 0 ? 481725277 : 388891631) {
            case 388891631:
               ClanLevelMenu.Action[] var10000 = new ClanLevelMenu.Action[-38261761 + 38261766];
               var10000[-128189799 + 128189799] = _jvm_bridge_19();
               var10000[(239051485 ^ -239051484) + ((239051485 & -239051484) << 1)] = _jvm_bridge_20();
               var10000[-17325726 + 17325728] = _jvm_bridge_21();
               var10000[(145761367 ^ -145761364) + ((145761367 & -145761364) << 1)] = _jvm_bridge_22();
               var10000[(86601265 ^ -86601261) + ((86601265 & -86601261) << 1)] = _jvm_bridge_23();
               return var10000;
            case 481725277:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanLevelMenu.Action[] _jvm_bridge_18() {
         return _f_33ae6a();
      }

      private static ClanLevelMenu.Action _jvm_bridge_19() {
         return _f_bdaf58();
      }

      private static ClanLevelMenu.Action _jvm_bridge_20() {
         return _f_a4971f();
      }

      private static ClanLevelMenu.Action _jvm_bridge_21() {
         return _f_bdd7af();
      }

      private static ClanLevelMenu.Action _jvm_bridge_22() {
         return _f_259758();
      }

      private static ClanLevelMenu.Action _jvm_bridge_23() {
         return _f_b801fe();
      }
   }
}
