package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.util.ItemBuilder;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanLevelBuyAcceptMenuConfig;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanLvlBuyAcceptMenu {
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
   private Map<String, Pair<ClanLvlBuyAcceptMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private LangConfig lang;
   private PlayerPointsAPI ppAPI;
   private static String[] _c_7e14da;
   private static byte[][] _b_537d44;

   public ClanLvlBuyAcceptMenu(ClanLevelBuyAcceptMenuConfig var1, MenuManager var2, LangConfig var3, PlayerPointsAPI var4) {
      this.menuManager = var2;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.lang = var3;
      this.ppAPI = var4;
   }

   public void reload(ClanLevelBuyAcceptMenuConfig var1, MenuManager var2, LangConfig var3, PlayerPointsAPI var4) {
      this._native_api_15(var1, var2, var3, var4);
   }

   public Menu create(Clan var1, Supplier<Menu> var2, int var3, ClanSetting var4) {
      return this._native_api_16(var1, var2, var3, var4);
   }

   private static Consumer _lambda_bridge_6() {
      return _jvm_bridge_20();
   }

   private static BiConsumer _lambda_bridge_7(ClanLvlBuyAcceptMenu var0, Supplier var1, int var2, Clan var3, ClanSetting var4, Menu var5) {
      switch ((4956 * 4957 & 1) != 0 ? 1685833702 : 1748713298) {
         case 1685833702:
            throw null;
         case 1748713298:
            return _jvm_bridge_21(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_8(ClanLvlBuyAcceptMenu var0, Pair var1, Supplier var2, int var3, Clan var4, ClanSetting var5) {
      switch ((8753 * 8754 & 1) != 0 ? 2062042180 : 122613307) {
         case 122613307:
            return _jvm_bridge_22(var0, var1, var2, var3, var4, var5);
         case 2062042180:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_765fbe() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_74f421(int var0, int var1) {
      String var2 = _c_7e14da[var0];
      switch (var2 != null ? -774096488 : 2052440366) {
         case -774096488:
            return var2;
         case 2052440366:
            byte[] var3 = _b_537d44[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -98, 33, 93, -30, 84, 116, 22, 45, 29, 32, 59, -8, 77, 125, -59, 120, -30, 48, 19, -17, 96, 9, -42, 43, -118, -80, -15, 103, 44, -28, 100, -20
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 57854586 : -401351091) {
                  case -401351091:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7e14da[var0] = var7;
                     return var7;
                  case 57854586:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1788752851) {
                        case 1788752851:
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
      _b_537d44[0] = new byte[]{-75, -52, 22, -19, 60, -98, 70, 46, 118, -60, 104, -18, 37, -122, -107, 97, -57, -35, 69, -26};
      _b_537d44[1] = new byte[]{87, -80, 40, 99, -34, -16, 104, -96, -101, -22, 67, 120, -34, -3};
      _b_537d44[2] = new byte[]{-78, -36, 101, -51, 96, -115, 122, 2, 49, -56, 18, -39, 125, -120, -3, 71, -128, -54, 62, -64, 78, -32, -24, 8};
      _b_537d44[3] = new byte[]{-124, 117, -85, 55, 13, 50, -10, -6, 90};
      _b_537d44[4] = new byte[]{12, -14, -64, -123, -119, -86, -120};
      _b_537d44[5] = new byte[]{124, -95, 14, -18, -94};
      _b_537d44[6] = new byte[]{-55, 41, 67, 69, 3, 125};
   }

   private void _native_api_15(ClanLevelBuyAcceptMenuConfig var1, MenuManager var2, LangConfig var3, PlayerPointsAPI var4) {
      switch ((5493 * 5494 & 1) != 0 ? -1471376330 : 392236813) {
         case -1471376330:
            throw null;
         case 392236813:
            this.menuManager = var2;
            this.menuTitle = _jvm_bridge_24(var1);
            this.itemsMap = _jvm_bridge_25(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_26(var1);
            this.lang = var3;
            this.ppAPI = var4;
            return;
         default:
            throw null;
      }
   }

   private Menu _native_api_16(Clan var1, Supplier<Menu> var2, int var3, ClanSetting var4) {
      switch ((7490 * 7491 & 1) != 0 ? 487400953 : -1545211500) {
         case -1545211500:
            Menu var5 = this.menuManager
               .createMenu(
                  this.menuTitle
                     .replace(
                        new String(new char[]{(char)(10637 ^ 10664), (char)('\uee01' ^ '\uee6d'), (char)('锈' ^ '镾'), (char)('饚' ^ '餶'), (char)(21005 ^ 21032)}),
                        String.valueOf(_jvm_bridge_27(var4))
                     ),
                  this.inventoryItemSlotsMap.size()
               );
            var5.removeOnClose(((-218279266 + 218279267) != 0));
            var5.onClick(_jvm_bridge_28());
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_29(this, var2, var3, var1, var4, var5));
            return var5;
         case 487400953:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17(Supplier var1, int var2, Clan var3, ClanSetting var4, Menu var5, Integer var6, String var7) {
      switch ((4685 * 4686 & 1) != 0 ? -1818224028 : 681403984) {
         case -1818224028:
            throw null;
         case 681403984:
            Pair var8 = this.itemsMap.get(var7);
            switch (var8 != null ? 1739709090 : -2069057029) {
               case 1739709090:
                  Sound var9 = _jvm_bridge_31((ItemBuilder)_jvm_bridge_30(var8));
                  ItemStack var10 = _jvm_bridge_33((ItemBuilder)_jvm_bridge_32(var8));
                  switch (var10 == null ? 2075641924 : -268038895) {
                     case 2075641924:
                        var10 = new ItemStack(Material.AIR);
                     case -268038895:
                        MenuItem var11 = this.menuManager.createItem(var10, _jvm_bridge_34(this, var8, var1, var2, var3, var4));
                        switch (var9 != null ? -753906607 : 2034601196) {
                           case -753906607:
                              var11.clickSound(var9);
                           case 2034601196:
                              var5.setItem(var6, var11);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -2069057029:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_18(Pair var1, Supplier var2, int var3, Clan var4, ClanSetting var5, InventoryClickEvent var6) {
      switch ((7338 * 7339 & 1) != 0 ? 1875208233 : -1299699529) {
         case -1299699529:
            switch (_jvm_bridge_36((ClanLvlBuyAcceptMenu.Action)_jvm_bridge_35(var1))) {
               case 1:
               case 3:
                  switch (var2 != null ? 904513499 : -386588154) {
                     case -386588154:
                        return;
                     case 904513499:
                        ((Menu)var2.get()).open((Player)var6.getWhoClicked());
                        switch (1802202732) {
                           case 1802202732:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2:
                  Player var7 = (Player)var6.getWhoClicked();
                  switch (_jvm_bridge_37(this.ppAPI, var7.getUniqueId()) < var3 ? 884929665 : 1754886828) {
                     case 884929665:
                        _jvm_bridge_39(
                           var7,
                           _jvm_bridge_38(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)('谤' ^ '豉'),
                                    (char)('趨' ^ '跍'),
                                    (char)('씽' ^ '앓'),
                                    (char)('닱' ^ '늄'),
                                    (char)('ꯠ' ^ 'ꯎ'),
                                    (char)('蚶' ^ '蛔'),
                                    (char)(15435 ^ 15422),
                                    (char)(22245 ^ 22172),
                                    (char)(14369 ^ 14348),
                                    (char)(20231 ^ 20331),
                                    (char)('薅' ^ '藳'),
                                    (char)('펋' ^ '폧'),
                                    (char)(29505 ^ 29551),
                                    (char)(23394 ^ 23308),
                                    (char)(12477 ^ 12498),
                                    (char)(16356 ^ 16272),
                                    (char)(7010 ^ 6991),
                                    (char)(24713 ^ 24812),
                                    (char)(29684 ^ 29594),
                                    (char)('삷' ^ '샘'),
                                    (char)(12200 ^ 12253),
                                    (char)(24994 ^ 25029),
                                    (char)('잉' ^ '쟡'),
                                    (char)('覣' ^ '覎'),
                                    (char)(6900 ^ 6809),
                                    (char)('\uee0c' ^ '\uee63'),
                                    (char)(5332 ^ 5306),
                                    (char)('빚' ^ '븿'),
                                    (char)(5945 ^ 5952)
                                 }
                              )
                           )
                        );
                        switch (var2 != null ? -34261095 : -718340966) {
                           case -34261095:
                              ((Menu)var2.get()).open((Player)var6.getWhoClicked());
                           case -718340966:
                              return;
                           default:
                              throw null;
                        }
                     case 1754886828:
                        switch (_jvm_bridge_40(var4.getSetting()) >= _jvm_bridge_41(var5) ? 639813988 : 410398696) {
                           case 410398696:
                              _jvm_bridge_42(this.ppAPI, var7.getUniqueId(), var3);
                              int var8 = _jvm_bridge_43(var5) - var4.getExp();
                              var4.addExp(var8);
                              _jvm_bridge_45(var7, _jvm_bridge_44(this.lang, _str_74f421(0, 2049280070)));
                              switch (var2 != null ? -346904975 : 1273728953) {
                                 case -346904975:
                                    ((Menu)var2.get()).open((Player)var6.getWhoClicked());
                                    return;
                                 case 1273728953:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 639813988:
                              switch (var2 != null ? -39919207 : 2131584360) {
                                 case -39919207:
                                    ((Menu)var2.get()).open((Player)var6.getWhoClicked());
                                 case 2131584360:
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
                  return;
            }
         case 1875208233:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_19(InventoryClickEvent var0) {
      switch ((7230 * 7231 & 1) != 0 ? 157823038 : 1032092426) {
         case 157823038:
            throw null;
         case 1032092426:
            var0.setCancelled(((1369895644 ^ 1369895645) != 0));
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_20() {
      return var0 -> _native_api_19(var0);
   }

   private static BiConsumer _jvm_bridge_21(ClanLvlBuyAcceptMenu var0, Supplier var1, int var2, Clan var3, ClanSetting var4, Menu var5) {
      return (var6, var7) -> this._native_api_17(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Consumer _jvm_bridge_22(ClanLvlBuyAcceptMenu var0, Pair var1, Supplier var2, int var3, Clan var4, ClanSetting var5) {
      return var6 -> this._native_api_18(var1, var2, var3, var4, var5, var6);
   }

   private static void _native_clinit_23() {
      _c_7e14da = new String[7];
      _b_537d44 = new byte[7][];
      _str_chunk_0();
      _sec_765fbe();
   }

   private static String _jvm_bridge_24(ClanLevelBuyAcceptMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_25(ClanLevelBuyAcceptMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_26(ClanLevelBuyAcceptMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static int _jvm_bridge_27(ClanSetting var0) {
      return var0.lvl();
   }

   private static Consumer _jvm_bridge_28() {
      return _lambda_bridge_6();
   }

   private static BiConsumer _jvm_bridge_29(ClanLvlBuyAcceptMenu var0, Supplier var1, int var2, Clan var3, ClanSetting var4, Menu var5) {
      return _lambda_bridge_7(var0, var1, var2, var3, var4, var5);
   }

   private static Object _jvm_bridge_30(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_31(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_32(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_33(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_34(ClanLvlBuyAcceptMenu var0, Pair var1, Supplier var2, int var3, Clan var4, ClanSetting var5) {
      return _lambda_bridge_8(var0, var1, var2, var3, var4, var5);
   }

   private static Object _jvm_bridge_35(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_36(ClanLvlBuyAcceptMenu.Action var0) {
      return var0.ordinal();
   }

   private static int _jvm_bridge_37(PlayerPointsAPI var0, UUID var1) {
      return var0.look(var1);
   }

   private static String _jvm_bridge_38(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_39(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_40(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_41(ClanSetting var0) {
      return var0.lvl();
   }

   private static boolean _jvm_bridge_42(PlayerPointsAPI var0, UUID var1, int var2) {
      return var0.take(var1, var2);
   }

   private static int _jvm_bridge_43(ClanSetting var0) {
      return var0.exp();
   }

   private static String _jvm_bridge_44(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_45(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   public static enum Action {
      NONE,
      RETURN,
      ACCEPT,
      DENY;

      private static final ClanLvlBuyAcceptMenu.Action[] $VALUES = $values();
      private static String[] _c_266530 = new String[4];
      private static byte[][] _b_1132ca = new byte[4][];

      private static ClanLvlBuyAcceptMenu.Action[] $values() {
         return _native_api_16();
      }

      static {
         _str_chunk_0();
      }

      private static ClanLvlBuyAcceptMenu.Action[] _f_1f6fc() {
         return $VALUES;
      }

      private static ClanLvlBuyAcceptMenu.Action _f_6f2504() {
         return NONE;
      }

      private static ClanLvlBuyAcceptMenu.Action _f_2df558() {
         return RETURN;
      }

      private static ClanLvlBuyAcceptMenu.Action _f_327279() {
         return ACCEPT;
      }

      private static ClanLvlBuyAcceptMenu.Action _f_7293a3() {
         return DENY;
      }

      private static String _str_7591c9(int var0, int var1) {
         String var2 = _c_266530[var0];
         switch (var2 != null ? -2044955719 : -1398838204) {
            case -2044955719:
               return var2;
            case -1398838204:
               byte[] var3 = _b_1132ca[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  47,
                  -10,
                  -33,
                  59,
                  -87,
                  -27,
                  -16,
                  68,
                  70,
                  -95,
                  -24,
                  -74,
                  -40,
                  103,
                  -100,
                  -6,
                  38,
                  85,
                  -64,
                  73,
                  -112,
                  77,
                  -53,
                  -123,
                  30,
                  92,
                  -13,
                  32,
                  -30,
                  -79,
                  -75,
                  -48
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1777942178 : -1411047818) {
                     case -1777942178:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (320878542) {
                           case 320878542:
                              continue;
                           default:
                              throw null;
                        }
                     case -1411047818:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_266530[var0] = var7;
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
         _b_1132ca[0] = new byte[]{9, -103, 32, 47};
         _b_1132ca[1] = new byte[]{-73, -12, 3, -95, 49, -20};
         _b_1132ca[2] = new byte[]{-126, -119, 67, 19, 21, -115};
         _b_1132ca[3] = new byte[]{55, -28, -122, -23};
      }

      private static ClanLvlBuyAcceptMenu.Action[] _native_api_14() {
         switch ((8683 * 8684 & 1) != 0 ? 1084242972 : 258771554) {
            case 258771554:
               return (ClanLvlBuyAcceptMenu.Action[])_jvm_bridge_17().clone();
            case 1084242972:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanLvlBuyAcceptMenu.Action _native_api_15(String var0) {
         switch ((6863 * 6864 & 1) != 0 ? -1391910149 : -1267362003) {
            case -1391910149:
               throw null;
            case -1267362003:
               return Enum.valueOf(ClanLvlBuyAcceptMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanLvlBuyAcceptMenu.Action[] _native_api_16() {
         switch ((6252 * 6253 & 1) != 0 ? 1277770067 : 1294944573) {
            case 1277770067:
               throw null;
            case 1294944573:
               ClanLvlBuyAcceptMenu.Action[] var10000 = new ClanLvlBuyAcceptMenu.Action[839168132 ^ 839168128];
               var10000[-1467886438 ^ -1467886438] = _jvm_bridge_18();
               var10000[(204689774 ^ -204689773) + ((204689774 & -204689773) << 1)] = _jvm_bridge_19();
               var10000[(221267773 ^ -221267771) + ((221267773 & -221267771) << 1)] = _jvm_bridge_20();
               var10000[456015385 ^ 456015386] = _jvm_bridge_21();
               return var10000;
            default:
               throw null;
         }
      }

      private static ClanLvlBuyAcceptMenu.Action[] _jvm_bridge_17() {
         return _f_1f6fc();
      }

      private static ClanLvlBuyAcceptMenu.Action _jvm_bridge_18() {
         return _f_6f2504();
      }

      private static ClanLvlBuyAcceptMenu.Action _jvm_bridge_19() {
         return _f_2df558();
      }

      private static ClanLvlBuyAcceptMenu.Action _jvm_bridge_20() {
         return _f_327279();
      }

      private static ClanLvlBuyAcceptMenu.Action _jvm_bridge_21() {
         return _f_7293a3();
      }
   }
}
