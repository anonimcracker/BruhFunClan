package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.function.Consumer;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.configuration.Config;
import me.arial.api.misc.ColorParser;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClanSettingsConfig;
import t.me.bruhstudio.bruhfunclan.menu.ClanLevelMenu;

public class ClanLevelMenuConfig extends Config {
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
   private ClanSettingsConfig settingsConfig;
   private static String[] _c_5129fc;
   private static byte[][] _b_d4ec9f;

   public ClanLevelMenuConfig(Plugin var1, ClanSettingsConfig var2) {
      String var3 = File.separator;
      super(
         var1,
         new String(new char[]{(char)('花' ^ '苜'), (char)('쥆' ^ '줣'), (char)(29551 ^ 29441), (char)('눖' ^ '뉣')})
            + var3
            + new String(
               new char[]{
                  (char)(16558 ^ 16610),
                  (char)(12641 ^ 12548),
                  (char)(17042 ^ 17124),
                  (char)(24001 ^ 23972),
                  (char)(7279 ^ 7171),
                  (char)(6689 ^ 6764),
                  (char)('퇄' ^ '톡'),
                  (char)(4673 ^ 4655),
                  (char)('\ue0b7' ^ '\ue0c2')
               }
            )
      );
      this.settingsConfig = var2;
      this.checkLvlMap();
      this.save();
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_36();
   }

   public ItemBuilder getNextPageExist() {
      return this._native_api_37();
   }

   public ItemBuilder getNextPageNotExist() {
      return this._native_api_38();
   }

   public ItemBuilder getPreviousPageExist() {
      return this._native_api_39();
   }

   public ItemBuilder getPreviousPageNotExist() {
      return this._native_api_40();
   }

   @Override
   protected void checkDefault() {
      this._native_api_41();
   }

   private void checkLvlMap() {
      this._native_api_42();
   }

   public String getMenuTitle() {
      return this._native_api_43();
   }

