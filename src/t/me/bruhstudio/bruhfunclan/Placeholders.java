package t.me.bruhstudio.bruhfunclan;

import java.nio.charset.StandardCharsets;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Color;
import org.bukkit.entity.Player;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;

public class Placeholders extends PlaceholderExpansion {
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
   private static String[] _c_da25cc;
   private static byte[][] _b_5cc876;

   @NotNull
   public String getIdentifier() {
      return this._native_api_14();
   }

   @NotNull
   public String getAuthor() {
      return this._native_api_15();
   }

   @NotNull
   public String getVersion() {
      return this._native_api_16();
   }

   public String onPlaceholderRequest(Player var1, @NotNull String var2) {
      return this._native_api_17(var1, var2);
   }

   private static ExtensionCallback _lambda_bridge_6(int var0) {
      return _jvm_bridge_19(var0);
   }

   private static void _sec_d5757() {
   }

   static {
      _native_clinit_20();
   }

   private static String _str_c8e278(int var0, int var1) {
      String var2 = _c_da25cc[var0];
      switch (var2 != null ? -1384295547 : 1965792725) {
         case -1384295547:
            return var2;
         case 1965792725:
            byte[] var3 = _b_5cc876[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -41,
               -126,
               22,
               92,
               -96,
               -87,
               28,
               12,
               -108,
               -85,
               -26,
               -1,
               -87,
               -43,
               71,
               125,
               22,
               84,
               -21,
               100,
               2,
               82,
               -35,
               50,
               -46,
               -102,
               32,
               -98,
               127,
               0,
               -112,
               10
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -428447721 : 291152353) {
                  case -428447721:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1484679555) {
                        case -1484679555:
                           continue;
                        default:
                           throw null;
                     }
                  case 291152353:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_da25cc[var0] = var7;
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
      _b_5cc876[0] = new byte[]{-65, 19, -1, 84};
      _b_5cc876[1] = new byte[]{52};
      _b_5cc876[2] = new byte[]{93, -21, -126, 86, 97, -4, -108, 11, 90, -62, 123, -79};
      _b_5cc876[3] = new byte[]{39, -114, 69, -80, 27, -103, 77, -32, 44, -95, -4};
      _b_5cc876[4] = new byte[]{-124, -77, 63, 18, -72, -92, 54, 84, -116, -100, -47, -11};
      _b_5cc876[5] = new byte[]{21, -28, -9, 125, 41, -13, -12, 52, 3, -117};
      _b_5cc876[6] = new byte[]{110, -7, -95, -48, 37, -48, -85, -125, 43};
      _b_5cc876[7] = new byte[]{-122, 106, 106, 54, -51, 67, 96, 101, -61, 112, -116, -110, -17, 57, 5, 29, 65, -74, -105, 21, 92, -94};
      _b_5cc876[8] = new byte[]{
         -81,
         -101,
         70,
         -103,
         -101,
         -68,
         71,
         -38,
         -32,
         -75,
         -74,
         48,
         -45,
         -53,
         74,
         -85,
         111,
         69,
         -79,
         -89,
         101,
         15,
         -99,
         -8,
         -90,
         -124,
         46,
         86,
         11,
         29,
         -42,
         -126,
         -90,
         -105,
         83,
         -101,
         -64,
         -75,
         75
      };
      _b_5cc876[9] = new byte[]{-44, -4, 28, -22, -97, -40, 24, -72, -101, -53};
      _b_5cc876[10] = new byte[]{83, 112, -121, 21, 48, 32, -115, 69, 4, 34, 119, -74, 57, 92};
      _b_5cc876[11] = new byte[]{-104, 86, -118, -94, -84, 104, -117, -2, -108, 36, 119, 0, -68, 16};
      _b_5cc876[12] = new byte[]{22, 82, 98, 8, 121, 125, 60, 88, 85, 110, -125, -91, 116, 13, 51, 57, -103, -125, -118, 48, -63, -106, -81, 106};
      _b_5cc876[13] = new byte[]{54, -128, 44, 118, 2, -71, 48, 36, 40};
      _b_5cc876[14] = new byte[]{-105, -115, -32, -55, -81, -85, -23};
   }

   private static void _str_chunk_1() {
      _b_5cc876[15] = new byte[]{88, 119, -84, 47, 59};
      _b_5cc876[16] = new byte[]{-58, 11, -116, -128, -79, 33};
   }

   private String _native_api_14() {
      switch ((1734 * 1735 & 1) != 0 ? 157836472 : -1025145216) {
         case -1025145216:
            return new String(
               new char[]{
                  (char)('뺅' ^ '뻧'),
                  (char)('쳫' ^ '척'),
                  (char)('\uea91' ^ '\ueae4'),
                  (char)(22548 ^ 22652),
                  (char)('\uef59' ^ '\uef3f'),
                  (char)(21470 ^ 21419),
                  (char)(28850 ^ 28892),
                  (char)(29497 ^ 29530),
                  (char)(28598 ^ 28634),
                  (char)('ꃯ' ^ 'ꂎ'),
                  (char)(8443 ^ 8341)
               }
            );
         case 157836472:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((683 * 684 & 1) != 0 ? -74275771 : -728760236) {
         case -728760236:
            return new String(
               new char[]{(char)(17637 ^ 17577), (char)(18676 ^ 18581), (char)('諁' ^ '誱'), (char)('농' ^ '뇾'), (char)('샢' ^ '삊'), (char)(6580 ^ 6613)}
            );
         case -74275771:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_16() {
      switch ((5545 * 5546 & 1) != 0 ? -1243917589 : -1416888879) {
         case -1416888879:
            return new String(new char[]{(char)('鎷' ^ '鎆'), (char)('\uee3f' ^ '\uee11'), (char)('졂' ^ '졲'), (char)('\uea41' ^ '\uea6f'), (char)('땫' ^ '땛')});
         case -1243917589:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17(Player var1, String var2) {
      switch ((9948 * 9949 & 1) != 0 ? 701189280 : -2083709575) {
         case -2083709575:
            switch (var2.startsWith(_str_c8e278(0, 1469709852)) ? 675658968 : 157150197) {
               case 157150197:
                  switch (var2.equalsIgnoreCase(_str_c8e278(6, -489285670)) ? 1331069867 : 1565577423) {
                     case 1331069867:
                        switch (var1 != null ? -986005786 : -1722326785) {
                           case -1722326785:
                              break;
                           case -986005786:
                              ClanPlayer var7 = _jvm_bridge_32(_jvm_bridge_31()).getPlayer(var1.getName());

                              return switch (var7 != null ? 495856477 : 1553830437) {
                                 case 495856477 -> {
                                    switch (var7.hasClan() ? 1958698747 : -239874833) {
                                       case -239874833:
                                          break;
                                       case 1958698747:
                                          yield var7.getClan().getName();
                                          switch (-117487397) {
                                             case -117487397:
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1553830437 -> "";
                                 default -> throw null;
                              };
                           default:
                              throw null;
                        }
                     case 1565577423:
                        switch (var2.equalsIgnoreCase(_str_c8e278(7, 69043250)) ? 1291595370 : -1910247141) {
                           case 1291595370:
                              switch (var1 != null ? -1641928852 : 904920570) {
                                 case -1641928852:
                                    ClanPlayer var9 = _jvm_bridge_34(_jvm_bridge_33()).getPlayer(var1.getName());

                                    return switch (var9 != null ? 1513473706 : 2062776591) {
                                       case 1513473706 -> {
                                          switch (var9.hasClan() ? 1526825256 : 1513984572) {
                                             case 1513984572:
                                                break;
                                             case 1526825256:
                                                yield var9.getClan().getName();
                                                switch (-1025984006) {
                                                   case -1025984006:
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 2062776591 -> _jvm_bridge_37(_jvm_bridge_36(_jvm_bridge_35()), _str_c8e278(8, -1507626987));
                                       default -> throw null;
                                    };
                                 case 904920570:
                                    break;
                                 default:
                                    throw null;
                              }
                           case -1910247141:
                              switch (var2.equalsIgnoreCase(_str_c8e278(9, -664071584)) ? -2015655322 : -677795260) {
                                 case -2015655322:
                                    switch (var1 == null ? 1719208433 : 70281403) {
                                       case 70281403:
                                          ClanPlayer var8 = _jvm_bridge_39(_jvm_bridge_38()).getPlayer(var1.getName());
                                          switch (var8 != null ? -584155176 : 128882160) {
                                             case -584155176:
                                                switch (var8.hasClan() ? -1867544583 : -1685289290) {
                                                   case -1867544583:
                                                      Color var10 = var8.getClan().getColor();

                                                      return switch (var10 != null ? 1520110695 : 1933665517) {
                                                         case 1520110695 -> {
                                                            switch (!var10.equals(_jvm_bridge_42(_jvm_bridge_41(_jvm_bridge_40()))) ? 1441923106 : -1773137585) {
                                                               case -1773137585:
                                                                  break;
                                                               case 1441923106:
                                                                  String var11 = _str_c8e278(10, 2041893282);
                                                                  Object[] var10001 = new Object[-221922951 + 221922954];
                                                                  var10001[(90284456 ^ -90284456) + ((90284456 & -90284456) << 1)] = var10.getRed();
                                                                  var10001[(27414269 ^ -27414268) + ((27414269 & -27414268) << 1)] = var10.getGreen();
                                                                  var10001[-263798369 + 263798371] = var10.getBlue();
                                                                  yield String.format(var11, var10001);
                                                                  switch (-358722270) {
                                                                     case -358722270:
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         }
                                                         case 1933665517 -> "";
                                                         default -> throw null;
                                                      };
                                                   case -1685289290:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 128882160:
                                                return "";
                                             default:
                                                throw null;
                                          }
                                       case 1719208433:
                                          return "";
                                       default:
                                          throw null;
                                    }
                                 case -677795260:
                                    return "";
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 675658968:
                  String[] var3 = var2.split(_str_c8e278(1, -911296580));
                  int var4 = Integer.parseInt(var3[-1497110554 ^ -1497110553]);
                  TopEntry var5 = (TopEntry)_jvm_bridge_22(_jvm_bridge_21())
                     .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_23(var4))
                     .toCompletableFuture()
                     .join();
                  switch (var5 == null ? -1254031370 : -703466751) {
                     case -1254031370:
                        return "";
                     case -703466751:
                        String var6 = _jvm_bridge_24(var5);
                        return _jvm_bridge_27(_jvm_bridge_26(_jvm_bridge_25()), var4)
                           .replace(_str_c8e278(2, 1811417775), String.valueOf(_jvm_bridge_28(var5)))
                           .replace(_str_c8e278(3, -1925222443), _jvm_bridge_29(var5))
                           .replace(_str_c8e278(4, 793072246), var6)
                           .replace(_str_c8e278(5, 1082983911), String.valueOf(_jvm_bridge_30(var5)));
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 701189280:
            throw null;
         default:
            throw null;
      }
   }

   private static TopEntry _native_api_18(int var0, ClansDao var1) {
      switch ((9915 * 9916 & 1) != 0 ? -491394883 : 696354628) {
         case -491394883:
            throw null;
         case 696354628:
            return var1.getTop(var0);
         default:
            throw null;
      }
   }

   private static ExtensionCallback _jvm_bridge_19(int var0) {
      return var1 -> _native_api_18(var0, var1);
   }

   private static void _native_clinit_20() {
      _c_da25cc = new String[17];
      _b_5cc876 = new byte[17][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_d5757();
   }

   private static ClansPlugin _jvm_bridge_21() {
      return ClansPlugin.getInstance();
   }

   private static JdbiExecutor _jvm_bridge_22(ClansPlugin var0) {
      return var0.executor();
   }

   private static ExtensionCallback _jvm_bridge_23(int var0) {
      return _lambda_bridge_6(var0);
   }

   private static String _jvm_bridge_24(TopEntry var0) {
      return var0.ownerId();
   }

   private static ClansPlugin _jvm_bridge_25() {
      return ClansPlugin.getInstance();
   }

   private static LangConfig _jvm_bridge_26(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_27(LangConfig var0, int var1) {
      return var0.getTopLineForExpansion(var1);
   }

   private static int _jvm_bridge_28(TopEntry var0) {
      return var0.top();
   }

   private static String _jvm_bridge_29(TopEntry var0) {
      return var0.clanName();
   }

   private static int _jvm_bridge_30(TopEntry var0) {
      return var0.exp();
   }

   private static ClansPlugin _jvm_bridge_31() {
      return ClansPlugin.getInstance();
   }

   private static ClanPlayerManager _jvm_bridge_32(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static ClansPlugin _jvm_bridge_33() {
      return ClansPlugin.getInstance();
   }

   private static ClanPlayerManager _jvm_bridge_34(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static ClansPlugin _jvm_bridge_35() {
      return ClansPlugin.getInstance();
   }

   private static LangConfig _jvm_bridge_36(ClansPlugin var0) {
      return var0.lang();
   }

   private static String _jvm_bridge_37(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static ClansPlugin _jvm_bridge_38() {
      return ClansPlugin.getInstance();
   }

   private static ClanPlayerManager _jvm_bridge_39(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static ClansPlugin _jvm_bridge_40() {
      return ClansPlugin.getInstance();
   }

   private static ClansConfig _jvm_bridge_41(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static Color _jvm_bridge_42(ClansConfig var0) {
      return var0.getDefaultGlowColor();
   }
}
