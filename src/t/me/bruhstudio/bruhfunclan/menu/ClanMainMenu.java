package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanPermission;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanMainMenuConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanMainMenu {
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
   private ClanMemberMenu clanMemberMenu;
   private ClanLevelMenu clanLevelMenu;
   private ClanGlobalGlowMenu clanGlobalGlowMenu;
   private ClanPlayerManager playerManager;
   private String menuTitle;
   private Map<String, Pair<ClanMainMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private Map<Integer, String> clansTopLines;
   private JdbiExecutor executor;
   private LangConfig lang;
   private ClansConfig clansConfig;
   private DecimalFormat decimalFormat;
   private static String[] _c_1fd7f2;
   private static byte[][] _b_bb69db;

   public ClanMainMenu(
      MenuManager var1,
      ClanMemberMenu var2,
      ClanLevelMenu var3,
      ClanGlobalGlowMenu var4,
      ClanPlayerManager var5,
      ClanMainMenuConfig var6,
      JdbiExecutor var7,
      LangConfig var8,
      ClansConfig var9
   ) {
      this.menuManager = var1;
      this.clanMemberMenu = var2;
      this.clanLevelMenu = var3;
      this.clanGlobalGlowMenu = var4;
      this.playerManager = var5;
      this.menuTitle = var6.getMenuTitle();
      this.itemsMap = var6.getItemMap();
      this.inventoryItemSlotsMap = var6.getInventoryItemSlotsMap();
      this.clansTopLines = var6.getTopLinesMap();
      this.executor = var7;
      this.lang = var8;
      this.clansConfig = var9;
      this.decimalFormat = new DecimalFormat(var8.decimalFormat(), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
   }

   public void reload(
      MenuManager var1,
      ClanMemberMenu var2,
      ClanLevelMenu var3,
      ClanGlobalGlowMenu var4,
      ClanPlayerManager var5,
      ClanMainMenuConfig var6,
      JdbiExecutor var7,
      LangConfig var8,
      ClansConfig var9
   ) {
      this._native_api_31(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public Menu create(Clan var1, Boolean var2) {
      return this._native_api_32(var1, var2);
   }

   private ItemStack applyPlaceholders(ItemStack var1, Clan var2, int var3, Map<Integer, TopEntry> var4) {
      return this._native_api_33(var1, var2, var3, var4);
   }

   private static Consumer _lambda_bridge_14() {
      return _jvm_bridge_44();
   }

   private static ExtensionConsumer _lambda_bridge_15(ClanMainMenu var0, Clan var1, Boolean var2, Menu var3) {
      switch ((4857 * 4858 & 1) != 0 ? 552618753 : -1162382906) {
         case -1162382906:
            return _jvm_bridge_45(var0, var1, var2, var3);
         case 552618753:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_46();
   }

   private static BiConsumer _lambda_bridge_17(ClanMainMenu var0, ArrayList var1) {
      switch ((6589 * 6590 & 1) != 0 ? 224347005 : -1936612167) {
         case -1936612167:
            return _jvm_bridge_47(var0, var1);
         case 224347005:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_18(HashMap var0, ClansDao var1) {
      switch ((420 * 421 & 1) != 0 ? 545803753 : 835233106) {
         case 545803753:
            throw null;
         case 835233106:
            return _jvm_bridge_48(var0, var1);
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_19(ClanMainMenu var0, Clan var1, int var2, HashMap var3, Boolean var4, Menu var5) {
      switch ((5234 * 5235 & 1) != 0 ? 1689013847 : -686983577) {
         case -686983577:
            return _jvm_bridge_49(var0, var1, var2, var3, var4, var5);
         case 1689013847:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_20(ClanMainMenu var0, Pair var1, Clan var2, Boolean var3) {
      switch ((8796 * 8797 & 1) != 0 ? 976497730 : 1197298559) {
         case 976497730:
            throw null;
         case 1197298559:
            return _jvm_bridge_50(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_21(ClanMainMenu var0, Clan var1, Boolean var2) {
      switch ((1931 * 1932 & 1) != 0 ? -1819170263 : 1148468905) {
         case -1819170263:
            throw null;
         case 1148468905:
            return _jvm_bridge_51(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_22(ClanMainMenu var0, Clan var1, Boolean var2) {
      switch ((5390 * 5391 & 1) != 0 ? -1283429976 : 1065409153) {
         case -1283429976:
            throw null;
         case 1065409153:
            return _jvm_bridge_52(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_23(ClanMainMenu var0, Clan var1, Boolean var2) {
      switch ((4913 * 4914 & 1) != 0 ? -1794735358 : 682613485) {
         case -1794735358:
            throw null;
         case 682613485:
            return _jvm_bridge_53(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static void _sec_a79a23() {
   }

   static {
      _native_clinit_54();
   }

   private static String _str_856ced(int var0, int var1) {
      String var2 = _c_1fd7f2[var0];
      switch (var2 != null ? -818843681 : 123265491) {
         case -818843681:
            return var2;
         case 123265491:
            byte[] var3 = _b_bb69db[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               122,
               -57,
               -102,
               20,
               -42,
               57,
               -112,
               96,
               -127,
               52,
               105,
               -76,
               -13,
               -10,
               84,
               -96,
               25,
               38,
               -81,
               -92,
               114,
               99,
               -69,
               -20,
               107,
               50,
               -111,
               84,
               -97,
               -20,
               -82,
               29
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1116006847 : -1379325045) {
                  case -1379325045:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1fd7f2[var0] = var7;
                     return var7;
                  case -1116006847:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-817237924) {
                        case -817237924:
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
      _b_bb69db[0] = new byte[]{106, -52, 71, 118, -117, 54, 74, 25, -41, 49, -89, -51, -103, -21, -108, -57, 9};
      _b_bb69db[1] = new byte[]{-119, -108, 118, -4, 105, 103, 107, -117, 59, 99, -84, 94, 74, -88, -95, 91, -68, 49};
      _b_bb69db[2] = new byte[]{-116, 46, 24};
      _b_bb69db[3] = new byte[]{
         122,
         110,
         -21,
         27,
         -77,
         113,
         91,
         10,
         1,
         -8,
         -57,
         73,
         -13,
         95,
         109,
         -81,
         124,
         24,
         100,
         -50,
         -128,
         63,
         112,
         -122,
         -47,
         -2,
         63,
         -40,
         -97,
         69,
         -98,
         18,
         31,
         -7,
         81,
         126,
         38,
         -11,
         62,
         -104,
         -127,
         -99,
         89,
         62,
         -13,
         95,
         37,
         -81,
         124,
         29,
         100,
         -50,
         -122,
         -81,
         21,
         17,
         107,
         -101,
         -84,
         91,
         -6,
         -96,
         101,
         119,
         -118,
         -117,
         -77
      };
      _b_bb69db[4] = new byte[]{12};
      _b_bb69db[5] = new byte[]{-19, -85, 72, 97, 2, 93, 77, 9, 21, 19, -74, -37, 101, -112, -102, -115, -113, 70, 125, -63};
      _b_bb69db[6] = new byte[]{-16, -104, 23, -38, 22, 119, 1, -25};
      _b_bb69db[7] = new byte[]{-71, -109, -34, 36, 111, 98, -51, 69, 14, 98, 35, -110, 121, -87, 32, -121, -112, 112, -21, -110, -25, 124};
      _b_bb69db[8] = new byte[]{-78, 57, -29, -109, 85, -5, -21, -25, 1, -52, 89};
      _b_bb69db[9] = new byte[]{-104, -4, -79, -2, 99, 4, -96, -116, 25, 1, 82, 65, 86, -53, 120, 75, -127, 29, -98, 73, -37, 79, -64};
      _b_bb69db[10] = new byte[]{71, 11, 127, 85, -111, -11, 113, 52, -5, -16, -97, -2, -76, 52, -65, -20, 111, -13, 14};
      _b_bb69db[11] = new byte[]{-95, 62, 59, -82, 70, -4, 49, -51, 19, -117};
      _b_bb69db[12] = new byte[]{-114, -96, -50, 8, 105, 98, -51, 101, 32, 21};
      _b_bb69db[13] = new byte[]{116, -80, 118, 106, -109, 114, 114, 30, -58, 65, -121, -56, -67, -57};
      _b_bb69db[14] = new byte[]{-76, -18, 81, -56, 68, 46, 83, -79, 7, 29, -87, 97, 61};
   }

   private static void _str_chunk_1() {
      _b_bb69db[15] = new byte[]{36, -37, 27, 51, -53, 45, 30, 91, -36, 99, -1, -125, -77};
      _b_bb69db[16] = new byte[]{82, 44, 45, -107, -67, -38, 40, -3, -86, -108, -34, 47};
      _b_bb69db[17] = new byte[]{22, 65, -9, -29, -15, -125, -13, -105, -92, -80, 6, 65, -33, 76, 57, 95, 61, -86, -38, 23};
      _b_bb69db[18] = new byte[]{-15, -55, -68, 106, 29, 48, -84, 7, 93, 42, 126, -49, 52, -21, 121, -115};
      _b_bb69db[19] = new byte[]{-104, -26, 71, -36, 127, 36, 85, -90, 54, 41, -88, 113, 85, -41, -128, 44};
      _b_bb69db[20] = new byte[]{2, 71, 4, 49, -22, -90, 14, 116, -78, -89, -1, -102, -15, 105, -50, -109, 27, -72, 49, -127, 72, -27, 40, -126};
      _b_bb69db[21] = new byte[]{
         -34,
         -60,
         -43,
         -108,
         112,
         59,
         -42,
         -93,
         37,
         52,
         42,
         55,
         26,
         -3,
         26,
         34,
         -87,
         100,
         -21,
         44,
         -44,
         123,
         -20,
         115,
         -55,
         115,
         -41,
         -48,
         43,
         -31,
         -18,
         -100,
         -40,
         -49
      };
      _b_bb69db[22] = new byte[]{
         87, -104, -100, -10, -7, 103, -97, -63, -84, 104, 99, 85, -109, -75, 75, 64, 37, 119, -93, 78, 18, 55, -71, 16, 68, 96, -106, -66, -75
      };
      _b_bb69db[23] = new byte[]{37, -25, -88, 80, -54, 12, -87, 40, -111, 79, 86, -15, -10, -57};
      _b_bb69db[24] = new byte[]{-95, 20, 112, -65, 21, -18, 46, -53, 90, -14, -110, 17, 52, 45, -66, 27, -116, -14, 80, 15, -85, -92, 87, 75};
      _b_bb69db[25] = new byte[]{51, -5, 44, 5, -36, 23, 48, 115, -107};
      _b_bb69db[26] = new byte[]{61, 38, -14, 119, -34, -43, -5};
      _b_bb69db[27] = new byte[]{118, -96, -127, -51, -50};
      _b_bb69db[28] = new byte[]{63, 48, 81, 37, -109, -49};
   }

   private void _native_api_31(
      MenuManager var1,
      ClanMemberMenu var2,
      ClanLevelMenu var3,
      ClanGlobalGlowMenu var4,
      ClanPlayerManager var5,
      ClanMainMenuConfig var6,
      JdbiExecutor var7,
      LangConfig var8,
      ClansConfig var9
   ) {
      switch ((2657 * 2658 & 1) != 0 ? 188733251 : -767227942) {
         case -767227942:
            this.menuManager = var1;
            this.clanMemberMenu = var2;
            this.clanLevelMenu = var3;
            this.clanGlobalGlowMenu = var4;
            this.playerManager = var5;
            this.menuTitle = _jvm_bridge_55(var6);
            this.itemsMap = _jvm_bridge_56(var6);
            this.inventoryItemSlotsMap = _jvm_bridge_57(var6);
            this.clansTopLines = _jvm_bridge_58(var6);
            this.executor = var7;
            this.lang = var8;
            this.clansConfig = var9;
            this.decimalFormat = new DecimalFormat(_jvm_bridge_59(var8), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
            return;
         case 188733251:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_32(Clan var1, Boolean var2) {
      switch ((1739 * 1740 & 1) != 0 ? -1392510029 : -763934498) {
         case -1392510029:
            throw null;
         case -763934498:
            Menu var3 = this.menuManager
               .createMenu(
                  this.menuTitle
                     .replace(
                        new String(
                           new char[]{
                              (char)(15937 ^ 15972),
                              (char)(30409 ^ 30378),
                              (char)('\ue3a9' ^ '\ue3c5'),
                              (char)(8099 ^ 8130),
                              (char)('숸' ^ '쉖'),
                              (char)('钪' ^ '铵'),
                              (char)('\ueb9c' ^ '\uebf2'),
                              (char)('荑' ^ '茰'),
                              (char)('듁' ^ '뒬'),
                              (char)(12686 ^ 12779),
                              (char)('霺' ^ '霟')
                           }
                        ),
                        var1.getName()
                     ),
                  this.inventoryItemSlotsMap.size()
               );
            var3.removeOnClose(((-185832925 + 185832926) != 0));
            var3.onClick(_jvm_bridge_60());
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_61(this, var1, var2, var3)).exceptionally(_jvm_bridge_62());
            return var3;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_33(ItemStack var1, Clan var2, int var3, Map<Integer, TopEntry> var4) {
      switch ((6665 * 6666 & 1) != 0 ? 545092516 : -153994271) {
         case -153994271:
            ItemBuilder var5 = new ItemBuilder(var1);
            ArrayList var6 = new ArrayList();
            Iterator var7 = _jvm_bridge_63(var5).iterator();

            while (true) {
               switch (var7.hasNext() ? -1927791452 : -1787920710) {
                  case -1927791452:
                     String var8 = (String)var7.next();
                     label184:
                     switch (var8.equals(_str_856ced(0, 397371701)) ? -1170161433 : -1426149672) {
                        case -1426149672:
                           switch (var8.equals(_str_856ced(1, -1986383146)) ? 1468586034 : -878066598) {
                              case -878066598:
                                 switch (!var8.equals(_str_856ced(7, 1143683814)) ? -1081179670 : -1872915010) {
                                    case -1872915010:
                                       List var17 = var2.getNotAvailableColors();
                                       Iterator var18 = var17.iterator();
                                       int var19 = 241511716 ^ 241511716;
                                       String var20 = "";

                                       while (true) {
                                          switch (var18.hasNext() ? -143260182 : 690620595) {
                                             case -143260182:
                                                String var21 = (String)var18.next();
                                                label124:
                                                switch (var21.equals(_str_856ced(2, 734047908)) ? 792240399 : 1884762886) {
                                                   case 792240399:
                                                      var20 = var20 + _str_856ced(3, -855044414);
                                                      switch (-1472615895) {
                                                         case -1472615895:
                                                            break label124;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1884762886:
                                                      String var22 = ChatColor.translateAlternateColorCodes(
                                                         (char)((3812258 ^ -3812220) + ((3812258 & -3812220) << 1)), var21
                                                      );
                                                      var20 = var20 + var22 + var21 + _str_856ced(4, 1869878358);
                                                      break;
                                                   default:
                                                      throw null;
                                                }

                                                var19++;
                                                switch (var19 == (-1057285957 ^ -1057285954) ? -1776315031 : -1930163577) {
                                                   case -1776315031:
                                                      var19 = -121178435 + 121178435;
                                                      var6.add(_jvm_bridge_70(this.lang, _str_856ced(5, 12323322)).replace(_str_856ced(6, -1562231633), var20));
                                                      var20 = "";
                                                   case -1930163577:
                                                      switch (-650638514) {
                                                         case -650638514:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 690620595:
                                                switch (var19 % ((258066477 ^ -258066472) + ((258066477 & -258066472) << 1)) != 0 ? 1049701922 : 383287736) {
                                                   case 383287736:
                                                      break label184;
                                                   case 1049701922:
                                                      var6.add(_jvm_bridge_71(this.lang, _str_856ced(5, 12323322)).replace(_str_856ced(6, -1562231633), var20));
                                                      break label184;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       }
                                    case -1081179670:
                                       String var10001 = var8.replace(_str_856ced(8, -434790931), var2.getName())
                                          .replace(_str_856ced(9, -1738647353), String.valueOf(var2.getMembers().size()))
                                          .replace(_str_856ced(10, 964993304), String.valueOf(var2.getMaxMembers()))
                                          .replace(_str_856ced(11, -607282434), String.valueOf(var2.getLevel()))
                                          .replace(_str_856ced(12, 2100823249), String.valueOf(var2.getExp()))
                                          .replace(_str_856ced(13, 528487467), this.decimalFormat.format(var2.getBalance()));
                                       String var10002 = _str_856ced(14, -1331214101);
                                       String var10003 = switch (var2.isAllyDamage() ? 1147939560 : -1544207370) {
                                          case -1544207370 -> _jvm_bridge_68(this.lang, _str_856ced(16, -187068859));
                                          case 1147939560 -> {
                                             yield _jvm_bridge_67(this.lang, _str_856ced(15, 1391425843));
                                             switch (-151131518) {
                                                case -151131518:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> throw null;
                                       };

                                       var6.add(
                                          var10001.replace(var10002, var10003)
                                             .replace(_str_856ced(17, -1778260663), this.decimalFormat.format(var2.getBalanceLimit()))
                                             .replace(_str_856ced(18, 138962862), String.valueOf(var2.getInventorySize()))
                                             .replace(_str_856ced(19, -1448000825), String.valueOf(var3))
                                             .replace(_str_856ced(20, 1274802781), String.valueOf(_jvm_bridge_69(var2.getSetting())))
                                       );
                                       switch (1191162849) {
                                          case 1191162849:
                                             break label184;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1468586034:
                                 List var9 = var2.getAvailableColors();
                                 Iterator var10 = var9.iterator();
                                 int var11 = -130423975 + 130423975;
                                 String var12 = "";

                                 while (true) {
                                    switch (var10.hasNext() ? 1136204639 : 1827030367) {
                                       case 1136204639:
                                          String var13 = (String)var10.next();
                                          label150:
                                          switch (var13.equals(_str_856ced(2, 734047908)) ? -999883904 : -36344383) {
                                             case -999883904:
                                                var12 = var12 + _str_856ced(3, -855044414);
                                                switch (1364189442) {
                                                   case 1364189442:
                                                      break label150;
                                                   default:
                                                      throw null;
                                                }
                                             case -36344383:
                                                String var15 = ChatColor.translateAlternateColorCodes(
                                                   (char)((54809510 ^ -54809472) + ((54809510 & -54809472) << 1)), var13
                                                );
                                                var12 = var12 + var15 + var13 + _str_856ced(4, 1869878358);
                                                break;
                                             default:
                                                throw null;
                                          }

                                          var11++;
                                          switch (var11 == (238409695 ^ -238409690) + ((238409695 & -238409690) << 1) ? -1210713410 : -482988515) {
                                             case -1210713410:
                                                var11 = (151263221 ^ -151263221) + ((151263221 & -151263221) << 1);
                                                var6.add(_jvm_bridge_65(this.lang, _str_856ced(5, 12323322)).replace(_str_856ced(6, -1562231633), var12));
                                                var12 = "";
                                             case -482988515:
                                                switch (-1906495012) {
                                                   case -1906495012:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 1827030367:
                                          switch (var11 % ((50676250 ^ -50676245) + ((50676250 & -50676245) << 1)) != 0 ? -1537226639 : -155182185) {
                                             case -1537226639:
                                                var6.add(_jvm_bridge_66(this.lang, _str_856ced(5, 12323322)).replace(_str_856ced(6, -1562231633), var12));
                                             case -155182185:
                                                switch (1093991615) {
                                                   case 1093991615:
                                                      break label184;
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
                              default:
                                 throw null;
                           }
                        case -1170161433:
                           var4.forEach(_jvm_bridge_64(this, var6));
                           switch (-1428271188) {
                              case -1428271188:
                                 break label184;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     switch (-1092189198) {
                        case -1092189198:
                           continue;
                        default:
                           throw null;
                     }
                  case -1787920710:
                     _jvm_bridge_73(_jvm_bridge_72(var5, var6));
                     return _jvm_bridge_74(var5);
                  default:
                     throw null;
               }
            }
         case 545092516:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_34(ArrayList var1, Integer var2, TopEntry var3) {
      switch ((3076 * 3077 & 1) != 0 ? -1223574669 : 2047622988) {
         case -1223574669:
            throw null;
         case 2047622988:
            switch (var3 != null ? -30202774 : 880558854) {
               case -30202774:
                  Object var4 = Bukkit.getPlayer(_jvm_bridge_75(var3));
                  switch (var4 == null ? -484087041 : 50745753) {
                     case -484087041:
                        var4 = Bukkit.getOfflinePlayer(_jvm_bridge_76(var3));
                     case 50745753:
                        String var5 = Optional.ofNullable(var4.getName())
                           .orElse(
                              new String(
                                 new char[]{
                                    (char)('꾭' ^ '꿘'),
                                    (char)('铹' ^ '钗'),
                                    (char)(26585 ^ 26546),
                                    (char)(8084 ^ 8186),
                                    (char)('\ue2ab' ^ '\ue2c4'),
                                    (char)(29842 ^ 29925),
                                    (char)(19538 ^ 19516)
                                 }
                              )
                           );
                        var1.add(
                           this.clansTopLines
                              .get(var2)
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)(20942 ^ 20971),
                                       (char)('舌' ^ '良'),
                                       (char)(4492 ^ 4576),
                                       (char)('药' ^ '茎'),
                                       (char)(24977 ^ 25087),
                                       (char)('ꋵ' ^ 'ꊪ'),
                                       (char)('酵' ^ '鄛'),
                                       (char)('퇇' ^ '톦'),
                                       (char)(6979 ^ 6958),
                                       (char)(25870 ^ 25963),
                                       (char)(9615 ^ 9642)
                                    }
                                 ),
                                 _jvm_bridge_77(var3)
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)('\uee60' ^ '\uee45'),
                                       (char)(15605 ^ 15514),
                                       (char)('鎙' ^ '鏮'),
                                       (char)(23449 ^ 23543),
                                       (char)('\ued41' ^ '\ued24'),
                                       (char)('\uec95' ^ '\uece7'),
                                       (char)('퀌' ^ '큓'),
                                       (char)('팙' ^ '퍷'),
                                       (char)(27143 ^ 27238),
                                       (char)('\ueb70' ^ '\ueb1d'),
                                       (char)('붹' ^ '뷜'),
                                       (char)(16722 ^ 16759)
                                    }
                                 ),
                                 var5
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)(5565 ^ 5528),
                                       (char)('醸' ^ '里'),
                                       (char)(12528 ^ 12447),
                                       (char)('홙' ^ '혭'),
                                       (char)(16334 ^ 16303),
                                       (char)('빠' ^ '브'),
                                       (char)('뉥' ^ '눺'),
                                       (char)(14790 ^ 14755),
                                       (char)(15119 ^ 15223),
                                       (char)(24774 ^ 24758),
                                       (char)('腅' ^ '腠')
                                    }
                                 ),
                                 String.valueOf(_jvm_bridge_78(var3))
                              )
                        );
                        break;
                     default:
                        throw null;
                  }
               case 880558854:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Void _native_api_35(Throwable var0) {
      switch ((6586 * 6587 & 1) != 0 ? -229965330 : 990589417) {
         case -229965330:
            throw null;
         case 990589417:
            _jvm_bridge_80(_jvm_bridge_79())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(31907 ^ 30877),
                        (char)('ꦒ' ^ '귚'),
                        (char)(9956 ^ 8924),
                        (char)('\ue728' ^ '\ue319'),
                        (char)(10437 ^ 11519),
                        (char)(29731 ^ 28691),
                        (char)(16687 ^ 16655),
                        (char)(21724 ^ 20704),
                        (char)('\udc5e' ^ '\ud86b'),
                        (char)(11207 ^ 12282),
                        (char)('\ue771' ^ '\ue33f'),
                        (char)('뤲' ^ '뤒'),
                        (char)('깴' ^ '\uaa4e'),
                        (char)('飇' ^ '鳼'),
                        (char)(16127 ^ 15055),
                        (char)(10846 ^ 11875),
                        (char)('꼆' ^ 'ꬶ')
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_36(Clan var1, Boolean var2, Menu var3, ClansDao var4) {
      switch ((1433 * 1434 & 1) != 0 ? -602781998 : 1336185356) {
         case -602781998:
            throw null;
         case 1336185356:
            int var5 = _jvm_bridge_81(var4.getTop(var1.getOwner()));
            HashMap var6 = new HashMap();
            this.clansTopLines.keySet().forEach(_jvm_bridge_82(var6, var4));
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_83(this, var1, var5, var6, var2, var3));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_37(Clan var1, int var2, HashMap var3, Boolean var4, Menu var5, Integer var6, String var7) {
      switch ((557 * 558 & 1) != 0 ? -182258392 : 1953340838) {
         case -182258392:
            throw null;
         case 1953340838:
            Pair var8 = this.itemsMap.get(var7);
            switch (var8 != null ? -1262656504 : 2002994130) {
               case -1262656504:
                  Sound var9 = _jvm_bridge_85((ItemBuilder)_jvm_bridge_84(var8));
                  ItemStack var10 = _jvm_bridge_87((ItemBuilder)_jvm_bridge_86(var8));
                  switch (var10 == null ? -251618759 : -2071226091) {
                     case -251618759:
                        var10 = new ItemStack(Material.AIR);
                     case -2071226091:
                        ItemStack var11 = _jvm_bridge_88(this, var10, var1, var2, var3);
                        MenuItem var12 = this.menuManager.createItem(var11, _jvm_bridge_89(this, var8, var1, var4));
                        switch (var9 != null ? 2097784409 : 369324559) {
                           case 2097784409:
                              var12.clickSound(var9);
                           case 369324559:
                              switch (_jvm_bridge_90(var8) == ClanMainMenu.Action.OPEN_ARMOR_COLOR_MENU ? 158996050 : 221546629) {
                                 case 158996050:
                                    switch (var1.getColor() != null ? 764555043 : 190021202) {
                                       case 190021202:
                                          break;
                                       case 764555043:
                                          var12.item(_jvm_bridge_92(_jvm_bridge_91(new ItemBuilder(var11), var1.getColor())));
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 221546629:
                                    var5.setItem(var6, var12);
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
               case 2002994130:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_38(Pair var1, Clan var2, Boolean var3, InventoryClickEvent var4) {
      switch ((4444 * 4445 & 1) != 0 ? 1220121840 : -1469024062) {
         case -1469024062:
            switch (_jvm_bridge_94((ClanMainMenu.Action)_jvm_bridge_93(var1))) {
               case 1:
                  _jvm_bridge_96(this.clanMemberMenu, var2, _jvm_bridge_95(this, var2, var3)).open((Player)var4.getWhoClicked());
                  switch (-1344267187) {
                     case -1344267187:
                        return;
                     default:
                        throw null;
                  }
               case 2:
                  _jvm_bridge_98(this.clanLevelMenu, var2, _jvm_bridge_97(this, var2, var3)).open((Player)var4.getWhoClicked());
                  switch (-1556481316) {
                     case -1556481316:
                        return;
                     default:
                        throw null;
                  }
               case 3:
                  switch (!_jvm_bridge_99(var2.getSetting()) ? -711612976 : -437090746) {
                     case -711612976:
                        _jvm_bridge_101(
                           var4.getWhoClicked(),
                           _jvm_bridge_100(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)('藞' ^ '薽'),
                                    (char)(25263 ^ 25280),
                                    (char)(12707 ^ 12750),
                                    (char)('즚' ^ '짷'),
                                    (char)('饑' ^ '餰'),
                                    (char)('ꃖ' ^ 'ꂸ'),
                                    (char)('\udb18' ^ '\udb7c'),
                                    (char)('쌸' ^ '쌖'),
                                    (char)('\ua8c6' ^ 'ꢥ'),
                                    (char)('쿮' ^ '쾂'),
                                    (char)(31788 ^ 31821),
                                    (char)('\ue8bb' ^ '\ue8d5'),
                                    (char)(29663 ^ 29681),
                                    (char)(31105 ^ 31206),
                                    (char)(27771 ^ 27671),
                                    (char)('냨' ^ '낇'),
                                    (char)('鶽' ^ '鷊'),
                                    (char)('\uef3c' ^ '\uef12'),
                                    (char)(10957 ^ 10916),
                                    (char)(6676 ^ 6759),
                                    (char)(25408 ^ 25453),
                                    (char)(11608 ^ 11574),
                                    (char)(12017 ^ 11934),
                                    (char)('ꆷ' ^ 'ꇃ'),
                                    (char)('덩' ^ '덄'),
                                    (char)('뺒' ^ '뻳'),
                                    (char)('\ue981' ^ '\ue9e2'),
                                    (char)(11298 ^ 11329),
                                    (char)('쎴' ^ '쏑'),
                                    (char)('땒' ^ '딡'),
                                    (char)('\ue336' ^ '\ue345'),
                                    (char)(28228 ^ 28205),
                                    (char)('頽' ^ '顟'),
                                    (char)(26530 ^ 26574),
                                    (char)('훃' ^ '횦')
                                 }
                              )
                           )
                        );
                        return;
                     case -437090746:
                        switch (!var3 ? -1426670912 : 802187929) {
                           case -1426670912:
                              switch (!_jvm_bridge_102(this.clansConfig) ? -1817300398 : -185907863) {
                                 case -1817300398:
                                    _jvm_bridge_104(var4.getWhoClicked(), _jvm_bridge_103(this.lang, _str_856ced(21, -316511033)));
                                    return;
                                 case -185907863:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 802187929:
                              _jvm_bridge_106(this.clanGlobalGlowMenu, var2, _jvm_bridge_105(this, var2, var3)).open((Player)var4.getWhoClicked());
                              switch (24642274) {
                                 case 24642274:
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
               case 4:
                  ClanPlayer var5 = this.playerManager.getPlayer(var4.getWhoClicked().getName());
                  switch (!var3 ? 2144188320 : 516724450) {
                     case 2144188320:
                        label61:
                        switch (!var5.hasPermission(ClanPermission.USE_INVENTORY) ? 413740995 : 964657207) {
                           case 413740995:
                              return;
                           case 964657207:
                              switch (!_jvm_bridge_107(this.clansConfig) ? 1901577001 : 19195795) {
                                 case 19195795:
                                    break label61;
                                 case 1901577001:
                                    _jvm_bridge_109(var4.getWhoClicked(), _jvm_bridge_108(this.lang, _str_856ced(22, -1888800690)));
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 516724450:
                        var2.openStorage((Player)var4.getWhoClicked());
                        switch (367876307) {
                           case 367876307:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 5:
                  var4.getWhoClicked().closeInventory();
            }

            return;
         case 1220121840:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_39(Clan var1, Boolean var2) {
      switch ((7536 * 7537 & 1) != 0 ? 1827866547 : -1841073930) {
         case -1841073930:
            return _jvm_bridge_110(this, var1, var2);
         case 1827866547:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_40(Clan var1, Boolean var2) {
      switch ((9898 * 9899 & 1) != 0 ? 1664153805 : -94772089) {
         case -94772089:
            return _jvm_bridge_111(this, var1, var2);
         case 1664153805:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_41(Clan var1, Boolean var2) {
      switch ((9072 * 9073 & 1) != 0 ? -41246074 : -418716295) {
         case -418716295:
            return _jvm_bridge_112(this, var1, var2);
         case -41246074:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_42(HashMap var0, ClansDao var1, Integer var2) {
      switch ((1510 * 1511 & 1) != 0 ? -1567206126 : 1442967625) {
         case -1567206126:
            throw null;
         case 1442967625:
            var0.put(var2, var1.getTop(var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_43(InventoryClickEvent var0) {
      switch ((8893 * 8894 & 1) != 0 ? 1655290372 : 190940482) {
         case 190940482:
            var0.setCancelled((((34169233 ^ -34169232) + ((34169233 & -34169232) << 1)) != 0));
            return;
         case 1655290372:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_44() {
      return var0 -> _native_api_43(var0);
   }

   private static ExtensionConsumer _jvm_bridge_45(ClanMainMenu var0, Clan var1, Boolean var2, Menu var3) {
      return var4 -> this._native_api_36(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_46() {
      return var0 -> _native_api_35(var0);
   }

   private static BiConsumer _jvm_bridge_47(ClanMainMenu var0, ArrayList var1) {
      return (var2, var3) -> this._native_api_34(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_48(HashMap var0, ClansDao var1) {
      return var2 -> _native_api_42(var0, var1, var2);
   }

   private static BiConsumer _jvm_bridge_49(ClanMainMenu var0, Clan var1, int var2, HashMap var3, Boolean var4, Menu var5) {
      return (var6, var7) -> this._native_api_37(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Consumer _jvm_bridge_50(ClanMainMenu var0, Pair var1, Clan var2, Boolean var3) {
      return var4 -> this._native_api_38(var1, var2, var3, var4);
   }

   private static Supplier _jvm_bridge_51(ClanMainMenu var0, Clan var1, Boolean var2) {
      return () -> this._native_api_41(var1, var2);
   }

   private static Supplier _jvm_bridge_52(ClanMainMenu var0, Clan var1, Boolean var2) {
      return () -> this._native_api_40(var1, var2);
   }

   private static Supplier _jvm_bridge_53(ClanMainMenu var0, Clan var1, Boolean var2) {
      return () -> this._native_api_39(var1, var2);
   }

   private static void _native_clinit_54() {
      _c_1fd7f2 = new String[29];
      _b_bb69db = new byte[29][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_a79a23();
   }

   private static String _jvm_bridge_55(ClanMainMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_56(ClanMainMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_57(ClanMainMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static Map _jvm_bridge_58(ClanMainMenuConfig var0) {
      return var0.getTopLinesMap();
   }

   private static String _jvm_bridge_59(LangConfig var0) {
      return var0.decimalFormat();
   }

   private static Consumer _jvm_bridge_60() {
      return _lambda_bridge_14();
   }

   private static ExtensionConsumer _jvm_bridge_61(ClanMainMenu var0, Clan var1, Boolean var2, Menu var3) {
      return _lambda_bridge_15(var0, var1, var2, var3);
   }

   private static Function _jvm_bridge_62() {
      return _lambda_bridge_16();
   }

   private static List _jvm_bridge_63(ItemBuilder var0) {
      return var0.lore();
   }

   private static BiConsumer _jvm_bridge_64(ClanMainMenu var0, ArrayList var1) {
      return _lambda_bridge_17(var0, var1);
   }

   private static String _jvm_bridge_65(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_66(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_67(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_68(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_69(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static String _jvm_bridge_70(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_71(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ItemBuilder _jvm_bridge_72(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_73(ItemBuilder var0) {
      return var0.hideFlags();
   }

   private static ItemStack _jvm_bridge_74(ItemBuilder var0) {
      return var0.build();
   }

   private static String _jvm_bridge_75(TopEntry var0) {
      return var0.ownerId();
   }

   private static String _jvm_bridge_76(TopEntry var0) {
      return var0.ownerId();
   }

   private static String _jvm_bridge_77(TopEntry var0) {
      return var0.clanName();
   }

   private static int _jvm_bridge_78(TopEntry var0) {
      return var0.exp();
   }

   private static ClansPlugin _jvm_bridge_79() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_80(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static int _jvm_bridge_81(TopEntry var0) {
      return var0.top();
   }

   private static Consumer _jvm_bridge_82(HashMap var0, ClansDao var1) {
      return _lambda_bridge_18(var0, var1);
   }

   private static BiConsumer _jvm_bridge_83(ClanMainMenu var0, Clan var1, int var2, HashMap var3, Boolean var4, Menu var5) {
      return _lambda_bridge_19(var0, var1, var2, var3, var4, var5);
   }

   private static Object _jvm_bridge_84(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_85(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_86(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_87(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemStack _jvm_bridge_88(ClanMainMenu var0, ItemStack var1, Clan var2, int var3, Map var4) {
      return var0.applyPlaceholders(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_89(ClanMainMenu var0, Pair var1, Clan var2, Boolean var3) {
      return _lambda_bridge_20(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_90(Pair var0) {
      return var0.getFirst();
   }

   private static ItemBuilder _jvm_bridge_91(ItemBuilder var0, Color var1) {
      return var0.setLeatherColor(var1);
   }

   private static ItemStack _jvm_bridge_92(ItemBuilder var0) {
      return var0.build();
   }

   private static Object _jvm_bridge_93(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_94(ClanMainMenu.Action var0) {
      return var0.ordinal();
   }

   private static Supplier _jvm_bridge_95(ClanMainMenu var0, Clan var1, Boolean var2) {
      return _lambda_bridge_21(var0, var1, var2);
   }

   private static Menu _jvm_bridge_96(ClanMemberMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static Supplier _jvm_bridge_97(ClanMainMenu var0, Clan var1, Boolean var2) {
      return _lambda_bridge_22(var0, var1, var2);
   }

   private static Menu _jvm_bridge_98(ClanLevelMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static boolean _jvm_bridge_99(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static String _jvm_bridge_100(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_101(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_102(ClansConfig var0) {
      return var0.isClanGlowEnabled();
   }

   private static String _jvm_bridge_103(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_104(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Supplier _jvm_bridge_105(ClanMainMenu var0, Clan var1, Boolean var2) {
      return _lambda_bridge_23(var0, var1, var2);
   }

   private static Menu _jvm_bridge_106(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static boolean _jvm_bridge_107(ClansConfig var0) {
      return var0.isClanStorageEnabled();
   }

   private static String _jvm_bridge_108(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_109(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_110(ClanMainMenu var0, Clan var1, Boolean var2) {
      return var0.create(var1, var2);
   }

   private static Menu _jvm_bridge_111(ClanMainMenu var0, Clan var1, Boolean var2) {
      return var0.create(var1, var2);
   }

   private static Menu _jvm_bridge_112(ClanMainMenu var0, Clan var1, Boolean var2) {
      return var0.create(var1, var2);
   }

   public static enum Action {
      NONE,
      OPEN_MEMBERS_MENU,
      OPEN_CLAN_LVL_MENU,
      OPEN_ARMOR_COLOR_MENU,
      OPEN_STORAGE,
      CLOSE;

      private static final ClanMainMenu.Action[] $VALUES = $values();
      private static String[] _c_440267 = new String[6];
      private static byte[][] _b_fa7e8b = new byte[6][];

      private static ClanMainMenu.Action[] $values() {
         return _native_api_18();
      }

      static {
         _str_chunk_0();
      }

      private static ClanMainMenu.Action[] _f_606467() {
         return $VALUES;
      }

      private static ClanMainMenu.Action _f_718dc6() {
         return NONE;
      }

      private static ClanMainMenu.Action _f_6c12e0() {
         return OPEN_MEMBERS_MENU;
      }

      private static ClanMainMenu.Action _f_2fb091() {
         return OPEN_CLAN_LVL_MENU;
      }

      private static ClanMainMenu.Action _f_3744f4() {
         return OPEN_ARMOR_COLOR_MENU;
      }

      private static ClanMainMenu.Action _f_b3df9c() {
         return OPEN_STORAGE;
      }

      private static ClanMainMenu.Action _f_5fec8b() {
         return CLOSE;
      }

      private static String _str_77330c(int var0, int var1) {
         String var2 = _c_440267[var0];
         switch (var2 != null ? 282189497 : -1606770449) {
            case -1606770449:
               byte[] var3 = _b_fa7e8b[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  40,
                  -90,
                  -29,
                  -61,
                  61,
                  -38,
                  -34,
                  11,
                  -44,
                  -76,
                  22,
                  93,
                  -80,
                  -14,
                  -9,
                  127,
                  -124,
                  106,
                  -114,
                  12,
                  -23,
                  21,
                  -63,
                  98,
                  -8,
                  -66,
                  -83,
                  86,
                  -109,
                  -3,
                  -36,
                  -92
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 137979421 : 1476315999) {
                     case 137979421:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1912781021) {
                           case -1912781021:
                              continue;
                           default:
                              throw null;
                        }
                     case 1476315999:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_440267[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 282189497:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_fa7e8b[0] = new byte[]{19, 18, 87, -39};
         _b_fa7e8b[1] = new byte[]{121, 12, 104, 76, 124, 109, 85, -121, -120, 11, -118, -49, -15, 69, 124, -16, -49};
         _b_fa7e8b[2] = new byte[]{-23, 127, 49, -18, -20, 16, 5, 41, 20, 98, -51, 104, 114, 36, 45, 89, 68, -74};
         _b_fa7e8b[3] = new byte[]{-9, -110, -58, 8, -14, -1, -20, -61, 11, -126, 41, -101, 111, -38, -40, -88, 75, 67, -85, -57, 44};
         _b_fa7e8b[4] = new byte[]{-95, -14, -125, -86, -92, -115, -81, 99, 64, -15, 116, 63};
         _b_fa7e8b[5] = new byte[]{-35, -7, 65, -40, -50};
      }

      private static ClanMainMenu.Action[] _native_api_16() {
         switch ((8484 * 8485 & 1) != 0 ? -521495730 : 738164628) {
            case -521495730:
               throw null;
            case 738164628:
               return (ClanMainMenu.Action[])_jvm_bridge_19().clone();
            default:
               throw null;
         }
      }

      private static ClanMainMenu.Action _native_api_17(String var0) {
         switch ((3137 * 3138 & 1) != 0 ? -978408941 : 2077086423) {
            case -978408941:
               throw null;
            case 2077086423:
               return Enum.valueOf(ClanMainMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanMainMenu.Action[] _native_api_18() {
         switch ((8165 * 8166 & 1) != 0 ? -627931165 : -1039905366) {
            case -1039905366:
               ClanMainMenu.Action[] var10000 = new ClanMainMenu.Action[515468310 ^ 515468304];
               var10000[2040588444 ^ 2040588444] = _jvm_bridge_20();
               var10000[1367362061 ^ 1367362060] = _jvm_bridge_21();
               var10000[-23689958 + 23689960] = _jvm_bridge_22();
               var10000[-2016165619 ^ -2016165618] = _jvm_bridge_23();
               var10000[(219882746 ^ -219882742) + ((219882746 & -219882742) << 1)] = _jvm_bridge_24();
               var10000[-443505492 ^ -443505495] = _jvm_bridge_25();
               return var10000;
            case -627931165:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanMainMenu.Action[] _jvm_bridge_19() {
         return _f_606467();
      }

      private static ClanMainMenu.Action _jvm_bridge_20() {
         return _f_718dc6();
      }

      private static ClanMainMenu.Action _jvm_bridge_21() {
         return _f_6c12e0();
      }

      private static ClanMainMenu.Action _jvm_bridge_22() {
         return _f_2fb091();
      }

      private static ClanMainMenu.Action _jvm_bridge_23() {
         return _f_3744f4();
      }

      private static ClanMainMenu.Action _jvm_bridge_24() {
         return _f_b3df9c();
      }

      private static ClanMainMenu.Action _jvm_bridge_25() {
         return _f_5fec8b();
      }
   }
}
