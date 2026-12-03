package t.me.bruhstudio.bruhfunclan.fun;

import io.papermc.paper.event.player.AsyncChatEvent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.Supplier;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanPermission;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.menu.ClanGlobalGlowMenu;
import t.me.bruhstudio.bruhfunclan.theme.SharedClanMenuTheme;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class FunCommands implements Listener {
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
   private static final Set<String> COOLDOWN_SUBS = Set.of(_str_d1e643(54, 1952740261), _str_d1e643(55, -700721682), _str_d1e643(56, -1208776587));
   private final Fun fun;
   private final Set<UUID> chatToggled = ConcurrentHashMap.newKeySet();
   private final Map<String, Integer> lastOpen = new HashMap<>();
   private static String[] _c_966043 = new String[63];
   private static byte[][] _b_eb02d7 = new byte[63][];

   public FunCommands(Fun var1) {
      this.fun = var1;
      ClansPlugin var2 = var1.plugin;
      SharedClanMenuTheme.install(var2);
      CommandExecutor var3 = _lambda_bridge_31(this);
      CommandExecutor var4 = _lambda_bridge_32(this);
      if (var2.getCommand(
            new String(
               new char[]{
                  (char)('훏' ^ '횬'),
                  (char)(17608 ^ 17572),
                  (char)('蓞' ^ '蒿'),
                  (char)('둆' ^ '됨'),
                  (char)(13211 ^ 13304),
                  (char)('톽' ^ '퇕'),
                  (char)('\uef48' ^ '\uef29'),
                  (char)('뺖' ^ '뻢'),
                  (char)(27206 ^ 27186),
                  (char)('\ue313' ^ '\ue37c'),
                  (char)(23517 ^ 23482),
                  (char)('錟' ^ '鍸'),
                  (char)(12849 ^ 12893),
                  (char)('魊' ^ '鬯')
               }
            )
         )
         != null) {
         var2.getCommand(
               new String(
                  new char[]{
                     (char)('쩝' ^ '쨾'),
                     (char)(29948 ^ 29840),
                     (char)('苉' ^ '芨'),
                     (char)('ꕶ' ^ 'ꔘ'),
                     (char)('턙' ^ '텺'),
                     (char)('썉' ^ '쌡'),
                     (char)('뙨' ^ '똉'),
                     (char)(23334 ^ 23378),
                     (char)('\ud92f' ^ '\ud95b'),
                     (char)('좌' ^ '죣'),
                     (char)(27244 ^ 27147),
                     (char)('\ued70' ^ '\ued17'),
                     (char)(22662 ^ 22762),
                     (char)('鈰' ^ '鉕')
                  }
               )
            )
            .setExecutor(var3);
      }

      if (var2.getCommand(_str_d1e643(0, 735102916)) != null) {
         var2.getCommand(_str_d1e643(0, 735102916)).setExecutor(var4);
      }

      CommandExecutor var5 = _lambda_bridge_33(this);
      CommandExecutor var6 = _lambda_bridge_34(this);
      if (var2.getCommand(_str_d1e643(1, -1243143657)) != null) {
         var2.getCommand(_str_d1e643(1, -1243143657)).setExecutor(var5);
      }

      if (var2.getCommand(_str_d1e643(2, 398425586)) != null) {
         var2.getCommand(_str_d1e643(2, 398425586)).setExecutor(var6);
      }
   }

   private boolean dispatch(CommandSender var1, String var2) {
      return this._native_api_54(var1, var2);
   }

   public void startTasks() {
      this._native_api_55();
   }

   public boolean handle(Player var1, ClanPlayer var2, String[] var3) {
      return this._native_api_56(var1, var2, var3);
   }

   private boolean requireClan(Player var1, ClanPlayer var2) {
      return this._native_api_57(var1, var2);
   }

   public void help(Player var1, ClanPlayer var2) {
      this._native_api_58(var1, var2);
   }

   private void info(Player var1, Clan var2) {
      this._native_api_59(var1, var2);
   }

   private void history(Player var1, Clan var2, String var3) {
      this._native_api_60(var1, var2, var3);
   }

   private boolean toggleChat(CommandSender var1) {
      return this._native_api_61(var1);
   }

   private boolean toggleTp(CommandSender var1) {
      return this._native_api_62(var1);
   }

   public boolean tpEnabled(String var1) {
      return this._native_api_63(var1);
   }

   public void sendClanChat(Player var1, String var2) {
      this._native_api_64(var1, var2);
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void onChat(AsyncChatEvent var1) {
      this._native_api_65(var1);
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      this._native_api_66(var1);
   }

   private void homeCommand(Player var1, ClanPlayer var2, String[] var3) {
      this._native_api_67(var1, var2, var3);
   }

   public void teleportHome(Player var1, Clan var2, String var3) {
      this._native_api_68(var1, var2, var3);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onDeath(PlayerDeathEvent var1) {
      this._native_api_69(var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_73e8cc();
   }

   private static CommandExecutor _lambda_bridge_31(FunCommands var0) {
      return _jvm_bridge_83(var0);
   }

   private static CommandExecutor _lambda_bridge_32(FunCommands var0) {
      return _jvm_bridge_84(var0);
   }

   private static CommandExecutor _lambda_bridge_33(FunCommands var0) {
      return _jvm_bridge_85(var0);
   }

   private static CommandExecutor _lambda_bridge_34(FunCommands var0) {
      return _jvm_bridge_86(var0);
   }

   private static Runnable _lambda_bridge_35(FunCommands var0, ClansPlugin var1) {
      switch ((7019 * 7020 & 1) != 0 ? -1356278258 : 201498658) {
         case -1356278258:
            throw null;
         case 201498658:
            return _jvm_bridge_87(var0, var1);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_36(FunCommands var0) {
      return _jvm_bridge_88(var0);
   }

   private static Runnable _lambda_bridge_37(FunCommands var0, ClansPlugin var1) {
      switch ((1913 * 1914 & 1) != 0 ? 523455357 : -1367173186) {
         case -1367173186:
            return _jvm_bridge_89(var0, var1);
         case 523455357:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_38(FunCommands var0, Player var1, ClanPlayer var2) {
      switch ((1970 * 1971 & 1) != 0 ? -1480627426 : 1408523458) {
         case -1480627426:
            throw null;
         case 1408523458:
            return _jvm_bridge_90(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_39(FunCommands var0, Player var1, Clan var2) {
      switch ((3361 * 3362 & 1) != 0 ? 1211849875 : -1800019371) {
         case -1800019371:
            return _jvm_bridge_91(var0, var1, var2);
         case 1211849875:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_40(FunCommands var0, Player var1, Clan var2) {
      switch ((3216 * 3217 & 1) != 0 ? 1514626827 : 662183278) {
         case 662183278:
            return _jvm_bridge_92(var0, var1, var2);
         case 1514626827:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_41(FunCommands var0, AsyncChatEvent var1, String var2) {
      switch ((6176 * 6177 & 1) != 0 ? -1476101230 : 657858009) {
         case -1476101230:
            throw null;
         case 657858009:
            return _jvm_bridge_93(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_42(String[] var0) {
      return _jvm_bridge_94(var0);
   }

   private static Predicate _lambda_bridge_43(ClanPlayer var0) {
      return _jvm_bridge_95(var0);
   }

   private static void _sec_73e8cc() {
   }

   private static Set _f_efa64c() {
      return COOLDOWN_SUBS;
   }

   private static String _str_d1e643(int var0, int var1) {
      String var2 = _c_966043[var0];
      switch (var2 != null ? -2046523477 : 303507938) {
         case -2046523477:
            return var2;
         case 303507938:
            byte[] var3 = _b_eb02d7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               118,
               -107,
               -34,
               -23,
               31,
               -39,
               89,
               73,
               -63,
               19,
               117,
               -12,
               121,
               -11,
               -100,
               125,
               114,
               -95,
               -66,
               42,
               74,
               103,
               86,
               53,
               34,
               22,
               -34,
               -120,
               42,
               -35,
               87,
               88
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1392252992 : -1246634002) {
                  case -1246634002:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_966043[var0] = var7;
                     return var7;
                  case 1392252992:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1653679795) {
                        case 1653679795:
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
      _b_eb02d7[0] = new byte[]{-47, 62, 111, -84, -81, 110, -3, 13, 98, -77, -55, -70};
      _b_eb02d7[1] = new byte[]{2, -60};
      _b_eb02d7[2] = new byte[]{-25, -101, 9, -111, -99};
      _b_eb02d7[3] = new byte[]{-68, -48, -60, 104};
      _b_eb02d7[4] = new byte[]{65, -93, -66, -49};
      _b_eb02d7[5] = new byte[]{69, -64, 107};
      _b_eb02d7[6] = new byte[]{54, -101, 49, 22, 84, -63, -73};
      _b_eb02d7[7] = new byte[]{70, 76, -20, -2};
      _b_eb02d7[8] = new byte[]{-18, 116, -63, 71, -128, 35, 76};
      _b_eb02d7[9] = new byte[]{-50, 76, -100, 57};
      _b_eb02d7[10] = new byte[]{-116, -111, 72, -119};
      _b_eb02d7[11] = new byte[]{34, 117, 3, 121};
      _b_eb02d7[12] = new byte[]{
         32, 40, -6, -59, 75, 101, 116, 38, -105, -83, 93, -37, 98, 74, -80, 82, 50, 93, -128, 2, 11, -35, 112, 1, 99, -23, -12, -91, 126, 97
      };
      _b_eb02d7[13] = new byte[]{-59};
      _b_eb02d7[14] = new byte[]{88, 76, 106, 8, 51, 1, -28, -21, -17, -55, -51, 22, 25, 32, 45, -112, 75, 57, 15, -61, 107, -95};
   }

   private static void _str_chunk_1() {
      _b_eb02d7[15] = new byte[]{-42};
      _b_eb02d7[16] = new byte[]{-67, -63, 25, 86, -98, -115, -98, -30, 6, 78, -71};
      _b_eb02d7[17] = new byte[]{
         29,
         126,
         -52,
         46,
         118,
         51,
         66,
         -51,
         -86,
         -5,
         107,
         48,
         95,
         22,
         -113,
         -72,
         13,
         11,
         -89,
         -27,
         35,
         -105,
         92,
         -19,
         79,
         -65,
         -59,
         75,
         81,
         56,
         74,
         -98,
         27,
         117
      };
      _b_eb02d7[18] = new byte[]{91, -54, -128, -66, 39};
      _b_eb02d7[19] = new byte[]{104, -27, 119, 19, 70, -86, -13, -79, -44, 104, -56, 76, 125, -114, 35};
      _b_eb02d7[20] = new byte[]{-28, -108, 62, -15, -54, -38, -70, 95, 94, 25, -127, -82, -10, -5, 125};
      _b_eb02d7[21] = new byte[]{-35, 105, -21, 86, -9, 52, 115, -24, 42, -31, 71};
      _b_eb02d7[22] = new byte[]{74, 99, -93, 52, 96, 62, 59, -118, -67, -21, 7, 33};
      _b_eb02d7[23] = new byte[]{-52, -93, -108, -101, -30, -19, 28, 58, 119, 56};
      _b_eb02d7[24] = new byte[]{-49, 86, 92, 121};
      _b_eb02d7[25] = new byte[]{67, -11};
      _b_eb02d7[26] = new byte[]{-83, -17, -37, -74, -60};
      _b_eb02d7[27] = new byte[]{125, 119, -92};
      _b_eb02d7[28] = new byte[]{-120, 71, 126, -24, -24, 28};
      _b_eb02d7[29] = new byte[]{4, 105, 43, 79, 97, 39, -91};
   }

   private static void _str_chunk_2() {
      _b_eb02d7[30] = new byte[]{25, 103, -2};
      _b_eb02d7[31] = new byte[]{74, -54, -37, -120, 43, -111, 66};
      _b_eb02d7[32] = new byte[]{37, -40, -19, 112, 75, -113, 96, -118, -97, 90, 69, 109, 59};
      _b_eb02d7[33] = new byte[]{-12, -1, 90, -45, -102, -88, -41, 41, 91, 113, -27, -33, -66, -123, 2, 73, -3};
      _b_eb02d7[34] = new byte[]{-37, 29, 35, -75, -75, 74, -82, 79, 112, -101, -113, -80, -39};
      _b_eb02d7[35] = new byte[]{-58, 99, -21, 23, -88, 52, 102, -19, 117, -27, 93, 27};
      _b_eb02d7[36] = new byte[]{-43, -16, -76, -104};
      _b_eb02d7[37] = new byte[]{-93, 89, 115, 104};
      _b_eb02d7[38] = new byte[]{-112, 20, 65, -54, -2, 67, -52, 48, 41, -108, -10, -41, -110, 111};
      _b_eb02d7[39] = new byte[]{-102, 47, 31, -82};
      _b_eb02d7[40] = new byte[]{89, 3, -35, 14};
      _b_eb02d7[41] = new byte[]{-16, -16, -118, -15};
      _b_eb02d7[42] = new byte[]{-78, -117, 115, 82, -40};
      _b_eb02d7[43] = new byte[]{
         -52, 89, 62, 63, -24, 9, -86, -108, 126, -38, -116, 98, -60, 48, 123, -92, -34, 109, 75, -65, -4, -80, -71, -24, -119, -101, 41, 81, -97, 8, -77
      };
      _b_eb02d7[44] = new byte[]{-111, 50, -25, -99, -75, 98, 115, 54, 35, -79, 85, -64, -103, 91, -94, 6, -125, 6, -110, 29, -72, -51, 98, 90, -61};
   }

   private static void _str_chunk_3() {
      _b_eb02d7[45] = new byte[]{-13, -8, -94, 96, -104, -75, 44, -125, 68, 125, 5, 126, -78, -108, -27, -8, -32, -115, -55, -95, -34, 8, 38, -91};
      _b_eb02d7[46] = new byte[]{-104, 119, -124, -54, -78, 34, 9, 42};
      _b_eb02d7[47] = new byte[]{123, 9, 77, -81, 78, 80, -44, 75};
      _b_eb02d7[48] = new byte[]{-65, -119, 12, 27, -128, -55, -119, -83, 8};
      _b_eb02d7[49] = new byte[]{
         97, -97, -3, -25, 10, -46, 115, 4, -42, 26, 90, -7, 32, -13, -70, 127, 114, -22, -121, 32, 74, 106, 119, 35, 34, 94, -13, -121, 63, -42
      };
      _b_eb02d7[50] = new byte[]{85, 104, -75, 65, 121, 37, 48, -22, -17};
      _b_eb02d7[51] = new byte[]{
         -68, 88, 110, 42, -41, 21, -32, -55, 11, -35, -55, 52, -2, 63, 46, -66, -66, 45, 13, -21, -105, -24, -18, -29, -30, -57, 119, 85
      };
      _b_eb02d7[52] = new byte[]{5, -54, 36, -116, 44, -79, -94, 32, -6, 65, -59};
      _b_eb02d7[53] = new byte[]{-106, -2, 30, 110, -3, -77, -112, -115, 33, 123, -71, 112, -44, -103, 94, -6, -108, -117, 125, -81, -28, 19, -98, -83, -52};
      _b_eb02d7[54] = new byte[]{-92, -113, -50, -11, -34, -40, 92, 74};
      _b_eb02d7[55] = new byte[]{-22, 37, -117, 94, -100, 105};
      _b_eb02d7[56] = new byte[]{106, 115, 91, 59, 25, 37};
      _b_eb02d7[57] = new byte[]{-85, -107, 50, -99, -127, -52, -66, 49, 83, 72, -108, -127, -2, -28};
      _b_eb02d7[58] = new byte[]{-104, -13, -24, 115, -23, -69, 59, -45, 47, 96, 82, 96, -117, -101, -86, -9, -46, -64, -99, -80, -90, 21, 102, -93};
      _b_eb02d7[59] = new byte[]{-21, -68, -74, -63, -63, -30, 39, 99, 1};
   }

   private static void _str_chunk_4() {
      _b_eb02d7[60] = new byte[]{-98, 36, 107, -78, -72, 101, -17};
      _b_eb02d7[61] = new byte[]{-72, -96, 84, 16, -59};
      _b_eb02d7[62] = new byte[]{-102, 0, 21, -5, -13, 77};
   }

   private boolean _native_api_54(CommandSender var1, String var2) {
      switch ((736 * 737 & 1) != 0 ? 136898190 : 1067094143) {
         case 136898190:
            throw null;
         case 1067094143:
            switch (var1 instanceof Player ? -21811852 : -1423609084) {
               case -21811852:
                  Bukkit.dispatchCommand((Player)var1, var2);
               case -1423609084:
                  return ((-22215323 + 22215324) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_55() {
      switch ((2967 * 2968 & 1) != 0 ? 1108282188 : 1031434640) {
         case 1031434640:
            ClansPlugin var1 = this.fun.plugin;
            Bukkit.getScheduler()
               .runTaskTimer(var1, _jvm_bridge_96(this, var1), 7273139181922349294L ^ 7273139181922350174L, 8377036003518117111L ^ 8377036003518115911L);
            Bukkit.getScheduler()
               .runTaskTimer(var1, _jvm_bridge_97(this), 116691168535485652L ^ 116691168535481252L, 3261106535160920862L ^ 3261106535160917102L);
            long var2 = this.fun
                  .cfg
                  .getLong(
                     new String(
                        new char[]{
                           (char)('ꛫ' ^ 'Ꚙ'),
                           (char)('觜' ^ '覨'),
                           (char)('霛' ^ '靴'),
                           (char)(4520 ^ 4570),
                           (char)(26559 ^ 26590),
                           (char)(18721 ^ 18758),
                           (char)('먉' ^ '멬'),
                           (char)(26111 ^ 26065),
                           (char)('ꬓ' ^ 'ꭶ'),
                           (char)(14254 ^ 14294),
                           (char)('鞃' ^ '音'),
                           (char)('\uea0a' ^ '\uea63'),
                           (char)('ꋟ' ^ 'ꊭ'),
                           (char)('荵' ^ '茐'),
                           (char)('햣' ^ '햎'),
                           (char)('갰' ^ '걓'),
                           (char)(27773 ^ 27669),
                           (char)(21954 ^ 21927),
                           (char)('\uefe5' ^ '\uef86'),
                           (char)(19500 ^ 19527),
                           (char)('꿏' ^ '꿢'),
                           (char)(9715 ^ 9600),
                           (char)(11358 ^ 11323),
                           (char)('퐴' ^ '푗'),
                           (char)('놷' ^ '뇘'),
                           (char)(19383 ^ 19417),
                           (char)('킬' ^ '탈'),
                           (char)(20401 ^ 20418)
                        }
                     )
                  )
               * (-5671175506347303833L ^ -5671175506347303821L);
            Bukkit.getScheduler().runTaskTimer(var1, _jvm_bridge_98(this, var1), var2, var2);
            return;
         case 1108282188:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_56(Player var1, ClanPlayer var2, String[] var3) {
      switch ((3691 * 3692 & 1) != 0 ? 677188701 : 1471808793) {
         case 677188701:
            throw null;
         case 1471808793:
            switch (var3.length == 0 ? -1020590492 : -214343307) {
               case -1020590492:
                  _jvm_bridge_99(this, var1, var2);
                  return (((107088868 ^ -107088867) + ((107088868 & -107088867) << 1)) != 0);
               case -214343307:
                  String var4 = var3[-19308522 + 19308522].toLowerCase();
                  switch (_jvm_bridge_100().contains(var4) ? 430034893 : -665219766) {
                     case 430034893:
                        switch (_jvm_bridge_101(this.fun, var1) ? 1013877904 : -555458781) {
                           case -555458781:
                              break;
                           case 1013877904:
                              return (((166418795 ^ -166418794) + ((166418795 & -166418794) << 1)) != 0);
                           default:
                              throw null;
                        }
                     case -665219766:
                        int var6;
                        var6 = (161112981 ^ -161112982) + ((161112981 & -161112982) << 1);
                        label268:
                        switch (var4.hashCode()) {
                           case -1479405471:
                              switch (var4.equals(_str_d1e643(6, -1633846235)) ? 664084509 : 93837909) {
                                 case 93837909:
                                    break label268;
                                 case 664084509:
                                    var6 = 804546768 ^ 804546771;
                                    switch (541631825) {
                                       case 541631825:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 115029:
                              switch (var4.equals(_str_d1e643(5, 1019558471)) ? -1607134901 : 964146702) {
                                 case -1607134901:
                                    var6 = -98352228 + 98352230;
                                    switch (1829929575) {
                                       case 1829929575:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 case 964146702:
                                    break label268;
                                 default:
                                    throw null;
                              }
                           case 3052376:
                              switch (var4.equals(_str_d1e643(9, -1541164581)) ? 891007045 : -686681220) {
                                 case -686681220:
                                    break label268;
                                 case 891007045:
                                    var6 = -48625863 + 48625869;
                                    switch (1651153073) {
                                       case 1651153073:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 3175821:
                              switch (var4.equals(_str_d1e643(11, -407729101)) ? 1607900764 : 76720393) {
                                 case 76720393:
                                    break label268;
                                 case 1607900764:
                                    var6 = 425361406 ^ 425361398;
                                    break label268;
                                 default:
                                    throw null;
                              }
                           case 3198785:
                              switch (var4.equals(_str_d1e643(3, -243916638)) ? 2049096045 : 2060167731) {
                                 case 2049096045:
                                    var6 = (215216775 ^ -215216775) + ((215216775 & -215216775) << 1);
                                    switch (-166825005) {
                                       case -166825005:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 case 2060167731:
                                    break label268;
                                 default:
                                    throw null;
                              }
                           case 3208415:
                              switch (var4.equals(_str_d1e643(10, 100363154)) ? 939567202 : 1117843835) {
                                 case 939567202:
                                    var6 = (13081485 ^ -13081478) + ((13081485 & -13081478) << 1);
                                    switch (-1139506450) {
                                       case -1139506450:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 case 1117843835:
                                    break label268;
                                 default:
                                    throw null;
                              }
                           case 3237038:
                              switch (var4.equals(_str_d1e643(7, 2018817881)) ? -1252848366 : 403694939) {
                                 case -1252848366:
                                    var6 = (215486683 ^ -215486679) + ((215486683 & -215486679) << 1);
                                    switch (532891720) {
                                       case 532891720:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 case 403694939:
                                    break label268;
                                 default:
                                    throw null;
                              }
                           case 3347807:
                              switch (var4.equals(_str_d1e643(4, 1393447770)) ? 1925631379 : 1548210464) {
                                 case 1548210464:
                                    break label268;
                                 case 1925631379:
                                    var6 = 986610230 ^ 986610231;
                                    switch (-1796173543) {
                                       case -1796173543:
                                          break label268;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 926934164:
                              switch (var4.equals(_str_d1e643(8, -630421264)) ? -1426109662 : -504267761) {
                                 case -1426109662:
                                    var6 = (224824694 ^ -224824689) + ((224824694 & -224824689) << 1);
                                    switch (-356129248) {
                                       case -356129248:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case -504267761:
                                    break;
                                 default:
                                    throw null;
                              }
                        }

                        switch (var6) {
                           case 0:
                              _jvm_bridge_102(this, var1, var2);
                              return ((-30172333 + 30172334) != 0);
                           case 1:
                              switch (!var2.hasClan() ? 402891382 : -612360101) {
                                 case -612360101:
                                    _jvm_bridge_106(this.fun.ui, var1, var2.getClan(), ((-34174346 + 34174346) != 0)).open(var1);
                                    var1.playSound(var1.getEyeLocation(), Sound.UI_BUTTON_CLICK, 1.0F, 1.0F);
                                    return (((31490006 ^ -31490005) + ((31490006 & -31490005) << 1)) != 0);
                                 case 402891382:
                                    _jvm_bridge_105(var1, _jvm_bridge_104(_jvm_bridge_103(this.fun.plugin), _str_d1e643(12, 1095356981)));
                                    return ((-198389193 + 198389194) != 0);
                                 default:
                                    throw null;
                              }
                           case 2:
                              label313: {
                                 FunUi var10000;

                                 var10000 = this.fun.ui;
                              }
                           case 3:
                              switch (!_jvm_bridge_109(this, var1, var2) ? 136492510 : 1252358552) {
                                 case 136492510:
                                    return (((235535145 ^ -235535144) + ((235535145 & -235535144) << 1)) != 0);
                                 case 1252358552:
                                    Clan var7 = var2.getClan();
                                    _jvm_bridge_111(this.fun.ui, var1, var7, ((-140267299 + 140267299) != 0), _jvm_bridge_110(this, var1, var7)).open(var1);
                                    return ((71897294 ^ 71897295) != 0);
                                 default:
                                    throw null;
                              }
                           case 4:
                              switch (!_jvm_bridge_112(this, var1, var2) ? 570260820 : -547255671) {
                                 case -547255671:
                                    _jvm_bridge_113(this, var1, var2.getClan());
                                    return (((265293752 ^ -265293751) + ((265293752 & -265293751) << 1)) != 0);
                                 case 570260820:
                                    return ((-154657211 + 154657212) != 0);
                                 default:
                                    throw null;
                              }
                           case 5:
                              switch (!_jvm_bridge_114(this, var1, var2) ? -624504638 : 470503860) {
                                 case -624504638:
                                    return (((227644715 ^ -227644714) + ((227644715 & -227644714) << 1)) != 0);
                                 case 470503860:
                                    _jvm_bridge_115(
                                       this,
                                       var1,
                                       var2.getClan(),
                                       switch (var3.length > (93846556 ^ -93846555) + ((93846556 & -93846555) << 1) ? 1995663110 : 489843683) {
                                          case 489843683 -> _str_d1e643(13, 587293826);
                                          case 1995663110 -> {
                                             yield var3[-1674197191 ^ -1674197192];
                                             switch (-2089087279) {
                                                case -2089087279:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> throw null;
                                       }
                                    );
                                    return (((123216910 ^ -123216909) + ((123216910 & -123216909) << 1)) != 0);
                                 default:
                                    throw null;
                              }
                           case 6:
                              switch (var3.length < (-1923725966 ^ -1923725968) ? -1984189637 : -1859724719) {
                                 case -1984189637:
                                    _jvm_bridge_118(var1, _jvm_bridge_117(_jvm_bridge_116(this.fun.plugin), _str_d1e643(14, -1931889075)));
                                    return (((37175566 ^ -37175565) + ((37175566 & -37175565) << 1)) != 0);
                                 case -1859724719:
                                    _jvm_bridge_119(
                                       this,
                                       var1,
                                       String.join(
                                          _str_d1e643(15, 1855004544),
                                          Arrays.copyOfRange(var3, (183752296 ^ -183752295) + ((183752296 & -183752295) << 1), var3.length)
                                       )
                                    );
                                    return ((-257048051 + 257048052) != 0);
                                 default:
                                    throw null;
                              }
                           case 7:
                              _jvm_bridge_120(this, var1, var2, var3);
                              return (((10350824 ^ -10350823) + ((10350824 & -10350823) << 1)) != 0);
                           case 8:
                              switch (!_jvm_bridge_121(this, var1, var2) ? -1947975410 : 1508359536) {
                                 case -1947975410:
                                    return ((-1670932888 ^ -1670932887) != 0);
                                 case 1508359536:
                                    Clan var8 = var2.getClan();
                                    switch (!_jvm_bridge_122(var8.getSetting()) ? -1294209393 : -198371411) {
                                       case -1294209393:
                                          _jvm_bridge_123(this.fun, var1, _str_d1e643(16, -928499540), new Object[-15498495 + 15498495]);
                                          return ((918030048 ^ 918030049) != 0);
                                       case -198371411:
                                          switch (!_jvm_bridge_125(_jvm_bridge_124(this.fun.plugin)) ? 1596560625 : -2097798033) {
                                             case -2097798033:
                                                _jvm_bridge_131(_jvm_bridge_129(this.fun.plugin), var8, _jvm_bridge_130(this, var1, var8)).open(var1);
                                                return ((-545635306 ^ -545635305) != 0);
                                             case 1596560625:
                                                _jvm_bridge_128(var1, _jvm_bridge_127(_jvm_bridge_126(this.fun.plugin), _str_d1e643(17, -1434483704)));
                                                return ((-167590376 + 167590377) != 0);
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
                              return (((121730685 ^ -121730685) + ((121730685 & -121730685) << 1)) != 0);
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

   private boolean _native_api_57(Player var1, ClanPlayer var2) {
      switch ((3697 * 3698 & 1) != 0 ? 61517145 : 914733119) {
         case 61517145:
            throw null;
         case 914733119:
            switch (var2.hasClan() ? 902935903 : -1734487773) {
               case -1734487773:
                  _jvm_bridge_132(
                     this.fun,
                     var1,
                     new String(
                        new char[]{
                           (char)('퉵' ^ '툛'),
                           (char)(20746 ^ 20837),
                           (char)(30370 ^ 30351),
                           (char)(26676 ^ 26711),
                           (char)('뤄' ^ '륨'),
                           (char)(32197 ^ 32164),
                           (char)(13205 ^ 13307)
                        }
                     ),
                     new Object[1551945657 ^ 1551945657]
                  );
                  return ((1310705630 ^ 1310705630) != 0);
               case 902935903:
                  return ((-169133797 + 169133798) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_58(Player var1, ClanPlayer var2) {
      switch ((3023 * 3024 & 1) != 0 ? 968045748 : 265356532) {
         case 265356532:
            _jvm_bridge_134(
               var1,
               _jvm_bridge_133(
                  this.fun,
                  this.fun
                     .cfg
                     .getString(
                        new String(
                           new char[]{
                              (char)('꼝' ^ '꽵'),
                              (char)('趐' ^ '践'),
                              (char)(19040 ^ 18956),
                              (char)(17670 ^ 17782),
                              (char)('\uddc7' ^ '\udde9'),
                              (char)(29206 ^ 29282),
                              (char)(9364 ^ 9469),
                              (char)(6449 ^ 6469),
                              (char)(12807 ^ 12907),
                              (char)(10432 ^ 10405)
                           }
                        )
                     ),
                  new Object[-155714398 + 155714398]
               )
            );
            switch (var2 != null ? -1791229617 : -1611575800) {
               case -1791229617:
                  switch (var2.hasClan() ? 1426164389 : 1586384515) {
                     case 1426164389:
                        Iterator var5 = this.fun
                           .cfg
                           .getStringList(
                              new String(
                                 new char[]{
                                    (char)('쉾' ^ '숖'),
                                    (char)('裵' ^ '袐'),
                                    (char)(11206 ^ 11178),
                                    (char)('郋' ^ '邻'),
                                    (char)(29585 ^ 29631),
                                    (char)('\ue3a0' ^ '\ue3c3'),
                                    (char)('\ua6f8' ^ 'Ꚕ'),
                                    (char)(27763 ^ 27666),
                                    (char)('엇' ^ '얩')
                                 }
                              )
                           )
                           .iterator();

                        while (true) {
                           switch (var5.hasNext() ? -537670319 : -1557831830) {
                              case -1557831830:
                                 switch (-361798051) {
                                    case -361798051:
                                       return;
                                    default:
                                       throw null;
                                 }
                              case -537670319:
                                 String var6 = (String)var5.next();
                                 _jvm_bridge_136(var1, _jvm_bridge_135(this.fun, var6, new Object[-110178623 + 110178623]));
                                 switch (-367608933) {
                                    case -367608933:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case 1586384515:
                        break;
                     default:
                        throw null;
                  }
               case -1611575800:
                  Iterator var3 = this.fun
                     .cfg
                     .getStringList(
                        new String(
                           new char[]{
                              (char)(30817 ^ 30729),
                              (char)('隆' ^ '難'),
                              (char)('驕' ^ '騹'),
                              (char)('\uea29' ^ '\uea59'),
                              (char)(11908 ^ 11946),
                              (char)('\ude8e' ^ '\udee0'),
                              (char)(17779 ^ 17692),
                              (char)(21280 ^ 21261),
                              (char)('ꍢ' ^ 'ꌁ'),
                              (char)(8782 ^ 8738),
                              (char)('郬' ^ '邍'),
                              (char)(32455 ^ 32425)
                           }
                        )
                     )
                     .iterator();

                  while (true) {
                     switch (var3.hasNext() ? 738925506 : -2047820636) {
                        case -2047820636:
                           return;
                        case 738925506:
                           String var4 = (String)var3.next();
                           Fun var10001 = this.fun;
                           Object[] var10003 = new Object[-1733425812 ^ -1733425810];
                           var10003[275148446 ^ 275148446] = _str_d1e643(18, 876031325);
                           var10003[-1078057477 ^ -1078057478] = _jvm_bridge_138(_jvm_bridge_137(this.fun.plugin));
                           _jvm_bridge_140(var1, _jvm_bridge_139(var10001, var4, var10003));
                           switch (-1142785246) {
                              case -1142785246:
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
         case 968045748:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_59(Player var1, Clan var2) {
      switch ((3729 * 3730 & 1) != 0 ? -284269086 : 1698913766) {
         case -284269086:
            throw null;
         case 1698913766:
            ClanSetting var3 = var2.getSetting();
            _jvm_bridge_141(this.fun, var3);
            int var4 = var2.getExp() - _jvm_bridge_142(var3);
            StringBuilder var5 = new StringBuilder();
            Iterator var6 = var2.getMembers().iterator();

            while (true) {
               switch (var6.hasNext() ? 1835048310 : 110441697) {
                  case 110441697:
                     String var10 = this.fun.menuCfg.getString(switch (var2.isAllyDamage() ? -2037420726 : 673185555) {
                        case -2037420726 -> {
                           yield _str_d1e643(21, -782459450);
                           switch (1033995058) {
                              case 1033995058:
                              default:
                                 throw null;
                           }
                        }
                        case 673185555 -> _str_d1e643(22, -1290496175);
                        default -> throw null;
                     });
                     String var11 = String.valueOf(
                        Math.abs(var2.getOwner().toLowerCase().hashCode()) % (-4588165 + 13588165) + (229519258 ^ -228519258) + ((229519258 & -228519258) << 1)
                     );
                     Iterator var8 = this.fun.cfg.getStringList(_str_d1e643(23, 489445587)).iterator();

                     while (true) {
                        switch (var8.hasNext() ? -1551359272 : -598872044) {
                           case -1551359272:
                              String var9 = (String)var8.next();
                              Fun var13 = this.fun;
                              Object[] var10003 = new Object[-256887559 + 256887575];
                              var10003[-1636101654 ^ -1636101654] = _str_d1e643(24, -18632742);
                              var10003[-84930171 + 84930172] = _jvm_bridge_143(this.fun, var2.getName());
                              var10003[-1350269938 ^ -1350269940] = _str_d1e643(25, 1488651356);
                              var10003[-159677458 + 159677461] = var11;
                              var10003[-14142810 + 14142814] = _str_d1e643(26, 980623287);
                              var10003[-506839013 ^ -506839010] = _jvm_bridge_144(var3);
                              var10003[358977861 ^ 358977859] = _str_d1e643(27, -2079679890);
                              var10003[-46492350 + 46492357] = _jvm_bridge_145(this.fun, (long)var4);
                              var10003[(14272135 ^ -14272127) + ((14272135 & -14272127) << 1)] = _str_d1e643(28, 1707194258);
                              var10003[2052545064 ^ 2052545057] = var2.getOwner();
                              var10003[-118421484 + 118421494] = _str_d1e643(29, -946234096);
                              var10003[-1343765314 ^ -1343765323] = _jvm_bridge_146(this.fun, var2.getBalance());
                              var10003[-32849464 + 32849476] = _str_d1e643(30, -1588558817);
                              var10003[(244133070 ^ -244133057) + ((244133070 & -244133057) << 1)] = var10;
                              var10003[-166655178 + 166655192] = _str_d1e643(31, 57162321);
                              var10003[(4048049 ^ -4048034) + ((4048049 & -4048034) << 1)] = var5;
                              _jvm_bridge_148(var1, _jvm_bridge_147(var13, var9, var10003));
                              switch (-1169795864) {
                                 case -1169795864:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case -598872044:
                              return;
                           default:
                              throw null;
                        }
                     }
                  case 1835048310:
                     String var7 = (String)var6.next();
                     switch (var5.length() > 0 ? -265917747 : -451906143) {
                        case -451906143:
                           break;
                        case -265917747:
                           var5.append(this.fun.cfg.getString(_str_d1e643(19, -1781588361)));
                           break;
                        default:
                           throw null;
                     }

                     String var10001 = switch (var7.equalsIgnoreCase(var2.getOwner()) ? -1838623790 : 1653473825) {
                        case -1838623790 -> {
                           yield this.fun.cfg.getString(_str_d1e643(20, 2005299195));
                           switch (1952736817) {
                              case 1952736817:
                              default:
                                 throw null;
                           }
                        }
                        case 1653473825 -> "";
                        default -> throw null;
                     };

                     var5.append(var10001).append(var7);
                     switch (-863191959) {
                        case -863191959:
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

   private void _native_api_60(Player var1, Clan var2, String var3) {
      if ((830 * 831 & 1) != 0) {
         throw null;
      } else {
         List var4 = _jvm_bridge_149(this.fun.store, var2.getOwner());
         if (var4.isEmpty()) {
            _jvm_bridge_151(var1, _jvm_bridge_150(this.fun, this.fun.cfg.getString(_str_d1e643(32, -314563525)), new Object[-89032000 + 89032000]));
         } else {
            int var5 = this.fun.cfg.getInt(_str_d1e643(33, 1324811242));
            int var6 = (var4.size() + var5 - ((203783270 ^ -203783269) + ((203783270 & -203783269) << 1))) / var5;

            int var7;
            try {
               var7 = Math.max(-263879193 + 263879194, Math.min(var6, Integer.parseInt(var3)));
            } catch (NumberFormatException var10) {
               var7 = (216893667 ^ -216893666) + ((216893667 & -216893666) << 1);
            }

            _jvm_bridge_153(var1, _jvm_bridge_152(this.fun, this.fun.cfg.getString(_str_d1e643(34, 680452549)), new Object[-1252684617 ^ -1252684617]));

            for (int var8 = (var7 - ((15041025 ^ -15041024) + ((15041025 & -15041024) << 1))) * var5; var8 < Math.min(var4.size(), var7 * var5); var8++) {
               FunStore.HistoryEntry var9 = (FunStore.HistoryEntry)var4.get(var8);
               Fun var10001 = this.fun;
               String var10002 = this.fun.cfg.getString(_str_d1e643(35, -1975083048));
               Object[] var10003 = new Object[(251981161 ^ -251981157) + ((251981161 & -251981157) << 1)];
               var10003[(105030874 ^ -105030874) + ((105030874 & -105030874) << 1)] = _str_d1e643(36, 337511623);
               var10003[-127251333 + 127251334] = _jvm_bridge_155(this.fun, _jvm_bridge_154(var9));
               var10003[799613486 ^ 799613484] = _str_d1e643(37, -170546783);
               var10003[768532261 ^ 768532262] = _jvm_bridge_156(var9);
               _jvm_bridge_158(var1, _jvm_bridge_157(var10001, var10002, var10003));
            }

            Fun var11 = this.fun;
            String var12 = this.fun.cfg.getString(_str_d1e643(38, 1475143822));
            Object[] var13 = new Object[-46121474 + 46121482];
            var13[1706830154 ^ 1706830154] = _str_d1e643(39, 832882844);
            var13[(262840079 ^ -262840078) + ((262840079 & -262840078) << 1)] = Math.max(
               (240101327 ^ -240101326) + ((240101327 & -240101326) << 1), var7 - ((141862322 ^ -141862321) + ((141862322 & -141862321) << 1))
            );
            var13[-114066512 + 114066514] = _str_d1e643(40, -1820593343);
            var13[(238880119 ^ -238880116) + ((238880119 & -238880116) << 1)] = Math.min(var6, var7 + -43461814 + 43461815);
            var13[466659557 ^ 466659553] = _str_d1e643(41, 2100495606);
            var13[-1418956029 ^ -1418956026] = var7;
            var13[-261681260 + 261681266] = _str_d1e643(42, -557154380);
            var13[(25201862 ^ -25201855) + ((25201862 & -25201855) << 1)] = var6;
            _jvm_bridge_160(var1, _jvm_bridge_159(var11, var12, var13));
         }
      }
   }

   private boolean _native_api_61(CommandSender var1) {
      switch ((1466 * 1467 & 1) != 0 ? 1228075912 : 1056780571) {
         case 1056780571:
            switch (var1 instanceof Player ? -742759580 : 670568319) {
               case -742759580:
                  Player var2 = (Player)var1;
                  ClanPlayer var3 = _jvm_bridge_161(this.fun.plugin).getPlayer(var2);
                  switch (var3 != null ? -943692734 : 805897927) {
                     case -943692734:
                        switch (var3.hasClan() ? 299549209 : -520270000) {
                           case -520270000:
                              break;
                           case 299549209:
                              switch (this.chatToggled.remove(var2.getUniqueId()) ? 407872924 : -1456872906) {
                                 case -1456872906:
                                    this.chatToggled.add(var2.getUniqueId());
                                    _jvm_bridge_163(
                                       this.fun,
                                       var2,
                                       new String(
                                          new char[]{
                                             (char)(22435 ^ 22464),
                                             (char)('駕' ^ '馽'),
                                             (char)(28954 ^ 29051),
                                             (char)(21961 ^ 21949),
                                             (char)('芕' ^ '芸'),
                                             (char)('\udf64' ^ '\udf0b'),
                                             (char)('鏞' ^ '鎰')
                                          }
                                       ),
                                       new Object[1681260817 ^ 1681260817]
                                    );
                                    return ((1155953782 ^ 1155953783) != 0);
                                 case 407872924:
                                    _jvm_bridge_162(
                                       this.fun,
                                       var2,
                                       new String(
                                          new char[]{
                                             (char)('봼' ^ '뵟'),
                                             (char)(17839 ^ 17863),
                                             (char)(16480 ^ 16385),
                                             (char)('꺭' ^ '껙'),
                                             (char)('웣' ^ '웎'),
                                             (char)('띷' ^ '뜘'),
                                             (char)('芆' ^ '苠'),
                                             (char)('붑' ^ '뷷')
                                          }
                                       ),
                                       new Object[-98902694 + 98902694]
                                    );
                                    switch (1156441524) {
                                       case 1156441524:
                                          return ((1155953782 ^ 1155953783) != 0);
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 805897927:
                        _jvm_bridge_166(
                           var2,
                           _jvm_bridge_165(
                              _jvm_bridge_164(this.fun.plugin),
                              new String(
                                 new char[]{
                                    (char)(24908 ^ 24879),
                                    (char)(22012 ^ 21907),
                                    (char)('譃' ^ '謮'),
                                    (char)('쉈' ^ '숥'),
                                    (char)('듉' ^ '뒨'),
                                    (char)(25123 ^ 25165),
                                    (char)(29013 ^ 28977),
                                    (char)(28429 ^ 28451),
                                    (char)(4630 ^ 4725),
                                    (char)(26264 ^ 26356),
                                    (char)('놤' ^ '뇅'),
                                    (char)('뙪' ^ '똄'),
                                    (char)(27466 ^ 27495),
                                    (char)(21019 ^ 21112),
                                    (char)(10957 ^ 10917),
                                    (char)('莫' ^ '菊'),
                                    (char)(20069 ^ 19985),
                                    (char)('땑' ^ '땿'),
                                    (char)(25038 ^ 25017),
                                    (char)(23776 ^ 23689),
                                    (char)(25955 ^ 25879),
                                    (char)(28000 ^ 27912),
                                    (char)(27509 ^ 27418),
                                    (char)(23759 ^ 23738),
                                    (char)('ꦻ' ^ 'ꧏ'),
                                    (char)(10319 ^ 10338),
                                    (char)('뇅' ^ '놦'),
                                    (char)(6617 ^ 6581),
                                    (char)('땯' ^ '딎'),
                                    (char)('蕙' ^ '蔷')
                                 }
                              )
                           )
                        );
                        return (((258401928 ^ -258401927) + ((258401928 & -258401927) << 1)) != 0);
                     default:
                        throw null;
                  }
               case 670568319:
                  return ((-212211347 + 212211348) != 0);
               default:
                  throw null;
            }
         case 1228075912:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_62(CommandSender var1) {
      switch ((3786 * 3787 & 1) != 0 ? 1341033524 : -1470981216) {
         case -1470981216:
            switch (var1 instanceof Player ? 1591596214 : 638911869) {
               case 638911869:
                  return (((26276997 ^ -26276996) + ((26276997 & -26276996) << 1)) != 0);
               case 1591596214:
                  Player var2 = (Player)var1;
                  FunStore.Stats var3 = _jvm_bridge_167(this.fun.store, var2.getName());

                  var3.tpOff = ((switch (!var3.tpOff ? 1121525513 : -567662282) {
                     case -567662282 -> 2030883866 ^ 2030883866;
                     case 1121525513 -> {
                        yield -246535665 + 246535666;
                        switch (245646455) {
                           case 245646455:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }) != 0);
                  _jvm_bridge_168(this.fun.store, var2.getName());

                  _jvm_bridge_169(
                     this.fun,
                     var2,
                     switch (var3.tpOff ? 298806404 : -1105926259) {
                        case -1105926259 -> new String(
                        new char[]{(char)(22362 ^ 22318), (char)('\uaa3c' ^ 'ꩌ'), (char)('鍎' ^ '鍣'), (char)('\ue040' ^ '\ue02f'), (char)('첪' ^ '쳄')}
                     );
                        case 298806404 -> {
                           yield new String(
                              new char[]{
                                 (char)(15323 ^ 15279), (char)(13130 ^ 13114), (char)('쟩' ^ '쟄'), (char)(24179 ^ 24092), (char)('ힰ' ^ 'ퟖ'), (char)('ꭨ' ^ 'ꬎ')
                              }
                           );
                           switch (728235604) {
                              case 728235604:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     },
                     new Object[824473842 ^ 824473842]
                  );
                  return ((-145985295 + 145985296) != 0);
               default:
                  throw null;
            }
         case 1341033524:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_63(String var1) {
      switch ((5914 * 5915 & 1) != 0 ? -1439836287 : 1107548433) {
         case -1439836287:
            throw null;
         case 1107548433:
            return ((switch (!_jvm_bridge_170(this.fun.store, var1).tpOff ? 206900745 : -1926568110) {
               case -1926568110 -> (62218748 ^ -62218748) + ((62218748 & -62218748) << 1);
               case 206900745 -> {
                  yield (239298714 ^ -239298713) + ((239298714 & -239298713) << 1);
                  switch (1480440731) {
                     case 1480440731:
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

   private void _native_api_64(Player var1, String var2) {
      switch ((761 * 762 & 1) != 0 ? -1483881707 : -967641522) {
         case -1483881707:
            throw null;
         case -967641522:
            LangConfig var3 = _jvm_bridge_171(this.fun.plugin);
            ClanPlayer var4 = _jvm_bridge_172(this.fun.plugin).getPlayer(var1);
            switch (var4 != null ? -716339161 : 1799300620) {
               case -716339161:
                  switch (var4.hasClan() ? 363796646 : 1110357960) {
                     case 363796646:
                        switch (!var4.hasPermission(ClanPermission.CLAN_CHAT_MESSAGE) ? 722504026 : 1848123117) {
                           case 722504026:
                              _jvm_bridge_174(
                                 var1,
                                 _jvm_bridge_173(
                                    var3,
                                    new String(
                                       new char[]{
                                          (char)(16221 ^ 16190),
                                          (char)('褮' ^ '襁'),
                                          (char)('蕅' ^ '蔨'),
                                          (char)('\ue7e2' ^ '\ue78f'),
                                          (char)(29838 ^ 29935),
                                          (char)(22801 ^ 22911),
                                          (char)('뀬' ^ '끈'),
                                          (char)('ꥦ' ^ 'ꥈ'),
                                          (char)('蕑' ^ '蔲'),
                                          (char)(16407 ^ 16507),
                                          (char)('ꣃ' ^ 'ꢢ'),
                                          (char)(17642 ^ 17540),
                                          (char)(29587 ^ 29630),
                                          (char)('쉢' ^ '숁'),
                                          (char)(8350 ^ 8438),
                                          (char)('\ue56e' ^ '\ue50f'),
                                          (char)(25739 ^ 25855),
                                          (char)('设' ^ '讐'),
                                          (char)(14410 ^ 14394),
                                          (char)(19197 ^ 19096),
                                          (char)('馧' ^ '駕'),
                                          (char)(29013 ^ 28984),
                                          (char)('\ude6a' ^ '\ude47'),
                                          (char)(20461 ^ 20360),
                                          (char)('쬎' ^ '쭼'),
                                          (char)('븡' ^ '빓'),
                                          (char)('롭' ^ '렂'),
                                          (char)('삍' ^ '샿')
                                       }
                                    )
                                 )
                              );
                              switch (-1839246872) {
                                 case -1839246872:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1848123117:
                              String var5 = var4.getPrefix();
                              switch (var5 == null ? 1890330718 : 1571671126) {
                                 case 1890330718:
                                    var5 = _jvm_bridge_175(var3, switch (var4.isClanOwner() ? 1699143759 : 14567058) {
                                       case 14567058 -> _str_d1e643(44, 442026884);
                                       case 1699143759 -> {
                                          yield _str_d1e643(43, -1199464231);
                                          switch (-1403435094) {
                                             case -1403435094:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    });
                                 case 1571671126:
                                    String var6 = _jvm_bridge_176(var3, _str_d1e643(45, -468647194))
                                       .replace(_str_d1e643(46, 1177064139), var5)
                                       .replace(_str_d1e643(47, 671083560), var1.getName())
                                       .replace(_str_d1e643(48, -2118684180), var2);
                                    Iterator var7 = var4.getClan().getOnlineMembers().iterator();

                                    while (true) {
                                       switch (var7.hasNext() ? -1041813018 : 940317464) {
                                          case -1041813018:
                                             Player var8 = (Player)var7.next();
                                             ClanPlayer var9 = _jvm_bridge_177(this.fun.plugin).getPlayer(var8);
                                             switch (var9 != null ? 1563355566 : -975609700) {
                                                case 1563355566:
                                                   switch (var9.hasPermission(ClanPermission.CLAN_CHAT_VIEW) ? 1139255485 : 1890936386) {
                                                      case 1139255485:
                                                         _jvm_bridge_178(var8, var6);
                                                      case 1890936386:
                                                         break;
                                                      default:
                                                         throw null;
                                                   }
                                                case -975609700:
                                                   switch (-151437908) {
                                                      case -151437908:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case 940317464:
                                             switch (386495593) {
                                                case 386495593:
                                                   return;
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
                     case 1110357960:
                        break;
                     default:
                        throw null;
                  }
               case 1799300620:
                  _jvm_bridge_180(var1, _jvm_bridge_179(var3, _str_d1e643(49, 1666082164)));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_65(AsyncChatEvent var1) {
      switch ((2086 * 2087 & 1) != 0 ? -1176829953 : -521156391) {
         case -1176829953:
            throw null;
         case -521156391:
            String var2 = _jvm_bridge_181().serialize(var1.message());
            String var3 = var2.stripLeading();
            boolean var4 = var3.startsWith(new String(new char[]{(char)(11619 ^ 11586), (char)(11687 ^ 11654)}));
            switch (var3.startsWith(new String(new char[]{(char)('裤' ^ '装')})) ? 8193834 : -640996031) {
               case 8193834:
                  switch (!var4 ? -983736417 : -798936869) {
                     case -983736417:
                        switch (!var3.equals(var2) ? 1566314426 : 1763096814) {
                           case 1566314426:
                              var1.message(_jvm_bridge_182(var3));
                              switch (-1917064604) {
                                 case -1917064604:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1763096814:
                              return;
                           default:
                              throw null;
                        }
                     case -798936869:
                        break;
                     default:
                        throw null;
                  }
               case -640996031:
                  switch (!var4 ? -451265844 : 2065910652) {
                     case -451265844:
                        switch (this.chatToggled.contains(var1.getPlayer().getUniqueId()) ? 2053717724 : 194076456) {
                           case 194076456:
                              return;
                           case 2053717724:
                              break;
                           default:
                              throw null;
                        }
                     case 2065910652:
                        switch (var4 ? -597746654 : -742273625) {
                           case -597746654:
                              var2 = var3.substring((113307306 ^ -113307304) + ((113307306 & -113307304) << 1)).stripLeading();
                           case -742273625:
                              var1.setCancelled((((1062927 ^ -1062926) + ((1062927 & -1062926) << 1)) != 0));
                              switch (!var2.isBlank() ? 1565386974 : 459497507) {
                                 case 459497507:
                                    return;
                                 case 1565386974:
                                    Bukkit.getScheduler().runTask(this.fun.plugin, _jvm_bridge_183(this, var1, var2));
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

   private void _native_api_66(PlayerQuitEvent var1) {
      switch ((2126 * 2127 & 1) != 0 ? -1949210791 : 162651223) {
         case -1949210791:
            throw null;
         case 162651223:
            this.chatToggled.remove(var1.getPlayer().getUniqueId());
            _jvm_bridge_184(this.fun.store, var1.getPlayer().getName());
            return;
         default:
            throw null;
      }
   }

   private void _native_api_67(Player var1, ClanPlayer var2, String[] var3) {
      switch ((6350 * 6351 & 1) != 0 ? -1372192845 : -111315736) {
         case -1372192845:
            throw null;
         case -111315736:
            LangConfig var4 = _jvm_bridge_185(this.fun.plugin);
            switch (!var2.hasClan() ? -395149809 : 888200106) {
               case -395149809:
                  _jvm_bridge_187(
                     var1,
                     _jvm_bridge_186(
                        var4,
                        new String(
                           new char[]{
                              (char)('蝡' ^ '蜂'),
                              (char)('ꦍ' ^ 'ꧢ'),
                              (char)(22545 ^ 22652),
                              (char)(32442 ^ 32471),
                              (char)('\udac7' ^ '\udaa6'),
                              (char)(24236 ^ 24258),
                              (char)('镌' ^ '锨'),
                              (char)('궭' ^ '궃'),
                              (char)('킍' ^ '탮'),
                              (char)(11385 ^ 11285),
                              (char)('웯' ^ '욎'),
                              (char)(16126 ^ 16016),
                              (char)('씇' ^ '씩'),
                              (char)('ꬆ' ^ '\uab6e'),
                              (char)('護' ^ '謘'),
                              (char)('탥' ^ '킈'),
                              (char)(22125 ^ 22024),
                              (char)(8064 ^ 8110),
                              (char)('趷' ^ '跀'),
                              (char)('\uee40' ^ '\uee29'),
                              (char)(24203 ^ 24319),
                              (char)(23369 ^ 23329),
                              (char)('莏' ^ '菠'),
                              (char)(26961 ^ 26916),
                              (char)('턻' ^ '텏'),
                              (char)(20746 ^ 20775),
                              (char)('녫' ^ '너'),
                              (char)(24801 ^ 24717),
                              (char)('蚶' ^ '蛗'),
                              (char)('ꕸ' ^ 'ꔖ')
                           }
                        )
                     )
                  );
                  switch (-818608405) {
                     case -818608405:
                        return;
                     default:
                        throw null;
                  }
               case 888200106:
                  Clan var5 = var2.getClan();
                  ArrayList var6 = new ArrayList(var5.getAvailableClanHomeNames());
                  Collections.sort(var6);
                  switch (var6.isEmpty() ? -1531037534 : -464860767) {
                     case -1531037534:
                        _jvm_bridge_188(this.fun, var1, _str_d1e643(50, -855207349), new Object[(56869187 ^ -56869187) + ((56869187 & -56869187) << 1)]);
                        switch (-582184333) {
                           case -582184333:
                              return;
                           default:
                              throw null;
                        }
                     case -464860767:
                        String var7;
                        label54:
                        switch (var3.length >= -31690580 + 31690582 ? 1304525030 : -1633718504) {
                           case -1633718504:
                              var7 = (String)var6.stream()
                                 .filter(_jvm_bridge_192(var2))
                                 .findFirst()
                                 .orElse((String)var6.get((259252584 ^ -259252584) + ((259252584 & -259252584) << 1)));
                              break;
                           case 1304525030:
                              var7 = (String)var6.stream().filter(_jvm_bridge_189(var3)).findFirst().orElse(null);
                              switch (var7 == null ? -1669056843 : 1554279655) {
                                 case -1669056843:
                                    _jvm_bridge_191(
                                       var1,
                                       _jvm_bridge_190(var4, _str_d1e643(51, -1361206615)).replace(_str_d1e643(52, 143996758), var3[-350218383 ^ -350218384])
                                    );
                                    return;
                                 case 1554279655:
                                    break label54;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        switch (!var2.getAvailableClanHomes().contains(var7) ? -1767734026 : 2016748954) {
                           case -1767734026:
                              _jvm_bridge_194(var1, _jvm_bridge_193(var4, _str_d1e643(53, -357759869)).replace(_str_d1e643(52, 143996758), var7));
                              switch (-2093453510) {
                                 case -2093453510:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 2016748954:
                              _jvm_bridge_195(this, var1, var5, var7);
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

   private void _native_api_68(Player var1, Clan var2, String var3) {
      switch ((7525 * 7526 & 1) != 0 ? 1695004818 : 1375971417) {
         case 1375971417:
            Location var4 = var2.getHome(var3);
            switch (var4 != null ? -384036948 : -1215011461) {
               case -384036948:
                  switch (var4.getWorld() != null ? -252113207 : -1729100184) {
                     case -1729100184:
                        break;
                     case -252113207:
                        var1.teleport(var4);
                        _jvm_bridge_198(
                           var1,
                           _jvm_bridge_197(
                                 _jvm_bridge_196(this.fun.plugin),
                                 new String(
                                    new char[]{
                                       (char)(6338 ^ 6305),
                                       (char)('며' ^ '먟'),
                                       (char)('舟' ^ '色'),
                                       (char)(22592 ^ 22573),
                                       (char)(23157 ^ 23060),
                                       (char)('으' ^ '읒'),
                                       (char)('쿉' ^ '쾭'),
                                       (char)('頸' ^ '頖'),
                                       (char)(6538 ^ 6633),
                                       (char)('诏' ^ '讣'),
                                       (char)('\ue86b' ^ '\ue80a'),
                                       (char)('顀' ^ '頮'),
                                       (char)(25380 ^ 25354),
                                       (char)(6721 ^ 6697),
                                       (char)('\uef9e' ^ '\ueff1'),
                                       (char)('ꮙ' ^ '꯴'),
                                       (char)(4851 ^ 4758),
                                       (char)('诔' ^ '诺'),
                                       (char)('\uefd4' ^ '\uefa7'),
                                       (char)('菕' ^ '莠'),
                                       (char)(28888 ^ 28859),
                                       (char)(26131 ^ 26224),
                                       (char)(11670 ^ 11763),
                                       (char)(19990 ^ 20069),
                                       (char)(7578 ^ 7657)
                                    }
                                 )
                              )
                              .replace(
                                 new String(
                                    new char[]{
                                       (char)(16632 ^ 16605),
                                       (char)('頛' ^ '顳'),
                                       (char)(14989 ^ 15074),
                                       (char)(11724 ^ 11681),
                                       (char)('\ue6e7' ^ '\ue682'),
                                       (char)(5413 ^ 5498),
                                       (char)(11662 ^ 11744),
                                       (char)(30480 ^ 30577),
                                       (char)('톁' ^ '퇬'),
                                       (char)('镮' ^ '锋'),
                                       (char)(6465 ^ 6500)
                                    }
                                 ),
                                 var3
                              )
                        );
                        switch (1207555386) {
                           case 1207555386:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1215011461:
                  _jvm_bridge_199(this.fun, var1, _str_d1e643(50, -855207349), new Object[(240273989 ^ -240273989) + ((240273989 & -240273989) << 1)]);
                  return;
               default:
                  throw null;
            }
         case 1695004818:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_69(PlayerDeathEvent var1) {
      switch ((1079 * 1080 & 1) != 0 ? 2113434914 : 1934460741) {
         case 1934460741:
            Player var2 = var1.getEntity();
            ClanPlayer var3 = _jvm_bridge_200(this.fun.plugin).getPlayer(var2);
            switch (var3 != null ? 1643196220 : 1827759919) {
               case 1643196220:
                  switch (var3.hasClan() ? 1780331882 : 1929367380) {
                     case 1780331882:
                        _jvm_bridge_201(this.fun.store, var2.getName()).deaths += -1358681350 ^ -1358681349;
                     case 1929367380:
                        break;
                     default:
                        throw null;
                  }
               case 1827759919:
                  Player var4 = var2.getKiller();
                  switch (var4 != null ? -1779498150 : 953494423) {
                     case -1779498150:
                        ClanPlayer var5 = _jvm_bridge_202(this.fun.plugin).getPlayer(var4);
                        switch (var5 != null ? -1439910180 : -148491570) {
                           case -1439910180:
                              switch (var5.hasClan() ? 335228516 : -146747379) {
                                 case -146747379:
                                    break;
                                 case 335228516:
                                    _jvm_bridge_203(this.fun.store, var4.getName()).kills += -58816768 ^ -58816767;
                                    break;
                                 default:
                                    throw null;
                              }
                           case -148491570:
                              break;
                           default:
                              throw null;
                        }
                     case 953494423:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 2113434914:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_70(ClanPlayer var0, String var1) {
      switch ((8342 * 8343 & 1) != 0 ? -754518228 : -1141897778) {
         case -1141897778:
            return var0.getAvailableClanHomes().contains(var1);
         case -754518228:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_71(String[] var0, String var1) {
      switch ((3548 * 3549 & 1) != 0 ? -1677593007 : -1287113118) {
         case -1677593007:
            throw null;
         case -1287113118:
            return var1.equalsIgnoreCase(var0[-8174712 + 8174713]);
         default:
            throw null;
      }
   }

   private void _native_api_72(AsyncChatEvent var1, String var2) {
      switch ((5859 * 5860 & 1) != 0 ? -1327873955 : -1833251739) {
         case -1833251739:
            switch (var1.getPlayer().isOnline() ? 670424298 : -1016636774) {
               case 670424298:
                  _jvm_bridge_204(this, var1.getPlayer(), var2);
               case -1016636774:
                  return;
               default:
                  throw null;
            }
         case -1327873955:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_73(Player var1, Clan var2) {
      switch ((7276 * 7277 & 1) != 0 ? -1285293371 : 1580746947) {
         case -1285293371:
            throw null;
         case 1580746947:
            return _jvm_bridge_205(this.fun.ui, var1, var2, (((203181406 ^ -203181406) + ((203181406 & -203181406) << 1)) != 0));
         default:
            throw null;
      }
   }

   private void _native_api_74(Player var1, Clan var2) {
      switch ((4795 * 4796 & 1) != 0 ? 360134478 : 1345537153) {
         case 360134478:
            throw null;
         case 1345537153:
            _jvm_bridge_206(this.fun.ui, var1, var2, (((221232107 ^ -221232107) + ((221232107 & -221232107) << 1)) != 0)).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_75(Player var1, ClanPlayer var2) {
      switch ((3085 * 3086 & 1) != 0 ? 632890994 : 1560152666) {
         case 632890994:
            throw null;
         case 1560152666:
            _jvm_bridge_207(this.fun.ui, var1, var2.getClan(), ((-1500155750 ^ -1500155750) != 0)).open(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_76(ClansPlugin var1) {
      switch ((7064 * 7065 & 1) != 0 ? -1984452115 : 2003704180) {
         case -1984452115:
            throw null;
         case 2003704180:
            HashSet var2 = new HashSet();
            Iterator var3 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var3.hasNext() ? 1810506684 : -323566255) {
                  case -323566255:
                     return;
                  case 1810506684:
                     Player var4 = (Player)var3.next();
                     ClanPlayer var5 = _jvm_bridge_208(var1).getPlayer(var4);
                     switch (var5 != null ? -228823752 : -1049436167) {
                        case -228823752:
                           switch (var5.hasClan() ? 768334485 : 1899196450) {
                              case 768334485:
                                 switch (var2.add(var5.getClan().getOwner()) ? -2133160940 : 795705516) {
                                    case -2133160940:
                                       Clan var6 = var5.getClan();
                                       int var7 = _jvm_bridge_209(this.fun, var6);
                                       Integer var8 = this.lastOpen.put(var6.getOwner(), var7);
                                       label57:
                                       switch (var8 != null ? 1600557883 : 1341431666) {
                                          case 1341431666:
                                             break;
                                          case 1600557883:
                                             switch (var8 != var7 ? 1240700715 : -719288226) {
                                                case -719288226:
                                                   break label57;
                                                case 1240700715:
                                                   _jvm_bridge_210(var1, var6);
                                                   break label57;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 795705516:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 1899196450:
                                 break;
                              default:
                                 throw null;
                           }
                        case -1049436167:
                           switch (-1785644766) {
                              case -1785644766:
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

   private void _native_api_77() {
      switch ((6171 * 6172 & 1) != 0 ? -1979393294 : 1117992310) {
         case -1979393294:
            throw null;
         case 1117992310:
            Iterator var1 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var1.hasNext() ? 785378816 : 692176930) {
                  case 692176930:
                     return;
                  case 785378816:
                     Player var2 = (Player)var1.next();
                     _jvm_bridge_211(this.fun.store, var2.getName());
                     switch (-334005565) {
                        case -334005565:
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

   private void _native_api_78(ClansPlugin var1) {
      switch ((2604 * 2605 & 1) != 0 ? 1948526352 : 1909035149) {
         case 1909035149:
            Iterator var2 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var2.hasNext() ? 684972469 : -2118057142) {
                  case -2118057142:
                     return;
                  case 684972469:
                     Player var3 = (Player)var2.next();
                     ClanPlayer var4 = _jvm_bridge_212(var1).getPlayer(var3);
                     switch (var4 != null ? -1558869615 : -2066716259) {
                        case -1558869615:
                           switch (var4.hasClan() ? 933638779 : 1047299706) {
                              case 933638779:
                                 _jvm_bridge_213(this.fun.store, var3.getName()).playSec += -5144934024013643321L ^ -5144934024013643269L;
                              case 1047299706:
                                 break;
                              default:
                                 throw null;
                           }
                        case -2066716259:
                           switch (1389960892) {
                              case 1389960892:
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
         case 1948526352:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_79(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((696 * 697 & 1) != 0 ? 1708795851 : 573637913) {
         case 573637913:
            return _jvm_bridge_214(
               this,
               var1,
               new String(
                  new char[]{
                     (char)(14613 ^ 14710),
                     (char)(17720 ^ 17744),
                     (char)('腰' ^ '脑'),
                     (char)('씘' ^ '앪'),
                     (char)(18876 ^ 18907),
                     (char)('膖' ^ '至'),
                     (char)('\ue139' ^ '\ue14a'),
                     (char)(24363 ^ 24387),
                     (char)(21091 ^ 21004),
                     (char)('ꐱ' ^ 'ꑁ')
                  }
               )
            );
         case 1708795851:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_80(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((5241 * 5242 & 1) != 0 ? -2077284709 : 1856968761) {
         case -2077284709:
            throw null;
         case 1856968761:
            return _jvm_bridge_215(
               this,
               var1,
               new String(
                  new char[]{
                     (char)(22952 ^ 22987),
                     (char)('윚' ^ '읶'),
                     (char)('ꆜ' ^ 'ꇽ'),
                     (char)(30388 ^ 30426),
                     (char)(7961 ^ 7993),
                     (char)('때' ^ '딿'),
                     (char)('츟' ^ '칫'),
                     (char)('陘' ^ '阷'),
                     (char)(20861 ^ 20751),
                     (char)(32148 ^ 32245),
                     (char)('\udedf' ^ '\udeb8'),
                     (char)('ꊥ' ^ 'ꋀ')
                  }
               )
            );
         default:
            throw null;
      }
   }

   private boolean _native_api_81(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((3404 * 3405 & 1) != 0 ? 1862989232 : -1659589278) {
         case -1659589278:
            return _jvm_bridge_216(this, var1);
         case 1862989232:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_82(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((45 * 46 & 1) != 0 ? -1483519110 : 479126870) {
         case -1483519110:
            throw null;
         case 479126870:
            return _jvm_bridge_217(this, var1);
         default:
            throw null;
      }
   }

   private static CommandExecutor _jvm_bridge_83(FunCommands var0) {
      return (var1, var2, var3, var4) -> this._native_api_82(var1, var2, var3, var4);
   }

   private static CommandExecutor _jvm_bridge_84(FunCommands var0) {
      return (var1, var2, var3, var4) -> this._native_api_81(var1, var2, var3, var4);
   }

   private static CommandExecutor _jvm_bridge_85(FunCommands var0) {
      return (var1, var2, var3, var4) -> this._native_api_80(var1, var2, var3, var4);
   }

   private static CommandExecutor _jvm_bridge_86(FunCommands var0) {
      return (var1, var2, var3, var4) -> this._native_api_79(var1, var2, var3, var4);
   }

   private static Runnable _jvm_bridge_87(FunCommands var0, ClansPlugin var1) {
      return () -> this._native_api_78(var1);
   }

   private static Runnable _jvm_bridge_88(FunCommands var0) {
      return () -> this._native_api_77();
   }

   private static Runnable _jvm_bridge_89(FunCommands var0, ClansPlugin var1) {
      return () -> this._native_api_76(var1);
   }

   private static Runnable _jvm_bridge_90(FunCommands var0, Player var1, ClanPlayer var2) {
      return () -> this._native_api_75(var1, var2);
   }

   private static Runnable _jvm_bridge_91(FunCommands var0, Player var1, Clan var2) {
      return () -> this._native_api_74(var1, var2);
   }

   private static Supplier _jvm_bridge_92(FunCommands var0, Player var1, Clan var2) {
      return () -> this._native_api_73(var1, var2);
   }

   private static Runnable _jvm_bridge_93(FunCommands var0, AsyncChatEvent var1, String var2) {
      return () -> this._native_api_72(var1, var2);
   }

   private static Predicate _jvm_bridge_94(String[] var0) {
      return var1 -> _native_api_71(var0, var1);
   }

   private static Predicate _jvm_bridge_95(ClanPlayer var0) {
      return var1 -> _native_api_70(var0, var1);
   }

   private static Runnable _jvm_bridge_96(FunCommands var0, ClansPlugin var1) {
      return _lambda_bridge_35(var0, var1);
   }

   private static Runnable _jvm_bridge_97(FunCommands var0) {
      return _lambda_bridge_36(var0);
   }

   private static Runnable _jvm_bridge_98(FunCommands var0, ClansPlugin var1) {
      return _lambda_bridge_37(var0, var1);
   }

   private static void _jvm_bridge_99(FunCommands var0, Player var1, ClanPlayer var2) {
      var0.help(var1, var2);
   }

   private static Set _jvm_bridge_100() {
      return _f_efa64c();
   }

   private static boolean _jvm_bridge_101(Fun var0, Player var1) {
      return var0.cooldown(var1);
   }

   private static void _jvm_bridge_102(FunCommands var0, Player var1, ClanPlayer var2) {
      var0.help(var1, var2);
   }

   private static LangConfig _jvm_bridge_103(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_104(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_105(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Menu _jvm_bridge_106(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_107(FunCommands var0, Player var1, ClanPlayer var2) {
      return _lambda_bridge_38(var0, var1, var2);
   }

   private static Menu _jvm_bridge_108(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.top(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_109(FunCommands var0, Player var1, ClanPlayer var2) {
      return var0.requireClan(var1, var2);
   }

   private static Runnable _jvm_bridge_110(FunCommands var0, Player var1, Clan var2) {
      return _lambda_bridge_39(var0, var1, var2);
   }

   private static Menu _jvm_bridge_111(FunUi var0, Player var1, Clan var2, boolean var3, Runnable var4) {
      return var0.errands(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_112(FunCommands var0, Player var1, ClanPlayer var2) {
      return var0.requireClan(var1, var2);
   }

   private static void _jvm_bridge_113(FunCommands var0, Player var1, Clan var2) {
      var0.info(var1, var2);
   }

   private static boolean _jvm_bridge_114(FunCommands var0, Player var1, ClanPlayer var2) {
      return var0.requireClan(var1, var2);
   }

   private static void _jvm_bridge_115(FunCommands var0, Player var1, Clan var2, String var3) {
      var0.history(var1, var2, var3);
   }

   private static LangConfig _jvm_bridge_116(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_117(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_118(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_119(FunCommands var0, Player var1, String var2) {
      var0.sendClanChat(var1, var2);
   }

   private static void _jvm_bridge_120(FunCommands var0, Player var1, ClanPlayer var2, String[] var3) {
      var0.homeCommand(var1, var2, var3);
   }

   private static boolean _jvm_bridge_121(FunCommands var0, Player var1, ClanPlayer var2) {
      return var0.requireClan(var1, var2);
   }

   private static boolean _jvm_bridge_122(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static void _jvm_bridge_123(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static ClansConfig _jvm_bridge_124(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static boolean _jvm_bridge_125(ClansConfig var0) {
      return var0.isClanGlowEnabled();
   }

   private static LangConfig _jvm_bridge_126(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_127(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_128(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ClanGlobalGlowMenu _jvm_bridge_129(ClansPlugin var0) {
      return var0.getClanGlobalGlowMenu();
   }

   private static Supplier _jvm_bridge_130(FunCommands var0, Player var1, Clan var2) {
      return _lambda_bridge_40(var0, var1, var2);
   }

   private static Menu _jvm_bridge_131(ClanGlobalGlowMenu var0, Clan var1, Supplier var2) {
      return var0.create(var1, var2);
   }

   private static void _jvm_bridge_132(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Component _jvm_bridge_133(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_134(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Component _jvm_bridge_135(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_136(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ClansConfig _jvm_bridge_137(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static int _jvm_bridge_138(ClansConfig var0) {
      return var0.getCreatePrice();
   }

   private static Component _jvm_bridge_139(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_140(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ClanSetting _jvm_bridge_141(Fun var0, ClanSetting var1) {
      return var0.nextLevel(var1);
   }

   private static int _jvm_bridge_142(ClanSetting var0) {
      return var0.exp();
   }

   private static String _jvm_bridge_143(Fun var0, String var1) {
      return var0.legacyToMini(var1);
   }

   private static int _jvm_bridge_144(ClanSetting var0) {
      return var0.lvl();
   }

   private static String _jvm_bridge_145(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static String _jvm_bridge_146(Fun var0, long var1) {
      return var0.fmt(var1);
   }

   private static Component _jvm_bridge_147(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_148(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static List _jvm_bridge_149(FunStore var0, String var1) {
      return var0.history(var1);
   }

   private static Component _jvm_bridge_150(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_151(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Component _jvm_bridge_152(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_153(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static long _jvm_bridge_154(FunStore.HistoryEntry var0) {
      return var0.ts();
   }

   private static String _jvm_bridge_155(Fun var0, long var1) {
      return var0.date(var1);
   }

   private static String _jvm_bridge_156(FunStore.HistoryEntry var0) {
      return var0.text();
   }

   private static Component _jvm_bridge_157(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_158(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Component _jvm_bridge_159(Fun var0, String var1, Object[] var2) {
      return var0.mini(var1, var2);
   }

   private static void _jvm_bridge_160(CommandSender var0, Component var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ClanPlayerManager _jvm_bridge_161(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static void _jvm_bridge_162(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_163(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static LangConfig _jvm_bridge_164(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_165(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_166(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static FunStore.Stats _jvm_bridge_167(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static void _jvm_bridge_168(FunStore var0, String var1) {
      var0.saveStats(var1);
   }

   private static void _jvm_bridge_169(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static FunStore.Stats _jvm_bridge_170(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static LangConfig _jvm_bridge_171(ClansPlugin var0) {
      return var0.lang();
   }

   private static ClanPlayerManager _jvm_bridge_172(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static String _jvm_bridge_173(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_174(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_175(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_176(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ClanPlayerManager _jvm_bridge_177(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static void _jvm_bridge_178(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_179(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_180(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static PlainTextComponentSerializer _jvm_bridge_181() {
      return PlainTextComponentSerializer.plainText();
   }

   private static TextComponent _jvm_bridge_182(String var0) {
      return Component.text(var0);
   }

   private static Runnable _jvm_bridge_183(FunCommands var0, AsyncChatEvent var1, String var2) {
      return _lambda_bridge_41(var0, var1, var2);
   }

   private static void _jvm_bridge_184(FunStore var0, String var1) {
      var0.saveStats(var1);
   }

   private static LangConfig _jvm_bridge_185(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_186(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_187(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_188(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Predicate _jvm_bridge_189(String[] var0) {
      return _lambda_bridge_42(var0);
   }

   private static String _jvm_bridge_190(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_191(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static Predicate _jvm_bridge_192(ClanPlayer var0) {
      return _lambda_bridge_43(var0);
   }

   private static String _jvm_bridge_193(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_194(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_195(FunCommands var0, Player var1, Clan var2, String var3) {
      var0.teleportHome(var1, var2, var3);
   }

   private static LangConfig _jvm_bridge_196(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_197(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_198(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_199(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static ClanPlayerManager _jvm_bridge_200(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static FunStore.Stats _jvm_bridge_201(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static ClanPlayerManager _jvm_bridge_202(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static FunStore.Stats _jvm_bridge_203(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static void _jvm_bridge_204(FunCommands var0, Player var1, String var2) {
      var0.sendClanChat(var1, var2);
   }

   private static Menu _jvm_bridge_205(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }

   private static Menu _jvm_bridge_206(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }

   private static Menu _jvm_bridge_207(FunUi var0, Player var1, Clan var2, boolean var3) {
      return var0.main(var1, var2, var3);
   }

   private static ClanPlayerManager _jvm_bridge_208(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static int _jvm_bridge_209(Fun var0, Clan var1) {
      return var0.storageOpen(var1);
   }

   private static void _jvm_bridge_210(ClansPlugin var0, Clan var1) {
      var0.refreshStorage(var1);
   }

   private static void _jvm_bridge_211(FunStore var0, String var1) {
      var0.saveStats(var1);
   }

   private static ClanPlayerManager _jvm_bridge_212(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static FunStore.Stats _jvm_bridge_213(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static boolean _jvm_bridge_214(FunCommands var0, CommandSender var1, String var2) {
      return var0.dispatch(var1, var2);
   }

   private static boolean _jvm_bridge_215(FunCommands var0, CommandSender var1, String var2) {
      return var0.dispatch(var1, var2);
   }

   private static boolean _jvm_bridge_216(FunCommands var0, CommandSender var1) {
      return var0.toggleTp(var1);
   }

   private static boolean _jvm_bridge_217(FunCommands var0, CommandSender var1) {
      return var0.toggleChat(var1);
   }
}
