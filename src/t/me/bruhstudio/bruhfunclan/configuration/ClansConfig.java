package t.me.bruhstudio.bruhfunclan.configuration;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.stream.Stream;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.clan.ClanPermission;
import me.arial.api.configuration.Config;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;

public class ClansConfig extends Config {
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
   private JdbiExecutor executor;
   private ClanManager clanManager;
   private static String[] _c_e7e7c6;
   private static byte[][] _b_3636ea;

   public ClansConfig(Plugin var1, JdbiExecutor var2, ClanManager var3) {
      super(
         var1,
         new String(
            new char[]{
               (char)('Ꟊ' ^ '꞊'),
               (char)(9736 ^ 9828),
               (char)('\uea33' ^ '\uea52'),
               (char)('\udf44' ^ '\udf2a'),
               (char)(31703 ^ 31652),
               (char)('覫' ^ '觨'),
               (char)('迺' ^ '辕'),
               (char)(5664 ^ 5710),
               (char)('\ue276' ^ '\ue210'),
               (char)(20571 ^ 20530),
               (char)('휳' ^ '흔')
            }
         )
      );
      this.executor = var2;
      this.clanManager = var3;
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_49();
   }

   @Override
   protected void checkDefault() {
      this._native_api_50();
   }

   @Override
   public void reload() {
      this._native_api_51();
   }

   @Override
   public boolean reload(byte[] var1) {
      return this._native_api_52(var1);
   }

   private void applyGlowSetting() {
      this._native_api_53();
   }

   public boolean isLocateEnabled() {
      return this._native_api_54();
   }

   public boolean isAutoReloadEnabled() {
      return this._native_api_55();
   }

   public boolean isPlaceBlockExpEnabled() {
      return this._native_api_56();
   }

   public boolean isBreakBlockExpEnabled() {
      return this._native_api_57();
   }

   public boolean isKillEntityExpEnabled() {
      return this._native_api_58();
   }

   public boolean isClanChatEnabled() {
      return this._native_api_59();
   }

   public boolean isClanStorageEnabled() {
      return this._native_api_60();
   }

   public boolean isClanCreateEnabled() {
      return this._native_api_61();
   }

   public boolean isClanDisbandEnabled() {
      return this._native_api_62();
   }

   public boolean isClanInvestEnabled() {
      return this._native_api_63();
   }

   public boolean isClanWithdrawEnabled() {
      return this._native_api_64();
   }

   public boolean isClanInviteEnabled() {
      return this._native_api_65();
   }

   public boolean isClanLeaveEnabled() {
      return this._native_api_66();
   }

   public boolean isClanKickEnabled() {
      return this._native_api_67();
   }

   public boolean isClanGlowEnabled() {
      return this._native_api_68();
   }

   public boolean isClanPvpEnabled() {
      return this._native_api_69();
   }

   public boolean isClanRenameEnabled() {
      return this._native_api_70();
   }

   public boolean isClanPrefixEnabled() {
      return this._native_api_71();
   }

   public boolean isClanSetHomeEnabled() {
      return this._native_api_72();
   }

   public boolean isClanDelHomeEnabled() {
      return this._native_api_73();
   }

   public boolean isClanHomeEnabled() {
      return this._native_api_74();
   }

   public boolean isClanTopEnabled() {
      return this._native_api_75();
   }

   public int getCreatePrice() {
      return this._native_api_76();
   }

   public int getCreateMinNameLength() {
      return this._native_api_77();
   }

   public int getCreateMaxNameLength() {
      return this._native_api_78();
   }

   public Sound getMenuItemClickSound() {
      return this._native_api_79();
   }

   public Color getDefaultGlowColor() {
      return this._native_api_80();
   }

   public boolean getPermDefValue(ClanPermission var1) {
      return this._native_api_81(var1);
   }

   private static ExtensionCallback _lambda_bridge_37() {
      return _jvm_bridge_85();
   }

   private static BiConsumer _lambda_bridge_38(ClansConfig var0) {
      return _jvm_bridge_86(var0);
   }

   private static Consumer _lambda_bridge_39() {
      return _jvm_bridge_87();
   }

   private static Function _lambda_bridge_40(ClansDao var0) {
      return _jvm_bridge_88(var0);
   }

   private static Predicate _lambda_bridge_41() {
      return _jvm_bridge_89();
   }

   private static void _sec_f4e9e1() {
   }

   static {
      _native_clinit_90();
   }

