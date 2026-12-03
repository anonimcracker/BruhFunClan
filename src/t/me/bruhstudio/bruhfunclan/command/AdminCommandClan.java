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
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.misc.ColorParser;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import net.md_5.bungee.api.ChatColor;
import net.milkbowl.vault.economy.Economy;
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
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;
import t.me.bruhstudio.bruhfunclan.menu.ClanKickConfirmationMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanMenuManager;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class AdminCommandClan implements CommandExecutor {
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
   private Map<UUID, Map<UUID, Map<UUID, Runnable>>> invites;
   private GlowUpdater glowUpdater;
   private JdbiExecutor executor;
   private ClanKickConfirmationMenu kickConfirmation;
   private DecimalFormat decimalFormat;
   private AdminCommandClan.AdminCommandClanTabCompleter adminCommandClanTabCompleter;
   private static String[] _c_a4e148;
   private static byte[][] _b_6b8709;

   public AdminCommandClan(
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
      this.adminCommandClanTabCompleter = new AdminCommandClan.AdminCommandClanTabCompleter(var4, var5, var9);
      var1.getCommand(
            new String(
               new char[]{
                  (char)('\ue2fe' ^ '\ue29d'),
                  (char)(31063 ^ 31035),
                  (char)(20774 ^ 20807),
                  (char)(6332 ^ 6354),
                  (char)('쩰' ^ '쩝'),
                  (char)(17165 ^ 17260),
                  (char)('뛶' ^ '뚒'),
                  (char)('靣' ^ '霎'),
                  (char)(16500 ^ 16413),
                  (char)('챾' ^ '찐')
               }
            )
         )
         .setExecutor(this);
      var1.getCommand(
            new String(
               new char[]{
                  (char)(13755 ^ 13784),
                  (char)(30212 ^ 30312),
                  (char)(16225 ^ 16128),
                  (char)('輀' ^ '轮'),
                  (char)(12658 ^ 12639),
                  (char)('蓫' ^ '蒊'),
                  (char)('饤' ^ '餀'),
                  (char)(16046 ^ 16067),
                  (char)('튘' ^ '틱'),
                  (char)('핰' ^ '픞')
               }
            )
         )
         .setTabCompleter(this.adminCommandClanTabCompleter);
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
      this._native_api_67(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public boolean onCommand(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      return this._native_api_68(var1, var2, var3, var4);
   }

   private void sendUsage(Player var1) {
      this._native_api_69(var1);
   }

   private void commandMenuHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_70(var1, var2, var3);
   }

   private void commandStorageHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_71(var1, var2, var3);
   }

   private void commandInvestHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_72(var1, var2, var3);
   }

   private void commandWithdrawHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_73(var1, var2, var3);
   }

   private void commandHomeHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_74(var1, var2, var3);
   }

   private void commandSetHomeHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_75(var1, var2, var3);
   }

   private void commandDelHomeHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_76(var1, var2, var3);
   }

   private void commandKickHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_77(var1, var2, var3);
   }

   private void commandPrefixHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_78(var1, var2, var3);
   }

   public void commandDisbandHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_79(var1, var2, var3);
   }

   private void commandRenameHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_80(var1, var2, var3);
   }

   private void commandGlowHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_81(var1, var2, var3);
   }

   private void commandInfoHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_82(var1, var2, var3);
   }

   private void commandPvpHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_83(var1, var2, var3);
   }

   private void commandInviteHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_84(var1, var2, var3);
   }

   private void commandMoneyHandler(Player var1, Clan var2, String[] var3) {
      this._native_api_85(var1, var2, var3);
   }

   private Set<ChatColor> getColorsOfString(String var1) {
      return this._native_api_86(var1);
   }

   private static ExtensionCallback _lambda_bridge_37(AdminCommandClan var0, String var1, CompletableFuture var2) {
      switch ((4783 * 4784 & 1) != 0 ? -1826949437 : -470938186) {
         case -1826949437:
            throw null;
         case -470938186:
            return _jvm_bridge_103(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_38(LocalPlayer var0) {
      return _jvm_bridge_104(var0);
   }

   private static Function _lambda_bridge_39() {
      return _jvm_bridge_105();
   }

   private static Predicate _lambda_bridge_40(String[] var0) {
      return _jvm_bridge_106(var0);
   }

   private static ExtensionConsumer _lambda_bridge_41(String var0, String var1) {
      switch ((4932 * 4933 & 1) != 0 ? 361480754 : 710750229) {
         case 361480754:
            throw null;
         case 710750229:
            return _jvm_bridge_107(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_42(AdminCommandClan var0, Clan var1) {
      switch ((5406 * 5407 & 1) != 0 ? -977079340 : 1692543204) {
         case -977079340:
            throw null;
         case 1692543204:
            return _jvm_bridge_108(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_43() {
      return _jvm_bridge_109();
   }

   private static Predicate _lambda_bridge_44() {
      return _jvm_bridge_110();
   }

   private static Function _lambda_bridge_45() {
      return _jvm_bridge_111();
   }

   private static ExtensionCallback _lambda_bridge_46(String var0) {
      return _jvm_bridge_112(var0);
   }

   private static Consumer _lambda_bridge_47(AdminCommandClan var0, Player var1, String var2, Clan var3) {
      switch ((8975 * 8976 & 1) != 0 ? -1474324563 : 121709267) {
         case -1474324563:
            throw null;
         case 121709267:
            return _jvm_bridge_113(var0, var1, var2, var3);
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_48(AdminCommandClan var0, Clan var1) {
      switch ((5341 * 5342 & 1) != 0 ? 1302871333 : -582311784) {
         case -582311784:
            return _jvm_bridge_114(var0, var1);
         case 1302871333:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_49(Player var0) {
      return _jvm_bridge_115(var0);
   }

   private static Consumer _lambda_bridge_50(Player var0) {
      return _jvm_bridge_116(var0);
   }

   private static Function _lambda_bridge_51() {
      return _jvm_bridge_117();
   }

   private static Function _lambda_bridge_52(AdminCommandClan var0, Clan var1) {
      switch ((2062 * 2063 & 1) != 0 ? -204873295 : -999077080) {
         case -999077080:
            return _jvm_bridge_118(var0, var1);
         case -204873295:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_53(AdminCommandClan var0, ArrayList var1, Clan var2, int var3, String var4) {
      switch ((638 * 639 & 1) != 0 ? 641412368 : 1432752675) {
         case 641412368:
            throw null;
         case 1432752675:
            return _jvm_bridge_119(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_54(OfflinePlayer var0) {
      return _jvm_bridge_120(var0);
   }

   private static void _sec_9d0843() {
   }

   static {
      _native_clinit_121();
   }

   private static String _str_b43be7(int var0, int var1) {
      String var2 = _c_a4e148[var0];
      switch (var2 != null ? 56773978 : -1489063199) {
         case -1489063199:
            byte[] var3 = _b_6b8709[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -14,
               -89,
               88,
               -123,
               -95,
               119,
               89,
               -109,
               -90,
               -65,
               -86,
               14,
               -12,
               -116,
               15,
               31,
               70,
               87,
               72,
               14,
               36,
               -80,
               -97,
               120,
               -35,
               112,
               -59,
               -3,
               87,
               -68,
               121,
               8
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1207032125 : -1138193004) {
                  case -1207032125:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1214179050) {
                        case 1214179050:
                           continue;
                        default:
                           throw null;
                     }
                  case -1138193004:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a4e148[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 56773978:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6b8709[0] = new byte[]{85, -13, -96, -37, 22, 97, -95, -57, 15, -18, 93};
      _b_6b8709[1] = new byte[]{-104, -68, -124, 68, -40, 109};
      _b_6b8709[2] = new byte[]{-126, -66, -64, -3, -64, 110, -61};
      _b_6b8709[3] = new byte[]{99, -65, 6, 1, 126, 98, 2, 20, 61, -91, -69, -106, 99, -108, 95, -108, -48, 14, 2, -105, -73, -93, -59};
      _b_6b8709[4] = new byte[]{27, -107, 124, -93, 6, 72, 120, -74, 69, -113, -63, 52, 27, -66, 37, 54, -88, 108, 105};
      _b_6b8709[5] = new byte[]{-30, 111, -73, -52, -1, -78, -77, -39, -68, 117, 10, 74, -24, 70, -11, 74, 90, -97, -21, 92, 36, 117, 118, 58};
      _b_6b8709[6] = new byte[]{-67, -103, -19, 110, -96, 68, -23, 123, -29, -125, 80, -24, -76, -65, -75, -73, 4, 106, -24, -90, 110, -115, 62, -109, -107};
      _b_6b8709[7] = new byte[]{62, 63, 42, -109};
      _b_6b8709[8] = new byte[]{20, 26, 20, 54, 85, -39, 31};
      _b_6b8709[9] = new byte[]{-114, 80, 69, 95, -57, -102};
      _b_6b8709[10] = new byte[]{-55, 95, -98, -13, -119, -108, -118, -6};
      _b_6b8709[11] = new byte[]{100, -89, -50, 28};
      _b_6b8709[12] = new byte[]{-91, 24, 45, -73, -22, -64, 61};
      _b_6b8709[13] = new byte[]{-71, 108, 126, -43, -31, -76, 118};
      _b_6b8709[14] = new byte[]{75, 107, -85, 121};
   }

   private static void _str_chunk_1() {
      _b_6b8709[15] = new byte[]{44, -28, -28, -106, 102, 62};
      _b_6b8709[16] = new byte[]{7, -98, -39, 55, 75, 78};
      _b_6b8709[17] = new byte[]{-42, 2, 28, 86, -128, -43, 10};
      _b_6b8709[18] = new byte[]{-118, -50, 72, -35};
      _b_6b8709[19] = new byte[]{-47, -28, -71, 100};
      _b_6b8709[20] = new byte[]{100, -109, -26};
      _b_6b8709[21] = new byte[]{-106, 27, 58, 38, -40, -64};
      _b_6b8709[22] = new byte[]{-117, -94, 107, 72, -52};
      _b_6b8709[23] = new byte[]{108, 58, 90, -19, 113, -25, 94, -8, 50, 32, -25, 97, 103, 11, 9, 106, -49, -120, 67, 109, -75, 49};
      _b_6b8709[24] = new byte[]{
         9,
         -62,
         -107,
         14,
         20,
         31,
         -111,
         27,
         87,
         -40,
         40,
         -126,
         2,
         -13,
         -58,
         -119,
         -86,
         112,
         -123,
         -103,
         -37,
         -52,
         94,
         -8,
         43,
         13,
         68,
         113,
         -68,
         -104,
         -69,
         -126,
         30,
         -125,
         -102,
         21,
         84,
         28,
         -112,
         4
      };
      _b_6b8709[25] = new byte[]{-93, 4, -60, -80, -80, -50, -33, -11};
      _b_6b8709[26] = new byte[]{
         -69,
         -98,
         2,
         -54,
         -90,
         67,
         6,
         -33,
         -27,
         -124,
         -65,
         70,
         -80,
         -81,
         81,
         77,
         24,
         44,
         18,
         93,
         105,
         -112,
         -55,
         60,
         -103,
         81,
         -45,
         -79,
         28,
         -102,
         54,
         4,
         -70,
         -105,
         78,
         -44,
         -28,
         81,
         11,
         -58,
         -27,
         -100,
         -12
      };
      _b_6b8709[27] = new byte[]{
         80,
         79,
         120,
         116,
         77,
         -110,
         124,
         97,
         14,
         85,
         -59,
         -8,
         91,
         126,
         43,
         -13,
         -13,
         -3,
         103,
         -2,
         -111,
         25,
         -69,
         -119,
         115,
         -127,
         -29,
         10,
         -69,
         85,
         87,
         -7,
         86,
         90
      };
      _b_6b8709[28] = new byte[]{
         38,
         -56,
         -77,
         -107,
         59,
         21,
         -73,
         -128,
         120,
         -46,
         14,
         25,
         45,
         -7,
         -32,
         18,
         -123,
         122,
         -83,
         5,
         -25,
         -98,
         122,
         96,
         71,
         17,
         46,
         -17,
         -127,
         -47,
         -112,
         19,
         104,
         -56,
         -69,
         -106,
         127,
         0
      };
      _b_6b8709[29] = new byte[]{
         45, -21, -23, 55, 48, 54, -19, 34, 115, -15, 84, -69, 38, -38, -70, -80, -114, 89, -11, -77, -32, -67, 45, -59, 13, 49, 123, 66, -114
      };
   }

   private static void _str_chunk_2() {
      _b_6b8709[30] = new byte[]{51, -125, 32, 71, 26, 92, 33, 69, 35, -104, -48, -47, 53};
      _b_6b8709[31] = new byte[]{
         5, 25, 22, -13, 24, -60, 18, -26, 91, 3, -85, 127, 14, 40, 69, 116, -90, -85, 4, 122, -47, 12, -99, 13, 44, -47, -103, -124, -92, 11
      };
      _b_6b8709[32] = new byte[]{21, -46, 76, 18, 26, 23, 83, 58, 10, -37, -65, -99, 19};
      _b_6b8709[33] = new byte[]{
         14, -56, -122, -66, 19, 21, -126, -85, 80, -46, 59, 50, 5, -7, -43, 57, -83, 122, -107, 58, -41, -46, 78, 78, 39, 94, 23, -51, -69, -52, -89, 58, 8
      };
      _b_6b8709[34] = new byte[]{-124, 95, -2, -38, -109, -125, -3, -59, -48};
      _b_6b8709[35] = new byte[]{19, 12, 52, 122, 14, -47, 48, 111, 77, 22, -119, -24, 31, 63, 106, -22, -74, -15, 50, -79, -50, 18, -2, -103};
      _b_6b8709[36] = new byte[]{
         -25,
         -68,
         111,
         -28,
         -6,
         97,
         107,
         -15,
         -71,
         -90,
         -46,
         118,
         -21,
         -113,
         49,
         116,
         66,
         65,
         105,
         47,
         51,
         -75,
         -82,
         2,
         -58,
         98,
         -3,
         -122,
         12,
         -94,
         92,
         42,
         -22,
         -65,
         122,
         -89,
         -71,
         117,
         98,
         -2,
         -75,
         -70
      };
      _b_6b8709[37] = new byte[]{112, -19, -84, 31, 110, 46, -74, 28, 118, -89};
      _b_6b8709[38] = new byte[]{
         78,
         15,
         -100,
         -89,
         83,
         -46,
         -104,
         -78,
         16,
         21,
         33,
         53,
         66,
         60,
         -62,
         55,
         -21,
         -14,
         -102,
         108,
         -102,
         6,
         93,
         65,
         111,
         -47,
         14,
         -59,
         -91,
         21,
         -67,
         55,
         89,
         78,
         -97,
         -84,
         83,
         -61,
         -109,
         -84,
         16,
         15,
         102,
         52,
         78
      };
      _b_6b8709[39] = new byte[]{
         -37,
         -44,
         -43,
         -63,
         -58,
         9,
         -47,
         -44,
         -123,
         -50,
         104,
         83,
         -41,
         -25,
         -117,
         81,
         126,
         41,
         -45,
         10,
         0,
         -64,
         7,
         127,
         -14,
         1,
         70,
         -94,
         122,
         -53,
         -72,
         79,
         -41,
         -42,
         -47,
         -42
      };
      _b_6b8709[40] = new byte[]{
         -78, 90, 13, 99, -81, -121, 9, 118, -20, 64, -80, -15, -66, 105, 83, -13, 23, -89, 11, -88, 100, 77, -54, -98, -45, -116, -108, 6, 7, 76, 42, -27
      };
      _b_6b8709[41] = new byte[]{97, 103, 76, -114, 114, -128, 76, -108, 125, 114, -12};
   }

   private static void _str_chunk_3() {
      _b_6b8709[42] = new byte[]{-42, -20, -69, 46, -53, 49, -65, 59, -120, -10, 6, -93, -36, -58, -24, -12, 114, 5, -87, -88, 6, -28, 110};
      _b_6b8709[43] = new byte[]{-64, -54, -13, 72, -35, 23, -9, 93, -98, -48, 78, -34, -64, -7, -24, -44, 120, 59, -25, -125, 29, -44, 57, -85};
      _b_6b8709[44] = new byte[]{
         -50,
         2,
         41,
         -22,
         -45,
         -33,
         45,
         -1,
         -112,
         24,
         -108,
         124,
         -50,
         49,
         50,
         118,
         118,
         -13,
         61,
         33,
         21,
         22,
         -5,
         84,
         -16,
         -36,
         -78,
         -107,
         103,
         27,
         68,
         100,
         -56,
         3,
         42,
         -31,
         -116
      };
      _b_6b8709[45] = new byte[]{
         52, 29, 97, 20, 41, -64, 101, 1, 106, 7, -36, -126, 52, 46, 122, -120, -116, -20, 117, -33, -18, 19, -77, -86, 23, -64, -80, 106, -99, 7, 68, -124
      };
      _b_6b8709[46] = new byte[]{
         72, 36, 86, -74, 85, -7, 82, -93, 22, 62, -21, 32, 72, 23, 77, 42, -16, -43, 66, 125, -98, 51, -111, 75, 41, -14, -49, -45, -3, 50, 113, 48
      };
      _b_6b8709[47] = new byte[]{
         -98, 11, -114, -41, -125, -42, -118, -62, -64, 17, 51, 65, -98, 56, -107, 75, 38, -6, -102, 28, 68, 28, 76, 105, -66, -33, 17, -96, 44, 21, -95, 90
      };
      _b_6b8709[48] = new byte[]{-85, -86, -125};
      _b_6b8709[49] = new byte[]{24, -103, 122};
      _b_6b8709[50] = new byte[]{102, 18, 48};
      _b_6b8709[51] = new byte[]{-38, -4, -81, 94, -57, 33, -85, 75, -124, -26, 18, -33, -38, -41, -76, -62, 98, 13, -69, -107, 28, -14, 106, -82, -13, 52, 32};
      _b_6b8709[52] = new byte[]{
         -55,
         67,
         -27,
         -8,
         -44,
         -98,
         -31,
         -19,
         -105,
         89,
         88,
         109,
         -34,
         97,
         -75,
         101,
         102,
         -15,
         -28,
         113,
         29,
         65,
         38,
         25,
         -88,
         -106,
         118,
         -102,
         34,
         82,
         -54,
         110,
         -60,
         75,
         -31,
         -14
      };
      _b_6b8709[53] = new byte[]{-67, -114, -36, 26, -96, 83, -40, 15, -29, -108, 97, -113, -86, -84, -116, -121, 18, 60, -34, -118, 107, -106, 31, -6, -126};
      _b_6b8709[54] = new byte[]{-23, -27, 6, -113, -7, 44, 13, -39};
   }

   private static void _str_chunk_4() {
      _b_6b8709[55] = new byte[]{79, 1, 77, 38, 82, -36, 73, 51, 17, 27, -16, -89, 67, 53, 25, -77, -10, -7, 18, -80, -113, 25, -120, -48, 112, -55};
      _b_6b8709[56] = new byte[]{-86, -70, -126, 71, -73, 103, -122, 82, -12, -96, 63, -48, -86, -109, -43, -34, 24, 8, -101, -57, 115, -79};
      _b_6b8709[57] = new byte[]{
         -88, 85, -6, -31, -75, -120, -2, -12, -10, 79, 71, 118, -88, 124, -83, 120, 26, -25, -27, 101, 112, 75, 113, 27, -105, -61, 117, -97, 1, 80, -50
      };
      _b_6b8709[58] = new byte[]{56, -77, 48, 0, 43, 40};
      _b_6b8709[59] = new byte[]{-106, -84, 99, -83, -65, 127, 106, -72, -126, -122, -108, 45, -37, -115, 41, 49, 34};
      _b_6b8709[60] = new byte[]{
         36,
         -35,
         -96,
         -50,
         57,
         0,
         -92,
         -37,
         122,
         -57,
         29,
         89,
         36,
         -12,
         -9,
         87,
         -106,
         111,
         -66,
         94,
         -27,
         -117,
         105,
         59,
         69,
         20,
         57,
         -74,
         -125,
         -57,
         -123,
         0,
         43,
         -44,
         -81,
         -57,
         96,
         9
      };
      _b_6b8709[61] = new byte[]{-35, 93, -100, 104, -54, -110, -99, 79, -64, 82, 101, -22, -118, 108, -117};
      _b_6b8709[62] = new byte[]{
         -64, 37, -50, -118, -35, -8, -54, -97, -98, 63, 115, 29, -64, 12, -103, 19, 114, -105, -47, 14, 24, 59, 69, 112, -1, -77, 94, -13, 104, 53
      };
      _b_6b8709[63] = new byte[]{108, -8, 7, 34, 69, 43, 6, 33, 120, -46, -8, -76, 33, -39, 69, -88, -40};
      _b_6b8709[64] = new byte[]{72, -116, 93};
      _b_6b8709[65] = new byte[]{-38};
      _b_6b8709[66] = new byte[]{
         95,
         -93,
         -17,
         17,
         66,
         126,
         -21,
         4,
         1,
         -71,
         82,
         -122,
         95,
         -118,
         -72,
         -120,
         -19,
         17,
         -21,
         -102,
         -117,
         -82,
         40,
         -21,
         127,
         121,
         113,
         107,
         -4,
         -7,
         -52,
         -99,
         80,
         -96,
         -4,
         12
      };
      _b_6b8709[67] = new byte[]{-81, 86, 42, -68, -81, -110, 44, -89, -65, 89, -38, 51, -45, 107, 124, 43, 81, -95, 39, 115};
      _b_6b8709[68] = new byte[]{-48, 43, 29, -35, -51, -10, 25, -56, -114, 49, -96, 95, -39, 3, 92, 7};
   }

   private static void _str_chunk_5() {
      _b_6b8709[69] = new byte[]{-55, 114, 82, 127, -44, -81, 86, 106, -105, 104, -17, -22, -38, 69, 74, -17, 119, -99, 66, -8, 16, 108, -112};
      _b_6b8709[70] = new byte[]{
         111, 114, -118, -104, 114, -81, -114, -115, 49, 104, 55, 20, 100, 67, -43, 24, -35, -64, -106, 28, -94, 36, 65, 110, 78, -85, 19, -4, -38
      };
      _b_6b8709[71] = new byte[]{-23, 74, -44, 61, -89, -111, -115, 35, -73, 95, 53, -81, -14, 34, -106, -94, 85, -70, -97, -78, 51, 64, 22, -56, -56, -106};
      _b_6b8709[72] = new byte[]{
         -115,
         33,
         58,
         -92,
         -112,
         -4,
         62,
         -79,
         -45,
         59,
         -121,
         40,
         -122,
         16,
         101,
         36,
         63,
         -109,
         59,
         45,
         89,
         35,
         -7,
         69,
         -20,
         -12,
         -87,
         -58,
         102,
         48,
         21,
         50,
         -128,
         41,
         62,
         -82
      };
      _b_6b8709[73] = new byte[]{
         35, 121, 112, -58, 62, -92, 116, -45, 125, 99, -51, 78, 41, 80, 35, 75, -38, -120, 96, 91, -69, 96, -73, 57, 14, -84, -17, -75
      };
      _b_6b8709[74] = new byte[]{-61, 105, -90, 104, -37, -123, -89, 105, -34, 55};
      _b_6b8709[75] = new byte[]{77, 93, -20, -114, 85, -79, -29, -104, 80, 71, 28, 7, 11, 48};
      _b_6b8709[76] = new byte[]{-9, 106, -43, 44, -17, -122, -35, 35, -10, 52};
      _b_6b8709[77] = new byte[]{101, 12, 3, 66, 125, -32, 3, 80, 121, 21, -8, -38, 53, 97};
      _b_6b8709[78] = new byte[]{-1, 34, 70, -17, -31, -18, 84, -14, -82, 63, -83, 36, -2, 0, 22, 122, 93, -46, 67, 39, 60, 56, -116, 9, -42};
      _b_6b8709[79] = new byte[]{-51, -20, -23, 61};
      _b_6b8709[80] = new byte[]{-54, 93, -96, -103, -103, -115, -16};
      _b_6b8709[81] = new byte[]{
         -29, 18, 44, -44, -2, -49, 40, -63, -67, 8, -111, 67, -29, 59, 123, 77, 81, -96, 62, 93, 55, 7, -89, 42, -54, -38, -93, -93, 66, 0
      };
      _b_6b8709[82] = new byte[]{-111, -3, 104, 121, -119, 17, 107, 111, -115, -29, -45};
      _b_6b8709[83] = new byte[]{-103, -106, 92, -112, -124, 75, 88, -123, -57, -116, -31, 7, -103, -65, 11, 9, 43, 36, 94, 0, 79, -114, -97, 112, -90};
   }

   private static void _str_chunk_6() {
      _b_6b8709[84] = new byte[]{26, 71, -108, 58, 10, -126, -98, 32, 1, 4, 107, -80, 70, 125};
      _b_6b8709[85] = new byte[]{-42, 67, -40, 84, -99, -105, -115, 66, -126, 78, 59, -47, -52, 96, -113, -34, 44, -76, -35, -33, 2, 64, 25, -91};
      _b_6b8709[86] = new byte[]{-68, 78, 16, -26, -84, -116, 7, -14, -75};
      _b_6b8709[87] = new byte[]{-36, -22, 127, 20, -64, 55, 125};
      _b_6b8709[88] = new byte[]{7, -64, -78, -73, 64};
      _b_6b8709[89] = new byte[]{-117, -62, -2, -36, -40, 19};
   }

   private void _native_api_67(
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
      switch ((959 * 960 & 1) != 0 ? 1795740827 : 473976215) {
         case 473976215:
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
            this.decimalFormat = new DecimalFormat(_jvm_bridge_122(this.lang), DecimalFormatSymbols.getInstance(Locale.ENGLISH));
            _jvm_bridge_123(this.adminCommandClanTabCompleter, var4, var5, var9);
            return;
         case 1795740827:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_68(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((5792 * 5793 & 1) != 0 ? -560501102 : -1518838831) {
         case -1518838831:
            switch (!var1.hasPermission(_str_b43be7(0, 815347908)) ? 560433249 : 227845559) {
               case 227845559:
                  switch (var4.length == 0 ? -312970096 : 177251111) {
                     case -312970096:
                        _jvm_bridge_124(this, (Player)var1);
                        return ((-266821673 + 266821674) != 0);
                     case 177251111:
                        int var6;
                        String var5 = var4[-114652082 + 114652082];
                        var6 = 1062030043 ^ -1062030044;
                        label381:
                        switch (var5.hashCode()) {
                           case -934641255:
                              switch (var5.equals(_str_b43be7(1, -1364165096)) ? 1662108900 : 1573026089) {
                                 case 1573026089:
                                    break label381;
                                 case 1662108900:
                                    var6 = -248913582 + 248913582;
                                    switch (-1205191642) {
                                       case -1205191642:
                                          break label381;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 951543133:
                              switch (var5.equals(_str_b43be7(2, 217478675)) ? 1541198036 : -283606648) {
                                 case -283606648:
                                    break;
                                 case 1541198036:
                                    var6 = (60387553 ^ -60387552) + ((60387553 & -60387552) << 1);
                                    break;
                                 default:
                                    throw null;
                              }
                        }

                        switch (var6) {
                           case 0:
                              switch (var4.length != (1502580593 ^ 1502580592) ? 613920779 : -1827575845) {
                                 case -1827575845:
                                    Iterator var12 = Bukkit.getOnlinePlayers().iterator();

                                    while (true) {
                                       switch (var12.hasNext() ? 500683773 : 1842521850) {
                                          case 500683773:
                                             Player var13 = (Player)var12.next();
                                             var13.closeInventory();
                                             switch (1500156244) {
                                                case 1500156244:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 1842521850:
                                             _jvm_bridge_128(_jvm_bridge_127());
                                             _jvm_bridge_130(var1, _jvm_bridge_129(this.lang, _str_b43be7(4, 1212505738)));
                                             return ((166115654 ^ 166115655) != 0);
                                          default:
                                             throw null;
                                       }
                                    }
                                 case 613920779:
                                    _jvm_bridge_126(var1, _jvm_bridge_125(this.lang, _str_b43be7(3, -364940046)));
                                    return (((85559174 ^ -85559173) + ((85559174 & -85559173) << 1)) != 0);
                                 default:
                                    throw null;
                              }
                           case 1:
                              switch (!(var1 instanceof Player) ? -1806282534 : 712088627) {
                                 case -1806282534:
                                    return ((-41792830 + 41792831) != 0);
                                 case 712088627:
                                    switch (var4.length < -91715549 + 91715551 ? 658541471 : 736199174) {
                                       case 658541471:
                                          _jvm_bridge_132(var1, _jvm_bridge_131(this.lang, _str_b43be7(5, 663659635)));
                                          return ((-2012102593 ^ -2012102594) != 0);
                                       case 736199174:
                                          String var7 = var4[-69570554 + 69570555];
                                          CompletableFuture var8 = new CompletableFuture();
                                          this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_133(this, var7, var8));
                                          Clan var9 = (Clan)var8.join();
                                          switch (var9 == null ? -1826561660 : 1738822888) {
                                             case -1826561660:
                                                _jvm_bridge_135(var1, _jvm_bridge_134(this.lang, _str_b43be7(6, -2049682900)));
                                                return (((75529425 ^ -75529424) + ((75529425 & -75529424) << 1)) != 0);
                                             case 1738822888:
                                                int var11;
                                                String var10 = var4[(165313194 ^ -165313192) + ((165313194 & -165313192) << 1)];
                                                var11 = (48650146 ^ -48650147) + ((48650146 & -48650147) << 1);
                                                label346:
                                                switch (var10.hashCode()) {
                                                   case -1884274053:
                                                      switch (var10.equals(_str_b43be7(8, -1054619243)) ? -558394115 : -2055634592) {
                                                         case -2055634592:
                                                            break label346;
                                                         case -558394115:
                                                            var11 = -138818285 ^ -138818286;
                                                            switch (-1461961151) {
                                                               case -1461961151:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case -1183703051:
                                                      switch (var10.equals(_str_b43be7(9, -1083467499)) ? -1962014772 : 1344257527) {
                                                         case -1962014772:
                                                            var11 = (107798869 ^ -107798867) + ((107798869 & -107798867) << 1);
                                                            switch (-1200526975) {
                                                               case -1200526975:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1344257527:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -1183699191:
                                                      switch (var10.equals(_str_b43be7(21, -904605171)) ? -2033881629 : -1257287390) {
                                                         case -2033881629:
                                                            var11 = -130227332 + 130227346;
                                                            switch (396266546) {
                                                               case 396266546:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -1257287390:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -980110702:
                                                      switch (var10.equals(_str_b43be7(15, 1977168302)) ? -1751697233 : 1262157085) {
                                                         case -1751697233:
                                                            var11 = (181412658 ^ -181412650) + ((181412658 & -181412650) << 1);
                                                            switch (837883531) {
                                                               case 837883531:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1262157085:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -940242166:
                                                      switch (var10.equals(_str_b43be7(10, 515019084)) ? -2036959301 : -1635895391) {
                                                         case -2036959301:
                                                            var11 = -253066358 + 253066361;
                                                            switch (-465647060) {
                                                               case -465647060:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -1635895391:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -934594754:
                                                      switch (var10.equals(_str_b43be7(16, -739287929)) ? -1575019885 : 1898904205) {
                                                         case -1575019885:
                                                            var11 = -142564640 + 142564649;
                                                            switch (-1790649508) {
                                                               case -1790649508:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1898904205:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 111402:
                                                      switch (var10.equals(_str_b43be7(20, 1825456870)) ? -1665770552 : -1541295532) {
                                                         case -1665770552:
                                                            var11 = -29935877 ^ -29935882;
                                                            switch (-1623813705) {
                                                               case -1623813705:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -1541295532:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3175821:
                                                      switch (var10.equals(_str_b43be7(18, 796853535)) ? -335280733 : -615606104) {
                                                         case -615606104:
                                                            break label346;
                                                         case -335280733:
                                                            var11 = (30316642 ^ -30316631) + ((30316642 & -30316631) << 1);
                                                            switch (-875240361) {
                                                               case -875240361:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3208415:
                                                      switch (var10.equals(_str_b43be7(11, -50630658)) ? -667309117 : 1905811419) {
                                                         case -667309117:
                                                            var11 = -211280996 + 211281000;
                                                            switch (-272674144) {
                                                               case -272674144:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1905811419:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3237038:
                                                      switch (var10.equals(_str_b43be7(19, -1903743670)) ? -2081920051 : 512635167) {
                                                         case -2081920051:
                                                            var11 = -1644437579 ^ -1644437575;
                                                            switch (1247576269) {
                                                               case 1247576269:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 512635167:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3291718:
                                                      switch (var10.equals(_str_b43be7(14, -1752128046)) ? 936624926 : 734937674) {
                                                         case 734937674:
                                                            break label346;
                                                         case 936624926:
                                                            var11 = (114188396 ^ -114188389) + ((114188396 & -114188389) << 1);
                                                            switch (-1723429868) {
                                                               case -1723429868:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3347807:
                                                      switch (var10.equals(_str_b43be7(7, 1662844321)) ? -155972893 : 832187903) {
                                                         case -155972893:
                                                            var11 = (20842789 ^ -20842789) + ((20842789 & -20842789) << 1);
                                                            switch (-1471518423) {
                                                               case -1471518423:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 832187903:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 104079552:
                                                      switch (var10.equals(_str_b43be7(22, -1470273004)) ? -1437125944 : 1385962503) {
                                                         case -1437125944:
                                                            var11 = (243055755 ^ -243055740) + ((243055755 & -243055740) << 1);
                                                         case 1385962503:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1550547818:
                                                      switch (var10.equals(_str_b43be7(13, 944418351)) ? 927888019 : 952560387) {
                                                         case 927888019:
                                                            var11 = -38397910 + 38397916;
                                                            switch (615174671) {
                                                               case 615174671:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 952560387:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1671336899:
                                                      switch (var10.equals(_str_b43be7(17, -1321743296)) ? -1814251869 : -376703253) {
                                                         case -1814251869:
                                                            var11 = -211468690 + 211468700;
                                                            switch (-1997936449) {
                                                               case -1997936449:
                                                                  break label346;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -376703253:
                                                            break label346;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1985589313:
                                                      label312:
                                                      switch (var10.equals(_str_b43be7(12, 1510070820)) ? -1275958596 : -2003981696) {
                                                         case -2003981696:
                                                            break;
                                                         case -1275958596:
                                                            var11 = -1971784024 ^ -1971784019;
                                                            switch (-680878691) {
                                                               case -680878691:
                                                                  break label312;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                }

                                                switch (var11) {
                                                   case 0:
                                                      _jvm_bridge_136(this, (Player)var1, var9, var4);
                                                      switch (-610600668) {
                                                         case -610600668:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1:
                                                      _jvm_bridge_137(this, (Player)var1, var9, var4);
                                                      switch (777199120) {
                                                         case 777199120:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 2:
                                                      _jvm_bridge_138(this, (Player)var1, var9, var4);
                                                      switch (1307734501) {
                                                         case 1307734501:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3:
                                                      _jvm_bridge_139(this, (Player)var1, var9, var4);
                                                      switch (1622967385) {
                                                         case 1622967385:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 4:
                                                      _jvm_bridge_140(this, (Player)var1, var9, var4);
                                                      switch (-1578528510) {
                                                         case -1578528510:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 5:
                                                      _jvm_bridge_141(this, (Player)var1, var9, var4);
                                                      switch (1302373243) {
                                                         case 1302373243:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 6:
                                                      _jvm_bridge_142(this, (Player)var1, var9, var4);
                                                      switch (-362656369) {
                                                         case -362656369:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 7:
                                                      _jvm_bridge_143(this, (Player)var1, var9, var4);
                                                      switch (-741290583) {
                                                         case -741290583:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 8:
                                                      _jvm_bridge_144(this, (Player)var1, var9, var4);
                                                      switch (-707275689) {
                                                         case -707275689:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 9:
                                                      _jvm_bridge_145(this, (Player)var1, var9, var4);
                                                      switch (-1269089480) {
                                                         case -1269089480:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 10:
                                                      _jvm_bridge_146(this, (Player)var1, var9, var4);
                                                      switch (805639911) {
                                                         case 805639911:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 11:
                                                      _jvm_bridge_147(this, (Player)var1, var9, var4);
                                                      switch (288290334) {
                                                         case 288290334:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 12:
                                                      _jvm_bridge_148(this, (Player)var1, var9, var4);
                                                      switch (1076844550) {
                                                         case 1076844550:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 13:
                                                      _jvm_bridge_149(this, (Player)var1, var9, var4);
                                                      switch (-1535246542) {
                                                         case -1535246542:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 14:
                                                      _jvm_bridge_150(this, (Player)var1, var9, var4);
                                                      switch (-1942318701) {
                                                         case -1942318701:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 15:
                                                      _jvm_bridge_151(this, (Player)var1, var9, var4);
                                                      switch (-181183538) {
                                                         case -181183538:
                                                            return ((-266482241 + 266482242) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      _jvm_bridge_153(var1, _jvm_bridge_152(this.lang, _str_b43be7(5, 663659635)));
                                                      return ((-266482241 + 266482242) != 0);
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
                              _jvm_bridge_154(this, (Player)var1);
                              return (((221785520 ^ -221785519) + ((221785520 & -221785519) << 1)) != 0);
                        }
                     default:
                        throw null;
                  }
               case 560433249:
                  return (((188088162 ^ -188088161) + ((188088162 & -188088161) << 1)) != 0);
               default:
                  throw null;
            }
         case -560501102:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_69(Player var1) {
      switch ((6233 * 6234 & 1) != 0 ? -861200087 : 1066635515) {
         case -861200087:
            throw null;
         case 1066635515:
            Iterator var2 = _jvm_bridge_155(
                  this.lang,
                  new String(
                     new char[]{
                        (char)(29135 ^ 29100),
                        (char)('邱' ^ '郝'),
                        (char)('\ue0af' ^ '\ue0ce'),
                        (char)(7302 ^ 7400),
                        (char)('\ued75' ^ '\ued58'),
                        (char)('臂' ^ '膣'),
                        (char)('똈' ^ '뙬'),
                        (char)(13704 ^ 13797),
                        (char)(7862 ^ 7903),
                        (char)(30883 ^ 30925),
                        (char)('鲉' ^ '鲧'),
                        (char)('렼' ^ '롔'),
                        (char)('샙' ^ '삼'),
                        (char)(30012 ^ 30032),
                        (char)('꾘' ^ '꿨')
                     }
                  )
               )
               .iterator();

            while (true) {
               switch (var2.hasNext() ? -700846963 : -660277337) {
                  case -700846963:
                     String var3 = (String)var2.next();
                     _jvm_bridge_156(var1, var3);
                     switch (459430203) {
                        case 459430203:
                           continue;
                        default:
                           throw null;
                     }
                  case -660277337:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_70(Player var1, Clan var2, String[] var3) {
      switch ((1465 * 1466 & 1) != 0 ? -1926939254 : 25215013) {
         case -1926939254:
            throw null;
         case 25215013:
            switch (var3.length != (30744945 ^ -30744942) + ((30744945 & -30744942) << 1) ? 1697274120 : -1094347212) {
               case -1094347212:
                  _jvm_bridge_159(this.clanMenuManager, var2, ((-242147351 + 242147352) != 0), var1).open(var1);
                  return;
               case 1697274120:
                  _jvm_bridge_158(
                     var1,
                     _jvm_bridge_157(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(8757 ^ 8790),
                              (char)('ꠕ' ^ '\ua879'),
                              (char)(29649 ^ 29616),
                              (char)('쟅' ^ '잫'),
                              (char)('뚉' ^ '뚤'),
                              (char)('謨' ^ '證'),
                              (char)(24241 ^ 24277),
                              (char)('쯙' ^ '쮴'),
                              (char)('ꙩ' ^ 'ꘀ'),
                              (char)('꿘' ^ '꾶'),
                              (char)(24884 ^ 24858),
                              (char)(21077 ^ 21048),
                              (char)('믷' ^ '뮒'),
                              (char)('鋵' ^ '銛'),
                              (char)('Ꞙ' ^ '\ua7ed'),
                              (char)('깐' ^ '깾'),
                              (char)('\ue362' ^ '\ue30a'),
                              (char)(22741 ^ 22704),
                              (char)(22603 ^ 22567),
                              (char)('웫' ^ '욛')
                           }
                        )
                     )
                  );
                  switch (101499769) {
                     case 101499769:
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

   private void _native_api_71(Player var1, Clan var2, String[] var3) {
      switch ((5062 * 5063 & 1) != 0 ? 519009911 : -1256698429) {
         case -1256698429:
            switch (var3.length != -189082879 + 189082882 ? 1606385398 : 1922519295) {
               case 1606385398:
                  _jvm_bridge_161(
                     var1,
                     _jvm_bridge_160(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('謅' ^ '警'),
                              (char)(20612 ^ 20712),
                              (char)('쑭' ^ '쐌'),
                              (char)('멊' ^ '먤'),
                              (char)(4560 ^ 4605),
                              (char)('\ue2c6' ^ '\ue2a7'),
                              (char)(22603 ^ 22575),
                              (char)('츗' ^ '칺'),
                              (char)(28993 ^ 28968),
                              (char)('\ud8a2' ^ '\ud8cc'),
                              (char)(27652 ^ 27690),
                              (char)('춺' ^ '췉'),
                              (char)(10409 ^ 10461),
                              (char)(24485 ^ 24522),
                              (char)(22162 ^ 22240),
                              (char)('蟲' ^ '螓'),
                              (char)(17046 ^ 17137),
                              (char)(8279 ^ 8242),
                              (char)(14180 ^ 14154),
                              (char)('퇰' ^ '톘'),
                              (char)(22350 ^ 22315),
                              (char)('픛' ^ '핷'),
                              (char)('\ud992' ^ '\ud9e2')
                           }
                        )
                     )
                  );
                  switch (-1998453063) {
                     case -1998453063:
                        return;
                     default:
                        throw null;
                  }
               case 1922519295:
                  var2.openStorage(var1);
                  return;
               default:
                  throw null;
            }
         case 519009911:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_72(Player var1, Clan var2, String[] var3) {
      switch ((7461 * 7462 & 1) != 0 ? -403692275 : 1482791347) {
         case -403692275:
            throw null;
         case 1482791347:
            switch (var3.length != -203194897 + 203194901 ? -2127828687 : -1641470891) {
               case -2127828687:
                  _jvm_bridge_163(var1, _jvm_bridge_162(this.lang, _str_b43be7(23, 107213309)));
                  switch (226644797) {
                     case 226644797:
                        return;
                     default:
                        throw null;
                  }
               case -1641470891:
                  switch (!_jvm_bridge_164(var3[1924911474 ^ 1924911473]) ? -1055809908 : 1068552966) {
                     case -1055809908:
                        _jvm_bridge_166(
                           var1, _jvm_bridge_165(this.lang, _str_b43be7(24, -441710184)).replace(_str_b43be7(25, 1139985012), var3[-229718379 + 229718382])
                        );
                        switch (780672911) {
                           case 780672911:
                              return;
                           default:
                              throw null;
                        }
                     case 1068552966:
                        long var4 = Long.valueOf(var3[-256701967 + 256701970]);
                        switch (var4 < 1L ? 341974752 : 2049177580) {
                           case 341974752:
                              _jvm_bridge_168(
                                 var1,
                                 _jvm_bridge_167(this.lang, _str_b43be7(26, 557536554))
                                    .replace(_str_b43be7(25, 1139985012), var3[(148354640 ^ -148354637) + ((148354640 & -148354637) << 1)])
                              );
                              switch (1015109867) {
                                 case 1015109867:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 2049177580:
                              switch (!this.economy.has(var1, (double)var4) ? 1168600756 : 804483796) {
                                 case 804483796:
                                    switch (var2.getBalance() + var4 > var2.getBalanceLimit() ? -2143233274 : -1823374711) {
                                       case -2143233274:
                                          _jvm_bridge_172(
                                             var1,
                                             _jvm_bridge_171(this.lang, _str_b43be7(28, 2122974135))
                                                .replace(_str_b43be7(25, 1139985012), this.decimalFormat.format(var4))
                                          );
                                          _jvm_bridge_175(
                                             var1,
                                             _jvm_bridge_173(this.lang, _str_b43be7(29, -590339908))
                                                .replace(_str_b43be7(30, -1172747804), this.decimalFormat.format(_jvm_bridge_174(var2.getSetting())))
                                          );
                                          switch (1383424584) {
                                             case 1383424584:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case -1823374711:
                                          this.economy.withdrawPlayer(var1, (double)var4);
                                          var2.invest(var4);
                                          var2.sendMessage(
                                             _jvm_bridge_176(this.lang, _str_b43be7(31, 405787284))
                                                .replace(_str_b43be7(32, -159906366), var1.getName())
                                                .replace(_str_b43be7(25, 1139985012), this.decimalFormat.format(var4))
                                          );
                                          var2.sendMessage(
                                             _jvm_bridge_177(this.lang, _str_b43be7(33, 1438581663))
                                                .replace(_str_b43be7(34, 868719187), this.decimalFormat.format(var2.getBalance()))
                                          );
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1168600756:
                                    _jvm_bridge_170(
                                       var1,
                                       _jvm_bridge_169(this.lang, _str_b43be7(27, -1623096127))
                                          .replace(_str_b43be7(25, 1139985012), var3[295081451 ^ 295081448])
                                    );
                                    switch (-535964018) {
                                       case -535964018:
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
   }

   private void _native_api_73(Player var1, Clan var2, String[] var3) {
      switch ((2549 * 2550 & 1) != 0 ? -48938974 : -1588931804) {
         case -1588931804:
            switch (var3.length != -162698611 + 162698615 ? 693359299 : -650937647) {
               case -650937647:
                  switch (!_jvm_bridge_180(var3[-85257070 + 85257073]) ? -3202251 : -981452737) {
                     case -981452737:
                        long var4 = Long.valueOf(var3[(168482229 ^ -168482226) + ((168482229 & -168482226) << 1)]);
                        switch (var4 < 1L ? 1296316586 : -876914799) {
                           case -876914799:
                              switch (var2.getBalance() < var4 ? 1501964703 : -732482774) {
                                 case -732482774:
                                    this.economy.depositPlayer(var1, (double)var4);
                                    var2.withdraw(var4);
                                    var2.sendMessage(
                                       _jvm_bridge_187(this.lang, _str_b43be7(40, -2009820893))
                                          .replace(_str_b43be7(32, -159906366), var1.getName())
                                          .replace(_str_b43be7(37, -291684953), this.decimalFormat.format(var4))
                                    );
                                    return;
                                 case 1501964703:
                                    _jvm_bridge_186(
                                       var1,
                                       _jvm_bridge_185(this.lang, _str_b43be7(39, 720117578))
                                          .replace(_str_b43be7(37, -291684953), var3[-259686448 + 259686451])
                                    );
                                    switch (626334151) {
                                       case 626334151:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1296316586:
                              _jvm_bridge_184(
                                 var1,
                                 _jvm_bridge_183(this.lang, _str_b43be7(38, 1285932255)).replace(_str_b43be7(37, -291684953), var3[-182942263 + 182942266])
                              );
                              switch (-1006878329) {
                                 case -1006878329:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -3202251:
                        _jvm_bridge_182(
                           var1, _jvm_bridge_181(this.lang, _str_b43be7(36, 257324918)).replace(_str_b43be7(37, -291684953), var3[-18145101 + 18145104])
                        );
                        switch (147408496) {
                           case 147408496:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 693359299:
                  _jvm_bridge_179(var1, _jvm_bridge_178(this.lang, _str_b43be7(35, -1861367934)));
                  switch (-51207876) {
                     case -51207876:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -48938974:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_74(Player var1, Clan var2, String[] var3) {
      switch ((4675 * 4676 & 1) != 0 ? -1898136739 : 1285590111) {
         case -1898136739:
            throw null;
         case 1285590111:
            switch (var3.length != (38686392 ^ -38686388) + ((38686392 & -38686388) << 1) ? -92844043 : -22006030) {
               case -92844043:
                  _jvm_bridge_189(
                     var1,
                     _jvm_bridge_188(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('菵' ^ '莖'),
                              (char)(9548 ^ 9504),
                              (char)('腌' ^ '脭'),
                              (char)('\ue0a3' ^ '\ue0cd'),
                              (char)(12494 ^ 12515),
                              (char)('뼎' ^ '뽯'),
                              (char)('쫳' ^ '쪗'),
                              (char)(18061 ^ 18144),
                              (char)('\ue134' ^ '\ue15d'),
                              (char)('钘' ^ '银'),
                              (char)(23818 ^ 23844),
                              (char)(10540 ^ 10564),
                              (char)(10279 ^ 10312),
                              (char)('짫' ^ '즆'),
                              (char)('팤' ^ '퍁'),
                              (char)('쎵' ^ '쎛'),
                              (char)('ꦕ' ^ 'ꧽ'),
                              (char)('龎' ^ '鿫'),
                              (char)(10851 ^ 10767),
                              (char)('뗁' ^ '떱')
                           }
                        )
                     )
                  );
                  switch (654522714) {
                     case 654522714:
                        return;
                     default:
                        throw null;
                  }
               case -22006030:
                  switch (!var2.hasHome(var3[-1194466605 ^ -1194466608]) ? 1378441260 : -945494177) {
                     case -945494177:
                        Location var4 = var2.getHome(var3[-127193786 + 127193789]);
                        var1.teleport(var4);
                        _jvm_bridge_193(
                           var1, _jvm_bridge_192(this.lang, _str_b43be7(42, -981326009)).replace(_str_b43be7(41, 1719380150), var3[717464637 ^ 717464638])
                        );
                        return;
                     case 1378441260:
                        _jvm_bridge_191(
                           var1,
                           _jvm_bridge_190(
                                 this.lang,
                                 new String(
                                    new char[]{
                                       (char)('붰' ^ '뷓'),
                                       (char)('\ue656' ^ '\ue63a'),
                                       (char)(26742 ^ 26647),
                                       (char)(31311 ^ 31265),
                                       (char)(18797 ^ 18752),
                                       (char)(17954 ^ 17987),
                                       (char)('숇' ^ '쉣'),
                                       (char)(9967 ^ 9858),
                                       (char)(30352 ^ 30457),
                                       (char)(28541 ^ 28435),
                                       (char)(10697 ^ 10727),
                                       (char)(8309 ^ 8221),
                                       (char)(20138 ^ 20165),
                                       (char)(31131 ^ 31222),
                                       (char)('꜡' ^ 'Ꝅ'),
                                       (char)('觨' ^ '视'),
                                       (char)(28056 ^ 28150),
                                       (char)('蝣' ^ '蜌'),
                                       (char)(27828 ^ 27840),
                                       (char)(30968 ^ 30933),
                                       (char)('\udc50' ^ '\udc35'),
                                       (char)('읮' ^ '윖'),
                                       (char)(9890 ^ 9931),
                                       (char)('뚬' ^ '뛟'),
                                       (char)(10220 ^ 10136),
                                       (char)('뇔' ^ '놧')
                                    }
                                 )
                              )
                              .replace(_str_b43be7(41, 1719380150), var3[-1374205067 ^ -1374205066])
                        );
                        switch (-1340753224) {
                           case -1340753224:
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

   private void _native_api_75(Player var1, Clan var2, String[] var3) {
      switch ((4101 * 4102 & 1) != 0 ? -1845378206 : -956012553) {
         case -1845378206:
            throw null;
         case -956012553:
            switch (var3.length != (-868267370 ^ -868267374) ? 364951224 : -1726763868) {
               case -1726763868:
                  Location var4 = var1.getLocation();
                  LocalPlayer var5 = _jvm_bridge_197(_jvm_bridge_196(), var1);
                  Set var6 = _jvm_bridge_203(
                        _jvm_bridge_201(_jvm_bridge_199(_jvm_bridge_198()).getRegionContainer(), _jvm_bridge_200(var1.getWorld())),
                        _jvm_bridge_202(var4.getX(), var4.getY(), var4.getZ())
                     )
                     .getRegions();
                  switch (var6.size() > 0 ? 1919587017 : -1198278791) {
                     case 1919587017:
                        ProtectedRegion var7 = (ProtectedRegion)var6.stream().filter(_jvm_bridge_204(var5)).findAny().orElse(null);
                        switch (var7 == null ? -915221581 : 831276985) {
                           case -915221581:
                              _jvm_bridge_206(var1, _jvm_bridge_205(this.lang, _str_b43be7(44, 17877343)));
                              return;
                           case 831276985:
                              break;
                           default:
                              throw null;
                        }
                     case -1198278791:
                        Location var8 = var2.getHome(var3[-103511982 + 103511985]);

                        switch (switch (var8 == null ? 1290143511 : 723075567) {
                           case 723075567 -> var2.getAvailableClanHomeNames().size() - (-1719868357 ^ -1719868358);
                           case 1290143511 -> {
                              yield var2.getAvailableClanHomeNames().size();
                              switch (-127419174) {
                                 case -127419174:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        } >= _jvm_bridge_207(var2.getSetting()) ? 1344650270 : 1139734896) {
                           case 1139734896:
                              var2.addHome(var3[-183772047 + 183772050], var1.getLocation());
                              var2.sendMessage(
                                 _jvm_bridge_210(this.lang, _str_b43be7(46, 1567616985)).replace(_str_b43be7(41, 1719380150), var3[-44780049 + 44780052])
                              );
                              switch (var8 != null ? 2026071657 : 749747431) {
                                 case 749747431:
                                    return;
                                 case 2026071657:
                                    var2.sendMessage(
                                       _jvm_bridge_211(this.lang, _str_b43be7(47, 1018675215))
                                          .replace(_str_b43be7(48, -1694599812), String.valueOf(var8.getBlockX()))
                                          .replace(_str_b43be7(49, 2013743055), String.valueOf(var8.getBlockY()))
                                          .replace(_str_b43be7(50, -699543631), String.valueOf(var8.getBlockZ()))
                                    );
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1344650270:
                              _jvm_bridge_209(var1, _jvm_bridge_208(this.lang, _str_b43be7(45, -10955099)));
                              switch (-586736010) {
                                 case -586736010:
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
               case 364951224:
                  _jvm_bridge_195(var1, _jvm_bridge_194(this.lang, _str_b43be7(43, -1547042479)));
                  switch (1226935491) {
                     case 1226935491:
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

   private void _native_api_76(Player var1, Clan var2, String[] var3) {
      switch ((3253 * 3254 & 1) != 0 ? -189858384 : 38316531) {
         case -189858384:
            throw null;
         case 38316531:
            switch (var3.length != (147946334 ^ -147946330) + ((147946334 & -147946330) << 1) ? 1533200698 : -694763656) {
               case -694763656:
                  switch (!var2.getAvailableClanHomeNames().contains(var3[(154734140 ^ -154734137) + ((154734140 & -154734137) << 1)])
                     ? -1816247337
                     : 1159210545) {
                     case -1816247337:
                        _jvm_bridge_215(
                           var1,
                           _jvm_bridge_214(
                                 this.lang,
                                 new String(
                                    new char[]{
                                       (char)(19830 ^ 19733),
                                       (char)('\ue25b' ^ '\ue237'),
                                       (char)('轺' ^ '輛'),
                                       (char)('뛀' ^ '뚮'),
                                       (char)('\ue2aa' ^ '\ue287'),
                                       (char)(7492 ^ 7461),
                                       (char)(20522 ^ 20558),
                                       (char)(21628 ^ 21521),
                                       (char)(28891 ^ 28850),
                                       (char)('젛' ^ '졵'),
                                       (char)('틑' ^ '틿'),
                                       (char)('\ue190' ^ '\ue1f4'),
                                       (char)('\ue4c6' ^ '\ue4a3'),
                                       (char)(6564 ^ 6600),
                                       (char)('꽶' ^ '꽛'),
                                       (char)(30025 ^ 29985),
                                       (char)('믿' ^ '뮐'),
                                       (char)('蝡' ^ '蜌'),
                                       (char)('\ueb8f' ^ '\uebea'),
                                       (char)(30392 ^ 30358),
                                       (char)(32123 ^ 32021),
                                       (char)('솆' ^ '쇩'),
                                       (char)(11276 ^ 11384),
                                       (char)('짔' ^ '짹'),
                                       (char)(17241 ^ 17212),
                                       (char)('\ue761' ^ '\ue719'),
                                       (char)('끴' ^ '뀝'),
                                       (char)('衼' ^ '蠏'),
                                       (char)('\ue45d' ^ '\ue429'),
                                       (char)('슔' ^ '싧')
                                    }
                                 )
                              )
                              .replace(_str_b43be7(41, 1719380150), var3[-190466434 + 190466437])
                        );
                        switch (-1966764022) {
                           case -1966764022:
                              return;
                           default:
                              throw null;
                        }
                     case 1159210545:
                        var2.delHome(var3[-145810727 + 145810730]);
                        _jvm_bridge_217(
                           var1,
                           _jvm_bridge_216(this.lang, _str_b43be7(51, -1248446645))
                              .replace(_str_b43be7(41, 1719380150), var3[(114964600 ^ -114964597) + ((114964600 & -114964597) << 1)])
                        );
                        return;
                     default:
                        throw null;
                  }
               case 1533200698:
                  _jvm_bridge_213(
                     var1,
                     _jvm_bridge_212(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('ꑰ' ^ 'ꐓ'),
                              (char)('\uddb4' ^ '\uddd8'),
                              (char)('쬩' ^ '쭈'),
                              (char)('詬' ^ '訂'),
                              (char)('臎' ^ '臣'),
                              (char)(24875 ^ 24906),
                              (char)(21344 ^ 21252),
                              (char)(5562 ^ 5591),
                              (char)('鶨' ^ '鷁'),
                              (char)(31717 ^ 31627),
                              (char)(30073 ^ 30039),
                              (char)(28871 ^ 28835),
                              (char)('鋯' ^ '銊'),
                              (char)(32616 ^ 32516),
                              (char)('ꫪ' ^ '\uaac7'),
                              (char)('\ue5d1' ^ '\ue5b9'),
                              (char)(22812 ^ 22899),
                              (char)('隇' ^ '雪'),
                              (char)(30548 ^ 30513),
                              (char)('긑' ^ '긿'),
                              (char)('鹶' ^ '鸞'),
                              (char)('쳸' ^ '첝'),
                              (char)(12492 ^ 12448),
                              (char)(24097 ^ 24145)
                           }
                        )
                     )
                  );
                  switch (1567427761) {
                     case 1567427761:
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

   private void _native_api_77(Player var1, Clan var2, String[] var3) {
      switch ((6455 * 6456 & 1) != 0 ? -323558487 : -1873158811) {
         case -1873158811:
            switch (var3.length != (1790403986 ^ 1790403990) ? 105013112 : -1414054847) {
               case -1414054847:
                  _jvm_bridge_220(
                        this.kickConfirmation, var2, var3[(124083848 ^ -124083845) + ((124083848 & -124083845) << 1)], var1, ((-211933735 + 211933736) != 0)
                     )
                     .open(var1);
                  return;
               case 105013112:
                  _jvm_bridge_219(
                     var1,
                     _jvm_bridge_218(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('뺑' ^ '뻲'),
                              (char)(32715 ^ 32679),
                              (char)('诰' ^ '讑'),
                              (char)('륡' ^ '뤏'),
                              (char)(10663 ^ 10634),
                              (char)(12453 ^ 12484),
                              (char)('ꋽ' ^ 'ꊙ'),
                              (char)(19258 ^ 19287),
                              (char)('ꨂ' ^ 'ꩫ'),
                              (char)(24817 ^ 24735),
                              (char)('갼' ^ '값'),
                              (char)('쉠' ^ '숋'),
                              (char)(31185 ^ 31160),
                              (char)(6415 ^ 6508),
                              (char)('괚' ^ '굱'),
                              (char)(19581 ^ 19539),
                              (char)(5547 ^ 5571),
                              (char)(30829 ^ 30728),
                              (char)('脘' ^ '腴'),
                              (char)('챕' ^ '찥')
                           }
                        )
                     )
                  );
                  switch (-754631998) {
                     case -754631998:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -323558487:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_78(Player var1, Clan var2, String[] var3) {
      switch ((8379 * 8380 & 1) != 0 ? 1913400676 : -1508419871) {
         case -1508419871:
            switch (var3.length != (762887476 ^ 762887473) ? 342129173 : 1397647533) {
               case 342129173:
                  _jvm_bridge_222(
                     var1,
                     _jvm_bridge_221(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('쇪' ^ '솉'),
                              (char)('\ue8f9' ^ '\ue895'),
                              (char)('\ue363' ^ '\ue302'),
                              (char)('虺' ^ '蘔'),
                              (char)('ꅚ' ^ 'ꅷ'),
                              (char)('ꐔ' ^ 'ꑵ'),
                              (char)(30685 ^ 30649),
                              (char)('鉈' ^ '鈥'),
                              (char)(23517 ^ 23476),
                              (char)('ꥎ' ^ 'ꤠ'),
                              (char)(28423 ^ 28457),
                              (char)('읝' ^ '윭'),
                              (char)(11827 ^ 11841),
                              (char)('뼁' ^ '뽤'),
                              (char)('锟' ^ '镹'),
                              (char)('馽' ^ '駔'),
                              (char)(9563 ^ 9507),
                              (char)(20601 ^ 20567),
                              (char)(32245 ^ 32157),
                              (char)(17095 ^ 17058),
                              (char)('薶' ^ '藚'),
                              (char)(18809 ^ 18697)
                           }
                        )
                     )
                  );
                  switch (716481901) {
                     case 716481901:
                        return;
                     default:
                        throw null;
                  }
               case 1397647533:
                  Object var4 = Bukkit.getPlayer(var3[-14172300 + 14172302]);
                  switch (var4 == null ? -100146712 : 264411717) {
                     case -100146712:
                        var4 = (OfflinePlayer)var2.getMembers().stream().map(_jvm_bridge_223()).filter(_jvm_bridge_224(var3)).findFirst().orElse(null);
                        switch (var4 == null ? -381505592 : -1202548892) {
                           case -1202548892:
                              break;
                           case -381505592:
                              _jvm_bridge_226(
                                 var1,
                                 _jvm_bridge_225(this.lang, _str_b43be7(52, 333219928)).replace(_str_b43be7(32, -159906366), var3[-213904397 + 213904400])
                              );
                              return;
                           default:
                              throw null;
                        }
                     case 264411717:
                        String var5;
                        var5 = _jvm_bridge_227(var3[1209070186 ^ 1209070190]);
                        label40:
                        switch (var4.isOnline() ? -1597956815 : 572537755) {
                           case -1597956815:
                              ClanPlayer var7 = this.playerManager.getPlayer(var4.getName());
                              var7.setPrefix(var5);
                              switch (-1382455792) {
                                 case -1382455792:
                                    break label40;
                                 default:
                                    throw null;
                              }
                           case 572537755:
                              String var6 = var4.getName();
                              this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_228(var6, var5));
                              break;
                           default:
                              throw null;
                        }

                        _jvm_bridge_230(
                           var1,
                           _jvm_bridge_229(this.lang, _str_b43be7(53, -236632788))
                              .replace(_str_b43be7(32, -159906366), var4.getName())
                              .replace(_str_b43be7(54, 1865167422), var5)
                        );
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1913400676:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_79(Player var1, Clan var2, String[] var3) {
      switch ((9728 * 9729 & 1) != 0 ? -1676668357 : -1592554586) {
         case -1676668357:
            throw null;
         case -1592554586:
            switch (var3.length != (-398238300 ^ -398238297) ? 1683994295 : -1922025962) {
               case -1922025962:
                  this.economy.depositPlayer(Bukkit.getOfflinePlayer(var2.getOwner()), (double)var2.getBalance());
                  var2.getOnlineMembers().forEach(_jvm_bridge_233(this, var2));
                  var2.sendMessage(
                     _jvm_bridge_234(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('줜' ^ '쥿'),
                              (char)(6174 ^ 6258),
                              (char)('탡' ^ '킀'),
                              (char)('곱' ^ '겟'),
                              (char)('鵤' ^ '鵉'),
                              (char)('졌' ^ '젭'),
                              (char)(14464 ^ 14564),
                              (char)(22395 ^ 22294),
                              (char)(11144 ^ 11233),
                              (char)(4876 ^ 4962),
                              (char)(7990 ^ 7960),
                              (char)(32522 ^ 32622),
                              (char)('큤' ^ '퀍'),
                              (char)('궂' ^ '귱'),
                              (char)('휹' ^ '흛'),
                              (char)(9092 ^ 9189),
                              (char)('킨' ^ '탆'),
                              (char)(32625 ^ 32533),
                              (char)(14894 ^ 14848),
                              (char)('\udd4b' ^ '\udd28'),
                              (char)('\ue4f3' ^ '\ue49f'),
                              (char)('覞' ^ '觿'),
                              (char)('ꕼ' ^ 'ꔒ'),
                              (char)('튯' ^ '튂'),
                              (char)(5175 ^ 5210),
                              (char)(25135 ^ 25162),
                              (char)('냷' ^ '낄'),
                              (char)('럽' ^ '랎'),
                              (char)(5814 ^ 5847),
                              (char)(21731 ^ 21636),
                              (char)(32117 ^ 32016)
                           }
                        )
                     )
                  );
                  this.clanManager.deleteClan(var2.getOwner(), this.playerManager);
                  _jvm_bridge_236(var1, _jvm_bridge_235(this.lang, _str_b43be7(55, -847983906)));
                  return;
               case 1683994295:
                  _jvm_bridge_232(
                     var1,
                     _jvm_bridge_231(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('욫' ^ '웈'),
                              (char)('볊' ^ '벦'),
                              (char)('엯' ^ '얎'),
                              (char)('쿌' ^ '쾢'),
                              (char)('頦' ^ '頋'),
                              (char)(5698 ^ 5667),
                              (char)('\ue214' ^ '\ue270'),
                              (char)(7798 ^ 7707),
                              (char)(6662 ^ 6767),
                              (char)(29997 ^ 30019),
                              (char)('밗' ^ '밹'),
                              (char)('靁' ^ '霥'),
                              (char)('\ue1dc' ^ '\ue1b5'),
                              (char)(4237 ^ 4350),
                              (char)('퉔' ^ '툶'),
                              (char)('찳' ^ '챒'),
                              (char)('렊' ^ '롤'),
                              (char)(5279 ^ 5371),
                              (char)(23415 ^ 23385),
                              (char)('\udf40' ^ '\udf28'),
                              (char)('귞' ^ '궻'),
                              (char)(5456 ^ 5436),
                              (char)('躏' ^ '軿')
                           }
                        )
                     )
                  );
                  switch (960870307) {
                     case 960870307:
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

   private void _native_api_80(Player var1, Clan var2, String[] var3) {
      switch ((4113 * 4114 & 1) != 0 ? -867433012 : -662914340) {
         case -867433012:
            throw null;
         case -662914340:
            switch (var3.length != (247381825 ^ -247381821) + ((247381825 & -247381821) << 1) ? 323650755 : 489064254) {
               case 323650755:
                  _jvm_bridge_238(var1, _jvm_bridge_237(this.lang, _str_b43be7(56, -1397001925)));
                  switch (1567274093) {
                     case 1567274093:
                        return;
                     default:
                        throw null;
                  }
               case 489064254:
                  String var4 = _jvm_bridge_239(var3[1756132085 ^ 1756132086]);
                  String var5 = _jvm_bridge_240(var4);
                  switch (var5.length() < _jvm_bridge_241(this.config) ? -1106384414 : 360246770) {
                     case -1106384414:
                        _jvm_bridge_244(
                           var1,
                           _jvm_bridge_242(this.lang, _str_b43be7(57, 180592185))
                              .replace(_str_b43be7(58, -402031889), var5)
                              .replace(_str_b43be7(59, 1179805249), String.valueOf(_jvm_bridge_243(this.config)))
                        );
                        switch (-725965829) {
                           case -725965829:
                              return;
                           default:
                              throw null;
                        }
                     case 360246770:
                        switch (var5.length() > _jvm_bridge_245(var2.getSetting()) ? -1730561549 : -218680066) {
                           case -1730561549:
                              _jvm_bridge_248(
                                 var1,
                                 _jvm_bridge_246(this.lang, _str_b43be7(60, 630789813))
                                    .replace(_str_b43be7(61, -2086565878), String.valueOf(_jvm_bridge_247(var2.getSetting())))
                              );
                              switch (1613270604) {
                                 case 1613270604:
                                    return;
                                 default:
                                    throw null;
                              }
                           case -218680066:
                              switch (var5.length() > _jvm_bridge_249(this.config) ? 2051991218 : -1763301161) {
                                 case -1763301161:
                                    switch (!var2.getAvailableColors().contains(_str_b43be7(64, -1119392536)) ? -1746544691 : 136812806) {
                                       case -1746544691:
                                          Set var6 = _jvm_bridge_253(this, var4);
                                          String var7 = var2.getAvailableColors().stream().<CharSequence>map(_jvm_bridge_254()).collect(Collectors.joining(""));
                                          Set var8 = _jvm_bridge_255(this, var7);
                                          var6.removeAll(var8);
                                          switch (var6.size() > 0 ? -891877935 : 1585443211) {
                                             case -891877935:
                                                String var9 = var6.stream()
                                                   .filter(_jvm_bridge_256())
                                                   .<CharSequence>map(_jvm_bridge_257())
                                                   .collect(Collectors.joining(_str_b43be7(65, 479037448)));
                                                _jvm_bridge_259(
                                                   var1, _jvm_bridge_258(this.lang, _str_b43be7(66, -86611762)).replace(_str_b43be7(67, 1478263928), var9)
                                                );
                                                return;
                                             case 1585443211:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 136812806:
                                          this.executor
                                             .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_260(var5))
                                             .thenAccept(_jvm_bridge_261(this, var1, var4, var2));
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 2051991218:
                                    _jvm_bridge_252(
                                       var1,
                                       _jvm_bridge_250(this.lang, _str_b43be7(62, 1643638353))
                                          .replace(_str_b43be7(58, -402031889), var5)
                                          .replace(_str_b43be7(63, -549571909), String.valueOf(_jvm_bridge_251(this.config)))
                                    );
                                    switch (-1431855385) {
                                       case -1431855385:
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
   }

   private void _native_api_81(Player var1, Clan var2, String[] var3) {
      switch ((1853 * 1854 & 1) != 0 ? -999615431 : 1538591268) {
         case -999615431:
            throw null;
         case 1538591268:
            switch (var3.length != (84713021 ^ -84713018) + ((84713021 & -84713018) << 1) ? 1224768556 : 415512501) {
               case 415512501:
                  var2.setGlow(((switch (!var2.isGlow() ? -1725553082 : 945095659) {
                     case -1725553082 -> {
                        yield (255655753 ^ -255655752) + ((255655753 & -255655752) << 1);
                        switch (800354609) {
                           case 800354609:
                           default:
                              throw null;
                        }
                     }
                     case 945095659 -> -141650420 + 141650420;
                     default -> throw null;
                  }) != 0));
                  switch (_jvm_bridge_264(var2.getSetting()) ? -1700656227 : 1974258990) {
                     case -1700656227:
                        _jvm_bridge_265(this.glowUpdater, var2);
                     case 1974258990:
                        String var4 = switch (var2.isGlow() ? -626318499 : 1143480034) {
                           case -626318499 -> {
                              yield new String(
                                 new char[]{
                                    (char)(17331 ^ 17366),
                                    (char)('쩠' ^ '쨎'),
                                    (char)('\ua4cd' ^ '꒬'),
                                    (char)('ꭾ' ^ '\uab1c'),
                                    (char)(18537 ^ 18437),
                                    (char)('跍' ^ '趨'),
                                    (char)('뎊' ^ '돮')
                                 }
                              );
                              switch (784766058) {
                                 case 784766058:
                                 default:
                                    throw null;
                              }
                           }
                           case 1143480034 -> new String(
                           new char[]{
                              (char)(7969 ^ 8005),
                              (char)(6827 ^ 6850),
                              (char)('외' ^ '옋'),
                              (char)('둚' ^ '됻'),
                              (char)('룧' ^ '뢅'),
                              (char)('갖' ^ '걺'),
                              (char)('ꋅ' ^ 'ꊠ'),
                              (char)(5090 ^ 4998)
                           }
                        );
                           default -> throw null;
                        };
                        _jvm_bridge_267(var1, _jvm_bridge_266(this.lang, _str_b43be7(68, 908386369) + var4));
                        return;
                     default:
                        throw null;
                  }
               case 1224768556:
                  _jvm_bridge_263(
                     var1,
                     _jvm_bridge_262(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(12833 ^ 12866),
                              (char)(25803 ^ 25767),
                              (char)(20416 ^ 20385),
                              (char)(10126 ^ 10208),
                              (char)('铓' ^ '链'),
                              (char)('엗' ^ '얶'),
                              (char)('떹' ^ '뗝'),
                              (char)('\uee33' ^ '\uee5e'),
                              (char)('ꎨ' ^ 'ꏁ'),
                              (char)(29023 ^ 28977),
                              (char)('酺' ^ '酔'),
                              (char)(11077 ^ 11042),
                              (char)(30393 ^ 30421),
                              (char)('쟎' ^ '잡'),
                              (char)('ꩇ' ^ 'ꨰ'),
                              (char)(10445 ^ 10467),
                              (char)(13813 ^ 13725),
                              (char)('ꠃ' ^ 'ꡦ'),
                              (char)('蜥' ^ '蝉'),
                              (char)(9428 ^ 9380)
                           }
                        )
                     )
                  );
                  switch (-1537204630) {
                     case -1537204630:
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

   private void _native_api_82(Player var1, Clan var2, String[] var3) {
      switch ((2737 * 2738 & 1) != 0 ? -1551486046 : 589520803) {
         case -1551486046:
            throw null;
         case 589520803:
            switch (var3.length != -163790505 + 163790508 ? -1650370887 : -1359801924) {
               case -1650370887:
                  _jvm_bridge_269(
                     var1,
                     _jvm_bridge_268(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(6561 ^ 6594),
                              (char)(15506 ^ 15614),
                              (char)('ꨥ' ^ 'ꩄ'),
                              (char)(12279 ^ 12185),
                              (char)('썷' ^ '썚'),
                              (char)('뷿' ^ '붞'),
                              (char)('觮' ^ '覊'),
                              (char)(17038 ^ 17123),
                              (char)(22196 ^ 22237),
                              (char)('촮' ^ '쵀'),
                              (char)('馻' ^ '馕'),
                              (char)('놎' ^ '뇧'),
                              (char)('ꛔ' ^ 'ꚺ'),
                              (char)('臮' ^ '膈'),
                              (char)(24191 ^ 24080),
                              (char)('젠' ^ '젎'),
                              (char)('ꓯ' ^ 'ꒇ'),
                              (char)('\uea17' ^ '\uea72'),
                              (char)(32577 ^ 32557),
                              (char)('췐' ^ '춠')
                           }
                        )
                     )
                  );
                  switch (352886094) {
                     case 352886094:
                        return;
                     default:
                        throw null;
                  }
               case -1359801924:
                  this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_270(this, var2)).thenAccept(_jvm_bridge_271(var1));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_83(Player var1, Clan var2, String[] var3) {
      switch ((8188 * 8189 & 1) != 0 ? -1298879615 : 1538175580) {
         case -1298879615:
            throw null;
         case 1538175580:
            switch (var3.length != (1729658026 ^ 1729658025) ? 47605777 : 1552034059) {
               case 47605777:
                  _jvm_bridge_273(
                     var1,
                     _jvm_bridge_272(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('뜫' ^ '띈'),
                              (char)(15749 ^ 15849),
                              (char)(25383 ^ 25414),
                              (char)('풲' ^ '퓜'),
                              (char)(5823 ^ 5778),
                              (char)('\ue999' ^ '\ue9f8'),
                              (char)(9714 ^ 9622),
                              (char)(7976 ^ 8005),
                              (char)('땸' ^ '딑'),
                              (char)(4213 ^ 4123),
                              (char)('읺' ^ '읔'),
                              (char)('엄' ^ '어'),
                              (char)(27301 ^ 27347),
                              (char)(10252 ^ 10364),
                              (char)(8124 ^ 8082),
                              (char)('롺' ^ '렒'),
                              (char)('\uee5e' ^ '\uee3b'),
                              (char)('\ud8d8' ^ '\ud8b4'),
                              (char)(9785 ^ 9801)
                           }
                        )
                     )
                  );
                  switch (-63380284) {
                     case -63380284:
                        return;
                     default:
                        throw null;
                  }
               case 1552034059:
                  var2.setAllyDamage(((switch (!var2.isAllyDamage() ? -1464153195 : 1205058449) {
                     case -1464153195 -> {
                        yield -76959189 + 76959190;
                        switch (-108551021) {
                           case -108551021:
                           default:
                              throw null;
                        }
                     }
                     case 1205058449 -> (104622474 ^ -104622474) + ((104622474 & -104622474) << 1);
                     default -> throw null;
                  }) != 0));
                  switch (var2.isAllyDamage() ? 323148513 : 1260619187) {
                     case 323148513:
                        _jvm_bridge_275(
                           var1,
                           _jvm_bridge_274(
                              this.lang,
                              new String(
                                 new char[]{
                                    (char)(32056 ^ 32091),
                                    (char)(31265 ^ 31309),
                                    (char)(31846 ^ 31751),
                                    (char)('뾘' ^ '뿶'),
                                    (char)('\uda78' ^ '\uda55'),
                                    (char)(25980 ^ 25885),
                                    (char)('욒' ^ '웶'),
                                    (char)(14941 ^ 14896),
                                    (char)(18932 ^ 18845),
                                    (char)('늶' ^ '님'),
                                    (char)(22870 ^ 22904),
                                    (char)(24359 ^ 24407),
                                    (char)(25148 ^ 25162),
                                    (char)(10466 ^ 10386),
                                    (char)(29022 ^ 29040),
                                    (char)(18143 ^ 18106),
                                    (char)('뎅' ^ '돫'),
                                    (char)('荽' ^ '茜'),
                                    (char)(27623 ^ 27525),
                                    (char)(8326 ^ 8426),
                                    (char)(15825 ^ 15796),
                                    (char)(9993 ^ 10093)
                                 }
                              )
                           )
                        );
                        switch (1117366540) {
                           case 1117366540:
                              return;
                           default:
                              throw null;
                        }
                     case 1260619187:
                        _jvm_bridge_277(var1, _jvm_bridge_276(this.lang, _str_b43be7(69, -1804879528)));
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

   private void _native_api_84(Player var1, Clan var2, String[] var3) {
      switch ((3876 * 3877 & 1) != 0 ? -1234846173 : 734770723) {
         case -1234846173:
            throw null;
         case 734770723:
            switch (var3.length != (-1365927744 ^ -1365927740) ? 1598459806 : -1187204525) {
               case -1187204525:
                  Player var4 = Bukkit.getPlayer(var3[-394193557 ^ -394193560]);
                  switch (var4 != null ? 1535585304 : 2098541768) {
                     case 1535585304:
                        switch (var4.isOnline() ? -1892063891 : 1220562169) {
                           case -1892063891:
                              ClanPlayer var5 = this.playerManager.getPlayer(var4);
                              label57:
                              switch (var5.hasClan() ? -873696269 : 494232958) {
                                 case -873696269:
                                    _jvm_bridge_281(
                                       var1,
                                       _jvm_bridge_280(
                                          this.lang,
                                          new String(
                                             new char[]{
                                                (char)('딮' ^ '땍'),
                                                (char)(28839 ^ 28875),
                                                (char)(20828 ^ 20797),
                                                (char)('荍' ^ '茣'),
                                                (char)('셩' ^ '셄'),
                                                (char)('\ue090' ^ '\ue0f1'),
                                                (char)('锓' ^ '長'),
                                                (char)('깒' ^ '긿'),
                                                (char)('\ud85b' ^ '\ud832'),
                                                (char)('ꄄ' ^ 'ꅪ'),
                                                (char)(4380 ^ 4402),
                                                (char)('萘' ^ '葱'),
                                                (char)(31580 ^ 31538),
                                                (char)('蘠' ^ '虖'),
                                                (char)(25163 ^ 25122),
                                                (char)('\ue488' ^ '\ue4fc'),
                                                (char)('챘' ^ '창'),
                                                (char)('膹' ^ '膗'),
                                                (char)('끶' ^ '뀆'),
                                                (char)('닋' ^ '늧'),
                                                (char)(30935 ^ 30902),
                                                (char)(6227 ^ 6186),
                                                (char)(26471 ^ 26370),
                                                (char)(30709 ^ 30599),
                                                (char)('蠥' ^ '蠈'),
                                                (char)('륥' ^ '뤍'),
                                                (char)('豲' ^ '谓'),
                                                (char)('逌' ^ '避'),
                                                (char)('꣭' ^ 'ꣀ'),
                                                (char)(4830 ^ 4797),
                                                (char)('魯' ^ '鬃'),
                                                (char)('鮺' ^ '鯛'),
                                                (char)('蹡' ^ '踏')
                                             }
                                          )
                                       )
                                    );
                                    switch (649795221) {
                                       case 649795221:
                                          break label57;
                                       default:
                                          throw null;
                                    }
                                 case 494232958:
                                    switch (var2.getMembers().size() >= var2.getMaxMembers() ? 1698139759 : -1805337983) {
                                       case -1805337983:
                                          var2.addMember(var5.getName());
                                          var2.sendMessage(
                                             _jvm_bridge_284(this.lang, _str_b43be7(71, -772111502)).replace(_str_b43be7(32, -159906366), var4.getName())
                                          );
                                          var5.setClan(var2);
                                          _jvm_bridge_285(this.glowUpdater, var4, var2);
                                          break label57;
                                       case 1698139759:
                                          _jvm_bridge_283(var1, _jvm_bridge_282(this.lang, _str_b43be7(70, 1941158398)));
                                          switch (-335805646) {
                                             case -335805646:
                                                break label57;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }

                              switch (-47965622) {
                                 case -47965622:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1220562169:
                              break;
                           default:
                              throw null;
                        }
                     case 2098541768:
                        _jvm_bridge_287(
                           var1, _jvm_bridge_286(this.lang, _str_b43be7(72, 1325656604)).replace(_str_b43be7(32, -159906366), var3[-114653722 + 114653725])
                        );
                        return;
                     default:
                        throw null;
                  }
               case 1598459806:
                  _jvm_bridge_279(
                     var1,
                     _jvm_bridge_278(
                        this.lang,
                        new String(
                           new char[]{
                              (char)('银' ^ '钕'),
                              (char)(14629 ^ 14665),
                              (char)(15740 ^ 15645),
                              (char)(15741 ^ 15635),
                              (char)('菵' ^ '菘'),
                              (char)(6668 ^ 6765),
                              (char)('鴟' ^ '鵻'),
                              (char)(31888 ^ 31997),
                              (char)(14961 ^ 14872),
                              (char)('ꏆ' ^ 'ꎨ'),
                              (char)('\ue55a' ^ '\ue574'),
                              (char)(26554 ^ 26579),
                              (char)(9761 ^ 9807),
                              (char)('\uee83' ^ '\ueef5'),
                              (char)(23548 ^ 23445),
                              (char)('鳶' ^ '鲂'),
                              (char)(7819 ^ 7918),
                              (char)('뿌' ^ '뿢'),
                              (char)('쀟' ^ '쁷'),
                              (char)(23100 ^ 23129),
                              (char)(11314 ^ 11358),
                              (char)(13260 ^ 13244)
                           }
                        )
                     )
                  );
                  switch (-1208931752) {
                     case -1208931752:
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

   private void _native_api_85(Player var1, Clan var2, String[] var3) {
      switch ((8750 * 8751 & 1) != 0 ? 1745547327 : -952476006) {
         case -952476006:
            switch (var3.length != -113113692 + 113113695 ? -497431747 : 1873815702) {
               case -497431747:
                  _jvm_bridge_289(
                     var1,
                     _jvm_bridge_288(
                        this.lang,
                        new String(
                           new char[]{
                              (char)(13579 ^ 13672),
                              (char)(5565 ^ 5585),
                              (char)(9680 ^ 9649),
                              (char)('ꯛ' ^ 'ꮵ'),
                              (char)(12052 ^ 12089),
                              (char)('귑' ^ '궰'),
                              (char)('镢' ^ '锆'),
                              (char)('\ud98a' ^ '\ud9e7'),
                              (char)(12619 ^ 12578),
                              (char)(27311 ^ 27329),
                              (char)('\ueec3' ^ '\ueeed'),
                              (char)('馡' ^ '駌'),
                              (char)('\udc41' ^ '\udc2e'),
                              (char)('蹻' ^ '踕'),
                              (char)('섃' ^ '셦'),
                              (char)(7608 ^ 7617),
                              (char)(27168 ^ 27150),
                              (char)(27957 ^ 27997),
                              (char)(11625 ^ 11532),
                              (char)('\ue1cc' ^ '\ue1a0'),
                              (char)(16360 ^ 16280)
                           }
                        )
                     )
                  );
                  switch (-2022717650) {
                     case -2022717650:
                        return;
                     default:
                        throw null;
                  }
               case 1873815702:
                  _jvm_bridge_291(
                     var1,
                     _jvm_bridge_290(
                           this.lang,
                           new String(
                              new char[]{
                                 (char)(29978 ^ 30073),
                                 (char)('컮' ^ '캂'),
                                 (char)(10480 ^ 10385),
                                 (char)(27105 ^ 27023),
                                 (char)(30027 ^ 30054),
                                 (char)(5988 ^ 5893),
                                 (char)(4778 ^ 4814),
                                 (char)('\uee74' ^ '\uee19'),
                                 (char)(21073 ^ 21048),
                                 (char)('覌' ^ '觢'),
                                 (char)(7995 ^ 7957),
                                 (char)('팊' ^ '퍧'),
                                 (char)(23944 ^ 24039),
                                 (char)('쀠' ^ '쁎'),
                                 (char)(14130 ^ 14167),
                                 (char)(20082 ^ 19979),
                                 (char)('뒑' ^ '뒿'),
                                 (char)('샀' ^ '삳'),
                                 (char)(23862 ^ 23875),
                                 (char)(26193 ^ 26162),
                                 (char)(26344 ^ 26251),
                                 (char)('鍉' ^ '錬'),
                                 (char)('苝' ^ '芮'),
                                 (char)('鶒' ^ '鷡')
                              }
                           )
                        )
                        .replace(_str_b43be7(34, 868719187), this.decimalFormat.format(var2.getBalance()))
                  );
                  _jvm_bridge_294(
                     var1,
                     _jvm_bridge_292(this.lang, _str_b43be7(73, 759804594))
                        .replace(_str_b43be7(30, -1172747804), this.decimalFormat.format(_jvm_bridge_293(var2.getSetting())))
                  );
                  return;
               default:
                  throw null;
            }
         case 1745547327:
            throw null;
         default:
            throw null;
      }
   }

   private Set<ChatColor> _native_api_86(String var1) {
      switch ((4172 * 4173 & 1) != 0 ? -181340037 : -1760178238) {
         case -1760178238:
            HashSet var2 = new HashSet();
            int var3 = (93460381 ^ -93460381) + ((93460381 & -93460381) << 1);

            while (true) {
               switch (var3 < var1.length() ? -1007305218 : -307339482) {
                  case -1007305218:
                     char var4 = var1.charAt(var3);
                     switch (var4 == -132467479 + 132467646 ? 202555895 : 992077928) {
                        case 202555895:
                           switch (var3 + -198714821 + 198714822 < var1.length() ? 1430796938 : -728034683) {
                              case -728034683:
                                 break;
                              case 1430796938:
                                 char var5 = var1.charAt(var3 + (-1548072030 ^ -1548072029));
                                 var2.add(_jvm_bridge_295(var5));
                                 break;
                              default:
                                 throw null;
                           }
                        case 992077928:
                           var3++;
                           switch (1220066600) {
                              case 1220066600:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case -307339482:
                     return var2;
                  default:
                     throw null;
               }
            }
         case -181340037:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_87(Player var0, ArrayList var1) {
      switch ((5106 * 5107 & 1) != 0 ? -428660316 : 499396772) {
         case -428660316:
            throw null;
         case 499396772:
            var1.forEach(_jvm_bridge_296(var0));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_88(Player var0, String var1) {
      switch ((2205 * 2206 & 1) != 0 ? 924820672 : -233716530) {
         case -233716530:
            _jvm_bridge_297(var0, var1);
            return;
         case 924820672:
            throw null;
         default:
            throw null;
      }
   }

   private ArrayList _native_api_89(Clan var1, ClansDao var2) {
      switch ((1107 * 1108 & 1) != 0 ? 1115202891 : 748170185) {
         case 748170185:
            List var3 = _jvm_bridge_298(
               this.lang,
               new String(
                  new char[]{
                     (char)('캡' ^ '컂'),
                     (char)(5542 ^ 5578),
                     (char)(25686 ^ 25655),
                     (char)('\ued68' ^ '\ued06'),
                     (char)('鯋' ^ '鯦'),
                     (char)('쿶' ^ '쾗'),
                     (char)('龊' ^ '鿮'),
                     (char)(17175 ^ 17274),
                     (char)(25369 ^ 25456),
                     (char)('衹' ^ '蠗'),
                     (char)(30882 ^ 30860),
                     (char)(11420 ^ 11509),
                     (char)(19785 ^ 19751),
                     (char)(25835 ^ 25741),
                     (char)('\ud849' ^ '\ud826'),
                     (char)('ꓨ' ^ '꓆'),
                     (char)('엍' ^ '얡'),
                     (char)(8433 ^ 8344),
                     (char)(17371 ^ 17333),
                     (char)('蝲' ^ '蜗'),
                     (char)('\ud834' ^ '\ud847')
                  }
               )
            );
            ArrayList var4 = new ArrayList();
            int var5 = _jvm_bridge_299(var2.getTop(var1.getOwner()));
            String var6 = var1.getMembers()
               .stream()
               .map(_jvm_bridge_300())
               .<CharSequence>map(_jvm_bridge_301(this, var1))
               .collect(Collectors.joining(new String(new char[]{(char)(28856 ^ 28820), (char)(18742 ^ 18710)})));
            var3.forEach(_jvm_bridge_302(this, var4, var1, var5, var6));
            return var4;
         case 1115202891:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_90(ArrayList var1, Clan var2, int var3, String var4, String var5) {
      switch ((813 * 814 & 1) != 0 ? -2067955309 : -1246421535) {
         case -2067955309:
            throw null;
         case -1246421535:
            var1.add(
               var5.replace(
                     new String(
                        new char[]{
                           (char)('靗' ^ '靲'),
                           (char)('퉭' ^ '툎'),
                           (char)(21775 ^ 21859),
                           (char)('贠' ^ '赁'),
                           (char)('ꚸ' ^ 'ꛖ'),
                           (char)(18481 ^ 18542),
                           (char)(31991 ^ 31897),
                           (char)('쒳' ^ '쓒'),
                           (char)('쐓' ^ '쑾'),
                           (char)('胻' ^ '肞'),
                           (char)('蹖' ^ '蹳')
                        }
                     ),
                     var2.getName()
                  )
                  .replace(
                     new String(
                        new char[]{
                           (char)(24108 ^ 24073),
                           (char)('虲' ^ '蘑'),
                           (char)(13847 ^ 13947),
                           (char)(11807 ^ 11902),
                           (char)('컬' ^ '캂'),
                           (char)('谁' ^ '豞'),
                           (char)(10795 ^ 10820),
                           (char)('\udc22' ^ '\udc55'),
                           (char)('뤬' ^ '륂'),
                           (char)(23297 ^ 23396),
                           (char)(26486 ^ 26372),
                           (char)('醉' ^ '醬')
                        }
                     ),
                     Bukkit.getOfflinePlayer(var2.getOwner()).getName()
                  )
                  .replace(
                     new String(
                        new char[]{
                           (char)(8445 ^ 8408),
                           (char)('讼' ^ '诟'),
                           (char)(26504 ^ 26596),
                           (char)('迵' ^ '辔'),
                           (char)('왜' ^ '옲'),
                           (char)(11677 ^ 11714),
                           (char)(14180 ^ 14096),
                           (char)(17134 ^ 17025),
                           (char)(14687 ^ 14639),
                           (char)(10609 ^ 10542),
                           (char)('쿑' ^ '쾡'),
                           (char)(4443 ^ 4407),
                           (char)(29731 ^ 29762),
                           (char)('\ue1e4' ^ '\ue187'),
                           (char)('큦' ^ '퀃'),
                           (char)(21396 ^ 21425)
                        }
                     ),
                     String.valueOf(var3)
                  )
                  .replace(_str_b43be7(74, -1936544492), String.valueOf(_jvm_bridge_303(var2.getSetting())))
                  .replace(_str_b43be7(75, 1792579994), this.decimalFormat.format(var2.getBalance()))
                  .replace(_str_b43be7(76, -924733920), String.valueOf(var2.getExp()))
                  .replace(_str_b43be7(77, -1506293582), var4)
            );
            return;
         default:
            throw null;
      }
   }

   private String _native_api_91(Clan var1, OfflinePlayer var2) {
      switch ((3342 * 3343 & 1) != 0 ? -1090569043 : 1763993640) {
         case -1090569043:
            throw null;
         case 1763993640:
            String var3 = (String)this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_304(var2)).toCompletableFuture().join();

            var3 = Optional.ofNullable(var3)
               .orElse(
                  switch (var1.getOwner().equals(var2.getName()) ? 558664036 : 752842792) {
                     case 558664036 -> {
                        yield _jvm_bridge_305(
                           this.lang,
                           new String(
                              new char[]{
                                 (char)('莔' ^ '菷'),
                                 (char)('몼' ^ '뫐'),
                                 (char)('쟸' ^ '잙'),
                                 (char)(30296 ^ 30262),
                                 (char)(11212 ^ 11234),
                                 (char)('뮓' ^ '믣'),
                                 (char)('퓓' ^ '풡'),
                                 (char)(29704 ^ 29805),
                                 (char)('같' ^ '걿'),
                                 (char)('贅' ^ '赬'),
                                 (char)('쨩' ^ '쩑'),
                                 (char)('긷' ^ '긙'),
                                 (char)('葠' ^ '萄'),
                                 (char)(5596 ^ 5561),
                                 (char)(20733 ^ 20635),
                                 (char)(22442 ^ 22475),
                                 (char)(26752 ^ 26869),
                                 (char)('놿' ^ '뇓'),
                                 (char)('췵' ^ '춁'),
                                 (char)('\ue65c' ^ '\ue671'),
                                 (char)(29421 ^ 29314),
                                 (char)('죉' ^ '좾'),
                                 (char)(32069 ^ 32043),
                                 (char)('\ude80' ^ '\udee5'),
                                 (char)(19084 ^ 19198),
                                 (char)('뭘' ^ '뭵'),
                                 (char)(27901 ^ 27787),
                                 (char)('\ueba8' ^ '\uebc9'),
                                 (char)('쨲' ^ '쩞'),
                                 (char)(11106 ^ 11031),
                                 (char)(7616 ^ 7589)
                              }
                           )
                        );
                        switch (-2143769661) {
                           case -2143769661:
                           default:
                              throw null;
                        }
                     }
                     case 752842792 -> _jvm_bridge_306(this.lang, _str_b43be7(78, 75491694));
                     default -> throw null;
                  }
               );
            String var5 = var2.getName();
            return _str_b43be7(79, -477696771) + var3 + _str_b43be7(80, 1104109050) + var5;
         default:
            throw null;
      }
   }

   private static String _native_api_92(OfflinePlayer var0, ClansDao var1) {
      switch ((9817 * 9818 & 1) != 0 ? 1096984944 : 2042627092) {
         case 1096984944:
            throw null;
         case 2042627092:
            return var1.getPrefix(var0.getName());
         default:
            throw null;
      }
   }

   private void _native_api_93(Player var1, String var2, Clan var3, Boolean var4) {
      switch ((6008 * 6009 & 1) != 0 ? 1397165536 : 63417343) {
         case 63417343:
            switch (var4 ? 460291236 : 131231068) {
               case 131231068:
                  var3.setName(var2);
                  var3.sendMessage(_jvm_bridge_309(this.lang, _str_b43be7(81, 1058396530)).replace(_str_b43be7(82, -1654900410), var2));
                  _jvm_bridge_311(var1, _jvm_bridge_310(this.lang, _str_b43be7(83, 2070240520)).replace(_str_b43be7(82, -1654900410), var2));
                  return;
               case 460291236:
                  _jvm_bridge_308(
                     var1,
                     _jvm_bridge_307(
                           this.lang,
                           new String(
                              new char[]{
                                 (char)('\udee7' ^ '\ude84'),
                                 (char)(5846 ^ 5818),
                                 (char)('끰' ^ '뀑'),
                                 (char)('ꌋ' ^ 'ꍥ'),
                                 (char)('\uef44' ^ '\uef69'),
                                 (char)('\udcc1' ^ '\udca0'),
                                 (char)('뙽' ^ '똙'),
                                 (char)('뇗' ^ '놺'),
                                 (char)(12654 ^ 12551),
                                 (char)('\uefd3' ^ '\uefbd'),
                                 (char)('\ue1a8' ^ '\ue186'),
                                 (char)(24093 ^ 24175),
                                 (char)('Ꝁ' ^ 'ꜥ'),
                                 (char)('굃' ^ '괭'),
                                 (char)('찜' ^ '챽'),
                                 (char)('튞' ^ '틳'),
                                 (char)('ꖟ' ^ 'ꗺ'),
                                 (char)(32466 ^ 32508),
                                 (char)(28091 ^ 28122),
                                 (char)(27423 ^ 27507),
                                 (char)(29665 ^ 29587),
                                 (char)(30029 ^ 29992),
                                 (char)(24211 ^ 24306),
                                 (char)('\ue49a' ^ '\ue4fe'),
                                 (char)(18276 ^ 18205),
                                 (char)(14850 ^ 14895),
                                 (char)('샛' ^ '삾'),
                                 (char)(20175 ^ 20151),
                                 (char)('豑' ^ '谸'),
                                 (char)(6674 ^ 6753),
                                 (char)('譹' ^ '謍'),
                                 (char)('Ꟊ' ^ 'Ꞻ')
                              }
                           )
                        )
                        .replace(
                           new String(
                              new char[]{
                                 (char)(20639 ^ 20666),
                                 (char)(27909 ^ 28006),
                                 (char)(27650 ^ 27758),
                                 (char)(32174 ^ 32207),
                                 (char)('뚆' ^ '뛨'),
                                 (char)(28744 ^ 28695),
                                 (char)('钤' ^ '铊'),
                                 (char)('숮' ^ '쉏'),
                                 (char)('\ued34' ^ '\ued59'),
                                 (char)('쏼' ^ '쎙'),
                                 (char)('\ue60c' ^ '\ue629')
                              }
                           ),
                           var2
                        )
                  );
                  switch (-1352615568) {
                     case -1352615568:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1397165536:
            throw null;
         default:
            throw null;
      }
   }

   private static Boolean _native_api_94(String var0, ClansDao var1) {
      switch ((1564 * 1565 & 1) != 0 ? 1984745527 : -444967397) {
         case -444967397:
            Iterator var2 = var1.getAllClanNames().iterator();

            while (true) {
               switch (var2.hasNext() ? -1663899263 : -631907591) {
                  case -1663899263:
                     String var3 = (String)var2.next();
                     String var4 = _jvm_bridge_313(_jvm_bridge_312(var3));
                     switch (var4.equalsIgnoreCase(var0) ? 1376593284 : 399031841) {
                        case 399031841:
                           switch (459722048) {
                              case 459722048:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1376593284:
                           return Boolean.valueOf((((58422172 ^ -58422171) + ((58422172 & -58422171) << 1)) != 0));
                        default:
                           throw null;
                     }
                  case -631907591:
                     return Boolean.valueOf(((1046342860 ^ 1046342860) != 0));
                  default:
                     throw null;
               }
            }
         case 1984745527:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_95(ChatColor var0) {
      switch ((4794 * 4795 & 1) != 0 ? 1167626359 : 1407136974) {
         case 1167626359:
            throw null;
         case 1407136974:
            return _jvm_bridge_314(var0).replace(String.valueOf((char)((31382671 ^ -31382504) + ((31382671 & -31382504) << 1))), "");
         default:
            throw null;
      }
   }

   private static String _native_api_96(String var0) {
      switch ((1928 * 1929 & 1) != 0 ? -1781728989 : -182011269) {
         case -1781728989:
            throw null;
         case -182011269:
            return _jvm_bridge_315(var0);
         default:
            throw null;
      }
   }

   private void _native_api_97(Clan var1, Player var2) {
      switch ((5445 * 5446 & 1) != 0 ? 1092007266 : 1936217386) {
         case 1092007266:
            throw null;
         case 1936217386:
            _jvm_bridge_316(this.glowUpdater, var2, var1);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_98(String var0, String var1, ClansDao var2) {
      switch ((2433 * 2434 & 1) != 0 ? -484359989 : 441382437) {
         case -484359989:
            throw null;
         case 441382437:
            var2.updatePrefix(var0, var1);
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_99(String[] var0, OfflinePlayer var1) {
      switch ((8272 * 8273 & 1) != 0 ? 1254723238 : 1822829318) {
         case 1254723238:
            throw null;
         case 1822829318:
            return var1.getName().equalsIgnoreCase(var0[(45250308 ^ -45250305) + ((45250308 & -45250305) << 1)]);
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_100(String var0) {
      switch ((8833 * 8834 & 1) != 0 ? 1580905221 : 161563243) {
         case 161563243:
            return (OfflinePlayer)Optional.ofNullable(Bukkit.getPlayer(var0)).orElse(Bukkit.getOfflinePlayer(var0));
         case 1580905221:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_101(LocalPlayer var0, ProtectedRegion var1) {
      switch ((7408 * 7409 & 1) != 0 ? -2134280490 : 646544914) {
         case -2134280490:
            throw null;
         case 646544914:
            return _jvm_bridge_317(var1, var0);
         default:
            throw null;
      }
   }

   private Boolean _native_api_102(String var1, CompletableFuture var2, ClansDao var3) {
      switch ((1545 * 1546 & 1) != 0 ? -1864912747 : 606447481) {
         case -1864912747:
            throw null;
         case 606447481:
            Iterator var4 = var3.getAllClanNames().iterator();

            while (true) {
               switch (var4.hasNext() ? 338425612 : 239247394) {
                  case 239247394:
                     var2.complete(null);
                     return Boolean.valueOf(((-132402234 ^ -132402234) != 0));
                  case 338425612:
                     String var5 = (String)var4.next();
                     String var6 = _jvm_bridge_319(_jvm_bridge_318(var5));
                     switch (var6.equalsIgnoreCase(var1) ? 1234226324 : 348714612) {
                        case 348714612:
                           switch (-498577522) {
                              case -498577522:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1234226324:
                           var2.complete(this.clanManager.getClan(var3.getClanOwnerByName(var5)).toCompletableFuture().join());
                           return Boolean.valueOf(((-228844950 + 228844951) != 0));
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

   private static ExtensionCallback _jvm_bridge_103(AdminCommandClan var0, String var1, CompletableFuture var2) {
      return var3 -> this._native_api_102(var1, var2, var3);
   }

   private static Predicate _jvm_bridge_104(LocalPlayer var0) {
      return var1 -> _native_api_101(var0, var1);
   }

   private static Function _jvm_bridge_105() {
      return var0 -> _native_api_100(var0);
   }

   private static Predicate _jvm_bridge_106(String[] var0) {
      return var1 -> _native_api_99(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_107(String var0, String var1) {
      return var2 -> _native_api_98(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_108(AdminCommandClan var0, Clan var1) {
      return var2 -> this._native_api_97(var1, var2);
   }

   private static Function _jvm_bridge_109() {
      return var0 -> _native_api_96(var0);
   }

   private static Predicate _jvm_bridge_110() {
      return Objects::nonNull;
   }

   private static Function _jvm_bridge_111() {
      return var0 -> _native_api_95(var0);
   }

   private static ExtensionCallback _jvm_bridge_112(String var0) {
      return var1 -> _native_api_94(var0, var1);
   }

   private static Consumer _jvm_bridge_113(AdminCommandClan var0, Player var1, String var2, Clan var3) {
      return var4 -> this._native_api_93(var1, var2, var3, var4);
   }

   private static ExtensionCallback _jvm_bridge_114(AdminCommandClan var0, Clan var1) {
      return var2 -> this._native_api_89(var1, var2);
   }

   private static Consumer _jvm_bridge_115(Player var0) {
      return var1 -> _native_api_87(var0, var1);
   }

   private static Consumer _jvm_bridge_116(Player var0) {
      return var1 -> _native_api_88(var0, var1);
   }

   private static Function _jvm_bridge_117() {
      return Bukkit::getOfflinePlayer;
   }

   private static Function _jvm_bridge_118(AdminCommandClan var0, Clan var1) {
      return var2 -> this._native_api_91(var1, var2);
   }

   private static Consumer _jvm_bridge_119(AdminCommandClan var0, ArrayList var1, Clan var2, int var3, String var4) {
      return var5 -> this._native_api_90(var1, var2, var3, var4, var5);
   }

   private static ExtensionCallback _jvm_bridge_120(OfflinePlayer var0) {
      return var1 -> _native_api_92(var0, var1);
   }

   private static void _native_clinit_121() {
      _c_a4e148 = new String[90];
      _b_6b8709 = new byte[90][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _sec_9d0843();
   }

   private static String _jvm_bridge_122(LangConfig var0) {
      return var0.decimalFormat();
   }

   private static void _jvm_bridge_123(AdminCommandClan.AdminCommandClanTabCompleter var0, ClanPlayerManager var1, ClanManager var2, JdbiExecutor var3) {
      var0.reload(var1, var2, var3);
   }

   private static void _jvm_bridge_124(AdminCommandClan var0, Player var1) {
      var0.sendUsage(var1);
   }

   private static String _jvm_bridge_125(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_126(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ClansPlugin _jvm_bridge_127() {
      return ClansPlugin.getInstance();
   }

   private static void _jvm_bridge_128(ClansPlugin var0) {
      var0.reload();
   }

   private static String _jvm_bridge_129(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_130(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_131(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_132(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_133(AdminCommandClan var0, String var1, CompletableFuture var2) {
      return _lambda_bridge_37(var0, var1, var2);
   }

   private static String _jvm_bridge_134(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_135(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_136(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandMenuHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_137(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandStorageHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_138(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandInvestHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_139(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandWithdrawHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_140(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandHomeHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_141(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandSetHomeHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_142(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandDelHomeHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_143(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandKickHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_144(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandPrefixHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_145(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandRenameHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_146(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandDisbandHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_147(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandGlowHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_148(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandInfoHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_149(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandPvpHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_150(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandInviteHandler(var1, var2, var3);
   }

   private static void _jvm_bridge_151(AdminCommandClan var0, Player var1, Clan var2, String[] var3) {
      var0.commandMoneyHandler(var1, var2, var3);
   }

   private static String _jvm_bridge_152(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_153(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_154(AdminCommandClan var0, Player var1) {
      var0.sendUsage(var1);
   }

   private static List _jvm_bridge_155(LangConfig var0, String var1) {
      return var0.getStringList(var1);
   }

   private static void _jvm_bridge_156(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_157(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_158(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_159(ClanMenuManager var0, Clan var1, boolean var2, Player var3) {
      return var0.createMainMenu(var1, var2, var3);
   }

   private static String _jvm_bridge_160(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_161(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_162(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_163(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_164(String var0) {
      return NumberUtils.isDigits(var0);
   }

   private static String _jvm_bridge_165(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_166(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_167(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_168(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_169(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_170(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_171(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_172(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_173(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static long _jvm_bridge_174(ClanSetting var0) {
      return var0.balanceLimit();
   }

   private static void _jvm_bridge_175(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_176(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_177(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_178(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_179(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_180(String var0) {
      return NumberUtils.isDigits(var0);
   }

   private static String _jvm_bridge_181(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_182(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_183(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_184(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_185(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_186(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_187(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_188(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_189(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_190(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_191(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_192(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_193(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_194(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_195(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static WorldGuardPlugin _jvm_bridge_196() {
      return WorldGuardPlugin.inst();
   }

   private static LocalPlayer _jvm_bridge_197(WorldGuardPlugin var0, Player var1) {
      return var0.wrapPlayer(var1);
   }

   private static WorldGuard _jvm_bridge_198() {
      return WorldGuard.getInstance();
   }

   private static WorldGuardPlatform _jvm_bridge_199(WorldGuard var0) {
      return var0.getPlatform();
   }

   private static World _jvm_bridge_200(org.bukkit.World var0) {
      return BukkitAdapter.adapt(var0);
   }

   private static RegionManager _jvm_bridge_201(RegionContainer var0, World var1) {
      return var0.get(var1);
   }

   private static BlockVector3 _jvm_bridge_202(double var0, double var2, double var4) {
      return BlockVector3.at(var0, var2, var4);
   }

   private static ApplicableRegionSet _jvm_bridge_203(RegionManager var0, BlockVector3 var1) {
      return var0.getApplicableRegions(var1);
   }

   private static Predicate _jvm_bridge_204(LocalPlayer var0) {
      return _lambda_bridge_38(var0);
   }

   private static String _jvm_bridge_205(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_206(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_207(ClanSetting var0) {
      return var0.homeCount();
   }

   private static String _jvm_bridge_208(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_209(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_210(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_211(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_212(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_213(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_214(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_215(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_216(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_217(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_218(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_219(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_220(ClanKickConfirmationMenu var0, Clan var1, String var2, Player var3, boolean var4) {
      return var0.create(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_221(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_222(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Function _jvm_bridge_223() {
      return _lambda_bridge_39();
   }

   private static Predicate _jvm_bridge_224(String[] var0) {
      return _lambda_bridge_40(var0);
   }

   private static String _jvm_bridge_225(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_226(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_227(String var0) {
      return ColorParser.parse(var0);
   }

   private static ExtensionConsumer _jvm_bridge_228(String var0, String var1) {
      return _lambda_bridge_41(var0, var1);
   }

   private static String _jvm_bridge_229(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_230(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_231(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_232(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Consumer _jvm_bridge_233(AdminCommandClan var0, Clan var1) {
      return _lambda_bridge_42(var0, var1);
   }

   private static String _jvm_bridge_234(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_235(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_236(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_237(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_238(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_239(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_240(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static int _jvm_bridge_241(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static String _jvm_bridge_242(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_243(ClansConfig var0) {
      return var0.getCreateMinNameLength();
   }

   private static void _jvm_bridge_244(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_245(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static String _jvm_bridge_246(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_247(ClanSetting var0) {
      return var0.renameNameLength();
   }

   private static void _jvm_bridge_248(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static int _jvm_bridge_249(ClansConfig var0) {
      return var0.getCreateMaxNameLength();
   }

   private static String _jvm_bridge_250(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static int _jvm_bridge_251(ClansConfig var0) {
      return var0.getCreateMaxNameLength();
   }

   private static void _jvm_bridge_252(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Set _jvm_bridge_253(AdminCommandClan var0, String var1) {
      return var0.getColorsOfString(var1);
   }

   private static Function _jvm_bridge_254() {
      return _lambda_bridge_43();
   }

   private static Set _jvm_bridge_255(AdminCommandClan var0, String var1) {
      return var0.getColorsOfString(var1);
   }

   private static Predicate _jvm_bridge_256() {
      return _lambda_bridge_44();
   }

   private static Function _jvm_bridge_257() {
      return _lambda_bridge_45();
   }

   private static String _jvm_bridge_258(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_259(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_260(String var0) {
      return _lambda_bridge_46(var0);
   }

   private static Consumer _jvm_bridge_261(AdminCommandClan var0, Player var1, String var2, Clan var3) {
      return _lambda_bridge_47(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_262(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_263(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static boolean _jvm_bridge_264(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static void _jvm_bridge_265(GlowUpdater var0, Clan var1) {
      var0.updateClanGlow(var1);
   }

   private static String _jvm_bridge_266(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_267(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_268(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_269(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ExtensionCallback _jvm_bridge_270(AdminCommandClan var0, Clan var1) {
      return _lambda_bridge_48(var0, var1);
   }

   private static Consumer _jvm_bridge_271(Player var0) {
      return _lambda_bridge_49(var0);
   }

   private static String _jvm_bridge_272(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_273(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_274(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_275(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_276(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_277(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_278(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_279(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_280(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_281(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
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

   private static void _jvm_bridge_285(GlowUpdater var0, Player var1, Clan var2) {
      var0.freshPlayer(var1, var2);
   }

   private static String _jvm_bridge_286(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_287(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_288(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_289(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_290(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_291(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_292(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static long _jvm_bridge_293(ClanSetting var0) {
      return var0.balanceLimit();
   }

   private static void _jvm_bridge_294(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ChatColor _jvm_bridge_295(char var0) {
      return ChatColor.getByChar(var0);
   }

   private static Consumer _jvm_bridge_296(Player var0) {
      return _lambda_bridge_50(var0);
   }

   private static void _jvm_bridge_297(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static List _jvm_bridge_298(LangConfig var0, String var1) {
      return var0.getStringList(var1);
   }

   private static int _jvm_bridge_299(TopEntry var0) {
      return var0.top();
   }

   private static Function _jvm_bridge_300() {
      return _lambda_bridge_51();
   }

   private static Function _jvm_bridge_301(AdminCommandClan var0, Clan var1) {
      return _lambda_bridge_52(var0, var1);
   }

   private static Consumer _jvm_bridge_302(AdminCommandClan var0, ArrayList var1, Clan var2, int var3, String var4) {
      return _lambda_bridge_53(var0, var1, var2, var3, var4);
   }

   private static int _jvm_bridge_303(ClanSetting var0) {
      return var0.lvl();
   }

   private static ExtensionCallback _jvm_bridge_304(OfflinePlayer var0) {
      return _lambda_bridge_54(var0);
   }

   private static String _jvm_bridge_305(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_306(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_307(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_308(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_309(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_310(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_311(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_312(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_313(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static String _jvm_bridge_314(ChatColor var0) {
      return var0.toString();
   }

   private static String _jvm_bridge_315(String var0) {
      return ColorParser.parse(var0);
   }

   private static void _jvm_bridge_316(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   private static boolean _jvm_bridge_317(ProtectedRegion var0, LocalPlayer var1) {
      return var0.isMember(var1);
   }

   private static String _jvm_bridge_318(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_319(String var0) {
      return ChatColor.stripColor(var0);
   }

   private static class AdminCommandClanTabCompleter implements TabCompleter {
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
      private ClanManager clanManager;
      private JdbiExecutor executor;
      private static String[] _c_f5df24;
      private static byte[][] _b_a6a092;

      public AdminCommandClanTabCompleter(ClanPlayerManager var1, ClanManager var2, JdbiExecutor var3) {
         this.playerManager = var1;
         this.clanManager = var2;
         this.executor = var3;
      }

      public void reload(ClanPlayerManager var1, ClanManager var2, JdbiExecutor var3) {
         this._native_api_21(var1, var2, var3);
      }

      @Nullable
      public List<String> onTabComplete(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
         return this._native_api_22(var1, var2, var3, var4);
      }

      private static ExtensionCallback _lambda_bridge_7(CompletableFuture var0) {
         return _jvm_bridge_27(var0);
      }

      private static ExtensionCallback _lambda_bridge_8(AdminCommandClan.AdminCommandClanTabCompleter var0, String var1, CompletableFuture var2) {
         switch ((8127 * 8128 & 1) != 0 ? 392181756 : -607266404) {
            case -607266404:
               return _jvm_bridge_28(var0, var1, var2);
            case 392181756:
               throw null;
            default:
               throw null;
         }
      }

      private static Predicate _lambda_bridge_9(AdminCommandClan.AdminCommandClanTabCompleter var0) {
         return _jvm_bridge_29(var0);
      }

      private static Function _lambda_bridge_10() {
         return _jvm_bridge_30();
      }

      private static Function _lambda_bridge_11() {
         return _jvm_bridge_31();
      }

      private static Function _lambda_bridge_12() {
         return _jvm_bridge_32();
      }

      private static Function _lambda_bridge_13() {
         return _jvm_bridge_33();
      }

      private static void _sec_6ebcc6() {
      }

      static {
         _native_clinit_34();
      }

      private static String _str_618a7b(int var0, int var1) {
         String var2 = _c_f5df24[var0];
         switch (var2 != null ? -1801778234 : -844020336) {
            case -1801778234:
               return var2;
            case -844020336:
               byte[] var3 = _b_a6a092[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -74,
                  -126,
                  -105,
                  67,
                  -78,
                  -106,
                  -84,
                  93,
                  30,
                  -11,
                  -124,
                  6,
                  -7,
                  85,
                  -54,
                  27,
                  -60,
                  10,
                  -73,
                  -29,
                  -6,
                  99,
                  -93,
                  -56,
                  -80,
                  39,
                  -103,
                  11,
                  50,
                  116,
                  37,
                  -16
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1569718049 : -809507751) {
                     case -1569718049:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (624941620) {
                           case 624941620:
                              continue;
                           default:
                              throw null;
                        }
                     case -809507751:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_f5df24[var0] = var7;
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
         _b_a6a092[0] = new byte[]{-80, 1, -33, 55, -92, 87, -28, 35, 22, 115, -61};
         _b_a6a092[1] = new byte[]{-50, -128, -28, -88, -39, -107};
         _b_a6a092[2] = new byte[]{-26, -101, -66, 17, -13, -113, -121};
         _b_a6a092[3] = new byte[]{-26, -31, 105, -10};
         _b_a6a092[4] = new byte[]{52, 84, 13, 68, 36};
         _b_a6a092[5] = new byte[]{107, -49, -34, 38, 124, -64, -16, 39};
         _b_a6a092[6] = new byte[]{-26, 109, -124, -119, -8, 99};
         _b_a6a092[7] = new byte[]{19, 91, 85, 120, 5, 92, 100};
         _b_a6a092[8] = new byte[]{-73, 78, 104, -51};
         _b_a6a092[9] = new byte[]{10, -57, 56, -66, 18, -37, 18};
         _b_a6a092[10] = new byte[]{9, 83, -8, 31, 6, 79, -54};
         _b_a6a092[11] = new byte[]{69, -75, -83, -4, 92, -86};
         _b_a6a092[12] = new byte[]{87, -39, 69, 88};
         _b_a6a092[13] = new byte[]{14, 66, 11, 55, 19, 92};
         _b_a6a092[14] = new byte[]{76, 8, -40, -97, 87, 28};
      }

      private static void _str_chunk_1() {
         _b_a6a092[15] = new byte[]{97, -85, -114, 126, 96, -72, -94};
         _b_a6a092[16] = new byte[]{44, -97, -90, -51};
         _b_a6a092[17] = new byte[]{121, 109, 118, -73};
         _b_a6a092[18] = new byte[]{-48, 109, 40};
         _b_a6a092[19] = new byte[]{90, 114, -56, -126, 29, 115, -8, -112, -67, 94, -42, -58, 79, -76};
         _b_a6a092[20] = new byte[]{-83, 119, -97, 108, -79, 103, -16, 114, 5, 21, -99, 39, -2, -88, -62, 36, -111, -8, -86, -52, -29, -126, -83, -21};
         _b_a6a092[21] = new byte[]{-35, -22, 67, -42, -102, -20, 110, -54, 40};
         _b_a6a092[22] = new byte[]{-103, -96, 29, -92, -46, -71, 37};
         _b_a6a092[23] = new byte[]{73, 31, 38, 14, 89};
         _b_a6a092[24] = new byte[]{-8, -3, -8, -28, -4, -24};
      }

      private void _native_api_21(ClanPlayerManager var1, ClanManager var2, JdbiExecutor var3) {
         switch ((2976 * 2977 & 1) != 0 ? 1813746210 : -1269328303) {
            case -1269328303:
               this.playerManager = var1;
               this.clanManager = var2;
               this.executor = var3;
               return;
            case 1813746210:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_22(CommandSender var1, Command var2, String var3, String[] var4) {
         switch ((2214 * 2215 & 1) != 0 ? -501980085 : 1843869239) {
            case -501980085:
               throw null;
            case 1843869239:
               switch (var1 instanceof Player ? 883086259 : -679447674) {
                  case -679447674:
                     return Collections.emptyList();
                  case 883086259:
                     Player var5 = (Player)var1;
                     switch (365411825) {
                        case 365411825:
                           switch (!var5.hasPermission(_str_618a7b(0, 438955877)) ? 1188087645 : -622231742) {
                              case -622231742:
                                 ArrayList var6 = new ArrayList();
                                 switch (var4.length) {
                                    case 1:
                                       var6.addAll(List.of(_str_618a7b(1, -2078316790), _str_618a7b(2, 642217523)));
                                       switch (-82122102) {
                                          case -82122102:
                                             return var6;
                                          default:
                                             throw null;
                                       }
                                    case 2:
                                       switch (!var4[(21612306 ^ -21612306) + ((21612306 & -21612306) << 1)].equals(_str_618a7b(2, 642217523))
                                          ? 41699288
                                          : -2141955012) {
                                          case -2141955012:
                                             CompletableFuture var7 = new CompletableFuture();
                                             this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_35(var7));
                                             var6.addAll((Collection)var7.join());
                                             switch (-495152325) {
                                                case -495152325:
                                                   return var6;
                                                default:
                                                   throw null;
                                             }
                                          case 41699288:
                                             return Collections.emptyList();
                                          default:
                                             throw null;
                                       }
                                    case 3:
                                       switch (!var4[-161389095 + 161389095].equals(_str_618a7b(2, 642217523)) ? 1396030237 : 1794400028) {
                                          case 1396030237:
                                             return Collections.emptyList();
                                          case 1794400028:
                                             String[] var10001 = new String[-184593889 + 184593906];
                                             var10001[(231266728 ^ -231266728) + ((231266728 & -231266728) << 1)] = _str_618a7b(3, -1064303043);
                                             var10001[254594434 ^ 254594435] = _str_618a7b(4, 1660205551);
                                             var10001[-222441423 + 222441425] = _str_618a7b(5, 222110890);
                                             var10001[(177668207 ^ -177668204) + ((177668207 & -177668204) << 1)] = _str_618a7b(6, -1352302279);
                                             var10001[-43566057 + 43566061] = _str_618a7b(7, 1236118998);
                                             var10001[(220616128 ^ -220616123) + ((220616128 & -220616123) << 1)] = _str_618a7b(8, -342711447);
                                             var10001[-235265379 + 235265385] = _str_618a7b(9, -1780801329);
                                             var10001[-216196664 ^ -216196657] = _str_618a7b(10, 872658139);
                                             var10001[-1817447896 ^ -1817447904] = _str_618a7b(11, -699639398);
                                             var10001[(90022843 ^ -90022834) + ((90022843 & -90022834) << 1)] = _str_618a7b(12, 1890661002);
                                             var10001[-82437232 + 82437242] = _str_618a7b(13, 318354120);
                                             var10001[-107947393 + 107947404] = _str_618a7b(14, -1121849464);
                                             var10001[1061798427 ^ 1061798423] = _str_618a7b(15, 1600798899);
                                             var10001[(119298547 ^ -119298534) + ((119298547 & -119298534) << 1)] = _str_618a7b(16, -111250947);
                                             var10001[-459909891 ^ -459909901] = _str_618a7b(17, -1685618266);
                                             var10001[-201950585 + 201950600] = _str_618a7b(18, 97491222);
                                             var10001[1077342734 ^ 1077342750] = _str_618a7b(11, -699639398);
                                             var6.addAll(List.of(var10001));
                                             switch (-193515834) {
                                                case -193515834:
                                                   return var6;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 4:
                                       switch (!var4[(75507707 ^ -75507707) + ((75507707 & -75507707) << 1)].equals(_str_618a7b(2, 642217523))
                                          ? 502847969
                                          : 399057354) {
                                          case 399057354:
                                             String var8 = var4[(70876765 ^ -70876764) + ((70876765 & -70876764) << 1)];
                                             CompletableFuture var9 = new CompletableFuture();
                                             this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_36(this, var8, var9));
                                             Clan var10 = (Clan)var9.join();
                                             switch (var10 != null ? -147892810 : 1346703131) {
                                                case -147892810:
                                                   int var12;
                                                   String var11 = var4[-1747446166 ^ -1747446168];
                                                   var12 = (248206328 ^ -248206329) + ((248206328 & -248206329) << 1);
                                                   label131:
                                                   switch (var11.hashCode()) {
                                                      case -1183699191:
                                                         switch (var11.equals(_str_618a7b(11, -699639398)) ? 327606080 : 21275107) {
                                                            case 21275107:
                                                               break label131;
                                                            case 327606080:
                                                               var12 = -78989985 + 78989987;
                                                               switch (633755991) {
                                                                  case 633755991:
                                                                     break label131;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case -980110702:
                                                         switch (var11.equals(_str_618a7b(13, 318354120)) ? 1701558261 : 803153255) {
                                                            case 803153255:
                                                               break label131;
                                                            case 1701558261:
                                                               var12 = -240188210 + 240188214;
                                                               break label131;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 3208415:
                                                         switch (var11.equals(_str_618a7b(8, -342711447)) ? -881087927 : 1981674920) {
                                                            case -881087927:
                                                               var12 = 1664998750 ^ 1664998750;
                                                               switch (190733066) {
                                                                  case 190733066:
                                                                     break label131;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 1981674920:
                                                               break label131;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 3291718:
                                                         switch (var11.equals(_str_618a7b(12, 1890661002)) ? 1329609011 : 561140854) {
                                                            case 561140854:
                                                               break label131;
                                                            case 1329609011:
                                                               var12 = (136769722 ^ -136769719) + ((136769722 & -136769719) << 1);
                                                               switch (1335036149) {
                                                                  case 1335036149:
                                                                     break label131;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1550547818:
                                                         label121:
                                                         switch (var11.equals(_str_618a7b(10, 872658139)) ? 2039605995 : -742928864) {
                                                            case -742928864:
                                                               break;
                                                            case 2039605995:
                                                               var12 = (4277868 ^ -4277867) + ((4277868 & -4277867) << 1);
                                                               switch (1514795089) {
                                                                  case 1514795089:
                                                                     break label121;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                   }

                                                   switch (var12) {
                                                      case 0:
                                                      case 1:
                                                         List var13 = var10.getAvailableClanHomeNames().stream().toList();
                                                         var6.addAll(var13);
                                                         switch (399664504) {
                                                            case 399664504:
                                                               return var6;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 2:
                                                         List var14 = Bukkit.getOnlinePlayers()
                                                            .stream()
                                                            .filter(_jvm_bridge_37(this))
                                                            .map(_jvm_bridge_38())
                                                            .collect(Collectors.toList());
                                                         var6.addAll(var14);
                                                         switch (1706487796) {
                                                            case 1706487796:
                                                               return var6;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 3:
                                                         List var15 = var10.getMembers().stream().map(_jvm_bridge_39()).collect(Collectors.toList());
                                                         var6.addAll(var15);
                                                      case 4:
                                                         List var16 = var10.getMembers()
                                                            .stream()
                                                            .map(_jvm_bridge_40())
                                                            .map(_jvm_bridge_41())
                                                            .collect(Collectors.toList());
                                                         var6.addAll(var16);
                                                         return var6;
                                                      default:
                                                         return var6;
                                                   }
                                                case 1346703131:
                                                   return var6;
                                                default:
                                                   throw null;
                                             }
                                          case 502847969:
                                             return Collections.emptyList();
                                          default:
                                             throw null;
                                       }
                                    default:
                                       return var6;
                                 }
                              case 1188087645:
                                 return Collections.emptyList();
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

      private static String _native_api_23(String var0) {
         switch ((8 * 9 & 1) != 0 ? -521100424 : 385535312) {
            case -521100424:
               throw null;
            case 385535312:
               Object var1 = Bukkit.getPlayer(var0);
               switch (var1 == null ? 74132033 : -1277700611) {
                  case 74132033:
                     var1 = Bukkit.getOfflinePlayer(var0);
                  case -1277700611:
                     return var1.getName();
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private boolean _native_api_24(Player var1) {
         switch ((6904 * 6905 & 1) != 0 ? 1939325703 : 2099999848) {
            case 1939325703:
               throw null;
            case 2099999848:
               ClanPlayer var2 = this.playerManager.getPlayer(var1);

               return ((switch (var2 != null ? -453346885 : -1372167333) {
                  case -453346885 -> {
                     switch (!var2.hasClan() ? -896255358 : -1698361677) {
                        case -1698361677:
                           break;
                        case -896255358:
                           yield (231860321 ^ -231860320) + ((231860321 & -231860320) << 1);
                           switch (553956053) {
                              case 553956053:
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case -1372167333 -> 2014789484 ^ 2014789484;
                  default -> throw null;
               }) != 0);
            default:
               throw null;
         }
      }

      private Boolean _native_api_25(String var1, CompletableFuture var2, ClansDao var3) {
         switch ((8040 * 8041 & 1) != 0 ? -343838866 : -774672141) {
            case -774672141:
               Iterator var4 = var3.getAllClanNames().iterator();

               while (true) {
                  switch (var4.hasNext() ? -466590316 : 708795681) {
                     case -466590316:
                        String var5 = (String)var4.next();
                        String var6 = _jvm_bridge_43(_jvm_bridge_42(var5));
                        switch (var6.equalsIgnoreCase(var1) ? 1319037741 : 1750523166) {
                           case 1319037741:
                              var2.complete(this.clanManager.getClan(var3.getClanOwnerByName(var5)).toCompletableFuture().join());
                              return Boolean.valueOf(((1531989362 ^ 1531989363) != 0));
                           case 1750523166:
                              switch (1604894566) {
                                 case 1604894566:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 708795681:
                        var2.complete(null);
                        return Boolean.valueOf(((281244847 ^ 281244847) != 0));
                     default:
                        throw null;
                  }
               }
            case -343838866:
               throw null;
            default:
               throw null;
         }
      }

      private static Boolean _native_api_26(CompletableFuture var0, ClansDao var1) {
         switch ((9759 * 9760 & 1) != 0 ? -2121257120 : -1095023796) {
            case -2121257120:
               throw null;
            case -1095023796:
               ArrayList var2 = new ArrayList();
               Iterator var3 = var1.getAllClanNames().iterator();

               while (true) {
                  switch (var3.hasNext() ? -1214248998 : 591923296) {
                     case -1214248998:
                        String var4 = (String)var3.next();
                        String var5 = _jvm_bridge_45(_jvm_bridge_44(var4));
                        var2.add(var5);
                        switch (-1263716847) {
                           case -1263716847:
                              continue;
                           default:
                              throw null;
                        }
                     case 591923296:
                        var0.complete(var2);
                        return Boolean.valueOf(((-141761665 + 141761666) != 0));
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private static ExtensionCallback _jvm_bridge_27(CompletableFuture var0) {
         return var1 -> _native_api_26(var0, var1);
      }

      private static ExtensionCallback _jvm_bridge_28(AdminCommandClan.AdminCommandClanTabCompleter var0, String var1, CompletableFuture var2) {
         return var3 -> this._native_api_25(var1, var2, var3);
      }

      private static Predicate _jvm_bridge_29(AdminCommandClan.AdminCommandClanTabCompleter var0) {
         return var1 -> this._native_api_24(var1);
      }

      private static Function _jvm_bridge_30() {
         return Player::getName;
      }

      private static Function _jvm_bridge_31() {
         return var0 -> _native_api_23(var0);
      }

      private static Function _jvm_bridge_32() {
         return Bukkit::getOfflinePlayer;
      }

      private static Function _jvm_bridge_33() {
         return OfflinePlayer::getName;
      }

      private static void _native_clinit_34() {
         _c_f5df24 = new String[25];
         _b_a6a092 = new byte[25][];
         _str_chunk_0();
         _str_chunk_1();
         _sec_6ebcc6();
      }

      private static ExtensionCallback _jvm_bridge_35(CompletableFuture var0) {
         return _lambda_bridge_7(var0);
      }

      private static ExtensionCallback _jvm_bridge_36(AdminCommandClan.AdminCommandClanTabCompleter var0, String var1, CompletableFuture var2) {
         return _lambda_bridge_8(var0, var1, var2);
      }

      private static Predicate _jvm_bridge_37(AdminCommandClan.AdminCommandClanTabCompleter var0) {
         return _lambda_bridge_9(var0);
      }

      private static Function _jvm_bridge_38() {
         return _lambda_bridge_10();
      }

      private static Function _jvm_bridge_39() {
         return _lambda_bridge_11();
      }

      private static Function _jvm_bridge_40() {
         return _lambda_bridge_12();
      }

      private static Function _jvm_bridge_41() {
         return _lambda_bridge_13();
      }

      private static String _jvm_bridge_42(String var0) {
         return ColorParser.parse(var0);
      }

      private static String _jvm_bridge_43(String var0) {
         return ChatColor.stripColor(var0);
      }

      private static String _jvm_bridge_44(String var0) {
         return ColorParser.parse(var0);
      }

      private static String _jvm_bridge_45(String var0) {
         return ChatColor.stripColor(var0);
      }
   }
}
