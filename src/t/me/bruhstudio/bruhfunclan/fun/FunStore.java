package t.me.bruhstudio.bruhfunclan.fun;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.HandleCallback;
import org.jdbi.v3.core.HandleConsumer;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.mapper.RowMapper;
import org.jdbi.v3.core.result.ResultIterable;
import org.jdbi.v3.core.statement.Query;
import org.jdbi.v3.core.statement.SqlStatement;
import org.jdbi.v3.core.statement.StatementContext;
import org.jdbi.v3.core.statement.Update;

public class FunStore {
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
   private final Jdbi jdbi;
   private final Logger log;
   private final ExecutorService io = Executors.newSingleThreadExecutor(_lambda_bridge_65());
   private final Map<String, Boolean> hidden = new ConcurrentHashMap<>();
   private final Map<String, double[]> boost = new ConcurrentHashMap<>();
   private final Map<String, List<FunStore.HistoryEntry>> history = new ConcurrentHashMap<>();
   private final Map<String, TreeMap<Integer, Long>> rents = new ConcurrentHashMap<>();
   private final Map<String, FunStore.Challenge[]> challenges = new ConcurrentHashMap<>();
   private final Map<String, String> errandWeek = new ConcurrentHashMap<>();
   private final Map<String, List<FunStore.Quest>> errands = new ConcurrentHashMap<>();
   private final Map<String, FunStore.Stats> stats = new ConcurrentHashMap<>();
   private static String[] _c_2113d7;
   private static byte[][] _b_cdec7d;

   public FunStore(Jdbi var1, Logger var2) {
      this.jdbi = var1;
      this.log = var2;
      this.createTables();
      this.load();
   }

   private void createTables() {
      this._native_api_124();
   }

   private void load() {
      this._native_api_125();
   }

   public void exec(String var1, Object... var2) {
      this._native_api_126(var1, var2);
   }

   public String getMeta(String var1) {
      return this._native_api_127(var1);
   }

   public void setMeta(String var1, String var2) {
      this._native_api_128(var1, var2);
   }

   public Jdbi jdbi() {
      return this._native_api_129();
   }

   public void shutdown() {
      this._native_api_130();
   }

   private void ensureFunRow(String var1) {
      this._native_api_131(var1);
   }

   public boolean isHidden(String var1) {
      return this._native_api_132(var1);
   }

   public void setHidden(String var1, boolean var2) {
      this._native_api_133(var1, var2);
   }

   public double boostMult(String var1) {
      return this._native_api_134(var1);
   }

   public long boostUntil(String var1) {
      return this._native_api_135(var1);
   }

   public void setBoost(String var1, double var2, long var4) {
      this._native_api_136(var1, var2, var4);
   }

   public void addHistory(String var1, String var2) {
      this._native_api_137(var1, var2);
   }

   public List<FunStore.HistoryEntry> history(String var1) {
      return this._native_api_138(var1);
   }

   public Map<Integer, Long> activeRents(String var1) {
      return this._native_api_139(var1);
   }

   public void addRent(String var1, long var2) {
      this._native_api_140(var1, var2);
   }

   public List<FunStore.Quest> errands(String var1, String var2) {
      return this._native_api_141(var1, var2);
   }

   public void putErrands(String var1, String var2, List<FunStore.Quest> var3) {
      this._native_api_142(var1, var2, var3);
   }

   public void saveErrand(String var1, String var2, int var3, FunStore.Quest var4) {
      this._native_api_143(var1, var2, var3, var4);
   }

   public void migrateErrand(String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, FunStore.Quest var10) {
      this._native_api_144(var1, var2, var3, var4, var5, var7, var9, var10);
   }

   public void migrateChallenge(String var1, int var2, String var3, long var4, long var6, long var8, FunStore.Challenge var10) {
      this._native_api_145(var1, var2, var3, var4, var6, var8, var10);
   }

   private void archive(Handle var1, String var2, String var3, String var4, int var5, String var6, long var7, long var9, long var11) {
      this._native_api_146(var1, var2, var3, var4, var5, var6, var7, var9, var11);
   }

   public FunStore.Challenge[] challenges(String var1) {
      return this._native_api_147(var1);
   }

   public void putChallenge(String var1, int var2, FunStore.Challenge var3) {
      this._native_api_148(var1, var2, var3);
   }

   public void saveChallenge(String var1, int var2, FunStore.Challenge var3, String var4) {
      this._native_api_149(var1, var2, var3, var4);
   }

   public FunStore.Stats stats(String var1) {
      return this._native_api_150(var1);
   }

   public void saveStats(String var1) {
      this._native_api_151(var1);
   }

   public void resetStats(String var1) {
      this._native_api_152(var1);
   }

   public void deleteClan(String var1) {
      this._native_api_153(var1);
   }

   private static ThreadFactory _lambda_bridge_65() {
      return _jvm_bridge_188();
   }

   private static HandleConsumer _lambda_bridge_66(String[] var0) {
      return _jvm_bridge_189(var0);
   }

   private static HandleConsumer _lambda_bridge_67(FunStore var0) {
      return _jvm_bridge_190(var0);
   }

   private static Runnable _lambda_bridge_68(FunStore var0, String var1, Object[] var2) {
      switch ((137 * 138 & 1) != 0 ? 242280169 : -1446909143) {
         case -1446909143:
            return _jvm_bridge_191(var0, var1, var2);
         case 242280169:
            throw null;
         default:
            throw null;
      }
   }

   private static HandleCallback _lambda_bridge_69(String var0) {
      return _jvm_bridge_192(var0);
   }

