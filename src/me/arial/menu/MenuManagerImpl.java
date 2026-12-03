package me.arial.menu;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.theme.SharedClanMenuTheme;
import t.me.bruhstudio.bruhfunmenu.api.InventorySession;

public class MenuManagerImpl implements MenuManager {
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
   private Map<Inventory, Menu> menus = new ConcurrentHashMap<>();
   private Sound clickSound;
   private final MenuListener listener;
   private static String[] _c_497f42;
   private static byte[][] _b_77262;

   public MenuManagerImpl(Plugin var1) {
      this.listener = new MenuListener(var1, this.menus);
      Bukkit.getScheduler().runTaskTimer(var1, _lambda_bridge_18(this), 600L, 600L);
   }

   public Menu createMenu() {
      return this._native_api_25();
   }

   public Menu createMenu(String var1) {
      return this._native_api_26(var1);
   }

   public Menu createMenu(int var1) {
      return this._native_api_27(var1);
   }

   public Menu createMenu(InventoryType var1) {
      return this._native_api_28(var1);
   }

   public Menu createMenu(String var1, int var2) {
      return this._native_api_29(var1, var2);
   }

   public Menu createMenu(Component var1, int var2) {
      return this._native_api_30(var1, var2);
   }

   public Menu createMenu(String var1, InventoryType var2) {
      return this._native_api_31(var1, var2);
   }

   private Menu track(MenuImpl var1) {
      return this._native_api_32(var1);
   }

   public MenuItem createItem(ItemStack var1) {
      return this._native_api_33(var1);
   }

   public MenuItem createItem(ItemStack var1, Consumer<InventoryClickEvent> var2) {
      return this._native_api_34(var1, var2);
   }

   public Sound clickSound() {
      return this._native_api_35();
   }

   public void clickSound(Sound var1) {
      this._native_api_36(var1);
   }

   public void onDisable() {
      this._native_api_37();
   }

   public void dispose(Menu var1) {
      this._native_api_38(var1);
   }

   private static Runnable _lambda_bridge_18(MenuManagerImpl var0) {
      return _jvm_bridge_42(var0);
   }

   private static Consumer _lambda_bridge_19(MenuListener var0) {
      return _jvm_bridge_43(var0);
   }

   private static Consumer _lambda_bridge_20(MenuListener var0) {
      return _jvm_bridge_44(var0);
   }

   private static Consumer _lambda_bridge_21(MenuListener var0) {
      return _jvm_bridge_45(var0);
   }

   private static Consumer _lambda_bridge_22(MenuListener var0) {
      return _jvm_bridge_46(var0);
   }

   private static Consumer _lambda_bridge_23() {
      return _jvm_bridge_47();
   }

   private static Consumer _lambda_bridge_24() {
      return _jvm_bridge_48();
   }

   private static Consumer _lambda_bridge_25() {
      return _jvm_bridge_49();
   }

   private static BiConsumer _lambda_bridge_26(MenuManagerImpl var0) {
      return _jvm_bridge_50(var0);
   }

   private static void _sec_c9b818() {
   }

   static {
      _native_clinit_51();
   }

