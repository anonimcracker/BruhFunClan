package t.me.bruhstudio.bruhfunclan.configuration.menu;

import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.arial.api.clan.ClanPermission;
import me.arial.api.configuration.Config;
import me.arial.util.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.menu.ClanMainMenu;
import t.me.bruhstudio.bruhfunclan.menu.ClanMemberMenu;

public class ClanMemberMenuConfig extends Config {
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
   private static String[] _c_3c5096;
   private static byte[][] _b_d91503;

   public ClanMemberMenuConfig(Plugin var1) {
      String var2 = File.separator;
      super(
         var1,
         new String(new char[]{(char)(32370 ^ 32287), (char)(6990 ^ 6955), (char)(32175 ^ 32193), (char)(21736 ^ 21661)})
            + var2
            + new String(
               new char[]{
                  (char)('\ue6e3' ^ '\ue6ae'),
                  (char)('간' ^ '걡'),
                  (char)(8997 ^ 9032),
                  (char)('멯' ^ '먍'),
                  (char)('쭤' ^ '쬁'),
                  (char)('뗍' ^ '떿'),
                  (char)(31987 ^ 31934),
                  (char)('\ue8de' ^ '\ue8bb'),
                  (char)('\udaea' ^ '\uda84'),
                  (char)('훉' ^ '횼')
               }
            )
      );
   }

   @Override
   protected void onFirstLoad() {
      this._native_api_32();
   }

   @Override
   protected void checkDefault() {
      this._native_api_33();
   }

   public ItemBuilder getNextPageExist() {
      return this._native_api_34();
   }

   public ItemBuilder getNextPageNotExist() {
      return this._native_api_35();
   }

   public ItemBuilder getPreviousPageExist() {
      return this._native_api_36();
   }

   public ItemBuilder getPreviousPageNotExist() {
      return this._native_api_37();
   }

   public String getMenuTitle() {
      return this._native_api_38();
   }

   public Map<String, Pair<ClanMemberMenu.Action, ItemBuilder>> getItemMap() {
      return this._native_api_39();
   }

   public Map<Integer, String> getInventoryItemSlotsMap() {
      return this._native_api_40();
   }

   public String getPermissionState(boolean var1) {
      return this._native_api_41(var1);
   }

   public String getPermissionStateSelected(boolean var1) {
      return this._native_api_42(var1);
   }

   public String getPermissionLineBase() {
      return this._native_api_43();
   }

   public String getPermissionLineSelected() {
      return this._native_api_44();
   }

   public String homeLineName() {
      return this._native_api_45();
   }

   public String homeLineNameSelected() {
      return this._native_api_46();
   }

   public String getMemberItemName() {
      return this._native_api_47();
   }

   public List<String> getMemberItemLore() {
      return this._native_api_48();
   }

   public List<String> getMemberItemOwnerLore() {
      return this._native_api_49();
   }

   public EnumMap<ClanPermission, String> getPermissionNames() {
      return this._native_api_50();
   }

   private static void _sec_c61359() {
   }

   static {
      _native_clinit_51();
   }

