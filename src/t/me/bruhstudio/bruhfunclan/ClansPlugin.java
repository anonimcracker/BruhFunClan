package t.me.bruhstudio.bruhfunclan;

import com.zaxxer.hikari.HikariConfig;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.clan.ClanSettings;
import me.arial.api.configuration.Config;
import me.arial.api.menu.MenuManager;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.arial.menu.MenuManagerImpl;
import net.milkbowl.vault.economy.Economy;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.jdbi.v3.cache.caffeine.CaffeineCachePlugin;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.HandleConsumer;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.spi.JdbiPlugin;
import org.jdbi.v3.core.statement.Script;
import org.jdbi.v3.core.statement.Update;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.clan.glow.packet.GlowPacket;
import t.me.bruhstudio.bruhfunclan.clan.impl.ClanImpl;
import t.me.bruhstudio.bruhfunclan.clan.impl.ClanManagerImpl;
import t.me.bruhstudio.bruhfunclan.command.AdminCommandClan;
import t.me.bruhstudio.bruhfunclan.command.ClanChatCommand;
import t.me.bruhstudio.bruhfunclan.command.CommandClan;
import t.me.bruhstudio.bruhfunclan.configuration.ClanSettingsConfig;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.KillEntityExpConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.configuration.PlaceBreakBlockExpConfig;
import t.me.bruhstudio.bruhfunclan.configuration.kolbasa0823647195;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanGlobalGlowMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanGlowMemberMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanGlowMemberSelectorMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanKickConfirmationMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanLevelBuyAcceptMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanLevelMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanMainMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanMemberMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanStorageMenuConfig;
import t.me.bruhstudio.bruhfunclan.configuration.menu.ClanTradeItemMenuConfig;
import t.me.bruhstudio.bruhfunclan.database.ClanSchema;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.ConnectionInfo;
import t.me.bruhstudio.bruhfunclan.database.mysql.ClansDaoMySQL;
import t.me.bruhstudio.bruhfunclan.database.sqlite.ClansDaoSQLite;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.listener.GameListener;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlobalGlowMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlowMemberMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlowMemberSelectorMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanKickConfirmationMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanLevelMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanLvlBuyAcceptMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanMainMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanMemberMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanMenuManager;
import t.me.bruhstudio.bruhfunclan.menu.ClanStorageMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanTradeResourceMenu;
import t.me.bruhstudio.bruhfunclan.player.impl.ClanPlayerManagerImpl;
import t.me.bruhstudio.bruhfunclan.storage.SqlFiles;
import t.me.bruhstudio.bruhfunclan.storage.SqlHikariDataSource;
import t.me.bruhstudio.bruhfunclan.storage.SqlSettings;
import t.me.bruhstudio.bruhfunclan.storage.SqlStorage;
import t.me.bruhstudio.bruhfunclan.storage.SqlYamlConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.bridge.PluginConfig;

public class ClansPlugin extends JavaPlugin {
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
   private PluginConfig commonPluginConfig;
   private Jdbi jdbi;
   private JdbiExecutor jdbiExecutor;
   private Economy economy;
   private PlayerPointsAPI ppAPI;
   private ClanSettings clanSettings;
   private MenuManager menuManager;
   private ClanManager clanManager;
   private ClanPlayerManager playerManager;
   private ClanMenuManager clanMenuManager;
   private GlowUpdater glowUpdater;
   private LangConfig langConfig;
   private ClansConfig clansConfig;
   private static ClansPlugin instance;
   private ClanMainMenuConfig mainMenuConfig;
   private ClanSettingsConfig settingsConfig;
   private ClanLevelMenuConfig levelMenuConfig;
   private ClanTradeItemMenuConfig tradeItemMenuConfig;
   private ClanLevelBuyAcceptMenuConfig levelBuyAcceptMenuConfig;
   private ClanStorageMenuConfig clanStorageMenuConfig;
   private PlaceBreakBlockExpConfig placeBreakBlockExpConfig;
   private KillEntityExpConfig killEntityExpConfig;
   private ClanMemberMenuConfig memberMenuConfig;
   private ClanGlobalGlowMenuConfig globalGlowMenuConfig;
   private ClanGlowMemberSelectorMenuConfig glowMemberSelectorMenuConfig;
   private ClanGlowMemberMenuConfig glowMemberMenuConfig;
   private ClanKickConfirmationMenuConfig kickConfirmationMenuConfig;
   private GameListener gameListener;
   private CommandClan commandClan;
   private AdminCommandClan adminCommandClan;
   private ClanChatCommand clanChatCommand;
   private ClanMemberMenu clanMemberMenu;
   private ClanTradeResourceMenu tradeResourceMenu;
   private ClanLvlBuyAcceptMenu lvlBuyAcceptMenu;
   private ClanLevelMenu clanLevelMenu;
   private ClanGlowMemberMenu glowMemberMenu;
   private ClanGlowMemberSelectorMenu glowMemberSelectorMenu;
   private ClanGlobalGlowMenu clanGlobalGlowMenu;
   private ClanMainMenu clanMainMenu;
   private ClanKickConfirmationMenu kickConfirmationMenu;
   private ClanStorageMenu clanStorageMenu;
   private List<Config> watchedConfigs = List.of();
   private List<File> watchedFiles = List.of();
   private volatile Map<File, byte[]> observedConfigs = Map.of();
   private final AtomicBoolean configScan = new AtomicBoolean();
   private volatile boolean isAutoReloadEnabled;
   private static String[] _c_4026ea;
   private static byte[][] _b_a3da6a;

   private synchronized PluginConfig commonPluginConfig() {
      return this._native_api_62();
   }

   public FileConfiguration getConfig() {
      return this._native_api_63();
   }

   public void reloadConfig() {
      this._native_api_64();
   }

   public void saveConfig() {
      this._native_api_65();
   }

   public void saveDefaultConfig() {
      this._native_api_66();
   }

   public void onEnable() {
      t.me.bruhstudio.bruhfunclan.config.KeyNumberGate.register(this);
      this._native_api_67();
   }

   public void onDisable() {
      this._native_api_68();
   }

   private void startHashTask() {
      this._native_api_69();
   }

   private Map<File, byte[]> readConfigFiles() {
      return this._native_api_70();
   }

   private Map<File, byte[]> findChangedConfigs(Map<File, byte[]> var1) {
      return this._native_api_71(var1);
   }

   public void reload() {
      this._native_api_72();
   }

   private void reload(Map<File, byte[]> var1) {
      this._native_api_73(var1);
   }

   public ClanSettingsConfig getSettingsConfig() {
      return this._native_api_74();
   }

   public ClanGlobalGlowMenu getClanGlobalGlowMenu() {
      return this._native_api_75();
   }

   public ClanKickConfirmationMenu getKickConfirmationMenu() {
      return this._native_api_76();
   }

   public ClanMemberMenu getClanMemberMenu() {
      return this._native_api_77();
   }

   public ClanGlowMemberMenu getGlowMemberMenu() {
      return this._native_api_78();
   }

   public PlayerPointsAPI getPlayerPointsApi() {
      return this._native_api_79();
   }

   public void refreshStorage(Clan var1) {
      this._native_api_80(var1);
   }

   public static ClansPlugin getInstance() {
      return _native_api_81();
   }

   public ClansConfig getClansConfig() {
      return this._native_api_82();
   }

   private boolean setupEconomy() {
      return this._native_api_83();
   }

   private boolean setUpPlayerPoints() {
      return this._native_api_84();
   }

   public JdbiExecutor executor() {
      return this._native_api_85();
   }

   public LangConfig lang() {
      return this._native_api_86();
   }

   public ClanPlayerManager playerManager() {
      return this._native_api_87();
   }

   public Jdbi getJdbi() {
      return this._native_api_88();
   }

   public JdbiExecutor getJdbiExecutor() {
      return this._native_api_89();
   }

   public MenuManager getMenuManager() {
      return this._native_api_90();
   }

   public ClanManager getClanManager() {
      return this._native_api_91();
   }

   private void initDB(ConnectionInfo var1) {
      this._native_api_92(var1);
   }

   private void initMySQL(ConnectionInfo var1) {
      this._native_api_93(var1);
   }

   private void initSQLite(ConnectionInfo var1) {
      this._native_api_94(var1);
   }

   public void onLoad() {
      this._native_api_95();
   }

   private static Function _lambda_bridge_44() {
      return _jvm_bridge_105();
   }

   private static Supplier _lambda_bridge_45(ClansPlugin var0) {
      return _jvm_bridge_106(var0);
   }

   private static Consumer _lambda_bridge_46(ClansPlugin var0) {
      return _jvm_bridge_107(var0);
   }

