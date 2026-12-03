package t.me.bruhstudio.bruhfunclan.configuration;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.configuration.Config;
import org.bukkit.entity.EntityType;
import org.bukkit.plugin.Plugin;

public class KillEntityExpConfig extends Config {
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
   private static String[] _c_e3a55b;
   private static byte[][] _b_187ccd;

   public KillEntityExpConfig(Plugin var1) {
      super(
         var1,
         new String(
            new char[]{
               (char)(12890 ^ 12817),
               (char)(15022 ^ 15047),
               (char)(9698 ^ 9614),
               (char)('뜧' ^ '띋'),
               (char)(16507 ^ 16446),
               (char)(8496 ^ 8542),
               (char)(29216 ^ 29268),
               (char)(13259 ^ 13218),
               (char)('腨' ^ '脜'),
               (char)(17187 ^ 17242),
               (char)('黁' ^ '麄'),
               (char)(32698 ^ 32706),
               (char)('켟' ^ '콯')
            }
         )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_13();
   }

   @Override
   protected void checkDefault() {
      this._native_api_14();
   }

   public Map<EntityType, String> getKillExpMap() {
      return this._native_api_15();
   }

   public static EntityType resolveEntityType(String var0) {
      return _native_api_16(var0);
   }

   private void migrateEntityName(String var1) {
      this._native_api_17(var1);
   }

   public List<String> getBlackListWorlds() {
      return this._native_api_18();
   }

   private static void _sec_6ef621() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_76c778(int var0, int var1) {
      String var2 = _c_e3a55b[var0];
      switch (var2 != null ? 857883482 : 818514786) {
         case 818514786:
            byte[] var3 = _b_187ccd[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               81, -103, 21, 3, 110, 2, 93, 102, -68, -8, -96, 79, -99, 18, 15, 31, -21, 30, -38, 80, -88, -127, -16, 104, 124, -93, -3, 17, -127, 27, 91, 63
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1760642845 : -1457395307) {
                  case -1457395307:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e3a55b[var0] = var7;
                     return var7;
                  case 1760642845:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (935480004) {
                        case 935480004:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 857883482:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_187ccd[0] = new byte[]{57, -32, -73, 11, 25, 97, -29, 107, -58, -105, 30, 88};
      _b_187ccd[1] = new byte[]{-5, 21, -100, -118, -38, -127, -43};
      _b_187ccd[2] = new byte[]{79, 65, -63, 22, 97, -35, -104, 105, -23};
      _b_187ccd[3] = new byte[]{30, -23, 36, -11, 99, 52, 96, -124, -83};
      _b_187ccd[4] = new byte[]{16, 104, 119, 108, 35, -6, 63, 18, -21, 10};
      _b_187ccd[5] = new byte[]{-1, -80, -105, 49, -125, 62, -44, 88, 93, -118, 47, 124, 105, 42};
      _b_187ccd[6] = new byte[]{-3, -92, -33, -97, -38, 59, -61, -6, 16, -48, 123, -35, 45, 39, -59, -109, 9, 36, 5, -52, 6, -88, 60, -8};
      _b_187ccd[7] = new byte[]{78, 55, 18, 101, 50, -66, 76, 2, -2};
      _b_187ccd[8] = new byte[]{-85, -113, 58, -41, -37, 25, 113};
      _b_187ccd[9] = new byte[]{124, -18, 117, -83, 87};
      _b_187ccd[10] = new byte[]{99, -45, -67, 5, 92, 73};
   }

   private void _native_api_13() {
   }

   private void _native_api_14() {
      switch ((6685 * 6686 & 1) != 0 ? -583868723 : 1977808476) {
         case -583868723:
            throw null;
         case 1977808476:
            _jvm_bridge_20(
               this,
               new String(
                  new char[]{
                     (char)(18032 ^ 17938),
                     (char)(22812 ^ 22896),
                     (char)(9782 ^ 9815),
                     (char)('\ue984' ^ '\ue9e7'),
                     (char)(18818 ^ 18921),
                     (char)('\udf25' ^ '\udf49'),
                     (char)(6055 ^ 6094),
                     (char)(14344 ^ 14459),
                     (char)(10838 ^ 10786),
                     (char)(32478 ^ 32499),
                     (char)(27882 ^ 27805),
                     (char)(30576 ^ 30495),
                     (char)('蹋' ^ '踹'),
                     (char)('鈷' ^ '鉛'),
                     (char)(16314 ^ 16350),
                     (char)(10585 ^ 10538)
                  }
               ),
               List.of(
                  new String(
                     new char[]{
                        (char)('\ue29f' ^ '\ue2da'),
                        (char)('ꔈ' ^ 'ꕰ'),
                        (char)(12036 ^ 12133),
                        (char)('왋' ^ '옦'),
                        (char)(21489 ^ 21377),
                        (char)(27040 ^ 27084),
                        (char)(9559 ^ 9522),
                        (char)(15571 ^ 15492),
                        (char)('\ude7a' ^ '\ude15'),
                        (char)(7340 ^ 7390),
                        (char)('끹' ^ '뀕'),
                        (char)(27446 ^ 27474)
                     }
                  ),
                  new String(
                     new char[]{
                        (char)(14531 ^ 14487),
                        (char)('锞' ^ '镩'),
                        (char)(6752 ^ 6671),
                        (char)('腡' ^ '脤'),
                        (char)(16791 ^ 16879),
                        (char)(12286 ^ 12191),
                        (char)('\ua6f8' ^ 'ꚕ'),
                        (char)(32085 ^ 32037),
                        (char)('ꛗ' ^ 'ꚻ'),
                        (char)(13997 ^ 14024)
                     }
                  )
               )
            );
            _jvm_bridge_21(this, _str_76c778(0, 1089547301));
            _jvm_bridge_22(this, _str_76c778(1, -557399303));
            EntityType[] var1 = EntityType.values();
            int var2 = var1.length;
            int var3 = -151216642 + 151216642;

            while (true) {
               switch (var3 < var2 ? 733415064 : -1254527207) {
                  case -1254527207:
                     return;
                  case 733415064:
                     EntityType var4 = var1[var3];
                     switch (var4.isAlive() ? -737932290 : 1874936192) {
                        case -737932290:
                           String var5 = var4.name();
                           _jvm_bridge_23(
                              this, _str_76c778(2, 2090907259) + var5 + _str_76c778(3, -1705501855), (94889444 ^ -94889429) + ((94889444 & -94889429) << 1)
                           );
                        case 1874936192:
                           break;
                        default:
                           throw null;
                     }

                     var3++;
                     switch (1545537028) {
                        case 1545537028:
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

   private Map<EntityType, String> _native_api_15() {
      switch ((5273 * 5274 & 1) != 0 ? 1733649974 : 425576385) {
         case 425576385:
            HashMap var1 = new HashMap();
            Iterator var2 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(27219 ^ 27190),
                        (char)(23578 ^ 23668),
                        (char)('붑' ^ '뷥'),
                        (char)(25948 ^ 25909),
                        (char)(14394 ^ 14414),
                        (char)('쪏' ^ '쫦'),
                        (char)(20849 ^ 20756),
                        (char)('ꖆ' ^ 'ꗵ')
                     }
                  )
               )
               .getKeys((((21183229 ^ -21183229) + ((21183229 & -21183229) << 1)) != 0))
               .iterator();

            while (true) {
               switch (var2.hasNext() ? -803080103 : 227750747) {
                  case -803080103:
                     String var3 = (String)var2.next();
                     EntityType var4 = _jvm_bridge_24(var3);
                     String var5 = this.config
                        .getString(
                           new String(
                                 new char[]{
                                    (char)(25435 ^ 25406),
                                    (char)(28232 ^ 28198),
                                    (char)('鴿' ^ '鵋'),
                                    (char)('\ue271' ^ '\ue218'),
                                    (char)(30890 ^ 30942),
                                    (char)('텰' ^ '턙'),
                                    (char)(8802 ^ 8711),
                                    (char)('\ue7ce' ^ '\ue7bd'),
                                    (char)(8807 ^ 8777)
                                 }
                              )
                              + var3
                              + new String(
                                 new char[]{
                                    (char)('휍' ^ '휣'),
                                    (char)(10873 ^ 10770),
                                    (char)('뒼' ^ '듕'),
                                    (char)('靝' ^ '霱'),
                                    (char)(11044 ^ 11080),
                                    (char)(23967 ^ 23986),
                                    (char)('\udc84' ^ '\udce1'),
                                    (char)(17019 ^ 16899),
                                    (char)('鞟' ^ '韯')
                                 }
                              )
                        );
                     var1.put(var4, var5);
                     switch (-1636641519) {
                        case -1636641519:
                           continue;
                        default:
                           throw null;
                     }
                  case 227750747:
                     return var1;
                  default:
                     throw null;
               }
            }
         case 1733649974:
            throw null;
         default:
            throw null;
      }
   }

   private static EntityType _native_api_16(String var0) {
      if ((7877 * 7878 & 1) != 0) {
         throw null;
      } else {
         int var3 = -260518007 + 260518006;
         switch (var0.hashCode()) {
            case -1337905961:
               if (var0.equals(
                  new String(
                     new char[]{
                        (char)(32000 ^ 32083),
                        (char)('鿪' ^ '龤'),
                        (char)(30547 ^ 30492),
                        (char)('\ued52' ^ '\ued05'),
                        (char)('\udb12' ^ '\udb5f'),
                        (char)('\ue480' ^ '\ue4c1'),
                        (char)(27236 ^ 27178)
                     }
                  )
               )) {
                  var3 = (129961116 ^ -129961115) + ((129961116 & -129961115) << 1);
               }
               break;
            case -875444988:
               if (var0.equals(
                  new String(
                     new char[]{
                        (char)(24814 ^ 24739),
                        (char)(31134 ^ 31179),
                        (char)('꧳' ^ 'ꦠ'),
                        (char)(24593 ^ 24665),
                        (char)('\ud8f7' ^ '\ud8a5'),
                        (char)('鎹' ^ '鏶'),
                        (char)(9920 ^ 9871),
                        (char)(18177 ^ 18252),
                        (char)('ꕎ' ^ 'ꔑ'),
                        (char)(12672 ^ 12739),
                        (char)('ꙷ' ^ '\ua638'),
                        (char)('\ue698' ^ '\ue6cf')
                     }
                  )
               )) {
                  var3 = 2018890022 ^ 2018890022;
               }
         }
         String var1 = switch (var3) {
            case 0 -> new String(
            new char[]{
               (char)(19118 ^ 19171),
               (char)(29471 ^ 29520),
               (char)('\uea4d' ^ '\uea02'),
               (char)('숍' ^ '쉞'),
               (char)(6740 ^ 6684),
               (char)('읩' ^ '윻'),
               (char)('\ue223' ^ '\ue26c'),
               (char)(26168 ^ 26231),
               (char)('\udcf3' ^ '\udcbe')
            }
         );
            case 1 -> _str_76c778(4, 942522130);
            default -> var0;
         };

         try {
            return EntityType.valueOf(var1);
         } catch (IllegalArgumentException var4) {
            if (var1.equals(var0)) {
               throw var4;
            } else {
               return EntityType.valueOf(var0);
            }
         }
      }
   }

   private void _native_api_17(String var1) {
      switch ((4195 * 4196 & 1) != 0 ? -561658324 : -284523540) {
         case -561658324:
            throw null;
         case -284523540:
            String var2 = _jvm_bridge_25(var1).name();
            String var3 = new String(
                  new char[]{
                     (char)(18645 ^ 18608),
                     (char)(19339 ^ 19429),
                     (char)(19163 ^ 19119),
                     (char)(19990 ^ 20095),
                     (char)(22192 ^ 22212),
                     (char)('\ue348' ^ '\ue321'),
                     (char)(16166 ^ 16195),
                     (char)(13792 ^ 13715),
                     (char)('튌' ^ '튢')
                  }
               )
               + var1;
            String var4 = new String(
                  new char[]{
                     (char)(24803 ^ 24710),
                     (char)(8223 ^ 8305),
                     (char)(12014 ^ 11930),
                     (char)('썉' ^ '쌠'),
                     (char)('뫿' ^ '몋'),
                     (char)(20784 ^ 20825),
                     (char)('껜' ^ '꺹'),
                     (char)('꾏' ^ '꿼'),
                     (char)('鑄' ^ '鑪')
                  }
               )
               + var2;
            switch (!var2.equals(var1) ? -1034922631 : 1326273565) {
               case -1034922631:
                  switch (this.config.isConfigurationSection(var3) ? -73150482 : 211529977) {
                     case -73150482:
                        switch (!this.config.contains(var4) ? -1940593136 : 590185686) {
                           case -1940593136:
                              this.config.createSection(var4, this.config.getConfigurationSection(var3).getValues(((717067921 ^ 717067921) != 0)));
                           case 590185686:
                              this.config.set(var3, null);
                              break;
                           default:
                              throw null;
                        }
                     case 211529977:
                        break;
                     default:
                        throw null;
                  }
               case 1326273565:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<String> _native_api_18() {
      switch ((8124 * 8125 & 1) != 0 ? 1608830834 : 1385637926) {
         case 1385637926:
            ArrayList var1 = new ArrayList();

            return (List<String>)(switch (this.config
                     .getList(
                        new String(
                           new char[]{
                              (char)(13105 ^ 13139),
                              (char)('藟' ^ '薳'),
                              (char)(17293 ^ 17388),
                              (char)(19793 ^ 19762),
                              (char)('齏' ^ '鼤'),
                              (char)('\ue809' ^ '\ue865'),
                              (char)('쿊' ^ '쾣'),
                              (char)(11057 ^ 11074),
                              (char)(18759 ^ 18739),
                              (char)('긾' ^ '긓'),
                              (char)('饠' ^ '餗'),
                              (char)(11045 ^ 11082),
                              (char)(27038 ^ 27116),
                              (char)('飺' ^ '颖'),
                              (char)('蠅' ^ '衡'),
                              (char)('\uefdf' ^ '\uefac')
                           }
                        )
                     )
                  == null
               ? -90122608
               : 557767205) {
               case -90122608 -> {
                  yield var1;
                  switch (724776347) {
                     case 724776347:
                     default:
                        throw null;
                  }
               }
               case 557767205 -> this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('\ud93e' ^ '\ud95c'),
                        (char)(11633 ^ 11549),
                        (char)('ꯃ' ^ 'ꮢ'),
                        (char)('鄜' ^ '酿'),
                        (char)(12937 ^ 13026),
                        (char)(23003 ^ 22967),
                        (char)('鿄' ^ '龭'),
                        (char)('蒷' ^ '蓄'),
                        (char)('쩉' ^ '쨽'),
                        (char)(30366 ^ 30387),
                        (char)(5618 ^ 5509),
                        (char)('\uebb4' ^ '\uebdb'),
                        (char)(9888 ^ 9938),
                        (char)('훊' ^ '횦'),
                        (char)(16175 ^ 16203),
                        (char)(8079 ^ 8188)
                     }
                  )
               );
               default -> throw null;
            });
         case 1608830834:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_e3a55b = new String[11];
      _b_187ccd = new byte[11][];
      _str_chunk_0();
      _sec_6ef621();
   }

   private static void _jvm_bridge_20(KillEntityExpConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_21(KillEntityExpConfig var0, String var1) {
      var0.migrateEntityName(var1);
   }

   private static void _jvm_bridge_22(KillEntityExpConfig var0, String var1) {
      var0.migrateEntityName(var1);
   }

   private static void _jvm_bridge_23(KillEntityExpConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static EntityType _jvm_bridge_24(String var0) {
      return resolveEntityType(var0);
   }

   private static EntityType _jvm_bridge_25(String var0) {
      return resolveEntityType(var0);
   }
}
