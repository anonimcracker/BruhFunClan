package t.me.bruhstudio.bruhfunclan.database.entity;

import java.beans.ConstructorProperties;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.misc.kolbasa4803251967;

public class ClanEntry {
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
   private String owner;
   private String name;
   private long balance;
   private int exp;
   private boolean allyDamage;
   private boolean glow;
   private Color color;
   private Map<String, Location> homes;
   private List<String> members;
   private Map<Integer, ItemStack> inventorySlots;
   private static String[] _c_22aee;
   private static byte[][] _b_aacecf;

   @ConstructorProperties({"clan_id", "name", "balance", "exp", "ally_damage", "homes", "members", "inventory", "glow", "color"})
   public ClanEntry(String var1, String var2, long var3, int var5, boolean var6, String var7, String var8, String var9, boolean var10, String var11) {
      this.owner = var1;
      this.name = var2;
      this.balance = var3;
      this.exp = var5;
      this.allyDamage = var6;
      this.glow = var10;
      this.color = var11 == null ? null : Optional.of(var11).<Color>map(_lambda_bridge_14()).get();
      if (var7 != null) {
         this.homes = Arrays.stream(var7.split(new String(new char[]{(char)('붤' ^ '불')})))
            .map(_lambda_bridge_15())
            .collect(Collectors.toMap(_lambda_bridge_16(), _lambda_bridge_17()));
      } else {
         this.homes = new HashMap<>();
      }

      if (var8 != null) {
         this.members = Arrays.stream(var8.split(new String(new char[]{(char)('菨' ^ '菄')}))).collect(Collectors.toList());
      } else {
         this.members = new ArrayList<>();
      }

      if (var9 != null) {
         this.inventorySlots = Arrays.stream(var9.split(new String(new char[]{(char)(10649 ^ 10677)})))
            .map(_lambda_bridge_18())
            .collect(Collectors.toMap(_lambda_bridge_19(), _lambda_bridge_20()));
      } else {
         this.inventorySlots = new HashMap<>();
      }
   }

   public String getOwner() {
      return this._native_api_27();
   }

   public String getName() {
      return this._native_api_28();
   }

   public long getBalance() {
      return this._native_api_29();
   }

   public int getExp() {
      return this._native_api_30();
   }

   public boolean isAllyDamage() {
      return this._native_api_31();
   }

   public Map<String, Location> getHomes() {
      return this._native_api_32();
   }

   public List<String> getMembers() {
      return this._native_api_33();
   }

   public Map<Integer, ItemStack> getInventorySlots() {
      return this._native_api_34();
   }

   public boolean isGlow() {
      return this._native_api_35();
   }

   public Color getColor() {
      return this._native_api_36();
   }

   private static Function _lambda_bridge_14() {
      return _jvm_bridge_40();
   }

   private static Function _lambda_bridge_15() {
      return _jvm_bridge_41();
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_42();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_43();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_44();
   }

   private static Function _lambda_bridge_19() {
      return _jvm_bridge_45();
   }

   private static Function _lambda_bridge_20() {
      return _jvm_bridge_46();
   }

   private static void _sec_9391d8() {
   }

   static {
      _native_clinit_47();
   }

