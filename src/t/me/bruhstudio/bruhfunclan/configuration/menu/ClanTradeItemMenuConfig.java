package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import me.arial.api.configuration.Config;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.menu.ClanTradeResourceMenu;

public class ClanTradeItemMenuConfig extends Config {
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
   private static String[] _c_8244bf;
   private static byte[][] _b_afac32;

   public ClanTradeItemMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)('횈' ^ '훥'), (char)('鐽' ^ '鑘'), (char)('铌' ^ '钢'), (char)('\ueb11' ^ '\ueb64')})
            + var2
            + new String(
               new char[]{
                  (char)(15188 ^ 15104),
                  (char)(30707 ^ 30593),
                  (char)('뤍' ^ '륬'),
                  (char)(4760 ^ 4860),
                  (char)('ꣅ' ^ 'ꢠ'),
                  (char)('뮢' ^ '믯'),
                  (char)('섢' ^ '셇'),
                  (char)('쩉' ^ '쨧'),
                  (char)(12457 ^ 12508)
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_17();
   }

   @Override
   protected void checkDefault() {
      this._native_api_18();
   }

   public String getMenuTitle() {
      return this._native_api_19();
   }

   public Map<String, Pair<ClanTradeResourceMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_20();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_21();
   }

   public Map<Material, Integer> getPriceMap() {
      return this._native_api_22();
   }

   private static BiConsumer _lambda_bridge_8(ClanTradeItemMenuConfig var0, HashMap var1) {
      switch ((3666 * 3667 & 1) != 0 ? 1813561795 : 960523695) {
         case 960523695:
            return _jvm_bridge_24(var0, var1);
         case 1813561795:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_3cfa9c() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_48d2be(int var0, int var1) {
      String var2 = _c_8244bf[var0];
      switch (var2 != null ? -837471413 : 1534170000) {
         case -837471413:
            return var2;
         case 1534170000:
            byte[] var3 = _b_afac32[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               112,
               14,
               -41,
               -37,
               65,
               -91,
               -15,
               29,
               -118,
               -29,
               38,
               65,
               -1,
               -111,
               59,
               36,
               84,
               -81,
               106,
               -104,
               -32,
               -10,
               4,
               81,
               74,
               -109,
               26,
               -32,
               -73,
               -92,
               99,
               -32
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1383003437 : 938471725) {
                  case -1383003437:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (34582337) {
                        case 34582337:
                           continue;
                        default:
                           throw null;
                     }
                  case 938471725:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8244bf[var0] = var7;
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
      _b_afac32[0] = new byte[]{52, -37, -125, -115, 2, 106, -68, 92, -34, 117, 109, 6, -73, 71, 106};
      _b_afac32[1] = new byte[]{44};
      _b_afac32[2] = new byte[]{126};
      _b_afac32[3] = new byte[]{19, 104, 50, 81, 14, -124, 26, -102};
      _b_afac32[4] = new byte[]{12, 100, 7, 5, -53, 76, 32, -47, 0, 2, -9, -114, 116, 79, -22, -28, -33, 114, -69, 91};
      _b_afac32[5] = new byte[]{-87};
      _b_afac32[6] = new byte[]{5, 42, -39, 62, 18, -58, -15, -11};
      _b_afac32[7] = new byte[]{14, 33, -95, 0, 63, -90, -121, -51, -12, -21};
      _b_afac32[8] = new byte[]{-109, -90, 102, 57, -94, 89, 90, -22, 111, 90, -118, -37, 106};
      _b_afac32[9] = new byte[]{-11};
      _b_afac32[10] = new byte[]{54, -119, -65, -91, 66, 101, -105, 110};
      _b_afac32[11] = new byte[]{120, -39, -25, 86, 17, 63, -44};
      _b_afac32[12] = new byte[]{-69, -125, -69, 60, -117, 55, -99, -6, 64, 116};
      _b_afac32[13] = new byte[]{57, -96, 15, -64, 8, 95, 49, 19, -59, 92, -29, 34, -64};
      _b_afac32[14] = new byte[]{20};
   }

   private static void _str_chunk_1() {
      _b_afac32[15] = new byte[]{-86, -96, -44, -50, -35, 76, -4, 5};
      _b_afac32[16] = new byte[]{93, 71, -15, 121, 55, -95, -62};
      _b_afac32[17] = new byte[]{4, 36, -118, -41, 53, -93, -84, 17, -1, -36, 123, 77, -117, -103, -106, 71, 127, -62, 86, -6, -1, -101, 55, 51, 84, -2, 41};
      _b_afac32[18] = new byte[]{37, -12, 56, -41, 20, 11, 7, 4, -55, 14, -60, 91, -44, 12};
      _b_afac32[19] = new byte[]{52};
      _b_afac32[20] = new byte[]{74, -50, -63, -41, 60, 34, -23, 28};
      _b_afac32[21] = new byte[]{-39, 49, 8, 96, -78, -41, 59};
      _b_afac32[22] = new byte[]{64, 55, -31, -62, 113, -66, -57, 1, -70, -7, 16, 90, 63, -17, 109, 95, 0, -47, 60};
      _b_afac32[23] = new byte[]{66, 42, 38, -2, 115, -43, 29, 45, -82, -48, -38, 114, -77, -46};
      _b_afac32[24] = new byte[]{89};
      _b_afac32[25] = new byte[]{-71, -6, -2, -8, -56, 22, -42, 51};
      _b_afac32[26] = new byte[]{85, -110, 39, -117, 57, 116, 20};
      _b_afac32[27] = new byte[]{
         28, 19, -5, -12, 45, -101, -35, 52, -26, -35, 10, 96, -110, -103, 23, 1, -56, -3, 23, -43, -34, -91, 77, 28, 118, -64, 80, -84, -66, -9, 34, -83, 64
      };
      _b_afac32[28] = new byte[]{125};
      _b_afac32[29] = new byte[]{51, -4, -35, 103, 67, 16, -11, -84};
   }

   private static void _str_chunk_2() {
      _b_afac32[30] = new byte[]{-62, 40, 4, 16, -81, -50, 55};
      _b_afac32[31] = new byte[]{-112, -118, 52, -91, -90, 59, 11, 116, 122};
      _b_afac32[32] = new byte[]{-87, 40, 65, 14, -104, -125, 103, -56, 89, -59, -80, -108, 38, -73, -83, -15, -115};
      _b_afac32[33] = new byte[]{34, 97, -118, -83, 122, -54, -58, 107, -77, -116, 23, 55, -64, -2, 102, 82, 6};
      _b_afac32[34] = new byte[]{71, 95, -13, -53, 118, -12, -43, 13, -67, -78, 2, 81, -56, -64, 31, 52, 99};
      _b_afac32[35] = new byte[]{122, 51, 8, 44, 8, -115, 37, -26, -49, -123, -12, -73, -81, -67};
      _b_afac32[36] = new byte[]{-18, -81, 76, -66, -57, 0, 62, 120, 20, 87, -84, 42, 125, 56, -96, 81, -124, 9, -28, -3, 124, 67, -103, 56};
      _b_afac32[37] = new byte[]{84, -101, -125, 67, 38, 34, -77, -121, -13};
      _b_afac32[38] = new byte[]{-68, -9, -83, -15, -62, 81, -120};
      _b_afac32[39] = new byte[]{27, 73, -26, -109, 62};
      _b_afac32[40] = new byte[]{39, -57, 42, 56, 22, 109};
   }

   private void _native_api_17() {
      switch ((103 * 104 & 1) != 0 ? 1562036605 : -968013744) {
         case -968013744:
            ConfigurationSection var1 = this.config.createSection(_str_48d2be(0, 857914157));
            _jvm_bridge_28(
               _jvm_bridge_27(_jvm_bridge_26(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_48d2be(1, -1391059844)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_48d2be(2, 256738646))
            );
            var1.set(_str_48d2be(3, -377206725), _jvm_bridge_29(ClanTradeResourceMenu.Action.NONE));
            _jvm_bridge_32(
               _jvm_bridge_31(_jvm_bridge_30(new ItemBuilder(Material.SPECTRAL_ARROW), _str_48d2be(4, 1275092058)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_48d2be(5, 607621259))
            );
            var1.set(_str_48d2be(6, -2039543257), _jvm_bridge_33(ClanTradeResourceMenu.Action.RETURN));
            ItemBuilder var10000 = _jvm_bridge_34(new ItemBuilder(Material.DIAMOND), _str_48d2be(7, 1621540782));
            String[] var10001 = new String[(79192349 ^ -79192348) + ((79192349 & -79192348) << 1)];
            var10001[-145255415 + 145255415] = _str_48d2be(8, -1030053947);
            _jvm_bridge_37(_jvm_bridge_36(_jvm_bridge_35(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_48d2be(9, -1127063372)));
            var1.set(_str_48d2be(10, 487172471), _jvm_bridge_38(ClanTradeResourceMenu.Action.TRADE));
            var1.set(_str_48d2be(11, -12519111), (246969045 ^ -246969030) + ((246969045 & -246969030) << 1));
            var10000 = _jvm_bridge_39(new ItemBuilder(Material.GUNPOWDER), _str_48d2be(12, 1505497627));
            var10001 = new String[(216970713 ^ -216970712) + ((216970713 & -216970712) << 1)];
            var10001[-220866171 + 220866171] = _str_48d2be(13, 1005820271);
            _jvm_bridge_42(_jvm_bridge_41(_jvm_bridge_40(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_48d2be(14, -1809093546)));
            var1.set(_str_48d2be(15, 1986167016), _jvm_bridge_43(ClanTradeResourceMenu.Action.TRADE));
            var1.set(_str_48d2be(16, -799643873), -63210785 + 63210820);
            var10000 = _jvm_bridge_44(new ItemBuilder(Material.ENCHANTED_GOLDEN_APPLE), _str_48d2be(17, -1299333724));
            var10001 = new String[(205066446 ^ -205066445) + ((205066446 & -205066445) << 1)];
            var10001[-187463980 + 187463980] = _str_48d2be(18, 751095155);
            _jvm_bridge_47(_jvm_bridge_46(_jvm_bridge_45(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_48d2be(19, -1925407369)));
            var1.set(_str_48d2be(20, 1870130697), _jvm_bridge_48(ClanTradeResourceMenu.Action.TRADE));
            var1.set(_str_48d2be(21, -911273574), -537241558 ^ -537241392);
            var10000 = _jvm_bridge_49(new ItemBuilder(Material.NETHER_STAR), _str_48d2be(22, -1410945312));
            var10001 = new String[422349319 ^ 422349318];
            var10001[-247146397 + 247146397] = _str_48d2be(23, 98177812);
            _jvm_bridge_52(_jvm_bridge_51(_jvm_bridge_50(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_48d2be(24, -435068643)));
            var1.set(_str_48d2be(25, 1078516477), _jvm_bridge_53(ClanTradeResourceMenu.Action.TRADE));
            var1.set(_str_48d2be(26, 578859537), (248370974 ^ -248370324) + ((248370974 & -248370324) << 1));
            var10000 = _jvm_bridge_54(new ItemBuilder(Material.BLAZE_ROD), _str_48d2be(27, -1661172804));
            var10001 = new String[-1655685961 ^ -1655685962];
            var10001[-86160463 ^ -86160463] = _str_48d2be(8, -1030053947);
            _jvm_bridge_57(_jvm_bridge_56(_jvm_bridge_55(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_48d2be(28, 2100535352)));
            var1.set(_str_48d2be(29, -546579338), _jvm_bridge_58(ClanTradeResourceMenu.Action.TRADE));
            var1.set(_str_48d2be(30, -1180497785), (178829705 ^ -178829690) + ((178829705 & -178829690) << 1));
            return;
         case 1562036605:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18() {
      switch ((6193 * 6194 & 1) != 0 ? -696475174 : -229411863) {
         case -696475174:
            throw null;
         case -229411863:
            _jvm_bridge_59(
               this,
               new String(
                  new char[]{
                     (char)(29414 ^ 29323),
                     (char)(20814 ^ 20779),
                     (char)('튬' ^ '틂'),
                     (char)(27362 ^ 27287),
                     (char)(28743 ^ 28778),
                     (char)(26598 ^ 26514),
                     (char)('聦' ^ '耏'),
                     (char)(23876 ^ 23856),
                     (char)(14406 ^ 14378),
                     (char)(23570 ^ 23671)
                  }
               ),
               new String(
                  new char[]{
                     (char)('웞' ^ '싄'),
                     (char)('ꂍ' ^ '꒶'),
                     (char)('鸨' ^ '騘'),
                     (char)(18953 ^ 20020),
                     (char)('쿊' ^ '쯴'),
                     (char)('郺' ^ '铈'),
                     (char)(20226 ^ 19273),
                     (char)('鴨' ^ '餑'),
                     (char)('잪' ^ '잊'),
                     (char)('讉' ^ '迈'),
                     (char)(13078 ^ 14124),
                     (char)('阮' ^ '鉭'),
                     (char)(32073 ^ 31094),
                     (char)(30936 ^ 31889),
                     (char)('씺' ^ '섂'),
                     (char)('\udf71' ^ '\udb4b')
                  }
               )
            );
            _jvm_bridge_60(
               this,
               new String(
                  new char[]{
                     (char)(29360 ^ 29401),
                     (char)('葮' ^ '萀'),
                     (char)('\udfe4' ^ '\udf92'),
                     (char)('鄨' ^ '配'),
                     (char)('鉃' ^ '鈭'),
                     (char)(8517 ^ 8497),
                     (char)(22654 ^ 22545),
                     (char)(24992 ^ 25042),
                     (char)(30427 ^ 30370),
                     (char)(13937 ^ 13916),
                     (char)(12132 ^ 12045),
                     (char)(30430 ^ 30378),
                     (char)(32501 ^ 32400),
                     (char)(20006 ^ 20043),
                     (char)(15042 ^ 15025)
                  }
               ),
               ""
            );
            String var10001 = _str_48d2be(31, 462809737);
            String[] var10002 = new String[-412974822 ^ -412974823];
            var10002[(68385043 ^ -68385043) + ((68385043 & -68385043) << 1)] = _str_48d2be(32, -171047295);
            var10002[(181487196 ^ -181487195) + ((181487196 & -181487195) << 1)] = _str_48d2be(33, 1443188490);
            var10002[1789884226 ^ 1789884224] = _str_48d2be(34, 813461871);
            _jvm_bridge_61(this, var10001, Arrays.asList(var10002));
            return;
         default:
            throw null;
      }
   }

   private String _native_api_19() {
      switch ((233 * 234 & 1) != 0 ? -282701909 : 721703927) {
         case -282701909:
            throw null;
         case 721703927:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(5895 ^ 5994),
                        (char)('\uefa6' ^ '\uefc3'),
                        (char)('\uea5c' ^ '\uea32'),
                        (char)(9358 ^ 9467),
                        (char)('訶' ^ '訛'),
                        (char)(29461 ^ 29537),
                        (char)('ꀁ' ^ 'ꁨ'),
                        (char)(16739 ^ 16663),
                        (char)('엳' ^ '얟'),
                        (char)(25549 ^ 25512)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanTradeResourceMenu.Action, ItemBuilder>> _native_api_20() {
      switch ((146 * 147 & 1) != 0 ? -585041050 : -55562587) {
         case -585041050:
            throw null;
         case -55562587:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('\ue8d8' ^ '\ue8b1'),
                        (char)('고' ^ '겎'),
                        (char)('\udc60' ^ '\udc16'),
                        (char)(6113 ^ 6020),
                        (char)('釪' ^ '醄'),
                        (char)('镳' ^ '锇'),
                        (char)(25706 ^ 25605),
                        (char)(24598 ^ 24676),
                        (char)('\ue3e5' ^ '\ue39c'),
                        (char)(29854 ^ 29875),
                        (char)('驙' ^ '騰'),
                        (char)('鞊' ^ '韾'),
                        (char)('\ue6ae' ^ '\ue6cb'),
                        (char)(14333 ^ 14224),
                        (char)('숷' ^ '쉄')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys(((-34310941 + 34310941) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? -1099651111 : 1794450225) {
                  case -1099651111:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_62(var1.getConfigurationSection(var4));
                     ClanTradeResourceMenu.Action var6 = _jvm_bridge_64(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)(20943 ^ 20961),
                                    (char)(22959 ^ 22990),
                                    (char)(27531 ^ 27624),
                                    (char)(30807 ^ 30755),
                                    (char)(30538 ^ 30499),
                                    (char)(31215 ^ 31104),
                                    (char)(6037 ^ 6139)
                                 }
                              ),
                           _jvm_bridge_63(ClanTradeResourceMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_65(var6, var5));
                     switch (671899457) {
                        case 671899457:
                           continue;
                        default:
                           throw null;
                     }
                  case 1794450225:
                     return var2;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_21() {
      switch ((2307 * 2308 & 1) != 0 ? 545376777 : 1424673011) {
         case 545376777:
            throw null;
         case 1424673011:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(29786 ^ 29747),
                        (char)('꺐' ^ '껾'),
                        (char)('贂' ^ '赴'),
                        (char)(19982 ^ 20075),
                        (char)('蘛' ^ '虵'),
                        (char)('뫽' ^ '몉'),
                        (char)(21388 ^ 21475),
                        (char)(12318 ^ 12396),
                        (char)(8129 ^ 8120)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = -602692284 ^ -602692284;

            label44:
            while (true) {
               switch (var3 < var1.size() ? 1532059232 : 876267776) {
                  case 876267776:
                     return var2;
                  case 1532059232:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)(5846 ^ 5878)}));
                     int var6 = (79659762 ^ -79659762) + ((79659762 & -79659762) << 1);

                     while (true) {
                        switch (var6 < (248130855 ^ -248130846) + ((248130855 & -248130846) << 1) ? 1013953009 : 1816745318) {
                           case 1013953009:
                              int var7 = ((99867196 ^ -99867187) + ((99867196 & -99867187) << 1)) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (-882622315) {
                                 case -882622315:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 1816745318:
                              var3++;
                              switch (1069694998) {
                                 case 1069694998:
                                    continue label44;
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
         default:
            throw null;
      }
   }

   private Map<Material, Integer> _native_api_22() {
      switch ((1595 * 1596 & 1) != 0 ? 1816986228 : -2019011593) {
         case -2019011593:
            HashMap var1 = new HashMap();
            _jvm_bridge_66(this).forEach(_jvm_bridge_67(this, var1));
            return var1;
         case 1816986228:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_23(HashMap var1, String var2, Pair var3) {
      switch ((9786 * 9787 & 1) != 0 ? 1800305231 : -852153334) {
         case -852153334:
            switch (_jvm_bridge_68(var3) == ClanTradeResourceMenu.Action.TRADE ? -29422195 : -672585640) {
               case -29422195:
                  int var4 = this.config
                     .getInt(
                        new String(
                              new char[]{
                                 (char)('켰' ^ '콙'),
                                 (char)('륙' ^ '뤷'),
                                 (char)(12610 ^ 12596),
                                 (char)(11147 ^ 11246),
                                 (char)(10887 ^ 10985),
                                 (char)(18261 ^ 18209),
                                 (char)(8079 ^ 8160),
                                 (char)(29630 ^ 29644),
                                 (char)('ꍎ' ^ 'ꌷ'),
                                 (char)('컆' ^ '컫'),
                                 (char)('隇' ^ '雮'),
                                 (char)('込' ^ '迈'),
                                 (char)(22193 ^ 22228),
                                 (char)('螡' ^ '蟌'),
                                 (char)(29078 ^ 29157),
                                 (char)(27346 ^ 27388)
                              }
                           )
                           + var2
                           + new String(
                              new char[]{
                                 (char)(18017 ^ 17999), (char)('輪' ^ '轚'), (char)('阱' ^ '陃'), (char)(10897 ^ 11000), (char)(4992 ^ 5091), (char)(28975 ^ 29002)
                              }
                           )
                     );
                  var1.put(_jvm_bridge_70((ItemBuilder)_jvm_bridge_69(var3)).getType(), var4);
               case -672585640:
                  return;
               default:
                  throw null;
            }
         case 1800305231:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_24(ClanTradeItemMenuConfig var0, HashMap var1) {
      return (var2, var3) -> this._native_api_23(var1, var2, var3);
   }

   private static void _native_clinit_25() {
      _c_8244bf = new String[41];
      _b_afac32 = new byte[41][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_3cfa9c();
   }

   private static ItemBuilder _jvm_bridge_26(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_27(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_28(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_29(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_30(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_31(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_32(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_33(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_34(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_35(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_36(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_37(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_38(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_39(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_40(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_41(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_42(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_43(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_44(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_45(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_46(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_47(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_48(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_49(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_50(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_51(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_52(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_53(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_54(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_55(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_56(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_57(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_58(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static void _jvm_bridge_59(ClanTradeItemMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_60(ClanTradeItemMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_61(ClanTradeItemMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_62(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_63(ClanTradeResourceMenu.Action var0) {
      return var0.name();
   }

   private static ClanTradeResourceMenu.Action _jvm_bridge_64(String var0) {
      return ClanTradeResourceMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_65(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }

   private static Map _jvm_bridge_66(ClanTradeItemMenuConfig var0) {
      return var0.getItemMap();
   }

   private static BiConsumer _jvm_bridge_67(ClanTradeItemMenuConfig var0, HashMap var1) {
      return _lambda_bridge_8(var0, var1);
   }

   private static Object _jvm_bridge_68(Pair var0) {
      return var0.getFirst();
   }

   private static Object _jvm_bridge_69(Pair var0) {
      return var0.getSecond();
   }

   private static ItemStack _jvm_bridge_70(ItemBuilder var0) {
      return var0.build();
   }
}