   private static String _str_92e245(int var0, int var1) {
      String var2 = _c_3c5096[var0];
      switch (var2 != null ? -2098759610 : 1544296222) {
         case -2098759610:
            return var2;
         case 1544296222:
            byte[] var3 = _b_d91503[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               59,
               -39,
               -111,
               -111,
               -68,
               21,
               85,
               113,
               99,
               55,
               -61,
               -48,
               -95,
               -37,
               87,
               104,
               -60,
               60,
               -39,
               47,
               -94,
               -102,
               68,
               95,
               -89,
               -3,
               107,
               -64,
               -86,
               -53,
               22,
               -43
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1217053505 : -1918342407) {
                  case -1918342407:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3c5096[var0] = var7;
                     return var7;
                  case 1217053505:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (213931513) {
                        case 213931513:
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
      _b_d91503[0] = new byte[]{-84, -87, 15, -85, 44, 127, -46, 92, -28, 4, 66, -5, 58, -88, -52};
      _b_d91503[1] = new byte[]{-90};
      _b_d91503[2] = new byte[]{94};
      _b_d91503[3] = new byte[]{-16, -106, -79, 119, 91, 29, 123, -102};
      _b_d91503[4] = new byte[]{-118, -79, 122, 36, -5, -2, -65, -42, 36, -44, 41, 116, -25, 7, -67, -61, -126, -29, 51, -121};
      _b_d91503[5] = new byte[]{-61};
      _b_d91503[6] = new byte[]{-66, 3, 91, 24, 31, -120, -111, -11};
      _b_d91503[7] = new byte[]{45};
      _b_d91503[8] = new byte[]{-79, -6, -83, 92, 12, 113, 103, -79};
      _b_d91503[9] = new byte[]{-5};
      _b_d91503[10] = new byte[]{68, 57, 61, -125, -11, -78, -9, 110};
      _b_d91503[11] = new byte[]{
         -108,
         117,
         -60,
         -93,
         -27,
         52,
         0,
         87,
         58,
         25,
         -105,
         -64,
         -7,
         -49,
         3,
         114,
         -99,
         22,
         -115,
         51,
         11,
         -47,
         64,
         29,
         -84,
         -74,
         110,
         -125,
         -109,
         -127,
         46,
         -106,
         10,
         -110,
         -110,
         -46,
         -123
      };
      _b_d91503[12] = new byte[]{-119, 63, -119, -63, 13, -68, 68, 33, -39, -60, -110, -128, 27, 53, 91, 41};
      _b_d91503[13] = new byte[]{-14, 11, -64, -93, 118, -120, 13, 67, -94, -16, -37, -23, 119, 28, 76, 90, 5, -26, -100, 12};
      _b_d91503[14] = new byte[]{
         -54,
         -71,
         -79,
         -10,
         -70,
         -61,
         117,
         60,
         100,
         -43,
         -30,
         -93,
         -90,
         57,
         118,
         19,
         -62,
         -29,
         -7,
         103,
         -92,
         67,
         -108,
         118,
         -15,
         122,
         25,
         -23,
         -3,
         77,
         86,
         -3,
         81,
         95,
         -39,
         -72,
         -19,
         -110,
         46
      };
   }

   private static void _str_chunk_1() {
      _b_d91503[15] = new byte[]{2, 78, 81, -18, -122, -51, -126, 25, 79, -73, 13, -91, -99, 94, -34, 23, -11, -93, 13, 65};
      _b_d91503[16] = new byte[]{78, 80, 103, 72, -54, -45, -76, -65, 3, -87, 59, 3, -47, 64, -24, -70, -82, -96, 101, -10, -33, 27, -90, -105};
      _b_d91503[17] = new byte[]{51, 33, -85, 34, -83, -5, 110, -58, 116, -60, -90, 96, -72, 43, 122, -104};
      _b_d91503[18] = new byte[]{
         77,
         -128,
         67,
         67,
         60,
         -63,
         -121,
         -118,
         -29,
         -23,
         17,
         36,
         32,
         62,
         -123,
         -102,
         68,
         -30,
         10,
         -19,
         35,
         120,
         102,
         -49,
         67,
         67,
         -36,
         80,
         71,
         116,
         -104,
         69,
         -40,
         103,
         43
      };
      _b_d91503[19] = new byte[]{
         -128,
         102,
         -72,
         -17,
         -15,
         35,
         124,
         43,
         47,
         51,
         -22,
         -122,
         -20,
         -19,
         126,
         59,
         -119,
         4,
         -15,
         76,
         -18,
         -98,
         108,
         63,
         -21,
         -6,
         -78,
         -16,
         -78,
         -110,
         111,
         -28,
         22,
         -127,
         -43,
         -96,
         -103,
         77,
         23,
         64,
         70,
         110,
         -77,
         -31,
         -119,
         -125,
         18
      };
      _b_d91503[20] = new byte[]{
         120,
         109,
         -14,
         6,
         9,
         40,
         54,
         -61,
         -42,
         4,
         -96,
         97,
         20,
         -29,
         53,
         -28,
         112,
         61,
         -69,
         -96,
         -25,
         -56,
         118,
         -116,
         119,
         -81,
         90,
         18,
         74,
         -104,
         27,
         6,
         -30,
         122,
         -14,
         35,
         9,
         38,
         54,
         -59,
         -41,
         63
      };
      _b_d91503[21] = new byte[]{
         13,
         19,
         42,
         -88,
         124,
         93,
         -18,
         105,
         -94,
         69,
         121,
         -9,
         96,
         -86,
         28,
         29,
         105,
         17,
         2,
         90,
         5,
         -73,
         -99,
         42,
         7,
         -48,
         -67,
         -75,
         2,
         -26,
         -56,
         80,
         -5,
         -98,
         42,
         -113,
         124,
         88,
         -18,
         105,
         -93,
         122
      };
      _b_d91503[22] = new byte[]{
         -4,
         -45,
         98,
         -54,
         -115,
         -99,
         -90,
         11,
         83,
         -123,
         49,
         -107,
         -111,
         106,
         84,
         127,
         -102,
         -48,
         122,
         56,
         -10,
         118,
         -29,
         72,
         -2,
         16,
         -14,
         -42,
         -54,
         -42,
         -28,
         -111,
         11,
         99,
         98,
         -26,
         -116,
         -87,
         -89,
         52,
         82,
         -73,
         48,
         -81,
         -112,
         92,
         -92,
         31,
         -11,
         -67
      };
   }

   private static void _str_chunk_2() {
      _b_d91503[23] = new byte[]{
         85,
         -84,
         92,
         103,
         37,
         -41,
         -104,
         -90,
         -6,
         -12,
         14,
         5,
         57,
         41,
         -101,
         -125,
         93,
         -2,
         20,
         -2,
         58,
         106,
         -119,
         -122,
         62,
         61,
         -89,
         37,
         -62,
         89,
         -70,
         108,
         -61,
         75,
         55,
         40,
         68,
         -121,
         -11,
         -55,
         -86
      };
      _b_d91503[24] = new byte[]{
         -119,
         13,
         -107,
         -124,
         -7,
         118,
         81,
         67,
         39,
         103,
         -57,
         -31,
         -27,
         -120,
         82,
         106,
         -128,
         111,
         -36,
         39,
         -25,
         -11,
         -80,
         4,
         -80,
         -49,
         56,
         -102,
         -114,
         -7,
         67,
         -114,
         45,
         -22,
         -8,
         -53,
         -112,
         38,
         59,
         43,
         73,
         4,
         -91
      };
      _b_d91503[25] = new byte[]{
         -64,
         -98,
         -49,
         39,
         -79,
         -35,
         11,
         -25,
         110,
         -9,
         -100,
         126,
         -83,
         39,
         -7,
         -107,
         -102,
         -99,
         -48,
         -45,
         -49,
         59,
         75,
         -94,
         -8,
         93,
         88,
         60,
         -49,
         107,
         34,
         41,
         88,
         121,
         -83
      };
      _b_d91503[26] = new byte[]{
         60,
         69,
         4,
         124,
         77,
         10,
         -64,
         -113,
         -110,
         39,
         87,
         17,
         81,
         -14,
         -61,
         -86,
         -59,
         70,
         29,
         -79,
         54,
         -32,
         -125,
         -64,
         3,
         -122,
         -112,
         94,
         55,
         64,
         -125,
         42,
         -54,
         -62,
         4,
         104,
         76,
         53
      };
      _b_d91503[27] = new byte[]{
         -98, 16, 127, -64, -17, 86, -69, 57, 48, 117, 45, -112, -13, -89, -72, 20, 103, 18, 83, 15, -108, -76, -57, 126, -88, -45, -26, -32, -111
      };
      _b_d91503[28] = new byte[]{
         83,
         -78,
         -73,
         31,
         34,
         -4,
         114,
         -32,
         -3,
         -34,
         -27,
         123,
         63,
         60,
         112,
         -9,
         91,
         -25,
         -1,
         -114,
         61,
         68,
         99,
         -62,
         -55,
         112,
         29,
         1,
         81,
         71,
         86,
         20,
         -51,
         85,
         -37,
         -96,
         34,
         -10,
         115,
         -46,
         -3,
         -44
      };
      _b_d91503[29] = new byte[]{
         23,
         -115,
         -15,
         -66,
         102,
         -61,
         53,
         127,
         -72,
         -37,
         -94,
         -31,
         122,
         52,
         -57,
         11,
         113,
         -114,
         -23,
         76,
         24,
         41,
         70,
         60,
         29,
         -66,
         10,
         -16,
         113,
         47,
         118,
         -42,
         -32,
         59,
         -16,
         -96,
         102,
         -53,
         53,
         122,
         -71,
         -18,
         -93,
         -35,
         123,
         10
      };
   }

   private static void _str_chunk_3() {
      _b_d91503[30] = new byte[]{
         -124,
         -105,
         38,
         -37,
         -11,
         -44,
         -29,
         37,
         42,
         -2,
         117,
         -121,
         -23,
         46,
         16,
         109,
         -17,
         101,
         110,
         64,
         -21,
         88,
         -13,
         58,
         -18,
         57,
         -36,
         -85,
         -29,
         0,
         -96,
         -117,
         114,
         25,
         -42,
         -107,
         -94,
         -68,
         -126,
         117,
         120
      };
      _b_d91503[31] = new byte[]{
         -104,
         -15,
         16,
         116,
         -23,
         -78,
         -44,
         -78,
         54,
         -99,
         67,
         37,
         -11,
         72,
         38,
         -49,
         -5,
         -13,
         51,
         -120,
         -105,
         85,
         -88,
         -8,
         -100,
         50,
         -120,
         102,
         -92,
         4,
         -2,
         -126,
         111,
         65,
         16,
         86,
         -24,
         -120
      };
      _b_d91503[32] = new byte[]{16, -82, -22, 101, -114, 116, 47, -127, 87, 75, -25, 58, -114, -88, 42, -108, -79, 87, -75, -59};
      _b_d91503[33] = new byte[]{47, 41, -125, 63, 94, 52};
      _b_d91503[34] = new byte[]{9, 77, 90, -96, -105, -105, -97, 68, 78, -88, 87, -1, -105, 75, -102, 81, -88, -93, 15};
      _b_d91503[35] = new byte[]{-77, 42, 50, -14, -62, 48, -9, 13};
      _b_d91503[36] = new byte[]{
         -33, -97, -56, -100, 65, 69, 13, 120, -104, 122, -59, -61, 65, -103, 8, 109, 125, 108, -105, 35, 83, -38, 27, 90, 87, -16, 57, -59, 77
      };
      _b_d91503[37] = new byte[]{50, 78, 41, 54, -14, 49, 34, 32, -4, -27, 67, 12};
      _b_d91503[38] = new byte[]{
         112, -44, 56, -33, -18, 14, -3, 59, 55, 49, 53, -128, -18, -46, -8, 46, -46, 39, 103, 96, -4, -111, -21, 25, -8, -69, -34, -116
      };
      _b_d91503[39] = new byte[]{-97, 87, 95, -14, 93, 42, 93, -28, 84, 9, -44, -77, 66, 105};
      _b_d91503[40] = new byte[]{12, -69, -82, 27, -110, 97, 107, -1, 75, 94, -93, 91, -113, -78, 127, -95, -31, 90, -25, -83};
      _b_d91503[41] = new byte[]{
         127,
         113,
         118,
         6,
         66,
         -86,
         117,
         8,
         100,
         -38,
         -85,
         -80,
         -80,
         55,
         59,
         14,
         -56,
         -4,
         -78,
         71,
         -83,
         96,
         100,
         108,
         -27,
         71,
         30,
         -84,
         -70,
         57,
         122,
         -81,
         42,
         47,
         -5,
         -10,
         -127,
         -7,
         36,
         25,
         117,
         -51,
         -29
      };
   }

   private static void _str_chunk_4() {
      _b_d91503[42] = new byte[]{81, 71, 29, 86, -49, -99, -40, -78, 22, -94, 16, 22, -46, 78, -52, -20, -83, -94, 75, -32, -37, 21, -33, -111};
      _b_d91503[43] = new byte[]{
         -38,
         -14,
         -59,
         -61,
         -25,
         127,
         -59,
         -45,
         -127,
         13,
         16,
         110,
         11,
         -8,
         -110,
         -41,
         106,
         25,
         1,
         -68,
         11,
         -79,
         -97,
         -10,
         69,
         -111,
         -69,
         54,
         77,
         -92,
         -48,
         124,
         -114,
         -2,
         78,
         46,
         8,
         54,
         -116,
         -45,
         -5,
         14,
         1,
         125,
         18,
         -12,
         -60
      };
      _b_d91503[44] = new byte[]{66, -37, -116, -102, -128, 20, 76, 113, 23, 119, -35, -33, -35, -45};
      _b_d91503[45] = new byte[]{
         -119,
         126,
         84,
         -97,
         -76,
         -91,
         -93,
         99,
         39,
         18,
         52,
         -5,
         -27,
         -2,
         -96,
         71,
         -128,
         18,
         47,
         63,
         -25,
         -120,
         67,
         31,
         -114,
         -67,
         -4,
         112,
         -18,
         -17,
         -31,
         -5,
         127,
         -11,
         -106,
         36,
         64,
         -22,
         31,
         -124,
         -88,
         -55,
         -123,
         45,
         80,
         110,
         74,
         -40,
         117,
         -36,
         -101,
         -51,
         91,
         99,
         16,
         -68,
         90,
         2,
         34,
         15,
         77,
         47,
         80,
         49,
         -54,
         108
      };
      _b_d91503[46] = new byte[]{-85, 100, -20, -58, 105, -85, 44, 45, -2, -56, -67, -125, 52, 108, 106, 41, 89, -126, -84, 126, 46, 45, 48};
      _b_d91503[47] = new byte[]{
         -62,
         -35,
         -69,
         92,
         -1,
         80,
         -69,
         76,
         109,
         -48,
         -37,
         54,
         -82,
         5,
         79,
         -114,
         -53,
         -26,
         -63,
         -62,
         -84,
         127,
         93,
         -114,
         88,
         72,
         30,
         67,
         -59,
         -114,
         14,
         50,
         52,
         2,
         -119,
         126,
         67,
         85,
         -11,
         77,
         -47,
         55,
         84,
         -19,
         31,
         -45,
         -6,
         30,
         61,
         63,
         43,
         92,
         88,
         -113,
         -23,
         126,
         21,
         -15,
         -48,
         -32,
         28,
         -63,
         -80,
         -39,
         -105,
         -56,
         56,
         -74,
         6,
         85
      };
      _b_d91503[48] = new byte[]{-20, -82, 126, 6, 99, 117, -6, -19, -83, 64, 44, 11, 117, -88, -72, -8};
      _b_d91503[49] = new byte[]{
         53,
         52,
         -77,
         -93,
         -28,
         -93,
         77,
         31,
         46,
         -97,
         -27,
         -73,
         -5,
         100,
         72,
         22,
         -108,
         -61,
         -122,
         15,
         -41,
         102,
         91,
         104,
         -86,
         87,
         126,
         -74,
         -5,
         116,
         29,
         -99,
         125,
         98,
         -123,
         -29,
         -79
      };
   }

   private static void _str_chunk_5() {
      _b_d91503[50] = new byte[]{47, -3, -49, 74, -96, 38, 75, -95, 110, 19, -99, 71, -76, -11, 22, -76};
      _b_d91503[51] = new byte[]{
         -3,
         44,
         93,
         37,
         124,
         -90,
         -97,
         -117,
         -93,
         -124,
         9,
         42,
         97,
         104,
         -99,
         -110,
         4,
         -113,
         19,
         -43,
         98,
         41,
         -114,
         -91,
         103,
         78,
         -95,
         58,
         106,
         120,
         -36,
         47,
         -5,
         106
      };
      _b_d91503[52] = new byte[]{
         71,
         6,
         -27,
         114,
         54,
         54,
         33,
         -111,
         25,
         -88,
         80,
         -127,
         -37,
         -78,
         104,
         -60,
         38,
         84,
         -4,
         -126,
         122,
         -13,
         80,
         -14,
         127,
         -107,
         67,
         -100,
         32,
         -64,
         98,
         20,
         -79,
         -40,
         -27,
         90
      };
      _b_d91503[53] = new byte[]{
         -40,
         -43,
         -38,
         -108,
         -87,
         -27,
         30,
         115,
         -122,
         123,
         111,
         99,
         68,
         97,
         112,
         38,
         -76,
         -122,
         -1,
         96,
         -24,
         33,
         93,
         16,
         -18,
         -73,
         32,
         -23,
         -65,
         28,
         93,
         -5,
         47,
         52,
         -38,
         -70,
         -87,
         -62,
         30,
         87,
         119,
         -46
      };
      _b_d91503[54] = new byte[]{
         -57,
         47,
         20,
         10,
         -74,
         31,
         -48,
         -19,
         -110,
         -12,
         -2,
         -71,
         29,
         63,
         34,
         78,
         41,
         -127,
         -84,
         -1,
         -32,
         -38,
         -90,
         -113,
         -63,
         -67,
         -117,
         16,
         -51,
         -118,
         -52,
         4,
         99,
         -104,
         72,
         -79,
         -74,
         55,
         -47,
         -16,
         105,
         18,
         -74,
         0,
         -60,
         -102,
         -126,
         -72,
         -82,
         124,
         62,
         -1,
         -56
      };
      _b_d91503[55] = new byte[]{53, -83, -15, 81, -70, 118, 117, -70, 116, 67, -93, 92, -82, -91, 40, -81, -118, 66, -93, -29, -92, -7};
      _b_d91503[56] = new byte[]{
         122,
         -40,
         -121,
         -55,
         11,
         -49,
         67,
         6,
         -44,
         -32,
         -44,
         -109,
         -26,
         105,
         43,
         123,
         24,
         -114,
         -81,
         60,
         120,
         40,
         50,
         -68,
         16,
         39,
         125,
         -65,
         29,
         28,
         0,
         -93,
         -115,
         57,
         119,
         -126,
         100,
         -89,
         45,
         98,
         -65,
         -123,
         -72,
         -62,
         77,
         105,
         40
      };
      _b_d91503[57] = new byte[]{-12, -16, -1, 64, -123, -31, 58, -107, 91, -1, -84, 54, -104, 46, -56};
      _b_d91503[58] = new byte[]{-21, 74, -119, 99, 44, -105, 74, -126, -78, -92};
      _b_d91503[59] = new byte[]{-14, 117, 110, 3, 117, -109, -86, -27, 64, 33, -55, -102, -44, -116, 22, 30, -77, 107, -101, 99, -98};
   }

   private static void _str_chunk_6() {
      _b_d91503[60] = new byte[]{57, 18, 15, -66, -71, -60, -46, 73, 113};
      _b_d91503[61] = new byte[]{-28, 61, 22, 93, 99, -15, -46, -67, -74, -45, 68, 28, 126, 63, -48, -92, 27};
      _b_d91503[62] = new byte[]{-36, -10, 86, -65, 76, 58, -110, 95, -109, 24, 4, -2, 81, -12, -112, 70, 35};
      _b_d91503[63] = new byte[]{-108, -124, -100, 1, 30, 72, 88, -31, -63, 106, -50, 64, 3, -122, 90, -8, 103};
      _b_d91503[64] = new byte[]{-100, -60, -16, 99, 27, 8, 52, -125, -60, 42, -94, 34, 6, -58, 54, -102, 99};
      _b_d91503[65] = new byte[]{53, -7, 5, -121, -15, 32, -54, 107, 34, 76, 90, -57, -11, -22};
      _b_d91503[66] = new byte[]{-96, 90, 79, 109, 63, -110, -33, -115, -8, -95, 12, 34, 38, 80, -119, -124, 17, -72, 18, -45, 59, 13, -100, -81};
      _b_d91503[67] = new byte[]{76, 64, -128, -45, -120, -98, 82, 49, 73};
      _b_d91503[68] = new byte[]{-67, -19, -82, -83, 117, 44, 105};
      _b_d91503[69] = new byte[]{-56, 17, -25, 11, 91};
      _b_d91503[70] = new byte[]{72, -15, 41, -27, -49, 60};
   }

   private void _native_api_32() {
      switch ((6819 * 6820 & 1) != 0 ? -862186871 : -2145516045) {
         case -2145516045:
            ConfigurationSection var1 = this.config.createSection(_str_92e245(0, 1609047806));
            _jvm_bridge_54(
               _jvm_bridge_53(_jvm_bridge_52(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_92e245(1, -1043272771)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_92e245(2, 1669978173))
            );
            var1.set(_str_92e245(3, -2059312749), _jvm_bridge_55(ClanMemberMenu.Action.NONE));
            _jvm_bridge_58(
               _jvm_bridge_57(_jvm_bridge_56(new ItemBuilder(Material.SPECTRAL_ARROW), _str_92e245(4, 658202263)), Sound.UI_BUTTON_CLICK),
               var1.createSection(_str_92e245(5, 1223851690))
            );
            var1.set(_str_92e245(6, -357829417), _jvm_bridge_59(ClanMemberMenu.Action.RETURN));
            _jvm_bridge_60(new ItemBuilder(Material.AIR), var1.createSection(_str_92e245(7, 207877720)));
            var1.set(_str_92e245(8, -1369633340), _jvm_bridge_61(ClanMemberMenu.Action.NEXT));
            _jvm_bridge_62(new ItemBuilder(Material.AIR), var1.createSection(_str_92e245(9, -803933822)));
            var1.set(_str_92e245(10, 1909313085), _jvm_bridge_63(ClanMemberMenu.Action.BACK));
            _jvm_bridge_66(
               _jvm_bridge_65(_jvm_bridge_64(new ItemBuilder(Material.ARROW), _str_92e245(11, -1819960695)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_92e245(12, 897550274))
            );
            _jvm_bridge_69(
               _jvm_bridge_68(_jvm_bridge_67(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_92e245(1, -1043272771)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_92e245(13, 1463202745))
            );
            _jvm_bridge_72(
               _jvm_bridge_71(_jvm_bridge_70(new ItemBuilder(Material.ARROW), _str_92e245(14, -118466857)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_92e245(15, 447215177))
            );
            _jvm_bridge_75(
               _jvm_bridge_74(_jvm_bridge_73(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_92e245(1, -1043272771)), Sound.UI_BUTTON_CLICK),
               this.config.createSection(_str_92e245(16, -1131288571))
            );
            return;
         case -862186871:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_33() {
      switch ((4746 * 4747 & 1) != 0 ? 1685508797 : 1431758922) {
         case 1431758922:
            ClanPermission[] var1 = _jvm_bridge_76();
            int var2 = var1.length;
            int var3 = -216807068 + 216807068;

            while (true) {
               switch (var3 < var2 ? 1342436761 : 1112626593) {
                  case 1112626593:
                     _jvm_bridge_109(this, _str_92e245(32, -1727458725), _str_92e245(33, 985829682));
                     _jvm_bridge_110(this, _str_92e245(34, 1555689794), _str_92e245(35, -25980754));
                     _jvm_bridge_111(this, _str_92e245(36, 1613439892), _str_92e245(37, -2115767249));
                     _jvm_bridge_112(this, _str_92e245(38, 601581627), _str_92e245(39, 1167454082));
                     _jvm_bridge_113(this, _str_92e245(40, -414382265), _str_92e245(41, 151363426));
                     _jvm_bridge_114(this, _str_92e245(42, -1426130150), _str_92e245(43, -860468537));
                     _jvm_bridge_115(this, _str_92e245(44, 1852861713), _str_92e245(45, -1876455276));
                     _jvm_bridge_116(this, _str_92e245(46, 839963384), _str_92e245(47, 1405642207));
                     _jvm_bridge_117(this, _str_92e245(48, -176024902), _str_92e245(49, 393861672));
                     String var10001 = _str_92e245(50, -1187823239);
                     String[] var10002 = new String[-947629823 ^ -947629820];
                     var10002[-253541152 + 253541152] = _str_92e245(51, -622160928);
                     var10002[(20611087 ^ -20611086) + ((20611087 & -20611086) << 1)] = _str_92e245(52, 2091170138);
                     var10002[1058722626 ^ 1058722624] = _str_92e245(53, -1633981755);
                     var10002[-150709446 + 150709449] = _str_92e245(54, 5607642);
                     var10002[-12588826 + 12588830] = _str_92e245(51, -622160928);
                     _jvm_bridge_118(this, var10001, Arrays.asList(var10002));
                     var10001 = _str_92e245(55, -1576201885);
                     var10002 = new String[-250669082 + 250669084];
                     var10002[-180766991 + 180766991] = _str_92e245(56, -1010408857);
                     var10002[-475318614 ^ -475318613] = _str_92e245(57, 1706969833);
                     _jvm_bridge_119(this, var10001, Arrays.asList(var10002));
                     _jvm_bridge_120(this, _str_92e245(58, -2022246723), _str_92e245(59, 690959897));
                     _jvm_bridge_121(this, _str_92e245(0, 1609047806), "");
                     var10001 = _str_92e245(60, 1256760683);
                     var10002 = new String[(58661659 ^ -58661654) + ((58661659 & -58661654) << 1)];
                     var10002[(209844222 ^ -209844222) + ((209844222 & -209844222) << 1)] = _str_92e245(61, -320879481);
                     var10002[-32880792 + 32880793] = _str_92e245(62, 243797951);
                     var10002[-971042656 ^ -971042654] = _str_92e245(63, -1337819667);
                     var10002[(48418146 ^ -48418143) + ((48418146 & -48418143) << 1)] = _str_92e245(62, 243797951);
                     var10002[(173763661 ^ -173763657) + ((173763661 & -173763657) << 1)] = _str_92e245(64, -768000513);
                     _jvm_bridge_122(this, var10001, Arrays.asList(var10002));
                     switch (!this.config.contains(_str_92e245(12, 897550274)) ? 1801365558 : -1054730898) {
                        case 1801365558:
                           _jvm_bridge_125(
                              _jvm_bridge_124(_jvm_bridge_123(new ItemBuilder(Material.ARROW), _str_92e245(11, -1819960695)), Sound.UI_BUTTON_CLICK),
                              this.config.createSection(_str_92e245(12, 897550274))
                           );
                        case -1054730898:
                           switch (!this.config.contains(_str_92e245(13, 1463202745)) ? 1739909978 : -1570264184) {
                              case 1739909978:
                                 _jvm_bridge_128(
                                    _jvm_bridge_127(
                                       _jvm_bridge_126(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_92e245(1, -1043272771)), Sound.UI_BUTTON_CLICK
                                    ),
                                    this.config.createSection(_str_92e245(13, 1463202745))
                                 );
                              case -1570264184:
                                 switch (!this.config.contains(_str_92e245(15, 447215177)) ? -855472782 : 430662548) {
                                    case -855472782:
                                       _jvm_bridge_131(
                                          _jvm_bridge_130(_jvm_bridge_129(new ItemBuilder(Material.ARROW), _str_92e245(14, -118466857)), Sound.UI_BUTTON_CLICK),
                                          this.config.createSection(_str_92e245(15, 447215177))
                                       );
                                    case 430662548:
                                       switch (!this.config.contains(_str_92e245(16, -1131288571)) ? -1890452547 : 1500047567) {
                                          case -1890452547:
                                             _jvm_bridge_134(
                                                _jvm_bridge_133(
                                                   _jvm_bridge_132(new ItemBuilder(Material.RED_STAINED_GLASS_PANE), _str_92e245(1, -1043272771)),
                                                   Sound.UI_BUTTON_CLICK
                                                ),
                                                this.config.createSection(_str_92e245(16, -1131288571))
                                             );
                                          case 1500047567:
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
                  case 1342436761:
                     ClanPermission var4 = var1[var3];
                     label118:
                     switch (<unrepresentable>.$SwitchMap$me$arial$api$clan$ClanPermission[_jvm_bridge_77(var4)]) {
                        case 1:
                           String var19 = _jvm_bridge_78(var4);
                           _jvm_bridge_79(this, _str_92e245(17, -565666440) + var19, _str_92e245(18, 1073901136));
                           switch (386464593) {
                              case 386464593:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 2:
                           String var18 = _jvm_bridge_80(var4);
                           _jvm_bridge_81(this, _str_92e245(17, -565666440) + var18, _str_92e245(19, -503740259));
                           switch (1726939096) {
                              case 1726939096:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 3:
                           String var17 = _jvm_bridge_82(var4);
                           _jvm_bridge_83(this, _str_92e245(17, -565666440) + var17, _str_92e245(20, 62096229));
                           switch (2135564295) {
                              case 2135564295:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 4:
                           String var16 = _jvm_bridge_84(var4);
                           _jvm_bridge_85(this, _str_92e245(17, -565666440) + var16, _str_92e245(21, -1519649520));
                           switch (992320616) {
                              case 992320616:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 5:
                           String var15 = _jvm_bridge_86(var4);
                           _jvm_bridge_87(this, _str_92e245(17, -565666440) + var15, _str_92e245(22, -953991711));
                           switch (23241096) {
                              case 23241096:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 6:
                           String var14 = _jvm_bridge_88(var4);
                           _jvm_bridge_89(this, _str_92e245(17, -565666440) + var14, _str_92e245(23, 1763525192));
                           switch (1304384668) {
                              case 1304384668:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 7:
                           String var13 = _jvm_bridge_90(var4);
                           _jvm_bridge_91(this, _str_92e245(17, -565666440) + var13, _str_92e245(24, -1965759596));
                           switch (135157209) {
                              case 135157209:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 8:
                           String var12 = _jvm_bridge_92(var4);
                           _jvm_bridge_93(this, _str_92e245(17, -565666440) + var12, _str_92e245(25, 747532509));
                           switch (424219977) {
                              case 424219977:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 9:
                           String var11 = _jvm_bridge_94(var4);
                           _jvm_bridge_95(this, _str_92e245(17, -565666440) + var11, _str_92e245(26, 1313188641));
                           switch (-741147908) {
                              case -741147908:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 10:
                           String var10 = _jvm_bridge_96(var4);
                           _jvm_bridge_97(this, _str_92e245(17, -565666440) + var10, _str_92e245(27, -264307069));
                           switch (-589006680) {
                              case -589006680:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 11:
                           String var9 = _jvm_bridge_98(var4);
                           _jvm_bridge_99(this, _str_92e245(17, -565666440) + var9, _str_92e245(28, 301358158));
                           switch (1754160677) {
                              case 1754160677:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 12:
                           String var8 = _jvm_bridge_100(var4);
                           _jvm_bridge_101(this, _str_92e245(17, -565666440) + var8, _str_92e245(29, -1280285942));
                           switch (1418393468) {
                              case 1418393468:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 13:
                           String var7 = _jvm_bridge_102(var4);
                           _jvm_bridge_103(this, _str_92e245(17, -565666440) + var7, _str_92e245(30, -714638951));
                           switch (-1591132154) {
                              case -1591132154:
                                 break label118;
                              default:
                                 throw null;
                           }
                        case 14:
                           String var6 = _jvm_bridge_104(var4);
                           _jvm_bridge_105(this, _str_92e245(17, -565666440) + var6, _str_92e245(31, 2001805189));
                           switch (141999103) {
                              case 141999103:
                                 break label118;
                              default:
                                 throw null;
                           }
                        default:
                           String var5 = _jvm_bridge_106(var4);
                           _jvm_bridge_108(this, _str_92e245(17, -565666440) + var5, _jvm_bridge_107(var4));
                     }

                     var3++;
                     switch (-418458854) {
                        case -418458854:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1685508797:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_34() {
      switch ((2453 * 2454 & 1) != 0 ? -612002694 : -643417421) {
         case -643417421:
            return _jvm_bridge_135(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('麩' ^ '黙'),
                           (char)('ꦅ' ^ 'ꧤ'),
                           (char)(27019 ^ 27116),
                           (char)(22650 ^ 22559),
                           (char)(4535 ^ 4548),
                           (char)('齇' ^ '齩'),
                           (char)('뮧' ^ '믉'),
                           (char)(25189 ^ 25088),
                           (char)(24320 ^ 24440),
                           (char)(20060 ^ 20008),
                           (char)('\ue665' ^ '\ue64b'),
                           (char)('\uddea' ^ '\udd8f'),
                           (char)('鯢' ^ '鮚'),
                           (char)(26299 ^ 26322),
                           (char)(8560 ^ 8451),
                           (char)('\udf1e' ^ '\udf6a')
                        }
                     )
                  )
            );
         case -612002694:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_35() {
      switch ((861 * 862 & 1) != 0 ? 438523204 : -1001267514) {
         case -1001267514:
            return _jvm_bridge_136(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('딏' ^ '땿'),
                           (char)('췈' ^ '충'),
                           (char)(32142 ^ 32233),
                           (char)('씷' ^ '앒'),
                           (char)('ꪴ' ^ '\uaac7'),
                           (char)('酬' ^ '酂'),
                           (char)('럟' ^ '랱'),
                           (char)('퉹' ^ '툜'),
                           (char)(13819 ^ 13699),
                           (char)(20826 ^ 20782),
                           (char)(22429 ^ 22451),
                           (char)('\ue9cf' ^ '\ue9a1'),
                           (char)('魜' ^ '鬳'),
                           (char)(25692 ^ 25640),
                           (char)(26086 ^ 26059),
                           (char)(8847 ^ 8938),
                           (char)('\uda8f' ^ '\udaf7'),
                           (char)('隹' ^ '雐'),
                           (char)(9467 ^ 9352),
                           (char)(25172 ^ 25120)
                        }
                     )
                  )
            );
         case 438523204:
            throw null;
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_36() {
      switch ((1101 * 1102 & 1) != 0 ? -930913868 : -549359163) {
         case -930913868:
            throw null;
         case -549359163:
            return _jvm_bridge_137(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)(31158 ^ 31174),
                           (char)(21469 ^ 21436),
                           (char)('\ude45' ^ '\ude22'),
                           (char)(27564 ^ 27593),
                           (char)('讷' ^ '评'),
                           (char)('鈙' ^ '鈷'),
                           (char)('칌' ^ '츼'),
                           (char)('컊' ^ '캸'),
                           (char)('꧆' ^ 'ꦣ'),
                           (char)('뚕' ^ '뛣'),
                           (char)('\ude6c' ^ '\ude05'),
                           (char)(32492 ^ 32387),
                           (char)('겊' ^ '곿'),
                           (char)('\ue7ba' ^ '\ue7c9'),
                           (char)(8387 ^ 8429),
                           (char)('늪' ^ '닏'),
                           (char)(24241 ^ 24265),
                           (char)(29652 ^ 29629),
                           (char)('諀' ^ '誳'),
                           (char)(24243 ^ 24263)
                        }
                     )
                  )
            );
         default:
            throw null;
      }
   }

   private ItemBuilder _native_api_37() {
      switch ((5542 * 5543 & 1) != 0 ? 1045902127 : 583564956) {
         case 583564956:
            return _jvm_bridge_138(
               this.config
                  .getConfigurationSection(
                     new String(
                        new char[]{
                           (char)('贌' ^ '赼'),
                           (char)('놭' ^ '뇌'),
                           (char)('\ue0da' ^ '\ue0bd'),
                           (char)(11118 ^ 11019),
                           (char)('쯳' ^ '쮀'),
                           (char)('腃' ^ '腭'),
                           (char)(20246 ^ 20326),
                           (char)(29531 ^ 29481),
                           (char)(13338 ^ 13439),
                           (char)('ꨌ' ^ 'ꩺ'),
                           (char)(4214 ^ 4127),
                           (char)(29489 ^ 29534),
                           (char)('賐' ^ '貥'),
                           (char)(22644 ^ 22535),
                           (char)(28945 ^ 28991),
                           (char)('뎅' ^ '돫'),
                           (char)('\uda79' ^ '\uda16'),
                           (char)('퐁' ^ '푵'),
                           (char)(28147 ^ 28126),
                           (char)(19154 ^ 19127),
                           (char)('闻' ^ '閃'),
                           (char)(23398 ^ 23311),
                           (char)('ꢷ' ^ '꣄'),
                           (char)(9375 ^ 9451)
                        }
                     )
                  )
            );
         case 1045902127:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_38() {
      switch ((8033 * 8034 & 1) != 0 ? -662214794 : -77979043) {
         case -662214794:
            throw null;
         case -77979043:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('鞳' ^ '韞'),
                        (char)(32578 ^ 32551),
                        (char)('葩' ^ '萇'),
                        (char)('脃' ^ '腶'),
                        (char)('\udf95' ^ '\udfb8'),
                        (char)(7561 ^ 7677),
                        (char)('넆' ^ '녯'),
                        (char)(29595 ^ 29679),
                        (char)(7118 ^ 7074),
                        (char)(19396 ^ 19361)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private Map<String, Pair<ClanMemberMenu.Action, ItemBuilder>> _native_api_39() {
      switch ((5355 * 5356 & 1) != 0 ? -1921826842 : 829816777) {
         case -1921826842:
            throw null;
         case 829816777:
            ConfigurationSection var1 = this.config
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('쿕' ^ '쾼'),
                        (char)(6084 ^ 6058),
                        (char)('褍' ^ '襻'),
                        (char)(14960 ^ 14869),
                        (char)(12495 ^ 12449),
                        (char)(5700 ^ 5680),
                        (char)('ꖽ' ^ 'ꗒ'),
                        (char)(21634 ^ 21744),
                        (char)('蛌' ^ '蚵'),
                        (char)(18623 ^ 18578),
                        (char)('퀅' ^ '크'),
                        (char)(17292 ^ 17400),
                        (char)('莽' ^ '菘'),
                        (char)(23577 ^ 23668),
                        (char)(32355 ^ 32272)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            Iterator var3 = var1.getKeys((((48697600 ^ -48697600) + ((48697600 & -48697600) << 1)) != 0)).iterator();

            while (true) {
               switch (var3.hasNext() ? 663526901 : 287801711) {
                  case 287801711:
                     return var2;
                  case 663526901:
                     String var4 = (String)var3.next();
                     ItemBuilder var5 = _jvm_bridge_139(var1.getConfigurationSection(var4));
                     ClanMemberMenu.Action var6 = _jvm_bridge_141(
                        var1.getString(
                           var4
                              + new String(
                                 new char[]{
                                    (char)('\udab0' ^ '\uda9e'),
                                    (char)('\ueb39' ^ '\ueb58'),
                                    (char)('ꢅ' ^ '꣦'),
                                    (char)('赩' ^ '贝'),
                                    (char)(5040 ^ 5081),
                                    (char)('뾛' ^ '뿴'),
                                    (char)('\uea35' ^ '\uea5b')
                                 }
                              ),
                           _jvm_bridge_140(ClanMainMenu.Action.NONE)
                        )
                     );
                     var2.put(var4, _jvm_bridge_142(var6, var5));
                     switch (335652520) {
                        case 335652520:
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

   private Map<Integer, String> _native_api_40() {
      switch ((4409 * 4410 & 1) != 0 ? 201819375 : 1273778383) {
         case 201819375:
            throw null;
         case 1273778383:
            List var1 = this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)('뷲' ^ '붛'),
                        (char)('덖' ^ '댸'),
                        (char)(5408 ^ 5462),
                        (char)(13912 ^ 13885),
                        (char)(27395 ^ 27501),
                        (char)('뚺' ^ '뛎'),
                        (char)('肜' ^ '胳'),
                        (char)('\ue80f' ^ '\ue87d'),
                        (char)(27070 ^ 27079)
                     }
                  )
               );
            HashMap var2 = new HashMap();
            int var3 = (25094263 ^ -25094263) + ((25094263 & -25094263) << 1);

            label44:
            while (true) {
               switch (var3 < var1.size() ? 634372707 : -1830233798) {
                  case -1830233798:
                     return var2;
                  case 634372707:
                     String var4 = (String)var1.get(var3);
                     String[] var5 = var4.split(new String(new char[]{(char)('踃' ^ '踣')}));
                     int var6 = (71882329 ^ -71882329) + ((71882329 & -71882329) << 1);

                     while (true) {
                        switch (var6 < -218863961 + 218863970 ? -208991020 : -457701078) {
                           case -457701078:
                              var3++;
                              switch (1016670839) {
                                 case 1016670839:
                                    continue label44;
                                 default:
                                    throw null;
                              }
                           case -208991020:
                              int var7 = ((26354229 ^ -26354220) + ((26354229 & -26354220) << 1)) * var3 + var6;
                              var2.put(var7, var5[var6]);
                              var6++;
                              switch (-454729866) {
                                 case -454729866:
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
         default:
            throw null;
      }
   }

   private String _native_api_41(boolean var1) {
      switch ((5813 * 5814 & 1) != 0 ? 1929259975 : 1684308431) {
         case 1684308431:
            String var2 = switch (var1 ? -956538000 : 646285596) {
               case -956538000 -> {
                  yield new String(new char[]{(char)('\uefbf' ^ '\uefc6'), (char)('ꨬ' ^ 'ꩉ'), (char)(21205 ^ 21158)});
                  switch (714714260) {
                     case 714714260:
                     default:
                        throw null;
                  }
               }
               case 646285596 -> new String(new char[]{(char)(30790 ^ 30760), (char)('餛' ^ '饴')});
               default -> throw null;
            };
            return this.config
               .getString(
                  new String(
                        new char[]{
                           (char)(27606 ^ 27558),
                           (char)(25695 ^ 25658),
                           (char)(21227 ^ 21145),
                           (char)(31045 ^ 31016),
                           (char)('蛩' ^ '蚀'),
                           (char)(30590 ^ 30477),
                           (char)('익' ^ '윆'),
                           (char)(26642 ^ 26747),
                           (char)(19973 ^ 20074),
                           (char)('믚' ^ '뮴'),
                           (char)(20341 ^ 20312),
                           (char)(27575 ^ 27588),
                           (char)(18756 ^ 18736),
                           (char)('\uea1f' ^ '\uea7e'),
                           (char)('脿' ^ '腋'),
                           (char)(17837 ^ 17864),
                           (char)(15717 ^ 15691)
                        }
                     )
                     + var2
               );
         case 1929259975:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_42(boolean var1) {
      switch ((4444 * 4445 & 1) != 0 ? -505509931 : 1016800849) {
         case -505509931:
            throw null;
         case 1016800849:
            String var2 = switch (var1 ? -1989383674 : 920805750) {
               case -1989383674 -> {
                  yield new String(new char[]{(char)(13315 ^ 13434), (char)('듋' ^ '뒮'), (char)('쫋' ^ '쪸')});
                  switch (1993232181) {
                     case 1993232181:
                     default:
                        throw null;
                  }
               }
               case 920805750 -> new String(new char[]{(char)(6976 ^ 6958), (char)(15947 ^ 15908)});
               default -> throw null;
            };
            return this.config
               .getString(
                  new String(
                        new char[]{
                           (char)('쀼' ^ '쁌'),
                           (char)(29836 ^ 29929),
                           (char)('鋈' ^ '銺'),
                           (char)('ꗎ' ^ 'ꖣ'),
                           (char)('쫝' ^ '쪴'),
                           (char)('聸' ^ '耋'),
                           (char)('跷' ^ '趄'),
                           (char)(19148 ^ 19109),
                           (char)(7820 ^ 7907),
                           (char)(6647 ^ 6553),
                           (char)('껂' ^ '껯'),
                           (char)(31105 ^ 31218),
                           (char)(4227 ^ 4343),
                           (char)(28724 ^ 28757),
                           (char)(29755 ^ 29775),
                           (char)(6320 ^ 6357),
                           (char)('轖' ^ '轻'),
                           (char)('꘨' ^ 'ꙛ'),
                           (char)('蔄' ^ '蕡'),
                           (char)(29341 ^ 29425),
                           (char)(4762 ^ 4863),
                           (char)('푪' ^ '퐉'),
                           (char)(25427 ^ 25383),
                           (char)('\uead6' ^ '\ueab3'),
                           (char)(15638 ^ 15730),
                           (char)('馪' ^ '馄')
                        }
                     )
                     + var2
               );
         default:
            throw null;
      }
   }

   private String _native_api_43() {
      switch ((7701 * 7702 & 1) != 0 ? 1162354199 : 1771716121) {
         case 1162354199:
            throw null;
         case 1771716121:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('裙' ^ '袩'),
                        (char)(27655 ^ 27746),
                        (char)('얫' ^ '엙'),
                        (char)('쵹' ^ '촔'),
                        (char)(10838 ^ 10815),
                        (char)('驍' ^ '騾'),
                        (char)(11326 ^ 11341),
                        (char)(5037 ^ 5060),
                        (char)(8800 ^ 8719),
                        (char)(7720 ^ 7750),
                        (char)(31467 ^ 31430),
                        (char)(5256 ^ 5348),
                        (char)(26900 ^ 27005),
                        (char)(22944 ^ 22990),
                        (char)(24073 ^ 24172),
                        (char)(15194 ^ 15220),
                        (char)(20372 ^ 20470),
                        (char)('\udd89' ^ '\udde8'),
                        (char)(13058 ^ 13169),
                        (char)('랎' ^ '럫')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private String _native_api_44() {
      switch ((9192 * 9193 & 1) != 0 ? -256231011 : -1770849137) {
         case -1770849137:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('需' ^ '靰'),
                        (char)('뵀' ^ '봥'),
                        (char)(10680 ^ 10698),
                        (char)(14469 ^ 14568),
                        (char)('\ua8db' ^ 'ꢲ'),
                        (char)(5418 ^ 5465),
                        (char)('뭼' ^ '묏'),
                        (char)(22683 ^ 22770),
                        (char)(9604 ^ 9707),
                        (char)(16414 ^ 16496),
                        (char)('驣' ^ '驎'),
                        (char)('貆' ^ '質'),
                        (char)(31105 ^ 31208),
                        (char)('쾸' ^ '쿖'),
                        (char)('\udf05' ^ '\udf60'),
                        (char)('鉩' ^ '鉇'),
                        (char)('軻' ^ '躈'),
                        (char)(28260 ^ 28161),
                        (char)('萃' ^ '葯'),
                        (char)(24558 ^ 24459),
                        (char)('ꥈ' ^ '꤫'),
                        (char)(29873 ^ 29893),
                        (char)(18666 ^ 18575),
                        (char)(15913 ^ 15949)
                     }
                  )
               );
         case -256231011:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_45() {
      switch ((9033 * 9034 & 1) != 0 ? 953630052 : 424104833) {
         case 424104833:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(17602 ^ 17578),
                        (char)(21549 ^ 21570),
                        (char)('\ue1ba' ^ '\ue1d7'),
                        (char)('ꂷ' ^ 'ꃒ'),
                        (char)(27289 ^ 27316),
                        (char)('闼' ^ '閐'),
                        (char)('랜' ^ '럵'),
                        (char)(5158 ^ 5192),
                        (char)('헻' ^ '햞'),
                        (char)('骤' ^ '骉'),
                        (char)('觏' ^ '覡'),
                        (char)(23277 ^ 23180),
                        (char)(31042 ^ 31023),
                        (char)(11459 ^ 11430)
                     }
                  )
               );
         case 953630052:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_46() {
      switch ((7651 * 7652 & 1) != 0 ? -821143088 : -258991279) {
         case -821143088:
            throw null;
         case -258991279:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)('죜' ^ '좴'),
                        (char)('\ud88f' ^ '\ud8e0'),
                        (char)('郍' ^ '邠'),
                        (char)('\udcd0' ^ '\udcb5'),
                        (char)('룞' ^ '룳'),
                        (char)(8636 ^ 8656),
                        (char)(13152 ^ 13065),
                        (char)(8200 ^ 8294),
                        (char)('쨮' ^ '쩋'),
                        (char)(4379 ^ 4406),
                        (char)('떙' ^ '뗷'),
                        (char)('콵' ^ '켔'),
                        (char)('짟' ^ '즲'),
                        (char)(23783 ^ 23682),
                        (char)(27537 ^ 27580),
                        (char)(13026 ^ 12945),
                        (char)(25825 ^ 25732),
                        (char)(11809 ^ 11853),
                        (char)(24405 ^ 24368),
                        (char)('뼤' ^ '뽇'),
                        (char)(18098 ^ 18118),
                        (char)(24777 ^ 24748),
                        (char)('푤' ^ '퐀')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private String _native_api_47() {
      switch ((4462 * 4463 & 1) != 0 ? 1763211631 : 2108772225) {
         case 1763211631:
            throw null;
         case 2108772225:
            return this.config
               .getString(
                  new String(
                     new char[]{
                        (char)(17483 ^ 17446),
                        (char)('\ude86' ^ '\udee3'),
                        (char)('\ueb69' ^ '\ueb04'),
                        (char)('\ue409' ^ '\ue46b'),
                        (char)(15822 ^ 15787),
                        (char)('푙' ^ '퐫'),
                        (char)(13393 ^ 13436),
                        (char)(18388 ^ 18365),
                        (char)(11229 ^ 11177),
                        (char)(25046 ^ 25011),
                        (char)('诀' ^ '训'),
                        (char)(15430 ^ 15464),
                        (char)(8768 ^ 8750),
                        (char)(26000 ^ 26097),
                        (char)('뛼' ^ '뚑'),
                        (char)(29327 ^ 29418)
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private List<String> _native_api_48() {
      switch ((4006 * 4007 & 1) != 0 ? -1833790456 : -871197600) {
         case -1833790456:
            throw null;
         case -871197600:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(13003 ^ 12966),
                        (char)(12901 ^ 12800),
                        (char)('츫' ^ '칆'),
                        (char)(21815 ^ 21845),
                        (char)(23239 ^ 23202),
                        (char)('쌺' ^ '썈'),
                        (char)(26051 ^ 26094),
                        (char)(5397 ^ 5500),
                        (char)('\ud828' ^ '\ud85c'),
                        (char)(28600 ^ 28637),
                        (char)(15194 ^ 15159),
                        (char)(20299 ^ 20325),
                        (char)(17308 ^ 17392),
                        (char)('쿺' ^ '쾕'),
                        (char)('鬀' ^ '魲'),
                        (char)('芦' ^ '苃')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private List<String> _native_api_49() {
      switch ((1253 * 1254 & 1) != 0 ? -1812663881 : 396969712) {
         case -1812663881:
            throw null;
         case 396969712:
            return this.config
               .getStringList(
                  new String(
                     new char[]{
                        (char)(30192 ^ 30109),
                        (char)('볬' ^ '벉'),
                        (char)('\udd65' ^ '\udd08'),
                        (char)('룞' ^ '뢼'),
                        (char)(5293 ^ 5320),
                        (char)('ꩢ' ^ 'ꨐ'),
                        (char)(7240 ^ 7269),
                        (char)('ꖝ' ^ 'ꗴ'),
                        (char)(6670 ^ 6778),
                        (char)(26937 ^ 26972),
                        (char)('茸' ^ '荕'),
                        (char)(25159 ^ 25193),
                        (char)('脅' ^ '腩'),
                        (char)(30424 ^ 30391),
                        (char)(22752 ^ 22674),
                        (char)(20202 ^ 20111),
                        (char)('뾬' ^ '뾁'),
                        (char)('豔' ^ '谻'),
                        (char)('쵡' ^ '촖'),
                        (char)('靲' ^ '霜'),
                        (char)('聥' ^ '耀'),
                        (char)('\ue52b' ^ '\ue559')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private EnumMap<ClanPermission, String> _native_api_50() {
      switch ((2060 * 2061 & 1) != 0 ? -1308766024 : 1074968744) {
         case -1308766024:
            throw null;
         case 1074968744:
            EnumMap var1 = new EnumMap(ClanPermission.class);
            ClanPermission[] var2 = _jvm_bridge_143();
            int var3 = var2.length;
            int var4 = -212792331 + 212792331;

            while (true) {
               switch (var4 < var3 ? -721322847 : -1761581677) {
                  case -1761581677:
                     return var1;
                  case -721322847:
                     ClanPermission var5 = var2[var4];
                     label55:
                     switch (_jvm_bridge_146(_jvm_bridge_145(_jvm_bridge_144())) ? -1330173679 : 1145017227) {
                        case -1330173679:
                           YamlConfiguration var10 = this.config;
                           String var9 = _jvm_bridge_147(var5);
                           String var8 = var10.getString(
                              new String(
                                    new char[]{
                                       (char)(26146 ^ 26194),
                                       (char)('얠' ^ '업'),
                                       (char)(19791 ^ 19773),
                                       (char)('꩝' ^ 'ꨰ'),
                                       (char)(16386 ^ 16491),
                                       (char)('铔' ^ '钧'),
                                       (char)('\uedae' ^ '\ueddd'),
                                       (char)(13624 ^ 13649),
                                       (char)('\ue3d1' ^ '\ue3be'),
                                       (char)(15523 ^ 15565),
                                       (char)('鏵' ^ '鏘'),
                                       (char)('헷' ^ '햙'),
                                       (char)(4794 ^ 4827),
                                       (char)(9922 ^ 9903),
                                       (char)(4718 ^ 4619),
                                       (char)(10106 ^ 10068)
                                    }
                                 )
                                 + var9
                           );
                           var1.put((Enum)var5, var8);
                           switch (-1674405068) {
                              case -1674405068:
                                 break label55;
                              default:
                                 throw null;
                           }
                        case 1145017227:
                           switch (var5 != ClanPermission.CLAN_CHAT_MESSAGE ? -135815955 : -1251336833) {
                              case -1251336833:
                                 break label55;
                              case -135815955:
                                 switch (var5 != ClanPermission.CLAN_CHAT_VIEW ? 1813129858 : -784374576) {
                                    case -784374576:
                                       break label55;
                                    case 1813129858:
                                       YamlConfiguration var10000 = this.config;
                                       String var7 = _jvm_bridge_148(var5);
                                       String var6 = var10000.getString(
                                          new String(
                                                new char[]{
                                                   (char)(14046 ^ 13998),
                                                   (char)('ꏓ' ^ 'ꎶ'),
                                                   (char)(30116 ^ 30166),
                                                   (char)(6484 ^ 6457),
                                                   (char)('雕' ^ '隼'),
                                                   (char)(30004 ^ 30023),
                                                   (char)(4172 ^ 4159),
                                                   (char)(5097 ^ 4992),
                                                   (char)('듦' ^ '뒉'),
                                                   (char)(6824 ^ 6854),
                                                   (char)(4695 ^ 4730),
                                                   (char)(14464 ^ 14574),
                                                   (char)(11050 ^ 11083),
                                                   (char)('詯' ^ '訂'),
                                                   (char)(30139 ^ 30174),
                                                   (char)('鲬' ^ '鲂')
                                                }
                                             )
                                             + var7
                                       );
                                       var1.put((Enum)var5, var6);
                                       break label55;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     var4++;
                     switch (1537928671) {
                        case 1537928671:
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

   private static void _native_clinit_51() {
      _c_3c5096 = new String[71];
      _b_d91503 = new byte[71][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _sec_c61359();
   }

   private static ItemBuilder _jvm_bridge_52(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_53(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_54(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_55(ClanMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_56(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_57(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_58(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_59(ClanMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_60(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_61(ClanMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_62(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static String _jvm_bridge_63(ClanMemberMenu.Action var0) {
      return var0.name();
   }

   private static ItemBuilder _jvm_bridge_64(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_65(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_66(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_67(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_68(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_69(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_70(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_71(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_72(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_73(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_74(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_75(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ClanPermission[] _jvm_bridge_76() {
      return ClanPermission.values();
   }

   private static int _jvm_bridge_77(ClanPermission var0) {
      return var0.ordinal();
   }

   private static String _jvm_bridge_78(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_79(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_80(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_81(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_82(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_83(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_84(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_85(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_86(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_87(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_88(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_89(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_90(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_91(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_92(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_93(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_94(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_95(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_96(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_97(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_98(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_99(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_100(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_101(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_102(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_103(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_104(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_105(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static String _jvm_bridge_106(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_107(ClanPermission var0) {
      return var0.name();
   }

   private static void _jvm_bridge_108(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_109(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_110(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_111(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_112(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_113(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_114(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_115(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_116(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_117(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_118(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_119(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_120(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_121(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static void _jvm_bridge_122(ClanMemberMenuConfig var0, String var1, Object var2) {
      var0.setIfNotExists(var1, var2);
   }

   private static ItemBuilder _jvm_bridge_123(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_124(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_125(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_126(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_127(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_128(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_129(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_130(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_131(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_132(ItemBuilder var0, String var1) {
      return var0.name(var1);
   }

   private static ItemBuilder _jvm_bridge_133(ItemBuilder var0, Sound var1) {
      return var0.setClickSound(var1);
   }

   private static ItemBuilder _jvm_bridge_134(ItemBuilder var0, ConfigurationSection var1) {
      return var0.save(var1);
   }

   private static ItemBuilder _jvm_bridge_135(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_136(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_137(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_138(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static ItemBuilder _jvm_bridge_139(ConfigurationSection var0) {
      return ItemBuilder.fromConfig(var0);
   }

   private static String _jvm_bridge_140(ClanMainMenu.Action var0) {
      return var0.name();
   }

   private static ClanMemberMenu.Action _jvm_bridge_141(String var0) {
      return ClanMemberMenu.Action.valueOf(var0);
   }

   private static Pair _jvm_bridge_142(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }

   private static ClanPermission[] _jvm_bridge_143() {
      return ClanPermission.values();
   }

   private static ClansPlugin _jvm_bridge_144() {
      return ClansPlugin.getInstance();
   }

   private static ClansConfig _jvm_bridge_145(ClansPlugin var0) {
      return var0.getClansConfig();
   }

   private static boolean _jvm_bridge_146(ClansConfig var0) {
      return var0.isClanChatEnabled();
   }

   private static String _jvm_bridge_147(ClanPermission var0) {
      return var0.name();
   }

   private static String _jvm_bridge_148(ClanPermission var0) {
      return var0.name();
   }
}
