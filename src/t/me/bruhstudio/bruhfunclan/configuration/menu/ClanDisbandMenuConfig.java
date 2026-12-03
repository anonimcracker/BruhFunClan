package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.configuration.Config;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.menu.ClanDisbandMenu;

public class ClanDisbandMenuConfig extends Config {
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
   private static String[] _c_b9561b;
   private static byte[][] _b_21ea02;

   public ClanDisbandMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)('胁' ^ '肬'), (char)('귰' ^ '궕'), (char)('襐' ^ '褾'), (char)('\udd92' ^ '\udde7')})
            + var2
            + new String(
               new char[]{
                  (char)(16357 ^ 16289),
                  (char)('쪇' ^ '쫮'),
                  (char)(16629 ^ 16518),
                  (char)(32735 ^ 32701),
                  (char)(8865 ^ 8896),
                  (char)('靥' ^ '霋'),
                  (char)('릭' ^ '막'),
                  (char)('츌' ^ '칁'),
                  (char)('꾆' ^ '꿣'),
                  (char)(26239 ^ 26129),
                  (char)('\ue8f7' ^ '\ue882')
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

   public String getMenuTitle() {
      return this._native_api_15();
   }

   public Map<String, Pair<ClanDisbandMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_16();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_17();
   }

   private static void _sec_7a0e15() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_236779(int var0, int var1) {
      String var2 = _c_b9561b[var0];
      switch (var2 != null ? -1679696785 : 419930684) {
         case -1679696785:
            return var2;
         case 419930684:
            byte[] var3 = _b_21ea02[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               12,
               66,
               -102,
               -105,
               68,
               28,
               -94,
               35,
               -125,
               37,
               -91,
               -117,
               -91,
               -23,
               -47,
               79,
               -114,
               106,
               -109,
               46,
               4,
               121,
               -82,
               70,
               -104,
               84,
               -119,
               65,
               -93,
               12,
               109,
               31
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 285916799 : -759402115) {
                  case -759402115:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b9561b[var0] = var7;
                     return var7;
                  case 285916799:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (600288565) {
                        case 600288565:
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
      _b_21ea02[0] = new byte[]{-88, -46, 15, -97, -25, -106, 46, 60, 55, -10, 47, -110, 13, 122, 65};
      _b_21ea02[1] = new byte[]{-58, -115, -98, -5, 120, 12, -90, 100, -66, 9, -95, -54, -103, -14, -44, 60, -78, 112, -105, 101, 57, 85, -85, 57};
      _b_21ea02[2] = new byte[]{71};
      _b_21ea02[3] = new byte[]{-28, 16, -66, 67, -103, 9, -120, -6};
      _b_21ea02[4] = new byte[]{80};
      _b_21ea02[5] = new byte[]{-16};
      _b_21ea02[6] = new byte[]{-39, -67, 75, 44, -67, -92, 125, -107};
      _b_21ea02[7] = new byte[]{-72, 120, 34, 55, 7, -57, 26, -95, -63, -55, 29, 8, -25, 8, 104, -13, -51, -65};
      _b_21ea02[8] = new byte[]{-42};
      _b_21ea02[9] = new byte[]{47, -44, -21, 22, 87, -51, -35, -81};
      _b_21ea02[10] = new byte[]{-85, -9, 38, -79, -28, -77, 7, 18, 52};
      _b_21ea02[11] = new byte[]{12, -112, 90, 22, 68, -50, 123, -94, -102, -9, 124, 10, -96, 59, 20, -50, -117};
      _b_21ea02[12] = new byte[]{-69, -46, -121, -11, -80, -103, -76, 77, 123, -18, -75, -24, 72, 104};
      _b_21ea02[13] = new byte[]{-113, 27, -36, -101, -33, 65, -80, 47, 0, 105, -14, -119, 58, -72, -105, 83, 67, 52, -64, 34, -123, 52, -18, 70};
      _b_21ea02[14] = new byte[]{-86, -58, 3, 40, -95, -118, 45, -98, 120};
   }

   private static void _str_chunk_1() {
      _b_21ea02[15] = new byte[]{9, -99, 93, -38, 14, -50, 102};
      _b_21ea02[16] = new byte[]{63, 48, 108, 120, 99};
      _b_21ea02[17] = new byte[]{-66, -1, -94, 19, -10, -96};
   }

   private void _native_api_13() {
      switch ((4274 * 4275 & 1) != 0 ? 65163833 : 110088152) {
         case 65163833:
            throw null;
         case 110088152:
            ConfigurationSection var1 = this.config.createSection(_str_236779(0, 1843658445));
            _jvm_bridge_21(
               _jvm_bridge_20(_jvm_bridge_19(new ItemBuilder(Material.LIME_STAINED_GLASS_PANE), _str_236779(1, -204165396)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_236779(2, 1368255498))
            );
            var1.set(_str_236779(3, -1220182871), _jvm_bridge_22(ClanDisbandMenu.Action.ACCEPT));
            _jvm_bridge_25(
               _jvm_bridge_24(_jvm_bridge_23(new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE), _str_236779(4, 356445308)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_236779(5, 2062986148))
            );
            var1.set(_str_236779(6, -659500659), _jvm_bridge_26(ClanDisbandMenu.Action.NONE));
            _jvm_bridge_29(
               _jvm_bridge_28(_jvm_bridge_27(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_236779(7, 1047026066)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_236779(8, -1671856738))
            );
            var1.set(_str_236779(9, -502220697), _jvm_bridge_30(ClanDisbandMenu.Action.DENY));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((5233 * 5234 & 1) != 0 ? -710013292 : 1673036435) {
         case -710013292:
            throw null;
         case 1673036435:
            _jvm_bridge_31(
               this,
               new String(
                  new char[]{
                     (char)(22709 ^ 22744),
                     (char)(32230 ^ 32131),
                     (char)('븖' ^ '빸'),
                     (char)('闙' ^ '閬'),
                     (char)(27059 ^ 27038),
                     (char)(29938 ^ 29830),
                     (char)(11061 ^ 11100),
                     (char)('銝' ^ '鋩'),
                     (char)('겊' ^ '곦'),
                     (char)('췯' ^ '춊')
                  }
               ),
               new String(
                  new char[]{
                     (char)('둅' ^ '둣'),
                     (char)('\ue3e1' ^ '\ue382'),
                     (char)('\ue19f' ^ '\ue580'),
                     (char)(9851 ^ 8773),
                     (char)(19359 ^ 20395),
                     (char)(6659 ^ 7745),
                     (char)(25725 ^ 24655),
                     (char)(19343 ^ 20410),
                     (char)(14080 ^ 13120),
                     (char)('뷵' ^ '링'),
                     (char)('줥' ^ '총'),
                     (char)('제' ^ '챞'),
                     (char)(17102 ^ 18171),
                     (char)('땠' ^ '땀'),
                     (char)('웁' ^ '슂'),
                     (char)('鱛' ^ '顯'),
                     (char)('\ueddc' ^ '\ue9ec'),
                     (char)('\uef9f' ^ '\ueba4'),
                     (char)('\udc7f' ^ '\ud84a'),
                     (char)(12562 ^ 13615),
                     (char)('錳' ^ '霋'),
                     (char)(32448 ^ 31477),
                     (char)('臋' ^ '臫'),
                     (char)(20943 ^ 22005),
                     (char)('끁' ^ '둺'),
                     (char)('랬' ^ '뎜'),
                     (char)(29630 ^ 30595),
                     (char)('쿤' ^ '쯔')
                  }
               )
            );
            switch (!this.config.contains(_str_236779(0, 1843658445)) ? -1752658726 : 77721373) {
               case -1752658726:
                  this.config.createSection(_str_236779(0, 1843658445));
               case 77721373:
                  String var10001 = _str_236779(10, 1137368014);
                  String[] var10002 = new String[-39616462 + 39616465];
                  var10002[-79735502 + 79735502] = _str_236779(11, -1585319359);
                  var10002[(109596198 ^ -109596197) + ((109596198 & -109596197) << 1)] = _str_236779(11, -1585319359);
                  var10002[(143970533 ^ -143970531) + ((143970533 & -143970531) << 1)] = _str_236779(11, -1585319359);
                  _jvm_bridge_32(this, var10001, Arrays.asList(var10002));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_15() {
      switch ((5761 * 5762 & 1) != 0 ? 204370689 : -907053640) {
         case -907053640:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(18710 ^ 18811),
                        (char)(11113 ^ 11020),
                        (char)('\udbd1' ^ '\udbbf'),
                        (char)(4240 ^ 4325),
                        (char)('騒' ^ '騿'),
                        (char)('鄼' ^ '酈'),
                        (char)('놰' ^ '뇙'),
                        (char)('\ue5ed' ^ '\ue599'),
                        (char)('贮' ^ '赂'),
                        (char)('鎴' ^ '鏑')
                     }
                  )
               );
         case 204370689:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanDisbandMenu.Action, ItemBuilder>> _native_api_16() {
      switch ((8247 * 8248 & 1) != 0 ? -100052961 : 2093530570) {
         case -100052961:
            throw null;
         case 2093530570:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(16376 ^ 16273),
                        (char)('\ue4d6' ^ '\ue4b8'),
                        (char)(25090 ^ 25204),
                        (char)(4485 ^ 4576),
                        (char)(16862 ^ 16816),
                        (char)(15357 ^ 15241),
                        (char)('ꀛ' ^ 'ꁴ'),
                        (char)(15075 ^ 14993),
                        (char)(32253 ^ 32132),
                        (char)(25944 ^ 25973),
                        (char)('숎' ^ '쉧'),
                        (char)(12541 ^ 12425),
                        (char)(28063 ^ 28154),
                        (char)(13091 ^ 13134),
                        (char)('ꥑ' ^ 'ꤢ')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys(((1904985562 ^ 1904985562) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 1074829812 : 1499544388) {
                  case 1074829812:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_33(var1.getConfigurationSection(var4));
                     ClanDisbandMenu.Action var6 = _jvm_bridge_35(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)(30803 ^ 30845),
                                    (char)(8533 ^ 8500),
                                    (char)(5228 ^ 5135),
                                    (char)(24322 ^ 24438),
                                    (char)('鷭' ^ '鶄'),
                                    (char)(9997 ^ 10082),
                                    (char)('\ude3f' ^ '\ude51')
                                 }
                              ),
                           _jvm_bridge_34(ClanDisbandMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_36(var6, var5));
                     switch (-1399592285) {
                        case -1399592285:
                           continue;
                        default:
                           throw null;
                     }
                  case 1499544388:
                     return var2;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_17() {
      switch ((2132 * 2133 & 1) != 0 ? 1095889743 : -1491031789) {
         case -1491031789:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(16669 ^ 16756),
                        (char)(32285 ^ 32371),
                        (char)(13351 ^ 13393),
                        (char)(17484 ^ 17449),
                        (char)(24210 ^ 24316),
                        (char)('ꂀ' ^ 'ꃴ'),
                        (char)('軿' ^ '躐'),
                        (char)(20189 ^ 20143),
                        (char)(23956 ^ 24045)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = (35246149 ^ -35246149) + ((35246149 & -35246149) << 1);

            label44:
            while (true) {
               switch (var3 < var1.size() ? -1286292392 : -322597079) {
                  case -1286292392:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)(13181 ^ 13149)}));
                     int var6 = -194958925 + 194958925;

                     while (true) {
                        switch (var6 < -194937926 + 194937935 ? -1077238550 : -1626248027) {
                           case -1626248027:
                              var3++;
                              switch (1716884503) {
                                 case 1716884503:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           case -1077238550:
                              int var7 = (-208593815 + 208593824) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (905817418) {
                                 case 905817418:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case -322597079:
                     return var2;
                  default:
                     throw null;
               }
            }
         case 1095889743:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_18() {
      _c_b9561b = new String[18];
      _b_21ea02 = new byte[18][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_7a0e15();
   }

   private static ItemBuilder _jvm_bridge_19(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_20(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_21(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_22(ClanDisbandMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_23(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_24(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_25(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_26(ClanDisbandMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_27(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_28(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_29(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_30(ClanDisbandMenu.Action var0) {
      return var0.name();
   }

   private static void _jvm_bridge_31(ClanDisbandMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_32(ClanDisbandMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_33(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_34(ClanDisbandMenu.Action var0) {
      return var0.name();
   }

   private static ClanDisbandMenu.Action _jvm_bridge_35(String var0) {
      return ClanDisbandMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_36(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
