package t.me.bruhstudio.bruhfunclan.command;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.internal.platform.WorldGuardPlatform;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.clan.ClanPermission;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.misc.ColorParser;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.ClickEvent.Action;
import net.md_5.bungee.api.ChatColor;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.apache.commons.lang3.math.NumberUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.StringUtil;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.fun.FunCommands;
import t.me.bruhstudio.bruhfunclan.fun.FunStore;
import t.me.bruhstudio.bruhfunclan.menu.ClanKickConfirmationMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanMenuManager;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class CommandClan implements CommandExecutor {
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
   private Plugin plugin;
   private LangConfig lang;
   private ClansConfig config;
   private ClanPlayerManager playerManager;
   private ClanManager clanManager;
   private ClanMenuManager clanMenuManager;
   private Economy economy;
   private Map<String, Map<String, Map<String, Runnable>>> invites;
   private GlowUpdater glowUpdater;
   private JdbiExecutor executor;
   private ClanKickConfirmationMenu kickConfirmation;
   private DecimalFormat decimalFormat;
   private final Map<String, String> pendingCreations = new HashMap<>();
   private CommandClan.CommandClanTabCompleter commandClanTabCompleter;
   private static String[] _c_f5ef70;
   private static byte[][] _b_88d0c5;

   public CommandClan(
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
      this.plugin = var1;
      this.lang = var2;
      this.config = var3;
      this.playerManager = var4;
      this.clanManager = var5;
      this.clanMenuManager = var6;
      this.economy = var7;
      this.invites = new HashMap<>();
      this.glowUpdater = var8;
      this.executor = var9;
      this.kickConfirmation = var10;
      this.decimalFormat = new DecimalFormat(this.lang.decimalFormat(), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
      this.commandClanTabCompleter = new CommandClan.CommandClanTabCompleter(var4, this.config);
      var1.getCommand(new String(new char[]{(char)('윺' ^ '읙'), (char)('\ue414' ^ '\ue478'), (char)('꧹' ^ 'ꦘ'), (char)('ꗥ' ^ 'ꖋ')})).setExecutor(this);
      var1.getCommand(new String(new char[]{(char)('\ued29' ^ '\ued4a'), (char)(13473 ^ 13517), (char)('艿' ^ '舞'), (char)(17887 ^ 17841)}))
         .setTabCompleter(this.commandClanTabCompleter);
   }

   public void reload(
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
      this._native_api_114(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public boolean onCommand(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      return this._native_api_115(var1, var2, var3, var4);
   }

   private void commandDisbandConfirmHandler(Player var1, ClanPlayer var2) {
      this._native_api_116(var1, var2);
   }

   private void commandDisbandAbortHandler(Player var1, ClanPlayer var2) {
      this._native_api_117(var1, var2);
   }

   private void commandPrefixHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_118(var1, var2, var3);
   }

   private void commandInfoHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_119(var1, var2, var3);
   }

   private void commandTopHandler(Player var1, String[] var2) {
      this._native_api_120(var1, var2);
   }

   private void commandGlowHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_121(var1, var2, var3);
   }

   private void commandLeaveConfirmHandler(Player var1, ClanPlayer var2) {
      this._native_api_122(var1, var2);
   }

   private void commandLeaveAbortHandler(Player var1, ClanPlayer var2) {
      this._native_api_123(var1, var2);
   }

   private void commandLeaveHandler(Player var1, ClanPlayer var2) {
      this._native_api_124(var1, var2);
   }

   private void commandStorageHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_125(var1, var2, var3);
   }

   private void commandCreateHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_126(var1, var2, var3);
   }

   private void createClan(Player var1, ClanPlayer var2, String var3) {
      this._native_api_127(var1, var2, var3);
   }

   private void reportCreateFailure(Player var1, Throwable var2) {
      this._native_api_128(var1, var2);
   }

   public void commandDisbandHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_129(var1, var2, var3);
   }

   private void commandMenuHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_130(var1, var2, var3);
   }

   private void commandSetHomeHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_131(var1, var2, var3);
   }

   private void commandDelHomeHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_132(var1, var2, var3);
   }

   private void commandHomeHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_133(var1, var2, var3);
   }

   private void commandMoneyHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_134(var1, var2, var3);
   }

   private void commandInvestHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_135(var1, var2, var3);
   }

   private void commandWithdrawHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_136(var1, var2, var3);
   }

   private void commandPvpHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_137(var1, var2, var3);
   }

   private void commandRenameHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_138(var1, var2, var3);
   }

   private Set<ChatColor> getColorsOfString(String var1) {
      return this._native_api_139(var1);
   }

   private void commandKickHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_140(var1, var2, var3);
   }

   private void commandInviteHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_141(var1, var2, var3);
   }

   private void createInvite(Clan var1, ClanPlayer var2, Player var3, ClanPlayer var4, Player var5) {
      this._native_api_142(var1, var2, var3, var4, var5);
   }

   private void inviteAcceptHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_143(var1, var2, var3);
   }

   private void inviteDenyHandler(Player var1, String[] var2) {
      this._native_api_144(var1, var2);
   }

   private void locateHandler(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_145(var1, var2, var3);
   }

   private void sendUsage(CommandSender var1, ClanPlayer var2) {
      this._native_api_146(var1, var2);
   }

   private static Consumer _lambda_bridge_61(CommandClan var0, Clan var1) {
      switch ((8561 * 8562 & 1) != 0 ? 591214515 : 1302886521) {
         case 591214515:
            throw null;
         case 1302886521:
            return _jvm_bridge_174(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_62() {
      return _jvm_bridge_175();
   }

   private static Predicate _lambda_bridge_63(String[] var0) {
      return _jvm_bridge_176(var0);
   }

   private static ExtensionConsumer _lambda_bridge_64(String var0, String var1) {
      switch ((8505 * 8506 & 1) != 0 ? 2114770489 : 1610258241) {
         case 1610258241:
            return _jvm_bridge_177(var0, var1);
         case 2114770489:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_65(CommandClan var0, ClanPlayer var1) {
      switch ((5857 * 5858 & 1) != 0 ? 1538004488 : -822146360) {
         case -822146360:
            return _jvm_bridge_178(var0, var1);
         case 1538004488:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_66(Player var0) {
      return _jvm_bridge_179(var0);
   }

   private static ExtensionCallback _lambda_bridge_67(CommandClan var0) {
      return _jvm_bridge_180(var0);
   }

   private static Consumer _lambda_bridge_68(Player var0) {
      return _jvm_bridge_181(var0);
   }

   private static Function _lambda_bridge_69(CommandClan var0) {
      return _jvm_bridge_182(var0);
   }

   private static ExtensionCallback _lambda_bridge_70(String var0) {
      return _jvm_bridge_183(var0);
   }

   private static BiConsumer _lambda_bridge_71(CommandClan var0, Player var1, ClanPlayer var2, String var3, String var4, Executor var5) {
      switch ((1287 * 1288 & 1) != 0 ? -355499889 : -1497895432) {
         case -1497895432:
            return _jvm_bridge_184(var0, var1, var2, var3, var4, var5);
         case -355499889:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_72(LocalPlayer var0) {
      return _jvm_bridge_185(var0);
   }

   private static Function _lambda_bridge_73() {
      return _jvm_bridge_186();
   }

   private static Predicate _lambda_bridge_74() {
      return _jvm_bridge_187();
   }

   private static Function _lambda_bridge_75() {
      return _jvm_bridge_188();
   }

   private static ExtensionCallback _lambda_bridge_76(String var0) {
      return _jvm_bridge_189(var0);
   }

   private static Consumer _lambda_bridge_77(CommandClan var0, Player var1, String var2, ClanPlayer var3) {
      switch ((8375 * 8376 & 1) != 0 ? -1855887620 : 1442657878) {
         case -1855887620:
            throw null;
         case 1442657878:
            return _jvm_bridge_190(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_78(CommandClan var0, ClanPlayer var1, Clan var2, Player var3, Map var4) {
      switch ((6129 * 6130 & 1) != 0 ? 1270397668 : 797217838) {
         case 797217838:
            return _jvm_bridge_191(var0, var1, var2, var3, var4);
         case 1270397668:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_79(Runnable var0, Map var1, ClanPlayer var2) {
      switch ((225 * 226 & 1) != 0 ? -1155788125 : 1888845422) {
         case -1155788125:
            throw null;
         case 1888845422:
            return _jvm_bridge_192(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_80(CommandClan var0, Player var1, Location var2) {
      switch ((6378 * 6379 & 1) != 0 ? 1537820329 : 1851532076) {
         case 1537820329:
            throw null;
         case 1851532076:
            return _jvm_bridge_193(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_81(CommandClan var0) {
      return _jvm_bridge_194(var0);
   }

   private static BiConsumer _lambda_bridge_82(CommandClan var0, String var1, Player var2, double var3, String var5) {
      switch ((844 * 845 & 1) != 0 ? 1182239772 : -1726107169) {
         case -1726107169:
            return _jvm_bridge_195(var0, var1, var2, var3, var5);
         case 1182239772:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_83() {
      return _jvm_bridge_196();
   }

   private static Predicate _lambda_bridge_84(String var0) {
      return _jvm_bridge_197(var0);
   }

   private static Consumer _lambda_bridge_85(Player var0) {
      return _jvm_bridge_198(var0);
   }

   private static Consumer _lambda_bridge_86(Player var0) {
      return _jvm_bridge_199(var0);
   }

   private static Function _lambda_bridge_87() {
      return _jvm_bridge_200();
   }

   private static Function _lambda_bridge_88(CommandClan var0, Clan var1) {
      switch ((4558 * 4559 & 1) != 0 ? -540629077 : 1764181188) {
         case -540629077:
            throw null;
         case 1764181188:
            return _jvm_bridge_201(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_89(CommandClan var0, ArrayList var1, Clan var2, int var3, String var4) {
      switch ((2830 * 2831 & 1) != 0 ? -1065968375 : 158575632) {
         case -1065968375:
            throw null;
         case 158575632:
            return _jvm_bridge_202(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_90(OfflinePlayer var0) {
      return _jvm_bridge_203(var0);
   }

   private static void _sec_6c12fe() {
   }

   static {
      _native_clinit_204();
   }

   private static String _str_e2fd45(int var0, int var1) {
      String var2 = _c_f5ef70[var0];
      switch (var2 != null ? 1658595852 : 1728772813) {
         case 1658595852:
            return var2;
         case 1728772813:
            byte[] var3 = _b_88d0c5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -50,
               -47,
               -88,
               -30,
               107,
               119,
               19,
               -53,
               83,
               -49,
               9,
               -104,
               -122,
               -6,
               -20,
               10,
               67,
               76,
               69,
               -36,
               -6,
               -74,
               76,
               61,
               11,
               -75,
               118,
               -94,
               -81,
               -62,
               -20,
               33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1162984327 : -1257939160) {
                  case -1257939160:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_f5ef70[var0] = var7;
                     return var7;
                  case 1162984327:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (679728284) {
                        case 679728284:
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
      _b_88d0c5[0] = new byte[]{
         -124,
         45,
         87,
         64,
         -41,
         88,
         -20,
         64,
         -17,
         -19,
         -9,
         37,
         58,
         -48,
         -29,
         -20,
         -107,
         3,
         -47,
         58,
         38,
         -7,
         -34,
         -37,
         -41,
         10,
         -119,
         33,
         18,
         -44,
         18,
         -122,
         -126,
         -98,
         48,
         4,
         -73,
         56,
         -113,
         44,
         -65,
         -127,
         -91,
         126,
         92,
         -75,
         115,
         -19,
         -95,
         2,
         -24,
         59,
         23,
         -8,
         -20,
         37,
         71,
         -6,
         -58,
         68,
         125,
         -115,
         124,
         -58,
         34,
         -98,
         57,
         4,
         -74,
         57,
         -65,
         45,
         -122,
         -127,
         -92,
         126,
         95,
         69,
         18,
         -67,
         -1,
         110,
         -70,
         84,
         70,
         -101,
         -77,
         -69,
         73
      };
      _b_88d0c5[1] = new byte[]{14, 62, -44, 43, -68, -113};
      _b_88d0c5[2] = new byte[]{-100, 110, -102, -118, 60, -49, 54};
      _b_88d0c5[3] = new byte[]{124, -108, 81, 108, -36, 53, -3, 68, -22, -115, -27, 29, 34, -69};
      _b_88d0c5[4] = new byte[]{81, -15, 40, -50, -15, 80, -124, -28, -54, -23, -120, -94};
      _b_88d0c5[5] = new byte[]{96, -72, -3, -74};
      _b_88d0c5[6] = new byte[]{-39, 47, -65, 9, 96, -127, 21};
      _b_88d0c5[7] = new byte[]{61, -95, 104, -17, -109, 15, -38};
      _b_88d0c5[8] = new byte[]{58, 61, 81, 64};
      _b_88d0c5[9] = new byte[]{-78, -42, 27, 62, 3};
      _b_88d0c5[10] = new byte[]{92, 10, -37, -97, -29, -74};
      _b_88d0c5[11] = new byte[]{38, -80, -110, 112, -112, 13, 60, 70};
      _b_88d0c5[12] = new byte[]{127, 109, 110};
      _b_88d0c5[13] = new byte[]{124, -90, 57, -67, -58, 0};
      _b_88d0c5[14] = new byte[]{44, 106, -7, 26, -108, -57};
   }

   private static void _str_chunk_1() {
      _b_88d0c5[15] = new byte[]{-26, -22, -69, -6};
      _b_88d0c5[16] = new byte[]{46, -20, -97, 69, -103, 89, 46};
      _b_88d0c5[17] = new byte[]{118, 63, 73, 35, -38};
      _b_88d0c5[18] = new byte[]{21, -114, 0, -67, -71, 46, -75, -116, -126, -100, -78, -36};
      _b_88d0c5[19] = new byte[]{-76, 104, -8, 28, 24, -54, 64, 44, 55, 103};
      _b_88d0c5[20] = new byte[]{-26, 28, -67, -1};
      _b_88d0c5[21] = new byte[]{-47, 98, 123};
      _b_88d0c5[22] = new byte[]{68, -113, 34, 35};
      _b_88d0c5[23] = new byte[]{51, -103, 24, -124, -113, 53};
      _b_88d0c5[24] = new byte[]{26, -41, -61, 104, -94, 122, 111, 75, -115, -62, 100, 15};
      _b_88d0c5[25] = new byte[]{-50, 40, -101, -50, 118, -123, 50, -21, 84, 33};
      _b_88d0c5[26] = new byte[]{-125, 66, 70, -92, 62, -18};
      _b_88d0c5[27] = new byte[]{
         -41, -23, 51, 22, 112, 78, -127, 124, 74, -12, -98, 111, -46, -55, 115, -32, 91, 122, -35, 33, -82, -110, -49, -57, 18, -121, -13, 72
      };
      _b_88d0c5[28] = new byte[]{
         -48, -47, -6, -9, 119, 118, 72, -99, 77, -52, 87, -114, -43, -15, -70, 1, 92, 66, 20, -64, -87, -73, 28, 49, 91, -75, 62, -76, -73, -33
      };
      _b_88d0c5[29] = new byte[]{43, -39, -94, 85, -116, 126, 16, 63, -74, -60, 15, 44, 46, -19, -7, -75, -93, 66, 90, 40, 20, -76, 71, -105};
   }

   private static void _str_chunk_2() {
      _b_88d0c5[30] = new byte[]{
         120,
         -10,
         117,
         51,
         -33,
         81,
         -57,
         89,
         -27,
         -21,
         -40,
         74,
         125,
         -62,
         46,
         -45,
         -16,
         109,
         -115,
         78,
         88,
         -105,
         -120,
         -23,
         -79,
         -120,
         -78,
         51,
         25,
         -26,
         61,
         -13
      };
      _b_88d0c5[31] = new byte[]{-54, -86, 92, -111, 109, 13, -18, -5, 87, -73, -15, -24, -49, -98, 7, 113, 66, 49, -92, -20, -13, -51, -8, 83, 9, -45, -126};
      _b_88d0c5[32] = new byte[]{-7, 26, 4, 127, 94, -67, -74, 21, 100, 7, -87, 6, -4, 46, 95, -97, 113, -127, -4, 2, -54, 123, -2, -84, 61, 125, -46, 54};
      _b_88d0c5[33] = new byte[]{
         -114,
         -106,
         -52,
         -36,
         41,
         49,
         126,
         -74,
         19,
         -117,
         97,
         -91,
         -117,
         -79,
         -105,
         60,
         1,
         16,
         41,
         -95,
         -73,
         -1,
         40,
         11,
         5,
         -12,
         12,
         -36,
         -1,
         -126,
         -118,
         0,
         -103
      };
      _b_88d0c5[34] = new byte[]{-91, 24, -69, -70, 64, -11};
      _b_88d0c5[35] = new byte[]{-88, 62, 123, 27, 119, -101, -56, 49, 117, 18, -33, 106, -85, 31, 34, -11, 37};
      _b_88d0c5[36] = new byte[]{
         -79,
         108,
         39,
         -122,
         22,
         -53,
         -107,
         -20,
         44,
         113,
         -118,
         -1,
         -76,
         88,
         124,
         102,
         57,
         -9,
         -33,
         -5,
         -106,
         8,
         -49,
         77,
         114,
         21,
         -71,
         -59,
         -36,
         100,
         35,
         78,
         -67,
         118,
         36,
         -113,
         18,
         -63
      };
      _b_88d0c5[37] = new byte[]{93, -102, -17, 107, -92, 41, 74, 124, -117, -107, 79, 21, 21};
      _b_88d0c5[38] = new byte[]{54, 4, -42, -59, -111, -93, 100, -81, -85, 25, 123, -68, 51, 48, -115, 37, -66, -97, 46, -72, 18, 121, 60, 20, -11, 124, 22};
      _b_88d0c5[39] = new byte[]{127, -16, -122, -85, -103, 79, 55, -62};
      _b_88d0c5[40] = new byte[]{
         -67,
         -99,
         64,
         1,
         26,
         58,
         -14,
         107,
         32,
         -128,
         -19,
         120,
         -72,
         -66,
         5,
         -21,
         36,
         65,
         -90,
         55,
         -117,
         -31,
         -68,
         -63,
         126,
         -69,
         -105,
         69,
         -52,
         -128,
         11,
         -61,
         -69,
         -106
      };
      _b_88d0c5[41] = new byte[]{101, -50, 7, -32, -55, 99, -71};
      _b_88d0c5[42] = new byte[]{-74, 89, -19, 64, 21, -6, 64, 108};
      _b_88d0c5[43] = new byte[]{-27, 3, -70, 42, 66, -92, 8, 64, 120, 30, 23, 83, -32, 32, -1, -64, 124, -33};
   }

   private static void _str_chunk_3() {
      _b_88d0c5[44] = new byte[]{
         9,
         -20,
         109,
         -120,
         -82,
         75,
         -33,
         -30,
         -108,
         -15,
         -64,
         -15,
         12,
         -60,
         33,
         108,
         -111,
         123,
         -61,
         -78,
         45,
         -55,
         -121,
         86,
         -50,
         -119,
         -13,
         -54,
         124,
         -2,
         33,
         84
      };
      _b_88d0c5[45] = new byte[]{
         -104,
         42,
         53,
         118,
         63,
         -115,
         -121,
         28,
         5,
         55,
         -104,
         15,
         -99,
         2,
         121,
         -110,
         0,
         -67,
         -101,
         76,
         -68,
         15,
         -33,
         -88,
         95,
         79,
         -85,
         52,
         -19,
         56,
         121,
         -86,
         -42,
         54,
         55,
         119,
         43,
         -105,
         -118,
         93,
         8
      };
      _b_88d0c5[46] = new byte[]{-41, -63, 3, -51, 117, 124, -78, -66, 86, -45, -87, -73, -124, -83, 88, 52, 83, 67, -8};
      _b_88d0c5[47] = new byte[]{13, -77, -56, -95, -67, 11};
      _b_88d0c5[48] = new byte[]{
         -5, 64, -116, 19, 92, -25, 62, 121, 102, 93, 33, 106, -2, 104, -64, -9, 99, -41, 34, 35, -64, 41, 107, -116, 48, 46, 76, 77, -104, 91, -64
      };
      _b_88d0c5[49] = new byte[]{-39, -36, 119, -15, 126, 123, -59, -101, 68, -63, -38, -120, -36, -12, 59, 21, 65, 75, -39, -47, -5, -73, -99, 38, 12, -92};
      _b_88d0c5[50] = new byte[]{
         -37, 106, 63, 95, 124, -51, -115, 53, 70, 119, -110, 38, -34, 66, 115, -69, 67, -3, -111, 123, -27, 22, -34, -126, 8, 21, -95, 17, -75, 119, 120
      };
      _b_88d0c5[51] = new byte[]{64, 23, -26, 60, -25, -80, 84, 86, -35, 10, 75, 69, 69, 63, -86, -40, -40, -128, 72, 11, 126, 108, 14, -20, -118, 121, 49};
      _b_88d0c5[52] = new byte[]{-77, 119, -82, -102, 20, -48, 28, -16, 46, 106, 3, -29, -74, 95, -30, 126, 43, -32, 0, -86, -117, 17, 65, 65, 103, 17};
      _b_88d0c5[53] = new byte[]{
         87, -80, -111, 120, -16, 23, 35, 18, -54, -83, 60, 1, 82, -104, -35, -100, -49, 39, 63, 72, 108, -47, 123, -95, -112, -39, 78, 48, 123, -3
      };
   }

   private static void _str_chunk_4() {
      _b_88d0c5[54] = new byte[]{
         -48,
         57,
         89,
         -26,
         119,
         -98,
         -21,
         -116,
         77,
         36,
         -12,
         -97,
         -43,
         17,
         21,
         2,
         72,
         -82,
         -9,
         -42,
         -21,
         88,
         -77,
         63,
         23,
         80,
         -122,
         -82,
         -4,
         36,
         19,
         43,
         -42,
         38,
         64
      };
      _b_88d0c5[55] = new byte[]{-119, 4, 0, 72, 109, -31, -69, 101, 90, 15, -88, 48, -127, 34, 78, -88, 89, -105};
      _b_88d0c5[56] = new byte[]{
         33, -46, -56, 37, -122, 117, 122, 79, -68, -49, 101, 92, 36, -6, -124, -63, -71, 69, 102, 21, 26, -77, 34, -4, -26, -69, 23, 109, 13, -100
      };
      _b_88d0c5[57] = new byte[]{
         -115,
         -14,
         -77,
         -125,
         42,
         85,
         1,
         -23,
         16,
         -17,
         30,
         -6,
         -120,
         -38,
         -1,
         103,
         21,
         101,
         29,
         -77,
         -74,
         -109,
         89,
         90,
         74,
         -101,
         108,
         -53,
         -95,
         -22,
         -1,
         67,
         -105
      };
      _b_88d0c5[58] = new byte[]{51, 53, 122, 109, -41, -48, -63, 64, -32, 62, -46, 23, 54, 18, 32, -112};
      _b_88d0c5[59] = new byte[]{
         -63, 54, 34, -49, 102, -111, -112, -91, 92, 43, -113, -74, -60, 30, 110, 43, 89, -95, -116, -1, -6, 87, -56, 22, 6, 95, -3, -121, -19, 121
      };
      _b_88d0c5[60] = new byte[]{
         -15, -50, -22, -84, 86, 105, 88, -58, 108, -45, 71, -43, -12, -7, -73, 70, 109, 93, 13, -102, -120, -88, 12, 51, 39, -96, 43, -20
      };
      _b_88d0c5[61] = new byte[]{
         -106, -98, -35, 10, 49, 57, 111, 96, 11, -125, 112, 115, -109, -87, -128, -32, 10, 13, 58, 60, -17, -14, 61, -53, 81, -9, 2, 66, -16
      };
      _b_88d0c5[62] = new byte[]{-108, 22, -124, -24, 51, -79, 54, -126, 9, 11, 41, -111, -111, 49, -33, 8, 27, -112, 97, -107, -85, 123, 97, 42};
      _b_88d0c5[63] = new byte[]{
         125, 10, 76, 86, -38, -83, -2, 60, -32, 23, -31, 47, 120, 45, 23, -74, -14, -116, -87, 43, 93, 107, -79, -116, -10, 98, -109, 26, 17
      };
   }

   private static void _str_chunk_5() {
      _b_88d0c5[64] = new byte[]{
         -123,
         -4,
         55,
         52,
         34,
         91,
         -123,
         94,
         24,
         -31,
         -102,
         77,
         -128,
         -37,
         108,
         -44,
         10,
         122,
         -46,
         73,
         -68,
         -101,
         -54,
         -85,
         70,
         -103,
         -21,
         108,
         -32,
         -24,
         51,
         -9,
         -119,
         -3,
         63,
         32
      };
      _b_88d0c5[65] = new byte[]{
         -87, -59, -1, -107, 14, 98, 77, -1, 52, -40, 82, -20, -84, -30, -92, 117, 38, 67, 26, -24, -112, -84, 27, 66, 34, -89, 63, -107, -57, -42, -72, 92
      };
      _b_88d0c5[66] = new byte[]{-58, 62, -86, 102, 25, -101, 17, 90, 27, 18, 6, 1, -59, 31, -5, -98, 75};
      _b_88d0c5[67] = new byte[]{104, 64, 110, -47, -49, -25, -36, -69, -11, 93, -61, -88, 109, 96, 46, 39, -28, -45, -128, -26, 17, 32, -126, 15, -66};
      _b_88d0c5[68] = new byte[]{
         116,
         -113,
         81,
         -65,
         -45,
         40,
         -29,
         -43,
         -23,
         -110,
         -4,
         -58,
         113,
         -81,
         17,
         73,
         -8,
         28,
         -65,
         -120,
         13,
         -16,
         -79,
         121,
         -70,
         -21,
         -105,
         -26,
         91,
         -112,
         20,
         112,
         121
      };
      _b_88d0c5[69] = new byte[]{
         55, 88, 25, 29, -112, -1, -85, 119, -86, 69, -76, 100, 50, 120, 89, -21, -69, -53, -9, 42, 78, 52, -7, -36, -16, 49, -58, 85, 81
      };
      _b_88d0c5[70] = new byte[]{
         -102, -33, -64, -6, 61, 120, 114, -112, 7, -62, 109, -125, -97, -1, -128, 12, 22, 76, 46, -51, -29, -76, 38, 38, 90, -67, 1, -70
      };
      _b_88d0c5[71] = new byte[]{
         -91, 91, -120, 88, 2, -4, 58, 50, 56, 70, 37, 33, -96, 123, -56, -82, 41, -56, 102, 111, -36, 48, 109, -125, 96, 59, 90, 23, -53, 66, -113, -57
      };
      _b_88d0c5[72] = new byte[]{
         -84,
         -16,
         115,
         -58,
         11,
         87,
         -63,
         -84,
         49,
         -19,
         -34,
         -65,
         -87,
         -48,
         51,
         48,
         32,
         99,
         -99,
         -15,
         -43,
         -101,
         -106,
         29,
         105,
         -112,
         -95,
         -119,
         -62,
         -23,
         116,
         9,
         -84,
         -4,
         123,
         -37,
         30
      };
      _b_88d0c5[73] = new byte[]{-37, -40, 58, -88, 63, 61, -119, -119, 26, -57, -106, -35, -40, -13, 125, 79, 31, 79, -55, -102};
   }

   private static void _str_chunk_6() {
      _b_88d0c5[74] = new byte[]{
         -56, 16, -30, 5, 111, -73, 80, 111, 85, 13, 79, 124, -51, 48, -94, -13, 68, -125, 12, 50, -79, 123, 7, -34, 13, 112, 48, 74, -90, 9, -27, -103
      };
      _b_88d0c5[75] = new byte[]{
         36,
         -45,
         -86,
         -29,
         -125,
         116,
         24,
         -119,
         -71,
         -50,
         7,
         -102,
         33,
         -13,
         -22,
         21,
         -88,
         64,
         68,
         -44,
         93,
         -72,
         79,
         56,
         -31,
         -77,
         120,
         -84,
         74,
         -54,
         -83,
         41,
         34,
         -46,
         -66
      };
      _b_88d0c5[76] = new byte[]{-26, 53, -100, 77, 2, -48, 47, 108, 39, 42, 48, 56, -27, 28, -42, -85, 54, -65};
      _b_88d0c5[77] = new byte[]{
         116, 14, 69, 47, -45, -87, -9, 69, -23, 19, -24, 86, 113, 46, 5, -39, -8, -99, -85, 24, 13, 101, -96, -12, -79, 110, -105, 96, 26, 23, 66, -78
      };
      _b_88d0c5[78] = new byte[]{54, 37, 13, -115, -111, -126, -65, -25, -85, 56, -96, -12, 51, 18, 65, 124, -11, -65, -30, -77, 4, 3, -20, 90, -4, 94};
      _b_88d0c5[79] = new byte[]{
         -17,
         95,
         -12,
         106,
         72,
         -8,
         70,
         0,
         114,
         66,
         89,
         19,
         -22,
         104,
         -72,
         -101,
         44,
         -59,
         27,
         84,
         -35,
         121,
         10,
         -79,
         61,
         60,
         40,
         50,
         -103,
         14,
         -66,
         -88,
         -19,
         94
      };
      _b_88d0c5[80] = new byte[]{
         -50, 53, -65, -56, 105, -110, 13, -94, 83, 40, 18, -79, -53, 2, -13, 57, 13, -81, 80, -10, -4, 19, 88, 21, 69, 78, 105, -105, -95
      };
      _b_88d0c5[81] = new byte[]{
         -46, -77, 102, -74, 117, 20, -44, -36, 79, -82, -53, -49, -41, -124, 42, 71, 17, 41, -119, -120, -32, -107, -117, 109, 7, -39, -73, -9, -75, -85
      };
      _b_88d0c5[82] = new byte[]{
         -19,
         -66,
         41,
         20,
         74,
         25,
         -101,
         126,
         112,
         -93,
         -124,
         109,
         -24,
         -119,
         101,
         -27,
         46,
         36,
         -58,
         42,
         -33,
         -104,
         -50,
         -55,
         63,
         -104,
         -24,
         92,
         -120,
         -85,
         111,
         -44,
         -93,
         -68,
         33,
         20,
         73,
         18,
         -115
      };
   }

   private static void _str_chunk_7() {
      _b_88d0c5[83] = new byte[]{
         120, 20, 17, -14, -33, -77, -93, -104, -27, 9, -68, -117, 125, 35, 93, 3, -69, -114, -2, -52, 74, 50, -9, 53, -86, 50, -51, -71, 87, 0, 87, 49, 126, 8
      };
      _b_88d0c5[84] = new byte[]{
         -43,
         -109,
         -40,
         83,
         114,
         52,
         106,
         57,
         72,
         -114,
         117,
         42,
         -48,
         -92,
         -108,
         -94,
         22,
         9,
         55,
         109,
         -25,
         -75,
         50,
         -115,
         18,
         -10,
         70,
         19,
         -78,
         -100,
         -126,
         -100,
         -47,
         -103
      };
      _b_88d0c5[85] = new byte[]{88, 118, -126, 49, -67, -25, 56, 20, -115, 101, 105};
      _b_88d0c5[86] = new byte[]{
         60,
         -126,
         75,
         -97,
         -101,
         37,
         -7,
         -11,
         -95,
         -97,
         -26,
         -26,
         57,
         -75,
         7,
         110,
         -1,
         24,
         -92,
         -95,
         14,
         -92,
         -83,
         65,
         -2,
         -92,
         -108,
         -35,
         93,
         -97,
         22,
         88,
         48,
         -125
      };
      _b_88d0c5[87] = new byte[]{65, -111, 123};
      _b_88d0c5[88] = new byte[]{-86, 5, -77};
      _b_88d0c5[89] = new byte[]{-75, -45, -22};
      _b_88d0c5[90] = new byte[]{
         64,
         -23,
         117,
         38,
         -25,
         78,
         -57,
         76,
         -35,
         -12,
         -40,
         95,
         69,
         -55,
         57,
         -49,
         -125,
         115,
         -102,
         24,
         114,
         -49,
         -117,
         -3,
         -110,
         -118,
         -87,
         126,
         54,
         -72,
         63,
         -28,
         66,
         -24
      };
      _b_88d0c5[91] = new byte[]{
         -70, 96, 82, -124, 29, -57, -32, -18, 39, 125, -1, -3, -65, 64, 30, 109, 121, -6, -67, -70, -120, 70, -75, 89, 49, 27, -124, -37, -43
      };
      _b_88d0c5[92] = new byte[]{
         77, 113, 5, 98, -22, -42, -73, 8, -48, 108, -88, 27, 72, 81, 73, -117, -114, -21, -22, 92, 127, 87, -24, -71, -104, 27, -44, 35, 42, 105
      };
      _b_88d0c5[93] = new byte[]{
         102, -47, -52, -61, -63, 118, 126, -87, -5, -52, 97, -70, 99, -15, -128, 42, -91, 75, 35, -3, 84, -9, 43, 30, -76, -9, 26, -106, 13, -34, -111, 30
      };
      _b_88d0c5[94] = new byte[]{
         0, -92, -73, -95, -89, 3, 5, -53, -99, -71, 26, -40, 5, -124, -5, 72, -61, 62, 88, -97, 50, -126, 77, 102, -59, -52, 97, -1, 113
      };
      _b_88d0c5[95] = new byte[]{58, 29, 127, 15, -99, -70, -51, 101, -89, 0, -46, 118, 63, 49, 57, -25, -79, -63, -105, 57, 1, 101};
   }

   private static void _str_chunk_8() {
      _b_88d0c5[96] = new byte[]{
         84, 41, 39, -19, -13, -114, -107, -121, -55, 52, -118, -108, 81, 5, 97, 5, -33, -11, -48, -41, 119, 73, -63, 42, -122, 15, -9, -84, 55, 59
      };
      _b_88d0c5[97] = new byte[]{-33, -115, -18, 74, 120, 42, 92, 32, 66, -112, 67, 51, -38, -95, -88, -94, 84, 81, 0, 118, -4, -88, 2, -128, 16, -11, 41, 20};
      _b_88d0c5[98] = new byte[]{-46, 3, -42, 40, 117, -92, 100, 66, 79, 30, 123, 81, -41, 47, -112, -64, 89, -33, 56, 20, -88, 123, 58, -24, 25};
      _b_88d0c5[99] = new byte[]{-76, -106, -103, -106, 19, 49, 43, -4, 41, -117, 52, -17, -79, -70, -33, 126, 63, 74, 125, -84, -112, -1, 114, 72, 119, -7};
      _b_88d0c5[100] = new byte[]{119, -34, 65, 116, -48, 121, -13, 30, -22, -61, -20, 13, 114, -14, 7, -100, -4, 2, -78, 82, 67, -75, -83, -75, -94};
      _b_88d0c5[101] = new byte[]{49, 40, 9, -46, -106, -113, -69, -72, -84, 53, -92, -85, 52, 1, 79, 57, -70, -93, -89, -17, 9, 13, -16, 5, -27, 78};
      _b_88d0c5[102] = new byte[]{-117, 87, -13, -77, 44, -16, 65, -39, 22, 74, 94, -54, -114, 126, -75, 88, 0, -36, 93, -109, -87, 60, 25, 100, 94, 47};
      _b_88d0c5[103] = new byte[]{58, -110, -74, 16, -37, 56, 15, 48, -89};
      _b_88d0c5[104] = new byte[]{
         -32, 15, 98, -1, 71, -88, -48, -107, 125, 18, -49, -122, -27, 38, 36, 20, 107, -124, -52, -63, -42, 127, -58, 47, 39, 104, -80, -68, -127, 22
      };
      _b_88d0c5[105] = new byte[]{-10, -4, 57, 72, 41, 85, -126, 117, 47, -31, -102, 47, -66};
      _b_88d0c5[106] = new byte[]{-1, -127, 29, 59, 88, 38, -81, 81, 98, -100, -80, 66, -6, -84, 90, -56, 116, 0, -23, 70, -64, -20, -8, -7};
      _b_88d0c5[107] = new byte[]{
         -65,
         -22,
         -60,
         -104,
         24,
         77,
         118,
         -14,
         34,
         -9,
         105,
         -31,
         -70,
         -57,
         -125,
         107,
         52,
         107,
         48,
         -27,
         -97,
         -117,
         57,
         66,
         118,
         -108,
         3,
         -104,
         -34,
         -6,
         -116,
         88
      };
   }

   private static void _str_chunk_9() {
      _b_88d0c5[108] = new byte[]{103, 52, -116, 6, -64, -109, 62, 108, -6, 41, 33, 127, 98, 25, -53, -11, -20, -75, 120, 123, 94, 83, 40, -60, -92, 77, 82};
      _b_88d0c5[109] = new byte[]{
         55, -2, 119, -28, -112, 89, -59, -114, -86, -29, -38, -99, 50, -45, 48, 23, -68, 127, -125, -103, 4, -97, -115, 55, -13, -103, -95, -83
      };
      _b_88d0c5[110] = new byte[]{
         -128,
         94,
         60,
         66,
         39,
         -7,
         -114,
         40,
         29,
         67,
         -111,
         59,
         -123,
         115,
         123,
         -79,
         11,
         -33,
         -56,
         63,
         -74,
         36,
         -46,
         -123,
         75,
         48,
         -31,
         27,
         -81,
         75,
         102,
         -63,
         -115,
         94,
         37,
         2,
         40,
         -30,
         -121,
         100,
         27,
         93
      };
      _b_88d0c5[111] = new byte[]{1, -126, -27, 56, -28, 62, 68, 66};
      _b_88d0c5[112] = new byte[]{
         -88,
         -86,
         -82,
         -127,
         15,
         13,
         28,
         -21,
         53,
         -73,
         3,
         -8,
         -83,
         -121,
         -23,
         114,
         35,
         43,
         90,
         -4,
         -98,
         -48,
         64,
         70,
         99,
         -60,
         115,
         -40,
         -121,
         -69,
         -26,
         92,
         -65,
         -24,
         -95,
         -119,
         67,
         19,
         23,
         -74,
         63,
         -81,
         11,
         -32,
         -26
      };
      _b_88d0c5[113] = new byte[]{
         49,
         77,
         -106,
         111,
         -106,
         -22,
         36,
         5,
         -84,
         80,
         59,
         22,
         52,
         96,
         -47,
         -100,
         -70,
         -52,
         98,
         18,
         8,
         42,
         107,
         -16,
         -14,
         40,
         74,
         55,
         84,
         89,
         -110,
         -84,
         61,
         76,
         -98,
         123
      };
      _b_88d0c5[114] = new byte[]{
         25,
         122,
         94,
         -51,
         -66,
         -35,
         -20,
         -89,
         -124,
         103,
         -13,
         -76,
         28,
         87,
         25,
         62,
         -110,
         -5,
         -86,
         -80,
         33,
         7,
         -93,
         82,
         -48,
         23,
         -64,
         -126,
         122,
         106,
         22,
         13,
         25,
         112,
         30,
         -52,
         -74,
         -34,
         -31,
         -3
      };
      _b_88d0c5[115] = new byte[]{
         -56, -108, 0, -85, 111, 51, -78, -63, 85, -119, -83, -46, -51, -71, 71, 88, 67, 21, -12, -42, -14, -3, -15, 52, 12, -2, -33, -25, -92, -117, 76
      };
      _b_88d0c5[116] = new byte[]{
         101, 59, -56, 8, -62, -100, 122, 98, -8, 38, 101, 113, 96, 22, -113, -5, -18, -70, 60, 117, 81, 95, 32, -44, -18, 93, 30, 86, 20, 38, -122, -61
      };
   }

   private static void _str_chunk_10() {
      _b_88d0c5[117] = new byte[]{
         84,
         124,
         -80,
         -10,
         -13,
         -37,
         2,
         -100,
         -55,
         97,
         29,
         -113,
         81,
         81,
         -9,
         5,
         -33,
         -3,
         68,
         -117,
         97,
         21,
         85,
         37,
         -100,
         20,
         102,
         -10,
         59,
         101,
         -22,
         43,
         86,
         116,
         -72
      };
      _b_88d0c5[118] = new byte[]{-107, 102, 120, 84, 50, -63, -54, 62, 8, 123, -43, 45, -112, 85, 56, -91, 19, -16, -118, 102, -75, 64, -103, -125, 95, 29};
      _b_88d0c5[119] = new byte[]{
         -109,
         22,
         35,
         50,
         52,
         -79,
         -111,
         88,
         14,
         11,
         -114,
         75,
         -106,
         37,
         99,
         -61,
         21,
         -128,
         -47,
         0,
         -77,
         48,
         -35,
         -23,
         65,
         117,
         -1,
         106,
         -27,
         71,
         105,
         -16,
         -111,
         23
      };
      _b_88d0c5[120] = new byte[]{
         112, 127, -21, -109, -41, -40, 89, -7, -19, 98, 70, -22, 117, 76, -85, 98, -10, -23, 25, -95, 80, 89, 12, 78, -5, 4, 61, -52, 31
      };
      _b_88d0c5[121] = new byte[]{
         21, 123, -46, 113, -78, -36, 96, 27, -120, 102, 127, 8, 16, 72, -110, -128, -109, -19, 32, 67, 53, 93, 63, -86, -64, 17, 3, 48, 114, 99
      };
      _b_88d0c5[122] = new byte[]{
         41,
         114,
         -102,
         -33,
         -114,
         -43,
         40,
         -75,
         -76,
         111,
         55,
         -90,
         44,
         65,
         -38,
         46,
         -81,
         -28,
         104,
         -19,
         9,
         84,
         114,
         31,
         -24,
         12,
         68,
         -105,
         69,
         122,
         -98,
         24,
         57,
         48,
         -103,
         -35,
         -101,
         -106,
         34,
         -18,
         -70,
         97,
         51,
         -70
      };
      _b_88d0c5[123] = new byte[]{-20, 104, 72, -92, 4, -35, -24, -104, 35, 36};
      _b_88d0c5[124] = new byte[]{
         -50,
         12,
         52,
         27,
         105,
         -85,
         -122,
         113,
         83,
         17,
         -103,
         98,
         -53,
         63,
         116,
         -22,
         72,
         -102,
         -58,
         41,
         -18,
         42,
         -36,
         -37,
         15,
         114,
         -22,
         83,
         -94,
         4,
         48,
         -40,
         -52,
         16,
         45,
         91,
         106,
         -96,
         -49,
         47,
         95,
         14,
         -111,
         120,
         -116,
         62,
         120
      };
      _b_88d0c5[125] = new byte[]{
         -106,
         7,
         -1,
         -8,
         49,
         -96,
         77,
         -110,
         11,
         26,
         82,
         -127,
         -109,
         52,
         -65,
         9,
         16,
         -111,
         13,
         -54,
         -74,
         33,
         24,
         37,
         68,
         33,
         41,
         -69,
         -5,
         14,
         -79,
         62,
         -40,
         5,
         -3,
         -5,
         53,
         -73
      };
   }

   private static void _str_chunk_11() {
      _b_88d0c5[126] = new byte[]{
         -21,
         -116,
         -90,
         102,
         76,
         43,
         20,
         12,
         118,
         -111,
         11,
         31,
         -18,
         -65,
         -26,
         -105,
         109,
         26,
         84,
         84,
         -53,
         -86,
         76,
         -72,
         44,
         -23,
         56,
         38,
         -116,
         -125,
         -4,
         -87,
         -17,
         -122
      };
      _b_88d0c5[127] = new byte[]{-39, -97, 110, -60, 126, 56, -36, -82, 68, -126, -61, -67, -36, -85, 49, 49, 25, 9, -121, -28, -17, -11, -117, 19, 27};
      _b_88d0c5[128] = new byte[]{56, -7, 81, -94, -97, 94, -29, -56, -91, -28, -4, -37, 61, -51, 14, 87, -8, 101, -66, -36, 31, -108, -86, 125};
      _b_88d0c5[129] = new byte[]{20, -78, 25, 0, -77, 21, -85, 106, -119, -81, -76, 121, 17, -122, 70, -11, -44, 37, -9, 50, 33, -42, -11, -42};
      _b_88d0c5[130] = new byte[]{-87, -53, -63, -31, 14, 108, 115, -117, 52, -42, 108, -104, -84, -3, -115, 10, 38, 84, 36, -100, -106, -90, 36, 35};
      _b_88d0c5[131] = new byte[]{
         46, 55, -120, 79, -119, -112, 58, 37, -77, 42, 37, 54, 43, 1, -60, -92, -95, -88, 109, 50, 14, 86, 117, -107, -25, 73, 79, 79, 79, 39, -64, -113
      };
      _b_88d0c5[132] = new byte[]{-100, -55, 112, 45, 59, 110, -62, 71, 1, -44, -35, 84, -103, -1, 60, -58, 19, 86, -107, 80, -91, -82, -44, -17, 95, -80, -82};
      _b_88d0c5[133] = new byte[]{
         76, 45, 59, -117, -21, -118, -119, -31, -47, 48, -106, -14, 73, 27, 119, 96, -61, -78, -34, -10, 127, 76, -63, 88, -120, 74, -19, -62
      };
      _b_88d0c5[134] = new byte[]{
         66,
         -65,
         -30,
         104,
         -27,
         24,
         80,
         2,
         -33,
         -94,
         79,
         17,
         71,
         -119,
         -82,
         -125,
         -51,
         32,
         7,
         21,
         122,
         -62,
         31,
         -9,
         -117,
         -46,
         124,
         55,
         37,
         -83,
         -86,
         -85,
         68,
         -3,
         -29,
         96,
         -22,
         17,
         64,
         68
      };
      _b_88d0c5[135] = new byte[]{-12, -41, -94, -43, 21, 110, 25, -51, 32, -34, 8, -90, -19, -26, -90};
      _b_88d0c5[136] = new byte[]{24, 73, -67};
      _b_88d0c5[137] = new byte[]{114};
   }

   private static void _str_chunk_12() {
      _b_88d0c5[138] = new byte[]{
         75,
         3,
         13,
         -16,
         -20,
         -92,
         -65,
         -102,
         -42,
         30,
         -96,
         -119,
         78,
         53,
         65,
         27,
         -60,
         -100,
         -24,
         -115,
         105,
         101,
         -27,
         52,
         -116,
         97,
         -46,
         -68,
         43,
         19,
         65,
         115,
         75,
         3,
         12,
         -14,
         -1,
         -71
      };
      _b_88d0c5[139] = new byte[]{-81, 23, -10, 93, 89, -91, 74, 121, 118, 30, 85, 35, -99, 42, -77, -72, 104, -115, 6, 39};
      _b_88d0c5[140] = new byte[]{11, 101, -68, 63, -84, -62, 14, 85, -106, 120, 17, 70, 14, 74, -4, -39, -114, -71, 88, 5, 47, 12, 87, -31, -56, 10};
      _b_88d0c5[141] = new byte[]{
         -120,
         -56,
         103,
         -99,
         47,
         111,
         -43,
         -9,
         21,
         -43,
         -54,
         -28,
         -115,
         -27,
         32,
         110,
         15,
         78,
         -126,
         -32,
         -88,
         -87,
         -102,
         71,
         65,
         -74,
         -96,
         -99,
         -23,
         -40,
         47,
         93
      };
      _b_88d0c5[142] = new byte[]{
         93, -101, 47, 123, -6, 60, -99, 17, -64, -122, -126, 2, 88, -74, 104, -120, -38, 29, -54, 6, 100, -4, -117, -71, -98, -30, -15
      };
      _b_88d0c5[143] = new byte[]{
         -107, 95, 22, -39, 50, -8, -92, -77, 8, 66, -69, -96, -112, 114, 81, 42, 18, -39, -13, -92, -90, 62, -20, 10, 81, 56, -64, -112
      };
      _b_88d0c5[144] = new byte[]{
         72,
         34,
         -39,
         70,
         -17,
         -123,
         107,
         44,
         -43,
         63,
         116,
         63,
         77,
         15,
         -98,
         -75,
         -49,
         -92,
         60,
         59,
         111,
         70,
         49,
         -115,
         -117,
         91,
         71,
         3,
         43,
         45,
         -35,
         -117,
         71,
         44,
         -38
      };
      _b_88d0c5[145] = new byte[]{
         -73,
         61,
         -127,
         36,
         16,
         -102,
         51,
         78,
         42,
         32,
         44,
         93,
         -78,
         16,
         -58,
         -41,
         48,
         -69,
         100,
         89,
         -112,
         89,
         105,
         -17,
         116,
         68,
         31,
         103,
         -38,
         53,
         -123,
         -20,
         -69,
         39,
         -126,
         45,
         20,
         -112
      };
      _b_88d0c5[146] = new byte[]{-65, -35, 83, -122, 7, 112, -80, -89, 39, -33, -31, -12, -6, -31, 76, 110, 53, 88, -95, -91, -121, -80};
   }

   private static void _str_chunk_13() {
      _b_88d0c5[147] = new byte[]{
         -17,
         99,
         48,
         96,
         72,
         -60,
         -126,
         10,
         114,
         126,
         -99,
         25,
         -22,
         78,
         119,
         -109,
         104,
         -27,
         -43,
         29,
         -43,
         14,
         -54,
         -95,
         40,
         15,
         -26,
         96,
         -103,
         112,
         52,
         -89,
         -30,
         122,
         52,
         121,
         76,
         -40
      };
      _b_88d0c5[148] = new byte[]{
         115,
         -12,
         -5,
         -63,
         -44,
         83,
         73,
         -85,
         -18,
         -23,
         86,
         -72,
         118,
         -39,
         -68,
         50,
         -12,
         114,
         30,
         -68,
         73,
         -103,
         1,
         0,
         -76,
         -104,
         45,
         -63,
         5,
         -25,
         -1,
         6,
         126,
         -19,
         -1,
         -40,
         -48,
         89
      };
      _b_88d0c5[149] = new byte[]{-117, 76, -96, -76, 98, -9, 16, -103, 108, 85, 14, -43, -125, 43};
      _b_88d0c5[150] = new byte[]{74, -41, 107, 1, -92, 77, -46, 40, -97, -49, -125};
      _b_88d0c5[151] = new byte[]{
         -15, -99, 93, -21, 86, 58, -17, -127, 108, -128, -16, -110, -12, -80, 26, 24, 118, 27, -72, -106, -59, -7, -67, 58, 60, -9, -116, -86, -106, -49, 69
      };
      _b_88d0c5[152] = new byte[]{
         -16,
         -77,
         37,
         73,
         87,
         20,
         -105,
         35,
         109,
         -82,
         -120,
         48,
         -11,
         -98,
         98,
         -70,
         119,
         53,
         -64,
         52,
         -60,
         -41,
         -59,
         -104,
         61,
         -39,
         -12,
         8,
         -105,
         -31,
         109,
         -124,
         -16,
         -71,
         56,
         80
      };
      _b_88d0c5[153] = new byte[]{-41, 0, -52, 58, 51, -27, 114, 28, 19, 20, 117, 68, -47, 43, -121, -42, 5, -118, 109};
      _b_88d0c5[154] = new byte[]{
         -19, 33, -76, -108, 74, -122, 6, -2, 112, 60, 25, -19, -24, 12, -13, 103, 106, -89, 81, -23, -39, 69, 84, 69, 32, 75, 101, -43, -118, 115, -81
      };
      _b_88d0c5[155] = new byte[]{
         100,
         14,
         124,
         114,
         -61,
         -87,
         -50,
         24,
         -7,
         19,
         -47,
         11,
         97,
         35,
         59,
         -127,
         -29,
         -120,
         -103,
         15,
         80,
         106,
         -100,
         -93,
         -87,
         100,
         -83,
         51,
         3,
         92,
         49,
         -71,
         105,
         24
      };
      _b_88d0c5[156] = new byte[]{54, 11, 38, -36, -46, -18, -104, -6, -14, 31, -97, -94, 53, 38, 96, 44, -76};
      _b_88d0c5[157] = new byte[]{
         72, 58, -17, -79, -17, -99, 93, -37, -43, 39, 66, -56, 77, 23, -88, 66, -49, -68, 10, -52, 124, 94, 15, 96, -123, 80, 62, -16, 47, 104, -11
      };
   }

   private static void _str_chunk_14() {
      _b_88d0c5[158] = new byte[]{76, -21, -51, 27, -12, 70, 46, 62, -54, -23, 117, 122};
      _b_88d0c5[159] = new byte[]{83, 45, -98, -3, -12, -118, 44, -105, -50, 48, 51, -124, 86, 1, -46, 20, -51, -15, 106, -57, 112, 73, 114};
      _b_88d0c5[160] = new byte[]{-30, -31, 65, 91, 69, 70, -13, 49, 127, -4, -20, 34, -25, -51, 13, -78, 124, 61, -94, 122, -48, -120, -68, -116};
      _b_88d0c5[161] = new byte[]{52, -82, 8, 57, -109, 9, -70, 83, -87, -77, -91, 64, 49, -126, 68, -48, -86, 114, -4, 5, 19};
      _b_88d0c5[162] = new byte[]{36, -125, -16, -90, -125, 36, 66, -52, -71, -98, 93, -33, 33, -81, -68, 79, -70, 95, 29, -112, 29, -2};
      _b_88d0c5[163] = new byte[]{34, -38, -72, 4, -123, 125, 10, 110, -65, -57, 21, 125, 39, -10, -12, -19, -68, 6, 84, 50, 20, -92, 84};
      _b_88d0c5[164] = new byte[]{31, 85, 99, -30, -72, -14, -47, -120, -126, 72, -50, -101, 26, 121, 47, 11, -127, -119, -114, -34, 38, 56, -109};
      _b_88d0c5[165] = new byte[]{-99, 18, 42, 64, 58, -75, -104, 42, 0, 15, -121, 57, -104, 62, 102, -87, 3, -50, -61, 125, -68, 127, -48, -122};
      _b_88d0c5[166] = new byte[]{-61, 56, 18, 46, 100, -97, -96, 68, 94, 37, -65, 87, -58, 20, 94, -57, 93, -28, -27, 20, -32, 88, -1, -18, 4, 68};
      _b_88d0c5[167] = new byte[]{-12, 43, -27, -113, 83, -116, 87, -27, 105, 54, 72, -10, -15, 7, -87, 102, 106, -9, 21, -86, -45};
      _b_88d0c5[168] = new byte[]{106, 14, -115, 109, -51, -87, 63, 7, -9, 19, 32, 20, 111, 34, -63, -124, -12, -46, 126, 74, 82, 116, 101, -72, -87};
      _b_88d0c5[169] = new byte[]{54, -91, 116, -53, -111, 2, -58, -95, -85, -72, -39, -78, 51, -119, 56, 34, -88, 121, -100, -9, 12, -56};
      _b_88d0c5[170] = new byte[]{55, 120, 60, -87, -112, -33, -114, -61, -86, 101, -111, -48, 50, 84, 112, 64, -87, -92, -49, -97, 20, 93, -35, 116, -4, 22};
   }

   private static void _str_chunk_15() {
      _b_88d0c5[171] = new byte[]{-7, 56, -25, 22, 94, -97, 85, 124, 100, 37, 74, 111, -4, 20, -85, -1, 103, -28, 3, 32, -62, 29, 6, -53, 50, 86};
      _b_88d0c5[172] = new byte[]{92, 38, -81, -12, -5, -127, 29, -98, -63, 59, 2, -115, 89, 10, -29, 29, -62, -6, 70, -55, 125, 71, 82, 35};
      _b_88d0c5[173] = new byte[]{-92, -47, -106, 82, 3, 118, 36, 56, 57, -52, 59, 43, -95, -3, -38, -69, 58, 13, 125, 104, -112, -78};
      _b_88d0c5[174] = new byte[]{-26, -77, 89, 48, 65, 20, -21, 90, 123, -82, -12, 73, -29, -97, 21, -39, 120, 111, -87, 17, -44, -35, -71, -6};
      _b_88d0c5[175] = new byte[]{72, -102, 1, -98, -17, 61, -77, -12, -43, -121, -84, -25, 77, -74, 77, 119, -42, 70, -13, -88, 113, -13, -27, 73};
      _b_88d0c5[176] = new byte[]{-22, -1, -55, 127, 77, 88, 123, 21, 119, -30, 100, 6, -17, -45, -123, -106, 116, 35, 45, 69, -50, -107, 33, -93, 40};
      _b_88d0c5[177] = new byte[]{-93, 5, -79, -35, 4, -94, 3, -73, 62, 24, 28, -92, -90, 41, -3, 52, 61, -39, 93, -31, -105, 108, 76, 10};
      _b_88d0c5[178] = new byte[]{
         8, 87, 120, -69, -81, -16, -54, -47, -107, 74, -43, -62, 13, 123, 52, 82, -106, -117, -101, -124, 62, 49, -36, 106, -58, 61, -65
      };
      _b_88d0c5[179] = new byte[]{-47, 68, 34, 6, 61, -15, -45};
      _b_88d0c5[180] = new byte[]{
         -8, -43, -16, -126, 64, 120, 19, -93, 111, -58, 66, -31, -83, -67, -78, 111, 125, 95, 14, -89, -120, -79, 7, 71, 39, -66, 63, -50
      };
      _b_88d0c5[181] = new byte[]{
         -102,
         116,
         -45,
         100,
         61,
         -45,
         97,
         14,
         7,
         105,
         126,
         29,
         -97,
         66,
         -97,
         -113,
         21,
         -21,
         54,
         25,
         -84,
         16,
         40,
         -77,
         93,
         27,
         25,
         100,
         -3,
         112,
         -109,
         -71,
         -115,
         104
      };
      _b_88d0c5[182] = new byte[]{-38, -105, -124, -37, 120, 42, 53, -88, 91, -123, 46, -95, -119, -5, -63, 34, 81, 2, 119, -12};
      _b_88d0c5[183] = new byte[]{-39, -87, 65, -93};
   }

   private static void _str_chunk_16() {
      _b_88d0c5[184] = new byte[]{
         52,
         -81,
         52,
         14,
         -109,
         8,
         -122,
         100,
         -87,
         -78,
         -103,
         119,
         49,
         -103,
         120,
         -27,
         -69,
         48,
         -47,
         115,
         0,
         -53,
         -36,
         -46,
         -65,
         -55,
         -30,
         80,
         69,
         -78,
         122,
         -59
      };
      _b_88d0c5[185] = new byte[]{-102, 83, -4, -17, 61, -12, 78, -123, 7, 78, 81, -106, -97, 101, -80, 4, 21, -52, 25, -110, -66, 46, 22, 62, 89, 43, 60};
      _b_88d0c5[186] = new byte[]{-33, 40, -89, 77, 120, -113, 21, 39, 66, 53, 10, 52, -38, 15, -4, -83, 80, -82, 66, 48, -20, 73, 93, -98, 27, 79, 113, 4};
      _b_88d0c5[187] = new byte[]{
         -37,
         -87,
         -46,
         -13,
         -114,
         67,
         58,
         -65,
         34,
         -6,
         19,
         -20,
         -8,
         -49,
         -8,
         127,
         7,
         120,
         99,
         88,
         -17,
         -31,
         54,
         44,
         31,
         -48,
         12,
         -69,
         -69,
         -92,
         -105,
         7,
         -38,
         -72,
         34,
         -106,
         16,
         66,
         6,
         -65,
         45,
         -6,
         19,
         -19,
         -63,
         -50,
         -59,
         -114,
         86,
         30,
         63,
         -56,
         31,
         -126,
         103,
         73,
         112,
         -128,
         107,
         -42,
         -34,
         -9,
         -10,
         85,
         -74,
         -28,
         -70,
         -106,
         27,
         -78,
         105,
         -43,
         70,
         -111,
         115,
         -116,
         -109,
         -94,
         -106,
         30,
         -90,
         121,
         87,
         -88,
         -116,
         -126,
         102,
         73,
         112,
         -128,
         102,
         -41,
         -23,
         7
      };
      _b_88d0c5[188] = new byte[]{116, -37, 72, -112, -42, 102, -7, -29, -11, -55, -30, -22, 39, -73, 28, 126, -12, 78, -94, -65, 76};
      _b_88d0c5[189] = new byte[]{55, -52, 30, 119, -112, 107, -84, 29, -86, -47, -77, 14, 50, -4, 88, -126, -9, 74, -15, 84, 77, -88, -2, -85, -12, -76};
      _b_88d0c5[190] = new byte[]{49, 59, -61, -55, -108};
      _b_88d0c5[191] = new byte[]{-126, -83, -110, -79, 103, 22, 1, -104, 91, -79, 33, -128};
      _b_88d0c5[192] = new byte[]{-126, 0, 114, 9, 99, -66, -7, 49, 66, 26, -103};
      _b_88d0c5[193] = new byte[]{-7, -35, 57, -14, 23, 71, -126, -52, 45, -123};
      _b_88d0c5[194] = new byte[]{-20, 41, -30, 83, 2, -77, 87, 122, 56, 53, 65, 43, -28, 68};
      _b_88d0c5[195] = new byte[]{-123, -82, -85, 49, 107, 52, 25, 1, 77, -10};
   }

   private static void _str_chunk_17() {
      _b_88d0c5[196] = new byte[]{-35, -127, -109, -105, 51, 27, 41, -70, 8, -98, 59, -2, -61, -20};
      _b_88d0c5[197] = new byte[]{73, -75, 105, 122, -95, 15, -63, 88, -47, -82, -47, 64, 6, -105, 42, -99, -46, 40, -111, 7, 104, -33, -128, -66, -118};
      _b_88d0c5[198] = new byte[]{-39, 2, 87, -47};
      _b_88d0c5[199] = new byte[]{99, 85, -81, 116, -58, -13, 69};
      _b_88d0c5[200] = new byte[]{-97, 52, -74, 42, 121, -121, 6, 15, 77, 113, 26, 81, -115, 14};
      _b_88d0c5[201] = new byte[]{40, 91, 125, -124, -107, -7, -110, -83, -75, 80, -51, -16, 124, 120, 57, 124, -21, -63, -123, -70, 30, 40, -97, 87};
      _b_88d0c5[202] = new byte[]{-26, -36, 48, 118, 0, 104, -99, 93, 38};
      _b_88d0c5[203] = new byte[]{96, 121, 30, -60, -118, -46, -90};
      _b_88d0c5[204] = new byte[]{46, 39, -48, -95, -97};
      _b_88d0c5[205] = new byte[]{-16, 89, -97, 14, 85, -2};
   }

   private void _native_api_114(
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
      switch ((9086 * 9087 & 1) != 0 ? 579859633 : -697647607) {
         case -697647607:
            this.plugin = var1;
            this.lang = var2;
            this.config = var3;
            this.playerManager = var4;
            this.clanManager = var5;
            this.clanMenuManager = var6;
            this.economy = var7;
            this.invites = new HashMap<>();
            this.glowUpdater = var8;
            this.executor = var9;
            this.kickConfirmation = var10;
            this.decimalFormat = new DecimalFormat(_jvm_bridge_205(this.lang), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
            _jvm_bridge_206(this.commandClanTabCompleter, var4, this.config);
            return;
         case 579859633:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_115(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((5596 * 5597 & 1) != 0 ? -1563610456 : -322054969) {
         case -1563610456:
            throw null;
         case -322054969:
            switch (var1 instanceof Player ? 720570128 : 1432185751) {
               case 720570128:
                  Player var5 = (Player)var1;
                  switch (-1720623565) {
                     case -1720623565:
                        ClanPlayer var6 = this.playerManager.getPlayer(var5);
                        switch (var6 == null ? 1684525491 : -1723010192) {
                           case -1723010192:
                              switch (Fun.I != null ? 1274888533 : -1563988393) {
                                 case 1274888533:
                                    switch (_jvm_bridge_208(Fun.I.commands, var5, var6, var4) ? 1968635191 : 390463184) {
                                       case 390463184:
                                          break;
                                       case 1968635191:
                                          return ((-2096651 + 2096652) != 0);
                                       default:
                                          throw null;
                                    }
                                 case -1563988393:
                                    switch (var4.length == 0 ? 1857712694 : 606668926) {
                                       case 606668926:
                                          int var8;
                                          String var7 = var4[-1755481528 ^ -1755481528];
                                          var8 = -11647616 ^ 11647615;
                                          label486:
                                          switch (var7.hashCode()) {
                                             case -1884274053:
                                                switch (var7.equals(_str_e2fd45(16, -715634285)) ? -15418935 : -1129870625) {
                                                   case -1129870625:
                                                      break label486;
                                                   case -15418935:
                                                      var8 = -752575354 ^ -752575351;
                                                      switch (-691085289) {
                                                         case -691085289:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case -1801707107:
                                                switch (var7.equals(_str_e2fd45(3, -326488874)) ? -999176010 : 382789193) {
                                                   case -999176010:
                                                      var8 = -1274834465 ^ -1274834467;
                                                      switch (2017937612) {
                                                         case 2017937612:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 382789193:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case -1352294148:
                                                switch (var7.equals(_str_e2fd45(1, -1474716253)) ? -1924403210 : 2086739792) {
                                                   case -1924403210:
                                                      var8 = -912690850 ^ -912690850;
                                                      switch (-1220832496) {
                                                         case -1220832496:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 2086739792:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case -1183703051:
                                                switch (var7.equals(_str_e2fd45(10, 403027451)) ? 1899643836 : 637846752) {
                                                   case 637846752:
                                                      break label486;
                                                   case 1899643836:
                                                      var8 = -1736005768 ^ -1736005775;
                                                      switch (1377064619) {
                                                         case 1377064619:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case -1183699191:
                                                switch (var7.equals(_str_e2fd45(14, -1859660405)) ? -1356725792 : 814242042) {
                                                   case -1356725792:
                                                      var8 = -186489379 + 186489392;
                                                      switch (-1948484621) {
                                                         case -1948484621:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 814242042:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case -1097461934:
                                                switch (var7.equals(_str_e2fd45(26, 663616545)) ? -952912561 : -1435527710) {
                                                   case -1435527710:
                                                      break label486;
                                                   case -952912561:
                                                      var8 = -1188436866 ^ -1188436889;
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case -980110702:
                                                switch (var7.equals(_str_e2fd45(23, 13974157)) ? 389204314 : 511690422) {
                                                   case 389204314:
                                                      var8 = 90590638 ^ 90590648;
                                                      switch (964593133) {
                                                         case 964593133:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 511690422:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case -940242166:
                                                switch (var7.equals(_str_e2fd45(11, -95549281)) ? 583953134 : -37246638) {
                                                   case -37246638:
                                                      break label486;
                                                   case 583953134:
                                                      var8 = -47867087 + 47867097;
                                                      switch (963234121) {
                                                         case 963234121:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case -934594754:
                                                switch (var7.equals(_str_e2fd45(13, 1056903872)) ? 467516284 : 1819106591) {
                                                   case 467516284:
                                                      var8 = 474854005 ^ 474854009;
                                                      switch (-882706303) {
                                                         case -882706303:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1819106591:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case -28610855:
                                                switch (var7.equals(_str_e2fd45(19, -2009998314)) ? -1556139891 : 1476059863) {
                                                   case -1556139891:
                                                      var8 = -1022148673 ^ -1022148691;
                                                      switch (-157346556) {
                                                         case -157346556:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1476059863:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 111402:
                                                switch (var7.equals(_str_e2fd45(12, 1555483329)) ? 1259194098 : 737874762) {
                                                   case 737874762:
                                                      break label486;
                                                   case 1259194098:
                                                      var8 = (142643019 ^ -142643008) + ((142643019 & -142643008) << 1);
                                                      switch (730748935) {
                                                         case 730748935:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 115029:
                                                switch (var7.equals(_str_e2fd45(21, -861676437)) ? 1321205080 : 1217880866) {
                                                   case 1217880866:
                                                      break label486;
                                                   case 1321205080:
                                                      var8 = (156685519 ^ -156685499) + ((156685519 & -156685499) << 1);
                                                      switch (39346295) {
                                                         case 39346295:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 3175821:
                                                switch (var7.equals(_str_e2fd45(20, 1786421583)) ? -988942422 : 286648072) {
                                                   case -988942422:
                                                      var8 = -101808283 + 101808302;
                                                      switch (1152147725) {
                                                         case 1152147725:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 286648072:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 3208415:
                                                switch (var7.equals(_str_e2fd45(8, -946568292)) ? -124374405 : -1159040372) {
                                                   case -1159040372:
                                                      break label486;
                                                   case -124374405:
                                                      var8 = (34757432 ^ -34757425) + ((34757432 & -34757425) << 1);
                                                      switch (1636112850) {
                                                         case 1636112850:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 3237038:
                                                switch (var7.equals(_str_e2fd45(22, -1360252701)) ? -649621544 : 682337097) {
                                                   case -649621544:
                                                      var8 = (175310192 ^ -175310171) + ((175310192 & -175310171) << 1);
                                                      switch (-593901926) {
                                                         case -593901926:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 682337097:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 3291718:
                                                switch (var7.equals(_str_e2fd45(15, 1936740931)) ? -2026297826 : -458461374) {
                                                   case -2026297826:
                                                      var8 = (122585916 ^ -122585902) + ((122585916 & -122585902) << 1);
                                                      switch (563568417) {
                                                         case 563568417:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -458461374:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 3347807:
                                                switch (var7.equals(_str_e2fd45(5, 557518019)) ? -99176095 : 1752731418) {
                                                   case -99176095:
                                                      var8 = -261469872 + 261469876;
                                                      switch (-370051014) {
                                                         case -370051014:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1752731418:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 102846135:
                                                switch (var7.equals(_str_e2fd45(17, -1216312364)) ? 257530059 : 1951526653) {
                                                   case 257530059:
                                                      var8 = -152139584 + 152139600;
                                                      switch (1879335132) {
                                                         case 1879335132:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1951526653:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 104079552:
                                                switch (var7.equals(_str_e2fd45(9, -1176672239)) ? -1204945222 : 1605489770) {
                                                   case -1204945222:
                                                      var8 = -116959910 + 116959918;
                                                      switch (749335688) {
                                                         case 749335688:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1605489770:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 420670505:
                                                switch (var7.equals(_str_e2fd45(18, 701053623)) ? -675639779 : 508356179) {
                                                   case -675639779:
                                                      var8 = 1309685405 ^ 1309685388;
                                                      switch (265897168) {
                                                         case 265897168:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 508356179:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 672315729:
                                                switch (var7.equals(_str_e2fd45(24, -484611907)) ? -1181965459 : -1733041545) {
                                                   case -1733041545:
                                                      break label486;
                                                   case -1181965459:
                                                      var8 = -203939024 + 203939047;
                                                      switch (1768437202) {
                                                         case 1768437202:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 1198555285:
                                                switch (var7.equals(_str_e2fd45(25, 1162188649)) ? -194138221 : 1563080345) {
                                                   case -194138221:
                                                      var8 = -238812355 + 238812379;
                                                      switch (90380619) {
                                                         case 90380619:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1563080345:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 1506505037:
                                                switch (var7.equals(_str_e2fd45(4, 1324567035)) ? -158640077 : -1043178552) {
                                                   case -1043178552:
                                                      break label486;
                                                   case -158640077:
                                                      var8 = (17684447 ^ -17684444) + ((17684447 & -17684444) << 1);
                                                      switch (247660906) {
                                                         case 247660906:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 1550547818:
                                                switch (var7.equals(_str_e2fd45(7, 1705776535)) ? -1943175653 : -459268603) {
                                                   case -1943175653:
                                                      var8 = (112194336 ^ -112194330) + ((112194336 & -112194330) << 1);
                                                      switch (1666971060) {
                                                         case 1666971060:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -459268603:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 1671336899:
                                                switch (var7.equals(_str_e2fd45(2, 172086838)) ? 584096897 : 1191969546) {
                                                   case 584096897:
                                                      var8 = (236653660 ^ -236653659) + ((236653660 & -236653659) << 1);
                                                      switch (-842231714) {
                                                         case -842231714:
                                                            break label486;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1191969546:
                                                      break label486;
                                                   default:
                                                      throw null;
                                                }
                                             case 1985589313:
                                                label452:
                                                switch (var7.equals(_str_e2fd45(6, -2090624156)) ? 1962943039 : 1852093063) {
                                                   case 1852093063:
                                                      break;
                                                   case 1962943039:
                                                      var8 = (115579097 ^ -115579092) + ((115579097 & -115579092) << 1);
                                                      switch (-134417418) {
                                                         case -134417418:
                                                            break label452;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                          }

                                          switch (var8) {
                                             case 0:
                                                _jvm_bridge_210(this, var5, var6, var4);
                                                switch (1251020532) {
                                                   case 1251020532:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 1:
                                                _jvm_bridge_211(this, var5, var6, var4);
                                                switch (-1943136488) {
                                                   case -1943136488:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 2:
                                                _jvm_bridge_212(this, var5, var6);
                                                switch (743262419) {
                                                   case 743262419:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 3:
                                                _jvm_bridge_213(this, var5, var6);
                                                switch (885907262) {
                                                   case 885907262:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 4:
                                                _jvm_bridge_214(this, var5, var6, var4);
                                                switch (1480794661) {
                                                   case 1480794661:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 5:
                                                _jvm_bridge_215(this, var5, var6, var4);
                                                switch (-2134294433) {
                                                   case -2134294433:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 6:
                                                _jvm_bridge_216(this, var5, var6, var4);
                                                switch (1202336200) {
                                                   case 1202336200:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 7:
                                                _jvm_bridge_217(this, var5, var6, var4);
                                                switch (902942027) {
                                                   case 902942027:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 8:
                                                _jvm_bridge_218(this, var5, var6, var4);
                                                switch (-1018692403) {
                                                   case -1018692403:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 9:
                                                _jvm_bridge_219(this, var5, var6, var4);
                                                switch (176228150) {
                                                   case 176228150:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 10:
                                                _jvm_bridge_220(this, var5, var6, var4);
                                                switch (185653280) {
                                                   case 185653280:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 11:
                                                _jvm_bridge_221(this, var5, var6, var4);
                                                switch (-435020202) {
                                                   case -435020202:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 12:
                                                _jvm_bridge_222(this, var5, var6, var4);
                                                switch (1251001908) {
                                                   case 1251001908:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 13:
                                                _jvm_bridge_223(this, var5, var6, var4);
                                                switch (-1957922559) {
                                                   case -1957922559:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 14:
                                                _jvm_bridge_224(this, var5, var6, var4);
                                                switch (181275691) {
                                                   case 181275691:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 15:
                                                _jvm_bridge_225(this, var5, var6, var4);
                                                switch (689811265) {
                                                   case 689811265:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 16:
                                                _jvm_bridge_226(this, var5, var6);
                                                switch (-1321993106) {
                                                   case -1321993106:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 17:
                                                _jvm_bridge_227(this, var5, var6);
                                                switch (2138668893) {
                                                   case 2138668893:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 18:
                                                _jvm_bridge_228(this, var5, var6);
                                                switch (742597028) {
                                                   case 742597028:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 19:
                                                _jvm_bridge_229(this, var5, var6, var4);
                                                switch (-158244410) {
                                                   case -158244410:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 20:
                                                _jvm_bridge_230(this, var5, var4);
                                                switch (934723934) {
                                                   case 934723934:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 21:
                                                _jvm_bridge_231(this, var5, var6, var4);
                                                switch (-803984288) {
                                                   case -803984288:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 22:
                                                _jvm_bridge_232(this, var5, var6, var4);
                                                switch (-478320964) {
                                                   case -478320964:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 23:
                                                _jvm_bridge_233(this, var5, var6, var4);
                                                switch (378802642) {
                                                   case 378802642:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 24:
                                                _jvm_bridge_234(this, var5, var4);
                                                switch (735194189) {
                                                   case 735194189:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             case 25:
                                                _jvm_bridge_235(this, var5, var6, var4);
                                                switch (-1466451981) {
                                                   case -1466451981:
                                                      return ((76740793 ^ 76740792) != 0);
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                _jvm_bridge_236(this, var5, var6);
                                                return ((76740793 ^ 76740792) != 0);
                                          }
                                       case 1857712694:
                                          _jvm_bridge_209(this, var5, var6);
                                          return ((2109741248 ^ 2109741249) != 0);
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1684525491:
                              _jvm_bridge_207(var5, _str_e2fd45(0, 909090668));
                              return ((-1439213202 ^ -1439213201) != 0);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1432185751:
                  return ((1263863052 ^ 1263863053) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_116(Player var1, ClanPlayer var2) {
      switch ((9542 * 9543 & 1) != 0 ? 1616413080 : 396269553) {
         case 396269553:
            switch (var2.hasClan() ? 1897502523 : -836692461) {
               case 1897502523:
                  switch (var2.isClanOwner() ? -23017175 : 1268325385) {
                     case -23017175:
                        Clan var3 = var2.getClan();
                        this.economy.depositPlayer(Bukkit.getOfflinePlayer(var3.getOwner()), (double)var3.getBalance());
                        var3.getOnlineMembers().forEach(_jvm_bridge_237(this, var3));
                        _jvm_bridge_239(
                           var3,
                           _jvm_bridge_238(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(11606 ^ 11573),
                                    (char)(11251 ^ 11164),
                                    (char)(5773 ^ 5856),
                                    (char)('鍼' ^ '錑'),
                                    (char)('\uea9b' ^ '\ueafa'),
                                    (char)(21502 ^ 21392),
                                    (char)('쾗' ^ '쿳'),
                                    (char)(16570 ^ 16532),
                                    (char)(15571 ^ 15536),
                                    (char)(31733 ^ 31641),
                                    (char)('ꍏ' ^ 'ꌮ'),
                                    (char)(26457 ^ 26423),
                                    (char)('臆' ^ '臨'),
                                    (char)(11105 ^ 11013),
                                    (char)('췏' ^ '춦'),
                                    (char)('\ud85c' ^ '\ud82f'),
                                    (char)(32172 ^ 32206),
                                    (char)('鄯' ^ '酎'),
                                    (char)(28887 ^ 28857),
                                    (char)(23252 ^ 23216),
                                    (char)(29008 ^ 29054),
                                    (char)(7853 ^ 7886),
                                    (char)('鎖' ^ '鏺'),
                                    (char)('욉' ^ '웨'),
                                    (char)(10674 ^ 10716),
                                    (char)(21306 ^ 21271),
                                    (char)('茒' ^ '荿'),
                                    (char)('艏' ^ '航'),
                                    (char)('늼' ^ '닏'),
                                    (char)(19803 ^ 19752),
                                    (char)(22976 ^ 22945),
                                    (char)('꿼' ^ '꾛'),
                                    (char)(4330 ^ 4239)
                                 }
                              )
                           )
                        );
                        this.clanManager.deleteClan(var3.getOwner(), this.playerManager);
                        _jvm_bridge_241(var1, _jvm_bridge_240(this.lang, _str_e2fd45(27, -1711908998)));
                        switch (-1771659869) {
                           case -1771659869:
                              return;
                           default:
                              throw null;
                        }
                     case 1268325385:
                        break;
                     default:
                        throw null;
                  }
               case -836692461:
                  _jvm_bridge_243(var1, _jvm_bridge_242(this.lang, _str_e2fd45(28, 2017423229)));
                  return;
               default:
                  throw null;
            }
         case 1616413080:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_117(Player var1, ClanPlayer var2) {
      switch ((9797 * 9798 & 1) != 0 ? -694036805 : 1021368499) {
         case -694036805:
            throw null;
         case 1021368499:
            switch (var2.hasClan() ? -603935928 : 964011274) {
               case -603935928:
                  switch (var2.isClanOwner() ? 40395050 : 1664314553) {
                     case 40395050:
                        _jvm_bridge_245(
                           var1,
                           _jvm_bridge_244(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(16847 ^ 16812),
                                    (char)('颤' ^ '飋'),
                                    (char)(29819 ^ 29718),
                                    (char)('쎺' ^ '쏗'),
                                    (char)('\udeae' ^ '\udecf'),
                                    (char)('鯎' ^ '鮠'),
                                    (char)(12961 ^ 12997),
                                    (char)('詤' ^ '詊'),
                                    (char)(29517 ^ 29486),
                                    (char)('鷷' ^ '鶛'),
                                    (char)(14598 ^ 14695),
                                    (char)(26140 ^ 26226),
                                    (char)('騺' ^ '騔'),
                                    (char)('홻' ^ '혟'),
                                    (char)('靓' ^ '霺'),
                                    (char)('달' ^ '늟'),
                                    (char)(16183 ^ 16213),
                                    (char)('쵓' ^ '촲'),
                                    (char)(20591 ^ 20481),
                                    (char)('틙' ^ '튽'),
                                    (char)('蘭' ^ '蘃'),
                                    (char)('틴' ^ '튕'),
                                    (char)(25299 ^ 25265),
                                    (char)(23488 ^ 23471),
                                    (char)('询' ^ '讐'),
                                    (char)('膈' ^ '臼')
                                 }
                              )
                           )
                        );
                     case 1664314553:
                        break;
                     default:
                        throw null;
                  }
               case 964011274:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_118(Player var1, ClanPlayer var2, String[] var3) {
      switch ((8379 * 8380 & 1) != 0 ? 507317723 : 787009970) {
         case 507317723:
            throw null;
         case 787009970:
            switch (var3.length != (243584129 ^ -243584126) + ((243584129 & -243584126) << 1) ? -495866634 : 1535788144) {
               case -495866634:
                  _jvm_bridge_247(var1, _jvm_bridge_246(this.lang, _str_e2fd45(29, -630757498)));
                  switch (1383078046) {
                     case 1383078046:
                        return;
                     default:
                        throw null;
                  }
               case 1535788144:
                  switch (!var2.hasClan() ? -975635809 : 402736716) {
                     case -975635809:
                        _jvm_bridge_249(var1, _jvm_bridge_248(this.lang, _str_e2fd45(30, -1129297707)));
                        switch (729785688) {
                           case 729785688:
                              return;
                           default:
                              throw null;
                        }
                     case 402736716:
                        switch (!var2.hasPermission(ClanPermission.CHANGE_PREFIX) ? 1640100725 : 520820128) {
                           case 520820128:
                              switch (!_jvm_bridge_252(this.config) ? 1300794231 : -1185521863) {
                                 case -1185521863:
                                    switch (_jvm_bridge_256(_jvm_bridge_255(var3[(125973962 ^ -125973960) + ((125973962 & -125973960) << 1)])).length()
                                          < _jvm_bridge_257(this.config)
                                       ? -25395461
                                       : 1183440795) {
                                       case -25395461:
                                          _jvm_bridge_260(
                                             var1,
                                             _jvm_bridge_258(this.lang, _str_e2fd45(33, 1393109027))
                                                .replace(_str_e2fd45(34, 896706382), var3[-162879966 + 162879968])
                                                .replace(_str_e2fd45(35, -1749384637), String.valueOf(_jvm_bridge_259(this.config)))
                                          );
                                          switch (-198230632) {
                                             case -198230632:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 1183440795:
                                          Object var4 = Bukkit.getPlayer(var3[1160225950 ^ 1160225951]);
                                          switch (var4 == null ? -2076305365 : -1297956578) {
                                             case -2076305365:
                                                var4 = (OfflinePlayer)var2.getClan()
                                                   .getMembers()
                                                   .stream()
                                                   .map(_jvm_bridge_261())
                                                   .filter(_jvm_bridge_262(var3))
                                                   .findFirst()
                                                   .orElse(null);
                                                switch (var4 == null ? -1027626291 : -568867464) {
                                                   case -1027626291:
                                                      _jvm_bridge_264(
                                                         var1,
                                                         _jvm_bridge_263(this.lang, _str_e2fd45(36, 165859868))
                                                            .replace(_str_e2fd45(37, -399819850), var3[-31318497 + 31318498])
                                                      );
                                                      return;
                                                   case -568867464:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case -1297956578:
                                                String var5;
                                                var5 = _jvm_bridge_265(var3[-168217318 + 168217320]);
                                                label68:
                                                switch (var4.isOnline() ? -1682113067 : -80363230) {
                                                   case -1682113067:
                                                      ClanPlayer var7 = this.playerManager.getPlayer(var4.getName());
                                                      var7.setPrefix(var5);
                                                      switch (1056173838) {
                                                         case 1056173838:
                                                            break label68;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -80363230:
                                                      String var6 = var4.getName();
                                                      this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_266(var6, var5));
                                                      break;
                                                   default:
                                                      throw null;
                                                }

                                                _jvm_bridge_268(
                                                   var1,
                                                   _jvm_bridge_267(this.lang, _str_e2fd45(38, 1242806939))
                                                      .replace(_str_e2fd45(37, -399819850), var4.getName())
                                                      .replace(_str_e2fd45(39, 744247700), var5)
                                                );
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 1300794231:
                                    _jvm_bridge_254(var1, _jvm_bridge_253(this.lang, _str_e2fd45(32, -255744940)));
                                    switch (459574426) {
                                       case 459574426:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1640100725:
                              _jvm_bridge_251(var1, _jvm_bridge_250(this.lang, _str_e2fd45(31, 513348711)));
                              switch (1401882302) {
                                 case 1401882302:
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
   }

   private void _native_api_119(Player var1, ClanPlayer var2, String[] var3) {
      switch ((7768 * 7769 & 1) != 0 ? -466287272 : -792096349) {
         case -792096349:
            switch (var3.length != (-622554356 ^ -622554355) ? 177520007 : -776668917) {
               case -776668917:
                  switch (!var2.hasClan() ? 1758571359 : -1287284647) {
                     case -1287284647:
                        this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_273(this, var2)).thenAccept(_jvm_bridge_274(var1));
                        return;
                     case 1758571359:
                        _jvm_bridge_272(
                           var1,
                           _jvm_bridge_271(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(7288 ^ 7195),
                                    (char)('\ueef5' ^ '\uee9a'),
                                    (char)('\ued38' ^ '\ued55'),
                                    (char)('쎘' ^ '쏵'),
                                    (char)(26915 ^ 26946),
                                    (char)(8919 ^ 8889),
                                    (char)('\ue49c' ^ '\ue4f8'),
                                    (char)('뽝' ^ '뽳'),
                                    (char)(30696 ^ 30603),
                                    (char)(6393 ^ 6293),
                                    (char)('덀' ^ '댡'),
                                    (char)(32497 ^ 32415),
                                    (char)(5502 ^ 5456),
                                    (char)(5521 ^ 5624),
                                    (char)(19258 ^ 19284),
                                    (char)('제' ^ '졺'),
                                    (char)(13469 ^ 13554),
                                    (char)(22403 ^ 22445),
                                    (char)('훜' ^ '횫'),
                                    (char)('\ue8fe' ^ '\ue897'),
                                    (char)(31159 ^ 31171),
                                    (char)('菸' ^ '莐'),
                                    (char)(27919 ^ 28000),
                                    (char)(18960 ^ 19045),
                                    (char)(29174 ^ 29058),
                                    (char)('칁' ^ '칬'),
                                    (char)(13684 ^ 13591),
                                    (char)('錽' ^ '鍑'),
                                    (char)('꯸' ^ 'ꮙ'),
                                    (char)(18154 ^ 18052)
                                 }
                              )
                           )
                        );
                        switch (1463096847) {
                           case 1463096847:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 177520007:
                  _jvm_bridge_270(
                     var1,
                     _jvm_bridge_269(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('鳩' ^ '鲊'),
                              (char)('걂' ^ '갭'),
                              (char)(16337 ^ 16316),
                              (char)(6163 ^ 6270),
                              (char)(32283 ^ 32378),
                              (char)('\udcd1' ^ '\udcbf'),
                              (char)('鱣' ^ '鰇'),
                              (char)(5878 ^ 5848),
                              (char)(30552 ^ 30523),
                              (char)('\ued4f' ^ '\ued23'),
                              (char)(21332 ^ 21301),
                              (char)('驼' ^ '騒'),
                              (char)('쌲' ^ '쌜'),
                              (char)(4698 ^ 4659),
                              (char)(29123 ^ 29101),
                              (char)(14993 ^ 15095),
                              (char)('鱽' ^ '鰒'),
                              (char)(6573 ^ 6531),
                              (char)('ꐹ' ^ 'ꑑ'),
                              (char)(19833 ^ 19740),
                              (char)(18848 ^ 18892),
                              (char)(10834 ^ 10786)
                           }
                        )
                     )
                  );
                  switch (964819883) {
                     case 964819883:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -466287272:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_120(Player var1, String[] var2) {
      switch ((2985 * 2986 & 1) != 0 ? 723000745 : 2078076397) {
         case 723000745:
            throw null;
         case 2078076397:
            switch (var2.length != -2259612 + 2259613 ? -1133503416 : 531446360) {
               case -1133503416:
                  _jvm_bridge_276(
                     var1,
                     _jvm_bridge_275(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(11758 ^ 11661),
                              (char)('\udc63' ^ '\udc0c'),
                              (char)(11455 ^ 11474),
                              (char)('\ue0f2' ^ '\ue09f'),
                              (char)('백' ^ '뱐'),
                              (char)('\uebae' ^ '\uebc0'),
                              (char)('鱮' ^ '鰊'),
                              (char)(9112 ^ 9142),
                              (char)(32611 ^ 32512),
                              (char)(8548 ^ 8456),
                              (char)('\udeb4' ^ '\uded5'),
                              (char)(12428 ^ 12514),
                              (char)('莰' ^ '莞'),
                              (char)(30578 ^ 30470),
                              (char)(25489 ^ 25598),
                              (char)('薧' ^ '藗'),
                              (char)('룊' ^ '룤'),
                              (char)(8758 ^ 8798),
                              (char)(9852 ^ 9753),
                              (char)(14828 ^ 14720),
                              (char)(10045 ^ 10061)
                           }
                        )
                     )
                  );
                  switch (-211979434) {
                     case -211979434:
                        return;
                     default:
                        throw null;
                  }
               case 531446360:
                  switch (!_jvm_bridge_277(this.config) ? -769210784 : 192714894) {
                     case -769210784:
                        _jvm_bridge_279(
                           var1,
                           _jvm_bridge_278(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)('\udcb5' ^ '\udcd6'),
                                    (char)('퍣' ^ '파'),
                                    (char)(11309 ^ 11328),
                                    (char)(5719 ^ 5690),
                                    (char)('駻' ^ '馚'),
                                    (char)(18865 ^ 18911),
                                    (char)('\ue45a' ^ '\ue43e'),
                                    (char)('믊' ^ '믤'),
                                    (char)(24397 ^ 24366),
                                    (char)('\udcb5' ^ '\udcd9'),
                                    (char)(23450 ^ 23547),
                                    (char)('뱣' ^ '밍'),
                                    (char)('솀' ^ '솮'),
                                    (char)('諤' ^ '誐'),
                                    (char)(7846 ^ 7881),
                                    (char)('\uef03' ^ '\uef73'),
                                    (char)('赥' ^ '赋'),
                                    (char)(29088 ^ 29124),
                                    (char)(20740 ^ 20845),
                                    (char)('볊' ^ '벹'),
                                    (char)('\ueb5b' ^ '\ueb3a'),
                                    (char)(25098 ^ 25192),
                                    (char)('킛' ^ '탷'),
                                    (char)('팻' ^ '퍞'),
                                    (char)(26667 ^ 26703)
                                 }
                              )
                           )
                        );
                        switch (-1360269237) {
                           case -1360269237:
                              return;
                           default:
                              throw null;
                        }
                     case 192714894:
                        this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_280(this)).thenAccept(_jvm_bridge_281(var1));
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

   private void _native_api_121(Player var1, ClanPlayer var2, String[] var3) {
      switch ((379 * 380 & 1) != 0 ? 1291361355 : -2107747757) {
         case -2107747757:
            switch (var3.length != -171565356 + 171565357 ? 2061480375 : -316458069) {
               case -316458069:
                  switch (!var2.hasClan() ? -1618735716 : -1238086662) {
                     case -1618735716:
                        _jvm_bridge_285(
                           var1,
                           _jvm_bridge_284(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)('횠' ^ '훃'),
                                    (char)(30095 ^ 30176),
                                    (char)(22603 ^ 22566),
                                    (char)(30104 ^ 30197),
                                    (char)(24111 ^ 24142),
                                    (char)('딮' ^ '땀'),
                                    (char)(21591 ^ 21555),
                                    (char)(15271 ^ 15241),
                                    (char)('넵' ^ '녖'),
                                    (char)('芲' ^ '苞'),
                                    (char)('횫' ^ '훊'),
                                    (char)('\ue148' ^ '\ue126'),
                                    (char)('뎔' ^ '뎺'),
                                    (char)('푯' ^ '퐈'),
                                    (char)('鞼' ^ '韐'),
                                    (char)(13395 ^ 13372),
                                    (char)('謇' ^ '議'),
                                    (char)('꒹' ^ '꒗'),
                                    (char)('붓' ^ '뷤'),
                                    (char)('聭' ^ '耄'),
                                    (char)('\ue618' ^ '\ue66c'),
                                    (char)(15036 ^ 15060),
                                    (char)('荫' ^ '茄'),
                                    (char)('푧' ^ '퐒'),
                                    (char)('픚' ^ '핮'),
                                    (char)('쬓' ^ '쬾'),
                                    (char)('걀' ^ '갣'),
                                    (char)('\udf16' ^ '\udf7a'),
                                    (char)('\uebfd' ^ '\ueb9c'),
                                    (char)('훕' ^ '횻')
                                 }
                              )
                           )
                        );
                        switch (-341129044) {
                           case -341129044:
                              return;
                           default:
                              throw null;
                        }
                     case -1238086662:
                        switch (!_jvm_bridge_286(this.config) ? 634430817 : -1268399463) {
                           case -1268399463:
                              label111: {
                                 Clan var10000;

                                 var10000 = var2.getClan();
                              }
                           case 634430817:
                              _jvm_bridge_288(var1, _jvm_bridge_287(this.lang, _str_e2fd45(40, -1903877360)));
                              switch (-1013283833) {
                                 case -1013283833:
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
               case 2061480375:
                  _jvm_bridge_283(
                     var1,
                     _jvm_bridge_282(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('贍' ^ '赮'),
                              (char)('\uec83' ^ '\uecec'),
                              (char)('ꠇ' ^ 'ꡪ'),
                              (char)('邊' ^ '郧'),
                              (char)(28489 ^ 28456),
                              (char)('폱' ^ '펟'),
                              (char)(10291 ^ 10327),
                              (char)(6172 ^ 6194),
                              (char)(21750 ^ 21653),
                              (char)(26785 ^ 26829),
                              (char)(31393 ^ 31424),
                              (char)('륎' ^ '뤠'),
                              (char)(30991 ^ 31009),
                              (char)('譟' ^ '謸'),
                              (char)(29468 ^ 29552),
                              (char)(4981 ^ 4890),
                              (char)(21848 ^ 21807),
                              (char)(5832 ^ 5862),
                              (char)('\uec4c' ^ '\uec24'),
                              (char)('뻷' ^ '뺒'),
                              (char)('\udf7c' ^ '\udf10'),
                              (char)('鏤' ^ '鎔')
                           }
                        )
                     )
                  );
                  switch (-266715613) {
                     case -266715613:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1291361355:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_122(Player var1, ClanPlayer var2) {
      switch ((7675 * 7676 & 1) != 0 ? 1700157050 : -548377337) {
         case -548377337:
            switch (!var2.hasClan() ? -1346257812 : 586147160) {
               case -1346257812:
                  _jvm_bridge_294(
                     var1,
                     _jvm_bridge_293(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('雬' ^ '随'),
                              (char)(25166 ^ 25121),
                              (char)('솚' ^ '쇷'),
                              (char)(18095 ^ 18114),
                              (char)(17585 ^ 17616),
                              (char)(16491 ^ 16389),
                              (char)(21655 ^ 21747),
                              (char)('쭖' ^ '쭸'),
                              (char)('꺫' ^ '껈'),
                              (char)(24412 ^ 24368),
                              (char)('ꈱ' ^ 'ꉐ'),
                              (char)(6008 ^ 5910),
                              (char)('銇' ^ '銩'),
                              (char)(16807 ^ 16843),
                              (char)(7100 ^ 7129),
                              (char)(29442 ^ 29539),
                              (char)(14442 ^ 14364),
                              (char)('ꑺ' ^ 'ꐟ'),
                              (char)(21888 ^ 21934),
                              (char)('\ud9d8' ^ '\ud9af'),
                              (char)(6027 ^ 6114),
                              (char)(11675 ^ 11759),
                              (char)('꺹' ^ '껑'),
                              (char)(29950 ^ 29841),
                              (char)(19034 ^ 18991),
                              (char)(19048 ^ 18972),
                              (char)(10029 ^ 9984),
                              (char)('쌆' ^ '썥'),
                              (char)('퓋' ^ '풧'),
                              (char)('끧' ^ '뀆'),
                              (char)('쇃' ^ '솭')
                           }
                        )
                     )
                  );
                  switch (996572961) {
                     case 996572961:
                        return;
                     default:
                        throw null;
                  }
               case 586147160:
                  switch (var2.isClanOwner() ? -1657746634 : 555654861) {
                     case -1657746634:
                        _jvm_bridge_296(var1, _jvm_bridge_295(this.lang, _str_e2fd45(44, 128471716)));
                        _jvm_bridge_298(var1, _jvm_bridge_297(this.lang, _str_e2fd45(45, -101673931)));
                        switch (883976223) {
                           case 883976223:
                              return;
                           default:
                              throw null;
                        }
                     case 555654861:
                        Clan var3 = var2.getClan();
                        FunStore var10000 = Fun.I.store;
                        String var10001 = var3.getOwner();
                        Fun var10002 = Fun.I;
                        String var10003 = Fun.I.cfg.getString(_str_e2fd45(46, 1540913521));
                        Object[] var10004 = new Object[(110917378 ^ -110917376) + ((110917378 & -110917376) << 1)];
                        var10004[-72656077 + 72656077] = _str_e2fd45(47, 973147827);
                        var10004[(266564551 ^ -266564550) + ((266564551 & -266564550) << 1)] = var1.getName();
                        _jvm_bridge_300(var10000, var10001, _jvm_bridge_299(var10002, var10003, var10004));
                        var2.getClan().kickMember(var1.getName());
                        _jvm_bridge_302(
                           var2.getClan(), _jvm_bridge_301(this.lang, _str_e2fd45(48, -1672872362)).replace(_str_e2fd45(37, -399819850), var1.getName())
                        );
                        var2.setClan(null);
                        _jvm_bridge_303(this.glowUpdater, var1, var3);
                        _jvm_bridge_305(var1, _jvm_bridge_304(this.lang, _str_e2fd45(49, 2125619828)));
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1700157050:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_123(Player var1, ClanPlayer var2) {
      switch ((3398 * 3399 & 1) != 0 ? -450493690 : 1569475992) {
         case -450493690:
            throw null;
         case 1569475992:
            switch (!var2.hasClan() ? 236653160 : 1889600149) {
               case 236653160:
                  _jvm_bridge_307(
                     var1,
                     _jvm_bridge_306(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(29901 ^ 29870),
                              (char)('쟄' ^ '잫'),
                              (char)('뿓' ^ '뾾'),
                              (char)(10498 ^ 10607),
                              (char)('꒤' ^ '꓅'),
                              (char)(6424 ^ 6518),
                              (char)(21574 ^ 21538),
                              (char)('쌳' ^ '쌝'),
                              (char)('\ue0b6' ^ '\ue0d5'),
                              (char)('\ue6f7' ^ '\ue69b'),
                              (char)('胴' ^ '肕'),
                              (char)(11008 ^ 11118),
                              (char)('\ue761' ^ '\ue74f'),
                              (char)(23936 ^ 24044),
                              (char)('다' ^ '늁'),
                              (char)('슢' ^ '싃'),
                              (char)('쿣' ^ '쾕'),
                              (char)(12804 ^ 12897),
                              (char)('颤' ^ '颊'),
                              (char)('닊' ^ '늽'),
                              (char)('ꎰ' ^ 'ꏙ'),
                              (char)('먵' ^ '멁'),
                              (char)('覙' ^ '觱'),
                              (char)(27029 ^ 27130),
                              (char)('\udc65' ^ '\udc10'),
                              (char)(7907 ^ 7831),
                              (char)(31367 ^ 31402),
                              (char)(7163 ^ 7064),
                              (char)('間' ^ '闿'),
                              (char)('龰' ^ '鿑'),
                              (char)('\ue596' ^ '\ue5f8')
                           }
                        )
                     )
                  );
                  switch (188105487) {
                     case 188105487:
                        return;
                     default:
                        throw null;
                  }
               case 1889600149:
                  _jvm_bridge_309(
                     var1,
                     _jvm_bridge_308(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(6278 ^ 6373),
                              (char)('셨' ^ '섇'),
                              (char)(9771 ^ 9798),
                              (char)(15493 ^ 15592),
                              (char)(21006 ^ 21103),
                              (char)('꒴' ^ 'ꓚ'),
                              (char)('鸕' ^ '鹱'),
                              (char)('멾' ^ '멐'),
                              (char)('뫐' ^ '몳'),
                              (char)('쏤' ^ '쎈'),
                              (char)(25399 ^ 25430),
                              (char)('뢂' ^ '룬'),
                              (char)(31520 ^ 31502),
                              (char)('黵' ^ '麙'),
                              (char)('\ue6f1' ^ '\ue694'),
                              (char)(26966 ^ 26935),
                              (char)('궿' ^ '귉'),
                              (char)(22906 ^ 22815),
                              (char)('黸' ^ '黖'),
                              (char)('褷' ^ '襖'),
                              (char)(13800 ^ 13706),
                              (char)(22764 ^ 22659),
                              (char)(24875 ^ 24921),
                              (char)(12824 ^ 12908)
                           }
                        )
                     )
                  );
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_124(Player var1, ClanPlayer var2) {
      switch ((6712 * 6713 & 1) != 0 ? -1494363611 : 2115446657) {
         case -1494363611:
            throw null;
         case 2115446657:
            switch (!var2.hasClan() ? 1875630330 : -956132549) {
               case -956132549:
                  switch (!_jvm_bridge_312(this.config) ? 1167851194 : 1419328965) {
                     case 1167851194:
                        _jvm_bridge_314(var1, _jvm_bridge_313(this.lang, _str_e2fd45(51, -1289508371)));
                        switch (-71711361) {
                           case -71711361:
                              return;
                           default:
                              throw null;
                        }
                     case 1419328965:
                        _jvm_bridge_316(var1, _jvm_bridge_315(this.lang, _str_e2fd45(52, 359385374)));
                        Component var3 = _jvm_bridge_317(this.lang, _str_e2fd45(53, -145486086))
                           .append(
                              _jvm_bridge_318(this.lang, _str_e2fd45(54, 1771865981))
                                 .clickEvent(_jvm_bridge_319(Action.RUN_COMMAND, _str_e2fd45(55, -876300696)))
                           )
                           .append(_jvm_bridge_320(this.lang, _str_e2fd45(56, -1441960820)))
                           .append(
                              _jvm_bridge_321(this.lang, _str_e2fd45(57, 209079328))
                                 .clickEvent(_jvm_bridge_322(Action.RUN_COMMAND, _str_e2fd45(58, -289503278)))
                           )
                           .append(_jvm_bridge_323(this.lang, _str_e2fd45(59, 1088915564)));
                        _jvm_bridge_324(var1, var3);
                        return;
                     default:
                        throw null;
                  }
               case 1875630330:
                  _jvm_bridge_311(var1, _jvm_bridge_310(this.lang, _str_e2fd45(50, -788867978)));
                  switch (1115008769) {
                     case 1115008769:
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

   private void _native_api_125(Player var1, ClanPlayer var2, String[] var3) {
      switch ((2182 * 2183 & 1) != 0 ? 1503630239 : -1853427710) {
         case -1853427710:
            switch (var3.length != (-615305294 ^ -615305293) ? -1515406850 : 1375986830) {
               case -1515406850:
                  _jvm_bridge_326(
                     var1,
                     _jvm_bridge_325(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('텎' ^ '턭'),
                              (char)('\ud87b' ^ '\ud814'),
                              (char)(19378 ^ 19423),
                              (char)('틒' ^ '튿'),
                              (char)(32205 ^ 32172),
                              (char)(27594 ^ 27556),
                              (char)('\ue8f6' ^ '\ue892'),
                              (char)(14193 ^ 14175),
                              (char)(20481 ^ 20578),
                              (char)('閼' ^ '闐'),
                              (char)('쁨' ^ '쀉'),
                              (char)('\udd46' ^ '\udd28'),
                              (char)('ꮃ' ^ 'ꮭ'),
                              (char)('\uda43' ^ '\uda30'),
                              (char)(7748 ^ 7728),
                              (char)('\uda58' ^ '\uda37'),
                              (char)('꽺' ^ '꼈'),
                              (char)(9210 ^ 9115),
                              (char)('숍' ^ '쉪'),
                              (char)(23350 ^ 23379),
                              (char)('\ue6e3' ^ '\ue6cd'),
                              (char)('蒆' ^ '蓮'),
                              (char)(21107 ^ 21014),
                              (char)(17571 ^ 17615),
                              (char)('곩' ^ '겙')
                           }
                        )
                     )
                  );
                  switch (-1652869205) {
                     case -1652869205:
                        return;
                     default:
                        throw null;
                  }
               case 1375986830:
                  switch (!var2.hasClan() ? -870431594 : -856847879) {
                     case -870431594:
                        _jvm_bridge_328(
                           var1,
                           _jvm_bridge_327(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(5921 ^ 5954),
                                    (char)(20840 ^ 20743),
                                    (char)(18919 ^ 18826),
                                    (char)('혍' ^ '홠'),
                                    (char)('\ue7ff' ^ '\ue79e'),
                                    (char)('\uef32' ^ '\uef5c'),
                                    (char)('鼈' ^ '齬'),
                                    (char)(30704 ^ 30686),
                                    (char)('\udb53' ^ '\udb30'),
                                    (char)('걊' ^ '갦'),
                                    (char)('넒' ^ '녳'),
                                    (char)(20478 ^ 20368),
                                    (char)('\ud9f9' ^ '\ud9d7'),
                                    (char)('虆' ^ '蘵'),
                                    (char)('\ue61c' ^ '\ue668'),
                                    (char)('혆' ^ '황'),
                                    (char)('\ue102' ^ '\ue170'),
                                    (char)(29644 ^ 29613),
                                    (char)(27520 ^ 27623),
                                    (char)('조' ^ '정'),
                                    (char)('톕' ^ '톻'),
                                    (char)(17936 ^ 18023),
                                    (char)(4598 ^ 4511),
                                    (char)(6343 ^ 6323),
                                    (char)(26817 ^ 26793),
                                    (char)(23873 ^ 23854),
                                    (char)(10180 ^ 10161),
                                    (char)('\udae5' ^ '\uda91'),
                                    (char)('\ue3ba' ^ '\ue397'),
                                    (char)('쑳' ^ '쐐'),
                                    (char)('ꚺ' ^ 'ꛖ'),
                                    (char)(12613 ^ 12580),
                                    (char)('\ud98d' ^ '\ud9e3')
                                 }
                              )
                           )
                        );
                        switch (-1325357117) {
                           case -1325357117:
                              return;
                           default:
                              throw null;
                        }
                     case -856847879:
                        switch (!var2.hasPermission(ClanPermission.USE_INVENTORY) ? 1377136399 : 1094317420) {
                           case 1094317420:
                              switch (!_jvm_bridge_331(this.config) ? -1444768501 : 1894631948) {
                                 case -1444768501:
                                    _jvm_bridge_333(var1, _jvm_bridge_332(this.lang, _str_e2fd45(61, -2062016453)));
                                    switch (1923912436) {
                                       case 1923912436:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1894631948:
                                    var2.getClan().openStorage(var1);
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1377136399:
                              _jvm_bridge_330(var1, _jvm_bridge_329(this.lang, _str_e2fd45(60, 590311516)));
                              switch (1162019931) {
                                 case 1162019931:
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
         case 1503630239:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_126(Player var1, ClanPlayer var2, String[] var3) {
      switch ((4892 * 4893 & 1) != 0 ? 1999357299 : -1345748355) {
         case -1345748355:
            switch (var3.length < -160591551 + 160591553 ? -906856092 : 94813869) {
               case -906856092:
                  _jvm_bridge_336(var1, _jvm_bridge_335(this.lang, _str_e2fd45(62, 1732356153), _jvm_bridge_334(this)));
                  switch (-2093200107) {
                     case -2093200107:
                        return;
                     default:
                        throw null;
                  }
               case 94813869:
                  switch (var2.hasClan() ? 873986223 : 1741384853) {
                     case 873986223:
                        _jvm_bridge_338(var1, _jvm_bridge_337(this.lang, _str_e2fd45(63, -645286704)));
                        switch (82945308) {
                           case 82945308:
                              return;
                           default:
                              throw null;
                        }
                     case 1741384853:
                        switch (!this.economy.has(var1, (double)_jvm_bridge_339(this.config)) ? 376689966 : 1886359748) {
                           case 376689966:
                              _jvm_bridge_341(var1, _jvm_bridge_340(this.lang, _str_e2fd45(64, -1141751256)));
                              switch (-1500109779) {
                                 case -1500109779:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1886359748:
                              String var4 = _jvm_bridge_343(_jvm_bridge_342(var3[537261531 ^ 537261530]));
                              switch (var4.length() < _jvm_bridge_344(this.config) ? 483317911 : 720565546) {
                                 case 483317911:
                                    _jvm_bridge_347(
                                       var1,
                                       _jvm_bridge_345(this.lang, _str_e2fd45(33, 1393109027))
                                          .replace(_str_e2fd45(34, 896706382), var4)
                                          .replace(_str_e2fd45(35, -1749384637), String.valueOf(_jvm_bridge_346(this.config)))
                                    );
                                    switch (1232063806) {
                                       case 1232063806:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 720565546:
                                    switch (var4.length() > _jvm_bridge_348(this.config) ? 1099049684 : 625121847) {
                                       case 625121847:
                                          _jvm_bridge_352(this, var1, var2, var4);
                                          return;
                                       case 1099049684:
                                          _jvm_bridge_351(
                                             var1,
                                             _jvm_bridge_349(this.lang, _str_e2fd45(65, 440040196))
                                                .replace(_str_e2fd45(34, 896706382), var4)
                                                .replace(_str_e2fd45(66, -60587475), String.valueOf(_jvm_bridge_350(this.config)))
                                          );
                                          switch (497475718) {
                                             case 497475718:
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
               default:
                  throw null;
            }
         case 1999357299:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_127(Player var1, ClanPlayer var2, String var3) {
      switch ((1238 * 1239 & 1) != 0 ? -1271917781 : 2142846422) {
         case -1271917781:
            throw null;
         case 2142846422:
            String var4 = var1.getName();
            String var5 = var3.toLowerCase(Locale.ROOT);
            switch (!this.pendingCreations.containsKey(var4) ? -45674972 : -1245931692) {
               case -45674972:
                  switch (this.pendingCreations.containsValue(var5) ? -1698399777 : 1679160728) {
                     case -1698399777:
                        break;
                     case 1679160728:
                        this.pendingCreations.put(var4, var5);
                        Executor var6 = Bukkit.getScheduler().getMainThreadExecutor(this.plugin);
                        this.executor
                           .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_354(var3))
                           .whenCompleteAsync(_jvm_bridge_355(this, var1, var2, var4, var3, var6), var6);
                        return;
                     default:
                        throw null;
                  }
               case -1245931692:
                  _jvm_bridge_353(
                     var1,
                     new String(
                        new char[]{
                           (char)('跦' ^ '跀'),
                           (char)('\ue6cb' ^ '\ue6a8'),
                           (char)('뒎' ^ '낯'),
                           (char)(29353 ^ 30359),
                           (char)('\ud979' ^ '\udd4e'),
                           (char)('鍻' ^ '靏'),
                           (char)('굼' ^ 'ꥌ'),
                           (char)('鲟' ^ '颢'),
                           (char)(12153 ^ 11073),
                           (char)('\ue5a3' ^ '\ue196'),
                           (char)(9788 ^ 9756),
                           (char)(29632 ^ 30714),
                           (char)('끇' ^ '둼'),
                           (char)(31968 ^ 30928),
                           (char)('\ue1b8' ^ '\ue585'),
                           (char)(30957 ^ 31965),
                           (char)('쑊' ^ '쑪'),
                           (char)('찭' ^ '졮'),
                           (char)(24261 ^ 23283),
                           (char)(17823 ^ 16810),
                           (char)(11475 ^ 11507),
                           (char)('\uef38' ^ '\ueb0a'),
                           (char)('먔' ^ '빟'),
                           (char)(30491 ^ 29476),
                           (char)(8870 ^ 9880),
                           (char)('迓' ^ '诨'),
                           (char)(10735 ^ 11730),
                           (char)('\ue2f8' ^ '\ue6b7'),
                           (char)(7483 ^ 6414),
                           (char)('쭉' ^ '켋'),
                           (char)(25434 ^ 26395),
                           (char)(20721 ^ 21694),
                           (char)('쬰' ^ '쬞')
                        }
                     )
                  );
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_128(Player var1, Throwable var2) {
      switch ((1531 * 1532 & 1) != 0 ? 710965496 : -903439110) {
         case -903439110:
            switch (var2 != null ? 1928722511 : -1156773798) {
               case 1928722511:
                  Logger var10000 = this.plugin.getLogger();
                  Level var10001 = Level.SEVERE;
                  String var3 = var1.getName();
                  var10000.log(
                     var10001,
                     new String(
                           new char[]{
                              (char)(9391 ^ 8370),
                              (char)('迸' ^ '词'),
                              (char)('ꁮ' ^ 'ꁎ'),
                              (char)(16421 ^ 17510),
                              (char)('뫖' ^ '뻢'),
                              (char)('虯' ^ '艟'),
                              (char)('舾' ^ '蘅'),
                              (char)(19922 ^ 18924),
                              (char)('쏖' ^ '잗'),
                              (char)(8644 ^ 9608),
                              (char)('ꭔ' ^ 'ꭴ'),
                              (char)('\ueae2' ^ '\ueea3'),
                              (char)('郤' ^ '铚'),
                              (char)('\ud94e' ^ '\udd79'),
                              (char)('脈' ^ '蔼'),
                              (char)('뮘' ^ '뾨'),
                              (char)('궑' ^ '꧓'),
                              (char)(32490 ^ 31398),
                              (char)('\uec90' ^ '\uecb0'),
                              (char)(25992 ^ 25010),
                              (char)(14003 ^ 12936),
                              (char)(14126 ^ 13086),
                              (char)('띸' ^ '덅'),
                              (char)(8920 ^ 8952),
                              (char)(25869 ^ 24889),
                              (char)('ꆊ' ^ 'ꖱ'),
                              (char)(14266 ^ 13301),
                              (char)(19321 ^ 19289)
                           }
                        )
                        + var3,
                     var2
                  );
               case -1156773798:
                  switch (var1.isOnline() ? 628554098 : -1395930972) {
                     case 628554098:
                        _jvm_bridge_356(
                           var1,
                           new String(
                              new char[]{
                                 (char)('깰' ^ '깖'),
                                 (char)('녈' ^ '넫'),
                                 (char)(30429 ^ 29376),
                                 (char)(5027 ^ 6038),
                                 (char)(15514 ^ 15546),
                                 (char)('迌' ^ '讏'),
                                 (char)(31451 ^ 32495),
                                 (char)('ꪱ' ^ '꺁'),
                                 (char)(6375 ^ 7388),
                                 (char)(30390 ^ 29320),
                                 (char)(30289 ^ 29200),
                                 (char)('\ued9a' ^ '\ue9d6'),
                                 (char)(19935 ^ 19967),
                                 (char)('鄇' ^ '镆'),
                                 (char)('툷' ^ '혉'),
                                 (char)('퓄' ^ '탳'),
                                 (char)(26926 ^ 27930),
                                 (char)(12064 ^ 11024),
                                 (char)(22005 ^ 20919),
                                 (char)('虱' ^ '舽'),
                                 (char)('첐' ^ '첰'),
                                 (char)(9840 ^ 8778),
                                 (char)('횉' ^ '튲'),
                                 (char)('\ue27c' ^ '\ue64c'),
                                 (char)(15231 ^ 16194),
                                 (char)(16489 ^ 16455),
                                 (char)('ꮽ' ^ 'ꮝ'),
                                 (char)(21033 ^ 22070),
                                 (char)(30790 ^ 31864),
                                 (char)(13663 ^ 12640),
                                 (char)('蒙' ^ '胙'),
                                 (char)('꧄' ^ '귺'),
                                 (char)('\uedb1' ^ '\ue980'),
                                 (char)('떽' ^ '뇾'),
                                 (char)('裦' ^ '賟'),
                                 (char)(5932 ^ 4974),
                                 (char)(19767 ^ 18690),
                                 (char)('텦' ^ '텆'),
                                 (char)(9255 ^ 8294),
                                 (char)(24795 ^ 25830),
                                 (char)(31362 ^ 32444),
                                 (char)('鞇' ^ '鎵'),
                                 (char)('눪' ^ '똚'),
                                 (char)(13765 ^ 13803)
                              }
                           )
                        );
                     case -1395930972:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 710965496:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_129(Player var1, ClanPlayer var2, String[] var3) {
      switch ((8152 * 8153 & 1) != 0 ? 1224303661 : 267083028) {
         case 267083028:
            switch (var3.length != (35731740 ^ -35731739) + ((35731740 & -35731739) << 1) ? -2108183754 : -1631790247) {
               case -2108183754:
                  _jvm_bridge_358(var1, _jvm_bridge_357(this.lang, _str_e2fd45(67, 1588330181)));
                  switch (1460519417) {
                     case 1460519417:
                        return;
                     default:
                        throw null;
                  }
               case -1631790247:
                  switch (!var2.hasClan() ? 1437188791 : 1160996548) {
                     case 1160996548:
                        switch (!_jvm_bridge_361(this.config) ? -886833212 : -1101528418) {
                           case -1101528418:
                              _jvm_bridge_365(var1, _jvm_bridge_364(this.lang, _str_e2fd45(70, 1963286839)));
                              Component var4 = _jvm_bridge_366(this.lang, _str_e2fd45(71, -682760952))
                                 .append(
                                    _jvm_bridge_367(this.lang, _str_e2fd45(72, 1236684289))
                                       .clickEvent(_jvm_bridge_368(Action.RUN_COMMAND, _str_e2fd45(73, 738093626)))
                                 )
                                 .append(_jvm_bridge_369(this.lang, _str_e2fd45(74, -1977110939)))
                                 .append(
                                    _jvm_bridge_370(this.lang, _str_e2fd45(75, 1819241865))
                                       .clickEvent(_jvm_bridge_371(Action.RUN_COMMAND, _str_e2fd45(76, -833059065)))
                                 )
                                 .append(_jvm_bridge_372(this.lang, _str_e2fd45(77, -1602178855)));
                              _jvm_bridge_373(var1, var4);
                              return;
                           case -886833212:
                              _jvm_bridge_363(var1, _jvm_bridge_362(this.lang, _str_e2fd45(69, -1831016806)));
                              switch (-1036780221) {
                                 case -1036780221:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1437188791:
                        _jvm_bridge_360(var1, _jvm_bridge_359(this.lang, _str_e2fd45(68, 815018457)));
                        switch (-547494510) {
                           case -547494510:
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
         case 1224303661:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_130(Player var1, ClanPlayer var2, String[] var3) {
      switch ((5582 * 5583 & 1) != 0 ? -1290740783 : 96996761) {
         case -1290740783:
            throw null;
         case 96996761:
            switch (var3.length != (259365630 ^ -259365629) + ((259365630 & -259365629) << 1) ? -1816165965 : 2129022369) {
               case -1816165965:
                  _jvm_bridge_375(
                     var1,
                     _jvm_bridge_374(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('鴳' ^ '鵐'),
                              (char)(8837 ^ 8938),
                              (char)(7524 ^ 7433),
                              (char)('逡' ^ '遌'),
                              (char)(32740 ^ 32645),
                              (char)('Ꟃ' ^ 'Ɡ'),
                              (char)(28668 ^ 28568),
                              (char)('ꛙ' ^ '꛷'),
                              (char)(7893 ^ 7862),
                              (char)(29270 ^ 29242),
                              (char)(23040 ^ 23137),
                              (char)('\udf45' ^ '\udf2b'),
                              (char)('莊' ^ '莤'),
                              (char)('\ue8d1' ^ '\ue8bc'),
                              (char)('薔' ^ '藱'),
                              (char)(7776 ^ 7694),
                              (char)('\ude47' ^ '\ude32'),
                              (char)(30942 ^ 30960),
                              (char)('뒹' ^ '듑'),
                              (char)(13830 ^ 13923),
                              (char)('뗌' ^ '떠'),
                              (char)(5212 ^ 5164)
                           }
                        )
                     )
                  );
                  switch (-45216718) {
                     case -45216718:
                        return;
                     default:
                        throw null;
                  }
               case 2129022369:
                  switch (!var2.hasClan() ? 1645517682 : 1086711074) {
                     case 1086711074:
                        _jvm_bridge_378(this.clanMenuManager, var2.getClan(), (((207894564 ^ -207894564) + ((207894564 & -207894564) << 1)) != 0)).open(var1);
                        return;
                     case 1645517682:
                        _jvm_bridge_377(
                           var1,
                           _jvm_bridge_376(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)('芾' ^ '苝'),
                                    (char)(17980 ^ 18003),
                                    (char)('\ua82f' ^ 'ꡂ'),
                                    (char)(17888 ^ 17805),
                                    (char)('\ue6c9' ^ '\ue6a8'),
                                    (char)('쭜' ^ '쬲'),
                                    (char)('덹' ^ '댝'),
                                    (char)(31381 ^ 31419),
                                    (char)('\uea55' ^ '\uea36'),
                                    (char)(18580 ^ 18680),
                                    (char)(15694 ^ 15663),
                                    (char)('썯' ^ '쌁'),
                                    (char)('\ue057' ^ '\ue079'),
                                    (char)('\udfc7' ^ '\udfaa'),
                                    (char)(17497 ^ 17468),
                                    (char)('\uddc1' ^ '\uddaf'),
                                    (char)('Ꞝ' ^ '\ua7e9'),
                                    (char)('풘' ^ '풶'),
                                    (char)('Ꚍ' ^ '\ua6fb'),
                                    (char)('諅' ^ '説'),
                                    (char)('鄍' ^ '酹'),
                                    (char)('ꕖ' ^ 'ꔾ'),
                                    (char)('쁆' ^ '쀩'),
                                    (char)(6515 ^ 6406),
                                    (char)(4772 ^ 4816),
                                    (char)(28264 ^ 28229),
                                    (char)(10701 ^ 10670),
                                    (char)(9660 ^ 9680),
                                    (char)(15824 ^ 15793),
                                    (char)('\ud857' ^ '\ud839')
                                 }
                              )
                           )
                        );
                        switch (-831898884) {
                           case -831898884:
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
   }

   private void _native_api_131(Player var1, ClanPlayer var2, String[] var3) {
      switch ((1148 * 1149 & 1) != 0 ? -2025485003 : 1666365464) {
         case -2025485003:
            throw null;
         case 1666365464:
            switch (var3.length != (1411136642 ^ 1411136640) ? -61266820 : -1458742960) {
               case -1458742960:
                  switch (!var2.hasClan() ? 1096661382 : -2073755053) {
                     case -2073755053:
                        switch (!var2.hasPermission(ClanPermission.ADD_HOME_POINT) ? -1496624914 : 1014525378) {
                           case -1496624914:
                              _jvm_bridge_384(var1, _jvm_bridge_383(this.lang, _str_e2fd45(80, 1199213411)));
                              switch (2030122343) {
                                 case 2030122343:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1014525378:
                              switch (!_jvm_bridge_385(this.config) ? 1486573157 : 1504517594) {
                                 case 1486573157:
                                    _jvm_bridge_387(var1, _jvm_bridge_386(this.lang, _str_e2fd45(81, 966987135)));
                                    switch (-1577089807) {
                                       case -1577089807:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1504517594:
                                    Location var4 = var1.getLocation();
                                    LocalPlayer var5 = _jvm_bridge_389(_jvm_bridge_388(), var1);
                                    Set var6 = _jvm_bridge_395(
                                          _jvm_bridge_393(_jvm_bridge_391(_jvm_bridge_390()).getRegionContainer(), _jvm_bridge_392(var1.getWorld())),
                                          _jvm_bridge_394(var4.getX(), var4.getY(), var4.getZ())
                                       )
                                       .getRegions();
                                    switch (var6.size() > 0 ? -886799163 : -281466822) {
                                       case -886799163:
                                          ProtectedRegion var7 = (ProtectedRegion)var6.stream().filter(_jvm_bridge_396(var5)).findAny().orElse(null);
                                          switch (var7 == null ? -1602583941 : 1906489618) {
                                             case -1602583941:
                                                _jvm_bridge_398(var1, _jvm_bridge_397(this.lang, _str_e2fd45(82, -1679032256)));
                                                return;
                                             case 1906489618:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case -281466822:
                                          Clan var9 = var2.getClan();
                                          Location var8 = var9.getHome(var3[(217717754 ^ -217717753) + ((217717754 & -217717753) << 1)]);

                                          switch (switch (var8 == null ? 1537200831 : 1738893950) {
                                                   case 1537200831 -> {
                                                      yield var9.getAvailableClanHomeNames().size();
                                                      switch (-1764221721) {
                                                         case -1764221721:
                                                         default:
                                                            throw null;
                                                      }
                                                   }
                                                   case 1738893950 -> var9.getAvailableClanHomeNames().size()
                                                   - ((129586974 ^ -129586973) + ((129586974 & -129586973) << 1));
                                                   default -> throw null;
                                                }
                                                >= _jvm_bridge_399(var9.getSetting())
                                             ? -862662852
                                             : 1047188028) {
                                             case -862662852:
                                                _jvm_bridge_401(var1, _jvm_bridge_400(this.lang, _str_e2fd45(83, 2111089365)));
                                                switch (1984106994) {
                                                   case 1984106994:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case 1047188028:
                                                var9.addHome(var3[-15533389 + 15533390], var1.getLocation());
                                                _jvm_bridge_403(
                                                   var9,
                                                   _jvm_bridge_402(this.lang, _str_e2fd45(84, -602067592))
                                                      .replace(_str_e2fd45(85, -1102721101), var3[48818283 ^ 48818282])
                                                );
                                                switch (var8 != null ? 1216215074 : 1275799215) {
                                                   case 1216215074:
                                                      _jvm_bridge_405(
                                                         var9,
                                                         _jvm_bridge_404(this.lang, _str_e2fd45(86, 277757073))
                                                            .replace(_str_e2fd45(87, -218744662), String.valueOf(var8.getBlockX()))
                                                            .replace(_str_e2fd45(88, 1430170945), String.valueOf(var8.getBlockY()))
                                                            .replace(_str_e2fd45(89, 929527902), String.valueOf(var8.getBlockZ()))
                                                      );
                                                      return;
                                                   case 1275799215:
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
                     case 1096661382:
                        _jvm_bridge_382(var1, _jvm_bridge_381(this.lang, _str_e2fd45(79, -449715902)));
                        switch (-472445662) {
                           case -472445662:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -61266820:
                  _jvm_bridge_380(var1, _jvm_bridge_379(this.lang, _str_e2fd45(78, 46701467)));
                  switch (-610102211) {
                     case -610102211:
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

   private void _native_api_132(Player var1, ClanPlayer var2, String[] var3) {
      switch ((2449 * 2450 & 1) != 0 ? -1113819856 : -1842578158) {
         case -1842578158:
            switch (var3.length != (1330303194 ^ 1330303192) ? -191898732 : 1920438458) {
               case -191898732:
                  _jvm_bridge_407(
                     var1,
                     _jvm_bridge_406(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(16977 ^ 16946),
                              (char)('\ue555' ^ '\ue53a'),
                              (char)('ꎲ' ^ 'ꏟ'),
                              (char)(31806 ^ 31827),
                              (char)(11082 ^ 11051),
                              (char)('넑' ^ '녿'),
                              (char)('袽' ^ '裙'),
                              (char)(24129 ^ 24175),
                              (char)(26594 ^ 26497),
                              (char)(25887 ^ 25971),
                              (char)(20154 ^ 20187),
                              (char)(29585 ^ 29695),
                              (char)('\uee39' ^ '\uee17'),
                              (char)(10201 ^ 10173),
                              (char)(20121 ^ 20220),
                              (char)(24283 ^ 24247),
                              (char)('饕' ^ '饸'),
                              (char)(15796 ^ 15836),
                              (char)('ꂕ' ^ 'ꃺ'),
                              (char)(32164 ^ 32201),
                              (char)(10241 ^ 10340),
                              (char)(20075 ^ 20037),
                              (char)(21012 ^ 21116),
                              (char)(27118 ^ 27019),
                              (char)('썋' ^ '쌧'),
                              (char)(30652 ^ 30668)
                           }
                        )
                     )
                  );
                  switch (-1733796185) {
                     case -1733796185:
                        return;
                     default:
                        throw null;
                  }
               case 1920438458:
                  switch (!var2.hasClan() ? -248298392 : -1826407131) {
                     case -1826407131:
                        switch (!var2.hasPermission(ClanPermission.REMOVE_HOME_POINT) ? -743076496 : 1435495368) {
                           case -743076496:
                              _jvm_bridge_411(var1, _jvm_bridge_410(this.lang, _str_e2fd45(91, 194502167)));
                              switch (-1517299278) {
                                 case -1517299278:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1435495368:
                              switch (!_jvm_bridge_412(this.config) ? 1869249149 : -1967472655) {
                                 case -1967472655:
                                    Clan var4 = var2.getClan();
                                    switch (!var4.getAvailableClanHomeNames().contains(var3[-76009849 ^ -76009850]) ? -796002866 : 1133484924) {
                                       case -796002866:
                                          _jvm_bridge_416(
                                             var1,
                                             _jvm_bridge_415(this.lang, _str_e2fd45(93, 1275686859))
                                                .replace(_str_e2fd45(85, -1102721101), var3[-1395375412 ^ -1395375411])
                                          );
                                          switch (-1230545562) {
                                             case -1230545562:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 1133484924:
                                          var4.delHome(var3[-322802728 ^ -322802727]);
                                          _jvm_bridge_418(
                                             var1,
                                             _jvm_bridge_417(this.lang, _str_e2fd45(94, 779229869))
                                                .replace(_str_e2fd45(85, -1102721101), var3[-569553966 ^ -569553965])
                                          );
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1869249149:
                                    _jvm_bridge_414(var1, _jvm_bridge_413(this.lang, _str_e2fd45(92, -306130976)));
                                    switch (1911227538) {
                                       case 1911227538:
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
                     case -248298392:
                        _jvm_bridge_409(var1, _jvm_bridge_408(this.lang, _str_e2fd45(90, -1448060947)));
                        switch (-437050820) {
                           case -437050820:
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
         case -1113819856:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_133(Player var1, ClanPlayer var2, String[] var3) {
      switch ((4067 * 4068 & 1) != 0 ? -686310323 : -959647208) {
         case -959647208:
            switch (var3.length != (182684104 ^ -182684102) + ((182684104 & -182684102) << 1) ? 996019458 : 1755588672) {
               case 996019458:
                  _jvm_bridge_420(var1, _jvm_bridge_419(this.lang, _str_e2fd45(95, -2135252073)));
                  switch (-31032705) {
                     case -31032705:
                        return;
                     default:
                        throw null;
                  }
               case 1755588672:
                  switch (!var2.hasClan() ? 842670901 : 1467445220) {
                     case 842670901:
                        _jvm_bridge_422(var1, _jvm_bridge_421(this.lang, _str_e2fd45(96, 1659017209)));
                        switch (1735424946) {
                           case 1735424946:
                              return;
                           default:
                              throw null;
                        }
                     case 1467445220:
                        switch (!var2.getClan().hasHome(var3[-1940851770 ^ -1940851769]) ? 700236139 : 284810880) {
                           case 284810880:
                              switch (!var2.getAvailableClanHomes().contains(var3[(242365549 ^ -242365548) + ((242365549 & -242365548) << 1)])
                                 ? 1800850206
                                 : 979080879) {
                                 case 979080879:
                                    switch (!_jvm_bridge_427(this.config) ? -360868252 : -1196016872) {
                                       case -1196016872:
                                          Location var4 = var2.getClan().getHome(var3[2013286096 ^ 2013286097]);
                                          var1.teleport(var4);
                                          _jvm_bridge_431(
                                             var1,
                                             _jvm_bridge_430(this.lang, _str_e2fd45(100, -75210534))
                                                .replace(_str_e2fd45(85, -1102721101), var3[772711823 ^ 772711822])
                                          );
                                          return;
                                       case -360868252:
                                          _jvm_bridge_429(var1, _jvm_bridge_428(this.lang, _str_e2fd45(99, 425469977)));
                                          switch (667538700) {
                                             case 667538700:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 1800850206:
                                    _jvm_bridge_426(
                                       var1,
                                       _jvm_bridge_425(this.lang, _str_e2fd45(98, -1491878529))
                                          .replace(_str_e2fd45(85, -1102721101), var3[(92786700 ^ -92786699) + ((92786700 & -92786699) << 1)])
                                    );
                                    switch (180382839) {
                                       case 180382839:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 700236139:
                              _jvm_bridge_424(
                                 var1,
                                 _jvm_bridge_423(this.lang, _str_e2fd45(97, -987024526))
                                    .replace(_str_e2fd45(85, -1102721101), var3[(119253668 ^ -119253667) + ((119253668 & -119253667) << 1)])
                              );
                              switch (1881068821) {
                                 case 1881068821:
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
         case -686310323:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_134(Player var1, ClanPlayer var2, String[] var3) {
      switch ((2639 * 2640 & 1) != 0 ? 927019150 : -499665614) {
         case -499665614:
            switch (var3.length != (-508581220 ^ -508581219) ? 87659084 : -2141065753) {
               case -2141065753:
                  switch (!var2.hasClan() ? 1118019355 : 1407400813) {
                     case 1118019355:
                        _jvm_bridge_435(
                           var1,
                           _jvm_bridge_434(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(19732 ^ 19831),
                                    (char)(4640 ^ 4687),
                                    (char)('\udb92' ^ '\udbff'),
                                    (char)(27373 ^ 27264),
                                    (char)(29722 ^ 29819),
                                    (char)('補' ^ '袲'),
                                    (char)(16534 ^ 16626),
                                    (char)(21935 ^ 21889),
                                    (char)(30726 ^ 30821),
                                    (char)('臣' ^ '膏'),
                                    (char)('證' ^ '謨'),
                                    (char)(24251 ^ 24277),
                                    (char)('\udabe' ^ '\uda90'),
                                    (char)('\ude90' ^ '\udefd'),
                                    (char)('쵿' ^ '촐'),
                                    (char)('뼻' ^ '뽕'),
                                    (char)('뢶' ^ '룓'),
                                    (char)('묒' ^ '뭫'),
                                    (char)(16304 ^ 16286),
                                    (char)(18184 ^ 18303),
                                    (char)('ꯐ' ^ 'ꮹ'),
                                    (char)(10688 ^ 10676),
                                    (char)('鈜' ^ '鉴'),
                                    (char)('贒' ^ '赽'),
                                    (char)('\ue7f1' ^ '\ue784'),
                                    (char)('蠟' ^ '衫'),
                                    (char)(7241 ^ 7268),
                                    (char)('鹿' ^ '鸜'),
                                    (char)(10672 ^ 10716),
                                    (char)(8745 ^ 8776),
                                    (char)(30681 ^ 30647)
                                 }
                              )
                           )
                        );
                        switch (-2122236599) {
                           case -2122236599:
                              return;
                           default:
                              throw null;
                        }
                     case 1407400813:
                        switch (!var2.hasPermission(ClanPermission.CHECK_BALANCE) ? 1364464237 : 320915772) {
                           case 320915772:
                              _jvm_bridge_439(
                                 var1,
                                 _jvm_bridge_438(this.lang, _str_e2fd45(102, 1010231590))
                                    .replace(_str_e2fd45(103, -1635835439), this.decimalFormat.format(var2.getClan().getBalance()))
                              );
                              String var4 = _jvm_bridge_440(this.lang, _str_e2fd45(104, 1890038093));
                              switch (var4 != null ? 801942472 : 2038406061) {
                                 case 801942472:
                                    switch (!var4.isEmpty() ? -100378835 : -264501746) {
                                       case -264501746:
                                          return;
                                       case -100378835:
                                          _jvm_bridge_442(
                                             var1,
                                             var4.replace(_str_e2fd45(105, -756006883), this.decimalFormat.format(_jvm_bridge_441(var2.getClan().getSetting())))
                                          );
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 2038406061:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1364464237:
                              _jvm_bridge_437(var1, _jvm_bridge_436(this.lang, _str_e2fd45(101, 1573688988)));
                              switch (729059999) {
                                 case 729059999:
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
               case 87659084:
                  _jvm_bridge_433(
                     var1,
                     _jvm_bridge_432(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('쟬' ^ '잏'),
                              (char)(18006 ^ 17977),
                              (char)(21415 ^ 21450),
                              (char)(22139 ^ 22038),
                              (char)('莨' ^ '菉'),
                              (char)(4759 ^ 4857),
                              (char)(7907 ^ 7815),
                              (char)('麟' ^ '麱'),
                              (char)(14355 ^ 14448),
                              (char)('짹' ^ '즕'),
                              (char)(16049 ^ 16080),
                              (char)('뉮' ^ '눀'),
                              (char)('詼' ^ '詒'),
                              (char)(5272 ^ 5365),
                              (char)(17265 ^ 17182),
                              (char)(27353 ^ 27319),
                              (char)(6600 ^ 6573),
                              (char)(6717 ^ 6724),
                              (char)('잲' ^ '잜'),
                              (char)('\ue1f7' ^ '\ue19f'),
                              (char)('軈' ^ '躭'),
                              (char)(26873 ^ 26773),
                              (char)(10359 ^ 10247)
                           }
                        )
                     )
                  );
                  switch (1789952408) {
                     case 1789952408:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 927019150:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_135(Player var1, ClanPlayer var2, String[] var3) {
      switch ((7171 * 7172 & 1) != 0 ? 1183586904 : -1470784773) {
         case -1470784773:
            switch (var3.length < -96941988 + 96941990 ? 736172140 : -1617340774) {
               case -1617340774:
                  switch (!var2.hasClan() ? -52872502 : -1676353981) {
                     case -1676353981:
                        switch (!var2.hasPermission(ClanPermission.DEPOSIT_MONEY) ? -225849046 : -536066885) {
                           case -536066885:
                              switch (!_jvm_bridge_449(this.config) ? 602998988 : -2099248945) {
                                 case -2099248945:
                                    switch (!_jvm_bridge_452(var3[(210757275 ^ -210757274) + ((210757275 & -210757274) << 1)]) ? -1494323408 : 526083980) {
                                       case -1494323408:
                                          _jvm_bridge_454(
                                             var1,
                                             _jvm_bridge_453(this.lang, _str_e2fd45(110, -839262163))
                                                .replace(_str_e2fd45(111, -1406977302), var3[-243554558 + 243554559])
                                          );
                                          switch (1792616187) {
                                             case 1792616187:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 526083980:
                                          long var4 = Long.valueOf(var3[(38541978 ^ -38541977) + ((38541978 & -38541977) << 1)]);
                                          switch (var4 < 1L ? -1986779196 : -184158046) {
                                             case -1986779196:
                                                _jvm_bridge_456(
                                                   var1,
                                                   _jvm_bridge_455(this.lang, _str_e2fd45(112, 241898501))
                                                      .replace(_str_e2fd45(111, -1406977302), var3[-125122819 + 125122820])
                                                );
                                                switch (292617775) {
                                                   case 292617775:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case -184158046:
                                                switch (!this.economy.has(var1, (double)var4) ? 1133234295 : -1498435669) {
                                                   case -1498435669:
                                                      switch (var2.getClan().getBalance() + var4 > var2.getClan().getBalanceLimit() ? -991783796 : -1763024904) {
                                                         case -1763024904:
                                                            this.economy.withdrawPlayer(var1, (double)var4);
                                                            var2.getClan().invest(var4);
                                                            _jvm_bridge_464(Fun.I.store, var1.getName()).invested += var4;
                                                            _jvm_bridge_465(Fun.I.store, var1.getName());
                                                            _jvm_bridge_467(
                                                               var2.getClan(),
                                                               _jvm_bridge_466(this.lang, _str_e2fd45(116, -2029156920))
                                                                  .replace(_str_e2fd45(37, -399819850), var1.getName())
                                                                  .replace(_str_e2fd45(111, -1406977302), this.decimalFormat.format(var4))
                                                            );
                                                            _jvm_bridge_469(
                                                               var2.getClan(),
                                                               _jvm_bridge_468(this.lang, _str_e2fd45(117, 2037760761))
                                                                  .replace(
                                                                     _str_e2fd45(103, -1635835439), this.decimalFormat.format(var2.getClan().getBalance())
                                                                  )
                                                            );
                                                            return;
                                                         case -991783796:
                                                            _jvm_bridge_460(
                                                               var1,
                                                               _jvm_bridge_459(this.lang, _str_e2fd45(114, 1117504692))
                                                                  .replace(_str_e2fd45(111, -1406977302), this.decimalFormat.format(var4))
                                                            );
                                                            _jvm_bridge_463(
                                                               var1,
                                                               _jvm_bridge_461(this.lang, _str_e2fd45(115, 616901221))
                                                                  .replace(
                                                                     _str_e2fd45(105, -756006883),
                                                                     this.decimalFormat.format(_jvm_bridge_462(var2.getClan().getSetting()))
                                                                  )
                                                            );
                                                            switch (1213712763) {
                                                               case 1213712763:
                                                                  return;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1133234295:
                                                      _jvm_bridge_458(
                                                         var1,
                                                         _jvm_bridge_457(this.lang, _str_e2fd45(113, -531369060))
                                                            .replace(_str_e2fd45(111, -1406977302), var3[1569872906 ^ 1569872907])
                                                      );
                                                      switch (873911337) {
                                                         case 873911337:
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
                                 case 602998988:
                                    _jvm_bridge_451(var1, _jvm_bridge_450(this.lang, _str_e2fd45(109, 1806844058)));
                                    switch (-691195210) {
                                       case -691195210:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -225849046:
                              _jvm_bridge_448(var1, _jvm_bridge_447(this.lang, _str_e2fd45(108, -1991669046)));
                              switch (-1790620241) {
                                 case -1790620241:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -52872502:
                        _jvm_bridge_446(var1, _jvm_bridge_445(this.lang, _str_e2fd45(107, 385963026)));
                        switch (-277897410) {
                           case -277897410:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 736172140:
                  _jvm_bridge_444(var1, _jvm_bridge_443(this.lang, _str_e2fd45(106, -1260896430)));
                  switch (741722212) {
                     case 741722212:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1183586904:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_136(Player var1, ClanPlayer var2, String[] var3) {
      switch ((6634 * 6635 & 1) != 0 ? 2005981619 : 847006094) {
         case 847006094:
            switch (var3.length < -115706262 + 115706264 ? 1623323144 : 1419453789) {
               case 1419453789:
                  switch (!var2.hasClan() ? 1370016223 : 925842804) {
                     case 925842804:
                        switch (!var2.hasPermission(ClanPermission.WITHDRAW_MONEY) ? -248322651 : -308985360) {
                           case -308985360:
                              switch (!_jvm_bridge_476(this.config) ? 1292568469 : -78312515) {
                                 case -78312515:
                                    switch (!_jvm_bridge_479(var3[-88146749 + 88146750]) ? -1433507032 : -228803497) {
                                       case -1433507032:
                                          _jvm_bridge_481(
                                             var1,
                                             _jvm_bridge_480(this.lang, _str_e2fd45(122, 1348455556))
                                                .replace(_str_e2fd45(123, 847891975), var3[-40175006 + 40175007])
                                          );
                                          switch (-1713976667) {
                                             case -1713976667:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case -228803497:
                                          long var4 = Long.valueOf(var3[(57151314 ^ -57151313) + ((57151314 & -57151313) << 1)]);
                                          switch (var4 < 1L ? -122832481 : -1862974952) {
                                             case -1862974952:
                                                switch (var2.getClan().getBalance() < var4 ? -1753428054 : -1396821787) {
                                                   case -1753428054:
                                                      _jvm_bridge_485(
                                                         var1,
                                                         _jvm_bridge_484(this.lang, _str_e2fd45(125, 2000337211))
                                                            .replace(
                                                               _str_e2fd45(123, 847891975), var3[(160590619 ^ -160590618) + ((160590619 & -160590618) << 1)]
                                                            )
                                                      );
                                                      switch (-1322810089) {
                                                         case -1322810089:
                                                            return;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -1396821787:
                                                      this.economy.depositPlayer(var1, (double)var4);
                                                      var2.getClan().withdraw(var4);
                                                      _jvm_bridge_486(Fun.I.store, var1.getName()).withdrawn += var4;
                                                      _jvm_bridge_487(Fun.I.store, var1.getName());
                                                      _jvm_bridge_489(
                                                         var2.getClan(),
                                                         _jvm_bridge_488(this.lang, _str_e2fd45(126, -379375034))
                                                            .replace(_str_e2fd45(37, -399819850), var1.getName())
                                                            .replace(_str_e2fd45(123, 847891975), this.decimalFormat.format(var4))
                                                      );
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case -122832481:
                                                _jvm_bridge_483(
                                                   var1,
                                                   _jvm_bridge_482(this.lang, _str_e2fd45(124, -1796099485))
                                                      .replace(_str_e2fd45(123, 847891975), var3[(216546645 ^ -216546644) + ((216546645 & -216546644) << 1)])
                                                );
                                                switch (315989041) {
                                                   case 315989041:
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
                                 case 1292568469:
                                    _jvm_bridge_478(var1, _jvm_bridge_477(this.lang, _str_e2fd45(121, -31996488)));
                                    switch (-444635684) {
                                       case -444635684:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -248322651:
                              _jvm_bridge_475(var1, _jvm_bridge_474(this.lang, _str_e2fd45(120, 472826333)));
                              switch (705607200) {
                                 case 705607200:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1370016223:
                        _jvm_bridge_473(var1, _jvm_bridge_472(this.lang, _str_e2fd45(119, -1108957122)));
                        switch (1650181001) {
                           case 1650181001:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1623323144:
                  _jvm_bridge_471(var1, _jvm_bridge_470(this.lang, _str_e2fd45(118, -608315336)));
                  switch (-89018464) {
                     case -89018464:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 2005981619:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_137(Player var1, ClanPlayer var2, String[] var3) {
      switch ((1143 * 1144 & 1) != 0 ? -885283375 : 964746184) {
         case -885283375:
            throw null;
         case 964746184:
            switch (var3.length != -176990025 + 176990026 ? -1613870144 : 1810503756) {
               case -1613870144:
                  _jvm_bridge_491(
                     var1,
                     _jvm_bridge_490(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(30838 ^ 30741),
                              (char)('둆' ^ '됩'),
                              (char)(11911 ^ 12010),
                              (char)(11990 ^ 11963),
                              (char)('쯉' ^ '쮨'),
                              (char)(24419 ^ 24333),
                              (char)('鞾' ^ '韚'),
                              (char)(21444 ^ 21482),
                              (char)(12409 ^ 12314),
                              (char)('馯' ^ '駃'),
                              (char)(19647 ^ 19678),
                              (char)('ꔾ' ^ 'ꕐ'),
                              (char)('\uebe0' ^ '\uebce'),
                              (char)('蹊' ^ '踺'),
                              (char)('\udcac' ^ '\udcda'),
                              (char)(24863 ^ 24943),
                              (char)(10589 ^ 10611),
                              (char)(21882 ^ 21778),
                              (char)('\udee9' ^ '\ude8c'),
                              (char)('\udf48' ^ '\udf24'),
                              (char)(25588 ^ 25476)
                           }
                        )
                     )
                  );
                  switch (2005883438) {
                     case 2005883438:
                        return;
                     default:
                        throw null;
                  }
               case 1810503756:
                  switch (!var2.hasClan() ? -1758456476 : -590650790) {
                     case -1758456476:
                        _jvm_bridge_493(
                           var1,
                           _jvm_bridge_492(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)('軿' ^ '躜'),
                                    (char)('镅' ^ '锪'),
                                    (char)('趁' ^ '跬'),
                                    (char)(4794 ^ 4823),
                                    (char)('\uef31' ^ '\uef50'),
                                    (char)('쓨' ^ '쒆'),
                                    (char)(9255 ^ 9283),
                                    (char)('놸' ^ '놖'),
                                    (char)(5309 ^ 5342),
                                    (char)(17482 ^ 17446),
                                    (char)('蹬' ^ '踍'),
                                    (char)(7082 ^ 7108),
                                    (char)(19286 ^ 19320),
                                    (char)(8120 ^ 8136),
                                    (char)(13786 ^ 13740),
                                    (char)(21629 ^ 21517),
                                    (char)('駃' ^ '駭'),
                                    (char)('둹' ^ '됎'),
                                    (char)(7800 ^ 7697),
                                    (char)(26403 ^ 26455),
                                    (char)('뱩' ^ '밁'),
                                    (char)('頉' ^ '顦'),
                                    (char)(6192 ^ 6213),
                                    (char)('퀤' ^ '큐'),
                                    (char)(28664 ^ 28629),
                                    (char)('낃' ^ '냠'),
                                    (char)('鵟' ^ '鴳'),
                                    (char)(17979 ^ 18010),
                                    (char)(19514 ^ 19540)
                                 }
                              )
                           )
                        );
                        switch (-782027731) {
                           case -782027731:
                              return;
                           default:
                              throw null;
                        }
                     case -590650790:
                        switch (!_jvm_bridge_494(this.config) ? -1189007909 : -363305097) {
                           case -1189007909:
                              _jvm_bridge_496(var1, _jvm_bridge_495(this.lang, _str_e2fd45(127, 1269506420)));
                              switch (-824359675) {
                                 case -824359675:
                                    return;
                                 default:
                                    throw null;
                              }
                           case -363305097:
                              switch (!var2.hasPermission(ClanPermission.TOGGLE_PVP_MODE) ? -1613072581 : 2008041903) {
                                 case -1613072581:
                                    _jvm_bridge_498(var1, _jvm_bridge_497(this.lang, _str_e2fd45(128, 764692373)));
                                    switch (625776717) {
                                       case 625776717:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 2008041903:
                                    label114: {
                                       Clan var10000;

                                       var10000 = var2.getClan();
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
         default:
            throw null;
      }
   }

   private void _native_api_138(Player var1, ClanPlayer var2, String[] var3) {
      switch ((2878 * 2879 & 1) != 0 ? 1290643852 : -732130004) {
         case -732130004:
            switch (var3.length != -187407580 + 187407582 ? -1692138251 : -1358865158) {
               case -1692138251:
                  _jvm_bridge_504(var1, _jvm_bridge_503(this.lang, _str_e2fd45(130, 1845785860)));
                  switch (-2053547668) {
                     case -2053547668:
                        return;
                     default:
                        throw null;
                  }
               case -1358865158:
                  switch (!var2.hasClan() ? -1859588825 : 547857569) {
                     case -1859588825:
                        _jvm_bridge_506(var1, _jvm_bridge_505(this.lang, _str_e2fd45(131, -1068660349)));
                        switch (977794041) {
                           case 977794041:
                              return;
                           default:
                              throw null;
                        }
                     case 547857569:
                        switch (!var2.hasPermission(ClanPermission.CHANGE_CLAN_NAME) ? 184607019 : -179229502) {
                           case -179229502:
                              switch (!_jvm_bridge_509(this.config) ? 521407192 : -1604093265) {
                                 case -1604093265:
                                    String var4 = _jvm_bridge_512(var3[(249601570 ^ -249601569) + ((249601570 & -249601569) << 1)]);
                                    String var5 = _jvm_bridge_513(var4);
                                    switch (var5.length() < _jvm_bridge_514(this.config) ? 1690918571 : 750964997) {
                                       case 750964997:
                                          switch (var5.length() > _jvm_bridge_518(var2.getClan().getSetting()) ? -242183849 : -15929028) {
                                             case -242183849:
                                                _jvm_bridge_521(
                                                   var1,
                                                   _jvm_bridge_519(this.lang, _str_e2fd45(134, -416874001))
                                                      .replace(_str_e2fd45(135, 1500476447), String.valueOf(_jvm_bridge_520(var2.getClan().getSetting())))
                                                );
                                                switch (-1710503242) {
                                                   case -1710503242:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case -15929028:
                                                switch (var5.length() > _jvm_bridge_522(this.config) ? 1148534581 : 2043387717) {
                                                   case 1148534581:
                                                      _jvm_bridge_525(
                                                         var1,
                                                         _jvm_bridge_523(this.lang, _str_e2fd45(65, 440040196))
                                                            .replace(_str_e2fd45(34, 896706382), var5)
                                                            .replace(_str_e2fd45(66, -60587475), String.valueOf(_jvm_bridge_524(this.config)))
                                                      );
                                                      switch (1995778524) {
                                                         case 1995778524:
                                                            return;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 2043387717:
                                                      switch (!var2.getClan().getAvailableColors().contains(_str_e2fd45(136, 995614596))
                                                         ? -563915684
                                                         : 1502359264) {
                                                         case -563915684:
                                                            Set var6 = _jvm_bridge_526(this, var4);
                                                            String var7 = var2.getClan()
                                                               .getAvailableColors()
                                                               .stream()
                                                               .<CharSequence>map(_jvm_bridge_527())
                                                               .collect(Collectors.joining(""));
                                                            Set var8 = _jvm_bridge_528(this, var7);
                                                            var6.removeAll(var8);
                                                            switch (var6.size() > 0 ? 1905160856 : 1389961963) {
                                                               case 1389961963:
                                                                  break;
                                                               case 1905160856:
                                                                  String var9 = var6.stream()
                                                                     .filter(_jvm_bridge_529())
                                                                     .<CharSequence>map(_jvm_bridge_530())
                                                                     .collect(Collectors.joining(_str_e2fd45(137, -1650468964)));
                                                                  _jvm_bridge_532(
                                                                     var1,
                                                                     _jvm_bridge_531(this.lang, _str_e2fd45(138, 2143862246))
                                                                        .replace(_str_e2fd45(139, -567233724), var9)
                                                                  );
                                                                  return;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1502359264:
                                                            this.executor
                                                               .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_533(var5))
                                                               .thenAccept(_jvm_bridge_534(this, var1, var4, var2));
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
                                       case 1690918571:
                                          _jvm_bridge_517(
                                             var1,
                                             _jvm_bridge_515(this.lang, _str_e2fd45(33, 1393109027))
                                                .replace(_str_e2fd45(34, 896706382), var5)
                                                .replace(_str_e2fd45(35, -1749384637), String.valueOf(_jvm_bridge_516(this.config)))
                                          );
                                          switch (147798883) {
                                             case 147798883:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 521407192:
                                    _jvm_bridge_511(var1, _jvm_bridge_510(this.lang, _str_e2fd45(133, 83792865)));
                                    switch (-2037399982) {
                                       case -2037399982:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 184607019:
                              _jvm_bridge_508(var1, _jvm_bridge_507(this.lang, _str_e2fd45(132, -1565165775)));
                              switch (-645678163) {
                                 case -645678163:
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
         case 1290643852:
            throw null;
         default:
            throw null;
      }
   }

   private Set<ChatColor> _native_api_139(String var1) {
      switch ((4678 * 4679 & 1) != 0 ? -1793931242 : -1492470174) {
         case -1793931242:
            throw null;
         case -1492470174:
            HashSet var2 = new HashSet();
            int var3 = (254500521 ^ -254500521) + ((254500521 & -254500521) << 1);

            while (true) {
               switch (var3 < var1.length() ? -1912824620 : 1067245573) {
                  case -1912824620:
                     char var4 = var1.charAt(var3);
                     switch (var4 == (-2129094487 ^ -2129094642) ? -731895323 : 852234036) {
                        case -731895323:
                           switch (var3 + -123329225 + 123329226 < var1.length() ? -977723310 : 1996003472) {
                              case -977723310:
                                 char var5 = var1.charAt(var3 + -232192338 + 232192339);
                                 var2.add(_jvm_bridge_535(var5));
                              case 1996003472:
                                 break;
                              default:
                                 throw null;
                           }
                        case 852234036:
                           var3++;
                           switch (-108748956) {
                              case -108748956:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1067245573:
                     return var2;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_140(Player var1, ClanPlayer var2, String[] var3) {
      switch ((8356 * 8357 & 1) != 0 ? -958181217 : -112265153) {
         case -958181217:
            throw null;
         case -112265153:
            switch (var3.length != (257617791 ^ -257617789) + ((257617791 & -257617789) << 1) ? -1759101014 : -1930356560) {
               case -1930356560:
                  switch (!var2.hasClan() ? -515588715 : -1022927016) {
                     case -1022927016:
                        switch (!_jvm_bridge_540(this.config) ? 1435425310 : 1422830204) {
                           case 1422830204:
                              _jvm_bridge_543(this.kickConfirmation, var2.getClan(), var3[1741142242 ^ 1741142243], var1, ((-1700920749 ^ -1700920749) != 0))
                                 .open(var1);
                              return;
                           case 1435425310:
                              _jvm_bridge_542(var1, _jvm_bridge_541(this.lang, _str_e2fd45(140, -1334191194)));
                              switch (-1615471100) {
                                 case -1615471100:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -515588715:
                        _jvm_bridge_539(
                           var1,
                           _jvm_bridge_538(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(27379 ^ 27280),
                                    (char)('믃' ^ '뮬'),
                                    (char)(26766 ^ 26851),
                                    (char)('냫' ^ '낆'),
                                    (char)('ꗔ' ^ 'ꖵ'),
                                    (char)(4160 ^ 4142),
                                    (char)(26845 ^ 26809),
                                    (char)('\udd70' ^ '\udd5e'),
                                    (char)(28199 ^ 28228),
                                    (char)('꒑' ^ 'ꓽ'),
                                    (char)('\ue8bb' ^ '\ue8da'),
                                    (char)('ꕢ' ^ 'ꔌ'),
                                    (char)('늏' ^ '늡'),
                                    (char)('\ue6ed' ^ '\ue686'),
                                    (char)('\ue389' ^ '\ue3e0'),
                                    (char)(9654 ^ 9685),
                                    (char)('\udab2' ^ '\udad9'),
                                    (char)(30027 ^ 30053),
                                    (char)(6709 ^ 6722),
                                    (char)(7329 ^ 7368),
                                    (char)('肎' ^ '胺'),
                                    (char)(20046 ^ 20006),
                                    (char)('깑' ^ '긾'),
                                    (char)('\ue283' ^ '\ue2f6'),
                                    (char)(30666 ^ 30654),
                                    (char)('錛' ^ '錶'),
                                    (char)('ꡣ' ^ 'ꠀ'),
                                    (char)(27838 ^ 27858),
                                    (char)(10242 ^ 10339),
                                    (char)(29236 ^ 29274)
                                 }
                              )
                           )
                        );
                        switch (1489074909) {
                           case 1489074909:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1759101014:
                  _jvm_bridge_537(
                     var1,
                     _jvm_bridge_536(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(10769 ^ 10866),
                              (char)('핻' ^ '픔'),
                              (char)(12432 ^ 12541),
                              (char)('냴' ^ '낙'),
                              (char)(29475 ^ 29506),
                              (char)(23749 ^ 23723),
                              (char)('蕈' ^ '蔬'),
                              (char)('잫' ^ '입'),
                              (char)('\ue5bd' ^ '\ue5de'),
                              (char)(21280 ^ 21324),
                              (char)('뭑' ^ '묰'),
                              (char)('辆' ^ '迨'),
                              (char)('蹔' ^ '蹺'),
                              (char)(9399 ^ 9436),
                              (char)(5865 ^ 5760),
                              (char)(22305 ^ 22338),
                              (char)(13972 ^ 14079),
                              (char)(11103 ^ 11121),
                              (char)('맴' ^ '릜'),
                              (char)('\ude8c' ^ '\udee9'),
                              (char)('譖' ^ '謺'),
                              (char)(5158 ^ 5206)
                           }
                        )
                     )
                  );
                  switch (-1428243539) {
                     case -1428243539:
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

   private void _native_api_141(Player var1, ClanPlayer var2, String[] var3) {
      switch ((8764 * 8765 & 1) != 0 ? -1513595260 : 1968740063) {
         case -1513595260:
            throw null;
         case 1968740063:
            switch (var3.length != (25974270 ^ -25974268) + ((25974270 & -25974268) << 1) ? -1961520785 : -7882514) {
               case -1961520785:
                  _jvm_bridge_545(
                     var1,
                     _jvm_bridge_544(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(12794 ^ 12697),
                              (char)('벐' ^ '볿'),
                              (char)('鵬' ^ '鴁'),
                              (char)(22671 ^ 22754),
                              (char)('銢' ^ '鋃'),
                              (char)(23451 ^ 23541),
                              (char)(16996 ^ 16896),
                              (char)(6811 ^ 6837),
                              (char)(7732 ^ 7767),
                              (char)(4655 ^ 4675),
                              (char)(15051 ^ 15018),
                              (char)('퀇' ^ '큩'),
                              (char)('쳪' ^ '쳄'),
                              (char)('蕼' ^ '蔕'),
                              (char)(17837 ^ 17859),
                              (char)('늴' ^ '닂'),
                              (char)(29994 ^ 30019),
                              (char)('\ua8db' ^ 'ꢯ'),
                              (char)('裕' ^ '袰'),
                              (char)('ꛈ' ^ 'ꛦ'),
                              (char)('锱' ^ '镙'),
                              (char)(21447 ^ 21410),
                              (char)(6935 ^ 7035),
                              (char)(27691 ^ 27739)
                           }
                        )
                     )
                  );
                  switch (88942021) {
                     case 88942021:
                        return;
                     default:
                        throw null;
                  }
               case -7882514:
                  switch (!var2.hasClan() ? 457130030 : -1957804299) {
                     case -1957804299:
                        switch (!var2.hasPermission(ClanPermission.INVITE_MEMBERS) ? -988985953 : -271697797) {
                           case -988985953:
                              _jvm_bridge_549(var1, _jvm_bridge_548(this.lang, _str_e2fd45(142, -185981456)));
                              switch (1466845450) {
                                 case 1466845450:
                                    return;
                                 default:
                                    throw null;
                              }
                           case -271697797:
                              switch (!_jvm_bridge_550(this.config) ? -688378252 : 1545983797) {
                                 case -688378252:
                                    _jvm_bridge_552(var1, _jvm_bridge_551(this.lang, _str_e2fd45(143, 1456726328)));
                                    switch (-1099772290) {
                                       case -1099772290:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1545983797:
                                    Player var4 = Bukkit.getPlayer(var3[766939466 ^ 766939467]);
                                    switch (var4 != null ? -1311691316 : -645454598) {
                                       case -1311691316:
                                          switch (var4.isOnline() ? -2042773156 : -276118542) {
                                             case -2042773156:
                                                ClanPlayer var5 = this.playerManager.getPlayer(var4);
                                                label64:
                                                switch (var5.hasClan() ? -1621446140 : -486172152) {
                                                   case -1621446140:
                                                      _jvm_bridge_554(var1, _jvm_bridge_553(this.lang, _str_e2fd45(144, -920871707)));
                                                      switch (221612701) {
                                                         case 221612701:
                                                            break label64;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -486172152:
                                                      _jvm_bridge_555(this, var2.getClan(), var2, var1, var5, var4);
                                                      break;
                                                   default:
                                                      throw null;
                                                }

                                                switch (-2104453648) {
                                                   case -2104453648:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case -276118542:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case -645454598:
                                          _jvm_bridge_557(
                                             var1,
                                             _jvm_bridge_556(this.lang, _str_e2fd45(145, -1421573350))
                                                .replace(_str_e2fd45(37, -399819850), var3[-28081980 + 28081981])
                                          );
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
                     case 457130030:
                        _jvm_bridge_547(var1, _jvm_bridge_546(this.lang, _str_e2fd45(141, 312636965)));
                        switch (965085950) {
                           case 965085950:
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
   }

   private void _native_api_142(Clan var1, ClanPlayer var2, Player var3, ClanPlayer var4, Player var5) {
      switch ((3292 * 3293 & 1) != 0 ? -905457861 : 131772582) {
         case -905457861:
            throw null;
         case 131772582:
            switch (!this.invites.containsKey(var2.getClanId()) ? -1211790403 : 234243418) {
               case -1211790403:
                  this.invites.put(var2.getClanId(), new HashMap<>());
               case 234243418:
                  Map var6 = this.invites.get(var2.getClanId());
                  switch (!var6.containsKey(var2.getName()) ? 633236008 : 1646362487) {
                     case 633236008:
                        var6.put(var2.getName(), new HashMap());
                     case 1646362487:
                        Map var7 = (Map)var6.get(var2.getName());
                        switch (var7.containsKey(var4.getName()) ? 1583081047 : -141799657) {
                           case 1583081047:
                              switch (var7.get(var4.getName()) != null ? 782782044 : -2107814027) {
                                 case -2107814027:
                                    break;
                                 case 782782044:
                                    _jvm_bridge_559(var3, _jvm_bridge_558(this.lang, _str_e2fd45(146, 227369496)));
                                    switch (1961114835) {
                                       case 1961114835:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -141799657:
                              _jvm_bridge_561(
                                 var3, _jvm_bridge_560(this.lang, _str_e2fd45(147, -269099710)).replace(_str_e2fd45(37, -399819850), var5.getName())
                              );
                              _jvm_bridge_563(
                                 var5,
                                 _jvm_bridge_562(this.lang, _str_e2fd45(148, 1312705246))
                                    .replace(_str_e2fd45(149, 543618144), var3.getName())
                                    .replace(_str_e2fd45(150, -2102434399), var2.getClan().getName())
                              );
                              Component var10000 = _jvm_bridge_564(this.lang, _str_e2fd45(151, 1687692124));
                              Component var10001 = _jvm_bridge_565(this.lang, _str_e2fd45(152, -958395043));
                              Action var10002 = Action.RUN_COMMAND;
                              String var10003 = var2.getClan().getOwner();
                              String var11 = var2.getName();
                              String var10 = var10003;
                              var10000 = var10000.append(
                                    var10001.clickEvent(
                                       _jvm_bridge_566(var10002, _str_e2fd45(153, -1190612426) + var10 + _str_e2fd45(137, -1650468964) + var11)
                                    )
                                 )
                                 .append(_jvm_bridge_567(this.lang, _str_e2fd45(154, 460431168)));
                              var10001 = _jvm_bridge_568(this.lang, _str_e2fd45(155, -38162231));
                              var10002 = Action.RUN_COMMAND;
                              var10003 = var2.getClan().getOwner();
                              var11 = var2.getName();
                              var10 = var10003;
                              Component var8 = var10000.append(
                                    var10001.clickEvent(_jvm_bridge_569(var10002, _str_e2fd45(156, 1608694231) + var10 + _str_e2fd45(137, -1650468964) + var11))
                                 )
                                 .append(_jvm_bridge_570(this.lang, _str_e2fd45(157, 1042973925)));
                              _jvm_bridge_571(var5, var8);
                              Runnable var9 = _jvm_bridge_572(this, var4, var1, var5, var7);
                              var7.put(var4.getName(), var9);
                              Bukkit.getScheduler().runTaskLater(this.plugin, _jvm_bridge_573(var9, var7, var4), -6177643755271670826L ^ -6177643755271669914L);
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
   }

   private void _native_api_143(Player var1, ClanPlayer var2, String[] var3) {
      switch ((3193 * 3194 & 1) != 0 ? 604768778 : 934189694) {
         case 604768778:
            throw null;
         case 934189694:
            switch (var3.length < (240051506 ^ -240051504) + ((240051506 & -240051504) << 1) ? 1987573898 : -1518750647) {
               case -1518750647:
                  switch (Bukkit.getPlayer(var3[-181798382 + 181798383]) == null ? 123590231 : -2106214980) {
                     case -2106214980:
                        String var4;
                        String var5;
                        label85:
                        switch (var3.length == (-1998637072 ^ -1998637069) ? -216517749 : -976653774) {
                           case -976653774:
                              switch (var3.length != (-349114419 ^ -349114417) ? 623502306 : -1070014761) {
                                 case -1070014761:
                                    ClanPlayer var6 = this.playerManager
                                       .getPlayer(Bukkit.getPlayer(var3[(62115920 ^ -62115919) + ((62115920 & -62115919) << 1)]));
                                    var4 = var6.getClan().getOwner();
                                    var5 = var6.getName();
                                    break label85;
                                 case 623502306:
                                    _jvm_bridge_579(var1, _jvm_bridge_578(this.lang, _str_e2fd45(158, -1877781269)));
                                    return;
                                 default:
                                    throw null;
                              }
                           case -216517749:
                              var4 = var3[(176269005 ^ -176269004) + ((176269005 & -176269004) << 1)];
                              var5 = var3[-228943521 + 228943523];
                              switch (1157793654) {
                                 case 1157793654:
                                    break label85;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        switch (this.invites.containsKey(var4) ? 634692178 : 1528860524) {
                           case 634692178:
                              Map var9 = this.invites.get(var4);
                              switch (var9.containsKey(var5) ? 870864605 : -826677679) {
                                 case -826677679:
                                    return;
                                 case 870864605:
                                    Map var7 = (Map)var9.get(var5);
                                    switch (var7.containsKey(var1.getName()) ? 434251429 : 1915699205) {
                                       case 434251429:
                                          Runnable var8 = (Runnable)var7.get(var1.getName());
                                          switch (var8 != null ? -1728906649 : 680123193) {
                                             case -1728906649:
                                                var8.run();
                                                return;
                                             case 680123193:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 1915699205:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1528860524:
                              return;
                           default:
                              throw null;
                        }
                     case 123590231:
                        _jvm_bridge_577(
                           var1,
                           _jvm_bridge_576(
                                 this.lang,
                                 new String(
                                    new char[]{
                                       (char)('쑅' ^ '쐬'),
                                       (char)(12326 ^ 12360),
                                       (char)(27040 ^ 27094),
                                       (char)(15252 ^ 15357),
                                       (char)('륱' ^ '뤅'),
                                       (char)('핅' ^ '픠'),
                                       (char)('陞' ^ '陰'),
                                       (char)('댥' ^ '덕'),
                                       (char)(26783 ^ 26867),
                                       (char)(10186 ^ 10155),
                                       (char)(11754 ^ 11667),
                                       (char)(20270 ^ 20299),
                                       (char)('둞' ^ '됬'),
                                       (char)(29660 ^ 29681),
                                       (char)('졨' ^ '젆'),
                                       (char)('둃' ^ '됬'),
                                       (char)(25883 ^ 25967),
                                       (char)(7471 ^ 7426),
                                       (char)('谞' ^ '豸'),
                                       (char)(20553 ^ 20518),
                                       (char)(17626 ^ 17583),
                                       (char)(24008 ^ 23974),
                                       (char)('銇' ^ '鋣')
                                    }
                                 )
                              )
                              .replace(_str_e2fd45(37, -399819850), var3[(250416102 ^ -250416101) + ((250416102 & -250416101) << 1)])
                        );
                        switch (-1456177088) {
                           case -1456177088:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1987573898:
                  _jvm_bridge_575(
                     var1,
                     _jvm_bridge_574(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('\ueb02' ^ '\ueb6b'),
                              (char)(23271 ^ 23177),
                              (char)('앤' ^ '씒'),
                              (char)('\ude4a' ^ '\ude23'),
                              (char)(11024 ^ 11108),
                              (char)('뗒' ^ '떷'),
                              (char)('쉖' ^ '쉸'),
                              (char)(17310 ^ 17403),
                              (char)('쭲' ^ '쬀'),
                              (char)('큚' ^ '퀨'),
                              (char)(18188 ^ 18275),
                              (char)(27449 ^ 27467)
                           }
                        )
                     )
                  );
                  switch (-1352449035) {
                     case -1352449035:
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

   private void _native_api_144(Player var1, String[] var2) {
      switch ((3695 * 3696 & 1) != 0 ? 903195905 : -1179395360) {
         case -1179395360:
            String var3 = var2[-134366092 + 134366093];
            String var4 = var2[-259455188 + 259455190];
            switch (this.invites.containsKey(var3) ? -1520845413 : 913140988) {
               case -1520845413:
                  Map var5 = this.invites.get(var3);
                  switch (var5.containsKey(var4) ? 821575459 : -1238167565) {
                     case -1238167565:
                        break;
                     case 821575459:
                        Map var6 = (Map)var5.get(var4);
                        switch (var6.containsKey(var1.getName()) ? 1023129947 : -1366325175) {
                           case -1366325175:
                              return;
                           case 1023129947:
                              Runnable var7 = (Runnable)var6.get(var1.getName());
                              switch (var7 != null ? 921938514 : 2107635090) {
                                 case 921938514:
                                    var6.put(var1.getName(), null);
                                    _jvm_bridge_581(
                                       var1,
                                       _jvm_bridge_580(
                                          this.lang,
                                          new String(
                                             new char[]{
                                                (char)(9651 ^ 9690),
                                                (char)('럅' ^ '랫'),
                                                (char)('ꪦ' ^ '\uaad0'),
                                                (char)('脚' ^ '腳'),
                                                (char)(4204 ^ 4120),
                                                (char)(9165 ^ 9128),
                                                (char)('閈' ^ '閦'),
                                                (char)('ꇰ' ^ 'ꆔ'),
                                                (char)(5352 ^ 5261),
                                                (char)(11785 ^ 11879),
                                                (char)(9371 ^ 9442)
                                             }
                                          )
                                       )
                                    );
                                    return;
                                 case 2107635090:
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
               case 913140988:
                  return;
               default:
                  throw null;
            }
         case 903195905:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_145(Player var1, ClanPlayer var2, String[] var3) {
      switch ((88 * 89 & 1) != 0 ? -165515637 : -2022648064) {
         case -2022648064:
            switch (_jvm_bridge_582(this.config) ? 532190753 : -1691092583) {
               case 532190753:
                  switch (var3.length != (64642893 ^ -64642892) + ((64642893 & -64642892) << 1) ? -1851883466 : -1865000797) {
                     case -1865000797:
                        switch (!var2.hasClan() ? -1694793203 : -1313820868) {
                           case -1694793203:
                              _jvm_bridge_586(
                                 var1,
                                 _jvm_bridge_585(
                                    this.lang,
                                    new String(
                                       new char[]{
                                          (char)('\uefc7' ^ '\uefa4'),
                                          (char)('쐑' ^ '쑾'),
                                          (char)(11859 ^ 11838),
                                          (char)('퀣' ^ '큎'),
                                          (char)('麔' ^ '黵'),
                                          (char)('躢' ^ '軌'),
                                          (char)(16671 ^ 16763),
                                          (char)('맽' ^ '맓'),
                                          (char)('ꊬ' ^ 'ꋏ'),
                                          (char)(30450 ^ 30366),
                                          (char)(4612 ^ 4709),
                                          (char)(17618 ^ 17596),
                                          (char)('聨' ^ '聆'),
                                          (char)('驷' ^ '騛'),
                                          (char)('蔟' ^ '蕰'),
                                          (char)('뢫' ^ '룈'),
                                          (char)(28034 ^ 28131),
                                          (char)(16298 ^ 16350),
                                          (char)(25046 ^ 25011),
                                          (char)('鱸' ^ '鱖'),
                                          (char)(16071 ^ 16048),
                                          (char)(5023 ^ 5110),
                                          (char)(31512 ^ 31596),
                                          (char)('퀚' ^ '큲'),
                                          (char)(24988 ^ 25075),
                                          (char)(25952 ^ 25877),
                                          (char)('聚' ^ '耮'),
                                          (char)('鹜' ^ '鹱'),
                                          (char)(13306 ^ 13209),
                                          (char)(28475 ^ 28503),
                                          (char)('뇖' ^ '놷'),
                                          (char)(18383 ^ 18337)
                                       }
                                    )
                                 )
                              );
                              switch (-861178957) {
                                 case -861178957:
                                    return;
                                 default:
                                    throw null;
                              }
                           case -1313820868:
                              Location var4 = var1.getLocation();
                              var2.getClan().getOnlineMembers().forEach(_jvm_bridge_587(this, var1, var4));
                              return;
                           default:
                              throw null;
                        }
                     case -1851883466:
                        _jvm_bridge_584(
                           var1,
                           _jvm_bridge_583(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(15287 ^ 15316),
                                    (char)(5209 ^ 5174),
                                    (char)('董' ^ '萎'),
                                    (char)('\uda37' ^ '\uda5a'),
                                    (char)(11731 ^ 11698),
                                    (char)('\ueb57' ^ '\ueb39'),
                                    (char)('삼' ^ '샘'),
                                    (char)('삭' ^ '삃'),
                                    (char)('럎' ^ '랭'),
                                    (char)(29005 ^ 28961),
                                    (char)(17270 ^ 17175),
                                    (char)(17779 ^ 17693),
                                    (char)(28413 ^ 28371),
                                    (char)('\udef2' ^ '\ude9e'),
                                    (char)('\ue61e' ^ '\ue671'),
                                    (char)('팡' ^ '퍂'),
                                    (char)('쇰' ^ '솑'),
                                    (char)('쁈' ^ '쀼'),
                                    (char)('킴' ^ '탑'),
                                    (char)('뼦' ^ '뼈'),
                                    (char)(30842 ^ 30738),
                                    (char)(26131 ^ 26230),
                                    (char)('趚' ^ '跶'),
                                    (char)('\ue19a' ^ '\ue1ea')
                                 }
                              )
                           )
                        );
                        switch (514859395) {
                           case 514859395:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1691092583:
                  return;
               default:
                  throw null;
            }
         case -165515637:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_146(CommandSender var1, ClanPlayer var2) {
      switch ((9674 * 9675 & 1) != 0 ? -105820222 : 1845936801) {
         case -105820222:
            throw null;
         case 1845936801:
            switch (var1 instanceof Player ? -1304846295 : 75749052) {
               case -1304846295:
                  Player var3 = (Player)var1;
                  switch (Fun.I != null ? -297879762 : -2030962163) {
                     case -2030962163:
                        break;
                     case -297879762:
                        _jvm_bridge_588(Fun.I.commands, var3, var2);
                        switch (-592296534) {
                           case -592296534:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 75749052:
                  _jvm_bridge_590(var1, _jvm_bridge_589(this.lang, _str_e2fd45(159, 1918604286)));
                  switch (var2.getClan() == null ? -1396687602 : 2028027619) {
                     case -1396687602:
                        _jvm_bridge_593(var1, _jvm_bridge_592(this.lang, _str_e2fd45(160, -729522353), _jvm_bridge_591(this)));
                        _jvm_bridge_595(var1, _jvm_bridge_594(this.lang, _str_e2fd45(161, -1228074855)));
                        switch (-1374430148) {
                           case -1374430148:
                              return;
                           default:
                              throw null;
                        }
                     case 2028027619:
                        _jvm_bridge_597(var1, _jvm_bridge_596(this.lang, _str_e2fd45(162, 691355017)));
                        _jvm_bridge_599(var1, _jvm_bridge_598(this.lang, _str_e2fd45(161, -1228074855)));
                        _jvm_bridge_601(var1, _jvm_bridge_600(this.lang, _str_e2fd45(163, -1954716529)));
                        switch (var2.hasPermission(ClanPermission.CHECK_BALANCE) ? 1186961108 : -1389969273) {
                           case 1186961108:
                              _jvm_bridge_603(var1, _jvm_bridge_602(this.lang, _str_e2fd45(164, 1839655858)));
                           case -1389969273:
                              switch (var2.hasPermission(ClanPermission.DEPOSIT_MONEY) ? 1990336220 : -852589133) {
                                 case 1990336220:
                                    _jvm_bridge_605(var1, _jvm_bridge_604(this.lang, _str_e2fd45(165, -806376400)));
                                 case -852589133:
                                    switch (var2.hasPermission(ClanPermission.WITHDRAW_MONEY) ? 1216461601 : 826650343) {
                                       case 1216461601:
                                          _jvm_bridge_607(var1, _jvm_bridge_606(this.lang, _str_e2fd45(166, -1579710866)));
                                       case 826650343:
                                          switch (var2.hasPermission(ClanPermission.TOGGLE_PVP_MODE) ? 1207917774 : -1640831649) {
                                             case 1207917774:
                                                _jvm_bridge_609(var1, _jvm_bridge_608(this.lang, _str_e2fd45(167, 2135385)));
                                             case -1640831649:
                                                switch (var2.hasPermission(ClanPermission.USE_INVENTORY) ? 851315164 : 636999800) {
                                                   case 851315164:
                                                      _jvm_bridge_611(var1, _jvm_bridge_610(this.lang, _str_e2fd45(168, -498552633)));
                                                   case 636999800:
                                                      _jvm_bridge_613(var1, _jvm_bridge_612(this.lang, _str_e2fd45(169, 1152457627)));
                                                      switch (var2.hasPermission(ClanPermission.ADD_HOME_POINT) ? -2070209557 : -1166498215) {
                                                         case -2070209557:
                                                            _jvm_bridge_615(var1, _jvm_bridge_614(this.lang, _str_e2fd45(170, 653903514)));
                                                         case -1166498215:
                                                            switch (var2.hasPermission(ClanPermission.REMOVE_HOME_POINT) ? 19874149 : 1660953042) {
                                                               case 19874149:
                                                                  _jvm_bridge_617(var1, _jvm_bridge_616(this.lang, _str_e2fd45(171, -1725790636)));
                                                               case 1660953042:
                                                                  switch (var2.hasPermission(ClanPermission.INVITE_MEMBERS) ? -1336145692 : 301191546) {
                                                                     case -1336145692:
                                                                        _jvm_bridge_619(var1, _jvm_bridge_618(this.lang, _str_e2fd45(172, 2070583537)));
                                                                     case 301191546:
                                                                        switch (var2.hasPermission(ClanPermission.KICK_MEMBERS) ? 251126200 : -518432631) {
                                                                           case 251126200:
                                                                              _jvm_bridge_621(var1, _jvm_bridge_620(this.lang, _str_e2fd45(173, -581734647)));
                                                                           case -518432631:
                                                                              switch (var2.hasPermission(ClanPermission.CHANGE_PREFIX)
                                                                                 ? 1715693406
                                                                                 : 1581002098) {
                                                                                 case 1715693406:
                                                                                    _jvm_bridge_623(
                                                                                       var1, _jvm_bridge_622(this.lang, _str_e2fd45(174, -1080292021))
                                                                                    );
                                                                                 case 1581002098:
                                                                                    switch (var2.hasPermission(ClanPermission.CHANGE_CLAN_NAME)
                                                                                       ? -868234931
                                                                                       : -696902747) {
                                                                                       case -868234931:
                                                                                          _jvm_bridge_625(
                                                                                             var1, _jvm_bridge_624(this.lang, _str_e2fd45(175, 298067173))
                                                                                          );
                                                                                       case -696902747:
                                                                                          switch (var2.isClanOwner() ? -2043475918 : 844927156) {
                                                                                             case -2043475918:
                                                                                                _jvm_bridge_627(
                                                                                                   var1,
                                                                                                   _jvm_bridge_626(this.lang, _str_e2fd45(176, -267632313))
                                                                                                );
                                                                                             case 844927156:
                                                                                                switch (_jvm_bridge_628(this.config) ? -704486299 : 1710184553) {
                                                                                                   case -704486299:
                                                                                                      _jvm_bridge_630(
                                                                                                         var1,
                                                                                                         _jvm_bridge_629(
                                                                                                            this.lang, _str_e2fd45(177, 1383381774)
                                                                                                         )
                                                                                                      );
                                                                                                   case 1710184553:
                                                                                                      switch (_jvm_bridge_631(this.config)
                                                                                                         ? -2135737568
                                                                                                         : -456614303) {
                                                                                                         case -2135737568:
                                                                                                            switch (var2.hasPermission(
                                                                                                                  ClanPermission.CLAN_CHAT_MESSAGE
                                                                                                               )
                                                                                                               ? -769777046
                                                                                                               : 540717306) {
                                                                                                               case -769777046:
                                                                                                                  _jvm_bridge_633(
                                                                                                                     var1,
                                                                                                                     _jvm_bridge_632(
                                                                                                                        this.lang, _str_e2fd45(178, 884861349)
                                                                                                                     )
                                                                                                                  );
                                                                                                                  return;
                                                                                                               case 540717306:
                                                                                                                  return;
                                                                                                               default:
                                                                                                                  throw null;
                                                                                                            }
                                                                                                         case -456614303:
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
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_147(String var1) {
      switch ((8922 * 8923 & 1) != 0 ? -1357579726 : 969193857) {
         case -1357579726:
            throw null;
         case 969193857:
            return var1.replace(
               new String(
                  new char[]{
                     (char)('풺' ^ '풟'),
                     (char)('봟' ^ '뵼'),
                     (char)('騋' ^ '驹'),
                     (char)(25893 ^ 25920),
                     (char)(29715 ^ 29810),
                     (char)('\ue0a9' ^ '\ue0dd'),
                     (char)(11433 ^ 11468),
                     (char)(8526 ^ 8465),
                     (char)('蓁' ^ '蒱'),
                     (char)(27199 ^ 27213),
                     (char)('藌' ^ '薥'),
                     (char)('솪' ^ '쇉'),
                     (char)(18587 ^ 18686),
                     (char)(23886 ^ 23915)
                  }
               ),
               String.valueOf(_jvm_bridge_634(this.config))
            );
         default:
            throw null;
      }
   }

   private void _native_api_148(Player var1, Location var2, Player var3) {
      switch ((4607 * 4608 & 1) != 0 ? 1067122163 : 291048610) {
         case 291048610:
            _jvm_bridge_637(
               var3,
               _jvm_bridge_636(
                  this.lang,
                  _jvm_bridge_635(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(24488 ^ 24523),
                              (char)('\ued6b' ^ '\ued04'),
                              (char)(14057 ^ 13956),
                              (char)('鰒' ^ '鱿'),
                              (char)(7631 ^ 7598),
                              (char)('襙' ^ '褷'),
                              (char)('\ue8af' ^ '\ue8cb'),
                              (char)(16765 ^ 16723),
                              (char)(19639 ^ 19668),
                              (char)('뤡' ^ '륍'),
                              (char)('\udb3c' ^ '\udb5d'),
                              (char)(24265 ^ 24231),
                              (char)(25432 ^ 25462),
                              (char)(18887 ^ 18859),
                              (char)('\uea49' ^ '\uea26'),
                              (char)(27637 ^ 27542),
                              (char)('\uda05' ^ '\uda64'),
                              (char)('텊' ^ '턾'),
                              (char)(30962 ^ 30871),
                              (char)('ꮍ' ^ 'ꮣ'),
                              (char)('\ud928' ^ '\ud95b'),
                              (char)(13156 ^ 13073),
                              (char)(5460 ^ 5431),
                              (char)('퍈' ^ '팫'),
                              (char)(10027 ^ 10062),
                              (char)(17747 ^ 17696),
                              (char)(19214 ^ 19325)
                           }
                        )
                     )
                     .replace(
                        new String(
                           new char[]{
                              (char)('쑇' ^ '쑢'),
                              (char)('\udc88' ^ '\udcf8'),
                              (char)(7222 ^ 7258),
                              (char)('鈺' ^ '鉛'),
                              (char)('띩' ^ '뜐'),
                              (char)('\ue8b7' ^ '\ue8d2'),
                              (char)('藶' ^ '薄'),
                              (char)('闭' ^ '閲'),
                              (char)(17339 ^ 17365),
                              (char)(30432 ^ 30337),
                              (char)(23687 ^ 23786),
                              (char)(7577 ^ 7676),
                              (char)(32128 ^ 32165)
                           }
                        ),
                        var1.getName()
                     )
                     .replace(_str_e2fd45(179, -1763319238), var2.getWorld().getName())
                     .replace(_str_e2fd45(87, -218744662), String.valueOf((int)var2.getX()))
                     .replace(_str_e2fd45(88, 1430170945), String.valueOf((int)var2.getY()))
                     .replace(_str_e2fd45(89, 929527902), String.valueOf((int)var2.getZ()))
               )
            );
            return;
         case 1067122163:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_149(Runnable var0, Map var1, ClanPlayer var2) {
      switch ((4414 * 4415 & 1) != 0 ? -29636862 : -12615165) {
         case -29636862:
            throw null;
         case -12615165:
            switch (var0 == var1.get(var2.getName()) ? -1739274662 : -547408475) {
               case -1739274662:
                  var1.put(var2.getName(), null);
               case -547408475:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_150(ClanPlayer var1, Clan var2, Player var3, Map var4) {
      switch ((2666 * 2667 & 1) != 0 ? 780519821 : 269572339) {
         case 269572339:
            switch (!var1.hasClan() ? -1316524590 : -1873935351) {
               case -1316524590:
                  switch (!var2.isDeleted() ? -646717068 : -2049603824) {
                     case -2049603824:
                        break;
                     case -646717068:
                        switch (var2.getMembers().size() >= var2.getMaxMembers() ? 1843711762 : -237784455) {
                           case -237784455:
                              var2.addMember(var1.getName());
                              _jvm_bridge_641(
                                 var2,
                                 _jvm_bridge_640(
                                       this.lang,
                                       new String(
                                          new char[]{
                                             (char)(28504 ^ 28465),
                                             (char)(8634 ^ 8660),
                                             (char)(29024 ^ 28950),
                                             (char)(32689 ^ 32728),
                                             (char)('\udb44' ^ '\udb30'),
                                             (char)('췉' ^ '춬'),
                                             (char)(31880 ^ 31910),
                                             (char)('骕' ^ '髴'),
                                             (char)('뙭' ^ '똎'),
                                             (char)('迖' ^ '辵'),
                                             (char)(11947 ^ 11982),
                                             (char)('철' ^ '쳐'),
                                             (char)('\ueccf' ^ '\uecbb'),
                                             (char)('챶' ^ '챛'),
                                             (char)('虺' ^ '蘙'),
                                             (char)('胚' ^ '肶'),
                                             (char)(5274 ^ 5371),
                                             (char)('駐' ^ '馾'),
                                             (char)(12162 ^ 12207),
                                             (char)('쒂' ^ '쓯'),
                                             (char)('뭤' ^ '묁'),
                                             (char)('욇' ^ '웴'),
                                             (char)(10736 ^ 10627),
                                             (char)(8192 ^ 8289),
                                             (char)('핾' ^ '픙'),
                                             (char)(14359 ^ 14450)
                                          }
                                       )
                                    )
                                    .replace(_str_e2fd45(37, -399819850), var3.getName())
                              );
                              var1.setClan(var2);
                              _jvm_bridge_643(
                                 var3, _jvm_bridge_642(this.lang, _str_e2fd45(180, 154036831)).replace(_str_e2fd45(150, -2102434399), var2.getName())
                              );
                              var4.put(var1.getName(), null);
                              _jvm_bridge_644(this.glowUpdater, var3, var2);
                              return;
                           case 1843711762:
                              _jvm_bridge_639(
                                 var3,
                                 _jvm_bridge_638(
                                    this.lang,
                                    new String(
                                       new char[]{
                                          (char)(17014 ^ 16927),
                                          (char)('鼩' ^ '齇'),
                                          (char)('\ued0b' ^ '\ued7d'),
                                          (char)(16525 ^ 16612),
                                          (char)('퀵' ^ '큁'),
                                          (char)('녓' ^ '넶'),
                                          (char)(22571 ^ 22533),
                                          (char)(22229 ^ 22204),
                                          (char)(31146 ^ 31193),
                                          (char)(19521 ^ 19564),
                                          (char)(22370 ^ 22287),
                                          (char)('\ue489' ^ '\ue4e8'),
                                          (char)(4325 ^ 4253),
                                          (char)('뒁' ^ '뒬'),
                                          (char)(24121 ^ 24148),
                                          (char)(23992 ^ 24029),
                                          (char)('뙭' ^ '똀'),
                                          (char)(5442 ^ 5408),
                                          (char)(25618 ^ 25719),
                                          (char)(19413 ^ 19367),
                                          (char)('\ue51d' ^ '\ue56e')
                                       }
                                    )
                                 )
                              );
                              switch (1248354499) {
                                 case 1248354499:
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
               case -1873935351:
                  return;
               default:
                  throw null;
            }
         case 780519821:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_151(Player var1, String var2, ClanPlayer var3, Boolean var4) {
      switch ((6692 * 6693 & 1) != 0 ? -1439448873 : 1945723400) {
         case -1439448873:
            throw null;
         case 1945723400:
            switch (var4 ? 850470971 : 1768384949) {
               case 850470971:
                  _jvm_bridge_646(var1, _jvm_bridge_645(this.lang, _str_e2fd45(181, -350827977)).replace(_str_e2fd45(150, -2102434399), var2));
                  switch (1400475413) {
                     case 1400475413:
                        return;
                     default:
                        throw null;
                  }
               case 1768384949:
                  FunStore var10000 = Fun.I.store;
                  String var10001 = var3.getClan().getOwner();
                  Fun var10002 = Fun.I;
                  String var10003 = Fun.I.cfg.getString(_str_e2fd45(182, 1298083708));
                  Object[] var10004 = new Object[(179976757 ^ -179976753) + ((179976757 & -179976753) << 1)];
                  var10004[-129013201 ^ -129013201] = _str_e2fd45(47, 973147827);
                  var10004[-2144900426 ^ -2144900425] = var1.getName();
                  var10004[(123450713 ^ -123450711) + ((123450713 & -123450711) << 1)] = _str_e2fd45(183, 797447284);
                  var10004[(130799432 ^ -130799429) + ((130799432 & -130799429) << 1)] = var2;
                  _jvm_bridge_648(var10000, var10001, _jvm_bridge_647(var10002, var10003, var10004));
                  _jvm_bridge_649(Fun.I);
                  var3.getClan().setName(var2);
                  _jvm_bridge_651(
                     var3.getClan(),
                     _jvm_bridge_650(this.lang, _str_e2fd45(184, -2114907751))
                        .replace(_str_e2fd45(150, -2102434399), var2)
                        .replace(_str_e2fd45(37, -399819850), var1.getName())
                  );
                  _jvm_bridge_653(var1, _jvm_bridge_652(this.lang, _str_e2fd45(185, 1614409015)).replace(_str_e2fd45(150, -2102434399), var2));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Boolean _native_api_152(String var0, ClansDao var1) {
      switch ((8367 * 8368 & 1) != 0 ? -1152286721 : 900383586) {
         case -1152286721:
            throw null;
         case 900383586:
            Iterator var2 = var1.getAllClanNames().iterator();

            while (true) {
               switch (var2.hasNext() ? 1327115435 : 1481045570) {
                  case 1327115435:
                     String var3 = (String)var2.next();
                     String var4 = _jvm_bridge_655(_jvm_bridge_654(var3));
                     switch (var4.equalsIgnoreCase(var0) ? -267851258 : 952323976) {
                        case -267851258:
                           return Boolean.valueOf(((-54103809 + 54103810) != 0));
                        case 952323976:
                           switch (921187296) {
                              case 921187296:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1481045570:
                     return Boolean.valueOf(((-152680087 + 152680087) != 0));
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static String _native_api_153(ChatColor var0) {
      switch ((4311 * 4312 & 1) != 0 ? -1928609765 : 1796818103) {
         case -1928609765:
            throw null;
         case 1796818103:
            return _jvm_bridge_656(var0).replace(String.valueOf((char)(-81839986 + 81840153)), "");
         default:
            throw null;
      }
   }

   private static String _native_api_154(String var0) {
      switch ((5687 * 5688 & 1) != 0 ? 1634930439 : -2143412796) {
         case -2143412796:
            return _jvm_bridge_657(var0);
         case 1634930439:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_155(LocalPlayer var0, ProtectedRegion var1) {
      switch ((3478 * 3479 & 1) != 0 ? -390106724 : 1234848476) {
         case -390106724:
            throw null;
         case 1234848476:
            return _jvm_bridge_658(var1, var0);
         default:
            throw null;
      }
   }

   private void _native_api_156(Player var1, ClanPlayer var2, String var3, String var4, Executor var5, Boolean var6, Throwable var7) {
      switch ((9192 * 9193 & 1) != 0 ? -941838422 : -1416222600) {
         case -1416222600:
            switch (var7 == null ? 2027920771 : -412556230) {
               case 2027920771:
                  switch (var1.isOnline() ? -1519852836 : -408604678) {
                     case -1519852836:
                        label99:
                        switch (!var2.hasClan() ? 1312617597 : -1088370825) {
                           case -1088370825:
                              break;
                           case 1312617597:
                              switch (!var6 ? -564635282 : 520794372) {
                                 case -564635282:
                                    switch (!_jvm_bridge_659(this.config) ? -1368869795 : -1906105603) {
                                       case -1906105603:
                                          double var8 = (double)_jvm_bridge_666(this.config);
                                          EconomyResponse var10 = this.economy.withdrawPlayer(var1, var8);
                                          switch (!_jvm_bridge_667(var10) ? -240794173 : 7414065) {
                                             case -240794173:
                                                this.pendingCreations.remove(var3);
                                                _jvm_bridge_669(var1, _jvm_bridge_668(this.lang, _str_e2fd45(64, -1141751256)));
                                                return;
                                             case 7414065:
                                                this.clanManager.createClan(var3, var4).whenCompleteAsync(_jvm_bridge_670(this, var3, var1, var8, var4), var5);
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case -1368869795:
                                          break label99;
                                       default:
                                          throw null;
                                    }
                                 case 520794372:
                                    break label99;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -408604678:
                        break;
                     default:
                        throw null;
                  }
               case -412556230:
                  this.pendingCreations.remove(var3);
                  switch (var7 != null ? 581726321 : -1936901462) {
                     case -1936901462:
                        switch (var1.isOnline() ? 418419562 : -1435316513) {
                           case 418419562:
                              switch (var6 ? 128460973 : -1171566312) {
                                 case -1171566312:
                                    break;
                                 case 128460973:
                                    _jvm_bridge_662(
                                       var1,
                                       _jvm_bridge_661(
                                             this.lang,
                                             new String(
                                                new char[]{
                                                   (char)('\ue47a' ^ '\ue419'),
                                                   (char)('ꁬ' ^ 'ꀃ'),
                                                   (char)(27966 ^ 27987),
                                                   (char)('쉦' ^ '숋'),
                                                   (char)(4260 ^ 4293),
                                                   (char)(26549 ^ 26587),
                                                   (char)('핱' ^ '픕'),
                                                   (char)('웁' ^ '웯'),
                                                   (char)('횃' ^ '훠'),
                                                   (char)('鳵' ^ '鲙'),
                                                   (char)(25043 ^ 25010),
                                                   (char)('\ude99' ^ '\udef7'),
                                                   (char)(9802 ^ 9828),
                                                   (char)(18326 ^ 18421),
                                                   (char)(11452 ^ 11470),
                                                   (char)(30788 ^ 30753),
                                                   (char)('뷬' ^ '붍'),
                                                   (char)(27148 ^ 27256),
                                                   (char)(14375 ^ 14402),
                                                   (char)(8350 ^ 8368),
                                                   (char)('꺷' ^ '껖'),
                                                   (char)(18249 ^ 18213),
                                                   (char)(5447 ^ 5429),
                                                   (char)('ꙺ' ^ 'ꘟ'),
                                                   (char)(15419 ^ 15450),
                                                   (char)('ꫢ' ^ 'ꪆ'),
                                                   (char)(15884 ^ 15989),
                                                   (char)('ꂲ' ^ 'ꂟ'),
                                                   (char)('뗖' ^ '떳'),
                                                   (char)('雎' ^ '隶'),
                                                   (char)(21682 ^ 21723),
                                                   (char)('鞎' ^ '韽'),
                                                   (char)(15554 ^ 15542),
                                                   (char)('쎃' ^ '쏰')
                                                }
                                             )
                                          )
                                          .replace(_str_e2fd45(150, -2102434399), var4)
                                    );
                                    switch (-1965684540) {
                                       case -1965684540:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -1435316513:
                              switch (var1.isOnline() ? 258527548 : 559212011) {
                                 case 258527548:
                                    switch (!_jvm_bridge_663(this.config) ? -439703921 : -226806179) {
                                       case -439703921:
                                          _jvm_bridge_665(var1, _jvm_bridge_664(this.lang, _str_e2fd45(186, -1033726350)));
                                          return;
                                       case -226806179:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 559212011:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 581726321:
                        _jvm_bridge_660(this, var1, var7);
                        switch (-1159757371) {
                           case -1159757371:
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
         case -941838422:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_157(String var1, Player var2, double var3, String var5, Clan var6, Throwable var7) {
      switch ((9533 * 9534 & 1) != 0 ? -221951007 : -1929481010) {
         case -1929481010:
            this.pendingCreations.remove(var1);
            switch (var7 == null ? -2128404071 : -1300161974) {
               case -2128404071:
                  switch (var6 == null ? 1263069792 : 1768492420) {
                     case 1263069792:
                        break;
                     case 1768492420:
                        ClanPlayer var8 = this.playerManager.getPlayer(var1);
                        switch (var8 != null ? 1461101123 : 139795717) {
                           case 1461101123:
                              var8.setClan(var6);
                           case 139795717:
                              switch (var2.isOnline() ? 774576713 : 801210250) {
                                 case 774576713:
                                    _jvm_bridge_674(
                                       var2,
                                       _jvm_bridge_673(
                                             this.lang,
                                             new String(
                                                new char[]{
                                                   (char)('냱' ^ '낒'),
                                                   (char)(14529 ^ 14510),
                                                   (char)('뭪' ^ '묇'),
                                                   (char)(21394 ^ 21503),
                                                   (char)(27899 ^ 27802),
                                                   (char)(28607 ^ 28625),
                                                   (char)(13394 ^ 13366),
                                                   (char)('褗' ^ '褹'),
                                                   (char)(26579 ^ 26544),
                                                   (char)(9890 ^ 9934),
                                                   (char)(5954 ^ 5923),
                                                   (char)('꣢' ^ 'ꢌ'),
                                                   (char)('蘣' ^ '蘍'),
                                                   (char)('\uef9a' ^ '\ueff9'),
                                                   (char)(30489 ^ 30571),
                                                   (char)('ꭹ' ^ '\uab1c'),
                                                   (char)(31842 ^ 31747),
                                                   (char)('툸' ^ '퉌'),
                                                   (char)(13749 ^ 13776),
                                                   (char)(21963 ^ 21989),
                                                   (char)(17323 ^ 17368),
                                                   (char)(28001 ^ 27924),
                                                   (char)('ꈀ' ^ 'ꉣ'),
                                                   (char)(22563 ^ 22592),
                                                   (char)('팜' ^ '퍹'),
                                                   (char)(9845 ^ 9734),
                                                   (char)(27220 ^ 27175)
                                                }
                                             )
                                          )
                                          .replace(_str_e2fd45(150, -2102434399), var5)
                                    );
                                 case 801210250:
                                    FunStore var10000 = Fun.I.store;
                                    String var10001 = var6.getOwner();
                                    Fun var10002 = Fun.I;
                                    String var10003 = Fun.I.cfg.getString(_str_e2fd45(188, 110322642));
                                    Object[] var10004 = new Object[-218377734 + 218377736];
                                    var10004[-16005171 + 16005171] = _str_e2fd45(183, 797447284);
                                    var10004[1827928805 ^ 1827928804] = var5;
                                    _jvm_bridge_676(var10000, var10001, _jvm_bridge_675(var10002, var10003, var10004));
                                    _jvm_bridge_677(Fun.I);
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
               case -1300161974:
                  EconomyResponse var10 = this.economy.depositPlayer(var2, var3);
                  switch (!_jvm_bridge_671(var10) ? 107131894 : 1992977441) {
                     case 107131894:
                        this.plugin.getLogger().severe(_str_e2fd45(187, -1532303931) + var1);
                     case 1992977441:
                        _jvm_bridge_672(this, var2, var7);
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -221951007:
            throw null;
         default:
            throw null;
      }
   }

   private static Boolean _native_api_158(String var0, ClansDao var1) {
      switch ((9152 * 9153 & 1) != 0 ? 1496327718 : 1730447603) {
         case 1496327718:
            throw null;
         case 1730447603:
            Stream var10000 = var1.getAllClanNames().stream().map(_jvm_bridge_678());
            Objects.requireNonNull(var0);
            return var10000.anyMatch(_jvm_bridge_679(var0));
         default:
            throw null;
      }
   }

   private static String _native_api_159(String var0) {
      switch ((7795 * 7796 & 1) != 0 ? 797851315 : -537643042) {
         case -537643042:
            return _jvm_bridge_681(_jvm_bridge_680(var0));
         case 797851315:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_160(String var1) {
      switch ((4258 * 4259 & 1) != 0 ? -1463706140 : 111348199) {
         case -1463706140:
            throw null;
         case 111348199:
            return var1.replace(
               new String(
                  new char[]{
                     (char)('줧' ^ '줂'),
                     (char)(26981 ^ 26886),
                     (char)('铚' ^ '钨'),
                     (char)('씑' ^ '앴'),
                     (char)('\ue07b' ^ '\ue01a'),
                     (char)('눾' ^ '뉊'),
                     (char)('겋' ^ '곮'),
                     (char)('镈' ^ '锗'),
                     (char)(20705 ^ 20625),
                     (char)(10567 ^ 10549),
                     (char)('\ue625' ^ '\ue64c'),
                     (char)(8218 ^ 8313),
                     (char)(6383 ^ 6282),
                     (char)('艴' ^ '艑')
                  }
               ),
               String.valueOf(_jvm_bridge_682(this.config))
            );
         default:
            throw null;
      }
   }

   private static void _native_api_161(Player var0, ArrayList var1) {
      switch ((3986 * 3987 & 1) != 0 ? 1062012716 : 1024710778) {
         case 1024710778:
            var1.forEach(_jvm_bridge_683(var0));
            return;
         case 1062012716:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_162(Player var0, String var1) {
      switch ((4188 * 4189 & 1) != 0 ? -599878769 : 387283330) {
         case -599878769:
            throw null;
         case 387283330:
            _jvm_bridge_684(var0, var1);
            return;
         default:
            throw null;
      }
   }

   private ArrayList _native_api_163(ClansDao var1) {
      switch ((7501 * 7502 & 1) != 0 ? -778270148 : -1823484234) {
         case -1823484234:
            List var2 = _jvm_bridge_685(
               this.lang,
               new String(
                  new char[]{
                     (char)('짤' ^ '즇'),
                     (char)(18938 ^ 18837),
                     (char)('\uebf6' ^ '\ueb9b'),
                     (char)('蹽' ^ '踐'),
                     (char)('퍄' ^ '팥'),
                     (char)(28408 ^ 28310),
                     (char)(14546 ^ 14518),
                     (char)(22481 ^ 22527),
                     (char)('貪' ^ '賉'),
                     (char)(24433 ^ 24349),
                     (char)(11314 ^ 11347),
                     (char)('샻' ^ '삕'),
                     (char)(6624 ^ 6606),
                     (char)(12241 ^ 12197),
                     (char)(15111 ^ 15208),
                     (char)('홁' ^ '혱'),
                     (char)('쇙' ^ '쇷'),
                     (char)('븑' ^ '빽'),
                     (char)('鞌' ^ '韥'),
                     (char)('솞' ^ '쇰'),
                     (char)('솁' ^ '쇤'),
                     (char)(15397 ^ 15446)
                  }
               )
            );
            List var3 = _jvm_bridge_686(this.lang, _str_e2fd45(189, -119836006));
            ArrayList var4 = new ArrayList();
            int var5 = (34930629 ^ -34930629) + ((34930629 & -34930629) << 1);

            while (true) {
               switch (var5 < var2.size() ? -2116670936 : 2064214446) {
                  case -2116670936:
                     String var6 = (String)var2.get(var5);
                     label70:
                     switch (var6.equals(_str_e2fd45(190, 1527029466)) ? -2050199869 : -21602601) {
                        case -2050199869:
                           int var7 = -238375294 + 238375294;

                           while (true) {
                              switch (var7 < var3.size() ? -866323163 : 1694365410) {
                                 case -866323163:
                                    TopEntry var8 = var1.getTop(var7 + -134297469 + 134297470);
                                    switch (var8 != null ? -158024856 : -1250532700) {
                                       case -158024856:
                                          OfflinePlayer var9 = Bukkit.getOfflinePlayer(_jvm_bridge_687(var8));
                                          String var10 = ((String)var3.get(var7))
                                             .replace(_str_e2fd45(150, -2102434399), _jvm_bridge_688(var8))
                                             .replace(_str_e2fd45(191, 1028461417), var9.getName())
                                             .replace(_str_e2fd45(192, -1615485591), String.valueOf(_jvm_bridge_689(var8)));
                                          var4.add(var10);
                                       case -1250532700:
                                          var7++;
                                          switch (937721031) {
                                             case 937721031:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 1694365410:
                                    switch (-323564641) {
                                       case -323564641:
                                          break label70;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                        case -21602601:
                           var4.add(var6);
                           break;
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-28453528) {
                        case -28453528:
                           continue;
                        default:
                           throw null;
                     }
                  case 2064214446:
                     return var4;
                  default:
                     throw null;
               }
            }
         case -778270148:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_164(Player var0, ArrayList var1) {
      switch ((632 * 633 & 1) != 0 ? 1043145072 : -1866203202) {
         case -1866203202:
            var1.forEach(_jvm_bridge_690(var0));
            return;
         case 1043145072:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_165(Player var0, String var1) {
      switch ((2518 * 2519 & 1) != 0 ? -1981340884 : 2147412394) {
         case -1981340884:
            throw null;
         case 2147412394:
            _jvm_bridge_691(var0, var1);
            return;
         default:
            throw null;
      }
   }

   private ArrayList _native_api_166(ClanPlayer var1, ClansDao var2) {
      switch ((6565 * 6566 & 1) != 0 ? 149361271 : 1171527620) {
         case 149361271:
            throw null;
         case 1171527620:
            List var3 = _jvm_bridge_692(
               this.lang,
               new String(
                  new char[]{
                     (char)('룉' ^ '뢪'),
                     (char)(12444 ^ 12531),
                     (char)('즰' ^ '짝'),
                     (char)(6736 ^ 6717),
                     (char)('ꤟ' ^ '\ua97e'),
                     (char)(11360 ^ 11278),
                     (char)(25871 ^ 25963),
                     (char)(13364 ^ 13338),
                     (char)('\ued14' ^ '\ued77'),
                     (char)('貞' ^ '賲'),
                     (char)(15764 ^ 15861),
                     (char)('멻' ^ '먕'),
                     (char)(11229 ^ 11251),
                     (char)(20179 ^ 20154),
                     (char)(18330 ^ 18420),
                     (char)(25923 ^ 25893),
                     (char)('늾' ^ '닑'),
                     (char)('肖' ^ '肸'),
                     (char)(13348 ^ 13384),
                     (char)(14823 ^ 14734),
                     (char)(7585 ^ 7631),
                     (char)('萢' ^ '葇'),
                     (char)('諦' ^ '誕')
                  }
               )
            );
            ArrayList var4 = new ArrayList();
            Clan var5 = var1.getClan();
            int var6 = _jvm_bridge_693(var2.getTop(var1.getClan().getOwner()));
            String var7 = var5.getMembers()
               .stream()
               .map(_jvm_bridge_694())
               .<CharSequence>map(_jvm_bridge_695(this, var5))
               .collect(Collectors.joining(new String(new char[]{(char)('캸' ^ '캔'), (char)('鋂' ^ '鋢')})));
            var3.forEach(_jvm_bridge_696(this, var4, var5, var6, var7));
            return var4;
         default:
            throw null;
      }
   }

   private void _native_api_167(ArrayList var1, Clan var2, int var3, String var4, String var5) {
      switch ((4549 * 4550 & 1) != 0 ? -144096725 : 1057272385) {
         case -144096725:
            throw null;
         case 1057272385:
            var1.add(
               var5.replace(
                     new String(
                        new char[]{
                           (char)(15279 ^ 15242),
                           (char)('醪' ^ '釉'),
                           (char)(30080 ^ 30188),
                           (char)('莤' ^ '菅'),
                           (char)('쩲' ^ '쨜'),
                           (char)('럨' ^ '랷'),
                           (char)(19855 ^ 19937),
                           (char)(21939 ^ 21970),
                           (char)('\udb61' ^ '\udb0c'),
                           (char)('鲰' ^ '鳕'),
                           (char)(21379 ^ 21414)
                        }
                     ),
                     var2.getName()
                  )
                  .replace(
                     new String(
                        new char[]{
                           (char)('\ue024' ^ '\ue001'),
                           (char)('韔' ^ '鞷'),
                           (char)(29528 ^ 29492),
                           (char)(24540 ^ 24509),
                           (char)(29046 ^ 28952),
                           (char)('萑' ^ '葎'),
                           (char)(5158 ^ 5193),
                           (char)('\ue9af' ^ '\ue9d8'),
                           (char)(15009 ^ 15055),
                           (char)(17231 ^ 17194),
                           (char)(12946 ^ 13024),
                           (char)(9429 ^ 9456)
                        }
                     ),
                     Bukkit.getOfflinePlayer(var2.getOwner()).getName()
                  )
                  .replace(
                     new String(
                        new char[]{
                           (char)(29496 ^ 29469),
                           (char)('镂' ^ '锡'),
                           (char)('豅' ^ '谩'),
                           (char)('雾' ^ '隟'),
                           (char)(16895 ^ 16785),
                           (char)(22843 ^ 22884),
                           (char)('荽' ^ '茉'),
                           (char)('욭' ^ '웂'),
                           (char)(31322 ^ 31274),
                           (char)('龆' ^ '鿙'),
                           (char)('\ue0f7' ^ '\ue087'),
                           (char)('谗' ^ '豻'),
                           (char)(5533 ^ 5628),
                           (char)('럹' ^ '랚'),
                           (char)('쉄' ^ '숡'),
                           (char)(17253 ^ 17216)
                        }
                     ),
                     String.valueOf(var3)
                  )
                  .replace(_str_e2fd45(193, 1912434450), String.valueOf(_jvm_bridge_697(var2.getSetting())))
                  .replace(_str_e2fd45(194, -802776313), this.decimalFormat.format(var2.getBalance()))
                  .replace(_str_e2fd45(195, -1301341074), String.valueOf(var2.getExp()))
                  .replace(_str_e2fd45(196, 341259062), var4)
            );
            return;
         default:
            throw null;
      }
   }

   private String _native_api_168(Clan var1, OfflinePlayer var2) {
      switch ((949 * 950 & 1) != 0 ? 762689803 : 654520322) {
         case 654520322:
            String var3 = (String)this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_698(var2)).toCompletableFuture().join();

            var3 = Optional.ofNullable(var3)
               .orElse(
                  switch (var1.getOwner().equals(var2.getName()) ? -2145493840 : 1427261665) {
                     case -2145493840 -> {
                        yield _jvm_bridge_699(
                           this.lang,
                           new String(
                              new char[]{
                                 (char)('턜' ^ '텿'),
                                 (char)(23966 ^ 24050),
                                 (char)('鏔' ^ '鎵'),
                                 (char)('멊' ^ '먤'),
                                 (char)('\udfc8' ^ '\udfe6'),
                                 (char)('톺' ^ '퇊'),
                                 (char)(19128 ^ 19146),
                                 (char)(12902 ^ 12803),
                                 (char)('阬' ^ '陊'),
                                 (char)('龕' ^ '鿼'),
                                 (char)('ꀬ' ^ 'ꁔ'),
                                 (char)('휠' ^ '휎'),
                                 (char)('\ud815' ^ '\ud871'),
                                 (char)('꼵' ^ '꽐'),
                                 (char)('꽿' ^ '꼙'),
                                 (char)(11152 ^ 11249),
                                 (char)(7841 ^ 7892),
                                 (char)(31073 ^ 30989),
                                 (char)('聺' ^ '耎'),
                                 (char)(14544 ^ 14589),
                                 (char)(19454 ^ 19345),
                                 (char)('놫' ^ '뇜'),
                                 (char)(14201 ^ 14103),
                                 (char)(23538 ^ 23447),
                                 (char)(22955 ^ 23001),
                                 (char)('舿' ^ '舒'),
                                 (char)(26517 ^ 26595),
                                 (char)('Ꞔ' ^ 'ꞥ'),
                                 (char)(17891 ^ 17807),
                                 (char)('\udd37' ^ '\udd42'),
                                 (char)(8971 ^ 9070)
                              }
                           )
                        );
                        switch (-1124298980) {
                           case -1124298980:
                           default:
                              throw null;
                        }
                     }
                     case 1427261665 -> _jvm_bridge_700(this.lang, _str_e2fd45(197, -157284124));
                     default -> throw null;
                  }
               );
            String var5 = var2.getName();
            return _str_e2fd45(198, 1757967573) + var3 + _str_e2fd45(199, -886037649) + var5;
         case 762689803:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_169(OfflinePlayer var0, ClansDao var1) {
      switch ((237 * 238 & 1) != 0 ? -1195555219 : -768680428) {
         case -1195555219:
            throw null;
         case -768680428:
            return var1.getPrefix(var0.getName());
         default:
            throw null;
      }
   }

   private static void _native_api_170(String var0, String var1, ClansDao var2) {
      switch ((7488 * 7489 & 1) != 0 ? -423448058 : 1970219124) {
         case -423448058:
            throw null;
         case 1970219124:
            var2.updatePrefix(var0, var1);
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_171(String[] var0, OfflinePlayer var1) {
      switch ((5114 * 5115 & 1) != 0 ? 1058946108 : -79759844) {
         case -79759844:
            return var1.getName().equalsIgnoreCase(var0[41237065 ^ 41237064]);
         case 1058946108:
            throw null;
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_172(String var0) {
      switch ((6688 * 6689 & 1) != 0 ? 1194715646 : -730204603) {
         case -730204603:
            return (OfflinePlayer)Optional.ofNullable(Bukkit.getPlayer(var0)).orElse(Bukkit.getOfflinePlayer(var0));
         case 1194715646:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_173(Clan var1, Player var2) {
      switch ((7417 * 7418 & 1) != 0 ? -1718413381 : 597147366) {
         case -1718413381:
            throw null;
         case 597147366:
            _jvm_bridge_701(this.glowUpdater, var2, var1);
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_174(CommandClan var0, Clan var1) {
      return var2 -> this._native_api_173(var1, var2);
   }

   private static Function _jvm_bridge_175() {
      return var0 -> _native_api_172(var0);
   }

   private static Predicate _jvm_bridge_176(String[] var0) {
      return var1 -> _native_api_171(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_177(String var0, String var1) {
      return var2 -> _native_api_170(var0, var1, var2);
   }

   private static ExtensionCallback _jvm_bridge_178(CommandClan var0, ClanPlayer var1) {
      return var2 -> this._native_api_166(var1, var2);
   }

   private static Consumer _jvm_bridge_179(Player var0) {
      return var1 -> _native_api_164(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_180(CommandClan var0) {
      return var1 -> this._native_api_163(var1);
   }

   private static Consumer _jvm_bridge_181(Player var0) {
      return var1 -> _native_api_161(var0, var1);
   }

   private static Function _jvm_bridge_182(CommandClan var0) {
      return var1 -> this._native_api_160(var1);
   }

   private static ExtensionCallback _jvm_bridge_183(String var0) {
      return var1 -> _native_api_158(var0, var1);
   }

   private static BiConsumer _jvm_bridge_184(CommandClan var0, Player var1, ClanPlayer var2, String var3, String var4, Executor var5) {
      return (var6, var7) -> this._native_api_156(var1, var2, var3, var4, var5, var6, var7);
   }

   private static Predicate _jvm_bridge_185(LocalPlayer var0) {
      return var1 -> _native_api_155(var0, var1);
   }

   private static Function _jvm_bridge_186() {
      return var0 -> _native_api_154(var0);
   }

   private static Predicate _jvm_bridge_187() {
      return Objects::nonNull;
   }

   private static Function _jvm_bridge_188() {
      return var0 -> _native_api_153(var0);
   }

   private static ExtensionCallback _jvm_bridge_189(String var0) {
      return var1 -> _native_api_152(var0, var1);
   }

   private static Consumer _jvm_bridge_190(CommandClan var0, Player var1, String var2, ClanPlayer var3) {
      return var4 -> this._native_api_151(var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_191(CommandClan var0, ClanPlayer var1, Clan var2, Player var3, Map var4) {
      return () -> this._native_api_150(var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_192(Runnable var0, Map var1, ClanPlayer var2) {
      return () -> _native_api_149(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_193(CommandClan var0, Player var1, Location var2) {
      return var3 -> this._native_api_148(var1, var2, var3);
   }

   private static Function _jvm_bridge_194(CommandClan var0) {
      return var1 -> this._native_api_147(var1);
   }

   private static BiConsumer _jvm_bridge_195(CommandClan var0, String var1, Player var2, double var3, String var5) {
      return (var6, var7) -> this._native_api_157(var1, var2, var3, var5, var6, var7);
   }

   private static Function _jvm_bridge_196() {
      return var0 -> _native_api_159(var0);
   }

   private static Predicate _jvm_bridge_197(String var0) {
      return var0::equalsIgnoreCase;
   }

   private static Consumer _jvm_bridge_198(Player var0) {
      return var1 -> _native_api_162(var0, var1);
   }

   private static Consumer _jvm_bridge_199(Player var0) {
      return var1 -> _native_api_165(var0, var1);
   }

   private static Function _jvm_bridge_200() {
      return Bukkit::getOfflinePlayer;
   }

   private static Function _jvm_bridge_201(CommandClan var0, Clan var1) {
      return var2 -> this._native_api_168(var1, var2);
   }

   private static Consumer _jvm_bridge_202(CommandClan var0, ArrayList var1, Clan var2, int var3, String var4) {
      return var5 -> this._native_api_167(var1, var2, var3, var4, var5);
   }

   private static ExtensionCallback _jvm_bridge_203(OfflinePlayer var0) {
      return var1 -> _native_api_169(var0, var1);
   }

   private static void _native_clinit_204() {
      _c_f5ef70 = new String[206];
      _b_88d0c5 = new byte[206][];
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
      _str_chunk_14();
      _str_chunk_15();
      _str_chunk_16();
      _str_chunk_17();
      _sec_6c12fe();
   }

   private static String _jvm_bridge_205(LangConfig var0) {
      return var0.decimalFormat();
   }

   private static void _jvm_bridge_206(CommandClan.CommandClanTabCompleter var0, ClanPlayerManager var1, ClansConfig var2) {
      var0.reload(var1, var2);
   }

   private static void _jvm_bridge_207(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_208(FunCommands var0, Player var1, ClanPlayer var2, String[] var3) {
      return var0.handle(var1, var2, var3);
   }

   private static void _jvm_bridge_209(CommandClan var0, CommandSender var1, ClanPlayer var2) {
      var0.sendUsage(var1, var2);
   }

   private static void _jvm_bridge_210(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandCreateHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_211(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandDisbandHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_212(CommandClan var0, Player var1, ClanPlayer var2) {
      var0.commandDisbandConfirmHandler(var1, var2);
   }

   private static void _jvm_bridge_213(CommandClan var0, Player var1, ClanPlayer var2) {
      var0.commandDisbandAbortHandler(var1, var2);
   }

   private static void _jvm_bridge_214(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandMenuHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_215(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandSetHomeHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_216(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandDelHomeHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_217(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandHomeHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_218(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandMoneyHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_219(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandInvestHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_220(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandWithdrawHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_221(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandPvpHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_222(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandRenameHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_223(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandInviteHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_224(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandKickHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_225(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandStorageHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_226(CommandClan var0, Player var1, ClanPlayer var2) {
      var0.commandLeaveHandler(var1, var2);
   }

   private static void _jvm_bridge_227(CommandClan var0, Player var1, ClanPlayer var2) {
      var0.commandLeaveConfirmHandler(var1, var2);
   }

   private static void _jvm_bridge_228(CommandClan var0, Player var1, ClanPlayer var2) {
      var0.commandLeaveAbortHandler(var1, var2);
   }

   private static void _jvm_bridge_229(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandGlowHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_230(CommandClan var0, Player var1, String[] var2) {
      var0.commandTopHandler(var1, var2);
   }

   private static void _jvm_bridge_231(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandInfoHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_232(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.commandPrefixHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_233(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.inviteAcceptHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_234(CommandClan var0, Player var1, String[] var2) {
      var0.inviteDenyHandler(var1, var2);
   }

   private static void _jvm_bridge_235(CommandClan var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.locateHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_236(CommandClan var0, CommandSender var1, ClanPlayer var2) {
      var0.sendUsage(var1, var2);
   }

   private static Consumer _jvm_bridge_237(CommandClan var0, Clan var1) {
      return _lambda_bridge_61(var0, var1);
   }

   private static String _jvm_bridge_238(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_239(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_240(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_241(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_242(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_243(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_244(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_245(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_246(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_247(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_248(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_249(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_250(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_251(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_252(ClansConfig var0) {
      return var0.isClanPrefixEnabled();
   }

   private static String _jvm_bridge_253(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_254(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_255(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_256(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static int _jvm_bridge_257(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static String _jvm_bridge_258(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_259(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static void _jvm_bridge_260(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Function _jvm_bridge_261() {
      return _lambda_bridge_62();
   }

   private static Predicate _jvm_bridge_262(String[] var0) {
      return _lambda_bridge_63(var0);
   }

   private static String _jvm_bridge_263(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_264(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_265(String var0) {
      return ColorParser.parse(var0);
   }

   private static ExtensionConsumer _jvm_bridge_266(String var0, String var1) {
      return _lambda_bridge_64(var0, var1);
   }

   private static String _jvm_bridge_267(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_268(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_269(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_270(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_271(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_272(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_273(CommandClan var0, ClanPlayer var1) {
      return _lambda_bridge_65(var0, var1);
   }

   private static Consumer _jvm_bridge_274(Player var0) {
      return _lambda_bridge_66(var0);
   }

   private static String _jvm_bridge_275(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_276(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_277(ClansConfig var0) {
      return var0.isClanTopEnabled();
   }

   private static String _jvm_bridge_278(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_279(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_280(CommandClan var0) {
      return _lambda_bridge_67(var0);
   }

   private static Consumer _jvm_bridge_281(Player var0) {
      return _lambda_bridge_68(var0);
   }

   private static String _jvm_bridge_282(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_283(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_284(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_285(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_286(ClansConfig var0) {
      return var0.isClanGlowEnabled();
   }

   private static String _jvm_bridge_287(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_288(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_289(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static void _jvm_bridge_290(GlowUpdater var0, Clan var1) {
      var0.updateClanGlow(var1);
   }

   private static String _jvm_bridge_291(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_292(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_293(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_294(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_295(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_296(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_297(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_298(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_299(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_300(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static String _jvm_bridge_301(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_302(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_303(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   private static String _jvm_bridge_304(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_305(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_306(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_307(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_308(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_309(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_310(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_311(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_312(ClansConfig var0) {
      return var0.isClanLeaveEnabled();
   }

   private static String _jvm_bridge_313(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_314(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_315(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_316(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Component _jvm_bridge_317(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static Component _jvm_bridge_318(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static ClickEvent _jvm_bridge_319(Action var0, String var1) {
      return ClickEvent.clickEvent(var0, var1);
   }

   private static Component _jvm_bridge_320(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static Component _jvm_bridge_321(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static ClickEvent _jvm_bridge_322(Action var0, String var1) {
      return ClickEvent.clickEvent(var0, var1);
   }

   private static Component _jvm_bridge_323(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static void _jvm_bridge_324(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_325(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_326(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_327(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_328(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_329(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_330(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_331(ClansConfig var0) {
      return var0.isClanStorageEnabled();
   }

   private static String _jvm_bridge_332(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_333(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Function _jvm_bridge_334(CommandClan var0) {
      return _lambda_bridge_69(var0);
   }

   private static String _jvm_bridge_335(LangConfig var0, String var1, Function var2) {
      return var0.getString(var1, var2);
   }

   private static void _jvm_bridge_336(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_337(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_338(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_339(ClansConfig var0) {
      return var0.getCreatePrice();
   }

   private static String _jvm_bridge_340(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_341(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_342(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_343(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static int _jvm_bridge_344(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static String _jvm_bridge_345(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_346(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static void _jvm_bridge_347(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_348(ClansConfig var0) {
      return var0.getCreateMaxNameLength();
   }

   private static String _jvm_bridge_349(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_350(ClansConfig var0) {
      return var0.getCreateMaxNameLength();
   }

   private static void _jvm_bridge_351(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_352(CommandClan var0, Player var1, ClanPlayer var2, String var3) {
      var0.createClan(var1, var2, var3);
   }

   private static void _jvm_bridge_353(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_354(String var0) {
      return _lambda_bridge_70(var0);
   }

   private static BiConsumer _jvm_bridge_355(CommandClan var0, Player var1, ClanPlayer var2, String var3, String var4, Executor var5) {
      return _lambda_bridge_71(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_356(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_357(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_358(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_359(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_360(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_361(ClansConfig var0) {
      return var0.isClanDisbandEnabled();
   }

   private static String _jvm_bridge_362(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_363(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_364(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_365(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Component _jvm_bridge_366(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static Component _jvm_bridge_367(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static ClickEvent _jvm_bridge_368(Action var0, String var1) {
      return ClickEvent.clickEvent(var0, var1);
   }

   private static Component _jvm_bridge_369(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static Component _jvm_bridge_370(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static ClickEvent _jvm_bridge_371(Action var0, String var1) {
      return ClickEvent.clickEvent(var0, var1);
   }

   private static Component _jvm_bridge_372(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static void _jvm_bridge_373(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_374(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_375(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_376(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_377(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_378(ClanMenuManager var0, Clan var1, boolean var2) {
      return var0.createMainMenu(var1, var2);
   }

   private static String _jvm_bridge_379(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_380(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_381(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_382(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_383(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_384(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_385(ClansConfig var0) {
      return var0.isClanSetHomeEnabled();
   }

   private static String _jvm_bridge_386(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_387(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static WorldGuardPlugin _jvm_bridge_388() {
      return WorldGuardPlugin.inst();
   }

   private static LocalPlayer _jvm_bridge_389(WorldGuardPlugin var0, Player var1) {
      return var0.wrapPlayer(var1);
   }

   private static WorldGuard _jvm_bridge_390() {
      return WorldGuard.getInstance();
   }

   private static WorldGuardPlatform _jvm_bridge_391(WorldGuard var0) {
      return var0.getPlatform();
   }

   private static World _jvm_bridge_392(org.bukkit.World var0) {
      return BukkitAdapter.adapt(var0);
   }

   private static RegionManager _jvm_bridge_393(RegionContainer var0, World var1) {
      return var0.get(var1);
   }

   private static BlockVector3 _jvm_bridge_394(double var0, double var2, double var4) {
      return BlockVector3.at(var0, var2, var4);
   }

   private static ApplicableRegionSet _jvm_bridge_395(RegionManager var0, BlockVector3 var1) {
      return var0.getApplicableRegions(var1);
   }

   private static Predicate _jvm_bridge_396(LocalPlayer var0) {
      return _lambda_bridge_72(var0);
   }

   private static String _jvm_bridge_397(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_398(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_399(ClanSetting var0) {
      return var0.homeCount();
   }

   private static String _jvm_bridge_400(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_401(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_402(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_403(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_404(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_405(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_406(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_407(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_408(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_409(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_410(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_411(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_412(ClansConfig var0) {
      return var0.isClanDelHomeEnabled();
   }

   private static String _jvm_bridge_413(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_414(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_415(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_416(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_417(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_418(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_419(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_420(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_421(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_422(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_423(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_424(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_425(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_426(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_427(ClansConfig var0) {
      return var0.isClanHomeEnabled();
   }

   private static String _jvm_bridge_428(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_429(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_430(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_431(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_432(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_433(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_434(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_435(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_436(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_437(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_438(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_439(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_440(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static long _jvm_bridge_441(ClanSetting var0) {
      return var0.balanceLimit();
   }

   private static void _jvm_bridge_442(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_443(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_444(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_445(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_446(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_447(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_448(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_449(ClansConfig var0) {
      return var0.isClanInvestEnabled();
   }

   private static String _jvm_bridge_450(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_451(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_452(String var0) {
      return NumberUtils.isDigits(var0);
   }

   private static String _jvm_bridge_453(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_454(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_455(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_456(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_457(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_458(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_459(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_460(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_461(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static long _jvm_bridge_462(ClanSetting var0) {
      return var0.balanceLimit();
   }

   private static void _jvm_bridge_463(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static FunStore.Stats _jvm_bridge_464(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static void _jvm_bridge_465(FunStore var0, String var1) {
      var0.saveStats(var1);
   }

   private static String _jvm_bridge_466(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_467(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_468(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_469(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_470(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_471(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_472(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_473(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_474(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_475(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_476(ClansConfig var0) {
      return var0.isClanWithdrawEnabled();
   }

   private static String _jvm_bridge_477(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_478(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_479(String var0) {
      return NumberUtils.isDigits(var0);
   }

   private static String _jvm_bridge_480(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_481(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_482(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_483(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_484(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_485(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static FunStore.Stats _jvm_bridge_486(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static void _jvm_bridge_487(FunStore var0, String var1) {
      var0.saveStats(var1);
   }

   private static String _jvm_bridge_488(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_489(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_490(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_491(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_492(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_493(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_494(ClansConfig var0) {
      return var0.isClanPvpEnabled();
   }

   private static String _jvm_bridge_495(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_496(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_497(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_498(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_499(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_500(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_501(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_502(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_503(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_504(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_505(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_506(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_507(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_508(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_509(ClansConfig var0) {
      return var0.isClanRenameEnabled();
   }

   private static String _jvm_bridge_510(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_511(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_512(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_513(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static int _jvm_bridge_514(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static String _jvm_bridge_515(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_516(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static void _jvm_bridge_517(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_518(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static String _jvm_bridge_519(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_520(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static void _jvm_bridge_521(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_522(ClansConfig var0) {
      return var0.getCreateMaxNameLength();
   }

   private static String _jvm_bridge_523(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_524(ClansConfig var0) {
      return var0.getCreateMaxNameLength();
   }

   private static void _jvm_bridge_525(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Set _jvm_bridge_526(CommandClan var0, String var1) {
      return var0.getColorsOfString(var1);
   }

   private static Function _jvm_bridge_527() {
      return _lambda_bridge_73();
   }

   private static Set _jvm_bridge_528(CommandClan var0, String var1) {
      return var0.getColorsOfString(var1);
   }

   private static Predicate _jvm_bridge_529() {
      return _lambda_bridge_74();
   }

   private static Function _jvm_bridge_530() {
      return _lambda_bridge_75();
   }

   private static String _jvm_bridge_531(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_532(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_533(String var0) {
      return _lambda_bridge_76(var0);
   }

   private static Consumer _jvm_bridge_534(CommandClan var0, Player var1, String var2, ClanPlayer var3) {
      return _lambda_bridge_77(var0, var1, var2, var3);
   }

   private static ChatColor _jvm_bridge_535(char var0) {
      return ChatColor.getByChar(var0);
   }

   private static String _jvm_bridge_536(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_537(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_538(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_539(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_540(ClansConfig var0) {
      return var0.isClanKickEnabled();
   }

   private static String _jvm_bridge_541(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_542(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_543(ClanKickConfirmationMenu var0, Clan var1, String var2, Player var3, boolean var4) {
      return var0.create(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_544(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_545(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_546(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_547(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_548(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_549(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_550(ClansConfig var0) {
      return var0.isClanInviteEnabled();
   }

   private static String _jvm_bridge_551(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_552(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_553(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_554(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_555(CommandClan var0, Clan var1, ClanPlayer var2, Player var3, ClanPlayer var4, Player var5) {
      var0.createInvite(var1, var2, var3, var4, var5);
   }

   private static String _jvm_bridge_556(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_557(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_558(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_559(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_560(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_561(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_562(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_563(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Component _jvm_bridge_564(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static Component _jvm_bridge_565(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static ClickEvent _jvm_bridge_566(Action var0, String var1) {
      return ClickEvent.clickEvent(var0, var1);
   }

   private static Component _jvm_bridge_567(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static Component _jvm_bridge_568(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static ClickEvent _jvm_bridge_569(Action var0, String var1) {
      return ClickEvent.clickEvent(var0, var1);
   }

   private static Component _jvm_bridge_570(LangConfig var0, String var1) {
      return var0.getComponent(var1);
   }

   private static void _jvm_bridge_571(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Runnable _jvm_bridge_572(CommandClan var0, ClanPlayer var1, Clan var2, Player var3, Map var4) {
      return _lambda_bridge_78(var0, var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_573(Runnable var0, Map var1, ClanPlayer var2) {
      return _lambda_bridge_79(var0, var1, var2);
   }

   private static String _jvm_bridge_574(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_575(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_576(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_577(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_578(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_579(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_580(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_581(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_582(ClansConfig var0) {
      return var0.isLocateEnabled();
   }

   private static String _jvm_bridge_583(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_584(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_585(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_586(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Consumer _jvm_bridge_587(CommandClan var0, Player var1, Location var2) {
      return _lambda_bridge_80(var0, var1, var2);
   }

   private static void _jvm_bridge_588(FunCommands var0, Player var1, ClanPlayer var2) {
      var0.help(var1, var2);
   }

   private static String _jvm_bridge_589(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_590(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Function _jvm_bridge_591(CommandClan var0) {
      return _lambda_bridge_81(var0);
   }

   private static String _jvm_bridge_592(LangConfig var0, String var1, Function var2) {
      return var0.getString(var1, var2);
   }

   private static void _jvm_bridge_593(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_594(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_595(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_596(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_597(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_598(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_599(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_600(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_601(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_602(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_603(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_604(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_605(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_606(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_607(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_608(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_609(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_610(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_611(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_612(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_613(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_614(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_615(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_616(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_617(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_618(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_619(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_620(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_621(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_622(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_623(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_624(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_625(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_626(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_627(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_628(ClansConfig var0) {
      return var0.isLocateEnabled();
   }

   private static String _jvm_bridge_629(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_630(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_631(ClansConfig var0) {
      return var0.isClanChatEnabled();
   }

   private static String _jvm_bridge_632(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_633(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_634(ClansConfig var0) {
      return var0.getCreatePrice();
   }

   private static String _jvm_bridge_635(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static Component _jvm_bridge_636(LangConfig var0, String var1) {
      return var0.deserializeComponent(var1);
   }

   private static void _jvm_bridge_637(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_638(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_639(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_640(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_641(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_642(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_643(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_644(GlowUpdater var0, Player var1, Clan var2) {
      var0.freshPlayer(var1, var2);
   }

   private static String _jvm_bridge_645(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_646(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_647(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_648(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static void _jvm_bridge_649(Fun var0) {
      var0.invalidateTop();
   }

   private static String _jvm_bridge_650(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_651(Clan var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_652(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_653(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_654(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_655(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static String _jvm_bridge_656(ChatColor var0) {
      return var0.toString();
   }

   private static String _jvm_bridge_657(String var0) {
      return ColorParser.parse(var0);
   }

   private static boolean _jvm_bridge_658(ProtectedRegion var0, LocalPlayer var1) {
      return var0.isMember(var1);
   }

   private static boolean _jvm_bridge_659(ClansConfig var0) {
      return var0.isClanCreateEnabled();
   }

   private static void _jvm_bridge_660(CommandClan var0, Player var1, Throwable var2) {
      var0.reportCreateFailure(var1, var2);
   }

   private static String _jvm_bridge_661(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_662(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_663(ClansConfig var0) {
      return var0.isClanCreateEnabled();
   }

   private static String _jvm_bridge_664(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_665(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_666(ClansConfig var0) {
      return var0.getCreatePrice();
   }

   private static boolean _jvm_bridge_667(EconomyResponse var0) {
      return var0.transactionSuccess();
   }

   private static String _jvm_bridge_668(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_669(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static BiConsumer _jvm_bridge_670(CommandClan var0, String var1, Player var2, double var3, String var5) {
      return _lambda_bridge_82(var0, var1, var2, var3, var5);
   }

   private static boolean _jvm_bridge_671(EconomyResponse var0) {
      return var0.transactionSuccess();
   }

   private static void _jvm_bridge_672(CommandClan var0, Player var1, Throwable var2) {
      var0.reportCreateFailure(var1, var2);
   }

   private static String _jvm_bridge_673(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_674(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_675(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_676(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static void _jvm_bridge_677(Fun var0) {
      var0.invalidateTop();
   }

   private static Function _jvm_bridge_678() {
      return _lambda_bridge_83();
   }

   private static Predicate _jvm_bridge_679(String var0) {
      return _lambda_bridge_84(var0);
   }

   private static String _jvm_bridge_680(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_681(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static int _jvm_bridge_682(ClansConfig var0) {
      return var0.getCreatePrice();
   }

   private static Consumer _jvm_bridge_683(Player var0) {
      return _lambda_bridge_85(var0);
   }

   private static void _jvm_bridge_684(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static List _jvm_bridge_685(LangConfig var0, String var1) {
      return var0.getStringList(var1);
   }

   private static List _jvm_bridge_686(LangConfig var0, String var1) {
      return var0.getStringList(var1);
   }

   private static String _jvm_bridge_687(TopEntry var0) {
      return var0.ownerId();
   }

   private static String _jvm_bridge_688(TopEntry var0) {
      return var0.clanName();
   }

   private static int _jvm_bridge_689(TopEntry var0) {
      return var0.exp();
   }

   private static Consumer _jvm_bridge_690(Player var0) {
      return _lambda_bridge_86(var0);
   }

   private static void _jvm_bridge_691(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static List _jvm_bridge_692(LangConfig var0, String var1) {
      return var0.getStringList(var1);
   }

   private static int _jvm_bridge_693(TopEntry var0) {
      return var0.top();
   }

   private static Function _jvm_bridge_694() {
      return _lambda_bridge_87();
   }

   private static Function _jvm_bridge_695(CommandClan var0, Clan var1) {
      return _lambda_bridge_88(var0, var1);
   }

   private static Consumer _jvm_bridge_696(CommandClan var0, ArrayList var1, Clan var2, int var3, String var4) {
      return _lambda_bridge_89(var0, var1, var2, var3, var4);
   }

   private static int _jvm_bridge_697(ClanSetting var0) {
      return var0.lvl();
   }

   private static ExtensionCallback _jvm_bridge_698(OfflinePlayer var0) {
      return _lambda_bridge_90(var0);
   }

   private static String _jvm_bridge_699(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_700(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_701(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   private static class CommandClanTabCompleter implements TabCompleter {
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
      private ClanPlayerManager playerManager;
      private ClansConfig clansConfig;
      private static String[] _c_30ba9e;
      private static byte[][] _b_6fb7dd;

      public CommandClanTabCompleter(ClanPlayerManager var1, ClansConfig var2) {
         this.playerManager = var1;
         this.clansConfig = var2;
      }

      public void reload(ClanPlayerManager var1, ClansConfig var2) {
         this._native_api_19(var1, var2);
      }

      @Nullable
      public List<String> onTabComplete(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
         return this._native_api_20(var1, var2, var3, var4);
      }

      private static Predicate _lambda_bridge_6(CommandClan.CommandClanTabCompleter var0) {
         return _jvm_bridge_24(var0);
      }

      private static Function _lambda_bridge_7() {
         return _jvm_bridge_25();
      }

      private static Function _lambda_bridge_8() {
         return _jvm_bridge_26();
      }

      private static Predicate _lambda_bridge_9(ClanPlayer var0) {
         return _jvm_bridge_27(var0);
      }

      private static Function _lambda_bridge_10() {
         return _jvm_bridge_28();
      }

      private static Function _lambda_bridge_11() {
         return _jvm_bridge_29();
      }

      private static void _sec_730f13() {
      }

      static {
         _native_clinit_30();
      }

      private static String _str_ba8ded(int var0, int var1) {
         String var2 = _c_30ba9e[var0];
         switch (var2 != null ? -2141970159 : -172767473) {
            case -2141970159:
               return var2;
            case -172767473:
               byte[] var3 = _b_6fb7dd[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -78,
                  118,
                  68,
                  -50,
                  113,
                  13,
                  2,
                  -58,
                  -75,
                  43,
                  90,
                  -113,
                  -64,
                  -22,
                  -93,
                  -12,
                  -64,
                  -41,
                  -45,
                  -91,
                  91,
                  25,
                  -80,
                  -4,
                  -111,
                  -123,
                  121,
                  -93,
                  102,
                  54,
                  117,
                  99
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 546257232 : 1027479131) {
                     case 546257232:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1509510439) {
                           case 1509510439:
                              continue;
                           default:
                              throw null;
                        }
                     case 1027479131:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_30ba9e[var0] = var7;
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
         _b_6fb7dd[0] = new byte[]{-126, -76, -104};
         _b_6fb7dd[1] = new byte[]{1, -68, -77, 80};
         _b_6fb7dd[2] = new byte[]{7, 78, -30, -29, -45, 34};
         _b_6fb7dd[3] = new byte[]{-109, -8, 32, 17};
         _b_6fb7dd[4] = new byte[]{-57, -48, 70, -78, 3, -80, 10};
         _b_6fb7dd[5] = new byte[]{-36, -80, -113, -56, 20, -35, -56};
         _b_6fb7dd[6] = new byte[]{86, -39, -59, 127};
         _b_6fb7dd[7] = new byte[]{-70, -128, 3, -102};
         _b_6fb7dd[8] = new byte[]{54, 88, 61, 57, -4};
         _b_6fb7dd[9] = new byte[]{-53, -35, 117, 84, 28};
         _b_6fb7dd[10] = new byte[]{109, 105, -75, -11, -76, 8};
         _b_6fb7dd[11] = new byte[]{-78, -118, -2, 26, 98, -22, -83, 13};
         _b_6fb7dd[12] = new byte[]{-120, 100, 2};
         _b_6fb7dd[13] = new byte[]{75, 82, 85, -60, -102, 58, 25};
         _b_6fb7dd[14] = new byte[]{14, -38, -116, 124};
      }

      private static void _str_chunk_1() {
         _b_6fb7dd[15] = new byte[]{-116, 36, -35, -109, 83, 87, -118};
         _b_6fb7dd[16] = new byte[]{-95, -95, -12, 53, 105, -46, -69};
         _b_6fb7dd[17] = new byte[]{3, 37, 54, 86, -35, 85};
         _b_6fb7dd[18] = new byte[]{115, 97, 108, -54};
         _b_6fb7dd[19] = new byte[]{-84, -100, -109, 102, 118, -19};
         _b_6fb7dd[20] = new byte[]{-109, -104, -48, -125, 79, -29};
         _b_6fb7dd[21] = new byte[]{-33, -22, 23, 38, 25, -106, 70};
         _b_6fb7dd[22] = new byte[]{-105, -2, 74, 73};
         _b_6fb7dd[23] = new byte[]{24, -43, 112, -23, -61, -92};
         _b_6fb7dd[24] = new byte[]{2, 40, -68, 14, -126, 70, -15, 10, 74, 46, -81, 78, 42, -91};
         _b_6fb7dd[25] = new byte[]{-88, -113, -9, -92, 115, -16, -27, -84, -81, -57, -8, -21, -58, 27, 16, -114, -108, 41, 117, -49, 67, -12, 5, -102};
         _b_6fb7dd[26] = new byte[]{-118, 65, 56, -38, 10, 40, 104, -48, -48};
         _b_6fb7dd[27] = new byte[]{-103, -29, 85, 116, 21, -107, 16};
         _b_6fb7dd[28] = new byte[]{109, -100, -102, -111, -70};
         _b_6fb7dd[29] = new byte[]{-43, -54, -44, 58, 22, -80};
      }

      private void _native_api_19(ClanPlayerManager var1, ClansConfig var2) {
         switch ((2366 * 2367 & 1) != 0 ? 1583858552 : 905950643) {
            case 905950643:
               this.playerManager = var1;
               this.clansConfig = var2;
               return;
            case 1583858552:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_20(CommandSender var1, Command var2, String var3, String[] var4) {
         switch ((7610 * 7611 & 1) != 0 ? -948132241 : -2016032955) {
            case -2016032955:
               switch (var1 instanceof Player ? 557169096 : 1265737109) {
                  case 557169096:
                     Player var5 = (Player)var1;
                     switch (-1328749503) {
                        case -1328749503:
                           ClanPlayer var6 = this.playerManager.getPlayer(var5);
                           switch (var6 == null ? -1386019549 : 340465329) {
                              case -1386019549:
                                 return Collections.emptyList();
                              case 340465329:
                                 ArrayList var7 = new ArrayList();
                                 switch (var4.length == -99784818 + 99784819 ? 1400428421 : -1934142903) {
                                    case -1934142903:
                                       switch (var4.length == -109293194 + 109293196 ? -1530931796 : 645241632) {
                                          case -1530931796:
                                             switch (!var6.hasClan() ? 1321371744 : -614336595) {
                                                case -614336595:
                                                   int var9;
                                                   String var8 = var4[(12489760 ^ -12489760) + ((12489760 & -12489760) << 1)];
                                                   var9 = (145570618 ^ -145570619) + ((145570618 & -145570619) << 1);
                                                   label258:
                                                   switch (var8.hashCode()) {
                                                      case -1183699191:
                                                         switch (var8.equals(_str_ba8ded(17, -251380264)) ? 1113938959 : 1342679780) {
                                                            case 1113938959:
                                                               var9 = -1382606074 ^ -1382606073;
                                                               switch (2001052653) {
                                                                  case 2001052653:
                                                                     break label258;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1342679780:
                                                               break label258;
                                                            default:
                                                               throw null;
                                                         }
                                                      case -980110702:
                                                         switch (var8.equals(_str_ba8ded(19, -827156370)) ? 1106162159 : 1666229302) {
                                                            case 1106162159:
                                                               var9 = -222667265 + 222667269;
                                                            case 1666229302:
                                                               break label258;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 3208415:
                                                         switch (var8.equals(_str_ba8ded(14, -677002284)) ? 2083113783 : 1471272029) {
                                                            case 1471272029:
                                                               break label258;
                                                            case 2083113783:
                                                               var9 = -69505494 + 69505497;
                                                               switch (1516035825) {
                                                                  case 1516035825:
                                                                     break label258;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 3291718:
                                                         switch (var8.equals(_str_ba8ded(18, 1867218602)) ? 1359112451 : 1636821781) {
                                                            case 1359112451:
                                                               var9 = 2004420421 ^ 2004420423;
                                                               switch (-1393320573) {
                                                                  case -1393320573:
                                                                     break label258;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1636821781:
                                                               break label258;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1550547818:
                                                         switch (var8.equals(_str_ba8ded(16, -1814252937)) ? 69770830 : 1226005046) {
                                                            case 69770830:
                                                               var9 = -231695924 + 231695924;
                                                               switch (1530599996) {
                                                                  case 1530599996:
                                                                     break;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1226005046:
                                                               break;
                                                            default:
                                                               throw null;
                                                         }
                                                   }

                                                   switch (var9) {
                                                      case 0:
                                                         var7.addAll(var6.getClan().getAvailableClanHomeNames());
                                                         switch (203840385) {
                                                            case 203840385:
                                                               return (List<String>)StringUtil.copyPartialMatches(
                                                                  var4[(81293073 ^ -81293072) + ((81293073 & -81293072) << 1)], var7, new ArrayList()
                                                               );
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1:
                                                         List var10 = Bukkit.getOnlinePlayers()
                                                            .stream()
                                                            .filter(_jvm_bridge_32(this))
                                                            .map(_jvm_bridge_33())
                                                            .collect(Collectors.toList());
                                                         var7.addAll(var10);
                                                         switch (1439455905) {
                                                            case 1439455905:
                                                               return (List<String>)StringUtil.copyPartialMatches(
                                                                  var4[(81293073 ^ -81293072) + ((81293073 & -81293072) << 1)], var7, new ArrayList()
                                                               );
                                                            default:
                                                               throw null;
                                                         }
                                                      case 2:
                                                         List var11 = var6.getClan().getMembers().stream().map(_jvm_bridge_34()).collect(Collectors.toList());
                                                         var7.addAll(var11);
                                                         switch (-1534331234) {
                                                            case -1534331234:
                                                               return (List<String>)StringUtil.copyPartialMatches(
                                                                  var4[(81293073 ^ -81293072) + ((81293073 & -81293072) << 1)], var7, new ArrayList()
                                                               );
                                                            default:
                                                               throw null;
                                                         }
                                                      case 3:
                                                         List var12 = var6.getAvailableClanHomes()
                                                            .stream()
                                                            .filter(_jvm_bridge_35(var6))
                                                            .collect(Collectors.toList());
                                                         var7.addAll(var12);
                                                         switch (1875992528) {
                                                            case 1875992528:
                                                               return (List<String>)StringUtil.copyPartialMatches(
                                                                  var4[(81293073 ^ -81293072) + ((81293073 & -81293072) << 1)], var7, new ArrayList()
                                                               );
                                                            default:
                                                               throw null;
                                                         }
                                                      case 4:
                                                         List var13 = var6.getClan()
                                                            .getMembers()
                                                            .stream()
                                                            .map(_jvm_bridge_36())
                                                            .map(_jvm_bridge_37())
                                                            .collect(Collectors.toList());
                                                         var7.addAll(var13);
                                                   }

                                                   return (List<String>)StringUtil.copyPartialMatches(
                                                      var4[(81293073 ^ -81293072) + ((81293073 & -81293072) << 1)], var7, new ArrayList()
                                                   );
                                                case 1321371744:
                                                   return Collections.emptyList();
                                                default:
                                                   throw null;
                                             }
                                          case 645241632:
                                             return Collections.emptyList();
                                          default:
                                             throw null;
                                       }
                                    case 1400428421:
                                       var7.add(_str_ba8ded(0, 1890364740));
                                       var7.add(_str_ba8ded(1, -291786789));
                                       switch (var6.getClan() == null ? 1331127022 : -595903346) {
                                          case -595903346:
                                             var7.add(_str_ba8ded(3, -1442124980));
                                             var7.addAll(
                                                List.of(
                                                   _str_ba8ded(4, 141676317), _str_ba8ded(5, 1740223499), _str_ba8ded(6, -975124601), _str_ba8ded(7, 589863535)
                                                )
                                             );
                                             var7.add(_str_ba8ded(8, -2129114136));
                                             switch (var6.hasPermission(ClanPermission.CHECK_BALANCE) ? 79448676 : 1008608355) {
                                                case 79448676:
                                                   var7.add(_str_ba8ded(9, -10501100));
                                                case 1008608355:
                                                   switch (var6.hasPermission(ClanPermission.DEPOSIT_MONEY) ? 1508100518 : -2058492803) {
                                                      case 1508100518:
                                                         var7.add(_str_ba8ded(10, 1585934774));
                                                      case -2058492803:
                                                         switch (var6.hasPermission(ClanPermission.WITHDRAW_MONEY) ? -851668612 : -1502336011) {
                                                            case -851668612:
                                                               var7.add(_str_ba8ded(11, -1127312009));
                                                            case -1502336011:
                                                               switch (var6.hasPermission(ClanPermission.TOGGLE_PVP_MODE) ? -1838250525 : 1061906685) {
                                                                  case -1838250525:
                                                                     var7.add(_str_ba8ded(12, 439772234));
                                                                  case 1061906685:
                                                                     switch (var6.hasPermission(ClanPermission.USE_INVENTORY) ? -747996464 : 1328058875) {
                                                                        case -747996464:
                                                                           var7.add(_str_ba8ded(13, 2021544074));
                                                                        case 1328058875:
                                                                           var7.add(_str_ba8ded(14, -677002284));
                                                                           switch (var6.hasPermission(ClanPermission.ADD_HOME_POINT) ? 1515775562 : -1965555295) {
                                                                              case 1515775562:
                                                                                 var7.add(_str_ba8ded(15, 904738637));
                                                                              case -1965555295:
                                                                                 switch (var6.hasPermission(ClanPermission.REMOVE_HOME_POINT)
                                                                                    ? -87479143
                                                                                    : -1532535234) {
                                                                                    case -87479143:
                                                                                       var7.add(_str_ba8ded(16, -1814252937));
                                                                                    case -1532535234:
                                                                                       switch (var6.hasPermission(ClanPermission.INVITE_MEMBERS)
                                                                                          ? 1740798623
                                                                                          : -206492077) {
                                                                                          case 1740798623:
                                                                                             var7.add(_str_ba8ded(17, -251380264));
                                                                                          case -206492077:
                                                                                             switch (var6.hasPermission(ClanPermission.KICK_MEMBERS)
                                                                                                ? -699688863
                                                                                                : -338695413) {
                                                                                                case -699688863:
                                                                                                   var7.add(_str_ba8ded(18, 1867218602));
                                                                                                case -338695413:
                                                                                                   switch (var6.hasPermission(ClanPermission.CHANGE_PREFIX)
                                                                                                      ? 990362121
                                                                                                      : -168938636) {
                                                                                                      case 990362121:
                                                                                                         var7.add(_str_ba8ded(19, -827156370));
                                                                                                      case -168938636:
                                                                                                         switch (var6.hasPermission(
                                                                                                               ClanPermission.CHANGE_CLAN_NAME
                                                                                                            )
                                                                                                            ? -441002285
                                                                                                            : -455763565) {
                                                                                                            case -441002285:
                                                                                                               var7.add(_str_ba8ded(20, 754617171));
                                                                                                            case -455763565:
                                                                                                               switch (var6.isClanOwner()
                                                                                                                  ? -858527420
                                                                                                                  : 1491767127) {
                                                                                                                  case -858527420:
                                                                                                                     var7.add(_str_ba8ded(21, -1977551607));
                                                                                                                  case 1491767127:
                                                                                                                     var7.add(_str_ba8ded(22, -395778484));
                                                                                                                     switch (_jvm_bridge_31(this.clansConfig)
                                                                                                                        ? -1905516358
                                                                                                                        : -1563579517) {
                                                                                                                        case -1905516358:
                                                                                                                           var7.add(_str_ba8ded(23, 1180159174));
                                                                                                                           return (List<String>)StringUtil.copyPartialMatches(
                                                                                                                              var4[-190711235 + 190711235],
                                                                                                                              new LinkedHashSet(var7),
                                                                                                                              new ArrayList()
                                                                                                                           );
                                                                                                                        case -1563579517:
                                                                                                                           return (List<String>)StringUtil.copyPartialMatches(
                                                                                                                              var4[-190711235 + 190711235],
                                                                                                                              new LinkedHashSet(var7),
                                                                                                                              new ArrayList()
                                                                                                                           );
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
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case 1331127022:
                                             var7.add(_str_ba8ded(2, 1287867094));
                                             switch (454429753) {
                                                case 454429753:
                                                   return (List<String>)StringUtil.copyPartialMatches(
                                                      var4[-190711235 + 190711235], new LinkedHashSet(var7), new ArrayList()
                                                   );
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
                  case 1265737109:
                     return Collections.emptyList();
                  default:
                     throw null;
               }
            case -948132241:
               throw null;
            default:
               throw null;
         }
      }

      private static boolean _native_api_21(ClanPlayer var0, String var1) {
         switch ((1115 * 1116 & 1) != 0 ? 909116910 : -696920710) {
            case -696920710:
               return var0.getClan().hasHome(var1);
            case 909116910:
               throw null;
            default:
               throw null;
         }
      }

      private static String _native_api_22(String var0) {
         switch ((1627 * 1628 & 1) != 0 ? -1607861234 : 809572124) {
            case -1607861234:
               throw null;
            case 809572124:
               Object var1 = Bukkit.getPlayer(var0);
               switch (var1 == null ? 944848798 : 4062389) {
                  case 944848798:
                     var1 = Bukkit.getOfflinePlayer(var0);
                  case 4062389:
                     return var1.getName();
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private boolean _native_api_23(Player var1) {
         switch ((7877 * 7878 & 1) != 0 ? -2101886763 : -1766231501) {
            case -2101886763:
               throw null;
            case -1766231501:
               ClanPlayer var2 = this.playerManager.getPlayer(var1);

               return ((switch (var2 != null ? -1950437814 : 1581847507) {
                  case -1950437814 -> {
                     switch (!var2.hasClan() ? 953578387 : -362539083) {
                        case -362539083:
                           break;
                        case 953578387:
                           yield -544242814 ^ -544242813;
                           switch (1946826433) {
                              case 1946826433:
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case 1581847507 -> 1845980090 ^ 1845980090;
                  default -> throw null;
               }) != 0);
            default:
               throw null;
         }
      }

      private static Predicate _jvm_bridge_24(CommandClan.CommandClanTabCompleter var0) {
         return var1 -> this._native_api_23(var1);
      }

      private static Function _jvm_bridge_25() {
         return Player::getName;
      }

      private static Function _jvm_bridge_26() {
         return var0 -> _native_api_22(var0);
      }

      private static Predicate _jvm_bridge_27(ClanPlayer var0) {
         return var1 -> _native_api_21(var0, var1);
      }

      private static Function _jvm_bridge_28() {
         return Bukkit::getOfflinePlayer;
      }

      private static Function _jvm_bridge_29() {
         return OfflinePlayer::getName;
      }

      private static void _native_clinit_30() {
         _c_30ba9e = new String[30];
         _b_6fb7dd = new byte[30][];
         _str_chunk_0();
         _str_chunk_1();
         _sec_730f13();
      }

      private static boolean _jvm_bridge_31(ClansConfig var0) {
         return var0.isLocateEnabled();
      }

      private static Predicate _jvm_bridge_32(CommandClan.CommandClanTabCompleter var0) {
         return _lambda_bridge_6(var0);
      }

      private static Function _jvm_bridge_33() {
         return _lambda_bridge_7();
      }

      private static Function _jvm_bridge_34() {
         return _lambda_bridge_8();
      }

      private static Predicate _jvm_bridge_35(ClanPlayer var0) {
         return _lambda_bridge_9(var0);
      }

      private static Function _jvm_bridge_36() {
         return _lambda_bridge_10();
      }

      private static Function _jvm_bridge_37() {
         return _lambda_bridge_11();
      }
   }
}
