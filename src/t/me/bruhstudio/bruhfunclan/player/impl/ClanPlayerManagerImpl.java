package t.me.bruhstudio.bruhfunclan.player.impl;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.clan.ClanPermission;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.Color;
import org.bukkit.entity.Player;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.PlayerEntry;

public class ClanPlayerManagerImpl implements ClanPlayerManager {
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
   private final Map<String, ClanPlayer> players = new ConcurrentHashMap<>();
   private JdbiExecutor executor;
   private LangConfig lang;
   private static String[] _c_d138d8;
   private static byte[][] _b_d877d8;

   public ClanPlayerManagerImpl(JdbiExecutor var1, LangConfig var2) {
      this.executor = var1;
      this.lang = var2;
   }

   public ClanPlayer getPlayer(Player var1) {
      return this._native_api_19(var1);
   }

   public ClanPlayer getPlayer(String var1) {
      return this._native_api_20(var1);
   }

   public boolean hasPlayer(Player var1) {
      return this._native_api_21(var1);
   }

   public boolean hasPlayer(String var1) {
      return this._native_api_22(var1);
   }

   public CompletionStage<ClanPlayer> register(Player var1, ClanManager var2) {
      return this._native_api_23(var1, var2);
   }

   public Collection<ClanPlayer> getPlayers() {
      return this._native_api_24();
   }

   private static ExtensionCallback _lambda_bridge_11(String var0) {
      return _jvm_bridge_29(var0);
   }

