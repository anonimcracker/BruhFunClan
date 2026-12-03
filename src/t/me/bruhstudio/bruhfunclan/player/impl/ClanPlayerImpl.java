package t.me.bruhstudio.bruhfunclan.player.impl;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanPermission;
import me.arial.api.player.ClanPlayer;
import org.apache.commons.lang.StringUtils;
import org.bukkit.Color;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;

public class ClanPlayerImpl implements ClanPlayer {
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
   private final String playerName;
   private Clan clan;
   private EnumMap<ClanPermission, Boolean> permissions;
   private List<String> availableClanHomes;
   private JdbiExecutor executor;
   private Color color;
   private boolean glow;
   private String prefix;
   private static String[] _c_815711;
   private static byte[][] _b_cbac81;

   public ClanPlayerImpl(
      String var1, Clan var2, EnumMap<ClanPermission, Boolean> var3, Collection<String> var4, JdbiExecutor var5, Color var6, boolean var7, String var8
   ) {
      this.playerName = var1;
      this.clan = var2;
      this.permissions = var3;
      this.availableClanHomes = new ArrayList<>(var4);
      this.executor = var5;
      this.color = var6;
      this.glow = var7;
      this.prefix = var8;
   }

   public String getName() {
      return this._native_api_45();
   }

   public boolean hasClan() {
      return this._native_api_46();
   }

   public String getClanId() {
      return this._native_api_47();
   }

   public Clan getClan() {
      return this._native_api_48();
   }

   public void setClan(Clan var1) {
      this._native_api_49(var1);
   }

   public boolean isClanOwner() {
      return this._native_api_50();
   }

   public void addAvailableHome(String var1) {
      this._native_api_51(var1);
   }

   public void removeAvailableHome(String var1) {
      this._native_api_52(var1);
   }

   public void setPermission(ClanPermission var1, boolean var2) {
      this._native_api_53(var1, var2);
   }

   public Color getColor() {
      return this._native_api_54();
   }

   public Color getPrimeColor() {
      return this._native_api_55();
   }

   public void setColor(Color var1) {
      this._native_api_56(var1);
   }

   public boolean isGlow() {
      return this._native_api_57();
   }

   public void setGlow(boolean var1) {
      this._native_api_58(var1);
   }

   public void setPrefix(String var1) {
      this._native_api_59(var1);
   }

   public String getPrefix() {
      return this._native_api_60();
   }

   public Collection<String> getAvailableClanHomes() {
      return this._native_api_61();
   }

   public boolean hasPermission(ClanPermission var1) {
      return this._native_api_62(var1);
   }

   private static ExtensionConsumer _lambda_bridge_29(ClanPlayerImpl var0) {
      return _jvm_bridge_73(var0);
   }

   private static Function _lambda_bridge_30() {
      return _jvm_bridge_74();
   }

   private static ExtensionConsumer _lambda_bridge_31(ClanPlayerImpl var0) {
      return _jvm_bridge_75(var0);
   }

   private static Function _lambda_bridge_32() {
      return _jvm_bridge_76();
   }

