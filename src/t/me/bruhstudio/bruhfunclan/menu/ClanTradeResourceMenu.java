package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanTradeItemMenuConfig;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanTradeResourceMenu {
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
   private Map<String, Pair<ClanTradeResourceMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private Map<Material, Integer> priceMap;
   private LangConfig lang;
   private static String[] _c_f3c16a;
   private static byte[][] _b_b938cb;

   public ClanTradeResourceMenu(ClanTradeItemMenuConfig var1, MenuManager var2, LangConfig var3) {
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.priceMap = var1.getPriceMap();
      this.menuManager = var2;
      this.lang = var3;
   }

   public void reload(ClanTradeItemMenuConfig var1, MenuManager var2, LangConfig var3) {
      this._native_api_18(var1, var2, var3);
   }

   public Menu create(Clan var1, Supplier<Menu> var2) {
      return this._native_api_19(var1, var2);
   }

   private void lambda$create$2(Pair var1, Supplier var2, Clan var3, InventoryClickEvent var4) {
      this._native_api_20(var1, var2, var3, var4);
   }

   private static Consumer _lambda_bridge_8() {
      return _jvm_bridge_25();
   }

   private static BiConsumer _lambda_bridge_9(ClanTradeResourceMenu var0, Supplier var1, Clan var2, Menu var3) {
      switch ((9575 * 9576 & 1) != 0 ? 858482951 : 675763285) {
         case 675763285:
            return _jvm_bridge_26(var0, var1, var2, var3);
         case 858482951:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_10() {
      return _jvm_bridge_27();
   }

   private static BiConsumer _lambda_bridge_11(AtomicInteger var0, int var1, InventoryClickEvent var2) {
      switch ((2445 * 2446 & 1) != 0 ? -1214492271 : -254605667) {
         case -1214492271:
            throw null;
         case -254605667:
            return _jvm_bridge_28(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_12(ClanTradeResourceMenu var0, Pair var1, Supplier var2, Clan var3) {
      switch ((4497 * 4498 & 1) != 0 ? 478389402 : 352433914) {
         case 352433914:
            return _jvm_bridge_29(var0, var1, var2, var3);
         case 478389402:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_54d931() {
   }

   static {
      _native_clinit_30();
   }

   private static String _str_ba5e4(int var0, int var1) {
      String var2 = _c_f3c16a[var0];
      switch (var2 != null ? -1884808032 : -1340421227) {
         case -1884808032:
            return var2;
         case -1340421227:
            byte[] var3 = _b_b938cb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               21,
               45,
               107,
               -97,
               -27,
               58,
               88,
               119,
               83,
               -23,
               39,
               -33,
               -10,
               -10,
               -32,
               71,
               79,
               -117,
               106,
               5,
               -89,
               -21,
               -97,
               23,
               -78,
               -64,
               72,
               -20,
               54,
               -65,
               46,
               -67
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1473289614 : 603809850) {
                  case -1473289614:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1381807978) {
                        case 1381807978:
                           continue;
                        default:
                           throw null;
                     }
                  case 603809850:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_f3c16a[var0] = var7;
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
      _b_b938cb[0] = new byte[]{21, 7, 81, -118, -90, 5, 105, 110, 28, -104, 16, -53, -84, -51};
      _b_b938cb[1] = new byte[]{-92, 41, 117, 24, 76, 58, 18, -16, -30, -8, 40, 86, 91, -6, -2, -48, -80, -120, 97, -126, 20, -5, -121, -100};
      _b_b938cb[2] = new byte[]{-95, 80, 45, -90, 18, 85, 8, 76, -70};
      _b_b938cb[3] = new byte[]{-13, -110, -12, 80, 76, -120, -60};
      _b_b938cb[4] = new byte[]{107, 85, -119, -10, -113};
      _b_b938cb[5] = new byte[]{-43, 6, 87, -112, 37, 16};
   }

   private void _native_api_18(ClanTradeItemMenuConfig var1, MenuManager var2, LangConfig var3) {
      switch ((6467 * 6468 & 1) != 0 ? -1224944091 : -330057376) {
         case -1224944091:
            throw null;
         case -330057376:
            this.menuTitle = _jvm_bridge_31(var1);
            this.itemsMap = _jvm_bridge_32(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_33(var1);
            this.priceMap = _jvm_bridge_34(var1);
            this.menuManager = var2;
            this.lang = var3;
            return;
         default:
            throw null;
      }
   }

   private Menu _native_api_19(Clan var1, Supplier<Menu> var2) {
      switch ((498 * 499 & 1) != 0 ? -484384194 : -693333044) {
         case -693333044:
            Menu var3 = this.menuManager
               .createMenu(
                  this.menuTitle
                     .replace(
                        new String(
                           new char[]{
                              (char)(14553 ^ 14588),
                              (char)('\ue2ab' ^ '\ue2c8'),
                              (char)(32517 ^ 32617),
                              (char)(31913 ^ 31944),
                              (char)('\ueca5' ^ '\ueccb'),
                              (char)(31702 ^ 31625),
                              (char)(26784 ^ 26830),
                              (char)('\udf10' ^ '\udf71'),
                              (char)(22916 ^ 23017),
                              (char)('閎' ^ '闫'),
                              (char)('腒' ^ '腷')
                           }
                        ),
                        var1.getName()
                     ),
                  this.inventoryItemSlotsMap.size()
               );
            var3.removeOnClose((((26277101 ^ -26277100) + ((26277101 & -26277100) << 1)) != 0));
            var3.onClick(_jvm_bridge_35());
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_36(this, var2, var1, var3));
            return var3;
         case -484384194:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20(Pair var1, Supplier var2, Clan var3, InventoryClickEvent var4) {
      switch ((3935 * 3936 & 1) != 0 ? 920396638 : 480016124) {
         case 480016124:
            switch (_jvm_bridge_38((ClanTradeResourceMenu.Action)_jvm_bridge_37(var1))) {
               case 1:
                  switch (var2 == null ? 1654675029 : 212516741) {
                     case 212516741:
                        ((Menu)var2.get()).open((Player)var4.getWhoClicked());
                        switch (-2069395363) {
                           case -2069395363:
                              return;
                           default:
                              throw null;
                        }
                     case 1654675029:
                        switch (-2074695021) {
                           case -2074695021:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2:
                  Material var5 = Optional.ofNullable(var4.getCurrentItem()).<Material>map(_jvm_bridge_39()).orElse(Material.AIR);
                  switch (var5 == Material.AIR ? 579961539 : 1773013369) {
                     case 579961539:
                        return;
                     case 1773013369:
                        int var6 = this.priceMap.getOrDefault(var5, (142960335 ^ -142960335) + ((142960335 & -142960335) << 1));
                        AtomicInteger var7 = new AtomicInteger();
                        HashMap var8 = var4.getWhoClicked().getInventory().all(var5);
                        switch (var8.isEmpty() ? -518058539 : 347777493) {
                           case -518058539:
                              _jvm_bridge_41(
                                 var4.getWhoClicked(),
                                 _jvm_bridge_40(
                                    this.lang,
                                    new String(
                                       new char[]{
                                          (char)('벣' ^ '볎'),
                                          (char)('鴶' ^ '鵓'),
                                          (char)(25851 ^ 25749),
                                          (char)(26338 ^ 26263),
                                          (char)('껓' ^ '껽'),
                                          (char)('醰' ^ '釄'),
                                          (char)('\uea3c' ^ '\uea4e'),
                                          (char)(18724 ^ 18757),
                                          (char)('탓' ^ '킷'),
                                          (char)(9966 ^ 9867),
                                          (char)(18840 ^ 18869),
                                          (char)(31428 ^ 31414),
                                          (char)('锂' ^ '镧'),
                                          (char)(13492 ^ 13511),
                                          (char)(20241 ^ 20350),
                                          (char)(14781 ^ 14792),
                                          (char)('욪' ^ '웘'),
                                          (char)('ꂌ' ^ 'ꃯ'),
                                          (char)('ꈟ' ^ 'ꉺ'),
                                          (char)('襄' ^ '襪'),
                                          (char)(22353 ^ 22333),
                                          (char)(19033 ^ 19000),
                                          (char)('菼' ^ '莟'),
                                          (char)('躗' ^ '軼'),
                                          (char)(27365 ^ 27336),
                                          (char)('\ud8fd' ^ '\ud892'),
                                          (char)(26341 ^ 26243),
                                          (char)('쪋' ^ '쪦'),
                                          (char)(24354 ^ 24400),
                                          (char)(23308 ^ 23401),
                                          (char)(30696 ^ 30619),
                                          (char)(16428 ^ 16451),
                                          (char)(32638 ^ 32523),
                                          (char)(26558 ^ 26572),
                                          (char)(24265 ^ 24234),
                                          (char)(9488 ^ 9589),
                                          (char)(19734 ^ 19813)
                                       }
                                    )
                                 )
                              );
                              return;
                           case 347777493:
                              var8.forEach(_jvm_bridge_42(var7, var6, var4));
                              var3.addExp(var7.get());
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  return;
            }
         case 920396638:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_21(AtomicInteger var0, int var1, InventoryClickEvent var2, Integer var3, ItemStack var4) {
      switch ((2367 * 2368 & 1) != 0 ? 1301888693 : -497973831) {
         case -497973831:
            var0.set(var0.get() + var4.getAmount() * var1);
            var2.getWhoClicked().getInventory().setItem(var3, null);
            return;
         case 1301888693:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_22(Supplier var1, Clan var2, Menu var3, Integer var4, String var5) {
      switch ((496 * 497 & 1) != 0 ? -132855087 : -2028283776) {
         case -2028283776:
            Pair var6 = this.itemsMap.get(var5);
            switch (var6 == null ? 1115418955 : 132785410) {
               case 132785410:
                  Sound var7 = _jvm_bridge_44((ItemBuilder)_jvm_bridge_43(var6));
                  ItemStack var8 = _jvm_bridge_46((ItemBuilder)_jvm_bridge_45(var6));
                  switch (var8 == null ? 1846857967 : -1385302230) {
                     case 1846857967:
                        var8 = new ItemStack(Material.AIR);
                     case -1385302230:
                        MenuItem var9 = this.menuManager.createItem(var8, _jvm_bridge_47(this, var6, var1, var2));
                        switch (var7 != null ? -1483132723 : -2096072605) {
                           case -1483132723:
                              var9.clickSound(var7);
                           case -2096072605:
                              var3.setItem(var4, var9);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1115418955:
                  return;
               default:
                  throw null;
            }
         case -132855087:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_23(Pair var1, Supplier var2, Clan var3, InventoryClickEvent var4) {
      switch ((745 * 746 & 1) != 0 ? -1377901847 : 1654783446) {
         case -1377901847:
            throw null;
         case 1654783446:
            _jvm_bridge_48(this, var1, var2, var3, var4);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_24(InventoryClickEvent var0) {
      switch ((6448 * 6449 & 1) != 0 ? -281042071 : -1904985695) {
         case -1904985695:
            var0.setCancelled((((233429923 ^ -233429922) + ((233429923 & -233429922) << 1)) != 0));
            return;
         case -281042071:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_25() {
      return var0 -> _native_api_24(var0);
   }

   private static BiConsumer _jvm_bridge_26(ClanTradeResourceMenu var0, Supplier var1, Clan var2, Menu var3) {
      return (var4, var5) -> this._native_api_22(var1, var2, var3, var4, var5);
   }

   private static Function _jvm_bridge_27() {
      return ItemStack::getType;
   }

   private static BiConsumer _jvm_bridge_28(AtomicInteger var0, int var1, InventoryClickEvent var2) {
      return (var3, var4) -> _native_api_21(var0, var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_29(ClanTradeResourceMenu var0, Pair var1, Supplier var2, Clan var3) {
      return var4 -> this._native_api_23(var1, var2, var3, var4);
   }

   private static void _native_clinit_30() {
      _c_f3c16a = new String[6];
      _b_b938cb = new byte[6][];
      _str_chunk_0();
      _sec_54d931();
   }

   private static String _jvm_bridge_31(ClanTradeItemMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_32(ClanTradeItemMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_33(ClanTradeItemMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static Map _jvm_bridge_34(ClanTradeItemMenuConfig var0) {
      return var0.getPriceMap();
   }

   private static Consumer _jvm_bridge_35() {
      return _lambda_bridge_8();
   }

   private static BiConsumer _jvm_bridge_36(ClanTradeResourceMenu var0, Supplier var1, Clan var2, Menu var3) {
      return _lambda_bridge_9(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_37(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_38(ClanTradeResourceMenu.Action var0) {
      return var0.ordinal();
   }

   private static Function _jvm_bridge_39() {
      return _lambda_bridge_10();
   }

   private static String _jvm_bridge_40(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_41(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static BiConsumer _jvm_bridge_42(AtomicInteger var0, int var1, InventoryClickEvent var2) {
      return _lambda_bridge_11(var0, var1, var2);
   }

   private static Object _jvm_bridge_43(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_44(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_45(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_46(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_47(ClanTradeResourceMenu var0, Pair var1, Supplier var2, Clan var3) {
      return _lambda_bridge_12(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_48(ClanTradeResourceMenu var0, Pair var1, Supplier var2, Clan var3, InventoryClickEvent var4) {
      var0.lambda$create$2(var1, var2, var3, var4);
   }

   public static enum Action {
      NONE,
      RETURN,
      TRADE;

      private static final ClanTradeResourceMenu.Action[] $VALUES = $values();
      private static String[] _c_f6bfef = new String[3];
      private static byte[][] _b_ab8143 = new byte[3][];

      private static ClanTradeResourceMenu.Action[] $values() {
         return _native_api_15();
      }

      static {
         _str_chunk_0();
      }

      private static ClanTradeResourceMenu.Action[] _f_38e2fd() {
         return $VALUES;
      }

      private static ClanTradeResourceMenu.Action _f_c9807c() {
         return NONE;
      }

      private static ClanTradeResourceMenu.Action _f_cacc49() {
         return RETURN;
      }

      private static ClanTradeResourceMenu.Action _f_37ccdc() {
         return TRADE;
      }

      private static String _str_1dd3e9(int var0, int var1) {
         String var2 = _c_f6bfef[var0];
         switch (var2 != null ? 1792712182 : -363351003) {
            case -363351003:
               byte[] var3 = _b_ab8143[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  12,
                  59,
                  -59,
                  -125,
                  3,
                  111,
                  -80,
                  -26,
                  103,
                  126,
                  32,
                  52,
                  -118,
                  2,
                  -13,
                  19,
                  94,
                  40,
                  95,
                  56,
                  2,
                  91,
                  -115,
                  -55,
                  -92,
                  8,
                  43,
                  -107,
                  93,
                  -87,
                  -24,
                  -27
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 673887663 : -834973163) {
                     case -834973163:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_f6bfef[var0] = var7;
                        return var7;
                     case 673887663:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-242767388) {
                           case -242767388:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1792712182:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_ab8143[0] = new byte[]{-106, -14, -95, -122};
         _b_ab8143[1] = new byte[]{-73, 108, -114, 8, -72, 51};
         _b_ab8143[2] = new byte[]{120, 80, -61, -69, 102};
      }

      private static ClanTradeResourceMenu.Action[] _native_api_13() {
         switch ((838 * 839 & 1) != 0 ? 1266622075 : -770835541) {
            case -770835541:
               return (ClanTradeResourceMenu.Action[])_jvm_bridge_16().clone();
            case 1266622075:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanTradeResourceMenu.Action _native_api_14(String var0) {
         switch ((915 * 916 & 1) != 0 ? -1681096877 : -1575229559) {
            case -1681096877:
               throw null;
            case -1575229559:
               return Enum.valueOf(ClanTradeResourceMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanTradeResourceMenu.Action[] _native_api_15() {
         switch ((9645 * 9646 & 1) != 0 ? -933209941 : 1276049371) {
            case -933209941:
               throw null;
            case 1276049371:
               ClanTradeResourceMenu.Action[] var10000 = new ClanTradeResourceMenu.Action[-1989385501 ^ -1989385504];
               var10000[1462419095 ^ 1462419095] = _jvm_bridge_17();
               var10000[1457119668 ^ 1457119669] = _jvm_bridge_18();
               var10000[568441523 ^ 568441521] = _jvm_bridge_19();
               return var10000;
            default:
               throw null;
         }
      }

      private static ClanTradeResourceMenu.Action[] _jvm_bridge_16() {
         return _f_38e2fd();
      }

      private static ClanTradeResourceMenu.Action _jvm_bridge_17() {
         return _f_c9807c();
      }

      private static ClanTradeResourceMenu.Action _jvm_bridge_18() {
         return _f_cacc49();
      }

      private static ClanTradeResourceMenu.Action _jvm_bridge_19() {
         return _f_37ccdc();
      }
   }
}