   private static Function _lambda_bridge_12(ClanPlayerManagerImpl var0, ClanManager var1, String var2) {
      switch ((2145 * 2146 & 1) != 0 ? -1590611572 : -203774193) {
         case -1590611572:
            throw null;
         case -203774193:
            return _jvm_bridge_30(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_31();
   }

   private static Function _lambda_bridge_14(ClanPlayerManagerImpl var0, PlayerEntry var1, String var2) {
      switch ((2580 * 2581 & 1) != 0 ? -1847791295 : -146181282) {
         case -1847791295:
            throw null;
         case -146181282:
            return _jvm_bridge_32(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static void _sec_7ec90f() {
   }

   static {
      _native_clinit_33();
   }

   private static String _str_497d54(int var0, int var1) {
      String var2 = _c_d138d8[var0];
      switch (var2 != null ? -624830071 : -1100013396) {
         case -1100013396:
            byte[] var3 = _b_d877d8[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -53, 85, -45, -89, -12, -106, 63, -55, 70, 9, -93, 1, -24, 60, 77, -68, -38, 89, 126, 105, -55, 49, 113, -44, 104, 6, 68, 29, 18, 35, -80, -76
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1314651021 : -13919788) {
                  case -1314651021:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1520614696) {
                        case -1520614696:
                           continue;
                        default:
                           throw null;
                     }
                  case -13919788:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d138d8[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -624830071:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d877d8[0] = new byte[]{111, -37, 101, -9, 29, 4, -102, -110, -25, -126, 12, 17, 75, -69, -4, -29, 104, -41, -35, 122, 120, -78, -54, -97, -54};
      _b_d877d8[1] = new byte[]{-32, -97, 84, 98, -100, 73, -77, 0, 34, -104, 41, -59, -103, -25};
      _b_d877d8[2] = new byte[]{-38, 36, 29, -52, -3, -29, -91, -94, 87, 109, 124, 100, -27, 69, -125, -57, -123, 47, -91, 2, -38, 84, -71, -77};
      _b_d877d8[3] = new byte[]{-56, -41, -48, 54, -76, 6, 42, 90, 24};
      _b_d877d8[4] = new byte[]{8, 45, -68, -124, 120, -29, 83};
      _b_d877d8[5] = new byte[]{20, -1, 114, -17, 63};
      _b_d877d8[6] = new byte[]{-109, 83, 59, 68, -84, -111};
   }

   private ClanPlayer _native_api_19(Player var1) {
      switch ((2546 * 2547 & 1) != 0 ? 1228650887 : -1408253322) {
         case -1408253322:
            return _jvm_bridge_34(this, var1.getName());
         case 1228650887:
            throw null;
         default:
            throw null;
      }
   }

   private ClanPlayer _native_api_20(String var1) {
      switch ((4442 * 4443 & 1) != 0 ? -1785673824 : -843081779) {
         case -1785673824:
            throw null;
         case -843081779:
            return this.players.get(var1);
         default:
            throw null;
      }
   }

   private boolean _native_api_21(Player var1) {
      switch ((7590 * 7591 & 1) != 0 ? -1618048673 : -1685226275) {
         case -1685226275:
            return _jvm_bridge_35(this, var1.getName());
         case -1618048673:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_22(String var1) {
      switch ((5557 * 5558 & 1) != 0 ? -818420389 : 327075542) {
         case -818420389:
            throw null;
         case 327075542:
            return this.players.containsKey(var1);
         default:
            throw null;
      }
   }

   private CompletionStage<ClanPlayer> _native_api_23(Player var1, ClanManager var2) {
      switch ((4994 * 4995 & 1) != 0 ? -1913087337 : -1405761150) {
         case -1913087337:
            throw null;
         case -1405761150:
            String var3 = var1.getName();
            return this.executor
               .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_36(var3))
               .<ClanPlayer>thenCompose(_jvm_bridge_37(this, var2, var3))
               .exceptionally(_jvm_bridge_38());
         default:
            throw null;
      }
   }

   private Collection<ClanPlayer> _native_api_24() {
      switch ((8157 * 8158 & 1) != 0 ? 1250459096 : 1996502828) {
         case 1250459096:
            throw null;
         case 1996502828:
            return Collections.unmodifiableCollection(this.players.values());
         default:
            throw null;
      }
   }

   private static ClanPlayer _native_api_25(Throwable var0) {
      switch ((1315 * 1316 & 1) != 0 ? 73461957 : 499025829) {
         case 73461957:
            throw null;
         case 499025829:
            _jvm_bridge_40(_jvm_bridge_39())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('눱' ^ '똏'),
                        (char)(29696 ^ 28744),
                        (char)('鷀' ^ '駸'),
                        (char)('蛈' ^ '苹'),
                        (char)(28693 ^ 29743),
                        (char)(16637 ^ 17613),
                        (char)('딢' ^ '딂'),
                        (char)(8172 ^ 7131),
                        (char)('얳' ^ '솃'),
                        (char)('썊' ^ '익'),
                        (char)(4340 ^ 5324),
                        (char)(17948 ^ 16989),
                        (char)('隗' ^ '銯'),
                        (char)('蕭' ^ '蕍'),
                        (char)(18720 ^ 19736),
                        (char)('郤' ^ '铗'),
                        (char)('ꡫ' ^ '갫'),
                        (char)('뭳' ^ '뽍'),
                        (char)('퀯' ^ '퐕'),
                        (char)('뛄' ^ '담'),
                        (char)('\ue996' ^ '\ue9b6'),
                        (char)(13037 ^ 14039),
                        (char)('鿳' ^ '鯈'),
                        (char)(17306 ^ 18346),
                        (char)(7900 ^ 6881),
                        (char)(24698 ^ 25674),
                        (char)(4825 ^ 4857),
                        (char)('跞' ^ '觬'),
                        (char)('ꇐ' ^ 'ꇰ'),
                        (char)(7479 ^ 6406),
                        (char)(15379 ^ 14371),
                        (char)(17788 ^ 16715),
                        (char)(27191 ^ 28276)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private CompletionStage _native_api_26(ClanManager var1, String var2, PlayerEntry var3) {
      switch ((2026 * 2027 & 1) != 0 ? 1444383229 : -884134204) {
         case -884134204:
            CompletionStage var4 = switch (_jvm_bridge_41(var3) == null ? 1212036415 : -819974091) {
               case -819974091 -> var1.getClan(_jvm_bridge_42(var3));
               case 1212036415 -> {
                  yield CompletableFuture.completedStage(null);
                  switch (-1981849680) {
                     case -1981849680:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            return var4.thenApply(_jvm_bridge_43(this, var3, var2));
         case 1444383229:
            throw null;
         default:
            throw null;
      }
   }

   private ClanPlayer _native_api_27(PlayerEntry var1, String var2, Clan var3) {
      switch ((5573 * 5574 & 1) != 0 ? -687472002 : 1487512159) {
         case -687472002:
            throw null;
         case 1487512159:
            EnumMap var4 = new EnumMap(ClanPermission.class);
            var4.put(ClanPermission.CHECK_BALANCE, _jvm_bridge_44(var1));
            var4.put(ClanPermission.WITHDRAW_MONEY, _jvm_bridge_45(var1));
            var4.put(ClanPermission.DEPOSIT_MONEY, _jvm_bridge_46(var1));
            var4.put(ClanPermission.INVITE_MEMBERS, _jvm_bridge_47(var1));
            var4.put(ClanPermission.KICK_MEMBERS, _jvm_bridge_48(var1));
            var4.put(ClanPermission.TOGGLE_PVP_MODE, _jvm_bridge_49(var1));
            var4.put(ClanPermission.CHANGE_CLAN_NAME, _jvm_bridge_50(var1));
            var4.put(ClanPermission.ADD_HOME_POINT, _jvm_bridge_51(var1));
            var4.put(ClanPermission.REMOVE_HOME_POINT, _jvm_bridge_52(var1));
            var4.put(ClanPermission.USE_INVENTORY, _jvm_bridge_53(var1));
            var4.put(ClanPermission.TOGGLE_MEMBER_PERMISSION, _jvm_bridge_54(var1));
            var4.put(ClanPermission.CHANGE_PREFIX, _jvm_bridge_55(var1));
            var4.put(ClanPermission.CLAN_CHAT_MESSAGE, _jvm_bridge_56(var1));
            var4.put(ClanPermission.CLAN_CHAT_VIEW, _jvm_bridge_57(var1));

            String var5 = Optional.ofNullable(_jvm_bridge_58(var1))
               .orElse(
                  switch (var3 != null ? -871806090 : 728123760) {
                     case -871806090 -> {
                        switch (var3.getOwner().equals(var2) ? 1878525559 : -401986779) {
                           case -401986779:
                              break;
                           case 1878525559:
                              yield _jvm_bridge_59(
                                 this.lang,
                                 new String(
                                    new char[]{
                                       (char)('먈' ^ '멫'),
                                       (char)('롑' ^ '렽'),
                                       (char)(31000 ^ 31097),
                                       (char)(15497 ^ 15591),
                                       (char)('聆' ^ '聨'),
                                       (char)(19786 ^ 19770),
                                       (char)(5378 ^ 5488),
                                       (char)(28750 ^ 28715),
                                       (char)(14674 ^ 14644),
                                       (char)(6933 ^ 7036),
                                       (char)('逍' ^ '遵'),
                                       (char)(20808 ^ 20838),
                                       (char)('앙' ^ '씽'),
                                       (char)(23794 ^ 23703),
                                       (char)(6595 ^ 6565),
                                       (char)(16509 ^ 16412),
                                       (char)(28648 ^ 28573),
                                       (char)(5111 ^ 5019),
                                       (char)('韵' ^ '鞁'),
                                       (char)('ꙓ' ^ '꙾'),
                                       (char)('벱' ^ '볞'),
                                       (char)(10140 ^ 10219),
                                       (char)('쐑' ^ '쑿'),
                                       (char)('\ueba4' ^ '\uebc1'),
                                       (char)(30230 ^ 30308),
                                       (char)('\uee14' ^ '\uee39'),
                                       (char)(29752 ^ 29774),
                                       (char)('鎮' ^ '鏏'),
                                       (char)('蠰' ^ '衜'),
                                       (char)('\udd34' ^ '\udd41'),
                                       (char)(31780 ^ 31809)
                                    }
                                 )
                              );
                              switch (48287739) {
                                 case 48287739:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case 728123760 -> _jvm_bridge_60(this.lang, _str_497d54(0, 1054335687));
                     default -> throw null;
                  }
               );
            ClanPlayerImpl var6 = new ClanPlayerImpl(var2, var3, var4, _jvm_bridge_61(var1), this.executor, _jvm_bridge_62(var1), _jvm_bridge_63(var1), var5);
            this.players.put(var2, var6);
            return var6;
         default:
            throw null;
      }
   }

   private static PlayerEntry _native_api_28(String var0, ClansDao var1) {
      switch ((4576 * 4577 & 1) != 0 ? 410564924 : -756898967) {
         case -756898967:
            PlayerEntry var2 = var1.getPlayer(var0);
            switch (var2 != null ? 1004819713 : 1799239773) {
               case 1004819713:
                  label54:
                  switch (_jvm_bridge_64(var2) != null ? 1473013575 : -1560141369) {
                     case -1560141369:
                        break;
                     case 1473013575:
                        switch (var1.clanExists(_jvm_bridge_65(var2)) ? 1123372106 : 2052819097) {
                           case 1123372106:
                              return var2;
                           case 2052819097:
                              break label54;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1799239773:
                  switch (var1.clanExists(var0) ? 1293828951 : 1323767749) {
                     case 1293828951:
                        var1.restoreOwnerMembership(var0);
                        return var1.getPlayer(var0);
                     case 1323767749:
                        return switch (var2 == null ? 772099927 : -1001882951) {
                           case -1001882951 -> var2;
                           case 772099927 -> {
                              yield _jvm_bridge_66(var0);
                              switch (-1299644191) {
                                 case -1299644191:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        };
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 410564924:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionCallback _jvm_bridge_29(String var0) {
      return var1 -> _native_api_28(var0, var1);
   }

   private static Function _jvm_bridge_30(ClanPlayerManagerImpl var0, ClanManager var1, String var2) {
      return var3 -> this._native_api_26(var1, var2, var3);
   }

   private static Function _jvm_bridge_31() {
      return var0 -> _native_api_25(var0);
   }

   private static Function _jvm_bridge_32(ClanPlayerManagerImpl var0, PlayerEntry var1, String var2) {
      return var3 -> this._native_api_27(var1, var2, var3);
   }

   private static void _native_clinit_33() {
      _c_d138d8 = new String[7];
      _b_d877d8 = new byte[7][];
      _str_chunk_0();
      _sec_7ec90f();
   }

   private static ClanPlayer _jvm_bridge_34(ClanPlayerManagerImpl var0, String var1) {
      return var0.getPlayer(var1);
   }

   private static boolean _jvm_bridge_35(ClanPlayerManagerImpl var0, String var1) {
      return var0.hasPlayer(var1);
   }

   private static ExtensionCallback _jvm_bridge_36(String var0) {
      return _lambda_bridge_11(var0);
   }

   private static Function _jvm_bridge_37(ClanPlayerManagerImpl var0, ClanManager var1, String var2) {
      return _lambda_bridge_12(var0, var1, var2);
   }

   private static Function _jvm_bridge_38() {
      return _lambda_bridge_13();
   }

   private static ClansPlugin _jvm_bridge_39() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_40(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_41(PlayerEntry var0) {
      return var0.clanId();
   }

   private static String _jvm_bridge_42(PlayerEntry var0) {
      return var0.clanId();
   }

   private static Function _jvm_bridge_43(ClanPlayerManagerImpl var0, PlayerEntry var1, String var2) {
      return _lambda_bridge_14(var0, var1, var2);
   }

   private static boolean _jvm_bridge_44(PlayerEntry var0) {
      return var0.checkBalance();
   }

   private static boolean _jvm_bridge_45(PlayerEntry var0) {
      return var0.withdrawMoney();
   }

   private static boolean _jvm_bridge_46(PlayerEntry var0) {
      return var0.depositMoney();
   }

   private static boolean _jvm_bridge_47(PlayerEntry var0) {
      return var0.inviteMembers();
   }

   private static boolean _jvm_bridge_48(PlayerEntry var0) {
      return var0.kickMembers();
   }

   private static boolean _jvm_bridge_49(PlayerEntry var0) {
      return var0.togglePvpMode();
   }

   private static boolean _jvm_bridge_50(PlayerEntry var0) {
      return var0.changeClanName();
   }

   private static boolean _jvm_bridge_51(PlayerEntry var0) {
      return var0.addHomePoint();
   }

   private static boolean _jvm_bridge_52(PlayerEntry var0) {
      return var0.removeHomePoint();
   }

   private static boolean _jvm_bridge_53(PlayerEntry var0) {
      return var0.useInventory();
   }

   private static boolean _jvm_bridge_54(PlayerEntry var0) {
      return var0.toggleMemberPermission();
   }

   private static boolean _jvm_bridge_55(PlayerEntry var0) {
      return var0.changePrefix();
   }

   private static boolean _jvm_bridge_56(PlayerEntry var0) {
      return var0.clanChatMessage();
   }

   private static boolean _jvm_bridge_57(PlayerEntry var0) {
      return var0.clanChatView();
   }

   private static String _jvm_bridge_58(PlayerEntry var0) {
      return var0.prefix();
   }

   private static String _jvm_bridge_59(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_60(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static Collection _jvm_bridge_61(PlayerEntry var0) {
      return var0.getAvailableClanHomes();
   }

   private static Color _jvm_bridge_62(PlayerEntry var0) {
      return var0.getColor();
   }

   private static boolean _jvm_bridge_63(PlayerEntry var0) {
      return var0.glow();
   }

   private static String _jvm_bridge_64(PlayerEntry var0) {
      return var0.clanId();
   }

   private static String _jvm_bridge_65(PlayerEntry var0) {
      return var0.clanId();
   }

   private static PlayerEntry _jvm_bridge_66(String var0) {
      return PlayerEntry.createDefault(var0);
   }
}
