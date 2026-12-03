package t.me.bruhstudio.bruhfunclan.clan.impl;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.clan.ClanSettings;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.Color;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.HandleCallback;
import org.jdbi.v3.core.async.JdbiExecutor;
import org.jdbi.v3.core.extension.ExtensionCallback;
import org.jdbi.v3.core.extension.ExtensionConsumer;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.ClanEntry;
import t.me.bruhstudio.bruhfunclan.database.entity.PlayerEntry;
import t.me.bruhstudio.bruhfunclan.database.sqlite.ClansDaoSQLite;
import t.me.bruhstudio.bruhfunclan.fun.Fun;
import t.me.bruhstudio.bruhfunclan.menu.ClanStorageMenu;

public class ClanManagerImpl implements ClanManager {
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
   private Map<String, Clan> clans = new ConcurrentHashMap<>();
   private JdbiExecutor executor;
   private ClanSettings settings;
   private ClanStorageMenu clanStorageMenu;
   private ClansConfig clansConfig;
   private static String[] _c_fecf53;
   private static byte[][] _b_70aade;

   public ClanManagerImpl(JdbiExecutor var1, ClanSettings var2, ClanStorageMenu var3, ClansConfig var4) {
      this.executor = var1;
      this.settings = var2;
      this.clanStorageMenu = var3;
      this.clansConfig = var4;
   }

   public CompletionStage<Clan> loadClan(String var1) {
      return this._native_api_36(var1);
   }

   private Clan cacheClan(ClanEntry var1) {
      return this._native_api_37(var1);
   }

   public CompletionStage<Clan> getClan(String var1) {
      return this._native_api_38(var1);
   }

   public CompletionStage<Boolean> clanExists(String var1) {
      return this._native_api_39(var1);
   }

   public CompletionStage<Clan> createClan(String var1, String var2) {
      return this._native_api_40(var1, var2);
   }

   public CompletionStage<Void> deleteClan(String var1, ClanPlayerManager var2) {
      return this._native_api_41(var1, var2);
   }

   public ClanSetting getSetting(Clan var1) {
      return this._native_api_42(var1);
   }

   private static ExtensionCallback _lambda_bridge_18(String var0) {
      return _jvm_bridge_53(var0);
   }

   private static Function _lambda_bridge_19(ClanManagerImpl var0) {
      return _jvm_bridge_54(var0);
   }

   private static Function _lambda_bridge_20() {
      return _jvm_bridge_55();
   }

   private static Function _lambda_bridge_21(ClanManagerImpl var0, ClanEntry var1) {
      switch ((274 * 275 & 1) != 0 ? -517701545 : 1283658240) {
         case -517701545:
            throw null;
         case 1283658240:
            return _jvm_bridge_56(var0, var1);
         default:
            throw null;
      }
   }

   private static ExtensionCallback _lambda_bridge_22(String var0) {
      return _jvm_bridge_57(var0);
   }

