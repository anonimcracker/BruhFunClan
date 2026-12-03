package t.me.bruhstudio.bruhfunclan.clan.glow;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.Color;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunclan.clan.glow.packet.GlowPacket;

public class GlowUpdater {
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
   private final ClanPlayerManager playerManager;
   private final GlowPacket glowPacket;
   private static String[] _c_ce7ff6;
   private static byte[][] _b_e0036c;

   public GlowUpdater(ClanPlayerManager var1, GlowPacket var2) {
      this.playerManager = var1;
      this.glowPacket = var2;
   }

   public void updateClanGlow(Clan var1) {
      this._native_api_14(var1);
   }

   public void freshPlayer(Player var1, Clan var2) {
      this._native_api_15(var1, var2);
   }

   public void updateForMember(Player var1, Clan var2) {
      this._native_api_16(var1, var2);
   }

   public void updateForMembers(Player var1, Clan var2) {
      this._native_api_17(var1, var2);
   }

   private Color color(Player var1, Clan var2) {
      return this._native_api_18(var1, var2);
   }

   public void dropPlayer(Player var1, Clan var2) {
      this._native_api_19(var1, var2);
   }

   public GlowPacket getGlowPacket() {
      return this._native_api_20();
   }

   private static void _sec_69eac7() {
   }

   static {
      _native_clinit_21();
   }

