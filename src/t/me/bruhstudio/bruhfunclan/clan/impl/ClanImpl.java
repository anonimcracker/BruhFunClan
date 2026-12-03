package t.me.bruhstudio.bruhfunclan.clan.impl;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.menu.Menu;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClanSettingsConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.menu.ClanStorageMenu;
import t.me.bruhstudio.bruhfunclan.misc.kolbasa4803251967;
import t.me.bruhstudio.bruhfunclan.theme.ThemeMessages;

public class ClanImpl implements Clan {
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
   private String ownerID;
   private String name;
   private int exp;
   private long balance;
   private ClanSettings settings;
   private boolean isAllyDamage;
   private List<String> members;
   private Map<String, Location> homes;
   private JdbiExecutor executor;
   private Menu storageMenu;
   private Map<Integer, ItemStack> unloadedStorage;
   private ClanStorageMenu storageLogic;
   private volatile boolean isDeleted;
   private boolean glow;
   private Color color;
   private Color defaultColor;
   private static String[] _c_9e149d;
   private static byte[][] _b_852bbb;

   public ClanImpl(
      String var1,
      String var2,
      int var3,
      long var4,
      ClanSettings var6,
      boolean var7,
      Collection<String> var8,
      Map<String, Location> var9,
      Map<Integer, ItemStack> var10,
      ClanStorageMenu var11,
      JdbiExecutor var12,
      boolean var13,
      Color var14,
      Color var15
   ) {
      this.ownerID = var1;
      this.name = var2;
      this.exp = var3;
      this.balance = var4;
      this.settings = var6;
      this.isAllyDamage = var7;
      this.members = new ArrayList<>(var8);
      this.homes = var9;
      this.executor = var12;
      this.storageLogic = var11;
      this.unloadedStorage = var10;
      this.glow = var13;
      this.color = var14;
      this.defaultColor = var15;
   }

   public String getName() {
      return this._native_api_109();
   }

   public void setName(String var1) {
      this._native_api_110(var1);
   }

   public int getMaxMembers() {
      return this._native_api_111();
   }

   public int getExp() {
      return this._native_api_112();
   }

   public void addExp(int var1) {
      this._native_api_113(var1);
   }

   public int getLevel() {
      return this._native_api_114();
   }

   public long getBalance() {
      return this._native_api_115();
   }

   public void invest(long var1) {
      this._native_api_116(var1);
   }

   public void withdraw(long var1) {
      this._native_api_117(var1);
   }

   public long getBalanceLimit() {
      return this._native_api_118();
   }

   public boolean isAllyDamage() {
      return this._native_api_119();
   }

   public void setAllyDamage(boolean var1) {
      this._native_api_120(var1);
   }

   public String getOwner() {
      return this._native_api_121();
   }

   public Collection<String> getMembers() {
      return this._native_api_122();
   }

   public void addMember(String var1) {
      this._native_api_123(var1);
   }

   public void kickMember(String var1) {
      this._native_api_124(var1);
   }

   public int getInventorySize() {
      return this._native_api_125();
   }

   public List<String> getAvailableColors() {
      return this._native_api_126();
   }

   public List<String> getNotAvailableColors() {
      return this._native_api_127();
   }

   public ClanSetting getSetting() {
      return this._native_api_128();
   }

   public Collection<String> getAvailableClanHomeNames() {
      return this._native_api_129();
   }

   public void addHome(String var1, Location var2) {
      this._native_api_130(var1, var2);
   }

   private String wrapLocation(Location var1) {
      return this._native_api_131(var1);
   }

   public void delHome(String var1) {
      this._native_api_132(var1);
   }

   public boolean hasHome(String var1) {
      return this._native_api_133(var1);
   }

   public Location getHome(String var1) {
      return this._native_api_134(var1);
   }

   public void sendMessage(String var1) {
      this._native_api_135(var1);
   }

   public void sendMessage(Collection<String> var1) {
      this._native_api_136(var1);
   }

   public void saveStorageItem(int var1, ItemStack var2) {
      this._native_api_137(var1, var2);
   }

   public void refreshStorage() {
      this._native_api_138();
   }

   public void openStorage(Player var1) {
      this._native_api_139(var1);
   }

   public boolean isDeleted() {
      return this._native_api_140();
   }

   public void delete() {
      this._native_api_141();
   }

   private void disposeStorage() {
      this._native_api_142();
   }

   public boolean isGlow() {
      return this._native_api_143();
   }

   public void setGlow(boolean var1) {
      this._native_api_144(var1);
   }

   public Color getColor() {
      return this._native_api_145();
   }

   public void setColor(Color var1) {
      this._native_api_146(var1);
   }

   public List<Player> getOnlineMembers() {
      return this._native_api_147();
   }

   @Override
   public boolean equals(Object var1) {
      return this._native_api_148(var1);
   }

   private static ExtensionConsumer _lambda_bridge_69(ClanImpl var0) {
      return _jvm_bridge_177(var0);
   }

   private static Function _lambda_bridge_70() {
      return _jvm_bridge_178();
   }

   private static Function _lambda_bridge_71() {
      return _jvm_bridge_179();
   }

   private static Predicate _lambda_bridge_72() {
      return _jvm_bridge_180();
   }

   private static Consumer _lambda_bridge_73(ClanSetting var0) {
      return _jvm_bridge_181(var0);
   }

   private static ExtensionConsumer _lambda_bridge_74(ClanImpl var0) {
      return _jvm_bridge_182(var0);
   }

   private static Function _lambda_bridge_75() {
      return _jvm_bridge_183();
   }

   private static ExtensionConsumer _lambda_bridge_76(ClanImpl var0) {
      return _jvm_bridge_184(var0);
   }

   private static Function _lambda_bridge_77() {
      return _jvm_bridge_185();
   }

   private static ExtensionConsumer _lambda_bridge_78(ClanImpl var0) {
      return _jvm_bridge_186(var0);
   }

   private static Function _lambda_bridge_79() {
      return _jvm_bridge_187();
   }

   private static ExtensionConsumer _lambda_bridge_80(ClanImpl var0) {
      return _jvm_bridge_188(var0);
   }

   private static Function _lambda_bridge_81() {
      return _jvm_bridge_189();
   }

   private static Function _lambda_bridge_82(String var0) {
      return _jvm_bridge_190(var0);
   }

