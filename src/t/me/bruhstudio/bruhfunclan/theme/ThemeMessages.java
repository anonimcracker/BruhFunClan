package t.me.bruhstudio.bruhfunclan.theme;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.arial.api.clan.Clan;
import me.arial.util.MiniMessageFactory;
import me.clip.placeholderapi.PlaceholderAPI;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class ThemeMessages {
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
   private static final MiniMessage MINI = new MiniMessageFactory().create();
   private static final Pattern HEX = Pattern.compile(_str_8af1bd(15, 1956991334));
   private static final String[] COLORS = new String[]{
      _str_8af1bd(16, -762088854),
      _str_8af1bd(17, -1337308281),
      _str_8af1bd(18, 771995051),
      _str_8af1bd(19, -1879357995),
      _str_8af1bd(20, 1840322631),
      _str_8af1bd(21, -882207042),
      _str_8af1bd(22, -1457419304),
      _str_8af1bd(23, 119521205),
      _str_8af1bd(24, -455668386),
      _str_8af1bd(25, 1116755952),
      _str_8af1bd(26, 541566498),
      _str_8af1bd(27, -1640130236),
      _str_8af1bd(28, 2146778365),
      _str_8af1bd(29, -575802287),
      _str_8af1bd(30, -1150929774),
      _str_8af1bd(31, 424894365)
   };
   private static String[] _c_ddb6c1 = new String[38];
   private static byte[][] _b_5eacb = new byte[38][];

   public static Component render(CommandSender var0, String var1) {
      return _native_api_18(var0, var1);
   }

   public static void send(CommandSender var0, String var1) {
      _native_api_19(var0, var1);
   }

   public static Component renderComponent(Player var0, Component var1) {
      return _native_api_20(var0, var1);
   }

   public static void send(CommandSender var0, String[] var1) {
      _native_api_21(var0, var1);
   }

   public static void send(CommandSender var0, Component var1) {
      _native_api_22(var0, var1);
   }

   public static void send(CommandSender var0, UUID var1, String var2) {
      _native_api_23(var0, var1, var2);
   }

   public static void send(CommandSender var0, UUID var1, String[] var2) {
      _native_api_24(var0, var1, var2);
   }

   public static void send(Clan var0, String var1) {
      _native_api_25(var0, var1);
   }

   public static void send(Clan var0, Collection<String> var1) {
      _native_api_26(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_ff81ea();
   }

   private static void _sec_ff81ea() {
   }

   private static Pattern _f_1de81f() {
      return HEX;
   }

   private static String[] _f_2b3914() {
      return COLORS;
   }

   private static MiniMessage _f_a8960e() {
      return MINI;
   }

   private static MiniMessage _f_2c54e5() {
      return MINI;
   }

   private static MiniMessage _f_892bdc() {
      return MINI;
   }

   private static MiniMessage _f_90a576() {
      return MINI;
   }

   private static String _str_8af1bd(int var0, int var1) {
      String var2 = _c_ddb6c1[var0];
      switch (var2 != null ? -921570678 : -468723611) {
         case -921570678:
            return var2;
         case -468723611:
            byte[] var3 = _b_5eacb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               70, -30, -82, -29, 38, -55, 60, -86, 97, -53, 1, -104, 8, -54, -9, -44, -95, -77, 77, 7, -122, -93, -42, 23, 112, 35, 58, 0, -50, 20, -6, -57
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -781638848 : -49772299) {
                  case -781638848:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1559391078) {
                        case 1559391078:
                           continue;
                        default:
                           throw null;
                     }
                  case -49772299:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ddb6c1[var0] = var7;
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
      _b_5eacb[0] = new byte[]{125};
      _b_5eacb[1] = new byte[]{80, -87};
      _b_5eacb[2] = new byte[]{-128};
      _b_5eacb[3] = new byte[]{44, 115, -124, 33, 66, 68, 87, 26, 19, 72, 123, 18, 103, 2, -23, 68, -43, 96, 39};
      _b_5eacb[4] = new byte[]{18, -37, -77, -101, 112};
      _b_5eacb[5] = new byte[]{64, -63, 54, -20, 46, -3, -106, -68, 98, -18, -111, -109, 64, -67, 43, -99, -3, -14, -107};
      _b_5eacb[6] = new byte[]{27, -119, 54, 84, 127, -90, -96, 25, 52, -88, -54, 126, 6, -12, 56, 54};
      _b_5eacb[7] = new byte[]{-115, 109, -83, -25, -92, 90, 62, -87, -30, 78, 4, -60};
      _b_5eacb[8] = new byte[]{-47, 75, -98, 79, -23, 60};
      _b_5eacb[9] = new byte[]{-35, 11, -52, 47, -24, 56, 79, 96, -82, 35, 120, 83, -56, 56, -33};
      _b_5eacb[10] = new byte[]{18, 57, 16, -104, 43, 21, -128, -36, 103, 0, -75, -71};
      _b_5eacb[11] = new byte[]{-17, 94, 93, 127, -33, 117, -40, 105};
      _b_5eacb[12] = new byte[]{-104, 96, -73, -53, -95, 77, 126};
      _b_5eacb[13] = new byte[]{-73, 11, -5, -71, -30, 36, 103, -1, -92, 43, 71, -32, -7, 6};
      _b_5eacb[14] = new byte[]{
         -39,
         -34,
         50,
         0,
         -12,
         -15,
         -89,
         82,
         -88,
         -16,
         -101,
         122,
         -37,
         -6,
         126,
         49,
         68,
         -103,
         -53,
         -12,
         81,
         -104,
         103,
         -38,
         -85,
         80,
         -82,
         -55,
         41,
         97,
         75,
         62,
         -114,
         -29,
         104,
         46,
         -84,
         -70,
         -21,
         93,
         -10,
         -13,
         -82,
         35,
         -12,
         -55,
         98,
         116,
         102,
         -60,
         -122
      };
   }

   private static void _str_chunk_1() {
      _b_5eacb[15] = new byte[]{8, -116, 98, -66, 102, -32, -79, -31, 61, -68, -1, -36, 67, -94, 51, -115, -95, -65, -63, 8, -42, -113};
      _b_5eacb[16] = new byte[]{28, -96, 13, 1, 124, -117};
      _b_5eacb[17] = new byte[]{-15, -103, -44, 99, -64, -29};
      _b_5eacb[18] = new byte[]{-35, 103, -52, -84, -67, 76};
      _b_5eacb[19] = new byte[]{-93, -105, 52, 13, -110, -19};
      _b_5eacb[20] = new byte[]{96, -101, 47, -66, 81, -31};
      _b_5eacb[21] = new byte[]{-103, 21, -12, 24, -7, 62};
      _b_5eacb[22] = new byte[]{-8, 15, -18, 43, -50, 114};
      _b_5eacb[23] = new byte[]{-110, 60, -48, -123, -14, 23};
      _b_5eacb[24] = new byte[]{45, -38, 76, 50, 77, -15};
      _b_5eacb[25] = new byte[]{-125, -128, 11, -108, -80, -8};
      _b_5eacb[26] = new byte[]{81, 113, -113, -91, 49, 90};
      _b_5eacb[27] = new byte[]{55, 78, -11, 27, 4, 54};
      _b_5eacb[28] = new byte[]{-35, -72, 110, -87, -18, -64};
      _b_5eacb[29] = new byte[]{113, 112, 54, 11, 17, 91};
   }

   private static void _str_chunk_2() {
      _b_5eacb[30] = new byte[]{-78, -80, -82, 62, -127, -56};
      _b_5eacb[31] = new byte[]{-67, -37, -101, -100, -35, -16};
      _b_5eacb[32] = new byte[]{-99, 77, -61, 113, -66, 115, 90, 52, -11, 63, 97, 11, -119, 116};
      _b_5eacb[33] = new byte[]{43, -106, 30, -34, 83, -71, -40, -105, 12, -86, -96, -85, 121, -74, 71, -7, -126, -64, -24, 58, -23, -61, 96, 38};
      _b_5eacb[34] = new byte[]{-101, 66, 103, -92, -72, 123, -29, -17, -31};
      _b_5eacb[35] = new byte[]{21, 58, -69, 22, 58, 28, 42};
      _b_5eacb[36] = new byte[]{-87, 45, -27, -116, -35};
      _b_5eacb[37] = new byte[]{15, -104, 56, 100, 111, -78};
   }

   private static Component _native_api_18(CommandSender var0, String var1) {
      switch ((883 * 884 & 1) != 0 ? -588950457 : 626299505) {
         case -588950457:
            throw null;
         case 626299505:
            switch (var1 == null ? 1159070096 : -1747527203) {
               case -1747527203:
                  String var2 = var1.replace((char)((158348575 ^ -158348408) + ((158348575 & -158348408) << 1)), (char)(1637600710 ^ 1637600736));
                  Matcher var3 = _jvm_bridge_28().matcher(var2);
                  StringBuffer var4 = new StringBuffer();

                  while (true) {
                     switch (var3.find() ? -1690768761 : 505028680) {
                        case -1690768761:
                           String var16 = var3.group().replace(_str_8af1bd(0, 837123101), "").substring(-287049989 ^ -287049990);
                           var3.appendReplacement(var4, Matcher.quoteReplacement(_str_8af1bd(1, -1345165270) + var16 + _str_8af1bd(2, 227292920)));
                           switch (-183470322) {
                              case -183470322:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 505028680:
                           var3.appendTail(var4);
                           var2 = var4.toString();
                           var2 = var2.replaceAll(_str_8af1bd(3, -347886014), _str_8af1bd(4, 1228479080));
                           Matcher var5 = Pattern.compile(_str_8af1bd(5, 653335598)).matcher(var2);
                           var4 = new StringBuffer();

                           while (true) {
                              switch (var5.find() ? 646178211 : -198572838) {
                                 case -198572838:
                                    var5.appendTail(var4);
                                    var2 = var4.toString();

                                    return _jvm_bridge_31().deserialize(switch (var0 instanceof Player ? -1788380191 : 1970692396) {
                                       case -1788380191 -> {
                                          Player var17 = (Player)var0;
                                          switch (Bukkit.getPluginManager().isPluginEnabled(_str_8af1bd(13, 959743393)) ? 327441158 : -1532515729) {
                                             case -1532515729:
                                                break;
                                             case 327441158:
                                                yield _jvm_bridge_30(var17, var2);
                                                switch (-984145363) {
                                                   case -984145363:
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 1970692396 -> var2.replaceAll(_str_8af1bd(14, -1762763078), _str_8af1bd(4, 1228479080));
                                       default -> throw null;
                                    });
                                 case 646178211:
                                    char var6 = Character.toLowerCase(
                                       var5.group(-168548651 + 168548652).charAt((133729418 ^ -133729418) + ((133729418 & -133729418) << 1))
                                    );
                                    int var7 = _str_8af1bd(6, -2069210515).indexOf(var6);

                                    String var8_1 = switch (var7 >= 0 ? 69636706 : -1861272614) {
                                       case -1861272614 -> {
                                          switch (var6) {
                                             case 'k':
                                                yield _str_8af1bd(7, 1650581751);
                                                switch (1245133024) {
                                                   case 1245133024:
                                                   default:
                                                      throw null;
                                                }
                                             case 'l':
                                                yield _str_8af1bd(8, -1067463765);
                                                switch (1033979529) {
                                                   case 1033979529:
                                                   default:
                                                      throw null;
                                                }
                                             case 'm':
                                                yield _str_8af1bd(9, -1105814873);
                                                switch (-1363758667) {
                                                   case -1363758667:
                                                   default:
                                                      throw null;
                                                }
                                             case 'n':
                                                yield _str_8af1bd(10, 533769832);
                                                switch (1338967160) {
                                                   case 1338967160:
                                                   default:
                                                      throw null;
                                                }
                                             case 'o':
                                                yield _str_8af1bd(11, -41429611);
                                                switch (-1121985040) {
                                                   case -1121985040:
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                yield _str_8af1bd(12, 1534914786);
                                          }
                                       }
                                       case 69636706 -> {
                                          String var10 = _jvm_bridge_29()[var7];
                                          yield _str_8af1bd(1, -1345165270) + var10 + _str_8af1bd(2, 227292920);
                                          switch (-1446128648) {
                                             case -1446128648:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };

                                    var5.appendReplacement(var4, Matcher.quoteReplacement((String)var8));
                                    switch (237773820) {
                                       case 237773820:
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
               case 1159070096:
                  return _jvm_bridge_27();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_19(CommandSender var0, String var1) {
      switch ((3473 * 3474 & 1) != 0 ? 1875788564 : -822434437) {
         case -822434437:
            var0.sendMessage(_jvm_bridge_32(var0, var1));
            return;
         case 1875788564:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_20(Player var0, Component var1) {
      switch ((6645 * 6646 & 1) != 0 ? 504021401 : 406259362) {
         case 406259362:
            String var2 = (String)_jvm_bridge_33().serialize(var1);

            return _jvm_bridge_35()
               .deserialize(
                  switch (Bukkit.getPluginManager()
                        .isPluginEnabled(
                           new String(
                              new char[]{
                                 (char)(26866 ^ 26786),
                                 (char)(8869 ^ 8905),
                                 (char)('팭' ^ '퍌'),
                                 (char)('낣' ^ '냀'),
                                 (char)('触' ^ '覃'),
                                 (char)(17066 ^ 17090),
                                 (char)(9475 ^ 9580),
                                 (char)(25540 ^ 25512),
                                 (char)('\uef0f' ^ '\uef6b'),
                                 (char)('镴' ^ '锑'),
                                 (char)(24638 ^ 24652),
                                 (char)(26070 ^ 26007),
                                 (char)('靷' ^ '霧'),
                                 (char)(21874 ^ 21819)
                              }
                           )
                        )
                     ? 63538499
                     : -1821541348) {
                     case -1821541348 -> var2.replaceAll(
                     _str_8af1bd(14, -1762763078),
                     new String(new char[]{(char)(18001 ^ 18029), (char)(15496 ^ 15531), (char)('닥' ^ '닁'), (char)(28412 ^ 28365), (char)(20176 ^ 20206)})
                  );
                     case 63538499 -> {
                        yield _jvm_bridge_34(var0, var2);
                        switch (470937962) {
                           case 470937962:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }
               );
         case 504021401:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_21(CommandSender var0, String[] var1) {
      switch ((8778 * 8779 & 1) != 0 ? -357036079 : 2035157294) {
         case -357036079:
            throw null;
         case 2035157294:
            String[] var2 = var1;
            int var3 = var1.length;
            int var4 = -1578194087 ^ -1578194087;

            while (true) {
               switch (var4 < var3 ? -707470992 : 1461267780) {
                  case -707470992:
                     String var5 = var2[var4];
                     _jvm_bridge_36(var0, var5);
                     var4++;
                     switch (-1414226273) {
                        case -1414226273:
                           continue;
                        default:
                           throw null;
                     }
                  case 1461267780:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_api_22(CommandSender var0, Component var1) {
      switch ((2297 * 2298 & 1) != 0 ? -1542842749 : -715399522) {
         case -1542842749:
            throw null;
         case -715399522:
            _jvm_bridge_38(var0, (String)_jvm_bridge_37().serialize(var1));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_23(CommandSender var0, UUID var1, String var2) {
      switch ((3330 * 3331 & 1) != 0 ? -1523007003 : 214640631) {
         case -1523007003:
            throw null;
         case 214640631:
            _jvm_bridge_39(var0, var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_24(CommandSender var0, UUID var1, String[] var2) {
      switch ((172 * 173 & 1) != 0 ? 1995032458 : -1193683647) {
         case -1193683647:
            _jvm_bridge_40(var0, var2);
            return;
         case 1995032458:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_25(Clan var0, String var1) {
      switch ((2443 * 2444 & 1) != 0 ? 161629674 : -1353390912) {
         case -1353390912:
            var0.sendMessage(var1);
            return;
         case 161629674:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_26(Clan var0, Collection<String> var1) {
      switch ((2000 * 2001 & 1) != 0 ? -168287590 : -744094001) {
         case -744094001:
            var0.sendMessage(var1);
            return;
         case -168287590:
            throw null;
         default:
            throw null;
      }
   }

   private static TextComponent _jvm_bridge_27() {
      return Component.empty();
   }

   private static Pattern _jvm_bridge_28() {
      return _f_1de81f();
   }

   private static String[] _jvm_bridge_29() {
      return _f_2b3914();
   }

   private static String _jvm_bridge_30(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static MiniMessage _jvm_bridge_31() {
      return _f_a8960e();
   }

   private static Component _jvm_bridge_32(CommandSender var0, String var1) {
      return render(var0, var1);
   }

   private static MiniMessage _jvm_bridge_33() {
      return _f_2c54e5();
   }

   private static String _jvm_bridge_34(Player var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static MiniMessage _jvm_bridge_35() {
      return _f_892bdc();
   }

   private static void _jvm_bridge_36(CommandSender var0, String var1) {
      send(var0, var1);
   }

   private static MiniMessage _jvm_bridge_37() {
      return _f_90a576();
   }

   private static void _jvm_bridge_38(CommandSender var0, String var1) {
      send(var0, var1);
   }

   private static void _jvm_bridge_39(CommandSender var0, String var1) {
      send(var0, var1);
   }

   private static void _jvm_bridge_40(CommandSender var0, String[] var1) {
      send(var0, var1);
   }
}