   public Map<String, Pair<ClanLevelMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_44();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_45();
   }

   public Map<Integer, String> getTopLinesMap() {
      return this._native_api_46();
   }

   public Map<Integer, Integer> getLevelPassPrices() {
      return this._native_api_47();
   }

   public Map<Integer, ItemStack> getPassedLevelIcons() {
      return this._native_api_48();
   }

   public Map<Integer, ItemStack> getNotPassedLevelIcons() {
      return this._native_api_49();
   }

   private static Consumer _lambda_bridge_19(ClanLevelMenuConfig var0) {
      return _jvm_bridge_54(var0);
   }

   private static Consumer _lambda_bridge_20(ClanLevelMenuConfig var0, HashMap var1) {
      switch ((7968 * 7969 & 1) != 0 ? -2059648965 : 365317210) {
         case -2059648965:
            throw null;
         case 365317210:
            return _jvm_bridge_55(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_21(ClanLevelMenuConfig var0, HashMap var1) {
      switch ((5398 * 5399 & 1) != 0 ? -1293988071 : 1346436870) {
         case -1293988071:
            throw null;
         case 1346436870:
            return _jvm_bridge_56(var0, var1);
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_22(ClanLevelMenuConfig var0, HashMap var1) {
      switch ((5006 * 5007 & 1) != 0 ? 101463937 : 1289357490) {
         case 101463937:
            throw null;
         case 1289357490:
            return _jvm_bridge_57(var0, var1);
         default:
            throw null;
      }
   }

   private static void _sec_e0e81e() {
   }

   static {
      _native_clinit_58();
   }

   private static String _str_7c1bef(int var0, int var1) {
      String var2 = _c_5129fc[var0];
      switch (var2 != null ? 48385118 : -1713359965) {
         case -1713359965:
            byte[] var3 = _b_d4ec9f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -111,
               -74,
               66,
               -88,
               82,
               -116,
               41,
               -51,
               23,
               95,
               19,
               -102,
               -95,
               -83,
               51,
               48,
               -72,
               -19,
               28,
               122,
               -29,
               49,
               -85,
               119,
               -12,
               -111,
               1,
               -93,
               29,
               -122,
               -28,
               14
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -362049917 : -862674519) {
                  case -862674519:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5129fc[var0] = var7;
                     return var7;
                  case -362049917:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1222638887) {
                        case -1222638887:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 48385118:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d4ec9f[0] = new byte[]{112, 53, -63, -24, -76, 21, -77, -102, -26, -97, -113, -53, 76, 45, -75};
      _b_d4ec9f[1] = new byte[]{55};
      _b_d4ec9f[2] = new byte[]{-14};
      _b_d4ec9f[3] = new byte[]{-32, -26, 112, 52, 15, -101, 21, 92};
      _b_d4ec9f[4] = new byte[]{-53, 34, -69, 103, -2, -101, -47, 16, -69, 64, -21, 68, 12, -115, -53, -31, 21, -50, -28, -88};
      _b_d4ec9f[5] = new byte[]{71};
      _b_d4ec9f[6] = new byte[]{101, 46, -103, 91, -128, 83, -4, 51};
      _b_d4ec9f[7] = new byte[]{120};
      _b_d4ec9f[8] = new byte[]{-112, 121, 109, 31, 105, 4, 8, 119};
      _b_d4ec9f[9] = new byte[]{94};
      _b_d4ec9f[10] = new byte[]{24, -60, -61, -64, -19, -71, -90, -88};
      _b_d4ec9f[11] = new byte[]{
         -109,
         -78,
         5,
         -37,
         -90,
         14,
         110,
         -98,
         19,
         -67,
         62,
         -93,
         53,
         78,
         35,
         9,
         44,
         14,
         9,
         66,
         75,
         35,
         -19,
         29,
         1,
         35,
         70,
         -12,
         -23,
         6,
         -93,
         82,
         101,
         57,
         4,
         -51,
         73
      };
      _b_d4ec9f[12] = new byte[]{
         124,
         -20,
         -1,
         68,
         73,
         1,
         -108,
         58,
         12,
         -47,
         -82,
         101,
         -70,
         40,
         126,
         -81,
         -52,
         0,
         -15,
         -27,
         -106,
         -36,
         68,
         -24,
         -121,
         125,
         -34,
         60,
         107,
         106,
         49,
         -111,
         -32,
         90,
         -111,
         55,
         43
      };
      _b_d4ec9f[13] = new byte[]{69, 55, -74, 38, 112, -38, -35, 88, 53, 10, -25, 7, -125, -13, 55, -51, -10, -38, -122, -121, -96, 6, 49, -118, -76};
      _b_d4ec9f[14] = new byte[]{
         -89, 82, 108, -66, -110, -80, 7, -2, -42, 86, 61, -86, 97, -97, 29, 11, -120, -66, 98, 40, 70, 98, -44, 36, 103, -62, 127, -16, -116, -43, -111, -96
      };
   }

   private static void _str_chunk_1() {
      _b_d4ec9f[15] = new byte[]{-75, 54, 39, 105, -127, -24, 76, 29, -59, 11, 119, 118, -125, -101, 55, -128, 1, -37, 23, -54, 91, 7, -90, 59};
      _b_d4ec9f[16] = new byte[]{
         -74,
         -8,
         17,
         -4,
         -125,
         30,
         122,
         -80,
         -58,
         -57,
         64,
         -24,
         113,
         14,
         96,
         68,
         105,
         117,
         79,
         5,
         -62,
         -56,
         -88,
         97,
         64,
         104,
         3,
         -76,
         -97,
         127,
         -25,
         25,
         17,
         79,
         74
      };
      _b_d4ec9f[17] = new byte[]{2};
      _b_d4ec9f[18] = new byte[]{110, 106, 48, -15, -112, 23, 85, -103};
      _b_d4ec9f[19] = new byte[]{
         -94, 47, 121, -95, -105, -104, 18, -24, -46, 70, 40, -71, 101, -128, 9, 39, -115, -109, 119, 49, 67, 79, -63, 61, 98, -17, 106, -23, -119, -8, -124
      };
      _b_d4ec9f[20] = new byte[]{
         112,
         -41,
         51,
         118,
         68,
         9,
         88,
         10,
         0,
         -23,
         99,
         104,
         70,
         122,
         40,
         -103,
         -49,
         59,
         58,
         -45,
         -108,
         -25,
         -120,
         -33,
         -65,
         -74,
         113,
         89,
         11,
         1,
         -107,
         -55,
         -122,
         3,
         51,
         100,
         69,
         54,
         89,
         56
      };
      _b_d4ec9f[21] = new byte[]{
         -63,
         -117,
         -24,
         -38,
         -11,
         83,
         -126,
         -106,
         -79,
         -79,
         -71,
         -1,
         6,
         116,
         -103,
         87,
         30,
         4,
         -74,
         24,
         69,
         -33,
         1,
         29,
         -94,
         26,
         -61,
         92,
         -69,
         108,
         79,
         90,
         54,
         108,
         -23,
         -11,
         -11,
         87,
         -125,
         -89,
         -79,
         -79
      };
      _b_d4ec9f[22] = new byte[]{
         -63,
         -1,
         -95,
         -107,
         -12,
         22,
         -53,
         -54,
         -79,
         -50,
         -15,
         -101,
         7,
         55,
         -47,
         48,
         30,
         118,
         -1,
         68,
         69,
         -85,
         73,
         118,
         -94,
         110,
         -127,
         -50,
         -47,
         121,
         109,
         99,
         87,
         73,
         -60,
         -60,
         -81,
         115,
         -87,
         -96,
         -47,
         -95,
         -93,
         -10,
         91
      };
      _b_d4ec9f[23] = new byte[]{
         -6,
         -18,
         -99,
         9,
         63,
         98,
         -109,
         14,
         -23,
         -79,
         -94,
         -87,
         61,
         19,
         -20,
         -109,
         37,
         100,
         -61,
         -37,
         126,
         -73,
         117,
         -26,
         105,
         23,
         -34,
         5,
         112,
         105,
         107,
         -51,
         105,
         89,
         -52,
         106,
         -100,
         99,
         -90,
         15,
         -37,
         -80,
         -105,
         -91
      };
   }

   private static void _str_chunk_2() {
      _b_d4ec9f[24] = new byte[]{
         38,
         42,
         84,
         -7,
         19,
         -62,
         63,
         -120,
         86,
         30,
         5,
         -38,
         -31,
         -43,
         36,
         76,
         9,
         -58,
         87,
         91,
         -16,
         27,
         -45,
         -89,
         -75,
         -41,
         23,
         -19,
         92,
         -54,
         -14,
         67,
         -48,
         -14,
         -92,
         -120,
         113
      };
      _b_d4ec9f[25] = new byte[]{64, 86, 51, 115, 116, -120, 89, 37, 48, 101, -109, 28, -22, -5, 38, -74, -14, -70, 50, 2};
      _b_d4ec9f[26] = new byte[]{-1};
      _b_d4ec9f[27] = new byte[]{83, -2, 14, 65, -96, -125, 107, 41};
      _b_d4ec9f[28] = new byte[]{13, 20, -3, -27, -34, -55, 111, 118, 19, 26, 72, -47, -53, -126, 7, -32, -46, -56, 40, -84, -119, 26, -97, -82, 104, 51, -72};
      _b_d4ec9f[29] = new byte[]{-31, 108, -114, 20, 111, 82, -30, 106, 33, -117, -52, 61, -85, 97, -30, -119, -56};
      _b_d4ec9f[30] = new byte[]{2};
      _b_d4ec9f[31] = new byte[]{-79, 36, 97, -58, 82, 89, 4, -82};
      _b_d4ec9f[32] = new byte[]{82, 80, 40, 102, -119, 108, 93, 75, -45};
      _b_d4ec9f[33] = new byte[]{123};
      _b_d4ec9f[34] = new byte[]{
         -90,
         -43,
         12,
         31,
         -29,
         -82,
         -34,
         -50,
         101,
         49,
         -34,
         -46,
         -17,
         -63,
         -2,
         123,
         -52,
         -54,
         -106,
         61,
         -81,
         21,
         97,
         125,
         -59,
         67,
         22,
         85,
         -76,
         84,
         -4,
         -8,
         53,
         101,
         110,
         -76,
         99,
         -88,
         -26,
         -50,
         105,
         42,
         -47,
         -39,
         -62,
         -16,
         -15,
         119,
         -60,
         -118,
         -107,
         122,
         -108,
         31,
         39,
         119,
         -36,
         -74,
         -39,
         -22,
         120,
         -27,
         36,
         119,
         -27,
         -52,
         -98,
         -85,
         99,
         -42,
         -43
      };
      _b_d4ec9f[35] = new byte[]{51};
      _b_d4ec9f[36] = new byte[]{
         124,
         -41,
         -103,
         35,
         56,
         -88,
         75,
         -14,
         -65,
         55,
         75,
         -18,
         53,
         -57,
         107,
         71,
         22,
         -52,
         3,
         5,
         117,
         19,
         -12,
         65,
         31,
         69,
         -125,
         105,
         110,
         82,
         105,
         -60,
         -17,
         99,
         -5,
         -120,
         -71,
         -82,
         115,
         -14,
         -77,
         44,
         68,
         -27,
         24,
         -10,
         100,
         75,
         30,
         -116,
         0,
         70,
         78,
         25,
         -78,
         75,
         6,
         -80,
         76,
         -42,
         -94,
         -29,
         -79,
         75,
         63,
         -54,
         11,
         -105,
         -71,
         -48,
         64
      };
      _b_d4ec9f[37] = new byte[]{97};
   }

   private static void _str_chunk_3() {
      _b_d4ec9f[38] = new byte[]{
         81,
         -112,
         105,
         96,
         22,
         -68,
         -69,
         -79,
         -110,
         35,
         -69,
         -83,
         24,
         -45,
         -101,
         4,
         59,
         -40,
         -13,
         21,
         88,
         7,
         4,
         2,
         50,
         81,
         115,
         42,
         67,
         70,
         -103,
         -121,
         -62,
         119,
         11,
         -53,
         -108,
         -70,
         -125,
         -79,
         -98,
         56,
         -76,
         -90,
         53,
         -30,
         -108,
         8,
         51,
         -104,
         -16,
         5,
         99,
         13,
         66,
         8,
         43,
         -92,
         -68,
         -107,
         -113,
         -9,
         65,
         8,
         18,
         -34,
         -5,
         -44,
         -108,
         -60,
         -80
      };
      _b_d4ec9f[39] = new byte[]{83};
      _b_d4ec9f[40] = new byte[]{
         -13,
         -68,
         -2,
         -92,
         -75,
         -59,
         44,
         117,
         48,
         90,
         44,
         105,
         -70,
         -86,
         12,
         -64,
         -103,
         -95,
         100,
         -124,
         -6,
         126,
         -109,
         -58,
         -112,
         40,
         -28,
         -18,
         -31,
         63,
         14,
         67,
         96,
         14,
         -100,
         15,
         54,
         -61,
         20,
         117,
         60,
         65,
         35,
         98,
         -105,
         -101,
         3,
         -52,
         -111,
         -31,
         103,
         -63,
         -63,
         116,
         -43,
         -52,
         -119,
         -35,
         43,
         81,
         45,
         -114,
         -42,
         -52,
         -80,
         -89,
         108,
         16,
         54,
         -67,
         39
      };
      _b_d4ec9f[41] = new byte[]{99};
      _b_d4ec9f[42] = new byte[]{
         13,
         40,
         76,
         -23,
         76,
         81,
         -98,
         56,
         -50,
         -50,
         -98,
         36,
         68,
         62,
         -66,
         -115,
         103,
         53,
         -42,
         -55,
         4,
         -22,
         33,
         -117,
         110,
         -68,
         86,
         -93,
         31,
         -85,
         -68,
         14,
         -98,
         -102,
         46,
         66,
         -56,
         87,
         -90,
         56,
         -62,
         -43,
         -111,
         47,
         105,
         15,
         -79,
         -127,
         111,
         117,
         -43,
         -116,
         63,
         -32,
         103,
         -127,
         119,
         73,
         -103,
         28,
         -45,
         26,
         100,
         -127,
         78,
         51,
         -34,
         93,
         -56,
         41,
         -107
      };
      _b_d4ec9f[43] = new byte[]{-76};
      _b_d4ec9f[44] = new byte[]{
         -28,
         -45,
         -34,
         45,
         -92,
         -86,
         12,
         -4,
         39,
         53,
         12,
         -32,
         -83,
         -59,
         44,
         73,
         -114,
         -50,
         68,
         13,
         -19,
         17,
         -77,
         79,
         -121,
         71,
         -60,
         103,
         -10,
         80,
         46,
         -54,
         119,
         97,
         -68,
         -122,
         33,
         -84,
         52,
         -4,
         43,
         46,
         3,
         -21,
         -128,
         -12,
         35,
         69,
         -122,
         -114,
         71,
         72,
         -42,
         27,
         -11,
         69,
         -98,
         -78,
         11,
         -40,
         58,
         -31,
         -10,
         69,
         -89,
         -56,
         76,
         -103,
         33,
         -46,
         7
      };
      _b_d4ec9f[45] = new byte[]{63};
   }

   private static void _str_chunk_4() {
      _b_d4ec9f[46] = new byte[]{
         -128,
         56,
         -94,
         113,
         -61,
         65,
         112,
         -96,
         67,
         -34,
         112,
         -68,
         -55,
         46,
         80,
         21,
         -22,
         37,
         56,
         81,
         -119,
         -6,
         -49,
         19,
         -29,
         -84,
         -72,
         59,
         -110,
         -69,
         82,
         -106,
         19,
         -118,
         -64,
         -38,
         69,
         71,
         72,
         -96,
         79,
         -59,
         127,
         -73,
         -28,
         31,
         95,
         25,
         -30,
         101,
         59,
         20,
         -78,
         -16,
         -119,
         25,
         -6,
         89,
         119,
         -124,
         94,
         10,
         -118,
         25,
         -61,
         35,
         48,
         -59,
         69,
         57,
         123
      };
      _b_d4ec9f[47] = new byte[]{49};
      _b_d4ec9f[48] = new byte[]{
         -52,
         25,
         51,
         -74,
         -114,
         96,
         -31,
         103,
         15,
         -1,
         -31,
         123,
         -123,
         15,
         -63,
         -46,
         -90,
         4,
         -87,
         -106,
         -59,
         -37,
         94,
         -44,
         -81,
         -115,
         41,
         -4,
         -34,
         -102,
         -61,
         81,
         95,
         -85,
         81,
         29,
         9,
         102,
         -39,
         103,
         3,
         -28,
         -18,
         112,
         -88,
         62,
         -50,
         -34,
         -82,
         68,
         -86,
         -45,
         -2,
         -47,
         24,
         -34,
         -74,
         120,
         -26,
         67,
         18,
         43,
         27,
         -34,
         -113,
         2,
         -95,
         2,
         9,
         24,
         -22
      };
      _b_d4ec9f[49] = new byte[]{-86};
      _b_d4ec9f[50] = new byte[]{
         -114,
         113,
         -127,
         -6,
         -61,
         8,
         83,
         43,
         77,
         -105,
         83,
         55,
         -57,
         103,
         115,
         -98,
         -28,
         108,
         27,
         -38,
         -121,
         -77,
         -20,
         -104,
         -19,
         -27,
         -101,
         -80,
         -100,
         -14,
         113,
         29,
         29,
         -61,
         -29,
         81,
         75,
         14,
         107,
         43,
         65,
         -116,
         92,
         60,
         -22,
         86,
         124,
         -110,
         -20,
         44,
         24,
         -97,
         -68,
         -71,
         -86,
         -110,
         -12,
         16,
         84,
         15,
         80,
         67,
         -87,
         -110,
         -51,
         106,
         19,
         78,
         75,
         112,
         88
      };
      _b_d4ec9f[51] = new byte[]{74, 114};
      _b_d4ec9f[52] = new byte[]{
         75,
         -16,
         18,
         63,
         7,
         -119,
         -64,
         -18,
         -120,
         22,
         -64,
         -14,
         2,
         -26,
         -32,
         91,
         33,
         -19,
         -120,
         31,
         66,
         50,
         127,
         93,
         40,
         100,
         8,
         117,
         89,
         115,
         -30,
         -40,
         -40,
         66,
         112,
         -108,
         -114,
         -113,
         -8,
         -18,
         -124,
         13,
         -49,
         -7,
         47,
         -41,
         -17,
         87,
         41,
         -83,
         -117,
         90,
         121,
         56,
         57,
         87,
         49,
         -111,
         -57,
         -54,
         -107,
         -62,
         58,
         87,
         8,
         -21,
         -128,
         -117,
         -114,
         -15,
         -53
      };
   }

   private static void _str_chunk_5() {
      _b_d4ec9f[53] = new byte[]{
         -12,
         -70,
         27,
         -19,
         -63,
         13,
         112,
         -100,
         -124,
         -47,
         75,
         -3,
         51,
         25,
         107,
         93,
         43,
         103,
         68,
         17,
         -128,
         -38,
         -93,
         66,
         53,
         122,
         8,
         -105,
         -18,
         108,
         -48,
         58,
         106,
         93,
         77,
         -100,
         -95
      };
      _b_d4ec9f[54] = new byte[]{-94, 79, 98, -73, 98, 58, 0, -46, 44, -77, 122, -123, -102, 92, 7, 62};
      _b_d4ec9f[55] = new byte[]{-20, -127, 59, 21, 44, -12, 89, 112, 98, 125, 35, 44, -61, -113, 0, -115, -51, -46, 113, -42};
      _b_d4ec9f[56] = new byte[]{
         -122,
         -98,
         74,
         -114,
         -78,
         18,
         33,
         -63,
         -10,
         -11,
         26,
         -88,
         64,
         7,
         58,
         10,
         88,
         122,
         20,
         115,
         3,
         -96,
         83,
         31,
         68,
         94,
         91,
         -53,
         -84,
         72,
         -116,
         103,
         29,
         120,
         34,
         -64,
         -27,
         66,
         65
      };
      _b_d4ec9f[57] = new byte[]{115, -44, -107, -46, -77, -95, -23, -96, -32, 42, -54, -22, 70, -35, -83, 74, 82, -121, -33, 17};
      _b_d4ec9f[58] = new byte[]{-110, 116, 65, 48, 82, 1, 61, 66, 1, -118, 30, 8, -89, 125, 121, -93, -92, 58, 85, -30, -24, -5, -68, -2};
      _b_d4ec9f[59] = new byte[]{-4, -120, 16, -114, 127, -93, 124, -22, 123, 97};
      _b_d4ec9f[60] = new byte[]{-112, 8, 100, 35, 83, 24, 15, 64, -4, 91, -64, -55, 28, -24, -85, 95, 7, -88, -121, 47, 23};
      _b_d4ec9f[61] = new byte[]{-44, -79, -7, 91, 16, -111, -117, 41, 66};
      _b_d4ec9f[62] = new byte[]{1, 22, -128, -4, -56, 44, -21, -103, -106, -1, -51, -50, 61, 13, -15, 100, 40};
      _b_d4ec9f[63] = new byte[]{28, -48, 89, 66, -56, -22, 50, 39, -115, 57, 8, 112, 59, -53, 40, -38, 53};
      _b_d4ec9f[64] = new byte[]{15, 37, 38, 32, -63, 31, 77, 69, -124, -52, 119, 18, 50, 62, 87, -72, 42};
      _b_d4ec9f[65] = new byte[]{-37, 58, -5, -127, 24, 0, -112, -28, 93, -45, -86, -77, -21, 33, -118, 25, -14};
      _b_d4ec9f[66] = new byte[]{37, 52, -106, 106, -29, 12, -12, 79, -68, -123};
      _b_d4ec9f[67] = new byte[]{-91, 75, 81, -106, 59, 100, 63};
   }

   private static void _str_chunk_6() {
      _b_d4ec9f[68] = new byte[]{
         -53, 5, 58, -48, -17, -12, 6, -104, -22, 39, 124, -28, 25, 123, -34, 114, -16, 90, -121, -39, -85, -101, 49, -26, -68, 48, -101, 61, 84, 30
      };
      _b_d4ec9f[69] = new byte[]{
         -9,
         -22,
         37,
         -21,
         81,
         25,
         -1,
         -17,
         98,
         36,
         -59,
         -91,
         -43,
         -28,
         -27,
         4,
         -52,
         -85,
         -53,
         119,
         103,
         26,
         18,
         39,
         -48,
         -70,
         -71,
         -14,
         0,
         -83,
         86,
         95,
         -128,
         -99,
         -7,
         8
      };
      _b_d4ec9f[70] = new byte[]{40, 41, -13, -70, -24, 13, -106, -40, -13, -53, -87};
      _b_d4ec9f[71] = new byte[]{
         -100, -3, -74, 55, -72, 12, -37, 127, -67, -33, -95, 3, 78, -125, 3, -62, -89, -94, 90, 62, -4, 99, -20, 1, -21, -56, 70, -38, 3, -26
      };
      _b_d4ec9f[72] = new byte[]{
         -84,
         -2,
         78,
         48,
         10,
         13,
         -106,
         52,
         57,
         48,
         -84,
         126,
         -114,
         -16,
         -116,
         -33,
         -105,
         -65,
         -94,
         -84,
         60,
         14,
         121,
         -3,
         -66,
         94,
         -66,
         70,
         51,
         -23,
         91,
         -22,
         -66,
         -32,
         -3,
         70,
         125,
         -42,
         -106,
         42,
         -55
      };
      _b_d4ec9f[73] = new byte[]{
         -14,
         79,
         81,
         115,
         115,
         86,
         44,
         55,
         17,
         103,
         -26,
         0,
         -47,
         115,
         -58,
         -67,
         -55,
         2,
         -24,
         -63,
         -110,
         -38,
         95,
         -51,
         -124,
         78,
         -11,
         20,
         -122,
         -8,
         3,
         -111,
         9,
         -51,
         4,
         -4,
         -110,
         -68,
         83,
         -112,
         -50,
         113,
         19,
         -115,
         37,
         -97,
         115,
         126,
         124,
         -33,
         102,
         39,
         58,
         31,
         -85,
         111,
         -123,
         81,
         -12,
         36,
         109,
         83,
         16,
         -76,
         -32,
         88
      };
      _b_d4ec9f[74] = new byte[]{
         34, 18, -39, -13, -124, -31, -12, 116, 70, 124, -50, 35, -16, -114, -18, -119, -23, -50, -63, -61, -78, 18, 118, -50, -91, -78
      };
      _b_d4ec9f[75] = new byte[]{
         86,
         87,
         -62,
         39,
         -56,
         94,
         58,
         -110,
         -62,
         -122,
         116,
         101,
         116,
         85,
         85,
         -10,
         108,
         41,
         122,
         -67,
         -58,
         -89,
         -84,
         -39,
         122,
         6,
         54,
         13,
         -102,
         17,
         -46,
         -95,
         33,
         32,
         65,
         -19
      };
   }

   private static void _str_chunk_7() {
      _b_d4ec9f[76] = new byte[]{
         79, -88, 13, -46, -54, 98, 2, -64, 92, -79, 35, -105, -17, -77, 124, 74, 39, -10, -31, -58, 110, 124, 121, -38, 120, -58, -17, 27, -58, -104, 61, -104
      };
      _b_d4ec9f[77] = new byte[]{106, 99, 107, 104, -12, 72, 1, 23, -1, -114, 103};
      _b_d4ec9f[78] = new byte[]{-26, -87, 55, -36, 102, -122, 87, -75, 47, 27, 107, -17, -116, -93};
      _b_d4ec9f[79] = new byte[]{-61, 106, -35, 55, 24, 84, -30, 82, 69, -106, -99, 11, -17, 121, -84, -65, -92, 54, -106, -27, -77, -7, 50, -28};
      _b_d4ec9f[80] = new byte[]{-115, -24, -109, -119, 13, -64, -18, -18, 86};
      _b_d4ec9f[81] = new byte[]{-86, -33, 95, -25, 38, -24, 55};
      _b_d4ec9f[82] = new byte[]{-71, -36, 19, 65, 110};
      _b_d4ec9f[83] = new byte[]{104, -40, 60, -82, -85, -29};
   }

   private void _native_api_36() {
      switch ((9721 * 9722 & 1) != 0 ? -1653334177 : 836253618) {
         case -1653334177:
            throw null;
         case 836253618:
            ConfigurationSection var1 = this.config.createSection(_str_7c1bef(0, 636874120));
            _jvm_bridge_61(
               _jvm_bridge_60(_jvm_bridge_59(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_7c1bef(1, -1144857210)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_7c1bef(2, 429692475))
            );
            var1.set(_str_7c1bef(3, -11305431), _jvm_bridge_62(ClanLevelMenu.Action.NONE));
            _jvm_bridge_65(
               _jvm_bridge_64(_jvm_bridge_63(new ItemBuilder(Material.TIPPED_ARROW), _str_7c1bef(4, 1563009660)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_7c1bef(5, 853619588))
            );
            var1.set(_str_7c1bef(6, -1866811738), _jvm_bridge_66(ClanLevelMenu.Action.RETURN));
            _jvm_bridge_67(new ItemBuilder(Material.AIR), var1.createSection(_str_7c1bef(7, 1987149991)));
            var1.set(_str_7c1bef(8, -733028017), _jvm_bridge_68(ClanLevelMenu.Action.NEXT));
            _jvm_bridge_69(new ItemBuilder(Material.AIR), var1.createSection(_str_7c1bef(9, -1442375027)));
            var1.set(_str_7c1bef(10, 199253195), _jvm_bridge_70(ClanLevelMenu.Action.BACK));
            ItemBuilder var10000 = _jvm_bridge_71(new ItemBuilder(Material.WRITABLE_BOOK), _str_7c1bef(11, -375967196));
            String[] var10001 = new String[-467050 + 467055];
            var10001[-9085997 + 9085997] = _str_7c1bef(12, 1332559051);
            var10001[239787678 ^ 239787679] = _str_7c1bef(13, 757393394);
            var10001[-74239699 + 74239701] = _str_7c1bef(14, -2097249776);
            var10001[-255344457 + 255344460] = _str_7c1bef(15, 1622533634);
            var10001[(171155438 ^ -171155434) + ((171155438 & -171155434) << 1)] = _str_7c1bef(16, -964483071);
            _jvm_bridge_74(_jvm_bridge_73(_jvm_bridge_72(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_7c1bef(17, -1537595174)));
            var1.set(_str_7c1bef(18, 974385846), _jvm_bridge_75(ClanLevelMenu.Action.NONE));
            var10000 = _jvm_bridge_76(new ItemBuilder(Material.CHEST), _str_7c1bef(19, -1679053035));
            var10001 = new String[-104548434 ^ -104548440];
            var10001[(169347082 ^ -169347082) + ((169347082 & -169347082) << 1)] = _str_7c1bef(20, 2040596423);
            var10001[-262140450 + 262140451] = _str_7c1bef(21, -545629322);
            var10001[1882217523 ^ 1882217521] = _str_7c1bef(22, -1120784522);
            var10001[(244131188 ^ -244131185) + ((244131188 & -244131185) << 1)] = _str_7c1bef(23, 319766093);
            var10001[-220631206 + 220631210] = _str_7c1bef(24, -255395183);
            var10001[(137096079 ^ -137096074) + ((137096079 & -137096074) << 1)] = _str_7c1bef(25, 1453360887);
            _jvm_bridge_79(_jvm_bridge_78(_jvm_bridge_77(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_7c1bef(26, 878181418)));
            var1.set(_str_7c1bef(27, -1976736122), _jvm_bridge_80(ClanLevelMenu.Action.OPEN_INVEST_ITEMS_MENU));
            var10000 = _jvm_bridge_81(new ItemBuilder(Material.BEACON), _str_7c1bef(28, 1810142650));
            var10001 = new String[(150681899 ^ -150681898) + ((150681899 & -150681898) << 1)];
            var10001[-132797598 + 132797598] = _str_7c1bef(29, -910247851);
            _jvm_bridge_84(_jvm_bridge_83(_jvm_bridge_82(var10000, var10001), Sound.UI_BUTTON_CLICK), var1.createSection(_str_7c1bef(30, -1351204921)));
            var1.set(_str_7c1bef(31, 222477428), _jvm_bridge_85(ClanLevelMenu.Action.NONE));
            ConfigurationSection var2 = this.config.createSection(_str_7c1bef(32, -484800073));
            var2.set(_str_7c1bef(33, 1087650011), _str_7c1bef(34, 648806929));
            var2.set(_str_7c1bef(35, -2074021744), _str_7c1bef(36, 439944395));
            var2.set(_str_7c1bef(37, -68003901), _str_7c1bef(38, 1506349286));
            var2.set(_str_7c1bef(39, 1065805558), _str_7c1bef(40, -1654757052));
            var2.set(_str_7c1bef(41, 1930969287), _str_7c1bef(42, -789774918));
            var2.set(_str_7c1bef(43, -1230714605), _str_7c1bef(44, 343803475));
            var2.set(_str_7c1bef(45, -365529959), _str_7c1bef(46, 1208151351));
            var2.set(_str_7c1bef(47, 702192536), _str_7c1bef(48, -1886139269));
            var2.set(_str_7c1bef(49, 1835800322), _str_7c1bef(50, -1021205447));
            var2.set(_str_7c1bef(51, -1594297110), _str_7c1bef(52, 112338428));
            _jvm_bridge_88(
               _jvm_bridge_87(_jvm_bridge_86(new ItemBuilder(Material.ARROW), _str_7c1bef(53, -460768701)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_7c1bef(54, 2051512387))
            );
            _jvm_bridge_91(
               _jvm_bridge_90(_jvm_bridge_89(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_7c1bef(1, -1144857210)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_7c1bef(55, -669100531))
            );
            _jvm_bridge_94(
               _jvm_bridge_93(_jvm_bridge_92(new ItemBuilder(Material.ARROW), _str_7c1bef(56, -1177018831)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_7c1bef(57, 531628946))
            );
            _jvm_bridge_97(
               _jvm_bridge_96(_jvm_bridge_95(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_7c1bef(1, -1144857210)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_7c1bef(58, -43736205))
            );
            return;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_37() {
      switch ((8728 * 8729 & 1) != 0 ? 1251135037 : 1404727465) {
         case 1251135037:
            throw null;
         case 1404727465:
            return _jvm_bridge_98(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('迊' ^ '辺'),
                           (char)(11981 ^ 11948),
                           (char)(28314 ^ 28413),
                           (char)('쌟' ^ '썺'),
                           (char)('잝' ^ '쟮'),
                           (char)('規' ^ '覡'),
                           (char)(20351 ^ 20241),
                           (char)('뼢' ^ '뽇'),
                           (char)('퍜' ^ '팤'),
                           (char)(30688 ^ 30612),
                           (char)(31046 ^ 31080),
                           (char)(14110 ^ 14203),
                           (char)(23732 ^ 23756),
                           (char)('먩' ^ '멀'),
                           (char)(23653 ^ 23574),
                           (char)('ꯧ' ^ 'ꮓ')
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_38() {
      switch ((9768 * 9769 & 1) != 0 ? 1436036215 : 1619579884) {
         case 1436036215:
            throw null;
         case 1619579884:
            return _jvm_bridge_99(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(18966 ^ 19046),
                           (char)('뚬' ^ '뛍'),
                           (char)('\ueb87' ^ '\uebe0'),
                           (char)(7643 ^ 7614),
                           (char)('ꞌ' ^ 'ꟿ'),
                           (char)('鰳' ^ '鰝'),
                           (char)('둷' ^ '됙'),
                           (char)(6697 ^ 6732),
                           (char)('\ue497' ^ '\ue4ef'),
                           (char)('눹' ^ '뉍'),
                           (char)(23635 ^ 23677),
                           (char)(29759 ^ 29777),
                           (char)(5554 ^ 5597),
                           (char)('뫄' ^ '몰'),
                           (char)('迍' ^ '迠'),
                           (char)('\ued22' ^ '\ued47'),
                           (char)('뼚' ^ '뽢'),
                           (char)('\udb64' ^ '\udb0d'),
                           (char)(7457 ^ 7506),
                           (char)('믻' ^ '뮏')
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_39() {
      switch ((3115 * 3116 & 1) != 0 ? -39207119 : 2095361843) {
         case -39207119:
            throw null;
         case 2095361843:
            return _jvm_bridge_100(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('蟳' ^ '螃'),
                           (char)('\udc98' ^ '\udcf9'),
                           (char)(23732 ^ 23763),
                           (char)('봔' ^ '뵱'),
                           (char)('닅' ^ '늶'),
                           (char)('蟡' ^ '蟏'),
                           (char)('\udfe4' ^ '\udf94'),
                           (char)('虇' ^ '蘵'),
                           (char)('윸' ^ '읝'),
                           (char)('\ue60b' ^ '\ue67d'),
                           (char)('껜' ^ '꺵'),
                           (char)('\udbdd' ^ '\udbb2'),
                           (char)('꺌' ^ '껹'),
                           (char)('룹' ^ '뢊'),
                           (char)('댴' ^ '댚'),
                           (char)(19257 ^ 19292),
                           (char)(13924 ^ 13852),
                           (char)('\uec23' ^ '\uec4a'),
                           (char)('징' ^ '즦'),
                           (char)(23291 ^ 23183)
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_40() {
      switch ((8176 * 8177 & 1) != 0 ? -2118634931 : -2128458858) {
         case -2128458858:
            return _jvm_bridge_101(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(9677 ^ 9661),
                           (char)(22861 ^ 22828),
                           (char)('넌' ^ '녫'),
                           (char)(19980 ^ 20073),
                           (char)('밝' ^ '뱮'),
                           (char)(6260 ^ 6234),
                           (char)(29222 ^ 29270),
                           (char)('끼' ^ '뀎'),
                           (char)(31587 ^ 31494),
                           (char)('썚' ^ '쌬'),
                           (char)(15483 ^ 15378),
                           (char)('者' ^ '聪'),
                           (char)('锐' ^ '镥'),
                           (char)(11134 ^ 11021),
                           (char)('녧' ^ '녉'),
                           (char)('벨' ^ '볆'),
                           (char)(11864 ^ 11831),
                           (char)('蠂' ^ '衶'),
                           (char)(4303 ^ 4322),
                           (char)(16844 ^ 16809),
                           (char)(25499 ^ 25571),
                           (char)(25139 ^ 25178),
                           (char)(7867 ^ 7880),
                           (char)('質' ^ '貞')
                        }
                     )
                  )
            );
         case -2118634931:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_41() {
      switch ((3272 * 3273 & 1) != 0 ? 238837481 : 469377902) {
         case 238837481:
            throw null;
         case 469377902:
            _jvm_bridge_102(this, _str_7c1bef(59, 1396464384), _str_7c1bef(60, 821437649));
            switch (!this.config.contains(_str_7c1bef(32, -484800073)) ? 77429341 : -265751835) {
               case 77429341:
                  this.config.createSection(_str_7c1bef(32, -484800073));
               case -265751835:
                  switch (!this.config.contains(_str_7c1bef(0, 636874120)) ? 1016511042 : -1034719617) {
                     case 1016511042:
                        this.config.createSection(_str_7c1bef(0, 636874120));
                     case -1034719617:
                        String var10001 = _str_7c1bef(61, -1764923092);
                        String[] var10002 = new String[-23261104 + 23261109];
                        var10002[-138726693 ^ -138726693] = _str_7c1bef(62, 1956282568);
                        var10002[1966331268 ^ 1966331269] = _str_7c1bef(63, -900446507);
                        var10002[-102390981 + 102390983] = _str_7c1bef(64, -1473530916);
                        var10002[(228949002 ^ -228948999) + ((228949002 & -228948999) << 1)] = _str_7c1bef(63, -900446507);
                        var10002[-1570401074 ^ -1570401078] = _str_7c1bef(65, 165784594);
                        _jvm_bridge_103(this, var10001, Arrays.asList(var10002));
                        switch (!this.config.contains(_str_7c1bef(54, 2051512387)) ? -955709377 : -2098143862) {
                           case -955709377:
                              _jvm_bridge_106(
                                 _jvm_bridge_105(_jvm_bridge_104(new ItemBuilder(Material.ARROW), _str_7c1bef(53, -460768701)), Sound.UI_BUTTON_CLICK),
                                 this.config.createSection(_str_7c1bef(54, 2051512387))
                              );
                           case -2098143862:
                              switch (!this.config.contains(_str_7c1bef(55, -669100531)) ? -1222724381 : 683883590) {
                                 case -1222724381:
                                    _jvm_bridge_109(
                                       _jvm_bridge_108(
                                          _jvm_bridge_107(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_7c1bef(1, -1144857210)), Sound.UI_BUTTON_CLICK
                                       ),
                                       this.config.createSection(_str_7c1bef(55, -669100531))
                                    );
                                 case 683883590:
                                    switch (!this.config.contains(_str_7c1bef(57, 531628946)) ? 647088648 : -1870243340) {
                                       case 647088648:
                                          _jvm_bridge_112(
                                             _jvm_bridge_111(
                                                _jvm_bridge_110(new ItemBuilder(Material.ARROW), _str_7c1bef(56, -1177018831)), Sound.UI_BUTTON_CLICK
                                             ),
                                             this.config.createSection(_str_7c1bef(57, 531628946))
                                          );
                                       case -1870243340:
                                          switch (!this.config.contains(_str_7c1bef(58, -43736205)) ? -227074905 : -1038857368) {
                                             case -227074905:
                                                _jvm_bridge_115(
                                                   _jvm_bridge_114(
                                                      _jvm_bridge_113(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_7c1bef(1, -1144857210)),
                                                      Sound.UI_BUTTON_CLICK
                                                   ),
                                                   this.config.createSection(_str_7c1bef(58, -43736205))
                                                );
                                             case -1038857368:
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
                           default:
                              throw null;
                        }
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

   private void _native_api_42() {
      switch ((3781 * 3782 & 1) != 0 ? -251532968 : -1991314915) {
         case -1991314915:
            _jvm_bridge_116(this.settingsConfig).values().forEach(_jvm_bridge_117(this));
            return;
         case -251532968:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((7571 * 7572 & 1) != 0 ? 20813616 : -533372509) {
         case -533372509:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(8048 ^ 7965),
                        (char)(18966 ^ 19059),
                        (char)(7819 ^ 7909),
                        (char)(22066 ^ 22087),
                        (char)('숇' ^ '숪'),
                        (char)('\ude3e' ^ '\ude4a'),
                        (char)(14047 ^ 14006),
                        (char)(22038 ^ 22114),
                        (char)(20893 ^ 20977),
                        (char)('졦' ^ '젃')
                     }
                  )
               );
         case 20813616:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanLevelMenu.Action, ItemBuilder>> _native_api_44() {
      switch ((7314 * 7315 & 1) != 0 ? -1139391771 : -2115916281) {
         case -2115916281:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(30284 ^ 30245),
                        (char)('쓼' ^ '쒒'),
                        (char)('驲' ^ '騄'),
                        (char)('鱡' ^ '鰄'),
                        (char)('\uda46' ^ '\uda28'),
                        (char)('\ueb78' ^ '\ueb0c'),
                        (char)('퇋' ^ '톤'),
                        (char)('\ud8dc' ^ '\ud8ae'),
                        (char)('邿' ^ '郆'),
                        (char)('鹈' ^ '鹥'),
                        (char)(26893 ^ 26980),
                        (char)(31349 ^ 31233),
                        (char)('꫱' ^ 'ꪔ'),
                        (char)(26369 ^ 26476),
                        (char)(20078 ^ 19997)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys((((78022553 ^ -78022553) + ((78022553 & -78022553) << 1)) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 1176187867 : 513325540) {
                  case 513325540:
                     return var2;
                  case 1176187867:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_118(var1.getConfigurationSection(var4));
                     ClanLevelMenu.Action var6 = _jvm_bridge_120(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)(14133 ^ 14107),
                                    (char)('萻' ^ '葚'),
                                    (char)(5657 ^ 5754),
                                    (char)(21570 ^ 21558),
                                    (char)('钜' ^ '铵'),
                                    (char)(8122 ^ 8149),
                                    (char)(26396 ^ 26482)
                                 }
                              ),
                           _jvm_bridge_119(ClanLevelMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_121(var6, var5));
                     switch (-1898904941) {
                        case -1898904941:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1139391771:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_45() {
      switch ((5510 * 5511 & 1) != 0 ? -35347437 : -960970994) {
         case -960970994:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('켊' ^ '콣'),
                        (char)(26317 ^ 26275),
                        (char)(15061 ^ 15011),
                        (char)(8815 ^ 8714),
                        (char)('譵' ^ '講'),
                        (char)(30032 ^ 29988),
                        (char)('됬' ^ '둃'),
                        (char)(26522 ^ 26600),
                        (char)('푣' ^ '퐚')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = -113774822 + 113774822;

            label44:
            while (true) {
               switch (var3 < var1.size() ? 1948614215 : 663612934) {
                  case 663612934:
                     return var2;
                  case 1948614215:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)('ꮎ' ^ 'ꮮ')}));
                     int var6 = (245536445 ^ -245536445) + ((245536445 & -245536445) << 1);

                     while (true) {
                        switch (var6 < (1577548063 ^ 1577548054) ? -890106143 : -2044299619) {
                           case -2044299619:
                              var3++;
                              switch (-1705856150) {
                                 case -1705856150:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           case -890106143:
                              int var7 = (-97238700 + 97238709) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (1710285242) {
                                 case 1710285242:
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
         case -35347437:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Integer, String> _native_api_46() {
      switch ((3998 * 3999 & 1) != 0 ? -1988279746 : 1183955046) {
         case -1988279746:
            throw null;
         case 1183955046:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('ꝭ' ^ 'ꜙ'),
                        (char)(26358 ^ 26265),
                        (char)(8902 ^ 8886),
                        (char)('ꡚ' ^ '꡷'),
                        (char)(13472 ^ 13516),
                        (char)(29822 ^ 29719),
                        (char)('\udda3' ^ '\uddcd'),
                        (char)('\ud935' ^ '\ud950'),
                        (char)('줱' ^ '쥂')
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys(((-216697903 + 216697903) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? -311856066 : -8951318) {
                  case -311856066:
                     String var4 = (String)var3.next();
                     Integer var5 = Integer.valueOf(var4);
                     var2.put(var5, _jvm_bridge_122(var1.getString(var4)));
                     switch (-1733031471) {
                        case -1733031471:
                           continue;
                        default:
                           throw null;
                     }
                  case -8951318:
                     return var2;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private Map<Integer, Integer> _native_api_47() {
      switch ((9532 * 9533 & 1) != 0 ? 461050153 : -406873798) {
         case -406873798:
            HashMap var1 = new HashMap();
            this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('Ꟙ' ^ 'Ꞩ'),
                        (char)(11528 ^ 11625),
                        (char)('퍮' ^ '팝'),
                        (char)(18868 ^ 18887),
                        (char)('딦' ^ '딋'),
                        (char)(31132 ^ 31212),
                        (char)('蕪' ^ '蔘'),
                        (char)('葯' ^ '萆'),
                        (char)('ꪧ' ^ '\uaac4'),
                        (char)(25142 ^ 25171)
                     }
                  )
               )
               .getKeys((((220323800 ^ -220323800) + ((220323800 & -220323800) << 1)) != 0))
               .forEach(_jvm_bridge_123(this, var1));
            return var1;
         case 461050153:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Integer, ItemStack> _native_api_48() {
      switch ((3320 * 3321 & 1) != 0 ? 1723672378 : -1256801809) {
         case -1256801809:
            HashMap var1 = new HashMap();
            this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('\udb82' ^ '\udbee'),
                        (char)(16588 ^ 16570),
                        (char)('혛' ^ '홷'),
                        (char)(5750 ^ 5723),
                        (char)(16532 ^ 16637),
                        (char)(17654 ^ 17538),
                        (char)(11604 ^ 11569),
                        (char)('ꏌ' ^ 'ꎡ'),
                        (char)(18044 ^ 17935)
                     }
                  )
               )
               .getKeys(((-257883758 + 257883758) != 0))
               .forEach(_jvm_bridge_124(this, var1));
            return var1;
         case 1723672378:
            throw null;
         default:
            throw null;
      }
   }

   private Map<Integer, ItemStack> _native_api_49() {
      switch ((4452 * 4453 & 1) != 0 ? 712657387 : 1841316863) {
         case 712657387:
            throw null;
         case 1841316863:
            HashMap var1 = new HashMap();
            this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)(4755 ^ 4863),
                        (char)('\uaa38' ^ '\uaa4e'),
                        (char)('꾟' ^ '꿳'),
                        (char)(16064 ^ 16109),
                        (char)('蒈' ^ '蓡'),
                        (char)(7192 ^ 7276),
                        (char)(6549 ^ 6640),
                        (char)(28318 ^ 28403),
                        (char)(24519 ^ 24500)
                     }
                  )
               )
               .getKeys(((1726865673 ^ 1726865673) != 0))
               .forEach(_jvm_bridge_125(this, var1));
            return var1;
         default:
            throw null;
      }
   }

   private void _native_api_50(HashMap var1, String var2) {
      switch ((8311 * 8312 & 1) != 0 ? 1969035143 : 416331650) {
         case 416331650:
            ItemStack var3 = _jvm_bridge_127(
               _jvm_bridge_126(
                  this.config
                     .getConfigurationSection(
                        new String(
                              new char[]{
                                 (char)(28594 ^ 28638),
                                 (char)('驳' ^ '騅'),
                                 (char)('붣' ^ '뷏'),
                                 (char)(12241 ^ 12284),
                                 (char)(32028 ^ 32117),
                                 (char)('\ue01c' ^ '\ue068'),
                                 (char)(19938 ^ 19847),
                                 (char)('茀' ^ '荭'),
                                 (char)(27500 ^ 27423),
                                 (char)(17836 ^ 17794)
                              }
                           )
                           + var2
                           + new String(
                              new char[]{
                                 (char)('쨛' ^ '쨵'),
                                 (char)(31250 ^ 31356),
                                 (char)(24262 ^ 24233),
                                 (char)(26411 ^ 26463),
                                 (char)(8974 ^ 8995),
                                 (char)('띯' ^ '뜟'),
                                 (char)(22525 ^ 22428),
                                 (char)('颈' ^ '飻'),
                                 (char)(8142 ^ 8125),
                                 (char)(21211 ^ 21182),
                                 (char)('\ue863' ^ '\ue807')
                              }
                           )
                     ),
                  (((179100181 ^ -179100181) + ((179100181 & -179100181) << 1)) != 0)
               )
            );
            var1.put(Integer.valueOf(var2), var3);
            return;
         case 1969035143:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_51(HashMap var1, String var2) {
      switch ((2599 * 2600 & 1) != 0 ? 1569183692 : -186582385) {
         case -186582385:
            ItemStack var3 = _jvm_bridge_129(
               _jvm_bridge_128(
                  this.config
                     .getConfigurationSection(
                        new String(
                              new char[]{
                                 (char)(16198 ^ 16170),
                                 (char)('ꕄ' ^ 'ꔲ'),
                                 (char)(19506 ^ 19550),
                                 (char)(6416 ^ 6461),
                                 (char)('\uec57' ^ '\uec3e'),
                                 (char)('얄' ^ '연'),
                                 (char)('ꮿ' ^ 'ꯚ'),
                                 (char)('茭' ^ '荀'),
                                 (char)(30397 ^ 30414),
                                 (char)(32585 ^ 32615)
                              }
                           )
                           + var2
                           + new String(
                              new char[]{
                                 (char)(31289 ^ 31255),
                                 (char)(6421 ^ 6501),
                                 (char)(18236 ^ 18269),
                                 (char)('뷰' ^ '붃'),
                                 (char)(26096 ^ 25987),
                                 (char)(17701 ^ 17728),
                                 (char)('툰' ^ '퉔')
                              }
                           )
                     ),
                  (((178655519 ^ -178655519) + ((178655519 & -178655519) << 1)) != 0)
               )
            );
            var1.put(Integer.valueOf(var2), var3);
            return;
         case 1569183692:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_52(HashMap var1, String var2) {
      switch ((8055 * 8056 & 1) != 0 ? 1017645283 : 2004484449) {
         case 1017645283:
            throw null;
         case 2004484449:
            int var3 = this.config
               .getInt(
                  new String(
                        new char[]{
                           (char)('莲' ^ '菂'),
                           (char)(24870 ^ 24903),
                           (char)('\ue477' ^ '\ue404'),
                           (char)(21374 ^ 21261),
                           (char)(23043 ^ 23086),
                           (char)(28105 ^ 28089),
                           (char)('즓' ^ '짡'),
                           (char)(16552 ^ 16577),
                           (char)('蚭' ^ '蛎'),
                           (char)(32578 ^ 32551),
                           (char)('閙' ^ '閷')
                        }
                     )
                     + var2
               );
            var1.put(Integer.valueOf(var2), var3);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_53(ClanSetting var1) {
      switch ((3626 * 3627 & 1) != 0 ? -2037765997 : 637926969) {
         case -2037765997:
            throw null;
         case 637926969:
            YamlConfiguration var10000 = this.config;
            int var2 = _jvm_bridge_130(var1);
            switch (!var10000.contains(_str_7c1bef(66, -273091368) + var2 + _str_7c1bef(67, 1299352858)) ? -1646408842 : -866658114) {
               case -1646408842:
                  ItemBuilder var7 = _jvm_bridge_131(new ItemBuilder(Material.CHEST_MINECART), _str_7c1bef(68, 592057496));
                  String[] var10001 = new String[(85577632 ^ -85577631) + ((85577632 & -85577631) << 1)];
                  var10001[-1691347879 ^ -1691347879] = _str_7c1bef(69, -2130248796);
                  ItemBuilder var8 = _jvm_bridge_132(var7, var10001);
                  var10001 = new String[742259611 ^ 742259610];
                  var10001[-54291793 + 54291793] = _str_7c1bef(1, -1144857210);
                  ItemBuilder var9 = _jvm_bridge_135(
                     _jvm_bridge_133(var8, var10001), _jvm_bridge_134(var1).toArray(new String[(73899598 ^ -73899598) + ((73899598 & -73899598) << 1)])
                  );
                  YamlConfiguration var21 = this.config;
                  var2 = _jvm_bridge_136(var1);
                  _jvm_bridge_137(var9, var21.createSection(_str_7c1bef(66, -273091368) + var2 + _str_7c1bef(67, 1299352858)));
               case -866658114:
                  var10000 = this.config;
                  var2 = _jvm_bridge_138(var1);
                  switch (!var10000.contains(_str_7c1bef(66, -273091368) + var2 + _str_7c1bef(70, 1725886871)) ? -1606560230 : 964935197) {
                     case -1606560230:
                        ItemBuilder var11 = _jvm_bridge_139(new ItemBuilder(Material.FURNACE_MINECART), _str_7c1bef(71, -996676401));
                        String[] var22 = new String[-19700141 + 19700142];
                        var22[(25090008 ^ -25090008) + ((25090008 & -25090008) << 1)] = _str_7c1bef(72, 1517285375);
                        ItemBuilder var12 = _jvm_bridge_140(var11, var22);
                        var22 = new String[-26340739 + 26340740];
                        var22[1584107608 ^ 1584107608] = _str_7c1bef(1, -1144857210);
                        ItemBuilder var13 = _jvm_bridge_141(var12, var22);
                        var22 = new String[-758047241 ^ -758047242];
                        var22[(260964665 ^ -260964665) + ((260964665 & -260964665) << 1)] = _str_7c1bef(73, 941973153);
                        ItemBuilder var14 = _jvm_bridge_142(var13, var22);
                        var22 = new String[-198088601 + 198088602];
                        var22[33514226 ^ 33514226] = _str_7c1bef(1, -1144857210);
                        ItemBuilder var15 = _jvm_bridge_145(
                           _jvm_bridge_143(var14, var22), _jvm_bridge_144(var1).toArray(new String[(218383453 ^ -218383453) + ((218383453 & -218383453) << 1)])
                        );
                        var22 = new String[(184676388 ^ -184676387) + ((184676388 & -184676387) << 1)];
                        var22[1910273287 ^ 1910273287] = _str_7c1bef(1, -1144857210);
                        ItemBuilder var16 = _jvm_bridge_146(var15, var22);
                        var22 = new String[-245077637 + 245077638];
                        var22[-2009650 + 2009650] = _str_7c1bef(74, -1711471759);
                        ItemBuilder var17 = _jvm_bridge_147(var16, var22);
                        var22 = new String[-139626650 + 139626651];
                        var22[-252363089 + 252363089] = _str_7c1bef(75, 2142651909);
                        ItemBuilder var18 = _jvm_bridge_148(var17, var22);
                        var22 = new String[(198001157 ^ -198001156) + ((198001157 & -198001156) << 1)];
                        var22[481909743 ^ 481909743] = _str_7c1bef(76, -577945858);
                        ItemBuilder var19 = _jvm_bridge_149(var18, var22);
                        YamlConfiguration var30 = this.config;
                        var2 = _jvm_bridge_150(var1);
                        _jvm_bridge_151(var19, var30.createSection(_str_7c1bef(66, -273091368) + var2 + _str_7c1bef(70, 1725886871)));
                     case 964935197:
                        var2 = _jvm_bridge_152(var1);
                        _jvm_bridge_154(this, _str_7c1bef(77, -1285901173) + var2, _jvm_bridge_153(var1));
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
   }

   private static Consumer _jvm_bridge_54(ClanLevelMenuConfig var0) {
      return var1 -> this._native_api_53(var1);
   }

   private static Consumer _jvm_bridge_55(ClanLevelMenuConfig var0, HashMap var1) {
      return var2 -> this._native_api_52(var1, var2);
   }

   private static Consumer _jvm_bridge_56(ClanLevelMenuConfig var0, HashMap var1) {
      return var2 -> this._native_api_51(var1, var2);
   }

   private static Consumer _jvm_bridge_57(ClanLevelMenuConfig var0, HashMap var1) {
      return var2 -> this._native_api_50(var1, var2);
   }

   private static void _native_clinit_58() {
      _c_5129fc = new String[84];
      _b_d4ec9f = new byte[84][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _sec_e0e81e();
   }

   private static ItemBuilder _jvm_bridge_59(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_60(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_61(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_62(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_63(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_64(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_65(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_66(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_67(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_68(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_69(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_70(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_71(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_72(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_73(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_74(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_75(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_76(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_77(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_78(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_79(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_80(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_81(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_82(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_83(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_84(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_85(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_86(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_87(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_88(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_89(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_90(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_91(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_92(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_93(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_94(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_95(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_96(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_97(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_98(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_99(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_100(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_101(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static void _jvm_bridge_102(ClanLevelMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_103(ClanLevelMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_104(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_105(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_106(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_107(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_108(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_109(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_110(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_111(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_112(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_113(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_114(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_115(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static NavigableMap _jvm_bridge_116(ClanSettingsConfig var0) {
      return var0.getSettings();
   }

   private static Consumer _jvm_bridge_117(ClanLevelMenuConfig var0) {
      return _lambda_bridge_19(var0);
   }

   private static ItemBuilder _jvm_bridge_118(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_119(ClanLevelMenu.Action var0) {
      return var0.name();
   }

   private static ClanLevelMenu.Action _jvm_bridge_120(String var0) {
      return ClanLevelMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_121(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }

   private static String _jvm_bridge_122(String var0) {
      return ColorParser.parse(var0);
   }

   private static Consumer _jvm_bridge_123(ClanLevelMenuConfig var0, HashMap var1) {
      return _lambda_bridge_20(var0, var1);
   }

   private static Consumer _jvm_bridge_124(ClanLevelMenuConfig var0, HashMap var1) {
      return _lambda_bridge_21(var0, var1);
   }

   private static Consumer _jvm_bridge_125(ClanLevelMenuConfig var0, HashMap var1) {
      return _lambda_bridge_22(var0, var1);
   }

   private static ItemBuilder _jvm_bridge_126(ConfigurationSection var0, boolean var1) {
      return ItemBuilder.fromConfigParseColor(var0, var1);
   }

   private static ItemStack _jvm_bridge_127(ItemBuilder var0) {
      return var0.build();
   }

   private static ItemBuilder _jvm_bridge_128(ConfigurationSection var0, boolean var1) {
      return ItemBuilder.fromConfigParseColor(var0, var1);
   }

   private static ItemStack _jvm_bridge_129(ItemBuilder var0) {
      return var0.build();
   }

   private static int _jvm_bridge_130(ClanSetting var0) {
      return var0.lvl();
   }

   private static ItemBuilder _jvm_bridge_131(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_132(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_133(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static List _jvm_bridge_134(ClanSetting var0) {
      return var0.message();
   }

   private static ItemBuilder _jvm_bridge_135(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static int _jvm_bridge_136(ClanSetting var0) {
      return var0.lvl();
   }

   private static ItemBuilder _jvm_bridge_137(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static int _jvm_bridge_138(ClanSetting var0) {
      return var0.lvl();
   }

   private static ItemBuilder _jvm_bridge_139(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_140(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_141(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_142(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_143(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static List _jvm_bridge_144(ClanSetting var0) {
      return var0.message();
   }

   private static ItemBuilder _jvm_bridge_145(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_146(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_147(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_148(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static ItemBuilder _jvm_bridge_149(ItemBuilder var0, String[] var1) {
      return var0.addLore(var1);
   }

   private static int _jvm_bridge_150(ClanSetting var0) {
      return var0.lvl();
   }

   private static ItemBuilder _jvm_bridge_151(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static int _jvm_bridge_152(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_153(ClanSetting var0) {
      return var0.passPrice();
   }

   private static void _jvm_bridge_154(ClanLevelMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }
}
