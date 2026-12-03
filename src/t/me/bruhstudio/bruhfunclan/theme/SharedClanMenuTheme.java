package t.me.bruhstudio.bruhfunclan.theme;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.event.EventManager;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerOpenWindow;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSetSlot;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerWindowItems;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import me.arial.api.menu.Menu;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;

public final class SharedClanMenuTheme implements Listener {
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
   private static SharedClanMenuTheme instance;
   private final Plugin plugin;
   private final Map<UUID, SharedClanMenuTheme.View> views = new ConcurrentHashMap<>();
   private final PacketListenerAbstract packets;
   private static String[] _c_c3fe75;
   private static byte[][] _b_84d3c7;

   private SharedClanMenuTheme(Plugin var1) {
      this.plugin = var1;
      this.packets = new PacketListenerAbstract(PacketListenerPriority.NORMAL) {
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
         private static String[] _c_881c4d;
         private static byte[][] _b_c2066e;

         public void onPacketSend(PacketSendEvent var1) {
            this._native_api_8(var1);
         }

         private static void _sec_8ddb09() {
         }

         static {
            _native_clinit_9();
         }

         private static String _str_f1510f(int var0, int var1) {
            String var2 = _c_881c4d[var0];
            switch (var2 != null ? -1004047068 : 174523053) {
               case -1004047068:
                  return var2;
               case 174523053:
                  byte[] var3 = _b_c2066e[var0];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     59,
                     27,
                     -102,
                     -108,
                     49,
                     -15,
                     18,
                     -24,
                     101,
                     121,
                     -103,
                     -7,
                     30,
                     -112,
                     -86,
                     -48,
                     -1,
                     -14,
                     -111,
                     -128,
                     -92,
                     -46,
                     5,
                     66,
                     -41,
                     12,
                     -117,
                     -24,
                     28,
                     122,
                     -15,
                     -18
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? 623793360 : 775900537) {
                        case 623793360:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (554654229) {
                              case 554654229:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 775900537:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_881c4d[var0] = var7;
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
            _b_c2066e[0] = new byte[]{-78, -125, -43, -23, -5, 124, 86, -103, -93, -70, -37, -123, -51, 25};
            _b_c2066e[1] = new byte[]{-83, 123, -50, 123, -65, -107, 18, 7, -13, 12, -36, 24, -108, -8, -2, 47, 39, -107, -48, 111, 48, -90, 87, -95};
            _b_c2066e[2] = new byte[]{-119, 67, -81, -59, -64, -69, 49, -69, -118};
            _b_c2066e[3] = new byte[]{-8, -69, 112, 51, -67, 92, -5};
            _b_c2066e[4] = new byte[]{14, 77, 15, -107, 16};
            _b_c2066e[5] = new byte[]{-38, 12, -48, -13, -48, -25};
         }

         private void _native_api_8(PacketSendEvent var1) {
            switch ((4511 * 4512 & 1) != 0 ? -1123969893 : 313914817) {
               case -1123969893:
                  throw null;
               case 313914817:
                  UUID var2 = _jvm_bridge_11(_jvm_bridge_10(var1));

                  SharedClanMenuTheme.View var3 = switch (var2 == null ? 192108851 : 257810656) {
                     case 192108851 -> {
                        yield null;
                        switch (1279240819) {
                           case 1279240819:
                           default:
                              throw null;
                        }
                     }
                     case 257810656 -> (SharedClanMenuTheme.View)SharedClanMenuTheme.this.views.get(var2);
                     default -> throw null;
                  };
                  switch (var3 != null ? -1336765939 : 1341755917) {
                     case -1336765939:
                        switch (_jvm_bridge_12(var1) == Server.OPEN_WINDOW ? -1508989014 : -2043509933) {
                           case -2043509933:
                              switch (var3.window >= 0 ? -900757109 : 1091139553) {
                                 case -900757109:
                                    switch (_jvm_bridge_14(var1) == Server.WINDOW_ITEMS ? 657306992 : 1203317292) {
                                       case 657306992:
                                          _jvm_bridge_15(SharedClanMenuTheme.this, var1, var3);
                                          switch (1420297846) {
                                             case 1420297846:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 1203317292:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 1091139553:
                                    switch (var3.window >= 0 ? 1685260169 : 2063884957) {
                                       case 1685260169:
                                          switch (_jvm_bridge_16(var1) == Server.SET_SLOT ? 158286316 : -1629992538) {
                                             case -1629992538:
                                                return;
                                             case 158286316:
                                                _jvm_bridge_17(SharedClanMenuTheme.this, var1, var3);
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case 2063884957:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -1508989014:
                              var3.window = _jvm_bridge_13(new WrapperPlayServerOpenWindow(var1));
                              switch (1338726810) {
                                 case 1338726810:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1341755917:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         }

         private static void _native_clinit_9() {
            _c_881c4d = new String[6];
            _b_c2066e = new byte[6][];
            _str_chunk_0();
            _sec_8ddb09();
         }

         private static User _jvm_bridge_10(PacketSendEvent var0) {
            return var0.getUser();
         }

         private static UUID _jvm_bridge_11(User var0) {
            return var0.getUUID();
         }

         private static PacketTypeCommon _jvm_bridge_12(PacketSendEvent var0) {
            return var0.getPacketType();
         }

         private static int _jvm_bridge_13(WrapperPlayServerOpenWindow var0) {
            return var0.getContainerId();
         }

         private static PacketTypeCommon _jvm_bridge_14(PacketSendEvent var0) {
            return var0.getPacketType();
         }

         private static void _jvm_bridge_15(SharedClanMenuTheme var0, PacketSendEvent var1, SharedClanMenuTheme.View var2) {
            var0.windowItems(var1, var2);
         }

         private static PacketTypeCommon _jvm_bridge_16(PacketSendEvent var0) {
            return var0.getPacketType();
         }

         private static void _jvm_bridge_17(SharedClanMenuTheme var0, PacketSendEvent var1, SharedClanMenuTheme.View var2) {
            var0.setSlot(var1, var2);
         }
      };
      PacketEvents.getAPI().getEventManager().registerListener(this.packets);
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   private void windowItems(PacketSendEvent var1, SharedClanMenuTheme.View var2) {
      this._native_api_32(var1, var2);
   }

   private void setSlot(PacketSendEvent var1, SharedClanMenuTheme.View var2) {
      this._native_api_33(var1, var2);
   }

   public static void install(Plugin var0) {
      _native_api_34(var0);
   }

   public static void opened(Menu var0, Player var1) {
      _native_api_35(var0, var1);
   }

   public static void closed(Player var0) {
      _native_api_36(var0);
   }

   public static void discard(Menu var0) {
      _native_api_37(var0);
   }

   public static void refresh(Menu var0) {
      _native_api_38(var0);
   }

   private void prepare(Menu var1, Player var2) {
      this._native_api_39(var1, var2);
   }

   @EventHandler
   public void quit(PlayerQuitEvent var1) {
      this._native_api_40(var1);
   }

   @EventHandler
   public void disable(PluginDisableEvent var1) {
      this._native_api_41(var1);
   }

   private static Predicate _lambda_bridge_13(Menu var0) {
      return _jvm_bridge_44(var0);
   }

   private static Runnable _lambda_bridge_14(Menu var0) {
      return _jvm_bridge_45(var0);
   }

   private static void _sec_39e1ab() {
   }

   static {
      _native_clinit_46();
   }

   private static SharedClanMenuTheme _f_14d4c6() {
      return instance;
   }

   private static SharedClanMenuTheme _f_52fa3() {
      return instance;
   }

   private static SharedClanMenuTheme _f_e12943() {
      return instance;
   }

   private static SharedClanMenuTheme _f_fd2ee4() {
      return instance;
   }

   private static SharedClanMenuTheme _f_c6c939() {
      return instance;
   }

   private static SharedClanMenuTheme _f_447d36() {
      return instance;
   }

   private static SharedClanMenuTheme _f_586202() {
      return instance;
   }

   private static SharedClanMenuTheme _f_740907() {
      return instance;
   }

   private static SharedClanMenuTheme _f_4fd088() {
      return instance;
   }

   private static SharedClanMenuTheme _f_348157() {
      return instance;
   }

   private static SharedClanMenuTheme _f_72ce4c() {
      return instance;
   }

   private static String _str_4b7e6a(int var0, int var1) {
      String var2 = _c_c3fe75[var0];
      switch (var2 != null ? -120954425 : -1873100006) {
         case -1873100006:
            byte[] var3 = _b_84d3c7[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               108,
               69,
               69,
               -64,
               -114,
               93,
               -44,
               -101,
               -73,
               -5,
               109,
               34,
               22,
               64,
               16,
               -58,
               -105,
               -77,
               -92,
               88,
               -39,
               -45,
               45,
               64,
               -110,
               107,
               86,
               55,
               -104,
               52,
               70,
               -69
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2074678453 : 320159569) {
                  case 320159569:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_c3fe75[var0] = var7;
                     return var7;
                  case 2074678453:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1626723775) {
                        case 1626723775:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -120954425:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_84d3c7[0] = new byte[]{
         47,
         116,
         64,
         -24,
         -5,
         96,
         -112,
         -84,
         -62,
         -52,
         124,
         88,
         114,
         113,
         17,
         -15,
         -30,
         -54,
         -83,
         119,
         -70,
         -2,
         105,
         120,
         -25,
         18,
         64,
         8,
         -26,
         9,
         71,
         -109,
         25,
         120,
         1,
         -11,
         -16,
         36,
         -60,
         -87,
         -62,
         -126,
         122,
         29,
         116,
         111,
         17,
         -18,
         -89,
         -98,
         -88,
         112,
         -84,
         -21,
         45
      };
      _b_84d3c7[1] = new byte[]{-54, 50, 118, 97, 107, 63, -20, 54, 94, -41, 83, -126, -22, 38};
      _b_84d3c7[2] = new byte[]{47, 77, 58, -49, -43, 81, -1, -108, -12, -26, 3, 35, 73, 64, 111, -39, -102, -68, -50, 87, -104, -49, 84, 67};
      _b_84d3c7[3] = new byte[]{-119, -114, -11, 53, 40, -124, 114, 108, 15};
      _b_84d3c7[4] = new byte[]{57, -54, -104, -121, -108, -33, 10};
      _b_84d3c7[5] = new byte[]{-13, 8, 84, -20, 5};
      _b_84d3c7[6] = new byte[]{-9, 121, 24, 71, 21, 96};
   }

   private void _native_api_32(PacketSendEvent var1, SharedClanMenuTheme.View var2) {
      switch ((7682 * 7683 & 1) != 0 ? 1877837483 : 544592426) {
         case 544592426:
            WrapperPlayServerWindowItems var3 = new WrapperPlayServerWindowItems(var1);
            switch (var2.window == _jvm_bridge_47(var3) ? -618108719 : -648564630) {
               case -648564630:
                  return;
               case -618108719:
                  List var4 = _jvm_bridge_48(var3);
                  ArrayList var5 = null;
                  Iterator var6 = var2.decorations.entrySet().iterator();

                  while (true) {
                     switch (var6.hasNext() ? -438356601 : 235267786) {
                        case -438356601:
                           Entry var7 = (Entry)var6.next();
                           int var8 = (Integer)var7.getKey();
                           SharedClanMenuTheme.Decoration var9 = (SharedClanMenuTheme.Decoration)var7.getValue();
                           switch (var8 < var4.size() ? -1054336237 : 969312877) {
                              case -1054336237:
                                 label57:
                                 switch (_jvm_bridge_49(var9, (ItemStack)var4.get(var8)) ? 426157828 : -1032662556) {
                                    case -1032662556:
                                       break;
                                    case 426157828:
                                       switch (var5 == null ? -1080382008 : 1208174040) {
                                          case -1080382008:
                                             var5 = new ArrayList(var4);
                                          case 1208174040:
                                             var5.set(var8, _jvm_bridge_51(_jvm_bridge_50(var9)));
                                             break label57;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 969312877:
                                 switch (-2067722679) {
                                    case -2067722679:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 235267786:
                           switch (var5 != null ? 1522997925 : 307863927) {
                              case 307863927:
                                 return;
                              case 1522997925:
                                 _jvm_bridge_52(var3, var5);
                                 _jvm_bridge_53(var1, (((73763774 ^ -73763773) + ((73763774 & -73763773) << 1)) != 0));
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
         case 1877837483:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_33(PacketSendEvent var1, SharedClanMenuTheme.View var2) {
      switch ((1976 * 1977 & 1) != 0 ? 369394701 : -2072187149) {
         case -2072187149:
            WrapperPlayServerSetSlot var3 = new WrapperPlayServerSetSlot(var1);
            switch (var2.window == _jvm_bridge_54(var3) ? 303846981 : -127624245) {
               case 303846981:
                  SharedClanMenuTheme.Decoration var4 = var2.decorations.get(_jvm_bridge_55(var3));
                  switch (var4 != null ? 929163432 : -430175841) {
                     case -430175841:
                        break;
                     case 929163432:
                        switch (_jvm_bridge_57(var4, _jvm_bridge_56(var3)) ? 1695858923 : -1127783547) {
                           case -1127783547:
                              return;
                           case 1695858923:
                              _jvm_bridge_60(var3, _jvm_bridge_59(_jvm_bridge_58(var4)));
                              _jvm_bridge_61(var1, ((-172435272 + 172435273) != 0));
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -127624245:
                  return;
               default:
                  throw null;
            }
         case 369394701:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_34(Plugin var0) {
      switch ((1984 * 1985 & 1) != 0 ? 669941684 : -604007331) {
         case -604007331:
            switch (_jvm_bridge_62() == null ? 1894007296 : 303378905) {
               case 1894007296:
                  instance = new SharedClanMenuTheme(var0);
               case 303378905:
                  return;
               default:
                  throw null;
            }
         case 669941684:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_35(Menu var0, Player var1) {
      switch ((5183 * 5184 & 1) != 0 ? 188056815 : 618006458) {
         case 188056815:
            throw null;
         case 618006458:
            switch (_jvm_bridge_63() != null ? -167054223 : 1442145686) {
               case -167054223:
                  switch (var0 != null ? -1635070637 : -468126781) {
                     case -1635070637:
                        switch (Boolean.TRUE
                              .equals(
                                 var0.getData(
                                    new String(
                                       new char[]{
                                          (char)(27489 ^ 27410),
                                          (char)(14722 ^ 14826),
                                          (char)(13654 ^ 13623),
                                          (char)(12850 ^ 12864),
                                          (char)(24771 ^ 24742),
                                          (char)(24098 ^ 24134),
                                          (char)(14197 ^ 14168),
                                          (char)('\ue9b5' ^ '\ue9c1'),
                                          (char)('\ue147' ^ '\ue12f'),
                                          (char)(26488 ^ 26397),
                                          (char)('ꎣ' ^ 'ꏎ'),
                                          (char)('춸' ^ '췝')
                                       }
                                    )
                                 )
                              )
                           ? -2106294933
                           : 933035454) {
                           case -2106294933:
                              _jvm_bridge_65(_jvm_bridge_64(), var0, var1);
                              switch (-520233301) {
                                 case -520233301:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 933035454:
                              break;
                           default:
                              throw null;
                        }
                     case -468126781:
                        _jvm_bridge_66().views.remove(var1.getUniqueId());
                        break;
                     default:
                        throw null;
                  }
               case 1442145686:
                  break;
               default:
                  throw null;
            }

            return;
         default:
            throw null;
      }
   }

   private static void _native_api_36(Player var0) {
      switch ((6043 * 6044 & 1) != 0 ? -1823280398 : 8085010) {
         case -1823280398:
            throw null;
         case 8085010:
            switch (_jvm_bridge_67() != null ? -1139510789 : -149375342) {
               case -1139510789:
                  _jvm_bridge_68().views.remove(var0.getUniqueId());
               case -149375342:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_37(Menu var0) {
      switch ((3544 * 3545 & 1) != 0 ? 365322981 : 1344989276) {
         case 365322981:
            throw null;
         case 1344989276:
            switch (_jvm_bridge_69() != null ? -1397158302 : -2015975388) {
               case -1397158302:
                  _jvm_bridge_70().views.entrySet().removeIf(_jvm_bridge_71(var0));
               case -2015975388:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_38(Menu var0) {
      switch ((1256 * 1257 & 1) != 0 ? 994751059 : 508248611) {
         case 508248611:
            switch (_jvm_bridge_72() != null ? -750402413 : -1862464613) {
               case -1862464613:
                  return;
               case -750402413:
                  switch (Boolean.TRUE
                        .equals(
                           var0.getData(
                              new String(
                                 new char[]{
                                    (char)('\ue254' ^ '\ue227'),
                                    (char)('놼' ^ '뇔'),
                                    (char)('ꑞ' ^ 'ꐿ'),
                                    (char)(18117 ^ 18103),
                                    (char)(8754 ^ 8791),
                                    (char)('肘' ^ '胼'),
                                    (char)('\ue9b7' ^ '\ue99a'),
                                    (char)('芁' ^ '苵'),
                                    (char)(13341 ^ 13429),
                                    (char)(20223 ^ 20122),
                                    (char)('\ue789' ^ '\ue7e4'),
                                    (char)('\ue3d1' ^ '\ue3b4')
                                 }
                              )
                           )
                        )
                     ? -1201220769
                     : 1457660632) {
                     case -1201220769:
                        switch (!Bukkit.isPrimaryThread() ? -773857290 : 1586904659) {
                           case -773857290:
                              Bukkit.getScheduler().runTask(_jvm_bridge_73().plugin, _jvm_bridge_74(var0));
                              switch (-420806038) {
                                 case -420806038:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1586904659:
                              Iterator var1 = var0.getInventory().getViewers().iterator();

                              while (true) {
                                 switch (var1.hasNext() ? 990093268 : -1925662135) {
                                    case -1925662135:
                                       return;
                                    case 990093268:
                                       HumanEntity var2 = (HumanEntity)var1.next();
                                       switch (var2 instanceof Player ? 411548203 : -479255223) {
                                          case 411548203:
                                             Player var3 = (Player)var2;
                                             _jvm_bridge_76(_jvm_bridge_75(), var0, var3);
                                          case -479255223:
                                             switch (217833284) {
                                                case 217833284:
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
                     case 1457660632:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 994751059:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_39(Menu var1, Player var2) {
      switch ((7382 * 7383 & 1) != 0 ? -1249436106 : 1480254532) {
         case -1249436106:
            throw null;
         case 1480254532:
            switch (!Bukkit.isPrimaryThread() ? 1469886566 : 2034107721) {
               case 1469886566:
                  throw new IllegalStateException(_str_4b7e6a(0, 1516525840));
               case 2034107721:
                  Set var3 = (Set)var1.getData(
                     new String(
                        new char[]{
                           (char)('\ue2ff' ^ '\ue290'),
                           (char)('띯' ^ '뜟'),
                           (char)(16990 ^ 16955),
                           (char)(21033 ^ 21063),
                           (char)(23761 ^ 23732),
                           (char)('꼫' ^ '꽏')
                        }
                     ),
                     Set.of()
                  );
                  Inventory var4 = var1.getInventory();
                  HashMap var5 = new HashMap();
                  int var6 = -548302948 ^ -548302948;

                  while (true) {
                     switch (var6 < var4.getSize() ? 114265818 : -431114612) {
                        case -431114612:
                           SharedClanMenuTheme.View var9 = this.views.get(var2.getUniqueId());

                           int var10 = switch (var9 != null ? 758514293 : 66171708) {
                              case 758514293 -> {
                                 switch (var9.menu == var1 ? -1925171496 : 1645280404) {
                                    case -1925171496:
                                       yield var9.window;
                                       switch (-90705235) {
                                          case -90705235:
                                          default:
                                             throw null;
                                       }
                                    case 1645280404:
                                       break;
                                    default:
                                       throw null;
                                 }
                              }
                              case 66171708 -> -43026399 + 43026398;
                              default -> throw null;
                           };
                           this.views.put(var2.getUniqueId(), new SharedClanMenuTheme.View(var1, var5, var10));
                           return;
                        case 114265818:
                           switch (!var3.contains(var6) ? -1806077720 : -662596767) {
                              case -1806077720:
                                 org.bukkit.inventory.ItemStack var7 = var4.getItem(var6);
                                 org.bukkit.inventory.ItemStack var8 = _jvm_bridge_77(var2, var7);
                                 switch (var7 != var8 ? -140040753 : -235723977) {
                                    case -235723977:
                                       break;
                                    case -140040753:
                                       var5.put(var6, new SharedClanMenuTheme.Decoration(var7.clone(), _jvm_bridge_78(var8)));
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -662596767:
                                 var6++;
                                 switch (-287477596) {
                                    case -287477596:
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
         default:
            throw null;
      }
   }

   private void _native_api_40(PlayerQuitEvent var1) {
      switch ((7724 * 7725 & 1) != 0 ? 61395607 : 868491290) {
         case 61395607:
            throw null;
         case 868491290:
            this.views.remove(var1.getPlayer().getUniqueId());
            return;
         default:
            throw null;
      }
   }

   private void _native_api_41(PluginDisableEvent var1) {
      switch ((9363 * 9364 & 1) != 0 ? -1532579775 : 1715645870) {
         case -1532579775:
            throw null;
         case 1715645870:
            switch (var1.getPlugin() == this.plugin ? 1696076984 : 1826666318) {
               case 1696076984:
                  _jvm_bridge_81(_jvm_bridge_80(_jvm_bridge_79()), this.packets);
                  this.views.clear();
                  instance = null;
               case 1826666318:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_42(Menu var0) {
      switch ((6085 * 6086 & 1) != 0 ? -1430055616 : 1859071501) {
         case -1430055616:
            throw null;
         case 1859071501:
            _jvm_bridge_82(var0);
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_43(Menu var0, Entry var1) {
      switch ((3196 * 3197 & 1) != 0 ? -1318103409 : -346421831) {
         case -1318103409:
            throw null;
         case -346421831:
            return ((switch (((SharedClanMenuTheme.View)var1.getValue()).menu == var0 ? 1950007867 : -329721001) {
               case -329721001 -> (6552014 ^ -6552014) + ((6552014 & -6552014) << 1);
               case 1950007867 -> {
                  yield -37051626 + 37051627;
                  switch (823632941) {
                     case 823632941:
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

   private static Predicate _jvm_bridge_44(Menu var0) {
      return var1 -> _native_api_43(var0, var1);
   }

   private static Runnable _jvm_bridge_45(Menu var0) {
      return () -> _native_api_42(var0);
   }

   private static void _native_clinit_46() {
      _c_c3fe75 = new String[7];
      _b_84d3c7 = new byte[7][];
      _str_chunk_0();
      _sec_39e1ab();
   }

   private static int _jvm_bridge_47(WrapperPlayServerWindowItems var0) {
      return var0.getWindowId();
   }

   private static List _jvm_bridge_48(WrapperPlayServerWindowItems var0) {
      return var0.getItems();
   }

   private static boolean _jvm_bridge_49(SharedClanMenuTheme.Decoration var0, ItemStack var1) {
      return var0.matches(var1);
   }

   private static ItemStack _jvm_bridge_50(SharedClanMenuTheme.Decoration var0) {
      return var0.rendered();
   }

   private static ItemStack _jvm_bridge_51(ItemStack var0) {
      return var0.copy();
   }

   private static void _jvm_bridge_52(WrapperPlayServerWindowItems var0, List var1) {
      var0.setItems(var1);
   }

   private static void _jvm_bridge_53(PacketSendEvent var0, boolean var1) {
      var0.markForReEncode(var1);
   }

   private static int _jvm_bridge_54(WrapperPlayServerSetSlot var0) {
      return var0.getWindowId();
   }

   private static int _jvm_bridge_55(WrapperPlayServerSetSlot var0) {
      return var0.getSlot();
   }

   private static ItemStack _jvm_bridge_56(WrapperPlayServerSetSlot var0) {
      return var0.getItem();
   }

   private static boolean _jvm_bridge_57(SharedClanMenuTheme.Decoration var0, ItemStack var1) {
      return var0.matches(var1);
   }

   private static ItemStack _jvm_bridge_58(SharedClanMenuTheme.Decoration var0) {
      return var0.rendered();
   }

   private static ItemStack _jvm_bridge_59(ItemStack var0) {
      return var0.copy();
   }

   private static void _jvm_bridge_60(WrapperPlayServerSetSlot var0, ItemStack var1) {
      var0.setItem(var1);
   }

   private static void _jvm_bridge_61(PacketSendEvent var0, boolean var1) {
      var0.markForReEncode(var1);
   }

   private static SharedClanMenuTheme _jvm_bridge_62() {
      return _f_14d4c6();
   }

   private static SharedClanMenuTheme _jvm_bridge_63() {
      return _f_52fa3();
   }

   private static SharedClanMenuTheme _jvm_bridge_64() {
      return _f_e12943();
   }

   private static void _jvm_bridge_65(SharedClanMenuTheme var0, Menu var1, Player var2) {
      var0.prepare(var1, var2);
   }

   private static SharedClanMenuTheme _jvm_bridge_66() {
      return _f_fd2ee4();
   }

   private static SharedClanMenuTheme _jvm_bridge_67() {
      return _f_c6c939();
   }

   private static SharedClanMenuTheme _jvm_bridge_68() {
      return _f_447d36();
   }

   private static SharedClanMenuTheme _jvm_bridge_69() {
      return _f_586202();
   }

   private static SharedClanMenuTheme _jvm_bridge_70() {
      return _f_740907();
   }

   private static Predicate _jvm_bridge_71(Menu var0) {
      return _lambda_bridge_13(var0);
   }

   private static SharedClanMenuTheme _jvm_bridge_72() {
      return _f_4fd088();
   }

   private static SharedClanMenuTheme _jvm_bridge_73() {
      return _f_348157();
   }

   private static Runnable _jvm_bridge_74(Menu var0) {
      return _lambda_bridge_14(var0);
   }

   private static SharedClanMenuTheme _jvm_bridge_75() {
      return _f_72ce4c();
   }

   private static void _jvm_bridge_76(SharedClanMenuTheme var0, Menu var1, Player var2) {
      var0.prepare(var1, var2);
   }

   private static org.bukkit.inventory.ItemStack _jvm_bridge_77(Player var0, org.bukkit.inventory.ItemStack var1) {
      return ThemedMenuContent.item(var0, var1);
   }

   private static ItemStack _jvm_bridge_78(org.bukkit.inventory.ItemStack var0) {
      return SpigotConversionUtil.fromBukkitItemStack(var0);
   }

   private static PacketEventsAPI _jvm_bridge_79() {
      return PacketEvents.getAPI();
   }

   private static EventManager _jvm_bridge_80(PacketEventsAPI var0) {
      return var0.getEventManager();
   }

   private static void _jvm_bridge_81(EventManager var0, PacketListenerCommon var1) {
      var0.unregisterListener(var1);
   }

   private static void _jvm_bridge_82(Menu var0) {
      refresh(var0);
   }

   private static record Decoration(org.bukkit.inventory.ItemStack raw, ItemStack rendered) {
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
      private static String[] _c_601b1c;
      private static byte[][] _b_a363bf;

      boolean matches(ItemStack var1) {
         return this._native_api_13(var1);
      }

      @Override
      public final String toString() {
         return this._native_api_14();
      }

      @Override
      public final int hashCode() {
         return this._native_api_15();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_16(var1);
      }

      public org.bukkit.inventory.ItemStack raw() {
         return this._native_api_17();
      }

      public ItemStack rendered() {
         return this._native_api_18();
      }

      private static void _sec_c4174a() {
      }

      static {
         _native_clinit_19();
      }

      private static String _str_f69227(int var0, int var1) {
         String var2 = _c_601b1c[var0];
         switch (var2 != null ? -1197739656 : -715088764) {
            case -1197739656:
               return var2;
            case -715088764:
               byte[] var3 = _b_a363bf[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -90,
                  -26,
                  -19,
                  -11,
                  -73,
                  -68,
                  105,
                  -108,
                  13,
                  -86,
                  -20,
                  93,
                  80,
                  0,
                  -15,
                  -77,
                  -16,
                  10,
                  59,
                  -33,
                  27,
                  -10,
                  88,
                  -47,
                  -128,
                  -31,
                  -8,
                  -16,
                  93,
                  70,
                  54,
                  -122
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1670816828 : -221567930) {
                     case -1670816828:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1642691724) {
                           case 1642691724:
                              continue;
                           default:
                              throw null;
                        }
                     case -221567930:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_601b1c[var0] = var7;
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
         _b_a363bf[0] = new byte[]{-107, -77, -57, -35, -57, -4, 72, -80, 113, -92, -53, 116, 57, 68};
         _b_a363bf[1] = new byte[]{101, -32, -29, 79, 108, -66, 51, 46, -50, -71, -13, -23, -113, 14, -1, 25, 125, 11, 32, 101, -38, -28, 80, 103};
         _b_a363bf[2] = new byte[]{-121, -28, -69, -15, -43, -84, 41, -110, 113};
         _b_a363bf[3] = new byte[]{123, 34, 98, 7, 37, 117, -27};
         _b_a363bf[4] = new byte[]{78, 114, 30, -95, 75};
         _b_a363bf[5] = new byte[]{-112, -66, -64, -57, -127, -27};
      }

      private boolean _native_api_13(ItemStack var1) {
         switch ((5602 * 5603 & 1) != 0 ? 1607495031 : 143687322) {
            case 143687322:
               return ((switch (!_jvm_bridge_20(var1) ? 136505303 : 1353344777) {
                  case 136505303 -> {
                     switch (_jvm_bridge_21(var1).isSimilar(this.raw) ? 1025454042 : 161392445) {
                        case 161392445:
                           break;
                        case 1025454042:
                           yield (160077972 ^ -160077971) + ((160077972 & -160077971) << 1);
                           switch (-1097194453) {
                              case -1097194453:
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case 1353344777 -> -235287397 ^ -235287397;
                  default -> throw null;
               }) != 0);
            case 1607495031:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((3486 * 3487 & 1) != 0 ? 1677954600 : 1243168476) {
            case 1243168476:
               return _jvm_bridge_22(this);
            case 1677954600:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_15() {
         switch ((9084 * 9085 & 1) != 0 ? -1588622510 : 970733937) {
            case -1588622510:
               throw null;
            case 970733937:
               return _jvm_bridge_23(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_16(Object var1) {
         switch ((9626 * 9627 & 1) != 0 ? 261943473 : 1910799291) {
            case 261943473:
               throw null;
            case 1910799291:
               return _jvm_bridge_24(this, var1);
            default:
               throw null;
         }
      }

      private org.bukkit.inventory.ItemStack _native_api_17() {
         switch ((5629 * 5630 & 1) != 0 ? 860216535 : 1246503789) {
            case 860216535:
               throw null;
            case 1246503789:
               return this.raw;
            default:
               throw null;
         }
      }

      private ItemStack _native_api_18() {
         switch ((1361 * 1362 & 1) != 0 ? -1884404528 : -214641894) {
            case -1884404528:
               throw null;
            case -214641894:
               return this.rendered;
            default:
               throw null;
         }
      }

      private static void _native_clinit_19() {
         _c_601b1c = new String[6];
         _b_a363bf = new byte[6][];
         _str_chunk_0();
         _sec_c4174a();
      }

      private static boolean _jvm_bridge_20(ItemStack var0) {
         return var0.isEmpty();
      }

      private static org.bukkit.inventory.ItemStack _jvm_bridge_21(ItemStack var0) {
         return SpigotConversionUtil.toBukkitItemStack(var0);
      }

      private static String _jvm_bridge_22(SharedClanMenuTheme.Decoration var0) {
         return ("SharedClanMenuTheme.Decoration[raw=" + (var0).raw() + ", rendered=" + (var0).rendered() + "]");
      }

      private static int _jvm_bridge_23(SharedClanMenuTheme.Decoration var0) {
         return java.util.Objects.hash((var0).raw(), (var0).rendered());
      }

      private static boolean _jvm_bridge_24(SharedClanMenuTheme.Decoration var0, Object var1) {
         return ((var1) instanceof SharedClanMenuTheme.Decoration _o && java.util.Objects.equals((var0).raw(), _o.raw()) && java.util.Objects.equals((var0).rendered(), _o.rendered()));
      }
   }

   private static final class View {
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
      final Menu menu;
      final Map<Integer, SharedClanMenuTheme.Decoration> decorations;
      volatile int window;
      private static String[] _c_b0a9e9;
      private static byte[][] _b_7092c4;

      View(Menu var1, Map<Integer, SharedClanMenuTheme.Decoration> var2, int var3) {
         this.menu = var1;
         this.decorations = Map.copyOf(var2);
         this.window = var3;
      }

      private static void _sec_4e2707() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_4623e3(int var0, int var1) {
         String var2 = _c_b0a9e9[var0];
         switch (var2 != null ? -1554565481 : -56936123) {
            case -1554565481:
               return var2;
            case -56936123:
               byte[] var3 = _b_7092c4[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  21,
                  53,
                  31,
                  56,
                  -34,
                  -84,
                  34,
                  48,
                  -18,
                  51,
                  82,
                  -13,
                  -57,
                  -77,
                  -27,
                  -123,
                  -100,
                  -95,
                  -98,
                  121,
                  -42,
                  -21,
                  121,
                  23,
                  -108,
                  62,
                  103,
                  -92,
                  -36,
                  69,
                  76,
                  -29
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -774538165 : -1085742100) {
                     case -1085742100:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_b0a9e9[var0] = var7;
                        return var7;
                     case -774538165:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-105270974) {
                           case -105270974:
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
         _b_7092c4[0] = new byte[]{99, 44, 62, 73, -21, -96, 8, 77, -41, 113, 126, -125, -21, -69};
         _b_7092c4[1] = new byte[]{-81, -39, 24, -37, 124, 68, 113, -45, 84, -54, 68, 30, 97, 87, -30, 118, 104, 74, -116, -102, 110, 19, 120, -8};
         _b_7092c4[2] = new byte[]{87, 25, 65, 101, -33, -110, 106, 111, -15};
         _b_7092c4[3] = new byte[]{20, -42, -97, -109, -112, 66, -95};
         _b_7092c4[4] = new byte[]{105, -82, -28, 53, -74};
         _b_7092c4[5] = new byte[]{34, -55, 58, 83, -23, 81};
      }

      private static void _native_clinit_5() {
         _c_b0a9e9 = new String[6];
         _b_7092c4 = new byte[6][];
         _str_chunk_0();
         _sec_4e2707();
      }
   }
}