   private static String _str_f51103(int var0, int var1) {
      String var2 = _c_ce7ff6[var0];
      switch (var2 != null ? 1111163913 : -967023673) {
         case -967023673:
            byte[] var3 = _b_e0036c[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -65,
               -19,
               45,
               -95,
               -102,
               54,
               79,
               -46,
               91,
               -97,
               -70,
               -47,
               -32,
               25,
               65,
               58,
               50,
               114,
               -85,
               -53,
               74,
               -18,
               5,
               39,
               120,
               -73,
               -83,
               -14,
               -109,
               -122,
               -11,
               92
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1777359501 : 868821607) {
                  case 868821607:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ce7ff6[var0] = var7;
                     return var7;
                  case 1777359501:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (763792436) {
                        case 763792436:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1111163913:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_e0036c[0] = new byte[]{24, 11, 56, -21, 126, -59, 81, -108, -77, 34, -94, -102, 29, -18};
      _b_e0036c[1] = new byte[]{53, 85, 28, 121, 8, -118, 42, 10, -47, 50, -102, 7, 118, -87, 112, -14, -10, -51, -113, 19, -62, 66, 50, -13};
      _b_e0036c[2] = new byte[]{-102, 84, 66, -57, -4, -99, 54, -74, 35};
      _b_e0036c[3] = new byte[]{111, 47, -99, 49, 5, -7, -4};
      _b_e0036c[4] = new byte[]{35, 50, -2, -105, 18};
      _b_e0036c[5] = new byte[]{-25, -87, 49, -15, -62, 115};
   }

   private void _native_api_14(Clan var1) {
      switch ((8750 * 8751 & 1) != 0 ? 239362126 : -1411038019) {
         case -1411038019:
            switch (var1 != null ? -353127108 : -1369881555) {
               case -1369881555:
                  return;
               case -353127108:
                  Iterator var2 = var1.getOnlineMembers().iterator();

                  while (true) {
                     switch (var2.hasNext() ? -37591555 : -1035989533) {
                        case -1035989533:
                           return;
                        case -37591555:
                           Player var3 = (Player)var2.next();
                           _jvm_bridge_22(this, var3, var1);
                           switch (2049069159) {
                              case 2049069159:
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
         case 239362126:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_15(Player var1, Clan var2) {
      switch ((2196 * 2197 & 1) != 0 ? 1528555544 : 1346503729) {
         case 1346503729:
            switch (var2 != null ? 1671190755 : 315994271) {
               case 1671190755:
                  switch (var1.isOnline() ? -858795645 : 487027619) {
                     case -858795645:
                        _jvm_bridge_23(this, var1, var2);
                        _jvm_bridge_24(this, var1, var2);
                     case 487027619:
                        break;
                     default:
                        throw null;
                  }
               case 315994271:
                  return;
               default:
                  throw null;
            }
         case 1528555544:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16(Player var1, Clan var2) {
      switch ((2165 * 2166 & 1) != 0 ? 1064631517 : -928119263) {
         case -928119263:
            switch (var2 != null ? 1323670531 : -1086131967) {
               case -1086131967:
                  return;
               case 1323670531:
                  switch (var1.isOnline() ? -1455282422 : -341527829) {
                     case -1455282422:
                        Iterator var3 = var2.getOnlineMembers().iterator();

                        while (true) {
                           switch (var3.hasNext() ? -693685776 : -914868464) {
                              case -914868464:
                                 return;
                              case -693685776:
                                 Player var4 = (Player)var3.next();
                                 Color var5 = _jvm_bridge_25(this, var4, var2);
                                 label42:
                                 switch (var5 == null ? 1725506921 : -781196809) {
                                    case -781196809:
                                       _jvm_bridge_27(this.glowPacket, var4, var5, List.of(var1));
                                       break;
                                    case 1725506921:
                                       _jvm_bridge_26(this.glowPacket, var4, List.of(var1));
                                       switch (1502566245) {
                                          case 1502566245:
                                             break label42;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }

                                 switch (304234587) {
                                    case 304234587:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -341527829:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1064631517:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17(Player var1, Clan var2) {
      switch ((721 * 722 & 1) != 0 ? 849441408 : 896292732) {
         case 849441408:
            throw null;
         case 896292732:
            switch (var2 != null ? -1876022726 : 121319128) {
               case -1876022726:
                  switch (var1.isOnline() ? 1921442605 : 1671175052) {
                     case 1671175052:
                        break;
                     case 1921442605:
                        Color var3 = _jvm_bridge_28(this, var1, var2);
                        switch (var3 == null ? -1834353175 : 1992250989) {
                           case -1834353175:
                              _jvm_bridge_29(this.glowPacket, var1, var2.getOnlineMembers());
                              switch (-1570056812) {
                                 case -1570056812:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1992250989:
                              _jvm_bridge_30(this.glowPacket, var1, var3, var2.getOnlineMembers());
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 121319128:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Color _native_api_18(Player var1, Clan var2) {
      switch ((2459 * 2460 & 1) != 0 ? 1096380738 : -436283903) {
         case -436283903:
            ClanPlayer var3 = this.playerManager.getPlayer(var1);
            switch (var3 != null ? -322533317 : 1110353529) {
               case -322533317:
                  switch (var3.hasClan() ? 1052816732 : -1692441947) {
                     case -1692441947:
                        break;
                     case 1052816732:
                        switch (!var2.equals(var3.getClan()) ? -1509081634 : -2067901738) {
                           case -2067901738:
                              return switch (var2.isGlow() ? -812320149 : -825301158) {
                                 case -812320149 -> {
                                    switch (_jvm_bridge_31(var2.getSetting()) ? 121668925 : 627745919) {
                                       case 121668925:
                                          yield var3.getPrimeColor();
                                          switch (-1015557391) {
                                             case -1015557391:
                                             default:
                                                throw null;
                                          }
                                       case 627745919:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 }
                                 case -825301158 -> null;
                                 default -> throw null;
                              };
                           case -1509081634:
                              return null;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1110353529:
                  return null;
               default:
                  throw null;
            }
         case 1096380738:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_19(Player var1, Clan var2) {
      switch ((5448 * 5449 & 1) != 0 ? -264299898 : -971401645) {
         case -971401645:
            List var3 = var2.getOnlineMembers();
            _jvm_bridge_32(this.glowPacket, var1, var3);
            Iterator var4 = var3.iterator();

            while (true) {
               switch (var4.hasNext() ? 1234049965 : -2084022260) {
                  case -2084022260:
                     return;
                  case 1234049965:
                     Player var5 = (Player)var4.next();
                     _jvm_bridge_33(this.glowPacket, var5, List.of(var1));
                     switch (-72541727) {
                        case -72541727:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -264299898:
            throw null;
         default:
            throw null;
      }
   }

   private GlowPacket _native_api_20() {
      switch ((6393 * 6394 & 1) != 0 ? 529252346 : 638661433) {
         case 529252346:
            throw null;
         case 638661433:
            return this.glowPacket;
         default:
            throw null;
      }
   }

   private static void _native_clinit_21() {
      _c_ce7ff6 = new String[6];
      _b_e0036c = new byte[6][];
      _str_chunk_0();
      _sec_69eac7();
   }

   private static void _jvm_bridge_22(GlowUpdater var0, Player var1, Clan var2) {
      var0.updateForMembers(var1, var2);
   }

   private static void _jvm_bridge_23(GlowUpdater var0, Player var1, Clan var2) {
      var0.updateForMembers(var1, var2);
   }

   private static void _jvm_bridge_24(GlowUpdater var0, Player var1, Clan var2) {
      var0.updateForMember(var1, var2);
   }

   private static Color _jvm_bridge_25(GlowUpdater var0, Player var1, Clan var2) {
      return var0.color(var1, var2);
   }

   private static void _jvm_bridge_26(GlowPacket var0, Player var1, Collection var2) {
      var0.drop(var1, var2);
   }

   private static void _jvm_bridge_27(GlowPacket var0, Player var1, Color var2, Collection var3) {
      var0.send(var1, var2, var3);
   }

   private static Color _jvm_bridge_28(GlowUpdater var0, Player var1, Clan var2) {
      return var0.color(var1, var2);
   }

   private static void _jvm_bridge_29(GlowPacket var0, Player var1, Collection var2) {
      var0.drop(var1, var2);
   }

   private static void _jvm_bridge_30(GlowPacket var0, Player var1, Color var2, Collection var3) {
      var0.send(var1, var2, var3);
   }

   private static boolean _jvm_bridge_31(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static void _jvm_bridge_32(GlowPacket var0, Player var1, Collection var2) {
      var0.drop(var1, var2);
   }

   private static void _jvm_bridge_33(GlowPacket var0, Player var1, Collection var2) {
      var0.drop(var1, var2);
   }
}
