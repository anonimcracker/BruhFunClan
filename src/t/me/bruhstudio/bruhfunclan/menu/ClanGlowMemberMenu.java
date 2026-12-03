package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanGlowMemberMenuConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.theme.ThemedMenuContent;

public class ClanGlowMemberMenu {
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
   private Map<String, Pair<ClanGlowMemberMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private List<Color> colors;
   private ItemBuilder switcherEnabled;
   private ItemBuilder switcherDisabled;
   private List<Integer> freeSlots;
   private String colorIconNameBase;
   private List<String> colorIconLoreBase;
   private String colorIconNameSelected;
   private List<String> colorIconLoreSelected;
   private GlowUpdater glowUpdater;
   private String playerHeadName;
   private List<String> playerHeadLore;
   private ItemBuilder nextPageExist;
   private ItemBuilder nextPageNotExist;
   private ItemBuilder previousPageExist;
   private ItemBuilder previousPageNotExist;
   private JdbiExecutor executor;
   private LangConfig lang;
   private static String[] _c_59a58e;
   private static byte[][] _b_b80ba;

   public ClanGlowMemberMenu(ClanGlowMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, GlowUpdater var4, JdbiExecutor var5, LangConfig var6) {
      this.menuManager = var2;
      this.playerManager = var3;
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
      this.glowUpdater = var4;
      this.playerHeadName = var1.getPlayerHeadName();
      this.playerHeadLore = var1.getPlayerHeadLore();
      this.nextPageExist = var1.getNextPageExist();
      this.nextPageNotExist = var1.getNextPageNotExist();
      this.previousPageExist = var1.getPreviousPageExist();
      this.previousPageNotExist = var1.getPreviousPageNotExist();
      this.executor = var5;
      this.lang = var6;
      this.freeSlots = new ArrayList<>();
      this.inventoryItemSlotsMap.forEach(_lambda_bridge_30(this));
      Collections.sort(this.freeSlots);
   }

   public void reload(ClanGlowMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, GlowUpdater var4, JdbiExecutor var5, LangConfig var6) {
      this._native_api_56(var1, var2, var3, var4, var5, var6);
   }

   public Menu create(Clan var1, String var2, Supplier<Menu> var3) {
      return this._native_api_57(var1, var2, var3);
   }

   private void onMain(Runnable var1) {
      this._native_api_58(var1);
   }

   private void refreshPages(Menu var1) {
      this._native_api_59(var1);
   }

   private Color wrapColor(String var1) {
      return this._native_api_60(var1);
   }

   private void fillColorIcons(Menu var1, Clan var2, OfflinePlayer var3) {
      this._native_api_61(var1, var2, var3);
   }

   private void draw(Menu var1, Clan var2, OfflinePlayer var3, Color var4, boolean var5, int var6) {
      this._native_api_62(var1, var2, var3, var4, var5, var6);
   }

   private boolean hasNextPage(Menu var1) {
      return this._native_api_63(var1);
   }

   private boolean hasPreviousPage(Menu var1) {
      return this._native_api_64(var1);
   }

   private static BiConsumer _lambda_bridge_30(ClanGlowMemberMenu var0) {
      return _jvm_bridge_85(var0);
   }

   private static BiConsumer _lambda_bridge_31(ClanGlowMemberMenu var0) {
      return _jvm_bridge_86(var0);
   }

   private static Consumer _lambda_bridge_32() {
      return _jvm_bridge_87();
   }

