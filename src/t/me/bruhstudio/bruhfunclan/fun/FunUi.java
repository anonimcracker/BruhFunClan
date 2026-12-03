package t.me.bruhstudio.bruhfunclan.fun;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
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
import me.arial.api.player.Permissible;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.MemoryConfiguration;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.PlayerEntry;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlobalGlowMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlowMemberMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanKickConfirmationMenu;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class FunUi {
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
   private final Fun fun;
   private final ClansPlugin plugin;
   private static final List<List<String>> PERM_PAGES = List.of(
      List.of(_str_84bcc3(189, -2050344588), _str_84bcc3(190, 638717175), _str_84bcc3(191, 1079976573), _str_84bcc3(192, -492337662)),
      List.of(_str_84bcc3(193, 217037826), _str_84bcc3(194, -1388849229), _str_84bcc3(195, -813919428), _str_84bcc3(196, 1766151839)),
      List.of(_str_84bcc3(197, -1953653493), _str_84bcc3(76, -1287266573), _str_84bcc3(198, 366350557), _str_84bcc3(199, -1239252019)),
      List.of(_str_84bcc3(200, -798291603))
   );
   private static String[] _c_4e4e58 = new String[207];
   private static byte[][] _b_d62817 = new byte[207][];

   public FunUi(Fun var1) {
      this.fun = var1;
      this.plugin = var1.plugin;
   }

   public void reload() {
      this._native_api_142();
   }

   public Component title(String var1, Player var2, int var3, Map<String, String> var4) {
      return this._native_api_143(var1, var2, var3, var4);
   }

   public Component title(String var1, Player var2) {
      return this._native_api_144(var1, var2);
   }

   private Component noItalic(String var1) {
      return this._native_api_145(var1);
   }

   private static String sub(String var0, Map<String, String> var1) {
      return _native_api_146(var0, var1);
   }

   public ItemStack item(ConfigurationSection var1, Map<String, String> var2) {
      return this._native_api_147(var1, var2);
   }

   public void applyLore(ItemMeta var1, List<String> var2, Map<String, String> var3) {
      this._native_api_148(var1, var2, var3);
   }

   public void setCmd(ItemMeta var1, float var2) {
      this._native_api_149(var1, var2);
   }

   private ItemStack itemAt(String var1, Map<String, String> var2) {
      return this._native_api_150(var1, var2);
   }

   private ItemStack head(String var1, ConfigurationSection var2, Map<String, String> var3) {
      return this._native_api_151(var1, var2, var3);
   }

   private Menu menu(Component var1, int var2, Player var3) {
      return this._native_api_152(var1, var2, var3);
   }

   private void put(Menu var1, int var2, ItemStack var3, Consumer<InventoryClickEvent> var4) {
      this._native_api_153(var1, var2, var3, var4);
   }

   private void backButton(Menu var1, int var2, Player var3, Runnable var4) {
      this._native_api_154(var1, var2, var3, var4);
   }

   private boolean isOwner(Player var1, Clan var2) {
      return this._native_api_155(var1, var2);
   }

   private String bar(int var1, int var2) {
      return this._native_api_156(var1, var2);
   }

   public Menu main(Player var1, Clan var2, boolean var3) {
      return this._native_api_157(var1, var2, var3);
   }

   private void slot(Menu var1, String var2, Map<String, String> var3, Consumer<InventoryClickEvent> var4) {
      this._native_api_158(var1, var2, var3, var4);
   }

   public Menu top(Player var1, Clan var2, boolean var3, Runnable var4) {
      return this._native_api_159(var1, var2, var3, var4);
   }

   public Menu members(Player var1, Clan var2, boolean var3, Runnable var4) {
      return this._native_api_160(var1, var2, var3, var4);
   }

   private Permissible permsOf(String var1, Clan var2) {
      return this._native_api_161(var1, var2);
   }

   private static Permissible allPerms() {
      return _native_api_162();
   }

   private static Permissible noPerms() {
      return _native_api_163();
   }

   public Menu member(Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return this._native_api_164(var1, var2, var3, var4, var5);
   }

   private String permName(String var1) {
      return this._native_api_165(var1);
   }

   private boolean permOn(String var1, Clan var2, String var3) {
      return this._native_api_166(var1, var2, var3);
   }

   private void permSet(String var1, String var2, boolean var3) {
      this._native_api_167(var1, var2, var3);
   }

   public Menu permissions(Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return this._native_api_168(var1, var2, var3, var4, var5, var6);
   }

   public Menu levels(Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return this._native_api_169(var1, var2, var3, var4, var5);
   }

   private void slotPage(Menu var1, String var2, Map<String, String> var3, Consumer<InventoryClickEvent> var4) {
      this._native_api_170(var1, var2, var3, var4);
   }

   private ItemStack levelItem(int var1, Clan var2, ClanSetting var3, int var4) {
      return this._native_api_171(var1, var2, var3, var4);
   }

   private void buyLevel(Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6) {
      this._native_api_172(var1, var2, var3, var4, var5, var6);
   }

   public boolean takeTokens(Player var1, int var2) {
      return this._native_api_173(var1, var2);
   }

   public void confirm(Component var1, Player var2, Runnable var3, Runnable var4) {
      this._native_api_174(var1, var2, var3, var4);
   }

   public Menu homes(Player var1, Clan var2, boolean var3, Runnable var4) {
      return this._native_api_175(var1, var2, var3, var4);
   }

   public Menu errands(Player var1, Clan var2, boolean var3, Runnable var4) {
      return this._native_api_176(var1, var2, var3, var4);
   }

   public Menu challenges(Player var1, Clan var2, boolean var3, Runnable var4) {
      return this._native_api_177(var1, var2, var3, var4);
   }

   public ItemStack storageFiller() {
      return this._native_api_178();
   }

   public ItemStack storageBack() {
      return this._native_api_179();
   }

   public ItemStack storageLocked() {
      return this._native_api_180();
   }

   public ItemStack storageRent() {
      return this._native_api_181();
   }

   public Component storageTitle(Player var1) {
      return this._native_api_182(var1);
   }

   public void openRentConfirm(Player var1, Clan var2) {
      this._native_api_183(var1, var2);
   }

   public OfflinePlayer offline(String var1) {
      return this._native_api_184(var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _str_chunk_9();
      _str_chunk_10();
      _str_chunk_11();
      _str_chunk_12();
      _str_chunk_13();
      _sec_30ca5b();
   }

   private static Consumer _lambda_bridge_84() {
      return _jvm_bridge_224();
   }

   private static Consumer _lambda_bridge_85() {
      return _jvm_bridge_225();
   }

   private static Consumer _lambda_bridge_86(Runnable var0, Player var1) {
      switch ((9163 * 9164 & 1) != 0 ? 190985426 : -489717857) {
         case -489717857:
            return _jvm_bridge_226(var0, var1);
         case 190985426:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_87(FunUi var0, Player var1, Clan var2, boolean var3) {
      switch ((8907 * 8908 & 1) != 0 ? 227303333 : -211268916) {
         case -211268916:
            return _jvm_bridge_227(var0, var1, var2, var3);
         case 227303333:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_88(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((7308 * 7309 & 1) != 0 ? 904320162 : -566029798) {
         case -566029798:
            return _jvm_bridge_228(var0, var1, var2, var3, var4);
         case 904320162:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_89(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((780 * 781 & 1) != 0 ? -646787974 : 142255307) {
         case -646787974:
            throw null;
         case 142255307:
            return _jvm_bridge_229(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_90(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((9848 * 9849 & 1) != 0 ? 1846738243 : 1523112973) {
         case 1523112973:
            return _jvm_bridge_230(var0, var1, var2, var3, var4);
         case 1846738243:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_91(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((6095 * 6096 & 1) != 0 ? 1285801262 : -344709321) {
         case -344709321:
            return _jvm_bridge_231(var0, var1, var2, var3, var4);
         case 1285801262:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_92(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((3216 * 3217 & 1) != 0 ? 1424823432 : 72075579) {
         case 72075579:
            return _jvm_bridge_232(var0, var1, var2, var3, var4);
         case 1424823432:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_93(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((8272 * 8273 & 1) != 0 ? 283277005 : -1407642251) {
         case -1407642251:
            return _jvm_bridge_233(var0, var1, var2, var3, var4);
         case 283277005:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_94(FunUi var0, ClanSetting var1, Player var2, Clan var3, boolean var4) {
      switch ((4404 * 4405 & 1) != 0 ? 1193315632 : -1146044427) {
         case -1146044427:
            return _jvm_bridge_234(var0, var1, var2, var3, var4);
         case 1193315632:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_95(Clan var0, Player var1) {
      switch ((7669 * 7670 & 1) != 0 ? 27564548 : -906006153) {
         case -906006153:
            return _jvm_bridge_235(var0, var1);
         case 27564548:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_96(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((317 * 318 & 1) != 0 ? 1751695971 : -528835293) {
         case -528835293:
            return _jvm_bridge_236(var0, var1, var2, var3, var4);
         case 1751695971:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_97(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((1797 * 1798 & 1) != 0 ? 423906943 : -1652394855) {
         case -1652394855:
            return _jvm_bridge_237(var0, var1, var2, var3, var4);
         case 423906943:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_98(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      switch ((2053 * 2054 & 1) != 0 ? -11750478 : 1010466451) {
         case -11750478:
            throw null;
         case 1010466451:
            return _jvm_bridge_238(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_99(String var0) {
      return _jvm_bridge_239(var0);
   }

   private static Consumer _lambda_bridge_100(FunUi var0, boolean var1, Player var2, Clan var3, String var4, boolean var5, Runnable var6) {
      switch ((8656 * 8657 & 1) != 0 ? -1326365567 : 2020096774) {
         case -1326365567:
            throw null;
         case 2020096774:
            return _jvm_bridge_240(var0, var1, var2, var3, var4, var5, var6);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_101(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      switch ((7615 * 7616 & 1) != 0 ? 685045584 : -1644751804) {
         case -1644751804:
            return _jvm_bridge_241(var0, var1, var2, var3, var4, var5);
         case 685045584:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_102(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      switch ((3397 * 3398 & 1) != 0 ? -485096709 : -1702909055) {
         case -1702909055:
            return _jvm_bridge_242(var0, var1, var2, var3, var4, var5);
         case -485096709:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_103(FunUi var0, Clan var1, String var2, Player var3, boolean var4) {
      switch ((6564 * 6565 & 1) != 0 ? -824396643 : 740791188) {
         case -824396643:
            throw null;
         case 740791188:
            return _jvm_bridge_243(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_104(String var0, ClanPermission var1, boolean var2) {
      switch ((3753 * 3754 & 1) != 0 ? 488293583 : -1022263978) {
         case -1022263978:
            return _jvm_bridge_244(var0, var1, var2);
         case 488293583:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_105() {
      return _jvm_bridge_245();
   }

   private static Consumer _lambda_bridge_106(FunUi var0, Player var1, boolean var2, String var3, String var4, Clan var5, int var6, Runnable var7) {
      switch ((216 * 217 & 1) != 0 ? 189075355 : 1187358305) {
         case 189075355:
            throw null;
         case 1187358305:
            return _jvm_bridge_246(var0, var1, var2, var3, var4, var5, var6, var7);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_107(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      switch ((6297 * 6298 & 1) != 0 ? 494710164 : 680615162) {
         case 494710164:
            throw null;
         case 680615162:
            return _jvm_bridge_247(var0, var1, var2, var3, var4, var5, var6);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_108(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      switch ((6543 * 6544 & 1) != 0 ? -440298236 : 2103539347) {
         case -440298236:
            throw null;
         case 2103539347:
            return _jvm_bridge_248(var0, var1, var2, var3, var4, var5, var6);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_109(FunUi var0, Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6) {
      switch ((2199 * 2200 & 1) != 0 ? -1323982537 : -2041829084) {
         case -2041829084:
            return _jvm_bridge_249(var0, var1, var2, var3, var4, var5, var6);
         case -1323982537:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_110(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      switch ((6702 * 6703 & 1) != 0 ? 825133792 : -61943337) {
         case -61943337:
            return _jvm_bridge_250(var0, var1, var2, var3, var4, var5);
         case 825133792:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_111(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      switch ((2439 * 2440 & 1) != 0 ? -214955880 : 1738530683) {
         case -214955880:
            throw null;
         case 1738530683:
            return _jvm_bridge_251(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_112(FunUi var0, Clan var1, int var2, Player var3, ClanSetting var4, boolean var5, int var6, Runnable var7) {
      switch ((5218 * 5219 & 1) != 0 ? -1911385830 : -1079199568) {
         case -1911385830:
            throw null;
         case -1079199568:
            return _jvm_bridge_252(var0, var1, var2, var3, var4, var5, var6, var7);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_113(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      switch ((5823 * 5824 & 1) != 0 ? 473298632 : 1873064638) {
         case 473298632:
            throw null;
         case 1873064638:
            return _jvm_bridge_253(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_114(Runnable var0) {
      return _jvm_bridge_254(var0);
   }

   private static Consumer _lambda_bridge_115(Runnable var0) {
      return _jvm_bridge_255(var0);
   }

   private static Consumer _lambda_bridge_116(FunUi var0, boolean var1, ClanPlayer var2, String var3, Player var4) {
      switch ((4186 * 4187 & 1) != 0 ? 2017281702 : 504906133) {
         case 504906133:
            return _jvm_bridge_256(var0, var1, var2, var3, var4);
         case 2017281702:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_117(
      FunUi var0, FunQuests.Def var1, FunStore.Quest var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7
   ) {
      switch ((5428 * 5429 & 1) != 0 ? -1534887583 : -1105654121) {
         case -1534887583:
            throw null;
         case -1105654121:
            return _jvm_bridge_257(var0, var1, var2, var3, var4, var5, var6, var7);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_118(
      FunUi var0, FunQuests.Def var1, FunStore.Challenge var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7
   ) {
      switch ((813 * 814 & 1) != 0 ? -1232442773 : 1378617455) {
         case -1232442773:
            throw null;
         case 1378617455:
            return _jvm_bridge_258(var0, var1, var2, var3, var4, var5, var6, var7);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_119(FunUi var0, Player var1, Clan var2) {
      switch ((1356 * 1357 & 1) != 0 ? -2130157030 : -940381906) {
         case -2130157030:
            throw null;
         case -940381906:
            return _jvm_bridge_259(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_120(Clan var0, Player var1) {
      switch ((3895 * 3896 & 1) != 0 ? 1312511236 : 1890375073) {
         case 1312511236:
            throw null;
         case 1890375073:
            return _jvm_bridge_260(var0, var1);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_121(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      switch ((2043 * 2044 & 1) != 0 ? -181286935 : 1307426128) {
         case -181286935:
            throw null;
         case 1307426128:
            return _jvm_bridge_261(var0, var1, var2, var3, var4, var5);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_122(FunUi var0, Player var1, Clan var2, boolean var3) {
      switch ((3934 * 3935 & 1) != 0 ? 1106585108 : -1034223818) {
         case -1034223818:
            return _jvm_bridge_262(var0, var1, var2, var3);
         case 1106585108:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_30ca5b() {
   }

   private static List _f_7a8449() {
      return PERM_PAGES;
   }

   private static List _f_549181() {
      return PERM_PAGES;
   }

   private static String _str_84bcc3(int var0, int var1) {
      String var2 = _c_4e4e58[var0];
      switch (var2 != null ? 1408632905 : -121969661) {
         case -121969661:
            byte[] var3 = _b_d62817[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               10,
               -103,
               123,
               103,
               35,
               -87,
               20,
               55,
               -42,
               101,
               85,
               32,
               -22,
               -76,
               -95,
               22,
               76,
               -109,
               11,
               61,
               45,
               34,
               -15,
               -119,
               -107,
               1,
               -55,
               -74,
               121,
               -6,
               76,
               83
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 154890454 : 1128402170) {
                  case 154890454:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (387096319) {
                        case 387096319:
                           continue;
                        default:
                           throw null;
                     }
                  case 1128402170:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4e4e58[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1408632905:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d62817[0] = new byte[]{-93, 36, 50, 64, -101, 14, 7};
      _b_d62817[1] = new byte[]{-71};
      _b_d62817[2] = new byte[]{33};
      _b_d62817[3] = new byte[]{-96, -32, -120, -104, -63, -116, -27, -49, 46, 31, -86, -61, 29, -51, 73, -67, -82, -27, -29, -64, -34, 3};
      _b_d62817[4] = new byte[]{85, 35, -17, 56, 109, 87, -121, 108, -108, -48, -63, 61, -82, 17, 36, 87, 21, 41, -113, 107, 117, -33};
      _b_d62817[5] = new byte[]{18, 12, 39, 87, 42, 120, 79, 3, -45, -1, 9, 82, -28, 41, -6, 47};
      _b_d62817[6] = new byte[]{-19, 15, 126, -11, -43, 123, 22, -95, 44, -4, 80, -16, 9, 46, -94, -59, -68, 4, 27, -79};
      _b_d62817[7] = new byte[]{44, 92, -87, 26, 19, 125, -45};
      _b_d62817[8] = new byte[]{-13, -68, -108, -76, -110, -98, -83};
      _b_d62817[9] = new byte[]{105, 40, -36, -54, 93, 31, -90};
      _b_d62817[10] = new byte[]{59, -10, 23, 103, 13, -50, 109, 62};
      _b_d62817[11] = new byte[]{26, 86, 84, -123, 49};
      _b_d62817[12] = new byte[]{64, 85, -78, 35};
      _b_d62817[13] = new byte[]{90, 64, -27, 65};
      _b_d62817[14] = new byte[]{-55, -41, 42};
   }

   private static void _str_chunk_1() {
      _b_d62817[15] = new byte[]{16, -89, 105, 6, 40};
      _b_d62817[16] = new byte[]{51};
      _b_d62817[17] = new byte[]{58, 41, -97, -56, 19, 15, -88, -97, -21, -62, -22, -116, -33, 13, 95, -71, 116};
      _b_d62817[18] = new byte[]{-66, -107, -42, 86, -105, -77, -31, 1, 111, 126, -93, 17, 95, -83, 14, 59};
      _b_d62817[19] = new byte[]{85, 100, 41, -9, 124, 66, 30, -96, -124, -113, 92, -90, -84, 74, -29, -118, 7};
      _b_d62817[20] = new byte[]{88, 1, 118, 2, 105, 36, 18, 84, -126};
      _b_d62817[21] = new byte[]{-35, 8, -68, -77, -12};
      _b_d62817[22] = new byte[]{-88, 16, -16};
      _b_d62817[23] = new byte[]{14, -58, -52};
      _b_d62817[24] = new byte[]{-4, 25, 16, -99};
      _b_d62817[25] = new byte[]{64, -84, 64, 62, 101, -98, 38};
      _b_d62817[26] = new byte[]{-118, -33, -74, 84, -69};
      _b_d62817[27] = new byte[]{-88, -10, -1, -19};
      _b_d62817[28] = new byte[]{-68, -88, 55, 6, -100, -113};
      _b_d62817[29] = new byte[]{-61, -46, 96, -94, -30, -11, 17};
   }

   private static void _str_chunk_2() {
      _b_d62817[30] = new byte[]{-40, 56, -67, -53, -7, 4, -56, -109, 27, -42};
      _b_d62817[31] = new byte[]{9, -98, -127};
      _b_d62817[32] = new byte[]{-18, 36, -64, -124, -124, 5, -80, -54, 114, -42, -23};
      _b_d62817[33] = new byte[]{-55, 87, 9, 39, -93, 118, 121, 105, 85, -91, 40, 104};
      _b_d62817[34] = new byte[]{34, 56, 119, 93, 25, 27, 18};
      _b_d62817[35] = new byte[]{-41, 71, -68, -1, -20, 100, -39, -87, 23, -69, -100, -90};
      _b_d62817[36] = new byte[]{-94, -71, -27, 97, -103, -102, -128, 109, 121, 94, -48, 53, 93};
      _b_d62817[37] = new byte[]{-65, -14, 32, -111, -125};
      _b_d62817[38] = new byte[]{58, 33, -19};
      _b_d62817[39] = new byte[]{-106, 97, 92, 88, -4, 68, 53, 22, 9, -110, 126, 9, 111, 0, -97, 43, -36, 105, 32, 65, -80, -46, -47, -67};
      _b_d62817[40] = new byte[]{67, -4, -100};
      _b_d62817[41] = new byte[]{-50, -42, -29, 14, -92, -13, -104, 75, 31, 42};
      _b_d62817[42] = new byte[]{124, -76, 54, -73};
      _b_d62817[43] = new byte[]{-49, -104, 127, -47, -91, -96, 23, -119, 17};
      _b_d62817[44] = new byte[]{100, -85, -92, 115, 14, -105, -57, 32, -73, 83, -111, 41};
   }

   private static void _str_chunk_3() {
      _b_d62817[45] = new byte[]{21, -2, -20, -115, 127, -61, -113, -59, -63, 15, -40};
      _b_d62817[46] = new byte[]{58, -32, -39, 47, 80, -59, -80, 97};
      _b_d62817[47] = new byte[]{3, -2, 1, 78, 105, -57, 104, 29, -41, 16};
      _b_d62817[48] = new byte[]{79, 109, 73, -24, 37, 89, 61, -92, -97, -98, 106, -78};
      _b_d62817[49] = new byte[]{9, 8, -74, 10, 99, 58, -40, 85, -44, -7, -108, 77, -29, 33, 118};
      _b_d62817[50] = new byte[]{105, -106, -5, -92, 3, -90, -113, -9, -73, 121};
      _b_d62817[51] = new byte[]{10, -117, 56, -52, 98, -69, 85, -100, -44};
      _b_d62817[52] = new byte[]{72, 103, 112, 106, 32, 84, 2, 60, -109, -111, 72};
      _b_d62817[53] = new byte[]{-33, -2, 86, -103};
      _b_d62817[54] = new byte[]{40, 90, -100, 29, 66, 120, -18, 76, -21, -90, -68, 81};
      _b_d62817[55] = new byte[]{-78, -64, -36};
      _b_d62817[56] = new byte[]{96, -32, 20, -98, 78, -45, 100, -108, -69};
      _b_d62817[57] = new byte[]{5, 83, 99, 56, 40, 96, 29, 37, -56, -19, 94, 62, -3, 126, -69, 20};
      _b_d62817[58] = new byte[]{109, 1, -89, -38, 85, 48, -52, -42, -68};
      _b_d62817[59] = new byte[]{28, -117, -2, 116, 34, -71, -123, 36};
   }

   private static void _str_chunk_4() {
      _b_d62817[60] = new byte[]{92, -39, 53, 23, 117, -23, 77, 14, -104, 47};
      _b_d62817[61] = new byte[]{88, -57, 15, -6, 48, -16, 123, -85, -116, 49, 61};
      _b_d62817[62] = new byte[]{115, 57, 91, 24, 27, 16, 47, 94, -86, -56, 107, 95};
      _b_d62817[63] = new byte[]{37, -80, -112, -19, 26, -114, -20, -8, -96, 80, -94, -21, -59};
      _b_d62817[64] = new byte[]{123, -123, -14, -61, 90, -94, -125, -33, -71, 112, -34, -110, -123};
      _b_d62817[65] = new byte[]{17, -76, 63, 98, 48, -109, 78, 126, -56, 72, 29, 35};
      _b_d62817[66] = new byte[]{123, 87, 107, -97, 71, 121};
      _b_d62817[67] = new byte[]{-15, 126, -82, 33};
      _b_d62817[68] = new byte[]{17, -27, -108, 72, 48, -62, -27, 84, -56, 25, -74, 9, -78, -33, 76, 55, 95, -89, -27, 21, 58, 95, 22, -74};
      _b_d62817[69] = new byte[]{-35, -52, -39, -22, -4, -21, -88, -10, 4, 48, -5, -85, 126, -10, 1, -107, -109, -114, -87, -73, -6, 112, 91, 20};
      _b_d62817[70] = new byte[]{116, 19, 3, 10, 64};
      _b_d62817[71] = new byte[]{-63, -31, 118, -81, -32, -58, 7, -77, 24, 29, 84, -18, 98, -58, -74, -46, -113, -4, 70, -5, -30, 81, -12};
      _b_d62817[72] = new byte[]{-40, -104, -66, 49, -7, -65, -49, 45, 11, 96, -98, 127, 120, -93, 101, 77, -121};
      _b_d62817[73] = new byte[]{24, -76, -6, 83, 57, -109};
      _b_d62817[74] = new byte[]{83, -113, 35, -14, 114, -88, 15, -88, -121, 119, 4};
   }

   private static void _str_chunk_5() {
      _b_d62817[75] = new byte[]{125, 59, 97, 30, 82, 17};
      _b_d62817[76] = new byte[]{-75, 2, 104, -111, -100, 40, 3, -63, 114, -6, 66, -41, 74};
      _b_d62817[77] = new byte[]{-29, -89, -114, -46, -52, -45, -22, -125, 35, 87};
      _b_d62817[78] = new byte[]{107, 59, -58, 112, 68};
      _b_d62817[79] = new byte[]{1, 6, 57, -122, 61, 62};
      _b_d62817[80] = new byte[]{105, 25, 124, 49, 88};
      _b_d62817[81] = new byte[]{-118, -105, -86, 87, -81, -79};
      _b_d62817[82] = new byte[]{85, 107, -12, -28, 102, 65, -120, -75};
      _b_d62817[83] = new byte[]{100, 21, -50, 15, 94, 62, -76, 64, -95};
      _b_d62817[84] = new byte[]{-29, -75, 24, -92, -62, -110, 52, -11, 61, 64, 52, -13};
      _b_d62817[85] = new byte[]{-23, 106, 65, -58, -56, 77, 109, -124, 61, -127, 111, -112};
      _b_d62817[86] = new byte[]{22, -106, -119, 104, 55, -79, -91, 49, -50, 108, -95};
      _b_d62817[87] = new byte[]{-55, -122, -2, -118, -24, -95, -46, -38, 25, 124, -42, -126, 55, -94, 38, -19};
      _b_d62817[88] = new byte[]{-124};
      _b_d62817[89] = new byte[]{-89};
   }

   private static void _str_chunk_6() {
      _b_d62817[90] = new byte[]{36, 6, -76, -34, 14, 126};
      _b_d62817[91] = new byte[]{45, 71, -113, 124, 7};
      _b_d62817[92] = new byte[]{71, 18, -58, -125, 110};
      _b_d62817[93] = new byte[]{-56, -49, 1, 34, -25, -8};
      _b_d62817[94] = new byte[]{43, 119, 121, 64, 4, 64, 90, 11, -22};
      _b_d62817[95] = new byte[]{70, -69, -74, -18, 105, -116, -107, -91, -113, 85};
      _b_d62817[96] = new byte[]{-26, 69, -20, 31, -41, 127};
      _b_d62817[97] = new byte[]{-56, -63, 38, -14, -19, -14};
      _b_d62817[98] = new byte[]{10, -27, 29, -112, 47, -34, 112};
      _b_d62817[99] = new byte[]{8, 51, 85, 102};
      _b_d62817[100] = new byte[]{123, -103, -118, -124, 81};
      _b_d62817[101] = new byte[]{-20, -50, -42, 42, -58, -75, -69, 101, 37, 33};
      _b_d62817[102] = new byte[]{-59, -16, 33, 75, -17, -117, 82, 19, 17, 29};
      _b_d62817[103] = new byte[]{90, -27, 117, -17, 60, -57, 21, -69, -112};
      _b_d62817[104] = new byte[]{-108, -73, -72, 15, -67, -111, -113, 74, 69, 73, -123, 94};
   }

   private static void _str_chunk_7() {
      _b_d62817[105] = new byte[]{-84, 108, -16, -83, -123, 74, -57, -24, 121, -121, -123, -1, 65, 67, 57};
      _b_d62817[106] = new byte[]{54, 25, -56, -53, 31, 63, -4};
      _b_d62817[107] = new byte[]{76, -2, 30, 104, 101, -40, 41, 52, -110, 1, 41};
      _b_d62817[108] = new byte[]{29, 33, 86, -10, 52, 7, 97, -80, -63, -41, 122, -89};
      _b_d62817[109] = new byte[]{51, -103, -82, 20, 26, -65, -103, 79, -26, 120, -126};
      _b_d62817[110] = new byte[]{32, -92, -31, -78, 9, -126, -42, -9, -30, 88, -49};
      _b_d62817[111] = new byte[]{-126, 2, 61, -45, -85, 36, 10, -124, 83, -8, 14, -36, 125, 38, -2, -77};
      _b_d62817[112] = new byte[]{67, 62, 116, 113, 106, 24};
      _b_d62817[113] = new byte[]{-54, -102, 84, -97, -4};
      _b_d62817[114] = new byte[]{-91};
      _b_d62817[115] = new byte[]{82, 44, -60, 93, 110};
      _b_d62817[116] = new byte[]{73, -27, 29};
      _b_d62817[117] = new byte[]{84, 41, 108, 78, 118, 4, 11, 71};
      _b_d62817[118] = new byte[]{-54, -64, -69, -20, -32, -3, -48, -28, 1, 33};
      _b_d62817[119] = new byte[]{-120, 44, -8, -58, -95, 29, -109};
   }

   private static void _str_chunk_8() {
      _b_d62817[120] = new byte[]{60, -15, 35, 103, 18, -58, 91, 47};
      _b_d62817[121] = new byte[]{-77, 49, 19, -127};
      _b_d62817[122] = new byte[]{40, 91, 88, 47, 12, 98, 59, 104};
      _b_d62817[123] = new byte[]{39, -43, -115, 71, 29};
      _b_d62817[124] = new byte[]{-76, 39, -38};
      _b_d62817[125] = new byte[]{95, -109, 46, 14, 120, -95, 87, 79};
      _b_d62817[126] = new byte[]{50, -37, 102, -100, 10, -87, 11, -62, -32, 45, 87, -102};
      _b_d62817[127] = new byte[]{126, -66, -82, 62, 70, -110};
      _b_d62817[128] = new byte[]{92, 103, -107, 68, 99, 93, -25};
      _b_d62817[129] = new byte[]{-52, 33, -35, -31};
      _b_d62817[130] = new byte[]{102, 33, 12, 6, 75, 28, 113};
      _b_d62817[131] = new byte[]{-70, -115, 74, -65};
      _b_d62817[132] = new byte[]{-109, 90, -86, -35, -70, 34, -35, -119, 78, -90, -33, -101, 112, 124, 99};
      _b_d62817[133] = new byte[]{-121, 15, -30, 123, -82, 119, -107, 47, 90, -13};
      _b_d62817[134] = new byte[]{-77, 121, 57, -104, -102, 1, 67, -64, 103, -51, 15, -33, 71, 69};
   }

   private static void _str_chunk_9() {
      _b_d62817[135] = new byte[]{-42, -30, 112, 38, -1, -102, 10, 126, 2};
      _b_d62817[136] = new byte[]{-107, -84, 83, 76, -80, -99, 127, 18, 69, 81, 118, 15, 100, -125, -55, 49, -45, -86, 43, 11, -91};
      _b_d62817[137] = new byte[]{-61, -28, -104, -22, -26, -43, -76, -76, 19, 25, -67, -87, 50, -53, 2, -104, -125, -12, -15, -81, -26, 92};
      _b_d62817[138] = new byte[]{35, 117, -52, 8, 6, 68, -32, 86, -13, -120, -23, 75, -46, 90, 86, 112, 99, 126, -88};
      _b_d62817[139] = new byte[]{-27, -51, 53, -95, -41};
      _b_d62817[140] = new byte[]{-22, -48, 125, -49, -123, -4, 19, -107, 42, 48};
      _b_d62817[141] = new byte[]{-41, -15, -82, 122, -4, -57, -39};
      _b_d62817[142] = new byte[]{-60, -113, -30, -100, -17, -71, -107, -109, 23, 124, -64, -52};
      _b_d62817[143] = new byte[]{95, 2, -56, 32, 101};
      _b_d62817[144] = new byte[]{-40, -114, 3, -65, -30, -4, 112, -30, 30, 120, 44, -70};
      _b_d62817[145] = new byte[]{-106, 99, 95, -35, -84, 17, 44, -128, 80, -107, 112, -40, 101, 68, -111, -95, -46, 106, 41};
      _b_d62817[146] = new byte[]{33};
      _b_d62817[147] = new byte[]{-108};
      _b_d62817[148] = new byte[]{100};
      _b_d62817[149] = new byte[]{-87, 108, 98, 95, -101, 29, 8, 5, 112, -102};
   }

   private static void _str_chunk_10() {
      _b_d62817[150] = new byte[]{46, -127, -85, -3, 28, -16, -49, -70, -1, 119};
      _b_d62817[151] = new byte[]{-58, 11, -109, 27, -12, 122, -14, 66, 29, -21, -75, 93};
      _b_d62817[152] = new byte[]{-19, 114, -40, -71, -33, 3, -72, -19, 58, -118, -74, -24, 9, 95, 27};
      _b_d62817[153] = new byte[]{100, -49, 19, -62, 70, -23, 125};
      _b_d62817[154] = new byte[]{-101, -115, 106, 96, -71, -85, 4, 127, 75, 109, 80, 41};
      _b_d62817[155] = new byte[]{-74, 62, -94, -122, -108, 24, -52, -103, 124, -36, -111, -44, 64};
      _b_d62817[156] = new byte[]{-20, -61, -3, 36, -50, -27, -109, 59, 36, 56, -60, 113, 29};
      _b_d62817[157] = new byte[]{-121, 19, 48, 71};
      _b_d62817[158] = new byte[]{98, -35, 8, -19, 90, -8};
      _b_d62817[159] = new byte[]{86, 96, 93, 15, 125, 71, 46, 75};
      _b_d62817[160] = new byte[]{94, -8, -101, -81, 124, -34, -11, -80, -126, 14, -73, -92, -87, -62, 68, -34, 15, -28};
      _b_d62817[161] = new byte[]{-39, 86, -41, -55, -79, 97, -81, -99, 13};
      _b_d62817[162] = new byte[]{-112, 97, 17, 122, -85, 81, 96};
      _b_d62817[163] = new byte[]{-34, 43, 102, -12, -74, 23, 23, -88, 13, -45};
      _b_d62817[164] = new byte[]{88, 111, -67, 18, 48, 84, -49, 73, -115};
   }

   private static void _str_chunk_11() {
      _b_d62817[165] = new byte[]{46, -90, -12, -80, 70, -99, -116, -23, -9, 67, -51, -32};
      _b_d62817[166] = new byte[]{-108, -87, -49, -38, -74, -113, -95, -59, 79, 70, -16, -105, 60, -123, 11, -91, -61};
      _b_d62817[167] = new byte[]{-80, -63, 20, 118, -106, -4, 116, 45, 106, 38};
      _b_d62817[168] = new byte[]{-62, -106, 64, -108, -28, -85, 32, -49, 24, 113, 33, -42, 47, -75, -108};
      _b_d62817[169] = new byte[]{102, -109, -83, 44, 84};
      _b_d62817[170] = new byte[]{23, -52, -10, 80, 49, -15, -106, 11, -51, 43, -105, 9, -15, -7, 33, 44, 81, -53, -54, 14, 60, 106, 111, -95};
      _b_d62817[171] = new byte[]{-30, 115, 46, -17, -60, 78, 78, -76, 56, -108, 79, -73, 13, 89, -31, -127};
      _b_d62817[172] = new byte[]{109, -12, 99, 13, 75, -55, 3, 86, -73, 19, 2, 87, -101, -44, -85, 100};
      _b_d62817[173] = new byte[]{-88, 108, 91, -85, -114, 81, 59, -16, 114, -117, 58, -29, 68, 92, -114, -62};
      _b_d62817[174] = new byte[]{107, -29, -109, -41, 84};
      _b_d62817[175] = new byte[]{52, -93, -56, 103, 18, -98, -88, 60, -18, 68, -87, 41, -49, -106, 94, 8, 116, -74, -72, 35, 20};
      _b_d62817[176] = new byte[]{-16, 121, 4, -122, -42, 68, 100, -35, 42, -98, 101, -50, 27, 93, -51, -4, -80, 104, 56, -60, -37, -34, -114, 104};
      _b_d62817[177] = new byte[]{-117, -118, 122, 60};
      _b_d62817[178] = new byte[]{-84, 53, -71, 94, -118, 15, -49, 27, 119, -117, -104, 16};
      _b_d62817[179] = new byte[]{-65, -114, -18, -4, -103, -76, -104, -71, 100, 48, -49, -78, 17, -71, 55, -106, -12, -124, -124, -72};
   }

   private static void _str_chunk_12() {
      _b_d62817[180] = new byte[]{-16, 63, 38, 127, -42, 2, 70, 36, 42, -40, 71, 54, 18, 25, -10, 79, -90, 49, 88, 61};
      _b_d62817[181] = new byte[]{-110, 22, 16, -125, -87, 53, 117, -113, 79, -5, 63, -62};
      _b_d62817[182] = new byte[]{92, 122, 89, 37, 103, 89, 60, 41, -127, -105, 118, 100, -30, 83, -98, 79, 10, 97, 107, 121, 103, -34, -39, -41, -61};
      _b_d62817[183] = new byte[]{100, -13, -98, 65, 74, -40, -5, 75, -92, 3, -69, 6, -97, -103, 69, 33, 36, -28};
      _b_d62817[184] = new byte[]{57, -127, -10, -17, 79, -69, -100};
      _b_d62817[185] = new byte[]{-127, -76, 62, 14, -9, -113, 80, 7, 95, 72, 12, 80};
      _b_d62817[186] = new byte[]{-1, -108, 96, -75, -106, -109, 14, -23, 107, 101, 4};
      _b_d62817[187] = new byte[]{-4, 28, -77, -109, -55, 42, -56, -118, 49, -31};
      _b_d62817[188] = new byte[]{103, -46, -118, 49, 73, -27, -6, 59, -95};
      _b_d62817[189] = new byte[]{55, -18, -25, -85, 3, -43, -127, -1, -25, 17, -35, -32, -52, -34};
      _b_d62817[190] = new byte[]{-74, -36, 42, 10, -117, -24, 67, 92, 99, 44, 21, 85};
      _b_d62817[191] = new byte[]{34, -24, 97, 120, 23, -59, 29, 50, -27, 19, 69, 50, -50};
      _b_d62817[192] = new byte[]{92, 80, -101, -62, 109, 106, -20, -104, -111, -82, -80, -121, -70, 109, 86, -79, 28, 88, -27, -116, 124, -19, 25, 37};
      _b_d62817[193] = new byte[]{75, 109, -43, 37, 102, 80, -92, 107, -122, -100, -4, 101, -80};
      _b_d62817[194] = new byte[]{-6, 6, 9, -119, -37, 33, 97, -37, 41, -13, 44, -50, 28};
   }

   private static void _str_chunk_13() {
      _b_d62817[195] = new byte[]{114, 79, 87, -25, 76, 115, 60, -89, -89, -71, 103, -86, -113};
      _b_d62817[196] = new byte[]{-62, -122, 106, 70, -8, -83, 16, 9, 22, 126, 95, 7, 48, -69};
      _b_d62817[197] = new byte[]{85, 75, -79, -85, 100, 113, -58, -20, -117, -88, -121, -26, -82, 109, 105};
      _b_d62817[198] = new byte[]{-106, -51, -23, 45, -74, -10, -113, 103, 84, 37, -52, 124, 121, -16};
      _b_d62817[199] = new byte[]{-107, 95, 20, -98, -72, 111, 105, -55, 84, -85, 50, -55, 119, 120, -54, -18, -43};
      _b_d62817[200] = new byte[]{36, -40, 81, -7, 9, -27, 32, -92, -9, 45, 112, -81, -55, -4, -121, -125};
      _b_d62817[201] = new byte[]{-54, -113, -81, 112, -96, -86, -53, 44, 89, 40, -116, 54, 112, -77};
      _b_d62817[202] = new byte[]{-40, 123, -13, -110, -23, 79, -56, -62, 4, -110, -52, -37, 36, 94, 41, -13, -48, 118, -106, -56, -3, -44, 127, 112};
      _b_d62817[203] = new byte[]{-62, -64, -56, 44, -88, -30, -79, 126, 67};
      _b_d62817[204] = new byte[]{68, 111, 22, 93, 34, 82, 122};
      _b_d62817[205] = new byte[]{68, 53, 74, -1, 121};
      _b_d62817[206] = new byte[]{-51, -106, -111, 20, -28, -89};
   }

   private void _native_api_142() {
   }

   private Component _native_api_143(String var1, Player var2, int var3, Map<String, String> var4) {
      switch ((4674 * 4675 & 1) != 0 ? -1025590264 : 104558626) {
         case -1025590264:
            throw null;
         case 104558626:
            String var5 = this.fun.menuCfg.getString(_str_84bcc3(0, 1262343389) + var1, var1);
            Iterator var6 = var4.entrySet().iterator();

            while (true) {
               switch (var6.hasNext() ? 1684697891 : 448264614) {
                  case 448264614:
                     var3 = switch (var3 < 0 ? 1831515612 : -535869079) {
                        case -535869079 -> {
                        }
                        case 1831515612 -> {
                           int var11 = var5.indexOf(_str_84bcc3(3, -1852039274));

                           int var13 = switch (var11 < 0 ? -1580631334 : -408667494) {
                              case -1580631334 -> {
                                 yield 1505015049 ^ -1505015050;
                                 switch (-1817290810) {
                                    case -1817290810:
                                    default:
                                       throw null;
                                 }
                              }
                              case -408667494 -> var5.indexOf(-259100627 ^ -259100655, var11 + -206053687 + 206053709);
                              default -> throw null;
                           };

                           yield switch (var11 >= 0 ? -75029785 : -697066684) {
                              case -75029785 -> {
                                 switch (var13 >= 0 ? 2057699682 : 1262857659) {
                                    case 1262857659:
                                       break;
                                    case 2057699682:
                                       yield var13 - var11 - ((128110063 ^ -128110041) + ((128110063 & -128110041) << 1));
                                       switch (-602389170) {
                                          case -602389170:
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                              case -697066684 -> 1415767636 ^ 1415767636;
                              default -> throw null;
                           };
                        }
                        default -> throw null;
                     };
                     int var12 = this.fun.menuCfg.getInt(_str_84bcc3(4, 870372139) + var1, this.fun.menuCfg.getInt(_str_84bcc3(5, 1546189932)));
                     int var14 = -(var12 + this.fun.menuCfg.getInt(_str_84bcc3(6, -26083437)) * var3);
                     String var8 = new String(Character.toChars((13752860 ^ -12900892) + ((13752860 & -12900892) << 1) + var14));
                     var5 = var5.replace(_str_84bcc3(7, 414888285), _str_84bcc3(8, -1165536571)).replace(_str_84bcc3(9, -993017320), var8);
                     return this.fun.mm.deserialize(var5);
                  case 1684697891:
                     Entry var7 = (Entry)var6.next();
                     String var9 = (String)var7.getKey();
                     var5 = var5.replace(_str_84bcc3(1, -720665656) + var9 + _str_84bcc3(2, 2001978966), (CharSequence)var7.getValue());
                     switch (522759014) {
                        case 522759014:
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

   private Component _native_api_144(String var1, Player var2) {
      switch ((3028 * 3029 & 1) != 0 ? -1906852112 : 966619891) {
         case -1906852112:
            throw null;
         case 966619891:
            return _jvm_bridge_263(this, var1, var2, 279125593 ^ 279125593, Map.of());
         default:
            throw null;
      }
   }

   private Component _native_api_145(String var1) {
      switch ((9916 * 9917 & 1) != 0 ? -2072275253 : 1184389607) {
         case -2072275253:
            throw null;
         case 1184389607:
            return this.fun.mm.deserialize(var1).decoration(TextDecoration.ITALIC, ((-633078196 ^ -633078196) != 0));
         default:
            throw null;
      }
   }

   private static String _native_api_146(String var0, Map<String, String> var1) {
      switch ((4953 * 4954 & 1) != 0 ? 1639566306 : 281497067) {
         case 281497067:
            Iterator var2 = var1.entrySet().iterator();

            while (true) {
               switch (var2.hasNext() ? -169122169 : -365905443) {
                  case -365905443:
                     return var0;
                  case -169122169:
                     Entry var3 = (Entry)var2.next();
                     String var4 = (String)var3.getKey();
                     var0 = var0.replace(
                        new String(new char[]{(char)('틹' ^ '튂')}) + var4 + new String(new char[]{(char)(20290 ^ 20287)}), (CharSequence)var3.getValue()
                     );
                     switch (-301046095) {
                        case -301046095:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1639566306:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_147(ConfigurationSection var1, Map<String, String> var2) {
      switch ((1106 * 1107 & 1) != 0 ? 198427398 : 1258763366) {
         case 198427398:
            throw null;
         case 1258763366:
            Material var3 = Material.matchMaterial(var1.getString(_str_84bcc3(10, 1696075356), _str_84bcc3(11, -2023772576)));
            switch (var3 == null ? 1716657097 : -2075811015) {
               case 1716657097:
                  var3 = Material.PAPER;
               case -2075811015:
                  ItemStack var4 = new ItemStack(var3);
                  ItemMeta var5 = var4.getItemMeta();
                  switch (var1.contains(_str_84bcc3(12, 564440356)) ? 926106895 : 1021007651) {
                     case 926106895:
                        var5.displayName(_jvm_bridge_265(this, _jvm_bridge_264(var1.getString(_str_84bcc3(12, 564440356)), var2)));
                     case 1021007651:
                        List var10000_1 = switch (var1.isList(_str_84bcc3(13, 1139586620)) ? -257647419 : 1292831330) {
                           case -257647419 -> {
                              yield var1.getStringList(_str_84bcc3(13, 1139586620));
                              switch (-1876453251) {
                                 case -1876453251:
                                 default:
                                    throw null;
                              }
                           }
                           case 1292831330 -> {
                              switch (var1.contains(_str_84bcc3(13, 1139586620)) ? -1677581395 : 1880865879) {
                                 case -1677581395:
                                    yield List.of(var1.getString(_str_84bcc3(13, 1139586620)));
                                    switch (1471488671) {
                                       case 1471488671:
                                       default:
                                          throw null;
                                    }
                                 case 1880865879:
                                    yield List.of();
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };

                        Object var6 = var10000;
                        _jvm_bridge_266(this, var5, (List)var6, var2);
                        switch (var1.contains(_str_84bcc3(14, -332061792)) ? 1198115895 : 1087028164) {
                           case 1198115895:
                              _jvm_bridge_267(this, var5, (float)var1.getDouble(_str_84bcc3(14, -332061792)));
                           case 1087028164:
                              switch (var5 instanceof LeatherArmorMeta ? 1951537924 : 291683018) {
                                 case 1951537924:
                                    LeatherArmorMeta var7 = (LeatherArmorMeta)var5;
                                    switch (var1.contains(_str_84bcc3(15, 243159417)) ? -1631992311 : 253038389) {
                                       case -1631992311:
                                          var7.setColor(
                                             Color.fromRGB(
                                                Integer.parseInt(
                                                   var1.getString(_str_84bcc3(15, 243159417)).replace(_str_84bcc3(16, -1471479270), ""),
                                                   -1375300198 ^ -1375300214
                                                )
                                             )
                                          );
                                       case 253038389:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 291683018:
                                    var5.addItemFlags(ItemFlag.values());
                                    var4.setItemMeta(var5);
                                    return var4;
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
   }

   private void _native_api_148(ItemMeta var1, List<String> var2, Map<String, String> var3) {
      switch ((6152 * 6153 & 1) != 0 ? -618603344 : 295175425) {
         case -618603344:
            throw null;
         case 295175425:
            switch (!var2.isEmpty() ? 177322280 : -1361772493) {
               case -1361772493:
                  return;
               case 177322280:
                  ArrayList var4 = new ArrayList();
                  Iterator var5 = var2.iterator();

                  while (true) {
                     switch (var5.hasNext() ? 457968356 : -1804030852) {
                        case -1804030852:
                           var1.lore(var4);
                           return;
                        case 457968356:
                           String var6 = (String)var5.next();
                           String var7 = _jvm_bridge_268(var6, var3);
                           label77:
                           switch (var7.isEmpty() ? 1570122863 : 1085865796) {
                              case 1570122863:
                                 switch (var6.isEmpty() ? 405628187 : -1078318583) {
                                    case -1078318583:
                                       break label77;
                                    case 405628187:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 1085865796:
                                 String[] var8 = var7.split(
                                    new String(new char[]{(char)(6312 ^ 6306)}), (204062959 ^ -204062960) + ((204062959 & -204062960) << 1)
                                 );
                                 int var9 = var8.length;
                                 int var10 = -135603245 + 135603245;

                                 while (true) {
                                    switch (var10 < var9 ? 686660545 : 1401633396) {
                                       case 686660545:
                                          String var11 = var8[var10];
                                          var4.add(_jvm_bridge_269(this, var11));
                                          var10++;
                                          switch (787318072) {
                                             case 787318072:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case 1401633396:
                                          break label77;
                                       default:
                                          throw null;
                                    }
                                 }
                              default:
                                 throw null;
                           }

                           switch (-1066454290) {
                              case -1066454290:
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

   private void _native_api_149(ItemMeta var1, float var2) {
      switch ((7614 * 7615 & 1) != 0 ? 1952086799 : -984941283) {
         case -984941283:
            CustomModelDataComponent var3 = var1.getCustomModelDataComponent();
            var3.setFloats(List.of(var2));
            var1.setCustomModelDataComponent(var3);
            return;
         case 1952086799:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_150(String var1, Map<String, String> var2) {
      switch ((6570 * 6571 & 1) != 0 ? 1825171824 : -945918130) {
         case -945918130:
            return _jvm_bridge_270(this, this.fun.menuCfg.getConfigurationSection(var1), var2);
         case 1825171824:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_151(String var1, ConfigurationSection var2, Map<String, String> var3) {
      switch ((1136 * 1137 & 1) != 0 ? -816163010 : -1372242219) {
         case -1372242219:
            ItemStack var4 = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta var5 = (SkullMeta)var4.getItemMeta();
            var5.setOwningPlayer(Bukkit.getOfflinePlayer(var1));
            var5.displayName(
               _jvm_bridge_272(
                  this,
                  _jvm_bridge_271(
                     var2.getString(new String(new char[]{(char)(12906 ^ 12804), (char)(10246 ^ 10343), (char)('갂' ^ '걯'), (char)('飤' ^ '颁')})), var3
                  )
               )
            );

            List var6 = switch (var2.isList(
                  new String(new char[]{(char)(26261 ^ 26361), (char)('\ue9f5' ^ '\ue99a'), (char)('촑' ^ '쵣'), (char)(21551 ^ 21578)})
               )
               ? 474920232
               : 1967250303) {
               case 474920232 -> {
                  yield var2.getStringList(new String(new char[]{(char)('뇪' ^ '놆'), (char)(5620 ^ 5531), (char)(16867 ^ 16785), (char)(19723 ^ 19822)}));
                  switch (-195803236) {
                     case -195803236:
                     default:
                        throw null;
                  }
               }
               case 1967250303 -> List.of();
               default -> throw null;
            };
            _jvm_bridge_273(this, var5, var6, var3);
            switch (var2.contains(new String(new char[]{(char)('贜' ^ '赿'), (char)('蟳' ^ '螞'), (char)(4140 ^ 4168)})) ? -905535784 : -1667732104) {
               case -905535784:
                  _jvm_bridge_274(
                     this, var5, (float)var2.getDouble(new String(new char[]{(char)(19059 ^ 18960), (char)(23936 ^ 24045), (char)(24501 ^ 24529)}))
                  );
               case -1667732104:
                  var5.addItemFlags(ItemFlag.values());
                  var4.setItemMeta(var5);
                  return var4;
               default:
                  throw null;
            }
         case -816163010:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_152(Component var1, int var2, Player var3) {
      switch ((6356 * 6357 & 1) != 0 ? 35745549 : 1214615100) {
         case 35745549:
            throw null;
         case 1214615100:
            Menu var4 = _jvm_bridge_275(this.plugin).createMenu(var1, var2);
            var4.setData(
               new String(
                  new char[]{
                     (char)(9575 ^ 9491),
                     (char)('쬚' ^ '쭲'),
                     (char)('謝' ^ '譸'),
                     (char)('쳮' ^ '첃'),
                     (char)('\uefaf' ^ '\uefca'),
                     (char)(14442 ^ 14407),
                     (char)(4734 ^ 4616),
                     (char)(31524 ^ 31565),
                     (char)('艊' ^ '舯'),
                     (char)(7078 ^ 7121),
                     (char)(6192 ^ 6229),
                     (char)('궷' ^ '귅')
                  }
               ),
               var3
            );
            var4.removeOnClose((((262547591 ^ -262547590) + ((262547591 & -262547590) << 1)) != 0));
            var4.onClick(_jvm_bridge_276());
            return var4;
         default:
            throw null;
      }
   }

   private void _native_api_153(Menu var1, int var2, ItemStack var3, Consumer<InventoryClickEvent> var4) {
      switch ((1460 * 1461 & 1) != 0 ? -647263082 : -794768063) {
         case -794768063:
            Player var5 = (Player)var1.getData(
               new String(
                  new char[]{
                     (char)('뎌' ^ '돸'),
                     (char)(20629 ^ 20733),
                     (char)(24316 ^ 24217),
                     (char)(31058 ^ 31039),
                     (char)(19619 ^ 19654),
                     (char)(12823 ^ 12858),
                     (char)('\uec45' ^ '\uec33'),
                     (char)(19508 ^ 19549),
                     (char)(31986 ^ 31895),
                     (char)('钉' ^ '链'),
                     (char)('鶚' ^ '鷿'),
                     (char)(29329 ^ 29411)
                  }
               ),
               (Player)null
            );
            switch (var5 != null ? -1728636175 : 227266873) {
               case -1728636175:
                  switch (var3.hasItemMeta() ? -1490196473 : 795303941) {
                     case -1490196473:
                        ItemMeta var6 = var3.getItemMeta();
                        label83:
                        switch (var6.hasDisplayName() ? -1411158365 : 874849606) {
                           case -1411158365:
                              var6.displayName(
                                 _jvm_bridge_277(var5, var6.displayName())
                                    .decoration(TextDecoration.ITALIC, (((221706292 ^ -221706292) + ((221706292 & -221706292) << 1)) != 0))
                              );
                           case 874849606:
                              switch (var6.hasLore() ? 483691375 : 763224623) {
                                 case 483691375:
                                    ArrayList var7 = new ArrayList();
                                    Iterator var8 = var6.lore().iterator();

                                    label77:
                                    while (true) {
                                       switch (var8.hasNext() ? -1881785757 : 1173536744) {
                                          case -1881785757:
                                             Component var9 = (Component)var8.next();
                                             var7.add(_jvm_bridge_278(var5, var9).decoration(TextDecoration.ITALIC, ((-188370361 + 188370361) != 0)));
                                             switch (-1323808232) {
                                                case -1323808232:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 1173536744:
                                             var6.lore(var7);
                                             break label77;
                                          default:
                                             throw null;
                                       }
                                    }
                                 case 763224623:
                                    var3.setItemMeta(var6);
                                    break label83;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 795303941:
                        break;
                     default:
                        throw null;
                  }
               case 227266873:
                  break;
               default:
                  throw null;
            }
            MenuItem var10 = _jvm_bridge_279(this.plugin).createItem(var3, switch (var4 == null ? 457956644 : -652808263) {
               case -652808263 -> var4;
               case 457956644 -> {
                  yield _jvm_bridge_280();
                  switch (1540422520) {
                     case 1540422520:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
            var10.clickSound(null);
            var1.setItem(var2, var10);
            return;
         case -647263082:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_154(Menu var1, int var2, Player var3, Runnable var4) {
      switch ((5180 * 5181 & 1) != 0 ? 2004808453 : -1660785801) {
         case -1660785801:
            _jvm_bridge_283(
               this,
               var1,
               var2,
               _jvm_bridge_281(
                  this,
                  new String(
                     new char[]{
                        (char)('陡' ^ '阂'),
                        (char)('\ue1d5' ^ '\ue1ba'),
                        (char)(19833 ^ 19732),
                        (char)('齲' ^ '鼟'),
                        (char)(30861 ^ 30946),
                        (char)('\ue27f' ^ '\ue211'),
                        (char)(29426 ^ 29404),
                        (char)(23381 ^ 23351),
                        (char)('ꢴ' ^ '꣕'),
                        (char)('ퟝ' ^ 'ힾ'),
                        (char)('캼' ^ '컗')
                     }
                  ),
                  Map.of()
               ),
               _jvm_bridge_282(var4, var3)
            );
            var1.getItem(var2).clickSound(Sound.UI_BUTTON_CLICK);
            return;
         case 2004808453:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_155(Player var1, Clan var2) {
      switch ((7741 * 7742 & 1) != 0 ? -697684910 : -1148074639) {
         case -1148074639:
            return ((switch (var2 != null ? -662867607 : -7685041) {
               case -662867607 -> {
                  switch (var2.getOwner().equalsIgnoreCase(var1.getName()) ? -1572299487 : 705718160) {
                     case -1572299487:
                        yield -107196614 ^ -107196613;
                        switch (1284826763) {
                           case 1284826763:
                           default:
                              throw null;
                        }
                     case 705718160:
                        break;
                     default:
                        throw null;
                  }
               }
               case -7685041 -> 1799874406 ^ 1799874406;
               default -> throw null;
            }) != 0);
         case -697684910:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_156(int var1, int var2) {
      switch ((7434 * 7435 & 1) != 0 ? -1474125689 : -1792611356) {
         case -1792611356:
            int var3 = this.fun
               .cfg
               .getInt(
                  new String(
                     new char[]{
                        (char)(24696 ^ 24596),
                        (char)(20406 ^ 20435),
                        (char)(19459 ^ 19573),
                        (char)('레' ^ '롭'),
                        (char)(16184 ^ 16212),
                        (char)(32246 ^ 32133),
                        (char)('\udc4e' ^ '\udc60'),
                        (char)('陽' ^ '队'),
                        (char)('葕' ^ '萴'),
                        (char)(5581 ^ 5567),
                        (char)(22712 ^ 22677),
                        (char)(5832 ^ 5796),
                        (char)('깊' ^ '긯'),
                        (char)('麝' ^ '黳'),
                        (char)(23809 ^ 23910),
                        (char)(25513 ^ 25565),
                        (char)(27351 ^ 27327)
                     }
                  )
               );
            String var4 = this.fun
               .cfg
               .getString(
                  new String(
                     new char[]{
                        (char)(25382 ^ 25418),
                        (char)('꺑' ^ '껴'),
                        (char)(22674 ^ 22756),
                        (char)('诟' ^ '论'),
                        (char)(27585 ^ 27565),
                        (char)(7932 ^ 7823),
                        (char)(19373 ^ 19331),
                        (char)(13170 ^ 13072),
                        (char)('餭' ^ '饌'),
                        (char)(18690 ^ 18800),
                        (char)('걆' ^ '걫'),
                        (char)(10469 ^ 10374),
                        (char)('튀' ^ '틨'),
                        (char)('ꔋ' ^ 'ꕪ'),
                        (char)(25106 ^ 25184)
                     }
                  )
               );

            int var5 = switch (var2 <= 0 ? 910663214 : -453516946) {
               case -453516946 -> (int)Math.min((double)var3, Math.floor((double)var3 * (double)var1 / (double)var2));
               case 910663214 -> {
                  yield var3;
                  switch (26783227) {
                     case 26783227:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };

            String var11 = this.fun.cfg.getString(_str_84bcc3(17, -896346788));
            String var10001 = var4.repeat(var5);
            String var10002 = this.fun.cfg.getString(_str_84bcc3(18, 1423665624));
            String var10003 = var4.repeat(var3 - var5);
            String var10 = this.fun
               .cfg
               .getString(_str_84bcc3(19, -182151117), "")
               .replace(
                  _str_84bcc3(20, 392751145),
                  String.valueOf(
                     switch (var2 <= 0 ? 1585329398 : -2094998896) {
                        case -2094998896 -> Math.min(
                        4196870708098769495L ^ 4196870708098769459L, Math.max(0L, (-4491153910125888448L ^ -4491153910125888476L) * (long)var1 / (long)var2)
                     );
                        case 1585329398 -> {
                           yield 3808636375490533092L ^ 3808636375490532992L;
                           switch (113461008) {
                              case 113461008:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     }
                  )
               );
            String var9 = var10003;
            String var8 = var10002;
            String var7 = var10001;
            String var6 = var11;
            return var6 + var7 + var8 + var9 + var10;
         case -1474125689:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_157(Player var1, Clan var2, boolean var3) {
      switch ((3456 * 3457 & 1) != 0 ? 15512221 : -527937886) {
         case -527937886:
            label176: {
               ClanSetting var4 = var2.getSetting();
               ClanSetting var5 = _jvm_bridge_284(this.fun, var4);
               int var6 = var2.getExp() - _jvm_bridge_285(var4);

               int var7 = switch (var5 == null ? 231569654 : -1724341018) {
                  case -1724341018 -> _jvm_bridge_286(var5) - _jvm_bridge_287(var4);
                  case 231569654 -> {
                     yield var6;
                     switch (-1000274587) {
                        case -1000274587:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
               HashMap var8 = new HashMap();
               var8.put(_str_84bcc3(21, -1313737541), String.valueOf(_jvm_bridge_288(var4)));
               var8.put(_str_84bcc3(22, -738596672), _jvm_bridge_289(this, var6, var7));
               var8.put(_str_84bcc3(23, 2110203745), _jvm_bridge_290(this.fun, (long)var6));
               var8.put(_str_84bcc3(24, -1643190888), _jvm_bridge_291(this.fun, (long)var7));
               var8.put(_str_84bcc3(25, 945247272), _jvm_bridge_292(this.fun, var2.getBalance()));
               var8.put(_str_84bcc3(26, 1520447468), _jvm_bridge_293(this.fun, var2.getBalanceLimit()));
               var8.put(_str_84bcc3(27, -454753343), _jvm_bridge_294(this.fun, var2.getName()));
               var8.put(_str_84bcc3(28, 86856922), var2.getOwner());
               var8.put(_str_84bcc3(29, -1485427036), String.valueOf(var2.getMembers().size()));
               var8.put(_str_84bcc3(30, -1044463425), String.valueOf(_jvm_bridge_295(var4)));
               String var10001;
               FileConfiguration var10002;

               var10001 = _str_84bcc3(31, 1670017395);
               var10002 = this.fun.menuCfg;
            }
         case 15512221:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_158(Menu var1, String var2, Map<String, String> var3, Consumer<InventoryClickEvent> var4) {
      switch ((3964 * 3965 & 1) != 0 ? -1101970464 : -18500831) {
         case -1101970464:
            throw null;
         case -18500831:
            ConfigurationSection var5 = this.fun.menuCfg.getConfigurationSection(var2);
            _jvm_bridge_329(
               this,
               var1,
               var5.getInt(new String(new char[]{(char)(6443 ^ 6488), (char)('鄺' ^ '酖'), (char)(15316 ^ 15291), (char)(16030 ^ 16106)})),
               _jvm_bridge_328(this, var5, var3),
               var4
            );
            switch (var4 != null ? -1243333609 : -1720620837) {
               case -1243333609:
                  switch (Set.of(
                           new String(
                              new char[]{
                                 (char)(23301 ^ 23400),
                                 (char)('钅' ^ '铤'),
                                 (char)('ꫨ' ^ 'ꪁ'),
                                 (char)('調' ^ '諑'),
                                 (char)('뜳' ^ '뜝'),
                                 (char)(31986 ^ 31903),
                                 (char)(30399 ^ 30426),
                                 (char)('죶' ^ '좛'),
                                 (char)('띑' ^ '뜳'),
                                 (char)(25119 ^ 25210),
                                 (char)(6651 ^ 6537),
                                 (char)('궠' ^ '귓')
                              }
                           ),
                           new String(
                              new char[]{
                                 (char)(22345 ^ 22308),
                                 (char)(20792 ^ 20825),
                                 (char)(6167 ^ 6270),
                                 (char)('霫' ^ '靅'),
                                 (char)('뷻' ^ '뷕'),
                                 (char)('뵢' ^ '봎'),
                                 (char)('Ꝉ' ^ 'ꜭ'),
                                 (char)(30296 ^ 30254),
                                 (char)(17980 ^ 18009),
                                 (char)(21731 ^ 21647),
                                 (char)('\uef68' ^ '\uef1b')
                              }
                           ),
                           new String(
                              new char[]{
                                 (char)('캱' ^ '컜'),
                                 (char)(28636 ^ 28605),
                                 (char)(25012 ^ 25053),
                                 (char)('묾' ^ '뭐'),
                                 (char)(17172 ^ 17210),
                                 (char)('蹕' ^ '踡'),
                                 (char)('鵞' ^ '鴱'),
                                 (char)('蓫' ^ '蒛')
                              }
                           ),
                           _str_84bcc3(47, 1192429156),
                           _str_84bcc3(48, -514091736),
                           _str_84bcc3(49, 61141102)
                        )
                        .contains(var2)
                     ? -366997366
                     : -632745751) {
                     case -632745751:
                        break;
                     case -366997366:
                        var1.getItem(var5.getInt(_str_84bcc3(53, -1975383130))).clickSound(Sound.UI_BUTTON_CLICK);
                        break;
                     default:
                        throw null;
                  }
               case -1720620837:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Menu _native_api_159(Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((5611 * 5612 & 1) != 0 ? -1780011592 : 742809560) {
         case -1780011592:
            throw null;
         case 742809560:
            Menu var5 = _jvm_bridge_331(
               this, _jvm_bridge_330(this, _str_84bcc3(55, -1227409716), var1), (107619908 ^ -107619854) + ((107619908 & -107619854) << 1), var1
            );
            List var6 = _jvm_bridge_332(this.fun);
            List var7 = this.fun.cfg.getIntegerList(_str_84bcc3(56, -685828578));
            List var8 = this.fun.cfg.getStringList(_str_84bcc3(57, 1902683515));
            ConfigurationSection var9 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(58, -1817381101));
            int var10 = 1630737950 ^ 1630737950;

            while (true) {
               switch (var10 < Math.min(var6.size(), var7.size()) ? 1731425577 : 541807583) {
                  case 541807583:
                     switch (var2 != null ? 1937188156 : -1683272725) {
                        case 1937188156:
                           switch (_jvm_bridge_346(this, var1, var2) ? 1363705302 : -1721114988) {
                              case -1721114988:
                                 break;
                              case 1363705302:
                                 ConfigurationSection var18 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(60, 1581133602));
                                 boolean var19 = _jvm_bridge_347(this.fun.store, var2.getOwner());
                                 ItemStack var20 = _jvm_bridge_348(this, var18, Map.of());
                                 ItemMeta var21 = var20.getItemMeta();

                                 _jvm_bridge_349(this, var21, var18.getStringList(switch (var19 ? -18781766 : -731055995) {
                                    case -731055995 -> _str_84bcc3(62, 441634581);
                                    case -18781766 -> {
                                       yield _str_84bcc3(61, -133811906);
                                       switch (1920003816) {
                                          case 1920003816:
                                          default:
                                             throw null;
                                       }
                                    }
                                    default -> throw null;
                                 }), Map.of());
                                 var20.setItemMeta(var21);
                                 _jvm_bridge_351(this, var5, var18.getInt(_str_84bcc3(53, -1975383130)), var20, _jvm_bridge_350(this, var1, var2, var3, var4));
                                 break;
                              default:
                                 throw null;
                           }
                        case -1683272725:
                           _jvm_bridge_352(this, var5, this.fun.menuCfg.getInt(_str_84bcc3(63, -1533327781)), var1, var4);
                           return var5;
                        default:
                           throw null;
                     }
                  case 1731425577:
                     Fun.TopRow var11 = (Fun.TopRow)var6.get(var10);
                     HashMap var12 = new HashMap();
                     var12.put(_str_84bcc3(37, -1791359035), String.valueOf(var10 + (194202466 ^ -194202465) + ((194202466 & -194202465) << 1)));
                     var12.put(_str_84bcc3(27, -454753343), _jvm_bridge_334(this.fun, _jvm_bridge_333(var11)));
                     var12.put(_str_84bcc3(28, 86856922), _jvm_bridge_335(var11));
                     var12.put(_str_84bcc3(21, -1313737541), String.valueOf(_jvm_bridge_338(_jvm_bridge_337(this.fun, _jvm_bridge_336(var11)))));
                     var12.put(_str_84bcc3(25, 945247272), _jvm_bridge_340(this.fun, _jvm_bridge_339(var11)));
                     var12.put(_str_84bcc3(29, -1485427036), String.valueOf(_jvm_bridge_341(var11)));

                     String var10001 = _str_84bcc3(15, 243159417);
                     String var10002 = switch (var8.isEmpty() ? -1018182535 : -1374660955) {
                        case -1374660955 -> (String)var8.get(Math.min(var10, var8.size() - (-3834363 + 3834364)));
                        case -1018182535 -> {
                           yield "";
                           switch (1604213092) {
                              case 1604213092:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     var12.put(var10001, var10002);

                     ItemStack var13_1 = switch (var10 >= (-1383012412 ^ -1383012409) ? -1787786044 : 193299292) {
                        case -1787786044 -> {
                           yield _jvm_bridge_343(this, _jvm_bridge_342(var11), var9, var12);
                           switch (-7725137) {
                              case -7725137:
                              default:
                                 throw null;
                           }
                        }
                        case 193299292 -> {
                           MemoryConfiguration var14 = new MemoryConfiguration();
                           Iterator var15 = var9.getKeys(((-223791780 + 223791780) != 0)).iterator();

                           while (true) {
                              switch (var15.hasNext() ? 804335423 : -1763629194) {
                                 case -1763629194:
                                    String var22 = _str_84bcc3(14, -332061792);
                                    int var17 = var10 + (338276402 ^ 338276403);
                                    var14.set(var22, this.fun.menuCfg.getInt(_str_84bcc3(59, 1039498594) + var17));
                                    yield _jvm_bridge_344(this, var14, var12);
                                 case 804335423:
                                    String var16 = (String)var15.next();
                                    var14.set(var16, var9.get(var16));
                                    switch (-1377540694) {
                                       case -1377540694:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                        }
                        default -> throw null;
                     };

                     var13.setAmount(var10 + (1868901416 ^ 1868901417));
                     _jvm_bridge_345(this, var5, (Integer)var7.get(var10), (ItemStack)var13, null);
                     var10++;
                     switch (834058899) {
                        case 834058899:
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

   private Menu _native_api_160(Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((4521 * 4522 & 1) != 0 ? -413276732 : -2133193103) {
         case -2133193103:
            Menu var5 = _jvm_bridge_354(
               this, _jvm_bridge_353(this, _str_84bcc3(29, -1485427036), var1), (134601214 ^ -134601160) + ((134601214 & -134601160) << 1), var1
            );
            List var6 = this.fun.cfg.getIntegerList(_str_84bcc3(64, -958105316));
            ConfigurationSection var7 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(65, 1730758774));
            int var8 = (218272492 ^ -218272492) + ((218272492 & -218272492) << 1);
            Runnable var9 = _jvm_bridge_355(this, var1, var2, var3, var4);
            Iterator var10 = var2.getMembers().iterator();

            while (true) {
               switch (var10.hasNext() ? 1892123262 : -2019824708) {
                  case 1892123262:
                     String var11 = (String)var10.next();
                     label64:
                     switch (var8 >= var6.size() ? 664178975 : -1481773751) {
                        case -1481773751:
                           boolean var12 = var11.equalsIgnoreCase(var2.getOwner());
                           HashMap var13 = new HashMap();
                           var13.put(_str_84bcc3(66, -2123259391), var11);

                           String var10001 = _str_84bcc3(67, 599361673);
                           FileConfiguration var10002 = this.fun.menuCfg;
                           String var10003 = switch (var12 ? -650769830 : -495077066) {
                              case -650769830 -> {
                                 yield _str_84bcc3(68, 1300371830);
                                 switch (364989533) {
                                    case 364989533:
                                    default:
                                       throw null;
                                 }
                              }
                              case -495077066 -> _str_84bcc3(69, -271634246);
                              default -> throw null;
                           };

                           var13.put(var10001, var10002.getString(var10003));

                           String var15 = _str_84bcc3(70, 135724305);
                           String var16 = switch (var12 ? -723250145 : 464687657) {
                              case -723250145 -> {
                                 yield this.fun.menuCfg.getString(_str_84bcc3(71, -1436541530));
                                 switch (1714120833) {
                                    case 1714120833:
                                    default:
                                       throw null;
                                 }
                              }
                              case 464687657 -> "";
                              default -> throw null;
                           };

                           var13.put(var15, var16);
                           ItemStack var14 = _jvm_bridge_356(this, var11, var7, var13);
                           _jvm_bridge_358(this, var5, (Integer)var6.get(var8++), var14, _jvm_bridge_357(this, var1, var2, var3, var11, var9));
                           var5.getItem((Integer)var6.get(var8 - (1692929074 ^ 1692929075))).clickSound(Sound.UI_BUTTON_CLICK);
                           switch (-682851279) {
                              case -682851279:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 664178975:
                           switch (-230669581) {
                              case -230669581:
                                 break label64;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case -2019824708:
                     _jvm_bridge_359(this, var5, this.fun.menuCfg.getInt(_str_84bcc3(72, 883451071)), var1, var4);
                     return var5;
                  default:
                     throw null;
               }
            }
         case -413276732:
            throw null;
         default:
            throw null;
      }
   }

   private Permissible _native_api_161(String var1, Clan var2) {
      if ((518 * 519 & 1) != 0) {
         throw null;
      } else if (var1.equalsIgnoreCase(var2.getOwner())) {
         return _jvm_bridge_360();
      } else {
         ClanPlayer var3 = _jvm_bridge_361(this.plugin).getPlayer(var1);
         if (var3 != null) {
            return var3;
         } else {
            try {
               return (Permissible)_jvm_bridge_362(this.plugin).withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_363(var1)).toCompletableFuture().join();
            } catch (Exception var5) {
               return _jvm_bridge_364();
            }
         }
      }
   }

   private static Permissible _native_api_162() {
      switch ((7198 * 7199 & 1) != 0 ? -1840784862 : 323595270) {
         case -1840784862:
            throw null;
         case 323595270:
            return new Permissible() {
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
               private static String[] _c_acc12c;
               private static byte[][] _b_8df0a6;

               public Collection<String> getAvailableClanHomes() {
                  return this._native_api_7();
               }

               public boolean hasPermission(ClanPermission var1) {
                  return this._native_api_8(var1);
               }

               private static void _sec_791961() {
               }

               static {
                  _native_clinit_9();
               }

               private static String _str_87dac1(int var0, int var1) {
                  String var2 = _c_acc12c[var0];
                  switch (var2 != null ? -337399495 : -1936357719) {
                     case -1936357719:
                        byte[] var3 = _b_8df0a6[var0];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           107,
                           -82,
                           -1,
                           -54,
                           -53,
                           -38,
                           88,
                           -109,
                           -79,
                           127,
                           -46,
                           87,
                           -30,
                           -93,
                           -49,
                           118,
                           36,
                           103,
                           86,
                           7,
                           59,
                           98,
                           -16,
                           -33,
                           -105,
                           -122,
                           44,
                           16,
                           15,
                           -119,
                           -83,
                           79
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 2069506402 : -1907676702) {
                              case -1907676702:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_acc12c[var0] = var7;
                                 return var7;
                              case 2069506402:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (218518846) {
                                    case 218518846:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -337399495:
                        return var2;
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_8df0a6[0] = new byte[]{-21, -59, -111, -1, 8, -92, 61, -86, 126, 79, -79, 99, 56, -39};
                  _b_8df0a6[1] = new byte[]{94, -75, -76, 109, -26, -59, 71, 52, -124, 113, -120, -2, -53, -80, -124, -63, 95, 123, 8, -96, 12, 109, -67, 116};
                  _b_8df0a6[2] = new byte[]{0, 29, -21, -45, -29, 123, 90, -120, -121};
                  _b_8df0a6[3] = new byte[]{44, 94, 53, 37, -61, 39, -111};
                  _b_8df0a6[4] = new byte[]{-8, -123, 74, -125, 76};
                  _b_8df0a6[5] = new byte[]{-21, -102, -106, -27, 75, -17};
               }

               private Collection<String> _native_api_7() {
                  switch ((1823 * 1824 & 1) != 0 ? 1353893704 : 1181192598) {
                     case 1181192598:
                        return List.of();
                     case 1353893704:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private boolean _native_api_8(ClanPermission var1) {
                  switch ((5048 * 5049 & 1) != 0 ? -1743558452 : 1627567279) {
                     case -1743558452:
                        throw null;
                     case 1627567279:
                        return (((161774277 ^ -161774276) + ((161774277 & -161774276) << 1)) != 0);
                     default:
                        throw null;
                  }
               }

               private static void _native_clinit_9() {
                  _c_acc12c = new String[6];
                  _b_8df0a6 = new byte[6][];
                  _str_chunk_0();
                  _sec_791961();
               }
            };
         default:
            throw null;
      }
   }

   private static Permissible _native_api_163() {
      switch ((21 * 22 & 1) != 0 ? -1248488174 : -776789694) {
         case -1248488174:
            throw null;
         case -776789694:
            return new Permissible() {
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
               private static String[] _c_8d3962;
               private static byte[][] _b_6d7d6;

               public Collection<String> getAvailableClanHomes() {
                  return this._native_api_7();
               }

               public boolean hasPermission(ClanPermission var1) {
                  return this._native_api_8(var1);
               }

               private static void _sec_3e9b35() {
               }

               static {
                  _native_clinit_9();
               }

               private static String _str_5a44dc(int var0, int var1) {
                  String var2 = _c_8d3962[var0];
                  switch (var2 != null ? -582665262 : -1002398116) {
                     case -1002398116:
                        byte[] var3 = _b_6d7d6[var0];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           -72,
                           -83,
                           -29,
                           97,
                           -57,
                           -76,
                           95,
                           -9,
                           -33,
                           64,
                           5,
                           -28,
                           121,
                           3,
                           127,
                           92,
                           62,
                           110,
                           77,
                           82,
                           -85,
                           20,
                           -36,
                           -87,
                           7,
                           124,
                           79,
                           18,
                           82,
                           68,
                           89,
                           -11
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? -1406774773 : 1792376973) {
                              case -1406774773:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (737089834) {
                                    case 737089834:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1792376973:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_8d3962[var0] = var7;
                                 return var7;
                              default:
                                 throw null;
                           }
                        }
                     case -582665262:
                        return var2;
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_6d7d6[0] = new byte[]{90, -90, 63, 71, 102, -86, -120, -35, 114, 16, -44, -61, -63, 25};
                  _b_6d7d6[1] = new byte[]{94, -96, 25, -43, 57, -67, -15, 67, 57, 88, -18, 94, -125, 6, -123, -8, -106, 100, -94, -26, 79, 13, 32, 17};
                  _b_6d7d6[2] = new byte[]{27, -22, 68, 107, 39, -31, -18, -1, 33};
                  _b_6d7d6[3] = new byte[]{98, 88, -102, -99, 82, 76, 37};
                  _b_6d7d6[4] = new byte[]{-16, 3, -25, 59, -101};
                  _b_6d7d6[5] = new byte[]{101, -2, 39, 93, 26, -26};
               }

               private Collection<String> _native_api_7() {
                  switch ((1318 * 1319 & 1) != 0 ? -428943659 : -1324825963) {
                     case -1324825963:
                        return List.of();
                     case -428943659:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private boolean _native_api_8(ClanPermission var1) {
                  switch ((1914 * 1915 & 1) != 0 ? 1814852848 : -442862270) {
                     case -442862270:
                        return ((-156384707 + 156384707) != 0);
                     case 1814852848:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static void _native_clinit_9() {
                  _c_8d3962 = new String[6];
                  _b_6d7d6 = new byte[6][];
                  _str_chunk_0();
                  _sec_3e9b35();
               }
            };
         default:
            throw null;
      }
   }

   private Menu _native_api_164(Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      if ((5775 * 5776 & 1) != 0) {
         throw null;
      } else {
         Menu var6 = _jvm_bridge_366(
            this,
            _jvm_bridge_365(this, _str_84bcc3(73, 1458325631), var1, var4.length(), Map.of(_str_84bcc3(12, 564440356), var4)),
            -239485939 ^ -239485893,
            var1
         );
         boolean var7 = var4.equalsIgnoreCase(var2.getOwner());
         FunStore.Stats var8 = _jvm_bridge_367(this.fun.store, var4);
         Permissible var9 = _jvm_bridge_368(this, var4, var2);
         ConfigurationSection var10 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(74, -147492044));
         StringBuilder var11 = new StringBuilder();
         ConfigurationSection var12 = var10.getConfigurationSection(_str_84bcc3(75, 293456645));
         Iterator var13 = var12.getKeys((((21738877 ^ -21738877) + ((21738877 & -21738877) << 1)) != 0)).iterator();

         while (true) {
            String var14;
            ClanPermission var15;
            while (true) {
               if (!var13.hasNext()) {
                  HashMap var22 = new HashMap();
                  var22.put(_str_84bcc3(66, -2123259391), var4);
                  var22.put(_str_84bcc3(67, 599361673), this.fun.menuCfg.getString(var7 ? _str_84bcc3(68, 1300371830) : _str_84bcc3(69, -271634246)));
                  var22.put(_str_84bcc3(79, -1742474373), _jvm_bridge_373(this.fun, var8.playSec));
                  var22.put(_str_84bcc3(80, 980150536), String.valueOf(var8.kills));
                  var22.put(_str_84bcc3(81, 1152412644), String.valueOf(var8.deaths));
                  var22.put(_str_84bcc3(82, -419849162), _jvm_bridge_374(this.fun, var8.invested));
                  var22.put(_str_84bcc3(83, 12707097), _jvm_bridge_375(this.fun, var8.withdrawn));
                  var22.put(_str_84bcc3(75, 293456645), var11.toString());
                  _jvm_bridge_377(this, var6, var10.getInt(_str_84bcc3(53, -1975383130)), _jvm_bridge_376(this, var4, var10, var22), null);
                  ConfigurationSection var23 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(84, -1592899196));
                  boolean var24 = _jvm_bridge_378(var2.getSetting());
                  ItemStack var16 = _jvm_bridge_379(this, var23, var22);
                  ItemMeta var17 = var16.getItemMeta();
                  _jvm_bridge_380(this, var17, var23.getStringList(var24 ? _str_84bcc3(51, -835617428) : _str_84bcc3(52, 1752797486)), var22);
                  ClanPlayer var18 = _jvm_bridge_381(this.plugin).getPlayer(var4);
                  if (var17 instanceof LeatherArmorMeta var19) {
                     Color var20 = var18 != null ? var18.getColor() : var2.getColor();
                     if (var20 != null) {
                        var19.setColor(var20);
                     }
                  }

                  var16.setItemMeta(var17);
                  _jvm_bridge_383(this, var6, var23.getInt(_str_84bcc3(53, -1975383130)), var16, _jvm_bridge_382(this, var24, var1, var2, var4, var3, var5));
                  ClanPlayer var25 = _jvm_bridge_384(this.plugin).getPlayer(var1);
                  Runnable var26 = _jvm_bridge_385(this, var1, var2, var3, var4, var5);
                  if (!var7 && (var3 || var25 != null && var25.hasPermission(ClanPermission.TOGGLE_MEMBER_PERMISSION))) {
                     _jvm_bridge_387(this, var6, _str_84bcc3(85, -1017670002), var22, _jvm_bridge_386(this, var1, var2, var3, var4, var26));
                  }

                  if (!var7 && (var3 || var25 != null && var25.hasPermission(ClanPermission.KICK_MEMBERS))) {
                     _jvm_bridge_389(this, var6, _str_84bcc3(86, 1839164017), var22, _jvm_bridge_388(this, var2, var4, var1, var3));
                  }

                  _jvm_bridge_390(this, var6, this.fun.menuCfg.getInt(_str_84bcc3(87, -1880589650)), var1, var5);
                  return var6;
               }

               var14 = (String)var13.next();
               if (!var14.equals(_str_84bcc3(76, -1287266573))) {
                  try {
                     var15 = _jvm_bridge_369(var14);
                     break;
                  } catch (IllegalArgumentException var21) {
                  }
               } else if (var7 || _jvm_bridge_371(this, var4, var2, var14)) {
                  if (var11.length() > 0) {
                     var11.append((char)((212535713 ^ -212535703) + ((212535713 & -212535703) << 1)));
                  }

                  Fun var10001 = this.fun;
                  String var10002 = var10.getString(_str_84bcc3(77, -577611877));
                  Object[] var10003 = new Object[-58102407 + 58102409];
                  var10003[(245493356 ^ -245493356) + ((245493356 & -245493356) << 1)] = _str_84bcc3(78, 2145045267);
                  var10003[-1292212618 ^ -1292212617] = var12.getString(var14);
                  var11.append(_jvm_bridge_372(var10001, var10002, var10003));
               }
            }

            if (var7 || var9.hasPermission(var15)) {
               if (var11.length() > 0) {
                  var11.append((char)(982275796 ^ 982275806));
               }

               Fun var27 = this.fun;
               String var28 = var10.getString(_str_84bcc3(77, -577611877));
               Object[] var29 = new Object[-1121984024 ^ -1121984022];
               var29[-603881671 ^ -603881671] = _str_84bcc3(78, 2145045267);
               var29[(180041125 ^ -180041124) + ((180041125 & -180041124) << 1)] = var12.getString(var14);
               var11.append(_jvm_bridge_370(var27, var28, var29));
            }
         }
      }
   }

   private String _native_api_165(String var1) {
      switch ((2310 * 2311 & 1) != 0 ? -1260200742 : 388743751) {
         case -1260200742:
            throw null;
         case 388743751:
            String var2 = this.fun
               .menuCfg
               .getString(
                  new String(
                        new char[]{
                           (char)(14940 ^ 14897),
                           (char)(12262 ^ 12163),
                           (char)('콕' ^ '켸'),
                           (char)('許' ^ '詓'),
                           (char)('\udc0e' ^ '\udc6b'),
                           (char)(18284 ^ 18206),
                           (char)('\ude01' ^ '\ude2f'),
                           (char)('鰭' ^ '鱅'),
                           (char)('鯇' ^ '鮢'),
                           (char)('뇎' ^ '놯'),
                           (char)('豯' ^ '谋'),
                           (char)('苶' ^ '苘'),
                           (char)(8789 ^ 8743),
                           (char)(6459 ^ 6482),
                           (char)(9657 ^ 9694),
                           (char)('裆' ^ '袮'),
                           (char)(14731 ^ 14847),
                           (char)('잻' ^ '쟈'),
                           (char)('脁' ^ '脯')
                        }
                     )
                     + var1
               );

            return switch (var2 != null ? -532108016 : -1962137269) {
               case -1962137269 -> this.fun
               .menuCfg
               .getString(
                  new String(
                        new char[]{
                           (char)(32185 ^ 32201),
                           (char)(17120 ^ 17029),
                           (char)('\uef03' ^ '\uef71'),
                           (char)(25177 ^ 25140),
                           (char)(6649 ^ 6538),
                           (char)('\uea9a' ^ '\ueab4'),
                           (char)('\ue039' ^ '\ue04b'),
                           (char)(29701 ^ 29804),
                           (char)(23233 ^ 23206),
                           (char)(19398 ^ 19374),
                           (char)('鵿' ^ '鴋'),
                           (char)(9143 ^ 9156),
                           (char)('\ue7b2' ^ '\ue79f'),
                           (char)(16758 ^ 16659),
                           (char)('\udffe' ^ '\udf86'),
                           (char)(19301 ^ 19217),
                           (char)(15315 ^ 15265),
                           (char)(12113 ^ 12080),
                           (char)(11664 ^ 11710)
                        }
                     )
                     + var1,
                  var1
               );
               case -532108016 -> {
                  yield var2;
                  switch (807082547) {
                     case 807082547:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private boolean _native_api_166(String var1, Clan var2, String var3) {
      switch ((6220 * 6221 & 1) != 0 ? 1163185041 : 1004048215) {
         case 1004048215:
            return ((switch (var3.equals(
                  new String(
                     new char[]{
                        (char)(21947 ^ 22007),
                        (char)('ꃖ' ^ 'ꂓ'),
                        (char)('藚' ^ '薌'),
                        (char)('깣' ^ '긦'),
                        (char)('뜤' ^ '띨'),
                        (char)('삺' ^ '샥'),
                        (char)(24881 ^ 24931),
                        (char)(5777 ^ 5844),
                        (char)(31048 ^ 31007),
                        (char)(10626 ^ 10691),
                        (char)('뉧' ^ '눵'),
                        (char)('좜' ^ '죘'),
                        (char)(18537 ^ 18490)
                     }
                  )
               )
               ? -28317893
               : -1087128287) {
               case -1087128287 -> _jvm_bridge_392(this, var1, var2).hasPermission(_jvm_bridge_393(var3));
               case -28317893 -> {
                  String var10000 = new String(new char[]{(char)('\ude4a' ^ '\ude7a')});
                  FunStore var10001 = this.fun.store;
                  String var4 = var1.toLowerCase();
                  switch (!var10000.equals(
                        _jvm_bridge_391(
                           var10001,
                           new String(
                                 new char[]{
                                    (char)(7036 ^ 6924),
                                    (char)('阊' ^ '陯'),
                                    (char)('뉬' ^ '눞'),
                                    (char)('ꑊ' ^ 'ꐧ'),
                                    (char)(26710 ^ 26744),
                                    (char)(10008 ^ 10100),
                                    (char)(17476 ^ 17441),
                                    (char)('컀' ^ '캶'),
                                    (char)(11946 ^ 11983),
                                    (char)(6129 ^ 6045),
                                    (char)('越' ^ '跸'),
                                    (char)('鹬' ^ '鸉'),
                                    (char)('釴' ^ '醃'),
                                    (char)('鷼' ^ '鶝'),
                                    (char)('襗' ^ '褥'),
                                    (char)(28093 ^ 28121),
                                    (char)('贇' ^ '赴'),
                                    (char)('붞' ^ '붰')
                                 }
                              )
                              + var4
                        )
                     )
                     ? -1369
                     : -47441464) {
                     case -47441464:
                        yield -1741538582 ^ -1741538582;
                        switch (-1732720424) {
                           case -1732720424:
                           default:
                              throw null;
                        }
                     case -1369:
                        yield -147522733 + 147522734;
                        switch (830019956) {
                           case 830019956:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1163185041:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_167(String var1, String var2, boolean var3) {
      switch ((8336 * 8337 & 1) != 0 ? -1512989651 : -721309045) {
         case -1512989651:
            throw null;
         case -721309045:
            switch (var2.equals(
                  new String(
                     new char[]{
                        (char)(18960 ^ 19036),
                        (char)(28150 ^ 28083),
                        (char)(30425 ^ 30351),
                        (char)('\ue037' ^ '\ue072'),
                        (char)(22426 ^ 22486),
                        (char)('阦' ^ '陹'),
                        (char)('\ue245' ^ '\ue217'),
                        (char)('鷾' ^ '鶻'),
                        (char)(11845 ^ 11794),
                        (char)('蟂' ^ '螃'),
                        (char)(14976 ^ 15058),
                        (char)(10610 ^ 10550),
                        (char)(8002 ^ 7953)
                     }
                  )
               )
               ? -1834281610
               : 1956208746) {
               case -1834281610:
                  label69: {
                     String var6 = var1.toLowerCase();
                     FunStore var10000;
                     String var10001;

                     var10000 = this.fun.store;
                     var10001 = new String(
                           new char[]{
                              (char)('ꁈ' ^ 'ꀸ'),
                              (char)('섒' ^ '셷'),
                              (char)(22002 ^ 21888),
                              (char)(13925 ^ 13832),
                              (char)(23819 ^ 23845),
                              (char)('\ue1b7' ^ '\ue1db'),
                              (char)('蹖' ^ '踳'),
                              (char)('蕙' ^ '蔯'),
                              (char)(19869 ^ 19960),
                              (char)('깨' ^ '긄'),
                              (char)(5566 ^ 5580),
                              (char)('衇' ^ '蠢'),
                              (char)(22876 ^ 22827),
                              (char)(16361 ^ 16264),
                              (char)('鑯' ^ '鐝'),
                              (char)('튈' ^ '틬'),
                              (char)(29845 ^ 29926),
                              (char)(5669 ^ 5643)
                           }
                        )
                        + var6;
                  }
               case 1956208746:
                  ClanPermission var4 = _jvm_bridge_395(var2);
                  ClanPlayer var5 = _jvm_bridge_396(this.plugin).getPlayer(var1);
                  switch (var5 != null ? -1404109170 : 892676650) {
                     case -1404109170:
                        var5.setPermission(var4, var3);
                        switch (1431239071) {
                           case 1431239071:
                              return;
                           default:
                              throw null;
                        }
                     case 892676650:
                        _jvm_bridge_397(this.plugin).useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_398(var1, var4, var3)).exceptionally(_jvm_bridge_399());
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

   private Menu _native_api_168(Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      switch ((6639 * 6640 & 1) != 0 ? 1421343305 : -277332418) {
         case -277332418:
            int var7 = _jvm_bridge_400().size();
            var5 = Math.max(-41522111 + 41522112, Math.min(var7, var5));
            int var8 = var5;
            Menu var9 = _jvm_bridge_402(this, _jvm_bridge_401(this, _str_84bcc3(90, -725747106) + var5, var1), -286415046 ^ -286415092, var1);
            ConfigurationSection var10 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(91, 1988541271));
            List var11 = var10.getIntegerList(_str_84bcc3(92, -1865226434));
            List var12 = (List)_jvm_bridge_403().get(var5 - (480324771 ^ 480324770));
            int var13 = -132747059 + 132747059;

            while (true) {
               switch (var13 < var12.size() ? -519860653 : -1121668566) {
                  case -519860653:
                     switch (var13 < var11.size() ? -2045612992 : 1992688537) {
                        case -2045612992:
                           String var14 = (String)var12.get(var13);
                           boolean var15 = _jvm_bridge_404(this, var4, var2, var14);

                           String var10000 = _str_84bcc3(12, 564440356);
                           String var10001 = _jvm_bridge_405(this, var14);
                           String var10002 = _str_84bcc3(93, 823861937);
                           String var10004 = switch (var15 ? -1093064335 : -377704655) {
                              case -1093064335 -> {
                                 yield _str_84bcc3(94, 1399036498);
                                 switch (2007337435) {
                                    case 2007337435:
                                    default:
                                       throw null;
                                 }
                              }
                              case -377704655 -> _str_84bcc3(95, -39037377);
                              default -> throw null;
                           };

                           Map var16 = Map.of(var10000, var10001, var10002, var10.getString(var10004));
                           ItemStack var17 = _jvm_bridge_406(this, var10.getConfigurationSection(_str_84bcc3(96, 535868312)), var16);
                           ItemMeta var18 = var17.getItemMeta();

                           String var10003 = switch (var15 ? 622585186 : -1472745912) {
                              case -1472745912 -> _str_84bcc3(98, -637398685);
                              case 622585186 -> {
                                 yield _str_84bcc3(97, -1204210271);
                                 switch (-598228998) {
                                    case -598228998:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           _jvm_bridge_407(this, var18, (float)var10.getInt(var10003));
                           var17.setItemMeta(var18);
                           _jvm_bridge_409(this, var9, (Integer)var11.get(var13), var17, _jvm_bridge_408(this, var1, var3, var4, var14, var2, var8, var6));
                           var13++;
                           switch (995827529) {
                              case 995827529:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1992688537:
                           break;
                        default:
                           throw null;
                     }
                  case -1121668566:
                     Map var21 = Map.of(_str_84bcc3(99, 1682557810), String.valueOf(var8), _str_84bcc3(100, -2036965119), String.valueOf(var7));
                     switch (var8 > -195536181 + 195536182 ? 684188559 : 1860284735) {
                        case 684188559:
                           _jvm_bridge_411(this, var9, _str_84bcc3(101, 551498390), var21, _jvm_bridge_410(this, var1, var2, var3, var4, var8, var6));
                        case 1860284735:
                           switch (var8 < var7 ? 1065056614 : -336798753) {
                              case 1065056614:
                                 _jvm_bridge_413(this, var9, _str_84bcc3(102, 1093143743), var21, _jvm_bridge_412(this, var1, var2, var3, var4, var8, var6));
                              case -336798753:
                                 _jvm_bridge_414(
                                    this,
                                    var9,
                                    var10.getInt(_str_84bcc3(103, -479388366), (162492760 ^ -162492711) + ((162492760 & -162492711) << 1)),
                                    var1,
                                    var6
                                 );
                                 return var9;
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
         case 1421343305:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_169(Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      switch ((5663 * 5664 & 1) != 0 ? 11471234 : -1251597546) {
         case -1251597546:
            int var6 = this.fun.cfg.getInt(_str_84bcc3(104, 229985266));
            int var7 = this.fun.cfg.getInt(_str_84bcc3(105, -1342336822));
            int var8 = Math.max(1892874400 ^ 1892874401, Math.min(var6, var4));
            int var9 = var8;
            Menu var10 = _jvm_bridge_416(this, _jvm_bridge_415(this, _str_84bcc3(106, -909777584) + var8, var1), -153865355 + 153865409, var1);
            ClanSetting var11 = var2.getSetting();
            ClanSetting var12 = _jvm_bridge_417(this.fun, var11);
            int var13 = var2.getExp() - _jvm_bridge_418(var11);

            int var14 = switch (var12 == null ? 530458734 : -1643700590) {
               case -1643700590 -> _jvm_bridge_419(var12) - _jvm_bridge_420(var11);
               case 530458734 -> {
                  yield var13;
                  switch (881949842) {
                     case 881949842:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            HashMap var15 = new HashMap();
            var15.put(_str_84bcc3(21, -1313737541), String.valueOf(_jvm_bridge_421(var11)));
            var15.put(_str_84bcc3(22, -738596672), _jvm_bridge_422(this, var13, var14));
            var15.put(_str_84bcc3(23, 2110203745), _jvm_bridge_423(this.fun, (long)var13));
            var15.put(_str_84bcc3(24, -1643190888), _jvm_bridge_424(this.fun, (long)var14));
            var15.put(_str_84bcc3(26, 1520447468), _jvm_bridge_425(this.fun, var2.getBalanceLimit()));
            _jvm_bridge_426(this, var10, _str_84bcc3(107, 1779630634), var15, null);
            List var16 = this.fun.cfg.getIntegerList(_str_84bcc3(108, -195306117));
            int var17 = 1530751134 ^ 1530751134;

            while (true) {
               switch (var17 < var7 ? -542604240 : 670293128) {
                  case -542604240:
                     label90:
                     switch (var17 < var16.size() ? 696917886 : -1259747691) {
                        case -1259747691:
                           break;
                        case 696917886:
                           int var18 = (var8 - ((5538736 ^ -5538735) + ((5538736 & -5538735) << 1))) * var7
                              + var17
                              + (225300651 ^ -225300650)
                              + ((225300651 & -225300650) << 1);
                           switch (var18 > _jvm_bridge_427(this.fun) ? -1835569745 : -2039010386) {
                              case -2039010386:
                                 int var10002 = (Integer)var16.get(var17);
                                 ItemStack var10003 = _jvm_bridge_428(this, var18, var2, var11, var13);
                                 Consumer var10004 = switch (var18 > _jvm_bridge_429(var11) ? -1332769952 : -1406185962) {
                                    case -1406185962 -> null;
                                    case -1332769952 -> {
                                       yield _jvm_bridge_430(this, var1, var2, var3, var18, var9, var5);
                                       switch (1059295067) {
                                          case 1059295067:
                                          default:
                                             throw null;
                                       }
                                    }
                                    default -> throw null;
                                 };

                                 _jvm_bridge_431(this, var10, var10002, var10003, var10004);
                                 var17++;
                                 switch (477322832) {
                                    case 477322832:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case -1835569745:
                                 switch (1790403697) {
                                    case 1790403697:
                                       break label90;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 670293128:
                     Map var20 = Map.of(_str_84bcc3(99, 1682557810), String.valueOf(var8), _str_84bcc3(100, -2036965119), String.valueOf(var6));
                     switch (var8 < var6 ? -601522393 : -484311268) {
                        case -601522393:
                           _jvm_bridge_433(this, var10, _str_84bcc3(109, 379807061), var20, _jvm_bridge_432(this, var1, var2, var3, var9, var5));
                        case -484311268:
                           switch (var8 > (260865684 ^ -260865683) + ((260865684 & -260865683) << 1) ? -1843320965 : 442414014) {
                              case -1843320965:
                                 _jvm_bridge_435(this, var10, _str_84bcc3(110, -1326688186), var20, _jvm_bridge_434(this, var1, var2, var3, var9, var5));
                              case 442414014:
                                 _jvm_bridge_436(this, var10, this.fun.menuCfg.getInt(_str_84bcc3(111, -785318172)), var1, var5);
                                 return var10;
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
         case 11471234:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_170(Menu var1, String var2, Map<String, String> var3, Consumer<InventoryClickEvent> var4) {
      switch ((7496 * 7497 & 1) != 0 ? 1819403779 : 1438064239) {
         case 1438064239:
            _jvm_bridge_437(this, var1, var2, var3, var4);
            return;
         case 1819403779:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_171(int var1, Clan var2, ClanSetting var3, int var4) {
      switch ((6168 * 6169 & 1) != 0 ? -2109937881 : -1404064476) {
         case -2109937881:
            throw null;
         case -1404064476:
            ClanSetting var5 = _jvm_bridge_438(this.fun, var1);
            ClanSetting var6 = _jvm_bridge_439(this.fun, var1 - (-1729079899 ^ -1729079900));
            ConfigurationSection var7 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(112, 1937359397));
            ConfigurationSection var8 = var7.getConfigurationSection(_str_84bcc3(113, -1656657236));

            int var9 = switch (var1 <= _jvm_bridge_440(var3) ? -350151688 : -972139951) {
               case -972139951 -> -251919436 + 251919436;
               case -350151688 -> {
                  yield -157223059 + 157223060;
                  switch (650738821) {
                     case 650738821:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };

            int var10 = switch (var1 == _jvm_bridge_441(var3) + -256130062 + 256130063 ? -850809307 : -296529498) {
               case -850809307 -> {
                  yield -166433656 + 166433657;
                  switch (-288852325) {
                     case -288852325:
                     default:
                        throw null;
                  }
               }
               case -296529498 -> -1735440953 ^ -1735440953;
               default -> throw null;
            };
            HashMap var11 = new HashMap();
            var11.put(_str_84bcc3(114, 1066031553), String.valueOf(var1));
            var11.put(_str_84bcc3(23, 2110203745), _jvm_bridge_442(this.fun, (long)var4));
            var11.put(_str_84bcc3(24, -1643190888), _jvm_bridge_445(this.fun, (long)(_jvm_bridge_443(var5) - _jvm_bridge_444(var6))));
            var11.put(_str_84bcc3(26, 1520447468), _jvm_bridge_447(this.fun, _jvm_bridge_446(var5)));
            var11.put(_str_84bcc3(115, 1507247912), String.valueOf(_jvm_bridge_448(var5)));
            ArrayList var12 = new ArrayList();
            switch (var9 == 0 ? -358185268 : 368032098) {
               case -358185268:
                  switch (_jvm_bridge_449(var5) > 0 ? -257221029 : 868499291) {
                     case -257221029:
                        var12.add(var8.getString(_str_84bcc3(116, -98629343)));
                     case 868499291:
                        break;
                     default:
                        throw null;
                  }
               case 368032098:
                  var12.add("");
                  switch (var9 == 0 ? -1056744343 : -444158857) {
                     case -1056744343:
                        var12.add(_jvm_bridge_450(var8.getString(switch (var10 != 0 ? 1477916715 : 572968344) {
                           case 572968344 -> _str_84bcc3(118, -1498406491);
                           case 1477916715 -> {
                              yield _str_84bcc3(117, 73910331);
                              switch (191620100) {
                                 case 191620100:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        }), var11));
                     case -444158857:
                        var12.add("");
                        var12.add(var8.getString(_str_84bcc3(119, -1057697552)));
                        var12.add(_jvm_bridge_451(var8.getString(_str_84bcc3(120, 1631394370)), var11));
                        int var13 = Math.min(_jvm_bridge_452(var5), -259574135 + 259574163) - Math.min(_jvm_bridge_453(var6), -35820896 + 35820924);
                        int var14 = (249202051 ^ -249202051) + ((249202051 & -249202051) << 1);

                        while (true) {
                           switch (var14 < var13 ? -589701953 : 1850601002) {
                              case -589701953:
                                 var12.add(var8.getString(_str_84bcc3(34, 1214502235)));
                                 var14++;
                                 switch (-1240177606) {
                                    case -1240177606:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1850601002:
                                 var14 = -843611329 ^ -843611329;

                                 while (true) {
                                    switch (var14 < _jvm_bridge_454(var5) - _jvm_bridge_455(var6) ? 272301184 : 1633484688) {
                                       case 272301184:
                                          var12.add(var8.getString(_str_84bcc3(121, -2096773167)));
                                          var14++;
                                          switch (188467088) {
                                             case 188467088:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case 1633484688:
                                          var14 = -243135273 + 243135273;

                                          while (true) {
                                             switch (var14 < _jvm_bridge_456(var5) - _jvm_bridge_457(var6) ? 1926459720 : 868642467) {
                                                case 868642467:
                                                   switch (_jvm_bridge_458(var5) ? -684352229 : -1293283712) {
                                                      case -684352229:
                                                         switch (!_jvm_bridge_459(var6) ? -366534143 : -733613170) {
                                                            case -733613170:
                                                               break;
                                                            case -366534143:
                                                               var12.add(var8.getString(_str_84bcc3(123, 1335574092)));
                                                               break;
                                                            default:
                                                               throw null;
                                                         }
                                                      case -1293283712:
                                                         ArrayList var21 = new ArrayList(_jvm_bridge_460(var5));
                                                         var21.removeAll(_jvm_bridge_461(var6));
                                                         label266:
                                                         switch (var21.contains(_str_84bcc3(124, -370935316)) ? 1568429309 : -1463729425) {
                                                            case -1463729425:
                                                               switch (!var21.isEmpty() ? -874809998 : -134126595) {
                                                                  case -874809998:
                                                                     StringBuilder var15 = new StringBuilder();
                                                                     Iterator var16 = var21.iterator();

                                                                     while (true) {
                                                                        switch (var16.hasNext() ? 1714346006 : -1460349460) {
                                                                           case -1460349460:
                                                                              var12.add(
                                                                                 _jvm_bridge_462(
                                                                                    var8.getString(_str_84bcc3(127, 918112279)),
                                                                                    Map.of(_str_84bcc3(127, 918112279), var15.toString())
                                                                                 )
                                                                              );
                                                                              break label266;
                                                                           case 1714346006:
                                                                              String var17 = (String)var16.next();
                                                                              switch (var15.length() > 0 ? -1649035646 : 1427596661) {
                                                                                 case -1649035646:
                                                                                    var15.append((char)((75601412 ^ -75601380) + ((75601412 & -75601380) << 1)));
                                                                                 case 1427596661:
                                                                                    var15.append(var7.getString(_str_84bcc3(126, -1804522149) + var17, var17));
                                                                                    switch (899168633) {
                                                                                       case 899168633:
                                                                                          continue;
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
                                                                  case -134126595:
                                                                     break label266;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1568429309:
                                                               var12.add(var8.getString(_str_84bcc3(125, 170681396)));
                                                               switch (-1575296524) {
                                                                  case -1575296524:
                                                                     break label266;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }

                                                         switch (_jvm_bridge_463(var5) > 1.0 ? 599701670 : 1656180593) {
                                                            case 599701670:
                                                               var12.add(
                                                                  _jvm_bridge_468(
                                                                     var8.getString(_str_84bcc3(128, 1350668596)),
                                                                     Map.of(
                                                                        _str_84bcc3(129, -221590101),
                                                                        switch (_jvm_bridge_464(var5) == Math.floor(_jvm_bridge_465(var5))
                                                                           ? -832983070
                                                                           : -198443653) {
                                                                           case -832983070 -> {
                                                                              yield String.valueOf((int)_jvm_bridge_466(var5));
                                                                              switch (548591946) {
                                                                                 case 548591946:
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           }
                                                                           case -198443653 -> String.valueOf(_jvm_bridge_467(var5))
                                                                           .replace((char)(-210242853 + 210242899), (char)(1613603734 ^ 1613603770));
                                                                           default -> throw null;
                                                                        }
                                                                     )
                                                                  )
                                                               );
                                                            case 1656180593:
                                                               switch (_jvm_bridge_469(var5) > 0 ? 1855865050 : 593783283) {
                                                                  case 1855865050:
                                                                     var12.add(
                                                                        _jvm_bridge_471(
                                                                           var8.getString(_str_84bcc3(130, 320262159)),
                                                                           Map.of(_str_84bcc3(114, 1066031553), String.valueOf(_jvm_bridge_470(var5)))
                                                                        )
                                                                     );
                                                                  case 593783283:
                                                                     label181:
                                                                     switch (var9 != 0 ? 1140173879 : 1107444237) {
                                                                        case 1107444237:
                                                                           switch (_jvm_bridge_472(var5) > 0 ? 1323219504 : 1644338487) {
                                                                              case 1323219504:
                                                                                 var12.add("");
                                                                                 var12.add(_jvm_bridge_473(var8.getString(_str_84bcc3(115, 1507247912)), var11));
                                                                              case 1644338487:
                                                                                 break label181;
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        case 1140173879:
                                                                           var12.add("");
                                                                           var12.add(var8.getString(_str_84bcc3(131, -1117815852)));
                                                                           switch (-1967618793) {
                                                                              case -1967618793:
                                                                                 break label181;
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        default:
                                                                           throw null;
                                                                     }

                                                                     ItemStack var22 = new ItemStack(Material.PAPER);
                                                                     ItemMeta var23 = var22.getItemMeta();

                                                                     var23.displayName(
                                                                        _jvm_bridge_475(
                                                                           this, _jvm_bridge_474(var7.getString(switch (var9 != 0 ? -1624271865 : 830853081) {
                                                                              case -1624271865 -> {
                                                                                 yield _str_84bcc3(132, -542660875);
                                                                                 switch (-1277481071) {
                                                                                    case -1277481071:
                                                                                    default:
                                                                                       throw null;
                                                                                 }
                                                                              }
                                                                              case 830853081 -> _str_84bcc3(133, 2045768673);
                                                                              default -> throw null;
                                                                           }), var11)
                                                                        )
                                                                     );
                                                                     _jvm_bridge_476(this, var23, var12, Map.of());

                                                                     _jvm_bridge_477(this, var23, switch (var10 != 0 ? -1746509565 : -823205313) {
                                                                        case -1746509565 -> {
                                                                           yield (float)var7.getInt(_str_84bcc3(134, -1707833899));
                                                                           switch (-2145812484) {
                                                                              case -2145812484:
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        }
                                                                        case -823205313 -> (float)var7.getInt(_str_84bcc3(135, 612179632));
                                                                        default -> throw null;
                                                                     });
                                                                     var23.addItemFlags(ItemFlag.values());
                                                                     var22.setItemMeta(var23);
                                                                     return var22;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 1926459720:
                                                   var12.add(var8.getString(_str_84bcc3(122, 760128332)));
                                                   var14++;
                                                   switch (998126512) {
                                                      case 998126512:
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
         default:
            throw null;
      }
   }

   private void _native_api_172(Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6) {
      switch ((8603 * 8604 & 1) != 0 ? -873492287 : 1101228777) {
         case -873492287:
            throw null;
         case 1101228777:
            switch (!var3 ? 1772092427 : 1672180793) {
               case 1772092427:
                  switch (!_jvm_bridge_478(this, var1, var2) ? 1910009525 : 1063157583) {
                     case 1063157583:
                        break;
                     case 1910009525:
                        _jvm_bridge_479(
                           this.fun,
                           var1,
                           new String(
                              new char[]{
                                 (char)('쑑' ^ '쐽'),
                                 (char)(4688 ^ 4661),
                                 (char)(6881 ^ 6807),
                                 (char)('詥' ^ '言'),
                                 (char)('\ue526' ^ '\ue54a'),
                                 (char)('윯' ^ '윂'),
                                 (char)('쨝' ^ '쩱'),
                                 (char)('遵' ^ '逐'),
                                 (char)('텝' ^ '턼'),
                                 (char)(9526 ^ 9554),
                                 (char)('\uab17' ^ 'ꭲ'),
                                 (char)(26122 ^ 26232),
                                 (char)(13694 ^ 13651),
                                 (char)(10669 ^ 10690),
                                 (char)('\udab6' ^ '\udad8'),
                                 (char)('\ue165' ^ '\ue109'),
                                 (char)(24937 ^ 24848)
                              }
                           ),
                           new Object[685138182 ^ 685138182]
                        );
                        switch (258595415) {
                           case 258595415:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1672180793:
                  ClanSetting var7 = _jvm_bridge_480(this.fun, var4);
                  switch (_jvm_bridge_481(var7) > 0 ? 740715423 : 1616686191) {
                     case 740715423:
                        _jvm_bridge_485(
                           this,
                           _jvm_bridge_482(
                              this,
                              new String(
                                 new char[]{
                                    (char)(4363 ^ 4455),
                                    (char)('퓤' ^ '풁'),
                                    (char)(19194 ^ 19084),
                                    (char)(5503 ^ 5402),
                                    (char)('\uec51' ^ '\uec3d'),
                                    (char)('뱁' ^ '뱬'),
                                    (char)('봒' ^ '뵱'),
                                    (char)('쯂' ^ '쮭'),
                                    (char)(28998 ^ 28968),
                                    (char)(30920 ^ 30894),
                                    (char)(12762 ^ 12723),
                                    (char)(6467 ^ 6449),
                                    (char)(20499 ^ 20606)
                                 }
                              ),
                              null,
                              -123826717 + 123826717,
                              Map.of(
                                 new String(
                                    new char[]{
                                       (char)('闆' ^ '閪'), (char)(21460 ^ 21425), (char)('ꂉ' ^ 'ꃿ'), (char)('\ue837' ^ '\ue852'), (char)('\uda60' ^ '\uda0c')
                                    }
                                 ),
                                 String.valueOf(var4)
                              )
                           ),
                           var1,
                           _jvm_bridge_483(this, var2, var4, var1, var7, var3, var5, var6),
                           _jvm_bridge_484(this, var1, var2, var3, var5, var6)
                        );
                        return;
                     case 1616686191:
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

   private boolean _native_api_173(Player var1, int var2) {
      switch ((7755 * 7756 & 1) != 0 ? -1057489403 : 520015830) {
         case -1057489403:
            throw null;
         case 520015830:
            PlayerPointsAPI var3 = _jvm_bridge_486(this.plugin);
            switch (var3 != null ? 913538128 : 297596231) {
               case 913538128:
                  switch (_jvm_bridge_487(var3, var1.getUniqueId(), var2) ? 434750490 : 369211597) {
                     case 369211597:
                        break;
                     case 434750490:
                        return (((85799457 ^ -85799456) + ((85799457 & -85799456) << 1)) != 0);
                     default:
                        throw null;
                  }
               case 297596231:
                  _jvm_bridge_488(
                     this.fun,
                     var1,
                     new String(
                        new char[]{
                           (char)('贊' ^ '赸'),
                           (char)('\uedec' ^ '\ued89'),
                           (char)('늞' ^ '닰'),
                           (char)(26997 ^ 26881),
                           (char)(20193 ^ 20172),
                           (char)(26874 ^ 26766),
                           (char)('\ue693' ^ '\ue6fc'),
                           (char)('虁' ^ '蘪'),
                           (char)('멏' ^ '먪'),
                           (char)(16981 ^ 16955),
                           (char)('\ue86b' ^ '\ue818')
                        }
                     ),
                     new Object[-256416670 + 256416670]
                  );
                  _jvm_bridge_489(
                     this.fun,
                     var1,
                     new String(
                        new char[]{
                           (char)(23190 ^ 23268),
                           (char)(8087 ^ 8178),
                           (char)(15980 ^ 15874),
                           (char)('쇍' ^ '솹'),
                           (char)('\uee82' ^ '\ueeaf'),
                           (char)(13938 ^ 13844),
                           (char)(18211 ^ 18242),
                           (char)(25598 ^ 25495),
                           (char)(17581 ^ 17601)
                        }
                     ),
                     new Object[-409675682 ^ -409675682]
                  );
                  return (((257745678 ^ -257745678) + ((257745678 & -257745678) << 1)) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_174(Component var1, Player var2, Runnable var3, Runnable var4) {
      switch ((4729 * 4730 & 1) != 0 ? 3716112 : 532375527) {
         case 3716112:
            throw null;
         case 532375527:
            Menu var5 = _jvm_bridge_490(this, var1, -71234254 + 71234281, var2);
            int[] var10000 = new int[-915087045 ^ -915087054];
            var10000[974661362 ^ 974661362] = 457615169 ^ 457615169;
            var10000[-236091343 + 236091344] = -180412311 ^ -180412312;
            var10000[-60387829 + 60387831] = 1634415172 ^ 1634415174;
            var10000[(246092949 ^ -246092946) + ((246092949 & -246092946) << 1)] = (17276468 ^ -17276459) + ((17276468 & -17276459) << 1);
            var10000[(89021280 ^ -89021276) + ((89021280 & -89021276) << 1)] = 467361612 ^ 467361606;
            var10000[(175322451 ^ -175322446) + ((175322451 & -175322446) << 1)] = -1549836151 ^ -1549836158;
            var10000[(250945774 ^ -250945768) + ((250945774 & -250945768) << 1)] = -162064426 + 162064444;
            var10000[(122322985 ^ -122322978) + ((122322985 & -122322978) << 1)] = -142406571 + 142406590;
            var10000[(249775991 ^ -249775983) + ((249775991 & -249775983) << 1)] = (10309726 ^ -10309706) + ((10309726 & -10309706) << 1);
            int[] var6 = var10000;
            var10000 = new int[(187726198 ^ -187726189) + ((187726198 & -187726189) << 1)];
            var10000[(237195887 ^ -237195887) + ((237195887 & -237195887) << 1)] = -7033766 + 7033769;
            var10000[-20357729 + 20357730] = -217051404 + 217051408;
            var10000[(159539701 ^ -159539699) + ((159539701 & -159539699) << 1)] = -230968072 + 230968077;
            var10000[(119753049 ^ -119753046) + ((119753049 & -119753046) << 1)] = -241738095 + 241738107;
            var10000[-243297684 + 243297688] = -162431382 + 162431395;
            var10000[(199653180 ^ -199653175) + ((199653180 & -199653175) << 1)] = (72828915 ^ -72828901) + ((72828915 & -72828901) << 1);
            var10000[(131065952 ^ -131065946) + ((131065952 & -131065946) << 1)] = 5967173 ^ 5967184;
            var10000[-332635085 ^ -332635084] = -107967314 + 107967336;
            var10000[(192155367 ^ -192155359) + ((192155367 & -192155359) << 1)] = -183586850 + 183586873;
            int[] var7 = var10000;
            var10000 = new int[(152420250 ^ -152420241) + ((152420250 & -152420241) << 1)];
            var10000[(32470872 ^ -32470872) + ((32470872 & -32470872) << 1)] = -126385841 + 126385847;
            var10000[(235614834 ^ -235614833) + ((235614834 & -235614833) << 1)] = (166133798 ^ -166133791) + ((166133798 & -166133791) << 1);
            var10000[-21440714 + 21440716] = -21659618 + 21659626;
            var10000[(117098790 ^ -117098787) + ((117098790 & -117098787) << 1)] = 556921199 ^ 556921184;
            var10000[-188861679 + 188861683] = (44696415 ^ -44696399) + ((44696415 & -44696399) << 1);
            var10000[272931230 ^ 272931227] = 161839487 ^ 161839470;
            var10000[(120379351 ^ -120379345) + ((120379351 & -120379345) << 1)] = (6248215 ^ -6248191) + ((6248215 & -6248191) << 1);
            var10000[-133453762 + 133453769] = (190460742 ^ -190460717) + ((190460742 & -190460717) << 1);
            var10000[(143366490 ^ -143366482) + ((143366490 & -143366482) << 1)] = -1714503655 ^ -1714503677;
            int[] var8 = var10000;
            int[] var9 = var6;
            int var10 = var6.length;
            int var11 = -162749703 + 162749703;

            while (true) {
               switch (var11 < var10 ? 1187432802 : -321018009) {
                  case -321018009:
                     var9 = var7;
                     var10 = var7.length;
                     var11 = (109308447 ^ -109308447) + ((109308447 & -109308447) << 1);

                     while (true) {
                        switch (var11 < var10 ? 125883870 : -1060236771) {
                           case -1060236771:
                              var9 = var8;
                              var10 = var8.length;
                              var11 = -683831854 ^ -683831854;

                              while (true) {
                                 switch (var11 < var10 ? -1513824585 : -846427897) {
                                    case -1513824585:
                                       int var20 = var9[var11];
                                       _jvm_bridge_498(this, var5, var20, _jvm_bridge_496(this, _str_84bcc3(138, 47874890), Map.of()), _jvm_bridge_497(var4));
                                       var11++;
                                       switch (921810909) {
                                          case 921810909:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case -846427897:
                                       var5.open(var2);
                                       return;
                                    default:
                                       throw null;
                                 }
                              }
                           case 125883870:
                              int var19 = var9[var11];
                              _jvm_bridge_495(this, var5, var19, _jvm_bridge_494(this, _str_84bcc3(137, -527560022), Map.of()), null);
                              var11++;
                              switch (-1148596106) {
                                 case -1148596106:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case 1187432802:
                     int var12 = var9[var11];
                     _jvm_bridge_493(this, var5, var12, _jvm_bridge_491(this, _str_84bcc3(136, 1178950396), Map.of()), _jvm_bridge_492(var3));
                     var11++;
                     switch (1305732043) {
                        case 1305732043:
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

   private Menu _native_api_175(Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((1163 * 1164 & 1) != 0 ? 919016471 : -1158481664) {
         case -1158481664:
            Menu var5 = _jvm_bridge_500(this, _jvm_bridge_499(this, _str_84bcc3(139, -1557972089), var1), 1434744626 ^ 1434744580, var1);
            List var6 = this.fun.cfg.getIntegerList(_str_84bcc3(140, -848615800));
            ArrayList var7 = new ArrayList(var2.getAvailableClanHomeNames());
            Collections.sort(var7);
            int var8 = _jvm_bridge_501(var2.getSetting());
            ClanPlayer var9 = _jvm_bridge_502(this.plugin).getPlayer(var1);
            int var10 = -2107771686 ^ -2107771686;

            while (true) {
               switch (var10 < var6.size() ? -1893326094 : -1041642732) {
                  case -1893326094:
                     label63:
                     switch (var10 < var7.size() ? -86085339 : -1773401317) {
                        case -1773401317:
                           switch (var10 < var8 ? 39217406 : 2057848044) {
                              case 39217406:
                                 _jvm_bridge_507(this, var5, (Integer)var6.get(var10), _jvm_bridge_506(this, _str_84bcc3(150, -4360372), Map.of()), null);
                                 switch (-754920206) {
                                    case -754920206:
                                       break label63;
                                    default:
                                       throw null;
                                 }
                              case 2057848044:
                                 _jvm_bridge_509(this, var5, (Integer)var6.get(var10), _jvm_bridge_508(this, _str_84bcc3(151, 428211620), Map.of()), null);
                                 break label63;
                              default:
                                 throw null;
                           }
                        case -86085339:
                           String var11 = (String)var7.get(var10);
                           Location var12 = var2.getHome(var11);
                           HashMap var13 = new HashMap();
                           var13.put(_str_84bcc3(12, 564440356), var11);
                           var13.put(_str_84bcc3(141, 1874069180), this.fun.cfg.getString(_str_84bcc3(142, -1980204881)));

                           String var10000 = switch (var12.getWorld() == null ? -584118940 : 26259050) {
                              case -584118940 -> {
                                 yield "";
                                 switch (-750119178) {
                                    case -750119178:
                                    default:
                                       throw null;
                                 }
                              }
                              case 26259050 -> var12.getWorld().getName();
                              default -> throw null;
                           };

                           String var14 = var10000;
                           var13.put(
                              _str_84bcc3(143, 734131234),
                              this.fun.cfg.getString(_str_84bcc3(144, -1274382171) + var14, this.fun.cfg.getString(_str_84bcc3(145, -698968597), var14))
                           );
                           var13.put(_str_84bcc3(146, 1889507923), String.valueOf(var12.getBlockX()));
                           var13.put(_str_84bcc3(147, -1830325017), String.valueOf(var12.getBlockY()));
                           var13.put(_str_84bcc3(148, 858804756), String.valueOf(var12.getBlockZ()));
                           _jvm_bridge_505(
                              this,
                              var5,
                              (Integer)var6.get(var10),
                              _jvm_bridge_503(this, _str_84bcc3(149, 1567922891), var13),
                              _jvm_bridge_504(this, var3, var9, var11, var1)
                           );
                           switch (-1375677619) {
                              case -1375677619:
                                 break label63;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var10++;
                     switch (-1254304245) {
                        case -1254304245:
                           continue;
                        default:
                           throw null;
                     }
                  case -1041642732:
                     _jvm_bridge_510(this, var5, this.fun.menuCfg.getInt(_str_84bcc3(152, -1144093553)), var1, var4);
                     return var5;
                  default:
                     throw null;
               }
            }
         case 919016471:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_176(Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((4522 * 4523 & 1) != 0 ? 196831369 : 307178032) {
         case 196831369:
            throw null;
         case 307178032:
            Menu var5 = _jvm_bridge_512(
               this, _jvm_bridge_511(this, _str_84bcc3(153, -1004919797), var1), (239308932 ^ -239308878) + ((239308932 & -239308878) << 1), var1
            );
            _jvm_bridge_513(this, var5, _str_84bcc3(154, 1717790452), Map.of(), null);
            List var6 = _jvm_bridge_514(this.fun.quests, var1);
            List var7 = this.fun.cfg.getIntegerList(_str_84bcc3(155, -2136222247));
            ConfigurationSection var8 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(156, 586426499));
            int var9 = (149596285 ^ -149596285) + ((149596285 & -149596285) << 1);

            while (true) {
               switch (var9 < Math.min(var6.size(), var7.size()) ? 727261835 : -821762458) {
                  case -821762458:
                     _jvm_bridge_526(this, var5, this.fun.menuCfg.getInt(_str_84bcc3(166, -590986501)), var1, var4);
                     return var5;
                  case 727261835:
                     FunQuests.Def var10 = _jvm_bridge_515(this.fun.quests, ((FunStore.Quest)var6.get(var9)).key);
                     switch (var10 != null ? 292169574 : 880473114) {
                        case 292169574:
                           FunStore.Quest var11 = (FunStore.Quest)var6.get(var9);
                           HashMap var12 = new HashMap();
                           var12.put(_str_84bcc3(12, 564440356), _jvm_bridge_516(var10));
                           String var10001 = _str_84bcc3(157, 1127804905);
                           Fun var10002 = this.fun;
                           String var10003 = _jvm_bridge_517(var10);
                           Object[] var10004 = new Object[-100197574 + 100197576];
                           var10004[(83846653 ^ -83846653) + ((83846653 & -83846653) << 1)] = _str_84bcc3(158, -318692068);
                           var10004[-9779376 + 9779377] = _jvm_bridge_518(this.fun, var11.target)
                              .replace((char)(-73504631 + 73504675), (char)(-1267668724 ^ -1267668692));
                           var12.put(var10001, _jvm_bridge_519(var10002, var10003, var10004));
                           var12.put(_str_84bcc3(159, 256477996), String.valueOf(var11.progress));
                           var12.put(_str_84bcc3(158, -318692068), String.valueOf(var11.target));
                           var12.put(_str_84bcc3(23, 2110203745), String.valueOf(this.fun.cfg.getInt(_str_84bcc3(160, -1450044623))));
                           ArrayList var13 = new ArrayList(var8.getStringList(_str_84bcc3(161, -874602305)));
                           switch (!var11.done ? -1693608374 : -625475895) {
                              case -1693608374:
                                 switch (_jvm_bridge_520(var10).equals(_str_84bcc3(162, 1411825118)) ? -326133180 : -1437333436) {
                                    case -1437333436:
                                       break;
                                    case -326133180:
                                       var13.add(-40461772 + 40461772, var8.getString(_str_84bcc3(163, -160440904)));
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -625475895:
                                 label63:
                                 switch (var11.done ? 1554388023 : -1985860419) {
                                    case -1985860419:
                                       switch (_jvm_bridge_521(var10).equals(_str_84bcc3(162, 1411825118)) ? -347182825 : -700603590) {
                                          case -700603590:
                                             break label63;
                                          case -347182825:
                                             var13.addAll(var8.getStringList(_str_84bcc3(165, -1292021688)));
                                             break label63;
                                          default:
                                             throw null;
                                       }
                                    case 1554388023:
                                       var13.addAll(var8.getStringList(_str_84bcc3(164, 280271166)));
                                       switch (1904132880) {
                                          case 1904132880:
                                             break label63;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }

                                 ItemStack var14 = _jvm_bridge_522(this, var8, var12);
                                 ItemMeta var15 = var14.getItemMeta();
                                 _jvm_bridge_523(this, var15, var13, var12);
                                 var14.setItemMeta(var15);
                                 _jvm_bridge_525(this, var5, (Integer)var7.get(var9), var14, _jvm_bridge_524(this, var10, var11, var1, var2, var9, var3, var4));
                                 break;
                              default:
                                 throw null;
                           }
                        case 880473114:
                           var9++;
                           switch (-400629902) {
                              case -400629902:
                                 continue;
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
   }

   private Menu _native_api_177(Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((872 * 873 & 1) != 0 ? -1680685104 : 2130763095) {
         case -1680685104:
            throw null;
         case 2130763095:
            Menu var5 = _jvm_bridge_528(this, _jvm_bridge_527(this, _str_84bcc3(167, 2098082009), var1), -1517085850 ^ -1517085872, var1);
            _jvm_bridge_529(
               this,
               var5,
               _str_84bcc3(168, -1621465173),
               Map.of(_str_84bcc3(169, 967009540), String.valueOf(this.fun.cfg.getInt(_str_84bcc3(170, 1542208894)))),
               null
            );
            FunStore.Challenge[] var6 = _jvm_bridge_530(this.fun.quests, var2);
            List var7 = this.fun.cfg.getIntegerList(_str_84bcc3(171, -466320757));
            ConfigurationSection var8 = this.fun.menuCfg.getConfigurationSection(_str_84bcc3(172, 108594436));
            int var9 = this.fun.cfg.getInt(_str_84bcc3(173, -1606312511));
            int var10 = -41600938 + 41600938;

            while (true) {
               switch (var10 < Math.min(var9, var7.size()) ? 2033444790 : -850193150) {
                  case -850193150:
                     _jvm_bridge_543(this, var5, this.fun.menuCfg.getInt(_str_84bcc3(180, 1950142105)), var1, var4);
                     return var5;
                  case 2033444790:
                     FunStore.Challenge var11 = var6[var10];
                     switch (var11 != null ? -630639468 : 1650515802) {
                        case -630639468:
                           FunQuests.Def var12 = _jvm_bridge_531(this.fun.quests, var11.key);
                           label162:
                           switch (var12 != null ? 159336327 : 77732840) {
                              case 77732840:
                                 break;
                              case 159336327:
                                 long var13 = var11.contrib.getOrDefault(var1.getName(), 0L);
                                 HashMap var15 = new HashMap();
                                 var15.put(_str_84bcc3(12, 564440356), _jvm_bridge_532(var12));
                                 Object[] var10004;
                                 var10004[-540076102 ^ -540076102] = _str_84bcc3(158, -318692068);
                                 var10004[(53891565 ^ -53891564) + ((53891565 & -53891564) << 1)] = _jvm_bridge_534(this.fun, var11.target)
                                    .replace((char)(-173221732 + 173221776), (char)((238937863 ^ -238937831) + ((238937863 & -238937831) << 1)));
                                 String var10001;
                                 Fun var10002;
                                 String var10003;
                                 var15.put(var10001, _jvm_bridge_535(var10002, var10003, var10004));
                                 var15.put(_str_84bcc3(159, 256477996), String.valueOf(var11.progress));
                                 var15.put(_str_84bcc3(158, -318692068), String.valueOf(var11.target));

                                 var10001 = _str_84bcc3(157, 1127804905);
                                 var10002 = this.fun;
                                 var10003 = _jvm_bridge_533(var12);
                                 var10004 = new Object[-89912275 + 89912277];
                                 var10001 = _str_84bcc3(174, -1031204334);
                                 long var28 = switch (var11.progress == 0L ? 1609445239 : 1500926658) {
                                    case 1500926658 -> Math.round(100.0 * (double)var13 / (double)var11.progress);
                                    case 1609445239 -> {
                                       yield 0L;
                                       switch (-224496354) {
                                          case -224496354:
                                          default:
                                             throw null;
                                       }
                                    }
                                    default -> throw null;
                                 };

                                 var15.put(var10001, String.valueOf(var28));
                                 var15.put(_str_84bcc3(23, 2110203745), String.valueOf(this.fun.cfg.getInt(_str_84bcc3(175, 1825722973))));
                                 var15.put(_str_84bcc3(130, 320262159), String.valueOf(this.fun.cfg.getInt(_str_84bcc3(176, -1927378791))));

                                 int var10000 = switch (var11.doneAt > 0L ? 1567983722 : 1222747876) {
                                    case 1222747876 -> (229626428 ^ -229626428) + ((229626428 & -229626428) << 1);
                                    case 1567983722 -> {
                                       yield (187681278 ^ -187681277) + ((187681278 & -187681277) << 1);
                                       switch (-987104094) {
                                          case -987104094:
                                          default:
                                             throw null;
                                       }
                                    }
                                    default -> throw null;
                                 };

                                 int var16 = var10000;

                                 long var24 = switch (var16 != 0 ? 723925891 : -746216257) {
                                    case -746216257 -> 0L;
                                    case 723925891 -> {
                                       yield Math.max(
                                             0L,
                                             var11.doneAt
                                                + this.fun.cfg.getLong(_str_84bcc3(170, 1542208894)) * (6539261975948995888L ^ 6539261975948313520L)
                                                - System.currentTimeMillis()
                                          )
                                          / (-4381707105452243550L ^ -4381707105452243382L);
                                       switch (-891073375) {
                                          case -891073375:
                                          default:
                                             throw null;
                                       }
                                    }
                                    default -> throw null;
                                 };

                                 long var17 = var24;
                                 var15.put(_str_84bcc3(177, 795309805), _jvm_bridge_536(this.fun, var17));
                                 String var19 = var11.completedBy;
                                 switch (var19 == null ? 1604184703 : -1813546502) {
                                    case 1604184703:
                                       var19 = switch (var11.contrib.size() == (-1991348488 ^ -1991348487) ? 22806454 : -1610822712) {
                                          case -1610822712 -> {
                                          }
                                          case 22806454 -> (String)var11.contrib.keySet().iterator().next();
                                          default -> throw null;
                                       };
                                    case -1813546502:
                                       String var27 = _str_84bcc3(178, 1236255685);
                                       String var29 = switch (var19 == null ? -1116711359 : 507165442) {
                                          case -1116711359 -> {
                                             yield var8.getString(_str_84bcc3(179, -336037674), _str_84bcc3(38, 922892498));
                                             switch (-722249538) {
                                                case -722249538:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case 507165442 -> var19;
                                          default -> throw null;
                                       };

                                       var15.put(var27, var29);

                                       ArrayList var25 = new ArrayList;
                                       String var30 = switch (var16 != 0 ? 1553562033 : 835011788) {
                                          case 835011788 -> _str_84bcc3(161, -874602305);
                                          case 1553562033 -> {
                                             yield _str_84bcc3(164, 280271166);
                                             switch (-1852794978) {
                                                case -1852794978:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> throw null;
                                       };

                                       var25./* $VF: Unable to resugar constructor */<init>(var8.getStringList(var30));
                                       ArrayList var20 = var25;
                                       switch (var11.doneAt == 0L ? 1381519957 : 1613281988) {
                                          case 1381519957:
                                             switch (_jvm_bridge_537(var12).equals(_str_84bcc3(162, 1411825118)) ? 1848976456 : 1977735284) {
                                                case 1848976456:
                                                   var20.add(
                                                      (46997333 ^ -46997333) + ((46997333 & -46997333) << 1), var8.getString(_str_84bcc3(163, -160440904))
                                                   );
                                                case 1977735284:
                                                   break;
                                                default:
                                                   throw null;
                                             }
                                          case 1613281988:
                                             switch (var16 == 0 ? 366283823 : 751944801) {
                                                case 366283823:
                                                   switch (_jvm_bridge_538(var12).equals(_str_84bcc3(162, 1411825118)) ? -594356804 : 536024184) {
                                                      case -594356804:
                                                         var20.addAll(var8.getStringList(_str_84bcc3(165, -1292021688)));
                                                      case 536024184:
                                                         break;
                                                      default:
                                                         throw null;
                                                   }
                                                case 751944801:
                                                   ItemStack var21 = _jvm_bridge_539(this, var8, var15);
                                                   ItemMeta var22 = var21.getItemMeta();
                                                   _jvm_bridge_540(this, var22, var20, var15);
                                                   var21.setItemMeta(var22);
                                                   _jvm_bridge_542(
                                                      this,
                                                      var5,
                                                      (Integer)var7.get(var10),
                                                      var21,
                                                      _jvm_bridge_541(this, var12, var11, var1, var2, var10, var3, var4)
                                                   );
                                                   break label162;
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
                        case 1650515802:
                           var10++;
                           switch (-1381902058) {
                              case -1381902058:
                                 continue;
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
   }

   private ItemStack _native_api_178() {
      switch ((9960 * 9961 & 1) != 0 ? 1116038732 : -46825657) {
         case -46825657:
            return _jvm_bridge_544(
               this,
               new String(
                  new char[]{
                     (char)(29168 ^ 29075),
                     (char)('\ue404' ^ '\ue46b'),
                     (char)('뵼' ^ '봑'),
                     (char)('촢' ^ '쵏'),
                     (char)(11226 ^ 11189),
                     (char)('賋' ^ '貥'),
                     (char)('船' ^ '舗'),
                     (char)('쏬' ^ '쎊'),
                     (char)('엨' ^ '얁'),
                     (char)(25819 ^ 25783),
                     (char)('\uea31' ^ '\uea5d'),
                     (char)('鬝' ^ '魸'),
                     (char)(22242 ^ 22160)
                  }
               ),
               Map.of()
            );
         case 1116038732:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_179() {
      switch ((110 * 111 & 1) != 0 ? 1909257325 : -1206676531) {
         case -1206676531:
            return _jvm_bridge_545(
               this,
               new String(
                  new char[]{
                     (char)(10413 ^ 10446),
                     (char)(12036 ^ 12139),
                     (char)(27158 ^ 27259),
                     (char)(19264 ^ 19245),
                     (char)('鹤' ^ '鸋'),
                     (char)(25346 ^ 25452),
                     (char)(21510 ^ 21544),
                     (char)('캯' ^ '컍'),
                     (char)(7729 ^ 7760),
                     (char)('餤' ^ '饇'),
                     (char)(4371 ^ 4472)
                  }
               ),
               Map.of()
            );
         case 1909257325:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_180() {
      switch ((258 * 259 & 1) != 0 ? 22754215 : 273504045) {
         case 22754215:
            throw null;
         case 273504045:
            return _jvm_bridge_546(
               this,
               new String(
                  new char[]{
                     (char)('쵋' ^ '촸'),
                     (char)(30078 ^ 29962),
                     (char)('饁' ^ '餮'),
                     (char)(16049 ^ 16067),
                     (char)('鶺' ^ '鷛'),
                     (char)(29047 ^ 28944),
                     (char)('鰴' ^ '鱑'),
                     (char)(21304 ^ 21270),
                     (char)(15354 ^ 15254),
                     (char)('螤' ^ '蟋'),
                     (char)('蠳' ^ '衐'),
                     (char)('釻' ^ '醐'),
                     (char)(10245 ^ 10336),
                     (char)('틉' ^ '튭')
                  }
               ),
               Map.of()
            );
         default:
            throw null;
      }
   }

   private ItemStack _native_api_181() {
      switch ((6563 * 6564 & 1) != 0 ? -174899462 : 1541377999) {
         case -174899462:
            throw null;
         case 1541377999:
            Map var1 = Map.of(
               new String(new char[]{(char)('탄' ^ '킴'), (char)(32488 ^ 32410), (char)('\ue8f6' ^ '\ue89f'), (char)('ꭤ' ^ '\uab07'), (char)(28941 ^ 29032)}),
               String.valueOf(
                  this.fun
                     .cfg
                     .getInt(
                        new String(
                           new char[]{
                              (char)(12197 ^ 12246),
                              (char)('젿' ^ '졋'),
                              (char)('\udfb9' ^ '\udfd6'),
                              (char)(10751 ^ 10637),
                              (char)(11068 ^ 11101),
                              (char)('돃' ^ '뎤'),
                              (char)(27002 ^ 26911),
                              (char)('냁' ^ '냯'),
                              (char)(7535 ^ 7453),
                              (char)(19322 ^ 19231),
                              (char)('욺' ^ '월'),
                              (char)('雠' ^ '隔'),
                              (char)(21240 ^ 21205),
                              (char)('\uecf1' ^ '\uec81'),
                              (char)(31112 ^ 31226),
                              (char)('蝇' ^ '蜮'),
                              (char)('\ued82' ^ '\uede1'),
                              (char)(26727 ^ 26626),
                              (char)(26154 ^ 26119),
                              (char)('뎳' ^ '돇'),
                              (char)('뎰' ^ '돟'),
                              (char)('蕕' ^ '蔾'),
                              (char)(11684 ^ 11713),
                              (char)('\ua87a' ^ 'ꠔ'),
                              (char)(27592 ^ 27579)
                           }
                        )
                     )
               ),
               new String(new char[]{(char)('鵡' ^ '鴉'), (char)('謹' ^ '譖'), (char)('覟' ^ '觪'), (char)('춐' ^ '췢'), (char)('싗' ^ '스')}),
               String.valueOf(
                  this.fun
                     .cfg
                     .getInt(
                        new String(
                           new char[]{
                              (char)(8178 ^ 8065),
                              (char)('鼮' ^ '齚'),
                              (char)('쵷' ^ '촘'),
                              (char)(28320 ^ 28370),
                              (char)(7789 ^ 7692),
                              (char)(31639 ^ 31728),
                              (char)(12929 ^ 13028),
                              (char)('쏤' ^ '쏊'),
                              (char)('鱖' ^ '鰤'),
                              (char)('鬵' ^ '魐'),
                              (char)('\ue7fb' ^ '\ue795'),
                              (char)(13923 ^ 13847),
                              (char)(13672 ^ 13637),
                              (char)(21507 ^ 21611),
                              (char)('ꫴ' ^ 'ꪛ'),
                              (char)('過' ^ '逻'),
                              (char)(14425 ^ 14379),
                              (char)(18033 ^ 17922)
                           }
                        )
                     )
               )
            );
            return _jvm_bridge_547(this, _str_84bcc3(181, -1778058261), var1);
         default:
            throw null;
      }
   }

   private Component _native_api_182(Player var1) {
      switch ((2663 * 2664 & 1) != 0 ? 177738739 : -504132953) {
         case -504132953:
            return _jvm_bridge_548(
               this,
               new String(
                  new char[]{
                     (char)(17423 ^ 17532),
                     (char)('ꎞ' ^ 'ꏪ'),
                     (char)(16205 ^ 16162),
                     (char)(11043 ^ 11089),
                     (char)('쿫' ^ '쾊'),
                     (char)('띒' ^ '뜵'),
                     (char)(27580 ^ 27609)
                  }
               ),
               var1
            );
         case 177738739:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_183(Player var1, Clan var2) {
      switch ((3431 * 3432 & 1) != 0 ? -1323751987 : -117667567) {
         case -1323751987:
            throw null;
         case -117667567:
            _jvm_bridge_552(
               this,
               _jvm_bridge_549(
                  this,
                  new String(
                     new char[]{
                        (char)(9495 ^ 9573),
                        (char)(8740 ^ 8769),
                        (char)('첼' ^ '쳒'),
                        (char)('鸽' ^ '鹉'),
                        (char)(10785 ^ 10764),
                        (char)('깢' ^ '긁'),
                        (char)('蟚' ^ '螵'),
                        (char)('\ue1c9' ^ '\ue1a7'),
                        (char)('鏑' ^ '鎷'),
                        (char)(26061 ^ 26020),
                        (char)(19948 ^ 19870),
                        (char)('\ud8bf' ^ '\ud8d2')
                     }
                  ),
                  null
               ),
               var1,
               _jvm_bridge_550(this, var1, var2),
               _jvm_bridge_551(var2, var1)
            );
            return;
         default:
            throw null;
      }
   }

   private OfflinePlayer _native_api_184(String var1) {
      switch ((6822 * 6823 & 1) != 0 ? -233714019 : -377520517) {
         case -377520517:
            return Bukkit.getOfflinePlayer(var1);
         case -233714019:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_185(Clan var0, Player var1) {
      switch ((7412 * 7413 & 1) != 0 ? 559742218 : -1521084204) {
         case -1521084204:
            var0.openStorage(var1);
            return;
         case 559742218:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_186(Player var1, Clan var2) {
      switch ((1858 * 1859 & 1) != 0 ? -1658462054 : 197279524) {
         case -1658462054:
            throw null;
         case 197279524:
            ClanPlayer var3 = _jvm_bridge_553(this.plugin).getPlayer(var1);
            switch (var3 != null ? 1754753683 : -623200134) {
               case 1754753683:
                  switch (var3.hasPermission(ClanPermission.USE_INVENTORY) ? 243310715 : 1605016648) {
                     case 243310715:
                        int var4 = this.fun
                           .cfg
                           .getInt(
                              new String(
                                 new char[]{
                                    (char)('\ue77d' ^ '\ue70e'),
                                    (char)('蠭' ^ '衙'),
                                    (char)(6880 ^ 6799),
                                    (char)('\uddea' ^ '\udd98'),
                                    (char)('蛙' ^ '蚸'),
                                    (char)(28120 ^ 28095),
                                    (char)('텶' ^ '턓'),
                                    (char)(5150 ^ 5168),
                                    (char)(21381 ^ 21495),
                                    (char)(6329 ^ 6364),
                                    (char)(28807 ^ 28905),
                                    (char)(22461 ^ 22473),
                                    (char)(14589 ^ 14544),
                                    (char)('輔' ^ '轼'),
                                    (char)('뜄' ^ '띫'),
                                    (char)('铉' ^ '钼'),
                                    (char)('뺘' ^ '뻪'),
                                    (char)('\ue7b7' ^ '\ue7c4')
                                 }
                              )
                           );
                        label36:
                        switch (!_jvm_bridge_554(this, var1, this.fun.cfg.getInt(_str_84bcc3(182, 810391333))) ? 585437849 : -1809960713) {
                           case -1809960713:
                              _jvm_bridge_555(
                                 this.fun.store, var2.getOwner(), System.currentTimeMillis() + (long)var4 * (-8221106782662601197L ^ -8221106782661920621L)
                              );
                              FunStore var10000 = this.fun.store;
                              String var10001 = var2.getOwner();
                              Fun var10002 = this.fun;
                              String var10003 = this.fun.cfg.getString(_str_84bcc3(183, 1385562886));
                              Object[] var10004 = new Object[-492437286 ^ -492437288];
                              var10004[-99549821 + 99549821] = _str_84bcc3(66, -2123259391);
                              var10004[(43298776 ^ -43298775) + ((43298776 & -43298775) << 1)] = var1.getName();
                              _jvm_bridge_557(var10000, var10001, _jvm_bridge_556(var10002, var10003, var10004));
                              Fun var5 = this.fun;
                              String var6 = _str_84bcc3(184, -52200127);
                              Object[] var7 = new Object[(206635818 ^ -206635816) + ((206635818 & -206635816) << 1)];
                              var7[-231729601 + 231729601] = _str_84bcc3(169, 967009540);
                              var7[1176966748 ^ 1176966749] = var4;
                              _jvm_bridge_558(var5, var1, var6, var7);
                              _jvm_bridge_559(this.plugin, var2);
                              var2.openStorage(var1);
                              break;
                           case 585437849:
                              var2.openStorage(var1);
                              switch (-1578099777) {
                                 case -1578099777:
                                    break label36;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        switch (1965053631) {
                           case 1965053631:
                              return;
                           default:
                              throw null;
                        }
                     case 1605016648:
                        break;
                     default:
                        throw null;
                  }
               case -623200134:
                  _jvm_bridge_560(this.fun, var1, _str_84bcc3(185, 489375993), new Object[1777497647 ^ 1777497647]);
                  var1.closeInventory();
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_187(
      FunQuests.Def var1, FunStore.Challenge var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7, InventoryClickEvent var8
   ) {
      switch ((1338 * 1339 & 1) != 0 ? -590654498 : -325418986) {
         case -590654498:
            throw null;
         case -325418986:
            switch (_jvm_bridge_561(var1)
                  .equals(
                     new String(
                        new char[]{
                           (char)('ꞔ' ^ 'Ꟑ'),
                           (char)('鉣' ^ '鈦'),
                           (char)(30927 ^ 30851),
                           (char)('ꢱ' ^ '꣸'),
                           (char)('른' ^ '뤮'),
                           (char)('隢' ^ '雧'),
                           (char)('댕' ^ '덇')
                        }
                     )
                  )
               ? 202139945
               : -21291032) {
               case 202139945:
                  switch (var2.doneAt == 0L ? 1619300982 : -1345883109) {
                     case -1345883109:
                        break;
                     case 1619300982:
                        _jvm_bridge_562(this.fun.quests, var3, var4, var5, var8);
                        _jvm_bridge_563(this, var3, var4, var6, var7).open(var3);
                        break;
                     default:
                        throw null;
                  }
               case -21291032:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_188(
      FunQuests.Def var1, FunStore.Quest var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7, InventoryClickEvent var8
   ) {
      switch ((9083 * 9084 & 1) != 0 ? -1273424586 : -1496386007) {
         case -1496386007:
            switch (_jvm_bridge_564(var1)
                  .equals(
                     new String(
                        new char[]{
                           (char)('\uedd2' ^ '\ued96'),
                           (char)(17686 ^ 17747),
                           (char)(17136 ^ 17084),
                           (char)(25226 ^ 25283),
                           (char)('끅' ^ '뀓'),
                           (char)('輫' ^ '轮'),
                           (char)('\ue692' ^ '\ue6c0')
                        }
                     )
                  )
               ? -90884562
               : -597205405) {
               case -90884562:
                  switch (!var2.done ? -1945656996 : -2122403239) {
                     case -2122403239:
                        break;
                     case -1945656996:
                        _jvm_bridge_565(this.fun.quests, var3, var4, var5, var8);
                        _jvm_bridge_566(this, var3, var4, var6, var7).open(var3);
                        break;
                     default:
                        throw null;
                  }
               case -597205405:
                  return;
               default:
                  throw null;
            }
         case -1273424586:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_189(boolean var1, ClanPlayer var2, String var3, Player var4, InventoryClickEvent var5) {
      switch ((9590 * 9591 & 1) != 0 ? -1027373578 : -1047511639) {
         case -1047511639:
            label50:
            switch (!var1 ? 456660811 : -1306295117) {
               case 456660811:
                  label46:
                  switch (var2 != null ? -1554161845 : -1874291191) {
                     case -1874291191:
                        break label50;
                     case -1554161845:
                        switch (var2.getAvailableClanHomes().contains(var3) ? 2077679219 : -1447479280) {
                           case -1447479280:
                              break label50;
                           case 2077679219:
                              break label46;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1306295117:
                  var4.closeInventory();
                  var4.chat(
                     new String(
                           new char[]{
                              (char)(8282 ^ 8309),
                              (char)('댓' ^ '데'),
                              (char)(5699 ^ 5679),
                              (char)(11712 ^ 11681),
                              (char)(19143 ^ 19113),
                              (char)('왑' ^ '왱'),
                              (char)(12874 ^ 12834),
                              (char)('\ue278' ^ '\ue217'),
                              (char)(7435 ^ 7526),
                              (char)(31365 ^ 31456),
                              (char)('풰' ^ '풐')
                           }
                        )
                        + var3
                  );
                  switch (774381042) {
                     case 774381042:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            _jvm_bridge_569(
               var4,
               _jvm_bridge_568(
                     _jvm_bridge_567(this.plugin),
                     new String(
                        new char[]{
                           (char)(17241 ^ 17210),
                           (char)(18966 ^ 19065),
                           (char)(13994 ^ 14023),
                           (char)(4965 ^ 4872),
                           (char)(16062 ^ 16095),
                           (char)(16135 ^ 16233),
                           (char)(15553 ^ 15525),
                           (char)(30469 ^ 30507),
                           (char)(31512 ^ 31611),
                           (char)(12349 ^ 12369),
                           (char)('쏳' ^ '쎒'),
                           (char)('郷' ^ '邙'),
                           (char)('\udcf1' ^ '\udcdf'),
                           (char)('趢' ^ '跊'),
                           (char)(6834 ^ 6877),
                           (char)('\udade' ^ '\udab3'),
                           (char)('뚻' ^ '뛞'),
                           (char)(31177 ^ 31207),
                           (char)(25653 ^ 25691),
                           (char)('흝' ^ '휲'),
                           (char)(13974 ^ 14011),
                           (char)('뗚' ^ '떪'),
                           (char)(21459 ^ 21430),
                           (char)(28289 ^ 28403),
                           (char)(17841 ^ 17884)
                        }
                     )
                  )
                  .replace(_str_84bcc3(186, -1082890800), var3)
            );
            return;
         case -1027373578:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_190(Runnable var0, InventoryClickEvent var1) {
      switch ((6951 * 6952 & 1) != 0 ? 1065976001 : 4416265) {
         case 4416265:
            var0.run();
            return;
         case 1065976001:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_191(Runnable var0, InventoryClickEvent var1) {
      switch ((2461 * 2462 & 1) != 0 ? -2018195060 : -1411683631) {
         case -2018195060:
            throw null;
         case -1411683631:
            var0.run();
            return;
         default:
            throw null;
      }
   }

   private void _native_api_192(Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      switch ((3427 * 3428 & 1) != 0 ? -1168470635 : 1304475494) {
         case -1168470635:
            throw null;
         case 1304475494:
            _jvm_bridge_570(this, var1, var2, var3, var4, var5).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_193(Clan var1, int var2, Player var3, ClanSetting var4, boolean var5, int var6, Runnable var7) {
      switch ((1311 * 1312 & 1) != 0 ? -1223243683 : 1803944096) {
         case -1223243683:
            throw null;
         case 1803944096:
            switch (!var1.isDeleted() ? 1697746113 : -2076003502) {
               case 1697746113:
                  switch (var2 <= _jvm_bridge_571(var1.getSetting()) ? 1514962724 : 190196374) {
                     case 190196374:
                        switch (!_jvm_bridge_573(this, var3, _jvm_bridge_572(var4)) ? 1240661386 : 1504150813) {
                           case 1240661386:
                              var3.closeInventory();
                              switch (1430160526) {
                                 case 1430160526:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1504150813:
                              var1.addExp(Math.max((232922219 ^ -232922219) + ((232922219 & -232922219) << 1), _jvm_bridge_574(var4) - var1.getExp()));
                              Fun var10000 = this.fun;
                              String var10002 = new String(
                                 new char[]{
                                    (char)(6776 ^ 6676),
                                    (char)(31285 ^ 31312),
                                    (char)('隗' ^ '雡'),
                                    (char)(17702 ^ 17731),
                                    (char)('钢' ^ '铎'),
                                    (char)('삻' ^ '삖'),
                                    (char)('먆' ^ '멤'),
                                    (char)(5354 ^ 5253),
                                    (char)(22898 ^ 22791),
                                    (char)(19696 ^ 19607),
                                    (char)(30783 ^ 30807),
                                    (char)('\ueb45' ^ '\ueb31')
                                 }
                              );
                              Object[] var10003 = new Object[(133674965 ^ -133674963) + ((133674965 & -133674963) << 1)];
                              var10003[1109975144 ^ 1109975144] = new String(
                                 new char[]{(char)('騪' ^ '驆'), (char)(12107 ^ 12078), (char)('\udca3' ^ '\udcd5'), (char)('诂' ^ '讧'), (char)('駊' ^ '馦')}
                              );
                              var10003[-184275881 ^ -184275882] = var2;
                              _jvm_bridge_575(var10000, var3, var10002, var10003);
                              _jvm_bridge_576(this, var3, var1, var5, var6, var7).open(var3);
                              return;
                           default:
                              throw null;
                        }
                     case 1514962724:
                        break;
                     default:
                        throw null;
                  }
               case -2076003502:
                  var3.closeInventory();
                  switch (1841777310) {
                     case 1841777310:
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

   private void _native_api_194(Player var1, Clan var2, boolean var3, int var4, Runnable var5, InventoryClickEvent var6) {
      switch ((7984 * 7985 & 1) != 0 ? 1746951250 : 283751684) {
         case 283751684:
            _jvm_bridge_577(this, var1, var2, var3, var4 - (-157040246 + 157040247), var5).open(var1);
            return;
         case 1746951250:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_195(Player var1, Clan var2, boolean var3, int var4, Runnable var5, InventoryClickEvent var6) {
      switch ((6899 * 6900 & 1) != 0 ? 479153981 : 1925321414) {
         case 479153981:
            throw null;
         case 1925321414:
            _jvm_bridge_578(this, var1, var2, var3, var4 + (-675424272 ^ -675424271), var5).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_196(Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6, InventoryClickEvent var7) {
      switch ((3617 * 3618 & 1) != 0 ? 17810745 : -144841966) {
         case -144841966:
            _jvm_bridge_579(this, var1, var2, var3, var4, var5, var6);
            return;
         case 17810745:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_197(Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6, InventoryClickEvent var7) {
      switch ((8109 * 8110 & 1) != 0 ? 111717350 : 2108840501) {
         case 111717350:
            throw null;
         case 2108840501:
            _jvm_bridge_580(this, var1, var2, var3, var4, var5 + (23401679 ^ -23401678) + ((23401679 & -23401678) << 1), var6).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_198(Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6, InventoryClickEvent var7) {
      switch ((8097 * 8098 & 1) != 0 ? -1496186474 : 2115242370) {
         case -1496186474:
            throw null;
         case 2115242370:
            _jvm_bridge_581(this, var1, var2, var3, var4, var5 - ((254788176 ^ -254788175) + ((254788176 & -254788175) << 1)), var6).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_199(Player var1, boolean var2, String var3, String var4, Clan var5, int var6, Runnable var7, InventoryClickEvent var8) {
      switch ((9662 * 9663 & 1) != 0 ? 2063519760 : 1530117449) {
         case 1530117449:
            ClanPlayer var9 = _jvm_bridge_582(this.plugin).getPlayer(var1);
            label64:
            switch (!var2 ? 926833419 : -926758768) {
               case 926833419:
                  label60:
                  switch (var9 != null ? -1991460016 : 1717107865) {
                     case -1991460016:
                        switch (var9.hasPermission(ClanPermission.TOGGLE_MEMBER_PERMISSION) ? 1131714086 : -634746166) {
                           case -634746166:
                              break label64;
                           case 1131714086:
                              break label60;
                           default:
                              throw null;
                        }
                     case 1717107865:
                        break label64;
                     default:
                        throw null;
                  }
               case -926758768:
                  _jvm_bridge_584(this, var3, var4, ((switch (!_jvm_bridge_583(this, var3, var5, var4) ? 357356837 : -96078308) {
                     case -96078308 -> -123823318 + 123823318;
                     case 357356837 -> {
                        yield (227851799 ^ -227851798) + ((227851799 & -227851798) << 1);
                        switch (1900995522) {
                           case 1900995522:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }) != 0));
                  _jvm_bridge_585(this, var1, var5, var2, var3, var6, var7).open(var1);
                  switch (-1726222659) {
                     case -1726222659:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            var1.closeInventory();
            return;
         case 2063519760:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_200(Throwable var0) {
      switch ((5594 * 5595 & 1) != 0 ? -1364671763 : -1766362045) {
         case -1766362045:
            _jvm_bridge_587(_jvm_bridge_586())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(5695 ^ 4609),
                        (char)('줁' ^ '쵉'),
                        (char)(23427 ^ 24507),
                        (char)(18795 ^ 19802),
                        (char)(24575 ^ 23493),
                        (char)('\udc22' ^ '\ud812'),
                        (char)('輵' ^ '輕'),
                        (char)(30175 ^ 29155),
                        (char)('鱎' ^ '须'),
                        (char)('텻' ^ '핆'),
                        (char)('駃' ^ '鶍'),
                        (char)('쩞' ^ '쩾'),
                        (char)(25743 ^ 24757),
                        (char)('썢' ^ '읙'),
                        (char)('訠' ^ '踐'),
                        (char)('긑' ^ 'ꨬ'),
                        (char)(6171 ^ 7211)
                     }
                  ),
                  var0
               );
            return null;
         case -1364671763:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_201(String var0, ClanPermission var1, boolean var2, ClansDao var3) {
      switch ((9190 * 9191 & 1) != 0 ? -1758896975 : 677530795) {
         case -1758896975:
            throw null;
         case 677530795:
            var3.updatePermission(var0, _jvm_bridge_588(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_202(Clan var1, String var2, Player var3, boolean var4, InventoryClickEvent var5) {
      switch ((4325 * 4326 & 1) != 0 ? 607096161 : -938642030) {
         case -938642030:
            _jvm_bridge_590(_jvm_bridge_589(this.plugin), var1, var2, var3, var4).open(var3);
            return;
         case 607096161:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_203(Player var1, Clan var2, boolean var3, String var4, Runnable var5, InventoryClickEvent var6) {
      switch ((7540 * 7541 & 1) != 0 ? 1828918586 : 415874544) {
         case 415874544:
            _jvm_bridge_591(this, var1, var2, var3, var4, -10102510 + 10102511, var5).open(var1);
            return;
         case 1828918586:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_204(Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      switch ((7492 * 7493 & 1) != 0 ? -160000389 : 958905023) {
         case -160000389:
            throw null;
         case 958905023:
            _jvm_bridge_592(this, var1, var2, var3, var4, var5).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_205(boolean var1, Player var2, Clan var3, String var4, boolean var5, Runnable var6, InventoryClickEvent var7) {
      switch ((9745 * 9746 & 1) != 0 ? -1893814269 : 273503722) {
         case -1893814269:
            throw null;
         case 273503722:
            switch (!var1 ? -40391276 : -1956506984) {
               case -1956506984:
                  _jvm_bridge_596(_jvm_bridge_594(this.plugin), var3, var4, _jvm_bridge_595(this, var2, var3, var5, var4, var6)).open(var2);
                  return;
               case -40391276:
                  _jvm_bridge_593(
                     this.fun,
                     var2,
                     new String(
                        new char[]{
                           (char)('풵' ^ '퓒'),
                           (char)(29219 ^ 29263),
                           (char)(8194 ^ 8301),
                           (char)('쵢' ^ '촕'),
                           (char)('\ue9d2' ^ '\ue9ff'),
                           (char)('\ueabe' ^ '\uead2'),
                           (char)(27372 ^ 27267),
                           (char)('찿' ^ '챜'),
                           (char)('튋' ^ '틠'),
                           (char)('蓣' ^ '蒆'),
                           (char)('臖' ^ '膲')
                        }
                     ),
                     new Object[(211784361 ^ -211784361) + ((211784361 & -211784361) << 1)]
                  );
                  switch (1712759502) {
                     case 1712759502:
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

   private Menu _native_api_206(Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      switch ((2952 * 2953 & 1) != 0 ? 1739766903 : -1973858638) {
         case -1973858638:
            return _jvm_bridge_597(this, var1, var2, var3, var4, var5);
         case 1739766903:
            throw null;
         default:
            throw null;
      }
   }

   private static PlayerEntry _native_api_207(String var0, ClansDao var1) {
      switch ((8709 * 8710 & 1) != 0 ? 1883079226 : 1325615268) {
         case 1325615268:
            return var1.getPlayer(var0);
         case 1883079226:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_208(Player var1, Clan var2, boolean var3, String var4, Runnable var5, InventoryClickEvent var6) {
      switch ((5033 * 5034 & 1) != 0 ? -2045578606 : -1021698219) {
         case -2045578606:
            throw null;
         case -1021698219:
            _jvm_bridge_598(this, var1, var2, var3, var4, var5).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_209(Player var1, Clan var2, boolean var3, Runnable var4) {
      switch ((7597 * 7598 & 1) != 0 ? -917135638 : -185998942) {
         case -917135638:
            throw null;
         case -185998942:
            _jvm_bridge_599(this, var1, var2, var3, var4).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_210(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((2256 * 2257 & 1) != 0 ? 1994859877 : 613427424) {
         case 613427424:
            switch (!_jvm_bridge_600(this.fun, var1) ? -1017879842 : -1133623200) {
               case -1017879842:
                  int var6 = switch (!_jvm_bridge_601(this.fun.store, var2.getOwner()) ? -761594938 : 392881786) {
                     case -761594938 -> {
                        yield -35020917 + 35020918;
                        switch (1977673297) {
                           case 1977673297:
                           default:
                              throw null;
                        }
                     }
                     case 392881786 -> (215456227 ^ -215456227) + ((215456227 & -215456227) << 1);
                     default -> throw null;
                  };
                  _jvm_bridge_602(this.fun.store, var2.getOwner(), (boolean)var6);
                  _jvm_bridge_603(this.fun);

                  FunStore var8 = this.fun.store;
                  String var10001 = var2.getOwner();
                  Fun var10002 = this.fun;
                  FileConfiguration var10003 = this.fun.cfg;

                  String var7 = switch (var6 != 0 ? -1513044612 : 251728867) {
                     case -1513044612 -> {
                        yield new String(new char[]{(char)('鉯' ^ '鈇'), (char)('馺' ^ '駓'), (char)('톭' ^ '퇉'), (char)(23143 ^ 23042)});
                        switch (988700330) {
                           case 988700330:
                           default:
                              throw null;
                        }
                     }
                     case 251728867 -> new String(new char[]{(char)('錌' ^ '鍿'), (char)(6805 ^ 6909), (char)(4356 ^ 4459), (char)(10126 ^ 10233)});
                     default -> throw null;
                  };
                  Object var12;
                  ((Object[])var12)[-216650712 + 216650712] = _str_84bcc3(66, -2123259391);
                  ((Object[])var12)[-314367301 ^ -314367302] = var1.getName();
                  Object var11;
                  _jvm_bridge_605(var8, var10001, _jvm_bridge_604(var10002, (String)var11, (Object[])var12));

                  var10003.getString(
                     new String(
                           new char[]{
                              (char)('멁' ^ '먩'),
                              (char)('\ue617' ^ '\ue67e'),
                              (char)(23129 ^ 23082),
                              (char)(31969 ^ 31893),
                              (char)(32589 ^ 32546),
                              (char)('鲗' ^ '鳥'),
                              (char)(24167 ^ 24094),
                              (char)('薯' ^ '薁'),
                              (char)('脵' ^ '腁'),
                              (char)(20866 ^ 20967),
                              (char)(14931 ^ 14891),
                              (char)('躬' ^ '軘'),
                              (char)('\ueaee' ^ '\uea9d'),
                              (char)('闬' ^ '闂')
                           }
                        )
                        + var7
                  );
                  var12 = new Object[-1745402303 ^ -1745402301];
                  _jvm_bridge_606(this.fun, var1, switch (var6 != 0 ? 1674255070 : -417736451) {
                     case -417736451 -> _str_84bcc3(188, 2072060953);
                     case 1674255070 -> {
                        yield _str_84bcc3(187, -642192766);
                        switch (-1706047611) {
                           case -1706047611:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }, new Object[-4041601 + 4041601]);
                  _jvm_bridge_607(this, var1, var2, var3, var4).open(var1);
               case -1133623200:
                  return;
               default:
                  throw null;
            }
         case 1994859877:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_211(Clan var0, Player var1, InventoryClickEvent var2) {
      switch ((8498 * 8499 & 1) != 0 ? 38271092 : 1509576484) {
         case 38271092:
            throw null;
         case 1509576484:
            var0.openStorage(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_212(ClanSetting var1, Player var2, Clan var3, boolean var4, InventoryClickEvent var5) {
      switch ((625 * 626 & 1) != 0 ? -2083188288 : -1869440420) {
         case -2083188288:
            throw null;
         case -1869440420:
            switch (!_jvm_bridge_608(var1) ? -162519268 : -1790837398) {
               case -1790837398:
                  _jvm_bridge_612(_jvm_bridge_610(this.plugin), var3, _jvm_bridge_611(this, var2, var3, var4)).open(var2);
                  return;
               case -162519268:
                  _jvm_bridge_609(
                     this.fun,
                     var2,
                     new String(
                        new char[]{
                           (char)('\ude89' ^ '\udeee'),
                           (char)(22174 ^ 22258),
                           (char)(23996 ^ 24019),
                           (char)(26975 ^ 26920),
                           (char)(8807 ^ 8778),
                           (char)(8147 ^ 8127),
                           (char)(10881 ^ 10990),
                           (char)('貶' ^ '賕'),
                           (char)(23663 ^ 23556),
                           (char)(10148 ^ 10177),
                           (char)('댎' ^ '덪')
                        }
                     ),
                     new Object[-743566292 ^ -743566292]
                  );
                  switch (2119784584) {
                     case 2119784584:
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

   private Menu _native_api_213(Player var1, Clan var2, boolean var3) {
      switch ((3326 * 3327 & 1) != 0 ? 2025062744 : -195526832) {
         case -195526832:
            return _jvm_bridge_613(this, var1, var2, var3);
         case 2025062744:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_214(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((8604 * 8605 & 1) != 0 ? -9733926 : -1236087312) {
         case -1236087312:
            _jvm_bridge_614(this, var1, var2, var3, var4).open(var1);
            return;
         case -9733926:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_215(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((8787 * 8788 & 1) != 0 ? 1522203699 : -18654322) {
         case -18654322:
            _jvm_bridge_615(this, var1, var2, var3, var4).open(var1);
            return;
         case 1522203699:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_216(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((6053 * 6054 & 1) != 0 ? -287588548 : -773320033) {
         case -773320033:
            _jvm_bridge_616(this, var1, var2, var3, var4).open(var1);
            return;
         case -287588548:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_217(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((3962 * 3963 & 1) != 0 ? -1022585681 : -1040864737) {
         case -1040864737:
            _jvm_bridge_617(this, var1, var2, var3, var4).open(var1);
            return;
         case -1022585681:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_218(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((5538 * 5539 & 1) != 0 ? -1864793390 : -1285543488) {
         case -1864793390:
            throw null;
         case -1285543488:
            _jvm_bridge_618(this, var1, var2, var3, -55884029 + 55884030, var4).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_219(Player var1, Clan var2, boolean var3, Runnable var4, InventoryClickEvent var5) {
      switch ((3979 * 3980 & 1) != 0 ? -541515441 : 250587682) {
         case -541515441:
            throw null;
         case 250587682:
            _jvm_bridge_619(this, var1, var2, var3, var4).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_220(Player var1, Clan var2, boolean var3) {
      switch ((3644 * 3645 & 1) != 0 ? -1221639842 : -759833933) {
         case -1221639842:
            throw null;
         case -759833933:
            _jvm_bridge_620(this, var1, var2, var3).open(var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_221(Runnable var0, Player var1, InventoryClickEvent var2) {
      switch ((6855 * 6856 & 1) != 0 ? 878208231 : -372769017) {
         case -372769017:
            switch (var0 == null ? 1516878607 : 1905997692) {
               case 1516878607:
                  var1.closeInventory();
                  switch (-879041356) {
                     case -879041356:
                        return;
                     default:
                        throw null;
                  }
               case 1905997692:
                  var0.run();
                  return;
               default:
                  throw null;
            }
         case 878208231:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_222(InventoryClickEvent var0) {
   }

   private static void _native_api_223(InventoryClickEvent var0) {
      switch ((5816 * 5817 & 1) != 0 ? -36000789 : -1093639897) {
         case -1093639897:
            var0.setCancelled(((-1452921908 ^ -1452921907) != 0));
            return;
         case -36000789:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_224() {
      return var0 -> _native_api_223(var0);
   }

   private static Consumer _jvm_bridge_225() {
      return var0 -> _native_api_222(var0);
   }

   private static Consumer _jvm_bridge_226(Runnable var0, Player var1) {
      return var2 -> _native_api_221(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_227(FunUi var0, Player var1, Clan var2, boolean var3) {
      return () -> this._native_api_220(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_228(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_219(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_229(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_218(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_230(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_217(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_231(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_216(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_232(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_215(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_233(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_214(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_234(FunUi var0, ClanSetting var1, Player var2, Clan var3, boolean var4) {
      return var5 -> this._native_api_212(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_235(Clan var0, Player var1) {
      return var2 -> _native_api_211(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_236(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var5 -> this._native_api_210(var1, var2, var3, var4, var5);
   }

   private static Runnable _jvm_bridge_237(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return () -> this._native_api_209(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_238(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return var6 -> this._native_api_208(var1, var2, var3, var4, var5, var6);
   }

   private static ExtensionCallback _jvm_bridge_239(String var0) {
      return var1 -> _native_api_207(var0, var1);
   }

   private static Consumer _jvm_bridge_240(FunUi var0, boolean var1, Player var2, Clan var3, String var4, boolean var5, Runnable var6) {
      return var7 -> this._native_api_205(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Runnable _jvm_bridge_241(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return () -> this._native_api_204(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_242(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return var6 -> this._native_api_203(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_243(FunUi var0, Clan var1, String var2, Player var3, boolean var4) {
      return var5 -> this._native_api_202(var1, var2, var3, var4, var5);
   }

   private static ExtensionConsumer _jvm_bridge_244(String var0, ClanPermission var1, boolean var2) {
      return var3 -> _native_api_201(var0, var1, var2, var3);
   }

   private static Function _jvm_bridge_245() {
      return var0 -> _native_api_200(var0);
   }

   private static Consumer _jvm_bridge_246(FunUi var0, Player var1, boolean var2, String var3, String var4, Clan var5, int var6, Runnable var7) {
      return var8 -> this._native_api_199(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static Consumer _jvm_bridge_247(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return var7 -> this._native_api_198(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Consumer _jvm_bridge_248(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return var7 -> this._native_api_197(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Consumer _jvm_bridge_249(FunUi var0, Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6) {
      return var7 -> this._native_api_196(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Consumer _jvm_bridge_250(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var6 -> this._native_api_195(var1, var2, var3, var4, var5, var6);
   }

   private static Consumer _jvm_bridge_251(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var6 -> this._native_api_194(var1, var2, var3, var4, var5, var6);
   }

   private static Runnable _jvm_bridge_252(FunUi var0, Clan var1, int var2, Player var3, ClanSetting var4, boolean var5, int var6, Runnable var7) {
      return () -> this._native_api_193(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Runnable _jvm_bridge_253(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return () -> this._native_api_192(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_254(Runnable var0) {
      return var1 -> _native_api_191(var0, var1);
   }

   private static Consumer _jvm_bridge_255(Runnable var0) {
      return var1 -> _native_api_190(var0, var1);
   }

   private static Consumer _jvm_bridge_256(FunUi var0, boolean var1, ClanPlayer var2, String var3, Player var4) {
      return var5 -> this._native_api_189(var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_257(FunUi var0, FunQuests.Def var1, FunStore.Quest var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7) {
      return var8 -> this._native_api_188(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static Consumer _jvm_bridge_258(
      FunUi var0, FunQuests.Def var1, FunStore.Challenge var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7
   ) {
      return var8 -> this._native_api_187(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static Runnable _jvm_bridge_259(FunUi var0, Player var1, Clan var2) {
      return () -> this._native_api_186(var1, var2);
   }

   private static Runnable _jvm_bridge_260(Clan var0, Player var1) {
      return () -> _native_api_185(var0, var1);
   }

   private static Supplier _jvm_bridge_261(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return () -> this._native_api_206(var1, var2, var3, var4, var5);
   }

   private static Supplier _jvm_bridge_262(FunUi var0, Player var1, Clan var2, boolean var3) {
      return () -> this._native_api_213(var1, var2, var3);
   }

   private static Component _jvm_bridge_263(FunUi var0, String var1, Player var2, int var3, Map var4) {
      return var0.title(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_264(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static Component _jvm_bridge_265(FunUi var0, String var1) {
      return var0.noItalic(var1);
   }

   private static void _jvm_bridge_266(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static void _jvm_bridge_267(FunUi var0, ItemMeta var1, float var2) {
      var0.setCmd(var1, var2);
   }

   private static String _jvm_bridge_268(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static Component _jvm_bridge_269(FunUi var0, String var1) {
      return var0.noItalic(var1);
   }

   private static ItemStack _jvm_bridge_270(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static String _jvm_bridge_271(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static Component _jvm_bridge_272(FunUi var0, String var1) {
      return var0.noItalic(var1);
   }

   private static void _jvm_bridge_273(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static void _jvm_bridge_274(FunUi var0, ItemMeta var1, float var2) {
      var0.setCmd(var1, var2);
   }

   private static MenuManager _jvm_bridge_275(ClansPlugin var0) {
      return var0.getMenuManager();
   }

   private static Consumer _jvm_bridge_276() {
      return _lambda_bridge_84();
   }

   private static Component _jvm_bridge_277(Player var0, Component var1) {
      return ThemeMessages.renderComponent(var0, var1);
   }

   private static Component _jvm_bridge_278(Player var0, Component var1) {
      return ThemeMessages.renderComponent(var0, var1);
   }

   private static MenuManager _jvm_bridge_279(ClansPlugin var0) {
      return var0.getMenuManager();
   }

   private static Consumer _jvm_bridge_280() {
      return _lambda_bridge_85();
   }

   private static ItemStack _jvm_bridge_281(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static Consumer _jvm_bridge_282(Runnable var0, Player var1) {
      return _lambda_bridge_86(var0, var1);
   }

   private static void _jvm_bridge_283(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ClanSetting _jvm_bridge_284(Fun var0, ClanSetting var1) {
      return var0.nextLevel(var1);
   }

   private static int _jvm_bridge_285(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_286(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_287(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_288(ClanSetting var0) {
      return var0.lvl();
   }

   private static String _jvm_bridge_289(FunUi var0, int var1, int var2) {
      return var0.bar(var1, var2);
   }

   private static String _jvm_bridge_290(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_291(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_292(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_293(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_294(Fun var0, String var1) {
      return var0.legacyToMini(var1);
   }

   private static int _jvm_bridge_295(ClanSetting var0) {
      return var0.membersCount();
   }

   private static int _jvm_bridge_296(Fun var0, Clan var1) {
      return var0.storageOpen(var1);
   }

   private static int _jvm_bridge_297(Fun var0, String var1) {
      return var0.placeOf(var1);
   }

   private static String _jvm_bridge_298(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static List _jvm_bridge_299(Fun var0) {
      return var0.topVisible();
   }

   private static long _jvm_bridge_300(Fun.TopRow var0) {
      return var0.balance();
   }

   private static String _jvm_bridge_301(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_302(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static String _jvm_bridge_303(Fun var0, String var1) {
      return var0.plain(var1);
   }

   private static Component _jvm_bridge_304(FunUi var0, String var1, Player var2, int var3, Map var4) {
      return var0.title(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_305(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_306(FunUi var0, Player var1, Clan var2, boolean var3) {
      return _lambda_bridge_87(var0, var1, var2, var3);
   }

   private static void _jvm_bridge_307(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_308(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_88(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_309(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_310(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_89(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_311(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_312(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_90(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_313(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_314(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_91(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_315(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_316(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_92(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_317(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_318(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_93(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_319(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_320(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static boolean _jvm_bridge_321(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static void _jvm_bridge_322(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_323(FunUi var0, ClanSetting var1, Player var2, Clan var3, boolean var4) {
      return _lambda_bridge_94(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_324(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ClanPlayerManager _jvm_bridge_325(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static Consumer _jvm_bridge_326(Clan var0, Player var1) {
      return _lambda_bridge_95(var0, var1);
   }

   private static void _jvm_bridge_327(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_328(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_329(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_330(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_331(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static List _jvm_bridge_332(Fun var0) {
      return var0.topVisible();
   }

   private static String _jvm_bridge_333(Fun.TopRow var0) {
      return var0.name();
   }

   private static String _jvm_bridge_334(Fun var0, String var1) {
      return var0.legacyToMini(var1);
   }

   private static String _jvm_bridge_335(Fun.TopRow var0) {
      return var0.clanId();
   }

   private static int _jvm_bridge_336(Fun.TopRow var0) {
      return var0.exp();
   }

   private static ClanSetting _jvm_bridge_337(Fun var0, int var1) {
      return var0.levelByExp(var1);
   }

   private static int _jvm_bridge_338(ClanSetting var0) {
      return var0.lvl();
   }

   private static long _jvm_bridge_339(Fun.TopRow var0) {
      return var0.balance();
   }

   private static String _jvm_bridge_340(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static int _jvm_bridge_341(Fun.TopRow var0) {
      return var0.members();
   }

   private static String _jvm_bridge_342(Fun.TopRow var0) {
      return var0.clanId();
   }

   private static ItemStack _jvm_bridge_343(FunUi var0, String var1, ConfigurationSection var2, Map var3) {
      return var0.head(var1, var2, var3);
   }

   private static ItemStack _jvm_bridge_344(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_345(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_346(FunUi var0, Player var1, Clan var2) {
      return var0.isOwner(var1, var2);
   }

   private static boolean _jvm_bridge_347(FunStore var0, String var1) {
      return var0.isHidden(var1);
   }

   private static ItemStack _jvm_bridge_348(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_349(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_350(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_96(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_351(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_352(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_353(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_354(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_355(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return _lambda_bridge_97(var0, var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_356(FunUi var0, String var1, ConfigurationSection var2, Map var3) {
      return var0.head(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_357(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return _lambda_bridge_98(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_358(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_359(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static Permissible _jvm_bridge_360() {
      return allPerms();
   }

   private static ClanPlayerManager _jvm_bridge_361(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static JdbiExecutor _jvm_bridge_362(ClansPlugin var0) {
      return var0.executor();
   }

   private static ExtensionCallback _jvm_bridge_363(String var0) {
      return _lambda_bridge_99(var0);
   }

   private static Permissible _jvm_bridge_364() {
      return noPerms();
   }

   private static Component _jvm_bridge_365(FunUi var0, String var1, Player var2, int var3, Map var4) {
      return var0.title(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_366(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static FunStore.Stats _jvm_bridge_367(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static Permissible _jvm_bridge_368(FunUi var0, String var1, Clan var2) {
      return var0.permsOf(var1, var2);
   }

   private static ClanPermission _jvm_bridge_369(String var0) {
      return ClanPermission.valueOf(var0);
   }

   private static String _jvm_bridge_370(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static boolean _jvm_bridge_371(FunUi var0, String var1, Clan var2, String var3) {
      return var0.permOn(var1, var2, var3);
   }

   private static String _jvm_bridge_372(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static String _jvm_bridge_373(Fun var0, long var1) {
      return var0.duration(var1);
   }

   private static String _jvm_bridge_374(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_375(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static ItemStack _jvm_bridge_376(FunUi var0, String var1, ConfigurationSection var2, Map var3) {
      return var0.head(var1, var2, var3);
   }

   private static void _jvm_bridge_377(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_378(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static ItemStack _jvm_bridge_379(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_380(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static ClanPlayerManager _jvm_bridge_381(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static Consumer _jvm_bridge_382(FunUi var0, boolean var1, Player var2, Clan var3, String var4, boolean var5, Runnable var6) {
      return _lambda_bridge_100(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_383(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ClanPlayerManager _jvm_bridge_384(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static Runnable _jvm_bridge_385(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return _lambda_bridge_101(var0, var1, var2, var3, var4, var5);
   }

   private static Consumer _jvm_bridge_386(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return _lambda_bridge_102(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_387(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_388(FunUi var0, Clan var1, String var2, Player var3, boolean var4) {
      return _lambda_bridge_103(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_389(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_390(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_391(FunStore var0, String var1) {
      return var0.getMeta(var1);
   }

   private static Permissible _jvm_bridge_392(FunUi var0, String var1, Clan var2) {
      return var0.permsOf(var1, var2);
   }

   private static ClanPermission _jvm_bridge_393(String var0) {
      return ClanPermission.valueOf(var0);
   }

   private static void _jvm_bridge_394(FunStore var0, String var1, String var2) {
      var0.setMeta(var1, var2);
   }

   private static ClanPermission _jvm_bridge_395(String var0) {
      return ClanPermission.valueOf(var0);
   }

   private static ClanPlayerManager _jvm_bridge_396(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static JdbiExecutor _jvm_bridge_397(ClansPlugin var0) {
      return var0.executor();
   }

   private static ExtensionConsumer _jvm_bridge_398(String var0, ClanPermission var1, boolean var2) {
      return _lambda_bridge_104(var0, var1, var2);
   }

   private static Function _jvm_bridge_399() {
      return _lambda_bridge_105();
   }

   private static List _jvm_bridge_400() {
      return _f_7a8449();
   }

   private static Component _jvm_bridge_401(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_402(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static List _jvm_bridge_403() {
      return _f_549181();
   }

   private static boolean _jvm_bridge_404(FunUi var0, String var1, Clan var2, String var3) {
      return var0.permOn(var1, var2, var3);
   }

   private static String _jvm_bridge_405(FunUi var0, String var1) {
      return var0.permName(var1);
   }

   private static ItemStack _jvm_bridge_406(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_407(FunUi var0, ItemMeta var1, float var2) {
      var0.setCmd(var1, var2);
   }

   private static Consumer _jvm_bridge_408(FunUi var0, Player var1, boolean var2, String var3, String var4, Clan var5, int var6, Runnable var7) {
      return _lambda_bridge_106(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private static void _jvm_bridge_409(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_410(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return _lambda_bridge_107(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_411(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_412(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return _lambda_bridge_108(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_413(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_414(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_415(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_416(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static ClanSetting _jvm_bridge_417(Fun var0, ClanSetting var1) {
      return var0.nextLevel(var1);
   }

   private static int _jvm_bridge_418(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_419(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_420(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_421(ClanSetting var0) {
      return var0.lvl();
   }

   private static String _jvm_bridge_422(FunUi var0, int var1, int var2) {
      return var0.bar(var1, var2);
   }

   private static String _jvm_bridge_423(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_424(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_425(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static void _jvm_bridge_426(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static int _jvm_bridge_427(Fun var0) {
      return var0.maxLevel();
   }

   private static ItemStack _jvm_bridge_428(FunUi var0, int var1, Clan var2, ClanSetting var3, int var4) {
      return var0.levelItem(var1, var2, var3, var4);
   }

   private static int _jvm_bridge_429(ClanSetting var0) {
      return var0.lvl();
   }

   private static Consumer _jvm_bridge_430(FunUi var0, Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6) {
      return _lambda_bridge_109(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_431(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_432(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return _lambda_bridge_110(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_433(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slotPage(var1, var2, var3, var4);
   }

   private static Consumer _jvm_bridge_434(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return _lambda_bridge_111(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_435(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slotPage(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_436(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_437(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static ClanSetting _jvm_bridge_438(Fun var0, int var1) {
      return var0.level(var1);
   }

   private static ClanSetting _jvm_bridge_439(Fun var0, int var1) {
      return var0.level(var1);
   }

   private static int _jvm_bridge_440(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_441(ClanSetting var0) {
      return var0.lvl();
   }

   private static String _jvm_bridge_442(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static int _jvm_bridge_443(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_444(ClanSetting var0) {
      return var0.exp();
   }

   private static String _jvm_bridge_445(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static long _jvm_bridge_446(ClanSetting var0) {
      return var0.balanceLimit();
   }

   private static String _jvm_bridge_447(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static int _jvm_bridge_448(ClanSetting var0) {
      return var0.passPrice();
   }

   private static int _jvm_bridge_449(ClanSetting var0) {
      return var0.passPrice();
   }

   private static String _jvm_bridge_450(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static String _jvm_bridge_451(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static int _jvm_bridge_452(ClanSetting var0) {
      return var0.storageSize();
   }

   private static int _jvm_bridge_453(ClanSetting var0) {
      return var0.storageSize();
   }

   private static int _jvm_bridge_454(ClanSetting var0) {
      return var0.homeCount();
   }

   private static int _jvm_bridge_455(ClanSetting var0) {
      return var0.homeCount();
   }

   private static int _jvm_bridge_456(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static int _jvm_bridge_457(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static boolean _jvm_bridge_458(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static boolean _jvm_bridge_459(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static List _jvm_bridge_460(ClanSetting var0) {
      return var0.availableColors();
   }

   private static List _jvm_bridge_461(ClanSetting var0) {
      return var0.availableColors();
   }

   private static String _jvm_bridge_462(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static double _jvm_bridge_463(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_464(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_465(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_466(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_467(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static String _jvm_bridge_468(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static int _jvm_bridge_469(ClanSetting var0) {
      return var0.chargesEach();
   }

   private static int _jvm_bridge_470(ClanSetting var0) {
      return var0.chargesEach();
   }

   private static String _jvm_bridge_471(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static int _jvm_bridge_472(ClanSetting var0) {
      return var0.passPrice();
   }

   private static String _jvm_bridge_473(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static String _jvm_bridge_474(String var0, Map var1) {
      return sub(var0, var1);
   }

   private static Component _jvm_bridge_475(FunUi var0, String var1) {
      return var0.noItalic(var1);
   }

   private static void _jvm_bridge_476(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static void _jvm_bridge_477(FunUi var0, ItemMeta var1, float var2) {
      var0.setCmd(var1, var2);
   }

   private static boolean _jvm_bridge_478(FunUi var0, Player var1, Clan var2) {
      return var0.isOwner(var1, var2);
   }

   private static void _jvm_bridge_479(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static ClanSetting _jvm_bridge_480(Fun var0, int var1) {
      return var0.level(var1);
   }

   private static int _jvm_bridge_481(ClanSetting var0) {
      return var0.passPrice();
   }

   private static Component _jvm_bridge_482(FunUi var0, String var1, Player var2, int var3, Map var4) {
      return var0.title(var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_483(FunUi var0, Clan var1, int var2, Player var3, ClanSetting var4, boolean var5, int var6, Runnable var7) {
      return _lambda_bridge_112(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private static Runnable _jvm_bridge_484(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return _lambda_bridge_113(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_485(FunUi var0, Component var1, Player var2, Runnable var3, Runnable var4) {
      var0.confirm(var1, var2, var3, var4);
   }

   private static PlayerPointsAPI _jvm_bridge_486(ClansPlugin var0) {
      return var0.getPlayerPointsApi();
   }

   private static boolean _jvm_bridge_487(PlayerPointsAPI var0, UUID var1, int var2) {
      return var0.take(var1, var2);
   }

   private static void _jvm_bridge_488(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_489(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Menu _jvm_bridge_490(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static ItemStack _jvm_bridge_491(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static Consumer _jvm_bridge_492(Runnable var0) {
      return _lambda_bridge_114(var0);
   }

   private static void _jvm_bridge_493(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_494(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static void _jvm_bridge_495(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_496(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static Consumer _jvm_bridge_497(Runnable var0) {
      return _lambda_bridge_115(var0);
   }

   private static void _jvm_bridge_498(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_499(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_500(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static int _jvm_bridge_501(ClanSetting var0) {
      return var0.homeCount();
   }

   private static ClanPlayerManager _jvm_bridge_502(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static ItemStack _jvm_bridge_503(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static Consumer _jvm_bridge_504(FunUi var0, boolean var1, ClanPlayer var2, String var3, Player var4) {
      return _lambda_bridge_116(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_505(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_506(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static void _jvm_bridge_507(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_508(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static void _jvm_bridge_509(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_510(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_511(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_512(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static void _jvm_bridge_513(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static List _jvm_bridge_514(FunQuests var0, Player var1) {
      return var0.errandsOf(var1);
   }

   private static FunQuests.Def _jvm_bridge_515(FunQuests var0, String var1) {
      return var0.errandDef(var1);
   }

   private static String _jvm_bridge_516(FunQuests.Def var0) {
      return var0.name();
   }

   private static String _jvm_bridge_517(FunQuests.Def var0) {
      return var0.desc();
   }

   private static String _jvm_bridge_518(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_519(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static String _jvm_bridge_520(FunQuests.Def var0) {
      return var0.type();
   }

   private static String _jvm_bridge_521(FunQuests.Def var0) {
      return var0.type();
   }

   private static ItemStack _jvm_bridge_522(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_523(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_524(FunUi var0, FunQuests.Def var1, FunStore.Quest var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7) {
      return _lambda_bridge_117(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private static void _jvm_bridge_525(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_526(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_527(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Menu _jvm_bridge_528(FunUi var0, Component var1, int var2, Player var3) {
      return var0.menu(var1, var2, var3);
   }

   private static void _jvm_bridge_529(FunUi var0, Menu var1, String var2, Map var3, Consumer var4) {
      var0.slot(var1, var2, var3, var4);
   }

   private static FunStore.Challenge[] _jvm_bridge_530(FunQuests var0, Clan var1) {
      return var0.challengesOf(var1);
   }

   private static FunQuests.Def _jvm_bridge_531(FunQuests var0, String var1) {
      return var0.challengeDef(var1);
   }

   private static String _jvm_bridge_532(FunQuests.Def var0) {
      return var0.name();
   }

   private static String _jvm_bridge_533(FunQuests.Def var0) {
      return var0.desc();
   }

   private static String _jvm_bridge_534(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_535(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static String _jvm_bridge_536(Fun var0, long var1) {
      return var0.duration(var1);
   }

   private static String _jvm_bridge_537(FunQuests.Def var0) {
      return var0.type();
   }

   private static String _jvm_bridge_538(FunQuests.Def var0) {
      return var0.type();
   }

   private static ItemStack _jvm_bridge_539(FunUi var0, ConfigurationSection var1, Map var2) {
      return var0.item(var1, var2);
   }

   private static void _jvm_bridge_540(FunUi var0, ItemMeta var1, List var2, Map var3) {
      var0.applyLore(var1, var2, var3);
   }

   private static Consumer _jvm_bridge_541(
      FunUi var0, FunQuests.Def var1, FunStore.Challenge var2, Player var3, Clan var4, int var5, boolean var6, Runnable var7
   ) {
      return _lambda_bridge_118(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private static void _jvm_bridge_542(FunUi var0, Menu var1, int var2, ItemStack var3, Consumer var4) {
      var0.put(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_543(FunUi var0, Menu var1, int var2, Player var3, Runnable var4) {
      var0.backButton(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_544(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static ItemStack _jvm_bridge_545(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static ItemStack _jvm_bridge_546(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static ItemStack _jvm_bridge_547(FunUi var0, String var1, Map var2) {
      return var0.itemAt(var1, var2);
   }

   private static Component _jvm_bridge_548(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Component _jvm_bridge_549(FunUi var0, String var1, Player var2) {
      return var0.title(var1, var2);
   }

   private static Runnable _jvm_bridge_550(FunUi var0, Player var1, Clan var2) {
      return _lambda_bridge_119(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_551(Clan var0, Player var1) {
      return _lambda_bridge_120(var0, var1);
   }

   private static void _jvm_bridge_552(FunUi var0, Component var1, Player var2, Runnable var3, Runnable var4) {
      var0.confirm(var1, var2, var3, var4);
   }

   private static ClanPlayerManager _jvm_bridge_553(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static boolean _jvm_bridge_554(FunUi var0, Player var1, int var2) {
      return var0.takeTokens(var1, var2);
   }

   private static void _jvm_bridge_555(FunStore var0, String var1, long var2) {
      var0.addRent(var1, var2);
   }

   private static String _jvm_bridge_556(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_557(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static void _jvm_bridge_558(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_559(ClansPlugin var0, Clan var1) {
      var0.refreshStorage(var1);
   }

   private static void _jvm_bridge_560(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_561(FunQuests.Def var0) {
      return var0.type();
   }

   private static void _jvm_bridge_562(FunQuests var0, Player var1, Clan var2, int var3, InventoryClickEvent var4) {
      var0.deliverChallenge(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_563(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.challenges(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_564(FunQuests.Def var0) {
      return var0.type();
   }

   private static void _jvm_bridge_565(FunQuests var0, Player var1, Clan var2, int var3, InventoryClickEvent var4) {
      var0.deliverErrand(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_566(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.errands(var1, var2, var3, var4);
   }

   private static LangConfig _jvm_bridge_567(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_568(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_569(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_570(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var0.levels(var1, var2, var3, var4, var5);
   }

   private static int _jvm_bridge_571(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_572(ClanSetting var0) {
      return var0.passPrice();
   }

   private static boolean _jvm_bridge_573(FunUi var0, Player var1, int var2) {
      return var0.takeTokens(var1, var2);
   }

   private static int _jvm_bridge_574(ClanSetting var0) {
      return var0.exp();
   }

   private static void _jvm_bridge_575(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Menu _jvm_bridge_576(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var0.levels(var1, var2, var3, var4, var5);
   }

   private static Menu _jvm_bridge_577(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var0.levels(var1, var2, var3, var4, var5);
   }

   private static Menu _jvm_bridge_578(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var0.levels(var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_579(FunUi var0, Player var1, Clan var2, boolean var3, int var4, int var5, Runnable var6) {
      var0.buyLevel(var1, var2, var3, var4, var5, var6);
   }

   private static Menu _jvm_bridge_580(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return var0.permissions(var1, var2, var3, var4, var5, var6);
   }

   private static Menu _jvm_bridge_581(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return var0.permissions(var1, var2, var3, var4, var5, var6);
   }

   private static ClanPlayerManager _jvm_bridge_582(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static boolean _jvm_bridge_583(FunUi var0, String var1, Clan var2, String var3) {
      return var0.permOn(var1, var2, var3);
   }

   private static void _jvm_bridge_584(FunUi var0, String var1, String var2, boolean var3) {
      var0.permSet(var1, var2, var3);
   }

   private static Menu _jvm_bridge_585(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return var0.permissions(var1, var2, var3, var4, var5, var6);
   }

   private static ClansPlugin _jvm_bridge_586() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_587(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_588(ClanPermission var0) {
      return var0.getColumn();
   }

   private static ClanKickConfirmationMenu _jvm_bridge_589(ClansPlugin var0) {
      return var0.getKickConfirmationMenu();
   }

   private static Menu _jvm_bridge_590(ClanKickConfirmationMenu var0, Clan var1, String var2, Player var3, boolean var4) {
      return var0.create(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_591(FunUi var0, Player var1, Clan var2, boolean var3, String var4, int var5, Runnable var6) {
      return var0.permissions(var1, var2, var3, var4, var5, var6);
   }

   private static Menu _jvm_bridge_592(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return var0.member(var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_593(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static ClanGlowMemberMenu _jvm_bridge_594(ClansPlugin var0) {
      return var0.getGlowMemberMenu();
   }

   private static Supplier _jvm_bridge_595(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return _lambda_bridge_121(var0, var1, var2, var3, var4, var5);
   }

   private static Menu _jvm_bridge_596(ClanGlowMemberMenu var0, Clan var1, String var2, Supplier var3) {
      return var0.create(var1, var2, var3);
   }

   private static Menu _jvm_bridge_597(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return var0.member(var1, var2, var3, var4, var5);
   }

   private static Menu _jvm_bridge_598(FunUi var0, Player var1, Clan var2, boolean var3, String var4, Runnable var5) {
      return var0.member(var1, var2, var3, var4, var5);
   }

   private static Menu _jvm_bridge_599(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.members(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_600(Fun var0, Player var1) {
      return var0.cooldown(var1);
   }

   private static boolean _jvm_bridge_601(FunStore var0, String var1) {
      return var0.isHidden(var1);
   }

   private static void _jvm_bridge_602(FunStore var0, String var1, boolean var2) {
      var0.setHidden(var1, var2);
   }

   private static void _jvm_bridge_603(Fun var0) {
      var0.invalidateTop();
   }

   private static String _jvm_bridge_604(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_605(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static void _jvm_bridge_606(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Menu _jvm_bridge_607(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.top(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_608(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static void _jvm_bridge_609(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static ClanGlobalGlowMenu _jvm_bridge_610(ClansPlugin var0) {
      return var0.getClanGlobalGlowMenu();
   }

   private static Supplier _jvm_bridge_611(FunUi var0, Player var1, Clan var2, boolean var3) {
      return _lambda_bridge_122(var0, var1, var2, var3);
   }

   private static Menu _jvm_bridge_612(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static Menu _jvm_bridge_613(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }

   private static Menu _jvm_bridge_614(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.challenges(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_615(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.errands(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_616(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.homes(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_617(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.top(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_618(FunUi var0, Player var1, Clan var2, boolean var3, int var4, Runnable var5) {
      return var0.levels(var1, var2, var3, var4, var5);
   }

   private static Menu _jvm_bridge_619(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.members(var1, var2, var3, var4);
   }

   private static Menu _jvm_bridge_620(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }
}
