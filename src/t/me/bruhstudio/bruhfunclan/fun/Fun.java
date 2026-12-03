package t.me.bruhstudio.bruhfunclan.fun;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.IsoFields;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.ToIntFunction;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.HandleCallback;
import org.jdbi.v3.core.HandleConsumer;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.mapper.RowMapper;
import org.jdbi.v3.core.result.ResultIterable;
import org.jdbi.v3.core.statement.Query;
import org.jdbi.v3.core.statement.SqlStatement;
import org.jdbi.v3.core.statement.StatementContext;
import org.jdbi.v3.core.statement.Update;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClanSettingsConfig;
import t.me.bruhstudio.bruhfunclan.storage.SqlFiles;
import t.me.bruhstudio.bruhfunclan.storage.SqlYamlConfiguration;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public final class Fun {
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
   public static Fun I;
   public final ClansPlugin plugin;
   public final FunStore store;
   public final MiniMessage mm = MiniMessage.miniMessage();
   public FileConfiguration cfg;
   public FileConfiguration menuCfg;
   public FunUi ui;
   public FunQuests quests;
   public FunCommands commands;
   private List<ClanSetting> levels = new ArrayList<>();
   private final Map<UUID, Long> cooldowns = new ConcurrentHashMap<>();
   private List<Fun.TopRow> topCache = List.of();
   private long topCacheAt;
   private static String[] _c_a3acd2;
   private static byte[][] _b_543d1;

   private Fun(ClansPlugin var1) {
      this.plugin = var1;
      this.store = new FunStore(var1.getJdbi(), var1.getLogger());
   }

   public static void init(ClansPlugin var0) {
      _native_api_56(var0);
   }

   public static void shutdown() {
      _native_api_57();
   }

   public void reload() {
      this._native_api_58();
   }

   public boolean reload(byte[] var1, byte[] var2, boolean var3) {
      return this._native_api_59(var1, var2, var3);
   }

   private FileConfiguration parseYaml(String var1, byte[] var2) {
      return this._native_api_60(var1, var2);
   }

   private void refreshConfiguration() {
      this._native_api_61();
   }

   private FileConfiguration loadYaml(String var1) {
      return this._native_api_62(var1);
   }

   public List<ClanSetting> levels() {
      return this._native_api_63();
   }

   public ClanSetting level(int var1) {
      return this._native_api_64(var1);
   }

   public int maxLevel() {
      return this._native_api_65();
   }

   public ClanSetting levelByExp(int var1) {
      return this._native_api_66(var1);
   }

   public ClanSetting nextLevel(ClanSetting var1) {
      return this._native_api_67(var1);
   }

   public int storageOpen(Clan var1) {
      return this._native_api_68(var1);
   }

   public int storageOpen(Clan var1, int var2) {
      return this._native_api_69(var1, var2);
   }

   private void migrateLevels() {
      this._native_api_70();
   }

   public String fmt(long var1) {
      return this._native_api_71(var1);
   }

   public String legacyToMini(String var1) {
      return this._native_api_72(var1);
   }

   public String plain(String var1) {
      return this._native_api_73(var1);
   }

   public String duration(long var1) {
      return this._native_api_74(var1);
   }

   public Component msg(String var1, Object... var2) {
      return this._native_api_75(var1, var2);
   }

   public void send(CommandSender var1, String var2, Object... var3) {
      this._native_api_76(var1, var2, var3);
   }

   public String subst(String var1, Object... var2) {
      return this._native_api_77(var1, var2);
   }

   public Component mini(String var1, Object... var2) {
      return this._native_api_78(var1, var2);
   }

   private ZoneId zone() {
      return this._native_api_79();
   }

   public String weekKey() {
      return this._native_api_80();
   }

   public String date(long var1) {
      return this._native_api_81(var1);
   }

   public boolean cooldown(Player var1) {
      return this._native_api_82(var1);
   }

   public synchronized List<Fun.TopRow> topAll() {
      return this._native_api_83();
   }

   public List<Fun.TopRow> topVisible() {
      return this._native_api_84();
   }

   public int placeOf(String var1) {
      return this._native_api_85(var1);
   }

   public void invalidateTop() {
      this._native_api_86();
   }

   public void onLevelUp(Clan var1, int var2, int var3) {
      this._native_api_87(var1, var2, var3);
   }

   public static Menu menu(MenuManager var0, String var1, String var2, String var3, int var4) {
      return _native_api_88(var0, var1, var2, var3, var4);
   }

   public double expMultiplier(Clan var1) {
      return this._native_api_89(var1);
   }

   public void onClanDeleted(String var1) {
      this._native_api_90(var1);
   }

   public void onMemberJoin(Clan var1, String var2) {
      this._native_api_91(var1, var2);
   }

   private static ToIntFunction _lambda_bridge_41() {
      return _jvm_bridge_96();
   }

   private static HandleConsumer _lambda_bridge_42(Fun var0, TreeMap var1, int[] var2) {
      switch ((4443 * 4444 & 1) != 0 ? -1776693895 : 1464905120) {
         case -1776693895:
            throw null;
         case 1464905120:
            return _jvm_bridge_97(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static HandleCallback _lambda_bridge_43(Fun var0) {
      return _jvm_bridge_98(var0);
   }

   private static RowMapper _lambda_bridge_44(Fun var0) {
      return _jvm_bridge_99(var0);
   }

   private static RowMapper _lambda_bridge_45() {
      return _jvm_bridge_100();
   }

   private static void _sec_2af57f() {
   }

   static {
      _native_clinit_101();
   }

   private static Fun _f_d9c127() {
      return I;
   }

   private static Fun _f_9927b9() {
      return I;
   }

   private static Fun _f_83f7ad() {
      return I;
   }

   private static Fun _f_59a345() {
      return I;
   }

   private static String _str_9276da(int var0, int var1) {
      String var2 = _c_a3acd2[var0];
      switch (var2 != null ? -314619055 : 1358726126) {
         case -314619055:
            return var2;
         case 1358726126:
            byte[] var3 = _b_543d1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -80,
               -109,
               -48,
               42,
               119,
               -91,
               33,
               123,
               108,
               -23,
               112,
               -20,
               -76,
               -75,
               -42,
               -109,
               54,
               -71,
               -44,
               120,
               12,
               -100,
               -80,
               87,
               -125,
               -7,
               56,
               -86,
               40,
               112,
               -61,
               -51
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 792689369 : 1019803980) {
                  case 792689369:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-488388508) {
                        case -488388508:
                           continue;
                        default:
                           throw null;
                     }
                  case 1019803980:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a3acd2[var0] = var7;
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
      _b_543d1[0] = new byte[]{97, -100, 100, 82, -90, -68, -68, 11, -72, -28, -64, -112, 125, -70, 112, -47, -3, -31, 39};
      _b_543d1[1] = new byte[]{-50, -122, 66, -37, 5, -83, -79, -100};
      _b_543d1[2] = new byte[]{29, 95, 29, 101, -54, 96, -7, 46, -21, 39, -69, -66, 116, 122, 22, -42, -10, 96, 21, 53};
      _b_543d1[3] = new byte[]{41, -121, -64, -103, -12, -70, 34, -49};
      _b_543d1[4] = new byte[]{-103, -52, -120, 63};
      _b_543d1[5] = new byte[]{27, -3, 96, 82, -48, -42, -109, 21, -112};
      _b_543d1[6] = new byte[]{
         -94,
         -53,
         -114,
         58,
         101,
         -46,
         126,
         83,
         126,
         -99,
         47,
         -62,
         -90,
         -55,
         -119,
         -76,
         -44,
         -84,
         -39,
         1,
         78,
         -120,
         -128,
         47,
         -13,
         -19,
         11,
         -46,
         95,
         100,
         -12,
         69,
         -94,
         -19,
         -114,
         57,
         101,
         -47,
         127,
         110,
         126,
         -109,
         46,
         -10,
         86,
         89,
         105,
         2,
         -44,
         80,
         100,
         -16,
         -3,
         97,
         23,
         -59,
         97
      };
      _b_543d1[7] = new byte[]{-2, 1, 44, -76, -94, 55, -41, -27, -65, 123, -120, 114, 104};
      _b_543d1[8] = new byte[]{
         16,
         -64,
         121,
         126,
         -41,
         -39,
         -119,
         23,
         -52,
         -106,
         -40,
         -122,
         20,
         -62,
         126,
         -16,
         102,
         -89,
         46,
         69,
         -4,
         -125,
         119,
         107,
         65,
         -26,
         -4,
         -106,
         -19,
         111,
         3,
         1,
         16,
         -31,
         121,
         115,
         39,
         -69,
         -37,
         71,
         -88,
         -10,
         -71,
         -48,
         127,
         -86,
         31,
         -82,
         -57,
         -89,
         33,
         -82,
         92
      };
      _b_543d1[9] = new byte[]{-123, 77, -128, -42};
      _b_543d1[10] = new byte[]{19, 99, 79, 124, -44, 29, -85, 32, -62, 14, -2, -70, 8};
      _b_543d1[11] = new byte[]{26, -69, 16, -119, -39, -128, -13};
      _b_543d1[12] = new byte[]{-108, -64, -6, 56, 83, -32, 83, 110, 75, -80, 95, -17, -103, -15, -89, -116, 17, -6, -6, 124};
      _b_543d1[13] = new byte[]{37, -20, -78, 90, -30, -110, 87, 1, -6, -128, 16, -100, 63};
      _b_543d1[14] = new byte[]{9, -43, 119, -28};
   }

   private static void _str_chunk_1() {
      _b_543d1[15] = new byte[]{14, -47, 37, 23, -55, -81, -48, 70, -33, -83, -101, -47, 2};
      _b_543d1[16] = new byte[]{-40, 32, 16, -79, 31};
      _b_543d1[17] = new byte[]{118, 119, -50, -62, -74, 90, 53, -55, -74, 1, 101, 4, 105, 22, -41, 106, -18, 81, -43};
      _b_543d1[18] = new byte[]{
         -5,
         9,
         -71,
         109,
         44,
         46,
         36,
         26,
         90,
         85,
         57,
         -113,
         -62,
         53,
         -102,
         -11,
         2,
         70,
         -110,
         84,
         122,
         34,
         -8,
         48,
         -73,
         6,
         126,
         -122,
         82,
         -50,
         -118,
         -82,
         -58,
         47,
         -112,
         4,
         79,
         25,
         42,
         28,
         12,
         70,
         121,
         -50,
         -124,
         57,
         -74,
         -35,
         107,
         37,
         -91,
         90,
         87,
         12,
         -64,
         27,
         -49,
         14,
         55,
         -127,
         16,
         -23,
         -76,
         -128,
         -27,
         108,
         -106,
         68,
         14,
         20,
         91,
         20,
         17,
         91,
         55,
         -117,
         -34,
         25,
         -45,
         -4,
         14,
         49,
         -71,
         63,
         70,
         6,
         -75,
         56,
         -75,
         69,
         113,
         -55,
         94,
         -16,
         -113,
         -85,
         -120,
         113,
         -43,
         75,
         65,
         25,
         104,
         24,
         26,
         105,
         60,
         -118,
         -123,
         74,
         -75,
         -61,
         97,
         43,
         -47,
         25,
         120,
         34,
         -5,
         38,
         -69,
         69,
         61,
         -25,
         98,
         -21,
         -93,
         -99,
         -120,
         14,
         -84,
         8,
         12,
         84,
         102,
         24,
         24,
         87,
         59,
         -115,
         -55,
         74,
         -73,
         -44,
         125,
         37,
         -35,
         90,
         119,
         109,
         -16,
         45,
         -21,
         6,
         89,
         -19,
         99,
         -20,
         -54,
         -17,
         -53,
         98,
         -106,
         68,
         14,
         20,
         91,
         16,
         16,
         22,
         20,
         -67,
         -17
      };
      _b_543d1[19] = new byte[]{
         -93,
         70,
         72,
         -56,
         101,
         101,
         -35,
         -69,
         70,
         13,
         -62,
         60,
         -46,
         99,
         79,
         100,
         80,
         89,
         112,
         -85,
         106,
         36,
         76,
         -53,
         -27,
         43,
         -84,
         76,
         60,
         -80,
         63,
         13,
         -102,
         119,
         98,
         -42,
         88,
         68,
         -35,
         -27,
         10,
         83
      };
      _b_543d1[20] = new byte[]{50, -12, 47, 14, -74, -41, -43, 83, -95, -43, -126, -55, 108, -61};
      _b_543d1[21] = new byte[]{120, 0, -22, -92, -89, 50, 79, -11, -92, 111, 91, 108, 96, 46, -20, 13, -80, 45, -5, -10, -58, 27, -116, -43};
      _b_543d1[22] = new byte[]{60, 44, -92, -38, -72, 8, 67, -119, -67};
   }

   private static void _str_chunk_2() {
      _b_543d1[23] = new byte[]{74, 57, -115, 100, -62, 2, 127};
      _b_543d1[24] = new byte[]{-31, -121, 66, -125, 50};
      _b_543d1[25] = new byte[]{-26, 10, 12, 44, 33, 61};
   }

   private static void _native_api_56(ClansPlugin var0) {
      switch ((794 * 795 & 1) != 0 ? 1459432945 : -90579732) {
         case -90579732:
            Fun var1 = new Fun(var0);
            I = var1;
            _jvm_bridge_102(var1);
            var1.ui = new FunUi(var1);
            var1.quests = new FunQuests(var1);
            var1.commands = new FunCommands(var1);
            _jvm_bridge_103(var1);
            Bukkit.getPluginManager().registerEvents(var1.quests, var0);
            Bukkit.getPluginManager().registerEvents(var1.commands, var0);
            _jvm_bridge_104(var1.commands);
            return;
         case 1459432945:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_57() {
      switch ((5305 * 5306 & 1) != 0 ? -710372392 : -1840660365) {
         case -1840660365:
            switch (_jvm_bridge_105() != null ? 1205267350 : 831235872) {
               case 1205267350:
                  _jvm_bridge_107(_jvm_bridge_106().store);
                  I = null;
               case 831235872:
                  return;
               default:
                  throw null;
            }
         case -710372392:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_58() {
      switch ((3167 * 3168 & 1) != 0 ? -885598732 : -910105706) {
         case -910105706:
            this.cfg = _jvm_bridge_108(
               this,
               new String(
                  new char[]{
                     (char)(28999 ^ 28932),
                     (char)('흄' ^ '휨'),
                     (char)('ퟑ' ^ 'ힰ'),
                     (char)(27775 ^ 27665),
                     (char)('飆' ^ '颀'),
                     (char)(29252 ^ 29217),
                     (char)('총' ^ '쵼'),
                     (char)('꽔' ^ '꼠'),
                     (char)(30842 ^ 30735),
                     (char)('\uec3c' ^ '\uec4e'),
                     (char)(20836 ^ 20737),
                     (char)(16841 ^ 16826),
                     (char)('ꈎ' ^ 'ꈠ'),
                     (char)(27421 ^ 27492),
                     (char)(14555 ^ 14518),
                     (char)('\ua63c' ^ 'Ꙑ')
                  }
               )
            );
            this.menuCfg = _jvm_bridge_109(
               this,
               new String(
                  new char[]{
                     (char)(26892 ^ 26959),
                     (char)('\uef38' ^ '\uef54'),
                     (char)('钥' ^ '铄'),
                     (char)(24055 ^ 23961),
                     (char)(18772 ^ 18713),
                     (char)('\udab8' ^ '\udadd'),
                     (char)(29350 ^ 29384),
                     (char)('飄' ^ '颱'),
                     (char)(28707 ^ 28752),
                     (char)('덆' ^ '덨'),
                     (char)(14437 ^ 14364),
                     (char)('잛' ^ '쟶'),
                     (char)('錫' ^ '鍇')
                  }
               )
            );
            _jvm_bridge_110(this);
            return;
         case -885598732:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_59(byte[] var1, byte[] var2, boolean var3) {
      switch ((8020 * 8021 & 1) != 0 ? -1566758503 : -1288139373) {
         case -1566758503:
            throw null;
         case -1288139373:
            FileConfiguration var4 = _jvm_bridge_111(
               this,
               new String(
                  new char[]{
                     (char)('야' ^ '씿'),
                     (char)(18948 ^ 19048),
                     (char)('ꛉ' ^ 'ꚨ'),
                     (char)('鴹' ^ '鵗'),
                     (char)(6155 ^ 6221),
                     (char)(18121 ^ 18092),
                     (char)('钍' ^ '铬'),
                     (char)('ꁂ' ^ 'ꀶ'),
                     (char)(26306 ^ 26295),
                     (char)('쑥' ^ '쐗'),
                     (char)('\ueeac' ^ '\ueec9'),
                     (char)(5839 ^ 5820),
                     (char)('\ude0a' ^ '\ude24'),
                     (char)(20126 ^ 20199),
                     (char)(22347 ^ 22310),
                     (char)('숯' ^ '쉃')
                  }
               ),
               var1
            );
            FileConfiguration var5 = _jvm_bridge_112(
               this,
               new String(
                  new char[]{
                     (char)(28345 ^ 28410),
                     (char)(15943 ^ 15915),
                     (char)(25697 ^ 25600),
                     (char)('螔' ^ '蟺'),
                     (char)(7982 ^ 8035),
                     (char)('귞' ^ '궻'),
                     (char)(14324 ^ 14234),
                     (char)('谀' ^ '豵'),
                     (char)('엎' ^ '얽'),
                     (char)(4195 ^ 4173),
                     (char)(13872 ^ 13897),
                     (char)('꺆' ^ '껫'),
                     (char)(6797 ^ 6881)
                  }
               ),
               var2
            );
            switch (var4 == null ? -225540722 : 1842642944) {
               case -225540722:
                  label49:
                  switch (var5 == null ? -342712419 : -1292684916) {
                     case -1292684916:
                        break;
                     case -342712419:
                        switch (!var3 ? 637479559 : 364703165) {
                           case 364703165:
                              break label49;
                           case 637479559:
                              return ((527719327 ^ 527719327) != 0);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1842642944:
                  switch (var4 != null ? -1457517278 : -2139489813) {
                     case -1457517278:
                        this.cfg = var4;
                     case -2139489813:
                        switch (var5 != null ? -1044723085 : 1025850115) {
                           case -1044723085:
                              this.menuCfg = var5;
                           case 1025850115:
                              _jvm_bridge_113(this);
                              return ((-1351775156 ^ -1351775155) != 0);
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

   private FileConfiguration _native_api_60(String var1, byte[] var2) {
      if ((453 * 454 & 1) != 0) {
         throw null;
      } else if (var2 == null) {
         return null;
      } else {
         BoostedConfiguration var3 = _jvm_bridge_114();

         try {
            _jvm_bridge_115(var3, new String(var2, StandardCharsets.UTF_8));
            return var3;
         } catch (InvalidConfigurationException var6) {
            _jvm_bridge_116(this.plugin)
               .log(
                  Level.SEVERE,
                  new String(
                        new char[]{
                           (char)(22540 ^ 22607),
                           (char)('膚' ^ '臻'),
                           (char)(21760 ^ 21870),
                           (char)('\udcec' ^ '\udc82'),
                           (char)('싶' ^ '슙'),
                           (char)(8677 ^ 8593),
                           (char)('뱍' ^ '뱭'),
                           (char)(4934 ^ 4916),
                           (char)(15166 ^ 15195),
                           (char)('\uea07' ^ '\uea6b'),
                           (char)('듋' ^ '뒤'),
                           (char)('龔' ^ '鿵'),
                           (char)(19022 ^ 18986),
                           (char)('졏' ^ '졯')
                        }
                     )
                     + var1,
                  (Throwable)var6
               );
            return null;
         }
      }
   }

   private void _native_api_61() {
      switch ((4120 * 4121 & 1) != 0 ? 1525026638 : 516556610) {
         case 516556610:
            ArrayList var1 = new ArrayList(_jvm_bridge_118(_jvm_bridge_117(this.plugin)).values());
            var1.sort(Comparator.comparingInt(_jvm_bridge_119()));
            this.levels = var1;
            this.topCacheAt = 0L;
            switch (this.ui != null ? 583128360 : -2123002441) {
               case 583128360:
                  _jvm_bridge_120(this.ui);
               case -2123002441:
                  switch (this.quests != null ? 179536031 : 443332240) {
                     case 179536031:
                        _jvm_bridge_121(this.quests);
                     case 443332240:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1525026638:
            throw null;
         default:
            throw null;
      }
   }

   private FileConfiguration _native_api_62(String var1) {
      switch ((8519 * 8520 & 1) != 0 ? -1974955305 : 1237245910) {
         case -1974955305:
            throw null;
         case 1237245910:
            File var2 = new File(_jvm_bridge_122(this.plugin), var1);
            switch (!_jvm_bridge_123(var2) ? 1171414544 : 1910650127) {
               case 1171414544:
                  _jvm_bridge_124(this.plugin, var1, ((-21998394 + 21998394) != 0));
               case 1910650127:
                  return _jvm_bridge_125(var2);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<ClanSetting> _native_api_63() {
      switch ((1081 * 1082 & 1) != 0 ? -719531739 : -2139743805) {
         case -2139743805:
            return this.levels;
         case -719531739:
            throw null;
         default:
            throw null;
      }
   }

   private ClanSetting _native_api_64(int var1) {
      switch ((3837 * 3838 & 1) != 0 ? 1078436378 : -1264308716) {
         case -1264308716:
            Iterator var2 = this.levels.iterator();

            while (true) {
               switch (var2.hasNext() ? -684977851 : 445154885) {
                  case -684977851:
                     ClanSetting var3 = (ClanSetting)var2.next();
                     switch (_jvm_bridge_126(var3) == var1 ? -754007278 : -149521470) {
                        case -754007278:
                           return var3;
                        case -149521470:
                           switch (905988554) {
                              case 905988554:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 445154885:
                     return this.levels.get(this.levels.size() - ((71770322 ^ -71770321) + ((71770322 & -71770321) << 1)));
                  default:
                     throw null;
               }
            }
         case 1078436378:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_65() {
      switch ((3622 * 3623 & 1) != 0 ? -1534717104 : -594088278) {
         case -1534717104:
            throw null;
         case -594088278:
            return _jvm_bridge_127(this.levels.get(this.levels.size() - (-9176031 + 9176032)));
         default:
            throw null;
      }
   }

   private ClanSetting _native_api_66(int var1) {
      switch ((4943 * 4944 & 1) != 0 ? 1429030610 : 1126340790) {
         case 1126340790:
            ClanSetting var2 = this.levels.get(-2025163884 ^ -2025163884);
            Iterator var3 = this.levels.iterator();

            while (true) {
               switch (var3.hasNext() ? -1399881560 : -1043770750) {
                  case -1399881560:
                     ClanSetting var4 = (ClanSetting)var3.next();

                     var2 = switch (_jvm_bridge_128(var4) <= var1 ? 211290089 : 148065265) {
                        case 148065265 -> {
                        }
                        case 211290089 -> var4;
                        default -> throw null;
                     };
                     switch (932520305) {
                        case 932520305:
                           continue;
                        default:
                           throw null;
                     }
                  case -1043770750:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 1429030610:
            throw null;
         default:
            throw null;
      }
   }

   private ClanSetting _native_api_67(ClanSetting var1) {
      switch ((1931 * 1932 & 1) != 0 ? -1331650748 : -1082719903) {
         case -1331650748:
            throw null;
         case -1082719903:
            Iterator var2 = this.levels.iterator();

            while (true) {
               switch (var2.hasNext() ? 32056791 : -196382330) {
                  case -196382330:
                     return null;
                  case 32056791:
                     ClanSetting var3 = (ClanSetting)var2.next();
                     switch (_jvm_bridge_129(var3) == _jvm_bridge_130(var1) + (1019666534 ^ 1019666535) ? 139781425 : -992546162) {
                        case -992546162:
                           switch (101413688) {
                              case 101413688:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 139781425:
                           return var3;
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

   private int _native_api_68(Clan var1) {
      switch ((4872 * 4873 & 1) != 0 ? 1097941176 : -1880474805) {
         case -1880474805:
            int var2 = this.cfg
               .getInt(
                  new String(
                     new char[]{
                        (char)('蜞' ^ '蝭'),
                        (char)('귧' ^ '궓'),
                        (char)('묠' ^ '뭏'),
                        (char)(13123 ^ 13105),
                        (char)(6982 ^ 6951),
                        (char)(5848 ^ 5823),
                        (char)(21329 ^ 21300),
                        (char)('\ueab3' ^ '\uea9d'),
                        (char)('豋' ^ '谿'),
                        (char)(5554 ^ 5597),
                        (char)('讍' ^ '诹'),
                        (char)(28167 ^ 28262),
                        (char)(19671 ^ 19643)
                     }
                  )
               );
            return Math.min(var2, _jvm_bridge_131(var1.getSetting()) + _jvm_bridge_132(this.store, var1.getOwner()).size());
         case 1097941176:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_69(Clan var1, int var2) {
      switch ((1819 * 1820 & 1) != 0 ? -1641815230 : 1780320934) {
         case -1641815230:
            throw null;
         case 1780320934:
            return Math.min(var2, _jvm_bridge_133(this, var1));
         default:
            throw null;
      }
   }

   private void _native_api_70() {
      if ((1489 * 1490 & 1) != 0) {
         throw null;
      } else {
         try {
            String var1 = _jvm_bridge_134(this.store, _str_9276da(0, 499280573));
            if (var1 != null && var1.startsWith(_str_9276da(1, -2081063917))) {
               return;
            }

            File var2 = new File(_jvm_bridge_135(this.plugin), _str_9276da(2, 564961518));
            if (!_jvm_bridge_136(var2)) {
               return;
            }

            YamlConfiguration var3 = _jvm_bridge_137(var2);
            ConfigurationSection var4 = var3.getConfigurationSection(_str_9276da(3, -949718550));
            if (var4 == null) {
               return;
            }

            TreeMap var5 = new TreeMap();

            for (String var7 : var4.getKeys(((258833239 ^ 258833239) != 0))) {
               var5.put(Integer.parseInt(var7), var4.getInt(var7 + _str_9276da(4, 1696610823)));
            }

            int[] var13 = new int[1310610156 ^ 1310610157];
            var13[(32368732 ^ -32368732) + ((32368732 & -32368732) << 1)] = (194197033 ^ -194197033) + ((194197033 & -194197033) << 1);
            int[] var10 = var13;
            _jvm_bridge_140(_jvm_bridge_138(this.plugin), _jvm_bridge_139(this, var5, var10));
            FunStore var14 = this.store;
            String var10001 = _str_9276da(0, 499280573);
            int var11 = var10[(7940283 ^ -7940283) + ((7940283 & -7940283) << 1)];
            _jvm_bridge_141(var14, var10001, _str_9276da(5, 181864390) + var11);
            Logger var15 = _jvm_bridge_142(this.plugin);
            var11 = var10[-19540930 + 19540930];
            var15.info(_str_9276da(6, -1467038526) + var11 + _str_9276da(7, 1313227374));
         } catch (Exception var9) {
            Logger var10000 = _jvm_bridge_143(this.plugin);
            String var8 = String.valueOf(var9);
            var10000.warning(_str_9276da(8, -327561360) + var8);
         }
      }
   }

   private String _native_api_71(long var1) {
      switch ((645 * 646 & 1) != 0 ? 257329340 : 620753050) {
         case 257329340:
            throw null;
         case 620753050:
            Locale var10000 = Locale.US;
            String var10001 = new String(new char[]{(char)(22005 ^ 21968), (char)('줿' ^ '줓'), (char)(25589 ^ 25489)});
            Object[] var10002 = new Object[-1327308157 ^ -1327308158];
            var10002[-1286729391 ^ -1286729391] = var1;
            return String.format(var10000, var10001, var10002);
         default:
            throw null;
      }
   }

   private String _native_api_72(String var1) {
      switch ((7925 * 7926 & 1) != 0 ? 2019120249 : -1995927314) {
         case -1995927314:
            TextComponent var2 = _jvm_bridge_144().deserialize(ChatColor.translateAlternateColorCodes((char)(-235985397 ^ -235985363), var1));
            return (String)this.mm.serialize(var2);
         case 2019120249:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_73(String var1) {
      switch ((7802 * 7803 & 1) != 0 ? 347682792 : -1036128813) {
         case -1036128813:
            return ChatColor.stripColor(ChatColor.translateAlternateColorCodes((char)((32937384 ^ -32937346) + ((32937384 & -32937346) << 1)), var1));
         case 347682792:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_74(long var1) {
      switch ((2834 * 2835 & 1) != 0 ? 1080736597 : 1158903359) {
         case 1080736597:
            throw null;
         case 1158903359:
            long var3 = var1 / (-3835926332793716756L ^ -3835926332793803156L);
            long var5 = var1 % (2662259635411787446L ^ 2662259635411865398L) / (2378416149097899976L ^ 2378416149097900504L);
            long var7 = var1 % (-8572059941240154505L ^ -8572059941240154009L) / (-1855930403701130511L ^ -1855930403701130547L);
            StringBuilder var9 = new StringBuilder();
            switch (var3 > 0L ? 1211150468 : -968336238) {
               case 1211150468:
                  var9.append(var3).append(new String(new char[]{(char)(20587 ^ 21599), (char)('젷' ^ '젗')}));
               case -968336238:
                  switch (var5 > 0L ? 698914486 : -898825215) {
                     case 698914486:
                        var9.append(var5).append(new String(new char[]{(char)(14121 ^ 13166), (char)('뫐' ^ '뫰')}));
                     case -898825215:
                        switch (var7 <= 0L ? 218158314 : 699685989) {
                           case 218158314:
                              switch (var9.length() == 0 ? -197263629 : 2057059083) {
                                 case -197263629:
                                    break;
                                 case 2057059083:
                                    return var9.toString().trim();
                                 default:
                                    throw null;
                              }
                           case 699685989:
                              var9.append(var7).append(new String(new char[]{(char)('萰' ^ '而')}));
                              return var9.toString().trim();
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

   private Component _native_api_75(String var1, Object[] var2) {
      switch ((8996 * 8997 & 1) != 0 ? -1402590506 : -203944586) {
         case -1402590506:
            throw null;
         case -203944586:
            String var3 = this.cfg
               .getString(
                  new String(
                        new char[]{
                           (char)('鍋' ^ '錦'),
                           (char)('鯑' ^ '鮴'),
                           (char)('쥫' ^ '줘'),
                           (char)('\udc0e' ^ '\udc7d'),
                           (char)('迉' ^ '辨'),
                           (char)('\ue3f9' ^ '\ue39e'),
                           (char)('툕' ^ '퉰'),
                           (char)('쩞' ^ '쨭'),
                           (char)('뙋' ^ '뙥')
                        }
                     )
                     + var1,
                  var1
               );
            return this.mm.deserialize(_jvm_bridge_145(this, var3, var2));
         default:
            throw null;
      }
   }

   private void _native_api_76(CommandSender var1, String var2, Object[] var3) {
      switch ((6280 * 6281 & 1) != 0 ? -1217086395 : -1078377941) {
         case -1217086395:
            throw null;
         case -1078377941:
            _jvm_bridge_147(var1, _jvm_bridge_146(this, var2, var3));
            return;
         default:
            throw null;
      }
   }

   private String _native_api_77(String var1, Object[] var2) {
      switch ((1941 * 1942 & 1) != 0 ? -833128028 : -231277760) {
         case -833128028:
            throw null;
         case -231277760:
            int var3 = -37601834 + 37601834;

            while (true) {
               switch (var3 + -145892610 + 145892611 < var2.length ? -569541882 : 312706442) {
                  case -569541882:
                     String var4 = String.valueOf(var2[var3]);
                     var1 = var1.replace(
                        new String(new char[]{(char)(19833 ^ 19714)}) + var4 + new String(new char[]{(char)(21694 ^ 21699)}),
                        String.valueOf(var2[var3 + (466107160 ^ 466107161)])
                     );
                     var3 += 2;
                     switch (17369667) {
                        case 17369667:
                           continue;
                        default:
                           throw null;
                     }
                  case 312706442:
                     return var1;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Component _native_api_78(String var1, Object[] var2) {
      switch ((4585 * 4586 & 1) != 0 ? 538913783 : -748413583) {
         case -748413583:
            return this.mm.deserialize(_jvm_bridge_148(this, var1, var2));
         case 538913783:
            throw null;
         default:
            throw null;
      }
   }

   private ZoneId _native_api_79() {
      switch ((669 * 670 & 1) != 0 ? 1400116482 : -1066694831) {
         case -1066694831:
            String var1 = this.cfg
               .getString(
                  new String(
                     new char[]{
                        (char)('鉕' ^ '鈡'),
                        (char)(12413 ^ 12308),
                        (char)('\ue39b' ^ '\ue3f6'),
                        (char)('ꢃ' ^ '꣦'),
                        (char)(19150 ^ 19124),
                        (char)(28252 ^ 28211),
                        (char)(28358 ^ 28328),
                        (char)('\ue76c' ^ '\ue709')
                     }
                  )
               );

            return switch (var1.equalsIgnoreCase(
                  new String(
                     new char[]{
                        (char)(30767 ^ 30812), (char)(32315 ^ 32322), (char)(31397 ^ 31446), (char)(24995 ^ 25047), (char)(32392 ^ 32493), (char)('豗' ^ '谺')
                     }
                  )
               )
               ? -477370720
               : -83071149) {
               case -477370720 -> {
                  yield ZoneId.systemDefault();
                  switch (2060654633) {
                     case 2060654633:
                     default:
                        throw null;
                  }
               }
               case -83071149 -> ZoneId.of(var1);
               default -> throw null;
            };
         case 1400116482:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_80() {
      switch ((7872 * 7873 & 1) != 0 ? -1477881029 : -1967109137) {
         case -1967109137:
            ZonedDateTime var1 = ZonedDateTime.now(_jvm_bridge_149(this));
            int var10000 = var1.get(IsoFields.WEEK_BASED_YEAR);
            String var10001 = new String(new char[]{(char)('훥' ^ '훀'), (char)(7219 ^ 7171), (char)(23506 ^ 23520), (char)(8656 ^ 8628)});
            Object[] var10002 = new Object[(37402681 ^ -37402680) + ((37402681 & -37402680) << 1)];
            var10002[-246096799 + 246096799] = var1.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
            String var3 = String.format(var10001, var10002);
            int var2 = var10000;
            return var2 + new String(new char[]{(char)(30034 ^ 30079), (char)(18108 ^ 18155)}) + var3;
         case -1477881029:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_81(long var1) {
      switch ((5442 * 5443 & 1) != 0 ? 1641767978 : 1095525330) {
         case 1095525330:
            return DateTimeFormatter.ofPattern(
                  this.cfg
                     .getString(
                        new String(
                           new char[]{
                              (char)('씼' ^ '았'),
                              (char)(25520 ^ 25553),
                              (char)('胥' ^ '肑'),
                              (char)(26650 ^ 26751),
                              (char)('ꮍ' ^ 'ꮠ'),
                              (char)('\ua8c9' ^ 'ꢯ'),
                              (char)('터' ^ '텟'),
                              (char)('\ueb8c' ^ '\uebfe'),
                              (char)('묖' ^ '뭻'),
                              (char)('\ue3e6' ^ '\ue387'),
                              (char)(23160 ^ 23052)
                           }
                        )
                     )
               )
               .format(Instant.ofEpochMilli(var1).atZone(_jvm_bridge_150(this)));
         case 1641767978:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_82(Player var1) {
      switch ((6902 * 6903 & 1) != 0 ? 1553765156 : 1351679972) {
         case 1351679972:
            long var2 = System.currentTimeMillis();
            Long var4 = this.cooldowns.get(var1.getUniqueId());
            switch (var4 != null ? 1396067676 : -1388589365) {
               case 1396067676:
                  switch (var2 - var4
                        < this.cfg
                           .getLong(
                              new String(
                                 new char[]{
                                    (char)('눧' ^ '뉄'),
                                    (char)('雲' ^ '隝'),
                                    (char)(26774 ^ 26873),
                                    (char)('탖' ^ '킺'),
                                    (char)('쒎' ^ '쓪'),
                                    (char)(28329 ^ 28358),
                                    (char)(4750 ^ 4857),
                                    (char)('뇣' ^ '농'),
                                    (char)(8785 ^ 8828),
                                    (char)(27261 ^ 27152),
                                    (char)(28682 ^ 28793)
                                 }
                              )
                           )
                     ? 467791364
                     : 53592602) {
                     case 53592602:
                        break;
                     case 467791364:
                        _jvm_bridge_151(
                           this,
                           var1,
                           new String(
                              new char[]{
                                 (char)(30545 ^ 30514),
                                 (char)('훸' ^ '횗'),
                                 (char)(27580 ^ 27603),
                                 (char)('蜃' ^ '蝯'),
                                 (char)(32081 ^ 32053),
                                 (char)(22261 ^ 22170),
                                 (char)(21106 ^ 20997),
                                 (char)(9583 ^ 9473)
                              }
                           ),
                           new Object[(156398702 ^ -156398702) + ((156398702 & -156398702) << 1)]
                        );
                        return (((57020526 ^ -57020525) + ((57020526 & -57020525) << 1)) != 0);
                     default:
                        throw null;
                  }
               case -1388589365:
                  this.cooldowns.put(var1.getUniqueId(), var2);
                  return ((1844759107 ^ 1844759107) != 0);
               default:
                  throw null;
            }
         case 1553765156:
            throw null;
         default:
            throw null;
      }
   }

   private List<Fun.TopRow> _native_api_83() {
      switch ((8028 * 8029 & 1) != 0 ? 743673618 : 497181246) {
         case 497181246:
            long var1 = System.currentTimeMillis();
            switch (var1 - this.topCacheAt
                  < this.cfg
                        .getLong(
                           new String(
                              new char[]{
                                 (char)(32416 ^ 32468),
                                 (char)('뿱' ^ '뾞'),
                                 (char)('\uebce' ^ '\uebbe'),
                                 (char)(6611 ^ 6653),
                                 (char)('貍' ^ '賮'),
                                 (char)(23654 ^ 23559),
                                 (char)('\ude02' ^ '\ude61'),
                                 (char)(12737 ^ 12713),
                                 (char)(26487 ^ 26386),
                                 (char)('鵺' ^ '鵗'),
                                 (char)('돩' ^ '뎚'),
                                 (char)('\udf8e' ^ '\udfeb'),
                                 (char)(31090 ^ 30993),
                                 (char)(26942 ^ 26961),
                                 (char)(30115 ^ 30157),
                                 (char)(13169 ^ 13077),
                                 (char)('둃' ^ '됰')
                              }
                           )
                        )
                     * (-881986738300961422L ^ -881986738300961126L)
               ? 1144893212
               : -1170951053) {
               case -1170951053:
                  List var3 = (List)_jvm_bridge_154(_jvm_bridge_152(this.plugin), _jvm_bridge_153(this));
                  this.topCache = var3;
                  this.topCacheAt = var1;
                  return var3;
               case 1144893212:
                  return this.topCache;
               default:
                  throw null;
            }
         case 743673618:
            throw null;
         default:
            throw null;
      }
   }

   private List<Fun.TopRow> _native_api_84() {
      switch ((87 * 88 & 1) != 0 ? -690257487 : 1321862282) {
         case -690257487:
            throw null;
         case 1321862282:
            ArrayList var1 = new ArrayList();
            Iterator var2 = _jvm_bridge_155(this).iterator();

            while (true) {
               switch (var2.hasNext() ? -1578865547 : 2045012444) {
                  case -1578865547:
                     Fun.TopRow var3 = (Fun.TopRow)var2.next();
                     switch (!_jvm_bridge_156(var3) ? 441063326 : 1657827468) {
                        case 441063326:
                           var1.add(var3);
                        case 1657827468:
                           break;
                        default:
                           throw null;
                     }

                     switch (1757138092) {
                        case 1757138092:
                           continue;
                        default:
                           throw null;
                     }
                  case 2045012444:
                     return var1;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private int _native_api_85(String var1) {
      switch ((2537 * 2538 & 1) != 0 ? -1502917 : -668153359) {
         case -668153359:
            int var2 = -19007202 + 19007203;
            Iterator var3 = _jvm_bridge_157(this).iterator();

            while (true) {
               switch (var3.hasNext() ? -506270105 : 202266918) {
                  case -506270105:
                     Fun.TopRow var4 = (Fun.TopRow)var3.next();
                     switch (_jvm_bridge_158(var4).equals(var1) ? 534463713 : 599224865) {
                        case 534463713:
                           return var2;
                        case 599224865:
                           switch (!_jvm_bridge_159(var4) ? -1374850572 : 508217968) {
                              case -1374850572:
                                 var2++;
                              case 508217968:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (1920880) {
                              case 1920880:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 202266918:
                     return var2;
                  default:
                     throw null;
               }
            }
         case -1502917:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_86() {
      switch ((4745 * 4746 & 1) != 0 ? -1858784727 : 192191454) {
         case -1858784727:
            throw null;
         case 192191454:
            this.topCacheAt = 0L;
            return;
         default:
            throw null;
      }
   }

   private void _native_api_87(Clan var1, int var2, int var3) {
      switch ((4942 * 4943 & 1) != 0 ? -601398885 : -1685098724) {
         case -1685098724:
            switch (var3 > var2 ? -178425661 : 974275112) {
               case -178425661:
                  int var4 = var2 + -262159593 + 262159594;

                  while (true) {
                     switch (var4 <= var3 ? 1559797749 : -1724881226) {
                        case -1724881226:
                           Iterator var11 = var1.getOnlineMembers().iterator();

                           while (true) {
                              switch (var11.hasNext() ? 679662885 : -1818379871) {
                                 case -1818379871:
                                    FunStore var16 = this.store;
                                    String var10001 = var1.getOwner();
                                    String var21 = this.cfg.getString(_str_9276da(17, -1670541906));
                                    Object[] var10004 = new Object[-137779854 ^ -137779856];
                                    var10004[(95332519 ^ -95332519) + ((95332519 & -95332519) << 1)] = _str_9276da(16, -21572092);
                                    var10004[-253445385 + 253445386] = var3;
                                    _jvm_bridge_177(var16, var10001, _jvm_bridge_176(this, var21, var10004));
                                    _jvm_bridge_178(this);
                                    return;
                                 case 679662885:
                                    Player var12 = (Player)var11.next();
                                    String var18 = _str_9276da(15, 1484990418);
                                    Object[] var20 = new Object[1296365473 ^ 1296365475];
                                    var20[-1780954831 ^ -1780954831] = _str_9276da(16, -21572092);
                                    var20[-81259637 + 81259638] = var3;
                                    _jvm_bridge_175(this, var12, var18, var20);
                                    switch (-1648219896) {
                                       case -1648219896:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                        case 1559797749:
                           ClanSetting var5 = _jvm_bridge_160(this, var4);
                           switch (_jvm_bridge_161(var5) > 0 ? -794358358 : -711353783) {
                              case -794358358:
                                 Iterator var6 = var1.getMembers().iterator();

                                 label140:
                                 while (true) {
                                    switch (var6.hasNext() ? 339032028 : 1681809655) {
                                       case 339032028:
                                          String var7 = (String)var6.next();
                                          OfflinePlayer var14 = Bukkit.getOfflinePlayer(var7);
                                          switch (_jvm_bridge_163(var14.getUniqueId(), (long)_jvm_bridge_162(var5), _str_9276da(9, -1842236842))
                                             ? -29486292
                                             : 148658447) {
                                             case -29486292:
                                                Player var15 = var14.getPlayer();
                                                switch (var15 != null ? 1966750550 : 558737940) {
                                                   case 558737940:
                                                      break;
                                                   case 1966750550:
                                                      String var17 = _str_9276da(10, 870946255);
                                                      Object[] var19 = new Object[(127370864 ^ -127370862) + ((127370864 & -127370862) << 1)];
                                                      var19[(31664737 ^ -31664737) + ((31664737 & -31664737) << 1)] = _str_9276da(11, -777961271);
                                                      var19[-1209555186 ^ -1209555185] = _jvm_bridge_164(var5);
                                                      _jvm_bridge_165(this, var15, var17, var19);
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 148658447:
                                                switch (-397052310) {
                                                   case -397052310:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 1681809655:
                                          break label140;
                                       default:
                                          throw null;
                                    }
                                 }
                              case -711353783:
                                 switch (_jvm_bridge_166(var5) > 1.0 ? -1782561143 : 1879207489) {
                                    case -1782561143:
                                       long var13 = Math.max(System.currentTimeMillis(), _jvm_bridge_167(this.store, var1.getOwner()))
                                          + this.cfg.getLong(_str_9276da(12, 2002531912)) * (3342013946091920275L ^ 3342013946088600851L);
                                       _jvm_bridge_169(this.store, var1.getOwner(), _jvm_bridge_168(var5), var13);

                                       String var8 = switch (_jvm_bridge_170(var5) == Math.floor(_jvm_bridge_171(var5)) ? -1418383209 : -1103188860) {
                                          case -1418383209 -> {
                                             yield String.valueOf((int)_jvm_bridge_172(var5));
                                             switch (13684465) {
                                                case 13684465:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case -1103188860 -> String.valueOf(_jvm_bridge_173(var5))
                                          .replace((char)(-264721964 + 264722010), (char)(172624423 ^ 172624395));
                                          default -> throw null;
                                       };
                                       Iterator var9 = var1.getOnlineMembers().iterator();

                                       label130:
                                       while (true) {
                                          switch (var9.hasNext() ? -770050380 : 1334085891) {
                                             case -770050380:
                                                Player var10 = (Player)var9.next();
                                                String var10002 = _str_9276da(13, 353639161);
                                                Object[] var10003 = new Object[929397699 ^ 929397697];
                                                var10003[(195103235 ^ -195103235) + ((195103235 & -195103235) << 1)] = _str_9276da(14, -1161088044);
                                                var10003[-85028729 + 85028730] = var8;
                                                _jvm_bridge_174(this, var10, var10002, var10003);
                                                switch (-884746416) {
                                                   case -884746416:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case 1334085891:
                                                break label130;
                                             default:
                                                throw null;
                                          }
                                       }
                                    case 1879207489:
                                       var4++;
                                       switch (1247152301) {
                                          case 1247152301:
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
                        default:
                           throw null;
                     }
                  }
               case 974275112:
                  return;
               default:
                  throw null;
            }
         case -601398885:
            throw null;
         default:
            throw null;
      }
   }

   private static Menu _native_api_88(MenuManager var0, String var1, String var2, String var3, int var4) {
      switch ((5617 * 5618 & 1) != 0 ? 606250362 : -632496334) {
         case -632496334:
            return switch (_jvm_bridge_179() == null ? 1792028380 : -871371182) {
               case -871371182 -> var0.createMenu(
               _jvm_bridge_181(
                  _jvm_bridge_180().ui,
                  var1,
                  null,
                  (54699488 ^ -54699489) + ((54699488 & -54699489) << 1),
                  Map.of(new String(new char[]{(char)('짿' ^ '즑'), (char)(26922 ^ 26955), (char)(8379 ^ 8406), (char)(17450 ^ 17487)}), var2)
               ),
               var4
            );
               case 1792028380 -> {
                  yield var0.createMenu(var3, var4);
                  switch (1919094687) {
                     case 1919094687:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 606250362:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_89(Clan var1) {
      switch ((5427 * 5428 & 1) != 0 ? -1798434184 : -339085142) {
         case -1798434184:
            throw null;
         case -339085142:
            return _jvm_bridge_182(this.store, var1.getOwner());
         default:
            throw null;
      }
   }

   private void _native_api_90(String var1) {
      switch ((6831 * 6832 & 1) != 0 ? -92562369 : -506810119) {
         case -506810119:
            _jvm_bridge_183(this.store, var1);
            _jvm_bridge_184(this);
            return;
         case -92562369:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_91(Clan var1, String var2) {
      switch ((975 * 976 & 1) != 0 ? -1689831548 : 346589102) {
         case -1689831548:
            throw null;
         case 346589102:
            _jvm_bridge_185(this.store, var2);
            FunStore var10000 = this.store;
            String var10001 = var1.getOwner();
            String var10003 = this.cfg
               .getString(
                  new String(
                     new char[]{
                        (char)(13909 ^ 13885),
                        (char)('Ꙥ' ^ '꘍'),
                        (char)(28513 ^ 28434),
                        (char)('髏' ^ '骻'),
                        (char)('한' ^ '픳'),
                        (char)('鳉' ^ '鲻'),
                        (char)(12947 ^ 13034),
                        (char)(27007 ^ 26961),
                        (char)(24778 ^ 24766),
                        (char)('빝' ^ '븸'),
                        (char)('諲' ^ '誊'),
                        (char)('\ue004' ^ '\ue070'),
                        (char)(9172 ^ 9127),
                        (char)(8440 ^ 8406),
                        (char)(26904 ^ 26994),
                        (char)(21078 ^ 21049),
                        (char)(15460 ^ 15373),
                        (char)(13128 ^ 13094)
                     }
                  )
               );
            Object[] var10004 = new Object[(180668075 ^ -180668073) + ((180668075 & -180668073) << 1)];
            var10004[47253379 ^ 47253379] = new String(
               new char[]{
                  (char)('\ue3d6' ^ '\ue3a6'),
                  (char)(29754 ^ 29782),
                  (char)(15693 ^ 15660),
                  (char)('\ue616' ^ '\ue66f'),
                  (char)('詾' ^ '訛'),
                  (char)(32167 ^ 32213)
               }
            );
            var10004[788367945 ^ 788367944] = var2;
            _jvm_bridge_187(var10000, var10001, _jvm_bridge_186(this, var10003, var10004));
            return;
         default:
            throw null;
      }
   }

   private List _native_api_92(Handle var1) {
      switch ((4602 * 4603 & 1) != 0 ? 1939146481 : 1339826527) {
         case 1339826527:
            return _jvm_bridge_190(_jvm_bridge_188(var1, _str_9276da(18, 36036376)), _jvm_bridge_189(this)).list();
         case 1939146481:
            throw null;
         default:
            throw null;
      }
   }

   private Fun.TopRow _native_api_93(ResultSet var1, StatementContext var2) {
      switch ((6330 * 6331 & 1) != 0 ? -244979991 : -2031248127) {
         case -2031248127:
            return new Fun.TopRow(
               var1.getString(-15382313 + 15382314),
               var1.getString(-1744840035 ^ -1744840033),
               var1.getLong(-122075942 + 122075945),
               var1.getInt(294915240 ^ 294915244),
               var1.getInt((172795391 ^ -172795386) + ((172795391 & -172795386) << 1)),
               _jvm_bridge_191(this.store, var1.getString(-1075735398 ^ -1075735397))
            );
         case -244979991:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_94(TreeMap var1, int[] var2, Handle var3) {
      Iterator var4 = switch ((1088 * 1089 & 1) != 0 ? -1181562453 : 1705337612) {
         case -1181562453 -> throw null;
         case 1705337612 -> _jvm_bridge_194(
            _jvm_bridge_192(
               var3,
               new String(
                  new char[]{
                     (char)(16436 ^ 16487),
                     (char)('颂' ^ '飇'),
                     (char)(30946 ^ 30894),
                     (char)(22167 ^ 22226),
                     (char)('骜' ^ '髟'),
                     (char)('관' ^ '굔'),
                     (char)('\udecd' ^ '\udeed'),
                     (char)('鿸' ^ '龛'),
                     (char)(15190 ^ 15162),
                     (char)('\ue0f0' ^ '\ue091'),
                     (char)(8107 ^ 8133),
                     (char)('ꮺ' ^ 'ꯥ'),
                     (char)('쯝' ^ '쮴'),
                     (char)('졖' ^ '젲'),
                     (char)(26817 ^ 26861),
                     (char)(9666 ^ 9698),
                     (char)(19707 ^ 19614),
                     (char)(15938 ^ 15930),
                     (char)('츑' ^ '칡'),
                     (char)(24644 ^ 24676),
                     (char)(10651 ^ 10717),
                     (char)('닌' ^ '늞'),
                     (char)('蔗' ^ '蕘'),
                     (char)(5502 ^ 5427),
                     (char)('ꏱ' ^ 'ꏑ'),
                     (char)(9730 ^ 9825),
                     (char)(18442 ^ 18534),
                     (char)(4699 ^ 4666),
                     (char)('驋' ^ '騥'),
                     (char)(13274 ^ 13225)
                  }
               )
            ),
            _jvm_bridge_193()
         )
         .list()
         .iterator();
         default -> throw null;
      };

      label97:
      while (true) {
         switch (var4.hasNext() ? -823480216 : 282125498) {
            case -823480216:
               Object[] var5 = (Object[])var4.next();
               int var6 = (Integer)var5[(63009905 ^ -63009904) + ((63009905 & -63009904) << 1)];

               int var7 = switch (var1.get((158818217 ^ -158818216) + ((158818217 & -158818216) << 1)) == null ? -293680338 : 1408219824) {
                  case -293680338 -> {
                     yield -15125490 + 15125491;
                     switch (1042802029) {
                        case 1042802029:
                        default:
                           throw null;
                     }
                  }
                  case 1408219824 -> 377487209 ^ 377487208;
                  default -> throw null;
               };
               Iterator var8 = var1.entrySet().iterator();

               while (true) {
                  switch (var8.hasNext() ? 122265408 : -1102958656) {
                     case -1102958656:
                        int var16 = (Integer)var1.get(var7);
                        Integer var17 = (Integer)var1.get(var7 + (-607018480 ^ -607018479));

                        double var18 = switch (var17 == null ? -358352475 : -68228336) {
                           case -358352475 -> {
                              yield 0.0;
                              switch (1514832815) {
                                 case 1514832815:
                                 default:
                                    throw null;
                              }
                           }
                           case -68228336 -> Math.min(0.999, (double)(var6 - var16) / (double)Math.max(505817285 ^ 505817284, var17 - var16));
                           default -> throw null;
                        };

                        double var10 = var18;
                        int var12 = Math.min(_jvm_bridge_195(this), Math.max(-148958460 + 148958460, var7 - (2079815341 ^ 2079815340)));
                        ClanSetting var13 = _jvm_bridge_196(this, var12);
                        ClanSetting var14 = _jvm_bridge_197(this, var13);

                        int var19 = _jvm_bridge_198(var13);
                        int var10001 = switch (var14 == null ? 213717079 : 306477334) {
                           case 213717079 -> {
                              yield (29804424 ^ -29804424) + ((29804424 & -29804424) << 1);
                              switch (300724138) {
                                 case 300724138:
                                 default:
                                    throw null;
                              }
                           }
                           case 306477334 -> (int)((double)(_jvm_bridge_199(var14) - _jvm_bridge_200(var13)) * var10);
                           default -> throw null;
                        };

                        int var15 = var19 + var10001;
                        _jvm_bridge_204(
                           (Update)_jvm_bridge_203(
                              (Update)_jvm_bridge_202(_jvm_bridge_201(var3, _str_9276da(19, -1545829050)), 743554580 ^ 743554580, var15),
                              (173741681 ^ -173741680) + ((173741681 & -173741680) << 1),
                              var5[-32443004 + 32443004]
                           )
                        );
                        var2[(24652173 ^ -24652173) + ((24652173 & -24652173) << 1)] = var2[(24652173 ^ -24652173) + ((24652173 & -24652173) << 1)]
                           + (-99914771 ^ -99914772);
                        switch (-811036198) {
                           case -811036198:
                              continue label97;
                           default:
                              throw null;
                        }
                     case 122265408:
                        Entry var9 = (Entry)var8.next();
                        switch (var9.getValue() <= var6 ? 1849029079 : -846424085) {
                           case 1849029079:
                              var7 = (Integer)var9.getKey();
                           case -846424085:
                              switch (-1940561715) {
                                 case -1940561715:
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
            case 282125498:
               return;
            default:
               throw null;
         }
      }
   }

   private static Object[] _native_api_95(ResultSet var0, StatementContext var1) {
      switch ((5252 * 5253 & 1) != 0 ? -243759578 : 1347369870) {
         case -243759578:
            throw null;
         case 1347369870:
            Object[] var10000 = new Object[-147930306 ^ -147930308];
            var10000[(4271758 ^ -4271758) + ((4271758 & -4271758) << 1)] = var0.getString(1127117823 ^ 1127117822);
            var10000[-141713637 + 141713638] = var0.getInt((259893404 ^ -259893402) + ((259893404 & -259893402) << 1));
            return var10000;
         default:
            throw null;
      }
   }

   private static ToIntFunction _jvm_bridge_96() {
      return ClanSetting::lvl;
   }

   private static HandleConsumer _jvm_bridge_97(Fun var0, TreeMap var1, int[] var2) {
      return var3 -> this._native_api_94(var1, var2, var3);
   }

   private static HandleCallback _jvm_bridge_98(Fun var0) {
      return var1 -> this._native_api_92(var1);
   }

   private static RowMapper _jvm_bridge_99(Fun var0) {
      return (var1, var2) -> this._native_api_93(var1, var2);
   }

   private static RowMapper _jvm_bridge_100() {
      return (var0, var1) -> _native_api_95(var0, var1);
   }

   private static void _native_clinit_101() {
      _c_a3acd2 = new String[26];
      _b_543d1 = new byte[26][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_2af57f();
   }

   private static void _jvm_bridge_102(Fun var0) {
      var0.reload();
   }

   private static void _jvm_bridge_103(Fun var0) {
      var0.migrateLevels();
   }

   private static void _jvm_bridge_104(FunCommands var0) {
      var0.startTasks();
   }

   private static Fun _jvm_bridge_105() {
      return _f_d9c127();
   }

   private static Fun _jvm_bridge_106() {
      return _f_9927b9();
   }

   private static void _jvm_bridge_107(FunStore var0) {
      var0.shutdown();
   }

   private static FileConfiguration _jvm_bridge_108(Fun var0, String var1) {
      return var0.loadYaml(var1);
   }

   private static FileConfiguration _jvm_bridge_109(Fun var0, String var1) {
      return var0.loadYaml(var1);
   }

   private static void _jvm_bridge_110(Fun var0) {
      var0.refreshConfiguration();
   }

   private static FileConfiguration _jvm_bridge_111(Fun var0, String var1, byte[] var2) {
      return var0.parseYaml(var1, var2);
   }

   private static FileConfiguration _jvm_bridge_112(Fun var0, String var1, byte[] var2) {
      return var0.parseYaml(var1, var2);
   }

   private static void _jvm_bridge_113(Fun var0) {
      var0.refreshConfiguration();
   }

   private static BoostedConfiguration _jvm_bridge_114() {
      return ConfigApi.createConfiguration();
   }

   private static void _jvm_bridge_115(BoostedConfiguration var0, String var1) {
      var0.loadFromString(var1);
   }

   private static Logger _jvm_bridge_116(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static ClanSettingsConfig _jvm_bridge_117(ClansPlugin var0) {
      return var0.getSettingsConfig();
   }

   private static NavigableMap _jvm_bridge_118(ClanSettingsConfig var0) {
      return var0.getSettings();
   }

   private static ToIntFunction _jvm_bridge_119() {
      return _lambda_bridge_41();
   }

   private static void _jvm_bridge_120(FunUi var0) {
      var0.reload();
   }

   private static void _jvm_bridge_121(FunQuests var0) {
      var0.reload();
   }

   private static File _jvm_bridge_122(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static boolean _jvm_bridge_123(File var0) {
      return SqlFiles.exists(var0);
   }

   private static void _jvm_bridge_124(ClansPlugin var0, String var1, boolean var2) {
      var0.saveResource(var1, var2);
   }

   private static YamlConfiguration _jvm_bridge_125(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static int _jvm_bridge_126(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_127(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_128(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_129(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_130(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_131(ClanSetting var0) {
      return var0.storageSize();
   }

   private static Map _jvm_bridge_132(FunStore var0, String var1) {
      return var0.activeRents(var1);
   }

   private static int _jvm_bridge_133(Fun var0, Clan var1) {
      return var0.storageOpen(var1);
   }

   private static String _jvm_bridge_134(FunStore var0, String var1) {
      return var0.getMeta(var1);
   }

   private static File _jvm_bridge_135(ClansPlugin var0) {
      return var0.getDataFolder();
   }

   private static boolean _jvm_bridge_136(File var0) {
      return SqlFiles.exists(var0);
   }

   private static YamlConfiguration _jvm_bridge_137(File var0) {
      return SqlYamlConfiguration.loadConfiguration(var0);
   }

   private static Jdbi _jvm_bridge_138(ClansPlugin var0) {
      return var0.getJdbi();
   }

   private static HandleConsumer _jvm_bridge_139(Fun var0, TreeMap var1, int[] var2) {
      return _lambda_bridge_42(var0, var1, var2);
   }

   private static void _jvm_bridge_140(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static void _jvm_bridge_141(FunStore var0, String var1, String var2) {
      var0.setMeta(var1, var2);
   }

   private static Logger _jvm_bridge_142(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static Logger _jvm_bridge_143(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static LegacyComponentSerializer _jvm_bridge_144() {
      return LegacyComponentSerializer.legacySection();
   }

   private static String _jvm_bridge_145(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static Component _jvm_bridge_146(Fun var0, String var1, Object[] var2) {
      return var0.msg(var1, var2);
   }

   private static void _jvm_bridge_147(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_148(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static ZoneId _jvm_bridge_149(Fun var0) {
      return var0.zone();
   }

   private static ZoneId _jvm_bridge_150(Fun var0) {
      return var0.zone();
   }

   private static void _jvm_bridge_151(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Jdbi _jvm_bridge_152(ClansPlugin var0) {
      return var0.getJdbi();
   }

   private static HandleCallback _jvm_bridge_153(Fun var0) {
      return _lambda_bridge_43(var0);
   }

   private static Object _jvm_bridge_154(Jdbi var0, HandleCallback var1) {
      return var0.withHandle(var1);
   }

   private static List _jvm_bridge_155(Fun var0) {
      return var0.topAll();
   }

   private static boolean _jvm_bridge_156(Fun.TopRow var0) {
      return var0.hidden();
   }

   private static List _jvm_bridge_157(Fun var0) {
      return var0.topAll();
   }

   private static String _jvm_bridge_158(Fun.TopRow var0) {
      return var0.clanId();
   }

   private static boolean _jvm_bridge_159(Fun.TopRow var0) {
      return var0.hidden();
   }

   private static ClanSetting _jvm_bridge_160(Fun var0, int var1) {
      return var0.level(var1);
   }

   private static int _jvm_bridge_161(ClanSetting var0) {
      return var0.chargesEach();
   }

   private static int _jvm_bridge_162(ClanSetting var0) {
      return var0.chargesEach();
   }

   private static boolean _jvm_bridge_163(UUID var0, long var1, String var3) {
      return ChargesBridge.give(var0, var1, var3);
   }

   private static int _jvm_bridge_164(ClanSetting var0) {
      return var0.chargesEach();
   }

   private static void _jvm_bridge_165(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static double _jvm_bridge_166(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static long _jvm_bridge_167(FunStore var0, String var1) {
      return var0.boostUntil(var1);
   }

   private static double _jvm_bridge_168(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static void _jvm_bridge_169(FunStore var0, String var1, double var2, long var4) {
      var0.setBoost(var1, var2, var4);
   }

   private static double _jvm_bridge_170(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_171(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_172(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static double _jvm_bridge_173(ClanSetting var0) {
      return var0.xpBoost();
   }

   private static void _jvm_bridge_174(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_175(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_176(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_177(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static void _jvm_bridge_178(Fun var0) {
      var0.invalidateTop();
   }

   private static Fun _jvm_bridge_179() {
      return _f_83f7ad();
   }

   private static Fun _jvm_bridge_180() {
      return _f_59a345();
   }

   private static Component _jvm_bridge_181(FunUi var0, String var1, Player var2, int var3, Map var4) {
      return var0.title(var1, var2, var3, var4);
   }

   private static double _jvm_bridge_182(FunStore var0, String var1) {
      return var0.boostMult(var1);
   }

   private static void _jvm_bridge_183(FunStore var0, String var1) {
      var0.deleteClan(var1);
   }

   private static void _jvm_bridge_184(Fun var0) {
      var0.invalidateTop();
   }

   private static void _jvm_bridge_185(FunStore var0, String var1) {
      var0.resetStats(var1);
   }

   private static String _jvm_bridge_186(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_187(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static Query _jvm_bridge_188(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_189(Fun var0) {
      return _lambda_bridge_44(var0);
   }

   private static ResultIterable _jvm_bridge_190(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static boolean _jvm_bridge_191(FunStore var0, String var1) {
      return var0.isHidden(var1);
   }

   private static Query _jvm_bridge_192(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_193() {
      return _lambda_bridge_45();
   }

   private static ResultIterable _jvm_bridge_194(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static int _jvm_bridge_195(Fun var0) {
      return var0.maxLevel();
   }

   private static ClanSetting _jvm_bridge_196(Fun var0, int var1) {
      return var0.level(var1);
   }

   private static ClanSetting _jvm_bridge_197(Fun var0, ClanSetting var1) {
      return var0.nextLevel(var1);
   }

   private static int _jvm_bridge_198(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_199(ClanSetting var0) {
      return var0.exp();
   }

   private static int _jvm_bridge_200(ClanSetting var0) {
      return var0.exp();
   }

   private static Update _jvm_bridge_201(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_202(Update var0, int var1, int var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_203(Update var0, int var1, Object var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_204(Update var0) {
      return var0.execute();
   }

   public static record TopRow(String clanId, String name, long balance, int exp, int members, boolean hidden) {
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
      private static String[] _c_9829ea;
      private static byte[][] _b_cd0fb2;

      @Override
      public final String toString() {
         return this._native_api_14();
      }

      @Override
      public final int hashCode() {
         return this._native_api_15();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_16(var1);
      }

      public String clanId() {
         return this._native_api_17();
      }

      public String name() {
         return this._native_api_18();
      }

      public long balance() {
         return this._native_api_19();
      }

      public int exp() {
         return this._native_api_20();
      }

      public int members() {
         return this._native_api_21();
      }

      public boolean hidden() {
         return this._native_api_22();
      }

      private static void _sec_1f02a3() {
      }

      static {
         _native_clinit_23();
      }

      private static String _str_55a5d8(int var0, int var1) {
         String var2 = _c_9829ea[var0];
         switch (var2 != null ? -1502262494 : 179878497) {
            case -1502262494:
               return var2;
            case 179878497:
               byte[] var3 = _b_cd0fb2[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  90,
                  1,
                  21,
                  -111,
                  47,
                  -122,
                  -109,
                  -43,
                  -28,
                  61,
                  -116,
                  27,
                  -72,
                  -6,
                  -47,
                  -14,
                  -37,
                  -76,
                  46,
                  86,
                  58,
                  123,
                  -3,
                  39,
                  -80,
                  -5,
                  -88,
                  22,
                  -71,
                  83,
                  -127,
                  -125
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1340385110 : 521213276) {
                     case 521213276:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_9829ea[var0] = var7;
                        return var7;
                     case 1340385110:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1605718485) {
                           case -1605718485:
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
         _b_cd0fb2[0] = new byte[]{-57, 51, -77, -99, -15, -95, 62, -43, 54, 84, 39, 22, 127, -39};
         _b_cd0fb2[1] = new byte[]{-121, -110, -105, 15, -22, 17, 69, 75, 57, -69, 31, -117, 121, 97, 83, 124, 72, 32, -71, -56, -27, -4, 121, -75};
         _b_cd0fb2[2] = new byte[]{-41, -88, -56, -79, -31, 61, 88, -9, 52};
         _b_cd0fb2[3] = new byte[]{99, 100, 25, 71, 89, -18, -100};
         _b_cd0fb2[4] = new byte[]{53, -16, 107, -31, 84};
         _b_cd0fb2[5] = new byte[]{-43, -90, -75, -121, -96, 32};
      }

      private String _native_api_14() {
         switch ((2833 * 2834 & 1) != 0 ? 559178368 : -1076924131) {
            case -1076924131:
               return _jvm_bridge_24(this);
            case 559178368:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_15() {
         switch ((6750 * 6751 & 1) != 0 ? 403729650 : 2083527633) {
            case 403729650:
               throw null;
            case 2083527633:
               return _jvm_bridge_25(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_16(Object var1) {
         switch ((1157 * 1158 & 1) != 0 ? -1224947046 : -950061206) {
            case -1224947046:
               throw null;
            case -950061206:
               return _jvm_bridge_26(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_17() {
         switch ((1936 * 1937 & 1) != 0 ? -1776577175 : -1990427140) {
            case -1990427140:
               return this.clanId;
            case -1776577175:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_18() {
         switch ((2395 * 2396 & 1) != 0 ? -1918203368 : 1613545368) {
            case -1918203368:
               throw null;
            case 1613545368:
               return this.name;
            default:
               throw null;
         }
      }

      private long _native_api_19() {
         switch ((2068 * 2069 & 1) != 0 ? -1795010194 : 365367972) {
            case -1795010194:
               throw null;
            case 365367972:
               return this.balance;
            default:
               throw null;
         }
      }

      private int _native_api_20() {
         switch ((4697 * 4698 & 1) != 0 ? 1433865428 : 1545151900) {
            case 1433865428:
               throw null;
            case 1545151900:
               return this.exp;
            default:
               throw null;
         }
      }

      private int _native_api_21() {
         switch ((9066 * 9067 & 1) != 0 ? 155799468 : 35946088) {
            case 35946088:
               return this.members;
            case 155799468:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_22() {
         switch ((8307 * 8308 & 1) != 0 ? 83236407 : 1215532597) {
            case 83236407:
               throw null;
            case 1215532597:
               return this.hidden;
            default:
               throw null;
         }
      }

      private static void _native_clinit_23() {
         _c_9829ea = new String[6];
         _b_cd0fb2 = new byte[6][];
         _str_chunk_0();
         _sec_1f02a3();
      }

      private static String _jvm_bridge_24(Fun.TopRow var0) {
         return ("Fun.TopRow[clanId=" + (var0).clanId() + ", name=" + (var0).name() + ", balance=" + (var0).balance() + ", exp=" + (var0).exp() + ", members=" + (var0).members() + ", hidden=" + (var0).hidden() + "]");
      }

      private static int _jvm_bridge_25(Fun.TopRow var0) {
         return java.util.Objects.hash((var0).clanId(), (var0).name(), (var0).balance(), (var0).exp(), (var0).members(), (var0).hidden());
      }

      private static boolean _jvm_bridge_26(Fun.TopRow var0, Object var1) {
         return ((var1) instanceof Fun.TopRow _o && java.util.Objects.equals((var0).clanId(), _o.clanId()) && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).balance(), _o.balance()) && java.util.Objects.equals((var0).exp(), _o.exp()) && java.util.Objects.equals((var0).members(), _o.members()) && java.util.Objects.equals((var0).hidden(), _o.hidden()));
      }
   }
}
