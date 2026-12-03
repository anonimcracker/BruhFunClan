package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanPermission;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanKickConfirmationMenuConfig;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.fun.FunStore;
import t.me.bruhstudio.bruhfunclan.fun.FunUi;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanKickConfirmationMenu {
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
   private Map<String, Pair<ClanKickConfirmationMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private LangConfig lang;
   private ClanPlayerManager playerManager;
   private GlowUpdater glowUpdater;
   private static String[] _c_cb3b22;
   private static byte[][] _b_18fbc3;

   public ClanKickConfirmationMenu(ClanKickConfirmationMenuConfig var1, MenuManager var2, ClanPlayerManager var3, LangConfig var4, GlowUpdater var5) {
      this.menuManager = var2;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.lang = var4;
      this.playerManager = var3;
      this.glowUpdater = var5;
   }

   public void reload(ClanKickConfirmationMenuConfig var1, MenuManager var2, ClanPlayerManager var3, LangConfig var4, GlowUpdater var5) {
      this._native_api_24(var1, var2, var3, var4, var5);
   }

   public Menu create(Clan var1, String var2, Player var3, boolean var4) {
      return this._native_api_25(var1, var2, var3, var4);
   }

   private static Consumer _lambda_bridge_10() {
      return _jvm_bridge_33();
   }

   private static BiConsumer _lambda_bridge_11(ClanKickConfirmationMenu var0, boolean var1, String var2, Player var3, Clan var4, Menu var5) {
      switch ((4196 * 4197 & 1) != 0 ? -683034156 : 5910107) {
         case -683034156:
            throw null;
         case 5910107:
            return _jvm_bridge_34(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_12(ClanKickConfirmationMenu var0, Pair var1, boolean var2, String var3, Player var4, Clan var5) {
      switch ((8436 * 8437 & 1) != 0 ? -1918264378 : -2101479283) {
         case -2101479283:
            return _jvm_bridge_35(var0, var1, var2, var3, var4, var5);
         case -1918264378:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_36();
   }

   private static Predicate _lambda_bridge_14(String var0) {
      return _jvm_bridge_37(var0);
   }

   private static Function _lambda_bridge_15() {
      return _jvm_bridge_38();
   }

   private static Predicate _lambda_bridge_16(String var0) {
      return _jvm_bridge_39(var0);
   }

   private static void _sec_9da923() {
   }

   static {
      _native_clinit_40();
   }

   private static String _str_e5f3c8(int var0, int var1) {
      String var2 = _c_cb3b22[var0];
      switch (var2 != null ? 388723707 : -872400665) {
         case -872400665:
            byte[] var3 = _b_18fbc3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               25,
               -98,
               -54,
               90,
               110,
               -42,
               98,
               43,
               88,
               47,
               -23,
               -15,
               -43,
               -67,
               -70,
               -121,
               68,
               -98,
               -84,
               -52,
               -57,
               -15,
               116,
               -48,
               -33,
               121,
               73,
               -36,
               -100,
               50,
               -105,
               119
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1417443881 : 1265029012) {
                  case -1417443881:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (711841325) {
                        case 711841325:
                           continue;
                        default:
                           throw null;
                     }
                  case 1265029012:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cb3b22[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 388723707:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_18fbc3[0] = new byte[]{
         82,
         1,
         0,
         93,
         107,
         68,
         -83,
         47,
         25,
         -78,
         108,
         -13,
         -108,
         45,
         122,
         -64,
         28,
         1,
         102,
         -36,
         -118,
         112,
         -14,
         -41,
         -104,
         -2,
         -49,
         -45,
         -37,
         -76,
         82,
         122,
         84,
         9
      };
      _b_18fbc3[1] = new byte[]{90, -80, 59, -52, 113, -19, -115, -125, 80, 16, 25, 99, -106};
      _b_18fbc3[2] = new byte[]{
         -88,
         78,
         110,
         97,
         -111,
         11,
         -61,
         19,
         -29,
         -3,
         2,
         -49,
         110,
         98,
         20,
         -4,
         -26,
         78,
         8,
         -32,
         112,
         63,
         -100,
         -20,
         126,
         -24,
         -30,
         -26,
         58,
         -93,
         63,
         71,
         -90,
         64,
         106,
         125
      };
      _b_18fbc3[3] = new byte[]{
         -84, -108, -91, -121, -107, -47, 8, -11, -25, 39, -55, 41, 106, -72, -33, 26, -15, -103, -52, 11, 60, -4, 19, 0, 98, 50, 40, 24, 36, 49, -21
      };
      _b_18fbc3[4] = new byte[]{84, 42, -49, 63, 36, 121, 109, 20, 9, -105, -25, -108, -125, 78, -89, -1, 2, 40};
      _b_18fbc3[5] = new byte[]{-63, 104, 21, 93, -93, 62};
      _b_18fbc3[6] = new byte[]{
         76, 30, 76, -24, 117, 91, -31, -102, 7, -83, 32, 70, -118, 50, 54, 117, 31, 23, 56, 99, -112, 122, -10, 33, -99, -6, -125, 107, -61, -67, 27, -50, 75
      };
      _b_18fbc3[7] = new byte[]{
         121, 68, -101, 14, 64, 1, 54, 124, 50, -9, -9, -96, -65, 104, -31, -109, 42, 77, -17, -123, -91, 32, 33, -57, -88, -96, 84, -123, -13, -27, -55
      };
      _b_18fbc3[8] = new byte[]{
         88,
         125,
         -73,
         -81,
         45,
         52,
         22,
         -99,
         25,
         -49,
         -104,
         7,
         -39,
         90,
         -61,
         124,
         13,
         60,
         -52,
         56,
         -124,
         4,
         1,
         58,
         -48,
         -101,
         54,
         48,
         -109,
         -40,
         -24,
         -102,
         85,
         118,
         -65,
         -90
      };
      _b_18fbc3[9] = new byte[]{
         -117,
         -43,
         -2,
         -47,
         -2,
         -100,
         95,
         -29,
         -54,
         103,
         -47,
         121,
         10,
         -14,
         -118,
         2,
         -34,
         -108,
         -123,
         70,
         87,
         -84,
         72,
         68,
         3,
         52,
         99,
         23,
         3,
         121,
         -70,
         -68,
         -123,
         -33,
         -2,
         -34,
         -6,
         -128
      };
   }

   private static void _str_chunk_1() {
      _b_18fbc3[10] = new byte[]{2, -80, 38, 112, 119, -7, -121, 66, 67, 2, 9, -40, -125, -105, 82, -93, 87, -15, 67, -28, -110, -64, -112, -27, -54};
      _b_18fbc3[11] = new byte[]{
         51, -123, 109, -110, 70, -52, -52, -96, 114, 55, 66, 58, -78, -94, 25, 65, 102, -60, 5, 8, -32, -15, -109, 30, -1, 110, -24, 84, -70, 49, 51, -73, 34
      };
      _b_18fbc3[12] = new byte[]{
         -11,
         -18,
         -108,
         52,
         -128,
         -89,
         53,
         6,
         -76,
         92,
         -69,
         -100,
         116,
         -55,
         -32,
         -25,
         -96,
         -81,
         -14,
         -86,
         59,
         -99,
         38,
         -76,
         53,
         75,
         14,
         -80,
         62,
         70,
         -51,
         23,
         -3,
         -28,
         -99
      };
      _b_18fbc3[13] = new byte[]{
         108,
         -126,
         -36,
         86,
         25,
         -53,
         125,
         100,
         45,
         48,
         -13,
         -2,
         -19,
         -91,
         -88,
         -123,
         57,
         -61,
         -70,
         -56,
         -94,
         -15,
         110,
         -42,
         -84,
         39,
         70,
         -46,
         -89,
         34,
         -128,
         119,
         97
      };
      _b_18fbc3[14] = new byte[]{24, 57, 14, -15, 44, 100, -83, -116, 22, -45, 32, 91, -114, 11};
      _b_18fbc3[15] = new byte[]{-1, 57, 82, 31, -112, 117, -82, 110, -66, -99, 96, -70, 47, 18, 34, -46, -20, 62, 33, -119, 35, 66, -22, -103};
      _b_18fbc3[16] = new byte[]{-67, 71, 100, -91, -119, 29, -38, -42, -95};
      _b_18fbc3[17] = new byte[]{51, 70, -85, -41, 11, 3, 0};
      _b_18fbc3[18] = new byte[]{-41, -64, -25, 77, -76};
      _b_18fbc3[19] = new byte[]{-45, 117, 8, -27, -92, 60};
   }

   private void _native_api_24(ClanKickConfirmationMenuConfig var1, MenuManager var2, ClanPlayerManager var3, LangConfig var4, GlowUpdater var5) {
      switch ((3594 * 3595 & 1) != 0 ? 902091907 : -1307066292) {
         case -1307066292:
            this.menuManager = var2;
            this.menuTitle = _jvm_bridge_41(var1);
            this.itemsMap = _jvm_bridge_42(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_43(var1);
            this.lang = var4;
            this.playerManager = var3;
            this.glowUpdater = var5;
            return;
         case 902091907:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_25(Clan var1, String var2, Player var3, boolean var4) {
      switch ((4478 * 4479 & 1) != 0 ? -716006111 : -1256791730) {
         case -1256791730:
            Menu var5 = this.menuManager
               .createMenu(
                  _jvm_bridge_44(
                     Fun.I.ui,
                     new String(
                        new char[]{
                           (char)('ꔽ' ^ 'ꕖ'),
                           (char)('齪' ^ '鼃'),
                           (char)('촍' ^ '쵮'),
                           (char)('ꑌ' ^ 'ꐧ'),
                           (char)('蛙' ^ '蛴'),
                           (char)(11062 ^ 11093),
                           (char)(19194 ^ 19093),
                           (char)('닼' ^ '늒'),
                           (char)('鬉' ^ '魯'),
                           (char)('\uee2b' ^ '\uee42'),
                           (char)('낾' ^ '냌'),
                           (char)('蝳' ^ '蜞')
                        }
                     ),
                     var3,
                     -577240432 ^ -577240432,
                     Map.of(
                        new String(
                           new char[]{
                              (char)('꾞' ^ '꿮'), (char)('\ue5be' ^ '\ue5d2'), (char)('鉞' ^ '鈿'), (char)('힜' ^ 'ퟥ'), (char)('鸗' ^ '鹲'), (char)('쉜' ^ '숮')
                           }
                        ),
                        var2
                     )
                  ),
                  this.inventoryItemSlotsMap.size()
               );
            var5.setData(
               new String(
                  new char[]{
                     (char)('选' ^ '遽'),
                     (char)('錙' ^ '鍱'),
                     (char)('\udcef' ^ '\udc8a'),
                     (char)(17917 ^ 17808),
                     (char)('\uef71' ^ '\uef14'),
                     (char)(8634 ^ 8599),
                     (char)('躎' ^ '軧'),
                     (char)(31589 ^ 31505),
                     (char)(22488 ^ 22461),
                     (char)('\uedb0' ^ '\ueddd'),
                     (char)(25751 ^ 25828)
                  }
               ),
               Boolean.valueOf(((-59921065 + 59921066) != 0))
            );
            var5.removeOnClose(((-159012932 + 159012933) != 0));
            var5.onClick(_jvm_bridge_45());
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_46(this, var4, var2, var3, var1, var5));
            return var5;
         case -716006111:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_26(boolean var1, String var2, Player var3, Clan var4, Menu var5, Integer var6, String var7) {
      switch ((365 * 366 & 1) != 0 ? 1781435365 : -1295118560) {
         case -1295118560:
            Pair var8 = this.itemsMap.get(var7);
            switch (var8 != null ? -1880630906 : -1414918575) {
               case -1880630906:
                  Sound var9 = _jvm_bridge_48((ItemBuilder)_jvm_bridge_47(var8));
                  ItemStack var10 = _jvm_bridge_50((ItemBuilder)_jvm_bridge_49(var8));
                  switch (var10 == null ? -1954489102 : -658698682) {
                     case -1954489102:
                        var10 = new ItemStack(Material.AIR);
                     case -658698682:
                        MenuItem var11 = this.menuManager.createItem(var10, _jvm_bridge_51(this, var8, var1, var2, var3, var4));
                        switch (var9 != null ? -1811801860 : 1198459201) {
                           case -1811801860:
                              var11.clickSound(var9);
                           case 1198459201:
                              var5.setItem(var6, var11);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1414918575:
                  return;
               default:
                  throw null;
            }
         case 1781435365:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27(Pair var1, boolean var2, String var3, Player var4, Clan var5, InventoryClickEvent var6) {
      switch ((8726 * 8727 & 1) != 0 ? -1879013844 : -1491297023) {
         case -1879013844:
            throw null;
         case -1491297023:
            switch (_jvm_bridge_53((ClanKickConfirmationMenu.Action)_jvm_bridge_52(var1))) {
               case 1:
                  switch (var2 ? -2043381658 : 47252592) {
                     case -2043381658:
                        ClanPlayer var10 = this.playerManager.getPlayer(var6.getWhoClicked().getName());
                        Object var11 = Bukkit.getPlayer(var3);
                        switch (var11 == null ? 2088556117 : 1608724192) {
                           case 2088556117:
                              var11 = (OfflinePlayer)var10.getClan()
                                 .getMembers()
                                 .stream()
                                 .map(_jvm_bridge_54())
                                 .filter(_jvm_bridge_55(var3))
                                 .findFirst()
                                 .orElse(null);
                              switch (var11 == null ? -614432131 : -2145640833) {
                                 case -2145640833:
                                    break;
                                 case -614432131:
                                    _jvm_bridge_57(var4, _jvm_bridge_56(this.lang, _str_e5f3c8(0, 1772876584)).replace(_str_e5f3c8(1, -140681626), var3));
                                    var6.getWhoClicked().closeInventory();
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1608724192:
                              switch (!var10.getClan().getMembers().contains(var11.getName()) ? -1133491491 : 899339973) {
                                 case -1133491491:
                                    _jvm_bridge_59(
                                       var4, _jvm_bridge_58(this.lang, _str_e5f3c8(2, 1439022290)).replace(_str_e5f3c8(1, -140681626), var11.getName())
                                    );
                                    var6.getWhoClicked().closeInventory();
                                    return;
                                 case 899339973:
                                    switch (var11.getName().equals(var10.getClanId()) ? 1459149465 : 1065988497) {
                                       case 1065988497:
                                          FunStore var13 = Fun.I.store;
                                          String var14 = var5.getOwner();
                                          Fun var15 = Fun.I;
                                          String var16 = Fun.I.cfg.getString(_str_e5f3c8(4, 293002533));
                                          Object[] var17 = new Object[(160855340 ^ -160855338) + ((160855340 & -160855338) << 1)];
                                          var17[(213335038 ^ -213335038) + ((213335038 & -213335038) << 1)] = _str_e5f3c8(5, 2126420648);
                                          var17[-30819546 + 30819547] = var11.getName();
                                          _jvm_bridge_63(var13, var14, _jvm_bridge_62(var15, var16, var17));
                                          var5.kickMember(var11.getName());
                                          ClanPlayer var12 = this.playerManager.getPlayer(var11.getName());
                                          switch (var12 != null ? 986575774 : -1404254887) {
                                             case 986575774:
                                                var12.setClan(null);
                                             case -1404254887:
                                                switch (var11.isOnline() ? 1493502409 : -1500200317) {
                                                   case 1493502409:
                                                      _jvm_bridge_65((Player)var11, _jvm_bridge_64(this.lang, _str_e5f3c8(6, -588780490)));
                                                      _jvm_bridge_66(this.glowUpdater, (Player)var11, var5);
                                                   case -1500200317:
                                                      _jvm_bridge_68(
                                                         var5,
                                                         _jvm_bridge_67(this.lang, _str_e5f3c8(7, 976270851))
                                                            .replace(_str_e5f3c8(1, -140681626), var11.getName())
                                                      );
                                                      var6.getWhoClicked().closeInventory();
                                                      switch (-1242294710) {
                                                         case -1242294710:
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
                                       case 1459149465:
                                          _jvm_bridge_61(var4, _jvm_bridge_60(this.lang, _str_e5f3c8(3, -1290901802)));
                                          var6.getWhoClicked().closeInventory();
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
                     case 47252592:
                        ClanPlayer var7 = this.playerManager.getPlayer(var6.getWhoClicked().getName());
                        Object var8 = Bukkit.getPlayer(var3);
                        switch (var8 == null ? 1515937862 : 1862777495) {
                           case 1515937862:
                              var8 = (OfflinePlayer)var7.getClan()
                                 .getMembers()
                                 .stream()
                                 .map(_jvm_bridge_69())
                                 .filter(_jvm_bridge_70(var3))
                                 .findFirst()
                                 .orElse(null);
                              switch (var8 == null ? -528444586 : 292854139) {
                                 case -528444586:
                                    _jvm_bridge_72(var4, _jvm_bridge_71(this.lang, _str_e5f3c8(8, -1743746014)).replace(_str_e5f3c8(1, -140681626), var3));
                                    var6.getWhoClicked().closeInventory();
                                    return;
                                 case 292854139:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1862777495:
                              switch (!var7.getClan().getMembers().contains(var8.getName()) ? 1999456300 : 162080669) {
                                 case 162080669:
                                    switch (!this.playerManager.getPlayer(var6.getWhoClicked().getName()).hasPermission(ClanPermission.KICK_MEMBERS)
                                       ? -1280113462
                                       : 1376065082) {
                                       case -1280113462:
                                          _jvm_bridge_76(var4, _jvm_bridge_75(this.lang, _str_e5f3c8(10, 1199653240)));
                                          var6.getWhoClicked().closeInventory();
                                          return;
                                       case 1376065082:
                                          switch (var8.getName().equals(var7.getClanId()) ? -587388772 : -292901983) {
                                             case -587388772:
                                                _jvm_bridge_78(var4, _jvm_bridge_77(this.lang, _str_e5f3c8(11, -1513458615)));
                                                var6.getWhoClicked().closeInventory();
                                                return;
                                             case -292901983:
                                                FunStore var10000 = Fun.I.store;
                                                String var10001 = var5.getOwner();
                                                Fun var10002 = Fun.I;
                                                String var10003 = Fun.I.cfg.getString(_str_e5f3c8(4, 293002533));
                                                Object[] var10004 = new Object[-179808007 + 179808009];
                                                var10004[1231213136 ^ 1231213136] = _str_e5f3c8(5, 2126420648);
                                                var10004[(32693309 ^ -32693308) + ((32693309 & -32693308) << 1)] = var8.getName();
                                                _jvm_bridge_80(var10000, var10001, _jvm_bridge_79(var10002, var10003, var10004));
                                                var5.kickMember(var8.getName());
                                                ClanPlayer var9 = this.playerManager.getPlayer(var8.getName());
                                                switch (var9 != null ? -1890910759 : -1201857256) {
                                                   case -1890910759:
                                                      var9.setClan(null);
                                                   case -1201857256:
                                                      switch (var8.isOnline() ? 1085955408 : -1591995331) {
                                                         case 1085955408:
                                                            _jvm_bridge_82((Player)var8, _jvm_bridge_81(this.lang, _str_e5f3c8(12, 53682063)));
                                                            _jvm_bridge_83(this.glowUpdater, (Player)var8, var5);
                                                         case -1591995331:
                                                            _jvm_bridge_85(
                                                               var5,
                                                               _jvm_bridge_84(this.lang, _str_e5f3c8(13, 1635480342))
                                                                  .replace(_str_e5f3c8(1, -140681626), var8.getName())
                                                            );
                                                            var6.getWhoClicked().closeInventory();
                                                            switch (-897954379) {
                                                               case -897954379:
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
                                 case 1999456300:
                                    _jvm_bridge_74(
                                       var4, _jvm_bridge_73(this.lang, _str_e5f3c8(9, -430365455)).replace(_str_e5f3c8(1, -140681626), var8.getName())
                                    );
                                    var6.getWhoClicked().closeInventory();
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
               case 2:
                  var6.getWhoClicked().closeInventory();
            }

            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_28(String var0, OfflinePlayer var1) {
      switch ((9807 * 9808 & 1) != 0 ? -1372312526 : 1516105962) {
         case -1372312526:
            throw null;
         case 1516105962:
            return var1.getName().equalsIgnoreCase(var0);
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_29(String var0) {
      switch ((6912 * 6913 & 1) != 0 ? -593652974 : -841851345) {
         case -841851345:
            return (OfflinePlayer)Optional.ofNullable(Bukkit.getPlayer(var0)).orElse(Bukkit.getOfflinePlayer(var0));
         case -593652974:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_30(String var0, OfflinePlayer var1) {
      switch ((6539 * 6540 & 1) != 0 ? -1563276649 : -187963894) {
         case -1563276649:
            throw null;
         case -187963894:
            return var1.getName().equalsIgnoreCase(var0);
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_31(String var0) {
      switch ((3250 * 3251 & 1) != 0 ? -551364536 : 941701508) {
         case -551364536:
            throw null;
         case 941701508:
            return (OfflinePlayer)Optional.ofNullable(Bukkit.getPlayer(var0)).orElse(Bukkit.getOfflinePlayer(var0));
         default:
            throw null;
      }
   }

   private static void _native_api_32(InventoryClickEvent var0) {
      switch ((8588 * 8589 & 1) != 0 ? -1467327287 : -59576112) {
         case -1467327287:
            throw null;
         case -59576112:
            var0.setCancelled((((259527827 ^ -259527826) + ((259527827 & -259527826) << 1)) != 0));
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_33() {
      return var0 -> _native_api_32(var0);
   }

   private static BiConsumer _jvm_bridge_34(ClanKickConfirmationMenu var0, boolean var1, String var2, Player var3, Clan var4, Menu var5) {
      return (var6, var7) -> this._native_api_26(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Consumer _jvm_bridge_35(ClanKickConfirmationMenu var0, Pair var1, boolean var2, String var3, Player var4, Clan var5) {
      return var6 -> this._native_api_27(var1, var2, var3, var4, var5, var6);
   }

   private static Function _jvm_bridge_36() {
      return var0 -> _native_api_31(var0);
   }

   private static Predicate _jvm_bridge_37(String var0) {
      return var1 -> _native_api_30(var0, var1);
   }

   private static Function _jvm_bridge_38() {
      return var0 -> _native_api_29(var0);
   }

   private static Predicate _jvm_bridge_39(String var0) {
      return var1 -> _native_api_28(var0, var1);
   }

   private static void _native_clinit_40() {
      _c_cb3b22 = new String[20];
      _b_18fbc3 = new byte[20][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_9da923();
   }

   private static String _jvm_bridge_41(ClanKickConfirmationMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_42(ClanKickConfirmationMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_43(ClanKickConfirmationMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static Component _jvm_bridge_44(FunUi var0, String var1, Player var2, int var3, Map var4) {
      return var0.title(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_45() {
      return _lambda_bridge_10();
   }

   private static BiConsumer _jvm_bridge_46(ClanKickConfirmationMenu var0, boolean var1, String var2, Player var3, Clan var4, Menu var5) {
      return _lambda_bridge_11(var0, var1, var2, var3, var4, var5);
   }

   private static Object _jvm_bridge_47(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_48(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_49(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_50(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_51(ClanKickConfirmationMenu var0, Pair var1, boolean var2, String var3, Player var4, Clan var5) {
      return _lambda_bridge_12(var0, var1, var2, var3, var4, var5);
   }

   private static Object _jvm_bridge_52(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_53(ClanKickConfirmationMenu.Action var0) {
      return var0.ordinal();
   }

   private static Function _jvm_bridge_54() {
      return _lambda_bridge_13();
   }

   private static Predicate _jvm_bridge_55(String var0) {
      return _lambda_bridge_14(var0);
   }

   private static String _jvm_bridge_56(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_57(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_58(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_59(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_60(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_61(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_62(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_63(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static String _jvm_bridge_64(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_65(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_66(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   private static String _jvm_bridge_67(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_68(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Function _jvm_bridge_69() {
      return _lambda_bridge_15();
   }

   private static Predicate _jvm_bridge_70(String var0) {
      return _lambda_bridge_16(var0);
   }

   private static String _jvm_bridge_71(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_72(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_73(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_74(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_75(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_76(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_77(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_78(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_79(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_80(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static String _jvm_bridge_81(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_82(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_83(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   private static String _jvm_bridge_84(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_85(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   public static enum Action {
      NONE,
      ACCEPT,
      DENY;

      private static final ClanKickConfirmationMenu.Action[] $VALUES = $values();
      private static String[] _c_d352fa = new String[3];
      private static byte[][] _b_e7cdb1 = new byte[3][];

      private static ClanKickConfirmationMenu.Action[] $values() {
         return _native_api_15();
      }

      static {
         _str_chunk_0();
      }

      private static ClanKickConfirmationMenu.Action[] _f_6641b6() {
         return $VALUES;
      }

      private static ClanKickConfirmationMenu.Action _f_f755c5() {
         return NONE;
      }

      private static ClanKickConfirmationMenu.Action _f_99019b() {
         return ACCEPT;
      }

      private static ClanKickConfirmationMenu.Action _f_ceec53() {
         return DENY;
      }

      private static String _str_a80b0b(int var0, int var1) {
         String var2 = _c_d352fa[var0];
         switch (var2 != null ? -646333948 : -946925342) {
            case -946925342:
               byte[] var3 = _b_e7cdb1[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  32,
                  10,
                  -22,
                  -86,
                  76,
                  -50,
                  -2,
                  17,
                  -29,
                  42,
                  -21,
                  -85,
                  103,
                  -61,
                  -117,
                  123,
                  -58,
                  82,
                  43,
                  3,
                  -68,
                  -30,
                  26,
                  26,
                  -7,
                  -126,
                  -12,
                  -32,
                  0,
                  126,
                  -26,
                  -8
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1652176076 : -2025658796) {
                     case -2025658796:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_d352fa[var0] = var7;
                        return var7;
                     case 1652176076:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1204439901) {
                           case 1204439901:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case -646333948:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_e7cdb1[0] = new byte[]{16, 87, -91, -49};
         _b_e7cdb1[1] = new byte[]{-10, -5, -97, 81, -117, 40};
         _b_e7cdb1[2] = new byte[]{-98, -7, -44, -17};
      }

      private static ClanKickConfirmationMenu.Action[] _native_api_13() {
         switch ((1564 * 1565 & 1) != 0 ? 1886257833 : 1850669642) {
            case 1850669642:
               return (ClanKickConfirmationMenu.Action[])_jvm_bridge_16().clone();
            case 1886257833:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanKickConfirmationMenu.Action _native_api_14(String var0) {
         switch ((3056 * 3057 & 1) != 0 ? -564156719 : -478641400) {
            case -564156719:
               throw null;
            case -478641400:
               return Enum.valueOf(ClanKickConfirmationMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanKickConfirmationMenu.Action[] _native_api_15() {
         switch ((4623 * 4624 & 1) != 0 ? 106154575 : -1598022006) {
            case -1598022006:
               ClanKickConfirmationMenu.Action[] var10000 = new ClanKickConfirmationMenu.Action[-109820017 + 109820020];
               var10000[-1770296964 ^ -1770296964] = _jvm_bridge_17();
               var10000[-207397839 + 207397840] = _jvm_bridge_18();
               var10000[(238159014 ^ -238159012) + ((238159014 & -238159012) << 1)] = _jvm_bridge_19();
               return var10000;
            case 106154575:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanKickConfirmationMenu.Action[] _jvm_bridge_16() {
         return _f_6641b6();
      }

      private static ClanKickConfirmationMenu.Action _jvm_bridge_17() {
         return _f_f755c5();
      }

      private static ClanKickConfirmationMenu.Action _jvm_bridge_18() {
         return _f_99019b();
      }

      private static ClanKickConfirmationMenu.Action _jvm_bridge_19() {
         return _f_ceec53();
      }
   }
}
