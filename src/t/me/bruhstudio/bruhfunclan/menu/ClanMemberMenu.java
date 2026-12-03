package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanPermission;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.arial.api.player.Permissible;
import me.arial.util.ItemBuilder;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.EnumUtils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanMemberMenuConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;

public class ClanMemberMenu {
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
   private Map<String, Pair<ClanMemberMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private List<Integer> freeSlots;
   private String permissionStateYes;
   private String permissionStateNo;
   private String permissionStateSelectedYes;
   private String permissionStateSelectedNo;
   private String permissionLineBase;
   private String permissionLineSelected;
   private String homeLineName;
   private String homeLineSelected;
   private String itemName;
   private List<String> itemLore;
   private List<String> itemLoreOwner;
   private EnumMap<ClanPermission, String> permissionNames;
   private ItemBuilder nextPageExist;
   private ItemBuilder nextPageNotExist;
   private ItemBuilder previousPageExist;
   private ItemBuilder previousPageNotExist;
   private JdbiExecutor executor;
   private LangConfig lang;
   private static String[] _c_ed2b10;
   private static byte[][] _b_2c166a;

   public ClanMemberMenu(ClanMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, JdbiExecutor var4, LangConfig var5) {
      this.menuManager = var2;
      this.playerManager = var3;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.permissionStateYes = var1.getPermissionState(true);
      this.permissionStateNo = var1.getPermissionState(false);
      this.permissionStateSelectedYes = var1.getPermissionStateSelected(true);
      this.permissionStateSelectedNo = var1.getPermissionStateSelected(false);
      this.permissionLineBase = var1.getPermissionLineBase();
      this.permissionLineSelected = var1.getPermissionLineSelected();
      this.permissionNames = var1.getPermissionNames();
      this.homeLineName = var1.homeLineName();
      this.homeLineSelected = var1.homeLineNameSelected();
      this.itemName = var1.getMemberItemName();
      this.itemLore = var1.getMemberItemLore();
      this.itemLoreOwner = var1.getMemberItemOwnerLore();
      this.nextPageExist = var1.getNextPageExist();
      this.nextPageNotExist = var1.getNextPageNotExist();
      this.previousPageExist = var1.getPreviousPageExist();
      this.previousPageNotExist = var1.getPreviousPageNotExist();
      this.executor = var4;
      this.lang = var5;
      this.freeSlots = new ArrayList<>();
      this.inventoryItemSlotsMap.forEach(_lambda_bridge_36(this));
   }

   public void reload(ClanMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, JdbiExecutor var4, LangConfig var5) {
      this._native_api_65(var1, var2, var3, var4, var5);
   }

   public Menu create(Clan var1, Supplier<Menu> var2) {
      return this._native_api_66(var1, var2);
   }

   private void refreshPages(Menu var1, Clan var2) {
      this._native_api_67(var1, var2);
   }

   private void fillMembers(Menu var1, Clan var2) {
      this._native_api_68(var1, var2);
   }

   private CompletionStage<MenuItem> getItem(String var1, Clan var2, String var3) {
      return this._native_api_69(var1, var2, var3);
   }

   private void applyAllPerms(String var1, Clan var2, MenuItem var3, Permissible var4, boolean var5) {
      this._native_api_70(var1, var2, var3, var4, var5);
   }

   private ItemStack createIcon(MenuItem var1, Collection<String> var2, Permissible var3, String var4) {
      return this._native_api_71(var1, var2, var3, var4);
   }

   private List<String> getPermLines(Permissible var1, String var2) {
      return this._native_api_72(var1, var2);
   }

   private List<String> getHomePermLines(Collection<String> var1, Permissible var2, String var3) {
      return this._native_api_73(var1, var2, var3);
   }

   private String getPermissionState(boolean var1, boolean var2) {
      return this._native_api_74(var1, var2);
   }

   private boolean hasNextPage(Menu var1, Clan var2) {
      return this._native_api_75(var1, var2);
   }

   private boolean hasPreviousPage(Menu var1, Clan var2) {
      return this._native_api_76(var1, var2);
   }

   private static BiConsumer _lambda_bridge_36(ClanMemberMenu var0) {
      return _jvm_bridge_100(var0);
   }

   private static BiConsumer _lambda_bridge_37(ClanMemberMenu var0) {
      return _jvm_bridge_101(var0);
   }

   private static Consumer _lambda_bridge_38() {
      return _jvm_bridge_102();
   }