   private static BiConsumer _lambda_bridge_33(ClanGlowMemberMenu var0, Supplier var1, Clan var2, String var3, OfflinePlayer var4, Menu var5) {
      switch ((426 * 427 & 1) != 0 ? -867739727 : -1215190101) {
         case -1215190101:
            return _jvm_bridge_88(var0, var1, var2, var3, var4, var5);
         case -867739727:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_34(ClanGlowMemberMenu var0, Menu var1) {
      switch ((431 * 432 & 1) != 0 ? -477183382 : -550376061) {
         case -550376061:
            return _jvm_bridge_89(var0, var1);
         case -477183382:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_35() {
      return _jvm_bridge_90();
   }

   private static ExtensionCallback _lambda_bridge_36(ClanGlowMemberMenu var0, OfflinePlayer var1) {
      switch ((8553 * 8554 & 1) != 0 ? -366336259 : 429195191) {
         case -366336259:
            throw null;
         case 429195191:
            return _jvm_bridge_91(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_37(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, int var4) {
      switch ((6011 * 6012 & 1) != 0 ? 169147418 : -2049781605) {
         case -2049781605:
            return _jvm_bridge_92(var0, var1, var2, var3, var4);
         case 169147418:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_38(Menu var0) {
      return _jvm_bridge_93(var0);
   }

   private static BiConsumer _lambda_bridge_39(ClanGlowMemberMenu var0, boolean var1, Menu var2, Color var3) {
      switch ((205 * 206 & 1) != 0 ? 609266880 : 1177404567) {
         case 609266880:
            throw null;
         case 1177404567:
            return _jvm_bridge_94(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_40(ClanGlowMemberMenu var0, Color var1, Color var2, Clan var3, OfflinePlayer var4, Menu var5) {
      switch ((2051 * 2052 & 1) != 0 ? 2046199353 : 1858081339) {
         case 1858081339:
            return _jvm_bridge_95(var0, var1, var2, var3, var4, var5);
         case 2046199353:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_41(OfflinePlayer var0, Color var1) {
      switch ((2161 * 2162 & 1) != 0 ? 1196231892 : 1570859569) {
         case 1196231892:
            throw null;
         case 1570859569:
            return _jvm_bridge_96(var0, var1);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_42(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((1962 * 1963 & 1) != 0 ? 1547422277 : 1156151428) {
         case 1156151428:
            return _jvm_bridge_97(var0, var1, var2, var3);
         case 1547422277:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_43(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((645 * 646 & 1) != 0 ? -74440475 : 2012527537) {
         case -74440475:
            throw null;
         case 2012527537:
            return _jvm_bridge_98(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_44(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, ClanGlowMemberMenu.MemberState var4, int var5) {
      switch ((6190 * 6191 & 1) != 0 ? 2117038299 : 1683920138) {
         case 1683920138:
            return _jvm_bridge_99(var0, var1, var2, var3, var4, var5);
         case 2117038299:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_45() {
      return _jvm_bridge_100();
   }

   private static Consumer _lambda_bridge_46(
      ClanGlowMemberMenu var0, ClanGlowMemberMenu.Action var1, Supplier var2, Clan var3, String var4, OfflinePlayer var5, Menu var6
   ) {
      switch ((915 * 916 & 1) != 0 ? 618497394 : 1912356594) {
         case 618497394:
            throw null;
         case 1912356594:
            return _jvm_bridge_101(var0, var1, var2, var3, var4, var5, var6);
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_47(ClanGlowMemberMenu.Action var0, String var1) {
      switch ((9222 * 9223 & 1) != 0 ? -923499447 : 388483592) {
         case -923499447:
            throw null;
         case 388483592:
            return _jvm_bridge_102(var0, var1);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_48(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((4253 * 4254 & 1) != 0 ? -527992970 : -29248413) {
         case -527992970:
            throw null;
         case -29248413:
            return _jvm_bridge_103(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_49(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((6253 * 6254 & 1) != 0 ? 122121631 : 1491653575) {
         case 122121631:
            throw null;
         case 1491653575:
            return _jvm_bridge_104(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static void _sec_6ce585() {
   }

   static {
      _native_clinit_105();
   }

   private static String _str_563fcf(int var0, int var1) {
      String var2 = _c_59a58e[var0];
      switch (var2 != null ? 777580685 : 953962007) {
         case 777580685:
            return var2;
         case 953962007:
            byte[] var3 = _b_b80ba[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               104,
               43,
               -96,
               -37,
               65,
               -99,
               57,
               74,
               19,
               95,
               -51,
               -125,
               24,
               118,
               37,
               7,
               104,
               -54,
               95,
               -58,
               40,
               -50,
               53,
               -80,
               88,
               -78,
               -107,
               114,
               108,
               -126,
               -121,
               68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1604318545 : -1759663151) {
                  case -1759663151:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_59a58e[var0] = var7;
                     return var7;
                  case -1604318545:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1629038771) {
                        case 1629038771:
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
      _b_b80ba[0] = new byte[]{86, 68, 59, -85, 110, -73, -82, 35, 60, 53, 64};
      _b_b80ba[1] = new byte[]{-105, 59, 6, 47, -12, -120, -124, -84, -26, 80};
      _b_b80ba[2] = new byte[]{67, -125, 86, -97};
      _b_b80ba[3] = new byte[]{63, 18, -106, 107, 92, -70, 5, -5, 74, 121, -3, 43, 70};
      _b_b80ba[4] = new byte[]{-38, 73, -29, -37, -80, -22, 113, 70, -18, 102, -125, -126, -16, 5};
      _b_b80ba[5] = new byte[]{62, 69, 56, -72, 15, -9, -11, 41, 69, 36, 68, -18, 82, 16, -67, 116, 112, -93, -46, -91, 124, -76, -85, -33};
      _b_b80ba[6] = new byte[]{-70, 39, 97, 6, -48, -125, -18, -107, -100};
      _b_b80ba[7] = new byte[]{87, -123, -66, -16, 49, 62, 36};
      _b_b80ba[8] = new byte[]{-87, 105, -123, 86, -108};
      _b_b80ba[9] = new byte[]{55, -23, -39, 33, 30, 94};
   }

   private void _native_api_56(ClanGlowMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, GlowUpdater var4, JdbiExecutor var5, LangConfig var6) {
      switch ((9114 * 9115 & 1) != 0 ? 1798492694 : -1774546612) {
         case -1774546612:
            this.menuManager = var2;
            this.playerManager = var3;
            this.menuTitle = _jvm_bridge_106(var1);
            this.itemsMap = _jvm_bridge_107(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_108(var1);
            this.colors = _jvm_bridge_109(var1);
            this.switcherDisabled = _jvm_bridge_110(var1);
            this.switcherEnabled = _jvm_bridge_111(var1);
            this.colorIconNameBase = _jvm_bridge_112(var1);
            this.colorIconLoreBase = _jvm_bridge_113(var1);
            this.colorIconNameSelected = _jvm_bridge_114(var1);
            this.colorIconLoreSelected = _jvm_bridge_115(var1);
            this.glowUpdater = var4;
            this.playerHeadName = _jvm_bridge_116(var1);
            this.playerHeadLore = _jvm_bridge_117(var1);
            this.nextPageExist = _jvm_bridge_118(var1);
            this.nextPageNotExist = _jvm_bridge_119(var1);
            this.previousPageExist = _jvm_bridge_120(var1);
            this.previousPageNotExist = _jvm_bridge_121(var1);
            this.executor = var5;
            this.lang = var6;
            this.freeSlots = new ArrayList<>();
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_122(this));
            Collections.sort(this.freeSlots);
            return;
         case 1798492694:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_57(Clan var1, String var2, Supplier<Menu> var3) {
      switch ((1938 * 1939 & 1) != 0 ? 1498194441 : 52408254) {
         case 52408254:
            OfflinePlayer var4 = Bukkit.getOfflinePlayer(var2);
            Menu var5 = _jvm_bridge_123(
               this.menuManager,
               new String(
                  new char[]{
                     (char)('숹' ^ '쉞'),
                     (char)('苞' ^ '芲'),
                     (char)(19197 ^ 19090),
                     (char)('ꦎ' ^ '꧹'),
                     (char)(8698 ^ 8663),
                     (char)(12262 ^ 12171),
                     (char)(27168 ^ 27205),
                     (char)(31255 ^ 31354),
                     (char)(28817 ^ 28915),
                     (char)('阍' ^ '陨'),
                     (char)(10705 ^ 10659)
                  }
               ),
               var2,
               this.menuTitle
                  .replace(
                     new String(
                        new char[]{
                           (char)('꿗' ^ '꿲'),
                           (char)(5738 ^ 5641),
                           (char)(18941 ^ 18833),
                           (char)(24763 ^ 24794),
                           (char)('鰶' ^ '鱘'),
                           (char)('艎' ^ '舑'),
                           (char)('죐' ^ '좾'),
                           (char)(27419 ^ 27514),
                           (char)(6377 ^ 6276),
                           (char)('휚' ^ '흿'),
                           (char)(14780 ^ 14745)
                        }
                     ),
                     var1.getName()
                  )
                  .replace(
                     new String(
                        new char[]{
                           (char)('넆' ^ '넣'),
                           (char)(8107 ^ 8155),
                           (char)('\ue164' ^ '\ue108'),
                           (char)('銭' ^ '鋌'),
                           (char)('\ue9ad' ^ '\ue9d4'),
                           (char)(5750 ^ 5651),
                           (char)('ꆹ' ^ 'ꇋ'),
                           (char)(29001 ^ 28950),
                           (char)(31522 ^ 31564),
                           (char)(5447 ^ 5414),
                           (char)(22768 ^ 22685),
                           (char)(29605 ^ 29632),
                           (char)('딻' ^ '딞')
                        }
                     ),
                     var2
                  ),
               this.inventoryItemSlotsMap.size()
            );
            var5.setData(_str_563fcf(0, 503187274), Boolean.valueOf(((-1127178979 ^ -1127178980) != 0)));
            var5.setData(_str_563fcf(1, -2083947368), Boolean.valueOf((((74960790 ^ -74960789) + ((74960790 & -74960789) << 1)) != 0)));
            var5.removeOnClose(((-1657840155 ^ -1657840156) != 0));
            var5.onClick(_jvm_bridge_124());
            var5.setData(_str_563fcf(2, 563202395), (245868666 ^ -245868665) + ((245868666 & -245868665) << 1));
            var5.setData(_str_563fcf(3, -950446800), (46879134 ^ -46879134) + ((46879134 & -46879134) << 1));
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_125(this, var3, var1, var2, var4, var5));
            _jvm_bridge_126(this, var5, var1, var4);
            return var5;
         case 1498194441:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_58(Runnable var1) {
      switch ((6132 * 6133 & 1) != 0 ? 1800391336 : 495236793) {
         case 495236793:
            switch (Bukkit.isPrimaryThread() ? -1636279829 : 1732605880) {
               case -1636279829:
                  var1.run();
                  switch (1088435999) {
                     case 1088435999:
                        return;
                     default:
                        throw null;
                  }
               case 1732605880:
                  Bukkit.getScheduler().runTask(_jvm_bridge_127(), var1);
                  return;
               default:
                  throw null;
            }
         case 1800391336:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_59(Menu var1) {
      switch ((4480 * 4481 & 1) != 0 ? -2054639215 : -1150063070) {
         case -2054639215:
            throw null;
         case -1150063070:
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_128(this, var1));
            return;
         default:
            throw null;
      }
   }

   private Color _native_api_60(String var1) {
      switch ((7086 * 7087 & 1) != 0 ? -1116906064 : 1333290664) {
         case -1116906064:
            throw null;
         case 1333290664:
            return switch (var1 == null ? 313047820 : 514357029) {
               case 313047820 -> {
                  yield null;
                  switch (148796758) {
                     case 148796758:
                     default:
                        throw null;
                  }
               }
               case 514357029 -> (Color)Optional.of(var1).map(_jvm_bridge_129()).get();
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_61(Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((4519 * 4520 & 1) != 0 ? -518294881 : -1583116906) {
         case -1583116906:
            int var4 = (Integer)var1.getData(
                  new String(
                     new char[]{
                        (char)(7669 ^ 7570),
                        (char)('躌' ^ '軠'),
                        (char)('隗' ^ '雸'),
                        (char)('閡' ^ '闖'),
                        (char)(25782 ^ 25755),
                        (char)('쀣' ^ '쁑'),
                        (char)(18586 ^ 18687),
                        (char)('ꙓ' ^ '꘥'),
                        (char)('酊' ^ '鄣'),
                        (char)(21637 ^ 21750),
                        (char)(7948 ^ 8037),
                        (char)('\udbea' ^ '\udb85'),
                        (char)('蹚' ^ '踴')
                     }
                  )
               )
               + (228450157 ^ -228450156)
               + ((228450157 & -228450156) << 1);
            var1.setData(
               new String(
                  new char[]{
                     (char)('鷅' ^ '鶢'),
                     (char)(21119 ^ 21011),
                     (char)(12872 ^ 12839),
                     (char)('\ue3ec' ^ '\ue39b'),
                     (char)('칅' ^ '침'),
                     (char)('ꏹ' ^ 'ꎋ'),
                     (char)(21313 ^ 21284),
                     (char)(6200 ^ 6222),
                     (char)('쑆' ^ '쐯'),
                     (char)(26138 ^ 26217),
                     (char)('쌞' ^ '썷'),
                     (char)(10074 ^ 10037),
                     (char)(14589 ^ 14483)
                  }
               ),
               var4
            );
            ClanPlayer var5 = this.playerManager.getPlayer(var3.getName());
            switch (var3.isOnline() ? 857367122 : 1853940013) {
               case 857367122:
                  switch (var5 != null ? -1459456965 : 1074583271) {
                     case -1459456965:
                        _jvm_bridge_130(this, var1, var2, var3, var5.getColor(), var5.isGlow(), var4);
                        switch (2094206471) {
                           case 2094206471:
                              return;
                           default:
                              throw null;
                        }
                     case 1074583271:
                        break;
                     default:
                        throw null;
                  }
               case 1853940013:
                  this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_131(this, var3)).thenAccept(_jvm_bridge_132(this, var1, var2, var3, var4));
                  return;
               default:
                  throw null;
            }
         case -518294881:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_62(Menu var1, Clan var2, OfflinePlayer var3, Color var4, boolean var5, int var6) {
      switch ((8976 * 8977 & 1) != 0 ? -49316474 : 2078618475) {
         case -49316474:
            throw null;
         case 2078618475:
            switch (!var2.isDeleted() ? 230949049 : -954911621) {
               case -954911621:
                  return;
               case 230949049:
                  switch (Integer.valueOf(var6)
                        .equals(
                           var1.getData(
                              new String(
                                 new char[]{
                                    (char)('萷' ^ '葐'),
                                    (char)('ꄀ' ^ 'ꅬ'),
                                    (char)('螄' ^ '蟫'),
                                    (char)('\udd81' ^ '\uddf6'),
                                    (char)('뇄' ^ '뇩'),
                                    (char)(28898 ^ 28816),
                                    (char)('谎' ^ '豫'),
                                    (char)('툞' ^ '퉨'),
                                    (char)(8566 ^ 8479),
                                    (char)(18697 ^ 18810),
                                    (char)('헶' ^ '햟'),
                                    (char)('횬' ^ '훃'),
                                    (char)(14599 ^ 14697)
                                 }
                              )
                           )
                        )
                     ? 1439616492
                     : 1468219356) {
                     case 1439616492:
                        switch (var1.getData(
                                 new String(
                                    new char[]{
                                       (char)(25172 ^ 25120),
                                       (char)('ꢫ' ^ 'ꣃ'),
                                       (char)('걂' ^ '갧'),
                                       (char)('\ue22a' ^ '\ue247'),
                                       (char)(29857 ^ 29892),
                                       (char)('\ud9a3' ^ '\ud98e'),
                                       (char)(26350 ^ 26264),
                                       (char)('\ue369' ^ '\ue300'),
                                       (char)(31916 ^ 31945),
                                       (char)('튴' ^ '틃'),
                                       (char)('鮽' ^ '鯘'),
                                       (char)('랻' ^ '량')
                                    }
                                 )
                              )
                              != null
                           ? -1865253469
                           : 1213942768) {
                           case -1865253469:
                              switch (!var1.getInventory().getViewers().isEmpty() ? 1154722727 : -1717377774) {
                                 case -1717377774:
                                    return;
                                 case 1154722727:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1213942768:
                              this.freeSlots.forEach(_jvm_bridge_133(var1));
                              this.inventoryItemSlotsMap.forEach(_jvm_bridge_134(this, var5, var1, var4));
                              Color var7 = var4;
                              int var8 = this.freeSlots.size() * ((Integer)var1.getData(_str_563fcf(2, 563202395)) - (-125164526 + 125164527));
                              int var9 = Math.min(this.colors.size(), var8 + this.freeSlots.size());
                              int var10 = var8;

                              while (true) {
                                 switch (var10 < var9 ? 1090594481 : 502963110) {
                                    case 502963110:
                                       return;
                                    case 1090594481:
                                       Color var11 = this.colors.get(var10);
                                       boolean var12 = var11.equals(var7);

                                       String var10002 = switch (var12 ? 1998460756 : 456690849) {
                                          case 456690849 -> this.colorIconNameBase;
                                          case 1998460756 -> {
                                             yield this.colorIconNameSelected;
                                             switch (-348838428) {
                                                case -348838428:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> throw null;
                                       };

                                       List var10003 = switch (var12 ? -1502454082 : 1805880578) {
                                          case -1502454082 -> {
                                             yield this.colorIconLoreSelected;
                                             switch (1756882022) {
                                                case 1756882022:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case 1805880578 -> this.colorIconLoreBase;
                                          default -> throw null;
                                       };

                                       ItemStack var13 = _jvm_bridge_135(var11, var12, var10002, var10003);
                                       MenuItem var14 = this.menuManager.createItem(var13, _jvm_bridge_136(this, var11, var4, var2, var3, var1));
                                       var1.setItem(this.freeSlots.get(var10 - var8), var14);
                                       var10++;
                                       switch (1845644637) {
                                          case 1845644637:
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
                     case 1468219356:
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

   private boolean _native_api_63(Menu var1) {
      switch ((5667 * 5668 & 1) != 0 ? 554895008 : 1175321131) {
         case 554895008:
            throw null;
         case 1175321131:
            int var2 = (Integer)var1.getData(new String(new char[]{(char)('퐣' ^ '푓'), (char)(25986 ^ 26083), (char)('\uec8a' ^ '\ueced'), (char)('頡' ^ '顄')}));
            int var3 = (int)Math.ceil(Double.valueOf((double)this.colors.size()) / Double.valueOf((double)this.freeSlots.size()));

            return ((switch (var2 < var3 ? 687102657 : -1658865069) {
               case -1658865069 -> 1849079066 ^ 1849079066;
               case 687102657 -> {
                  yield 1028008495 ^ 1028008494;
                  switch (1021372412) {
                     case 1021372412:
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

   private boolean _native_api_64(Menu var1) {
      switch ((829 * 830 & 1) != 0 ? -1618190704 : -1216864252) {
         case -1618190704:
            throw null;
         case -1216864252:
            int var2 = (Integer)var1.getData(new String(new char[]{(char)('꒩' ^ 'ꓙ'), (char)('폍' ^ '펬'), (char)(16275 ^ 16372), (char)(15639 ^ 15730)}));

            return ((switch (var2 > (-1085921539 ^ -1085921540) ? 2039700765 : 1217172652) {
               case 1217172652 -> -2053903121 ^ -2053903121;
               case 2039700765 -> {
                  yield (49731388 ^ -49731387) + ((49731388 & -49731387) << 1);
                  switch (-249225042) {
                     case -249225042:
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

   private void _native_api_65(Color var1, Color var2, Clan var3, OfflinePlayer var4, Menu var5, InventoryClickEvent var6) {
      switch ((7376 * 7377 & 1) != 0 ? -1598653725 : -1924115715) {
         case -1924115715:
            switch (!var1.equals(var2) ? -233683522 : -1600610447) {
               case -1600610447:
                  return;
               case -233683522:
                  switch (_jvm_bridge_137((Player)var6.getWhoClicked(), var3, this.playerManager, var4.getName()) ? 774055532 : 1251922871) {
                     case 774055532:
                        ClanPlayer var7 = this.playerManager.getPlayer(var4.getName());
                        switch (var4.isOnline() ? 571875050 : 1145009249) {
                           case 571875050:
                              switch (var7 != null ? -379307596 : -1391374753) {
                                 case -1391374753:
                                    break;
                                 case -379307596:
                                    var7.setColor(var1);
                                    _jvm_bridge_138(this.glowUpdater, var4.getPlayer(), var3);
                                    _jvm_bridge_139(this, var5, var3, var4);
                                    switch (1305696838) {
                                       case 1305696838:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1145009249:
                              this.executor
                                 .useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_140(var4, var1))
                                 .thenRun(_jvm_bridge_141(this, var5, var3, var4));
                              return;
                           default:
                              throw null;
                        }
                     case 1251922871:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -1598653725:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_66(Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((4236 * 4237 & 1) != 0 ? -625313895 : 518334710) {
         case -625313895:
            throw null;
         case 518334710:
            _jvm_bridge_143(this, _jvm_bridge_142(this, var1, var2, var3));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_67(Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((7836 * 7837 & 1) != 0 ? -1695851421 : 398246713) {
         case -1695851421:
            throw null;
         case 398246713:
            _jvm_bridge_144(this, var1, var2, var3);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_68(OfflinePlayer var0, Color var1, ClansDao var2) {
      switch ((4741 * 4742 & 1) != 0 ? 1044650854 : 203978463) {
         case 203978463:
            String var10001 = var0.getName();
            int var10002 = var1.getRed();
            int var5 = var1.getBlue();
            int var4 = var1.getGreen();
            int var3 = var10002;
            var2.updatePlayerColor(var10001, var3 + new String(new char[]{(char)(18668 ^ 18636)}) + var4 + new String(new char[]{(char)(6387 ^ 6355)}) + var5);
            return;
         case 1044650854:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_69(boolean var1, Menu var2, Color var3, Integer var4, String var5) {
      switch ((1621 * 1622 & 1) != 0 ? -624788878 : 552695461) {
         case -624788878:
            throw null;
         case 552695461:
            Pair var6 = this.itemsMap.get(var5);
            switch (var6 != null ? 790012862 : -54415452) {
               case 790012862:
                  switch (_jvm_bridge_145(var6) == ClanGlowMemberMenu.Action.TOGGLE_STATE ? -783423035 : -708755333) {
                     case -783423035:
                        ItemStack var8 = _jvm_bridge_146(switch (var1 ? -1825642650 : -1143346153) {
                           case -1825642650 -> {
                              yield this.switcherEnabled;
                              switch (-134105946) {
                                 case -134105946:
                                 default:
                                    throw null;
                              }
                           }
                           case -1143346153 -> this.switcherDisabled;
                           default -> throw null;
                        }).clone();
                        var2.getItem(var4).item(var8);
                        _jvm_bridge_147(var2, var4, var8);
                        switch (791310324) {
                           case 791310324:
                              return;
                           default:
                              throw null;
                        }
                     case -708755333:
                        switch (_jvm_bridge_148(var6) == ClanGlowMemberMenu.Action.DROP_COLOR ? 282659191 : -948303753) {
                           case -948303753:
                              return;
                           case 282659191:
                              ItemStack var7 = switch (var3 == null ? -2040065953 : 1912744452) {
                                 case -2040065953 -> {
                                    yield new ItemStack(Material.AIR);
                                    switch (893773582) {
                                       case 893773582:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1912744452 -> _jvm_bridge_150((ItemBuilder)_jvm_bridge_149(var6)).clone();
                                 default -> throw null;
                              };
                              var2.getItem(var4).item(var7);
                              _jvm_bridge_151(var2, var4, var7);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -54415452:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_70(Menu var0, Integer var1) {
      switch ((3515 * 3516 & 1) != 0 ? 2074049396 : -1931744244) {
         case -1931744244:
            var0.setItem(var1, null);
            return;
         case 2074049396:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_71(Menu var1, Clan var2, OfflinePlayer var3, int var4, ClanGlowMemberMenu.MemberState var5) {
      switch ((9176 * 9177 & 1) != 0 ? -913111835 : -447999893) {
         case -913111835:
            throw null;
         case -447999893:
            _jvm_bridge_153(this, _jvm_bridge_152(this, var1, var2, var3, var5, var4));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_72(Menu var1, Clan var2, OfflinePlayer var3, ClanGlowMemberMenu.MemberState var4, int var5) {
      switch ((8344 * 8345 & 1) != 0 ? 749526315 : -2091042533) {
         case -2091042533:
            _jvm_bridge_156(this, var1, var2, var3, _jvm_bridge_154(var4), _jvm_bridge_155(var4), var5);
            return;
         case 749526315:
            throw null;
         default:
            throw null;
      }
   }

   private ClanGlowMemberMenu.MemberState _native_api_73(OfflinePlayer var1, ClansDao var2) {
      switch ((2094 * 2095 & 1) != 0 ? -693284344 : 1859415309) {
         case -693284344:
            throw null;
         case 1859415309:
            return new ClanGlowMemberMenu.MemberState(_jvm_bridge_157(this, var2.getColor(var1.getName())), var2.isGlow(var1.getName()));
         default:
            throw null;
      }
   }

   private static Color _native_api_74(String var0) {
      switch ((1383 * 1384 & 1) != 0 ? -1308404037 : 907058645) {
         case -1308404037:
            throw null;
         case 907058645:
            String[] var1 = var0.split(new String(new char[]{(char)(32449 ^ 32481)}));
            int var2 = Integer.valueOf(var1[(18942513 ^ -18942513) + ((18942513 & -18942513) << 1)]);
            int var3 = Integer.valueOf(var1[1824371250 ^ 1824371251]);
            int var4 = Integer.valueOf(var1[-96306276 + 96306278]);
            return Color.fromRGB(var2, var3, var4);
         default:
            throw null;
      }
   }

   private void _native_api_75(Menu var1, Integer var2, String var3) {
      switch ((9622 * 9623 & 1) != 0 ? 1490660032 : -1620843077) {
         case -1620843077:
            Pair var4 = this.itemsMap.get(var3);
            switch (var4 != null ? -1401288329 : -470962450) {
               case -1401288329:
                  ItemStack var5 = _jvm_bridge_159((ItemBuilder)_jvm_bridge_158(var4));
                  switch (var5 == null ? 491091448 : -1691904774) {
                     case 491091448:
                        var5 = new ItemStack(Material.AIR);
                     case -1691904774:
                        new CompletableFuture();
                        MenuItem var6 = this.menuManager.createItem(var5, _jvm_bridge_160());
                        switch (_jvm_bridge_161(var4) == ClanGlowMemberMenu.Action.NEXT ? -1381301936 : -1999537582) {
                           case -1381301936:
                              ItemBuilder var7 = switch (_jvm_bridge_162(this, var1) ? 673378805 : 1771607907) {
                                 case 673378805 -> {
                                    yield this.nextPageExist;
                                    switch (2003613472) {
                                       case 2003613472:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1771607907 -> this.nextPageNotExist;
                                 default -> throw null;
                              };
                              _jvm_bridge_164(var1, var2, _jvm_bridge_163(var7).clone());
                              switch (_jvm_bridge_165(var7) != null ? -1924957586 : 94152840) {
                                 case -1924957586:
                                    var6.clickSound(_jvm_bridge_166(var7));
                                 case 94152840:
                                    break;
                                 default:
                                    throw null;
                              }
                           case -1999537582:
                              switch (_jvm_bridge_167(var4) == ClanGlowMemberMenu.Action.BACK ? 659673446 : 603711990) {
                                 case 603711990:
                                    return;
                                 case 659673446:
                                    ItemBuilder var8 = switch (_jvm_bridge_168(this, var1) ? -856356842 : -1543079725) {
                                       case -1543079725 -> this.previousPageNotExist;
                                       case -856356842 -> {
                                          yield this.previousPageExist;
                                          switch (-620379360) {
                                             case -620379360:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };
                                    _jvm_bridge_170(var1, var2, _jvm_bridge_169(var8).clone());
                                    switch (_jvm_bridge_171(var8) != null ? -203563553 : -56434042) {
                                       case -203563553:
                                          var6.clickSound(_jvm_bridge_172(var8));
                                          return;
                                       case -56434042:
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
               case -470962450:
                  return;
               default:
                  throw null;
            }
         case 1490660032:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_76(InventoryClickEvent var0) {
   }

   private void _native_api_77(Supplier var1, Clan var2, String var3, OfflinePlayer var4, Menu var5, Integer var6, String var7) {
      switch ((1348 * 1349 & 1) != 0 ? -995046032 : -188217794) {
         case -995046032:
            throw null;
         case -188217794:
            Pair var8 = this.itemsMap.get(var7);
            switch (var8 != null ? 974138406 : 949370306) {
               case 949370306:
                  break;
               case 974138406:
                  ClanGlowMemberMenu.Action var9 = (ClanGlowMemberMenu.Action)_jvm_bridge_173(var8);
                  ItemStack var10 = _jvm_bridge_175((ItemBuilder)_jvm_bridge_174(var8));

                  MenuItem var11;
                  var11 = this.menuManager.createItem(switch (var10 == null ? 840185541 : -920523831) {
                     case -920523831 -> var10;
                     case 840185541 -> {
                        yield new ItemStack(Material.AIR);
                        switch (-1639582349) {
                           case -1639582349:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }, _jvm_bridge_176(this, var9, var1, var2, var3, var4, var5));
                  label61:
                  switch (var9 == ClanGlowMemberMenu.Action.RETURN ? 312579339 : 48929961) {
                     case 312579339:
                        switch (_jvm_bridge_178((ItemBuilder)_jvm_bridge_177(var8)) != null ? 657605806 : 567205034) {
                           case 567205034:
                              break;
                           case 657605806:
                              var11.clickSound(_jvm_bridge_180((ItemBuilder)_jvm_bridge_179(var8)));
                              switch (1276359439) {
                                 case 1276359439:
                                    break label61;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 48929961:
                        var11.clickSound(null);
                        break;
                     default:
                        throw null;
                  }

                  var5.setItem(var6, var11);
                  break;
               default:
                  throw null;
            }

            return;
         default:
            throw null;
      }
   }

   private void _native_api_78(ClanGlowMemberMenu.Action var1, Supplier var2, Clan var3, String var4, OfflinePlayer var5, Menu var6, InventoryClickEvent var7) {
      switch ((8270 * 8271 & 1) != 0 ? 1113811312 : -787960625) {
         case -787960625:
            Player var8 = (Player)var7.getWhoClicked();
            switch (var1 == ClanGlowMemberMenu.Action.RETURN ? 1692968020 : 1333040868) {
               case 1333040868:
                  switch (var1 != ClanGlowMemberMenu.Action.TOGGLE_STATE ? -1175994387 : 554336976) {
                     case -1175994387:
                        switch (var1 == ClanGlowMemberMenu.Action.DROP_COLOR ? 878636932 : 1640605113) {
                           case 878636932:
                              break;
                           case 1640605113:
                              return;
                           default:
                              throw null;
                        }
                     case 554336976:
                        switch (_jvm_bridge_181(var8, var3, this.playerManager, var4) ? 1489960057 : 1514233779) {
                           case 1489960057:
                              ClanPlayer var9 = this.playerManager.getPlayer(var4);
                              switch (var5.isOnline() ? -579302020 : 2034227241) {
                                 case -579302020:
                                    switch (var9 != null ? 1780957664 : -321175932) {
                                       case -321175932:
                                          break;
                                       case 1780957664:
                                          label77:
                                          switch (var1 == ClanGlowMemberMenu.Action.TOGGLE_STATE ? 1616165050 : -413755916) {
                                             case -413755916:
                                                var9.setColor(null);
                                                break;
                                             case 1616165050:
                                                var9.setGlow(((switch (!var9.isGlow() ? 2017859459 : 372594213) {
                                                   case 372594213 -> 501210751 ^ 501210751;
                                                   case 2017859459 -> {
                                                      yield -78540660 + 78540661;
                                                      switch (-1842892581) {
                                                         case -1842892581:
                                                         default:
                                                            throw null;
                                                      }
                                                   }
                                                   default -> throw null;
                                                }) != 0));
                                                switch (-1754778043) {
                                                   case -1754778043:
                                                      break label77;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }

                                          _jvm_bridge_182(this.glowUpdater, var5.getPlayer(), var3);
                                          _jvm_bridge_183(this, var6, var3, var5);
                                          switch (-1784892898) {
                                             case -1784892898:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 2034227241:
                                    this.executor
                                       .useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_184(var1, var4))
                                       .thenRun(_jvm_bridge_185(this, var6, var3, var5));
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1514233779:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1692968020:
                  switch (var2 != null ? 1245534707 : 1651625280) {
                     case 1245534707:
                        ((Menu)var2.get()).open(var8);
                        switch (-1329723723) {
                           case -1329723723:
                              return;
                           default:
                              throw null;
                        }
                     case 1651625280:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1113811312:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_79(Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((7986 * 7987 & 1) != 0 ? 1245877678 : -354228533) {
         case -354228533:
            _jvm_bridge_187(this, _jvm_bridge_186(this, var1, var2, var3));
            return;
         case 1245877678:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_80(Menu var1, Clan var2, OfflinePlayer var3) {
      switch ((3302 * 3303 & 1) != 0 ? 27570490 : 311490316) {
         case 27570490:
            throw null;
         case 311490316:
            _jvm_bridge_188(this, var1, var2, var3);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_81(ClanGlowMemberMenu.Action var0, String var1, ClansDao var2) {
      switch ((329 * 330 & 1) != 0 ? -868455216 : 1463239482) {
         case -868455216:
            throw null;
         case 1463239482:
            switch (var0 == ClanGlowMemberMenu.Action.TOGGLE_STATE ? 193373107 : -1072318174) {
               case -1072318174:
                  var2.updatePlayerColor(var1, null);
                  return;
               case 193373107:
                  var2.updatePlayerGlow(var1, ((switch (!var2.isGlow(var1) ? 745878829 : -1399278087) {
                     case -1399278087 -> 1142300272 ^ 1142300272;
                     case 745878829 -> {
                        yield -2143952010 ^ -2143952009;
                        switch (-636654824) {
                           case -636654824:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }) != 0));
                  switch (-2095338304) {
                     case -2095338304:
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

   private static void _native_api_82(InventoryClickEvent var0) {
      switch ((1248 * 1249 & 1) != 0 ? -531882708 : 1362098934) {
         case -531882708:
            throw null;
         case 1362098934:
            var0.setCancelled(((-143010639 + 143010640) != 0));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_83(Integer var1, String var2) {
      switch ((5066 * 5067 & 1) != 0 ? 1460667284 : 1538909430) {
         case 1460667284:
            throw null;
         case 1538909430:
            switch (!this.itemsMap.containsKey(var2) ? -743098756 : 2125577176) {
               case -743098756:
                  this.freeSlots.add(var1);
               case 2125577176:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_84(Integer var1, String var2) {
      switch ((6430 * 6431 & 1) != 0 ? -1840228735 : -928848472) {
         case -1840228735:
            throw null;
         case -928848472:
            switch (!this.itemsMap.containsKey(var2) ? -1582306041 : 100075072) {
               case -1582306041:
                  this.freeSlots.add(var1);
               case 100075072:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_85(ClanGlowMemberMenu var0) {
      return (var1, var2) -> this._native_api_84(var1, var2);
   }

   private static BiConsumer _jvm_bridge_86(ClanGlowMemberMenu var0) {
      return (var1, var2) -> this._native_api_83(var1, var2);
   }

   private static Consumer _jvm_bridge_87() {
      return var0 -> _native_api_82(var0);
   }

   private static BiConsumer _jvm_bridge_88(ClanGlowMemberMenu var0, Supplier var1, Clan var2, String var3, OfflinePlayer var4, Menu var5) {
      return (var6, var7) -> this._native_api_77(var1, var2, var3, var4, var5, var6, var7);
   }

   private static BiConsumer _jvm_bridge_89(ClanGlowMemberMenu var0, Menu var1) {
      return (var2, var3) -> this._native_api_75(var1, var2, var3);
   }

   private static Function _jvm_bridge_90() {
      return var0 -> _native_api_74(var0);
   }

   private static ExtensionCallback _jvm_bridge_91(ClanGlowMemberMenu var0, OfflinePlayer var1) {
      return var2 -> this._native_api_73(var1, var2);
   }

   private static Consumer _jvm_bridge_92(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, int var4) {
      return var5 -> this._native_api_71(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_93(Menu var0) {
      return var1 -> _native_api_70(var0, var1);
   }

   private static BiConsumer _jvm_bridge_94(ClanGlowMemberMenu var0, boolean var1, Menu var2, Color var3) {
      return (var4, var5) -> this._native_api_69(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_95(ClanGlowMemberMenu var0, Color var1, Color var2, Clan var3, OfflinePlayer var4, Menu var5) {
      return var6 -> this._native_api_65(var1, var2, var3, var4, var5, var6);
   }

   private static ExtensionConsumer _jvm_bridge_96(OfflinePlayer var0, Color var1) {
      return var2 -> _native_api_68(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_97(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return () -> this._native_api_66(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_98(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return () -> this._native_api_67(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_99(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, ClanGlowMemberMenu.MemberState var4, int var5) {
      return () -> this._native_api_72(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_100() {
      return var0 -> _native_api_76(var0);
   }

   private static Consumer _jvm_bridge_101(
      ClanGlowMemberMenu var0, ClanGlowMemberMenu.Action var1, Supplier var2, Clan var3, String var4, OfflinePlayer var5, Menu var6
   ) {
      return var7 -> this._native_api_78(var1, var2, var3, var4, var5, var6, var7);
   }

   private static ExtensionConsumer _jvm_bridge_102(ClanGlowMemberMenu.Action var0, String var1) {
      return var2 -> _native_api_81(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_103(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return () -> this._native_api_79(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_104(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return () -> this._native_api_80(var1, var2, var3);
   }

   private static void _native_clinit_105() {
      _c_59a58e = new String[10];
      _b_b80ba = new byte[10][];
      _str_chunk_0();
      _sec_6ce585();
   }

   private static String _jvm_bridge_106(ClanGlowMemberMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_107(ClanGlowMemberMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_108(ClanGlowMemberMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static List _jvm_bridge_109(ClanGlowMemberMenuConfig var0) {
      return var0.getColors();
   }

   private static ItemBuilder _jvm_bridge_110(ClanGlowMemberMenuConfig var0) {
      return var0.getSwitcherDisabled();
   }

   private static ItemBuilder _jvm_bridge_111(ClanGlowMemberMenuConfig var0) {
      return var0.getSwitcherEnabled();
   }

   private static String _jvm_bridge_112(ClanGlowMemberMenuConfig var0) {
      return var0.getColorIconNameBase();
   }

   private static List _jvm_bridge_113(ClanGlowMemberMenuConfig var0) {
      return var0.getColorIconLoreBase();
   }

   private static String _jvm_bridge_114(ClanGlowMemberMenuConfig var0) {
      return var0.getColorIconNameSelected();
   }

   private static List _jvm_bridge_115(ClanGlowMemberMenuConfig var0) {
      return var0.getColorIconLoreSelected();
   }

   private static String _jvm_bridge_116(ClanGlowMemberMenuConfig var0) {
      return var0.getPlayerHeadName();
   }

   private static List _jvm_bridge_117(ClanGlowMemberMenuConfig var0) {
      return var0.getPlayerHeadLore();
   }

   private static ItemBuilder _jvm_bridge_118(ClanGlowMemberMenuConfig var0) {
      return var0.getNextPageExist();
   }

   private static ItemBuilder _jvm_bridge_119(ClanGlowMemberMenuConfig var0) {
      return var0.getNextPageNotExist();
   }

   private static ItemBuilder _jvm_bridge_120(ClanGlowMemberMenuConfig var0) {
      return var0.getPreviousPageExist();
   }

   private static ItemBuilder _jvm_bridge_121(ClanGlowMemberMenuConfig var0) {
      return var0.getPreviousPageNotExist();
   }

   private static BiConsumer _jvm_bridge_122(ClanGlowMemberMenu var0) {
      return _lambda_bridge_31(var0);
   }

   private static Menu _jvm_bridge_123(MenuManager var0, String var1, String var2, String var3, int var4) {
      return Fun.menu(var0, var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_124() {
      return _lambda_bridge_32();
   }

   private static BiConsumer _jvm_bridge_125(ClanGlowMemberMenu var0, Supplier var1, Clan var2, String var3, OfflinePlayer var4, Menu var5) {
      return _lambda_bridge_33(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_126(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      var0.fillColorIcons(var1, var2, var3);
   }

   private static ClansPlugin _jvm_bridge_127() {
      return ClansPlugin.getInstance();
   }

   private static BiConsumer _jvm_bridge_128(ClanGlowMemberMenu var0, Menu var1) {
      return _lambda_bridge_34(var0, var1);
   }

   private static Function _jvm_bridge_129() {
      return _lambda_bridge_35();
   }

   private static void _jvm_bridge_130(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, Color var4, boolean var5, int var6) {
      var0.draw(var1, var2, var3, var4, var5, var6);
   }

   private static ExtensionCallback _jvm_bridge_131(ClanGlowMemberMenu var0, OfflinePlayer var1) {
      return _lambda_bridge_36(var0, var1);
   }

   private static Consumer _jvm_bridge_132(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, int var4) {
      return _lambda_bridge_37(var0, var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_133(Menu var0) {
      return _lambda_bridge_38(var0);
   }

   private static BiConsumer _jvm_bridge_134(ClanGlowMemberMenu var0, boolean var1, Menu var2, Color var3) {
      return _lambda_bridge_39(var0, var1, var2, var3);
   }

   private static ItemStack _jvm_bridge_135(Color var0, boolean var1, String var2, List var3) {
      return GlowMenuSupport.icon(var0, var1, var2, var3);
   }

   private static Consumer _jvm_bridge_136(ClanGlowMemberMenu var0, Color var1, Color var2, Clan var3, OfflinePlayer var4, Menu var5) {
      return _lambda_bridge_40(var0, var1, var2, var3, var4, var5);
   }

   private static boolean _jvm_bridge_137(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      return GlowMenuSupport.kolbasa4915863270(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_138(GlowUpdater var0, Player var1, Clan var2) {
      var0.updateForMembers(var1, var2);
   }

   private static void _jvm_bridge_139(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      var0.fillColorIcons(var1, var2, var3);
   }

   private static ExtensionConsumer _jvm_bridge_140(OfflinePlayer var0, Color var1) {
      return _lambda_bridge_41(var0, var1);
   }

   private static Runnable _jvm_bridge_141(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return _lambda_bridge_42(var0, var1, var2, var3);
   }

   private static Runnable _jvm_bridge_142(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return _lambda_bridge_43(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_143(ClanGlowMemberMenu var0, Runnable var1) {
      var0.onMain(var1);
   }

   private static void _jvm_bridge_144(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      var0.fillColorIcons(var1, var2, var3);
   }

   private static Object _jvm_bridge_145(Pair var0) {
      return var0.getFirst();
   }

   private static ItemStack _jvm_bridge_146(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_147(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Object _jvm_bridge_148(Pair var0) {
      return var0.getFirst();
   }

   private static Object _jvm_bridge_149(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_150(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_151(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_152(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, ClanGlowMemberMenu.MemberState var4, int var5) {
      return _lambda_bridge_44(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_153(ClanGlowMemberMenu var0, Runnable var1) {
      var0.onMain(var1);
   }

   private static Color _jvm_bridge_154(ClanGlowMemberMenu.MemberState var0) {
      return var0.color();
   }

   private static boolean _jvm_bridge_155(ClanGlowMemberMenu.MemberState var0) {
      return var0.glow();
   }

   private static void _jvm_bridge_156(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3, Color var4, boolean var5, int var6) {
      var0.draw(var1, var2, var3, var4, var5, var6);
   }

   private static Color _jvm_bridge_157(ClanGlowMemberMenu var0, String var1) {
      return var0.wrapColor(var1);
   }

   private static Object _jvm_bridge_158(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_159(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_160() {
      return _lambda_bridge_45();
   }

   private static Object _jvm_bridge_161(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_162(ClanGlowMemberMenu var0, Menu var1) {
      return var0.hasNextPage(var1);
   }

   private static ItemStack _jvm_bridge_163(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_164(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Sound _jvm_bridge_165(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_166(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_167(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_168(ClanGlowMemberMenu var0, Menu var1) {
      return var0.hasPreviousPage(var1);
   }

   private static ItemStack _jvm_bridge_169(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_170(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Sound _jvm_bridge_171(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_172(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_173(Pair var0) {
      return var0.getFirst();
   }

   private static Object _jvm_bridge_174(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_175(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_176(
      ClanGlowMemberMenu var0, ClanGlowMemberMenu.Action var1, Supplier var2, Clan var3, String var4, OfflinePlayer var5, Menu var6
   ) {
      return _lambda_bridge_46(var0, var1, var2, var3, var4, var5, var6);
   }

   private static Object _jvm_bridge_177(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_178(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_179(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_180(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static boolean _jvm_bridge_181(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      return GlowMenuSupport.kolbasa4915863270(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_182(GlowUpdater var0, Player var1, Clan var2) {
      var0.updateForMembers(var1, var2);
   }

   private static void _jvm_bridge_183(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      var0.fillColorIcons(var1, var2, var3);
   }

   private static ExtensionConsumer _jvm_bridge_184(ClanGlowMemberMenu.Action var0, String var1) {
      return _lambda_bridge_47(var0, var1);
   }

   private static Runnable _jvm_bridge_185(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return _lambda_bridge_48(var0, var1, var2, var3);
   }

   private static Runnable _jvm_bridge_186(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      return _lambda_bridge_49(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_187(ClanGlowMemberMenu var0, Runnable var1) {
      var0.onMain(var1);
   }

   private static void _jvm_bridge_188(ClanGlowMemberMenu var0, Menu var1, Clan var2, OfflinePlayer var3) {
      var0.fillColorIcons(var1, var2, var3);
   }

   public static enum Action {
      NONE,
      TOGGLE_STATE,
      PLAYER_HEAD,
      DROP_COLOR,
      RETURN,
      NEXT,
      BACK;

      private static final ClanGlowMemberMenu.Action[] $VALUES = $values();
      private static String[] _c_571ce1 = new String[7];
      private static byte[][] _b_5ecff5 = new byte[7][];

      private static ClanGlowMemberMenu.Action[] $values() {
         return _native_api_19();
      }

      static {
         _str_chunk_0();
      }

      private static ClanGlowMemberMenu.Action[] _f_3cd061() {
         return $VALUES;
      }

      private static ClanGlowMemberMenu.Action _f_af573c() {
         return NONE;
      }

      private static ClanGlowMemberMenu.Action _f_140680() {
         return TOGGLE_STATE;
      }

      private static ClanGlowMemberMenu.Action _f_bffe53() {
         return PLAYER_HEAD;
      }

      private static ClanGlowMemberMenu.Action _f_fa317d() {
         return DROP_COLOR;
      }

      private static ClanGlowMemberMenu.Action _f_b24fef() {
         return RETURN;
      }

      private static ClanGlowMemberMenu.Action _f_f768f() {
         return NEXT;
      }

      private static ClanGlowMemberMenu.Action _f_20b3b2() {
         return BACK;
      }

      private static String _str_553723(int var0, int var1) {
         String var2 = _c_571ce1[var0];
         switch (var2 != null ? -807509772 : 1132902600) {
            case -807509772:
               return var2;
            case 1132902600:
               byte[] var3 = _b_5ecff5[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -28,
                  -56,
                  17,
                  -49,
                  -83,
                  -7,
                  -106,
                  3,
                  111,
                  -38,
                  -89,
                  -127,
                  -66,
                  -33,
                  -66,
                  -108,
                  -6,
                  -68,
                  94,
                  8,
                  -102,
                  -57,
                  -51,
                  116,
                  39,
                  22,
                  105,
                  -116,
                  -52,
                  102,
                  -10,
                  -40
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1943889947 : -123990546) {
                     case -1943889947:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1980189039) {
                           case -1980189039:
                              continue;
                           default:
                              throw null;
                        }
                     case -123990546:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_571ce1[var0] = var7;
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
         _b_5ecff5[0] = new byte[]{101, 8, -37, -50};
         _b_5ecff5[1] = new byte[]{71, -15, -29, 82, 22, -54, 124, -118, -52, -19, 70, 30};
         _b_5ecff5[2] = new byte[]{-11, -81, -66, -18, -87, -128, 39, 51, 107, -80, 13};
         _b_5ecff5[3] = new byte[]{95, 115, 123, 1, 13, 83, -4, -47, -33, 97};
         _b_5ecff5[4] = new byte[]{34, 40, 27, -90, 107, 18};
         _b_5ecff5[5] = new byte[]{-10, -111, -34, -56};
         _b_5ecff5[6] = new byte[]{121, 52, -99, 117};
      }

      private static ClanGlowMemberMenu.Action[] _native_api_17() {
         switch ((9307 * 9308 & 1) != 0 ? -690525487 : 1447596042) {
            case -690525487:
               throw null;
            case 1447596042:
               return (ClanGlowMemberMenu.Action[])_jvm_bridge_20().clone();
            default:
               throw null;
         }
      }

      private static ClanGlowMemberMenu.Action _native_api_18(String var0) {
         switch ((2143 * 2144 & 1) != 0 ? -268141390 : -1286858441) {
            case -1286858441:
               return Enum.valueOf(ClanGlowMemberMenu.Action.class, var0);
            case -268141390:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanGlowMemberMenu.Action[] _native_api_19() {
         switch ((8036 * 8037 & 1) != 0 ? -224636520 : -923055523) {
            case -923055523:
               ClanGlowMemberMenu.Action[] var10000 = new ClanGlowMemberMenu.Action[-365208503 ^ -365208498];
               var10000[-2131069810 ^ -2131069810] = _jvm_bridge_21();
               var10000[(118288577 ^ -118288576) + ((118288577 & -118288576) << 1)] = _jvm_bridge_22();
               var10000[(52047401 ^ -52047399) + ((52047401 & -52047399) << 1)] = _jvm_bridge_23();
               var10000[-923955709 ^ -923955712] = _jvm_bridge_24();
               var10000[(252054911 ^ -252054907) + ((252054911 & -252054907) << 1)] = _jvm_bridge_25();
               var10000[-162705654 + 162705659] = _jvm_bridge_26();
               var10000[(207118006 ^ -207118000) + ((207118006 & -207118000) << 1)] = _jvm_bridge_27();
               return var10000;
            case -224636520:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanGlowMemberMenu.Action[] _jvm_bridge_20() {
         return _f_3cd061();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_21() {
         return _f_af573c();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_22() {
         return _f_140680();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_23() {
         return _f_bffe53();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_24() {
         return _f_fa317d();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_25() {
         return _f_b24fef();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_26() {
         return _f_f768f();
      }

      private static ClanGlowMemberMenu.Action _jvm_bridge_27() {
         return _f_20b3b2();
      }
   }

   private static record MemberState(Color color, boolean glow) {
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
      private static String[] _c_7bba23;
      private static byte[][] _b_4c4256;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public Color color() {
         return this._native_api_13();
      }

      public boolean glow() {
         return this._native_api_14();
      }

      private static void _sec_4891d6() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_3e2290(int var0, int var1) {
         String var2 = _c_7bba23[var0];
         switch (var2 != null ? -479610016 : -1585945724) {
            case -1585945724:
               byte[] var3 = _b_4c4256[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  42,
                  127,
                  39,
                  -14,
                  27,
                  -30,
                  124,
                  -5,
                  -34,
                  59,
                  -36,
                  78,
                  -77,
                  -3,
                  -122,
                  -66,
                  2,
                  -110,
                  49,
                  -57,
                  14,
                  31,
                  -94,
                  97,
                  72,
                  81,
                  -127,
                  -117,
                  -7,
                  -58,
                  -10,
                  -103
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1267821135 : -53477972) {
                     case -1267821135:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-793514439) {
                           case -793514439:
                              continue;
                           default:
                              throw null;
                        }
                     case -53477972:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_7bba23[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -479610016:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_4c4256[0] = new byte[]{-43, 93, -99, -21, -89, -43, -51, -18, 110, 66, 107, 86, 22, -50};
         _b_4c4256[1] = new byte[]{102, -31, -72, 121, 79, 120, -73, 112, -110, -80, 82, -53, -29, 107, 25, 37, 0, 11, -69, 76, 64, -107, 59, -26};
         _b_4c4256[2] = new byte[]{37, -113, -25, -57, 87, 0, -86, -52, -116};
         _b_4c4256[3] = new byte[]{-95, 89, 56, 49, -33, -55, 96};
         _b_4c4256[4] = new byte[]{-70, -30, 69, -105, -97};
         _b_4c4256[5] = new byte[]{77, -100, -103, -15, 124, 0};
      }

      private String _native_api_10() {
         switch ((987 * 988 & 1) != 0 ? 736540186 : -1963038920) {
            case -1963038920:
               return _jvm_bridge_16(this);
            case 736540186:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((1702 * 1703 & 1) != 0 ? -324619203 : 2010512023) {
            case -324619203:
               throw null;
            case 2010512023:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((4020 * 4021 & 1) != 0 ? 399644348 : 988033798) {
            case 399644348:
               throw null;
            case 988033798:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private Color _native_api_13() {
         switch ((6919 * 6920 & 1) != 0 ? -643418164 : 654454092) {
            case -643418164:
               throw null;
            case 654454092:
               return this.color;
            default:
               throw null;
         }
      }

      private boolean _native_api_14() {
         switch ((4053 * 4054 & 1) != 0 ? -1151914040 : -159214013) {
            case -1151914040:
               throw null;
            case -159214013:
               return this.glow;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_7bba23 = new String[6];
         _b_4c4256 = new byte[6][];
         _str_chunk_0();
         _sec_4891d6();
      }

      private static String _jvm_bridge_16(ClanGlowMemberMenu.MemberState var0) {
         return ("ClanGlowMemberMenu.MemberState[color=" + (var0).color() + ", glow=" + (var0).glow() + "]");
      }

      private static int _jvm_bridge_17(ClanGlowMemberMenu.MemberState var0) {
         return java.util.Objects.hash((var0).color(), (var0).glow());
      }

      private static boolean _jvm_bridge_18(ClanGlowMemberMenu.MemberState var0, Object var1) {
         return ((var1) instanceof ClanGlowMemberMenu.MemberState _o && java.util.Objects.equals((var0).color(), _o.color()) && java.util.Objects.equals((var0).glow(), _o.glow()));
      }
   }
}