   private static Function _lambda_bridge_47() {
      return _jvm_bridge_108();
   }

   private static Runnable _lambda_bridge_48(ClansPlugin var0) {
      return _jvm_bridge_109(var0);
   }

   private static BiConsumer _lambda_bridge_49(Map var0, Map var1) {
      switch ((9435 * 9436 & 1) != 0 ? -899497458 : -1150861028) {
         case -1150861028:
            return _jvm_bridge_110(var0, var1);
         case -899497458:
            throw null;
         default:
            throw null;
      }
   }

   private static HandleConsumer _lambda_bridge_50(InputStream var0) {
      return _jvm_bridge_111(var0);
   }

   private static HandleConsumer _lambda_bridge_51() {
      return _jvm_bridge_112();
   }

   private static HandleConsumer _lambda_bridge_52(InputStream var0) {
      return _jvm_bridge_113(var0);
   }

   private static Runnable _lambda_bridge_53(ClansPlugin var0, Map var1, Map var2) {
      switch ((4338 * 4339 & 1) != 0 ? 834627326 : 959803570) {
         case 834627326:
            throw null;
         case 959803570:
            return _jvm_bridge_114(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_54() {
      return _jvm_bridge_115();
   }

   private static void _sec_cd3227() {
   }

   static {
      _native_clinit_116();
   }

   private static ClansPlugin _f_1be52e() {
      return instance;
   }

   private static String _str_198e82(int var0, int var1) {
      String var2 = _c_4026ea[var0];
      switch (var2 != null ? 1836159746 : -268589370) {
         case -268589370:
            byte[] var3 = _b_a3da6a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               65,
               23,
               27,
               59,
               16,
               -125,
               -65,
               121,
               124,
               -82,
               84,
               30,
               -39,
               -2,
               117,
               100,
               101,
               -76,
               116,
               28,
               22,
               54,
               122,
               -127,
               -36,
               -82,
               47,
               -2,
               111,
               -93,
               -128,
               85
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -802551475 : 210680006) {
                  case -802551475:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1105306434) {
                        case 1105306434:
                           continue;
                        default:
                           throw null;
                     }
                  case 210680006:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4026ea[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1836159746:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_a3da6a[0] = new byte[]{119, -82, -127, 9};
      _b_a3da6a[1] = new byte[]{
         26,
         46,
         -84,
         -65,
         48,
         -78,
         91,
         -28,
         21,
         -63,
         -15,
         -91,
         -75,
         -121,
         -43,
         -99,
         1,
         -35,
         -43,
         -27,
         98,
         69,
         -98,
         54,
         -77,
         -110,
         -67,
         70,
         26,
         -45,
         48,
         -84,
         37,
         110,
         -81,
         -121,
         126,
         -5,
         30,
         -50,
         31,
         -53,
         -80,
         -95,
         -74,
         -105,
         -33,
         -39,
         68
      };
      _b_a3da6a[2] = new byte[]{
         -109,
         98,
         -13,
         29,
         -71,
         -2,
         4,
         70,
         -100,
         -115,
         -82,
         7,
         60,
         -53,
         -118,
         63,
         -120,
         -111,
         -118,
         71,
         -21,
         9,
         -63,
         -108,
         58,
         -34,
         -28,
         -23,
         -121,
         -118,
         126,
         92,
         -104,
         40,
         -23,
         46,
         -19,
         -96,
         4,
         102,
         -112,
         -114,
         -86,
         11,
         52,
         -53,
         -128,
         124,
         -107,
         -60,
         -119,
         8,
         -22,
         8,
         -123,
         -37
      };
      _b_a3da6a[3] = new byte[]{106, -40, 40, -59, 14, 72, -126, -120, 99, 104, 116, -62, -14, 20};
      _b_a3da6a[4] = new byte[]{-118, 84, 80, 106, -43, -55, -5, 51, -121, -81, 7, 76, 61};
      _b_a3da6a[5] = new byte[]{-53, 94, -104, 5, -97, -61, 60, 93, -64, -7, -45, 61, 62, -94, -6, 88};
      _b_a3da6a[6] = new byte[]{
         -72,
         89,
         -41,
         -67,
         -71,
         -2,
         99,
         -24,
         -43,
         -17,
         -125,
         -119,
         124,
         -91,
         -15,
         -30,
         -47,
         -18,
         -88,
         -56,
         -91,
         106,
         -90,
         32,
         73,
         -51,
         -85,
         106,
         -56,
         -32,
         74,
         -62,
         -95,
         91,
         -54,
         -88,
         -92,
         -51,
         101,
         -1,
         -33,
         -13,
         -88,
         -126,
         124,
         -66,
         -88,
         -1,
         -51,
         -4,
         -16,
         -101,
         -92,
         127,
         -5
      };
      _b_a3da6a[7] = new byte[]{96, 22, 14, 66, 110, -102, -82, 25, 23, -11, 87, 123, -69};
      _b_a3da6a[8] = new byte[]{66, 105, 44, -93, 15, -2, -125, -90, 100, -57, 42, -30, -15, -80, 102};
      _b_a3da6a[9] = new byte[]{38, 50, 80, -74, 103, -73, -104, -128};
      _b_a3da6a[10] = new byte[]{113, -79, -89, 49, 112, 50, 16, 124, 79, 24, -17, 77};
      _b_a3da6a[11] = new byte[]{-1, -12, -22, -43, -19, 117, 69, -101, -115, 22, -88, -15, 61, 12};
      _b_a3da6a[12] = new byte[]{-115, 116, 1, 127, -60, -28, -15, 61, -80, -40, 95, 84, 9, -107, 111, 48, -25, -48, 123, 88, -40, 65, 102, -55};
   }

   private static void _str_chunk_1() {
      _b_a3da6a[13] = new byte[]{54, -95, 76, 1, 36, 39, -2, 65, 86};
      _b_a3da6a[14] = new byte[]{30, -66, -126, -66, 0, 39, 37};
      _b_a3da6a[15] = new byte[]{32, 116, -51, 88, 101};
      _b_a3da6a[16] = new byte[]{-88, 10, -21, -9, -7, -97};
   }

   private PluginConfig _native_api_62() {
      switch ((8827 * 8828 & 1) != 0 ? 198178253 : -350396617) {
         case -350396617:
            switch (this.commonPluginConfig == null ? 2032048373 : 107112962) {
               case 2032048373:
                  this.commonPluginConfig = new PluginConfig(this, _jvm_bridge_117());
               case 107112962:
                  return this.commonPluginConfig;
               default:
                  throw null;
            }
         case 198178253:
            throw null;
         default:
            throw null;
      }
   }

   private FileConfiguration _native_api_63() {
      switch ((1677 * 1678 & 1) != 0 ? 1741054669 : -1287926877) {
         case -1287926877:
            return _jvm_bridge_119(_jvm_bridge_118(this));
         case 1741054669:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_64() {
      switch ((8355 * 8356 & 1) != 0 ? -1655198939 : 99866883) {
         case -1655198939:
            throw null;
         case 99866883:
            _jvm_bridge_121(_jvm_bridge_120(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_65() {
      switch ((2968 * 2969 & 1) != 0 ? 2024955422 : 1821175625) {
         case 1821175625:
            _jvm_bridge_123(_jvm_bridge_122(this));
            return;
         case 2024955422:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_66() {
      switch ((8599 * 8600 & 1) != 0 ? 463753772 : -1623482735) {
         case -1623482735:
            _jvm_bridge_125(_jvm_bridge_124(this));
            return;
         case 463753772:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_67() {
      switch ((3703 * 3704 & 1) != 0 ? 1164922120 : -1739201557) {
         case -1739201557:
            _jvm_bridge_126();
            instance = this;
            switch (!_jvm_bridge_127(this).exists() ? 1741448208 : 1349893514) {
               case 1741448208:
                  _jvm_bridge_128(this).mkdirs();
               case 1349893514:
                  File var1 = new File(_jvm_bridge_129(this), _str_198e82(0, 1207229531));
                  switch (!_jvm_bridge_130(var1) ? 1238560357 : 328245798) {
                     case 1238560357:
                        var1.mkdirs();
                     case 328245798:
                        switch (!_jvm_bridge_131(this) ? 1395056606 : 1356235765) {
                           case 1356235765:
                              switch (!_jvm_bridge_135(this) ? 738601861 : -497239057) {
                                 case -497239057:
                                    kolbasa0823647195 var2 = new kolbasa0823647195(this);
                                    _jvm_bridge_140(this, _jvm_bridge_139(var2));
                                    this.clansConfig = new ClansConfig(this, this.jdbiExecutor, this.clanManager);
                                    this.langConfig = new LangConfig(this);
                                    this.mainMenuConfig = new ClanMainMenuConfig(this);
                                    this.settingsConfig = new ClanSettingsConfig(this);
                                    this.levelMenuConfig = new ClanLevelMenuConfig(this, this.settingsConfig);
                                    this.tradeItemMenuConfig = new ClanTradeItemMenuConfig(this);
                                    this.levelBuyAcceptMenuConfig = new ClanLevelBuyAcceptMenuConfig(this);
                                    this.clanStorageMenuConfig = new ClanStorageMenuConfig(this);
                                    this.placeBreakBlockExpConfig = new PlaceBreakBlockExpConfig(this);
                                    this.killEntityExpConfig = new KillEntityExpConfig(this);
                                    this.memberMenuConfig = new ClanMemberMenuConfig(this);
                                    this.globalGlowMenuConfig = new ClanGlobalGlowMenuConfig(this);
                                    this.glowMemberSelectorMenuConfig = new ClanGlowMemberSelectorMenuConfig(this);
                                    this.glowMemberMenuConfig = new ClanGlowMemberMenuConfig(this);
                                    this.kickConfirmationMenuConfig = new ClanKickConfirmationMenuConfig(this);
                                    this.menuManager = new MenuManagerImpl(this);
                                    this.menuManager.clickSound(_jvm_bridge_141(this.clansConfig));
                                    this.clanSettings = new ClanSettings(this.settingsConfig);
                                    _jvm_bridge_142(this);
                                    this.clanStorageMenu = new ClanStorageMenu(
                                       this, this.clanStorageMenuConfig, this.menuManager, _jvm_bridge_143(this), this.langConfig
                                    );
                                    this.clanManager = new ClanManagerImpl(this.jdbiExecutor, this.clanSettings, this.clanStorageMenu, this.clansConfig);
                                    this.playerManager = new ClanPlayerManagerImpl(this.jdbiExecutor, this.langConfig);
                                    this.glowUpdater = new GlowUpdater(this.playerManager, new GlowPacket());
                                    this.clanMemberMenu = new ClanMemberMenu(
                                       this.memberMenuConfig, this.menuManager, this.playerManager, this.jdbiExecutor, this.langConfig
                                    );
                                    this.tradeResourceMenu = new ClanTradeResourceMenu(this.tradeItemMenuConfig, this.menuManager, this.langConfig);
                                    this.lvlBuyAcceptMenu = new ClanLvlBuyAcceptMenu(
                                       this.levelBuyAcceptMenuConfig, this.menuManager, this.langConfig, this.ppAPI
                                    );
                                    this.clanLevelMenu = new ClanLevelMenu(
                                       this.levelMenuConfig,
                                       this.tradeResourceMenu,
                                       this.lvlBuyAcceptMenu,
                                       this.menuManager,
                                       this.jdbiExecutor,
                                       _jvm_bridge_144(this.settingsConfig).values()
                                    );
                                    this.glowMemberMenu = new ClanGlowMemberMenu(
                                       this.glowMemberMenuConfig, this.menuManager, this.playerManager, this.glowUpdater, this.jdbiExecutor, this.langConfig
                                    );
                                    this.glowMemberSelectorMenu = new ClanGlowMemberSelectorMenu(
                                       this.glowMemberSelectorMenuConfig,
                                       this.glowMemberMenu,
                                       this.menuManager,
                                       this.playerManager,
                                       this.langConfig,
                                       this.jdbiExecutor
                                    );
                                    this.clanGlobalGlowMenu = new ClanGlobalGlowMenu(
                                       this.globalGlowMenuConfig, this.glowMemberSelectorMenu, this.menuManager, this.playerManager, this.glowUpdater
                                    );
                                    this.clanMainMenu = new ClanMainMenu(
                                       this.menuManager,
                                       this.clanMemberMenu,
                                       this.clanLevelMenu,
                                       this.clanGlobalGlowMenu,
                                       this.playerManager,
                                       this.mainMenuConfig,
                                       this.jdbiExecutor,
                                       this.langConfig,
                                       this.clansConfig
                                    );
                                    this.kickConfirmationMenu = new ClanKickConfirmationMenu(
                                       this.kickConfirmationMenuConfig, this.menuManager, this.playerManager, this.langConfig, this.glowUpdater
                                    );
                                    this.clanMenuManager = new ClanMenuManager(this.clanMainMenu, this.clanMemberMenu);
                                    this.gameListener = new GameListener(
                                       this,
                                       this.playerManager,
                                       this.clanManager,
                                       this.placeBreakBlockExpConfig,
                                       this.killEntityExpConfig,
                                       this.glowUpdater,
                                       this.clansConfig
                                    );
                                    this.commandClan = new CommandClan(
                                       this,
                                       this.langConfig,
                                       this.clansConfig,
                                       this.playerManager,
                                       this.clanManager,
                                       this.clanMenuManager,
                                       this.economy,
                                       this.glowUpdater,
                                       this.jdbiExecutor,
                                       this.kickConfirmationMenu
                                    );
                                    this.adminCommandClan = new AdminCommandClan(
                                       this,
                                       this.langConfig,
                                       this.clansConfig,
                                       this.playerManager,
                                       this.clanManager,
                                       this.clanMenuManager,
                                       this.economy,
                                       this.glowUpdater,
                                       this.jdbiExecutor,
                                       this.kickConfirmationMenu
                                    );
                                    this.clanChatCommand = new ClanChatCommand(this, this.langConfig, this.clansConfig, this.playerManager);
                                    switch (Bukkit.getPluginManager().getPlugin(_str_198e82(3, -1655528581)) != null ? 158985396 : -1337582448) {
                                       case 158985396:
                                          _jvm_bridge_145(new Placeholders());
                                       case -1337582448:
                                          Bukkit.getOnlinePlayers().forEach(_jvm_bridge_146(this));
                                          _jvm_bridge_147(this);
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 738601861:
                                    Logger var3 = _jvm_bridge_136(this);
                                    String var4 = _str_198e82(2, 2073776265);
                                    Object[] var5 = new Object[-38439022 + 38439023];
                                    var5[-218825809 + 218825809] = _jvm_bridge_137(this).getName();
                                    var3.severe(String.format(var4, var5));
                                    _jvm_bridge_138(this).getPluginManager().disablePlugin(this);
                                    switch (709490167) {
                                       case 709490167:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1395056606:
                              Logger var10000 = _jvm_bridge_132(this);
                              String var10001 = _str_198e82(1, -641459200);
                              Object[] var10002 = new Object[-223998333 + 223998334];
                              var10002[(142554068 ^ -142554068) + ((142554068 & -142554068) << 1)] = _jvm_bridge_133(this).getName();
                              var10000.severe(String.format(var10001, var10002));
                              _jvm_bridge_134(this).getPluginManager().disablePlugin(this);
                              switch (-1182727690) {
                                 case -1182727690:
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
         case 1164922120:
            throw null;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_68() {
      if ((7627 * 7628 & 1) != 0) {
         throw null;
      } else {
         boolean var3 = false /* VF: Semaphore variable */;

         try {
            var3 = true;
            if (this.menuManager != null) {
               this.menuManager.onDisable();
            }

            _jvm_bridge_148();
            var3 = false;
         } finally {
            if (var3) {
               _jvm_bridge_150();
            }
         }

         _jvm_bridge_149();
      }
   }

   private void _native_api_69() {
      switch ((4721 * 4722 & 1) != 0 ? -780631724 : 849389893) {
         case -780631724:
            throw null;
         case 849389893:
            this.isAutoReloadEnabled = _jvm_bridge_151(this.clansConfig);
            Config[] var10001 = new Config[-1193019548 ^ -1193019541];
            var10001[(98704787 ^ -98704787) + ((98704787 & -98704787) << 1)] = this.clansConfig;
            var10001[-966506 + 966507] = this.langConfig;
            var10001[-226933998 + 226934000] = this.mainMenuConfig;
            var10001[-1749183118 ^ -1749183119] = this.settingsConfig;
            var10001[-924613394 ^ -924613398] = this.levelMenuConfig;
            var10001[-128291504 + 128291509] = this.tradeItemMenuConfig;
            var10001[1322261172 ^ 1322261170] = this.levelBuyAcceptMenuConfig;
            var10001[(116804108 ^ -116804101) + ((116804108 & -116804101) << 1)] = this.clanStorageMenuConfig;
            var10001[-198623779 + 198623787] = this.placeBreakBlockExpConfig;
            var10001[(198594760 ^ -198594751) + ((198594760 & -198594751) << 1)] = this.killEntityExpConfig;
            var10001[2137817355 ^ 2137817345] = this.memberMenuConfig;
            var10001[-185565268 + 185565279] = this.globalGlowMenuConfig;
            var10001[(144214445 ^ -144214433) + ((144214445 & -144214433) << 1)] = this.glowMemberSelectorMenuConfig;
            var10001[(218372934 ^ -218372921) + ((218372934 & -218372921) << 1)] = this.glowMemberMenuConfig;
            var10001[-110373601 ^ -110373615] = this.kickConfirmationMenuConfig;
            this.watchedConfigs = List.of(var10001);
            ArrayList var1 = new ArrayList(this.watchedConfigs.stream().map(_jvm_bridge_152()).toList());
            var1.add(
               new File(
                  _jvm_bridge_153(this),
                  new String(
                     new char[]{
                        (char)(31839 ^ 31772),
                        (char)(29465 ^ 29557),
                        (char)(25176 ^ 25145),
                        (char)(24897 ^ 24879),
                        (char)('驻' ^ '騽'),
                        (char)(21354 ^ 21263),
                        (char)(10007 ^ 10102),
                        (char)(30176 ^ 30100),
                        (char)(14720 ^ 14837),
                        (char)(31374 ^ 31484),
                        (char)(20424 ^ 20397),
                        (char)(5760 ^ 5875),
                        (char)('錼' ^ '錒'),
                        (char)('ꦴ' ^ '꧍'),
                        (char)('땜' ^ '딱'),
                        (char)(17607 ^ 17579)
                     }
                  )
               )
            );
            var1.add(new File(_jvm_bridge_154(this), _str_198e82(4, 1059729288)));
            this.watchedFiles = List.copyOf(var1);
            this.observedConfigs = _jvm_bridge_155(this);
            Bukkit.getScheduler()
               .runTaskTimerAsynchronously(
                  this, _jvm_bridge_156(this), -7821935410568760371L ^ -7821935410568760359L, -7976226191000236082L ^ -7976226191000236070L
               );
            return;
         default:
            throw null;
      }
   }

   private Map<File, byte[]> _native_api_70() {
      if ((5066 * 5067 & 1) != 0) {
         throw null;
      } else {
         HashMap var1 = new HashMap();

         for (File var3 : this.watchedFiles) {
            try {
               var1.put(var3, Files.readAllBytes(var3.toPath()));
            } catch (IOException var5) {
            }
         }

         return var1;
      }
   }

   private Map<File, byte[]> _native_api_71(Map<File, byte[]> var1) {
      switch ((8968 * 8969 & 1) != 0 ? -2043816223 : 827650890) {
         case -2043816223:
            throw null;
         case 827650890:
            Map var2 = this.observedConfigs;
            HashMap var3 = new HashMap();
            var1.forEach(_jvm_bridge_157(var2, var3));
            return var3;
         default:
            throw null;
      }
   }

   private void _native_api_72() {
      switch ((5081 * 5082 & 1) != 0 ? -1380641919 : -1646902416) {
         case -1646902416:
            _jvm_bridge_159(this, _jvm_bridge_158(this));
            return;
         case -1380641919:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_73(Map<File, byte[]> var1) {
      switch ((9910 * 9911 & 1) != 0 ? 1117963007 : -122326460) {
         case -122326460:
            Map var2 = _jvm_bridge_160(this, var1);
            switch (var2.isEmpty() ? -951083975 : 412282380) {
               case -951083975:
                  return;
               case 412282380:
                  HashMap var3 = new HashMap<>(this.observedConfigs);
                  var3.putAll(var2);
                  this.observedConfigs = Map.copyOf(var3);
                  int var4 = -469528398 ^ -469528398;
                  int var5 = -194857945 + 194857945;
                  Iterator var6 = this.watchedConfigs.iterator();

                  while (true) {
                     switch (var6.hasNext() ? 1835531381 : 68591035) {
                        case 68591035:
                           switch (Fun.I != null ? -534495784 : -1995843388) {
                              case -534495784:
                                 var4 = switch (_jvm_bridge_165(
                                       Fun.I,
                                       (byte[])var2.get(new File(_jvm_bridge_163(this), _str_198e82(5, 1356998089))),
                                       (byte[])var2.get(new File(_jvm_bridge_164(this), _str_198e82(4, 1059729288))),
                                       (boolean)var5
                                    )
                                    ? -292764972
                                    : -346379480) {
                                    case -346379480 -> {
                                    }
                                    case -292764972 -> -123921774 + 123921775;
                                    default -> throw null;
                                 };
                              case -1995843388:
                                 switch (var4 == 0 ? -1062405934 : -1340493308) {
                                    case -1340493308:
                                       _jvm_bridge_166(
                                          this.clanMemberMenu, this.memberMenuConfig, this.menuManager, this.playerManager, this.jdbiExecutor, this.langConfig
                                       );
                                       _jvm_bridge_167(this.tradeResourceMenu, this.tradeItemMenuConfig, this.menuManager, this.langConfig);
                                       _jvm_bridge_168(this.lvlBuyAcceptMenu, this.levelBuyAcceptMenuConfig, this.menuManager, this.langConfig, this.ppAPI);
                                       _jvm_bridge_170(
                                          this.clanLevelMenu,
                                          this.levelMenuConfig,
                                          this.tradeResourceMenu,
                                          this.lvlBuyAcceptMenu,
                                          this.menuManager,
                                          this.jdbiExecutor,
                                          _jvm_bridge_169(this.settingsConfig).values()
                                       );
                                       _jvm_bridge_171(
                                          this.glowMemberMenu,
                                          this.glowMemberMenuConfig,
                                          this.menuManager,
                                          this.playerManager,
                                          this.glowUpdater,
                                          this.jdbiExecutor,
                                          this.langConfig
                                       );
                                       _jvm_bridge_172(
                                          this.glowMemberSelectorMenu,
                                          this.glowMemberSelectorMenuConfig,
                                          this.glowMemberMenu,
                                          this.menuManager,
                                          this.playerManager,
                                          this.langConfig,
                                          this.jdbiExecutor
                                       );
                                       _jvm_bridge_173(
                                          this.clanGlobalGlowMenu,
                                          this.globalGlowMenuConfig,
                                          this.glowMemberSelectorMenu,
                                          this.menuManager,
                                          this.playerManager,
                                          this.glowUpdater
                                       );
                                       _jvm_bridge_174(
                                          this.clanMainMenu,
                                          this.menuManager,
                                          this.clanMemberMenu,
                                          this.clanLevelMenu,
                                          this.clanGlobalGlowMenu,
                                          this.playerManager,
                                          this.mainMenuConfig,
                                          this.jdbiExecutor,
                                          this.langConfig,
                                          this.clansConfig
                                       );
                                       _jvm_bridge_175(
                                          this.kickConfirmationMenu,
                                          this.kickConfirmationMenuConfig,
                                          this.menuManager,
                                          this.playerManager,
                                          this.langConfig,
                                          this.glowUpdater
                                       );
                                       _jvm_bridge_176(this.clanMenuManager, this.clanMainMenu, this.clanMemberMenu);
                                       _jvm_bridge_177(
                                          this.gameListener,
                                          this,
                                          this.playerManager,
                                          this.clanManager,
                                          this.placeBreakBlockExpConfig,
                                          this.killEntityExpConfig,
                                          this.glowUpdater,
                                          this.clansConfig
                                       );
                                       _jvm_bridge_178(
                                          this.commandClan,
                                          this,
                                          this.langConfig,
                                          this.clansConfig,
                                          this.playerManager,
                                          this.clanManager,
                                          this.clanMenuManager,
                                          this.economy,
                                          this.glowUpdater,
                                          this.jdbiExecutor,
                                          this.kickConfirmationMenu
                                       );
                                       _jvm_bridge_179(
                                          this.adminCommandClan,
                                          this,
                                          this.langConfig,
                                          this.clansConfig,
                                          this.playerManager,
                                          this.clanManager,
                                          this.clanMenuManager,
                                          this.economy,
                                          this.glowUpdater,
                                          this.jdbiExecutor,
                                          this.kickConfirmationMenu
                                       );
                                       _jvm_bridge_180(this.clanChatCommand, this, this.langConfig, this.clansConfig, this.playerManager);
                                       this.isAutoReloadEnabled = _jvm_bridge_181(this.clansConfig);
                                       return;
                                    case -1062405934:
                                       return;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1835531381:
                           Config var7 = (Config)var6.next();
                           byte[] var8 = (byte[])var2.get(_jvm_bridge_161(var7));
                           switch (var8 != null ? 1893177773 : 145305776) {
                              case 1893177773:
                                 switch (_jvm_bridge_162(var7, var8) ? -730114459 : -593794429) {
                                    case -730114459:
                                       var4 = -65918550 + 65918551;
                                       switch (var7 == this.settingsConfig ? -966828544 : 1051472673) {
                                          case -966828544:
                                             var5 = -617754744 ^ -617754743;
                                          case 1051472673:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -593794429:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 145305776:
                                 switch (-719665158) {
                                    case -719665158:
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
         case 1117963007:
            throw null;
         default:
            throw null;
      }
   }

   private ClanSettingsConfig _native_api_74() {
      switch ((8536 * 8537 & 1) != 0 ? -933313221 : 536537284) {
         case -933313221:
            throw null;
         case 536537284:
            return this.settingsConfig;
         default:
            throw null;
      }
   }

   private ClanGlobalGlowMenu _native_api_75() {
      switch ((4672 * 4673 & 1) != 0 ? 1713051214 : -1498828113) {
         case -1498828113:
            return this.clanGlobalGlowMenu;
         case 1713051214:
            throw null;
         default:
            throw null;
      }
   }

   private ClanKickConfirmationMenu _native_api_76() {
      switch ((2693 * 2694 & 1) != 0 ? -828104930 : -1410102096) {
         case -1410102096:
            return this.kickConfirmationMenu;
         case -828104930:
            throw null;
         default:
            throw null;
      }
   }

   private ClanMemberMenu _native_api_77() {
      switch ((7158 * 7159 & 1) != 0 ? -18539289 : -992999048) {
         case -992999048:
            return this.clanMemberMenu;
         case -18539289:
            throw null;
         default:
            throw null;
      }
   }

   private ClanGlowMemberMenu _native_api_78() {
      switch ((5879 * 5880 & 1) != 0 ? -1493523845 : -760774678) {
         case -1493523845:
            throw null;
         case -760774678:
            return this.glowMemberMenu;
         default:
            throw null;
      }
   }

   private PlayerPointsAPI _native_api_79() {
      switch ((4226 * 4227 & 1) != 0 ? -2024600044 : 1942066409) {
         case -2024600044:
            throw null;
         case 1942066409:
            return this.ppAPI;
         default:
            throw null;
      }
   }

   private void _native_api_80(Clan var1) {
      switch ((3879 * 3880 & 1) != 0 ? -638241156 : 1978552580) {
         case -638241156:
            throw null;
         case 1978552580:
            switch (var1 instanceof ClanImpl ? 1673439255 : -816060281) {
               case 1673439255:
                  _jvm_bridge_182((ClanImpl)var1);
               case -816060281:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static ClansPlugin _native_api_81() {
      switch ((7783 * 7784 & 1) != 0 ? 49878868 : -1489153781) {
         case -1489153781:
            return _jvm_bridge_183();
         case 49878868:
            throw null;
         default:
            throw null;
      }
   }

   private ClansConfig _native_api_82() {
      switch ((4082 * 4083 & 1) != 0 ? -1764150569 : -418090509) {
         case -1764150569:
            throw null;
         case -418090509:
            return this.clansConfig;
         default:
            throw null;
      }
   }

   private boolean _native_api_83() {
      switch ((3768 * 3769 & 1) != 0 ? -235287594 : -1494013735) {
         case -1494013735:
            switch (_jvm_bridge_184(this)
                     .getPluginManager()
                     .getPlugin(
                        new String(new char[]{(char)('몮' ^ '뫸'), (char)(30217 ^ 30312), (char)(16086 ^ 16035), (char)(29049 ^ 28949), (char)(22194 ^ 22214)})
                     )
                  == null
               ? 1364155949
               : 510671813) {
               case 510671813:
                  RegisteredServiceProvider var1 = _jvm_bridge_185(this).getServicesManager().getRegistration(Economy.class);
                  switch (var1 == null ? -827260041 : -1269195662) {
                     case -1269195662:
                        this.economy = (Economy)var1.getProvider();

                        return ((switch (this.economy != null ? -1555185322 : 1148981519) {
                           case -1555185322 -> {
                              yield 1459960012 ^ 1459960013;
                              switch (1930443063) {
                                 case 1930443063:
                                 default:
                                    throw null;
                              }
                           }
                           case 1148981519 -> 1984671378 ^ 1984671378;
                           default -> throw null;
                        }) != 0);
                     case -827260041:
                        return ((-211141158 + 211141158) != 0);
                     default:
                        throw null;
                  }
               case 1364155949:
                  return ((-244766825 + 244766825) != 0);
               default:
                  throw null;
            }
         case -235287594:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_84() {
      switch ((8011 * 8012 & 1) != 0 ? -613729879 : 431320979) {
         case -613729879:
            throw null;
         case 431320979:
            switch (Bukkit.getPluginManager()
                  .isPluginEnabled(
                     new String(
                        new char[]{
                           (char)('訏' ^ '詟'),
                           (char)('\ue94d' ^ '\ue921'),
                           (char)(30042 ^ 30011),
                           (char)(20945 ^ 20904),
                           (char)(20223 ^ 20122),
                           (char)('\ueed1' ^ '\ueea3'),
                           (char)('陑' ^ '阁'),
                           (char)(11284 ^ 11387),
                           (char)('흯' ^ '휆'),
                           (char)('雈' ^ '隦'),
                           (char)('쳴' ^ '첀'),
                           (char)('舒' ^ '艡')
                        }
                     )
                  )
               ? 2135667263
               : -1663611064) {
               case -1663611064:
                  return (((94997554 ^ -94997554) + ((94997554 & -94997554) << 1)) != 0);
               case 2135667263:
                  this.ppAPI = _jvm_bridge_187(_jvm_bridge_186());
                  return ((2121020824 ^ 2121020825) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private JdbiExecutor _native_api_85() {
      switch ((4237 * 4238 & 1) != 0 ? 918831585 : 104479396) {
         case 104479396:
            return this.jdbiExecutor;
         case 918831585:
            throw null;
         default:
            throw null;
      }
   }

   private LangConfig _native_api_86() {
      switch ((4215 * 4216 & 1) != 0 ? 2041535429 : -882262156) {
         case -882262156:
            return this.langConfig;
         case 2041535429:
            throw null;
         default:
            throw null;
      }
   }

   private ClanPlayerManager _native_api_87() {
      switch ((6296 * 6297 & 1) != 0 ? 6733533 : 1622974457) {
         case 6733533:
            throw null;
         case 1622974457:
            return this.playerManager;
         default:
            throw null;
      }
   }

   private Jdbi _native_api_88() {
      switch ((3387 * 3388 & 1) != 0 ? -1475575542 : -188516244) {
         case -1475575542:
            throw null;
         case -188516244:
            return this.jdbi;
         default:
            throw null;
      }
   }

   private JdbiExecutor _native_api_89() {
      switch ((5491 * 5492 & 1) != 0 ? 2068521101 : -1456446026) {
         case -1456446026:
            return this.jdbiExecutor;
         case 2068521101:
            throw null;
         default:
            throw null;
      }
   }

   private MenuManager _native_api_90() {
      switch ((6485 * 6486 & 1) != 0 ? -1415397765 : -1275772674) {
         case -1415397765:
            throw null;
         case -1275772674:
            return this.menuManager;
         default:
            throw null;
      }
   }

   private ClanManager _native_api_91() {
      switch ((1859 * 1860 & 1) != 0 ? 156738259 : 1754900070) {
         case 156738259:
            throw null;
         case 1754900070:
            return this.clanManager;
         default:
            throw null;
      }
   }

   private void _native_api_92(ConnectionInfo var1) {
      switch ((3109 * 3110 & 1) != 0 ? -163688695 : -322280520) {
         case -322280520:
            switch (_jvm_bridge_188() ? 1773438813 : 238619851) {
               case 238619851:
                  _jvm_bridge_190(this, var1);
                  ClansDao.DAO_CLASS.clazz = ClansDaoSQLite.class;
                  return;
               case 1773438813:
                  _jvm_bridge_189(this, var1);
                  ClansDao.DAO_CLASS.clazz = ClansDaoMySQL.class;
                  switch (1799828179) {
                     case 1799828179:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -163688695:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_93(ConnectionInfo var1) {
      if ((9330 * 9331 & 1) != 0) {
         throw null;
      } else {
         HikariConfig var2 = new HikariConfig();
         String var10001 = _jvm_bridge_191(var1);
         String var9 = _jvm_bridge_193(var1);
         int var8 = _jvm_bridge_192(var1);
         String var7 = var10001;
         _jvm_bridge_194(
            var2,
            new String(
                  new char[]{
                     (char)(5217 ^ 5131),
                     (char)(23040 ^ 23140),
                     (char)(6391 ^ 6293),
                     (char)('\uee7f' ^ '\uee1c'),
                     (char)('\ue344' ^ '\ue37e'),
                     (char)(21739 ^ 21638),
                     (char)('녅' ^ '넼'),
                     (char)('鼑' ^ '齢'),
                     (char)('\uddd9' ^ '\udda8'),
                     (char)('롉' ^ '력'),
                     (char)(24276 ^ 24302),
                     (char)('麠' ^ '麏'),
                     (char)(29726 ^ 29745)
                  }
               )
               + var7
               + new String(new char[]{(char)('묣' ^ '묙')})
               + var8
               + new String(new char[]{(char)('進' ^ '逝')})
               + var9
               + _str_198e82(6, -222744634)
         );
         _jvm_bridge_196(var2, _jvm_bridge_195(var1));
         _jvm_bridge_198(var2, _jvm_bridge_197(var1));
         SqlHikariDataSource var3 = new SqlHikariDataSource(var2);
         this.jdbi = _jvm_bridge_199(var3);
         _jvm_bridge_200(this.jdbi, new CaffeineCachePlugin());
         _jvm_bridge_201(this.jdbi, new SqlObjectPlugin());

         try (InputStream var4 = this.getClass().getResourceAsStream(_str_198e82(7, 342914318))) {
            _jvm_bridge_203(this.jdbi, _jvm_bridge_202(var4));
            _jvm_bridge_205(this.jdbi, _jvm_bridge_204());
         } catch (IOException var12) {
            throw new RuntimeException(var12);
         }

         _jvm_bridge_206(this.jdbi);
         ExecutorService var13 = Executors.newFixedThreadPool(-2087084590 ^ -2087084582);
         this.jdbiExecutor = _jvm_bridge_207(this.jdbi, var13);
      }
   }

   private void _native_api_94(ConnectionInfo var1) {
      if ((2436 * 2437 & 1) != 0) {
         throw null;
      } else {
         File var2 = new File(
            _jvm_bridge_208(this),
            new String(
               new char[]{
                  (char)('쬅' ^ '쭆'),
                  (char)('\udf2d' ^ '\udf41'),
                  (char)('謜' ^ '譽'),
                  (char)('\ue24f' ^ '\ue221'),
                  (char)('\ueec4' ^ '\ueeb7'),
                  (char)('왼' ^ '옸'),
                  (char)('춯' ^ '췎'),
                  (char)(29592 ^ 29676),
                  (char)(12415 ^ 12318),
                  (char)(5801 ^ 5835),
                  (char)('ꌆ' ^ 'ꍧ'),
                  (char)(26891 ^ 27000),
                  (char)(10692 ^ 10657),
                  (char)('폐' ^ '폾'),
                  (char)(13468 ^ 13560),
                  (char)('귪' ^ '궈')
               }
            )
         );
         if (!_jvm_bridge_209(var2)) {
            try {
               _jvm_bridge_210(var2);
            } catch (IOException var10) {
               throw new RuntimeException(var10);
            }
         }

         HikariConfig var3 = new HikariConfig();
         _jvm_bridge_211(var3, _str_198e82(8, -1236267924));
         _jvm_bridge_212(var3, _str_198e82(9, -939040716));
         String var8 = String.valueOf(var2);
         _jvm_bridge_213(var3, _str_198e82(10, 1776206426) + var8);
         SqlHikariDataSource var4 = new SqlHikariDataSource(var3);
         this.jdbi = _jvm_bridge_214(var4);
         _jvm_bridge_215(this.jdbi, new CaffeineCachePlugin());
         _jvm_bridge_216(this.jdbi, new SqlObjectPlugin());

         try (InputStream var5 = this.getClass().getResourceAsStream(_str_198e82(7, 342914318))) {
            _jvm_bridge_218(this.jdbi, _jvm_bridge_217(var5));
         } catch (IOException var12) {
            throw new RuntimeException(var12);
         }

         _jvm_bridge_219(this.jdbi);
         ExecutorService var13 = Executors.newFixedThreadPool(-1393254873 ^ -1393254865);
         this.jdbiExecutor = _jvm_bridge_220(this.jdbi, var13);
      }
   }

   private void _native_api_95() {
      switch ((4080 * 4081 & 1) != 0 ? 306694077 : 139308394) {
         case 139308394:
            super.onLoad();
            return;
         case 306694077:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_96(InputStream var0, Handle var1) {
      switch ((843 * 844 & 1) != 0 ? -957242596 : 1731918671) {
         case -957242596:
            throw null;
         case 1731918671:
            _jvm_bridge_222(_jvm_bridge_221(var1, new String(var0.readAllBytes())));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_97(Handle var0) {
      switch ((1829 * 1830 & 1) != 0 ? 1146670513 : -1350939471) {
         case -1350939471:
            _jvm_bridge_224(
               _jvm_bridge_223(
                  var0,
                  new String(
                     new char[]{
                        (char)(7984 ^ 8035),
                        (char)('隵' ^ '雰'),
                        (char)(21894 ^ 21970),
                        (char)(19180 ^ 19148),
                        (char)('천' ^ '쳜'),
                        (char)('ꡒ' ^ 'ꠒ'),
                        (char)('흂' ^ '휥'),
                        (char)('\ue1d1' ^ '\ue1a3'),
                        (char)('릝' ^ '맲'),
                        (char)(21040 ^ 21061),
                        (char)(21800 ^ 21848),
                        (char)('놜' ^ '뇃'),
                        (char)('멑' ^ '먲'),
                        (char)('遤' ^ '逋'),
                        (char)(19948 ^ 19842),
                        (char)('횷' ^ '훔'),
                        (char)(17005 ^ 16908),
                        (char)(5202 ^ 5158),
                        (char)(23309 ^ 23378),
                        (char)(27494 ^ 27403),
                        (char)('샵' ^ '삔'),
                        (char)(9390 ^ 9430),
                        (char)(15081 ^ 15030),
                        (char)('쵞' ^ '촲'),
                        (char)(22251 ^ 22158),
                        (char)('\ue639' ^ '\ue657'),
                        (char)('諂' ^ '諢'),
                        (char)(25364 ^ 25385),
                        (char)(23780 ^ 23748),
                        (char)('떃' ^ '떲'),
                        (char)(26774 ^ 26790),
                        (char)(30684 ^ 30700),
                        (char)(12936 ^ 12984),
                        (char)('렓' ^ '렣'),
                        (char)(7239 ^ 7287),
                        (char)('\ua6fb' ^ 'ꛋ')
                     }
                  )
               )
            );
            return;
         case 1146670513:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_98(InputStream var0, Handle var1) {
      switch ((2391 * 2392 & 1) != 0 ? -749423746 : 1603500650) {
         case -749423746:
            throw null;
         case 1603500650:
            _jvm_bridge_226(_jvm_bridge_225(var1, new String(var0.readAllBytes())));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_99(Map var0, Map var1, File var2, byte[] var3) {
      switch ((4527 * 4528 & 1) != 0 ? 2054000875 : 1152592137) {
         case 1152592137:
            switch (!Arrays.equals((byte[])var0.get(var2), var3) ? -1068122370 : 1708875226) {
               case -1068122370:
                  var1.put(var2, var3);
               case 1708875226:
                  return;
               default:
                  throw null;
            }
         case 2054000875:
            throw null;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_100() {
      if ((1606 * 1607 & 1) != 0) {
         throw null;
      } else if (this.isAutoReloadEnabled
         && this.configScan.compareAndSet((((256294259 ^ -256294259) + ((256294259 & -256294259) << 1)) != 0), ((-2039230210 ^ -2039230209) != 0))) {
         int var1 = (35149859 ^ -35149859) + ((35149859 & -35149859) << 1);
         boolean var6 = false /* VF: Semaphore variable */;

         label77: {
            try {
               var6 = true;
               Map var2 = this.observedConfigs;
               Map var3 = _jvm_bridge_227(this);
               if (_jvm_bridge_228(this, var3).isEmpty()) {
                  var6 = false;
                  break label77;
               }

               Bukkit.getScheduler().runTask(this, _jvm_bridge_229(this, var2, var3));
               var1 = (203179234 ^ -203179233) + ((203179234 & -203179233) << 1);
               var6 = false;
            } finally {
               if (var6) {
                  if (var1 == 0) {
                     this.configScan.set(((-736166436 ^ -736166436) != 0));
                  }
               }
            }

            if (var1 == 0) {
               this.configScan.set(((-1522340278 ^ -1522340278) != 0));
            }

            return;
         }

         if (var1 == 0) {
            this.configScan.set(((-237297566 + 237297566) != 0));
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_101(Map var1, Map var2) {
      if ((5266 * 5267 & 1) != 0) {
         throw null;
      } else {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            if (this.isAutoReloadEnabled) {
               if (this.observedConfigs == var1) {
                  _jvm_bridge_230(this, var2);
                  var5 = false;
               } else {
                  var5 = false;
               }
            } else {
               var5 = false;
            }
         } finally {
            if (var5) {
               this.configScan.set(((-223558735 + 223558735) != 0));
            }
         }

         this.configScan.set(((-56035906 + 56035906) != 0));
      }
   }

   private void _native_api_102(Player var1) {
      switch ((2170 * 2171 & 1) != 0 ? 1034962405 : -579048069) {
         case -579048069:
            switch (!this.playerManager.hasPlayer(var1) ? -705721609 : 33642377) {
               case -705721609:
                  this.playerManager.register(var1, this.clanManager).exceptionally(_jvm_bridge_231()).toCompletableFuture().join();
               case 33642377:
                  return;
               default:
                  throw null;
            }
         case 1034962405:
            throw null;
         default:
            throw null;
      }
   }

   private static ClanPlayer _native_api_103(Throwable var0) {
      switch ((7589 * 7590 & 1) != 0 ? -894175078 : -1389729433) {
         case -1389729433:
            _jvm_bridge_233(_jvm_bridge_232())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('쑨' ^ '쁖'),
                        (char)(31720 ^ 32672),
                        (char)('\ue7b2' ^ '\ue38a'),
                        (char)('\ued0d' ^ '\ue93c'),
                        (char)('\uab27' ^ '꼝'),
                        (char)(10781 ^ 11821),
                        (char)('\ue6cd' ^ '\ue6ed'),
                        (char)('\uee40' ^ '\uea7a'),
                        (char)(32394 ^ 31409),
                        (char)(11999 ^ 10991),
                        (char)('ꄹ' ^ 'ꔄ'),
                        (char)(4829 ^ 5869)
                     }
                  ),
                  var0
               );
            return null;
         case -894175078:
            throw null;
         default:
            throw null;
      }
   }

   private ClanMenuManager _native_api_104() {
      switch ((5454 * 5455 & 1) != 0 ? -1019901732 : -1577647032) {
         case -1577647032:
            return this.clanMenuManager;
         case -1019901732:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_105() {
      return SqlYamlConfiguration::loadConfiguration;
   }

   private static Supplier _jvm_bridge_106(ClansPlugin var0) {
      return () -> this._native_api_104();
   }

   private static Consumer _jvm_bridge_107(ClansPlugin var0) {
      return var1 -> this._native_api_102(var1);
   }

   private static Function _jvm_bridge_108() {
      return Config::sourceFile;
   }

   private static Runnable _jvm_bridge_109(ClansPlugin var0) {
      return () -> this._native_api_100();
   }

   private static BiConsumer _jvm_bridge_110(Map var0, Map var1) {
      return (var2, var3) -> _native_api_99(var0, var1, var2, var3);
   }

   private static HandleConsumer _jvm_bridge_111(InputStream var0) {
      return var1 -> _native_api_98(var0, var1);
   }

   private static HandleConsumer _jvm_bridge_112() {
      return var0 -> _native_api_97(var0);
   }

   private static HandleConsumer _jvm_bridge_113(InputStream var0) {
      return var1 -> _native_api_96(var0, var1);
   }

   private static Runnable _jvm_bridge_114(ClansPlugin var0, Map var1, Map var2) {
      return () -> this._native_api_101(var1, var2);
   }

   private static Function _jvm_bridge_115() {
      return var0 -> _native_api_103(var0);
   }

   private static void _native_clinit_116() {
      _c_4026ea = new String[17];
      _b_a3da6a = new byte[17][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_cd3227();
   }

   private static Function _jvm_bridge_117() {
      return _lambda_bridge_44();
   }

   private static PluginConfig _jvm_bridge_118(ClansPlugin var0) {
      return var0.commonPluginConfig();
   }

   private static FileConfiguration _jvm_bridge_119(PluginConfig var0) {
      return var0.getConfig();
   }

   private static PluginConfig _jvm_bridge_120(ClansPlugin var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_121(PluginConfig var0) {
      var0.reloadConfig();
   }

   private static PluginConfig _jvm_bridge_122(ClansPlugin var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_123(PluginConfig var0) {
      var0.saveConfig();
   }

   private static PluginConfig _jvm_bridge_124(ClansPlugin var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_125(PluginConfig var0) {
      var0.saveDefaultConfig();
   }

   private static SqlSettings _jvm_bridge_126() {
      return SqlStorage.settings();
   }

   private static File _jvm_bridge_127(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static File _jvm_bridge_128(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static File _jvm_bridge_129(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static boolean _jvm_bridge_130(File var0) {
      return SqlFiles.exists(var0);
   }

   private static boolean _jvm_bridge_131(ClansPlugin var0) {
      return var0.setupEconomy();
   }

   private static Logger _jvm_bridge_132(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static PluginDescriptionFile _jvm_bridge_133(ClansPlugin var0) {
      return var0.getDescription();
   }

   private static Server _jvm_bridge_134(ClansPlugin var0) {
      return var0.getServer();
   }

   private static boolean _jvm_bridge_135(ClansPlugin var0) {
      return var0.setUpPlayerPoints();
   }

   private static Logger _jvm_bridge_136(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static PluginDescriptionFile _jvm_bridge_137(ClansPlugin var0) {
      return var0.getDescription();
   }

   private static Server _jvm_bridge_138(ClansPlugin var0) {
      return var0.getServer();
   }

   private static ConnectionInfo _jvm_bridge_139(kolbasa0823647195 var0) {
      return var0.kolbasa6835749210();
   }

   private static void _jvm_bridge_140(ClansPlugin var0, ConnectionInfo var1) {
      var0.initDB(var1);
   }

   private static Sound _jvm_bridge_141(ClansConfig var0) {
      return var0.getMenuItemClickSound();
   }

   private static void _jvm_bridge_142(ClansPlugin var0) {
      Fun.init(var0);
   }

   private static Supplier _jvm_bridge_143(ClansPlugin var0) {
      return _lambda_bridge_45(var0);
   }

   private static NavigableMap _jvm_bridge_144(ClanSettingsConfig var0) {
      return var0.getSettings();
   }

   private static boolean _jvm_bridge_145(Placeholders var0) {
      return var0.register();
   }

   private static Consumer _jvm_bridge_146(ClansPlugin var0) {
      return _lambda_bridge_46(var0);
   }

   private static void _jvm_bridge_147(ClansPlugin var0) {
      var0.startHashTask();
   }

   private static void _jvm_bridge_148() {
      Fun.shutdown();
   }

   private static void _jvm_bridge_149() {
      SqlStorage.close();
   }

   private static void _jvm_bridge_150() {
      SqlStorage.close();
   }

   private static boolean _jvm_bridge_151(ClansConfig var0) {
      return var0.isAutoReloadEnabled();
   }

   private static Function _jvm_bridge_152() {
      return _lambda_bridge_47();
   }

   private static File _jvm_bridge_153(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static File _jvm_bridge_154(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static Map _jvm_bridge_155(ClansPlugin var0) {
      return var0.readConfigFiles();
   }

   private static Runnable _jvm_bridge_156(ClansPlugin var0) {
      return _lambda_bridge_48(var0);
   }

   private static BiConsumer _jvm_bridge_157(Map var0, Map var1) {
      return _lambda_bridge_49(var0, var1);
   }

   private static Map _jvm_bridge_158(ClansPlugin var0) {
      return var0.readConfigFiles();
   }

   private static void _jvm_bridge_159(ClansPlugin var0, Map var1) {
      var0.reload(var1);
   }

   private static Map _jvm_bridge_160(ClansPlugin var0, Map var1) {
      return var0.findChangedConfigs(var1);
   }

   private static File _jvm_bridge_161(Config var0) {
      return var0.sourceFile();
   }

   private static boolean _jvm_bridge_162(Config var0, byte[] var1) {
      return var0.reload(var1);
   }

   private static File _jvm_bridge_163(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static File _jvm_bridge_164(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static boolean _jvm_bridge_165(Fun var0, byte[] var1, byte[] var2, boolean var3) {
      return var0.reload(var1, var2, var3);
   }

   private static void _jvm_bridge_166(
      ClanMemberMenu var0, ClanMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, JdbiExecutor var4, LangConfig var5
   ) {
      var0.reload(var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_167(ClanTradeResourceMenu var0, ClanTradeItemMenuConfig var1, MenuManager var2, LangConfig var3) {
      var0.reload(var1, var2, var3);
   }

   private static void _jvm_bridge_168(ClanLvlBuyAcceptMenu var0, ClanLevelBuyAcceptMenuConfig var1, MenuManager var2, LangConfig var3, PlayerPointsAPI var4) {
      var0.reload(var1, var2, var3, var4);
   }

   private static NavigableMap _jvm_bridge_169(ClanSettingsConfig var0) {
      return var0.getSettings();
   }

   private static void _jvm_bridge_170(
      ClanLevelMenu var0, ClanLevelMenuConfig var1, ClanTradeResourceMenu var2, ClanLvlBuyAcceptMenu var3, MenuManager var4, JdbiExecutor var5, Collection var6
   ) {
      var0.reload(var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_171(
      ClanGlowMemberMenu var0, ClanGlowMemberMenuConfig var1, MenuManager var2, ClanPlayerManager var3, GlowUpdater var4, JdbiExecutor var5, LangConfig var6
   ) {
      var0.reload(var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_172(
      ClanGlowMemberSelectorMenu var0,
      ClanGlowMemberSelectorMenuConfig var1,
      ClanGlowMemberMenu var2,
      MenuManager var3,
      ClanPlayerManager var4,
      LangConfig var5,
      JdbiExecutor var6
   ) {
      var0.reload(var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_173(
      ClanGlobalGlowMenu var0, ClanGlobalGlowMenuConfig var1, ClanGlowMemberSelectorMenu var2, MenuManager var3, ClanPlayerManager var4, GlowUpdater var5
   ) {
      var0.reload(var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_174(
      ClanMainMenu var0,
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
      var0.reload(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private static void _jvm_bridge_175(
      ClanKickConfirmationMenu var0, ClanKickConfirmationMenuConfig var1, MenuManager var2, ClanPlayerManager var3, LangConfig var4, GlowUpdater var5
   ) {
      var0.reload(var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_176(ClanMenuManager var0, ClanMainMenu var1, ClanMemberMenu var2) {
      var0.reload(var1, var2);
   }

   private static void _jvm_bridge_177(
      GameListener var0,
      Plugin var1,
      ClanPlayerManager var2,
      ClanManager var3,
      PlaceBreakBlockExpConfig var4,
      KillEntityExpConfig var5,
      GlowUpdater var6,
      ClansConfig var7
   ) {
      var0.reload(var1, var2, var3, var4, var5, var6, var7);
   }

   private static void _jvm_bridge_178(
      CommandClan var0,
      JavaPlugin var1,
      LangConfig var2,
      ClansConfig var3,
      ClanPlayerManager var4,
      ClanManager var5,
      ClanMenuManager var6,
      Economy var7,
      GlowUpdater var8,
      JdbiExecutor var9,
      ClanKickConfirmationMenu var10
   ) {
      var0.reload(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private static void _jvm_bridge_179(
      AdminCommandClan var0,
      JavaPlugin var1,
      LangConfig var2,
      ClansConfig var3,
      ClanPlayerManager var4,
      ClanManager var5,
      ClanMenuManager var6,
      Economy var7,
      GlowUpdater var8,
      JdbiExecutor var9,
      ClanKickConfirmationMenu var10
   ) {
      var0.reload(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private static void _jvm_bridge_180(ClanChatCommand var0, JavaPlugin var1, LangConfig var2, ClansConfig var3, ClanPlayerManager var4) {
      var0.reload(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_181(ClansConfig var0) {
      return var0.isAutoReloadEnabled();
   }

   private static void _jvm_bridge_182(ClanImpl var0) {
      var0.refreshStorage();
   }

   private static ClansPlugin _jvm_bridge_183() {
      return _f_1be52e();
   }

   private static Server _jvm_bridge_184(ClansPlugin var0) {
      return var0.getServer();
   }

   private static Server _jvm_bridge_185(ClansPlugin var0) {
      return var0.getServer();
   }

   private static PlayerPoints _jvm_bridge_186() {
      return PlayerPoints.getInstance();
   }

   private static PlayerPointsAPI _jvm_bridge_187(PlayerPoints var0) {
      return var0.getAPI();
   }

   private static boolean _jvm_bridge_188() {
      return SqlStorage.mysql();
   }

   private static void _jvm_bridge_189(ClansPlugin var0, ConnectionInfo var1) {
      var0.initMySQL(var1);
   }

   private static void _jvm_bridge_190(ClansPlugin var0, ConnectionInfo var1) {
      var0.initSQLite(var1);
   }

   private static String _jvm_bridge_191(ConnectionInfo var0) {
      return var0.host();
   }

   private static int _jvm_bridge_192(ConnectionInfo var0) {
      return var0.port();
   }

   private static String _jvm_bridge_193(ConnectionInfo var0) {
      return var0.database();
   }

   private static void _jvm_bridge_194(HikariConfig var0, String var1) {
      var0.setJdbcUrl(var1);
   }

   private static String _jvm_bridge_195(ConnectionInfo var0) {
      return var0.user();
   }

   private static void _jvm_bridge_196(HikariConfig var0, String var1) {
      var0.setUsername(var1);
   }

   private static String _jvm_bridge_197(ConnectionInfo var0) {
      return var0.password();
   }

   private static void _jvm_bridge_198(HikariConfig var0, String var1) {
      var0.setPassword(var1);
   }

   private static Jdbi _jvm_bridge_199(DataSource var0) {
      return Jdbi.create(var0);
   }

   private static Jdbi _jvm_bridge_200(Jdbi var0, JdbiPlugin var1) {
      return var0.installPlugin(var1);
   }

   private static Jdbi _jvm_bridge_201(Jdbi var0, JdbiPlugin var1) {
      return var0.installPlugin(var1);
   }

   private static HandleConsumer _jvm_bridge_202(InputStream var0) {
      return _lambda_bridge_50(var0);
   }

   private static void _jvm_bridge_203(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static HandleConsumer _jvm_bridge_204() {
      return _lambda_bridge_51();
   }

   private static void _jvm_bridge_205(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static void _jvm_bridge_206(Jdbi var0) {
      ClanSchema.kolbasa9164320578(var0);
   }

   private static JdbiExecutor _jvm_bridge_207(Jdbi var0, Executor var1) {
      return JdbiExecutor.create(var0, var1);
   }

   private static File _jvm_bridge_208(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static boolean _jvm_bridge_209(File var0) {
      return SqlFiles.exists(var0);
   }

   private static boolean _jvm_bridge_210(File var0) {
      return SqlFiles.createNewFile(var0);
   }

   private static void _jvm_bridge_211(HikariConfig var0, String var1) {
      var0.setDriverClassName(var1);
   }

   private static void _jvm_bridge_212(HikariConfig var0, String var1) {
      var0.setConnectionTestQuery(var1);
   }

   private static void _jvm_bridge_213(HikariConfig var0, String var1) {
      var0.setJdbcUrl(var1);
   }

   private static Jdbi _jvm_bridge_214(DataSource var0) {
      return Jdbi.create(var0);
   }

   private static Jdbi _jvm_bridge_215(Jdbi var0, JdbiPlugin var1) {
      return var0.installPlugin(var1);
   }

   private static Jdbi _jvm_bridge_216(Jdbi var0, JdbiPlugin var1) {
      return var0.installPlugin(var1);
   }

   private static HandleConsumer _jvm_bridge_217(InputStream var0) {
      return _lambda_bridge_52(var0);
   }

   private static void _jvm_bridge_218(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static void _jvm_bridge_219(Jdbi var0) {
      ClanSchema.kolbasa9164320578(var0);
   }

   private static JdbiExecutor _jvm_bridge_220(Jdbi var0, Executor var1) {
      return JdbiExecutor.create(var0, var1);
   }

   private static Script _jvm_bridge_221(Handle var0, String var1) {
      return var0.createScript(var1);
   }

   private static int[] _jvm_bridge_222(Script var0) {
      return var0.execute();
   }

   private static Update _jvm_bridge_223(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static int _jvm_bridge_224(Update var0) {
      return var0.execute();
   }

   private static Script _jvm_bridge_225(Handle var0, String var1) {
      return var0.createScript(var1);
   }

   private static int[] _jvm_bridge_226(Script var0) {
      return var0.execute();
   }

   private static Map _jvm_bridge_227(ClansPlugin var0) {
      return var0.readConfigFiles();
   }

   private static Map _jvm_bridge_228(ClansPlugin var0, Map var1) {
      return var0.findChangedConfigs(var1);
   }

   private static Runnable _jvm_bridge_229(ClansPlugin var0, Map var1, Map var2) {
      return _lambda_bridge_53(var0, var1, var2);
   }

   private static void _jvm_bridge_230(ClansPlugin var0, Map var1) {
      var0.reload(var1);
   }

   private static Function _jvm_bridge_231() {
      return _lambda_bridge_54();
   }

   private static ClansPlugin _jvm_bridge_232() {
      return getInstance();
   }

   private static Logger _jvm_bridge_233(ClansPlugin var0) {
      return var0.getLogger();
   }
}