   private static ExtensionConsumer _lambda_bridge_33(ClanPlayerImpl var0, ClanPermission var1, boolean var2) {
      switch ((6553 * 6554 & 1) != 0 ? 1897625391 : -1923553323) {
         case -1923553323:
            return _jvm_bridge_77(var0, var1, var2);
         case 1897625391:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_34() {
      return _jvm_bridge_78();
   }

   private static ExtensionConsumer _lambda_bridge_35(ClanPlayerImpl var0, Color var1) {
      switch ((5502 * 5503 & 1) != 0 ? 1133175277 : 1932454810) {
         case 1133175277:
            throw null;
         case 1932454810:
            return _jvm_bridge_79(var0, var1);
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_36(ClanPlayerImpl var0, boolean var1) {
      switch ((2829 * 2830 & 1) != 0 ? -740681334 : -800685757) {
         case -800685757:
            return _jvm_bridge_80(var0, var1);
         case -740681334:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_37(ClanPlayerImpl var0, String var1) {
      switch ((7480 * 7481 & 1) != 0 ? 1736559116 : 2123262701) {
         case 1736559116:
            throw null;
         case 2123262701:
            return _jvm_bridge_81(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_38() {
      return _jvm_bridge_82();
   }

   private static void _sec_a96588() {
   }

   static {
      _native_clinit_83();
   }

   private static String _str_6451ab(int var0, int var1) {
      String var2 = _c_815711[var0];
      switch (var2 != null ? -1834808270 : 1932981257) {
         case -1834808270:
            return var2;
         case 1932981257:
            byte[] var3 = _b_cbac81[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -115,
               -79,
               40,
               125,
               -75,
               -107,
               -127,
               -44,
               45,
               -22,
               49,
               97,
               100,
               -25,
               8,
               -36,
               -3,
               -36,
               49,
               -127,
               108,
               35,
               10,
               -34,
               65,
               -97,
               29,
               56,
               65,
               29,
               57,
               58
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -178921218 : -1213813681) {
                  case -1213813681:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_815711[var0] = var7;
                     return var7;
                  case -178921218:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1923715486) {
                        case -1923715486:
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
      _b_cbac81[0] = new byte[]{-72, 71, -32, 53, -61, 118, 66, -112, 87, 71, -12, 40, 11, 0};
      _b_cbac81[1] = new byte[]{103, -4, -60, -89, 71, -36, 57, 14, -57, -78, -52, -75, -110, -94, -28, 22, 89, -106, -56, 91, -124, 122, -32, 8};
      _b_cbac81[2] = new byte[]{-33, 109, -101, 25, -92, 91, 36, -78, 34};
      _b_cbac81[3] = new byte[]{-23, 99, 69, -17, -98, 74, -17};
      _b_cbac81[4] = new byte[]{-17, 53, 57, 73, -61};
      _b_cbac81[5] = new byte[]{91, 16, -26, 47, 99, 53};
   }

   private String _native_api_45() {
      switch ((7793 * 7794 & 1) != 0 ? 1182659473 : -247123790) {
         case -247123790:
            return this.playerName;
         case 1182659473:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_46() {
      switch ((8163 * 8164 & 1) != 0 ? 1030124750 : -749101334) {
         case -749101334:
            return ((switch (this.clan != null ? 2002632811 : 1747267113) {
               case 1747267113 -> 1869205463 ^ 1869205463;
               case 2002632811 -> {
                  yield -1293875233 ^ -1293875234;
                  switch (2111872850) {
                     case 2111872850:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1030124750:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_47() {
      switch ((6469 * 6470 & 1) != 0 ? -1368471572 : -209828426) {
         case -1368471572:
            throw null;
         case -209828426:
            return switch (!_jvm_bridge_84(this) ? 1647183585 : -2142153281) {
               case -2142153281 -> this.clan.getOwner();
               case 1647183585 -> {
                  yield null;
                  switch (-2037786809) {
                     case -2037786809:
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

   private Clan _native_api_48() {
      switch ((1550 * 1551 & 1) != 0 ? 1764693213 : 1255803272) {
         case 1255803272:
            return this.clan;
         case 1764693213:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_49(Clan var1) {
      switch ((877 * 878 & 1) != 0 ? -127618390 : 2008800257) {
         case -127618390:
            throw null;
         case 2008800257:
            label60:
            switch (var1 != null ? -1513697410 : 388695821) {
               case -1513697410:
                  switch (!var1.equals(this.clan) ? 363159213 : -1517699186) {
                     case -1517699186:
                        break label60;
                     case 363159213:
                        break;
                     default:
                        throw null;
                  }
               case 388695821:
                  _jvm_bridge_85(this, null);
                  _jvm_bridge_86(this, null);
                  _jvm_bridge_87(this, ((-145215406 + 145215406) != 0));
                  this.availableClanHomes.clear();
                  ClanPermission[] var2 = _jvm_bridge_88();
                  int var3 = var2.length;
                  int var4 = -59944504 + 59944504;

                  while (true) {
                     switch (var4 < var3 ? -2031846583 : 1436055882) {
                        case -2031846583:
                           ClanPermission var5 = var2[var4];
                           this.permissions.put(var5, Boolean.valueOf(((-426788561 ^ -426788561) != 0)));
                           var4++;
                           switch (1213332074) {
                              case 1213332074:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1436055882:
                           this.permissions
                              .put(ClanPermission.CHECK_BALANCE, Boolean.valueOf((((94249221 ^ -94249220) + ((94249221 & -94249220) << 1)) != 0)));
                           this.permissions
                              .put(ClanPermission.DEPOSIT_MONEY, Boolean.valueOf((((118793824 ^ -118793823) + ((118793824 & -118793823) << 1)) != 0)));
                           switch (var1 != null ? 362482652 : -712969472) {
                              case -712969472:
                                 break label60;
                              case 362482652:
                                 this.permissions
                                    .put(
                                       ClanPermission.CLAN_CHAT_MESSAGE, Boolean.valueOf((((148474452 ^ -148474451) + ((148474452 & -148474451) << 1)) != 0))
                                    );
                                 this.permissions.put(ClanPermission.CLAN_CHAT_VIEW, Boolean.valueOf(((-186111048 + 186111049) != 0)));
                                 break label60;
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

            this.clan = var1;
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_50() {
      switch ((353 * 354 & 1) != 0 ? 1251504321 : 727604193) {
         case 727604193:
            return ((switch (_jvm_bridge_89(this) ? -2027425411 : -953838401) {
               case -2027425411 -> {
                  switch (_jvm_bridge_90(this).getOwner().equals(_jvm_bridge_91(this)) ? 685548182 : -856495252) {
                     case -856495252:
                        break;
                     case 685548182:
                        yield (101845890 ^ -101845889) + ((101845890 & -101845889) << 1);
                        switch (-1970358925) {
                           case -1970358925:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -953838401 -> -191464278 + 191464278;
               default -> throw null;
            }) != 0);
         case 1251504321:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_51(String var1) {
      switch ((6513 * 6514 & 1) != 0 ? -2033610414 : 1497511657) {
         case -2033610414:
            throw null;
         case 1497511657:
            switch (!this.availableClanHomes.contains(var1) ? -1466965334 : 285238506) {
               case -1466965334:
                  this.availableClanHomes.add(var1);
               case 285238506:
                  this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_92(this)).exceptionally(_jvm_bridge_93());
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_52(String var1) {
      switch ((5116 * 5117 & 1) != 0 ? -32096213 : 1338727396) {
         case -32096213:
            throw null;
         case 1338727396:
            this.availableClanHomes.remove(var1);
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_94(this)).exceptionally(_jvm_bridge_95());
            return;
         default:
            throw null;
      }
   }

   private void _native_api_53(ClanPermission var1, boolean var2) {
      switch ((9562 * 9563 & 1) != 0 ? -1181623709 : 24612274) {
         case -1181623709:
            throw null;
         case 24612274:
            this.permissions.put(var1, var2);
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_96(this, var1, var2)).exceptionally(_jvm_bridge_97());
            return;
         default:
            throw null;
      }
   }

   private Color _native_api_54() {
      switch ((8011 * 8012 & 1) != 0 ? -1498132988 : -185392054) {
         case -1498132988:
            throw null;
         case -185392054:
            return this.color;
         default:
            throw null;
      }
   }

   private Color _native_api_55() {
      switch ((7052 * 7053 & 1) != 0 ? 465597202 : 1714809134) {
         case 465597202:
            throw null;
         case 1714809134:
            switch (_jvm_bridge_98(this) ? 613167702 : 54364090) {
               case 613167702:
                  switch (!_jvm_bridge_99(this).isGlow() ? -1526099709 : -1243394305) {
                     case -1526099709:
                        break;
                     case -1243394305:
                        return switch (_jvm_bridge_100(this) ? 238024100 : 1028069090) {
                           case 238024100 -> {
                              switch (_jvm_bridge_101(this) != null ? -1296186363 : 1425427543) {
                                 case -1296186363:
                                    yield _jvm_bridge_102(this);
                                    switch (-1074736388) {
                                       case -1074736388:
                                       default:
                                          throw null;
                                    }
                                 case 1425427543:
                                    break;
                                 default:
                                    throw null;
                              }
                           }
                           case 1028069090 -> _jvm_bridge_103(this).getColor();
                           default -> throw null;
                        };
                     default:
                        throw null;
                  }
               case 54364090:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_56(Color var1) {
      switch ((727 * 728 & 1) != 0 ? 1969156016 : 452750597) {
         case 452750597:
            this.color = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_104(this, var1));
            return;
         case 1969156016:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_57() {
      switch ((6243 * 6244 & 1) != 0 ? -1727801542 : -376968344) {
         case -1727801542:
            throw null;
         case -376968344:
            return this.glow;
         default:
            throw null;
      }
   }

   private void _native_api_58(boolean var1) {
      switch ((3091 * 3092 & 1) != 0 ? 1054116929 : -817847656) {
         case -817847656:
            this.glow = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_105(this, var1));
            return;
         case 1054116929:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_59(String var1) {
      switch ((7633 * 7634 & 1) != 0 ? -1334661307 : -60447209) {
         case -1334661307:
            throw null;
         case -60447209:
            this.prefix = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_106(this, var1));
            return;
         default:
            throw null;
      }
   }

   private String _native_api_60() {
      switch ((3043 * 3044 & 1) != 0 ? -695399381 : 1582834001) {
         case -695399381:
            throw null;
         case 1582834001:
            return this.prefix;
         default:
            throw null;
      }
   }

   private Collection<String> _native_api_61() {
      switch ((886 * 887 & 1) != 0 ? -1295380958 : -1786048868) {
         case -1786048868:
            return (Collection<String>)(switch (_jvm_bridge_107(this) ? -1452579383 : 1062099997) {
               case -1452579383 -> {
                  yield _jvm_bridge_108(this).getAvailableClanHomeNames();
                  switch (-1382746017) {
                     case -1382746017:
                     default:
                        throw null;
                  }
               }
               case 1062099997 -> this.availableClanHomes;
               default -> throw null;
            });
         case -1295380958:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_62(ClanPermission var1) {
      switch ((9200 * 9201 & 1) != 0 ? -205398636 : -511765952) {
         case -511765952:
            switch (!_jvm_bridge_109(this) ? 366536441 : 1415165307) {
               case 366536441:
                  return (((219660744 ^ -219660744) + ((219660744 & -219660744) << 1)) != 0);
               case 1415165307:
                  return ((switch (_jvm_bridge_110(this).getOwner().equals(_jvm_bridge_111(this)) ? 615600167 : 690745067) {
                     case 615600167 -> {
                        yield (205304593 ^ -205304592) + ((205304593 & -205304592) << 1);
                        switch (-2098730086) {
                           case -2098730086:
                           default:
                              throw null;
                        }
                     }
                     case 690745067 -> this.permissions.get(var1);
                     default -> throw null;
                  }) != 0);
               default:
                  throw null;
            }
         case -205398636:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_63(String var1, ClansDao var2) {
      switch ((224 * 225 & 1) != 0 ? 2110479273 : 1022653944) {
         case 1022653944:
            var2.updatePrefix(_jvm_bridge_112(this), var1);
            return;
         case 2110479273:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_64(boolean var1, ClansDao var2) {
      switch ((1858 * 1859 & 1) != 0 ? -174470681 : -893513420) {
         case -893513420:
            var2.updatePlayerGlow(_jvm_bridge_113(this), var1);
            return;
         case -174470681:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_65(Color var1, ClansDao var2) {
      switch ((1581 * 1582 & 1) != 0 ? -652598519 : 9843332) {
         case -652598519:
            throw null;
         case 9843332:
            var2.updatePlayerColor(_jvm_bridge_114(this), switch (var1 == null ? 232825918 : -1251759420) {
               case -1251759420 -> (String)Optional.of(var1).map(_jvm_bridge_115()).get();
               case 232825918 -> {
                  yield null;
                  switch (1414415715) {
                     case 1414415715:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_66(Color var0) {
      switch ((4886 * 4887 & 1) != 0 ? 937597699 : -447778876) {
         case -447778876:
            int var10000 = var0.getRed();
            int var3 = var0.getBlue();
            int var2 = var0.getGreen();
            int var1 = var10000;
            return var1 + new String(new char[]{(char)('꧓' ^ '꧳')}) + var2 + new String(new char[]{(char)('訮' ^ '討')}) + var3;
         case 937597699:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_67(Throwable var0) {
      switch ((786 * 787 & 1) != 0 ? -561990404 : 1138733446) {
         case -561990404:
            throw null;
         case 1138733446:
            _jvm_bridge_117(_jvm_bridge_116())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('\ue6d7' ^ '\ue2e9'),
                        (char)(32105 ^ 31009),
                        (char)('찒' ^ '젪'),
                        (char)('\ud9db' ^ '\uddea'),
                        (char)('襥' ^ '赟'),
                        (char)(26881 ^ 27953),
                        (char)(21167 ^ 21135),
                        (char)(16269 ^ 15290),
                        (char)('샮' ^ '쓞'),
                        (char)(11668 ^ 10667),
                        (char)('긐' ^ 'ꨨ'),
                        (char)(22635 ^ 23594),
                        (char)(15347 ^ 16331),
                        (char)('\ue0e3' ^ '\ue0c3'),
                        (char)('쳚' ^ '죢'),
                        (char)('藂' ^ '臱'),
                        (char)('픓' ^ '텓'),
                        (char)('몷' ^ '뺉'),
                        (char)('骷' ^ '麍'),
                        (char)('먠' ^ '븐'),
                        (char)(8272 ^ 8304),
                        (char)('\ue2a6' ^ '\ue69c'),
                        (char)(7386 ^ 6369),
                        (char)('\uea35' ^ '\uee05'),
                        (char)(4852 ^ 5833),
                        (char)('飋' ^ '鳻'),
                        (char)(24146 ^ 24178),
                        (char)(30614 ^ 29604),
                        (char)('ꨟ' ^ '\uaa3f'),
                        (char)('륀' ^ '뵱'),
                        (char)('鼨' ^ '鬘'),
                        (char)(24333 ^ 23354),
                        (char)('\udb63' ^ '\udf20')
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_68(ClanPermission var1, boolean var2, ClansDao var3) {
      switch ((3229 * 3230 & 1) != 0 ? -1141103257 : -701612738) {
         case -1141103257:
            throw null;
         case -701612738:
            var3.updatePermission(_jvm_bridge_118(this), _jvm_bridge_119(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private static Void _native_api_69(Throwable var0) {
      switch ((4643 * 4644 & 1) != 0 ? 1634591447 : 1361110437) {
         case 1361110437:
            _jvm_bridge_121(_jvm_bridge_120())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(16133 ^ 15163),
                        (char)('陳' ^ '鈻'),
                        (char)('芵' ^ '蚍'),
                        (char)(4684 ^ 5757),
                        (char)('덞' ^ '띤'),
                        (char)('\ue51c' ^ '\ue12c'),
                        (char)('픦' ^ '픆'),
                        (char)('잝' ^ '쎪'),
                        (char)('쌪' ^ '윚'),
                        (char)(27290 ^ 28325),
                        (char)(32413 ^ 31397),
                        (char)('뵭' ^ '뤬'),
                        (char)(26986 ^ 27986),
                        (char)(24678 ^ 24646),
                        (char)('\ue4be' ^ '\ue086'),
                        (char)('콬' ^ '쭟'),
                        (char)('샓' ^ '쒓'),
                        (char)('\ue34c' ^ '\ue772'),
                        (char)(9436 ^ 8422),
                        (char)(15808 ^ 14832),
                        (char)('\udb1f' ^ '\udb3f'),
                        (char)(6065 ^ 5003),
                        (char)('閊' ^ '醱'),
                        (char)('ꭀ' ^ '꽰'),
                        (char)('騙' ^ '鸤'),
                        (char)(26885 ^ 27957),
                        (char)(7036 ^ 7004),
                        (char)(18797 ^ 19807),
                        (char)('ꧣ' ^ '꧃'),
                        (char)(19923 ^ 18914),
                        (char)('\ue420' ^ '\ue010'),
                        (char)(32081 ^ 31078),
                        (char)('表' ^ '谫')
                     }
                  ),
                  var0
               );
            return null;
         case 1634591447:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_70(ClansDao var1) {
      switch ((8584 * 8585 & 1) != 0 ? -810276826 : -1524236844) {
         case -1524236844:
            var1.updateAvailableHomes(_jvm_bridge_122(this), _jvm_bridge_124(_jvm_bridge_123(this), new String(new char[]{(char)('\ue2e8' ^ '\ue2c8')})));
            return;
         case -810276826:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_71(Throwable var0) {
      switch ((335 * 336 & 1) != 0 ? -186592248 : 1685931253) {
         case -186592248:
            throw null;
         case 1685931253:
            _jvm_bridge_126(_jvm_bridge_125())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(32617 ^ 31575),
                        (char)('舜' ^ '虔'),
                        (char)(29967 ^ 28983),
                        (char)(20915 ^ 21890),
                        (char)('霩' ^ '錓'),
                        (char)('肯' ^ '蒟'),
                        (char)(5694 ^ 5662),
                        (char)(21326 ^ 22393),
                        (char)(15519 ^ 14511),
                        (char)('\udf27' ^ '\udb18'),
                        (char)(28588 ^ 27540),
                        (char)('辏' ^ '诎'),
                        (char)('땿' ^ '녇'),
                        (char)('ꔅ' ^ 'ꔥ'),
                        (char)(23112 ^ 24176),
                        (char)('츃' ^ '쨰'),
                        (char)('즗' ^ '췗'),
                        (char)('볼' ^ '룂'),
                        (char)(19553 ^ 18523),
                        (char)(15517 ^ 14509),
                        (char)(7586 ^ 7554),
                        (char)(5103 ^ 6101),
                        (char)('길' ^ 'ꨃ'),
                        (char)('駢' ^ '鷒'),
                        (char)('\ue832' ^ '\uec0f'),
                        (char)(5221 ^ 4181),
                        (char)('鏜' ^ '鏼'),
                        (char)(23088 ^ 24066),
                        (char)(11178 ^ 11146),
                        (char)('\ue6ba' ^ '\ue28b'),
                        (char)('苶' ^ '蛆'),
                        (char)('\ueb11' ^ '\uef26'),
                        (char)('뗎' ^ '농')
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_72(ClansDao var1) {
      switch ((1954 * 1955 & 1) != 0 ? 917455490 : -1241389076) {
         case -1241389076:
            var1.updateAvailableHomes(_jvm_bridge_127(this), _jvm_bridge_129(_jvm_bridge_128(this), new String(new char[]{(char)('쇒' ^ '쇲')})));
            return;
         case 917455490:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _jvm_bridge_73(ClanPlayerImpl var0) {
      return var1 -> this._native_api_72(var1);
   }

   private static Function _jvm_bridge_74() {
      return var0 -> _native_api_71(var0);
   }

   private static ExtensionConsumer _jvm_bridge_75(ClanPlayerImpl var0) {
      return var1 -> this._native_api_70(var1);
   }

   private static Function _jvm_bridge_76() {
      return var0 -> _native_api_69(var0);
   }

   private static ExtensionConsumer _jvm_bridge_77(ClanPlayerImpl var0, ClanPermission var1, boolean var2) {
      return var3 -> this._native_api_68(var1, var2, var3);
   }

   private static Function _jvm_bridge_78() {
      return var0 -> _native_api_67(var0);
   }

   private static ExtensionConsumer _jvm_bridge_79(ClanPlayerImpl var0, Color var1) {
      return var2 -> this._native_api_65(var1, var2);
   }

   private static ExtensionConsumer _jvm_bridge_80(ClanPlayerImpl var0, boolean var1) {
      return var2 -> this._native_api_64(var1, var2);
   }

   private static ExtensionConsumer _jvm_bridge_81(ClanPlayerImpl var0, String var1) {
      return var2 -> this._native_api_63(var1, var2);
   }

   private static Function _jvm_bridge_82() {
      return var0 -> _native_api_66(var0);
   }

   private static void _native_clinit_83() {
      _c_815711 = new String[6];
      _b_cbac81 = new byte[6][];
      _str_chunk_0();
      _sec_a96588();
   }

   private static boolean _jvm_bridge_84(ClanPlayerImpl var0) {
      return var0.hasClan();
   }

   private static void _jvm_bridge_85(ClanPlayerImpl var0, String var1) {
      var0.setPrefix(var1);
   }

   private static void _jvm_bridge_86(ClanPlayerImpl var0, Color var1) {
      var0.setColor(var1);
   }

   private static void _jvm_bridge_87(ClanPlayerImpl var0, boolean var1) {
      var0.setGlow(var1);
   }

   private static ClanPermission[] _jvm_bridge_88() {
      return ClanPermission.values();
   }

   private static boolean _jvm_bridge_89(ClanPlayerImpl var0) {
      return var0.hasClan();
   }

   private static Clan _jvm_bridge_90(ClanPlayerImpl var0) {
      return var0.getClan();
   }

   private static String _jvm_bridge_91(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static ExtensionConsumer _jvm_bridge_92(ClanPlayerImpl var0) {
      return _lambda_bridge_29(var0);
   }

   private static Function _jvm_bridge_93() {
      return _lambda_bridge_30();
   }

   private static ExtensionConsumer _jvm_bridge_94(ClanPlayerImpl var0) {
      return _lambda_bridge_31(var0);
   }

   private static Function _jvm_bridge_95() {
      return _lambda_bridge_32();
   }

   private static ExtensionConsumer _jvm_bridge_96(ClanPlayerImpl var0, ClanPermission var1, boolean var2) {
      return _lambda_bridge_33(var0, var1, var2);
   }

   private static Function _jvm_bridge_97() {
      return _lambda_bridge_34();
   }

   private static boolean _jvm_bridge_98(ClanPlayerImpl var0) {
      return var0.hasClan();
   }

   private static Clan _jvm_bridge_99(ClanPlayerImpl var0) {
      return var0.getClan();
   }

   private static boolean _jvm_bridge_100(ClanPlayerImpl var0) {
      return var0.isGlow();
   }

   private static Color _jvm_bridge_101(ClanPlayerImpl var0) {
      return var0.getColor();
   }

   private static Color _jvm_bridge_102(ClanPlayerImpl var0) {
      return var0.getColor();
   }

   private static Clan _jvm_bridge_103(ClanPlayerImpl var0) {
      return var0.getClan();
   }

   private static ExtensionConsumer _jvm_bridge_104(ClanPlayerImpl var0, Color var1) {
      return _lambda_bridge_35(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_105(ClanPlayerImpl var0, boolean var1) {
      return _lambda_bridge_36(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_106(ClanPlayerImpl var0, String var1) {
      return _lambda_bridge_37(var0, var1);
   }

   private static boolean _jvm_bridge_107(ClanPlayerImpl var0) {
      return var0.isClanOwner();
   }

   private static Clan _jvm_bridge_108(ClanPlayerImpl var0) {
      return var0.getClan();
   }

   private static boolean _jvm_bridge_109(ClanPlayerImpl var0) {
      return var0.hasClan();
   }

   private static Clan _jvm_bridge_110(ClanPlayerImpl var0) {
      return var0.getClan();
   }

   private static String _jvm_bridge_111(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static String _jvm_bridge_112(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static String _jvm_bridge_113(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static String _jvm_bridge_114(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static Function _jvm_bridge_115() {
      return _lambda_bridge_38();
   }

   private static ClansPlugin _jvm_bridge_116() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_117(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_118(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static String _jvm_bridge_119(ClanPermission var0) {
      return var0.getColumn();
   }

   private static ClansPlugin _jvm_bridge_120() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_121(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_122(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static Collection _jvm_bridge_123(ClanPlayerImpl var0) {
      return var0.getAvailableClanHomes();
   }

   private static String _jvm_bridge_124(Collection var0, String var1) {
      return StringUtils.join(var0, var1);
   }

   private static ClansPlugin _jvm_bridge_125() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_126(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_127(ClanPlayerImpl var0) {
      return var0.getName();
   }

   private static Collection _jvm_bridge_128(ClanPlayerImpl var0) {
      return var0.getAvailableClanHomes();
   }

   private static String _jvm_bridge_129(Collection var0, String var1) {
      return StringUtils.join(var0, var1);
   }
}
