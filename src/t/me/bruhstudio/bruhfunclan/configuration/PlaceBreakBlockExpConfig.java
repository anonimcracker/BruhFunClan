package t.me.bruhstudio.bruhfunclan.configuration;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.configuration.Config;
import me.arial.util.MaterialCompat;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;

public class PlaceBreakBlockExpConfig extends Config {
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
   private static String[] _c_4cf9a2;
   private static byte[][] _b_38adc0;

   public PlaceBreakBlockExpConfig(Plugin var1) {
      super(
         var1,
         new String(
            new char[]{
               (char)('蒀' ^ '蓐'),
               (char)(24805 ^ 24713),
               (char)('ꎷ' ^ 'ꏖ'),
               (char)(19266 ^ 19233),
               (char)('轫' ^ '輎'),
               (char)('\ud87e' ^ '\ud83c'),
               (char)('릉' ^ '맻'),
               (char)(18085 ^ 18112),
               (char)(27819 ^ 27850),
               (char)('遻' ^ '逐'),
               (char)(22022 ^ 22084),
               (char)(31089 ^ 31005),
               (char)('韪' ^ '鞅'),
               (char)(17601 ^ 17570),
               (char)(26719 ^ 26676),
               (char)(17129 ^ 17068),
               (char)('頢' ^ '顚'),
               (char)('镾' ^ '锎')
            }
         )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_12();
   }

   @Override
   protected void checkDefault() {
      this._native_api_13();
   }

   public Map<Material, String> getPlaceExpMap() {
      return this._native_api_14();
   }

   public Map<Material, String> getBreakExpMap() {
      return this._native_api_15();
   }

   public List<String> getBlackListWorlds() {
      return this._native_api_16();
   }

   private static void _sec_ebdd90() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_69d3a8(int var0, int var1) {
      String var2 = _c_4cf9a2[var0];
      switch (var2 != null ? -739407922 : 1705367799) {
         case -739407922:
            return var2;
         case 1705367799:
            byte[] var3 = _b_38adc0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -60,
               63,
               89,
               -75,
               45,
               -113,
               88,
               -101,
               -29,
               -30,
               63,
               43,
               -16,
               85,
               71,
               44,
               60,
               -52,
               119,
               24,
               -126,
               -21,
               -127,
               -104,
               8,
               -10,
               120,
               -8,
               -42,
               -9,
               96,
               -75
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -586646244 : -2084373689) {
                  case -2084373689:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4cf9a2[var0] = var7;
                     return var7;
                  case -586646244:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1974300554) {
                        case -1974300554:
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
      _b_38adc0[0] = new byte[]{110, -123, 3, -99, -85, 35, 0, -122, 113, 74};
      _b_38adc0[1] = new byte[]{-18, -88, 52, 37, 14, 7, 116};
      _b_38adc0[2] = new byte[]{19, -51, 122, -108, -7, 119, 109, -25, 106, 25, 5, 25, 108};
      _b_38adc0[3] = new byte[]{114, -95, -78, 114, -104, 27, -91, 1, 25, 107, -55, -3, 3};
      _b_38adc0[4] = new byte[]{76, 19, -41, -59, -26, -74, -35, -25, 36, -107, -68, 90, 34, 104};
      _b_38adc0[5] = new byte[]{100, -95, 13, -90, -107, 21, 88, -120, 67, 105, 122, 54, 76, -61, 19, 47, -46, 85, 54, 11, 32, 97, -45, -121};
      _b_38adc0[6] = new byte[]{-80, 62, 81, 24, 26, -100, 70, 52, -54};
      _b_38adc0[7] = new byte[]{8, -103, -116, -18, -82, 36, -114};
      _b_38adc0[8] = new byte[]{-106, 93, -75, 72, 107};
      _b_38adc0[9] = new byte[]{24, -114, -21, 63, -15, 63};
   }

   private void _native_api_12() {
   }

   private void _native_api_13() {
      switch ((2887 * 2888 & 1) != 0 ? -677656175 : 1978617267) {
         case -677656175:
            throw null;
         case 1978617267:
            _jvm_bridge_18(
               this,
               new String(
                  new char[]{
                     (char)(8094 ^ 8188),
                     (char)(25332 ^ 25240),
                     (char)('轛' ^ '輺'),
                     (char)('씵' ^ '앖'),
                     (char)(25492 ^ 25599),
                     (char)(17244 ^ 17200),
                     (char)(29722 ^ 29811),
                     (char)('蘇' ^ '虴'),
                     (char)(7234 ^ 7222),
                     (char)(27654 ^ 27691),
                     (char)(25501 ^ 25578),
                     (char)(22853 ^ 22826),
                     (char)('鄩' ^ '酛'),
                     (char)(31502 ^ 31586),
                     (char)(10410 ^ 10446),
                     (char)('ꈓ' ^ 'ꉠ')
                  }
               ),
               List.of(
                  new String(
                     new char[]{
                        (char)(14591 ^ 14522),
                        (char)(8338 ^ 8426),
                        (char)(21334 ^ 21303),
                        (char)(24159 ^ 24114),
                        (char)('쟬' ^ '잜'),
                        (char)('鶣' ^ '鷏'),
                        (char)('됩' ^ '둌'),
                        (char)('\ue5df' ^ '\ue588'),
                        (char)(18020 ^ 17931),
                        (char)('꽰' ^ '꼂'),
                        (char)('鱥' ^ '鰉'),
                        (char)('鞋' ^ '韯')
                     }
                  ),
                  _str_69d3a8(0, 1832242686)
               )
            );
            Material[] var1 = Material.values();
            int var2 = var1.length;
            int var3 = (64815875 ^ -64815875) + ((64815875 & -64815875) << 1);

            while (true) {
               switch (var3 < var2 ? -1778649603 : 1635306690) {
                  case -1778649603:
                     Material var4 = var1[var3];
                     switch (var4.isBlock() ? 1361793134 : 247442338) {
                        case 1361793134:
                           switch (!var4.isLegacy() ? -1945118960 : 361898436) {
                              case -1945118960:
                                 String var5 = var4.name();
                                 _jvm_bridge_19(
                                    this,
                                    _str_69d3a8(1, -217908408) + var5 + _str_69d3a8(2, 1364957177),
                                    (30899184 ^ -30899179) + ((30899184 & -30899179) << 1)
                                 );
                                 var5 = var4.name();
                                 _jvm_bridge_20(this, _str_69d3a8(1, -217908408) + var5 + _str_69d3a8(3, -1215038568), -12681284 ^ -12681287);
                              case 361898436:
                                 break;
                              default:
                                 throw null;
                           }
                        case 247442338:
                           var3++;
                           switch (-1029115073) {
                              case -1029115073:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1635306690:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Map<Material, String> _native_api_14() {
      switch ((5174 * 5175 & 1) != 0 ? -326932371 : -764280239) {
         case -764280239:
            HashMap var1 = new HashMap();
            switch (this.config
                     .getConfigurationSection(
                        new String(
                           new char[]{
                              (char)('\ud7ff' ^ '힝'),
                              (char)(19475 ^ 19583),
                              (char)(19445 ^ 19354),
                              (char)('\uda03' ^ '\uda60'),
                              (char)(11091 ^ 11064),
                              (char)('죌' ^ '좿')
                           }
                        )
                     )
                  == null
               ? -2040284962
               : -1022086206) {
               case -2040284962:
                  return var1;
               case -1022086206:
                  Iterator var2 = this.config
                     .getConfigurationSection(
                        new String(
                           new char[]{
                              (char)(4966 ^ 4868),
                              (char)(14608 ^ 14716),
                              (char)('쇌' ^ '솣'),
                              (char)(20768 ^ 20803),
                              (char)(14176 ^ 14091),
                              (char)('\uda9c' ^ '\udaef')
                           }
                        )
                     )
                     .getKeys(((-232662176 ^ -232662176) != 0))
                     .iterator();

                  while (true) {
                     switch (var2.hasNext() ? -394192080 : -1195344336) {
                        case -1195344336:
                           return var1;
                        case -394192080:
                           String var3 = (String)var2.next();
                           Material var4 = _jvm_bridge_21(var3);
                           label43:
                           switch (var4 == null ? 1271039979 : -2133124239) {
                              case -2133124239:
                                 String var5 = this.config.getString(_str_69d3a8(1, -217908408) + var3 + _str_69d3a8(2, 1364957177));
                                 var1.put(var4, var5);
                                 break;
                              case 1271039979:
                                 Bukkit.getLogger()
                                    .warning(
                                       new String(
                                             new char[]{
                                                (char)(8999 ^ 9074),
                                                (char)('벢' ^ '볌'),
                                                (char)(5614 ^ 5509),
                                                (char)(13480 ^ 13510),
                                                (char)(8673 ^ 8590),
                                                (char)(24507 ^ 24524),
                                                (char)('閹' ^ '闗'),
                                                (char)(11863 ^ 11895),
                                                (char)('긆' ^ '깫'),
                                                (char)('햜' ^ '헽'),
                                                (char)('뱁' ^ '밵'),
                                                (char)('쳕' ^ '첰'),
                                                (char)(19448 ^ 19338),
                                                (char)('맺' ^ '릓'),
                                                (char)(11732 ^ 11701),
                                                (char)(14844 ^ 14736),
                                                (char)(17228 ^ 17260),
                                                (char)('蟌' ^ '螥'),
                                                (char)('\ude1f' ^ '\ude71'),
                                                (char)(27841 ^ 27873),
                                                (char)('鵞' ^ '鴎'),
                                                (char)('ꨘ' ^ 'ꩴ'),
                                                (char)('펂' ^ '폣'),
                                                (char)('蛻' ^ '蚘'),
                                                (char)(15531 ^ 15566),
                                                (char)(19648 ^ 19586),
                                                (char)(9455 ^ 9373),
                                                (char)('鈴' ^ '鉑'),
                                                (char)('\udccb' ^ '\udcaa'),
                                                (char)('騵' ^ '驞'),
                                                (char)('賽' ^ '貿'),
                                                (char)('뷕' ^ '붹'),
                                                (char)(15740 ^ 15635),
                                                (char)(11144 ^ 11243),
                                                (char)(7634 ^ 7609),
                                                (char)(5020 ^ 5081),
                                                (char)('\udcfc' ^ '\udc84'),
                                                (char)(6238 ^ 6190),
                                                (char)('ꞃ' ^ 'Ɬ'),
                                                (char)(17351 ^ 17342),
                                                (char)(28125 ^ 28080),
                                                (char)(26244 ^ 26344),
                                                (char)('팒' ^ '패'),
                                                (char)('밣' ^ '밃')
                                             }
                                          )
                                          + var3
                                    );
                                 switch (303009307) {
                                    case 303009307:
                                       break label43;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           switch (1376610009) {
                              case 1376610009:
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
         case -326932371:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Material, String> _native_api_15() {
      switch ((7307 * 7308 & 1) != 0 ? -807184284 : -770194789) {
         case -807184284:
            throw null;
         case -770194789:
            HashMap var1 = new HashMap();
            switch (this.config
                     .getConfigurationSection(
                        new String(
                           new char[]{
                              (char)(23981 ^ 24015),
                              (char)('슥' ^ '싉'),
                              (char)(26344 ^ 26247),
                              (char)(22077 ^ 22110),
                              (char)('\ued3a' ^ '\ued51'),
                              (char)('쇄' ^ '솷')
                           }
                        )
                     )
                  == null
               ? 1332862070
               : 1746475278) {
               case 1332862070:
                  return var1;
               case 1746475278:
                  Iterator var2 = this.config
                     .getConfigurationSection(
                        new String(
                           new char[]{(char)('퓓' ^ '풱'), (char)('鍞' ^ '録'), (char)('쌭' ^ '썂'), (char)(9385 ^ 9418), (char)(9048 ^ 9011), (char)('였' ^ '왳')}
                        )
                     )
                     .getKeys((((171837432 ^ -171837432) + ((171837432 & -171837432) << 1)) != 0))
                     .iterator();

                  while (true) {
                     switch (var2.hasNext() ? -1001328063 : 212686923) {
                        case -1001328063:
                           String var3 = (String)var2.next();
                           Material var4 = _jvm_bridge_22(var3);
                           label43:
                           switch (var4 == null ? -530580240 : 1237804841) {
                              case -530580240:
                                 Bukkit.getLogger()
                                    .warning(
                                       new String(
                                             new char[]{
                                                (char)('轀' ^ '輕'),
                                                (char)('鱋' ^ '鰥'),
                                                (char)('\uef3f' ^ '\uef54'),
                                                (char)(6209 ^ 6191),
                                                (char)(7996 ^ 8019),
                                                (char)(30846 ^ 30729),
                                                (char)(24764 ^ 24786),
                                                (char)(16022 ^ 16054),
                                                (char)('훸' ^ '횕'),
                                                (char)('鐐' ^ '鑱'),
                                                (char)(12953 ^ 13037),
                                                (char)(31090 ^ 30999),
                                                (char)('逼' ^ '過'),
                                                (char)('흅' ^ '휬'),
                                                (char)(5865 ^ 5768),
                                                (char)(24937 ^ 24837),
                                                (char)(13961 ^ 13993),
                                                (char)(24352 ^ 24393),
                                                (char)(6777 ^ 6679),
                                                (char)(9744 ^ 9776),
                                                (char)(6252 ^ 6204),
                                                (char)(22127 ^ 22019),
                                                (char)('\udbfb' ^ '\udb9a'),
                                                (char)('莡' ^ '菂'),
                                                (char)('藧' ^ '薂'),
                                                (char)(24891 ^ 24953),
                                                (char)(14649 ^ 14667),
                                                (char)('ꌜ' ^ 'ꍹ'),
                                                (char)(26553 ^ 26584),
                                                (char)('ꑸ' ^ 'ꐓ'),
                                                (char)('魭' ^ '鬯'),
                                                (char)('롐' ^ '렼'),
                                                (char)(26918 ^ 26953),
                                                (char)('닁' ^ '늢'),
                                                (char)(8807 ^ 8716),
                                                (char)(10047 ^ 10106),
                                                (char)(18703 ^ 18807),
                                                (char)(30831 ^ 30751),
                                                (char)(24293 ^ 24267),
                                                (char)(14467 ^ 14586),
                                                (char)(9423 ^ 9378),
                                                (char)('묌' ^ '뭠'),
                                                (char)(31649 ^ 31643),
                                                (char)(28820 ^ 28852)
                                             }
                                          )
                                          + var3
                                    );
                                 switch (-1766258973) {
                                    case -1766258973:
                                       break label43;
                                    default:
                                       throw null;
                                 }
                              case 1237804841:
                                 String var5 = this.config.getString(_str_69d3a8(1, -217908408) + var3 + _str_69d3a8(3, -1215038568));
                                 var1.put(var4, var5);
                                 break;
                              default:
                                 throw null;
                           }

                           switch (1242156590) {
                              case 1242156590:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 212686923:
                           return var1;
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

   private List<String> _native_api_16() {
      switch ((9192 * 9193 & 1) != 0 ? 649487823 : 1764339545) {
         case 649487823:
            throw null;
         case 1764339545:
            ArrayList var1 = new ArrayList();

            return (List<String>)(switch (this.config
                     .getList(
                        new String(
                           new char[]{
                              (char)(19349 ^ 19447),
                              (char)(10227 ^ 10143),
                              (char)(29496 ^ 29529),
                              (char)('酒' ^ '鄱'),
                              (char)(15773 ^ 15862),
                              (char)(31052 ^ 31008),
                              (char)(27753 ^ 27648),
                              (char)('툢' ^ '퉑'),
                              (char)(10570 ^ 10558),
                              (char)('\ua638' ^ 'ꘕ'),
                              (char)('쳪' ^ '첝'),
                              (char)('鲛' ^ '鳴'),
                              (char)('銳' ^ '鋁'),
                              (char)(24482 ^ 24526),
                              (char)(12499 ^ 12471),
                              (char)(17574 ^ 17621)
                           }
                        )
                     )
                  == null
               ? -1484831560
               : 779526584) {
               case -1484831560 -> {
                  yield var1;
                  switch (-101553216) {
                     case -101553216:
                     default:
                        throw null;
                  }
               }
               case 779526584 -> this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('郫' ^ '邉'),
                        (char)(31003 ^ 31095),
                        (char)('꺼' ^ '껝'),
                        (char)(28786 ^ 28689),
                        (char)('蔥' ^ '蕎'),
                        (char)(15221 ^ 15129),
                        (char)(31938 ^ 31915),
                        (char)(13651 ^ 13600),
                        (char)(23142 ^ 23058),
                        (char)('베' ^ '벍'),
                        (char)(22706 ^ 22725),
                        (char)(16085 ^ 16058),
                        (char)('顛' ^ '頩'),
                        (char)('ꓡ' ^ '\ua48d'),
                        (char)('鶭' ^ '鷉'),
                        (char)('뜡' ^ '띒')
                     }
                  )
               );
               default -> throw null;
            });
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_4cf9a2 = new String[10];
      _b_38adc0 = new byte[10][];
      _str_chunk_0();
      _sec_ebdd90();
   }

   private static void _jvm_bridge_18(PlaceBreakBlockExpConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_19(PlaceBreakBlockExpConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_20(PlaceBreakBlockExpConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static Material _jvm_bridge_21(String var0) {
      return MaterialCompat.matchMaterial(var0);
   }

   private static Material _jvm_bridge_22(String var0) {
      return MaterialCompat.matchMaterial(var0);
   }
}
