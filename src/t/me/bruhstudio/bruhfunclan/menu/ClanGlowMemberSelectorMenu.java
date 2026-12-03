package t.me.bruhstudio.bruhfunclan.menu;

import com.mojang.datafixers.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanGlowMemberSelectorMenuConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.theme.ThemedMenuContent;

public class ClanGlowMemberSelectorMenu {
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
   private Map<String, Pair<ClanGlowMemberSelectorMenu.Action, ItemBuilder>> itemsMap;
   private Map<Integer, String> inventoryItemSlotsMap;
   private List<Integer> freeSlots;
   private String playerHeadName;
   private List<String> playerHeadLore;
   private ClanGlowMemberMenu glowMemberMenu;
   private ItemBuilder nextPageExist;
   private ItemBuilder nextPageNotExist;
   private ItemBuilder previousPageExist;
   private ItemBuilder previousPageNotExist;
   private JdbiExecutor executor;
   private LangConfig lang;
   private static String[] _c_dbd38c;
   private static byte[][] _b_816fe3;

   public ClanGlowMemberSelectorMenu(
      ClanGlowMemberSelectorMenuConfig var1, ClanGlowMemberMenu var2, MenuManager var3, ClanPlayerManager var4, LangConfig var5, JdbiExecutor var6
   ) {
      this.menuManager = var3;
      this.playerManager = var4;
      this.menuTitle = var1.getMenuTitle();
      this.itemsMap = var1.getItemMap();
      this.inventoryItemSlotsMap = var1.getInventoryItemSlotsMap();
      this.playerHeadName = var1.getPlayerItemName();
      this.playerHeadLore = var1.getPlayerItemLore();
      this.glowMemberMenu = var2;
      this.nextPageExist = var1.getNextPageExist();
      this.nextPageNotExist = var1.getNextPageNotExist();
      this.previousPageExist = var1.getPreviousPageExist();
      this.previousPageNotExist = var1.getPreviousPageNotExist();
      this.lang = var5;
      this.executor = var6;
      this.freeSlots = new ArrayList<>();
      this.inventoryItemSlotsMap.forEach(_lambda_bridge_22(this));
   }

   public void reload(
      ClanGlowMemberSelectorMenuConfig var1, ClanGlowMemberMenu var2, MenuManager var3, ClanPlayerManager var4, LangConfig var5, JdbiExecutor var6
   ) {
      this._native_api_42(var1, var2, var3, var4, var5, var6);
   }

   public Menu create(Clan var1, Supplier<Menu> var2) {
      return this._native_api_43(var1, var2);
   }

   private void refreshPages(Menu var1, Clan var2) {
      this._native_api_44(var1, var2);
   }

   private void fillMembers(Menu var1, Clan var2, Supplier<Menu> var3) {
      this._native_api_45(var1, var2, var3);
   }

   private CompletionStage<MenuItem> getItem(String var1, Clan var2, Supplier<Menu> var3) {
      return this._native_api_46(var1, var2, var3);
   }

   private boolean hasNextPage(Menu var1, Clan var2) {
      return this._native_api_47(var1, var2);
   }

   private boolean hasPreviousPage(Menu var1) {
      return this._native_api_48(var1);
   }

   private static BiConsumer _lambda_bridge_22(ClanGlowMemberSelectorMenu var0) {
      return _jvm_bridge_63(var0);
   }

   private static BiConsumer _lambda_bridge_23(ClanGlowMemberSelectorMenu var0) {
      return _jvm_bridge_64(var0);
   }

   private static Consumer _lambda_bridge_24() {
      return _jvm_bridge_65();
   }