   private static String _str_ffc318(int var0, int var1) {
      String var2 = _c_497f42[var0];
      switch (var2 != null ? -1136916286 : 1942810108) {
         case -1136916286:
            return var2;
         case 1942810108:
            byte[] var3 = _b_77262[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -53,
               -82,
               52,
               -24,
               105,
               -119,
               60,
               -12,
               -70,
               -40,
               -90,
               116,
               -95,
               7,
               82,
               -41,
               61,
               -57,
               33,
               105,
               14,
               121,
               -43,
               -98,
               19,
               15,
               53,
               -33,
               -86,
               -52,
               -21,
               82
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -721176742 : -22596896) {
                  case -721176742:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1731790917) {
                        case 1731790917:
                           continue;
                        default:
                           throw null;
                     }
                  case -22596896:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_497f42[var0] = var7;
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
      _b_77262[0] = new byte[]{72, -58, -7, -27, -87, -12, -6, -11, 118, -21, 102, 120, 120, 126};
      _b_77262[1] = new byte[]{-21, 49, -34, 119, 81, 18, -126, 107, -102, 82, 93, -27, -99, -112, -72, 88, 83, 95, -34, -10, 44, -14, 57, 13};
      _b_77262[2] = new byte[]{14, -31, -127, -55, -17, -44, -97, -41, 34};
      _b_77262[3] = new byte[]{80, 65, 64, 63, -67, 107, 75};
      _b_77262[4] = new byte[]{-74, -22, 34, -103, 0};
      _b_77262[5] = new byte[]{-8, 70, -3, -1, 90, 96};
   }

   private Menu _native_api_25() {
      switch ((784 * 785 & 1) != 0 ? 374815194 : -1936075453) {
         case -1936075453:
            MenuImpl var1 = new MenuImpl();
            return _jvm_bridge_52(this, var1);
         case 374815194:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_26(String var1) {
      switch ((7798 * 7799 & 1) != 0 ? 1391139350 : -2007195988) {
         case -2007195988:
            MenuImpl var2 = new MenuImpl(var1);
            return _jvm_bridge_53(this, var2);
         case 1391139350:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_27(int var1) {
      switch ((8044 * 8045 & 1) != 0 ? 416703458 : -1083622187) {
         case -1083622187:
            MenuImpl var2 = new MenuImpl(var1);
            return _jvm_bridge_54(this, var2);
         case 416703458:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_28(InventoryType var1) {
      switch ((4103 * 4104 & 1) != 0 ? 1599947160 : 1495193579) {
         case 1495193579:
            MenuImpl var2 = new MenuImpl(var1);
            return _jvm_bridge_55(this, var2);
         case 1599947160:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_29(String var1, int var2) {
      switch ((9356 * 9357 & 1) != 0 ? 215337478 : 617507098) {
         case 215337478:
            throw null;
         case 617507098:
            MenuImpl var3 = new MenuImpl(var2, var1);
            return _jvm_bridge_56(this, var3);
         default:
            throw null;
      }
   }

   private Menu _native_api_30(Component var1, int var2) {
      switch ((5448 * 5449 & 1) != 0 ? 1782587776 : -2044483628) {
         case -2044483628:
            MenuImpl var3 = new MenuImpl(var2, var1);
            return _jvm_bridge_57(this, var3);
         case 1782587776:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_31(String var1, InventoryType var2) {
      switch ((3633 * 3634 & 1) != 0 ? -837092918 : -99565462) {
         case -837092918:
            throw null;
         case -99565462:
            MenuImpl var3 = new MenuImpl(var2, var1);
            return _jvm_bridge_58(this, var3);
         default:
            throw null;
      }
   }

   private Menu _native_api_32(MenuImpl var1) {
      switch ((6483 * 6484 & 1) != 0 ? 621321193 : 1884417847) {
         case 621321193:
            throw null;
         case 1884417847:
            this.menus.put(_jvm_bridge_59(var1), var1);
            InventorySession var10000 = _jvm_bridge_60(var1);
            MenuListener var10001 = this.listener;
            Objects.requireNonNull(this.listener);
            var10000 = _jvm_bridge_62(var10000, _jvm_bridge_61(var10001));
            var10001 = this.listener;
            Objects.requireNonNull(this.listener);
            var10000 = _jvm_bridge_64(var10000, _jvm_bridge_63(var10001));
            var10001 = this.listener;
            Objects.requireNonNull(this.listener);
            var10000 = _jvm_bridge_66(var10000, _jvm_bridge_65(var10001));
            var10001 = this.listener;
            Objects.requireNonNull(this.listener);
            _jvm_bridge_68(var10000, _jvm_bridge_67(var10001));
            return var1;
         default:
            throw null;
      }
   }

   private MenuItem _native_api_33(ItemStack var1) {
      switch ((9970 * 9971 & 1) != 0 ? 2098279532 : 639169109) {
         case 639169109:
            MenuItemImpl var2 = new MenuItemImpl(var1);
            switch (this.clickSound != null ? 2018219517 : 337079600) {
               case 2018219517:
                  _jvm_bridge_69(var2, this.clickSound);
               case 337079600:
                  return var2;
               default:
                  throw null;
            }
         case 2098279532:
            throw null;
         default:
            throw null;
      }
   }

   private MenuItem _native_api_34(ItemStack var1, Consumer<InventoryClickEvent> var2) {
      switch ((5315 * 5316 & 1) != 0 ? 350630548 : 295670299) {
         case 295670299:
            MenuItemImpl var3 = new MenuItemImpl(var1, var2);
            switch (this.clickSound != null ? 1293747979 : -1948736163) {
               case 1293747979:
                  _jvm_bridge_70(var3, this.clickSound);
               case -1948736163:
                  return var3;
               default:
                  throw null;
            }
         case 350630548:
            throw null;
         default:
            throw null;
      }
   }

   private Sound _native_api_35() {
      switch ((7494 * 7495 & 1) != 0 ? -1539344253 : 1707374801) {
         case -1539344253:
            throw null;
         case 1707374801:
            return this.clickSound;
         default:
            throw null;
      }
   }

   private void _native_api_36(Sound var1) {
      switch ((4964 * 4965 & 1) != 0 ? 575314960 : 1120987799) {
         case 575314960:
            throw null;
         case 1120987799:
            this.clickSound = var1;
            return;
         default:
            throw null;
      }
   }

   private void _native_api_37() {
      switch ((1403 * 1404 & 1) != 0 ? -2147322768 : 1159890925) {
         case -2147322768:
            throw null;
         case 1159890925:
            this.menus.keySet().forEach(_jvm_bridge_71());
            this.menus.clear();
            return;
         default:
            throw null;
      }
   }

   private void _native_api_38(Menu var1) {
      switch ((3246 * 3247 & 1) != 0 ? -1864741785 : 1953858015) {
         case -1864741785:
            throw null;
         case 1953858015:
            switch (!Bukkit.isPrimaryThread() ? -920109612 : 18373969) {
               case -920109612:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(28131 ^ 28078),
                           (char)('蘗' ^ '虲'),
                           (char)(4991 ^ 4881),
                           (char)('ꉵ' ^ 'ꈀ'),
                           (char)('\udf68' ^ '\udf1b'),
                           (char)(5466 ^ 5498),
                           (char)(30344 ^ 30437),
                           (char)(29440 ^ 29557),
                           (char)('Ꞃ' ^ '\ua7f1'),
                           (char)(14582 ^ 14466),
                           (char)('蟚' ^ '蟺'),
                           (char)(12030 ^ 11932),
                           (char)('\ueb9b' ^ '\uebfe'),
                           (char)('ꧯ' ^ 'ꧏ'),
                           (char)(24018 ^ 23990),
                           (char)(20085 ^ 19996),
                           (char)(28430 ^ 28541),
                           (char)('굵' ^ '괅'),
                           (char)(29243 ^ 29268),
                           (char)(13710 ^ 13821),
                           (char)('숱' ^ '쉔'),
                           (char)(28969 ^ 29005),
                           (char)(14767 ^ 14735),
                           (char)(7859 ^ 7900),
                           (char)(14697 ^ 14599),
                           (char)('숧' ^ '숇'),
                           (char)('샚' ^ '삮'),
                           (char)('覓' ^ '觻'),
                           (char)(19776 ^ 19749),
                           (char)(4718 ^ 4686),
                           (char)(22264 ^ 22155),
                           (char)('쉓' ^ '숶'),
                           (char)('驌' ^ '騾'),
                           (char)(18973 ^ 19051),
                           (char)(18084 ^ 18113),
                           (char)('폘' ^ '펪'),
                           (char)(14336 ^ 14368),
                           (char)(12377 ^ 12333),
                           (char)('鿟' ^ '龷'),
                           (char)(17946 ^ 18024),
                           (char)(5495 ^ 5394),
                           (char)(23868 ^ 23901),
                           (char)(26491 ^ 26399)
                        }
                     )
                  );
               case 18373969:
                  _jvm_bridge_72(var1);
                  new ArrayList(var1.getInventory().getViewers()).forEach(_jvm_bridge_73());
                  this.menus.remove(var1.getInventory(), var1);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_39(Inventory var0) {
      switch ((7664 * 7665 & 1) != 0 ? -416816036 : -1218589740) {
         case -1218589740:
            new ArrayList(var0.getViewers()).forEach(_jvm_bridge_74());
            return;
         case -416816036:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_40() {
      switch ((8744 * 8745 & 1) != 0 ? -174865051 : 958842484) {
         case -174865051:
            throw null;
         case 958842484:
            this.menus.forEach(_jvm_bridge_75(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_41(Inventory var1, Menu var2) {
      switch ((1399 * 1400 & 1) != 0 ? 599305277 : -1668680815) {
         case -1668680815:
            switch (var2.removeOnClose() ? 1887938743 : 1066785211) {
               case 1887938743:
                  switch (var1.getViewers().size() == 0 ? -14323703 : 195976555) {
                     case -14323703:
                        this.menus.remove(var1);
                        var1.clear();
                     case 195976555:
                        break;
                     default:
                        throw null;
                  }
               case 1066785211:
                  return;
               default:
                  throw null;
            }
         case 599305277:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_42(MenuManagerImpl var0) {
      return () -> this._native_api_40();
   }

   private static Consumer _jvm_bridge_43(MenuListener var0) {
      return var0::onInvClick;
   }

   private static Consumer _jvm_bridge_44(MenuListener var0) {
      return var0::onInvDrag;
   }

   private static Consumer _jvm_bridge_45(MenuListener var0) {
      return var0::onInvClose;
   }

   private static Consumer _jvm_bridge_46(MenuListener var0) {
      return var0::onInvOpen;
   }

   private static Consumer _jvm_bridge_47() {
      return var0 -> _native_api_39(var0);
   }

   private static Consumer _jvm_bridge_48() {
      return HumanEntity::closeInventory;
   }

   private static Consumer _jvm_bridge_49() {
      return HumanEntity::closeInventory;
   }

   private static BiConsumer _jvm_bridge_50(MenuManagerImpl var0) {
      return (var1, var2) -> this._native_api_41(var1, var2);
   }

   private static void _native_clinit_51() {
      _c_497f42 = new String[6];
      _b_77262 = new byte[6][];
      _str_chunk_0();
      _sec_c9b818();
   }

   private static Menu _jvm_bridge_52(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Menu _jvm_bridge_53(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Menu _jvm_bridge_54(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Menu _jvm_bridge_55(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Menu _jvm_bridge_56(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Menu _jvm_bridge_57(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Menu _jvm_bridge_58(MenuManagerImpl var0, MenuImpl var1) {
      return var0.track(var1);
   }

   private static Inventory _jvm_bridge_59(MenuImpl var0) {
      return var0.getInventory();
   }

   private static InventorySession _jvm_bridge_60(MenuImpl var0) {
      return var0.session();
   }

   private static Consumer _jvm_bridge_61(MenuListener var0) {
      return _lambda_bridge_19(var0);
   }

   private static InventorySession _jvm_bridge_62(InventorySession var0, Consumer var1) {
      return var0.onClick(var1);
   }

   private static Consumer _jvm_bridge_63(MenuListener var0) {
      return _lambda_bridge_20(var0);
   }

   private static InventorySession _jvm_bridge_64(InventorySession var0, Consumer var1) {
      return var0.onDrag(var1);
   }

   private static Consumer _jvm_bridge_65(MenuListener var0) {
      return _lambda_bridge_21(var0);
   }

   private static InventorySession _jvm_bridge_66(InventorySession var0, Consumer var1) {
      return var0.onClose(var1);
   }

   private static Consumer _jvm_bridge_67(MenuListener var0) {
      return _lambda_bridge_22(var0);
   }

   private static InventorySession _jvm_bridge_68(InventorySession var0, Consumer var1) {
      return var0.onOpen(var1);
   }

   private static void _jvm_bridge_69(MenuItemImpl var0, Sound var1) {
      var0.clickSound(var1);
   }

   private static void _jvm_bridge_70(MenuItemImpl var0, Sound var1) {
      var0.clickSound(var1);
   }

   private static Consumer _jvm_bridge_71() {
      return _lambda_bridge_23();
   }

   private static void _jvm_bridge_72(Menu var0) {
      SharedClanMenuTheme.discard(var0);
   }

   private static Consumer _jvm_bridge_73() {
      return _lambda_bridge_24();
   }

   private static Consumer _jvm_bridge_74() {
      return _lambda_bridge_25();
   }

   private static BiConsumer _jvm_bridge_75(MenuManagerImpl var0) {
      return _lambda_bridge_26(var0);
   }
}