   private static BiConsumer _lambda_bridge_39(ClanMemberMenu var0, Supplier var1, Clan var2, Menu var3) {
      switch ((3191 * 3192 & 1) != 0 ? -661573568 : -1743552536) {
         case -1743552536:
            return _jvm_bridge_103(var0, var1, var2, var3);
         case -661573568:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_40(ClanMemberMenu var0, Menu var1, Clan var2) {
      switch ((7136 * 7137 & 1) != 0 ? 757527889 : -676659534) {
         case -676659534:
            return _jvm_bridge_104(var0, var1, var2);
         case 757527889:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_41(Menu var0) {
      return _jvm_bridge_105(var0);
   }

   private static BiConsumer _lambda_bridge_42(Menu var0, int var1) {
      switch ((4142 * 4143 & 1) != 0 ? -338251615 : -1790910330) {
         case -1790910330:
            return _jvm_bridge_106(var0, var1);
         case -338251615:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_43() {
      return _jvm_bridge_107();
   }

   private static ExtensionCallback _lambda_bridge_44(ClanMemberMenu var0, String var1, Clan var2, AtomicReference var3) {
      switch ((4081 * 4082 & 1) != 0 ? 2074537904 : 755735713) {
         case 755735713:
            return _jvm_bridge_108(var0, var1, var2, var3);
         case 2074537904:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_45(ClanMemberMenu var0, AtomicReference var1, String var2, Clan var3, String var4) {
      switch ((1130 * 1131 & 1) != 0 ? -2040292476 : 1120545201) {
         case -2040292476:
            throw null;
         case 1120545201:
            return _jvm_bridge_109(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_46() {
      return _jvm_bridge_110();
   }

   private static ExtensionConsumer _lambda_bridge_47(String var0, ClanPermission var1, boolean var2) {
      switch ((1636 * 1637 & 1) != 0 ? -1615043684 : 1284158125) {
         case -1615043684:
            throw null;
         case 1284158125:
            return _jvm_bridge_111(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_48(String var0, String var1) {
      switch ((2816 * 2817 & 1) != 0 ? 915573741 : -2046772834) {
         case -2046772834:
            return _jvm_bridge_112(var0, var1);
         case 915573741:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_49(String var0) {
      return _jvm_bridge_113(var0);
   }

   private static Consumer _lambda_bridge_50(ClanMemberMenu var0, Clan var1, MenuItem var2, Permissible var3, String var4, AtomicReference var5) {
      switch ((3496 * 3497 & 1) != 0 ? -646034996 : 1246120189) {
         case -646034996:
            throw null;
         case 1246120189:
            return _jvm_bridge_114(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_51() {
      return _jvm_bridge_115();
   }

   private static Function _lambda_bridge_52() {
      return _jvm_bridge_116();
   }

   private static ExtensionConsumer _lambda_bridge_53(String var0, ClanPermission var1, boolean var2) {
      switch ((1683 * 1684 & 1) != 0 ? 409451324 : -168088937) {
         case -168088937:
            return _jvm_bridge_117(var0, var1, var2);
         case 409451324:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_54() {
      return _jvm_bridge_118();
   }

   private static ExtensionConsumer _lambda_bridge_55(MenuItem var0, String var1) {
      switch ((9629 * 9630 & 1) != 0 ? 2058101234 : 1170555273) {
         case 1170555273:
            return _jvm_bridge_119(var0, var1);
         case 2058101234:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_56() {
      return _jvm_bridge_120();
   }

   private static Consumer _lambda_bridge_57() {
      return _jvm_bridge_121();
   }

   private static Consumer _lambda_bridge_58(ClanMemberMenu var0, Pair var1, Supplier var2, Clan var3, Menu var4) {
      switch ((9147 * 9148 & 1) != 0 ? -1625462110 : -902292434) {
         case -1625462110:
            throw null;
         case -902292434:
            return _jvm_bridge_122(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static void _sec_2fb328() {
   }

   static {
      _native_clinit_123();
   }

   private static String _str_dc567(int var0, int var1) {
      String var2 = _c_ed2b10[var0];
      switch (var2 != null ? 101191006 : -1221519919) {
         case -1221519919:
            byte[] var3 = _b_2c166a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               104,
               -72,
               119,
               -50,
               22,
               122,
               -113,
               -49,
               -79,
               76,
               -88,
               97,
               41,
               -121,
               116,
               16,
               31,
               -24,
               42,
               124,
               71,
               43,
               2,
               -121,
               18,
               -97,
               -19,
               16,
               27,
               -122,
               111,
               -74
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1205390323 : -1793900188) {
                  case -1793900188:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ed2b10[var0] = var7;
                     return var7;
                  case 1205390323:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-329474932) {
                        case -329474932:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 101191006:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_2c166a[0] = new byte[]{-97};
      _b_2c166a[1] = new byte[]{107, 83, 36, 92, 24, -122, -33, 88, -74, -103, -11, -9, 46, 105};
      _b_2c166a[2] = new byte[]{100, -36, 123, -27, 82, 7, -107, -27, -15, 55, -81, 103, 110, -14, 112, 44, 19};
      _b_2c166a[3] = new byte[]{113, 33, -77, 3, 71, -6, 93, 3, -28, -54, 103, -127, 102, 26, -76, -37, 70, 36};
      _b_2c166a[4] = new byte[]{-65, 100, -51, -67, -116, -70, 38, -73, 99, -107, 11, 82, -7, 82, -55, 108, -34, 52, -123, 76, -123, -6, -75, -17, -61};
      _b_2c166a[5] = new byte[]{-62, 71, 15, -35, -32, -112, -23, -30, 80, -94, -47, 118, -125};
      _b_2c166a[6] = new byte[]{98, 84, 81, 127, 64, -125, -73, 64, -18, -94, -121, -41, 111, 99, 27};
      _b_2c166a[7] = new byte[]{-95, 69, -104, -99, -49, -106, 105, -99};
      _b_2c166a[8] = new byte[]{-126, 81, -72, 55, -84};
      _b_2c166a[9] = new byte[]{124, 87, -26, 65, 65, -128, 21, 76, -22, -8, 52, -17, 103, 121};
      _b_2c166a[10] = new byte[]{110, 17, 47, -20, 8, -41, -125, -19, -73, -16, -31, 77, 51, 38, 44, 34, 87, 70, 103, 94, 67, -106, 92, -87};
      _b_2c166a[11] = new byte[]{93, -81, 96, 18, 96, 127, -114, 17, -39};
      _b_2c166a[12] = new byte[]{-1, 17, -116, -92, -50, -34, 119};
      _b_2c166a[13] = new byte[]{11, -10, -52, -62, 97};
      _b_2c166a[14] = new byte[]{-39, -3, 12, 100, -89, 62};
   }

   private void _native_api_65(ClanMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, JdbiExecutor var4, LangConfig var5) {
      switch ((3738 * 3739 & 1) != 0 ? 1981075011 : -1790162787) {
         case -1790162787:
            this.menuManager = var2;
            this.playerManager = var3;
            this.menuTitle = _jvm_bridge_124(var1);
            this.itemsMap = _jvm_bridge_125(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_126(var1);
            this.permissionStateYes = _jvm_bridge_127(var1, ((-206599004 + 206599005) != 0));
            this.permissionStateNo = _jvm_bridge_128(var1, ((538837234 ^ 538837234) != 0));
            this.permissionStateSelectedYes = _jvm_bridge_129(var1, ((-1119125477 ^ -1119125478) != 0));
            this.permissionStateSelectedNo = _jvm_bridge_130(var1, (((34402637 ^ -34402637) + ((34402637 & -34402637) << 1)) != 0));
            this.permissionLineBase = _jvm_bridge_131(var1);
            this.permissionLineSelected = _jvm_bridge_132(var1);
            this.permissionNames = _jvm_bridge_133(var1);
            this.homeLineName = _jvm_bridge_134(var1);
            this.homeLineSelected = _jvm_bridge_135(var1);
            this.itemName = _jvm_bridge_136(var1);
            this.itemLore = _jvm_bridge_137(var1);
            this.itemLoreOwner = _jvm_bridge_138(var1);
            this.nextPageExist = _jvm_bridge_139(var1);
            this.nextPageNotExist = _jvm_bridge_140(var1);
            this.previousPageExist = _jvm_bridge_141(var1);
            this.previousPageNotExist = _jvm_bridge_142(var1);
            this.executor = var4;
            this.lang = var5;
            this.freeSlots = new ArrayList<>();
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_143(this));
            return;
         case 1981075011:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_66(Clan var1, Supplier<Menu> var2) {
      switch ((8924 * 8925 & 1) != 0 ? 1967513010 : 223077457) {
         case 223077457:
            Menu var3 = this.menuManager
               .createMenu(
                  this.menuTitle
                     .replace(
                        new String(
                           new char[]{
                              (char)('苷' ^ '苒'),
                              (char)('빣' ^ '븀'),
                              (char)(5516 ^ 5600),
                              (char)('靊' ^ '霫'),
                              (char)('\ue327' ^ '\ue349'),
                              (char)('봴' ^ '뵫'),
                              (char)('졛' ^ '젵'),
                              (char)('\ue76f' ^ '\ue70e'),
                              (char)('ꬫ' ^ 'ꭆ'),
                              (char)('맟' ^ '릺'),
                              (char)('\ue162' ^ '\ue147')
                           }
                        ),
                        var1.getName()
                     ),
                  this.inventoryItemSlotsMap.size()
               );
            var3.removeOnClose(((-157909410 + 157909411) != 0));
            var3.onClick(_jvm_bridge_144());
            var3.setData(new String(new char[]{(char)(25876 ^ 25956), (char)(12862 ^ 12895), (char)('꽍' ^ '꼪'), (char)('醢' ^ '采')}), -147558427 + 147558428);
            _jvm_bridge_145(this, var3, var1);
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_146(this, var2, var1, var3));
            return var3;
         case 1967513010:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_67(Menu var1, Clan var2) {
      switch ((4144 * 4145 & 1) != 0 ? -57094214 : -73373307) {
         case -73373307:
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_147(this, var1, var2));
            return;
         case -57094214:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_68(Menu var1, Clan var2) {
      switch ((427 * 428 & 1) != 0 ? -1550788630 : 1609573473) {
         case -1550788630:
            throw null;
         case 1609573473:
            this.freeSlots.forEach(_jvm_bridge_148(var1));
            int var3 = (Integer)var1.getData(new String(new char[]{(char)(22982 ^ 22966), (char)(23206 ^ 23239), (char)('銙' ^ '鋾'), (char)('髪' ^ '骏')}));
            int var4 = this.freeSlots.size() * (var3 - (1829148374 ^ 1829148375));
            ArrayList var5 = new ArrayList(var2.getMembers());
            int var6 = var4 + Math.min(var5.size() - var4, this.freeSlots.size());
            AtomicInteger var7 = new AtomicInteger(588748307 ^ 588748307);
            int var8 = var4;

            while (true) {
               switch (var8 < var6 ? -1777973735 : 228389825) {
                  case -1777973735:
                     String var9 = (String)var5.get(var8);
                     AtomicReference var10 = new AtomicReference<>(Bukkit.getPlayer(var9));
                     switch (var10.get() == null ? 1341185660 : 1255521833) {
                        case 1255521833:
                           break;
                        case 1341185660:
                           var10.set(Bukkit.getOfflinePlayer(var9));
                           break;
                        default:
                           throw null;
                     }

                     int var11 = this.freeSlots.get(var7.getAndIncrement());
                     _jvm_bridge_151(this, var9, var2, _jvm_bridge_150(_jvm_bridge_149()[(109474588 ^ -109474588) + ((109474588 & -109474588) << 1)]))
                        .whenComplete(_jvm_bridge_152(var1, var11))
                        .exceptionally(_jvm_bridge_153());
                     var8++;
                     switch (870604745) {
                        case 870604745:
                           continue;
                        default:
                           throw null;
                     }
                  case 228389825:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private CompletionStage<MenuItem> _native_api_69(String var1, Clan var2, String var3) {
      switch ((6519 * 6520 & 1) != 0 ? 588044592 : -768539974) {
         case -768539974:
            AtomicReference var4 = new AtomicReference<>(Bukkit.getPlayer(var1));
            switch (var4.get() == null ? -835566635 : 803782475) {
               case -835566635:
                  var4.set(Bukkit.getOfflinePlayer(var1));
               case 803782475:
                  return switch (var1.equals(var2.getOwner()) ? -425007719 : -1252636765) {
                     case -1252636765 -> this.executor
                     .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_155(this, var4, var3, var2, var1))
                     .exceptionally(_jvm_bridge_156());
                     case -425007719 -> {
                        yield this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_154(this, var1, var2, var4));
                        switch (217361891) {
                           case 217361891:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 588044592:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_70(String var1, Clan var2, MenuItem var3, Permissible var4, boolean var5) {
      switch ((5937 * 5938 & 1) != 0 ? -700790573 : 1753720621) {
         case -700790573:
            throw null;
         case 1753720621:
            ClanPermission[] var6 = _jvm_bridge_157();
            int var7 = var6.length;
            int var8 = (130870574 ^ -130870574) + ((130870574 & -130870574) << 1);

            while (true) {
               switch (var8 < var7 ? -43301713 : -993874276) {
                  case -993874276:
                     switch (var5 ? -129492573 : -1815800556) {
                        case -1815800556:
                           ((List)var3.getData(_str_dc567(1, -80568990))).clear();
                           switch (var4 instanceof ClanPlayer ? 128100169 : -312410209) {
                              case -312410209:
                                 this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_161(var1));
                                 return;
                              case 128100169:
                                 Iterator var13 = var2.getAvailableClanHomeNames().iterator();

                                 while (true) {
                                    switch (var13.hasNext() ? -704596840 : -1718562245) {
                                       case -1718562245:
                                          switch (-1915412339) {
                                             case -1915412339:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case -704596840:
                                          String var15 = (String)var13.next();
                                          ((ClanPlayer)var4).removeAvailableHome(var15);
                                          switch (-612817104) {
                                             case -612817104:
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
                        case -129492573:
                           var3.setData(
                              new String(
                                 new char[]{
                                    (char)('죑' ^ '좰'),
                                    (char)('싇' ^ '슱'),
                                    (char)('ꈔ' ^ 'ꉵ'),
                                    (char)(5362 ^ 5275),
                                    (char)(26337 ^ 26253),
                                    (char)(20977 ^ 20880),
                                    (char)(7477 ^ 7511),
                                    (char)('顙' ^ '頵'),
                                    (char)('켪' ^ '콏'),
                                    (char)(18084 ^ 18156),
                                    (char)('벉' ^ '볦'),
                                    (char)('뒐' ^ '듽'),
                                    (char)('鰵' ^ '鱐'),
                                    (char)(23569 ^ 23650)
                                 }
                              ),
                              new ArrayList(var2.getAvailableClanHomeNames())
                           );
                           switch (var4 instanceof ClanPlayer ? 1187264806 : 2032441596) {
                              case 1187264806:
                                 Iterator var12 = var2.getAvailableClanHomeNames().iterator();

                                 while (true) {
                                    switch (var12.hasNext() ? 1249438083 : 513217415) {
                                       case 513217415:
                                          switch (-456908215) {
                                             case -456908215:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 1249438083:
                                          String var14 = (String)var12.next();
                                          ((ClanPlayer)var4).addAvailableHome(var14);
                                          switch (1808878210) {
                                             case 1808878210:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 }
                              case 2032441596:
                                 String var11 = var2.getAvailableClanHomeNames().stream().collect(Collectors.joining(_str_dc567(0, 1694955991)));
                                 this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_160(var1, var11));
                                 switch (-468415053) {
                                    case -468415053:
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
                  case -43301713:
                     ClanPermission var9 = var6[var8];
                     String var10 = _jvm_bridge_158(var9);
                     var3.setData(
                        new String(new char[]{(char)(22653 ^ 22541), (char)(15030 ^ 15059), (char)(19190 ^ 19076), (char)(24301 ^ 24192), (char)(8974 ^ 9006)})
                           + var10,
                        var5
                     );
                     label85:
                     switch (var4 instanceof ClanPlayer ? -1332376663 : 1180442325) {
                        case -1332376663:
                           ((ClanPlayer)var4).setPermission(var9, var5);
                           switch (1750562660) {
                              case 1750562660:
                                 break label85;
                              default:
                                 throw null;
                           }
                        case 1180442325:
                           this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_159(var1, var9, var5));
                           break;
                        default:
                           throw null;
                     }

                     var8++;
                     switch (-536921264) {
                        case -536921264:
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

   private ItemStack _native_api_71(MenuItem var1, Collection<String> var2, Permissible var3, String var4) {
      switch ((256 * 257 & 1) != 0 ? 448405757 : -1872255925) {
         case -1872255925:
            ArrayList var5 = new ArrayList();
            var5.addAll(this.itemLore);
            var5.addAll(_jvm_bridge_162(this, var3, var4));
            var5.addAll(_jvm_bridge_163(this, var2, var3, var4));
            ItemStack var6 = _jvm_bridge_165(_jvm_bridge_164(new ItemBuilder(var1.item(), ((-13302356 + 13302357) != 0)), var5));
            var1.item(var6);
            return var6;
         case 448405757:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_72(Permissible var1, String var2) {
      switch ((3082 * 3083 & 1) != 0 ? 908958574 : -547460683) {
         case -547460683:
            ArrayList var3 = new ArrayList();
            ClanPermission[] var4 = _jvm_bridge_166();
            int var5 = var4.length;
            int var6 = -88572324 + 88572324;

            while (true) {
               switch (var6 < var5 ? 609072365 : 1600005819) {
                  case 609072365:
                     ClanPermission var7 = var4[var6];
                     label83:
                     switch (_jvm_bridge_169(_jvm_bridge_168(_jvm_bridge_167())) ? 69271904 : -16393748) {
                        case -16393748:
                           switch (var7 != ClanPermission.CLAN_CHAT_MESSAGE ? 1968939548 : 1259594522) {
                              case 1259594522:
                                 break label83;
                              case 1968939548:
                                 switch (var7 != ClanPermission.CLAN_CHAT_VIEW ? 1772014845 : -513611522) {
                                    case -513611522:
                                       break label83;
                                    case 1772014845:
                                       String var9 = (switch (_jvm_bridge_173(var7).equals(var2) ? -1936591697 : -878772265) {
                                             case -1936591697 -> {
                                                yield this.permissionLineSelected;
                                                switch (650394946) {
                                                   case 650394946:
                                                   default:
                                                      throw null;
                                                }
                                             }
                                             case -878772265 -> this.permissionLineBase;
                                             default -> throw null;
                                          })
                                          .replace(_str_dc567(2, 1500058665), this.permissionNames.get(var7))
                                          .replace(
                                             _str_dc567(3, -1079908036), _jvm_bridge_175(this, var1.hasPermission(var7), _jvm_bridge_174(var7).equals(var2))
                                          );
                                       var3.add(var9);
                                       break label83;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 69271904:
                           String var10000 = switch (_jvm_bridge_170(var7).equals(var2) ? 1470348339 : -98832905) {
                              case -98832905 -> this.permissionLineBase;
                              case 1470348339 -> {
                                 yield this.permissionLineSelected;
                                 switch (-842009104) {
                                    case -842009104:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           String var8 = var10000.replace(
                                 new String(
                                    new char[]{
                                       (char)('飪' ^ '飏'),
                                       (char)('镱' ^ '锁'),
                                       (char)(9685 ^ 9648),
                                       (char)(19700 ^ 19590),
                                       (char)('蹆' ^ '踫'),
                                       (char)('鐆' ^ '鑯'),
                                       (char)(24022 ^ 23973),
                                       (char)('\ue406' ^ '\ue475'),
                                       (char)(27592 ^ 27553),
                                       (char)('钫' ^ '铄'),
                                       (char)('흐' ^ '휾'),
                                       (char)('좦' ^ '죹'),
                                       (char)(21389 ^ 21475),
                                       (char)('솧' ^ '쇆'),
                                       (char)('\ue717' ^ '\ue77a'),
                                       (char)('鷉' ^ '鶬'),
                                       (char)('訠' ^ '訅')
                                    }
                                 ),
                                 this.permissionNames.get(var7)
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)('\udf29' ^ '\udf0c'),
                                       (char)(11987 ^ 11939),
                                       (char)('탨' ^ '킍'),
                                       (char)(5980 ^ 5934),
                                       (char)('\ua4cc' ^ '꒡'),
                                       (char)('\uecdb' ^ '\uecb2'),
                                       (char)('윺' ^ '읉'),
                                       (char)('鵴' ^ '鴇'),
                                       (char)('\ue215' ^ '\ue27c'),
                                       (char)(24103 ^ 24136),
                                       (char)('\ue24a' ^ '\ue224'),
                                       (char)(12277 ^ 12202),
                                       (char)('셽' ^ '섎'),
                                       (char)(4370 ^ 4454),
                                       (char)('쵾' ^ '촟'),
                                       (char)('錰' ^ '鍄'),
                                       (char)('웦' ^ '욃'),
                                       (char)(12673 ^ 12708)
                                    }
                                 ),
                                 _jvm_bridge_172(this, var1.hasPermission(var7), _jvm_bridge_171(var7).equals(var2))
                              );
                           var3.add(var8);
                           switch (-1606546830) {
                              case -1606546830:
                                 break label83;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var6++;
                     switch (467500281) {
                        case 467500281:
                           continue;
                        default:
                           throw null;
                     }
                  case 1600005819:
                     return var3;
                  default:
                     throw null;
               }
            }
         case 908958574:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_73(Collection<String> var1, Permissible var2, String var3) {
      switch ((2878 * 2879 & 1) != 0 ? -758653333 : 998365341) {
         case -758653333:
            throw null;
         case 998365341:
            ArrayList var4 = new ArrayList();
            Iterator var5 = var1.iterator();

            while (true) {
               switch (var5.hasNext() ? -1957863526 : 719954935) {
                  case -1957863526:
                     String var6 = (String)var5.next();

                     String var10000 = switch (var6.equals(var3) ? 1277360223 : 2042386709) {
                        case 1277360223 -> {
                           yield this.homeLineSelected;
                           switch (784152000) {
                              case 784152000:
                              default:
                                 throw null;
                           }
                        }
                        case 2042386709 -> this.homeLineName;
                        default -> throw null;
                     };

                     String var7 = var10000.replace(
                           new String(
                              new char[]{
                                 (char)(16498 ^ 16471),
                                 (char)('퓢' ^ '풊'),
                                 (char)(5424 ^ 5471),
                                 (char)(16832 ^ 16813),
                                 (char)('볢' ^ '벇'),
                                 (char)(27952 ^ 28015),
                                 (char)(22119 ^ 22025),
                                 (char)(22967 ^ 22998),
                                 (char)('윷' ^ '읚'),
                                 (char)('鼍' ^ '齨'),
                                 (char)('횯' ^ '횊')
                              }
                           ),
                           var6
                        )
                        .replace(
                           new String(
                              new char[]{
                                 (char)(25359 ^ 25386),
                                 (char)(11170 ^ 11218),
                                 (char)(16759 ^ 16658),
                                 (char)(31055 ^ 31037),
                                 (char)(21902 ^ 21987),
                                 (char)(20981 ^ 20892),
                                 (char)(13133 ^ 13118),
                                 (char)('螻' ^ '蟈'),
                                 (char)(32317 ^ 32340),
                                 (char)('\ue34f' ^ '\ue320'),
                                 (char)(26131 ^ 26237),
                                 (char)(5842 ^ 5773),
                                 (char)(27266 ^ 27377),
                                 (char)(25163 ^ 25151),
                                 (char)(5611 ^ 5514),
                                 (char)('闳' ^ '閇'),
                                 (char)(5522 ^ 5623),
                                 (char)(19685 ^ 19648)
                              }
                           ),
                           _jvm_bridge_176(this, var2.getAvailableClanHomes().contains(var6), var6.equals(var3))
                        );
                     var4.add(var7);
                     switch (-373816403) {
                        case -373816403:
                           continue;
                        default:
                           throw null;
                     }
                  case 719954935:
                     return var4;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private String _native_api_74(boolean var1, boolean var2) {
      switch ((2991 * 2992 & 1) != 0 ? 1908097062 : -782162647) {
         case -782162647:
            return switch (var1 ? 674632189 : 538505095) {
               case 538505095 -> {
                  switch (var2 ? 1332384121 : -381888622) {
                     case -381888622:
                        yield this.permissionStateNo;
                     case 1332384121:
                        yield this.permissionStateSelectedNo;
                        switch (1098866522) {
                           case 1098866522:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 674632189 -> {
                  switch (var2 ? 1258786380 : 382090297) {
                     case 382090297:
                        yield this.permissionStateYes;
                        switch (517732962) {
                           case 517732962:
                           default:
                              throw null;
                        }
                     case 1258786380:
                        yield this.permissionStateSelectedYes;
                        switch (1061027033) {
                           case 1061027033:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1908097062:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_75(Menu var1, Clan var2) {
      switch ((5811 * 5812 & 1) != 0 ? 2072902960 : 1843956703) {
         case 1843956703:
            int var3 = (Integer)var1.getData(new String(new char[]{(char)('덍' ^ '댽'), (char)(27811 ^ 27842), (char)(23830 ^ 23921), (char)('거' ^ '강')}));
            int var4 = (int)Math.ceil(Double.valueOf((double)var2.getMembers().size()) / Double.valueOf((double)this.freeSlots.size()));

            return ((switch (var3 < var4 ? -606573927 : -647752605) {
               case -647752605 -> 1108930562 ^ 1108930562;
               case -606573927 -> {
                  yield -162709725 + 162709726;
                  switch (-5879121) {
                     case -5879121:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 2072902960:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_76(Menu var1, Clan var2) {
      switch ((7513 * 7514 & 1) != 0 ? 37415449 : -1430398809) {
         case -1430398809:
            int var3 = (Integer)var1.getData(new String(new char[]{(char)(29808 ^ 29696), (char)(4731 ^ 4634), (char)(22723 ^ 22692), (char)(20535 ^ 20562)}));

            return ((switch (var3 > (123775470 ^ -123775469) + ((123775470 & -123775469) << 1) ? 367938690 : 218002113) {
               case 218002113 -> -5800644 + 5800644;
               case 367938690 -> {
                  yield 1334783453 ^ 1334783452;
                  switch (1513217417) {
                     case 1513217417:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 37415449:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_77(String var0, ClansDao var1) {
      switch ((8713 * 8714 & 1) != 0 ? -1999623415 : 1492536840) {
         case -1999623415:
            throw null;
         case 1492536840:
            var1.updateAvailableHomes(var0, "");
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_78(String var0, String var1, ClansDao var2) {
      switch ((9629 * 9630 & 1) != 0 ? -1390507642 : 353386034) {
         case -1390507642:
            throw null;
         case 353386034:
            var2.updateAvailableHomes(var0, var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_79(String var0, ClanPermission var1, boolean var2, ClansDao var3) {
      switch ((4468 * 4469 & 1) != 0 ? -1472096766 : -212010940) {
         case -1472096766:
            throw null;
         case -212010940:
            var3.updatePermission(var0, _jvm_bridge_177(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private static MenuItem _native_api_80(Throwable var0) {
      switch ((1646 * 1647 & 1) != 0 ? -926876269 : 1902564035) {
         case -926876269:
            throw null;
         case 1902564035:
            _jvm_bridge_179(_jvm_bridge_178())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('첷' ^ '좉'),
                        (char)(27329 ^ 28297),
                        (char)('認' ^ '躵'),
                        (char)('꿼' ^ 'ꯍ'),
                        (char)('韈' ^ '鏲'),
                        (char)('\uef3c' ^ '\ueb0c'),
                        (char)(19604 ^ 19636),
                        (char)(5149 ^ 4129),
                        (char)(6204 ^ 7177),
                        (char)(13895 ^ 12922),
                        (char)(25316 ^ 26282),
                        (char)('铆' ^ '铦'),
                        (char)('蝐' ^ '荪'),
                        (char)('\ue17b' ^ '\ue540'),
                        (char)('Ꝗ' ^ 'ꍦ'),
                        (char)('쀷' ^ '쐊'),
                        (char)(27654 ^ 26678)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private MenuItem _native_api_81(AtomicReference var1, String var2, Clan var3, String var4, ClansDao var5) {
      switch ((1192 * 1193 & 1) != 0 ? 759948324 : 2121668516) {
         case 759948324:
            throw null;
         case 2121668516:
            AtomicReference var6 = new AtomicReference<>(this.playerManager.getPlayer(((OfflinePlayer)var1.get()).getName()));
            switch (var6.get() == null ? -294277890 : -1995077445) {
               case -294277890:
                  var6.set(var5.getPlayer(((OfflinePlayer)var1.get()).getName()));
               case -1995077445:
                  ArrayList var7 = new ArrayList();
                  var7.addAll(this.itemLore);
                  var7.addAll(_jvm_bridge_180(this, (Permissible)var6.get(), var2));
                  var7.addAll(_jvm_bridge_181(this, var3.getAvailableClanHomeNames(), (Permissible)var6.get(), var2));

                  String var8 = Optional.ofNullable(var5.getPrefix(var4))
                     .orElse(
                        switch (var3.getOwner().equals(var4) ? -225330428 : 644821746) {
                           case -225330428 -> {
                              yield _jvm_bridge_182(
                                 this.lang,
                                 new String(
                                    new char[]{
                                       (char)('覠' ^ '觃'),
                                       (char)(29029 ^ 28937),
                                       (char)(26473 ^ 26376),
                                       (char)(17761 ^ 17679),
                                       (char)(18748 ^ 18706),
                                       (char)('짇' ^ '즷'),
                                       (char)('뜜' ^ '띮'),
                                       (char)(20305 ^ 20276),
                                       (char)('\uebf6' ^ '\ueb90'),
                                       (char)('\ud9d9' ^ '\ud9b0'),
                                       (char)(5102 ^ 5014),
                                       (char)(5076 ^ 5114),
                                       (char)(12144 ^ 12052),
                                       (char)(24621 ^ 24648),
                                       (char)(5724 ^ 5690),
                                       (char)(27350 ^ 27319),
                                       (char)('\ud815' ^ '\ud860'),
                                       (char)(30087 ^ 30187),
                                       (char)('褩' ^ '襝'),
                                       (char)(16983 ^ 17018),
                                       (char)('뛨' ^ '뚇'),
                                       (char)('뚗' ^ '뛠'),
                                       (char)('茻' ^ '荕'),
                                       (char)('빮' ^ '븋'),
                                       (char)('\ud8ba' ^ '\ud8c8'),
                                       (char)('췸' ^ '췕'),
                                       (char)(21607 ^ 21521),
                                       (char)(4345 ^ 4248),
                                       (char)('쪪' ^ '쫆'),
                                       (char)('쯶' ^ '쮃'),
                                       (char)('ꁸ' ^ 'ꀝ')
                                    }
                                 )
                              );
                              switch (650298239) {
                                 case 650298239:
                                 default:
                                    throw null;
                              }
                           }
                           case 644821746 -> _jvm_bridge_183(this.lang, _str_dc567(4, 500936884));
                           default -> throw null;
                        }
                     );
                  ItemStack var9 = _jvm_bridge_187(
                     _jvm_bridge_186(
                        _jvm_bridge_185(
                           _jvm_bridge_184(
                              new ItemBuilder(Material.PLAYER_HEAD),
                              this.itemName.replace(_str_dc567(5, 1913950095), ((OfflinePlayer)var1.get()).getName()).replace(_str_dc567(6, -800416721), var8)
                           ),
                           (OfflinePlayer)var1.get()
                        ),
                        var7
                     )
                  );
                  final MenuItem var10 = this.menuManager.createItem(var9);
                  var10.setData(_str_dc567(7, 914593978), var2);
                  var10.setData(_str_dc567(1, -80568990), new ArrayList(((Permissible)var6.get()).getAvailableClanHomes()));
                  ClanPermission[] var11 = _jvm_bridge_188();
                  int var12 = var11.length;
                  int var13 = (81105252 ^ -81105252) + ((81105252 & -81105252) << 1);

                  while (true) {
                     switch (var13 < var12 ? 1558032590 : -1806041294) {
                        case -1806041294:
                           Permissible var16 = new Permissible() {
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
                              private static String[] _c_da34ed;
                              private static byte[][] _b_d29622;

                              public Collection<String> getAvailableClanHomes() {
                                 return this._native_api_9();
                              }

                              public boolean hasPermission(ClanPermission var1) {
                                 return this._native_api_10(var1);
                              }

                              private static void _sec_35c293() {
                              }

                              static {
                                 _native_clinit_11();
                              }

                              private static String _str_49c23e(int var0, int var1) {
                                 String var2 = _c_da34ed[var0];
                                 switch (var2 != null ? -1756043096 : 1579360703) {
                                    case -1756043096:
                                       return var2;
                                    case 1579360703:
                                       byte[] var3 = _b_d29622[var0];
                                       byte[] var4 = new byte[var3.length];
                                       byte[] var5 = new byte[]{
                                          81,
                                          -24,
                                          126,
                                          -56,
                                          -124,
                                          69,
                                          6,
                                          -13,
                                          -66,
                                          56,
                                          -22,
                                          33,
                                          107,
                                          -24,
                                          -27,
                                          -6,
                                          -68,
                                          -25,
                                          -11,
                                          -47,
                                          -19,
                                          92,
                                          -69,
                                          -121,
                                          -119,
                                          -43,
                                          83,
                                          24,
                                          -48,
                                          -44,
                                          8,
                                          33
                                       };
                                       int var6 = 0;

                                       while (true) {
                                          switch (var6 < var3.length ? -181192351 : -481729993) {
                                             case -481729993:
                                                String var7 = new String(var4, StandardCharsets.UTF_8);
                                                _c_da34ed[var0] = var7;
                                                return var7;
                                             case -181192351:
                                                var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                                var6++;
                                                switch (-259594841) {
                                                   case -259594841:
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
                                 _b_d29622[0] = new byte[]{-118, -79, -5, -61, 28, 9, -120, -12, 42, 58, 98, 43, -22, -96};
                                 _b_d29622[1] = new byte[]{
                                    0, 1, -35, 81, -51, -88, -15, 106, -17, -60, 88, -74, 38, 9, 70, 115, -93, 9, 67, 72, -66, -95, 30, 18
                                 };
                                 _b_d29622[2] = new byte[]{72, -44, -125, -17, -34, 107, -19, -42, -6};
                                 _b_d29622[3] = new byte[]{-78, 57, 93, 25, 40, -103, 38};
                                 _b_d29622[4] = new byte[]{-45, -97, 32, -65, 18};
                                 _b_d29622[5] = new byte[]{1, -21, -1, -39, -44, 71};
                              }

                              private Collection<String> _native_api_9() {
                                 switch ((2253 * 2254 & 1) != 0 ? -1333018525 : -102506442) {
                                    case -1333018525:
                                       throw null;
                                    case -102506442:
                                       return (List)var10.getData(
                                          new String(
                                             new char[]{
                                                (char)('ꢳ' ^ '꣒'),
                                                (char)('鲸' ^ '鳎'),
                                                (char)('ꕏ' ^ 'ꔮ'),
                                                (char)('엟' ^ '얶'),
                                                (char)(16310 ^ 16346),
                                                (char)(26041 ^ 26072),
                                                (char)(30859 ^ 30953),
                                                (char)(25111 ^ 25211),
                                                (char)('ꡢ' ^ 'ꠇ'),
                                                (char)('\ued68' ^ '\ued20'),
                                                (char)('쉶' ^ '숙'),
                                                (char)('캕' ^ '컸'),
                                                (char)('\uef92' ^ '\ueff7'),
                                                (char)('葾' ^ '萍')
                                             }
                                          )
                                       );
                                    default:
                                       throw null;
                                 }
                              }

                              private boolean _native_api_10(ClanPermission var1) {
                                 switch ((5273 * 5274 & 1) != 0 ? -1100747031 : -285338100) {
                                    case -1100747031:
                                       throw null;
                                    case -285338100:
                                       MenuItem var10000 = var10;
                                       String var2 = _jvm_bridge_12(var1);
                                       return (Boolean)var10000.getData(
                                          new String(
                                                new char[]{(char)('끉' ^ '뀹'), (char)('잶' ^ '쟓'), (char)(8306 ^ 8192), (char)(27032 ^ 27125), (char)('옛' ^ '옻')}
                                             )
                                             + var2
                                       );
                                    default:
                                       throw null;
                                 }
                              }

                              private static void _native_clinit_11() {
                                 _c_da34ed = new String[6];
                                 _b_d29622 = new byte[6][];
                                 _str_chunk_0();
                                 _sec_35c293();
                              }

                              private static String _jvm_bridge_12(ClanPermission var0) {
                                 return var0.name();
                              }
                           };
                           var10.onClick(_jvm_bridge_190(this, var3, var10, var16, var4, var6));
                           return var10;
                        case 1558032590:
                           ClanPermission var14 = var11[var13];
                           String var15 = _jvm_bridge_189(var14);
                           var10.setData(_str_dc567(8, -1799517030) + var15, ((Permissible)var6.get()).hasPermission(var14));
                           var13++;
                           switch (270679480) {
                              case 270679480:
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
         default:
            throw null;
      }
   }

   private void _native_api_82(Clan var1, MenuItem var2, Permissible var3, String var4, AtomicReference var5, InventoryClickEvent var6) {
      switch ((79 * 80 & 1) != 0 ? -317580984 : -1530365212) {
         case -1530365212:
            ClanPlayer var7 = this.playerManager.getPlayer(var6.getWhoClicked().getName());
            switch (var7.hasPermission(ClanPermission.TOGGLE_MEMBER_PERMISSION) ? 1266185377 : 383617107) {
               case 383617107:
                  return;
               case 1266185377:
                  switch (var6.getClick() == ClickType.RIGHT ? -1779975196 : -1663792635) {
                     case -1779975196:
                        List var8 = Arrays.stream(_jvm_bridge_191()).map(_jvm_bridge_192()).collect(Collectors.toList());
                        var8.addAll(var1.getAvailableClanHomeNames());
                        String var9 = (String)var2.getData(_str_dc567(7, 914593978));
                        int var10 = var8.indexOf(var9);

                        var9 = switch (var10 >= 0 ? -132587491 : -959886138) {
                           case -132587491 -> {
                              switch (var10 != var8.size() - (-212982267 + 212982268) ? -2039405655 : -1075192785) {
                                 case -2039405655:
                                    yield (String)var8.get(var10 + (53433395 ^ -53433394) + ((53433395 & -53433394) << 1));
                                    switch (1847719598) {
                                       case 1847719598:
                                       default:
                                          throw null;
                                    }
                                 case -1075192785:
                                    break;
                                 default:
                                    throw null;
                              }
                           }
                           case -959886138 -> (String)var8.get(740211095 ^ 740211095);
                           default -> throw null;
                        };
                        ItemStack var11 = _jvm_bridge_193(this, var2, var1.getAvailableClanHomeNames(), var3, var9);
                        var6.getClickedInventory().setItem(var6.getSlot(), var11);
                        var2.setData(_str_dc567(7, 914593978), var9);
                     case -1663792635:
                        switch (var6.getClick() == ClickType.SHIFT_LEFT ? -436311766 : -103597298) {
                           case -436311766:
                              ClanPermission[] var13 = _jvm_bridge_194();
                              int var17 = var13.length;
                              int var21 = -201302777 + 201302777;

                              label238:
                              while (true) {
                                 switch (var21 < var17 ? -995597734 : 1741720457) {
                                    case -995597734:
                                       ClanPermission var26 = var13[var21];
                                       String var12 = _jvm_bridge_195(var26);
                                       switch (var2.getData(_str_dc567(8, -1799517030) + var12) ? 154297390 : -1164739611) {
                                          case -1164739611:
                                             var21++;
                                             switch (774660536) {
                                                case 774660536:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 154297390:
                                             switch (663061569) {
                                                case 663061569:
                                                   break label238;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 1741720457:
                                       break label238;
                                    default:
                                       throw null;
                                 }
                              }

                              List var14 = (List)var2.getData(_str_dc567(1, -80568990));
                              Iterator var18 = var1.getAvailableClanHomeNames().iterator();

                              label227:
                              while (true) {
                                 switch (var18.hasNext() ? -1445660478 : 1847917479) {
                                    case -1445660478:
                                       String var22 = (String)var18.next();
                                       switch (var14.contains(var22) ? 931412100 : -220499586) {
                                          case -220499586:
                                             switch (-409312024) {
                                                case -409312024:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 931412100:
                                             switch (-1105929935) {
                                                case -1105929935:
                                                   break label227;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 1847917479:
                                       break label227;
                                    default:
                                       throw null;
                                 }
                              }

                              _jvm_bridge_196(
                                 this, var4, var1, var2, (Permissible)var5.get(), (((119670101 ^ -119670100) + ((119670101 & -119670100) << 1)) != 0)
                              );
                              String var19 = (String)var2.getData(_str_dc567(7, 914593978));
                              ItemStack var23 = _jvm_bridge_197(this, var2, var1.getAvailableClanHomeNames(), var3, var19);
                              var6.getClickedInventory().setItem(var6.getSlot(), var23);
                              var2.setData(_str_dc567(7, 914593978), var19);
                           case -103597298:
                              switch (var6.getClick() == ClickType.LEFT ? 783302128 : -1354233212) {
                                 case -1354233212:
                                    return;
                                 case 783302128:
                                    String var20;
                                    List var15 = Arrays.stream(_jvm_bridge_198()).map(_jvm_bridge_199()).collect(Collectors.toList());
                                    var15.addAll(var3.getAvailableClanHomes());
                                    var20 = (String)var2.getData(_str_dc567(7, 914593978));
                                    label179:
                                    switch (_jvm_bridge_200(ClanPermission.class, var20) ? 2119819029 : 1985542925) {
                                       case 1985542925:
                                          switch (var1.getAvailableClanHomeNames().contains(var20) ? 140931820 : 1528571885) {
                                             case 140931820:
                                                boolean var25 = var3.getAvailableClanHomes().contains(var20);
                                                label151:
                                                switch (var25 ? -1477411650 : 1277560775) {
                                                   case -1477411650:
                                                      ((List)var2.getData(_str_dc567(1, -80568990))).remove(var20);
                                                      switch (var5.get() instanceof ClanPlayer ? -486902665 : -1815107969) {
                                                         case -1815107969:
                                                            break label151;
                                                         case -486902665:
                                                            ((ClanPlayer)var5.get()).removeAvailableHome(var20);
                                                            switch (1697973433) {
                                                               case 1697973433:
                                                                  break label151;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1277560775:
                                                      ((List)var2.getData(_str_dc567(1, -80568990))).add(var20);
                                                      switch (var5.get() instanceof ClanPlayer ? 957177929 : 310096928) {
                                                         case 310096928:
                                                            break label151;
                                                         case 957177929:
                                                            ((ClanPlayer)var5.get()).addAvailableHome(var20);
                                                            break label151;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }

                                                switch (!(var5.get() instanceof ClanPlayer) ? -554779144 : -207724224) {
                                                   case -554779144:
                                                      this.executor
                                                         .useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_206(var2, var4))
                                                         .exceptionally(_jvm_bridge_207());
                                                   case -207724224:
                                                      break label179;
                                                   default:
                                                      throw null;
                                                }
                                             case 1528571885:
                                                break label179;
                                             default:
                                                throw null;
                                          }
                                       case 2119819029:
                                          ClanPermission var24 = _jvm_bridge_201(var20);
                                          String var28 = _jvm_bridge_202(var24);
                                          boolean var27 = (Boolean)var2.getData(_str_dc567(8, -1799517030) + var28);
                                          var28 = _jvm_bridge_203(var24);

                                          String var10001 = _str_dc567(8, -1799517030) + var28;

                                          var2.setData(var10001, Boolean.valueOf(((switch (!var27 ? 872441247 : -1858164347) {
                                             case -1858164347 -> -243178391 + 243178391;
                                             case 872441247 -> {
                                                yield (81272655 ^ -81272654) + ((81272655 & -81272654) << 1);
                                                switch (-178397428) {
                                                   case -178397428:
                                                   default:
                                                      throw null;
                                                }
                                             }
                                             default -> throw null;
                                          }) != 0)));
                                          label169:
                                          switch (var5.get() instanceof ClanPlayer ? -909268180 : 648578800) {
                                             case -909268180:
                                                ClanPlayer var30 = (ClanPlayer)var5.get();

                                                var30.setPermission(var24, ((switch (!var27 ? 736677145 : 1376001043) {
                                                   case 736677145 -> {
                                                      yield (130025924 ^ -130025923) + ((130025924 & -130025923) << 1);
                                                      switch (-1766722848) {
                                                         case -1766722848:
                                                         default:
                                                            throw null;
                                                      }
                                                   }
                                                   case 1376001043 -> -1289020094 ^ -1289020094;
                                                   default -> throw null;
                                                }) != 0));
                                                switch (-612761518) {
                                                   case -612761518:
                                                      break label169;
                                                   default:
                                                      throw null;
                                                }
                                             case 648578800:
                                                this.executor
                                                   .useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_204(var4, var24, var27))
                                                   .exceptionally(_jvm_bridge_205());
                                                break;
                                             default:
                                                throw null;
                                          }

                                          switch (-296830503) {
                                             case -296830503:
                                                break label179;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }

                                    var6.getClickedInventory()
                                       .setItem(var6.getSlot(), _jvm_bridge_208(this, var2, var1.getAvailableClanHomeNames(), var3, var20));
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
         case -317580984:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_83(Throwable var0) {
      switch ((5329 * 5330 & 1) != 0 ? 2023073208 : 1909330506) {
         case 1909330506:
            _jvm_bridge_210(_jvm_bridge_209())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('\udd47' ^ '\ud979'),
                        (char)('쐙' ^ '쁑'),
                        (char)(20022 ^ 18958),
                        (char)(6723 ^ 7794),
                        (char)(17586 ^ 16520),
                        (char)('\ue279' ^ '\ue649'),
                        (char)('쯶' ^ '쯖'),
                        (char)('\ud969' ^ '\udd55'),
                        (char)(22727 ^ 23794),
                        (char)(31274 ^ 32279),
                        (char)('蹩' ^ '訧'),
                        (char)('ꧫ' ^ '꧋'),
                        (char)(26831 ^ 27893),
                        (char)('\ue615' ^ '\ue22e'),
                        (char)(30447 ^ 29407),
                        (char)('쓬' ^ '샑'),
                        (char)(31161 ^ 32137)
                     }
                  ),
                  var0
               );
            return null;
         case 2023073208:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_84(MenuItem var0, String var1, ClansDao var2) {
      switch ((1130 * 1131 & 1) != 0 ? -1899739124 : 937608305) {
         case -1899739124:
            throw null;
         case 937608305:
            List var3 = (List)var0.getData(
               new String(
                  new char[]{
                     (char)('飞' ^ '颿'),
                     (char)('ꁫ' ^ 'ꀝ'),
                     (char)('\ue0ea' ^ '\ue08b'),
                     (char)('雔' ^ '隽'),
                     (char)(17693 ^ 17777),
                     (char)(5477 ^ 5380),
                     (char)(16803 ^ 16833),
                     (char)('껏' ^ '꺣'),
                     (char)(8818 ^ 8727),
                     (char)(14813 ^ 14741),
                     (char)('럁' ^ '랮'),
                     (char)('蘎' ^ '虣'),
                     (char)('롨' ^ '렍'),
                     (char)(29928 ^ 29851)
                  }
               )
            );
            var2.updateAvailableHomes(var1, _jvm_bridge_211(var3, new String(new char[]{(char)(6522 ^ 6490)})));
            return;
         default:
            throw null;
      }
   }

   private static Void _native_api_85(Throwable var0) {
      switch ((2285 * 2286 & 1) != 0 ? -1822479452 : 1524092587) {
         case -1822479452:
            throw null;
         case 1524092587:
            _jvm_bridge_213(_jvm_bridge_212())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(12147 ^ 11085),
                        (char)('譢' ^ '輪'),
                        (char)('\uebc0' ^ '\ueff8'),
                        (char)('襑' ^ '赠'),
                        (char)('请' ^ '迍'),
                        (char)('輱' ^ '謁'),
                        (char)('\uee3d' ^ '\uee1d'),
                        (char)('쐻' ^ '쀇'),
                        (char)('륝' ^ '뵨'),
                        (char)(23057 ^ 24108),
                        (char)(26465 ^ 25391),
                        (char)('鮄' ^ '鮤'),
                        (char)(32484 ^ 31454),
                        (char)(20849 ^ 21834),
                        (char)(25354 ^ 26426),
                        (char)(10976 ^ 11997),
                        (char)(21035 ^ 22043)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private static void _native_api_86(String var0, ClanPermission var1, boolean var2, ClansDao var3) {
      switch ((1052 * 1053 & 1) != 0 ? 21169494 : 945467405) {
         case 21169494:
            throw null;
         case 945467405:
            var3.updatePermission(var0, _jvm_bridge_214(var1), ((switch (!var2 ? 1020711740 : 678567173) {
               case 678567173 -> (24924283 ^ -24924283) + ((24924283 & -24924283) << 1);
               case 1020711740 -> {
                  yield 1583541903 ^ 1583541902;
                  switch (1766900703) {
                     case 1766900703:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0));
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_87(ClanPermission var0) {
      switch ((8566 * 8567 & 1) != 0 ? -1912455344 : -1094003680) {
         case -1912455344:
            throw null;
         case -1094003680:
            return _jvm_bridge_215(var0);
         default:
            throw null;
      }
   }

   private static String _native_api_88(ClanPermission var0) {
      switch ((8637 * 8638 & 1) != 0 ? 717750861 : -919506574) {
         case -919506574:
            return _jvm_bridge_216(var0);
         case 717750861:
            throw null;
         default:
            throw null;
      }
   }

   private MenuItem _native_api_89(String var1, Clan var2, AtomicReference var3, ClansDao var4) {
      switch ((8987 * 8988 & 1) != 0 ? -702562472 : 1294959254) {
         case -702562472:
            throw null;
         case 1294959254:
            String var5 = Optional.ofNullable(var4.getPrefix(var1))
               .orElse(
                  switch (var2.getOwner().equals(var1) ? 906299847 : 1572842403) {
                     case 906299847 -> {
                        yield _jvm_bridge_217(
                           this.lang,
                           new String(
                              new char[]{
                                 (char)(10271 ^ 10364),
                                 (char)(30091 ^ 30183),
                                 (char)('흳' ^ '휒'),
                                 (char)('익' ^ '윛'),
                                 (char)(7620 ^ 7658),
                                 (char)(19250 ^ 19266),
                                 (char)('\uebba' ^ '\uebc8'),
                                 (char)('ꌱ' ^ 'ꍔ'),
                                 (char)(16052 ^ 16082),
                                 (char)('\ue848' ^ '\ue821'),
                                 (char)(25620 ^ 25708),
                                 (char)('\uda94' ^ '\udaba'),
                                 (char)('ꃌ' ^ 'ꂨ'),
                                 (char)(13452 ^ 13545),
                                 (char)(10039 ^ 10065),
                                 (char)('\ud8b8' ^ '\ud8d9'),
                                 (char)('궀' ^ '귵'),
                                 (char)('럎' ^ '랢'),
                                 (char)(12796 ^ 12680),
                                 (char)('퍠' ^ '퍍'),
                                 (char)('\udc0d' ^ '\udc62'),
                                 (char)(7775 ^ 7720),
                                 (char)('숁' ^ '쉯'),
                                 (char)(31447 ^ 31410),
                                 (char)(9000 ^ 9050),
                                 (char)(26448 ^ 26493),
                                 (char)('썛' ^ '쌭'),
                                 (char)('범' ^ '복'),
                                 (char)('톕' ^ '퇹'),
                                 (char)('쇋' ^ '솾'),
                                 (char)('졨' ^ '젍')
                              }
                           )
                        );
                        switch (-880223450) {
                           case -880223450:
                           default:
                              throw null;
                        }
                     }
                     case 1572842403 -> _jvm_bridge_218(this.lang, _str_dc567(4, 500936884));
                     default -> throw null;
                  }
               );
            ItemStack var6 = _jvm_bridge_222(
               _jvm_bridge_221(
                  _jvm_bridge_220(
                     _jvm_bridge_219(
                        new ItemBuilder(Material.PLAYER_HEAD),
                        this.itemName.replace(_str_dc567(5, 1913950095), ((OfflinePlayer)var3.get()).getName()).replace(_str_dc567(6, -800416721), var5)
                     ),
                     this.itemLoreOwner
                  ),
                  (OfflinePlayer)var3.get()
               )
            );
            return this.menuManager.createItem(var6);
         default:
            throw null;
      }
   }

   private static MenuItem _native_api_90(Throwable var0) {
      switch ((9806 * 9807 & 1) != 0 ? 1560356819 : -294220381) {
         case -294220381:
            _jvm_bridge_224(_jvm_bridge_223())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('ꙋ' ^ 'ꉵ'),
                        (char)('\ud9a8' ^ '\udde0'),
                        (char)(8857 ^ 9889),
                        (char)(11069 ^ 12044),
                        (char)(31701 ^ 32751),
                        (char)('誒' ^ '躢'),
                        (char)(8042 ^ 8010),
                        (char)('\ued8b' ^ '\ue9b7'),
                        (char)(26269 ^ 25256),
                        (char)('됐' ^ '뀭'),
                        (char)(8709 ^ 9803),
                        (char)('\ude08' ^ '\ude28'),
                        (char)('\ue5f8' ^ '\ue1c2'),
                        (char)(9182 ^ 10213),
                        (char)(6417 ^ 7457),
                        (char)('\ue3f7' ^ '\ue7ca'),
                        (char)('\uea63' ^ '\uee53')
                     }
                  ),
                  var0
               );
            return null;
         case 1560356819:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_91(Menu var0, int var1, MenuItem var2, Throwable var3) {
      switch ((5620 * 5621 & 1) != 0 ? 314718718 : 382718083) {
         case 314718718:
            throw null;
         case 382718083:
            var0.setItem(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_92(Menu var0, Integer var1) {
      switch ((2411 * 2412 & 1) != 0 ? 370066409 : 211802346) {
         case 211802346:
            var0.setItem(var1, null);
            return;
         case 370066409:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_93(Menu var1, Clan var2, Integer var3, String var4) {
      switch ((2563 * 2564 & 1) != 0 ? -1301848672 : 641273629) {
         case -1301848672:
            throw null;
         case 641273629:
            Pair var5 = this.itemsMap.get(var4);
            switch (var5 != null ? -884261432 : 373060115) {
               case -884261432:
                  ItemStack var6 = _jvm_bridge_226((ItemBuilder)_jvm_bridge_225(var5));
                  switch (var6 == null ? -491331146 : 955347715) {
                     case -491331146:
                        var6 = new ItemStack(Material.AIR);
                     case 955347715:
                        MenuItem var7 = this.menuManager.createItem(var6, _jvm_bridge_227());
                        switch (_jvm_bridge_228(var5) == ClanMemberMenu.Action.NEXT ? -1152444695 : 666168420) {
                           case -1152444695:
                              ItemBuilder var8 = switch (_jvm_bridge_229(this, var1, var2) ? -714825208 : 1081831805) {
                                 case -714825208 -> {
                                    yield this.nextPageExist;
                                    switch (-307227081) {
                                       case -307227081:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1081831805 -> this.nextPageNotExist;
                                 default -> throw null;
                              };
                              var1.getInventory().setItem(var3, _jvm_bridge_230(var8).clone());
                              switch (_jvm_bridge_231(var8) != null ? -890835654 : 1557486168) {
                                 case -890835654:
                                    var7.clickSound(_jvm_bridge_232(var8));
                                 case 1557486168:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 666168420:
                              switch (_jvm_bridge_233(var5) == ClanMemberMenu.Action.BACK ? 1056646302 : 522370074) {
                                 case 522370074:
                                    return;
                                 case 1056646302:
                                    ItemBuilder var9 = switch (_jvm_bridge_234(this, var1, var2) ? -1201744507 : -1475599455) {
                                       case -1475599455 -> this.previousPageNotExist;
                                       case -1201744507 -> {
                                          yield this.previousPageExist;
                                          switch (-1746375340) {
                                             case -1746375340:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };
                                    var1.getInventory().setItem(var3, _jvm_bridge_235(var9).clone());
                                    switch (_jvm_bridge_236(var9) != null ? -1551940017 : -77832242) {
                                       case -1551940017:
                                          var7.clickSound(_jvm_bridge_237(var9));
                                          return;
                                       case -77832242:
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
               case 373060115:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_94(InventoryClickEvent var0) {
   }

   private void _native_api_95(Supplier var1, Clan var2, Menu var3, Integer var4, String var5) {
      switch ((5469 * 5470 & 1) != 0 ? -303264688 : 1602009670) {
         case -303264688:
            throw null;
         case 1602009670:
            Pair var6 = this.itemsMap.get(var5);
            switch (var6 != null ? -1540031840 : 2062617888) {
               case -1540031840:
                  Sound var7 = _jvm_bridge_239((ItemBuilder)_jvm_bridge_238(var6));
                  ItemStack var8 = _jvm_bridge_241((ItemBuilder)_jvm_bridge_240(var6));
                  switch (var8 == null ? -1435120334 : 583650027) {
                     case -1435120334:
                        var8 = new ItemStack(Material.AIR);
                     case 583650027:
                        MenuItem var9 = this.menuManager.createItem(var8, _jvm_bridge_242(this, var6, var1, var2, var3));
                        var3.setItem(var4, var9);
                        switch (var7 != null ? -1226939593 : 1581376325) {
                           case -1226939593:
                              var9.clickSound(var7);
                           case 1581376325:
                              _jvm_bridge_243(this, var3, var2);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2062617888:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_96(Pair var1, Supplier var2, Clan var3, Menu var4, InventoryClickEvent var5) {
      switch ((1523 * 1524 & 1) != 0 ? -371277690 : -1589946020) {
         case -1589946020:
            label66:
            switch (_jvm_bridge_245((ClanMemberMenu.Action)_jvm_bridge_244(var1))) {
               case 1:
                  switch (var2 != null ? -320532355 : 352054614) {
                     case -320532355:
                        ((Menu)var2.get()).open((Player)var5.getWhoClicked());
                        switch (-500987236) {
                           case -500987236:
                              break label66;
                           default:
                              throw null;
                        }
                     case 352054614:
                        break label66;
                     default:
                        throw null;
                  }
               case 2:
                  switch (var3.getMembers().size() <= this.freeSlots.size() ? 1011848656 : -174583972) {
                     case -174583972:
                        int var6 = (Integer)var4.getData(
                           new String(new char[]{(char)(25093 ^ 25205), (char)('\ue86d' ^ '\ue80c'), (char)(25143 ^ 25168), (char)(8302 ^ 8203)})
                        );
                        switch (var6 == (223200096 ^ -223200095) + ((223200096 & -223200095) << 1) ? 1833060397 : -1677131158) {
                           case -1677131158:
                              var4.setData(
                                 new String(new char[]{(char)('켺' ^ '콊'), (char)('\ue227' ^ '\ue246'), (char)(25406 ^ 25433), (char)(19341 ^ 19432)}),
                                 var6 - (-104499241 + 104499242)
                              );
                              _jvm_bridge_246(this, var4, var3);
                              switch (1400110530) {
                                 case 1400110530:
                                    break label66;
                                 default:
                                    throw null;
                              }
                           case 1833060397:
                              return;
                           default:
                              throw null;
                        }
                     case 1011848656:
                        return;
                     default:
                        throw null;
                  }
               case 3:
                  label49:
                  switch (var3.getMembers().size() <= this.freeSlots.size() ? -2003196635 : -1222247426) {
                     case -2003196635:
                        return;
                     case -1222247426:
                        int var7 = (Integer)var4.getData(
                           new String(new char[]{(char)(23162 ^ 23050), (char)(10170 ^ 10203), (char)(31228 ^ 31131), (char)('\ud884' ^ '\ud8e1')})
                        );
                        int var8 = (int)Math.ceil(Double.valueOf((double)var3.getMembers().size()) / Double.valueOf((double)this.freeSlots.size()));
                        switch (var7 == var8 ? -381283217 : -1207035255) {
                           case -1207035255:
                              var4.setData(
                                 new String(new char[]{(char)('\udb06' ^ '\udb76'), (char)(30687 ^ 30654), (char)(7600 ^ 7639), (char)(28766 ^ 28731)}),
                                 var7 + -17535948 + 17535949
                              );
                              _jvm_bridge_247(this, var4, var3);
                              break label49;
                           case -381283217:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
            }

            _jvm_bridge_248(this, var4, var3);
            return;
         case -371277690:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_97(InventoryClickEvent var0) {
      switch ((9342 * 9343 & 1) != 0 ? 2094165840 : 657850431) {
         case 657850431:
            var0.setCancelled(((-161303654 + 161303655) != 0));
            return;
         case 2094165840:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_98(Integer var1, String var2) {
      switch ((9106 * 9107 & 1) != 0 ? 962292048 : -2001783070) {
         case -2001783070:
            switch (!this.itemsMap.containsKey(var2) ? -33561563 : 1474190225) {
               case -33561563:
                  this.freeSlots.add(var1);
               case 1474190225:
                  return;
               default:
                  throw null;
            }
         case 962292048:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_99(Integer var1, String var2) {
      switch ((3742 * 3743 & 1) != 0 ? -1392555958 : -490521358) {
         case -1392555958:
            throw null;
         case -490521358:
            switch (!this.itemsMap.containsKey(var2) ? 1604519549 : -1104698577) {
               case 1604519549:
                  this.freeSlots.add(var1);
               case -1104698577:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_100(ClanMemberMenu var0) {
      return (var1, var2) -> this._native_api_99(var1, var2);
   }

   private static BiConsumer _jvm_bridge_101(ClanMemberMenu var0) {
      return (var1, var2) -> this._native_api_98(var1, var2);
   }

   private static Consumer _jvm_bridge_102() {
      return var0 -> _native_api_97(var0);
   }

   private static BiConsumer _jvm_bridge_103(ClanMemberMenu var0, Supplier var1, Clan var2, Menu var3) {
      return (var4, var5) -> this._native_api_95(var1, var2, var3, var4, var5);
   }

   private static BiConsumer _jvm_bridge_104(ClanMemberMenu var0, Menu var1, Clan var2) {
      return (var3, var4) -> this._native_api_93(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_105(Menu var0) {
      return var1 -> _native_api_92(var0, var1);
   }

   private static BiConsumer _jvm_bridge_106(Menu var0, int var1) {
      return (var2, var3) -> _native_api_91(var0, var1, var2, var3);
   }

   private static Function _jvm_bridge_107() {
      return var0 -> _native_api_90(var0);
   }

   private static ExtensionCallback _jvm_bridge_108(ClanMemberMenu var0, String var1, Clan var2, AtomicReference var3) {
      return var4 -> this._native_api_89(var1, var2, var3, var4);
   }

   private static ExtensionCallback _jvm_bridge_109(ClanMemberMenu var0, AtomicReference var1, String var2, Clan var3, String var4) {
      return var5 -> this._native_api_81(var1, var2, var3, var4, var5);
   }

   private static Function _jvm_bridge_110() {
      return var0 -> _native_api_80(var0);
   }

   private static ExtensionConsumer _jvm_bridge_111(String var0, ClanPermission var1, boolean var2) {
      return var3 -> _native_api_79(var0, var1, var2, var3);
   }

   private static ExtensionConsumer _jvm_bridge_112(String var0, String var1) {
      return var2 -> _native_api_78(var0, var1, var2);
   }

   private static ExtensionConsumer _jvm_bridge_113(String var0) {
      return var1 -> _native_api_77(var0, var1);
   }

   private static Consumer _jvm_bridge_114(ClanMemberMenu var0, Clan var1, MenuItem var2, Permissible var3, String var4, AtomicReference var5) {
      return var6 -> this._native_api_82(var1, var2, var3, var4, var5, var6);
   }

   private static Function _jvm_bridge_115() {
      return var0 -> _native_api_88(var0);
   }

   private static Function _jvm_bridge_116() {
      return var0 -> _native_api_87(var0);
   }

   private static ExtensionConsumer _jvm_bridge_117(String var0, ClanPermission var1, boolean var2) {
      return var3 -> _native_api_86(var0, var1, var2, var3);
   }

   private static Function _jvm_bridge_118() {
      return var0 -> _native_api_85(var0);
   }

   private static ExtensionConsumer _jvm_bridge_119(MenuItem var0, String var1) {
      return var2 -> _native_api_84(var0, var1, var2);
   }

   private static Function _jvm_bridge_120() {
      return var0 -> _native_api_83(var0);
   }

   private static Consumer _jvm_bridge_121() {
      return var0 -> _native_api_94(var0);
   }

   private static Consumer _jvm_bridge_122(ClanMemberMenu var0, Pair var1, Supplier var2, Clan var3, Menu var4) {
      return var5 -> this._native_api_96(var1, var2, var3, var4, var5);
   }

   private static void _native_clinit_123() {
      _c_ed2b10 = new String[15];
      _b_2c166a = new byte[15][];
      _str_chunk_0();
      _sec_2fb328();
   }

   private static String _jvm_bridge_124(ClanMemberMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_125(ClanMemberMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_126(ClanMemberMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static String _jvm_bridge_127(ClanMemberMenuConfig var0, boolean var1) {
      return var0.getPermissionState(var1);
   }

   private static String _jvm_bridge_128(ClanMemberMenuConfig var0, boolean var1) {
      return var0.getPermissionState(var1);
   }

   private static String _jvm_bridge_129(ClanMemberMenuConfig var0, boolean var1) {
      return var0.getPermissionStateSelected(var1);
   }

   private static String _jvm_bridge_130(ClanMemberMenuConfig var0, boolean var1) {
      return var0.getPermissionStateSelected(var1);
   }

   private static String _jvm_bridge_131(ClanMemberMenuConfig var0) {
      return var0.getPermissionLineBase();
   }

   private static String _jvm_bridge_132(ClanMemberMenuConfig var0) {
      return var0.getPermissionLineSelected();
   }

   private static EnumMap _jvm_bridge_133(ClanMemberMenuConfig var0) {
      return var0.getPermissionNames();
   }

   private static String _jvm_bridge_134(ClanMemberMenuConfig var0) {
      return var0.homeLineName();
   }

   private static String _jvm_bridge_135(ClanMemberMenuConfig var0) {
      return var0.homeLineNameSelected();
   }

   private static String _jvm_bridge_136(ClanMemberMenuConfig var0) {
      return var0.getMemberItemName();
   }

   private static List _jvm_bridge_137(ClanMemberMenuConfig var0) {
      return var0.getMemberItemLore();
   }

   private static List _jvm_bridge_138(ClanMemberMenuConfig var0) {
      return var0.getMemberItemOwnerLore();
   }

   private static ItemBuilder _jvm_bridge_139(ClanMemberMenuConfig var0) {
      return var0.getNextPageExist();
   }

   private static ItemBuilder _jvm_bridge_140(ClanMemberMenuConfig var0) {
      return var0.getNextPageNotExist();
   }

   private static ItemBuilder _jvm_bridge_141(ClanMemberMenuConfig var0) {
      return var0.getPreviousPageExist();
   }

   private static ItemBuilder _jvm_bridge_142(ClanMemberMenuConfig var0) {
      return var0.getPreviousPageNotExist();
   }

   private static BiConsumer _jvm_bridge_143(ClanMemberMenu var0) {
      return _lambda_bridge_37(var0);
   }

   private static Consumer _jvm_bridge_144() {
      return _lambda_bridge_38();
   }

   private static void _jvm_bridge_145(ClanMemberMenu var0, Menu var1, Clan var2) {
      var0.fillMembers(var1, var2);
   }

   private static BiConsumer _jvm_bridge_146(ClanMemberMenu var0, Supplier var1, Clan var2, Menu var3) {
      return _lambda_bridge_39(var0, var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_147(ClanMemberMenu var0, Menu var1, Clan var2) {
      return _lambda_bridge_40(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_148(Menu var0) {
      return _lambda_bridge_41(var0);
   }

   private static ClanPermission[] _jvm_bridge_149() {
      return ClanPermission.values();
   }

   private static String _jvm_bridge_150(ClanPermission var0) {
      return var0.name();
   }

   private static CompletionStage _jvm_bridge_151(ClanMemberMenu var0, String var1, Clan var2, String var3) {
      return var0.getItem(var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_152(Menu var0, int var1) {
      return _lambda_bridge_42(var0, var1);
   }

   private static Function _jvm_bridge_153() {
      return _lambda_bridge_43();
   }

   private static ExtensionCallback _jvm_bridge_154(ClanMemberMenu var0, String var1, Clan var2, AtomicReference var3) {
      return _lambda_bridge_44(var0, var1, var2, var3);
   }

   private static ExtensionCallback _jvm_bridge_155(ClanMemberMenu var0, AtomicReference var1, String var2, Clan var3, String var4) {
      return _lambda_bridge_45(var0, var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_156() {
      return _lambda_bridge_46();
   }

   private static ClanPermission[] _jvm_bridge_157() {
      return ClanPermission.values();
   }

   private static String _jvm_bridge_158(ClanPermission var0) {
      return var0.name();
   }

   private static ExtensionConsumer _jvm_bridge_159(String var0, ClanPermission var1, boolean var2) {
      return _lambda_bridge_47(var0, var1, var2);
   }

   private static ExtensionConsumer _jvm_bridge_160(String var0, String var1) {
      return _lambda_bridge_48(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_161(String var0) {
      return _lambda_bridge_49(var0);
   }

   private static List _jvm_bridge_162(ClanMemberMenu var0, Permissible var1, String var2) {
      return var0.getPermLines(var1, var2);
   }

   private static List _jvm_bridge_163(ClanMemberMenu var0, Collection var1, Permissible var2, String var3) {
      return var0.getHomePermLines(var1, var2, var3);
   }

   private static ItemBuilder _jvm_bridge_164(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemStack _jvm_bridge_165(ItemBuilder var0) {
      return var0.build();
   }

   private static ClanPermission[] _jvm_bridge_166() {
      return ClanPermission.values();
   }

   private static ClansPlugin _jvm_bridge_167() {
      return ClansPlugin.getInstance();
   }

   private static ClansConfig _jvm_bridge_168(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static boolean _jvm_bridge_169(ClansConfig var0) {
      return var0.isClanChatEnabled();
   }

   private static String _jvm_bridge_170(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_171(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_172(ClanMemberMenu var0, boolean var1, boolean var2) {
      return var0.getPermissionState(var1, var2);
   }

   private static String _jvm_bridge_173(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_174(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_175(ClanMemberMenu var0, boolean var1, boolean var2) {
      return var0.getPermissionState(var1, var2);
   }

   private static String _jvm_bridge_176(ClanMemberMenu var0, boolean var1, boolean var2) {
      return var0.getPermissionState(var1, var2);
   }

   private static String _jvm_bridge_177(ClanPermission var0) {
      return var0.name();
   }

   private static ClansPlugin _jvm_bridge_178() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_179(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static List _jvm_bridge_180(ClanMemberMenu var0, Permissible var1, String var2) {
      return var0.getPermLines(var1, var2);
   }

   private static List _jvm_bridge_181(ClanMemberMenu var0, Collection var1, Permissible var2, String var3) {
      return var0.getHomePermLines(var1, var2, var3);
   }

   private static String _jvm_bridge_182(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_183(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ItemBuilder _jvm_bridge_184(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_185(ItemBuilder var0, OfflinePlayer var1) {
      return var0.setOwner(var1);
   }

   private static ItemBuilder _jvm_bridge_186(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemStack _jvm_bridge_187(ItemBuilder var0) {
      return var0.build();
   }

   private static ClanPermission[] _jvm_bridge_188() {
      return ClanPermission.values();
   }

   private static String _jvm_bridge_189(ClanPermission var0) {
      return var0.name();
   }

   private static Consumer _jvm_bridge_190(ClanMemberMenu var0, Clan var1, MenuItem var2, Permissible var3, String var4, AtomicReference var5) {
      return _lambda_bridge_50(var0, var1, var2, var3, var4, var5);
   }

   private static ClanPermission[] _jvm_bridge_191() {
      return ClanPermission.values();
   }

   private static Function _jvm_bridge_192() {
      return _lambda_bridge_51();
   }

   private static ItemStack _jvm_bridge_193(ClanMemberMenu var0, MenuItem var1, Collection var2, Permissible var3, String var4) {
      return var0.createIcon(var1, var2, var3, var4);
   }

   private static ClanPermission[] _jvm_bridge_194() {
      return ClanPermission.values();
   }

   private static String _jvm_bridge_195(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_196(ClanMemberMenu var0, String var1, Clan var2, MenuItem var3, Permissible var4, boolean var5) {
      var0.applyAllPerms(var1, var2, var3, var4, var5);
   }

   private static ItemStack _jvm_bridge_197(ClanMemberMenu var0, MenuItem var1, Collection var2, Permissible var3, String var4) {
      return var0.createIcon(var1, var2, var3, var4);
   }

   private static ClanPermission[] _jvm_bridge_198() {
      return ClanPermission.values();
   }

   private static Function _jvm_bridge_199() {
      return _lambda_bridge_52();
   }

   private static boolean _jvm_bridge_200(Class var0, String var1) {
      return EnumUtils.isValidEnum(var0, var1);
   }

   private static ClanPermission _jvm_bridge_201(String var0) {
      return ClanPermission.valueOf(var0);
   }

   private static String _jvm_bridge_202(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_203(ClanPermission var0) {
      return var0.name();
   }

   private static ExtensionConsumer _jvm_bridge_204(String var0, ClanPermission var1, boolean var2) {
      return _lambda_bridge_53(var0, var1, var2);
   }

   private static Function _jvm_bridge_205() {
      return _lambda_bridge_54();
   }

   private static ExtensionConsumer _jvm_bridge_206(MenuItem var0, String var1) {
      return _lambda_bridge_55(var0, var1);
   }

   private static Function _jvm_bridge_207() {
      return _lambda_bridge_56();
   }

   private static ItemStack _jvm_bridge_208(ClanMemberMenu var0, MenuItem var1, Collection var2, Permissible var3, String var4) {
      return var0.createIcon(var1, var2, var3, var4);
   }

   private static ClansPlugin _jvm_bridge_209() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_210(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_211(Collection var0, String var1) {
      return StringUtils.join(var0, var1);
   }

   private static ClansPlugin _jvm_bridge_212() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_213(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_214(ClanPermission var0) {
      return var0.getColumn();
   }

   private static String _jvm_bridge_215(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_216(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_217(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_218(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ItemBuilder _jvm_bridge_219(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_220(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_221(ItemBuilder var0, OfflinePlayer var1) {
      return var0.setOwner(var1);
   }

   private static ItemStack _jvm_bridge_222(ItemBuilder var0) {
      return var0.build();
   }

   private static ClansPlugin _jvm_bridge_223() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_224(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static Object _jvm_bridge_225(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_226(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_227() {
      return _lambda_bridge_57();
   }

   private static Object _jvm_bridge_228(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_229(ClanMemberMenu var0, Menu var1, Clan var2) {
      return var0.hasNextPage(var1, var2);
   }

   private static ItemStack _jvm_bridge_230(ItemBuilder var0) {
      return var0.build();
   }

   private static Sound _jvm_bridge_231(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_232(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_233(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_234(ClanMemberMenu var0, Menu var1, Clan var2) {
      return var0.hasPreviousPage(var1, var2);
   }

   private static ItemStack _jvm_bridge_235(ItemBuilder var0) {
      return var0.build();
   }

   private static Sound _jvm_bridge_236(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_237(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_238(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_239(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_240(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_241(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_242(ClanMemberMenu var0, Pair var1, Supplier var2, Clan var3, Menu var4) {
      return _lambda_bridge_58(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_243(ClanMemberMenu var0, Menu var1, Clan var2) {
      var0.refreshPages(var1, var2);
   }

   private static Object _jvm_bridge_244(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_245(ClanMemberMenu.Action var0) {
      return var0.ordinal();
   }

   private static void _jvm_bridge_246(ClanMemberMenu var0, Menu var1, Clan var2) {
      var0.fillMembers(var1, var2);
   }

   private static void _jvm_bridge_247(ClanMemberMenu var0, Menu var1, Clan var2) {
      var0.fillMembers(var1, var2);
   }

   private static void _jvm_bridge_248(ClanMemberMenu var0, Menu var1, Clan var2) {
      var0.refreshPages(var1, var2);
   }

   public static enum Action {
      NONE,
      RETURN,
      BACK,
      NEXT;

      private static final ClanMemberMenu.Action[] $VALUES = $values();
      private static String[] _c_68779 = new String[4];
      private static byte[][] _b_e602cb = new byte[4][];

      private static ClanMemberMenu.Action[] $values() {
         return _native_api_16();
      }

      static {
         _str_chunk_0();
      }

      private static ClanMemberMenu.Action[] _f_c7095b() {
         return $VALUES;
      }

      private static ClanMemberMenu.Action _f_f04d0f() {
         return NONE;
      }

      private static ClanMemberMenu.Action _f_e49baa() {
         return RETURN;
      }

      private static ClanMemberMenu.Action _f_bc01ad() {
         return BACK;
      }

      private static ClanMemberMenu.Action _f_819335() {
         return NEXT;
      }

      private static String _str_cdfd6a(int var0, int var1) {
         String var2 = _c_68779[var0];
         switch (var2 != null ? -163773790 : 87733447) {
            case -163773790:
               return var2;
            case 87733447:
               byte[] var3 = _b_e602cb[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  69,
                  -17,
                  83,
                  -75,
                  -89,
                  -14,
                  96,
                  -37,
                  -65,
                  105,
                  -95,
                  -17,
                  89,
                  125,
                  -77,
                  -102,
                  48,
                  39,
                  21,
                  -114,
                  72,
                  109,
                  112,
                  38,
                  87,
                  -121,
                  92,
                  -43,
                  -108,
                  52,
                  -75,
                  -37
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1953555032 : 75574604) {
                     case 75574604:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_68779[var0] = var7;
                        return var7;
                     case 1953555032:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (429172261) {
                           case 429172261:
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
         _b_e602cb[0] = new byte[]{-126, 60, 105, -120};
         _b_e602cb[1] = new byte[]{-20, -122, 67, 6, 14, -112};
         _b_e602cb[2] = new byte[]{-120, -49, 11, -70};
         _b_e602cb[3] = new byte[]{101, -111, -40, 67};
      }

      private static ClanMemberMenu.Action[] _native_api_14() {
         switch ((3088 * 3089 & 1) != 0 ? 1899070829 : -58315016) {
            case -58315016:
               return (ClanMemberMenu.Action[])_jvm_bridge_17().clone();
            case 1899070829:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanMemberMenu.Action _native_api_15(String var0) {
         switch ((6815 * 6816 & 1) != 0 ? -212077976 : 1736181397) {
            case -212077976:
               throw null;
            case 1736181397:
               return Enum.valueOf(ClanMemberMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanMemberMenu.Action[] _native_api_16() {
         switch ((7482 * 7483 & 1) != 0 ? -1476946544 : -474719124) {
            case -1476946544:
               throw null;
            case -474719124:
               ClanMemberMenu.Action[] var10000 = new ClanMemberMenu.Action[-125409769 + 125409773];
               var10000[-106062529 + 106062529] = _jvm_bridge_18();
               var10000[(220849928 ^ -220849927) + ((220849928 & -220849927) << 1)] = _jvm_bridge_19();
               var10000[358541433 ^ 358541435] = _jvm_bridge_20();
               var10000[524806362 ^ 524806361] = _jvm_bridge_21();
               return var10000;
            default:
               throw null;
         }
      }

      private static ClanMemberMenu.Action[] _jvm_bridge_17() {
         return _f_c7095b();
      }

      private static ClanMemberMenu.Action _jvm_bridge_18() {
         return _f_f04d0f();
      }

      private static ClanMemberMenu.Action _jvm_bridge_19() {
         return _f_e49baa();
      }

      private static ClanMemberMenu.Action _jvm_bridge_20() {
         return _f_bc01ad();
      }

      private static ClanMemberMenu.Action _jvm_bridge_21() {
         return _f_819335();
      }
   }
}