   private static HandleCallback _lambda_bridge_23(String var0, String var1) {
      switch ((125 * 126 & 1) != 0 ? -191948569 : -261446557) {
         case -261446557:
            return _jvm_bridge_58(var0, var1);
         case -191948569:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_24(ClanManagerImpl var0) {
      return _jvm_bridge_59(var0);
   }

   private static ExtensionConsumer _lambda_bridge_25(Clan var0, ClanPlayerManager var1) {
      switch ((6782 * 6783 & 1) != 0 ? -818350925 : 356593330) {
         case -818350925:
            throw null;
         case 356593330:
            return _jvm_bridge_60(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_26() {
      return _jvm_bridge_61();
   }

   private static ExtensionConsumer _lambda_bridge_27(String var0) {
      return _jvm_bridge_62(var0);
   }

   private static Function _lambda_bridge_28() {
      return _jvm_bridge_63();
   }

   private static Consumer _lambda_bridge_29(ClanPlayerManager var0, ClansDao var1) {
      switch ((4984 * 4985 & 1) != 0 ? 222494067 : -1329721361) {
         case -1329721361:
            return _jvm_bridge_64(var0, var1);
         case 222494067:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_ed3c28() {
   }

   static {
      _native_clinit_65();
   }

   private static String _str_3ca7c(int var0, int var1) {
      String var2 = _c_fecf53[var0];
      switch (var2 != null ? -733182559 : -1446006344) {
         case -1446006344:
            byte[] var3 = _b_70aade[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -82,
               -42,
               115,
               -92,
               -33,
               -23,
               -123,
               35,
               -91,
               -74,
               112,
               -25,
               61,
               1,
               -9,
               40,
               52,
               -44,
               -67,
               122,
               -49,
               -118,
               3,
               86,
               47,
               104,
               15,
               53,
               110,
               -35,
               -72,
               91
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -553719118 : 2042603520) {
                  case -553719118:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1333205960) {
                        case -1333205960:
                           continue;
                        default:
                           throw null;
                     }
                  case 2042603520:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fecf53[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -733182559:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_70aade[0] = new byte[]{104, -106, -101, -12, 90, -68, 102, 127, 44, -83, -107, -74, -95, 80};
      _b_70aade[1] = new byte[]{-57, -88, -67, 102, -82, -109, 31, -31, -52, -35, -81, 43, 72, 119, 57, -6, 19, -83, 102, -72, -92, -32, -53, -104};
      _b_70aade[2] = new byte[]{0, -3, -32, -40, 50, -48, 0, 93, 86};
      _b_70aade[3] = new byte[]{42, -78, 62, 46, 20, -128, -53};
      _b_70aade[4] = new byte[]{51, 56, 68, -120, 86};
      _b_70aade[5] = new byte[]{62, -44, -100, -18, 79, -22};
   }

   private CompletionStage<Clan> _native_api_36(String var1) {
      switch ((5163 * 5164 & 1) != 0 ? -1987879543 : -1849526004) {
         case -1987879543:
            throw null;
         case -1849526004:
            return this.executor
               .withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_66(var1))
               .<Clan>thenApply(_jvm_bridge_67(this))
               .exceptionally(_jvm_bridge_68());
         default:
            throw null;
      }
   }

   private Clan _native_api_37(ClanEntry var1) {
      switch ((8194 * 8195 & 1) != 0 ? 656201884 : -1847714198) {
         case -1847714198:
            switch (var1 == null ? -1233054297 : 455525185) {
               case -1233054297:
                  return null;
               case 455525185:
                  return this.clans.computeIfAbsent(_jvm_bridge_69(var1), _jvm_bridge_70(this, var1));
               default:
                  throw null;
            }
         case 656201884:
            throw null;
         default:
            throw null;
      }
   }

   private CompletionStage<Clan> _native_api_38(String var1) {
      switch ((548 * 549 & 1) != 0 ? 1262097377 : -1493812762) {
         case -1493812762:
            Clan var2 = this.clans.get(var1);

            return switch (var2 != null ? 1737645199 : -1935762297) {
               case -1935762297 -> _jvm_bridge_71(this, var1);
               case 1737645199 -> {
                  yield CompletableFuture.completedStage(var2);
                  switch (-48382088) {
                     case -48382088:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1262097377:
            throw null;
         default:
            throw null;
      }
   }

   private CompletionStage<Boolean> _native_api_39(String var1) {
      switch ((3637 * 3638 & 1) != 0 ? -1972229686 : 770028738) {
         case -1972229686:
            throw null;
         case 770028738:
            return this.executor.withExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_72(var1));
         default:
            throw null;
      }
   }

   private CompletionStage<Clan> _native_api_40(String var1, String var2) {
      switch ((1215 * 1216 & 1) != 0 ? -1872239973 : 208692269) {
         case -1872239973:
            throw null;
         case 208692269:
            return this.executor.inTransaction(_jvm_bridge_73(var1, var2)).thenApply(_jvm_bridge_74(this));
         default:
            throw null;
      }
   }

   private CompletionStage<Void> _native_api_41(String var1, ClanPlayerManager var2) {
      switch ((2840 * 2841 & 1) != 0 ? 56933619 : 863296652) {
         case 56933619:
            throw null;
         case 863296652:
            switch (Fun.I != null ? -67308670 : 1721895462) {
               case -67308670:
                  _jvm_bridge_75(Fun.I, var1);
               case 1721895462:
                  switch (this.clans.containsKey(var1) ? 1924101288 : -1037541777) {
                     case 1924101288:
                        Clan var3 = this.clans.get(var1);
                        switch (var3.isDeleted() ? 1417337570 : 1819791522) {
                           case 1417337570:
                              return CompletableFuture.completedStage(null);
                           case 1819791522:
                              var3.delete();
                              this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_76(var3, var2)).exceptionally(_jvm_bridge_77());
                              break;
                           default:
                              throw null;
                        }
                     case -1037541777:
                        this.executor.useExtension(ClansDao.DAO_CLASS.clazz, _jvm_bridge_78(var1)).exceptionally(_jvm_bridge_79());
                        this.clans.remove(var1);
                        return CompletableFuture.completedStage(null);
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

   private ClanSetting _native_api_42(Clan var1) {
      switch ((9852 * 9853 & 1) != 0 ? -2146862967 : -1426218975) {
         case -2146862967:
            throw null;
         case -1426218975:
            return _jvm_bridge_80(this.settings, var1);
         default:
            throw null;
      }
   }

   private static Void _native_api_43(Throwable var0) {
      switch ((5467 * 5468 & 1) != 0 ? -2130257513 : -388439757) {
         case -2130257513:
            throw null;
         case -388439757:
            _jvm_bridge_82(_jvm_bridge_81())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('확' ^ '퉫'),
                        (char)(11358 ^ 10262),
                        (char)('콦' ^ '쭞'),
                        (char)('裠' ^ '賑'),
                        (char)('\ue389' ^ '\ue7b3'),
                        (char)('뚭' ^ '늝'),
                        (char)('\ue71e' ^ '\ue73e'),
                        (char)('\udb9d' ^ '\udfa3'),
                        (char)(15344 ^ 16335),
                        (char)(28349 ^ 27272),
                        (char)(7106 ^ 8066),
                        (char)('꽈' ^ 'ꭸ'),
                        (char)('賡' ^ '袧'),
                        (char)('膭' ^ '薕'),
                        (char)('黥' ^ '髝'),
                        (char)(5578 ^ 5610),
                        (char)('종' ^ '쳄'),
                        (char)('蛆' ^ '蛦'),
                        (char)('ꆑ' ^ 'ꖫ'),
                        (char)('ꃡ' ^ 'ꓚ'),
                        (char)('똚' ^ '눪'),
                        (char)(18445 ^ 19504),
                        (char)(19738 ^ 18724),
                        (char)('멮' ^ '빒'),
                        (char)(16547 ^ 16515),
                        (char)('쁡' ^ '쑓'),
                        (char)('鞡' ^ '鞁'),
                        (char)('\uef57' ^ '\ueb66'),
                        (char)('鐘' ^ '逨'),
                        (char)('빖' ^ '멡'),
                        (char)(4619 ^ 5694)
                     }
                  ),
                  var0
               );
            return null;
         default:
            throw null;
      }
   }

   private static void _native_api_44(String var0, ClansDao var1) {
      switch ((7847 * 7848 & 1) != 0 ? 1144618738 : -594999386) {
         case -594999386:
            var1.deleteClan(var0);
            switch (var1 instanceof ClansDaoSQLite ? -1259941487 : 214052165) {
               case -1259941487:
                  var1.deleteClanHomes(var0);
                  var1.deleteClanInventory(var0);
               case 214052165:
                  return;
               default:
                  throw null;
            }
         case 1144618738:
            throw null;
         default:
            throw null;
      }
   }

   private static Void _native_api_45(Throwable var0) {
      switch ((7287 * 7288 & 1) != 0 ? 331466722 : -1548913741) {
         case -1548913741:
            _jvm_bridge_84(_jvm_bridge_83())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)(18235 ^ 17157),
                        (char)('镶' ^ '鄾'),
                        (char)('븺' ^ '먂'),
                        (char)(12000 ^ 10961),
                        (char)('鞸' ^ '鎂'),
                        (char)('틐' ^ '훠'),
                        (char)('닽' ^ '닝'),
                        (char)(6900 ^ 7882),
                        (char)('ꅲ' ^ 'ꕍ'),
                        (char)('쪏' ^ '캺'),
                        (char)(14699 ^ 15659),
                        (char)('ꇩ' ^ 'ꗙ'),
                        (char)('듫' ^ '낭'),
                        (char)(5601 ^ 4569),
                        (char)(25109 ^ 26157),
                        (char)(8293 ^ 8261),
                        (char)(7161 ^ 8120),
                        (char)('뚁' ^ '뚡'),
                        (char)('왌' ^ '쉶'),
                        (char)(7040 ^ 8123),
                        (char)('\ue9de' ^ '\uedee'),
                        (char)(32077 ^ 31088),
                        (char)(12157 ^ 11075),
                        (char)('\ue43b' ^ '\ue007'),
                        (char)('\ue998' ^ '\ue9b8'),
                        (char)(26593 ^ 25555),
                        (char)('먐' ^ '먰'),
                        (char)(32638 ^ 31567),
                        (char)(5905 ^ 4897),
                        (char)('쭱' ^ '콆'),
                        (char)(12168 ^ 11197)
                     }
                  ),
                  var0
               );
            return null;
         case 331466722:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_46(Clan var0, ClanPlayerManager var1, ClansDao var2) {
      switch ((3879 * 3880 & 1) != 0 ? -1171528047 : 1095674005) {
         case -1171528047:
            throw null;
         case 1095674005:
            var0.getMembers().forEach(_jvm_bridge_85(var1, var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_47(ClanPlayerManager var0, ClansDao var1, String var2) {
      switch ((1598 * 1599 & 1) != 0 ? -1153557567 : 2007086717) {
         case -1153557567:
            throw null;
         case 2007086717:
            ClanPlayer var3 = var0.getPlayer(var2);
            switch (var3 != null ? 656162803 : -311733636) {
               case 656162803:
                  var3.setClan(null);
               case -311733636:
                  var1.updateClan(var2, null);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static ClanEntry _native_api_48(String var0, String var1, Handle var2) {
      switch ((9034 * 9035 & 1) != 0 ? -1853418903 : 1695952195) {
         case -1853418903:
            throw null;
         case 1695952195:
            ClansDao var3 = (ClansDao)_jvm_bridge_86(var2, ClansDao.DAO_CLASS.clazz);
            PlayerEntry var4 = var3.getPlayer(var0);
            switch (!var3.clanExists(var0) ? 486935401 : 1538372405) {
               case 486935401:
                  switch (var4 != null ? -1812704112 : -1582200858) {
                     case -1812704112:
                        label66:
                        switch (_jvm_bridge_87(var4) != null ? -1433798479 : -1551185076) {
                           case -1551185076:
                              break;
                           case -1433798479:
                              switch (var3.clanExists(_jvm_bridge_88(var4)) ? 1066641978 : -609157155) {
                                 case -609157155:
                                    break label66;
                                 case 1066641978:
                                    return null;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1582200858:
                        var3.createClan(var0, var1);
                        var3.updateClan(var0, var0);
                        var3.updateConcatLength();
                        ClanEntry var5 = var3.getClan(var0);
                        switch (var5 != null ? 221233613 : -12551267) {
                           case 221233613:
                              switch (!_jvm_bridge_89(var5).contains(var0) ? -1463309448 : 77388166) {
                                 case -1463309448:
                                    break;
                                 case 77388166:
                                    return var5;
                                 default:
                                    throw null;
                              }
                           case -12551267:
                              throw new IllegalStateException(
                                 new String(
                                    new char[]{
                                       (char)(15610 ^ 14555),
                                       (char)(15094 ^ 16072),
                                       (char)('ꠇ' ^ '갰'),
                                       (char)(25793 ^ 24821),
                                       (char)('\ued82' ^ '\ue9b2'),
                                       (char)(26674 ^ 27663),
                                       (char)(20223 ^ 19138),
                                       (char)(6187 ^ 7264),
                                       (char)(10808 ^ 11777),
                                       (char)(12533 ^ 12501),
                                       (char)(28920 ^ 29890),
                                       (char)(7451 ^ 6432),
                                       (char)(10998 ^ 11974),
                                       (char)(18191 ^ 17202),
                                       (char)('탡' ^ '탁'),
                                       (char)('뫈' ^ '뻵'),
                                       (char)('녉' ^ '땼'),
                                       (char)(17951 ^ 17983),
                                       (char)(6246 ^ 7207),
                                       (char)('赉' ^ '襷'),
                                       (char)(9607 ^ 8627),
                                       (char)('臸' ^ '藍'),
                                       (char)(4791 ^ 5879),
                                       (char)('쳺' ^ '죌'),
                                       (char)(19305 ^ 20305),
                                       (char)(23036 ^ 23998),
                                       (char)('젓' ^ '젳'),
                                       (char)(9702 ^ 8660),
                                       (char)('곙' ^ '꣢'),
                                       (char)(8791 ^ 9831),
                                       (char)('骇' ^ '麳'),
                                       (char)('譐' ^ '轥'),
                                       (char)('녋' ^ '땰'),
                                       (char)(13048 ^ 14004),
                                       (char)('홣' ^ '툥'),
                                       (char)(26515 ^ 25507)
                                    }
                                 )
                              );
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1538372405:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Boolean _native_api_49(String var0, ClansDao var1) {
      switch ((7137 * 7138 & 1) != 0 ? 2028352394 : 237886637) {
         case 237886637:
            return var1.clanExists(var0);
         case 2028352394:
            throw null;
         default:
            throw null;
      }
   }

   private Clan _native_api_50(ClanEntry var1, String var2) {
      switch ((1205 * 1206 & 1) != 0 ? 1659974656 : 1794526824) {
         case 1659974656:
            throw null;
         case 1794526824:
            return new ClanImpl(
               var2,
               _jvm_bridge_90(var1),
               _jvm_bridge_91(var1),
               _jvm_bridge_92(var1),
               this.settings,
               _jvm_bridge_93(var1),
               _jvm_bridge_94(var1),
               _jvm_bridge_95(var1),
               _jvm_bridge_96(var1),
               this.clanStorageMenu,
               this.executor,
               _jvm_bridge_97(var1),
               _jvm_bridge_98(var1),
               _jvm_bridge_99(this.clansConfig)
            );
         default:
            throw null;
      }
   }

   private static Clan _native_api_51(Throwable var0) {
      switch ((2354 * 2355 & 1) != 0 ? 693194009 : -1961844647) {
         case -1961844647:
            _jvm_bridge_101(_jvm_bridge_100())
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('鱹' ^ '顇'),
                        (char)(5640 ^ 4672),
                        (char)('鋉' ^ '雱'),
                        (char)(4624 ^ 5665),
                        (char)('댷' ^ '뜍'),
                        (char)(4936 ^ 6008),
                        (char)('韹' ^ '韙'),
                        (char)(11112 ^ 12127),
                        (char)(19717 ^ 18741),
                        (char)(19041 ^ 20050),
                        (char)(18213 ^ 17253),
                        (char)(4575 ^ 5532),
                        (char)('툞' ^ '혩'),
                        (char)('\uef5c' ^ '\ueb66'),
                        (char)('ꤰ' ^ '괈'),
                        (char)(28659 ^ 28627),
                        (char)('꙾' ^ 'ꉄ'),
                        (char)('때' ^ '녷'),
                        (char)('\uef32' ^ '\ueb02'),
                        (char)(29674 ^ 30679),
                        (char)('좨' ^ '처'),
                        (char)('솚' ^ '솺'),
                        (char)('릅' ^ '붽'),
                        (char)(24275 ^ 23268),
                        (char)(15808 ^ 15840),
                        (char)(14910 ^ 15887),
                        (char)('켒' ^ '쬢'),
                        (char)(26765 ^ 27834),
                        (char)('酯' ^ '锤')
                     }
                  ),
                  var0
               );
            return null;
         case 693194009:
            throw null;
         default:
            throw null;
      }
   }

   private static ClanEntry _native_api_52(String var0, ClansDao var1) {
      switch ((6755 * 6756 & 1) != 0 ? -1801633577 : -2100495476) {
         case -2100495476:
            var1.updateConcatLength();
            return var1.getClan(var0);
         case -1801633577:
            throw null;
         default:
            throw null;
      }
   }

   private static ExtensionCallback _jvm_bridge_53(String var0) {
      return var1 -> _native_api_52(var0, var1);
   }

   private static Function _jvm_bridge_54(ClanManagerImpl var0) {
      return var0::cacheClan;
   }

   private static Function _jvm_bridge_55() {
      return var0 -> _native_api_51(var0);
   }

   private static Function _jvm_bridge_56(ClanManagerImpl var0, ClanEntry var1) {
      return var2 -> this._native_api_50(var1, var2);
   }

   private static ExtensionCallback _jvm_bridge_57(String var0) {
      return var1 -> _native_api_49(var0, var1);
   }

   private static HandleCallback _jvm_bridge_58(String var0, String var1) {
      return var2 -> _native_api_48(var0, var1, var2);
   }

   private static Function _jvm_bridge_59(ClanManagerImpl var0) {
      return var0::cacheClan;
   }

   private static ExtensionConsumer _jvm_bridge_60(Clan var0, ClanPlayerManager var1) {
      return var2 -> _native_api_46(var0, var1, var2);
   }

   private static Function _jvm_bridge_61() {
      return var0 -> _native_api_45(var0);
   }

   private static ExtensionConsumer _jvm_bridge_62(String var0) {
      return var1 -> _native_api_44(var0, var1);
   }

   private static Function _jvm_bridge_63() {
      return var0 -> _native_api_43(var0);
   }

   private static Consumer _jvm_bridge_64(ClanPlayerManager var0, ClansDao var1) {
      return var2 -> _native_api_47(var0, var1, var2);
   }

   private static void _native_clinit_65() {
      _c_fecf53 = new String[6];
      _b_70aade = new byte[6][];
      _str_chunk_0();
      _sec_ed3c28();
   }

   private static ExtensionCallback _jvm_bridge_66(String var0) {
      return _lambda_bridge_18(var0);
   }

   private static Function _jvm_bridge_67(ClanManagerImpl var0) {
      return _lambda_bridge_19(var0);
   }

   private static Function _jvm_bridge_68() {
      return _lambda_bridge_20();
   }

   private static String _jvm_bridge_69(ClanEntry var0) {
      return var0.getOwner();
   }

   private static Function _jvm_bridge_70(ClanManagerImpl var0, ClanEntry var1) {
      return _lambda_bridge_21(var0, var1);
   }

   private static CompletionStage _jvm_bridge_71(ClanManagerImpl var0, String var1) {
      return var0.loadClan(var1);
   }

   private static ExtensionCallback _jvm_bridge_72(String var0) {
      return _lambda_bridge_22(var0);
   }

   private static HandleCallback _jvm_bridge_73(String var0, String var1) {
      return _lambda_bridge_23(var0, var1);
   }

   private static Function _jvm_bridge_74(ClanManagerImpl var0) {
      return _lambda_bridge_24(var0);
   }

   private static void _jvm_bridge_75(Fun var0, String var1) {
      var0.onClanDeleted(var1);
   }

   private static ExtensionConsumer _jvm_bridge_76(Clan var0, ClanPlayerManager var1) {
      return _lambda_bridge_25(var0, var1);
   }

   private static Function _jvm_bridge_77() {
      return _lambda_bridge_26();
   }

   private static ExtensionConsumer _jvm_bridge_78(String var0) {
      return _lambda_bridge_27(var0);
   }

   private static Function _jvm_bridge_79() {
      return _lambda_bridge_28();
   }

   private static ClanSetting _jvm_bridge_80(ClanSettings var0, Clan var1) {
      return var0.getSetting(var1);
   }

   private static ClansPlugin _jvm_bridge_81() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_82(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static ClansPlugin _jvm_bridge_83() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_84(ClansPlugin var0) {
      return var0.getLogger();
   }

   private static Consumer _jvm_bridge_85(ClanPlayerManager var0, ClansDao var1) {
      return _lambda_bridge_29(var0, var1);
   }

   private static Object _jvm_bridge_86(Handle var0, Class var1) {
      return var0.attach(var1);
   }

   private static String _jvm_bridge_87(PlayerEntry var0) {
      return var0.clanId();
   }

   private static String _jvm_bridge_88(PlayerEntry var0) {
      return var0.clanId();
   }

   private static List _jvm_bridge_89(ClanEntry var0) {
      return var0.getMembers();
   }

   private static String _jvm_bridge_90(ClanEntry var0) {
      return var0.getName();
   }

   private static int _jvm_bridge_91(ClanEntry var0) {
      return var0.getExp();
   }

   private static long _jvm_bridge_92(ClanEntry var0) {
      return var0.getBalance();
   }

   private static boolean _jvm_bridge_93(ClanEntry var0) {
      return var0.isAllyDamage();
   }

   private static List _jvm_bridge_94(ClanEntry var0) {
      return var0.getMembers();
   }

   private static Map _jvm_bridge_95(ClanEntry var0) {
      return var0.getHomes();
   }

   private static Map _jvm_bridge_96(ClanEntry var0) {
      return var0.getInventorySlots();
   }

   private static boolean _jvm_bridge_97(ClanEntry var0) {
      return var0.isGlow();
   }

   private static Color _jvm_bridge_98(ClanEntry var0) {
      return var0.getColor();
   }

   private static Color _jvm_bridge_99(ClansConfig var0) {
      return var0.getDefaultGlowColor();
   }

   private static ClansPlugin _jvm_bridge_100() {
      return ClansPlugin.getInstance();
   }

   private static Logger _jvm_bridge_101(ClansPlugin var0) {
      return var0.getLogger();
   }
}