   private static String _str_c2df1a(int var0, int var1) {
      String var2 = _c_e7e7c6[var0];
      switch (var2 != null ? 466011159 : 1373076029) {
         case 466011159:
            return var2;
         case 1373076029:
            byte[] var3 = _b_3636ea[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -105,
               -50,
               -104,
               41,
               -60,
               -7,
               37,
               88,
               99,
               -82,
               -30,
               99,
               -17,
               76,
               59,
               -100,
               53,
               -105,
               -57,
               46,
               127,
               -65,
               -104,
               67,
               -17,
               -12,
               125,
               77,
               4,
               -79,
               -92,
               -55
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 699136225 : -1860077452) {
                  case -1860077452:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e7e7c6[var0] = var7;
                     return var7;
                  case 699136225:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (120205420) {
                        case 120205420:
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
      _b_3636ea[0] = new byte[]{-26, 68, 65, 39, -94, 100, -73, 71, 3, 63, 61, 105};
      _b_3636ea[1] = new byte[]{107, -23, 113, -71, 47, -55, -121, -60, -107, -107, 67, -4, 17, 116, -46, 64, -58, -89, 37, -72, -108, -126};
      _b_3636ea[2] = new byte[]{-103, 66, 47, 27, -35, 98, -39, 102, 111, 40, 29, 94, -29, -33, -116, -30, 52, 12, 123, 26, 102, 41};
      _b_3636ea[3] = new byte[]{-96, -6, -19, -23, -77, -63, 74, -120, 84, -47, -102, -70, -36, 126, 75, 4, 28, -87, -87, -11, 65};
      _b_3636ea[4] = new byte[]{-51, 31, -101, 80, -45, 32, 34, 41, 59, 102, -20, 0, -5, -106, 53, -28, 123, 7, -58, 86, 42, 109, -120, 122, -92};
      _b_3636ea[5] = new byte[]{-101, 76, 80, 63, -123, 115, -23, 70, 109, 53, 39, 111, -83, -59, -2, -117, 45, 84, 13, 57, 124, 62, 67, 21, -25};
      _b_3636ea[6] = new byte[]{-65, 68, 9, -99, -95, 123, -80, -28, 73, 61, 126, -51, -119, -51, -89, 41, 9, 92, 84, -101, 88, 54, 26, -73, -58};
      _b_3636ea[7] = new byte[]{70, 107, -63, 97, 6, 75, 120, 23, -6, 13, -74, 62, 54, -95, 96, -56, -29, 35};
      _b_3636ea[8] = new byte[]{85, 70, -2, -61, 21, 102, 71, -75, -23, 32, -119, -100, 37, -116, 80, 109, -14, 27, -76, -43};
      _b_3636ea[9] = new byte[]{47, 91, -74, -67, 111, 123, 15, -53, -109, 61, -63, -30, 95, -111, 7, 8, -124, 21, -23, -87, -60};
      _b_3636ea[10] = new byte[]{99, -36, 110, 28, 35, -4, -41, 106, -33, -70, 25, 67, 19, 22, -49, -81, -62, -127, 36, 10};
      _b_3636ea[11] = new byte[]{-60, -115, 38, -2, -124, -83, -97, -120, 120, -21, 81, -95, -76, 71, -128, 86, 115, -45, 121, -29, 46};
      _b_3636ea[12] = new byte[]{93, 90, -36, 88, 29, 122, 101, 46, -31, 60, -85, 7, 45, -112, 119, -9, -17, 3, -111, 95};
      _b_3636ea[13] = new byte[]{-55, 38, -108, 58, -119, 6, 45, 76, 117, 64, -29, 101, -71, -20, 33, -110, 121, 114, -50, 59, 38, 69};
   }

   private static void _str_chunk_1() {
      _b_3636ea[14] = new byte[]{-30, -96, 76, -107, -94, -128, -11, -29, 94, -58, 59, -54, -110, 106, -25, 58, 80, -11, 6, -125};
      _b_3636ea[15] = new byte[]{-54, 27, 5, 119, -118, 59, -68, 1, 118, 125, 114, 40, -70, -47, -85, -45, 111, 81, 94};
      _b_3636ea[16] = new byte[]{109, -58, 53, -47, 45, -26, -116, -89, -47, -96, 66, -114, 29, 12, -100, 121, -54, -111};
      _b_3636ea[17] = new byte[]{-53, 11, -22, -77, -117, 43, 83, -59, 119, 109, -99, -20, -69, -63, 79, 30, 96, 64};
      _b_3636ea[18] = new byte[]{32, -114, -94, 45, 96, -82, 27, 91, -100, -24, -43, 114, 80, 68, 16, -102, -108};
      _b_3636ea[19] = new byte[]{111, -87, 90, -116, 47, -119, -29, -6, -45, -49, 45, -45, 31, 99, -22, 40, -59, -12, 9, -102};
      _b_3636ea[20] = new byte[]{-74, -46, 19, 110, -10, -14, -86, 24, 10, -76, 100, 49, -58, 24, -95, -35, 23, -120, 68, 101};
      _b_3636ea[21] = new byte[]{124, 10, -56, -56, 60, 42, 113, -66, -64, 108, -65, -105, 12, -64, 121, 108, -52, 94, -103, -42, -105};
      _b_3636ea[22] = new byte[]{19, -28, -128, -86, 83, -60, 57, -36, -81, -126, -9, -11, 99, 46, 42, 4, -70, -67};
      _b_3636ea[23] = new byte[]{-116, -4, -79, 4, -52, -36, 8, 114, 48, -102, -58, 91, -4, 54, 23, -96, 36, -88, -32, 26, 103};
      _b_3636ea[24] = new byte[]{-119, 102, 118, -25, -55, 70, -49, -111, 53, 0, 1, -72, -7, -84, -64, 73, 61};
      _b_3636ea[25] = new byte[]{44, 62, 46, 65, 108, 30, -105, 55, -112, 75, 89, 30, 81, -68, -63, -30, -124, 109, 115, 89, -113, 79, 55, 47};
      _b_3636ea[26] = new byte[]{-4, 104, -25, 35, -68, 72, 94, 85, 64, 15, -114, 120, -125, -28, 8, -128, 84, 59, -70, 59, 95, 25, -2, 77};
      _b_3636ea[27] = new byte[]{17, 12, -97, -99, 81, 44, 38, -21, -83, 98, -19, -49, 99, -58, 56, 50, -95, 89, -43, -105, -78, 125, -122, -13};
      _b_3636ea[28] = new byte[]{12, 45, 65, 103, 19, 29, -19, 21, -10, 89, 43};
   }

   private static void _str_chunk_2() {
      _b_3636ea[29] = new byte[]{51, 38, 10, -49, 35, 4, -68, -78, -120, 29, 125, -124, 17, -75};
      _b_3636ea[30] = new byte[]{-38, 28, -48, -91, -111, 47, 57, -44, 46, 105, -69, -31, -66, -106, 115, 0, 54, 66, -102, -94, 48, 121, -42, -61};
      _b_3636ea[31] = new byte[]{53, 112, -31, 27, 37, 85, 74, 104, -100};
      _b_3636ea[32] = new byte[]{97, -51, -81, -27, 125, -9, 17};
      _b_3636ea[33] = new byte[]{69, -101, 96, 66, 2};
      _b_3636ea[34] = new byte[]{-81, 4, 14, 45, -4, 50};
   }

   private void _native_api_49() {
   }

   private void _native_api_50() {
      switch ((4784 * 4785 & 1) != 0 ? 89744944 : 1715489648) {
         case 89744944:
            throw null;
         case 1715489648:
            _jvm_bridge_91(this, _str_c2df1a(0, 1874655250), -126767117 + 126777117);
            _jvm_bridge_92(this, _str_c2df1a(1, -242461281), -72907321 + 72907324);
            _jvm_bridge_93(this, _str_c2df1a(2, 1406336621), (144062123 ^ -144062110) + ((144062123 & -144062110) << 1));
            _jvm_bridge_94(this, _str_c2df1a(3, -1256500902), Sound.UI_BUTTON_CLICK.name());
            _jvm_bridge_95(this, _str_c2df1a(4, 392346937), -72259315 + 72259570);
            _jvm_bridge_96(this, _str_c2df1a(5, 2024402543), -1337381069 ^ -1337380916);
            _jvm_bridge_97(this, _str_c2df1a(6, -621746613), -267992086 + 267992341);
            _jvm_bridge_98(this, _str_c2df1a(7, 1010352311), Boolean.valueOf(((1706531773 ^ 1706531773) != 0)));
            _jvm_bridge_99(this, _str_c2df1a(8, -1643647580), Boolean.valueOf(((968850052 ^ 968850052) != 0)));
            _jvm_bridge_100(this, _str_c2df1a(9, -531631906), Boolean.valueOf(((-153779802 + 153779803) != 0)));
            _jvm_bridge_101(this, _str_c2df1a(10, 1100445586), Boolean.valueOf(((-242384525 + 242384526) != 0)));
            _jvm_bridge_102(this, _str_c2df1a(11, -1545656779), Boolean.valueOf(((-243344858 + 243344859) != 0)));
            _jvm_bridge_103(this, _str_c2df1a(12, 86372780), Boolean.valueOf(((1358646201 ^ 1358646200) != 0)));
            _jvm_bridge_104(this, _str_c2df1a(13, 1735232824), Boolean.valueOf(((2010946358 ^ 2010946359) != 0)));
            _jvm_bridge_105(this, _str_c2df1a(14, -927659245), Boolean.valueOf(((-210530116 + 210530117) != 0)));
            _jvm_bridge_106(this, _str_c2df1a(15, 721203259), Boolean.valueOf(((-147259196 + 147259197) != 0)));
            _jvm_bridge_107(this, _str_c2df1a(16, -1932759652), Boolean.valueOf(((-227800050 + 227800051) != 0)));
            _jvm_bridge_108(this, _str_c2df1a(17, -300703686), Boolean.valueOf((((159030727 ^ -159030726) + ((159030727 & -159030726) << 1)) != 0)));
            _jvm_bridge_109(this, _str_c2df1a(18, 1885021649), Boolean.valueOf((((425669 ^ -425668) + ((425669 & -425668) << 1)) != 0)));
            _jvm_bridge_110(this, _str_c2df1a(19, -777846114), Boolean.valueOf(((-103517961 + 103517962) != 0)));
            _jvm_bridge_111(this, _str_c2df1a(20, 871004487), Boolean.valueOf(((-245695872 + 245695873) != 0)));
            _jvm_bridge_112(this, _str_c2df1a(21, -1791909491), Boolean.valueOf(((-211327609 + 211327610) != 0)));
            _jvm_bridge_113(this, _str_c2df1a(22, -143044638), Boolean.valueOf((((182828352 ^ -182828351) + ((182828352 & -182828351) << 1)) != 0)));
            _jvm_bridge_114(this, _str_c2df1a(23, 1497913213), Boolean.valueOf(((1528623195 ^ 1528623194) != 0)));
            _jvm_bridge_115(this, _str_c2df1a(24, -1164980872), Boolean.valueOf((((266591287 ^ -266591286) + ((266591287 & -266591286) << 1)) != 0)));
            _jvm_bridge_116(this, _str_c2df1a(25, 483890653), Boolean.valueOf((((46989164 ^ -46989163) + ((46989164 & -46989163) << 1)) != 0)));
            _jvm_bridge_117(this, _str_c2df1a(26, 2115945229), Boolean.valueOf(((-1257739551 ^ -1257739552) != 0)));
            _jvm_bridge_118(this, _str_c2df1a(27, -1067014176), Boolean.valueOf((((119133522 ^ -119133521) + ((119133522 & -119133521) << 1)) != 0)));
            _jvm_bridge_119(this, _str_c2df1a(28, 565024506), Boolean.valueOf(((-32600776 + 32600777) != 0)));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_51() {
      switch ((8672 * 8673 & 1) != 0 ? 1831482838 : 240135410) {
         case 240135410:
            super.reload();
            _jvm_bridge_120(this);
            return;
         case 1831482838:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_52(byte[] var1) {
      switch ((9192 * 9193 & 1) != 0 ? 303498763 : 70429169) {
         case 70429169:
            switch (!super.reload(var1) ? 952281640 : -476358211) {
               case -476358211:
                  _jvm_bridge_121(this);
                  return (((235987738 ^ -235987737) + ((235987738 & -235987737) << 1)) != 0);
               case 952281640:
                  return ((-36579361 + 36579361) != 0);
               default:
                  throw null;
            }
         case 303498763:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_53() {
      switch ((3326 * 3327 & 1) != 0 ? -941158500 : 1676575036) {
         case -941158500:
            throw null;
         case 1676575036:
            switch (!_jvm_bridge_122(this) ? -1354561176 : -680297790) {
               case -1354561176:
                  this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_123()).whenComplete(_jvm_bridge_124(this));
               case -680297790:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_54() {
      switch ((8217 * 8218 & 1) != 0 ? 1060283845 : -69421444) {
         case -69421444:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(9640 ^ 9678),
                        (char)(22529 ^ 22628),
                        (char)(5213 ^ 5180),
                        (char)('\ue9f0' ^ '\ue984'),
                        (char)('춳' ^ '췆'),
                        (char)('錋' ^ '鍹'),
                        (char)(29425 ^ 29332),
                        (char)('\uef2b' ^ '\uef58'),
                        (char)(12384 ^ 12366),
                        (char)('숉' ^ '쉪'),
                        (char)(29726 ^ 29810),
                        (char)('\udfc5' ^ '\udfa4'),
                        (char)(25963 ^ 25861),
                        (char)('\ue4ae' ^ '\ue483'),
                        (char)(25319 ^ 25227),
                        (char)('襁' ^ '褮'),
                        (char)(11564 ^ 11599),
                        (char)(27631 ^ 27534),
                        (char)(13028 ^ 12944),
                        (char)(29452 ^ 29545)
                     }
                  )
               );
         case 1060283845:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_55() {
      switch ((66 * 67 & 1) != 0 ? -1374725547 : 1908211333) {
         case -1374725547:
            throw null;
         case 1908211333:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('\ue260' ^ '\ue201'),
                        (char)('룵' ^ '뢀'),
                        (char)('ꬣ' ^ 'ꭗ'),
                        (char)(29206 ^ 29305),
                        (char)('赎' ^ '赣'),
                        (char)(21644 ^ 21758),
                        (char)(27403 ^ 27502),
                        (char)('믠' ^ '뮌'),
                        (char)(28121 ^ 28086),
                        (char)('苋' ^ '芪'),
                        (char)(23256 ^ 23228)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_56() {
      switch ((8575 * 8576 & 1) != 0 ? 1675245968 : 2082190535) {
         case 1675245968:
            throw null;
         case 2082190535:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('\ueb4f' ^ '\ueb29'),
                        (char)(27893 ^ 27792),
                        (char)(24216 ^ 24313),
                        (char)('\ud838' ^ '\ud84c'),
                        (char)('합' ^ '픜'),
                        (char)('霨' ^ '靚'),
                        (char)('촤' ^ '쵁'),
                        (char)(19757 ^ 19806),
                        (char)(23734 ^ 23704),
                        (char)('콎' ^ '켾'),
                        (char)(23772 ^ 23728),
                        (char)('鶸' ^ '鷙'),
                        (char)('\ude0a' ^ '\ude69'),
                        (char)(10012 ^ 10105),
                        (char)(28822 ^ 28859),
                        (char)(11697 ^ 11731),
                        (char)('\ue8c6' ^ '\ue8aa'),
                        (char)('쓌' ^ '쒣'),
                        (char)(32347 ^ 32312),
                        (char)(19085 ^ 19174),
                        (char)('윩' ^ '위'),
                        (char)('몾' ^ '뫛'),
                        (char)('픀' ^ '핸'),
                        (char)(8729 ^ 8809)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_57() {
      switch ((7786 * 7787 & 1) != 0 ? -1489257336 : 1288613543) {
         case -1489257336:
            throw null;
         case 1288613543:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(23181 ^ 23275),
                        (char)('향' ^ '헀'),
                        (char)('舓' ^ '色'),
                        (char)('褉' ^ '襽'),
                        (char)(29821 ^ 29704),
                        (char)(17103 ^ 17085),
                        (char)('흫' ^ '휎'),
                        (char)('\ue550' ^ '\ue523'),
                        (char)('\ue5c1' ^ '\ue5ef'),
                        (char)('藮' ^ '薌'),
                        (char)(30309 ^ 30231),
                        (char)(18966 ^ 19059),
                        (char)(12831 ^ 12926),
                        (char)('閡' ^ '闊'),
                        (char)(18318 ^ 18339),
                        (char)(18330 ^ 18424),
                        (char)(22101 ^ 22073),
                        (char)('鵜' ^ '鴳'),
                        (char)('폢' ^ '펁'),
                        (char)('쿁' ^ '쾪'),
                        (char)(7548 ^ 7505),
                        (char)(25950 ^ 25915),
                        (char)(4628 ^ 4716),
                        (char)('薱' ^ '藁')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_58() {
      switch ((4256 * 4257 & 1) != 0 ? -796740903 : -1199336957) {
         case -1199336957:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(28719 ^ 28745),
                        (char)(5317 ^ 5280),
                        (char)(14462 ^ 14367),
                        (char)(20916 ^ 20928),
                        (char)(31503 ^ 31610),
                        (char)(21042 ^ 21056),
                        (char)(16122 ^ 16031),
                        (char)(13366 ^ 13381),
                        (char)(17645 ^ 17603),
                        (char)('\udbf2' ^ '\udb99'),
                        (char)('词' ^ '认'),
                        (char)(6218 ^ 6182),
                        (char)('윷' ^ '읛'),
                        (char)(11730 ^ 11775),
                        (char)(6768 ^ 6677),
                        (char)(20136 ^ 20166),
                        (char)('\udbcb' ^ '\udbbf'),
                        (char)('믭' ^ '뮄'),
                        (char)(31667 ^ 31687),
                        (char)('뢏' ^ '룶'),
                        (char)('꾼' ^ '꾑'),
                        (char)('ꑺ' ^ 'ꐟ'),
                        (char)(32496 ^ 32392),
                        (char)('\udfc0' ^ '\udfb0')
                     }
                  )
               );
         case -796740903:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_59() {
      switch ((9576 * 9577 & 1) != 0 ? -301965791 : 703715604) {
         case -301965791:
            throw null;
         case 703715604:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(30063 ^ 29961),
                        (char)(16965 ^ 16928),
                        (char)(10133 ^ 10228),
                        (char)('쒺' ^ '쓎'),
                        (char)('ꈣ' ^ 'ꉖ'),
                        (char)('췵' ^ '춇'),
                        (char)('諏' ^ '說'),
                        (char)(12057 ^ 12138),
                        (char)('ꣷ' ^ '꣙'),
                        (char)(24507 ^ 24536),
                        (char)('裎' ^ '袢'),
                        (char)('힁' ^ 'ퟠ'),
                        (char)(29245 ^ 29267),
                        (char)('믇' ^ '믪'),
                        (char)(5979 ^ 5944),
                        (char)(17200 ^ 17240),
                        (char)('졋' ^ '젪'),
                        (char)(29791 ^ 29739)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_60() {
      switch ((2910 * 2911 & 1) != 0 ? 1797204982 : 779722340) {
         case 779722340:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('믦' ^ '뮀'),
                        (char)('ꧨ' ^ 'ꦍ'),
                        (char)(11667 ^ 11762),
                        (char)('\uef74' ^ '\uef00'),
                        (char)(24342 ^ 24419),
                        (char)('艝' ^ '舯'),
                        (char)(4637 ^ 4728),
                        (char)('송' ^ '쇒'),
                        (char)('适' ^ '逬'),
                        (char)(15501 ^ 15598),
                        (char)(5382 ^ 5482),
                        (char)(5621 ^ 5524),
                        (char)('\udbf5' ^ '\udb9b'),
                        (char)('꿴' ^ '꿙'),
                        (char)('쉈' ^ '숻'),
                        (char)('\udce9' ^ '\udc9d'),
                        (char)(4663 ^ 4696),
                        (char)(32335 ^ 32317),
                        (char)('췁' ^ '춠'),
                        (char)('ꯂ' ^ 'ꮥ'),
                        (char)('諼' ^ '誙')
                     }
                  )
               );
         case 1797204982:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_61() {
      switch ((1860 * 1861 & 1) != 0 ? 205491759 : -590946531) {
         case -590946531:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(18191 ^ 18281),
                        (char)('갿' ^ '걚'),
                        (char)(13793 ^ 13696),
                        (char)('\ue6e5' ^ '\ue691'),
                        (char)(8497 ^ 8516),
                        (char)(23478 ^ 23492),
                        (char)(28419 ^ 28518),
                        (char)('錳' ^ '鍀'),
                        (char)('\udc9c' ^ '\udcb2'),
                        (char)(24824 ^ 24731),
                        (char)('鐪' ^ '鑆'),
                        (char)('驨' ^ '騉'),
                        (char)(14378 ^ 14404),
                        (char)('ꔫ' ^ 'ꔆ'),
                        (char)('\ue588' ^ '\ue5eb'),
                        (char)(23363 ^ 23345),
                        (char)('ꛎ' ^ 'ꚫ'),
                        (char)(29818 ^ 29723),
                        (char)(17084 ^ 17096),
                        (char)(15418 ^ 15455)
                     }
                  )
               );
         case 205491759:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_62() {
      switch ((9765 * 9766 & 1) != 0 ? -37651226 : 110620351) {
         case -37651226:
            throw null;
         case 110620351:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('ꬡ' ^ 'ꭇ'),
                        (char)(18501 ^ 18464),
                        (char)(12681 ^ 12776),
                        (char)('쏒' ^ '쎦'),
                        (char)('읛' ^ '윮'),
                        (char)('\ue040' ^ '\ue032'),
                        (char)(28414 ^ 28315),
                        (char)(7811 ^ 7920),
                        (char)(12140 ^ 12098),
                        (char)(29332 ^ 29431),
                        (char)(27875 ^ 27791),
                        (char)(4810 ^ 4779),
                        (char)('멂' ^ '먬'),
                        (char)(15498 ^ 15527),
                        (char)(29483 ^ 29519),
                        (char)(14198 ^ 14111),
                        (char)(20803 ^ 20784),
                        (char)(24477 ^ 24575),
                        (char)(8718 ^ 8815),
                        (char)('꽘' ^ '꼶'),
                        (char)(26021 ^ 26049)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_63() {
      switch ((9039 * 9040 & 1) != 0 ? -234648502 : -896919359) {
         case -896919359:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(5097 ^ 5007),
                        (char)('\udad3' ^ '\udab6'),
                        (char)(13156 ^ 13061),
                        (char)(13283 ^ 13207),
                        (char)(22441 ^ 22492),
                        (char)('븡' ^ '빓'),
                        (char)(4428 ^ 4393),
                        (char)('\uda31' ^ '\uda42'),
                        (char)('ꥼ' ^ 'ꥒ'),
                        (char)(27232 ^ 27139),
                        (char)(18014 ^ 17970),
                        (char)('긆' ^ '깧'),
                        (char)('\ue631' ^ '\ue65f'),
                        (char)('\uef4e' ^ '\uef63'),
                        (char)(10638 ^ 10727),
                        (char)('넒' ^ '논'),
                        (char)('\ue93a' ^ '\ue94c'),
                        (char)('酚' ^ '鄿'),
                        (char)('薄' ^ '藷'),
                        (char)(11903 ^ 11787)
                     }
                  )
               );
         case -234648502:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_64() {
      switch ((8514 * 8515 & 1) != 0 ? 1945162032 : 570270783) {
         case 570270783:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('썟' ^ '쌹'),
                        (char)(14716 ^ 14617),
                        (char)('臯' ^ '膎'),
                        (char)('\ue97a' ^ '\ue90e'),
                        (char)('蝑' ^ '蜤'),
                        (char)(7920 ^ 7810),
                        (char)('\ua4c9' ^ '꒬'),
                        (char)(29244 ^ 29263),
                        (char)(7390 ^ 7408),
                        (char)('컿' ^ '캜'),
                        (char)('딨' ^ '땄'),
                        (char)(27244 ^ 27149),
                        (char)('큻' ^ '퀕'),
                        (char)('웮' ^ '웃'),
                        (char)(15131 ^ 15212),
                        (char)(25455 ^ 25350),
                        (char)('\udcfc' ^ '\udc88'),
                        (char)('艵' ^ '舝'),
                        (char)(24999 ^ 25027),
                        (char)(20551 ^ 20533),
                        (char)(20473 ^ 20376),
                        (char)(28734 ^ 28745)
                     }
                  )
               );
         case 1945162032:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_65() {
      switch ((8802 * 8803 & 1) != 0 ? 1937862777 : 1830572080) {
         case 1830572080:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(21732 ^ 21634),
                        (char)(10704 ^ 10677),
                        (char)('욂' ^ '웣'),
                        (char)('ꑃ' ^ 'ꐷ'),
                        (char)('肵' ^ '胀'),
                        (char)(29399 ^ 29349),
                        (char)(7708 ^ 7801),
                        (char)(7103 ^ 7116),
                        (char)('윫' ^ '윅'),
                        (char)(6554 ^ 6649),
                        (char)(17684 ^ 17784),
                        (char)('놛' ^ '뇺'),
                        (char)(7080 ^ 7110),
                        (char)('\uede8' ^ '\uedc5'),
                        (char)(21819 ^ 21842),
                        (char)(17884 ^ 17842),
                        (char)(27134 ^ 27016),
                        (char)(11672 ^ 11761),
                        (char)('륣' ^ '뤗'),
                        (char)(19372 ^ 19401)
                     }
                  )
               );
         case 1937862777:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_66() {
      switch ((7685 * 7686 & 1) != 0 ? 1036654505 : 801331222) {
         case 801331222:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(24077 ^ 24171),
                        (char)(25156 ^ 25121),
                        (char)(23142 ^ 23047),
                        (char)(14778 ^ 14798),
                        (char)('\udd5e' ^ '\udd2b'),
                        (char)('ꃺ' ^ 'ꂈ'),
                        (char)(5436 ^ 5465),
                        (char)(6558 ^ 6637),
                        (char)('騍' ^ '騣'),
                        (char)(8895 ^ 8924),
                        (char)(29830 ^ 29930),
                        (char)('苹' ^ '芘'),
                        (char)('\ue8eb' ^ '\ue885'),
                        (char)(19476 ^ 19513),
                        (char)(31786 ^ 31814),
                        (char)('듡' ^ '뒄'),
                        (char)('鳔' ^ '鲵'),
                        (char)('\uddb3' ^ '\uddc5'),
                        (char)(17932 ^ 18025)
                     }
                  )
               );
         case 1036654505:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_67() {
      switch ((9262 * 9263 & 1) != 0 ? -1116139906 : 523692246) {
         case -1116139906:
            throw null;
         case 523692246:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(15853 ^ 15755),
                        (char)(14636 ^ 14665),
                        (char)('\uea98' ^ '\ueaf9'),
                        (char)(15633 ^ 15717),
                        (char)('얲' ^ '엇'),
                        (char)('铱' ^ '钃'),
                        (char)('둾' ^ '됛'),
                        (char)(12539 ^ 12424),
                        (char)(8719 ^ 8737),
                        (char)('푾' ^ '퐝'),
                        (char)('莡' ^ '菍'),
                        (char)('븜' ^ '빽'),
                        (char)(9334 ^ 9240),
                        (char)('꧓' ^ 'ꧾ'),
                        (char)('觋' ^ '覠'),
                        (char)('털' ^ '텑'),
                        (char)(17005 ^ 16910),
                        (char)(20220 ^ 20119)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_68() {
      switch ((2463 * 2464 & 1) != 0 ? 1061609263 : 1526328420) {
         case 1061609263:
            throw null;
         case 1526328420:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(15044 ^ 15010),
                        (char)(7248 ^ 7221),
                        (char)(31739 ^ 31642),
                        (char)(27990 ^ 27938),
                        (char)('ꈳ' ^ 'ꉆ'),
                        (char)('쯄' ^ '쮶'),
                        (char)('ꝡ' ^ '꜄'),
                        (char)('쯁' ^ '쮲'),
                        (char)(15190 ^ 15224),
                        (char)('층' ^ '칖'),
                        (char)('螓' ^ '蟿'),
                        (char)('\ue05a' ^ '\ue03b'),
                        (char)('驣' ^ '騍'),
                        (char)('뛁' ^ '뛬'),
                        (char)(25671 ^ 25632),
                        (char)('\ue3dc' ^ '\ue3b0'),
                        (char)(25040 ^ 25023),
                        (char)('헙' ^ '햮')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_69() {
      switch ((4170 * 4171 & 1) != 0 ? 42682157 : 2127412387) {
         case 42682157:
            throw null;
         case 2127412387:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('ꉸ' ^ 'ꈞ'),
                        (char)(9060 ^ 8961),
                        (char)(8032 ^ 7937),
                        (char)(21527 ^ 21603),
                        (char)('뗬' ^ '떙'),
                        (char)('턔' ^ '텦'),
                        (char)(20749 ^ 20840),
                        (char)('\ue3b6' ^ '\ue3c5'),
                        (char)('샿' ^ '샑'),
                        (char)('\ue5df' ^ '\ue5bc'),
                        (char)('뇡' ^ '농'),
                        (char)('뱿' ^ '밞'),
                        (char)(4412 ^ 4434),
                        (char)(14279 ^ 14314),
                        (char)('녿' ^ '넏'),
                        (char)('쭾' ^ '쬈'),
                        (char)('轃' ^ '輳')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_70() {
      switch ((9420 * 9421 & 1) != 0 ? 627421151 : -1106308543) {
         case -1106308543:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(31951 ^ 31913),
                        (char)('ꐛ' ^ 'ꑾ'),
                        (char)(25357 ^ 25452),
                        (char)('ꗣ' ^ 'ꖗ'),
                        (char)('깔' ^ '긡'),
                        (char)('얲' ^ '엀'),
                        (char)('뫈' ^ '몭'),
                        (char)('\uea00' ^ '\uea73'),
                        (char)(16332 ^ 16354),
                        (char)('铒' ^ '钱'),
                        (char)(21303 ^ 21339),
                        (char)('\ueaaa' ^ '\ueacb'),
                        (char)(22444 ^ 22466),
                        (char)(29224 ^ 29189),
                        (char)(8164 ^ 8086),
                        (char)(23795 ^ 23702),
                        (char)('酣' ^ '鄍'),
                        (char)(19987 ^ 20082),
                        (char)('퀣' ^ '큎'),
                        (char)(32160 ^ 32197)
                     }
                  )
               );
         case 627421151:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_71() {
      switch ((3770 * 3771 & 1) != 0 ? 161433753 : 355935144) {
         case 161433753:
            throw null;
         case 355935144:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(28085 ^ 28115),
                        (char)('멥' ^ '먀'),
                        (char)(6525 ^ 6428),
                        (char)('鞐' ^ '韤'),
                        (char)('늇' ^ '닲'),
                        (char)(32656 ^ 32738),
                        (char)('쒉' ^ '쓬'),
                        (char)(5976 ^ 5931),
                        (char)(17332 ^ 17306),
                        (char)(9053 ^ 9022),
                        (char)(20100 ^ 20200),
                        (char)(10790 ^ 10823),
                        (char)('\ue0da' ^ '\ue0b4'),
                        (char)('꽎' ^ '꽣'),
                        (char)(24997 ^ 25045),
                        (char)('覰' ^ '观'),
                        (char)('\ue6bf' ^ '\ue6da'),
                        (char)('\udb79' ^ '\udb1f'),
                        (char)('\udd16' ^ '\udd7f'),
                        (char)(24474 ^ 24546)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_72() {
      switch ((8100 * 8101 & 1) != 0 ? -398945640 : -468213885) {
         case -468213885:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(22676 ^ 22770),
                        (char)(26600 ^ 26509),
                        (char)('홄' ^ '혥'),
                        (char)('뿧' ^ '뾓'),
                        (char)(19866 ^ 19951),
                        (char)(27745 ^ 27667),
                        (char)('ꆮ' ^ 'ꇋ'),
                        (char)(18221 ^ 18270),
                        (char)(4494 ^ 4512),
                        (char)('곯' ^ '게'),
                        (char)(8628 ^ 8664),
                        (char)('\ue58a' ^ '\ue5eb'),
                        (char)('\ue847' ^ '\ue829'),
                        (char)(14216 ^ 14245),
                        (char)(19387 ^ 19400),
                        (char)(20472 ^ 20381),
                        (char)('\udc24' ^ '\udc50'),
                        (char)(5308 ^ 5332),
                        (char)(30144 ^ 30127),
                        (char)('\uec84' ^ '\uece9'),
                        (char)('왪' ^ '옏')
                     }
                  )
               );
         case -398945640:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_73() {
      switch ((9598 * 9599 & 1) != 0 ? 1825245622 : 1645788791) {
         case 1645788791:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('픚' ^ '핼'),
                        (char)('\ue198' ^ '\ue1fd'),
                        (char)(18551 ^ 18454),
                        (char)('荬' ^ '茘'),
                        (char)(27960 ^ 27981),
                        (char)('\ue34b' ^ '\ue339'),
                        (char)('觵' ^ '覐'),
                        (char)(14345 ^ 14458),
                        (char)(6299 ^ 6325),
                        (char)('꺗' ^ '껴'),
                        (char)('뿱' ^ '뾝'),
                        (char)('퓎' ^ '풯'),
                        (char)(12621 ^ 12579),
                        (char)('\udf06' ^ '\udf2b'),
                        (char)(23711 ^ 23803),
                        (char)(10708 ^ 10673),
                        (char)('\ue6e1' ^ '\ue68d'),
                        (char)(24136 ^ 24096),
                        (char)(13913 ^ 13878),
                        (char)(10300 ^ 10321),
                        (char)('蝜' ^ '蜹')
                     }
                  )
               );
         case 1825245622:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_74() {
      switch ((3252 * 3253 & 1) != 0 ? -639979791 : 8568932) {
         case -639979791:
            throw null;
         case 8568932:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('롘' ^ '렾'),
                        (char)(24872 ^ 24909),
                        (char)(12691 ^ 12786),
                        (char)(15147 ^ 15199),
                        (char)('萀' ^ '葵'),
                        (char)('髍' ^ '骿'),
                        (char)('\uefb3' ^ '\uefd6'),
                        (char)('象' ^ '谒'),
                        (char)('\ue7b3' ^ '\ue79d'),
                        (char)(4942 ^ 4909),
                        (char)(24008 ^ 23972),
                        (char)(22071 ^ 22102),
                        (char)(18375 ^ 18345),
                        (char)(10523 ^ 10550),
                        (char)('폾' ^ '펖'),
                        (char)('褗' ^ '襸'),
                        (char)('鞴' ^ '韙'),
                        (char)(25311 ^ 25274)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private boolean _native_api_75() {
      switch ((3175 * 3176 & 1) != 0 ? -465496428 : 2046620043) {
         case -465496428:
            throw null;
         case 2046620043:
            return this.config
               .getBoolean(
                  new String(
                     new char[]{
                        (char)(9547 ^ 9517),
                        (char)('뱾' ^ '받'),
                        (char)('菹' ^ '莘'),
                        (char)('섕' ^ '셡'),
                        (char)(9684 ^ 9633),
                        (char)('녒' ^ '넠'),
                        (char)(17415 ^ 17506),
                        (char)('떽' ^ '뗎'),
                        (char)('뭧' ^ '뭉'),
                        (char)(21142 ^ 21237),
                        (char)(26626 ^ 26734),
                        (char)('鏝' ^ '鎼'),
                        (char)(15629 ^ 15715),
                        (char)('\ud950' ^ '\ud97d'),
                        (char)(14174 ^ 14122),
                        (char)('褨' ^ '襇'),
                        (char)('\uea1d' ^ '\uea6d')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private int _native_api_76() {
      switch ((8432 * 8433 & 1) != 0 ? -1283346826 : -1070651466) {
         case -1283346826:
            throw null;
         case -1070651466:
            return this.config
               .getInt(
                  new String(
                     new char[]{
                        (char)(44290 ^ 44385),
                        (char)(47774 ^ 47852),
                        (char)(51727 ^ 51818),
                        (char)(23654 ^ 23559),
                        (char)(22523 ^ 22415),
                        (char)(39221 ^ 39248),
                        (char)(44988 ^ 44946),
                        (char)(48122 ^ 48010),
                        (char)(11527 ^ 11637),
                        (char)(9209 ^ 9104),
                        (char)(55586 ^ 55617),
                        (char)(35776 ^ 35749)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private int _native_api_77() {
      switch ((8542 * 8543 & 1) != 0 ? 1839485177 : 1676592854) {
         case 1676592854:
            return this.config
               .getInt(
                  new String(
                     new char[]{
                        (char)(55239 ^ 55204),
                        (char)(54757 ^ 54679),
                        (char)(35636 ^ 35665),
                        (char)(13796 ^ 13701),
                        (char)(26326 ^ 26274),
                        (char)(9429 ^ 9392),
                        (char)(10150 ^ 10120),
                        (char)(48924 ^ 49009),
                        (char)(10451 ^ 10426),
                        (char)(13319 ^ 13417),
                        (char)(42038 ^ 42011),
                        (char)(15359 ^ 15249),
                        (char)(4287 ^ 4318),
                        (char)(59174 ^ 59211),
                        (char)(10697 ^ 10668),
                        (char)(44828 ^ 44849),
                        (char)(50518 ^ 50490),
                        (char)(57231 ^ 57322),
                        (char)(22565 ^ 22603),
                        (char)(48820 ^ 48851),
                        (char)(33259 ^ 33183),
                        (char)(5862 ^ 5774)
                     }
                  )
               );
         case 1839485177:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_78() {
      switch ((7076 * 7077 & 1) != 0 ? 375355480 : 1110167351) {
         case 375355480:
            throw null;
         case 1110167351:
            return this.config
               .getInt(
                  new String(
                     new char[]{
                        (char)(42328 ^ 42299),
                        (char)(21077 ^ 21031),
                        (char)(53050 ^ 53087),
                        (char)(53808 ^ 53841),
                        (char)(30699 ^ 30623),
                        (char)(29368 ^ 29405),
                        (char)(49462 ^ 49432),
                        (char)(55638 ^ 55611),
                        (char)(9299 ^ 9266),
                        (char)(34187 ^ 34291),
                        (char)(42674 ^ 42655),
                        (char)(45212 ^ 45298),
                        (char)(21500 ^ 21405),
                        (char)(5611 ^ 5510),
                        (char)(47827 ^ 47798),
                        (char)(8103 ^ 8074),
                        (char)(43485 ^ 43441),
                        (char)(28772 ^ 28673),
                        (char)(37324 ^ 37282),
                        (char)(22127 ^ 22024),
                        (char)(4978 ^ 4870),
                        (char)(49300 ^ 49404)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Sound _native_api_79() {
      if ((7784 * 7785 & 1) != 0) {
         throw null;
      } else {
         String var1 = this.config
            .getString(
               new String(
                  new char[]{
                     (char)(26680 ^ 26709),
                     (char)(21959 ^ 21922),
                     (char)('챘' ^ '찶'),
                     (char)('랛' ^ '럮'),
                     (char)(12117 ^ 12152),
                     (char)(14798 ^ 14759),
                     (char)(23338 ^ 23390),
                     (char)('ꆟ' ^ 'ꇺ'),
                     (char)('냰' ^ '낝'),
                     (char)('떱' ^ '떟'),
                     (char)(20837 ^ 20742),
                     (char)(11489 ^ 11405),
                     (char)('꒦' ^ '\ua4cf'),
                     (char)(15743 ^ 15644),
                     (char)('꛶' ^ 'ꚝ'),
                     (char)('뇡' ^ '뇌'),
                     (char)('둬' ^ '됟'),
                     (char)('驙' ^ '騶'),
                     (char)('짢' ^ '즗'),
                     (char)(8175 ^ 8065),
                     (char)(31696 ^ 31668)
                  }
               )
            );

         try {
            return Sound.valueOf(var1);
         } catch (NullPointerException | IllegalArgumentException var3) {
            return null;
         }
      }
   }

   private Color _native_api_80() {
      switch ((9391 * 9392 & 1) != 0 ? 405825668 : 1294979204) {
         case 405825668:
            throw null;
         case 1294979204:
            int var1 = this.config
               .getInt(
                  new String(
                     new char[]{
                        (char)(31075 ^ 30976),
                        (char)(27242 ^ 27142),
                        (char)('Ꞡ' ^ 'ꟁ'),
                        (char)('텠' ^ '턎'),
                        (char)('\ue7ed' ^ '\ue7c3'),
                        (char)('肸' ^ '胜'),
                        (char)(15425 ^ 15396),
                        (char)(12959 ^ 13049),
                        (char)(8725 ^ 8820),
                        (char)(25750 ^ 25827),
                        (char)(12482 ^ 12462),
                        (char)(29184 ^ 29300),
                        (char)('醱' ^ '醜'),
                        (char)('쁕' ^ '쀲'),
                        (char)('腑' ^ '脽'),
                        (char)(22842 ^ 22869),
                        (char)('콒' ^ '켥'),
                        (char)(29847 ^ 29882),
                        (char)('띉' ^ '뜪'),
                        (char)('귏' ^ '궠'),
                        (char)(20657 ^ 20701),
                        (char)('뺼' ^ '뻓'),
                        (char)('욡' ^ '웓'),
                        (char)('\ue065' ^ '\ue04b'),
                        (char)('魺' ^ '鬈')
                     }
                  )
               );
            int var2 = this.config
               .getInt(
                  new String(
                     new char[]{
                        (char)('쌛' ^ '썸'),
                        (char)('쿲' ^ '쾞'),
                        (char)(16069 ^ 16036),
                        (char)(4719 ^ 4609),
                        (char)('\ue776' ^ '\ue758'),
                        (char)(17171 ^ 17271),
                        (char)('쿦' ^ '쾃'),
                        (char)(9867 ^ 9965),
                        (char)('ꍰ' ^ 'ꌑ'),
                        (char)('겧' ^ '곒'),
                        (char)('ꙍ' ^ '꘡'),
                        (char)(29673 ^ 29597),
                        (char)('\ue4ef' ^ '\ue4c2'),
                        (char)('ꟻ' ^ 'Ꞝ'),
                        (char)(9900 ^ 9920),
                        (char)('\ue972' ^ '\ue91d'),
                        (char)('ꗽ' ^ 'ꖊ'),
                        (char)('鳾' ^ '鳓'),
                        (char)(31621 ^ 31718),
                        (char)('꺿' ^ '껐'),
                        (char)(12859 ^ 12887),
                        (char)(12441 ^ 12534),
                        (char)(5014 ^ 5092),
                        (char)(8021 ^ 8059),
                        (char)('\ud95f' ^ '\ud938')
                     }
                  )
               );
            int var3 = this.config.getInt(_str_c2df1a(6, -621746613));
            return Color.fromRGB(var1, var2, var3);
         default:
            throw null;
      }
   }

   private boolean _native_api_81(ClanPermission var1) {
      switch ((6087 * 6088 & 1) != 0 ? 2047498436 : -1457456630) {
         case -1457456630:
            YamlConfiguration var10000 = this.config;
            String var2 = _jvm_bridge_125(var1);
            return var10000.getBoolean(
               new String(
                     new char[]{
                        (char)('뚯' ^ '뛌'),
                        (char)('ힴ' ^ 'ퟘ'),
                        (char)('퍯' ^ '팎'),
                        (char)(12807 ^ 12905),
                        (char)(11919 ^ 11937),
                        (char)('촎' ^ '쵾'),
                        (char)('\ude1d' ^ '\ude78'),
                        (char)('옜' ^ '왮'),
                        (char)('谁' ^ '豬'),
                        (char)('\udafb' ^ '\udad5')
                     }
                  )
                  + var2
                  + new String(
                     new char[]{
                        (char)(12161 ^ 12207),
                        (char)('쩁' ^ '쨥'),
                        (char)('쁴' ^ '쀑'),
                        (char)('蜀' ^ '蝦'),
                        (char)('\ud8b7' ^ '\ud8d6'),
                        (char)('뀨' ^ '끝'),
                        (char)(30861 ^ 30945),
                        (char)(13463 ^ 13539),
                        (char)(14047 ^ 14066),
                        (char)('軐' ^ '躦'),
                        (char)(20464 ^ 20369),
                        (char)(30121 ^ 30149),
                        (char)('쓽' ^ '쒈'),
                        (char)(13232 ^ 13269)
                     }
                  )
            );
         case 2047498436:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_82(List var1, Throwable var2) {
      switch ((5885 * 5886 & 1) != 0 ? 368664051 : 1146716311) {
         case 368664051:
            throw null;
         case 1146716311:
            switch (var2 != null ? 1582681492 : 636339794) {
               case 636339794:
                  Iterator var3 = var1.iterator();

                  while (true) {
                     switch (var3.hasNext() ? 147350259 : 402432087) {
                        case 147350259:
                           String var4 = (String)var3.next();
                           this.clanManager.getClan(var4).thenAccept(_jvm_bridge_126());
                           switch (289344548) {
                              case 289344548:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 402432087:
                           return;
                        default:
                           throw null;
                     }
                  }
               case 1582681492:
                  Bukkit.getLogger()
                     .log(
                        Level.WARNING,
                        new String(
                           new char[]{
                              (char)(6763 ^ 6696),
                              (char)('\ue60d' ^ '\ue66c'),
                              (char)(27005 ^ 26899),
                              (char)(28837 ^ 28875),
                              (char)(5694 ^ 5713),
                              (char)('鍰' ^ '錄'),
                              (char)(30733 ^ 30765),
                              (char)('髏' ^ '骣'),
                              (char)('頟' ^ '顰'),
                              (char)('ꄾ' ^ 'ꅟ'),
                              (char)('뤾' ^ '륚'),
                              (char)('퀀' ^ '퀠'),
                              (char)('袤' ^ '裇'),
                              (char)(5522 ^ 5630),
                              (char)(10658 ^ 10691),
                              (char)(31984 ^ 31902),
                              (char)(15147 ^ 15192),
                              (char)(5295 ^ 5263),
                              (char)('쌔' ^ '썠'),
                              (char)('鱖' ^ '鰹'),
                              (char)(7898 ^ 7930),
                              (char)(26313 ^ 26300),
                              (char)('\uedac' ^ '\ueddc'),
                              (char)(32115 ^ 32023),
                              (char)(24138 ^ 24107),
                              (char)(32699 ^ 32719),
                              (char)('辌' ^ '迩'),
                              (char)(11782 ^ 11814),
                              (char)(29791 ^ 29752),
                              (char)('밍' ^ '뱡'),
                              (char)('ꬼ' ^ 'ꭓ'),
                              (char)('꺺' ^ '껍')
                           }
                        ),
                        var2
                     );
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_83(Clan var0) {
      switch ((9090 * 9091 & 1) != 0 ? -810661248 : 1523232882) {
         case -810661248:
            throw null;
         case 1523232882:
            switch (var0 != null ? -1539662858 : -1410228774) {
               case -1539662858:
                  var0.setGlow(((-587870470 ^ -587870470) != 0));
               case -1410228774:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static List _native_api_84(ClansDao var0) {
      switch ((8693 * 8694 & 1) != 0 ? -1925000008 : 1569004774) {
         case -1925000008:
            throw null;
         case 1569004774:
            Stream var10000 = var0.getAllClanNames().stream();
            Objects.requireNonNull(var0);
            return var10000.map(_jvm_bridge_127(var0)).filter(_jvm_bridge_128()).toList();
         default:
            throw null;
      }
   }

   private static ExtensionCallback _jvm_bridge_85() {
      return var0 -> _native_api_84(var0);
   }

   private static BiConsumer _jvm_bridge_86(ClansConfig var0) {
      return (var1, var2) -> this._native_api_82(var1, var2);
   }

   private static Consumer _jvm_bridge_87() {
      return var0 -> _native_api_83(var0);
   }

   private static Function _jvm_bridge_88(ClansDao var0) {
      return var0::getClanOwnerByName;
   }

   private static Predicate _jvm_bridge_89() {
      return Objects::nonNull;
   }

   private static void _native_clinit_90() {
      _c_e7e7c6 = new String[35];
      _b_3636ea = new byte[35][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_f4e9e1();
   }

   private static void _jvm_bridge_91(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_92(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_93(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_94(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_95(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_96(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_97(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_98(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_99(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_100(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_101(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_102(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_103(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_104(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_105(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_106(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_107(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_108(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_109(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_110(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_111(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_112(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_113(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_114(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_115(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_116(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_117(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_118(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_119(ClansConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_120(ClansConfig var0) {
      var0.applyGlowSetting();
   }

   private static void _jvm_bridge_121(ClansConfig var0) {
      var0.applyGlowSetting();
   }

   private static boolean _jvm_bridge_122(ClansConfig var0) {
      return var0.isClanGlowEnabled();
   }

   private static ExtensionCallback _jvm_bridge_123() {
      return _lambda_bridge_37();
   }

   private static BiConsumer _jvm_bridge_124(ClansConfig var0) {
      return _lambda_bridge_38(var0);
   }

   private static String _jvm_bridge_125(ClanPermission var0) {
      return var0.name();
   }

   private static Consumer _jvm_bridge_126() {
      return _lambda_bridge_39();
   }

   private static Function _jvm_bridge_127(ClansDao var0) {
      return _lambda_bridge_40(var0);
   }

   private static Predicate _jvm_bridge_128() {
      return _lambda_bridge_41();
   }
}
