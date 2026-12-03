package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanDisbandMenuConfig;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanDisbandMenu {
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
   private Map<String, Pair<ClanDisbandMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private LangConfig lang;
   private ClanPlayerManager playerManager;
   private GlowUpdater glowUpdater;
   private ClanManager clanManager;
   private static String[] _c_8e4584;
   private static byte[][] _b_6ee3a3;

   public ClanDisbandMenu(ClanDisbandMenuConfig var1, MenuManager var2, ClanPlayerManager var3, LangConfig var4, GlowUpdater var5, ClanManager var6) {
      this.menuManager = var2;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.lang = var4;
      this.playerManager = var3;
      this.glowUpdater = var5;
      this.clanManager = var6;
   }

   public Menu create(Clan var1) {
      return this._native_api_16(var1);
   }

   private static Consumer _lambda_bridge_6() {
      return _jvm_bridge_21();
   }

   private static BiConsumer _lambda_bridge_7(ClanDisbandMenu var0, Clan var1, Menu var2) {
      switch ((5473 * 5474 & 1) != 0 ? 2018541634 : -265011078) {
         case -265011078:
            return _jvm_bridge_22(var0, var1, var2);
         case 2018541634:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_8(ClanDisbandMenu var0, Pair var1, Clan var2) {
      switch ((7171 * 7172 & 1) != 0 ? 659588174 : 999632094) {
         case 659588174:
            throw null;
         case 999632094:
            return _jvm_bridge_23(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_9(ClanDisbandMenu var0, Clan var1) {
      switch ((3739 * 3740 & 1) != 0 ? -1430653149 : 38592820) {
         case -1430653149:
            throw null;
         case 38592820:
            return _jvm_bridge_24(var0, var1);
         default:
            throw null;
      }
   }

   private static void _sec_db019d() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_860f5b(int var0, int var1) {
      String var2 = _c_8e4584[var0];
      switch (var2 != null ? 3682599 : -478849975) {
         case -478849975:
            byte[] var3 = _b_6ee3a3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -126,
               83,
               109,
               -68,
               -49,
               94,
               89,
               -109,
               96,
               107,
               -83,
               9,
               85,
               5,
               -38,
               102,
               -62,
               79,
               51,
               94,
               -90,
               44,
               -7,
               -93,
               -118,
               -34,
               126,
               -96,
               -32,
               93,
               -22,
               -52
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -546124575 : -1775396776) {
                  case -1775396776:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8e4584[var0] = var7;
                     return var7;
                  case -546124575:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (72961139) {
                        case 72961139:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 3682599:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6ee3a3[0] = new byte[]{
         54, 126, 80, -116, 121, 114, 109, -32, -44, 69, -100, 58, -84, 35, -29, 72, 119, 108, 13, 103, 95, 29, -36, -99, 62, -7, 93, -114
      };
      _b_6ee3a3[1] = new byte[]{-5, -64, 109, 26, -11, -40, 82, 57, 86, -93, -96, -82, 118, -121};
      _b_6ee3a3[2] = new byte[]{-107, -30, 39, -76, -64, -21, 71, -101, 119, -49, -10, 15, 94, -68, -112, 126, -101, -7, 108, 86, -77, -119, -75, -89};
      _b_6ee3a3[3] = new byte[]{-54, 115, -24, 78, -60, 108, -54, 99, 117};
      _b_6ee3a3[4] = new byte[]{-10, -16, -124, -4, -12, -16, -77};
      _b_6ee3a3[5] = new byte[]{47, -90, 75, -105, 118};
      _b_6ee3a3[6] = new byte[]{-101, -110, 4, 60, -42, -98};
   }

   private Menu _native_api_16(Clan var1) {
      switch ((8386 * 8387 & 1) != 0 ? -1521653343 : -1858889380) {
         case -1858889380:
            Menu var2 = this.menuManager.createMenu(this.menuTitle, this.inventoryItemSlotsMap.size());
            var2.removeOnClose(((-206066562 + 206066563) != 0));
            var2.onClick(_jvm_bridge_26());
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_27(this, var1, var2));
            return var2;
         case -1521653343:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17(Clan var1, Menu var2, Integer var3, String var4) {
      switch ((3262 * 3263 & 1) != 0 ? 964409761 : -1188316695) {
         case -1188316695:
            Pair var5 = this.itemsMap.get(var4);
            switch (var5 != null ? 1717948742 : -2117931788) {
               case 1717948742:
                  Sound var6 = _jvm_bridge_29((ItemBuilder)_jvm_bridge_28(var5));
                  ItemStack var7 = _jvm_bridge_31((ItemBuilder)_jvm_bridge_30(var5));
                  switch (var7 == null ? -1834315069 : -472059792) {
                     case -1834315069:
                        var7 = new ItemStack(Material.AIR);
                     case -472059792:
                        MenuItem var8 = this.menuManager.createItem(var7, _jvm_bridge_32(this, var5, var1));
                        switch (var6 != null ? 1916179162 : -81640671) {
                           case 1916179162:
                              var8.clickSound(var6);
                           case -81640671:
                              var2.setItem(var3, var8);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -2117931788:
                  return;
               default:
                  throw null;
            }
         case 964409761:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18(Pair var1, Clan var2, InventoryClickEvent var3) {
      switch ((5273 * 5274 & 1) != 0 ? -1562474705 : 740406947) {
         case -1562474705:
            throw null;
         case 740406947:
            switch (_jvm_bridge_34((ClanDisbandMenu.Action)_jvm_bridge_33(var1))) {
               case 1:
                  var2.getOnlineMembers().forEach(_jvm_bridge_35(this, var2));
                  var2.sendMessage(
                     _jvm_bridge_36(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(4270 ^ 4301),
                              (char)(8234 ^ 8261),
                              (char)(26809 ^ 26836),
                              (char)(31583 ^ 31538),
                              (char)('\uecd7' ^ '\uecb6'),
                              (char)('\uec04' ^ '\uec6a'),
                              (char)(5904 ^ 6004),
                              (char)('툆' ^ '툨'),
                              (char)(17119 ^ 17084),
                              (char)(10445 ^ 10401),
                              (char)(29902 ^ 29871),
                              (char)(6138 ^ 6036),
                              (char)('턀' ^ '턮'),
                              (char)(4142 ^ 4170),
                              (char)('쫣' ^ '쪊'),
                              (char)(28347 ^ 28360),
                              (char)(13927 ^ 13829),
                              (char)('\ueec8' ^ '\ueea9'),
                              (char)(19745 ^ 19791),
                              (char)('颿' ^ '飛'),
                              (char)(7350 ^ 7320),
                              (char)(14967 ^ 14868),
                              (char)('\uda0d' ^ '\uda61'),
                              (char)(15420 ^ 15453),
                              (char)('모' ^ '뫆'),
                              (char)(12389 ^ 12360),
                              (char)('촅' ^ '쵨'),
                              (char)('ꌱ' ^ 'ꍔ'),
                              (char)('\udf4d' ^ '\udf3e'),
                              (char)(16242 ^ 16129),
                              (char)('\udc34' ^ '\udc55'),
                              (char)(25396 ^ 25427),
                              (char)(28767 ^ 28730)
                           }
                        )
                     )
                  );
                  this.clanManager.deleteClan(var2.getOwner(), this.playerManager);
                  _jvm_bridge_38(var3.getWhoClicked(), _jvm_bridge_37(this.lang, _str_860f5b(0, 1565541079)));
                  var3.getWhoClicked().closeInventory();
                  switch (95397793) {
                     case 95397793:
                        return;
                     default:
                        throw null;
                  }
               case 2:
                  var3.getWhoClicked().closeInventory();
            }

            return;
         default:
            throw null;
      }
   }

   private void _native_api_19(Clan var1, Player var2) {
      switch ((4507 * 4508 & 1) != 0 ? -416153378 : -1952985276) {
         case -1952985276:
            _jvm_bridge_39(this.glowUpdater, var2, var1);
            return;
         case -416153378:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_20(InventoryClickEvent var0) {
      switch ((7813 * 7814 & 1) != 0 ? -736582633 : 1202560729) {
         case -736582633:
            throw null;
         case 1202560729:
            var0.setCancelled(((-569468044 ^ -569468043) != 0));
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_21() {
      return var0 -> _native_api_20(var0);
   }

   private static BiConsumer _jvm_bridge_22(ClanDisbandMenu var0, Clan var1, Menu var2) {
      return (var3, var4) -> this._native_api_17(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_23(ClanDisbandMenu var0, Pair var1, Clan var2) {
      return var3 -> this._native_api_18(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_24(ClanDisbandMenu var0, Clan var1) {
      return var2 -> this._native_api_19(var1, var2);
   }

   private static void _native_clinit_25() {
      _c_8e4584 = new String[7];
      _b_6ee3a3 = new byte[7][];
      _str_chunk_0();
      _sec_db019d();
   }

   private static Consumer _jvm_bridge_26() {
      return _lambda_bridge_6();
   }

   private static BiConsumer _jvm_bridge_27(ClanDisbandMenu var0, Clan var1, Menu var2) {
      return _lambda_bridge_7(var0, var1, var2);
   }

   private static Object _jvm_bridge_28(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_29(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_30(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_31(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_32(ClanDisbandMenu var0, Pair var1, Clan var2) {
      return _lambda_bridge_8(var0, var1, var2);
   }

   private static Object _jvm_bridge_33(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_34(ClanDisbandMenu.Action var0) {
      return var0.ordinal();
   }

   private static Consumer _jvm_bridge_35(ClanDisbandMenu var0, Clan var1) {
      return _lambda_bridge_9(var0, var1);
   }

   private static String _jvm_bridge_36(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_37(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_38(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_39(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   public static enum Action {
      NONE,
      ACCEPT,
      DENY;

      private static final ClanDisbandMenu.Action[] $VALUES = $values();
      private static String[] _c_fa0736 = new String[3];
      private static byte[][] _b_275d91 = new byte[3][];

      private static ClanDisbandMenu.Action[] $values() {
         return _native_api_15();
      }

      static {
         _str_chunk_0();
      }

      private static ClanDisbandMenu.Action[] _f_668d96() {
         return $VALUES;
      }

      private static ClanDisbandMenu.Action _f_d2e378() {
         return NONE;
      }

      private static ClanDisbandMenu.Action _f_66d60d() {
         return ACCEPT;
      }

      private static ClanDisbandMenu.Action _f_cdc357() {
         return DENY;
      }

      private static String _str_c6cf6b(int var0, int var1) {
         String var2 = _c_fa0736[var0];
         switch (var2 != null ? -344485935 : 1357802544) {
            case -344485935:
               return var2;
            case 1357802544:
               byte[] var3 = _b_275d91[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  55,
                  124,
                  -127,
                  -104,
                  -14,
                  -15,
                  -108,
                  -107,
                  -54,
                  -95,
                  -3,
                  17,
                  -63,
                  122,
                  -20,
                  -13,
                  -105,
                  -10,
                  -62,
                  87,
                  -84,
                  74,
                  40,
                  -47,
                  -81,
                  -59,
                  35,
                  -79,
                  121,
                  -113,
                  -95,
                  -36
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -364241978 : 1326399821) {
                     case -364241978:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2045502396) {
                           case -2045502396:
                              continue;
                           default:
                              throw null;
                        }
                     case 1326399821:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_fa0736[var0] = var7;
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
         _b_275d91[0] = new byte[]{113, -69, -124, -5};
         _b_275d91[1] = new byte[]{114, -74, -66, 101, -90, 44};
         _b_275d91[2] = new byte[]{13, -66, -23, -37};
      }

      private static ClanDisbandMenu.Action[] _native_api_13() {
         switch ((5996 * 5997 & 1) != 0 ? -1797925681 : -1795886612) {
            case -1797925681:
               throw null;
            case -1795886612:
               return (ClanDisbandMenu.Action[])_jvm_bridge_16().clone();
            default:
               throw null;
         }
      }

      private static ClanDisbandMenu.Action _native_api_14(String var0) {
         switch ((5973 * 5974 & 1) != 0 ? 1697927716 : 213033930) {
            case 213033930:
               return Enum.valueOf(ClanDisbandMenu.Action.class, var0);
            case 1697927716:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanDisbandMenu.Action[] _native_api_15() {
         switch ((7716 * 7717 & 1) != 0 ? -1396558963 : 1377730459) {
            case -1396558963:
               throw null;
            case 1377730459:
               ClanDisbandMenu.Action[] var10000 = new ClanDisbandMenu.Action[-57805401 + 57805404];
               var10000[-148269134 + 148269134] = _jvm_bridge_17();
               var10000[-11324041 + 11324042] = _jvm_bridge_18();
               var10000[-866875019 ^ -866875017] = _jvm_bridge_19();
               return var10000;
            default:
               throw null;
         }
      }

      private static ClanDisbandMenu.Action[] _jvm_bridge_16() {
         return _f_668d96();
      }

      private static ClanDisbandMenu.Action _jvm_bridge_17() {
         return _f_d2e378();
      }

      private static ClanDisbandMenu.Action _jvm_bridge_18() {
         return _f_66d60d();
      }

      private static ClanDisbandMenu.Action _jvm_bridge_19() {
         return _f_cdc357();
      }
   }
}