   private static ExtensionConsumer _lambda_bridge_83(ClanImpl var0, String var1) {
      switch ((1672 * 1673 & 1) != 0 ? 466992586 : -632254586) {
         case -632254586:
            return _jvm_bridge_191(var0, var1);
         case 466992586:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_84() {
      return _jvm_bridge_192();
   }

   private static ExtensionConsumer _lambda_bridge_85(String var0) {
      return _jvm_bridge_193(var0);
   }

   private static Function _lambda_bridge_86() {
      return _jvm_bridge_194();
   }

   private static ExtensionConsumer _lambda_bridge_87(ClanImpl var0, String var1, Location var2) {
      switch ((5933 * 5934 & 1) != 0 ? -789918834 : -1586986165) {
         case -1586986165:
            return _jvm_bridge_195(var0, var1, var2);
         case -789918834:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_88() {
      return _jvm_bridge_196();
   }

   private static ExtensionConsumer _lambda_bridge_89(ClanImpl var0, String var1) {
      switch ((7511 * 7512 & 1) != 0 ? 116438194 : -508468356) {
         case -508468356:
            return _jvm_bridge_197(var0, var1);
         case 116438194:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_90() {
      return _jvm_bridge_198();
   }

   private static Consumer _lambda_bridge_91(String var0) {
      return _jvm_bridge_199(var0);
   }

   private static Consumer _lambda_bridge_92(Collection var0) {
      return _jvm_bridge_200(var0);
   }

   private static ExtensionConsumer _lambda_bridge_93(ClanImpl var0, int var1, ItemStack var2) {
      switch ((5341 * 5342 & 1) != 0 ? 42896547 : 962858478) {
         case 42896547:
            throw null;
         case 962858478:
            return _jvm_bridge_201(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_94() {
      return _jvm_bridge_202();
   }

   private static Runnable _lambda_bridge_95(ClanImpl var0) {
      return _jvm_bridge_203(var0);
   }

   private static Runnable _lambda_bridge_96(ClanImpl var0, Player var1) {
      switch ((6259 * 6260 & 1) != 0 ? -861904051 : 458069027) {
         case -861904051:
            throw null;
         case 458069027:
            return _jvm_bridge_204(var0, var1);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_97(ClanImpl var0) {
      return _jvm_bridge_205(var0);
   }

   private static ExtensionConsumer _lambda_bridge_98(ClanImpl var0, boolean var1) {
      switch ((6424 * 6425 & 1) != 0 ? 856650685 : -1260146944) {
         case -1260146944:
            return _jvm_bridge_206(var0, var1);
         case 856650685:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _lambda_bridge_99(ClanImpl var0, Color var1) {
      switch ((3887 * 3888 & 1) != 0 ? 300037023 : 1856901868) {
         case 300037023:
            throw null;
         case 1856901868:
            return _jvm_bridge_207(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_100() {
      return _jvm_bridge_208();
   }

   private static Predicate _lambda_bridge_101() {
      return _jvm_bridge_209();
   }

   private static Function _lambda_bridge_102() {
      return _jvm_bridge_210();
   }

   private static Consumer _lambda_bridge_103(Player var0) {
      return _jvm_bridge_211(var0);
   }

   private static void _sec_803278() {
   }

   static {
      _native_clinit_212();
   }

   private static String _str_20833c(int var0, int var1) {
      String var2 = _c_9e149d[var0];
      switch (var2 != null ? -1083748100 : -664086226) {
         case -1083748100:
            return var2;
         case -664086226:
            byte[] var3 = _b_852bbb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -72,
               -83,
               -47,
               -8,
               120,
               43,
               108,
               101,
               -104,
               7,
               118,
               89,
               -22,
               118,
               -91,
               4,
               -116,
               -34,
               -30,
               -111,
               -71,
               102,
               3,
               15,
               -72,
               93,
               -109,
               -77,
               53,
               -78,
               -30,
               -26
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1261799801 : 545713748) {
                  case -1261799801:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1330451469) {
                        case 1330451469:
                           continue;
                        default:
                           throw null;
                     }
                  case 545713748:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_9e149d[var0] = var7;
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
      _b_852bbb[0] = new byte[]{88, -105, 87, -118, -37, 4, -31, 27, 55, 102, -3, 42, 80, 93};
      _b_852bbb[1] = new byte[]{16, -43, 114, 24, -56, 87, -101, -123, 48, 106, -60, -73, 94, 6, 6, -12, 106, -95, 84, 113, 19, 10, -90, -29};
      _b_852bbb[2] = new byte[]{46, 35, 45, -90, -83, -73, -122, 57, 83};
      _b_852bbb[3] = new byte[]{-81, 28, -13, 80, 32, -105, 77};
      _b_852bbb[4] = new byte[]{-49, 87, -113, -10, 27};
      _b_852bbb[5] = new byte[]{-87, 60, 80, -112, 105, -69};
   }

   private String _native_api_109() {
      switch ((4525 * 4526 & 1) != 0 ? -1192490081 : 1667454547) {
         case -1192490081:
            throw null;
         case 1667454547:
            return this.name;
         default:
            throw null;
      }
   }

   private void _native_api_110(String var1) {
      switch ((8844 * 8845 & 1) != 0 ? 2042302780 : 1916998862) {
         case 1916998862:
            this.name = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_213(this)).exceptionally(_jvm_bridge_214());
            return;
         case 2042302780:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_111() {
      switch ((3243 * 3244 & 1) != 0 ? -1910649126 : -59888448) {
         case -1910649126:
            throw null;
         case -59888448:
            return _jvm_bridge_216(_jvm_bridge_215(this));
         default:
            throw null;
      }
   }

   private int _native_api_112() {
      switch ((6579 * 6580 & 1) != 0 ? 994779990 : 1335171955) {
         case 994779990:
            throw null;
         case 1335171955:
            return this.exp;
         default:
            throw null;
      }
   }

   private void _native_api_113(int var1) {
      switch ((6203 * 6204 & 1) != 0 ? 2009038681 : 1803959230) {
         case 1803959230:
            ClanSetting var2 = _jvm_bridge_217(this);
            this.exp += var1;
            ClanSetting var3 = _jvm_bridge_218(this);
            switch (var2 != var3 ? 1157622447 : -1895346245) {
               case 1157622447:
                  _jvm_bridge_220(this, _jvm_bridge_219(this.settings));
                  _jvm_bridge_222(this, _jvm_bridge_221(var3));
                  switch (_jvm_bridge_224(_jvm_bridge_223(var3)) != null ? -259848892 : -996477527) {
                     case -259848892:
                        _jvm_bridge_225(this).stream().map(_jvm_bridge_226()).filter(_jvm_bridge_227()).forEach(_jvm_bridge_228(var3));
                     case -996477527:
                        _jvm_bridge_231(Fun.I, this, _jvm_bridge_229(var2), _jvm_bridge_230(var3));
                        _jvm_bridge_232(this);
                        break;
                     default:
                        throw null;
                  }
               case -1895346245:
                  this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_233(this)).exceptionally(_jvm_bridge_234());
                  return;
               default:
                  throw null;
            }
         case 2009038681:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_114() {
      switch ((1564 * 1565 & 1) != 0 ? -1384643867 : -727867833) {
         case -1384643867:
            throw null;
         case -727867833:
            return _jvm_bridge_235(this.settings, this);
         default:
            throw null;
      }
   }

   private long _native_api_115() {
      switch ((5951 * 5952 & 1) != 0 ? -58072825 : -2046384910) {
         case -2046384910:
            return this.balance;
         case -58072825:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_116(long var1) {
      switch ((2387 * 2388 & 1) != 0 ? 1747886469 : -1609934818) {
         case -1609934818:
            this.balance += var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_236(this)).exceptionally(_jvm_bridge_237());
            return;
         case 1747886469:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_117(long var1) {
      switch ((1399 * 1400 & 1) != 0 ? -1238911143 : -432710779) {
         case -1238911143:
            throw null;
         case -432710779:
            this.balance -= var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_238(this)).exceptionally(_jvm_bridge_239());
            return;
         default:
            throw null;
      }
   }

   private long _native_api_118() {
      switch ((8105 * 8106 & 1) != 0 ? 1291484420 : 1895265096) {
         case 1291484420:
            throw null;
         case 1895265096:
            return _jvm_bridge_241(_jvm_bridge_240(this));
         default:
            throw null;
      }
   }

   private boolean _native_api_119() {
      switch ((7347 * 7348 & 1) != 0 ? 542761450 : 1288916569) {
         case 542761450:
            throw null;
         case 1288916569:
            return this.isAllyDamage;
         default:
            throw null;
      }
   }

   private void _native_api_120(boolean var1) {
      switch ((1621 * 1622 & 1) != 0 ? 1655227472 : -1654537166) {
         case -1654537166:
            this.isAllyDamage = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_242(this)).exceptionally(_jvm_bridge_243());
            return;
         case 1655227472:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_121() {
      switch ((4601 * 4602 & 1) != 0 ? 722552752 : -960690560) {
         case -960690560:
            return this.ownerID;
         case 722552752:
            throw null;
         default:
            throw null;
      }
   }

   private Collection<String> _native_api_122() {
      switch ((2190 * 2191 & 1) != 0 ? -208424423 : 421090244) {
         case -208424423:
            throw null;
         case 421090244:
            ArrayList var1 = new ArrayList<>(this.members);
            String var10001 = _jvm_bridge_244(this);
            Objects.requireNonNull(var10001);
            Collections.sort(var1, Comparator.comparing(_jvm_bridge_245(var10001), Comparator.reverseOrder()));
            return Collections.unmodifiableCollection(var1);
         default:
            throw null;
      }
   }

   private void _native_api_123(String var1) {
      switch ((7028 * 7029 & 1) != 0 ? 544730452 : -1804799794) {
         case -1804799794:
            switch (!this.members.contains(var1) ? -1424051779 : -934681441) {
               case -1424051779:
                  this.members.add(var1);
                  switch (Fun.I != null ? 1456967588 : 1517959565) {
                     case 1456967588:
                        switch (!var1.equalsIgnoreCase(this.ownerID) ? -1128278740 : -1055571734) {
                           case -1128278740:
                              _jvm_bridge_246(Fun.I, this, var1);
                           case -1055571734:
                              break;
                           default:
                              throw null;
                        }
                     case 1517959565:
                        this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_247(this, var1)).exceptionally(_jvm_bridge_248());
                        break;
                     default:
                        throw null;
                  }
               case -934681441:
                  return;
               default:
                  throw null;
            }
         case 544730452:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_124(String var1) {
      switch ((4937 * 4938 & 1) != 0 ? 1828649778 : -1025537529) {
         case -1025537529:
            switch (this.members.contains(var1) ? -133074155 : 1794268245) {
               case -133074155:
                  this.members.remove(var1);
                  this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_249(var1)).exceptionally(_jvm_bridge_250());
               case 1794268245:
                  return;
               default:
                  throw null;
            }
         case 1828649778:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_125() {
      switch ((1626 * 1627 & 1) != 0 ? -1084565364 : -1415422058) {
         case -1415422058:
            return _jvm_bridge_252(_jvm_bridge_251(this));
         case -1084565364:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_126() {
      switch ((151 * 152 & 1) != 0 ? 972632613 : -204207808) {
         case -204207808:
            return _jvm_bridge_254(_jvm_bridge_253(this));
         case 972632613:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_127() {
      switch ((9532 * 9533 & 1) != 0 ? 809262426 : 671626852) {
         case 671626852:
            List var1 = _jvm_bridge_255();
            var1.removeAll(_jvm_bridge_256(this));
            return var1;
         case 809262426:
            throw null;
         default:
            throw null;
      }
   }

   private ClanSetting _native_api_128() {
      switch ((3764 * 3765 & 1) != 0 ? 726918274 : 413822539) {
         case 413822539:
            return _jvm_bridge_257(this.settings, this);
         case 726918274:
            throw null;
         default:
            throw null;
      }
   }

   private Collection<String> _native_api_129() {
      switch ((7398 * 7399 & 1) != 0 ? 1296728533 : 308930065) {
         case 308930065:
            return Collections.unmodifiableCollection(this.homes.keySet());
         case 1296728533:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_130(String var1, Location var2) {
      switch ((4184 * 4185 & 1) != 0 ? -1334898446 : -1119507272) {
         case -1334898446:
            throw null;
         case -1119507272:
            this.homes.put(var1, var2);
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_258(this, var1, var2)).exceptionally(_jvm_bridge_259());
            return;
         default:
            throw null;
      }
   }

   private String _native_api_131(Location var1) {
      switch ((287 * 288 & 1) != 0 ? 1582245812 : -1948366918) {
         case -1948366918:
            String var10000 = var1.getWorld().getName();
            double var10001 = var1.getX();
            double var7 = var1.getZ();
            double var5 = var1.getY();
            double var3 = var10001;
            String var2 = var10000;
            return var2
               + new String(new char[]{(char)(28900 ^ 28868)})
               + var3
               + new String(new char[]{(char)(8902 ^ 8934)})
               + var5
               + new String(new char[]{(char)(10899 ^ 10931)})
               + var7;
         case 1582245812:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_132(String var1) {
      switch ((1453 * 1454 & 1) != 0 ? -762448711 : -1124849370) {
         case -1124849370:
            switch (this.homes.containsKey(var1) ? 533809454 : 385776484) {
               case 533809454:
                  this.homes.remove(var1);
                  this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_260(this, var1)).exceptionally(_jvm_bridge_261());
               case 385776484:
                  return;
               default:
                  throw null;
            }
         case -762448711:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_133(String var1) {
      switch ((9390 * 9391 & 1) != 0 ? -182105527 : 1783640629) {
         case -182105527:
            throw null;
         case 1783640629:
            return this.homes.containsKey(var1);
         default:
            throw null;
      }
   }

   private Location _native_api_134(String var1) {
      switch ((8100 * 8101 & 1) != 0 ? -1605078612 : 1997656527) {
         case -1605078612:
            throw null;
         case 1997656527:
            return this.homes.get(var1);
         default:
            throw null;
      }
   }

   private void _native_api_135(String var1) {
      switch ((1223 * 1224 & 1) != 0 ? -984880725 : 27205574) {
         case -984880725:
            throw null;
         case 27205574:
            _jvm_bridge_262(this).forEach(_jvm_bridge_263(var1));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_136(Collection<String> var1) {
      switch ((7329 * 7330 & 1) != 0 ? -1419293348 : 453008934) {
         case -1419293348:
            throw null;
         case 453008934:
            _jvm_bridge_264(this).forEach(_jvm_bridge_265(var1));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_137(int var1, ItemStack var2) {
      switch ((6773 * 6774 & 1) != 0 ? -967894161 : -1177941725) {
         case -1177941725:
            ItemStack var3 = switch (var2 == null ? 1756216229 : -1449814249) {
               case -1449814249 -> var2.clone();
               case 1756216229 -> {
                  yield null;
                  switch (-1919210023) {
                     case -1919210023:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_266(this, var1, var3)).exceptionally(_jvm_bridge_267());
            return;
         case -967894161:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_138() {
      switch ((56 * 57 & 1) != 0 ? 80230739 : 1030484838) {
         case 80230739:
            throw null;
         case 1030484838:
            switch (!Bukkit.isPrimaryThread() ? -495905402 : -1297175706) {
               case -1297175706:
                  switch (this.storageMenu != null ? 792696688 : 600538713) {
                     case 792696688:
                        switch (!this.isDeleted ? -1092126617 : 1940410530) {
                           case -1092126617:
                              _jvm_bridge_270(this.storageLogic, this.storageMenu, this);
                           case 1940410530:
                              break;
                           default:
                              throw null;
                        }
                     case 600538713:
                        return;
                     default:
                        throw null;
                  }
               case -495905402:
                  Bukkit.getScheduler().runTask(_jvm_bridge_268(), _jvm_bridge_269(this));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_139(Player var1) {
      switch ((2596 * 2597 & 1) != 0 ? 940156570 : -1902476915) {
         case -1902476915:
            switch (!Bukkit.isPrimaryThread() ? 141620537 : 418730715) {
               case 141620537:
                  Bukkit.getScheduler().runTask(_jvm_bridge_271(), _jvm_bridge_272(this, var1));
                  return;
               case 418730715:
                  switch (!this.isDeleted ? -2016855625 : -50458918) {
                     case -2016855625:
                        switch (!var1.isOnline() ? 1448130237 : 1051728718) {
                           case 1051728718:
                              switch (this.storageMenu == null ? -1108784994 : -958701833) {
                                 case -1108784994:
                                    this.storageMenu = _jvm_bridge_273(this.storageLogic, this, this.unloadedStorage);
                                    this.unloadedStorage = null;
                                 case -958701833:
                                    this.storageMenu.open(var1);
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1448130237:
                              break;
                           default:
                              throw null;
                        }
                     case -50458918:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 940156570:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_140() {
      switch ((5393 * 5394 & 1) != 0 ? -1732776990 : 591814680) {
         case -1732776990:
            throw null;
         case 591814680:
            return this.isDeleted;
         default:
            throw null;
      }
   }

   private void _native_api_141() {
      switch ((4428 * 4429 & 1) != 0 ? -1005405465 : -306821705) {
         case -1005405465:
            throw null;
         case -306821705:
            switch (!_jvm_bridge_274(this) ? -2006168323 : -645860550) {
               case -2006168323:
                  this.isDeleted = (((149737537 ^ -149737536) + ((149737537 & -149737536) << 1)) != 0);
                  switch (Bukkit.isPrimaryThread() ? -2127623819 : -717531027) {
                     case -2127623819:
                        _jvm_bridge_275(this);
                        switch (-215435663) {
                           case -215435663:
                              return;
                           default:
                              throw null;
                        }
                     case -717531027:
                        Bukkit.getScheduler().runTask(_jvm_bridge_276(), _jvm_bridge_277(this));
                        break;
                     default:
                        throw null;
                  }
               case -645860550:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_142() {
      switch ((3108 * 3109 & 1) != 0 ? -121815047 : 391084939) {
         case -121815047:
            throw null;
         case 391084939:
            switch (this.storageMenu != null ? -494322489 : 1403659287) {
               case -494322489:
                  _jvm_bridge_278(this.storageMenu);
                  this.storageMenu = null;
               case 1403659287:
                  this.unloadedStorage = null;
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_143() {
      switch ((1642 * 1643 & 1) != 0 ? 410354324 : 1621066890) {
         case 410354324:
            throw null;
         case 1621066890:
            return this.glow;
         default:
            throw null;
      }
   }

   private void _native_api_144(boolean var1) {
      switch ((453 * 454 & 1) != 0 ? 1506782742 : 660192150) {
         case 660192150:
            this.glow = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_279(this, var1));
            return;
         case 1506782742:
            throw null;
         default:
            throw null;
      }
   }

   private Color _native_api_145() {
      switch ((5870 * 5871 & 1) != 0 ? 1663285522 : -1132054168) {
         case -1132054168:
            return Optional.ofNullable(this.color).orElse(this.defaultColor);
         case 1663285522:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_146(Color var1) {
      switch ((3227 * 3228 & 1) != 0 ? 502777635 : 916727286) {
         case 502777635:
            throw null;
         case 916727286:
            this.color = var1;
            this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_280(this, var1));
            return;
         default:
            throw null;
      }
   }

   private List<Player> _native_api_147() {
      switch ((7842 * 7843 & 1) != 0 ? 883123120 : 1873109138) {
         case 883123120:
            throw null;
         case 1873109138:
            return _jvm_bridge_281(this).stream().<Player>map(_jvm_bridge_282()).filter(_jvm_bridge_283()).collect(Collectors.toList());
         default:
            throw null;
      }
   }

   private boolean _native_api_148(Object var1) {
      switch ((9838 * 9839 & 1) != 0 ? -869720078 : 1494382450) {
         case -869720078:
            throw null;
         case 1494382450:
            switch (var1 == null ? 2024210790 : 1668912082) {
               case 1668912082:
                  switch (var1 == this ? -1636751592 : -696049958) {
                     case -1636751592:
                        return ((-322783723 ^ -322783724) != 0);
                     case -696049958:
                        return ((switch (!(var1 instanceof Clan) ? 1616033604 : -399139641) {
                           case -399139641 -> ((Clan)var1).getOwner().equals(_jvm_bridge_284(this));
                           case 1616033604 -> {
                              yield -179874779 + 179874779;
                              switch (1888818835) {
                                 case 1888818835:
                                 default:
                                    throw null;
                              }
                           }
                           default -> throw null;
                        }) != 0);
                     default:
                        throw null;
                  }
               case 2024210790:
                  return ((-823069434 ^ -823069434) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_149(Color var1, ClansDao var2) {
      switch ((1962 * 1963 & 1) != 0 ? 688320082 : -1397139708) {
         case -1397139708:
            var2.updateColor(_jvm_bridge_285(this), switch (var1 == null ? -66865707 : 2141412578) {
               case -66865707 -> {
                  yield null;
                  switch (214045064) {
                     case 214045064:
                     default:
                        throw null;
                  }
               }
               case 2141412578 -> (String)Optional.of(var1).map(_jvm_bridge_286()).get();
               default -> throw null;
            });
            return;
         case 688320082:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_150(Color var0) {
      switch ((2036 * 2037 & 1) != 0 ? -941501795 : 1489086527) {
         case -941501795:
            throw null;
         case 1489086527:
            int var10000 = var0.getRed();
            int var3 = var0.getBlue();
            int var2 = var0.getGreen();
            int var1 = var10000;
            return var1 + new String(new char[]{(char)('싩' ^ '싉')}) + var2 + new String(new char[]{(char)('윋' ^ '윫')}) + var3;
         default:
            throw null;
      }
   }

   private void _native_api_151(boolean var1, ClansDao var2) {
      switch ((3196 * 3197 & 1) != 0 ? 654055614 : 1650588360) {
         case 654055614:
            throw null;
         case 1650588360:
            var2.updateGlow(_jvm_bridge_287(this), var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_152(Player var1) {
      switch ((7965 * 7966 & 1) != 0 ? -1190100662 : 365740436) {
         case -1190100662:
            throw null;
         case 365740436:
            _jvm_bridge_288(this, var1);
            return;
         default:
            throw null;
      }
   }

   private static Void _native_api_153(Throwable var0) {
      switch ((9346 * 9347 & 1) != 0 ? 1666819593 : 395643802) {
         case 395643802:
            _jvm_bridge_290(_jvm_bridge_289())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('Ꚋ' ^ 'ꊴ'),
                        (char)('쯃' ^ '쾋'),
                        (char)('ꦶ' ^ '궎'),
                        (char)(9899 ^ 8858),
                        (char)(5241 ^ 4163),
                        (char)(4745 ^ 5817),
                        (char)('\ue4fd' ^ '\ue4dd'),
                        (char)(15748 ^ 14771),
                        (char)('콎' ^ '쭾'),
                        (char)('볭' ^ '룒'),
                        (char)(6720 ^ 7800),
                        (char)('\ue71c' ^ '\ue35d'),
                        (char)('퍺' ^ '흂'),
                        (char)('隅' ^ '隥'),
                        (char)(11081 ^ 12147),
                        (char)(29923 ^ 28888),
                        (char)(20372 ^ 19364),
                        (char)('ꦑ' ^ '궬'),
                        (char)('ꬂ' ^ '꼲'),
                        (char)('줮' ^ '줎'),
                        (char)('锔' ^ '鄦'),
                        (char)(25412 ^ 25444),
                        (char)(14331 ^ 13258),
                        (char)(24136 ^ 23160),
                        (char)(8388 ^ 9459),
                        (char)('逿' ^ '鑼')
                     }
                  ),
                  var0
               );
            return null;
         case 1666819593:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_154(int var1, ItemStack var2, ClansDao var3) {
      switch ((2981 * 2982 & 1) != 0 ? 347853512 : -2055340000) {
         case -2055340000:
            var3.setItem(_jvm_bridge_291(this), var1, switch (var2 != null ? 267498946 : 2114386555) {
               case 267498946 -> {
                  switch (var2.getType() != Material.AIR ? -433743925 : 872707155) {
                     case -433743925:
                        ItemStack[] var4 = new ItemStack[(17136431 ^ -17136430) + ((17136431 & -17136430) << 1)];
                        var4[1391253629 ^ 1391253629] = var2;
                        yield _jvm_bridge_292(var4);
                        switch (1911557973) {
                           case 1911557973:
                           default:
                              throw null;
                        }
                     case 872707155:
                        break;
                     default:
                        throw null;
                  }
               }
               case 2114386555 -> null;
               default -> throw null;
            });
            return;
         case 347853512:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_155(Collection var0, String var1) {
      switch ((8827 * 8828 & 1) != 0 ? 1279795164 : -572020191) {
         case -572020191:
            Player var2 = Bukkit.getPlayer(var1);
            switch (var2 != null ? 237692072 : 64172687) {
               case 237692072:
                  switch (var2.isOnline() ? 1281486787 : -1496864980) {
                     case -1496864980:
                        break;
                     case 1281486787:
                        var0.forEach(_jvm_bridge_293(var2));
                        break;
                     default:
                        throw null;
                  }
               case 64172687:
                  return;
               default:
                  throw null;
            }
         case 1279795164:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_156(Player var0, String var1) {
      switch ((2542 * 2543 & 1) != 0 ? -1008235015 : -1836664703) {
         case -1836664703:
            _jvm_bridge_294(var0, var1);
            return;
         case -1008235015:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_157(String var0, String var1) {
      switch ((6076 * 6077 & 1) != 0 ? -1699118774 : 443183413) {
         case -1699118774:
            throw null;
         case 443183413:
            Player var2 = Bukkit.getPlayer(var1);
            switch (var2 != null ? 2056396095 : 1449139258) {
               case 2056396095:
                  switch (var2.isOnline() ? -742289367 : 1441171508) {
                     case -742289367:
                        _jvm_bridge_295(var2, var0);
                     case 1441171508:
                        break;
                     default:
                        throw null;
                  }
               case 1449139258:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Void _native_api_158(Throwable var0) {
      switch ((7593 * 7594 & 1) != 0 ? 1894482512 : 1747285966) {
         case 1747285966:
            _jvm_bridge_297(_jvm_bridge_296())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('퉌' ^ '홲'),
                        (char)(29734 ^ 28782),
                        (char)(23595 ^ 22547),
                        (char)('贤' ^ '褕'),
                        (char)(29185 ^ 30267),
                        (char)(26344 ^ 25304),
                        (char)('鮜' ^ '鮼'),
                        (char)('迖' ^ '诡'),
                        (char)('膞' ^ '薮'),
                        (char)('闪' ^ '釕'),
                        (char)('臟' ^ '藧'),
                        (char)(25120 ^ 26209),
                        (char)(29379 ^ 30459),
                        (char)('쌱' ^ '쌑'),
                        (char)(10789 ^ 11807),
                        (char)('벎' ^ '뢵'),
                        (char)(24882 ^ 25858),
                        (char)(9068 ^ 10065),
                        (char)(13313 ^ 12337),
                        (char)('齸' ^ '齘'),
                        (char)('뱄' ^ '롶'),
                        (char)(29942 ^ 29910),
                        (char)('ꌟ' ^ 'Ꜯ'),
                        (char)('袜' ^ '責'),
                        (char)('쏵' ^ '쟂'),
                        (char)(4772 ^ 5863)
                     }
                  ),
                  var0
               );
            return null;
         case 1894482512:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_159(String var1, ClansDao var2) {
      switch ((6614 * 6615 & 1) != 0 ? 1121144140 : 494340297) {
         case 494340297:
            var2.delHome(_jvm_bridge_298(this), var1);
            return;
         case 1121144140:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_160(Throwable var0) {
      switch ((8922 * 8923 & 1) != 0 ? 368449081 : -2053404860) {
         case -2053404860:
            _jvm_bridge_300(_jvm_bridge_299())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(29136 ^ 30190),
                        (char)(22067 ^ 21115),
                        (char)(11762 ^ 10698),
                        (char)(16743 ^ 17750),
                        (char)(18784 ^ 19802),
                        (char)('鴜' ^ '餬'),
                        (char)(7917 ^ 7885),
                        (char)('눪' ^ '똝'),
                        (char)('\ue7e4' ^ '\ue3d4'),
                        (char)('퓊' ^ '탵'),
                        (char)('끐' ^ '둨'),
                        (char)(11273 ^ 10312),
                        (char)(14744 ^ 15776),
                        (char)(11443 ^ 11411),
                        (char)('멓' ^ '빩'),
                        (char)(17287 ^ 18364),
                        (char)(15829 ^ 14821),
                        (char)('\ua7d2' ^ 'ꏯ'),
                        (char)('ꏢ' ^ '\ua7d2'),
                        (char)(30329 ^ 30297),
                        (char)('\uedba' ^ '\ue988'),
                        (char)(21913 ^ 21945),
                        (char)('꺗' ^ 'ꪦ'),
                        (char)(6993 ^ 8033),
                        (char)(14467 ^ 15540),
                        (char)('캍' ^ '쫎')
                     }
                  ),
                  var0
               );
            return null;
         case 368449081:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_161(String var1, Location var2, ClansDao var3) {
      switch ((8108 * 8109 & 1) != 0 ? -1523790917 : 86931276) {
         case -1523790917:
            throw null;
         case 86931276:
            var3.addHome(_jvm_bridge_301(this), var1, _jvm_bridge_302(this, var2));
            return;
         default:
            throw null;
      }
   }

   private static Void _native_api_162(Throwable var0) {
      switch ((7342 * 7343 & 1) != 0 ? 485675329 : 1620067096) {
         case 485675329:
            throw null;
         case 1620067096:
            _jvm_bridge_304(_jvm_bridge_303())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(13633 ^ 12671),
                        (char)('貳' ^ '裻'),
                        (char)(18680 ^ 19648),
                        (char)(28926 ^ 29903),
                        (char)('쮑' ^ '쾫'),
                        (char)('머' ^ '븈'),
                        (char)(19296 ^ 19264),
                        (char)(31336 ^ 32351),
                        (char)(19751 ^ 18711),
                        (char)(20676 ^ 21755),
                        (char)('떦' ^ '놞'),
                        (char)(21011 ^ 22098),
                        (char)(10106 ^ 9026),
                        (char)('ꁀ' ^ 'ꁠ'),
                        (char)('ꚑ' ^ 'ꊫ'),
                        (char)(7349 ^ 6286),
                        (char)('뷔' ^ '매'),
                        (char)('ꙓ' ^ 'ꉮ'),
                        (char)(10530 ^ 11538),
                        (char)('豍' ^ '豭'),
                        (char)('춌' ^ '즾'),
                        (char)(30108 ^ 30140),
                        (char)(20207 ^ 19166),
                        (char)(24506 ^ 23434),
                        (char)('\ue9da' ^ '\ueded'),
                        (char)(6924 ^ 8015)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private static void _native_api_163(String var0, ClansDao var1) {
      switch ((2679 * 2680 & 1) != 0 ? -693326141 : 1036753932) {
         case -693326141:
            throw null;
         case 1036753932:
            var1.updateClan(var0, null);
            return;
         default:
            throw null;
      }
   }

   private static Void _native_api_164(Throwable var0) {
      switch ((411 * 412 & 1) != 0 ? -14064454 : -1816431378) {
         case -1816431378:
            _jvm_bridge_306(_jvm_bridge_305())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(14805 ^ 15851),
                        (char)('ꨘ' ^ '깐'),
                        (char)('롩' ^ '뱑'),
                        (char)('쇹' ^ '었'),
                        (char)('봾' ^ '뤄'),
                        (char)('뤳' ^ '봃'),
                        (char)(15896 ^ 15928),
                        (char)(9521 ^ 8454),
                        (char)('켎' ^ '쬾'),
                        (char)(8551 ^ 9560),
                        (char)('锧' ^ '鄟'),
                        (char)(27827 ^ 26866),
                        (char)(14549 ^ 15597),
                        (char)('酆' ^ '酦'),
                        (char)('ꜞ' ^ 'ꌤ'),
                        (char)('뉆' ^ '뙽'),
                        (char)('츦' ^ '쨖'),
                        (char)('쾙' ^ '쮤'),
                        (char)(23204 ^ 24212),
                        (char)('칦' ^ '칆'),
                        (char)('酀' ^ '镲'),
                        (char)(16428 ^ 16396),
                        (char)(18453 ^ 19492),
                        (char)(6392 ^ 7368),
                        (char)(16642 ^ 17717),
                        (char)('ꌥ' ^ 'Ꝧ')
                     }
                  ),
                  var0
               );
            return null;
         case -14064454:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_165(String var1, ClansDao var2) {
      switch ((5358 * 5359 & 1) != 0 ? 1167811921 : 469301682) {
         case 469301682:
            var2.updateClan(var1, _jvm_bridge_307(this));
            return;
         case 1167811921:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_166(Throwable var0) {
      switch ((8166 * 8167 & 1) != 0 ? 371710412 : 1948327602) {
         case 371710412:
            throw null;
         case 1948327602:
            _jvm_bridge_309(_jvm_bridge_308())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('諹' ^ '軇'),
                        (char)(19096 ^ 20176),
                        (char)('튁' ^ '횹'),
                        (char)('빘' ^ '멩'),
                        (char)(10606 ^ 11604),
                        (char)(13767 ^ 12791),
                        (char)('밟' ^ '밿'),
                        (char)('蓁' ^ '胶'),
                        (char)(7660 ^ 6620),
                        (char)('鎔' ^ '鞫'),
                        (char)(7394 ^ 6362),
                        (char)('韮' ^ '鎯'),
                        (char)('ꑃ' ^ 'ꁻ'),
                        (char)(14358 ^ 14390),
                        (char)(9009 ^ 9995),
                        (char)(10873 ^ 11842),
                        (char)('걇' ^ '꡷'),
                        (char)('\ue24b' ^ '\ue676'),
                        (char)('혦' ^ '툖'),
                        (char)(12138 ^ 12106),
                        (char)(7692 ^ 6718),
                        (char)('똽' ^ '똝'),
                        (char)(6600 ^ 7673),
                        (char)(21751 ^ 20679),
                        (char)(26791 ^ 27792),
                        (char)('쐷' ^ '쁴')
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_167(ClansDao var1) {
      switch ((550 * 551 & 1) != 0 ? -569474385 : -610741621) {
         case -610741621:
            var1.setAllyDamage(_jvm_bridge_310(this), this.isAllyDamage);
            return;
         case -569474385:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_168(Throwable var0) {
      switch ((7211 * 7212 & 1) != 0 ? -1317012169 : -1219744780) {
         case -1317012169:
            throw null;
         case -1219744780:
            _jvm_bridge_312(_jvm_bridge_311())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(28272 ^ 27214),
                        (char)('\ue1ed' ^ '\ue5a5'),
                        (char)('\ue4d3' ^ '\ue0eb'),
                        (char)('鄁' ^ '锰'),
                        (char)(29777 ^ 28779),
                        (char)('蓫' ^ '胛'),
                        (char)('\ueb2e' ^ '\ueb0e'),
                        (char)(7803 ^ 6732),
                        (char)(29951 ^ 28879),
                        (char)('ꐡ' ^ 'ꀞ'),
                        (char)(12684 ^ 13748),
                        (char)('덴' ^ '뜵'),
                        (char)('\ue693' ^ '\ue2ab'),
                        (char)('\ue469' ^ '\ue449'),
                        (char)('뤕' ^ '봯'),
                        (char)(14995 ^ 16040),
                        (char)('蛨' ^ '苘'),
                        (char)(23182 ^ 24243),
                        (char)('\udb47' ^ '\udf77'),
                        (char)('휷' ^ '휗'),
                        (char)('蛝' ^ '苯'),
                        (char)(7327 ^ 7359),
                        (char)(10726 ^ 11735),
                        (char)(17110 ^ 18150),
                        (char)(8277 ^ 9314),
                        (char)('\udd16' ^ '\ud955')
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_169(ClansDao var1) {
      switch ((1592 * 1593 & 1) != 0 ? 848991298 : -990020547) {
         case -990020547:
            var1.setBalance(_jvm_bridge_313(this), this.balance);
            return;
         case 848991298:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_170(Throwable var0) {
      switch ((7234 * 7235 & 1) != 0 ? -1923078655 : -1476091502) {
         case -1923078655:
            throw null;
         case -1476091502:
            _jvm_bridge_315(_jvm_bridge_314())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('领' ^ '鲸'),
                        (char)(28371 ^ 27291),
                        (char)('諯' ^ '軗'),
                        (char)(31709 ^ 32748),
                        (char)('ꝏ' ^ 'ꍵ'),
                        (char)(23736 ^ 22664),
                        (char)('뻊' ^ '뻪'),
                        (char)('Ꜳ' ^ 'ꌅ'),
                        (char)(21965 ^ 20989),
                        (char)(10985 ^ 11990),
                        (char)(23646 ^ 22630),
                        (char)(30810 ^ 31771),
                        (char)(7203 ^ 6171),
                        (char)('꽗' ^ '꽷'),
                        (char)('隵' ^ '銏'),
                        (char)(20341 ^ 19278),
                        (char)('鱅' ^ '页'),
                        (char)('订' ^ '辟'),
                        (char)('혋' ^ '툻'),
                        (char)('騹' ^ '騙'),
                        (char)('눚' ^ '똨'),
                        (char)('ꐇ' ^ 'ꐧ'),
                        (char)('\ue6f7' ^ '\ue2c6'),
                        (char)(30338 ^ 29362),
                        (char)('ꮥ' ^ '꾒'),
                        (char)(27449 ^ 28538)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_171(ClansDao var1) {
      switch ((9546 * 9547 & 1) != 0 ? 2007271060 : 964743075) {
         case 964743075:
            var1.setBalance(_jvm_bridge_316(this), this.balance);
            return;
         case 2007271060:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_172(Throwable var0) {
      switch ((2485 * 2486 & 1) != 0 ? 1919658414 : -27435535) {
         case -27435535:
            _jvm_bridge_318(_jvm_bridge_317())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(30439 ^ 29401),
                        (char)(22223 ^ 21127),
                        (char)('췵' ^ '짍'),
                        (char)(10371 ^ 11442),
                        (char)(8400 ^ 9450),
                        (char)(21575 ^ 20599),
                        (char)(7243 ^ 7275),
                        (char)('쒪' ^ '삝'),
                        (char)(8480 ^ 9488),
                        (char)(17040 ^ 18095),
                        (char)('꾱' ^ 'ꮉ'),
                        (char)('껴' ^ 'ꪵ'),
                        (char)(15575 ^ 14575),
                        (char)(28150 ^ 28118),
                        (char)(20714 ^ 21712),
                        (char)(12021 ^ 10958),
                        (char)(7694 ^ 6718),
                        (char)('\uecdd' ^ '\ue8e0'),
                        (char)(32263 ^ 31287),
                        (char)(31901 ^ 31933),
                        (char)('諘' ^ '軪'),
                        (char)(17123 ^ 17091),
                        (char)(22329 ^ 21256),
                        (char)('븱' ^ '먁'),
                        (char)(23256 ^ 24303),
                        (char)('醶' ^ '闵')
                     }
                  ),
                  var0
               );
            return null;
         case 1919658414:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_173(ClansDao var1) {
      switch ((2784 * 2785 & 1) != 0 ? 95420778 : -945257849) {
         case -945257849:
            var1.setExp(_jvm_bridge_319(this), this.exp);
            return;
         case 95420778:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_174(ClanSetting var0, Player var1) {
      switch ((2360 * 2361 & 1) != 0 ? 65708241 : -211245978) {
         case -211245978:
            var1.playSound(
               var1.getLocation(), _jvm_bridge_321(_jvm_bridge_320(var0)), _jvm_bridge_323(_jvm_bridge_322(var0)), _jvm_bridge_325(_jvm_bridge_324(var0))
            );
            return;
         case 65708241:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_175(Throwable var0) {
      switch ((2732 * 2733 & 1) != 0 ? -199823774 : 556035905) {
         case -199823774:
            throw null;
         case 556035905:
            _jvm_bridge_327(_jvm_bridge_326())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('脙' ^ '蔧'),
                        (char)(10653 ^ 11733),
                        (char)(16807 ^ 17823),
                        (char)(11889 ^ 10816),
                        (char)('\ude69' ^ '\uda53'),
                        (char)(8281 ^ 9321),
                        (char)(9945 ^ 9977),
                        (char)('\ue24e' ^ '\ue679'),
                        (char)(5745 ^ 4673),
                        (char)(4786 ^ 5773),
                        (char)('\uea40' ^ '\uee78'),
                        (char)(25205 ^ 26164),
                        (char)(22703 ^ 23703),
                        (char)(19933 ^ 19965),
                        (char)('舺' ^ '蘀'),
                        (char)('\ue6f0' ^ '\ue2cb'),
                        (char)('쭁' ^ '콱'),
                        (char)('뛉' ^ '담'),
                        (char)(13507 ^ 12531),
                        (char)('\udc67' ^ '\udc47'),
                        (char)('쪴' ^ '캆'),
                        (char)(20191 ^ 20223),
                        (char)(16986 ^ 18027),
                        (char)(14427 ^ 15467),
                        (char)('\ue464' ^ '\ue053'),
                        (char)('鹟' ^ '騜')
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private void _native_api_176(ClansDao var1) {
      switch ((9767 * 9768 & 1) != 0 ? -553306153 : -1941561503) {
         case -1941561503:
            var1.setName(_jvm_bridge_328(this), _jvm_bridge_329(this));
            return;
         case -553306153:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionConsumer _jvm_bridge_177(ClanImpl var0) {
      return var1 -> this._native_api_176(var1);
   }

   private static Function _jvm_bridge_178() {
      return var0 -> _native_api_175(var0);
   }

   private static Function _jvm_bridge_179() {
      return Bukkit::getPlayer;
   }

   private static Predicate _jvm_bridge_180() {
      return Objects::nonNull;
   }

   private static Consumer _jvm_bridge_181(ClanSetting var0) {
      return var1 -> _native_api_174(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_182(ClanImpl var0) {
      return var1 -> this._native_api_173(var1);
   }

   private static Function _jvm_bridge_183() {
      return var0 -> _native_api_172(var0);
   }

   private static ExtensionConsumer _jvm_bridge_184(ClanImpl var0) {
      return var1 -> this._native_api_171(var1);
   }

   private static Function _jvm_bridge_185() {
      return var0 -> _native_api_170(var0);
   }

   private static ExtensionConsumer _jvm_bridge_186(ClanImpl var0) {
      return var1 -> this._native_api_169(var1);
   }

   private static Function _jvm_bridge_187() {
      return var0 -> _native_api_168(var0);
   }

   private static ExtensionConsumer _jvm_bridge_188(ClanImpl var0) {
      return var1 -> this._native_api_167(var1);
   }

   private static Function _jvm_bridge_189() {
      return var0 -> _native_api_166(var0);
   }

   private static Function _jvm_bridge_190(String var0) {
      return var0::equals;
   }

   private static ExtensionConsumer _jvm_bridge_191(ClanImpl var0, String var1) {
      return var2 -> this._native_api_165(var1, var2);
   }

   private static Function _jvm_bridge_192() {
      return var0 -> _native_api_164(var0);
   }

   private static ExtensionConsumer _jvm_bridge_193(String var0) {
      return var1 -> _native_api_163(var0, var1);
   }

   private static Function _jvm_bridge_194() {
      return var0 -> _native_api_162(var0);
   }

   private static ExtensionConsumer _jvm_bridge_195(ClanImpl var0, String var1, Location var2) {
      return var3 -> this._native_api_161(var1, var2, var3);
   }

   private static Function _jvm_bridge_196() {
      return var0 -> _native_api_160(var0);
   }

   private static ExtensionConsumer _jvm_bridge_197(ClanImpl var0, String var1) {
      return var2 -> this._native_api_159(var1, var2);
   }

   private static Function _jvm_bridge_198() {
      return var0 -> _native_api_158(var0);
   }

   private static Consumer _jvm_bridge_199(String var0) {
      return var1 -> _native_api_157(var0, var1);
   }

   private static Consumer _jvm_bridge_200(Collection var0) {
      return var1 -> _native_api_155(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_201(ClanImpl var0, int var1, ItemStack var2) {
      return var3 -> this._native_api_154(var1, var2, var3);
   }

   private static Function _jvm_bridge_202() {
      return var0 -> _native_api_153(var0);
   }

   private static Runnable _jvm_bridge_203(ClanImpl var0) {
      return var0::refreshStorage;
   }

   private static Runnable _jvm_bridge_204(ClanImpl var0, Player var1) {
      return () -> this._native_api_152(var1);
   }

   private static Runnable _jvm_bridge_205(ClanImpl var0) {
      return var0::disposeStorage;
   }

   private static ExtensionConsumer _jvm_bridge_206(ClanImpl var0, boolean var1) {
      return var2 -> this._native_api_151(var1, var2);
   }

   private static ExtensionConsumer _jvm_bridge_207(ClanImpl var0, Color var1) {
      return var2 -> this._native_api_149(var1, var2);
   }

   private static Function _jvm_bridge_208() {
      return Bukkit::getPlayer;
   }

   private static Predicate _jvm_bridge_209() {
      return Objects::nonNull;
   }

   private static Function _jvm_bridge_210() {
      return var0 -> _native_api_150(var0);
   }

   private static Consumer _jvm_bridge_211(Player var0) {
      return var1 -> _native_api_156(var0, var1);
   }

   private static void _native_clinit_212() {
      _c_9e149d = new String[6];
      _b_852bbb = new byte[6][];
      _str_chunk_0();
      _sec_803278();
   }

   private static ExtensionConsumer _jvm_bridge_213(ClanImpl var0) {
      return _lambda_bridge_69(var0);
   }

   private static Function _jvm_bridge_214() {
      return _lambda_bridge_70();
   }

   private static ClanSetting _jvm_bridge_215(ClanImpl var0) {
      return var0.getSetting();
   }

   private static int _jvm_bridge_216(ClanSetting var0) {
      return var0.membersCount();
   }

   private static ClanSetting _jvm_bridge_217(ClanImpl var0) {
      return var0.getSetting();
   }

   private static ClanSetting _jvm_bridge_218(ClanImpl var0) {
      return var0.getSetting();
   }

   private static String _jvm_bridge_219(ClanSettings var0) {
      return var0.getLvlUpMessage();
   }

   private static void _jvm_bridge_220(ClanImpl var0, String var1) {
      var0.sendMessage(var1);
   }

   private static List _jvm_bridge_221(ClanSetting var0) {
      return var0.message();
   }

   private static void _jvm_bridge_222(ClanImpl var0, Collection var1) {
      var0.sendMessage(var1);
   }

   private static ClanSettingsConfig.WrappedSound _jvm_bridge_223(ClanSetting var0) {
      return var0.sound();
   }

   private static Sound _jvm_bridge_224(ClanSettingsConfig.WrappedSound var0) {
      return var0.sound();
   }

   private static Collection _jvm_bridge_225(ClanImpl var0) {
      return var0.getMembers();
   }

   private static Function _jvm_bridge_226() {
      return _lambda_bridge_71();
   }

   private static Predicate _jvm_bridge_227() {
      return _lambda_bridge_72();
   }

   private static Consumer _jvm_bridge_228(ClanSetting var0) {
      return _lambda_bridge_73(var0);
   }

   private static int _jvm_bridge_229(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_230(ClanSetting var0) {
      return var0.lvl();
   }

   private static void _jvm_bridge_231(Fun var0, Clan var1, int var2, int var3) {
      var0.onLevelUp(var1, var2, var3);
   }

   private static void _jvm_bridge_232(ClanImpl var0) {
      var0.refreshStorage();
   }

   private static ExtensionConsumer _jvm_bridge_233(ClanImpl var0) {
      return _lambda_bridge_74(var0);
   }

   private static Function _jvm_bridge_234() {
      return _lambda_bridge_75();
   }

   private static int _jvm_bridge_235(ClanSettings var0, Clan var1) {
      return var0.getClanLvl(var1);
   }

   private static ExtensionConsumer _jvm_bridge_236(ClanImpl var0) {
      return _lambda_bridge_76(var0);
   }

   private static Function _jvm_bridge_237() {
      return _lambda_bridge_77();
   }

   private static ExtensionConsumer _jvm_bridge_238(ClanImpl var0) {
      return _lambda_bridge_78(var0);
   }

   private static Function _jvm_bridge_239() {
      return _lambda_bridge_79();
   }

   private static ClanSetting _jvm_bridge_240(ClanImpl var0) {
      return var0.getSetting();
   }

   private static long _jvm_bridge_241(ClanSetting var0) {
      return var0.balanceLimit();
   }

   private static ExtensionConsumer _jvm_bridge_242(ClanImpl var0) {
      return _lambda_bridge_80(var0);
   }

   private static Function _jvm_bridge_243() {
      return _lambda_bridge_81();
   }

   private static String _jvm_bridge_244(ClanImpl var0) {
      return var0.getOwner();
   }

   private static Function _jvm_bridge_245(String var0) {
      return _lambda_bridge_82(var0);
   }

   private static void _jvm_bridge_246(Fun var0, Clan var1, String var2) {
      var0.onMemberJoin(var1, var2);
   }

   private static ExtensionConsumer _jvm_bridge_247(ClanImpl var0, String var1) {
      return _lambda_bridge_83(var0, var1);
   }

   private static Function _jvm_bridge_248() {
      return _lambda_bridge_84();
   }

   private static ExtensionConsumer _jvm_bridge_249(String var0) {
      return _lambda_bridge_85(var0);
   }

   private static Function _jvm_bridge_250() {
      return _lambda_bridge_86();
   }

   private static ClanSetting _jvm_bridge_251(ClanImpl var0) {
      return var0.getSetting();
   }

   private static int _jvm_bridge_252(ClanSetting var0) {
      return var0.storageSize();
   }

   private static ClanSetting _jvm_bridge_253(ClanImpl var0) {
      return var0.getSetting();
   }

   private static List _jvm_bridge_254(ClanSetting var0) {
      return var0.availableColors();
   }

   private static List _jvm_bridge_255() {
      return ClanSettings.getPossibleColors();
   }

   private static List _jvm_bridge_256(ClanImpl var0) {
      return var0.getAvailableColors();
   }

   private static ClanSetting _jvm_bridge_257(ClanSettings var0, Clan var1) {
      return var0.getSetting(var1);
   }

   private static ExtensionConsumer _jvm_bridge_258(ClanImpl var0, String var1, Location var2) {
      return _lambda_bridge_87(var0, var1, var2);
   }

   private static Function _jvm_bridge_259() {
      return _lambda_bridge_88();
   }

   private static ExtensionConsumer _jvm_bridge_260(ClanImpl var0, String var1) {
      return _lambda_bridge_89(var0, var1);
   }

   private static Function _jvm_bridge_261() {
      return _lambda_bridge_90();
   }

   private static Collection _jvm_bridge_262(ClanImpl var0) {
      return var0.getMembers();
   }

   private static Consumer _jvm_bridge_263(String var0) {
      return _lambda_bridge_91(var0);
   }

   private static Collection _jvm_bridge_264(ClanImpl var0) {
      return var0.getMembers();
   }

   private static Consumer _jvm_bridge_265(Collection var0) {
      return _lambda_bridge_92(var0);
   }

   private static ExtensionConsumer _jvm_bridge_266(ClanImpl var0, int var1, ItemStack var2) {
      return _lambda_bridge_93(var0, var1, var2);
   }

   private static Function _jvm_bridge_267() {
      return _lambda_bridge_94();
   }

   private static ClansPlugin _jvm_bridge_268() {
      return ClansPlugin.getInstance();
   }

   private static Runnable _jvm_bridge_269(ClanImpl var0) {
      return _lambda_bridge_95(var0);
   }

   private static void _jvm_bridge_270(ClanStorageMenu var0, Menu var1, Clan var2) {
      var0.refresh(var1, var2);
   }

   private static ClansPlugin _jvm_bridge_271() {
      return ClansPlugin.getInstance();
   }

   private static Runnable _jvm_bridge_272(ClanImpl var0, Player var1) {
      return _lambda_bridge_96(var0, var1);
   }

   private static Menu _jvm_bridge_273(ClanStorageMenu var0, Clan var1, Map var2) {
      return var0.create(var1, var2);
   }

   private static boolean _jvm_bridge_274(ClanImpl var0) {
      return var0.isDeleted();
   }

   private static void _jvm_bridge_275(ClanImpl var0) {
      var0.disposeStorage();
   }

   private static ClansPlugin _jvm_bridge_276() {
      return ClansPlugin.getInstance();
   }

   private static Runnable _jvm_bridge_277(ClanImpl var0) {
      return _lambda_bridge_97(var0);
   }

   private static void _jvm_bridge_278(Menu var0) {
      ClanStorageMenu.dispose(var0);
   }

   private static ExtensionConsumer _jvm_bridge_279(ClanImpl var0, boolean var1) {
      return _lambda_bridge_98(var0, var1);
   }

   private static ExtensionConsumer _jvm_bridge_280(ClanImpl var0, Color var1) {
      return _lambda_bridge_99(var0, var1);
   }

   private static Collection _jvm_bridge_281(ClanImpl var0) {
      return var0.getMembers();
   }

   private static Function _jvm_bridge_282() {
      return _lambda_bridge_100();
   }

   private static Predicate _jvm_bridge_283() {
      return _lambda_bridge_101();
   }

   private static String _jvm_bridge_284(ClanImpl var0) {
      return var0.getOwner();
   }

   private static String _jvm_bridge_285(ClanImpl var0) {
      return var0.getOwner();
   }

   private static Function _jvm_bridge_286() {
      return _lambda_bridge_102();
   }

   private static String _jvm_bridge_287(ClanImpl var0) {
      return var0.getOwner();
   }

   private static void _jvm_bridge_288(ClanImpl var0, Player var1) {
      var0.openStorage(var1);
   }

   private static ClansPlugin _jvm_bridge_289() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_290(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_291(ClanImpl var0) {
      return var0.getOwner();
   }

   private static String _jvm_bridge_292(ItemStack[] var0) {
      return kolbasa4803251967.kolbasa8103467952(var0);
   }

   private static Consumer _jvm_bridge_293(Player var0) {
      return _lambda_bridge_103(var0);
   }

   private static void _jvm_bridge_294(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static void _jvm_bridge_295(CommandSender var0, String var1) {
      ThemeMessages.send(var0, var1);
   }

   private static ClansPlugin _jvm_bridge_296() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_297(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_298(ClanImpl var0) {
      return var0.getOwner();
   }

   private static ClansPlugin _jvm_bridge_299() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_300(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_301(ClanImpl var0) {
      return var0.getOwner();
   }

   private static String _jvm_bridge_302(ClanImpl var0, Location var1) {
      return var0.wrapLocation(var1);
   }

   private static ClansPlugin _jvm_bridge_303() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_304(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static ClansPlugin _jvm_bridge_305() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_306(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_307(ClanImpl var0) {
      return var0.getOwner();
   }

   private static ClansPlugin _jvm_bridge_308() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_309(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_310(ClanImpl var0) {
      return var0.getOwner();
   }

   private static ClansPlugin _jvm_bridge_311() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_312(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_313(ClanImpl var0) {
      return var0.getOwner();
   }

   private static ClansPlugin _jvm_bridge_314() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_315(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_316(ClanImpl var0) {
      return var0.getOwner();
   }

   private static ClansPlugin _jvm_bridge_317() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_318(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_319(ClanImpl var0) {
      return var0.getOwner();
   }

   private static ClanSettingsConfig.WrappedSound _jvm_bridge_320(ClanSetting var0) {
      return var0.sound();
   }

   private static Sound _jvm_bridge_321(ClanSettingsConfig.WrappedSound var0) {
      return var0.sound();
   }

   private static ClanSettingsConfig.WrappedSound _jvm_bridge_322(ClanSetting var0) {
      return var0.sound();
   }

   private static float _jvm_bridge_323(ClanSettingsConfig.WrappedSound var0) {
      return var0.volume();
   }

   private static ClanSettingsConfig.WrappedSound _jvm_bridge_324(ClanSetting var0) {
      return var0.sound();
   }

   private static float _jvm_bridge_325(ClanSettingsConfig.WrappedSound var0) {
      return var0.pitch();
   }

   private static ClansPlugin _jvm_bridge_326() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_327(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static String _jvm_bridge_328(ClanImpl var0) {
      return var0.getOwner();
   }

   private static String _jvm_bridge_329(ClanImpl var0) {
      return var0.getName();
   }
}
