package t.me.bruhstudio.bruhfunclan.theme;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import me.arial.api.menu.Menu;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;

public final class ThemedMenuContent {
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
   private static String[] _c_eed035;
   private static byte[][] _b_aac00f;

   private ThemedMenuContent() {
   }

   public static ItemStack item(Player var0, ItemStack var1) {
      return _native_api_16(var0, var1);
   }

   public static ItemStack item(Menu var0, Player var1, ItemStack var2) {
      return _native_api_17(var0, var1, var2);
   }

   private static ItemStack item(Player var0, ItemStack var1, boolean var2) {
      return _native_api_18(var0, var1, var2);
   }

   private static Component renderLine(Player var0, Component var1, boolean var2) {
      return _native_api_19(var0, var1, var2);
   }

   private static Component noItalic(Component var0) {
      return _native_api_20(var0);
   }

   private static boolean hasToken(Component var0) {
      return _native_api_21(var0);
   }

   public static void setItem(Menu var0, int var1, ItemStack var2) {
      _native_api_22(var0, var1, var2);
   }

   public static void render(Menu var0, Player var1) {
      _native_api_23(var0, var1);
   }

   private static Function _lambda_bridge_10() {
      return _jvm_bridge_25();
   }

   private static Runnable _lambda_bridge_11(Menu var0, int var1, ItemStack var2) {
      switch ((7905 * 7906 & 1) != 0 ? 860335244 : -612258589) {
         case -612258589:
            return _jvm_bridge_26(var0, var1, var2);
         case 860335244:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_fecd8a() {
   }

   static {
      _native_clinit_27();
   }

   private static String _str_906b68(int var0, int var1) {
      String var2 = _c_eed035[var0];
      switch (var2 != null ? -1194274193 : 207859929) {
         case -1194274193:
            return var2;
         case 207859929:
            byte[] var3 = _b_aac00f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -109,
               -13,
               64,
               9,
               105,
               -108,
               94,
               -58,
               -125,
               -29,
               56,
               -63,
               4,
               -105,
               -56,
               -71,
               -59,
               111,
               -62,
               -110,
               117,
               118,
               99,
               -115,
               -1,
               43,
               -105,
               50,
               -19,
               -103,
               -42,
               34
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -186237798 : 1546258301) {
                  case -186237798:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-675271814) {
                        case -675271814:
                           continue;
                        default:
                           throw null;
                     }
                  case 1546258301:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_eed035[var0] = var7;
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
      _b_aac00f[0] = new byte[]{105, -76, -18, 69, -48, -58, -5, -122, 54, -1, -101, -116, -92, -63};
      _b_aac00f[1] = new byte[]{21, 58, 52, -40, -9, 89, 126, 23, 5, 63, 93, 30, -98, 86, -68, 120, 13, -95, -93, 67, -15, -85, 17, 80};
      _b_aac00f[2] = new byte[]{-66, 66, -108, 105, 7, 55, -100, -92, -13};
      _b_aac00f[3] = new byte[]{-79, -96, 75, -97, 4, -54, 86};
      _b_aac00f[4] = new byte[]{-57, 19, 54, 57, 41};
      _b_aac00f[5] = new byte[]{35, 99, -23, 95, -39, 5};
   }

   private static ItemStack _native_api_16(Player var0, ItemStack var1) {
      switch ((4445 * 4446 & 1) != 0 ? -1979880294 : -550413422) {
         case -1979880294:
            throw null;
         case -550413422:
            return _jvm_bridge_28(var0, var1, ((2119856380 ^ 2119856380) != 0));
         default:
            throw null;
      }
   }

   private static ItemStack _native_api_17(Menu var0, Player var1, ItemStack var2) {
      switch ((723 * 724 & 1) != 0 ? -2092847856 : 968922280) {
         case -2092847856:
            throw null;
         case 968922280:
            return _jvm_bridge_29(
               var1,
               var2,
               Boolean.TRUE
                  .equals(
                     var0.getData(
                        new String(
                           new char[]{
                              (char)('\ue59a' ^ '\ue5fd'),
                              (char)('갃' ^ '걯'),
                              (char)('ꠣ' ^ 'ꡌ'),
                              (char)('迃' ^ '辴'),
                              (char)('餙' ^ '餴'),
                              (char)(31463 ^ 31374),
                              (char)(14921 ^ 14909),
                              (char)('냁' ^ '낤'),
                              (char)(8042 ^ 7943),
                              (char)(29215 ^ 29292)
                           }
                        )
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private static ItemStack _native_api_18(Player var0, ItemStack var1, boolean var2) {
      switch ((4812 * 4813 & 1) != 0 ? -2048193300 : 992208400) {
         case -2048193300:
            throw null;
         case 992208400:
            switch (var1 != null ? -1861822305 : -679106211) {
               case -1861822305:
                  switch (var1.hasItemMeta() ? -2079944424 : -296782467) {
                     case -2079944424:
                        ItemMeta var3 = var1.getItemMeta();
                        int var4 = -16805367 + 16805367;
                        switch (var1.getType() == Material.PLAYER_HEAD ? -1015723856 : -467196633) {
                           case -1015723856:
                              switch (!var3.hasCustomModelData() ? 400600119 : 2063068841) {
                                 case 400600119:
                                    CustomModelDataComponent var5 = var3.getCustomModelDataComponent();
                                    var5.setFloats(List.of(3.0F));
                                    var3.setCustomModelDataComponent(var5);
                                    var4 = -156004217 + 156004218;
                                 case 2063068841:
                                    break;
                                 default:
                                    throw null;
                              }
                           case -467196633:
                              switch (var3.hasDisplayName() ? -538614876 : 871990666) {
                                 case -538614876:
                                    Component var9 = var3.displayName();
                                    Component var6 = _jvm_bridge_30(var0, var9, var2);
                                    switch (!var6.equals(var9) ? 343673466 : 988707356) {
                                       case 343673466:
                                          var3.displayName(var6);
                                          var4 = (75899164 ^ -75899163) + ((75899164 & -75899163) << 1);
                                       case 988707356:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 871990666:
                                    switch (var3.hasLore() ? -1072479202 : 1314347663) {
                                       case -1072479202:
                                          ArrayList var10 = new ArrayList();
                                          Iterator var12 = var3.lore().iterator();

                                          label114:
                                          while (true) {
                                             switch (var12.hasNext() ? 1475211004 : -1517240120) {
                                                case -1517240120:
                                                   switch (var4 != 0 ? 32053483 : -612251112) {
                                                      case -612251112:
                                                         break label114;
                                                      case 32053483:
                                                         var3.lore(var10);
                                                         break label114;
                                                      default:
                                                         throw null;
                                                   }
                                                case 1475211004:
                                                   Component var7 = (Component)var12.next();
                                                   Component var8 = _jvm_bridge_31(var0, var7, var2);

                                                   int var10001 = switch (!var8.equals(var7) ? -577292961 : 1226262423) {
                                                      case -577292961 -> {
                                                         yield 2131059647 ^ 2131059646;
                                                         switch (-505861618) {
                                                            case -505861618:
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      case 1226262423 -> (155035112 ^ -155035112) + ((155035112 & -155035112) << 1);
                                                      default -> throw null;
                                                   };

                                                   var4 |= var10001;
                                                   var10.add(var8);
                                                   switch (751079202) {
                                                      case 751079202:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          }
                                       case 1314347663:
                                          break;
                                       default:
                                          throw null;
                                    }

                                    switch (var4 == 0 ? 892773912 : 604477413) {
                                       case 604477413:
                                          ItemStack var11 = var1.clone();
                                          var11.setItemMeta(var3);
                                          return var11;
                                       case 892773912:
                                          return var1;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -296782467:
                        break;
                     default:
                        throw null;
                  }
               case -679106211:
                  return var1;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Component _native_api_19(Player var0, Component var1, boolean var2) {
      switch ((2079 * 2080 & 1) != 0 ? -962308079 : 496542692) {
         case -962308079:
            throw null;
         case 496542692:
            Component var3 = switch (_jvm_bridge_32(var1) ? 2036828716 : -869175762) {
               case -869175762 -> var1;
               case 2036828716 -> {
                  yield _jvm_bridge_33(var0, var1);
                  switch (802970480) {
                     case 802970480:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };

            return switch (var2 ? -1787576812 : -1158917196) {
               case -1787576812 -> {
                  yield _jvm_bridge_34(var3);
                  switch (-2122468225) {
                     case -2122468225:
                     default:
                        throw null;
                  }
               }
               case -1158917196 -> var3;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private static Component _native_api_20(Component var0) {
      switch ((2046 * 2047 & 1) != 0 ? 1164773900 : -84575533) {
         case -84575533:
            return var0.decoration(TextDecoration.ITALIC, (((43651507 ^ -43651507) + ((43651507 & -43651507) << 1)) != 0))
               .children(var0.children().stream().map(_jvm_bridge_35()).toList());
         case 1164773900:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_21(Component var0) {
      switch ((6290 * 6291 & 1) != 0 ? 942412467 : -1997988398) {
         case -1997988398:
            return _jvm_bridge_36()
               .serialize(var0)
               .contains(
                  new String(
                     new char[]{
                        (char)('휯' ^ '휊'),
                        (char)('\ue5f8' ^ '\ue59a'),
                        (char)('\ue38c' ^ '\ue3fe'),
                        (char)('뉒' ^ '눧'),
                        (char)('鼽' ^ '齕'),
                        (char)(31716 ^ 31618),
                        (char)('\uee82' ^ '\ueef7'),
                        (char)(18028 ^ 17922),
                        (char)('\uda32' ^ '\uda41'),
                        (char)('ꦈ' ^ 'ꧭ'),
                        (char)('陃' ^ '阷'),
                        (char)(24895 ^ 24907),
                        (char)(24349 ^ 24436),
                        (char)('\ue85d' ^ '\ue833'),
                        (char)(25235 ^ 25332),
                        (char)('貟' ^ '賬'),
                        (char)('덐' ^ '댏'),
                        (char)(24732 ^ 24808),
                        (char)(8882 ^ 8922),
                        (char)(6374 ^ 6275),
                        (char)(17015 ^ 16922),
                        (char)('햨' ^ '헍'),
                        (char)(30045 ^ 29954)
                     }
                  )
               );
         case 942412467:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_22(Menu var0, int var1, ItemStack var2) {
      switch ((6707 * 6708 & 1) != 0 ? -1884415219 : 1633538995) {
         case -1884415219:
            throw null;
         case 1633538995:
            switch (!Bukkit.isPrimaryThread() ? -2024321178 : 394102925) {
               case -2024321178:
                  Bukkit.getScheduler().runTask(_jvm_bridge_37(), _jvm_bridge_38(var0, var1, var2));
                  switch (2019655671) {
                     case 2019655671:
                        return;
                     default:
                        throw null;
                  }
               case 394102925:
                  Player var3 = (Player)var0.getData(
                     new String(
                        new char[]{
                           (char)('쐋' ^ '쑿'),
                           (char)(13965 ^ 14053),
                           (char)('鱌' ^ '鰩'),
                           (char)('쌣' ^ '썎'),
                           (char)(29513 ^ 29484),
                           (char)('꣪' ^ '\ua8c7'),
                           (char)(25307 ^ 25261),
                           (char)(8026 ^ 7987),
                           (char)(4689 ^ 4660),
                           (char)('\ude5a' ^ '\ude2d'),
                           (char)(30286 ^ 30251),
                           (char)(22640 ^ 22530)
                        }
                     ),
                     (Player)null
                  );

                  var0.getInventory().setItem(var1, switch (var3 == null ? 1080159563 : -278787452) {
                     case -278787452 -> _jvm_bridge_39(var0, var3, var2);
                     case 1080159563 -> {
                        yield var2;
                        switch (-823673612) {
                           case -823673612:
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
         default:
            throw null;
      }
   }

   private static void _native_api_23(Menu var0, Player var1) {
      switch ((5644 * 5645 & 1) != 0 ? -1231885931 : -1087150704) {
         case -1231885931:
            throw null;
         case -1087150704:
            switch (Boolean.TRUE
                  .equals(
                     var0.getData(
                        new String(
                           new char[]{
                              (char)(17781 ^ 17665),
                              (char)('讥' ^ '词'),
                              (char)(29236 ^ 29265),
                              (char)(5109 ^ 5016),
                              (char)(5872 ^ 5781),
                              (char)(22925 ^ 22944),
                              (char)('휘' ^ '흱'),
                              (char)(13778 ^ 13734),
                              (char)('\ue073' ^ '\ue016'),
                              (char)(12459 ^ 12486),
                              (char)('\ud977' ^ '\ud904')
                           }
                        )
                     )
                  )
               ? -18379034
               : 464603385) {
               case -18379034:
                  var0.setData(
                     new String(
                        new char[]{
                           (char)(10868 ^ 10752),
                           (char)(25736 ^ 25824),
                           (char)('葜' ^ '萹'),
                           (char)('\udb75' ^ '\udb18'),
                           (char)(12330 ^ 12367),
                           (char)(24031 ^ 24050),
                           (char)(28523 ^ 28445),
                           (char)(6060 ^ 6085),
                           (char)('鍴' ^ '錑'),
                           (char)(30716 ^ 30603),
                           (char)(32256 ^ 32357),
                           (char)(24625 ^ 24643)
                        }
                     ),
                     var1
                  );
                  Inventory var2 = var0.getInventory();
                  int var3 = -148445180 + 148445180;

                  while (true) {
                     switch (var3 < var2.getSize() ? -2077171059 : -444004083) {
                        case -2077171059:
                           ItemStack var4 = var2.getItem(var3);
                           ItemStack var5 = _jvm_bridge_40(var0, var1, var4);
                           switch (var5 != var4 ? -1212487300 : -1790001057) {
                              case -1212487300:
                                 var2.setItem(var3, var5);
                              case -1790001057:
                                 var3++;
                                 switch (-735669277) {
                                    case -735669277:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -444004083:
                           return;
                        default:
                           throw null;
                     }
                  }
               case 464603385:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_24(Menu var0, int var1, ItemStack var2) {
      switch ((1477 * 1478 & 1) != 0 ? 878821720 : -1371663240) {
         case -1371663240:
            _jvm_bridge_41(var0, var1, var2);
            return;
         case 878821720:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_25() {
      return ThemedMenuContent::noItalic;
   }

   private static Runnable _jvm_bridge_26(Menu var0, int var1, ItemStack var2) {
      return () -> _native_api_24(var0, var1, var2);
   }

   private static void _native_clinit_27() {
      _c_eed035 = new String[6];
      _b_aac00f = new byte[6][];
      _str_chunk_0();
      _sec_fecd8a();
   }

   private static ItemStack _jvm_bridge_28(Player var0, ItemStack var1, boolean var2) {
      return item(var0, var1, var2);
   }

   private static ItemStack _jvm_bridge_29(Player var0, ItemStack var1, boolean var2) {
      return item(var0, var1, var2);
   }

   private static Component _jvm_bridge_30(Player var0, Component var1, boolean var2) {
      return renderLine(var0, var1, var2);
   }

   private static Component _jvm_bridge_31(Player var0, Component var1, boolean var2) {
      return renderLine(var0, var1, var2);
   }

   private static boolean _jvm_bridge_32(Component var0) {
      return hasToken(var0);
   }

   private static Component _jvm_bridge_33(Player var0, Component var1) {
      return ThemeMessages.renderComponent(var0, var1);
   }

   private static Component _jvm_bridge_34(Component var0) {
      return noItalic(var0);
   }

   private static Function _jvm_bridge_35() {
      return _lambda_bridge_10();
   }

   private static PlainTextComponentSerializer _jvm_bridge_36() {
      return PlainTextComponentSerializer.plainText();
   }

   private static ClansPlugin _jvm_bridge_37() {
      return ClansPlugin.getInstance();
   }

   private static Runnable _jvm_bridge_38(Menu var0, int var1, ItemStack var2) {
      return _lambda_bridge_11(var0, var1, var2);
   }

   private static ItemStack _jvm_bridge_39(Menu var0, Player var1, ItemStack var2) {
      return item(var0, var1, var2);
   }

   private static ItemStack _jvm_bridge_40(Menu var0, Player var1, ItemStack var2) {
      return item(var0, var1, var2);
   }

   private static void _jvm_bridge_41(Menu var0, int var1, ItemStack var2) {
      setItem(var0, var1, var2);
   }
}