   private static BiConsumer _lambda_bridge_25(ClanGlowMemberSelectorMenu var0, Supplier var1, Clan var2, Menu var3) {
      switch ((6743 * 6744 & 1) != 0 ? -1401533017 : -362479112) {
         case -1401533017:
            throw null;
         case -362479112:
            return _jvm_bridge_66(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_26(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2) {
      switch ((1257 * 1258 & 1) != 0 ? -724882618 : 8953807) {
         case -724882618:
            throw null;
         case 8953807:
            return _jvm_bridge_67(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_27(Menu var0) {
      return _jvm_bridge_68(var0);
   }

   private static Consumer _lambda_bridge_28(Menu var0, int var1) {
      switch ((752 * 753 & 1) != 0 ? -1908566394 : 959315064) {
         case -1908566394:
            throw null;
         case 959315064:
            return _jvm_bridge_69(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_29(ClanGlowMemberSelectorMenu var0, Clan var1, String var2, Supplier var3) {
      switch ((3625 * 3626 & 1) != 0 ? -301818916 : -1490155917) {
         case -1490155917:
            return _jvm_bridge_70(var0, var1, var2, var3);
         case -301818916:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_30(ClanGlowMemberSelectorMenu var0, OfflinePlayer var1, String var2, Clan var3, Supplier var4) {
      switch ((4936 * 4937 & 1) != 0 ? -797249157 : 1244869365) {
         case -797249157:
            throw null;
         case 1244869365:
            return _jvm_bridge_71(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_31(ClanGlowMemberSelectorMenu var0, Clan var1, String var2, Supplier var3) {
      switch ((5060 * 5061 & 1) != 0 ? 2020359092 : -2002121883) {
         case -2002121883:
            return _jvm_bridge_72(var0, var1, var2, var3);
         case 2020359092:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_32(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      switch ((6723 * 6724 & 1) != 0 ? 2098216480 : 166665260) {
         case 166665260:
            return _jvm_bridge_73(var0, var1, var2);
         case 2098216480:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_33(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      switch ((1201 * 1202 & 1) != 0 ? -965408715 : 2032937748) {
         case -965408715:
            throw null;
         case 2032937748:
            return _jvm_bridge_74(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_34() {
      return _jvm_bridge_75();
   }

   private static Consumer _lambda_bridge_35(ClanGlowMemberSelectorMenu var0, Pair var1, Supplier var2, Clan var3, Menu var4) {
      switch ((820 * 821 & 1) != 0 ? -541381925 : -953408434) {
         case -953408434:
            return _jvm_bridge_76(var0, var1, var2, var3, var4);
         case -541381925:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_3a8b00() {
   }

   static {
      _native_clinit_77();
   }

   private static String _str_5f0810(int var0, int var1) {
      String var2 = _c_dbd38c[var0];
      switch (var2 != null ? 1846835829 : 1098837671) {
         case 1098837671:
            byte[] var3 = _b_816fe3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -105, 85, 2, 100, 37, 48, 101, 88, 39, 80, -106, 114, -42, -111, 109, 116, 97, -59, 94, -88, 79, 113, 84, -72, -20, 7, 103, 1, -15, 57, -27, 24
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1641081688 : -1665832059) {
                  case -1665832059:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_dbd38c[var0] = var7;
                     return var7;
                  case -1641081688:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-2061511336) {
                        case -2061511336:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1846835829:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_816fe3[0] = new byte[]{13, -76, -24, 48, -11, -44, -108, 30, -73, -82};
      _b_816fe3[1] = new byte[]{-125, -55, -41, -68};
      _b_816fe3[2] = new byte[]{-60, 111, -113, 21, 59, 22, -5, 34, 113, 111, 2, 67, -126, -94, -25, 10, 36, -1, -58, -102, 9, 70, -44, -46, -71};
      _b_816fe3[3] = new byte[]{28, -81, 70, -8, -19, -33, 42, -56, -29, -15, -33, -17, 7, 122};
      _b_816fe3[4] = new byte[]{99, -116, 46, 86, -55, -19, 29, 106, -45, -100, -85, 78, 62, 64, 65, 86, -37, 27, 103, -102, -71, -68, 126, -122};
      _b_816fe3[5] = new byte[]{110, -82, -32, 37, -97, -39, -111, 27, -125};
      _b_816fe3[6] = new byte[]{80, 43, -84, -105, -83, 67, -56};
      _b_816fe3[7] = new byte[]{-123, 84, 96, 117, 35};
      _b_816fe3[8] = new byte[]{120, 10, 73, -34, -54, 110};
   }

   private void _native_api_42(
      ClanGlowMemberSelectorMenuConfig var1, ClanGlowMemberMenu var2, MenuManager var3, ClanPlayerManager var4, LangConfig var5, JdbiExecutor var6
   ) {
      switch ((4538 * 4539 & 1) != 0 ? 1072589053 : 609529849) {
         case 609529849:
            this.menuManager = var3;
            this.playerManager = var4;
            this.menuTitle = _jvm_bridge_78(var1);
            this.itemsMap = _jvm_bridge_79(var1);
            this.inventoryItemSlotsMap = _jvm_bridge_80(var1);
            this.playerHeadName = _jvm_bridge_81(var1);
            this.playerHeadLore = _jvm_bridge_82(var1);
            this.glowMemberMenu = var2;
            this.nextPageExist = _jvm_bridge_83(var1);
            this.nextPageNotExist = _jvm_bridge_84(var1);
            this.previousPageExist = _jvm_bridge_85(var1);
            this.previousPageNotExist = _jvm_bridge_86(var1);
            this.lang = var5;
            this.executor = var6;
            this.freeSlots = new ArrayList<>();
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_87(this));
            return;
         case 1072589053:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_43(Clan var1, Supplier<Menu> var2) {
      switch ((836 * 837 & 1) != 0 ? -1508583122 : -1072352763) {
         case -1508583122:
            throw null;
         case -1072352763:
            Menu var3 = _jvm_bridge_88(
               this.menuManager,
               new String(
                  new char[]{
                     (char)(26040 ^ 26069),
                     (char)('퐆' ^ '푣'),
                     (char)('ꔸ' ^ 'ꕕ'),
                     (char)('餈' ^ '饪'),
                     (char)('\ue0c4' ^ '\ue0a1'),
                     (char)('촂' ^ '쵰'),
                     (char)('钩' ^ '铚')
                  }
               ),
               "",
               this.menuTitle
                  .replace(
                     new String(
                        new char[]{
                           (char)('\ue44d' ^ '\ue468'),
                           (char)(26560 ^ 26531),
                           (char)('Ꝥ' ^ '꜈'),
                           (char)('둮' ^ '됏'),
                           (char)('鑈' ^ '鐦'),
                           (char)('赬' ^ '贳'),
                           (char)(24603 ^ 24693),
                           (char)('轨' ^ '載'),
                           (char)(12390 ^ 12299),
                           (char)(24092 ^ 24185),
                           (char)(14473 ^ 14508)
                        }
                     ),
                     var1.getName()
                  ),
               this.inventoryItemSlotsMap.size()
            );
            var3.setData(
               new String(
                  new char[]{
                     (char)(4476 ^ 4360),
                     (char)(21296 ^ 21336),
                     (char)('韏' ^ '鞪'),
                     (char)(11158 ^ 11259),
                     (char)('\uaac4' ^ 'ꪡ'),
                     (char)(13875 ^ 13854),
                     (char)('軇' ^ '躮'),
                     (char)(4637 ^ 4713),
                     (char)('\ue173' ^ '\ue116'),
                     (char)(6916 ^ 7017),
                     (char)(4732 ^ 4623)
                  }
               ),
               Boolean.valueOf((((89348209 ^ -89348208) + ((89348209 & -89348208) << 1)) != 0))
            );
            var3.setData(_str_5f0810(0, 595955197), Boolean.valueOf(((-1749781968 ^ -1749781967) != 0)));
            var3.removeOnClose(((-147945745 + 147945746) != 0));
            var3.onClick(_jvm_bridge_89());
            var3.setData(_str_5f0810(1, -1112343196), -100375335 + 100375336);
            _jvm_bridge_90(this, var3, var1, var2);
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_91(this, var2, var1, var3));
            return var3;
         default:
            throw null;
      }
   }

   private void _native_api_44(Menu var1, Clan var2) {
      switch ((4738 * 4739 & 1) != 0 ? 855651595 : 225029645) {
         case 225029645:
            this.inventoryItemSlotsMap.forEach(_jvm_bridge_92(this, var1, var2));
            return;
         case 855651595:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_45(Menu var1, Clan var2, Supplier<Menu> var3) {
      switch ((898 * 899 & 1) != 0 ? -1284487842 : 1844909017) {
         case -1284487842:
            throw null;
         case 1844909017:
            this.freeSlots.forEach(_jvm_bridge_93(var1));
            int var4 = (Integer)var1.getData(new String(new char[]{(char)(23849 ^ 23897), (char)(13648 ^ 13617), (char)(22128 ^ 22039), (char)(6963 ^ 6998)}));
            int var5 = this.freeSlots.size() * (var4 - ((263428982 ^ -263428981) + ((263428982 & -263428981) << 1)));
            ArrayList var6 = new ArrayList(var2.getMembers());
            int var7 = var5 + Math.min(var6.size() - var5, this.freeSlots.size());
            AtomicInteger var8 = new AtomicInteger(-193279960 + 193279960);
            int var9 = var5;

            while (true) {
               switch (var9 < var7 ? -1714183899 : -568967930) {
                  case -1714183899:
                     String var10 = (String)var6.get(var9);
                     int var11 = this.freeSlots.get(var8.getAndIncrement());
                     _jvm_bridge_94(this, var10, var2, var3).thenAccept(_jvm_bridge_95(var1, var11));
                     var9++;
                     switch (329655059) {
                        case 329655059:
                           continue;
                        default:
                           throw null;
                     }
                  case -568967930:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private CompletionStage<MenuItem> _native_api_46(String var1, Clan var2, Supplier<Menu> var3) {
      switch ((7545 * 7546 & 1) != 0 ? 1639060574 : -1752134810) {
         case -1752134810:
            OfflinePlayer var4 = Bukkit.getOfflinePlayer(var1);
            switch (this.playerManager.hasPlayer(var1) ? -1100482273 : 708413193) {
               case -1100482273:
                  ItemStack var5 = _jvm_bridge_101(
                     _jvm_bridge_100(
                        _jvm_bridge_99(
                           _jvm_bridge_98(
                              new ItemBuilder(Material.PLAYER_HEAD),
                              this.playerHeadName
                                 .replace(
                                    new String(
                                       new char[]{
                                          (char)(31238 ^ 31267),
                                          (char)(15214 ^ 15134),
                                          (char)('都' ^ '邑'),
                                          (char)('춹' ^ '췘'),
                                          (char)(15627 ^ 15730),
                                          (char)('쑊' ^ '쐯'),
                                          (char)('鉿' ^ '鈍'),
                                          (char)(16090 ^ 16005),
                                          (char)('쨐' ^ '쩾'),
                                          (char)('鑌' ^ '鐭'),
                                          (char)(28642 ^ 28559),
                                          (char)('ꍸ' ^ 'ꌝ'),
                                          (char)('ꕘ' ^ 'ꕽ')
                                       }
                                    ),
                                    var4.getName()
                                 )
                                 .replace(
                                    new String(
                                       new char[]{
                                          (char)(20088 ^ 20061),
                                          (char)('\uda1a' ^ '\uda6a'),
                                          (char)(25254 ^ 25300),
                                          (char)(8647 ^ 8610),
                                          (char)(17963 ^ 17997),
                                          (char)(23610 ^ 23635),
                                          (char)('뫒' ^ '몪'),
                                          (char)(18502 ^ 18531)
                                       }
                                    ),
                                    Optional.ofNullable(this.playerManager.getPlayer(var1).getPrefix())
                                       .orElse(
                                          switch (var2.getOwner().equals(var1) ? 464165734 : -2072161918) {
                                             case -2072161918 -> _jvm_bridge_97(this.lang, _str_5f0810(2, 535582256));
                                             case 464165734 -> {
                                                yield _jvm_bridge_96(
                                                   this.lang,
                                                   new String(
                                                      new char[]{
                                                         (char)('찟' ^ '챼'),
                                                         (char)('탖' ^ '킺'),
                                                         (char)(28742 ^ 28711),
                                                         (char)(14051 ^ 13965),
                                                         (char)(26063 ^ 26081),
                                                         (char)('픴' ^ '필'),
                                                         (char)('착' ^ '챛'),
                                                         (char)(7808 ^ 7909),
                                                         (char)('뤁' ^ '륧'),
                                                         (char)('ꐀ' ^ 'ꑩ'),
                                                         (char)(31752 ^ 31856),
                                                         (char)('ꢱ' ^ 'ꢟ'),
                                                         (char)(6711 ^ 6739),
                                                         (char)(15484 ^ 15385),
                                                         (char)('휐' ^ '흶'),
                                                         (char)('뻙' ^ '뺸'),
                                                         (char)(19032 ^ 18989),
                                                         (char)(6269 ^ 6161),
                                                         (char)('뻷' ^ '뺃'),
                                                         (char)('됔' ^ '됹'),
                                                         (char)(6825 ^ 6854),
                                                         (char)('鮜' ^ '鯫'),
                                                         (char)(14602 ^ 14692),
                                                         (char)('넝' ^ '노'),
                                                         (char)('豥' ^ '谗'),
                                                         (char)('쩤' ^ '쩉'),
                                                         (char)(12429 ^ 12539),
                                                         (char)(28397 ^ 28300),
                                                         (char)(9588 ^ 9496),
                                                         (char)('腏' ^ '脺'),
                                                         (char)(13888 ^ 13861)
                                                      }
                                                   )
                                                );
                                                switch (334325705) {
                                                   case 334325705:
                                                   default:
                                                      throw null;
                                                }
                                             }
                                             default -> throw null;
                                          }
                                       )
                                 )
                           ),
                           this.playerHeadLore
                        ),
                        var4
                     )
                  );
                  MenuItem var6 = this.menuManager.createItem(var5, _jvm_bridge_102(this, var2, var1, var3));
                  return CompletableFuture.completedStage(var6);
               case 708413193:
                  return this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_103(this, var4, var1, var2, var3));
               default:
                  throw null;
            }
         case 1639060574:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_47(Menu var1, Clan var2) {
      switch ((98 * 99 & 1) != 0 ? 836864227 : -960293647) {
         case -960293647:
            int var3 = (Integer)var1.getData(new String(new char[]{(char)('좺' ^ '죊'), (char)(29118 ^ 29151), (char)(5047 ^ 5072), (char)(27527 ^ 27618)}));
            int var4 = (int)Math.ceil(Double.valueOf((double)var2.getMembers().size()) / Double.valueOf((double)this.freeSlots.size()));

            return ((switch (var3 < var4 ? -1278914882 : -384708497) {
               case -1278914882 -> {
                  yield (23453900 ^ -23453899) + ((23453900 & -23453899) << 1);
                  switch (208871998) {
                     case 208871998:
                     default:
                        throw null;
                  }
               }
               case -384708497 -> 327947091 ^ 327947091;
               default -> throw null;
            }) != 0);
         case 836864227:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_48(Menu var1) {
      switch ((8304 * 8305 & 1) != 0 ? -1688371508 : -393806945) {
         case -1688371508:
            throw null;
         case -393806945:
            int var2 = (Integer)var1.getData(new String(new char[]{(char)('짟' ^ '즯'), (char)('ꘉ' ^ 'Ꙩ'), (char)('靆' ^ '霡'), (char)('\uda7e' ^ '\uda1b')}));

            return ((switch (var2 > -260885253 + 260885254 ? 260022534 : -1629444242) {
               case -1629444242 -> -213534122 ^ -213534122;
               case 260022534 -> {
                  yield -167807073 + 167807074;
                  switch (1201029352) {
                     case 1201029352:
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

   private MenuItem _native_api_49(OfflinePlayer var1, String var2, Clan var3, Supplier var4, ClansDao var5) {
      switch ((8308 * 8309 & 1) != 0 ? -1112520150 : 213145785) {
         case -1112520150:
            throw null;
         case 213145785:
            ItemStack var6 = _jvm_bridge_109(
               _jvm_bridge_108(
                  _jvm_bridge_107(
                     _jvm_bridge_106(
                        new ItemBuilder(Material.PLAYER_HEAD),
                        this.playerHeadName
                           .replace(
                              new String(
                                 new char[]{
                                    (char)('荕' ^ '荰'),
                                    (char)(7731 ^ 7747),
                                    (char)('鋟' ^ '銳'),
                                    (char)(24299 ^ 24202),
                                    (char)(4782 ^ 4823),
                                    (char)('葱' ^ '萔'),
                                    (char)('螴' ^ '蟆'),
                                    (char)(5932 ^ 6003),
                                    (char)(11834 ^ 11860),
                                    (char)(28173 ^ 28268),
                                    (char)(32681 ^ 32708),
                                    (char)('蝡' ^ '蜄'),
                                    (char)('싇' ^ '싢')
                                 }
                              ),
                              var1.getName()
                           )
                           .replace(
                              new String(
                                 new char[]{
                                    (char)('\ud9ae' ^ '\ud98b'),
                                    (char)('ꐦ' ^ 'ꑖ'),
                                    (char)('\ue87e' ^ '\ue80c'),
                                    (char)('\uea2b' ^ '\uea4e'),
                                    (char)(29530 ^ 29500),
                                    (char)(32286 ^ 32375),
                                    (char)(18467 ^ 18523),
                                    (char)(9084 ^ 9049)
                                 }
                              ),
                              Optional.ofNullable(var5.getPrefix(var2))
                                 .orElse(
                                    switch (var3.getOwner().equals(var2) ? -1702541086 : -1879727578) {
                                       case -1879727578 -> _jvm_bridge_105(this.lang, _str_5f0810(2, 535582256));
                                       case -1702541086 -> {
                                          yield _jvm_bridge_104(
                                             this.lang,
                                             new String(
                                                new char[]{
                                                   (char)(27372 ^ 27279),
                                                   (char)(16573 ^ 16593),
                                                   (char)(4096 ^ 4193),
                                                   (char)('굾' ^ '괐'),
                                                   (char)('骎' ^ '骠'),
                                                   (char)(23726 ^ 23774),
                                                   (char)('麺' ^ '黈'),
                                                   (char)('\ude8c' ^ '\udee9'),
                                                   (char)(27547 ^ 27645),
                                                   (char)(8399 ^ 8358),
                                                   (char)(14735 ^ 14839),
                                                   (char)('鍗' ^ '鍹'),
                                                   (char)('맨' ^ '릌'),
                                                   (char)('ꬔ' ^ 'ꭱ'),
                                                   (char)('곉' ^ '겯'),
                                                   (char)('\udd4b' ^ '\udd2a'),
                                                   (char)(13435 ^ 13326),
                                                   (char)('삠' ^ '샌'),
                                                   (char)(31623 ^ 31731),
                                                   (char)(25649 ^ 25628),
                                                   (char)('뤩' ^ '륆'),
                                                   (char)('邺' ^ '郍'),
                                                   (char)(19149 ^ 19107),
                                                   (char)(26514 ^ 26615),
                                                   (char)('誐' ^ '諢'),
                                                   (char)('샑' ^ '샼'),
                                                   (char)(21305 ^ 21327),
                                                   (char)(19561 ^ 19464),
                                                   (char)(31603 ^ 31519),
                                                   (char)('諅' ^ '誰'),
                                                   (char)('踘' ^ '蹽')
                                                }
                                             )
                                          );
                                          switch (1746670890) {
                                             case 1746670890:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    }
                                 )
                           )
                     ),
                     this.playerHeadLore
                  ),
                  var1
               )
            );
            return this.menuManager.createItem(var6, _jvm_bridge_110(this, var3, var2, var4));
         default:
            throw null;
      }
   }

   private void _native_api_50(Clan var1, String var2, Supplier var3, InventoryClickEvent var4) {
      switch ((6586 * 6587 & 1) != 0 ? -1635776211 : -813288221) {
         case -1635776211:
            throw null;
         case -813288221:
            _jvm_bridge_112(this.glowMemberMenu, var1, var2, _jvm_bridge_111(this, var1, var3)).open((Player)var4.getWhoClicked());
            return;
         default:
            throw null;
      }
   }

   private Menu _native_api_51(Clan var1, Supplier var2) {
      switch ((6326 * 6327 & 1) != 0 ? -247678349 : 923726398) {
         case -247678349:
            throw null;
         case 923726398:
            return _jvm_bridge_113(this, var1, var2);
         default:
            throw null;
      }
   }

   private void _native_api_52(Clan var1, String var2, Supplier var3, InventoryClickEvent var4) {
      switch ((8938 * 8939 & 1) != 0 ? 328578409 : -686461105) {
         case -686461105:
            _jvm_bridge_115(this.glowMemberMenu, var1, var2, _jvm_bridge_114(this, var1, var3)).open((Player)var4.getWhoClicked());
            return;
         case 328578409:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_53(Clan var1, Supplier var2) {
      switch ((5423 * 5424 & 1) != 0 ? -1437167136 : 440002627) {
         case -1437167136:
            throw null;
         case 440002627:
            return _jvm_bridge_116(this, var1, var2);
         default:
            throw null;
      }
   }

   private static void _native_api_54(Menu var0, int var1, MenuItem var2) {
      switch ((8404 * 8405 & 1) != 0 ? -1857704930 : -50595863) {
         case -1857704930:
            throw null;
         case -50595863:
            var0.setItem(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_55(Menu var0, Integer var1) {
      switch ((3377 * 3378 & 1) != 0 ? -311383153 : 1485173332) {
         case -311383153:
            throw null;
         case 1485173332:
            var0.setItem(var1, null);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_56(Menu var1, Clan var2, Integer var3, String var4) {
      switch ((3719 * 3720 & 1) != 0 ? 2124469090 : -653039452) {
         case -653039452:
            Pair var5 = this.itemsMap.get(var4);
            switch (var5 != null ? -2134312608 : 437321661) {
               case -2134312608:
                  ItemStack var6 = _jvm_bridge_118((ItemBuilder)_jvm_bridge_117(var5));
                  switch (var6 == null ? -1574513992 : 947585062) {
                     case -1574513992:
                        var6 = new ItemStack(Material.AIR);
                     case 947585062:
                        MenuItem var7 = this.menuManager.createItem(var6, _jvm_bridge_119());
                        switch (_jvm_bridge_120(var5) == ClanGlowMemberSelectorMenu.Action.NEXT ? -1628177120 : -168836393) {
                           case -1628177120:
                              ItemBuilder var8 = switch (_jvm_bridge_121(this, var1, var2) ? 2025444234 : 1965857628) {
                                 case 1965857628 -> this.nextPageNotExist;
                                 case 2025444234 -> {
                                    yield this.nextPageExist;
                                    switch (507849408) {
                                       case 507849408:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };
                              _jvm_bridge_123(var1, var3, _jvm_bridge_122(var8).clone());
                              switch (_jvm_bridge_124(var8) != null ? 1743495495 : 963842554) {
                                 case 963842554:
                                    break;
                                 case 1743495495:
                                    var7.clickSound(_jvm_bridge_125(var8));
                                    break;
                                 default:
                                    throw null;
                              }
                           case -168836393:
                              switch (_jvm_bridge_126(var5) == ClanGlowMemberSelectorMenu.Action.BACK ? 84202643 : 1043278693) {
                                 case 84202643:
                                    ItemBuilder var9 = switch (_jvm_bridge_127(this, var1) ? -1058796912 : -560385270) {
                                       case -1058796912 -> {
                                          yield this.previousPageExist;
                                          switch (-617867635) {
                                             case -617867635:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -560385270 -> this.previousPageNotExist;
                                       default -> throw null;
                                    };
                                    _jvm_bridge_129(var1, var3, _jvm_bridge_128(var9).clone());
                                    switch (_jvm_bridge_130(var9) != null ? -772232852 : -1695504411) {
                                       case -1695504411:
                                          return;
                                       case -772232852:
                                          var7.clickSound(_jvm_bridge_131(var9));
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1043278693:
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
               case 437321661:
                  return;
               default:
                  throw null;
            }
         case 2124469090:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_57(InventoryClickEvent var0) {
   }

   private void _native_api_58(Supplier var1, Clan var2, Menu var3, Integer var4, String var5) {
      switch ((2696 * 2697 & 1) != 0 ? 384662709 : -338062157) {
         case -338062157:
            Pair var6 = this.itemsMap.get(var5);
            switch (var6 != null ? -700832052 : 1325347796) {
               case -700832052:
                  Sound var7 = _jvm_bridge_133((ItemBuilder)_jvm_bridge_132(var6));
                  ItemStack var8 = _jvm_bridge_135((ItemBuilder)_jvm_bridge_134(var6));
                  switch (var8 == null ? 1317241941 : -26054486) {
                     case 1317241941:
                        var8 = new ItemStack(Material.AIR);
                     case -26054486:
                        MenuItem var9 = this.menuManager.createItem(var8, _jvm_bridge_136(this, var6, var1, var2, var3));
                        switch (var7 != null ? 1387963867 : -743316347) {
                           case 1387963867:
                              var9.clickSound(var7);
                           case -743316347:
                              var3.setItem(var4, var9);
                              _jvm_bridge_137(this, var3, var2);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1325347796:
                  return;
               default:
                  throw null;
            }
         case 384662709:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_59(Pair var1, Supplier var2, Clan var3, Menu var4, InventoryClickEvent var5) {
      switch ((158 * 159 & 1) != 0 ? 630004833 : 2073065861) {
         case 630004833:
            throw null;
         case 2073065861:
            label66:
            switch (_jvm_bridge_139((ClanGlowMemberSelectorMenu.Action)_jvm_bridge_138(var1))) {
               case 1:
                  switch (var2 != null ? -180502526 : 1958304156) {
                     case -180502526:
                        ((Menu)var2.get()).open((Player)var5.getWhoClicked());
                        switch (-1818826375) {
                           case -1818826375:
                              break label66;
                           default:
                              throw null;
                        }
                     case 1958304156:
                        break label66;
                     default:
                        throw null;
                  }
               case 2:
                  switch (var3.getMembers().size() <= this.freeSlots.size() ? 931276400 : -460645608) {
                     case -460645608:
                        int var6 = (Integer)var4.getData(
                           new String(new char[]{(char)('萓' ^ '董'), (char)(7349 ^ 7380), (char)(14387 ^ 14420), (char)('뼏' ^ '뽪')})
                        );
                        switch (var6 == -120608407 + 120608408 ? 2015920557 : -976385546) {
                           case -976385546:
                              var4.setData(
                                 new String(new char[]{(char)('칶' ^ '츆'), (char)('콘' ^ '켹'), (char)('踸' ^ '蹟'), (char)(6223 ^ 6186)}),
                                 var6 - ((246904426 ^ -246904425) + ((246904426 & -246904425) << 1))
                              );
                              _jvm_bridge_140(this, var4, var3, var2);
                              switch (1222879389) {
                                 case 1222879389:
                                    break label66;
                                 default:
                                    throw null;
                              }
                           case 2015920557:
                              return;
                           default:
                              throw null;
                        }
                     case 931276400:
                        return;
                     default:
                        throw null;
                  }
               case 3:
                  label49:
                  switch (var3.getMembers().size() <= this.freeSlots.size() ? 842238236 : -1209669805) {
                     case -1209669805:
                        int var7 = (Integer)var4.getData(
                           new String(new char[]{(char)(4518 ^ 4566), (char)('艼' ^ '舝'), (char)(20285 ^ 20314), (char)('윂' ^ '읧')})
                        );
                        int var8 = (int)Math.ceil(Double.valueOf((double)var3.getMembers().size()) / Double.valueOf((double)this.freeSlots.size()));
                        switch (var7 == var8 ? -1824264851 : -1241664200) {
                           case -1824264851:
                              return;
                           case -1241664200:
                              var4.setData(
                                 new String(new char[]{(char)('훁' ^ '횱'), (char)('躪' ^ '軋'), (char)('閙' ^ '闾'), (char)('ꄲ' ^ 'ꅗ')}),
                                 var7 + -260161019 + 260161020
                              );
                              _jvm_bridge_141(this, var4, var3, var2);
                              break label49;
                           default:
                              throw null;
                        }
                     case 842238236:
                        return;
                     default:
                        throw null;
                  }
            }

            _jvm_bridge_142(this, var4, var3);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_60(InventoryClickEvent var0) {
      switch ((5100 * 5101 & 1) != 0 ? 1177701763 : -1531633703) {
         case -1531633703:
            var0.setCancelled(((-149675295 + 149675296) != 0));
            return;
         case 1177701763:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_61(Integer var1, String var2) {
      switch ((3023 * 3024 & 1) != 0 ? 221126565 : -1727622226) {
         case -1727622226:
            switch (!this.itemsMap.containsKey(var2) ? -1445691999 : 152924376) {
               case -1445691999:
                  this.freeSlots.add(var1);
               case 152924376:
                  return;
               default:
                  throw null;
            }
         case 221126565:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_62(Integer var1, String var2) {
      switch ((2544 * 2545 & 1) != 0 ? 2131281220 : -1658097200) {
         case -1658097200:
            switch (!this.itemsMap.containsKey(var2) ? -804732045 : -1951575200) {
               case -804732045:
                  this.freeSlots.add(var1);
               case -1951575200:
                  return;
               default:
                  throw null;
            }
         case 2131281220:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_63(ClanGlowMemberSelectorMenu var0) {
      return (var1, var2) -> this._native_api_62(var1, var2);
   }

   private static BiConsumer _jvm_bridge_64(ClanGlowMemberSelectorMenu var0) {
      return (var1, var2) -> this._native_api_61(var1, var2);
   }

   private static Consumer _jvm_bridge_65() {
      return var0 -> _native_api_60(var0);
   }

   private static BiConsumer _jvm_bridge_66(ClanGlowMemberSelectorMenu var0, Supplier var1, Clan var2, Menu var3) {
      return (var4, var5) -> this._native_api_58(var1, var2, var3, var4, var5);
   }

   private static BiConsumer _jvm_bridge_67(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2) {
      return (var3, var4) -> this._native_api_56(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_68(Menu var0) {
      return var1 -> _native_api_55(var0, var1);
   }

   private static Consumer _jvm_bridge_69(Menu var0, int var1) {
      return var2 -> _native_api_54(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_70(ClanGlowMemberSelectorMenu var0, Clan var1, String var2, Supplier var3) {
      return var4 -> this._native_api_52(var1, var2, var3, var4);
   }

   private static ExtensionCallback _jvm_bridge_71(ClanGlowMemberSelectorMenu var0, OfflinePlayer var1, String var2, Clan var3, Supplier var4) {
      return var5 -> this._native_api_49(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_72(ClanGlowMemberSelectorMenu var0, Clan var1, String var2, Supplier var3) {
      return var4 -> this._native_api_50(var1, var2, var3, var4);
   }

   private static Supplier _jvm_bridge_73(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return () -> this._native_api_51(var1, var2);
   }

   private static Supplier _jvm_bridge_74(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return () -> this._native_api_53(var1, var2);
   }

   private static Consumer _jvm_bridge_75() {
      return var0 -> _native_api_57(var0);
   }

   private static Consumer _jvm_bridge_76(ClanGlowMemberSelectorMenu var0, Pair var1, Supplier var2, Clan var3, Menu var4) {
      return var5 -> this._native_api_59(var1, var2, var3, var4, var5);
   }

   private static void _native_clinit_77() {
      _c_dbd38c = new String[9];
      _b_816fe3 = new byte[9][];
      _str_chunk_0();
      _sec_3a8b00();
   }

   private static String _jvm_bridge_78(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getMenuTitle();
   }

   private static Map _jvm_bridge_79(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getItemMap();
   }

   private static Map _jvm_bridge_80(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getInventoryItemSlotsMap();
   }

   private static String _jvm_bridge_81(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getPlayerItemName();
   }

   private static List _jvm_bridge_82(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getPlayerItemLore();
   }

   private static ItemBuilder _jvm_bridge_83(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getNextPageExist();
   }

   private static ItemBuilder _jvm_bridge_84(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getNextPageNotExist();
   }

   private static ItemBuilder _jvm_bridge_85(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getPreviousPageExist();
   }

   private static ItemBuilder _jvm_bridge_86(ClanGlowMemberSelectorMenuConfig var0) {
      return var0.getPreviousPageNotExist();
   }

   private static BiConsumer _jvm_bridge_87(ClanGlowMemberSelectorMenu var0) {
      return _lambda_bridge_23(var0);
   }

   private static Menu _jvm_bridge_88(MenuManager var0, String var1, String var2, String var3, int var4) {
      return Fun.menu(var0, var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_89() {
      return _lambda_bridge_24();
   }

   private static void _jvm_bridge_90(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2, Supplier var3) {
      var0.fillMembers(var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_91(ClanGlowMemberSelectorMenu var0, Supplier var1, Clan var2, Menu var3) {
      return _lambda_bridge_25(var0, var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_92(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2) {
      return _lambda_bridge_26(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_93(Menu var0) {
      return _lambda_bridge_27(var0);
   }

   private static CompletionStage _jvm_bridge_94(ClanGlowMemberSelectorMenu var0, String var1, Clan var2, Supplier var3) {
      return var0.getItem(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_95(Menu var0, int var1) {
      return _lambda_bridge_28(var0, var1);
   }

   private static String _jvm_bridge_96(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_97(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ItemBuilder _jvm_bridge_98(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_99(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_100(ItemBuilder var0, OfflinePlayer var1) {
      return var0.setOwner(var1);
   }

   private static ItemStack _jvm_bridge_101(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_102(ClanGlowMemberSelectorMenu var0, Clan var1, String var2, Supplier var3) {
      return _lambda_bridge_29(var0, var1, var2, var3);
   }

   private static ExtensionCallback _jvm_bridge_103(ClanGlowMemberSelectorMenu var0, OfflinePlayer var1, String var2, Clan var3, Supplier var4) {
      return _lambda_bridge_30(var0, var1, var2, var3, var4);
   }

   private static String _jvm_bridge_104(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_105(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ItemBuilder _jvm_bridge_106(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_107(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_108(ItemBuilder var0, OfflinePlayer var1) {
      return var0.setOwner(var1);
   }

   private static ItemStack _jvm_bridge_109(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_110(ClanGlowMemberSelectorMenu var0, Clan var1, String var2, Supplier var3) {
      return _lambda_bridge_31(var0, var1, var2, var3);
   }

   private static Supplier _jvm_bridge_111(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return _lambda_bridge_32(var0, var1, var2);
   }

   private static Menu _jvm_bridge_112(ClanGlowMemberMenu var0, Clan var1, String var2, Supplier var3) {
      return var0.create(var1, var2, var3);
   }

   private static Menu _jvm_bridge_113(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static Supplier _jvm_bridge_114(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return _lambda_bridge_33(var0, var1, var2);
   }

   private static Menu _jvm_bridge_115(ClanGlowMemberMenu var0, Clan var1, String var2, Supplier var3) {
      return var0.create(var1, var2, var3);
   }

   private static Menu _jvm_bridge_116(ClanGlowMemberSelectorMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static Object _jvm_bridge_117(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_118(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_119() {
      return _lambda_bridge_34();
   }

   private static Object _jvm_bridge_120(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_121(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2) {
      return var0.hasNextPage(var1, var2);
   }

   private static ItemStack _jvm_bridge_122(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_123(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Sound _jvm_bridge_124(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_125(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_126(Pair var0) {
      return var0.getFirst();
   }

   private static boolean _jvm_bridge_127(ClanGlowMemberSelectorMenu var0, Menu var1) {
      return var0.hasPreviousPage(var1);
   }

   private static ItemStack _jvm_bridge_128(ItemBuilder var0) {
      return var0.build();
   }

   private static void _jvm_bridge_129(Menu var0, int var1, ItemStack var2) {
      ThemedMenuContent.setItem(var0, var1, var2);
   }

   private static Sound _jvm_bridge_130(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Sound _jvm_bridge_131(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_132(Pair var0) {
      return var0.getSecond();
   }

   private static Sound _jvm_bridge_133(ItemBuilder var0) {
      return var0.getClickSound();
   }

   private static Object _jvm_bridge_134(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_135(ItemBuilder var0) {
      return var0.build();
   }

   private static Consumer _jvm_bridge_136(ClanGlowMemberSelectorMenu var0, Pair var1, Supplier var2, Clan var3, Menu var4) {
      return _lambda_bridge_35(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_137(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2) {
      var0.refreshPages(var1, var2);
   }

   private static Object _jvm_bridge_138(Pair var0) {
      return var0.getFirst();
   }

   private static int _jvm_bridge_139(ClanGlowMemberSelectorMenu.Action var0) {
      return var0.ordinal();
   }

   private static void _jvm_bridge_140(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2, Supplier var3) {
      var0.fillMembers(var1, var2, var3);
   }

   private static void _jvm_bridge_141(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2, Supplier var3) {
      var0.fillMembers(var1, var2, var3);
   }

   private static void _jvm_bridge_142(ClanGlowMemberSelectorMenu var0, Menu var1, Clan var2) {
      var0.refreshPages(var1, var2);
   }

   public static enum Action {
      NONE,
      RETURN,
      BACK,
      NEXT;

      private static final ClanGlowMemberSelectorMenu.Action[] $VALUES = $values();
      private static String[] _c_ebf84a = new String[4];
      private static byte[][] _b_cd0421 = new byte[4][];

      private static ClanGlowMemberSelectorMenu.Action[] $values() {
         return _native_api_16();
      }

      static {
         _str_chunk_0();
      }

      private static ClanGlowMemberSelectorMenu.Action[] _f_168e77() {
         return $VALUES;
      }

      private static ClanGlowMemberSelectorMenu.Action _f_f637e9() {
         return NONE;
      }

      private static ClanGlowMemberSelectorMenu.Action _f_72111a() {
         return RETURN;
      }

      private static ClanGlowMemberSelectorMenu.Action _f_484191() {
         return BACK;
      }

      private static ClanGlowMemberSelectorMenu.Action _f_e14c3d() {
         return NEXT;
      }

      private static String _str_d7a7e4(int var0, int var1) {
         String var2 = _c_ebf84a[var0];
         switch (var2 != null ? 1890610379 : 1376895023) {
            case 1376895023:
               byte[] var3 = _b_cd0421[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -54,
                  90,
                  99,
                  -102,
                  11,
                  -10,
                  -73,
                  -56,
                  -44,
                  85,
                  -41,
                  124,
                  -54,
                  -18,
                  13,
                  -97,
                  -88,
                  64,
                  -94,
                  -103,
                  39,
                  3,
                  94,
                  120,
                  -73,
                  26,
                  48,
                  -97,
                  63,
                  92,
                  -127,
                  12
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1406323750 : 1752148113) {
                     case 1406323750:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2037486468) {
                           case -2037486468:
                              continue;
                           default:
                              throw null;
                        }
                     case 1752148113:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_ebf84a[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1890610379:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_cd0421[0] = new byte[]{3, 52, 36, -72};
         _b_cd0421[1] = new byte[]{-5, 98, 8, 54, 58, -59};
         _b_cd0421[2] = new byte[]{84, -74, 70, -118};
         _b_cd0421[3] = new byte[]{-20, -37, -107, 115};
      }

      private static ClanGlowMemberSelectorMenu.Action[] _native_api_14() {
         switch ((2738 * 2739 & 1) != 0 ? 1970338634 : -2131994936) {
            case -2131994936:
               return (ClanGlowMemberSelectorMenu.Action[])_jvm_bridge_17().clone();
            case 1970338634:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanGlowMemberSelectorMenu.Action _native_api_15(String var0) {
         switch ((5327 * 5328 & 1) != 0 ? -1141132300 : 1806431347) {
            case -1141132300:
               throw null;
            case 1806431347:
               return Enum.valueOf(ClanGlowMemberSelectorMenu.Action.class, var0);
            default:
               throw null;
         }
      }

      private static ClanGlowMemberSelectorMenu.Action[] _native_api_16() {
         switch ((2289 * 2290 & 1) != 0 ? 1486526309 : 911848070) {
            case 911848070:
               ClanGlowMemberSelectorMenu.Action[] var10000 = new ClanGlowMemberSelectorMenu.Action[-169989671 + 169989675];
               var10000[(190394360 ^ -190394360) + ((190394360 & -190394360) << 1)] = _jvm_bridge_18();
               var10000[(7989333 ^ -7989332) + ((7989333 & -7989332) << 1)] = _jvm_bridge_19();
               var10000[-154996550 + 154996552] = _jvm_bridge_20();
               var10000[-1560134047 ^ -1560134046] = _jvm_bridge_21();
               return var10000;
            case 1486526309:
               throw null;
            default:
               throw null;
         }
      }

      private static ClanGlowMemberSelectorMenu.Action[] _jvm_bridge_17() {
         return _f_168e77();
      }

      private static ClanGlowMemberSelectorMenu.Action _jvm_bridge_18() {
         return _f_f637e9();
      }

      private static ClanGlowMemberSelectorMenu.Action _jvm_bridge_19() {
         return _f_72111a();
      }

      private static ClanGlowMemberSelectorMenu.Action _jvm_bridge_20() {
         return _f_484191();
      }

      private static ClanGlowMemberSelectorMenu.Action _jvm_bridge_21() {
         return _f_e14c3d();
      }
   }
}
