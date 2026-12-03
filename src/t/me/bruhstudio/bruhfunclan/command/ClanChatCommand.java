package t.me.bruhstudio.bruhfunclan.command;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.arial.api.clan.ClanPermission;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.LangConfig;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanChatCommand implements CommandExecutor {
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
   private LangConfig lang;
   private ClanPlayerManager playerManager;
   private static String[] _c_c83d0b;
   private static byte[][] _b_851709;

   public ClanChatCommand(JavaPlugin var1, LangConfig var2, ClansConfig var3, ClanPlayerManager var4) {
      this.lang = var2;
      this.playerManager = var4;
      if (var3.isClanChatEnabled()) {
         var1.getCommand(
               new String(
                  new char[]{
                     (char)('쿢' ^ '쾁'),
                     (char)('葐' ^ '萼'),
                     (char)(29171 ^ 29074),
                     (char)('ꥍ' ^ 'ꤣ'),
                     (char)('鱏' ^ '鱢'),
                     (char)(24918 ^ 24885),
                     (char)(24322 ^ 24426),
                     (char)('ꈊ' ^ 'ꉫ'),
                     (char)('쓨' ^ '쒜')
                  }
               )
            )
            .setExecutor(this);
      }

      var1.getCommand(
            new String(
               new char[]{
                  (char)('\uef70' ^ '\uef13'),
                  (char)(29620 ^ 29656),
                  (char)('ꋋ' ^ 'ꊪ'),
                  (char)(11135 ^ 11025),
                  (char)('싥' ^ '싈'),
                  (char)(10075 ^ 10040),
                  (char)('蕺' ^ '蔒'),
                  (char)(28983 ^ 29014),
                  (char)(26475 ^ 26399)
               }
            )
         )
         .setTabCompleter(new ClanChatCommand.ClanChatTabCompleter());
   }

   public void reload(JavaPlugin var1, LangConfig var2, ClansConfig var3, ClanPlayerManager var4) {
      this._native_api_10(var1, var2, var3, var4);
   }

   public boolean onCommand(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
      return this._native_api_11(var1, var2, var3, var4);
   }

   private String extract(String[] var1, int var2) {
      return this._native_api_12(var1, var2);
   }

   private static void _sec_2fbbaf() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_ae24a2(int var0, int var1) {
      String var2 = _c_c83d0b[var0];
      switch (var2 != null ? -261316286 : -991983091) {
         case -991983091:
            byte[] var3 = _b_851709[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               22, -10, -15, 5, -22, -59, 79, 2, 6, 64, -109, -54, 31, 93, -37, -4, -51, -106, 70, -122, 66, -117, -22, 26, 81, 58, -4, 42, -124, 82, -88, -20
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 216188767 : -1013756236) {
                  case -1013756236:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_c83d0b[var0] = var7;
                     return var7;
                  case 216188767:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1562846521) {
                        case -1562846521:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -261316286:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_851709[0] = new byte[]{127, 91, 0, 53, -127, 105, -73, 113, 111, -18, 110, -7, 56, -4, 47, -64, -77, 122, -78, -66, 36, 57};
      _b_851709[1] = new byte[]{
         -124, 60, 48, -85, 122, 14, -121, -17, -108, -119, 94, 103, -61, -101, 31, 94, 72, 29, -99, 44, -57, 70, 41, -84, -44, -78, 51, -123, 20, -103
      };
      _b_851709[2] = new byte[]{-83, 100, 110, 9, 83, 86, -39, 77, -67, -47, 0, -59, -22, -61, 65, -4, 97, 69, -60, -126, -24, 27, 53, 30, -5, -75, 97, 57};
      _b_851709[3] = new byte[]{
         17, 13, -85, -20, -96, 34, 6, -32, 4, -66, -48, 99, 31, -81, -122, 26, -36, 109, 9, 44, 73, 107, -65, -8, 71, -128, -79, -52, -116, -80, -10
      };
      _b_851709[4] = new byte[]{-63, 90, -47, 78, 112, 117, 124, 66, -44, -23, -86, -63, -49, -8, -4, -72, 12, 58, 115, -114, -128, 42, -57, 74, -128};
      _b_851709[5] = new byte[]{125, 81, 22, 34, -125, 99, -95, 102, 109, -28, 120, -18, 58, -10, 57, -41, -79, 112, -86, -93, 56, 46, 1, 36};
      _b_851709[6] = new byte[]{90, -67, 82, -120, -27, -105, -26, -49};
      _b_851709[7] = new byte[]{-32, 127, -123, 106, 64, 89, 37, 41};
      _b_851709[8] = new byte[]{-16, 17, -77, -38, 90, 46, 15, -53, -32};
      _b_851709[9] = new byte[]{-62, -111, -26, -78, 125, -73, 83, -71, -99, 124, -119, 124, -111, 43};
      _b_851709[10] = new byte[]{-46, -23, 51, 31, 54, -34, -39, 24, -62, 74, 64, -34, -57, 74, 25, -10, 71, -114, -111, -100, -124, -128, 46, 12};
      _b_851709[11] = new byte[]{-47, -97, 124, -31, 110, -66, -44, -28, -100};
      _b_851709[12] = new byte[]{-21, 54, -112, 87, 88, 8, 45};
      _b_851709[13] = new byte[]{-65, 50, -33, 49, 87};
      _b_851709[14] = new byte[]{60, 61, 17, -105, -64, 15};
   }

   private void _native_api_10(JavaPlugin var1, LangConfig var2, ClansConfig var3, ClanPlayerManager var4) {
      switch ((4330 * 4331 & 1) != 0 ? -2021986451 : -1598743490) {
         case -2021986451:
            throw null;
         case -1598743490:
            this.lang = var2;
            this.playerManager = var4;
            var1.getCommand(
                  new String(
                     new char[]{
                        (char)('쏾' ^ '쎝'),
                        (char)(26621 ^ 26513),
                        (char)('뢔' ^ '룵'),
                        (char)('黊' ^ '麤'),
                        (char)(28170 ^ 28199),
                        (char)('꺽' ^ '껞'),
                        (char)(30013 ^ 30037),
                        (char)(6867 ^ 6834),
                        (char)(27147 ^ 27263)
                     }
                  )
               )
               .setExecutor(null);
            var1.getCommand(
                  new String(
                     new char[]{
                        (char)(16781 ^ 16878),
                        (char)('\ue440' ^ '\ue42c'),
                        (char)(16952 ^ 16985),
                        (char)(12845 ^ 12867),
                        (char)(5660 ^ 5681),
                        (char)('ꓢ' ^ 'ꒁ'),
                        (char)('鴊' ^ '鵢'),
                        (char)('싏' ^ '슮'),
                        (char)(29727 ^ 29803)
                     }
                  )
               )
               .setTabCompleter(null);
            switch (_jvm_bridge_14(var3) ? 1606216834 : -1215184778) {
               case 1606216834:
                  var1.getCommand(
                        new String(
                           new char[]{
                              (char)('道' ^ '逰'),
                              (char)('量' ^ '醣'),
                              (char)('鈸' ^ '鉙'),
                              (char)('쎁' ^ '쏯'),
                              (char)('앏' ^ '앢'),
                              (char)(4683 ^ 4648),
                              (char)('\ue2aa' ^ '\ue2c2'),
                              (char)('蛼' ^ '蚝'),
                              (char)('\ud82b' ^ '\ud85f')
                           }
                        )
                     )
                     .setExecutor(this);
               case -1215184778:
                  var1.getCommand(
                        new String(
                           new char[]{
                              (char)(13269 ^ 13238),
                              (char)(20627 ^ 20735),
                              (char)(19657 ^ 19624),
                              (char)('龢' ^ '鿌'),
                              (char)('骊' ^ '骧'),
                              (char)('\ue49e' ^ '\ue4fd'),
                              (char)(32276 ^ 32380),
                              (char)('釥' ^ '醄'),
                              (char)(9801 ^ 9789)
                           }
                        )
                     )
                     .setTabCompleter(new ClanChatCommand.ClanChatTabCompleter());
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_11(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((5730 * 5731 & 1) != 0 ? 1833108169 : 1869891162) {
         case 1833108169:
            throw null;
         case 1869891162:
            switch (var1 instanceof Player ? 310968014 : -916445543) {
               case -916445543:
                  return (((134608091 ^ -134608090) + ((134608091 & -134608090) << 1)) != 0);
               case 310968014:
                  Player var5 = (Player)var1;
                  switch (152251336) {
                     case 152251336:
                        ClanPlayer var6 = this.playerManager.getPlayer(var5);
                        switch (var6 == null ? -836358935 : -670128645) {
                           case -836358935:
                              return (((67675879 ^ -67675878) + ((67675879 & -67675878) << 1)) != 0);
                           case -670128645:
                              switch (var4.length == 0 ? 963916206 : 1956409031) {
                                 case 963916206:
                                    _jvm_bridge_16(var1, _jvm_bridge_15(this.lang, _str_ae24a2(0, 1570554378)));
                                    return ((-203201147 + 203201148) != 0);
                                 case 1956409031:
                                    switch (!var6.hasClan() ? -720828592 : 1211849848) {
                                       case -720828592:
                                          _jvm_bridge_18(var5, _jvm_bridge_17(this.lang, _str_ae24a2(1, -1012095503)));
                                          return (((151131870 ^ -151131869) + ((151131870 & -151131869) << 1)) != 0);
                                       case 1211849848:
                                          switch (!var6.hasPermission(ClanPermission.CLAN_CHAT_MESSAGE) ? 1331136601 : -823351335) {
                                             case -823351335:
                                                String var8 = _jvm_bridge_23(this.lang, _str_ae24a2(5, 1250609160))
                                                   .replace(_str_ae24a2(6, -388940951), switch (var6.getPrefix() != null ? 1485743763 : -451089589) {
                                                      case -451089589 -> {
                                                         switch (var6.isClanOwner() ? 459700216 : -908106080) {
                                                            case -908106080:
                                                               yield _jvm_bridge_22(this.lang, _str_ae24a2(4, 625066164));
                                                            case 459700216:
                                                               yield _jvm_bridge_21(this.lang, _str_ae24a2(3, -2026137756));
                                                               switch (701361940) {
                                                                  case 701361940:
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      case 1485743763 -> {
                                                         yield var6.getPrefix();
                                                         switch (-1918370268) {
                                                            case -1918370268:
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      default -> throw null;
                                                   })
                                                   .replace(_str_ae24a2(7, 236517843), var6.getName())
                                                   .replace(_str_ae24a2(8, -1406694717), _jvm_bridge_24(this, var4, -98437337 + 98437337));
                                                Iterator var9 = var6.getClan().getOnlineMembers().iterator();

                                                while (true) {
                                                   switch (var9.hasNext() ? 1220314019 : 28748573) {
                                                      case 28748573:
                                                         return (((92031825 ^ -92031824) + ((92031825 & -92031824) << 1)) != 0);
                                                      case 1220314019:
                                                         Player var10 = (Player)var9.next();
                                                         ClanPlayer var11 = this.playerManager.getPlayer(var10);
                                                         switch (var11.hasPermission(ClanPermission.CLAN_CHAT_VIEW) ? 2031278397 : -176104611) {
                                                            case -176104611:
                                                               break;
                                                            case 2031278397:
                                                               _jvm_bridge_25(var10, var8);
                                                               break;
                                                            default:
                                                               throw null;
                                                         }

                                                         switch (436768278) {
                                                            case 436768278:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                             case 1331136601:
                                                _jvm_bridge_20(var5, _jvm_bridge_19(this.lang, _str_ae24a2(2, 1643314648)));
                                                return (((44469294 ^ -44469293) + ((44469294 & -44469293) << 1)) != 0);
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

   private String _native_api_12(String[] var1, int var2) {
      switch ((1353 * 1354 & 1) != 0 ? 1256151459 : 111998489) {
         case 111998489:
            switch (var1 != null ? -2046464192 : -1509721960) {
               case -2046464192:
                  switch (var2 >= 0 ? 261000814 : -537751133) {
                     case -537751133:
                        break;
                     case 261000814:
                        switch (var2 < var1.length ? 1287165196 : 1740265034) {
                           case 1287165196:
                              String[] var3 = Arrays.copyOfRange(var1, var2, var1.length);
                              String var4 = "";
                              String[] var5 = var3;
                              int var6 = var3.length;
                              int var7 = (232570379 ^ -232570379) + ((232570379 & -232570379) << 1);

                              while (true) {
                                 switch (var7 < var6 ? 1545525465 : 617786945) {
                                    case 617786945:
                                       return var4;
                                    case 1545525465:
                                       String var8 = var5[var7];
                                       var4 = var4 + var8 + new String(new char[]{(char)('뎝' ^ '뎽')});
                                       var7++;
                                       switch (-2003982002) {
                                          case -2003982002:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                           case 1740265034:
                              return null;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1509721960:
                  return null;
               default:
                  throw null;
            }
         case 1256151459:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_13() {
      _c_c83d0b = new String[15];
      _b_851709 = new byte[15][];
      _str_chunk_0();
      _sec_2fbbaf();
   }

   private static boolean _jvm_bridge_14(ClansConfig var0) {
      return var0.isClanChatEnabled();
   }

   private static String _jvm_bridge_15(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_16(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_17(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_18(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_19(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static void _jvm_bridge_20(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static String _jvm_bridge_21(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_22(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_23(LangConfig var0, String var1) {
      return var0.getString(var1);
   }

   private static String _jvm_bridge_24(ClanChatCommand var0, String[] var1, int var2) {
      return var0.extract(var1, var2);
   }

   private static void _jvm_bridge_25(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static class ClanChatTabCompleter implements TabCompleter {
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
      private static String[] _c_2c9c9a;
      private static byte[][] _b_a42ac1;

      @Nullable
      public List<String> onTabComplete(@NotNull CommandSender var1, @NotNull Command var2, @NotNull String var3, @NotNull String[] var4) {
         return this._native_api_6(var1, var2, var3, var4);
      }

      private static void _sec_fdb02b() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_405129(int var0, int var1) {
         String var2 = _c_2c9c9a[var0];
         switch (var2 != null ? -388823334 : 672085100) {
            case -388823334:
               return var2;
            case 672085100:
               byte[] var3 = _b_a42ac1[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -101,
                  110,
                  12,
                  38,
                  12,
                  -126,
                  -4,
                  94,
                  88,
                  -53,
                  89,
                  -65,
                  -93,
                  -103,
                  -127,
                  -48,
                  -43,
                  -50,
                  103,
                  -2,
                  71,
                  26,
                  116,
                  -1,
                  -8,
                  -106,
                  60,
                  -75,
                  -93,
                  15,
                  22,
                  -51
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1845110399 : -336912455) {
                     case -1845110399:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-636780117) {
                           case -636780117:
                              continue;
                           default:
                              throw null;
                        }
                     case -336912455:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2c9c9a[var0] = var7;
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
         _b_a42ac1[0] = new byte[]{77, 37, -18, 16, -103, -36, 21, 100, -63, -37, -74, -120, 47, -61};
         _b_a42ac1[1] = new byte[]{59, -118, -52, -126, -76, 98, 104, -6, -8, 58, -120, 21, 31, 117, 65, 100, 59, 45, -78, 90, -27, -22, -78, 87};
         _b_a42ac1[2] = new byte[]{93, -41, -108, 60, -119, 41, 114, 70, -61};
         _b_a42ac1[3] = new byte[]{-78, -123, 75, -54, 106, 100, -72};
         _b_a42ac1[4] = new byte[]{-126, -94, 54, 108, 1};
         _b_a42ac1[5] = new byte[]{27, 63, -22, 10, -116, -46};
      }

      private List<String> _native_api_6(CommandSender var1, Command var2, String var3, String[] var4) {
         switch ((3075 * 3076 & 1) != 0 ? 1582827046 : -691656227) {
            case -691656227:
               return Collections.emptyList();
            case 1582827046:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_2c9c9a = new String[6];
         _b_a42ac1 = new byte[6][];
         _str_chunk_0();
         _sec_fdb02b();
      }
   }
}
