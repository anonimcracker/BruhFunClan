package t.me.bruhstudio.bruhfunclan.clan.glow.packet;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.PacketEventsAPI;
import com.github.retrooper.packetevents.event.EventManager;
import com.github.retrooper.packetevents.event.PacketListenerAbstract;
import com.github.retrooper.packetevents.event.PacketListenerCommon;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.item.ItemStack;
import com.github.retrooper.packetevents.protocol.item.type.ItemType;
import com.github.retrooper.packetevents.protocol.packettype.PacketTypeCommon;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.protocol.player.Equipment;
import com.github.retrooper.packetevents.protocol.player.EquipmentSlot;
import com.github.retrooper.packetevents.protocol.player.User;
import com.github.retrooper.packetevents.resources.ResourceLocation;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEquipment;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import me.arial.util.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.inventory.PlayerInventory;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;

public class GlowPacket implements Listener {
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
   private final Map<UUID, Map<Integer, GlowPacket.Armor>> viewers = new ConcurrentHashMap<>();
   private final PacketListenerAbstract packets = new PacketListenerAbstract(PacketListenerPriority.HIGHEST) {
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
      private static String[] _c_525dc6;
      private static byte[][] _b_d3e522;

      public void onPacketSend(PacketSendEvent var1) {
         this._native_api_8(var1);
      }

      private static void _sec_b91f9c() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_fb665(int var0, int var1) {
         String var2 = _c_525dc6[var0];
         switch (var2 != null ? 1811992325 : 1718902953) {
            case 1718902953:
               byte[] var3 = _b_d3e522[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  127,
                  13,
                  -74,
                  -126,
                  -7,
                  45,
                  7,
                  104,
                  -42,
                  20,
                  -93,
                  -37,
                  -127,
                  44,
                  -16,
                  52,
                  -56,
                  37,
                  58,
                  100,
                  -70,
                  -64,
                  -46,
                  -54,
                  -67,
                  -93,
                  -10,
                  59,
                  -37,
                  29,
                  51,
                  -128
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -271049649 : 329618865) {
                     case -271049649:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1475191354) {
                           case 1475191354:
                              continue;
                           default:
                              throw null;
                        }
                     case 329618865:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_525dc6[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1811992325:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_d3e522[0] = new byte[]{99, 106, -77, -105, -90, 95, 9, 113, -123, 40, -85, -49, -57, 90};
         _b_d3e522[1] = new byte[]{-46, -18, -108, 5, 76, -54, 113, -17, 123, -30, -112, 82, 48, -57, -46, -93, 43, -63, 13, -29, 21, 55, -10, 65};
         _b_d3e522[2] = new byte[]{105, -25, -53, -69, -84, -43, 108, 83, -99};
         _b_d3e522[3] = new byte[]{-120, -68, 21, 77, 65, -111, -89};
         _b_d3e522[4] = new byte[]{68, 31, 104, -21, -42};
         _b_d3e522[5] = new byte[]{28, -22, -74, -115, -102, -53};
      }

      private void _native_api_8(PacketSendEvent var1) {
         switch ((2988 * 2989 & 1) != 0 ? -2086358665 : 627996321) {
            case -2086358665:
               throw null;
            case 627996321:
               switch (_jvm_bridge_10(var1) == Server.ENTITY_EQUIPMENT ? -2013922981 : -646861288) {
                  case -2013922981:
                     UUID var2 = _jvm_bridge_12(_jvm_bridge_11(var1));

                     Map var3 = switch (var2 == null ? -1118528920 : -298130488) {
                        case -1118528920 -> {
                           yield null;
                           switch (-1175797962) {
                              case -1175797962:
                              default:
                                 throw null;
                           }
                        }
                        case -298130488 -> (Map)GlowPacket.this.viewers.get(var2);
                        default -> throw null;
                     };
                     switch (var3 != null ? -1602891155 : 1218080162) {
                        case -1602891155:
                           switch (!var3.isEmpty() ? -730882515 : 569525350) {
                              case -730882515:
                                 WrapperPlayServerEntityEquipment var4 = new WrapperPlayServerEntityEquipment(var1);
                                 GlowPacket.Armor var5 = (GlowPacket.Armor)var3.get(_jvm_bridge_13(var4));
                                 switch (var5 != null ? -313411861 : -1567391349) {
                                    case -1567391349:
                                       break;
                                    case -313411861:
                                       List var6 = _jvm_bridge_14(var4);
                                       ArrayList var7 = null;
                                       int var8 = -862441503 ^ -862441503;

                                       while (true) {
                                          switch (var8 < var6.size() ? -431489150 : 1898873048) {
                                             case -431489150:
                                                Equipment var9 = (Equipment)var6.get(var8);
                                                ItemStack var10 = _jvm_bridge_15(var5, var9);
                                                switch (var10 != null ? -693578494 : 5799250) {
                                                   case -693578494:
                                                      switch (var7 == null ? 1932010233 : -992859480) {
                                                         case 1932010233:
                                                            var7 = new ArrayList(var6);
                                                         case -992859480:
                                                            var7.set(var8, new Equipment(_jvm_bridge_16(var9), var10));
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 5799250:
                                                      var8++;
                                                      switch (189667302) {
                                                         case 189667302:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 1898873048:
                                                switch (var7 != null ? -774514320 : -988313965) {
                                                   case -988313965:
                                                      return;
                                                   case -774514320:
                                                      _jvm_bridge_17(var4, var7);
                                                      _jvm_bridge_18(var1, (((160402629 ^ -160402628) + ((160402629 & -160402628) << 1)) != 0));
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
                              case 569525350:
                                 break;
                              default:
                                 throw null;
                           }
                        case 1218080162:
                           break;
                        default:
                           throw null;
                     }
                  case -646861288:
                     break;
                  default:
                     throw null;
               }

               return;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_525dc6 = new String[6];
         _b_d3e522 = new byte[6][];
         _str_chunk_0();
         _sec_b91f9c();
      }

      private static PacketTypeCommon _jvm_bridge_10(PacketSendEvent var0) {
         return var0.getPacketType();
      }

      private static User _jvm_bridge_11(PacketSendEvent var0) {
         return var0.getUser();
      }

      private static UUID _jvm_bridge_12(User var0) {
         return var0.getUUID();
      }

      private static int _jvm_bridge_13(WrapperPlayServerEntityEquipment var0) {
         return var0.getEntityId();
      }

      private static List _jvm_bridge_14(WrapperPlayServerEntityEquipment var0) {
         return var0.getEquipment();
      }

      private static ItemStack _jvm_bridge_15(GlowPacket.Armor var0, Equipment var1) {
         return var0.replace(var1);
      }

      private static EquipmentSlot _jvm_bridge_16(Equipment var0) {
         return var0.getSlot();
      }

      private static void _jvm_bridge_17(WrapperPlayServerEntityEquipment var0, List var1) {
         var0.setEquipment(var1);
      }

      private static void _jvm_bridge_18(PacketSendEvent var0, boolean var1) {
         var0.markForReEncode(var1);
      }
   };
   private static String[] _c_ff6d67;
   private static byte[][] _b_2843e6;

   public GlowPacket() {
      ClansPlugin var1 = ClansPlugin.getInstance();
      PacketEvents.getAPI().getEventManager().registerListener(this.packets);
      var1.getServer().getPluginManager().registerEvents(this, var1);
   }

   public void send(Player var1, Color var2, Collection<Player> var3) {
      this._native_api_22(var1, var2, var3);
   }

   public void drop(Player var1, Collection<Player> var2) {
      this._native_api_23(var1, var2);
   }

   public void applyPacketFor(Player var1, Player var2, Color var3) {
      this._native_api_24(var1, var2, var3);
   }

   private void sendEquipment(Player var1, Player var2) {
      this._native_api_25(var1, var2);
   }

   private org.bukkit.inventory.ItemStack airIfEmpty(org.bukkit.inventory.ItemStack var1) {
      return this._native_api_26(var1);
   }

   @EventHandler
   public void quit(PlayerQuitEvent var1) {
      this._native_api_27(var1);
   }

   @EventHandler
   public void disable(PluginDisableEvent var1) {
      this._native_api_28(var1);
   }

   private static BiFunction _lambda_bridge_12(Player var0) {
      return _jvm_bridge_33(var0);
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_34();
   }

   private static BiFunction _lambda_bridge_14(Color var0) {
      return _jvm_bridge_35(var0);
   }

   private static Consumer _lambda_bridge_15(Player var0) {
      return _jvm_bridge_36(var0);
   }

   private static void _sec_326f25() {
   }

   static {
      _native_clinit_37();
   }

   private static String _str_c64113(int var0, int var1) {
      String var2 = _c_ff6d67[var0];
      switch (var2 != null ? 1758738095 : -1924187763) {
         case -1924187763:
            byte[] var3 = _b_2843e6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               78,
               7,
               -114,
               -35,
               -41,
               -82,
               30,
               -102,
               22,
               -50,
               29,
               -29,
               16,
               55,
               111,
               68,
               -80,
               34,
               -31,
               -91,
               67,
               -47,
               -118,
               -64,
               -63,
               -59,
               55,
               54,
               -106,
               -96,
               73,
               85
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1943821352 : -19033390) {
                  case -1943821352:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1512162090) {
                        case -1512162090:
                           continue;
                        default:
                           throw null;
                     }
                  case -19033390:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ff6d67[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1758738095:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_2843e6[0] = new byte[]{105, -31, -86, -47, -77, 93, 49, -102, 126, 115, 52, -18, 109, -64};
      _b_2843e6[1] = new byte[]{103, 89, -114, 67, -26, -12, 74, 4, 63, -123, 12, 115, 37, 97, 111, -54, -41, 123, -12, 59, 104, -101, -116, 82};
      _b_2843e6[2] = new byte[]{-89, -104, -47, -3, 125, 35, 87, -72, -94};
      _b_2843e6[3] = new byte[]{-47, 123, 12, 11, 7, -33, -97};
      _b_2843e6[4] = new byte[]{13, 33, 114, -83, -128};
      _b_2843e6[5] = new byte[]{-79, 24, -84, -53, 40, -80};
   }

   private void _native_api_22(Player var1, Color var2, Collection<Player> var3) {
      switch ((2124 * 2125 & 1) != 0 ? -999629420 : -1909152715) {
         case -1909152715:
            Iterator var4 = var3.iterator();

            while (true) {
               switch (var4.hasNext() ? -1532844321 : -180965672) {
                  case -1532844321:
                     Player var5 = (Player)var4.next();
                     _jvm_bridge_38(this, var5, var1, var2);
                     switch (-1025262692) {
                        case -1025262692:
                           continue;
                        default:
                           throw null;
                     }
                  case -180965672:
                     return;
                  default:
                     throw null;
               }
            }
         case -999629420:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_23(Player var1, Collection<Player> var2) {
      switch ((5004 * 5005 & 1) != 0 ? -486021430 : -633773674) {
         case -633773674:
            Iterator var3 = var2.iterator();

            while (true) {
               switch (var3.hasNext() ? 371020594 : -1482112152) {
                  case -1482112152:
                     return;
                  case 371020594:
                     Player var4 = (Player)var3.next();
                     switch (!var4.equals(var1) ? 189064236 : 1154988574) {
                        case 189064236:
                           this.viewers.computeIfPresent(var4.getUniqueId(), _jvm_bridge_39(var1));
                           _jvm_bridge_40(this, var4, var1);
                        case 1154988574:
                           break;
                        default:
                           throw null;
                     }

                     switch (-319238009) {
                        case -319238009:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -486021430:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24(Player var1, Player var2, Color var3) {
      switch ((265 * 266 & 1) != 0 ? -1620259687 : -1449964519) {
         case -1620259687:
            throw null;
         case -1449964519:
            switch (!var1.equals(var2) ? 1741999734 : 1932095922) {
               case 1741999734:
                  this.viewers.computeIfAbsent(var1.getUniqueId(), _jvm_bridge_41()).compute(var2.getEntityId(), _jvm_bridge_42(var3));
                  _jvm_bridge_43(this, var1, var2);
               case 1932095922:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_25(Player var1, Player var2) {
      switch ((5154 * 5155 & 1) != 0 ? 386814795 : 1492387613) {
         case 386814795:
            throw null;
         case 1492387613:
            PlayerInventory var3 = var2.getInventory();
            var1.sendEquipmentChange(
               var2,
               Map.of(
                  org.bukkit.inventory.EquipmentSlot.HEAD,
                  _jvm_bridge_44(this, var3.getHelmet()),
                  org.bukkit.inventory.EquipmentSlot.CHEST,
                  _jvm_bridge_45(this, var3.getChestplate()),
                  org.bukkit.inventory.EquipmentSlot.LEGS,
                  _jvm_bridge_46(this, var3.getLeggings()),
                  org.bukkit.inventory.EquipmentSlot.FEET,
                  _jvm_bridge_47(this, var3.getBoots())
               )
            );
            return;
         default:
            throw null;
      }
   }

   private org.bukkit.inventory.ItemStack _native_api_26(org.bukkit.inventory.ItemStack var1) {
      switch ((994 * 995 & 1) != 0 ? 1964949443 : -891637924) {
         case -891637924:
            return switch (var1 == null ? -961358341 : 1435073395) {
               case -961358341 -> {
                  yield new org.bukkit.inventory.ItemStack(Material.AIR);
                  switch (-1236660909) {
                     case -1236660909:
                     default:
                        throw null;
                  }
               }
               case 1435073395 -> var1;
               default -> throw null;
            };
         case 1964949443:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27(PlayerQuitEvent var1) {
      switch ((4079 * 4080 & 1) != 0 ? -1808232278 : -673688946) {
         case -1808232278:
            throw null;
         case -673688946:
            Player var2 = var1.getPlayer();
            this.viewers.remove(var2.getUniqueId());
            this.viewers.values().forEach(_jvm_bridge_48(var2));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_28(PluginDisableEvent var1) {
      switch ((7719 * 7720 & 1) != 0 ? 186023962 : -1322697720) {
         case -1322697720:
            switch (var1.getPlugin() == _jvm_bridge_49() ? 144271948 : -156275294) {
               case 144271948:
                  _jvm_bridge_52(_jvm_bridge_51(_jvm_bridge_50()), this.packets);
                  this.viewers.clear();
               case -156275294:
                  return;
               default:
                  throw null;
            }
         case 186023962:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_29(Player var0, Map var1) {
      switch ((6028 * 6029 & 1) != 0 ? 1311870265 : 666386692) {
         case 666386692:
            var1.remove(var0.getEntityId());
            return;
         case 1311870265:
            throw null;
         default:
            throw null;
      }
   }

   private static GlowPacket.Armor _native_api_30(Color var0, Integer var1, GlowPacket.Armor var2) {
      switch ((2282 * 2283 & 1) != 0 ? 2026417662 : 1572166719) {
         case 1572166719:
            return switch (var2 != null ? 1296104033 : -799978728) {
               case 1296104033 -> {
                  switch (var2.color.equals(var0) ? -254745241 : -691748907) {
                     case -691748907:
                        break;
                     case -254745241:
                        yield var2;
                        switch (-1062905640) {
                           case -1062905640:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -799978728 -> new GlowPacket.Armor(var0);
               default -> throw null;
            };
         case 2026417662:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_31(UUID var0) {
      switch ((2964 * 2965 & 1) != 0 ? 1557863825 : 1670911771) {
         case 1557863825:
            throw null;
         case 1670911771:
            return new ConcurrentHashMap();
         default:
            throw null;
      }
   }

   private static Map _native_api_32(Player var0, UUID var1, Map var2) {
      switch ((2334 * 2335 & 1) != 0 ? -1153141444 : -2026652288) {
         case -2026652288:
            var2.remove(var0.getEntityId());

            return switch (var2.isEmpty() ? -733121947 : 43452655) {
               case -733121947 -> {
                  yield null;
                  switch (-212233041) {
                     case -212233041:
                     default:
                        throw null;
                  }
               }
               case 43452655 -> var2;
               default -> throw null;
            };
         case -1153141444:
            throw null;
         default:
            throw null;
      }
   }

   private static BiFunction _jvm_bridge_33(Player var0) {
      return (var1, var2) -> _native_api_32(var0, var1, var2);
   }

   private static Function _jvm_bridge_34() {
      return var0 -> _native_api_31(var0);
   }

   private static BiFunction _jvm_bridge_35(Color var0) {
      return (var1, var2) -> _native_api_30(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_36(Player var0) {
      return var1 -> _native_api_29(var0, var1);
   }

   private static void _native_clinit_37() {
      _c_ff6d67 = new String[6];
      _b_2843e6 = new byte[6][];
      _str_chunk_0();
      _sec_326f25();
   }

   private static void _jvm_bridge_38(GlowPacket var0, Player var1, Player var2, Color var3) {
      var0.applyPacketFor(var1, var2, var3);
   }

   private static BiFunction _jvm_bridge_39(Player var0) {
      return _lambda_bridge_12(var0);
   }

   private static void _jvm_bridge_40(GlowPacket var0, Player var1, Player var2) {
      var0.sendEquipment(var1, var2);
   }

   private static Function _jvm_bridge_41() {
      return _lambda_bridge_13();
   }

   private static BiFunction _jvm_bridge_42(Color var0) {
      return _lambda_bridge_14(var0);
   }

   private static void _jvm_bridge_43(GlowPacket var0, Player var1, Player var2) {
      var0.sendEquipment(var1, var2);
   }

   private static org.bukkit.inventory.ItemStack _jvm_bridge_44(GlowPacket var0, org.bukkit.inventory.ItemStack var1) {
      return var0.airIfEmpty(var1);
   }

   private static org.bukkit.inventory.ItemStack _jvm_bridge_45(GlowPacket var0, org.bukkit.inventory.ItemStack var1) {
      return var0.airIfEmpty(var1);
   }

   private static org.bukkit.inventory.ItemStack _jvm_bridge_46(GlowPacket var0, org.bukkit.inventory.ItemStack var1) {
      return var0.airIfEmpty(var1);
   }

   private static org.bukkit.inventory.ItemStack _jvm_bridge_47(GlowPacket var0, org.bukkit.inventory.ItemStack var1) {
      return var0.airIfEmpty(var1);
   }

   private static Consumer _jvm_bridge_48(Player var0) {
      return _lambda_bridge_15(var0);
   }

   private static ClansPlugin _jvm_bridge_49() {
      return ClansPlugin.getInstance();
   }

   private static PacketEventsAPI _jvm_bridge_50() {
      return PacketEvents.getAPI();
   }

   private static EventManager _jvm_bridge_51(PacketEventsAPI var0) {
      return var0.getEventManager();
   }

   private static void _jvm_bridge_52(EventManager var0, PacketListenerCommon var1) {
      var0.unregisterListener(var1);
   }

   private static final class Armor {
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
      private final Color color;
      private final ItemStack head;
      private final ItemStack chest;
      private final ItemStack legs;
      private final ItemStack feet;
      private static String[] _c_3c086f;
      private static byte[][] _b_c2e1e4;

      private Armor(Color var1) {
         this.color = var1;
         this.head = this.dye(Material.LEATHER_HELMET);
         this.chest = this.dye(Material.LEATHER_CHESTPLATE);
         this.legs = this.dye(Material.LEATHER_LEGGINGS);
         this.feet = this.dye(Material.LEATHER_BOOTS);
      }

      private ItemStack dye(Material var1) {
         return this._native_api_9(var1);
      }

      private ItemStack replace(Equipment var1) {
         return this._native_api_10(var1);
      }

      private static void _sec_883d0() {
      }

      static {
         _native_clinit_11();
      }

      private static String _str_96049(int var0, int var1) {
         String var2 = _c_3c086f[var0];
         switch (var2 != null ? 1851985494 : 320931033) {
            case 320931033:
               byte[] var3 = _b_c2e1e4[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -118,
                  84,
                  -53,
                  -120,
                  113,
                  77,
                  89,
                  -100,
                  -76,
                  69,
                  101,
                  90,
                  16,
                  -117,
                  -68,
                  -48,
                  41,
                  86,
                  83,
                  -70,
                  77,
                  -24,
                  76,
                  56,
                  55,
                  -51,
                  -1,
                  19,
                  -30,
                  112,
                  5,
                  -23
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1377110072 : -92379307) {
                     case -1377110072:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (2006722014) {
                           case 2006722014:
                              continue;
                           default:
                              throw null;
                        }
                     case -92379307:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_3c086f[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1851985494:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_c2e1e4[0] = new byte[]{-97, 115, -24, -77, 79, 123};
         _b_c2e1e4[1] = new byte[]{80, -47, -48, 39, -24, -35, 73, 63, 33, -101, 115, -12, -112, 31};
         _b_c2e1e4[2] = new byte[]{41, -7, -102, -119, -54, -28, 92, -99, 23, -3, 37, 85, -81, 46, -19, -63, -60, -4, 23, -69, -20, 81, 27, 53};
         _b_c2e1e4[3] = new byte[]{-93, -94, 87, 115, 27, -87, -45, 101, -64};
         _b_c2e1e4[4] = new byte[]{67, -55, 57, -63, -9, -35, -88};
         _b_c2e1e4[5] = new byte[]{-128, -83, -9, -86, 111};
         _b_c2e1e4[6] = new byte[]{-8, 26, -72, 1, 3, 2};
      }

      private ItemStack _native_api_9(Material var1) {
         switch ((1628 * 1629 & 1) != 0 ? -2058906457 : 1978837177) {
            case -2058906457:
               throw null;
            case 1978837177:
               return _jvm_bridge_14(_jvm_bridge_13(_jvm_bridge_12(new ItemBuilder(var1), this.color)));
            default:
               throw null;
         }
      }

      private ItemStack _native_api_10(Equipment var1) {
         switch ((3436 * 3437 & 1) != 0 ? -595880399 : 947121741) {
            case -595880399:
               throw null;
            case 947121741:
               ItemStack var2 = _jvm_bridge_15(var1);
               switch (_jvm_bridge_16(var2) ? 1373464692 : -1680202356) {
                  case -1680202356:
                     String var3 = _jvm_bridge_18(_jvm_bridge_17(var2).getName());

                     return switch (<unrepresentable>.$SwitchMap$com$github$retrooper$packetevents$protocol$player$EquipmentSlot[_jvm_bridge_20(
                        _jvm_bridge_19(var1)
                     )]) {
                        case 1 -> {
                           switch (var3.endsWith(
                                 new String(
                                    new char[]{
                                       (char)('\udb87' ^ '\udbd8'),
                                       (char)(27728 ^ 27704),
                                       (char)(9996 ^ 10089),
                                       (char)(28737 ^ 28717),
                                       (char)(31921 ^ 31964),
                                       (char)(24606 ^ 24699),
                                       (char)('섧' ^ '셓')
                                    }
                                 )
                              )
                              ? 1053328376
                              : 836612605) {
                              case 836612605:
                                 yield null;
                                 switch (-1210026573) {
                                    case -1210026573:
                                    default:
                                       throw null;
                                 }
                              case 1053328376:
                                 yield this.head;
                                 switch (1614387277) {
                                    case 1614387277:
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        case 2 -> {
                           switch (var3.endsWith(
                                 new String(
                                    new char[]{
                                       (char)('\ue2ca' ^ '\ue295'),
                                       (char)(27653 ^ 27750),
                                       (char)('ꥲ' ^ 'ꤚ'),
                                       (char)('\ue2ce' ^ '\ue2ab'),
                                       (char)(13874 ^ 13889),
                                       (char)(16159 ^ 16235),
                                       (char)(5092 ^ 5012),
                                       (char)('둰' ^ '된'),
                                       (char)('엗' ^ '얶'),
                                       (char)('졛' ^ '젯'),
                                       (char)(32698 ^ 32735)
                                    }
                                 )
                              )
                              ? -565255343
                              : -814251011) {
                              case -814251011:
                                 yield null;
                                 switch (-841495080) {
                                    case -841495080:
                                    default:
                                       throw null;
                                 }
                              case -565255343:
                                 yield this.chest;
                                 switch (1010558988) {
                                    case 1010558988:
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        case 3 -> {
                           switch (var3.endsWith(
                                 new String(
                                    new char[]{
                                       (char)(23264 ^ 23231),
                                       (char)('림' ^ '말'),
                                       (char)(16815 ^ 16842),
                                       (char)('뢽' ^ '룚'),
                                       (char)(6458 ^ 6493),
                                       (char)(28184 ^ 28273),
                                       (char)(16209 ^ 16191),
                                       (char)(17976 ^ 18015),
                                       (char)('뿥' ^ '뾖')
                                    }
                                 )
                              )
                              ? 1821283994
                              : -1566564392) {
                              case -1566564392:
                                 yield null;
                                 switch (-1041450081) {
                                    case -1041450081:
                                    default:
                                       throw null;
                                 }
                              case 1821283994:
                                 yield this.legs;
                                 switch (715488662) {
                                    case 715488662:
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        case 4 -> {
                           switch (var3.endsWith(_str_96049(0, 1414284618)) ? -563374824 : 548194060) {
                              case -563374824:
                                 yield this.feet;
                                 switch (-563409537) {
                                    case -563409537:
                                    default:
                                       throw null;
                                 }
                              case 548194060:
                                 yield null;
                                 switch (-912127021) {
                                    case -912127021:
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        default -> null;
                     };
                  case 1373464692:
                     return null;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private static void _native_clinit_11() {
         _c_3c086f = new String[7];
         _b_c2e1e4 = new byte[7][];
         _str_chunk_0();
         _sec_883d0();
      }

      private static ItemBuilder _jvm_bridge_12(ItemBuilder var0, Color var1) {
         return var0.setLeatherColor(var1);
      }

      private static org.bukkit.inventory.ItemStack _jvm_bridge_13(ItemBuilder var0) {
         return var0.build();
      }

      private static ItemStack _jvm_bridge_14(org.bukkit.inventory.ItemStack var0) {
         return SpigotConversionUtil.fromBukkitItemStack(var0);
      }

      private static ItemStack _jvm_bridge_15(Equipment var0) {
         return var0.getItem();
      }

      private static boolean _jvm_bridge_16(ItemStack var0) {
         return var0.isEmpty();
      }

      private static ItemType _jvm_bridge_17(ItemStack var0) {
         return var0.getType();
      }

      private static String _jvm_bridge_18(ResourceLocation var0) {
         return var0.getKey();
      }

      private static EquipmentSlot _jvm_bridge_19(Equipment var0) {
         return var0.getSlot();
      }

      private static int _jvm_bridge_20(EquipmentSlot var0) {
         return var0.ordinal();
      }
   }
}