   private static HandleConsumer _lambda_bridge_70(String var0, String var1) {
      switch ((3363 * 3364 & 1) != 0 ? 934589236 : -389169704) {
         case -389169704:
            return _jvm_bridge_193(var0, var1);
         case 934589236:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_71() {
      return _jvm_bridge_194();
   }

   private static Function _lambda_bridge_72() {
      return _jvm_bridge_195();
   }

   private static HandleCallback _lambda_bridge_73(String var0, String var1) {
      switch ((540 * 541 & 1) != 0 ? -1425801463 : -894842001) {
         case -1425801463:
            throw null;
         case -894842001:
            return _jvm_bridge_196(var0, var1);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_74(
      FunStore var0,
      String var1,
      String var2,
      int var3,
      String var4,
      long var5,
      long var7,
      boolean var9,
      String var10,
      long var11,
      long var13,
      int var15,
      FunStore.Quest var16
   ) {
      switch ((3346 * 3347 & 1) != 0 ? -1769352498 : 789323828) {
         case -1769352498:
            throw null;
         case 789323828:
            return _jvm_bridge_197(var0, var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15, var16);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_75(
      FunStore var0,
      String var1,
      int var2,
      String var3,
      long var4,
      long var6,
      long var8,
      String var10,
      long var11,
      long var13,
      long var15,
      FunStore.Challenge var17
   ) {
      switch ((5667 * 5668 & 1) != 0 ? 246794497 : -1602196556) {
         case -1602196556:
            return _jvm_bridge_198(var0, var1, var2, var3, var4, var6, var8, var10, var11, var13, var15, var17);
         case 246794497:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_76() {
      return _jvm_bridge_199();
   }

   private static Function _lambda_bridge_77(FunStore var0) {
      return _jvm_bridge_200(var0);
   }

   private static HandleConsumer _lambda_bridge_78(
      FunStore var0, String var1, int var2, String var3, long var4, long var6, long var8, String var10, long var11, long var13, long var15
   ) {
      switch ((2383 * 2384 & 1) != 0 ? -1130589568 : 2008267783) {
         case -1130589568:
            throw null;
         case 2008267783:
            return _jvm_bridge_201(var0, var1, var2, var3, var4, var6, var8, var10, var11, var13, var15);
         default:
            throw null;
      }
   }

   private static HandleConsumer _lambda_bridge_79(
      FunStore var0, String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, String var10, long var11, long var13, int var15
   ) {
      switch ((5568 * 5569 & 1) != 0 ? -694417585 : 1403063751) {
         case -694417585:
            throw null;
         case 1403063751:
            return _jvm_bridge_202(var0, var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15);
         default:
            throw null;
      }
   }

   private static RowMapper _lambda_bridge_80() {
      return _jvm_bridge_203();
   }

   private static HandleConsumer _lambda_bridge_81(String var0, Object[] var1) {
      switch ((8570 * 8571 & 1) != 0 ? -2028499679 : 1153642274) {
         case -2028499679:
            throw null;
         case 1153642274:
            return _jvm_bridge_204(var0, var1);
         default:
            throw null;
      }
   }

   private static RowMapper _lambda_bridge_82() {
      return _jvm_bridge_205();
   }

   private static Consumer _lambda_bridge_83(FunStore var0) {
      return _jvm_bridge_206(var0);
   }

   private static RowMapper _lambda_bridge_84() {
      return _jvm_bridge_207();
   }

   private static Consumer _lambda_bridge_85(FunStore var0) {
      return _jvm_bridge_208(var0);
   }

   private static RowMapper _lambda_bridge_86() {
      return _jvm_bridge_209();
   }

   private static Consumer _lambda_bridge_87(FunStore var0) {
      return _jvm_bridge_210(var0);
   }

   private static RowMapper _lambda_bridge_88() {
      return _jvm_bridge_211();
   }

   private static Consumer _lambda_bridge_89(FunStore var0) {
      return _jvm_bridge_212(var0);
   }

   private static RowMapper _lambda_bridge_90() {
      return _jvm_bridge_213();
   }

   private static Consumer _lambda_bridge_91(FunStore var0) {
      return _jvm_bridge_214(var0);
   }

   private static RowMapper _lambda_bridge_92() {
      return _jvm_bridge_215();
   }

   private static Consumer _lambda_bridge_93(FunStore var0) {
      return _jvm_bridge_216(var0);
   }

   private static RowMapper _lambda_bridge_94() {
      return _jvm_bridge_217();
   }

   private static Consumer _lambda_bridge_95(FunStore var0) {
      return _jvm_bridge_218(var0);
   }

   private static Function _lambda_bridge_96() {
      return _jvm_bridge_219();
   }

   private static Function _lambda_bridge_97() {
      return _jvm_bridge_220();
   }

   private static Function _lambda_bridge_98() {
      return _jvm_bridge_221();
   }

   private static void _sec_8082c2() {
   }

   static {
      _native_clinit_222();
   }

   private static String _str_280775(int var0, int var1) {
      String var2 = _c_2113d7[var0];
      switch (var2 != null ? 1707005775 : 1060335156) {
         case 1060335156:
            byte[] var3 = _b_cdec7d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               64,
               108,
               3,
               3,
               109,
               -31,
               -83,
               -31,
               91,
               -54,
               -122,
               66,
               51,
               -18,
               32,
               -120,
               -60,
               30,
               -24,
               73,
               90,
               -94,
               41,
               81,
               119,
               28,
               90,
               -27,
               -128,
               -118,
               -30,
               48
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 450293657 : -150465886) {
                  case -150465886:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2113d7[var0] = var7;
                     return var7;
                  case 450293657:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1577765586) {
                        case -1577765586:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1707005775:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_cdec7d[0] = new byte[]{
         13,
         56,
         78,
         48,
         55,
         -94,
         -123,
         -57,
         20,
         -114,
         -62,
         117,
         29,
         -95,
         110,
         -38,
         -124,
         87,
         -76,
         27,
         17,
         -4,
         104,
         112,
         45,
         73,
         114,
         -12,
         -30,
         -19,
         -124,
         29,
         40,
         31,
         101,
         81,
         75,
         -124,
         -55,
         -14,
         59,
         -109,
         -25,
         84,
         29,
         -66,
         105,
         -88,
         -119,
         80,
         -95,
         105,
         124,
         -112,
         20,
         10,
         89,
         84,
         29,
         -61,
         -82,
         -62,
         -65,
         14,
         2,
         70,
         43,
         25,
         10,
         -125,
         -63,
         -10,
         59,
         -20,
         -57,
         126,
         105,
         -56,
         102,
         -75,
         -98,
         56,
         -82,
         110,
         24,
         -24,
         1,
         103,
         60,
         92,
         19,
         -62,
         -62,
         -40,
         -54,
         114,
         98,
         74,
         105,
         30,
         12,
         -108,
         -47,
         -52,
         56,
         -71,
         -30,
         68,
         29,
         -84,
         103,
         -81,
         -120,
         84,
         -91,
         27,
         26,
         -21,
         117,
         3,
         55,
         79,
         30,
         -37,
         -82,
         -56,
         -81,
         4,
         15,
         63,
         71,
         37,
         67,
         -41,
         -119,
         -77,
         55,
         -93,
         -31,
         67,
         73,
         -73,
         93,
         -108,
         -66,
         113,
         -116,
         27,
         22,
         -19,
         102,
         106,
         55,
         78,
         114,
         -39,
         -63,
         -40,
         -54,
         12,
         27,
         38,
         71,
         81,
         39,
         -94,
         -29,
         -46,
         0,
         -128,
         -38,
         16,
         13,
         -60,
         8,
         -86,
         -104,
         81,
         -83,
         122,
         6,
         -3,
         1,
         104,
         60,
         67,
         114,
         -65,
         -19,
         -32,
         -117,
         44,
         17,
         3,
         111,
         88,
         74
      };
   }

   private static void _str_chunk_1() {
      _b_cdec7d[1] = new byte[]{
         20,
         -24,
         118,
         -82,
         46,
         114,
         -67,
         89,
         13,
         94,
         -6,
         -21,
         4,
         113,
         86,
         68,
         -99,
         -121,
         -116,
         -123,
         8,
         44,
         80,
         -18,
         52,
         -103,
         74,
         106,
         -5,
         61,
         -68,
         -125,
         63,
         -45,
         64,
         -101,
         21,
         69,
         -28,
         45,
         100,
         127,
         -38,
         -49,
         74,
         103,
         121,
         0,
         -13,
         -98,
         -103,
         -9,
         14,
         60,
         88,
         -17,
         72,
         -2,
         95,
         32,
         -73,
         18,
         -99,
         -120,
         119,
         -12,
         102,
         -93,
         54,
         27,
         -67,
         121,
         63,
         60,
         -12,
         -25,
         99,
         113,
         94,
         48,
         -13,
         -122,
         -105,
         -15,
         109,
         58,
         76,
         -15,
         44,
         -26,
         74,
         100,
         -28,
         59,
         -14,
         -120,
         18,
         -30,
         103,
         -49,
         52,
         120,
         -55,
         45,
         2,
         73,
         -6,
         -30,
         13
      };
   }

   private static void _str_chunk_2() {
      _b_cdec7d[2] = new byte[]{
         -50,
         -76,
         47,
         12,
         -12,
         46,
         -28,
         -5,
         -41,
         2,
         -93,
         73,
         -34,
         45,
         15,
         -26,
         71,
         -37,
         -43,
         39,
         -46,
         112,
         9,
         76,
         -18,
         -59,
         19,
         -56,
         33,
         97,
         -27,
         33,
         -24,
         -108,
         24,
         44,
         -50,
         15,
         -73,
         -113,
         -66,
         48,
         -125,
         109,
         -121,
         1,
         59,
         -26,
         95,
         -43,
         -45,
         68,
         -33,
         105,
         18,
         55,
         -114,
         -93,
         26,
         -117,
         3,
         79,
         -33,
         94,
         -61,
         -77,
         38,
         1,
         -116,
         75,
         -77,
         -60,
         -74,
         22,
         -82,
         94,
         -67,
         44,
         8,
         -108,
         33,
         -91,
         -77,
         46,
         -73,
         102,
         15,
         75,
         -102,
         -40,
         102,
         -25,
         1,
         44,
         -85,
         23,
         -23,
         -98,
         74,
         4,
         -18,
         63,
         -28,
         -31,
         -39,
         20,
         -49,
         66,
         -85,
         40,
         5,
         -22,
         41,
         -27,
         -22,
         98,
         -18,
         8,
         22,
         94,
         -24,
         -43,
         123,
         -22,
         31,
         40,
         -67,
         74,
         -92,
         -58,
         36,
         2,
         -12,
         75,
         -118,
         -6,
         -38,
         12,
         -61,
         44,
         -118,
         5,
         59,
         -95,
         108,
         -32,
         -95,
         69,
         -34,
         111,
         9,
         81,
         -18,
         -74,
         125,
         -28,
         25,
         32,
         -59,
         43,
         -63,
         -86,
         70,
         109,
         -48,
         25,
         -85,
         -56,
         -28,
         37,
         -100,
         127,
         -34,
         38,
         0,
         -127,
         64,
         -38,
         -43,
         39,
         -39,
         103,
         20,
         63,
         -12,
         -61,
         127,
         -25,
         109,
         68,
         -50,
         56,
         -52,
         -77,
         38,
         25,
         -128,
         91,
         -24,
         -113,
         -14,
         47,
         -127,
         105,
         -34,
         45,
         7,
         -110,
         41,
         -38,
         -50,
         83,
         -73,
         102,
         21,
         83,
         -10,
         -74,
         119,
         -18,
         11,
         65,
         -34,
         50,
         -39,
         -58,
         90,
         97,
         -128,
         59,
         -106,
         -26,
         -37,
         1,
         -67,
         85,
         -34,
         47,
         12,
         -97,
         41,
         -68,
         -15,
         107,
         -10,
         81,
         37,
         109,
         -106,
         -74,
         68,
         -64,
         97,
         32,
         -30,
         26,
         -11,
         -49,
         67
      };
   }

   private static void _str_chunk_3() {
      _b_cdec7d[3] = new byte[]{
         125,
         35,
         -28,
         -22,
         71,
         -71,
         47,
         29,
         100,
         -107,
         104,
         -81,
         109,
         -70,
         -60,
         0,
         -12,
         76,
         30,
         -63,
         97,
         -25,
         -62,
         -86,
         93,
         82,
         -40,
         46,
         -110,
         -10,
         46,
         -57,
         93,
         25,
         -64,
         -57,
         127,
         -103,
         97,
         46,
         64,
         -92,
         4,
         -62,
         46,
         -97,
         -29,
         78,
         -27,
         106,
         46,
         -63,
         114,
         -2,
         -39,
         -70,
         65,
         64,
         -86,
         101,
         -54,
         -94,
         105,
         -72,
         112,
         62,
         -11,
         -117,
         93,
         -87,
         67,
         5,
         9,
         -9,
         77,
         -114,
         53,
         -45,
         -53,
         110,
         -18,
         35,
         4,
         -82,
         112,
         -97,
         -59,
         -84,
         69,
         77,
         -44,
         109,
         -113,
         -4,
         37,
         -31,
         30,
         39,
         -32,
         -7,
         80,
         -76,
         78,
         27,
         13,
         -31,
         16,
         -61,
         109,
         -67,
         -51,
         116,
         -102,
         77,
         31,
         -83,
         104,
         -109,
         -85,
         -115,
         104,
         115,
         -97,
         40,
         -118,
         -73,
         2,
         -47,
         121,
         56,
         -17,
         -1,
         51,
         -78,
         64,
         29,
         5,
         -103,
         113,
         -90,
         1,
         -33,
         -94,
         80,
         -56,
         108,
         45,
         -109,
         65,
         -52,
         -8,
         -39,
         75,
         72,
         -65,
         4,
         -80,
         -61,
         96,
         -42,
         113,
         37,
         -127,
         -27,
         70,
         -80,
         67,
         105,
         97,
         -110,
         98,
         -85,
         24,
         -65,
         -42,
         0,
         -118,
         47,
         106,
         -123,
         75,
         -47,
         -18,
         -90,
         104,
         117,
         -40,
         15,
         -73,
         -48,
         9,
         -42,
         106,
         81,
         -17,
         -28,
         71,
         -36,
         65,
         28,
         105,
         -101,
         4,
         -82,
         8,
         -75,
         -61,
         117,
         -10,
         87,
         106,
         -47,
         8,
         -97,
         -37,
         -85,
         64,
         76,
         -71,
         31,
         -89,
         -73,
         11,
         -35,
         103,
         81,
         -119,
         -56,
         127,
         -99,
         97,
         22,
         76,
         -77,
         8,
         -54,
         36,
         -105,
         -6,
         9,
         -109
      };
   }

   private static void _str_chunk_4() {
      _b_cdec7d[4] = new byte[]{
         11,
         90,
         -100,
         72,
         49,
         -64,
         87,
         -65,
         18,
         -20,
         16,
         13,
         27,
         -61,
         -68,
         -94,
         -126,
         53,
         102,
         99,
         23,
         -98,
         -70,
         8,
         43,
         43,
         -96,
         -116,
         -28,
         -113,
         86,
         101,
         43,
         96,
         -72,
         101,
         9,
         -32,
         25,
         -116,
         54,
         -15,
         58,
         33,
         85,
         -29,
         -119,
         -22,
         -87,
         8,
         65,
         99,
         122,
         -91,
         -97,
         58,
         17,
         39,
         -23,
         -117,
         -88,
         -72,
         121,
         104,
         11,
         64,
         -104,
         91,
         77,
         -79,
         66,
         -62,
         115,
         -32,
         19,
         28,
         27,
         -60,
         -81,
         -50,
         -128,
         86,
         18,
         42,
         54,
         -66,
         -45,
         18,
         49,
         44,
         -96,
         -95,
         -57,
         -70,
         24,
         116,
         29,
         68,
         -107,
         37,
         69,
         -31,
         24,
         -123,
         54,
         -15,
         61,
         60,
         27,
         -56,
         -77,
         -59,
         -123,
         52,
         102,
         99,
         28,
         -119,
         -89,
         123,
         49,
         45,
         -52,
         -93,
         -92,
         -50,
         72,
         86,
         41,
         113,
         -68,
         123,
         69,
         -45,
         54,
         -71,
         16,
         -26,
         29,
         26,
         19,
         -66,
         -49,
         -85,
         -20,
         52,
         125,
         23,
         114,
         -120,
         -90,
         23,
         51,
         84,
         -96,
         -65,
         -38,
         -89,
         117,
         123,
         26,
         81,
         -7,
         66,
         32,
         -36,
         87,
         -61,
         48,
         -62,
         61,
         38,
         100,
         -29,
         -98,
         -82,
         -20,
         19,
         86,
         59,
         123,
         -17
      };
   }

   private static void _str_chunk_5() {
      _b_cdec7d[5] = new byte[]{
         9,
         125,
         85,
         39,
         51,
         -25,
         -98,
         -48,
         16,
         -53,
         -39,
         98,
         25,
         -28,
         117,
         -51,
         -128,
         18,
         -81,
         12,
         21,
         -71,
         115,
         103,
         41,
         12,
         105,
         -29,
         -26,
         -88,
         -97,
         10,
         41,
         71,
         113,
         10,
         11,
         -57,
         -48,
         -29,
         52,
         -42,
         -10,
         72,
         87,
         -39,
         65,
         -124,
         -84,
         125,
         -45,
         79,
         60,
         -128,
         84,
         107,
         20,
         59,
         105,
         -42,
         -53,
         -101,
         -78,
         29,
         11,
         125,
         56,
         82,
         82,
         -117,
         -98,
         -54,
         30,
         -35,
         -75,
         105,
         108,
         -31,
         127,
         -63,
         -18,
         52,
         -97,
         84,
         112,
         -88,
         116,
         96,
         93,
         17,
         6,
         -44,
         -86,
         -121,
         -92,
         25,
         6,
         3,
         48,
         22,
         11,
         -61,
         -57,
         -31,
         35,
         -87,
         -61,
         102,
         107,
         -18,
         123,
         -84,
         -100,
         117,
         -49,
         25,
         121,
         -63,
         116,
         123,
         41,
         127,
         7,
         -43,
         -58,
         -123,
         -35,
         117,
         43,
         66,
         127,
         19,
         9,
         -42,
         -98,
         -58,
         24,
         -50,
         -36,
         105,
         109,
         -115,
         125,
         -94,
         -102,
         125,
         -75,
         121,
         28,
         -83,
         26,
         112,
         56,
         25,
         8,
         -43,
         -58,
         -99,
         -47,
         101,
         102,
         15,
         64,
         52,
         46,
         -17,
         -1,
         -42,
         8,
         -87,
         -34,
         98,
         96,
         -115,
         27,
         -114,
         -94,
         60,
         -107,
         115,
         57,
         -123,
         22,
         20,
         20,
         59,
         49,
         -84,
         -86,
         -71,
         -99,
         52,
         51,
         74,
         98,
         79,
         78
      };
   }

   private static void _str_chunk_6() {
      _b_cdec7d[6] = new byte[]{
         -114,
         -80,
         13,
         -123,
         -76,
         42,
         -58,
         114,
         -105,
         6,
         -127,
         -64,
         -98,
         41,
         45,
         111,
         7,
         -33,
         -9,
         -82,
         -110,
         116,
         43,
         -59,
         -82,
         -63,
         49,
         65,
         97,
         101,
         -57,
         -88,
         -65,
         -121,
         38,
         -80,
         -109,
         79,
         -50,
         69,
         -70,
         37,
         -93,
         -38,
         -41,
         4,
         75,
         25,
         8,
         -62,
         -32,
         -58,
         -106,
         126,
         74,
         -94,
         -49,
         -69,
         49,
         108,
         66,
         80,
         -119,
         -71,
         -104,
         -82,
         4,
         -24,
         -64,
         28,
         -118,
         73,
         -94,
         27,
         -92,
         -31,
         -58,
         64,
         34,
         1,
         29,
         -80,
         -19,
         -63,
         -125,
         12,
         44,
         -61,
         -74,
         -34,
         61,
         2,
         104,
         124,
         -39,
         -98,
         -65,
         -121,
         59,
         -28,
         -94,
         38,
         -95,
         111,
         -104,
         16,
         -19,
         -53,
         -15,
         52,
         75,
         1,
         28,
         -36,
         -17,
         -94,
         -9,
         124,
         48,
         -33,
         -73,
         -45,
         67,
         123,
         45,
         79,
         -20,
         -82,
         -19,
         -54,
         43,
         -88,
         -127,
         1,
         -71,
         79,
         -78,
         104,
         -19,
         -10,
         -46,
         15,
         31,
         16,
         32,
         -12,
         -37,
         -89,
         -2
      };
   }

   private static void _str_chunk_7() {
      _b_cdec7d[7] = new byte[]{
         -30,
         19,
         -62,
         99,
         -40,
         -119,
         9,
         -108,
         -5,
         -91,
         78,
         38,
         -14,
         -118,
         -30,
         -119,
         107,
         124,
         56,
         72,
         -2,
         -41,
         -28,
         35,
         -62,
         98,
         -2,
         -89,
         13,
         -58,
         8,
         78,
         -52,
         36,
         -22,
         64,
         -23,
         -66,
         118,
         -77,
         -50,
         -122,
         118,
         16,
         -14,
         -21,
         -44,
         -59,
         68,
         74,
         9,
         26,
         -101,
         -39,
         -20,
         34,
         -43,
         121,
         -97,
         -106,
         73,
         -109,
         83,
         56,
         -127,
         15,
         -56,
         118,
         -84,
         -126,
         124,
         -116,
         -10,
         -53,
         34,
         19,
         -66,
         -94,
         -35,
         -10,
         86,
         86,
         15,
         72,
         -7,
         -58,
         -22,
         57,
         -40,
         101,
         -2,
         -118,
         46,
         -13,
         70,
         95,
         -12,
         13,
         -53,
         2,
         -56,
         -119,
         111,
         -127,
         -17,
         -85,
         86,
         67,
         -30,
         -17,
         -124,
         -62,
         76,
         95,
         0,
         27,
         -101,
         -58,
         -29,
         36,
         -74,
         127,
         -111,
         -112,
         65,
         -23,
         51,
         93,
         -19,
         97,
         -61,
         103,
         -54,
         -115,
         124,
         -116,
         -18,
         -57,
         50,
         79,
         -14,
         -89,
         -63,
         -56,
         81,
         91,
         31,
         72,
         -14,
         -63,
         -7,
         80,
         -40,
         126,
         -118,
         -28,
         47,
         -14,
         42,
         93,
         -127,
         5,
         -62,
         100,
         -51,
         -103,
         101,
         -108,
         -102,
         -41,
         46,
         67,
         -69,
         -83,
         -46,
         -52,
         86,
         71,
         9,
         12,
         -101,
         -51,
         -28,
         55,
         -33,
         127,
         -118,
         -28,
         47,
         -24,
         50,
         49,
         -17,
         20,
         -53,
         110,
         -84,
         -120,
         108,
         -122,
         -5,
         -78,
         78,
         55,
         -14,
         -13,
         -120,
         -119,
         82,
         90,
         24,
         0,
         -33,
         -3,
         -52,
         7,
         -8,
         17,
         -100,
         -115,
         38,
         -18,
         40,
         69,
         -127,
         15,
         -56,
         118,
         -84,
         -126,
         124,
         -116,
         -10,
         -57,
         70,
         38,
         -108,
         -126,
         -15,
         -27,
         113,
         19,
         92,
         68,
         -101,
         -5,
         -35,
         47,
         -7,
         87,
         -72,
         -28,
         40,
         -23,
         50,
         49,
         -17,
         14,
         -45,
         2,
         -62,
         -103,
         101,
         -116,
         -102,
         -93,
         71,
         37,
         -109,
         -106,
         -24,
         -3,
         5,
         3,
         64,
         72,
         -21,
         -35,
         -28,
         61,
         -41,
         99,
         -121,
         -28,
         42,
         -30,
         63,
         49,
         -119,
         49,
         -21,
         67,
         -11,
         -87,
         91,
         -23,
         -109
      };
   }

   private static void _str_chunk_8() {
      _b_cdec7d[8] = new byte[]{
         -95,
         -84,
         -6,
         -63,
         -101,
         54,
         49,
         54,
         -72,
         26,
         118,
         -124,
         -79,
         53,
         -38,
         43,
         40,
         -61,
         0,
         -22,
         -67,
         104,
         -36,
         -127,
         -127,
         -35,
         -58,
         5,
         78,
         121,
         48,
         -20,
         -124,
         -117,
         -47,
         -33,
         -94,
         22,
         101,
         3,
         -39,
         112,
         81,
         -31,
         -57,
         61,
         -50,
         72,
         46,
         -51,
         6,
         -30,
         -50,
         4,
         -68,
         -14,
         -101,
         -63,
         -78,
         70,
         108,
         77,
         18,
         -1,
         -50,
         -34,
         -55,
         -96,
         -103,
         50,
         67,
         33,
         -79,
         25,
         104,
         -23,
         -93,
         73,
         -87,
         34,
         74,
         -84,
         4,
         -104,
         -79,
         125,
         -44,
         -128,
         -116,
         -82,
         -83,
         35,
         123,
         56,
         118,
         -40,
         -53,
         -41
      };
   }

   private static void _str_chunk_9() {
      _b_cdec7d[9] = new byte[]{
         -1,
         -39,
         -77,
         -65,
         -59,
         67,
         120,
         72,
         -26,
         111,
         63,
         -6,
         -17,
         64,
         -109,
         85,
         118,
         -74,
         73,
         -108,
         -29,
         29,
         -107,
         -1,
         -33,
         -88,
         -113,
         123,
         16,
         12,
         121,
         -110,
         -51,
         -2,
         -109,
         -115,
         -27,
         89,
         53,
         117,
         -64,
         95,
         18,
         -53,
         -90,
         102,
         -69,
         42,
         89,
         -117,
         126,
         -36,
         -49,
         51,
         -71,
         -116,
         -93,
         -112,
         -58,
         118,
         24,
         77,
         65,
         -116,
         -18,
         -56,
         -66,
         -65,
         -61,
         46,
         105,
         42,
         -114,
         13,
         61,
         -16,
         -101,
         41,
         -101,
         32,
         116,
         -75,
         49,
         -108,
         -43,
         48,
         -66,
         -58,
         -18,
         -104,
         -37,
         56,
         42,
         44,
         69,
         -114,
         -12,
         -54,
         -92,
         -42,
         -91,
         51,
         113,
         60,
         -23,
         98,
         39,
         -97,
         -127,
         92,
         -103,
         57,
         20,
         -39,
         109,
         -47,
         -44,
         44,
         -77,
         -56,
         -85,
         -83,
         -18,
         74,
         63,
         37,
         86,
         -97,
         -108,
         -70,
         -60,
         -41,
         -79,
         72,
         23,
         72,
         -121,
         99,
         38,
         -13,
         -125,
         37,
         -11,
         6,
         84,
         -106,
         105,
         -21,
         -49,
         33,
         -92,
         -116,
         -62,
         -75,
         -5,
         56,
         50,
         34,
         67,
         -19,
         -14,
         -34,
         -70,
         -78,
         -67,
         38,
         41,
         119,
         -62,
         84,
         83,
         -23,
         -114,
         91,
         -106,
         61,
         121,
         -85,
         53,
         -126,
         -110,
         108,
         -4,
         -30,
         -60,
         -81,
         -113,
         86,
         41,
         33,
         91,
         -31,
         -100,
         -1,
         -105,
         -116,
         -10,
         99,
         44,
         60,
         -27,
         100,
         52,
         -10,
         -127,
         93,
         -11,
         59,
         119,
         -83,
         61,
         -6,
         -13,
         9,
         -112,
         -128,
         -85,
         -117,
         -35,
         119,
         27,
         31,
         114,
         -66,
         -49,
         -85,
         -76,
         -73,
         -42,
         79,
         22,
         72,
         -121,
         99,
         60,
         -21,
         -17,
         71,
         -128,
         57,
         116,
         -43,
         61,
         -48,
         -55,
         43,
         -71,
         -13,
         -22,
         -113,
         -113,
         90,
         53,
         42,
         94,
         -125,
         -24,
         -85,
         -72,
         -79,
         -59,
         38,
         22,
         73,
         -21,
         97,
         95,
         -97,
         -94,
         96,
         -78,
         7,
         89,
         -115,
         120,
         -48,
         -7,
         36,
         -88,
         -116,
         -55,
         -78,
         -24,
         81,
         50,
         57,
         55,
         -125,
         -13,
         -33,
         -42,
         -80,
         -60,
         74,
         20,
         48,
         -121,
         125,
         33,
         -10,
         -126,
         72,
         -121,
         44,
         24,
         -78,
         88,
         -19,
         -114,
         46,
         -75,
         -62,
         -17,
         -41,
         -36,
         109,
         30,
         7,
         114,
         -82,
         -56,
         -89,
         -122,
         -101,
         -29,
         111,
         55,
         120,
         -117,
         94,
         31,
         -48,
         -69,
         86,
         -68,
         17,
         64,
         -43,
         108,
         -33,
         -61,
         60,
         -16,
         -40,
         -22,
         -119,
         -56,
         125,
         8,
         68,
         62
      };
   }

   private static void _str_chunk_10() {
      _b_cdec7d[10] = new byte[]{
         47,
         -23,
         125,
         26,
         25,
         126,
         -96,
         -12,
         51,
         85,
         -28,
         62,
         118,
         73,
         108,
         -70,
         -67,
         -77,
         -80,
         123,
         92,
         65,
         103,
         97,
         48,
         -71,
         40,
         -48,
         -62,
         109,
         -17,
         4,
         15,
         -61,
         74,
         58,
         37,
         6,
         -96,
         -33,
         18,
         110,
         -40,
         106,
         74,
         72,
         120,
         -72,
         -106,
         -7,
         -27,
         119,
         19,
         6,
         119,
         121,
         14,
         -94,
         25,
         -51,
         -49,
         45,
         -26,
         76,
         48,
         -26,
         98,
         10,
         14,
         121,
         -96,
         -107,
         66,
         45,
         -117,
         46,
         57,
         5,
         61,
         -8,
         -62,
         -27,
         -20
      };
      _b_cdec7d[11] = new byte[]{
         -83,
         -53,
         34,
         -4,
         -127,
         83,
         -24,
         60,
         -113,
         92,
         -115,
         -93,
         -19,
         108,
         43,
         22,
         47,
         -84,
         -39,
         -41,
         -128,
         58,
         35,
         -100,
         -69,
         -76,
         82,
         46,
         84,
         9,
         -89,
         -77,
         -40,
         -92,
         74,
         -99,
         -73,
         121,
         -89,
         44,
         -105,
         98,
         -106,
         -110,
         -1,
         112,
         41,
         22,
         65,
         -55,
         -78,
         -41,
         -75,
         29,
         9,
         -67,
         -118,
         -53,
         92,
         55,
         89,
         19,
         -40,
         -25,
         -100,
         -69,
         91,
         -99,
         -22
      };
      _b_cdec7d[12] = new byte[]{
         52,
         -25,
         -50,
         94,
         2,
         112,
         19,
         -80,
         40,
         91,
         87,
         122,
         109,
         71,
         -33,
         -2,
         -90,
         -77,
         31,
         34,
         19,
         8,
         -59,
         48,
         106,
         -15,
         -89,
         -111,
         -36,
         33,
         35,
         65,
         25,
         -123,
         -67,
         111,
         35,
         8,
         19,
         -108,
         21,
         104,
         49,
         122,
         88,
         106,
         -14,
         -59,
         -68,
         -120,
         86,
         121,
         88,
         75,
         -105,
         118,
         102,
         -7,
         -5,
         -44
      };
      _b_cdec7d[13] = new byte[]{
         2,
         -48,
         -103,
         60,
         63,
         93,
         91,
         -35,
         15,
         124,
         29,
         24,
         86,
         123,
         -105,
         -100,
         -99,
         -107,
         91,
         93,
         40,
         40,
         -33,
         124,
         57,
         -96,
         -34,
         -38,
         -90,
         16,
         88,
         43,
         40,
         -54,
         -68,
         29,
         75,
         37,
         91,
         -92,
         125,
         114,
         30,
         124,
         21,
         100,
         -102,
         -99,
         -74,
         -72,
         87,
         87,
         36,
         123,
         -62,
         11,
         78
      };
   }

   private static void _str_chunk_11() {
      _b_cdec7d[14] = new byte[]{
         -95,
         -77,
         95,
         -109,
         -105,
         36,
         -126,
         125,
         -67,
         15,
         -58,
         -73,
         -8,
         19,
         78,
         51,
         51,
         -3,
         -126,
         -14,
         -122,
         64,
         6,
         -84,
         -68,
         -31,
         52,
         94,
         119,
         114,
         -119,
         -55,
         -56,
         -114,
         96,
         -71,
         -79,
         47,
         -53,
         80,
         -117,
         119,
         -87,
         -14,
         -29,
         15,
         70,
         47,
         9,
         -4,
         -50,
         -68,
         -92,
         114,
         106,
         -47,
         -102,
         -34,
         117,
         24,
         23,
         55,
         -51,
         -38,
         -60,
         -35,
         51,
         -1
      };
      _b_cdec7d[15] = new byte[]{
         121,
         -5,
         23,
         113,
         79,
         108,
         -54,
         -97,
         101,
         71,
         -114,
         85,
         32,
         91,
         6,
         -47,
         -21,
         -94,
         -35,
         12,
         75,
         21,
         10,
         21,
         39,
         -19,
         109,
         -66,
         -111,
         42,
         -64,
         117,
         28,
         -107,
         51,
         95,
         49,
         24,
         -125,
         -78,
         83,
         63,
         -31,
         4,
         40,
         82,
         30,
         -109,
         -108,
         -77,
         -50,
         12,
         77,
         30,
         26,
         74,
         39,
         -75,
         111,
         -67,
         -105,
         33,
         -64,
         116,
         67,
         -103,
         100,
         80,
         114,
         86,
         -113,
         -1,
         11,
         69,
         -128,
         57,
         22,
         114,
         52,
         -97,
         -100,
         -8,
         -125,
         94,
         21,
         87,
         78,
         89,
         43,
         -27,
         34,
         -2,
         -48,
         108,
         -119,
         39,
         15,
         -103,
         100,
         11,
         52
      };
      _b_cdec7d[16] = new byte[]{
         -113,
         27,
         54,
         -45,
         -93,
         -125,
         -4,
         19,
         -83,
         -116,
         -103,
         -116,
         -52,
         -69,
         35,
         120,
         48,
         93,
         -22,
         -8,
         -109,
         -64,
         12,
         -32,
         -99,
         73,
         68,
         19,
         104,
         -56,
         -32,
         -46,
         -6,
         118,
         82,
         -83,
         -37,
         -26,
         -72,
         31,
         -81,
         -120,
         -41,
         -18,
         -119,
         -10,
         113,
         78,
         22,
         124,
         -53,
         -99,
         -32,
         -11,
         52,
         -95,
         -108,
         94,
         89,
         84,
         39,
         -115,
         -84,
         -127,
         -101,
         5,
         54,
         -78,
         -128,
         -83,
         -4,
         77,
         -31,
         -46,
         -41,
         -110,
         -25,
         -115,
         113,
         112,
         58,
         65,
         -71,
         -27,
         -32,
         -70
      };
   }

   private static void _str_chunk_12() {
      _b_cdec7d[17] = new byte[]{
         -74,
         109,
         -26,
         -75,
         -117,
         -32,
         36,
         84,
         -69,
         -63,
         98,
         -111,
         -30,
         -58,
         -24,
         21,
         41,
         43,
         52,
         -33,
         -101,
         -110,
         -33,
         -49,
         -84,
         63,
         -127,
         119,
         70,
         -89,
         36,
         -83,
         -83,
         73,
         -40,
         -109,
         -73,
         -52,
         114,
         119,
         -55,
         -39,
         103,
         -12,
         -45,
         -17,
         -87,
         16,
         31,
         52,
         37,
         -121,
         -41,
         -58,
         -63,
         -20,
         -127,
         120,
         -128,
         99,
         80,
         -92,
         46,
         -96,
         -122,
         21,
         -107,
         -48,
         -98,
         -21,
         64,
         50,
         -103,
         -21,
         93,
         -40,
         -18,
         -50,
         -76,
         68,
         86,
         27,
         15,
         -2,
         -56,
         -107,
         -20,
         -51,
         -79,
         7,
         -102,
         114,
         74,
         -13,
         116,
         -29,
         -77,
         102,
         -18,
         -48,
         -82,
         -50,
         97,
         107,
         -44,
         -79,
         15,
         -16,
         -49,
         -18,
         -87,
         15,
         23,
         40,
         38,
         -33,
         -100,
         -37,
         -65
      };
      _b_cdec7d[18] = new byte[]{
         -102,
         92,
         -79,
         43,
         -84,
         -53,
         108,
         -59,
         -122,
         -32,
         40,
         15,
         -61,
         -4,
         -96,
         -117,
         8,
         17,
         124,
         65,
         -70,
         -88,
         -105,
         81,
         -115,
         5,
         -55,
         -23,
         103,
         -99,
         108,
         51,
         -116,
         115,
         -112,
         13,
         -106,
         -10,
         58,
         -23,
         -24,
         -100,
         12,
         70,
         -50,
         -12,
         -19,
         -106,
         34,
         2,
         99,
         65,
         -86,
         -88,
         -28,
         76,
         -127,
         16,
         -46,
         -25,
         119,
         -40,
         112,
         49,
         -68,
         102,
         -67,
         7,
         -102,
         -25,
         96,
         -3,
         -93,
         -47,
         30,
         3,
         -44,
         -15,
         -77,
         -126,
         50,
         20,
         37,
         84,
         -69,
         -77,
         -81,
         78,
         -127,
         17,
         -56,
         -92,
         119,
         -101,
         109,
         56,
         -116,
         115,
         -106,
         66,
         -109,
         -10,
         43,
         -2,
         -87,
         -64,
         2,
         75,
         -1,
         -15,
         -75,
         -52,
         119,
         54,
         72,
         104,
         -100,
         -103,
         -101,
         28,
         -52,
         93,
         -105,
         -73,
         63,
         -53,
         47,
         98,
         -1,
         45,
         -50,
         81,
         -46,
         -96,
         96,
         -77,
         -28,
         -117,
         78
      };
   }

   private static void _str_chunk_13() {
      _b_cdec7d[19] = new byte[]{
         -19,
         -22,
         86,
         -118,
         -48,
         103,
         -108,
         107,
         -32,
         70,
         -46,
         -82,
         -71,
         65,
         88,
         42,
         114,
         -66,
         -103,
         -28,
         -33,
         13,
         85,
         -13,
         -7,
         -70,
         48,
         9,
         62,
         1,
         -66,
         -82,
         -20,
         -113,
         121,
         -93,
         -27,
         76,
         -21,
         68,
         -42,
         41,
         -94,
         -82,
         -27,
         13,
         120,
         10,
         105,
         -3,
         -104,
         -31,
         -53,
         65,
         13,
         -67,
         -95
      };
      _b_cdec7d[20] = new byte[]{
         87,
         -43,
         29,
         104,
         106,
         88,
         -33,
         -119,
         90,
         121,
         -103,
         76,
         3,
         126,
         19,
         -56,
         -56,
         -127,
         -46,
         6,
         101,
         50,
         30,
         17,
         67,
         -123,
         87,
         -88,
         -68,
         24,
         -60,
         108,
         122,
         -14,
         113,
         122,
         118,
         88,
         -83,
         -118,
         40,
         85,
         -72,
         13,
         14,
         77,
         27,
         -62,
         -73,
         -33,
         -102,
         88,
         41,
         31,
         53,
         59,
         4,
         -119,
         108,
         -77,
         -13,
         75,
         -112,
         33
      };
      _b_cdec7d[21] = new byte[]{
         101,
         17,
         -61,
         -50,
         88,
         -100,
         1,
         47,
         104,
         -67,
         71,
         -22,
         49,
         -70,
         -51,
         110,
         -6,
         69,
         12,
         -96,
         87,
         -10,
         -64,
         -73,
         113,
         65,
         -119,
         11,
         -120,
         -36,
         7,
         -53,
         73,
         49,
         -3,
         -8,
         44,
         -114,
         105,
         44,
         104,
         -73,
         42,
         -87,
         62,
         -73,
         -62,
         95,
         -52,
         66,
         68,
         -4,
         27,
         -91,
         -123,
         -104,
         88,
         96,
         -10,
         4,
         -123,
         -54,
         78,
         -123,
         1,
         107
      };
      _b_cdec7d[22] = new byte[]{
         51,
         39,
         -108,
         -84,
         5,
         -80,
         73,
         66,
         47,
         -101,
         13,
         -120,
         106,
         -121,
         -123,
         12,
         -95,
         120,
         68,
         -62,
         12,
         -53,
         -120,
         -43,
         42,
         124,
         -19,
         47,
         -110,
         -20,
         74,
         -69,
         20,
         54,
         -82,
         -115,
         123,
         -60,
         0,
         111,
         25,
         -29,
         98,
         -39,
         98,
         -114,
         -99,
         78,
         -34,
         111,
         77,
         -47,
         7,
         -62,
         -103,
         -105,
         109,
         105,
         -20,
         96,
         -35,
         -3,
         67,
         -87,
         9,
         69,
         -25,
         -115,
         56,
         -118,
         12,
         84,
         0,
         -69,
         107,
         -120,
         95,
         -86,
         -88,
         55,
         -69,
         72,
         12,
         -117,
         95,
         -117,
         -51,
         -124,
         97,
         57,
         -95,
         35,
         -102,
         -80,
         10,
         -6,
         69,
         69,
         -25,
         -42,
         126
      };
   }

   private static void _str_chunk_14() {
      _b_cdec7d[23] = new byte[]{
         -19,
         -82,
         -69,
         6,
         -63,
         54,
         113,
         -58,
         -49,
         57,
         20,
         89,
         -88,
         20,
         -67,
         -96,
         80,
         -23,
         122,
         106,
         -57,
         67,
         -11,
         70,
         -54,
         -38,
         -122,
         -47,
         10,
         119,
         121,
         6,
         -35,
         -115,
         -116,
         103,
         -88,
         83,
         110,
         -119,
         -125,
         60,
         21,
         104,
         -82,
         35,
         -67,
         -72,
         28,
         -79,
         52,
         50,
         -126,
         103,
         -99,
         80,
         -35,
         -53,
         -122,
         -62,
         20,
         121,
         112,
         43,
         -47,
         -102,
         -33,
         122,
         -75,
         76,
         113,
         -28,
         -19,
         28,
         90,
         111,
         -81,
         4,
         -4,
         -15,
         28,
         -77
      };
      _b_cdec7d[24] = new byte[]{
         44,
         -52,
         100,
         -31,
         26,
         91,
         -71,
         15,
         48,
         112,
         -3,
         -59,
         117,
         108,
         117,
         65,
         -66,
         -109,
         -76,
         -113,
         19,
         32,
         120,
         -104,
         53,
         -105,
         49,
         36,
         -52,
         10,
         -65,
         -28,
         13,
         -25,
         69,
         -41,
         104,
         39,
         -6,
         42,
         31,
         74,
         -19,
         -116,
         114,
         44,
         52,
         70,
         -123,
         -120,
         -16,
         -50,
         27,
         35,
         115,
         -109,
         13,
         -109,
         26,
         110,
         -123,
         20,
         -70,
         -10,
         28,
         -25,
         69,
         -115,
         104,
         89,
         -40,
         10,
         43,
         97,
         -31,
         -59,
         62,
         63,
         56,
         15,
         -34,
         -36,
         -4,
         -47,
         83,
         108,
         34,
         -33
      };
      _b_cdec7d[25] = new byte[]{
         122,
         102,
         33,
         71,
         71,
         -21,
         -29,
         -90,
         119,
         -54,
         -91,
         99,
         46,
         -51,
         47,
         -25,
         -27,
         50,
         -18,
         41,
         72,
         -127,
         34,
         62,
         110,
         54,
         107,
         -121,
         -111,
         -85,
         -8,
         67,
         87,
         65,
         77,
         85,
         91,
         -21,
         -111,
         -91,
         5,
         -26,
         -124,
         34,
         35,
         -2,
         39,
         -19,
         -102,
         108,
         -90,
         119,
         4,
         -84,
         9,
         20,
         41,
         58,
         80,
         -100,
         -34,
         -8,
         -84,
         14,
         30,
         98,
         35,
         70,
         51,
         -34,
         -81,
         -127,
         92,
         -32,
         -102,
         99,
         112,
         -127,
         113
      };
   }

   private static void _str_chunk_15() {
      _b_cdec7d[26] = new byte[]{
         -112,
         -26,
         -10,
         37,
         -90,
         113,
         43,
         -53,
         -116,
         90,
         111,
         1,
         -55,
         70,
         -25,
         -123,
         2,
         -71,
         38,
         75,
         -81,
         10,
         -22,
         92,
         -119,
         -67,
         -93,
         -27,
         118,
         32,
         48,
         33,
         -80,
         -54,
         -123,
         72,
         -105,
         73,
         106,
         -20,
         -99,
         103,
         68,
         13,
         -118,
         67,
         -30,
         -109,
         113,
         -6,
         62,
         70,
         -94,
         31,
         -22,
         64,
         -62,
         -8,
         -99,
         -21,
         118,
         59,
         42,
         39,
         -16,
         -120,
         -13,
         33,
         -72,
         112,
         78,
         -47,
         -30,
         38,
         31,
         13,
         -118,
         21,
         -86,
         -53,
         98,
         -10,
         110,
         21,
         -22
      };
      _b_cdec7d[27] = new byte[]{
         -66,
         81,
         -103,
         -97,
         -110,
         -55,
         83,
         95,
         -100,
         -58,
         54,
         -64,
         -11,
         -26,
         -109,
         55,
         10,
         1,
         105,
         -25,
         -123,
         -82,
         -125,
         -1,
         -4,
         34,
         -63,
         108,
         11,
         -105,
         80,
         -116,
         -110,
         94,
         -82,
         -69,
         -91,
         -84,
         78,
         28,
         -49,
         -117,
         120,
         -12,
         -15,
         -17,
         -110,
         38,
         79,
         78,
         22,
         -85,
         -35,
         -17,
         -109,
         -23,
         -67,
         5,
         -20,
         75,
         11,
         -38,
         28,
         -46,
         -57,
         33,
         -76,
         -80,
         -80,
         -23,
         0,
         72,
         -107,
         -61,
         120,
         -94,
         -72,
         -68,
         -46,
         117,
         24,
         26,
         66,
         -4,
         -107,
         -67,
         -106,
         -5,
         -78,
         81,
         -71,
         24,
         20,
         -53,
         28,
         -103,
         -101,
         94,
         -78,
         -72,
         -96,
         -84,
         78,
         28,
         -49,
         -121,
         15,
         -41,
         -35,
         -47,
         -69,
         117,
         31,
         31,
         87,
         -19,
         -108,
         -67,
         -41,
         -79,
         -4,
         78
      };
      _b_cdec7d[28] = new byte[]{
         -56,
         39,
         88,
         122,
         -11,
         -86,
         -102,
         -101,
         -59,
         -117,
         -36,
         94,
         -100,
         -116,
         86,
         -38,
         87,
         120,
         -106,
         6,
         -30,
         -61,
         76,
         20,
         -101,
         69,
         5,
         -100,
         30,
         -63,
         -43,
         111,
         -32,
         3,
         122,
         96,
         -56,
         -117,
         -102,
         -32,
         -73,
         -5
      };
      _b_cdec7d[29] = new byte[]{
         -107,
         55,
         31,
         -40,
         -88,
         -70,
         -35,
         57,
         -104,
         -101,
         -101,
         -4,
         -63,
         -100,
         17,
         120,
         10,
         114,
         -35,
         -71,
         -65,
         -49,
         89,
         -104,
         -82,
         71,
         88,
         62,
         49,
         -9,
         -34,
         -49,
         -65,
         45,
         58,
         -7,
         -36,
         -62,
         -35,
         64
      };
   }

   private static void _str_chunk_16() {
      _b_cdec7d[30] = new byte[]{
         -118,
         -106,
         -57,
         -66,
         -73,
         27,
         5,
         95,
         -121,
         58,
         67,
         -102,
         -34,
         61,
         -55,
         30,
         21,
         -62,
         8,
         -48,
         -72,
         113,
         -60,
         -57,
         -98,
         -58,
         -95,
         61,
         89,
         125,
         47,
         -102,
         -117,
         -13,
         -24,
         -105,
         -126,
         48,
         122,
         112,
         -79,
         85,
         51,
         -102,
         -126
      };
      _b_cdec7d[31] = new byte[]{
         -69,
         77,
         -1,
         28,
         -122,
         -64,
         61,
         -3,
         -74,
         -31,
         123,
         56,
         -17,
         -26,
         -15,
         -68,
         36,
         25,
         48,
         114,
         -119,
         -86,
         -4,
         101,
         -81,
         29,
         -75,
         -36,
         80,
         -128,
         38,
         24,
         -106,
         106,
         -109,
         14,
         -102,
         -64,
         79,
         -2,
         -60,
         -51,
         90,
         121,
         -30,
         -43,
         -7,
         -74,
         91,
         71,
         120,
         44
      };
      _b_cdec7d[32] = new byte[]{
         19,
         110,
         -90,
         -14,
         46,
         -29,
         100,
         19,
         30,
         -62,
         34,
         -42,
         71,
         -59,
         -88,
         82,
         -116,
         58,
         105,
         -100,
         33,
         -119,
         -91,
         -117,
         7,
         62,
         -20,
         55,
         -2,
         -93,
         98,
         -9,
         63,
         78,
         -104,
         -60,
         90,
         -15,
         12,
         16,
         30,
         -56,
         79,
         -107,
         72,
         -56,
         -89,
         99,
         -70,
         61,
         33,
         -64,
         109,
         -38
      };
      _b_cdec7d[33] = new byte[]{
         23,
         8,
         113,
         81,
         33,
         -97,
         -84,
         -65,
         11,
         -76,
         -24,
         117,
         78,
         -88,
         96,
         -15,
         -123,
         89,
         -84,
         51,
         38,
         -19,
         122,
         25,
         26,
         66,
         26,
         -122,
         -19,
         -128,
         -21,
         87,
         50,
         39,
         91,
         113,
         1,
         -30,
         -84,
         -96,
         4,
         -84,
         -14,
         16,
         126,
         -28,
         41,
         -96,
         -13
      };
      _b_cdec7d[34] = new byte[]{
         -54,
         1,
         29,
         51,
         -26,
         -103,
         -41,
         -13,
         -24,
         -106,
         -78,
         108,
         -113,
         -69,
         27,
         -107,
         119,
         70,
         -36,
         95,
         -32,
         -20,
         83,
         115,
         -19,
         117,
         32,
         -27,
         52,
         -46,
         -63,
         124,
         -96,
         125,
         45,
         19,
         -64,
         -69,
         -110,
         -28,
         -71,
         -56,
         -16,
         67,
         -98,
         -68,
         29,
         -117,
         126,
         80,
         -63,
         5,
         -70,
         -77,
         23,
         79,
         -58,
         68,
         95,
         -11,
         43,
         -118,
         -121,
         97,
         -56,
         25,
         28,
         32,
         -9,
         -4,
         -108,
         -4,
         -27,
         -103,
         -125,
         90,
         -120,
         -18,
         69,
         -39,
         90,
         109,
         -10,
         24,
         -20,
         -5,
         11,
         29,
         -105
      };
   }

   private static void _str_chunk_17() {
      _b_cdec7d[35] = new byte[]{
         -126,
         -29,
         -43,
         -111,
         -82,
         123,
         31,
         81,
         -96,
         116,
         122,
         -50,
         -63,
         67,
         -64,
         58,
         61,
         -91,
         9,
         -70,
         -98,
         56,
         -17,
         -94,
         -111,
         -88,
         -83,
         79,
         42,
         106,
         92,
         -105,
         -74,
         -63,
         -10,
         -75,
         -114,
         3,
         0,
         30,
         -68,
         103,
         123,
         -10,
         -42,
         84,
         -63,
         40,
         110,
         -2,
         86,
         -2,
         -94,
         19,
         -34,
         -65,
         -33,
         -29,
         -97,
         126,
         82,
         7,
         53,
         -61,
         -89,
         -33,
         -16,
         -87,
         -97,
         76,
         2,
         13,
         -20,
         84,
         90,
         -43,
         -124,
         70,
         -39,
         102,
         108,
         -31,
         59,
         -44,
         -119,
         93,
         -46,
         -26,
         -104,
         -2,
         -9
      };
      _b_cdec7d[36] = new byte[]{
         -85,
         -81,
         -124,
         11,
         -106,
         51,
         70,
         -35,
         -120,
         41,
         52,
         35,
         -85,
         28,
         -118,
         -73,
         27,
         -3,
         87,
         40,
         -62,
         84,
         -112,
         115,
         -88,
         -24,
         -12,
         -37,
         75,
         32,
         9,
         25,
         -105,
         -124,
         -83,
         110,
         -109,
         53,
         41,
         -31,
         -61,
         47,
         33,
         110,
         -27,
         55,
         -114,
         -73,
         14,
         -7,
         77,
         96,
         -111,
         4,
         -75,
         84,
         -118,
         -56,
         -44,
         -120,
         72,
         96,
         72,
         4,
         -99,
         -104,
         -24,
         115,
         -11,
         88,
         70,
         -19,
         -83,
         8,
         109,
         120,
         -32,
         72,
         -42,
         -27,
         67,
         -72,
         108,
         86,
         -90,
         97,
         -80,
         60,
         -115,
         -61,
         -79,
         -63,
         92,
         116
      };
      _b_cdec7d[37] = new byte[]{
         -77,
         101,
         83,
         -22,
         -123,
         -14,
         -114,
         4,
         -81,
         -39,
         -54,
         -50,
         -22,
         -59,
         66,
         74,
         33,
         63,
         -98,
         -117,
         -65,
         -120,
         79,
         -119,
         -84,
         123,
         113,
         34,
         22,
         -19,
         -105,
         -75,
         -38,
         125,
         65,
         -29,
         -126,
         -29,
         -3,
         109,
         -55,
         -78,
         -87,
         -50,
         -74,
         -128
      };
      _b_cdec7d[38] = new byte[]{
         55,
         108,
         115,
         72,
         10,
         -16,
         -79,
         -116,
         19,
         -18,
         -44,
         19,
         126,
         -49,
         48,
         -90,
         -120,
         50,
         -80,
         35,
         27,
         -119,
         57,
         127,
         49,
         54,
         9,
         -104,
         -48,
         -112,
         -77,
         75,
         8,
         93,
         19,
         45,
         43,
         -53,
         -2,
         -100,
         11,
         -48,
         -49,
         34,
         99,
         -62,
         112,
         -90,
         -90,
         9,
         -101,
         10,
         94,
         -124,
         121,
         62,
         61,
         6,
         0,
         -98,
         -54
      };
   }

   private static void _str_chunk_18() {
      _b_cdec7d[39] = new byte[]{
         54,
         -6,
         59,
         46,
         11,
         102,
         -7,
         -22,
         18,
         120,
         -100,
         117,
         127,
         89,
         120,
         -64,
         -107,
         -66,
         -80,
         1,
         18,
         2,
         58,
         25,
         20,
         -99,
         97,
         -64,
         -123,
         58,
         -6,
         57,
         11,
         -32,
         31,
         2,
         59,
         70,
         -74,
         -5,
         7,
         57,
         -67,
         120,
         82,
         120,
         6,
         -64,
         -93,
         -108,
         -68,
         85,
         12,
         81,
         28,
         106,
         17
      };
      _b_cdec7d[40] = new byte[]{
         118,
         84,
         -30,
         -116,
         75,
         -56,
         32,
         72,
         82,
         -42,
         69,
         -41,
         63,
         -9,
         -95,
         98,
         -46,
         15,
         42,
         -9,
         96,
         -74,
         -32,
         -29,
         62,
         65,
         -110,
         87,
         -107,
         -98,
         61,
         -97,
         86,
         49,
         -24,
         -101,
         71,
         -47,
         32,
         72,
         82,
         -42,
         69,
         -41,
         36,
         -10,
         -29,
         54,
         -46
      };
      _b_cdec7d[41] = new byte[]{
         -81,
         114,
         -87,
         98,
         -110,
         -18,
         107,
         -90,
         -117,
         -16,
         14,
         57,
         -26,
         -47,
         -22,
         -116,
         17,
         33,
         118,
         65,
         -58,
         -120,
         -92,
         16,
         -78,
         107,
         -100,
         -75,
         93,
         -93,
         99,
         113,
         -120,
         27,
         -59,
         87,
         -93,
         -43,
         44,
         -73,
         -126,
         -30,
         19,
         74,
         -81,
         -47,
         -87,
         -62,
         29,
         26,
         111,
         25,
         -58,
         -65,
         -99,
         58,
         -122,
         103,
         -33,
         -83,
         93,
         -65,
         91,
         119,
         -108,
         86,
         -119,
         75,
         -76,
         -44,
         44,
         -96,
         -108
      };
      _b_cdec7d[42] = new byte[]{
         -86,
         -27,
         81,
         -63,
         -105,
         121,
         -109,
         5,
         -114,
         103,
         -10,
         -102,
         -29,
         70,
         18,
         47,
         20,
         -74,
         -114,
         -30,
         -61,
         10,
         88,
         -72,
         -85,
         -113,
         37,
         22,
         21,
         102,
         -116,
         -37,
         -104,
         -39,
         120,
         -10,
         -12,
         107,
         -31,
         41,
         -81,
         38,
         -5,
         -87,
         -21,
         76,
         97,
         108,
         21,
         -77,
         -102,
         -94,
         -122,
         0,
         80,
         -77,
         -111,
         -74,
         45,
         12,
         80,
         53,
         -108,
         -46,
         -117,
         -45
      };
   }

   private static void _str_chunk_19() {
      _b_cdec7d[43] = new byte[]{
         -36,
         87,
         24,
         -89,
         -31,
         -53,
         -38,
         99,
         -8,
         -43,
         -65,
         -4,
         -107,
         -12,
         91,
         73,
         98,
         4,
         -57,
         -124,
         -75,
         -84,
         18,
         -47,
         -63,
         7,
         127,
         40,
         111,
         -107,
         -40,
         -66,
         -6,
         124,
         32,
         -62,
         -28,
         -51,
         -75,
         77,
         -76,
         -41,
         -67,
         -62,
         -110,
         -49,
         20,
         1,
         106,
         12,
         -45,
         -51,
         -5,
         -69,
         27,
         -17,
         -37,
         13,
         99,
         112,
         61,
         -99,
         -41
      };
      _b_cdec7d[44] = new byte[]{
         79,
         -86,
         -64,
         5,
         114,
         54,
         2,
         -46,
         107,
         40,
         112,
         100,
         29,
         65,
         -113,
         -69,
         -12,
         -4,
         30,
         85,
         117,
         68,
         -59,
         62,
         11,
         -12,
         -68,
         -54,
         -80,
         122,
         65,
         83,
         120,
         -118,
         -19,
         52,
         89,
         17,
         14,
         -126,
         110,
         39,
         127,
         100,
         28,
         25,
         -54,
         -81,
         -76,
         -67,
         16,
         99,
         114,
         73,
         -62,
         96,
         74,
         -24,
         -69,
         -118,
         -4,
         125,
         29,
         44,
         115,
         -119,
         -22,
         96,
         119,
         48,
         109,
         -17,
         39,
         42,
         101,
         96,
         1,
         50,
         -62,
         -82,
         -11,
         -1,
         2,
         120,
         89,
         82,
         -46,
         115,
         95,
         -20
      };
      _b_cdec7d[45] = new byte[]{-67, -53, -84, -37, -45, 83, 9, 53, -23, 54, 36, -101, -108, 88};
      _b_cdec7d[46] = new byte[]{23, 36, -122, 117, 34, -83, 124, -105, 12, -105, 18, 58, 120, -82, -91, -18, -35, 81, 120, 63, 15, -2, -86, 43};
      _b_cdec7d[47] = new byte[]{-53, 59, 88, 8, -91, -92, -32, -24, -115};
      _b_cdec7d[48] = new byte[]{46, 84, 5, -66, 76, -44, -88};
      _b_cdec7d[49] = new byte[]{-35, 98, -6, 88, -28};
      _b_cdec7d[50] = new byte[]{78, -102, -91, -1, 99, 22};
   }

   private void _native_api_124() {
      switch ((1120 * 1121 & 1) != 0 ? -660324908 : -281435478) {
         case -660324908:
            throw null;
         case -281435478:
            String[] var10000 = new String[(192821589 ^ -192821579) + ((192821589 & -192821579) << 1)];
            var10000[(89306817 ^ -89306817) + ((89306817 & -89306817) << 1)] = _str_280775(0, 1913128462);
            var10000[(196516239 ^ -196516238) + ((196516239 & -196516238) << 1)] = _str_280775(1, -332343785);
            var10000[-131008321 + 131008323] = _str_280775(2, 1315539661);
            var10000[-1640952589 ^ -1640952592] = _str_280775(3, -1465770626);
            var10000[-16759318 + 16759322] = _str_280775(4, 182084616);
            var10000[(54088219 ^ -54088214) + ((54088219 & -54088214) << 1)] = _str_280775(5, 1695761162);
            var10000[(106311654 ^ -106311648) + ((106311654 & -106311648) << 1)] = _str_280775(6, -951349619);
            var10000[(231055651 ^ -231055644) + ((231055651 & -231055644) << 1)] = _str_280775(7, 562310625);
            var10000[(243014770 ^ -243014762) + ((243014770 & -243014762) << 1)] = _str_280775(8, -2084793694);
            var10000[(172302030 ^ -172302021) + ((172302030 & -172302021) << 1)] = _str_280775(9, -34215940);
            String[] var1 = var10000;
            _jvm_bridge_224(this.jdbi, _jvm_bridge_223(var1));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_125() {
      switch ((5831 * 5832 & 1) != 0 ? 296513106 : 486331979) {
         case 296513106:
            throw null;
         case 486331979:
            _jvm_bridge_226(this.jdbi, _jvm_bridge_225(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_126(String var1, Object[] var2) {
      switch ((3315 * 3316 & 1) != 0 ? -1179962605 : -603678904) {
         case -1179962605:
            throw null;
         case -603678904:
            this.io.execute(_jvm_bridge_227(this, var1, var2));
            return;
         default:
            throw null;
      }
   }

   private String _native_api_127(String var1) {
      switch ((92 * 93 & 1) != 0 ? 560870695 : -1167573875) {
         case -1167573875:
            return (String)_jvm_bridge_229(this.jdbi, _jvm_bridge_228(var1));
         case 560870695:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_128(String var1, String var2) {
      switch ((2383 * 2384 & 1) != 0 ? -1883143886 : 1631658171) {
         case -1883143886:
            throw null;
         case 1631658171:
            _jvm_bridge_231(this.jdbi, _jvm_bridge_230(var1, var2));
            return;
         default:
            throw null;
      }
   }

   private Jdbi _native_api_129() {
      switch ((7595 * 7596 & 1) != 0 ? -1676808896 : 396982789) {
         case -1676808896:
            throw null;
         case 396982789:
            return this.jdbi;
         default:
            throw null;
      }
   }

   private void _native_api_130() {
      if ((4363 * 4364 & 1) != 0) {
         throw null;
      } else {
         if (Fun.I != null && Fun.I.store == this && Fun.I.quests != null) {
            _jvm_bridge_232(Fun.I.quests);
         }

         this.io.shutdown();

         try {
            this.io.awaitTermination(-7871296304050617584L ^ -7871296304050617579L, TimeUnit.SECONDS);
         } catch (InterruptedException var2) {
         }
      }
   }

   private void _native_api_131(String var1) {
      switch ((1974 * 1975 & 1) != 0 ? 2120864965 : 1489258277) {
         case 1489258277:
            switch (!this.hidden.containsKey(var1) ? -848560159 : 780577389) {
               case -848560159:
                  this.hidden.put(var1, Boolean.valueOf(((1740421649 ^ 1740421649) != 0)));
                  double[] var10002 = new double[(118737566 ^ -118737564) + ((118737566 & -118737564) << 1)];
                  var10002[-2392114 + 2392114] = 0.0;
                  var10002[(14375270 ^ -14375269) + ((14375270 & -14375269) << 1)] = 0.0;
                  this.boost.put(var1, var10002);
                  String var10001 = _str_280775(10, 1546504998);
                  Object[] var2 = new Object[-173168360 + 173168361];
                  var2[-2092721327 ^ -2092721327] = var1;
                  _jvm_bridge_233(this, var10001, var2);
               case 780577389:
                  return;
               default:
                  throw null;
            }
         case 2120864965:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_132(String var1) {
      switch ((7042 * 7043 & 1) != 0 ? -920145024 : 1828493517) {
         case -920145024:
            throw null;
         case 1828493517:
            return this.hidden.getOrDefault(var1, Boolean.valueOf(((-193565399 + 193565399) != 0)));
         default:
            throw null;
      }
   }

   private void _native_api_133(String var1, boolean var2) {
      switch ((7761 * 7762 & 1) != 0 ? 274815569 : -2111924646) {
         case -2111924646:
            _jvm_bridge_234(this, var1);
            this.hidden.put(var1, var2);

            String var10001 = new String(
               new char[]{
                  (char)('짞' ^ '즋'),
                  (char)(11120 ^ 11040),
                  (char)(5734 ^ 5666),
                  (char)(6935 ^ 6998),
                  (char)(29548 ^ 29496),
                  (char)(16999 ^ 16930),
                  (char)(20279 ^ 20247),
                  (char)(21060 ^ 21031),
                  (char)('쾫' ^ '쿇'),
                  (char)('띶' ^ '뜗'),
                  (char)('ꩶ' ^ 'ꨘ'),
                  (char)(13555 ^ 13484),
                  (char)(29871 ^ 29897),
                  (char)(11952 ^ 11973),
                  (char)(6351 ^ 6305),
                  (char)('뗝' ^ '뗽'),
                  (char)(6274 ^ 6353),
                  (char)(25137 ^ 25204),
                  (char)('輒' ^ '轆'),
                  (char)(19460 ^ 19492),
                  (char)('뱉' ^ '밡'),
                  (char)(5406 ^ 5495),
                  (char)(18022 ^ 17922),
                  (char)(24417 ^ 24325),
                  (char)('꺶' ^ '껓'),
                  (char)(29175 ^ 29081),
                  (char)(23085 ^ 23053),
                  (char)('잉' ^ '잴'),
                  (char)(14198 ^ 14166),
                  (char)(22048 ^ 22047),
                  (char)(5877 ^ 5845),
                  (char)(13096 ^ 13183),
                  (char)('\ua4cf' ^ 'ꒇ'),
                  (char)(5547 ^ 5614),
                  (char)('镰' ^ '锢'),
                  (char)('ꇁ' ^ 'ꆄ'),
                  (char)('\ue8c9' ^ '\ue8e9'),
                  (char)('몫' ^ '뫈'),
                  (char)(9376 ^ 9420),
                  (char)('넞' ^ '녿'),
                  (char)('菍' ^ '莣'),
                  (char)('ꄱ' ^ 'ꅮ'),
                  (char)(7938 ^ 8043),
                  (char)('蒾' ^ '蓚'),
                  (char)(20754 ^ 20786),
                  (char)('쑗' ^ '쑪'),
                  (char)('즂' ^ '즢'),
                  (char)('\udd0a' ^ '\udd35')
               }
            );
            Object[] var10002 = new Object[615205719 ^ 615205717];
            var10002[-596444431 ^ -596444431] = switch (var2 ? -1998609441 : -2036676755) {
               case -2036676755 -> 891980588 ^ 891980588;
               case -1998609441 -> {
                  yield -136437673 + 136437674;
                  switch (388984871) {
                     case 388984871:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            var10002[41317542 ^ 41317543] = var1;
            _jvm_bridge_235(this, var10001, var10002);
            return;
         case 274815569:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_134(String var1) {
      switch ((1806 * 1807 & 1) != 0 ? 1269365326 : 247485970) {
         case 247485970:
            double[] var2 = this.boost.get(var1);
            switch (var2 != null ? 24116385 : 981452961) {
               case 24116385:
                  switch (!(var2[(220150484 ^ -220150484) + ((220150484 & -220150484) << 1)] <= 0.0) ? 21812432 : -1967706239) {
                     case -1967706239:
                        break;
                     case 21812432:
                        switch ((long)var2[-219175165 + 219175166] < System.currentTimeMillis() ? 1022567411 : -513584454) {
                           case -513584454:
                              return var2[1731065057 ^ 1731065057];
                           case 1022567411:
                              return 1.0;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 981452961:
                  return 1.0;
               default:
                  throw null;
            }
         case 1269365326:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_135(String var1) {
      switch ((9312 * 9313 & 1) != 0 ? -1423553610 : 2025394136) {
         case -1423553610:
            throw null;
         case 2025394136:
            double[] var2 = this.boost.get(var1);

            return switch (var2 == null ? -751745773 : 838824041) {
               case -751745773 -> {
                  yield 0L;
                  switch (-420487503) {
                     case -420487503:
                     default:
                        throw null;
                  }
               }
               case 838824041 -> (long)var2[-1872356950 ^ -1872356949];
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_136(String var1, double var2, long var4) {
      switch ((4345 * 4346 & 1) != 0 ? -111781703 : -485313036) {
         case -485313036:
            _jvm_bridge_236(this, var1);
            double[] var10002 = new double[-15759259 + 15759261];
            var10002[-1834127591 ^ -1834127591] = var2;
            var10002[(56275078 ^ -56275077) + ((56275078 & -56275077) << 1)] = (double)var4;
            this.boost.put(var1, var10002);
            String var10001 = _str_280775(11, -1100613704);
            Object[] var6 = new Object[-166157344 + 166157347];
            var6[(111059135 ^ -111059135) + ((111059135 & -111059135) << 1)] = var2;
            var6[-59767682 + 59767683] = var4;
            var6[-1643204844 ^ -1643204842] = var1;
            _jvm_bridge_237(this, var10001, var6);
            return;
         case -111781703:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_137(String var1, String var2) {
      switch ((5236 * 5237 & 1) != 0 ? -804404524 : 1877200874) {
         case -804404524:
            throw null;
         case 1877200874:
            long var3 = System.currentTimeMillis();
            List var5 = this.history.computeIfAbsent(var1, _jvm_bridge_238());
            var5.add(new FunStore.HistoryEntry(var3, var2));
            String var10001 = _str_280775(12, 413058365);
            Object[] var10002 = new Object[-216910611 + 216910614];
            var10002[-1378684191 ^ -1378684191] = var1;
            var10002[(215390411 ^ -215390410) + ((215390411 & -215390410) << 1)] = var3;
            var10002[(234188147 ^ -234188145) + ((234188147 & -234188145) << 1)] = var2;
            _jvm_bridge_239(this, var10001, var10002);
            return;
         default:
            throw null;
      }
   }

   private List<FunStore.HistoryEntry> _native_api_138(String var1) {
      switch ((455 * 456 & 1) != 0 ? -428094026 : 1522041574) {
         case -428094026:
            throw null;
         case 1522041574:
            ArrayList var2 = new ArrayList<>(this.history.getOrDefault(var1, List.of()));
            Collections.reverse(var2);
            return var2;
         default:
            throw null;
      }
   }

   private Map<Integer, Long> _native_api_139(String var1) {
      switch ((103 * 104 & 1) != 0 ? 102417960 : 1363296249) {
         case 102417960:
            throw null;
         case 1363296249:
            TreeMap var2 = this.rents.get(var1);
            switch (var2 == null ? 1282134960 : -400226501) {
               case -400226501:
                  long var3 = System.currentTimeMillis();
                  Iterator var5 = var2.entrySet().iterator();

                  while (true) {
                     switch (var5.hasNext() ? 598327831 : 1605791074) {
                        case 598327831:
                           Entry var6 = (Entry)var5.next();
                           switch (var6.getValue() >= var3 ? 309654878 : 1157319182) {
                              case 309654878:
                                 switch (-1687763027) {
                                    case -1687763027:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1157319182:
                                 String var10001 = _str_280775(13, 2060908806);
                                 Object[] var10002 = new Object[(76112871 ^ -76112869) + ((76112871 & -76112869) << 1)];
                                 var10002[-44055199 + 44055199] = var1;
                                 var10002[(217173169 ^ -217173168) + ((217173169 & -217173168) << 1)] = var6.getKey();
                                 _jvm_bridge_240(this, var10001, var10002);
                                 var5.remove();
                                 switch (1806746767) {
                                    case 1806746767:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1605791074:
                           return new TreeMap<>(var2);
                        default:
                           throw null;
                     }
                  }
               case 1282134960:
                  return Map.of();
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_140(String var1, long var2) {
      switch ((9519 * 9520 & 1) != 0 ? -1761038626 : 1353553095) {
         case -1761038626:
            throw null;
         case 1353553095:
            TreeMap var4 = this.rents.computeIfAbsent(var1, _jvm_bridge_241());
            int var5 = (212946524 ^ -212946524) + ((212946524 & -212946524) << 1);

            while (true) {
               switch (var4.containsKey(var5) ? -1686680464 : 137372550) {
                  case -1686680464:
                     var5++;
                     switch (-260866678) {
                        case -260866678:
                           continue;
                        default:
                           throw null;
                     }
                  case 137372550:
                     var4.put(var5, var2);
                     String var10001 = _str_280775(14, -720399960);
                     Object[] var10002 = new Object[-138832559 + 138832562];
                     var10002[-584261086 ^ -584261086] = var1;
                     var10002[-48419805 + 48419806] = var5;
                     var10002[-291541284 ^ -291541282] = var2;
                     _jvm_bridge_242(this, var10001, var10002);
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private List<FunStore.Quest> _native_api_141(String var1, String var2) {
      switch ((6211 * 6212 & 1) != 0 ? -557789827 : -487108117) {
         case -557789827:
            throw null;
         case -487108117:
            String var3 = var1.toLowerCase();
            switch (!var2.equals(this.errandWeek.get(var3)) ? 533489813 : -1411252995) {
               case 533489813:
                  this.errandWeek.put(var3, var2);
                  this.errands.remove(var3);
                  List var4 = (List)_jvm_bridge_244(this.jdbi, _jvm_bridge_243(var3, var2));
                  switch (!var4.isEmpty() ? 692515587 : -2021684336) {
                     case -2021684336:
                        break;
                     case 692515587:
                        this.errands.put(var3, new ArrayList<>(var4));
                        break;
                     default:
                        throw null;
                  }
               case -1411252995:
                  return this.errands.get(var3);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_142(String var1, String var2, List<FunStore.Quest> var3) {
      switch ((2478 * 2479 & 1) != 0 ? -1959331890 : -13206377) {
         case -1959331890:
            throw null;
         case -13206377:
            String var4 = var1.toLowerCase();
            this.errandWeek.put(var4, var2);
            this.errands.put(var4, var3);
            int var5 = -233239118 + 233239118;

            while (true) {
               switch (var5 < var3.size() ? -1373786735 : 1121348384) {
                  case -1373786735:
                     FunStore.Quest var6 = (FunStore.Quest)var3.get(var5);
                     Object[] var10002;
                     var10002[-53749645 ^ -53749645] = var4;
                     var10002[-1244344 + 1244345] = var2;
                     var10002[-1522152799 ^ -1522152797] = var5;
                     var10002[-223487899 + 223487902] = var6.key;
                     var10002[-1969815280 ^ -1969815276] = var6.target;
                     var10002[-7998887 + 7998892] = var6.progress;

                     String var10001 = _str_280775(15, 927455600);
                     var10002 = new Object[1189144114 ^ 1189144117];
                     int var10004 = -1448450695 ^ -1448450689;
                     int var10005 = switch (var6.done ? 1859681880 : 103228251) {
                        case 103228251 -> -1757703600 ^ -1757703600;
                        case 1859681880 -> {
                           yield -3148404 + 3148405;
                           switch (-736534056) {
                              case -736534056:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     var10002[var10004] = var10005;
                     _jvm_bridge_245(this, var10001, var10002);
                     var5++;
                     switch (166657374) {
                        case 166657374:
                           continue;
                        default:
                           throw null;
                     }
                  case 1121348384:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_143(String var1, String var2, int var3, FunStore.Quest var4) {
      switch ((4092 * 4093 & 1) != 0 ? 1738756570 : -1554490954) {
         case -1554490954:
            <unknown> var10002;
            ((Object[])var10002_1)[-53679466 ^ -53679466] = (<unknown>)var4.progress;

            String var10001 = _str_280775(16, -1854855270);
            Object[] var5 = new Object[-1358204543 ^ -1358204540];
            var5[(204643427 ^ -204643426) + ((204643427 & -204643426) << 1)] = switch (var4.done ? -232904372 : -2056752930) {
               case -2056752930 -> (1012082 ^ -1012082) + ((1012082 & -1012082) << 1);
               case -232904372 -> {
                  yield -128462618 + 128462619;
                  switch (1157496553) {
                     case 1157496553:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            var5[-173906339 + 173906341] = var1.toLowerCase();
            var5[(217252223 ^ -217252220) + ((217252223 & -217252220) << 1)] = var2;
            var5[3859007 ^ 3859003] = var3;
            _jvm_bridge_246(this, var10001, var5);
            return;
         case 1738756570:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_144(String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, FunStore.Quest var10) {
      switch ((9066 * 9067 & 1) != 0 ? -504060526 : 624139775) {
         case -504060526:
            throw null;
         case 624139775:
            String var11 = var1.toLowerCase();
            String var12 = var10.key;
            long var13 = var10.target;
            long var15 = var10.progress;

            int var17 = switch (var10.done ? -480222022 : 197159574) {
               case -480222022 -> {
                  yield (57603760 ^ -57603759) + ((57603760 & -57603759) << 1);
                  switch (835788714) {
                     case 835788714:
                     default:
                        throw null;
                  }
               }
               case 197159574 -> (83823352 ^ -83823352) + ((83823352 & -83823352) << 1);
               default -> throw null;
            };
            this.io.execute(_jvm_bridge_247(this, var11, var2, var3, var4, var5, var7, var9, var12, var13, var15, var17, var10));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_145(String var1, int var2, String var3, long var4, long var6, long var8, FunStore.Challenge var10) {
      switch ((7049 * 7050 & 1) != 0 ? 624371061 : 1798258811) {
         case 624371061:
            throw null;
         case 1798258811:
            String var11 = var10.key;
            long var12 = var10.target;
            long var14 = var10.progress;
            long var16 = var10.doneAt;
            this.io.execute(_jvm_bridge_248(this, var1, var2, var3, var4, var6, var8, var11, var12, var14, var16, var10));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_146(Handle var1, String var2, String var3, String var4, int var5, String var6, long var7, long var9, long var11) {
      switch ((384 * 385 & 1) != 0 ? 1834688633 : 1561207582) {
         case 1561207582:
            _jvm_bridge_256(
               (Update)_jvm_bridge_255(
                  (Update)_jvm_bridge_254(
                     (Update)_jvm_bridge_253(
                        (Update)_jvm_bridge_252(
                           (Update)_jvm_bridge_251(
                              (Update)_jvm_bridge_250(_jvm_bridge_249(var1, _str_280775(17, -207010638)), -220721779 + 220721779, var2),
                              -72670862 + 72670863,
                              var3
                           ),
                           -7684807 + 7684809,
                           var4
                        ),
                        (38513024 ^ -38513021) + ((38513024 & -38513021) << 1),
                        var5
                     ),
                     1836289005 ^ 1836289001,
                     var6
                  ),
                  1440706906 ^ 1440706911,
                  var7
               )
            );
            _jvm_bridge_267(
               (Update)_jvm_bridge_266(
                  (Update)_jvm_bridge_265(
                     (Update)_jvm_bridge_264(
                        (Update)_jvm_bridge_263(
                           (Update)_jvm_bridge_262(
                              (Update)_jvm_bridge_261(
                                 (Update)_jvm_bridge_260(
                                    (Update)_jvm_bridge_259(
                                       (Update)_jvm_bridge_258(_jvm_bridge_257(var1, _str_280775(18, 1843494547)), -68764944 + 68764944, var2),
                                       (226379306 ^ -226379305) + ((226379306 & -226379305) << 1),
                                       var3
                                    ),
                                    -198592130 + 198592132,
                                    var4
                                 ),
                                 -156296326 + 156296329,
                                 var5
                              ),
                              (181111375 ^ -181111371) + ((181111375 & -181111371) << 1),
                              var6
                           ),
                           -203957184 + 203957189,
                           var7
                        ),
                        1725616590 ^ 1725616584,
                        var9
                     ),
                     -178161844 + 178161851,
                     var11
                  ),
                  -158646029 + 158646037,
                  System.currentTimeMillis()
               )
            );
            return;
         case 1834688633:
            throw null;
         default:
            throw null;
      }
   }

   private FunStore.Challenge[] _native_api_147(String var1) {
      switch ((2436 * 2437 & 1) != 0 ? 1854121423 : -712939236) {
         case -712939236:
            return this.challenges.get(var1);
         case 1854121423:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_148(String var1, int var2, FunStore.Challenge var3) {
      switch ((9804 * 9805 & 1) != 0 ? 890853442 : -39162664) {
         case -39162664:
            FunStore.Challenge[] var4 = this.challenges.computeIfAbsent(var1, _jvm_bridge_268());
            var4[var2] = var3;
            String var10001 = _str_280775(19, -870726679);
            Object[] var10002 = new Object[-182850010 + 182850012];
            var10002[835039423 ^ 835039423] = var1;
            var10002[961603434 ^ 961603435] = var2;
            _jvm_bridge_269(this, var10001, var10002);
            var10001 = _str_280775(20, 777190483);
            var10002 = new Object[55029098 ^ 55029096];
            var10002[-213839681 + 213839681] = var1;
            var10002[(59666392 ^ -59666391) + ((59666392 & -59666391) << 1)] = var2;
            _jvm_bridge_270(this, var10001, var10002);
            var10001 = _str_280775(21, -2004076447);
            var10002 = new Object[-41932341 + 41932343];
            var10002[-56557227 + 56557227] = var1;
            var10002[(105907939 ^ -105907938) + ((105907939 & -105907938) << 1)] = var2;
            _jvm_bridge_271(this, var10001, var10002);
            var10001 = _str_280775(22, -356252358);
            var10002 = new Object[-1187213920 ^ -1187213914];
            var10002[(25759701 ^ -25759701) + ((25759701 & -25759701) << 1)] = var1;
            var10002[(186488164 ^ -186488163) + ((186488164 & -186488163) << 1)] = var2;
            var10002[-272650615 ^ -272650613] = var3.key;
            var10002[285767438 ^ 285767437] = var3.target;
            var10002[-65816849 + 65816853] = var3.progress;
            var10002[(247449904 ^ -247449899) + ((247449904 & -247449899) << 1)] = var3.doneAt;
            _jvm_bridge_272(this, var10001, var10002);
            return;
         case 890853442:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_149(String var1, int var2, FunStore.Challenge var3, String var4) {
      switch ((2125 * 2126 & 1) != 0 ? 419828270 : 333463998) {
         case 333463998:
            String var10001 = _str_280775(23, 1157403384);
            Object[] var10002 = new Object[-1770650416 ^ -1770650412];
            var10002[-1675669409 ^ -1675669409] = var3.progress;
            var10002[-242445013 + 242445014] = var3.doneAt;
            var10002[(53662534 ^ -53662532) + ((53662534 & -53662532) << 1)] = var1;
            var10002[(1838884 ^ -1838881) + ((1838884 & -1838881) << 1)] = var2;
            _jvm_bridge_273(this, var10001, var10002);
            switch (var3.doneAt > 0L ? -2068677037 : -1089810484) {
               case -2068677037:
                  switch (var3.completedBy != null ? 1732194298 : -106182126) {
                     case -106182126:
                        break;
                     case 1732194298:
                        var10001 = _str_280775(21, -2004076447);
                        var10002 = new Object[-264512101 + 264512103];
                        var10002[-216741839 + 216741839] = var1;
                        var10002[-102394290 + 102394291] = var2;
                        _jvm_bridge_274(this, var10001, var10002);
                        var10001 = _str_280775(24, -1489703387);
                        var10002 = new Object[(139695768 ^ -139695764) + ((139695768 & -139695764) << 1)];
                        var10002[(230492409 ^ -230492409) + ((230492409 & -230492409) << 1)] = var1;
                        var10002[-229386394 + 229386395] = var2;
                        var10002[-550421135 ^ -550421133] = var3.doneAt;
                        var10002[-1723333014 ^ -1723333015] = var3.completedBy;
                        _jvm_bridge_275(this, var10001, var10002);
                        break;
                     default:
                        throw null;
                  }
               case -1089810484:
                  switch (var4 != null ? -608842123 : 1429706314) {
                     case -608842123:
                        long var5 = var3.contrib.getOrDefault(var4, 0L);
                        var10001 = _str_280775(25, 24006526);
                        var10002 = new Object[(163361057 ^ -163361054) + ((163361057 & -163361054) << 1)];
                        var10002[1997493749 ^ 1997493749] = var1;
                        var10002[-101556190 + 101556191] = var2;
                        var10002[(185414881 ^ -185414879) + ((185414881 & -185414879) << 1)] = var4;
                        _jvm_bridge_276(this, var10001, var10002);
                        var10001 = _str_280775(26, 1671873689);
                        var10002 = new Object[619131476 ^ 619131472];
                        var10002[-133536246 + 133536246] = var1;
                        var10002[-124106559 + 124106560] = var2;
                        var10002[-126885100 + 126885102] = var4;
                        var10002[1209175274 ^ 1209175273] = var5;
                        _jvm_bridge_277(this, var10001, var10002);
                     case 1429706314:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 419828270:
            throw null;
         default:
            throw null;
      }
   }

   private FunStore.Stats _native_api_150(String var1) {
      switch ((7131 * 7132 & 1) != 0 ? -1299597680 : 2113814701) {
         case -1299597680:
            throw null;
         case 2113814701:
            return this.stats.computeIfAbsent(var1.toLowerCase(), _jvm_bridge_278(this));
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_151(String var1) {
      switch ((6999 * 7000 & 1) != 0 ? 1624091169 : -1952290417) {
         case -1952290417:
            FunStore.Stats var2 = _jvm_bridge_279(this, var1);
            <unknown> var10002;
            ((Object[])var10002_1)[-1204926912 ^ -1204926912] = (<unknown>)var2.playSec;
            ((Object[])var10002_1)[-57195233 + 57195234] = (<unknown>)var2.kills;
            ((Object[])var10002_1)[2088348359 ^ 2088348357] = (<unknown>)var2.deaths;
            ((Object[])var10002_1)[575244681 ^ 575244682] = (<unknown>)var2.invested;
            ((Object[])var10002_1)[(70668363 ^ -70668359) + ((70668363 & -70668359) << 1)] = (<unknown>)var2.withdrawn;

            String var10001 = _str_280775(27, -572625493);
            Object[] var3 = new Object[-11153658 + 11153665];
            var3[677667566 ^ 677667563] = switch (var2.tpOff ? -2146204503 : -1301799631) {
               case -2146204503 -> {
                  yield -263824129 + 263824130;
                  switch (1481061407) {
                     case 1481061407:
                     default:
                        throw null;
                  }
               }
               case -1301799631 -> -226816655 + 226816655;
               default -> throw null;
            };
            var3[-72579346 + 72579352] = var1.toLowerCase();
            _jvm_bridge_280(this, var10001, var3);
            return;
         case 1624091169:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_152(String var1) {
      switch ((6136 * 6137 & 1) != 0 ? -1770015211 : 1134162777) {
         case -1770015211:
            throw null;
         case 1134162777:
            FunStore.Stats var2 = _jvm_bridge_281(this, var1);
            boolean var3 = var2.tpOff;
            var2.playSec = 0L;
            var2.kills = (50037393 ^ -50037393) + ((50037393 & -50037393) << 1);
            var2.deaths = -1368814036 ^ -1368814036;
            var2.invested = 0L;
            var2.withdrawn = 0L;
            var2.tpOff = var3;
            _jvm_bridge_282(this, var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_153(String var1) {
      switch ((5039 * 5040 & 1) != 0 ? 133316910 : -1439300748) {
         case -1439300748:
            this.hidden.remove(var1);
            this.boost.remove(var1);
            this.history.remove(var1);
            this.rents.remove(var1);
            this.challenges.remove(var1);
            String var10001 = new String(
               new char[]{
                  (char)(15818 ^ 15758),
                  (char)('픨' ^ '항'),
                  (char)('\uec78' ^ '\uec34'),
                  (char)('볕' ^ '벐'),
                  (char)('쬽' ^ '쭩'),
                  (char)('ꜟ' ^ 'Ꝛ'),
                  (char)(27912 ^ 27944),
                  (char)('芲' ^ '苴'),
                  (char)('쯤' ^ '쮶'),
                  (char)('躀' ^ '軏'),
                  (char)(10390 ^ 10459),
                  (char)('컳' ^ '컓'),
                  (char)(6947 ^ 6976),
                  (char)('\ue7ed' ^ '\ue781'),
                  (char)(18581 ^ 18676),
                  (char)(5701 ^ 5675),
                  (char)('騲' ^ '驭'),
                  (char)(28997 ^ 28963),
                  (char)('騏' ^ '驺'),
                  (char)(10776 ^ 10870),
                  (char)(32164 ^ 32132),
                  (char)('읍' ^ '윚'),
                  (char)(19298 ^ 19242),
                  (char)('\ueaf4' ^ '\ueab1'),
                  (char)(6151 ^ 6229),
                  (char)(15910 ^ 15971),
                  (char)(12673 ^ 12705),
                  (char)('韊' ^ '鞩'),
                  (char)('뛞' ^ '뚲'),
                  (char)('\ueb97' ^ '\uebf6'),
                  (char)('\udb02' ^ '\udb6c'),
                  (char)('굊' ^ '괕'),
                  (char)(6848 ^ 6825),
                  (char)(13914 ^ 13886),
                  (char)(31965 ^ 31997),
                  (char)(24312 ^ 24261),
                  (char)('숕' ^ '숵'),
                  (char)('혲' ^ '혍')
               }
            );
            Object[] var10002 = new Object[-1047559521 ^ -1047559522];
            var10002[(227451618 ^ -227451618) + ((227451618 & -227451618) << 1)] = var1;
            _jvm_bridge_283(this, var10001, var10002);
            var10001 = _str_280775(28, 1008144076);
            var10002 = new Object[-545104157 ^ -545104158];
            var10002[-20246526 + 20246526] = var1;
            _jvm_bridge_284(this, var10001, var10002);
            var10001 = _str_280775(29, -1638916463);
            var10002 = new Object[-163273136 + 163273137];
            var10002[(80870561 ^ -80870561) + ((80870561 & -80870561) << 1)] = var1;
            _jvm_bridge_285(this, var10001, var10002);
            var10001 = _str_280775(30, -125255794);
            var10002 = new Object[-170312049 + 170312050];
            var10002[-2366016 + 2366016] = var1;
            _jvm_bridge_286(this, var10001, var10002);
            var10001 = _str_280775(31, 1521509567);
            var10002 = new Object[-122520750 + 122520751];
            var10002[1353070716 ^ 1353070716] = var1;
            _jvm_bridge_287(this, var10001, var10002);
            var10001 = _str_280775(32, -1259780329);
            var10002 = new Object[733380752 ^ 733380753];
            var10002[-127482566 ^ -127482566] = var1;
            _jvm_bridge_288(this, var10001, var10002);
            return;
         case 133316910:
            throw null;
         default:
            throw null;
      }
   }

   private FunStore.Stats _native_api_154(String var1) {
      switch ((632 * 633 & 1) != 0 ? 972510473 : 1547207367) {
         case 972510473:
            throw null;
         case 1547207367:
            FunStore.Stats var2 = new FunStore.Stats();
            String var10001 = _str_280775(33, 388049438);
            Object[] var10002 = new Object[(170866774 ^ -170866773) + ((170866774 & -170866773) << 1)];
            var10002[(217957485 ^ -217957485) + ((217957485 & -217957485) << 1)] = var1;
            _jvm_bridge_289(this, var10001, var10002);
            return var2;
         default:
            throw null;
      }
   }

   private static FunStore.Challenge[] _native_api_155(String var0) {
      switch ((2061 * 2062 & 1) != 0 ? -283992644 : 457091451) {
         case -283992644:
            throw null;
         case 457091451:
            return new FunStore.Challenge[-265193721 + 265193785];
         default:
            throw null;
      }
   }

   private void _native_api_156(
      String var1, int var2, String var3, long var4, long var6, long var8, String var10, long var11, long var13, long var15, FunStore.Challenge var17
   ) {
      if ((2058 * 2059 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_291(this.jdbi, _jvm_bridge_290(this, var1, var2, var3, var4, var6, var8, var10, var11, var13, var15));
            var17.migrationPending = (((81737745 ^ -81737745) + ((81737745 & -81737745) << 1)) != 0);
         } catch (Exception var19) {
            this.log
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('韘' ^ '鞉'),
                        (char)('腈' ^ '脽'),
                        (char)('갑' ^ '건'),
                        (char)('뎜' ^ '돯'),
                        (char)('콋' ^ '켿'),
                        (char)('꪿' ^ 'ꪟ'),
                        (char)('驱' ^ '騜'),
                        (char)(13634 ^ 13611),
                        (char)('꾫' ^ '꿌'),
                        (char)(5963 ^ 5945),
                        (char)(9882 ^ 9979),
                        (char)(28780 ^ 28696),
                        (char)(27742 ^ 27703),
                        (char)(6105 ^ 6070),
                        (char)('젰' ^ '졞'),
                        (char)(20262 ^ 20230),
                        (char)('쨏' ^ '쩩'),
                        (char)('쎱' ^ '쏐'),
                        (char)(26517 ^ 26620),
                        (char)('\uda1f' ^ '\uda73'),
                        (char)('땅' ^ '딠'),
                        (char)('ꫂ' ^ 'ꪦ')
                     }
                  ),
                  (Throwable)var19
               );
         }
      }
   }

   private void _native_api_157(
      String var1, int var2, String var3, long var4, long var6, long var8, String var10, long var11, long var13, long var15, Handle var17
   ) {
      switch ((7886 * 7887 & 1) != 0 ? 1507951131 : -1455900306) {
         case -1455900306:
            _jvm_bridge_292(
               this,
               var17,
               new String(
                  new char[]{
                     (char)('輢' ^ '轁'),
                     (char)(15333 ^ 15245),
                     (char)('ꢷ' ^ '꣖'),
                     (char)(31833 ^ 31797),
                     (char)(11027 ^ 11135),
                     (char)(28714 ^ 28751),
                     (char)(29417 ^ 29319),
                     (char)('\ue5b0' ^ '\ue5d7'),
                     (char)(28361 ^ 28332)
                  }
               ),
               var1,
               "",
               var2,
               var3,
               var4,
               var6,
               var8
            );
            _jvm_bridge_300(
               (Update)_jvm_bridge_299(
                  (Update)_jvm_bridge_298(
                     (Update)_jvm_bridge_297(
                        (Update)_jvm_bridge_296(
                           (Update)_jvm_bridge_295(
                              (Update)_jvm_bridge_294(
                                 _jvm_bridge_293(var17, _str_280775(34, 1901739487)), (163162378 ^ -163162378) + ((163162378 & -163162378) << 1), var10
                              ),
                              -33663478 + 33663479,
                              var11
                           ),
                           -1556867246 ^ -1556867248,
                           var13
                        ),
                        -835250893 ^ -835250896,
                        var15
                     ),
                     -21779658 + 21779662,
                     var1
                  ),
                  (16785453 ^ -16785448) + ((16785453 & -16785448) << 1),
                  var2
               )
            );
            return;
         case 1507951131:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_158(
      String var1,
      String var2,
      int var3,
      String var4,
      long var5,
      long var7,
      boolean var9,
      String var10,
      long var11,
      long var13,
      int var15,
      FunStore.Quest var16
   ) {
      if ((3512 * 3513 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_302(this.jdbi, _jvm_bridge_301(this, var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15));
            var16.migrationPending = (((134258969 ^ -134258969) + ((134258969 & -134258969) << 1)) != 0);
         } catch (Exception var18) {
            this.log
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('苽' ^ '芬'),
                        (char)('띚' ^ '뜯'),
                        (char)(29329 ^ 29428),
                        (char)(23022 ^ 22941),
                        (char)(19673 ^ 19629),
                        (char)('\ue4b8' ^ '\ue498'),
                        (char)('ꎡ' ^ 'ꏌ'),
                        (char)('\ue05e' ^ '\ue037'),
                        (char)(17975 ^ 18000),
                        (char)(28372 ^ 28326),
                        (char)('찄' ^ '챥'),
                        (char)('铡' ^ '钕'),
                        (char)(14065 ^ 13976),
                        (char)('\ue378' ^ '\ue317'),
                        (char)('ꯣ' ^ 'ꮍ'),
                        (char)('섢' ^ '섂'),
                        (char)(15366 ^ 15456),
                        (char)('腷' ^ '脖'),
                        (char)(28199 ^ 28238),
                        (char)(24237 ^ 24257),
                        (char)('쥸' ^ '줝'),
                        (char)(5359 ^ 5259)
                     }
                  ),
                  (Throwable)var18
               );
         }
      }
   }

   private void _native_api_159(
      String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, String var10, long var11, long var13, int var15, Handle var16
   ) {
      switch ((3860 * 3861 & 1) != 0 ? -1867984853 : 1966640375) {
         case -1867984853:
            throw null;
         case 1966640375:
            _jvm_bridge_303(
               this,
               var16,
               new String(
                  new char[]{(char)('썢' ^ '쌇'), (char)(32462 ^ 32444), (char)('앻' ^ '씉'), (char)(4927 ^ 4958), (char)(14473 ^ 14567), (char)(12304 ^ 12404)}
               ),
               var1,
               var2,
               var3,
               var4,
               var5,
               var7,
               switch (var9 ? 1139148094 : 181043431) {
                  case 181043431 -> 0L;
                  case 1139148094 -> {
                     yield 1L;
                     switch (-990386408) {
                        case -990386408:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }
            );
            _jvm_bridge_312(
               (Update)_jvm_bridge_311(
                  (Update)_jvm_bridge_310(
                     (Update)_jvm_bridge_309(
                        (Update)_jvm_bridge_308(
                           (Update)_jvm_bridge_307(
                              (Update)_jvm_bridge_306(
                                 (Update)_jvm_bridge_305(_jvm_bridge_304(var16, _str_280775(35, -745349225)), -5457205 + 5457205, var10),
                                 (121990099 ^ -121990098) + ((121990099 & -121990098) << 1),
                                 var11
                              ),
                              -21295012 + 21295014,
                              var13
                           ),
                           -202264185 + 202264188,
                           var15
                        ),
                        (11423539 ^ -11423535) + ((11423539 & -11423535) << 1),
                        var1
                     ),
                     (190371474 ^ -190371469) + ((190371474 & -190371469) << 1),
                     var2
                  ),
                  (5332235 ^ -5332229) + ((5332235 & -5332229) << 1),
                  var3
               )
            );
            return;
         default:
            throw null;
      }
   }

   private static List _native_api_160(String var0, String var1, Handle var2) {
      switch ((2934 * 2935 & 1) != 0 ? 1926809001 : 1096162673) {
         case 1096162673:
            return _jvm_bridge_317(
                  (Query)_jvm_bridge_315(
                     (Query)_jvm_bridge_314(_jvm_bridge_313(var2, _str_280775(36, 1305183928)), 1513513512 ^ 1513513512, var0), -135991574 + 135991575, var1
                  ),
                  _jvm_bridge_316()
               )
               .list();
         case 1926809001:
            throw null;
         default:
            throw null;
      }
   }

   private static FunStore.Quest _native_api_161(ResultSet var0, StatementContext var1) {
      switch ((9735 * 9736 & 1) != 0 ? 1219774831 : 1607235522) {
         case 1219774831:
            throw null;
         case 1607235522:
            FunStore.Quest var2 = new FunStore.Quest();
            var2.key = var0.getString(764679866 ^ 764679867);
            var2.target = var0.getLong((104599864 ^ -104599862) + ((104599864 & -104599862) << 1));
            var2.progress = var0.getLong((247583579 ^ -247583576) + ((247583579 & -247583576) << 1));

            var2.done = ((switch (var0.getInt(168845676 ^ 168845672) != 0 ? 412373119 : 188993253) {
               case 188993253 -> -132021040 + 132021040;
               case 412373119 -> {
                  yield 1907544146 ^ 1907544147;
                  switch (-19305105) {
                     case -19305105:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
            return var2;
         default:
            throw null;
      }
   }

   private static TreeMap _native_api_162(String var0) {
      switch ((7648 * 7649 & 1) != 0 ? 313871705 : -95787589) {
         case -95787589:
            return new TreeMap();
         case 313871705:
            throw null;
         default:
            throw null;
      }
   }

   private static List _native_api_163(String var0) {
      switch ((6329 * 6330 & 1) != 0 ? 1191221139 : -2139241276) {
         case -2139241276:
            return Collections.synchronizedList(new ArrayList());
         case 1191221139:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_164(String var0, String var1, Handle var2) {
      switch ((6759 * 6760 & 1) != 0 ? -1569640231 : -505030224) {
         case -1569640231:
            throw null;
         case -505030224:
            _jvm_bridge_320(
               (Update)_jvm_bridge_319(
                  _jvm_bridge_318(
                     var2,
                     new String(
                        new char[]{
                           (char)(19978 ^ 20046),
                           (char)('阖' ^ '陓'),
                           (char)('\uee0b' ^ '\uee47'),
                           (char)(11572 ^ 11633),
                           (char)('鿴' ^ '龠'),
                           (char)('ꡬ' ^ '꠩'),
                           (char)(26463 ^ 26495),
                           (char)('ꦋ' ^ '꧍'),
                           (char)('醟' ^ '重'),
                           (char)(17451 ^ 17508),
                           (char)(21986 ^ 21935),
                           (char)('뷜' ^ '뷼'),
                           (char)('\uebd6' ^ '\uebb5'),
                           (char)('ꏇ' ^ 'ꎫ'),
                           (char)(28373 ^ 28340),
                           (char)(22029 ^ 22115),
                           (char)(4714 ^ 4661),
                           (char)(16812 ^ 16842),
                           (char)(12527 ^ 12442),
                           (char)(28958 ^ 29040),
                           (char)('갾' ^ '걡'),
                           (char)('은' ^ '윭'),
                           (char)(20743 ^ 20834),
                           (char)(27400 ^ 27516),
                           (char)(29496 ^ 29529),
                           (char)('腵' ^ '腕'),
                           (char)(18984 ^ 19071),
                           (char)(5312 ^ 5256),
                           (char)(28436 ^ 28497),
                           (char)(23605 ^ 23655),
                           (char)(28901 ^ 28832),
                           (char)(26625 ^ 26657),
                           (char)('\ude82' ^ '\udee9'),
                           (char)(28291 ^ 28323),
                           (char)(26934 ^ 26891),
                           (char)('꿳' ^ '꿓'),
                           (char)('苮' ^ '苑')
                        }
                     )
                  ),
                  783574950 ^ 783574950,
                  var0
               )
            );
            _jvm_bridge_324(
               (Update)_jvm_bridge_323(
                  (Update)_jvm_bridge_322(_jvm_bridge_321(var2, _str_280775(37, -1409071174)), -48356632 + 48356632, var0), -264359471 + 264359472, var1
               )
            );
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_165(String var0, Handle var1) {
      switch ((1278 * 1279 & 1) != 0 ? 1412467787 : 393836622) {
         case 393836622:
            return (String)_jvm_bridge_327(
                  (Query)_jvm_bridge_326(
                     _jvm_bridge_325(
                        var1,
                        new String(
                           new char[]{
                              (char)(7052 ^ 7135),
                              (char)('뉙' ^ '눜'),
                              (char)(17494 ^ 17434),
                              (char)(8341 ^ 8400),
                              (char)('镡' ^ '锢'),
                              (char)('\ue3e7' ^ '\ue3b3'),
                              (char)('\ue656' ^ '\ue676'),
                              (char)(7600 ^ 7622),
                              (char)(24133 ^ 24165),
                              (char)('팮' ^ '퍨'),
                              (char)('뉀' ^ '눒'),
                              (char)(17748 ^ 17691),
                              (char)('虮' ^ '蘣'),
                              (char)('뤠' ^ '뤀'),
                              (char)('\ueacc' ^ '\ueaaf'),
                              (char)('입' ^ '쟩'),
                              (char)('裕' ^ '袴'),
                              (char)(14258 ^ 14300),
                              (char)(17381 ^ 17338),
                              (char)(9087 ^ 8985),
                              (char)('ꐰ' ^ 'ꑅ'),
                              (char)('\ue767' ^ '\ue709'),
                              (char)('긿' ^ '깠'),
                              (char)(7836 ^ 7921),
                              (char)(16178 ^ 16215),
                              (char)('담' ^ '늀'),
                              (char)(12901 ^ 12804),
                              (char)('莧' ^ '莇'),
                              (char)(14897 ^ 14950),
                              (char)('퍈' ^ '팀'),
                              (char)(15645 ^ 15704),
                              (char)(27094 ^ 27012),
                              (char)('붆' ^ '뷃'),
                              (char)(7612 ^ 7580),
                              (char)('\uea08' ^ '\uea63'),
                              (char)(8441 ^ 8409),
                              (char)('띫' ^ '띖'),
                              (char)('쿜' ^ '쿼'),
                              (char)('述' ^ '迏')
                           }
                        )
                     ),
                     -634504940 ^ -634504940,
                     var0
                  ),
                  String.class
               )
               .findOne()
               .orElse(null);
         case 1412467787:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_166(String var1, Object[] var2) {
      if ((6339 * 6340 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_329(this.jdbi, _jvm_bridge_328(var1, var2));
         } catch (Exception var5) {
            Logger var10000 = this.log;
            String var4 = var5.getMessage();
            var10000.warning(
               new String(
                     new char[]{
                        (char)('\udd54' ^ '\udd12'),
                        (char)(26383 ^ 26490),
                        (char)('ꭜ' ^ 'ꬲ'),
                        (char)(6784 ^ 6867),
                        (char)('믨' ^ '뮜'),
                        (char)(17147 ^ 17044),
                        (char)(26834 ^ 26784),
                        (char)('\ue46e' ^ '\ue40b'),
                        (char)('킓' ^ '킩'),
                        (char)('킻' ^ '킛')
                     }
                  )
                  + var4
            );
         }
      }
   }

   private static void _native_api_167(String var0, Object[] var1, Handle var2) {
      switch ((913 * 914 & 1) != 0 ? -1762630685 : -1037151094) {
         case -1762630685:
            throw null;
         case -1037151094:
            Update var3 = _jvm_bridge_330(var2, var0);
            int var4 = (62763345 ^ -62763345) + ((62763345 & -62763345) << 1);

            while (true) {
               switch (var4 < var1.length ? 1132363035 : -902678327) {
                  case -902678327:
                     _jvm_bridge_332(var3);
                     return;
                  case 1132363035:
                     _jvm_bridge_331(var3, var4, var1[var4]);
                     var4++;
                     switch (1003358230) {
                        case 1003358230:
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

   private void _native_api_168(Handle var1) {
      switch ((16 * 17 & 1) != 0 ? -1338735871 : 1136112508) {
         case -1338735871:
            throw null;
         case 1136112508:
            _jvm_bridge_335(_jvm_bridge_333(var1, _str_280775(38, 238830884)), _jvm_bridge_334()).list().forEach(_jvm_bridge_336(this));
            _jvm_bridge_339(_jvm_bridge_337(var1, _str_280775(39, 1752486693)), _jvm_bridge_338()).list().forEach(_jvm_bridge_340(this));
            _jvm_bridge_343(_jvm_bridge_341(var1, _str_280775(40, -894599835)), _jvm_bridge_342()).list().forEach(_jvm_bridge_344(this));
            _jvm_bridge_347(_jvm_bridge_345(var1, _str_280775(41, 619076540)), _jvm_bridge_346()).list().forEach(_jvm_bridge_348(this));
            _jvm_bridge_351(_jvm_bridge_349(var1, _str_280775(42, -2028024647)), _jvm_bridge_350()).list().forEach(_jvm_bridge_352(this));
            _jvm_bridge_355(_jvm_bridge_353(var1, _str_280775(43, -514359601)), _jvm_bridge_354()).list().forEach(_jvm_bridge_356(this));
            _jvm_bridge_359(_jvm_bridge_357(var1, _str_280775(44, 1133478748)), _jvm_bridge_358()).list().forEach(_jvm_bridge_360(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_169(Object[] var1) {
      switch ((1956 * 1957 & 1) != 0 ? 411645296 : -313287685) {
         case -313287685:
            this.stats.put(((String)var1[-189040456 ^ -189040456]).toLowerCase(), (FunStore.Stats)var1[(21090543 ^ -21090542) + ((21090543 & -21090542) << 1)]);
            return;
         case 411645296:
            throw null;
         default:
            throw null;
      }
   }

   private static Object[] _native_api_170(ResultSet var0, StatementContext var1) {
      switch ((8634 * 8635 & 1) != 0 ? 1568485067 : -851698033) {
         case -851698033:
            FunStore.Stats var2 = new FunStore.Stats();
            var2.playSec = var0.getLong(1257387551 ^ 1257387549);
            var2.kills = var0.getInt(8926606 ^ 8926605);
            var2.deaths = var0.getInt(1156810023 ^ 1156810019);
            var2.invested = var0.getLong(923245127 ^ 923245122);
            var2.withdrawn = var0.getLong(1127667987 ^ 1127667989);

            var2.tpOff = ((switch (var0.getInt(-215884537 + 215884544) != 0 ? 1569892738 : 135890058) {
               case 135890058 -> (3587621 ^ -3587621) + ((3587621 & -3587621) << 1);
               case 1569892738 -> {
                  yield 1229542670 ^ 1229542671;
                  switch (12976161) {
                     case 12976161:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
            Object[] var10000 = new Object[-155827878 + 155827880];
            var10000[(145540426 ^ -145540426) + ((145540426 & -145540426) << 1)] = var0.getString(-1185424779 ^ -1185424780);
            var10000[-112704515 + 112704516] = var2;
            return var10000;
         case 1568485067:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_171(Object[] var1) {
      switch ((6032 * 6033 & 1) != 0 ? -1955282948 : -774601957) {
         case -1955282948:
            throw null;
         case -774601957:
            FunStore.Challenge[] var2 = this.challenges.get((String)var1[-222866411 ^ -222866411]);
            int var3 = (Integer)var1[(138914312 ^ -138914311) + ((138914312 & -138914311) << 1)];
            switch (var2 != null ? 971509602 : 2105857423) {
               case 971509602:
                  switch (var3 >= 0 ? -568989994 : -1493640613) {
                     case -1493640613:
                        break;
                     case -568989994:
                        switch (var3 < var2.length ? 1213236808 : 1980992262) {
                           case 1213236808:
                              switch (var2[var3] != null ? -1874544314 : -2111654231) {
                                 case -2111654231:
                                    return;
                                 case -1874544314:
                                    var2[var3]
                                       .contrib
                                       .put(
                                          (String)var1[(107007928 ^ -107007926) + ((107007928 & -107007926) << 1)],
                                          (Long)var1[(243269662 ^ -243269659) + ((243269662 & -243269659) << 1)]
                                       );
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1980992262:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 2105857423:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Object[] _native_api_172(ResultSet var0, StatementContext var1) {
      switch ((7948 * 7949 & 1) != 0 ? 1492017046 : -1036691969) {
         case -1036691969:
            Object[] var10000 = new Object[-2002138299 ^ -2002138303];
            var10000[1982275098 ^ 1982275098] = var0.getString((167898159 ^ -167898158) + ((167898159 & -167898158) << 1));
            var10000[(9791633 ^ -9791632) + ((9791633 & -9791632) << 1)] = var0.getInt(-42907554 + 42907556);
            var10000[-153144775 + 153144777] = var0.getString(-10969436 + 10969439);
            var10000[-185537726 + 185537729] = var0.getLong(-65625450 + 65625454);
            return var10000;
         case 1492017046:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_173(Object[] var1) {
      switch ((4207 * 4208 & 1) != 0 ? 627036871 : 1222273933) {
         case 627036871:
            throw null;
         case 1222273933:
            FunStore.Challenge[] var2 = this.challenges.get((String)var1[(5160881 ^ -5160881) + ((5160881 & -5160881) << 1)]);
            int var3 = (Integer)var1[(100818374 ^ -100818373) + ((100818374 & -100818373) << 1)];
            switch (var2 != null ? 532614828 : -1292221453) {
               case 532614828:
                  switch (var3 >= 0 ? 600411848 : 93613650) {
                     case 93613650:
                        break;
                     case 600411848:
                        switch (var3 < var2.length ? 1910179062 : 1472440037) {
                           case 1472440037:
                              return;
                           case 1910179062:
                              switch (var2[var3] != null ? 9204814 : 758136113) {
                                 case 9204814:
                                    switch (var2[var3].doneAt == var1[-265542481 + 265542483] ? 356849190 : -356475072) {
                                       case -356475072:
                                          return;
                                       case 356849190:
                                          var2[var3].completedBy = (String)var1[-56438578 + 56438581];
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 758136113:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1292221453:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Object[] _native_api_174(ResultSet var0, StatementContext var1) {
      switch ((5350 * 5351 & 1) != 0 ? 253083944 : -1329918158) {
         case -1329918158:
            Object[] var10000 = new Object[(106343782 ^ -106343778) + ((106343782 & -106343778) << 1)];
            var10000[(52552842 ^ -52552842) + ((52552842 & -52552842) << 1)] = var0.getString((1754677 ^ -1754676) + ((1754677 & -1754676) << 1));
            var10000[-736752875 ^ -736752876] = var0.getInt((103458251 ^ -103458249) + ((103458251 & -103458249) << 1));
            var10000[(224798296 ^ -224798294) + ((224798296 & -224798294) << 1)] = var0.getLong(-18309454 + 18309457);
            var10000[-11009781 ^ -11009784] = var0.getString(1643834179 ^ 1643834183);
            return var10000;
         case 253083944:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_175(Object[] var1) {
      switch ((3328 * 3329 & 1) != 0 ? -652305723 : -329467266) {
         case -652305723:
            throw null;
         case -329467266:
            FunStore.Challenge var2 = new FunStore.Challenge();
            var2.key = (String)var1[(238495796 ^ -238495794) + ((238495796 & -238495794) << 1)];
            var2.target = (Long)var1[-195159357 + 195159360];
            var2.progress = (Long)var1[2031703809 ^ 2031703813];
            var2.doneAt = (Long)var1[-180856628 + 180856633];
            FunStore.Challenge[] var3 = this.challenges.computeIfAbsent((String)var1[1481551045 ^ 1481551045], _jvm_bridge_361());
            int var4 = (Integer)var1[(199756308 ^ -199756307) + ((199756308 & -199756307) << 1)];
            switch (var4 >= 0 ? 1348774978 : -1439050042) {
               case 1348774978:
                  switch (var4 < var3.length ? -1983069780 : 163540026) {
                     case -1983069780:
                        var3[var4] = var2;
                     case 163540026:
                        break;
                     default:
                        throw null;
                  }
               case -1439050042:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static FunStore.Challenge[] _native_api_176(String var0) {
      switch ((99 * 100 & 1) != 0 ? 182185399 : 1617955246) {
         case 182185399:
            throw null;
         case 1617955246:
            return new FunStore.Challenge[(140850133 ^ -140850069) + ((140850133 & -140850069) << 1)];
         default:
            throw null;
      }
   }

   private static Object[] _native_api_177(ResultSet var0, StatementContext var1) {
      switch ((3098 * 3099 & 1) != 0 ? 2059925821 : 381665644) {
         case 381665644:
            Object[] var10000 = new Object[(171957045 ^ -171957039) + ((171957045 & -171957039) << 1)];
            var10000[(9826998 ^ -9826998) + ((9826998 & -9826998) << 1)] = var0.getString(-1187686335 ^ -1187686336);
            var10000[-1636065791 ^ -1636065792] = var0.getInt(-163723153 + 163723155);
            var10000[-1073090945 ^ -1073090947] = var0.getString((57107329 ^ -57107326) + ((57107329 & -57107326) << 1));
            var10000[(230583929 ^ -230583926) + ((230583929 & -230583926) << 1)] = var0.getLong((172552814 ^ -172552810) + ((172552814 & -172552810) << 1));
            var10000[223234712 ^ 223234716] = var0.getLong(1397215762 ^ 1397215767);
            var10000[(21515150 ^ -21515145) + ((21515150 & -21515145) << 1)] = var0.getLong(-257754802 + 257754808);
            return var10000;
         case 2059925821:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_178(Object[] var1) {
      switch ((8383 * 8384 & 1) != 0 ? -1674097666 : 368697700) {
         case -1674097666:
            throw null;
         case 368697700:
            this.rents
               .computeIfAbsent((String)var1[(189118416 ^ -189118416) + ((189118416 & -189118416) << 1)], _jvm_bridge_362())
               .put((Integer)var1[(26015940 ^ -26015939) + ((26015940 & -26015939) << 1)], (Long)var1[-961197748 ^ -961197746]);
            return;
         default:
            throw null;
      }
   }

   private static TreeMap _native_api_179(String var0) {
      switch ((9191 * 9192 & 1) != 0 ? 1339964869 : -271238467) {
         case -271238467:
            return new TreeMap();
         case 1339964869:
            throw null;
         default:
            throw null;
      }
   }

   private static Object[] _native_api_180(ResultSet var0, StatementContext var1) {
      switch ((3433 * 3434 & 1) != 0 ? -810320383 : 670512241) {
         case -810320383:
            throw null;
         case 670512241:
            Object[] var10000 = new Object[-679207612 ^ -679207609];
            var10000[-138985722 + 138985722] = var0.getString(-56790282 + 56790283);
            var10000[(264003100 ^ -264003099) + ((264003100 & -264003099) << 1)] = var0.getInt(-931386910 ^ -931386912);
            var10000[-122642930 + 122642932] = var0.getLong((156051418 ^ -156051415) + ((156051418 & -156051415) << 1));
            return var10000;
         default:
            throw null;
      }
   }

   private void _native_api_181(Object[] var1) {
      switch ((5901 * 5902 & 1) != 0 ? -192069935 : -1864656022) {
         case -1864656022:
            this.history
               .computeIfAbsent((String)var1[-255765299 + 255765299], _jvm_bridge_363())
               .add(new FunStore.HistoryEntry((Long)var1[(21328192 ^ -21328191) + ((21328192 & -21328191) << 1)], (String)var1[-1233092016 ^ -1233092014]));
            return;
         case -192069935:
            throw null;
         default:
            throw null;
      }
   }

   private static List _native_api_182(String var0) {
      switch ((2642 * 2643 & 1) != 0 ? 414628759 : 1164729897) {
         case 414628759:
            throw null;
         case 1164729897:
            return new ArrayList();
         default:
            throw null;
      }
   }

   private static Object[] _native_api_183(ResultSet var0, StatementContext var1) {
      switch ((3146 * 3147 & 1) != 0 ? 1070933063 : -1386416026) {
         case -1386416026:
            Object[] var10000 = new Object[-99516576 ^ -99516573];
            var10000[-166227763 + 166227763] = var0.getString(1060904067 ^ 1060904066);
            var10000[-446990475 ^ -446990476] = var0.getLong(-2038736568 ^ -2038736566);
            var10000[-115869762 ^ -115869764] = var0.getString((5771648 ^ -5771645) + ((5771648 & -5771645) << 1));
            return var10000;
         case 1070933063:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_184(Object[] var1) {
      switch ((1980 * 1981 & 1) != 0 ? 1206613953 : 827430517) {
         case 827430517:
            this.hidden.put((String)var1[524879589 ^ 524879589], Boolean.valueOf(((switch (var1[439649216 ^ 439649217] != 0 ? -83297293 : -440188197) {
               case -440188197 -> -118764801 + 118764801;
               case -83297293 -> {
                  yield -84802820 + 84802821;
                  switch (-179395820) {
                     case -179395820:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0)));
            Map var2 = this.boost;
            String var3 = (String)var1[(15831265 ^ -15831265) + ((15831265 & -15831265) << 1)];
            double[] var4 = new double[-89234481 + 89234483];
            var4[-113484531 + 113484531] = (Double)var1[-229432633 + 229432635];
            var4[-219833789 + 219833790] = (double)((Long)var1[-202099814 ^ -202099815]).longValue();
            var2.put(var3, var4);
            return;
         case 1206613953:
            throw null;
         default:
            throw null;
      }
   }

   private static Object[] _native_api_185(ResultSet var0, StatementContext var1) {
      switch ((2838 * 2839 & 1) != 0 ? 1212431001 : 1234277306) {
         case 1212431001:
            throw null;
         case 1234277306:
            Object[] var10000 = new Object[-82732108 + 82732112];
            var10000[-250803498 + 250803498] = var0.getString(1985951981 ^ 1985951980);
            var10000[-173566405 + 173566406] = var0.getInt(-226392509 + 226392511);
            var10000[(170067787 ^ -170067785) + ((170067787 & -170067785) << 1)] = var0.getDouble((247160389 ^ -247160386) + ((247160389 & -247160386) << 1));
            var10000[-2014606766 ^ -2014606767] = var0.getLong(-223820825 + 223820829);
            return var10000;
         default:
            throw null;
      }
   }

   private static void _native_api_186(String[] var0, Handle var1) {
      switch ((6865 * 6866 & 1) != 0 ? -1042745769 : -1637308548) {
         case -1637308548:
            String[] var2 = var0;
            int var3 = var0.length;
            int var4 = (178440543 ^ -178440543) + ((178440543 & -178440543) << 1);

            while (true) {
               switch (var4 < var3 ? 605185605 : -1666668936) {
                  case -1666668936:
                     return;
                  case 605185605:
                     String var5 = var2[var4];
                     _jvm_bridge_364(var1, var5, new Object[-115086823 ^ -115086823]);
                     var4++;
                     switch (586151735) {
                        case 586151735:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1042745769:
            throw null;
         default:
            throw null;
      }
   }

   private static Thread _native_api_187(Runnable var0) {
      switch ((6060 * 6061 & 1) != 0 ? -1992362770 : 1194397492) {
         case -1992362770:
            throw null;
         case 1194397492:
            return new Thread(
               var0,
               new String(
                  new char[]{
                     (char)('ꘉ' ^ 'ꙋ'),
                     (char)('님' ^ '늪'),
                     (char)('耐' ^ '聥'),
                     (char)('\ue41f' ^ '\ue477'),
                     (char)('찒' ^ '챔'),
                     (char)(30513 ^ 30532),
                     (char)(8818 ^ 8732),
                     (char)('녍' ^ '넎'),
                     (char)(10164 ^ 10200),
                     (char)('蹃' ^ '踢'),
                     (char)('\udd84' ^ '\uddea'),
                     (char)('뾹' ^ '뾔'),
                     (char)(8038 ^ 7957),
                     (char)(31208 ^ 31132),
                     (char)('ꜫ' ^ 'Ꝅ'),
                     (char)('욻' ^ '웉'),
                     (char)(26075 ^ 26046)
                  }
               )
            );
         default:
            throw null;
      }
   }

   private static ThreadFactory _jvm_bridge_188() {
      return var0 -> _native_api_187(var0);
   }

   private static HandleConsumer _jvm_bridge_189(String[] var0) {
      return var1 -> _native_api_186(var0, var1);
   }

   private static HandleConsumer _jvm_bridge_190(FunStore var0) {
      return var1 -> this._native_api_168(var1);
   }

   private static Runnable _jvm_bridge_191(FunStore var0, String var1, Object[] var2) {
      return () -> this._native_api_166(var1, var2);
   }

   private static HandleCallback _jvm_bridge_192(String var0) {
      return var1 -> _native_api_165(var0, var1);
   }

   private static HandleConsumer _jvm_bridge_193(String var0, String var1) {
      return var2 -> _native_api_164(var0, var1, var2);
   }

   private static Function _jvm_bridge_194() {
      return var0 -> _native_api_163(var0);
   }

   private static Function _jvm_bridge_195() {
      return var0 -> _native_api_162(var0);
   }

   private static HandleCallback _jvm_bridge_196(String var0, String var1) {
      return var2 -> _native_api_160(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_197(
      FunStore var0,
      String var1,
      String var2,
      int var3,
      String var4,
      long var5,
      long var7,
      boolean var9,
      String var10,
      long var11,
      long var13,
      int var15,
      FunStore.Quest var16
   ) {
      return () -> this._native_api_158(var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15, var16);
   }

   private static Runnable _jvm_bridge_198(
      FunStore var0,
      String var1,
      int var2,
      String var3,
      long var4,
      long var6,
      long var8,
      String var10,
      long var11,
      long var13,
      long var15,
      FunStore.Challenge var17
   ) {
      return () -> this._native_api_156(var1, var2, var3, var4, var6, var8, var10, var11, var13, var15, var17);
   }

   private static Function _jvm_bridge_199() {
      return var0 -> _native_api_155(var0);
   }

   private static Function _jvm_bridge_200(FunStore var0) {
      return var1 -> this._native_api_154(var1);
   }

   private static HandleConsumer _jvm_bridge_201(
      FunStore var0, String var1, int var2, String var3, long var4, long var6, long var8, String var10, long var11, long var13, long var15
   ) {
      return var17 -> this._native_api_157(var1, var2, var3, var4, var6, var8, var10, var11, var13, var15, var17);
   }

   private static HandleConsumer _jvm_bridge_202(
      FunStore var0, String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, String var10, long var11, long var13, int var15
   ) {
      return var16 -> this._native_api_159(var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15, var16);
   }

   private static RowMapper _jvm_bridge_203() {
      return (var0, var1) -> _native_api_161(var0, var1);
   }

   private static HandleConsumer _jvm_bridge_204(String var0, Object[] var1) {
      return var2 -> _native_api_167(var0, var1, var2);
   }

   private static RowMapper _jvm_bridge_205() {
      return (var0, var1) -> _native_api_185(var0, var1);
   }

   private static Consumer _jvm_bridge_206(FunStore var0) {
      return var1 -> this._native_api_184(var1);
   }

   private static RowMapper _jvm_bridge_207() {
      return (var0, var1) -> _native_api_183(var0, var1);
   }

   private static Consumer _jvm_bridge_208(FunStore var0) {
      return var1 -> this._native_api_181(var1);
   }

   private static RowMapper _jvm_bridge_209() {
      return (var0, var1) -> _native_api_180(var0, var1);
   }

   private static Consumer _jvm_bridge_210(FunStore var0) {
      return var1 -> this._native_api_178(var1);
   }

   private static RowMapper _jvm_bridge_211() {
      return (var0, var1) -> _native_api_177(var0, var1);
   }

   private static Consumer _jvm_bridge_212(FunStore var0) {
      return var1 -> this._native_api_175(var1);
   }

   private static RowMapper _jvm_bridge_213() {
      return (var0, var1) -> _native_api_174(var0, var1);
   }

   private static Consumer _jvm_bridge_214(FunStore var0) {
      return var1 -> this._native_api_173(var1);
   }

   private static RowMapper _jvm_bridge_215() {
      return (var0, var1) -> _native_api_172(var0, var1);
   }

   private static Consumer _jvm_bridge_216(FunStore var0) {
      return var1 -> this._native_api_171(var1);
   }

   private static RowMapper _jvm_bridge_217() {
      return (var0, var1) -> _native_api_170(var0, var1);
   }

   private static Consumer _jvm_bridge_218(FunStore var0) {
      return var1 -> this._native_api_169(var1);
   }

   private static Function _jvm_bridge_219() {
      return var0 -> _native_api_176(var0);
   }

   private static Function _jvm_bridge_220() {
      return var0 -> _native_api_179(var0);
   }

   private static Function _jvm_bridge_221() {
      return var0 -> _native_api_182(var0);
   }

   private static void _native_clinit_222() {
      _c_2113d7 = new String[51];
      _b_cdec7d = new byte[51][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _str_chunk_9();
      _str_chunk_10();
      _str_chunk_11();
      _str_chunk_12();
      _str_chunk_13();
      _str_chunk_14();
      _str_chunk_15();
      _str_chunk_16();
      _str_chunk_17();
      _str_chunk_18();
      _str_chunk_19();
      _sec_8082c2();
   }

   private static HandleConsumer _jvm_bridge_223(String[] var0) {
      return _lambda_bridge_66(var0);
   }

   private static void _jvm_bridge_224(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static HandleConsumer _jvm_bridge_225(FunStore var0) {
      return _lambda_bridge_67(var0);
   }

   private static void _jvm_bridge_226(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static Runnable _jvm_bridge_227(FunStore var0, String var1, Object[] var2) {
      return _lambda_bridge_68(var0, var1, var2);
   }

   private static HandleCallback _jvm_bridge_228(String var0) {
      return _lambda_bridge_69(var0);
   }

   private static Object _jvm_bridge_229(Jdbi var0, HandleCallback var1) {
      return var0.withHandle(var1);
   }

   private static HandleConsumer _jvm_bridge_230(String var0, String var1) {
      return _lambda_bridge_70(var0, var1);
   }

   private static void _jvm_bridge_231(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static void _jvm_bridge_232(FunQuests var0) {
      var0.flushPendingCrafts();
   }

   private static void _jvm_bridge_233(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_234(FunStore var0, String var1) {
      var0.ensureFunRow(var1);
   }

   private static void _jvm_bridge_235(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_236(FunStore var0, String var1) {
      var0.ensureFunRow(var1);
   }

   private static void _jvm_bridge_237(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static Function _jvm_bridge_238() {
      return _lambda_bridge_71();
   }

   private static void _jvm_bridge_239(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_240(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static Function _jvm_bridge_241() {
      return _lambda_bridge_72();
   }

   private static void _jvm_bridge_242(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static HandleCallback _jvm_bridge_243(String var0, String var1) {
      return _lambda_bridge_73(var0, var1);
   }

   private static Object _jvm_bridge_244(Jdbi var0, HandleCallback var1) {
      return var0.withHandle(var1);
   }

   private static void _jvm_bridge_245(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_246(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static Runnable _jvm_bridge_247(
      FunStore var0,
      String var1,
      String var2,
      int var3,
      String var4,
      long var5,
      long var7,
      boolean var9,
      String var10,
      long var11,
      long var13,
      int var15,
      FunStore.Quest var16
   ) {
      return _lambda_bridge_74(var0, var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15, var16);
   }

   private static Runnable _jvm_bridge_248(
      FunStore var0,
      String var1,
      int var2,
      String var3,
      long var4,
      long var6,
      long var8,
      String var10,
      long var11,
      long var13,
      long var15,
      FunStore.Challenge var17
   ) {
      return _lambda_bridge_75(var0, var1, var2, var3, var4, var6, var8, var10, var11, var13, var15, var17);
   }

   private static Update _jvm_bridge_249(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_250(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_251(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_252(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_253(Update var0, int var1, int var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_254(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_255(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_256(Update var0) {
      return var0.execute();
   }

   private static Update _jvm_bridge_257(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_258(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_259(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_260(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_261(Update var0, int var1, int var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_262(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_263(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_264(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_265(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_266(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_267(Update var0) {
      return var0.execute();
   }

   private static Function _jvm_bridge_268() {
      return _lambda_bridge_76();
   }

   private static void _jvm_bridge_269(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_270(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_271(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_272(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_273(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_274(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_275(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_276(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_277(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static Function _jvm_bridge_278(FunStore var0) {
      return _lambda_bridge_77(var0);
   }

   private static FunStore.Stats _jvm_bridge_279(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static void _jvm_bridge_280(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static FunStore.Stats _jvm_bridge_281(FunStore var0, String var1) {
      return var0.stats(var1);
   }

   private static void _jvm_bridge_282(FunStore var0, String var1) {
      var0.saveStats(var1);
   }

   private static void _jvm_bridge_283(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_284(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_285(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_286(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_287(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_288(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static void _jvm_bridge_289(FunStore var0, String var1, Object[] var2) {
      var0.exec(var1, var2);
   }

   private static HandleConsumer _jvm_bridge_290(
      FunStore var0, String var1, int var2, String var3, long var4, long var6, long var8, String var10, long var11, long var13, long var15
   ) {
      return _lambda_bridge_78(var0, var1, var2, var3, var4, var6, var8, var10, var11, var13, var15);
   }

   private static void _jvm_bridge_291(Jdbi var0, HandleConsumer var1) {
      var0.useTransaction(var1);
   }

   private static void _jvm_bridge_292(
      FunStore var0, Handle var1, String var2, String var3, String var4, int var5, String var6, long var7, long var9, long var11
   ) {
      var0.archive(var1, var2, var3, var4, var5, var6, var7, var9, var11);
   }

   private static Update _jvm_bridge_293(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_294(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_295(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_296(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_297(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_298(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_299(Update var0, int var1, int var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_300(Update var0) {
      return var0.execute();
   }

   private static HandleConsumer _jvm_bridge_301(
      FunStore var0, String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, String var10, long var11, long var13, int var15
   ) {
      return _lambda_bridge_79(var0, var1, var2, var3, var4, var5, var7, var9, var10, var11, var13, var15);
   }

   private static void _jvm_bridge_302(Jdbi var0, HandleConsumer var1) {
      var0.useTransaction(var1);
   }

   private static void _jvm_bridge_303(
      FunStore var0, Handle var1, String var2, String var3, String var4, int var5, String var6, long var7, long var9, long var11
   ) {
      var0.archive(var1, var2, var3, var4, var5, var6, var7, var9, var11);
   }

   private static Update _jvm_bridge_304(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_305(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_306(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_307(Update var0, int var1, long var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_308(Update var0, int var1, int var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_309(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_310(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_311(Update var0, int var1, int var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_312(Update var0) {
      return var0.execute();
   }

   private static Query _jvm_bridge_313(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static SqlStatement _jvm_bridge_314(Query var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_315(Query var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static RowMapper _jvm_bridge_316() {
      return _lambda_bridge_80();
   }

   private static ResultIterable _jvm_bridge_317(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Update _jvm_bridge_318(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_319(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_320(Update var0) {
      return var0.execute();
   }

   private static Update _jvm_bridge_321(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_322(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static SqlStatement _jvm_bridge_323(Update var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_324(Update var0) {
      return var0.execute();
   }

   private static Query _jvm_bridge_325(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static SqlStatement _jvm_bridge_326(Query var0, int var1, String var2) {
      return var0.bind(var1, var2);
   }

   private static ResultIterable _jvm_bridge_327(Query var0, Class var1) {
      return var0.mapTo(var1);
   }

   private static HandleConsumer _jvm_bridge_328(String var0, Object[] var1) {
      return _lambda_bridge_81(var0, var1);
   }

   private static void _jvm_bridge_329(Jdbi var0, HandleConsumer var1) {
      var0.useHandle(var1);
   }

   private static Update _jvm_bridge_330(Handle var0, String var1) {
      return var0.createUpdate(var1);
   }

   private static SqlStatement _jvm_bridge_331(Update var0, int var1, Object var2) {
      return var0.bind(var1, var2);
   }

   private static int _jvm_bridge_332(Update var0) {
      return var0.execute();
   }

   private static Query _jvm_bridge_333(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_334() {
      return _lambda_bridge_82();
   }

   private static ResultIterable _jvm_bridge_335(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_336(FunStore var0) {
      return _lambda_bridge_83(var0);
   }

   private static Query _jvm_bridge_337(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_338() {
      return _lambda_bridge_84();
   }

   private static ResultIterable _jvm_bridge_339(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_340(FunStore var0) {
      return _lambda_bridge_85(var0);
   }

   private static Query _jvm_bridge_341(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_342() {
      return _lambda_bridge_86();
   }

   private static ResultIterable _jvm_bridge_343(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_344(FunStore var0) {
      return _lambda_bridge_87(var0);
   }

   private static Query _jvm_bridge_345(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_346() {
      return _lambda_bridge_88();
   }

   private static ResultIterable _jvm_bridge_347(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_348(FunStore var0) {
      return _lambda_bridge_89(var0);
   }

   private static Query _jvm_bridge_349(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_350() {
      return _lambda_bridge_90();
   }

   private static ResultIterable _jvm_bridge_351(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_352(FunStore var0) {
      return _lambda_bridge_91(var0);
   }

   private static Query _jvm_bridge_353(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_354() {
      return _lambda_bridge_92();
   }

   private static ResultIterable _jvm_bridge_355(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_356(FunStore var0) {
      return _lambda_bridge_93(var0);
   }

   private static Query _jvm_bridge_357(Handle var0, String var1) {
      return var0.createQuery(var1);
   }

   private static RowMapper _jvm_bridge_358() {
      return _lambda_bridge_94();
   }

   private static ResultIterable _jvm_bridge_359(Query var0, RowMapper var1) {
      return var0.map(var1);
   }

   private static Consumer _jvm_bridge_360(FunStore var0) {
      return _lambda_bridge_95(var0);
   }

   private static Function _jvm_bridge_361() {
      return _lambda_bridge_96();
   }

   private static Function _jvm_bridge_362() {
      return _lambda_bridge_97();
   }

   private static Function _jvm_bridge_363() {
      return _lambda_bridge_98();
   }

   private static int _jvm_bridge_364(Handle var0, String var1, Object[] var2) {
      return var0.execute(var1, var2);
   }

   public static class Challenge {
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
      public String key;
      public long target;
      public long progress;
      public long doneAt;
      public String completedBy;
      public volatile boolean migrationPending;
      public final Map<String, Long> contrib = new LinkedHashMap<>();
      private static String[] _c_2da627;
      private static byte[][] _b_b88f76;

      private static void _sec_615db8() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_8680f(int var0, int var1) {
         String var2 = _c_2da627[var0];
         switch (var2 != null ? 2037751764 : 1002604703) {
            case 1002604703:
               byte[] var3 = _b_b88f76[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  54,
                  101,
                  105,
                  -87,
                  -48,
                  17,
                  94,
                  -123,
                  119,
                  106,
                  -98,
                  125,
                  77,
                  -7,
                  -85,
                  -19,
                  -92,
                  46,
                  85,
                  55,
                  -14,
                  68,
                  124,
                  12,
                  -82,
                  -77,
                  -113,
                  -100,
                  -89,
                  5,
                  1,
                  95
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1037787666 : 1607888631) {
                     case -1037787666:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1648349117) {
                           case -1648349117:
                              continue;
                           default:
                              throw null;
                        }
                     case 1607888631:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2da627[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 2037751764:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_b88f76[0] = new byte[]{123, 8, -41, -112, -34, 105, -21, -80, 117, 92, 45, 69, 90, -123};
         _b_b88f76[1] = new byte[]{-104, 86, -19, 2, 102, 38, -114, 46, -39, 76, 11, -40, -1, -62, 47, 86, 68, 26, -60, -100, 94, 99, -2, -85};
         _b_b88f76[2] = new byte[]{-123, 112, -83, -68, 32, 22, -116, -110, -103};
         _b_b88f76[3] = new byte[]{56, -118, 114, 74, -111, -13, 70};
         _b_b88f76[4] = new byte[]{-92, 30, 15, -20, 86};
         _b_b88f76[5] = new byte[]{121, 69, -45, -118, -97, 48};
      }

      private static void _native_clinit_5() {
         _c_2da627 = new String[6];
         _b_b88f76 = new byte[6][];
         _str_chunk_0();
         _sec_615db8();
      }
   }

   public static record HistoryEntry(long ts, String text) {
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
      private static String[] _c_53a4be;
      private static byte[][] _b_4fb726;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public long ts() {
         return this._native_api_13();
      }

      public String text() {
         return this._native_api_14();
      }

      private static void _sec_2c5dfd() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_e4197(int var0, int var1) {
         String var2 = _c_53a4be[var0];
         switch (var2 != null ? 236641045 : 1128371330) {
            case 236641045:
               return var2;
            case 1128371330:
               byte[] var3 = _b_4fb726[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -48,
                  54,
                  -48,
                  47,
                  16,
                  -1,
                  31,
                  -106,
                  116,
                  83,
                  35,
                  70,
                  -17,
                  -14,
                  -91,
                  65,
                  96,
                  -124,
                  -117,
                  -79,
                  -37,
                  60,
                  24,
                  -94,
                  2,
                  -29,
                  -97,
                  123,
                  63,
                  81,
                  70,
                  25
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1320209787 : -1006058551) {
                     case -1006058551:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_53a4be[var0] = var7;
                        return var7;
                     case 1320209787:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1160126725) {
                           case -1160126725:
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
         _b_4fb726[0] = new byte[]{44, 10, 14, 101, -81, -42, -54, -48, -57, 52, -16, 13, 73, -33};
         _b_4fb726[1] = new byte[]{22, 76, 43, -9, -50, -127, -80, 78, -78, 60, -55, -112, 53, -128, 94, -119, -24, -7, 101, 105, 31, 82, -27, 118};
         _b_4fb726[2] = new byte[]{91, -31, 116, 73, -40, 58, -83, -14, -94};
         _b_4fb726[3] = new byte[]{23, -99, -86, -65, -104, 89, 102};
         _b_4fb726[4] = new byte[]{-100, -40, -43, 25, 72};
         _b_4fb726[5] = new byte[]{-93, -22, 9, 127, 99, 34};
      }

      private String _native_api_10() {
         switch ((7003 * 7004 & 1) != 0 ? -1787865657 : -1131703432) {
            case -1787865657:
               throw null;
            case -1131703432:
               return _jvm_bridge_16(this);
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((157 * 158 & 1) != 0 ? -1768598697 : -1248438330) {
            case -1768598697:
               throw null;
            case -1248438330:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((1083 * 1084 & 1) != 0 ? 556497820 : 1884243161) {
            case 556497820:
               throw null;
            case 1884243161:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private long _native_api_13() {
         switch ((2813 * 2814 & 1) != 0 ? -1759816511 : -22769494) {
            case -1759816511:
               throw null;
            case -22769494:
               return this.ts;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((5035 * 5036 & 1) != 0 ? 518412271 : -1891494715) {
            case -1891494715:
               return this.text;
            case 518412271:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_53a4be = new String[6];
         _b_4fb726 = new byte[6][];
         _str_chunk_0();
         _sec_2c5dfd();
      }

      private static String _jvm_bridge_16(FunStore.HistoryEntry var0) {
         return ("FunStore.HistoryEntry[ts=" + (var0).ts() + ", text=" + (var0).text() + "]");
      }

      private static int _jvm_bridge_17(FunStore.HistoryEntry var0) {
         return java.util.Objects.hash((var0).ts(), (var0).text());
      }

      private static boolean _jvm_bridge_18(FunStore.HistoryEntry var0, Object var1) {
         return ((var1) instanceof FunStore.HistoryEntry _o && java.util.Objects.equals((var0).ts(), _o.ts()) && java.util.Objects.equals((var0).text(), _o.text()));
      }
   }

   public static class Quest {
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
      public String key;
      public long target;
      public long progress;
      public boolean done;
      public volatile boolean migrationPending;
      private static String[] _c_63d745;
      private static byte[][] _b_d1f7d6;

      private static void _sec_9c52e8() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_6b8d26(int var0, int var1) {
         String var2 = _c_63d745[var0];
         switch (var2 != null ? -514376648 : 1415172004) {
            case -514376648:
               return var2;
            case 1415172004:
               byte[] var3 = _b_d1f7d6[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  123,
                  -38,
                  -128,
                  67,
                  -7,
                  44,
                  -75,
                  -13,
                  122,
                  26,
                  -61,
                  -2,
                  120,
                  82,
                  -6,
                  29,
                  21,
                  2,
                  -64,
                  94,
                  59,
                  -45,
                  55,
                  25,
                  20,
                  -9,
                  -66,
                  39,
                  -114,
                  -118,
                  -81,
                  38
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 459781463 : -1231138278) {
                     case -1231138278:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_63d745[var0] = var7;
                        return var7;
                     case 459781463:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-556841863) {
                           case -556841863:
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
         _b_d1f7d6[0] = new byte[]{-124, 86, -112, 48, 69, -75, -82, -116, -54, -51, -34, -116, -35, -49};
         _b_d1f7d6[1] = new byte[]{-47, 90, -75, -94, 75, -88, -44, 18, -48, -113, -25, 17, -50, -38, -49, -20, -15, -123, -32, -65, -109, 71, 4, -12};
         _b_d1f7d6[2] = new byte[]{-18, -13, -24, 28, 47, 23, -53, -82, -78};
         _b_d1f7d6[3] = new byte[]{-4, 36, 54, -22, 49, -33, 0};
         _b_d1f7d6[4] = new byte[]{-67, -123, 72, 76, 43};
         _b_d1f7d6[5] = new byte[]{-116, 46, -105, 42, 14, -39};
      }

      private static void _native_clinit_5() {
         _c_63d745 = new String[6];
         _b_d1f7d6 = new byte[6][];
         _str_chunk_0();
         _sec_9c52e8();
      }
   }

   public static class Stats {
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
      public long playSec;
      public int kills;
      public int deaths;
      public long invested;
      public long withdrawn;
      public boolean tpOff;
      private static String[] _c_ff1068;
      private static byte[][] _b_3ea164;

      private static void _sec_838a60() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_eedf06(int var0, int var1) {
         String var2 = _c_ff1068[var0];
         switch (var2 != null ? 1071563727 : -1449830740) {
            case -1449830740:
               byte[] var3 = _b_3ea164[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  42,
                  -126,
                  85,
                  60,
                  -48,
                  81,
                  127,
                  -14,
                  -35,
                  -34,
                  -74,
                  -85,
                  94,
                  -127,
                  -122,
                  -58,
                  13,
                  -15,
                  -35,
                  -81,
                  -128,
                  -105,
                  -89,
                  31,
                  116,
                  6,
                  -102,
                  108,
                  -115,
                  -34,
                  -64,
                  18
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1015523925 : -233438101) {
                     case -233438101:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_ff1068[var0] = var7;
                        return var7;
                     case 1015523925:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1808714442) {
                           case 1808714442:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1071563727:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_3ea164[0] = new byte[]{-53, -114, 87, 116, 114, 72, 118, -74, 115, -119, -71, -30, -27, -100};
         _b_3ea164[1] = new byte[]{98, -17, 117, -26, -128, 56, 11, 40, -107, -90, -121, 127, 10, -28, -90, 12, 11, -101, -24, 117, -54, -18, -127, -55};
         _b_3ea164[2] = new byte[]{-6, -88, 45, 88, 67, 105, 17, -108, 80};
         _b_3ea164[3] = new byte[]{120, 123, -14, -82, -51, -91, -37};
         _b_3ea164[4] = new byte[]{-118, -76, -113, 8, 100};
         _b_3ea164[5] = new byte[]{-55, 19, 80, 110, 51, -63};
      }

      private static void _native_clinit_5() {
         _c_ff1068 = new String[6];
         _b_3ea164 = new byte[6][];
         _str_chunk_0();
         _sec_838a60();
      }
   }
}
