package t.me.bruhstudio.bruhfunclan.menu;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Predicate;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import me.arial.util.ItemBuilder;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.fun.Fun;

final class GlowMenuSupport {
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
   private static String[] _c_13d340;
   private static byte[][] _b_26cd3;

   private GlowMenuSupport() {
   }

   static boolean kolbasa0351627498(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      switch ((451 * 452 & 1) != 0 ? -311432129 : 1491292743) {
         case -311432129:
            throw null;
         case 1491292743:
            ClanPlayer var4 = var2.getPlayer(var0);

            int var5 = switch (var4 != null ? 529924014 : -1362429449) {
               case 529924014 -> {
                  label150:
                  switch (var4.hasClan() ? 2068086173 : 1791518451) {
                     case 1791518451:
                        break;
                     case 2068086173:
                        switch (var4.getClan().getOwner().equals(var1.getOwner()) ? -1873160048 : 1229151908) {
                           case -1873160048:
                              yield (212702231 ^ -212702230) + ((212702231 & -212702230) << 1);
                              switch (603126345) {
                                 case 603126345:
                                 default:
                                    throw null;
                              }
                           case 1229151908:
                              break label150;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -1362429449 -> -42817679 + 42817679;
               default -> throw null;
            };
            switch (!var1.isDeleted() ? 1851356113 : -1174280573) {
               case -1174280573:
                  return ((44359686 ^ 44359686) != 0);
               case 1851356113:
                  switch (_jvm_bridge_13(var1.getSetting()) ? -1819214220 : -286653944) {
                     case -1819214220:
                        switch (_jvm_bridge_15(_jvm_bridge_14(Fun.I.plugin)) ? 735644221 : 1487709006) {
                           case 735644221:
                              switch (!var0.hasPermission(
                                    new String(
                                       new char[]{
                                          (char)(32669 ^ 32766),
                                          (char)('\ue6b3' ^ '\ue6df'),
                                          (char)(15760 ^ 15857),
                                          (char)(8532 ^ 8506),
                                          (char)('ꆺ' ^ 'ꇉ'),
                                          (char)('흘' ^ '흶'),
                                          (char)(24975 ^ 25070),
                                          (char)(23313 ^ 23413),
                                          (char)('땜' ^ '딱'),
                                          (char)('팘' ^ '퍱'),
                                          (char)('\uee44' ^ '\uee2a')
                                       }
                                    )
                                 )
                                 ? -1816409177
                                 : -583497121) {
                                 case -1816409177:
                                    switch (var5 != 0 ? -2143100478 : -1935255618) {
                                       case -2143100478:
                                          break;
                                       case -1935255618:
                                          return ((44359686 ^ 44359686) != 0);
                                       default:
                                          throw null;
                                    }
                                 case -583497121:
                                    switch (var3 != null ? -1042920708 : 1603224270) {
                                       case -1042920708:
                                          switch (!var1.getOwner().equalsIgnoreCase(var3) ? 33469964 : 773377086) {
                                             case 33469964:
                                                switch (var1.getMembers().stream().anyMatch(_jvm_bridge_16(var3)) ? 647959681 : -2021538009) {
                                                   case -2021538009:
                                                      return ((44359686 ^ 44359686) != 0);
                                                   case 647959681:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 773377086:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 1603224270:
                                          int var6 = (9672760 ^ -9672759) + ((9672760 & -9672759) << 1);
                                          switch (823209305) {
                                             case 823209305:
                                                return (boolean)var6;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1487709006:
                              return ((44359686 ^ 44359686) != 0);
                           default:
                              throw null;
                        }
                     case -286653944:
                        return ((44359686 ^ 44359686) != 0);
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

   static boolean kolbasa4915863270(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      switch ((6137 * 6138 & 1) != 0 ? -333085239 : -1839039157) {
         case -1839039157:
            return ((switch (_jvm_bridge_17(var0, var1, var2, var3) ? -1605587657 : 2143507054) {
               case -1605587657 -> {
                  switch (!_jvm_bridge_18(Fun.I, var0) ? -632505529 : -1711139642) {
                     case -1711139642:
                        break;
                     case -632505529:
                        yield -218685911 + 218685912;
                        switch (616638513) {
                           case 616638513:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 2143507054 -> -1852528007 ^ -1852528007;
               default -> throw null;
            }) != 0);
         case -333085239:
            throw null;
         default:
            throw null;
      }
   }

   static ItemStack icon(Color var0, boolean var1, String var2, List<String> var3) {
      return _native_api_12(var0, var1, var2, var3);
   }

   private static boolean kolbasa0947812536(String var0, String var1) {
      switch ((6719 * 6720 & 1) != 0 ? 1555467385 : -1503935385) {
         case -1503935385:
            return var1.equalsIgnoreCase(var0);
         case 1555467385:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_5(String var0) {
      return _jvm_bridge_19(var0);
   }

   private static void _sec_9e3a46() {
   }

   static {
      _native_clinit_20();
   }

   private static String _str_a3d261(int var0, int var1) {
      String var2 = _c_13d340[var0];
      switch (var2 != null ? 98808322 : 1344560679) {
         case 98808322:
            return var2;
         case 1344560679:
            byte[] var3 = _b_26cd3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -74,
               -61,
               78,
               -12,
               64,
               -46,
               111,
               51,
               -99,
               109,
               65,
               98,
               52,
               82,
               -33,
               103,
               -77,
               -96,
               89,
               -35,
               -41,
               32,
               -21,
               -42,
               -6,
               120,
               127,
               126,
               -13,
               -27,
               -51,
               50
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2048524657 : 2141929926) {
                  case -2048524657:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-279164821) {
                        case -279164821:
                           continue;
                        default:
                           throw null;
                     }
                  case 2141929926:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_13d340[var0] = var7;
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
      _b_26cd3[0] = new byte[]{65, -83, 101, -127, -12, -87, 79, 74, 37, 88, 103, 22, -103, 45};
      _b_26cd3[1] = new byte[]{-99, -56, 71, 19, 115, -35, 50, -44, -74, 115, 89, -117, 3, 81, -42, -112, -42, -84, 69, 58, -2, 63, -28, 61};
      _b_26cd3[2] = new byte[]{-49, 17, 25, -83, 122, 18, 46, 104, -71};
      _b_26cd3[3] = new byte[]{-43, -71, -60, 91, 108, -91, -26};
      _b_26cd3[4] = new byte[]{-38, 52, -69, -3, 56};
      _b_26cd3[5] = new byte[]{51, 80, 101, -101, -59, 64};
   }

   private static ItemStack _native_api_12(Color var0, boolean var1, String var2, List<String> var3) {
      switch ((6685 * 6686 & 1) != 0 ? 2039025898 : 1715205682) {
         case 1715205682:
            ItemStack var4 = _jvm_bridge_25(
               _jvm_bridge_24(_jvm_bridge_23(_jvm_bridge_22(_jvm_bridge_21(new ItemBuilder(Material.LEATHER_HORSE_ARMOR), var2), var3)), var0)
            );
            ItemMeta var5 = var4.getItemMeta();
            CustomModelDataComponent var6 = var5.getCustomModelDataComponent();
            var6.setFloats(List.of(2.0F));
            var5.setCustomModelDataComponent(var6);
            var5.setEnchantmentGlintOverride(var1);
            var4.setItemMeta(var5);
            return var4;
         case 2039025898:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _jvm_bridge_13(ClanSetting var0) {
      return var0.glowAccess();
   }

   private static ClansConfig _jvm_bridge_14(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static boolean _jvm_bridge_15(ClansConfig var0) {
      return var0.isClanGlowEnabled();
   }

   private static Predicate _jvm_bridge_16(String var0) {
      return _lambda_bridge_5(var0);
   }

   private static boolean _jvm_bridge_17(Player var0, Clan var1, ClanPlayerManager var2, String var3) {
      return kolbasa0351627498(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_18(Fun var0, Player var1) {
      return var0.cooldown(var1);
   }

   private static Predicate _jvm_bridge_19(String var0) {
      return GlowMenuSupport::kolbasa0947812536;
   }

   private static void _native_clinit_20() {
      _c_13d340 = new String[6];
      _b_26cd3 = new byte[6][];
      _str_chunk_0();
      _sec_9e3a46();
   }

   private static ItemBuilder _jvm_bridge_21(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_22(ItemBuilder var0, List var1) {
      return var0.lore(var1);
   }

   private static ItemBuilder _jvm_bridge_23(ItemBuilder var0) {
      return var0.hideFlags();
   }

   private static ItemBuilder _jvm_bridge_24(ItemBuilder var0, Color var1) {
      return var0.setLeatherColor(var1);
   }

   private static ItemStack _jvm_bridge_25(ItemBuilder var0) {
      return var0.build();
   }
}