   private static String _str_7bad59(int var0, int var1) {
      String var2 = _c_22aee[var0];
      switch (var2 != null ? -1318771080 : -597756032) {
         case -1318771080:
            return var2;
         case -597756032:
            byte[] var3 = _b_aacecf[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -125,
               -58,
               100,
               38,
               112,
               28,
               -40,
               85,
               109,
               -56,
               -59,
               6,
               108,
               5,
               26,
               94,
               -101,
               105,
               -31,
               37,
               110,
               76,
               43,
               22,
               96,
               124,
               35,
               112,
               -122,
               73,
               -71,
               -88
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2112449716 : -83224173) {
                  case -83224173:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_22aee[var0] = var7;
                     return var7;
                  case 2112449716:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1035083916) {
                        case 1035083916:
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
      _b_aacecf[0] = new byte[]{-121, -67, -19, 90, 55, 114, 90, 37, 38, -24, 65, 123, 50, 111};
      _b_aacecf[1] = new byte[]{-78, 14, -54, -56, 89, -48, 34, -69, 92, 21, 122, -26, 65, -59, -76, -96, -28, -90, 90, -53, 93, -112, -125, -12};
      _b_aacecf[2] = new byte[]{-20, -15, -110, 118, 92, 57, 56, 7, 95};
      _b_aacecf[3] = new byte[]{59, -47, 75, -128, -121, 6, -12};
      _b_aacecf[4] = new byte[]{-28, -17, 54, 38, 3};
      _b_aacecf[5] = new byte[]{23, 42, -24, 64, -28, -15};
   }

   private String _native_api_27() {
      switch ((8707 * 8708 & 1) != 0 ? -569345242 : -2021539261) {
         case -2021539261:
            return this.owner;
         case -569345242:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_28() {
      switch ((342 * 343 & 1) != 0 ? -983208817 : -1917726639) {
         case -1917726639:
            return this.name;
         case -983208817:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_29() {
      switch ((3281 * 3282 & 1) != 0 ? 762601633 : 1298821026) {
         case 762601633:
            throw null;
         case 1298821026:
            return this.balance;
         default:
            throw null;
      }
   }

   private int _native_api_30() {
      switch ((6375 * 6376 & 1) != 0 ? 1242569051 : 734263176) {
         case 734263176:
            return this.exp;
         case 1242569051:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_31() {
      switch ((7895 * 7896 & 1) != 0 ? 1909643145 : -1274122232) {
         case -1274122232:
            return this.allyDamage;
         case 1909643145:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Location> _native_api_32() {
      switch ((3047 * 3048 & 1) != 0 ? 1146322343 : -1035655349) {
         case -1035655349:
            return this.homes;
         case 1146322343:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_33() {
      switch ((8253 * 8254 & 1) != 0 ? -1369942721 : 472261351) {
         case -1369942721:
            throw null;
         case 472261351:
            return this.members;
         default:
            throw null;
      }
   }

   private Map<Integer, ItemStack> _native_api_34() {
      switch ((4617 * 4618 & 1) != 0 ? 1875592777 : -200560003) {
         case -200560003:
            return this.inventorySlots;
         case 1875592777:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_35() {
      switch ((5395 * 5396 & 1) != 0 ? 823711524 : 330281694) {
         case 330281694:
            return this.glow;
         case 823711524:
            throw null;
         default:
            throw null;
      }
   }

   private Color _native_api_36() {
      switch ((7459 * 7460 & 1) != 0 ? -1111254232 : 489401737) {
         case -1111254232:
            throw null;
         case 489401737:
            return this.color;
         default:
            throw null;
      }
   }

   private static SimpleEntry _native_api_37(String var0) {
      switch ((6165 * 6166 & 1) != 0 ? 1621147837 : -1429443526) {
         case -1429443526:
            String[] var1 = var0.split(new String(new char[]{(char)('쪾' ^ '쪞')}));
            Integer var2 = Integer.valueOf(var1[2059947817 ^ 2059947817]);
            ItemStack var3 = _jvm_bridge_48(var1[(251562213 ^ -251562212) + ((251562213 & -251562212) << 1)]);
            return new SimpleEntry<>(var2, var3);
         case 1621147837:
            throw null;
         default:
            throw null;
      }
   }

   private static SimpleEntry _native_api_38(String var0) {
      switch ((3165 * 3166 & 1) != 0 ? -1727369177 : 30241716) {
         case -1727369177:
            throw null;
         case 30241716:
            String[] var1 = var0.split(new String(new char[]{(char)('ꌙ' ^ 'ꌹ')}));
            String var2 = var1[(73794977 ^ -73794977) + ((73794977 & -73794977) << 1)];
            String var3 = var1[-242577055 + 242577056];
            double var4 = Double.valueOf(var1[(242773258 ^ -242773256) + ((242773258 & -242773256) << 1)]);
            double var6 = Double.valueOf(var1[-31321592 + 31321595]);
            double var8 = Double.valueOf(var1[1518079847 ^ 1518079843]);
            return new SimpleEntry<>(var2, new Location(Bukkit.getWorld(var3), var4, var6, var8));
         default:
            throw null;
      }
   }

   private static Color _native_api_39(String var0) {
      switch ((8666 * 8667 & 1) != 0 ? 1191819556 : 62288939) {
         case 62288939:
            String[] var1 = var0.split(new String(new char[]{(char)('\ue04a' ^ '\ue06a')}));
            int var2 = Integer.valueOf(var1[(262346055 ^ -262346055) + ((262346055 & -262346055) << 1)]);
            int var3 = Integer.valueOf(var1[-70513741 + 70513742]);
            int var4 = Integer.valueOf(var1[-231570578 + 231570580]);
            return Color.fromRGB(var2, var3, var4);
         case 1191819556:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_40() {
      return var0 -> _native_api_39(var0);
   }

   private static Function _jvm_bridge_41() {
      return var0 -> _native_api_38(var0);
   }

   private static Function _jvm_bridge_42() {
      return Entry::getKey;
   }

   private static Function _jvm_bridge_43() {
      return Entry::getValue;
   }

   private static Function _jvm_bridge_44() {
      return var0 -> _native_api_37(var0);
   }

   private static Function _jvm_bridge_45() {
      return Entry::getKey;
   }

   private static Function _jvm_bridge_46() {
      return Entry::getValue;
   }

   private static void _native_clinit_47() {
      _c_22aee = new String[6];
      _b_aacecf = new byte[6][];
      _str_chunk_0();
      _sec_9391d8();
   }

   private static ItemStack _jvm_bridge_48(String var0) {
      return kolbasa4803251967.kolbasa7053481962(var0);
   }
}
