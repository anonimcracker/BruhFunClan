package me.arial.menu;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.theme.ThemedMenuContent;
import t.me.bruhstudio.bruhfunmenu.api.BMenuApi;
import t.me.bruhstudio.bruhfunmenu.api.InventorySession;

public class MenuImpl implements Menu {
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
   private final Inventory inventory;
   private final InventorySession inventorySession;
   private Map<Integer, MenuItem> items = new HashMap<>();
   private boolean removeOnClose;
   private Consumer<InventoryClickEvent> onClick;
   private Consumer<InventoryDragEvent> onDrag;
   private Consumer<InventoryCloseEvent> onClose;
   private Map<String, Object> data;
   private String invName;
   private static String[] _c_1fbe2a;
   private static byte[][] _b_6bcaed;

   public MenuImpl() {
      this.onClick = _lambda_bridge_31();
      this.onDrag = _lambda_bridge_32();
      this.onClose = _lambda_bridge_33();
      this.data = new HashMap<>();
      this.invName = null;
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, 9);
      this.inventory = this.inventorySession.inventory();
   }

   public MenuImpl(int var1) {
      this.onClick = _lambda_bridge_34();
      this.onDrag = _lambda_bridge_35();
      this.onClose = _lambda_bridge_36();
      this.data = new HashMap<>();
      this.invName = null;
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, var1);
      this.inventory = this.inventorySession.inventory();
   }

   public MenuImpl(String var1) {
      this.onClick = _lambda_bridge_37();
      this.onDrag = _lambda_bridge_38();
      this.onClose = _lambda_bridge_39();
      this.data = new HashMap<>();
      this.invName = null;
      this.invName = var1;
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, 9, var1);
      this.inventory = this.inventorySession.inventory();
   }

   public MenuImpl(InventoryType var1) {
      this.onClick = _lambda_bridge_40();
      this.onDrag = _lambda_bridge_41();
      this.onClose = _lambda_bridge_42();
      this.data = new HashMap<>();
      this.invName = null;
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, var1);
      this.inventory = this.inventorySession.inventory();
   }

   public MenuImpl(int var1, String var2) {
      this.onClick = _lambda_bridge_43();
      this.onDrag = _lambda_bridge_44();
      this.onClose = _lambda_bridge_45();
      this.data = new HashMap<>();
      this.invName = null;
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, var1, var2);
      this.inventory = this.inventorySession.inventory();
   }

   public MenuImpl(int var1, Component var2) {
      this.onClick = _lambda_bridge_46();
      this.onDrag = _lambda_bridge_47();
      this.onClose = _lambda_bridge_48();
      this.data = new HashMap<>();
      this.invName = null;
      this.invName = PlainTextComponentSerializer.plainText().serialize(var2);
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, var1, var2);
      this.inventory = this.inventorySession.inventory();
   }

   public MenuImpl(InventoryType var1, String var2) {
      this.onClick = _lambda_bridge_49();
      this.onDrag = _lambda_bridge_50();
      this.onClose = _lambda_bridge_51();
      this.data = new HashMap<>();
      this.invName = null;
      this.inventorySession = BMenuApi.get().create(ClansPlugin.getInstance(), null, var1, var2);
      this.inventory = this.inventorySession.inventory();
   }

   InventorySession session() {
      return this._native_api_49();
   }

   public int getSize() {
      return this._native_api_50();
   }

   public String getName() {
      return this._native_api_51();
   }

   public MenuItem getItem(int var1) {
      return this._native_api_52(var1);
   }

   public void setItem(int var1, MenuItem var2) {
      this._native_api_53(var1, var2);
   }

   public void removeOnClose(boolean var1) {
      this._native_api_54(var1);
   }

   public boolean removeOnClose() {
      return this._native_api_55();
   }

   public Inventory getInventory() {
      return this._native_api_56();
   }

   public void onClick(Consumer<InventoryClickEvent> var1) {
      this._native_api_57(var1);
   }

   public Consumer<InventoryClickEvent> onClick() {
      return this._native_api_58();
   }

   public void onDrag(Consumer<InventoryDragEvent> var1) {
      this._native_api_59(var1);
   }

   public Consumer<InventoryDragEvent> onDrag() {
      return this._native_api_60();
   }

   public void onClose(Consumer<InventoryCloseEvent> var1) {
      this._native_api_61(var1);
   }

   public Consumer<InventoryCloseEvent> onClose() {
      return this._native_api_62();
   }

   public void open(Player var1) {
      this._native_api_63(var1);
   }

   public void refresh() {
      this._native_api_64();
   }

   public void setData(String var1, Object var2) {
      this._native_api_65(var1, var2);
   }

   public Object getData(String var1) {
      return this._native_api_66(var1);
   }

   public <T> T getData(String var1, T var2) {
      return this._native_api_67(var1, (T)var2);
   }

   private static Consumer _lambda_bridge_31() {
      return _jvm_bridge_73();
   }

   private static Consumer _lambda_bridge_32() {
      return _jvm_bridge_74();
   }

   private static Consumer _lambda_bridge_33() {
      return _jvm_bridge_75();
   }

   private static Consumer _lambda_bridge_34() {
      return _jvm_bridge_76();
   }

   private static Consumer _lambda_bridge_35() {
      return _jvm_bridge_77();
   }

   private static Consumer _lambda_bridge_36() {
      return _jvm_bridge_78();
   }

   private static Consumer _lambda_bridge_37() {
      return _jvm_bridge_79();
   }

   private static Consumer _lambda_bridge_38() {
      return _jvm_bridge_80();
   }

   private static Consumer _lambda_bridge_39() {
      return _jvm_bridge_81();
   }

   private static Consumer _lambda_bridge_40() {
      return _jvm_bridge_82();
   }

   private static Consumer _lambda_bridge_41() {
      return _jvm_bridge_83();
   }

   private static Consumer _lambda_bridge_42() {
      return _jvm_bridge_84();
   }

   private static Consumer _lambda_bridge_43() {
      return _jvm_bridge_85();
   }

   private static Consumer _lambda_bridge_44() {
      return _jvm_bridge_86();
   }

   private static Consumer _lambda_bridge_45() {
      return _jvm_bridge_87();
   }

   private static Consumer _lambda_bridge_46() {
      return _jvm_bridge_88();
   }

   private static Consumer _lambda_bridge_47() {
      return _jvm_bridge_89();
   }

   private static Consumer _lambda_bridge_48() {
      return _jvm_bridge_90();
   }

   private static Consumer _lambda_bridge_49() {
      return _jvm_bridge_91();
   }

   private static Consumer _lambda_bridge_50() {
      return _jvm_bridge_92();
   }

   private static Consumer _lambda_bridge_51() {
      return _jvm_bridge_93();
   }

   private static Runnable _lambda_bridge_52(MenuImpl var0, int var1, MenuItem var2) {
      switch ((6941 * 6942 & 1) != 0 ? 175780438 : 530099976) {
         case 175780438:
            throw null;
         case 530099976:
            return _jvm_bridge_94(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static BiConsumer _lambda_bridge_53(MenuImpl var0) {
      return _jvm_bridge_95(var0);
   }

   private static void _sec_ad1e0a() {
   }

   static {
      _native_clinit_96();
   }

   private static String _str_607d17(int var0, int var1) {
      String var2 = _c_1fbe2a[var0];
      switch (var2 != null ? -113271067 : 737451926) {
         case -113271067:
            return var2;
         case 737451926:
            byte[] var3 = _b_6bcaed[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               37,
               61,
               3,
               -19,
               94,
               124,
               112,
               75,
               -113,
               127,
               -103,
               -1,
               102,
               -65,
               -13,
               -11,
               116,
               81,
               -38,
               111,
               13,
               39,
               -68,
               -66,
               53,
               76,
               93,
               -66,
               -24,
               19,
               -101,
               83
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1052533992 : 357672116) {
                  case 357672116:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1fbe2a[var0] = var7;
                     return var7;
                  case 1052533992:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1648599871) {
                        case 1648599871:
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
      _b_6bcaed[0] = new byte[]{45, -69, -5, -96, 21, -17, -125, 10, -56, -94, 108, -77, 52, 40};
      _b_6bcaed[1] = new byte[]{-101, -107, -34, 50, -8, -48, -7, -108, 49, -62, 85, 46, -60, 31, 46, 58, -124, -2, 18, -80, -79, -101, 103, 109};
      _b_6bcaed[2] = new byte[]{-121, 86, -125, -116, -65, 5, -26, 40, 112};
      _b_6bcaed[3] = new byte[]{-27, -71, 94, 122, -47, -11, 46};
      _b_6bcaed[4] = new byte[]{21, 101, 35, -36, 122};
      _b_6bcaed[5] = new byte[]{-120, -127, -3, -70, -13, -63};
   }

   private InventorySession _native_api_49() {
      switch ((3225 * 3226 & 1) != 0 ? 1111802579 : -502463241) {
         case -502463241:
            return this.inventorySession;
         case 1111802579:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_50() {
      switch ((4960 * 4961 & 1) != 0 ? -1458439063 : -1469873686) {
         case -1469873686:
            return this.inventory.getSize();
         case -1458439063:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_51() {
      switch ((2286 * 2287 & 1) != 0 ? 1615802304 : 1149032199) {
         case 1149032199:
            return switch (this.invName != null ? 573423098 : -1605918653) {
               case -1605918653 -> this.inventory.getType().getDefaultTitle();
               case 573423098 -> {
                  yield this.invName;
                  switch (1991968159) {
                     case 1991968159:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1615802304:
            throw null;
         default:
            throw null;
      }
   }

   private MenuItem _native_api_52(int var1) {
      switch ((9574 * 9575 & 1) != 0 ? 1438458119 : -1554106693) {
         case -1554106693:
            return this.items.get(var1);
         case 1438458119:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_53(int var1, MenuItem var2) {
      switch ((7468 * 7469 & 1) != 0 ? -179070491 : -1485286591) {
         case -1485286591:
            switch (Boolean.TRUE
                  .equals(
                     this.data
                        .get(
                           new String(
                              new char[]{
                                 (char)('긐' ^ '깤'),
                                 (char)('\uda53' ^ '\uda3b'),
                                 (char)(21125 ^ 21216),
                                 (char)('껣' ^ '꺎'),
                                 (char)(10646 ^ 10739),
                                 (char)('\ude50' ^ '\ude7d'),
                                 (char)('貏' ^ '賦'),
                                 (char)(23298 ^ 23414),
                                 (char)('턌' ^ '텩'),
                                 (char)('霵' ^ '靘'),
                                 (char)(19915 ^ 19896)
                              }
                           )
                        )
                  )
               ? -401687836
               : -1262646749) {
               case -401687836:
                  switch (!Bukkit.isPrimaryThread() ? 1326866367 : 1998214609) {
                     case 1326866367:
                        Bukkit.getScheduler().runTask(_jvm_bridge_97(), _jvm_bridge_98(this, var1, var2));
                        switch (1750784020) {
                           case 1750784020:
                              return;
                           default:
                              throw null;
                        }
                     case 1998214609:
                        break;
                     default:
                        throw null;
                  }
               case -1262646749:
                  switch (var2 == null ? -1463293600 : 852826128) {
                     case -1463293600:
                        this.inventory.setItem(var1, null);
                        this.items.remove(var1);
                        switch (495810957) {
                           case 495810957:
                              return;
                           default:
                              throw null;
                        }
                     case 852826128:
                        Player var3 = (Player)this.data
                           .get(
                              new String(
                                 new char[]{
                                    (char)('뒂' ^ '듶'),
                                    (char)(20802 ^ 20778),
                                    (char)('鷥' ^ '鶀'),
                                    (char)('갼' ^ '걑'),
                                    (char)(25289 ^ 25260),
                                    (char)('붂' ^ '붯'),
                                    (char)('쁆' ^ '쀰'),
                                    (char)(18600 ^ 18625),
                                    (char)(21791 ^ 21882),
                                    (char)(11674 ^ 11757),
                                    (char)('똹' ^ '뙜'),
                                    (char)('闲' ^ '門')
                                 }
                              )
                           );

                        this.inventory
                           .setItem(
                              var1,
                              switch (Boolean.TRUE
                                    .equals(
                                       this.data
                                          .get(
                                             new String(
                                                new char[]{
                                                   (char)('裭' ^ '袙'),
                                                   (char)('눑' ^ '뉹'),
                                                   (char)('銂' ^ '鋧'),
                                                   (char)('験' ^ '驾'),
                                                   (char)(6393 ^ 6300),
                                                   (char)(18791 ^ 18762),
                                                   (char)('긪' ^ '깃'),
                                                   (char)('\uec35' ^ '\uec41'),
                                                   (char)(11162 ^ 11263),
                                                   (char)('霣' ^ '靎'),
                                                   (char)('\ue803' ^ '\ue870')
                                                }
                                             )
                                          )
                                    )
                                 ? 1879609295
                                 : -1879657954) {
                                 case 1879609295 -> {
                                    switch (var3 != null ? -1632029265 : 758492975) {
                                       case -1632029265:
                                          yield _jvm_bridge_99(this, var3, var2.item());
                                          switch (-763723640) {
                                             case -763723640:
                                             default:
                                                throw null;
                                          }
                                       case 758492975:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 }
                                 case -1879657954 -> var2.item();
                                 default -> throw null;
                              }
                           );
                        this.items.put(var1, var2);
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -179070491:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_54(boolean var1) {
      switch ((7163 * 7164 & 1) != 0 ? -2094996115 : 1581389033) {
         case -2094996115:
            throw null;
         case 1581389033:
            this.removeOnClose = var1;
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_55() {
      switch ((9668 * 9669 & 1) != 0 ? 1766171642 : 1001141309) {
         case 1001141309:
            return this.removeOnClose;
         case 1766171642:
            throw null;
         default:
            throw null;
      }
   }

   private Inventory _native_api_56() {
      switch ((334 * 335 & 1) != 0 ? -1744166435 : -2074569647) {
         case -2074569647:
            return this.inventory;
         case -1744166435:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_57(Consumer<InventoryClickEvent> var1) {
      switch ((9872 * 9873 & 1) != 0 ? 1947155509 : 1928901502) {
         case 1928901502:
            this.onClick = var1;
            return;
         case 1947155509:
            throw null;
         default:
            throw null;
      }
   }

   private Consumer<InventoryClickEvent> _native_api_58() {
      switch ((1528 * 1529 & 1) != 0 ? -1526516025 : 1638546038) {
         case -1526516025:
            throw null;
         case 1638546038:
            return this.onClick;
         default:
            throw null;
      }
   }

   private void _native_api_59(Consumer<InventoryDragEvent> var1) {
      switch ((437 * 438 & 1) != 0 ? -959689232 : 915056771) {
         case -959689232:
            throw null;
         case 915056771:
            this.onDrag = var1;
            return;
         default:
            throw null;
      }
   }

   private Consumer<InventoryDragEvent> _native_api_60() {
      switch ((4865 * 4866 & 1) != 0 ? 1269579066 : -1107231933) {
         case -1107231933:
            return this.onDrag;
         case 1269579066:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_61(Consumer<InventoryCloseEvent> var1) {
      switch ((8836 * 8837 & 1) != 0 ? 1468795865 : -1563703945) {
         case -1563703945:
            this.onClose = var1;
            return;
         case 1468795865:
            throw null;
         default:
            throw null;
      }
   }

   private Consumer<InventoryCloseEvent> _native_api_62() {
      switch ((2094 * 2095 & 1) != 0 ? 380897570 : -1728825608) {
         case -1728825608:
            return this.onClose;
         case 380897570:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_63(Player var1) {
      switch ((2846 * 2847 & 1) != 0 ? -1622299833 : -1467810043) {
         case -1622299833:
            throw null;
         case -1467810043:
            _jvm_bridge_100(this, var1);
            _jvm_bridge_101(this.inventorySession, var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_64() {
      switch ((232 * 233 & 1) != 0 ? 2114518758 : 110289746) {
         case 110289746:
            this.inventory.clear();
            this.items.forEach(_jvm_bridge_102(this));
            return;
         case 2114518758:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_65(String var1, Object var2) {
      switch ((6104 * 6105 & 1) != 0 ? 465637812 : 1252918145) {
         case 465637812:
            throw null;
         case 1252918145:
            this.data.put(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private Object _native_api_66(String var1) {
      switch ((2337 * 2338 & 1) != 0 ? 845844959 : -26629320) {
         case -26629320:
            return this.data.get(var1);
         case 845844959:
            throw null;
         default:
            throw null;
      }
   }

   private <T> T _native_api_67(String var1, T var2) {
      switch ((1255 * 1256 & 1) != 0 ? 351606909 : -1284140023) {
         case -1284140023:
            return (T)Optional.ofNullable(this.data.get(var1)).orElse(var2);
         case 351606909:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_68(Integer var1, MenuItem var2) {
      switch ((2045 * 2046 & 1) != 0 ? -530334430 : 999916168) {
         case -530334430:
            throw null;
         case 999916168:
            this.inventory.setItem(var1, var2.item());
            return;
         default:
            throw null;
      }
   }

   private void _native_api_69(int var1, MenuItem var2) {
      switch ((8733 * 8734 & 1) != 0 ? -573755602 : -1458364063) {
         case -1458364063:
            _jvm_bridge_103(this, var1, var2);
            return;
         case -573755602:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_70(InventoryCloseEvent var0) {
   }

   private static void _native_api_71(InventoryDragEvent var0) {
   }

   private static void _native_api_72(InventoryClickEvent var0) {
   }

   private static Consumer _jvm_bridge_73() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_74() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_75() {
      return var0 -> _native_api_70(var0);
   }

   private static Consumer _jvm_bridge_76() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_77() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_78() {
      return var0 -> _native_api_70(var0);
   }

   private static Consumer _jvm_bridge_79() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_80() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_81() {
      return var0 -> _native_api_70(var0);
   }

   private static Consumer _jvm_bridge_82() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_83() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_84() {
      return var0 -> _native_api_70(var0);
   }

   private static Consumer _jvm_bridge_85() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_86() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_87() {
      return var0 -> _native_api_70(var0);
   }

   private static Consumer _jvm_bridge_88() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_89() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_90() {
      return var0 -> _native_api_70(var0);
   }

   private static Consumer _jvm_bridge_91() {
      return var0 -> _native_api_72(var0);
   }

   private static Consumer _jvm_bridge_92() {
      return var0 -> _native_api_71(var0);
   }

   private static Consumer _jvm_bridge_93() {
      return var0 -> _native_api_70(var0);
   }

   private static Runnable _jvm_bridge_94(MenuImpl var0, int var1, MenuItem var2) {
      return () -> this._native_api_69(var1, var2);
   }

   private static BiConsumer _jvm_bridge_95(MenuImpl var0) {
      return (var1, var2) -> this._native_api_68(var1, var2);
   }

   private static void _native_clinit_96() {
      _c_1fbe2a = new String[6];
      _b_6bcaed = new byte[6][];
      _str_chunk_0();
      _sec_ad1e0a();
   }

   private static ClansPlugin _jvm_bridge_97() {
      return ClansPlugin.getInstance();
   }

   private static Runnable _jvm_bridge_98(MenuImpl var0, int var1, MenuItem var2) {
      return _lambda_bridge_52(var0, var1, var2);
   }

   private static ItemStack _jvm_bridge_99(Menu var0, Player var1, ItemStack var2) {
      return ThemedMenuContent.item(var0, var1, var2);
   }

   private static void _jvm_bridge_100(Menu var0, Player var1) {
      ThemedMenuContent.render(var0, var1);
   }

   private static InventoryView _jvm_bridge_101(InventorySession var0, Player var1) {
      return var0.open(var1);
   }

   private static BiConsumer _jvm_bridge_102(MenuImpl var0) {
      return _lambda_bridge_53(var0);
   }

   private static void _jvm_bridge_103(MenuImpl var0, int var1, MenuItem var2) {
      var0.setItem(var1, var2);
   }
}
