package t.me.bruhstudio.bruhfunclan.database.entity;

import java.beans.ConstructorProperties;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Optional;
import java.util.function.Function;
import me.arial.api.clan.ClanPermission;
import me.arial.api.player.Permissible;
import org.bukkit.Color;

public record PlayerEntry(
   String playerId,
   String clanId,
   boolean checkBalance,
   boolean withdrawMoney,
   boolean depositMoney,
   boolean inviteMembers,
   boolean kickMembers,
   boolean togglePvpMode,
   boolean changeClanName,
   boolean addHomePoint,
   boolean removeHomePoint,
   boolean useInventory,
   boolean toggleMemberPermission,
   boolean changePrefix,
   boolean clanChatMessage,
   boolean clanChatView,
   String wrappedAvailableClanHomes,
   String color,
   boolean glow,
   String prefix
) implements Permissible {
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
   private static String[] _c_4f3e88;
   private static byte[][] _b_97517a;

   @ConstructorProperties({"member_id", "clan_id", "check_balance", "withdraw_money", "deposit_money", "invite_members", "kick_members", "toggle_pvp_mode", "change_clan_name", "add_home_point", "remove_home_point", "use_inventory", "toggle_member_permission", "change_prefix", "clan_chat_message", "clan_chat_view", "available_homes", "color", "glow", "prefix"})
   public PlayerEntry(
      String playerId,
      String clanId,
      boolean checkBalance,
      boolean withdrawMoney,
      boolean depositMoney,
      boolean inviteMembers,
      boolean kickMembers,
      boolean togglePvpMode,
      boolean changeClanName,
      boolean addHomePoint,
      boolean removeHomePoint,
      boolean useInventory,
      boolean toggleMemberPermission,
      boolean changePrefix,
      boolean clanChatMessage,
      boolean clanChatView,
      String wrappedAvailableClanHomes,
      String color,
      boolean glow,
      String prefix
   ) {
      this.playerId = playerId;
      this.clanId = clanId;
      this.checkBalance = checkBalance;
      this.withdrawMoney = withdrawMoney;
      this.depositMoney = depositMoney;
      this.inviteMembers = inviteMembers;
      this.kickMembers = kickMembers;
      this.togglePvpMode = togglePvpMode;
      this.changeClanName = changeClanName;
      this.addHomePoint = addHomePoint;
      this.removeHomePoint = removeHomePoint;
      this.useInventory = useInventory;
      this.toggleMemberPermission = toggleMemberPermission;
      this.changePrefix = changePrefix;
      this.clanChatMessage = clanChatMessage;
      this.clanChatView = clanChatView;
      this.wrappedAvailableClanHomes = wrappedAvailableClanHomes;
      this.color = color;
      this.glow = glow;
      this.prefix = prefix;
   }

   PlayerEntry(String var1) {
      this(var1, null, false, false, false, false, false, false, false, false, false, false, false, false, false, false, "", null, true, "");
   }

   public static PlayerEntry createDefault(String var0) {
      return _native_api_36(var0);
   }

   public Color getColor() {
      return this._native_api_37();
   }

   public Collection<String> getAvailableClanHomes() {
      return this._native_api_38();
   }

   public boolean hasPermission(ClanPermission var1) {
      return this._native_api_39(var1);
   }

   @Override
   public final String toString() {
      return this._native_api_40();
   }

   @Override
   public final int hashCode() {
      return this._native_api_41();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_42(var1);
   }

   public String playerId() {
      return this._native_api_43();
   }

   public String clanId() {
      return this._native_api_44();
   }

   public boolean checkBalance() {
      return this._native_api_45();
   }

   public boolean withdrawMoney() {
      return this._native_api_46();
   }

   public boolean depositMoney() {
      return this._native_api_47();
   }

   public boolean inviteMembers() {
      return this._native_api_48();
   }

   public boolean kickMembers() {
      return this._native_api_49();
   }

   public boolean togglePvpMode() {
      return this._native_api_50();
   }

   public boolean changeClanName() {
      return this._native_api_51();
   }

   public boolean addHomePoint() {
      return this._native_api_52();
   }

   public boolean removeHomePoint() {
      return this._native_api_53();
   }

   public boolean useInventory() {
      return this._native_api_54();
   }

   public boolean toggleMemberPermission() {
      return this._native_api_55();
   }

   public boolean changePrefix() {
      return this._native_api_56();
   }

   public boolean clanChatMessage() {
      return this._native_api_57();
   }

   public boolean clanChatView() {
      return this._native_api_58();
   }

   public String wrappedAvailableClanHomes() {
      return this._native_api_59();
   }

   public String color() {
      return this._native_api_60();
   }

   public boolean glow() {
      return this._native_api_61();
   }

   public String prefix() {
      return this._native_api_62();
   }

   private static Function _lambda_bridge_30() {
      return _jvm_bridge_64();
   }

   private static void _sec_d2843f() {
   }

   static {
      _native_clinit_65();
   }

   private static String _str_410286(int var0, int var1) {
      String var2 = _c_4f3e88[var0];
      switch (var2 != null ? 276154699 : -221897881) {
         case -221897881:
            byte[] var3 = _b_97517a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               35,
               -30,
               84,
               -2,
               99,
               -59,
               38,
               85,
               108,
               -46,
               -1,
               -87,
               112,
               106,
               -113,
               -13,
               -110,
               -68,
               49,
               -91,
               65,
               20,
               -128,
               -71,
               -100,
               114,
               -61,
               -122,
               124,
               -95,
               -29,
               -112
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1081379363 : 790219868) {
                  case -1081379363:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-208562477) {
                        case -208562477:
                           continue;
                        default:
                           throw null;
                     }
                  case 790219868:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4f3e88[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 276154699:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_97517a[0] = new byte[]{-86, 118, -54, -20, -87, 68, -77, 75, -86, 29, 108, -70, -93, -17};
      _b_97517a[1] = new byte[]{-107, 86, -18, 126, -51, 117, -56, -43, -38, 115, 84, 39, -38, -42, 53, 99, 106, 15, -98, 37, -11, -76, 60, 53};
      _b_97517a[2] = new byte[]{-102, -115, -66, -64, -103, -72, -38, 105, -120};
      _b_97517a[3] = new byte[]{-28, -100, 80, 54, -21, -74, 33};
      _b_97517a[4] = new byte[]{-118, -31, 18, -112, -34};
      _b_97517a[5] = new byte[]{53, -119, -51, -10, 117, -81};
   }

   private static PlayerEntry _native_api_36(String var0) {
      switch ((5642 * 5643 & 1) != 0 ? -5485039 : -1198477149) {
         case -1198477149:
            return new PlayerEntry(var0);
         case -5485039:
            throw null;
         default:
            throw null;
      }
   }

   private Color _native_api_37() {
      switch ((864 * 865 & 1) != 0 ? 1819508651 : -1978163435) {
         case -1978163435:
            return switch (this.color == null ? -80373027 : -944634181) {
               case -944634181 -> (Color)Optional.of(this.color).map(_jvm_bridge_66()).get();
               case -80373027 -> {
                  yield null;
                  switch (-1858929215) {
                     case -1858929215:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1819508651:
            throw null;
         default:
            throw null;
      }
   }

   private Collection<String> _native_api_38() {
      switch ((2300 * 2301 & 1) != 0 ? -864021250 : 88421649) {
         case -864021250:
            throw null;
         case 88421649:
            return switch (this.wrappedAvailableClanHomes == null ? 1669497841 : 496288989) {
               case 496288989 -> Arrays.asList(this.wrappedAvailableClanHomes.split(new String(new char[]{(char)(13329 ^ 13361)})));
               case 1669497841 -> {
                  yield Collections.emptyList();
                  switch (-1311734600) {
                     case -1311734600:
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

   private boolean _native_api_39(ClanPermission var1) {
      switch ((3370 * 3371 & 1) != 0 ? 50386455 : -526332596) {
         case -526332596:
            switch (<unrepresentable>.$SwitchMap$me$arial$api$clan$ClanPermission[_jvm_bridge_67(var1)]) {
               case 1:
                  return this.checkBalance;
               case 2:
                  return this.withdrawMoney;
               case 3:
                  return this.depositMoney;
               case 4:
                  return this.inviteMembers;
               case 5:
                  return this.kickMembers;
               case 6:
                  return this.togglePvpMode;
               case 7:
                  return this.changeClanName;
               case 8:
                  return this.addHomePoint;
               case 9:
                  return this.removeHomePoint;
               case 10:
                  return this.useInventory;
               case 11:
                  return this.toggleMemberPermission;
               case 12:
                  return this.changePrefix;
               case 13:
                  return this.clanChatMessage;
               case 14:
                  return this.clanChatView;
               default:
                  return ((1283812722 ^ 1283812722) != 0);
            }
         case 50386455:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_40() {
      switch ((6325 * 6326 & 1) != 0 ? 1984641440 : 1414169837) {
         case 1414169837:
            return _jvm_bridge_68(this);
         case 1984641440:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_41() {
      switch ((471 * 472 & 1) != 0 ? 183196538 : -308359194) {
         case -308359194:
            return _jvm_bridge_69(this);
         case 183196538:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_42(Object var1) {
      switch ((938 * 939 & 1) != 0 ? 2091916641 : -698832300) {
         case -698832300:
            return _jvm_bridge_70(this, var1);
         case 2091916641:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((9811 * 9812 & 1) != 0 ? 619447609 : 2079652000) {
         case 619447609:
            throw null;
         case 2079652000:
            return this.playerId;
         default:
            throw null;
      }
   }

   private String _native_api_44() {
      switch ((8959 * 8960 & 1) != 0 ? 1708656565 : 1106182347) {
         case 1106182347:
            return this.clanId;
         case 1708656565:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_45() {
      switch ((1148 * 1149 & 1) != 0 ? -1434862212 : -290012194) {
         case -1434862212:
            throw null;
         case -290012194:
            return this.checkBalance;
         default:
            throw null;
      }
   }

   private boolean _native_api_46() {
      switch ((99 * 100 & 1) != 0 ? 1009834154 : 623837366) {
         case 623837366:
            return this.withdrawMoney;
         case 1009834154:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_47() {
      switch ((5433 * 5434 & 1) != 0 ? -899072051 : 1588200185) {
         case -899072051:
            throw null;
         case 1588200185:
            return this.depositMoney;
         default:
            throw null;
      }
   }

   private boolean _native_api_48() {
      switch ((2565 * 2566 & 1) != 0 ? 1046585692 : -1090217986) {
         case -1090217986:
            return this.inviteMembers;
         case 1046585692:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_49() {
      switch ((3672 * 3673 & 1) != 0 ? 1250294539 : -1082765129) {
         case -1082765129:
            return this.kickMembers;
         case 1250294539:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_50() {
      switch ((2206 * 2207 & 1) != 0 ? -1721049439 : 1708456911) {
         case -1721049439:
            throw null;
         case 1708456911:
            return this.togglePvpMode;
         default:
            throw null;
      }
   }

   private boolean _native_api_51() {
      switch ((832 * 833 & 1) != 0 ? -1865507837 : -898387674) {
         case -1865507837:
            throw null;
         case -898387674:
            return this.changeClanName;
         default:
            throw null;
      }
   }

   private boolean _native_api_52() {
      switch ((673 * 674 & 1) != 0 ? -359378499 : 1022610883) {
         case -359378499:
            throw null;
         case 1022610883:
            return this.addHomePoint;
         default:
            throw null;
      }
   }

   private boolean _native_api_53() {
      switch ((7411 * 7412 & 1) != 0 ? -764648691 : -1216523057) {
         case -1216523057:
            return this.removeHomePoint;
         case -764648691:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_54() {
      switch ((1836 * 1837 & 1) != 0 ? 302545458 : 1970651586) {
         case 302545458:
            throw null;
         case 1970651586:
            return this.useInventory;
         default:
            throw null;
      }
   }

   private boolean _native_api_55() {
      switch ((8073 * 8074 & 1) != 0 ? 201872276 : -874949651) {
         case -874949651:
            return this.toggleMemberPermission;
         case 201872276:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_56() {
      switch ((1447 * 1448 & 1) != 0 ? -1844926750 : -2017714922) {
         case -2017714922:
            return this.changePrefix;
         case -1844926750:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_57() {
      switch ((4841 * 4842 & 1) != 0 ? -228156298 : 1253133029) {
         case -228156298:
            throw null;
         case 1253133029:
            return this.clanChatMessage;
         default:
            throw null;
      }
   }

   private boolean _native_api_58() {
      switch ((5195 * 5196 & 1) != 0 ? 10047878 : -117226924) {
         case -117226924:
            return this.clanChatView;
         case 10047878:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_59() {
      switch ((8797 * 8798 & 1) != 0 ? 35930221 : 451921773) {
         case 35930221:
            throw null;
         case 451921773:
            return this.wrappedAvailableClanHomes;
         default:
            throw null;
      }
   }

   private String _native_api_60() {
      switch ((9499 * 9500 & 1) != 0 ? -1630318299 : -1541090718) {
         case -1630318299:
            throw null;
         case -1541090718:
            return this.color;
         default:
            throw null;
      }
   }

   private boolean _native_api_61() {
      switch ((5565 * 5566 & 1) != 0 ? 89015880 : 393435771) {
         case 89015880:
            throw null;
         case 393435771:
            return this.glow;
         default:
            throw null;
      }
   }

   private String _native_api_62() {
      switch ((8946 * 8947 & 1) != 0 ? -1913806766 : -1263559449) {
         case -1913806766:
            throw null;
         case -1263559449:
            return this.prefix;
         default:
            throw null;
      }
   }

   private static Color _native_api_63(String var0) {
      switch ((6084 * 6085 & 1) != 0 ? -1952760372 : -859821998) {
         case -1952760372:
            throw null;
         case -859821998:
            String[] var1 = var0.split(new String(new char[]{(char)('탏' ^ '탯')}));
            int var2 = Integer.valueOf(var1[-135925319 + 135925319]);
            int var3 = Integer.valueOf(var1[-110796979 + 110796980]);
            int var4 = Integer.valueOf(var1[-259563552 + 259563554]);
            return Color.fromRGB(var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_64() {
      return var0 -> _native_api_63(var0);
   }

   private static void _native_clinit_65() {
      _c_4f3e88 = new String[6];
      _b_97517a = new byte[6][];
      _str_chunk_0();
      _sec_d2843f();
   }

   private static Function _jvm_bridge_66() {
      return _lambda_bridge_30();
   }

   private static int _jvm_bridge_67(ClanPermission var0) {
      return var0.ordinal();
   }

   private static String _jvm_bridge_68(PlayerEntry var0) {
      return ("PlayerEntry[playerId=" + (var0).playerId() + ", clanId=" + (var0).clanId() + ", checkBalance=" + (var0).checkBalance() + ", withdrawMoney=" + (var0).withdrawMoney() + ", depositMoney=" + (var0).depositMoney() + ", inviteMembers=" + (var0).inviteMembers() + ", kickMembers=" + (var0).kickMembers() + ", togglePvpMode=" + (var0).togglePvpMode() + ", changeClanName=" + (var0).changeClanName() + ", addHomePoint=" + (var0).addHomePoint() + ", removeHomePoint=" + (var0).removeHomePoint() + ", useInventory=" + (var0).useInventory() + ", toggleMemberPermission=" + (var0).toggleMemberPermission() + ", changePrefix=" + (var0).changePrefix() + ", clanChatMessage=" + (var0).clanChatMessage() + ", clanChatView=" + (var0).clanChatView() + ", wrappedAvailableClanHomes=" + (var0).wrappedAvailableClanHomes() + ", color=" + (var0).color() + ", glow=" + (var0).glow() + ", prefix=" + (var0).prefix() + "]");
   }

   private static int _jvm_bridge_69(PlayerEntry var0) {
      return java.util.Objects.hash((var0).playerId(), (var0).clanId(), (var0).checkBalance(), (var0).withdrawMoney(), (var0).depositMoney(), (var0).inviteMembers(), (var0).kickMembers(), (var0).togglePvpMode(), (var0).changeClanName(), (var0).addHomePoint(), (var0).removeHomePoint(), (var0).useInventory(), (var0).toggleMemberPermission(), (var0).changePrefix(), (var0).clanChatMessage(), (var0).clanChatView(), (var0).wrappedAvailableClanHomes(), (var0).color(), (var0).glow(), (var0).prefix());
   }

   private static boolean _jvm_bridge_70(PlayerEntry var0, Object var1) {
      return ((var1) instanceof PlayerEntry _o && java.util.Objects.equals((var0).playerId(), _o.playerId()) && java.util.Objects.equals((var0).clanId(), _o.clanId()) && java.util.Objects.equals((var0).checkBalance(), _o.checkBalance()) && java.util.Objects.equals((var0).withdrawMoney(), _o.withdrawMoney()) && java.util.Objects.equals((var0).depositMoney(), _o.depositMoney()) && java.util.Objects.equals((var0).inviteMembers(), _o.inviteMembers()) && java.util.Objects.equals((var0).kickMembers(), _o.kickMembers()) && java.util.Objects.equals((var0).togglePvpMode(), _o.togglePvpMode()) && java.util.Objects.equals((var0).changeClanName(), _o.changeClanName()) && java.util.Objects.equals((var0).addHomePoint(), _o.addHomePoint()) && java.util.Objects.equals((var0).removeHomePoint(), _o.removeHomePoint()) && java.util.Objects.equals((var0).useInventory(), _o.useInventory()) && java.util.Objects.equals((var0).toggleMemberPermission(), _o.toggleMemberPermission()) && java.util.Objects.equals((var0).changePrefix(), _o.changePrefix()) && java.util.Objects.equals((var0).clanChatMessage(), _o.clanChatMessage()) && java.util.Objects.equals((var0).clanChatView(), _o.clanChatView()) && java.util.Objects.equals((var0).wrappedAvailableClanHomes(), _o.wrappedAvailableClanHomes()) && java.util.Objects.equals((var0).color(), _o.color()) && java.util.Objects.equals((var0).glow(), _o.glow()) && java.util.Objects.equals((var0).prefix(), _o.prefix()));
   }
}
