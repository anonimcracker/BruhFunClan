package me.arial.menu;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import me.arial.api.menu.Menu;
import me.arial.api.menu.MenuItem;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.theme.SharedClanMenuTheme;
import t.me.bruhstudio.bruhfunclan.theme.ThemedMenuContent;

public class MenuListener implements Listener {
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
   private final Map<Inventory, Menu> menus;
   private final Plugin plugin;
   private static String[] _c_828748;
   private static byte[][] _b_44a47b;

   public MenuListener(Plugin var1, Map<Inventory, Menu> var2) {
      this.menus = var2;
      this.plugin = var1;
   }

   @EventHandler
   public void onInvClick(InventoryClickEvent var1) {
      this._native_api_13(var1);
   }

   @EventHandler
   public void onInvDrag(InventoryDragEvent var1) {
      this._native_api_14(var1);
   }

   @EventHandler
   public void onInvClose(InventoryCloseEvent var1) {
      this._native_api_15(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onInvOpen(InventoryOpenEvent var1) {
      this._native_api_16(var1);
   }

   private static Runnable _lambda_bridge_6(MenuListener var0, Menu var1, Inventory var2) {
      switch ((3171 * 3172 & 1) != 0 ? 201722954 : 2079852278) {
         case 201722954:
            throw null;
         case 2079852278:
            return _jvm_bridge_18(var0, var1, var2);
         default:
            throw null;
      }
   }

   private static void _sec_452539() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_c966e2(int var0, int var1) {
      String var2 = _c_828748[var0];
      switch (var2 != null ? -1421309871 : 753875815) {
         case -1421309871:
            return var2;
         case 753875815:
            byte[] var3 = _b_44a47b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               111,
               92,
               11,
               34,
               127,
               -66,
               -66,
               -47,
               -12,
               -49,
               112,
               -115,
               -21,
               -19,
               93,
               -126,
               -10,
               1,
               -30,
               -103,
               96,
               30,
               42,
               -17,
               34,
               -45,
               -27,
               -92,
               125,
               0,
               49,
               127
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 292186301 : -476344446) {
                  case -476344446:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_828748[var0] = var7;
                     return var7;
                  case 292186301:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (751825383) {
                        case 751825383:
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
      _b_44a47b[0] = new byte[]{-97, -46, 78, 80, -52, 37, -16, -81, 75, 26, 56, -2, 65, 114};
      _b_44a47b[1] = new byte[]{73, -116, 105, -62, 65, 106, -120, 49, -46, 10, 3, 99, -47, 53, 63, 114, -98, -42, -107, 121, 68, -38, 78, 3};
      _b_44a47b[2] = new byte[]{-13, 106, 52, 124, -96, -102, -105, -115, 53};
      _b_44a47b[3] = new byte[]{-69, 79, -22, -118, -28, -96, 92};
      _b_44a47b[4] = new byte[]{34, -83, -105, 44, 38};
      _b_44a47b[5] = new byte[]{-7, 113, 71, 74, -23, -110};
   }

   private void _native_api_13(InventoryClickEvent var1) {
      switch ((9594 * 9595 & 1) != 0 ? 1021183203 : -668597128) {
         case -668597128:
            Menu var2 = this.menus.get(var1.getView().getTopInventory());
            switch (var2 != null ? 576214729 : 210703238) {
               case 576214729:
                  var2.onClick().accept(var1);
                  MenuItem var3 = var2.getItem(var1.getRawSlot());
                  switch (var3 != null ? -53343449 : -359248001) {
                     case -53343449:
                        var3.onClick().accept(var1);
                        switch (var3.clickSound() != null ? -142034694 : 235637177) {
                           case -142034694:
                              ((Player)var1.getWhoClicked()).playSound(var1.getWhoClicked().getEyeLocation(), var3.clickSound(), 1.0F, 1.0F);
                           case 235637177:
                              break;
                           default:
                              throw null;
                        }
                     case -359248001:
                        _jvm_bridge_20(var2, (Player)var1.getWhoClicked());
                        break;
                     default:
                        throw null;
                  }
               case 210703238:
                  return;
               default:
                  throw null;
            }
         case 1021183203:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14(InventoryDragEvent var1) {
      switch ((2777 * 2778 & 1) != 0 ? 82755470 : 1028701204) {
         case 82755470:
            throw null;
         case 1028701204:
            Menu var2 = this.menus.get(var1.getView().getTopInventory());
            switch (var2 != null ? 537464283 : -1978987520) {
               case 537464283:
                  var2.onDrag().accept(var1);
               case -1978987520:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_15(InventoryCloseEvent var1) {
      switch ((4539 * 4540 & 1) != 0 ? 1215949450 : -963308500) {
         case -963308500:
            HumanEntity var3 = var1.getPlayer();
            switch (var3 instanceof Player ? -296008325 : 1479783917) {
               case -296008325:
                  Player var2 = (Player)var3;
                  _jvm_bridge_21(var2);
               case 1479783917:
                  Menu var4 = this.menus.get(var1.getView().getTopInventory());
                  switch (var4 != null ? -997727754 : -777237890) {
                     case -997727754:
                        var4.onClose().accept(var1);
                        switch (var4.removeOnClose() ? -1760786095 : 323136555) {
                           case -1760786095:
                              switch (this.plugin.isEnabled() ? 1335135732 : -2003702156) {
                                 case -2003702156:
                                    break;
                                 case 1335135732:
                                    Inventory var5 = var1.getView().getTopInventory();
                                    Bukkit.getScheduler().runTask(this.plugin, _jvm_bridge_22(this, var4, var5));
                                    break;
                                 default:
                                    throw null;
                              }
                           case 323136555:
                              break;
                           default:
                              throw null;
                        }
                     case -777237890:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1215949450:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16(InventoryOpenEvent var1) {
      switch ((8798 * 8799 & 1) != 0 ? -475688804 : 64923297) {
         case -475688804:
            throw null;
         case 64923297:
            HumanEntity var3 = var1.getPlayer();
            switch (var3 instanceof Player ? -1544432041 : 1936407989) {
               case -1544432041:
                  Player var2 = (Player)var3;
                  _jvm_bridge_23(this.menus.get(var1.getInventory()), var2);
               case 1936407989:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_17(Menu var1, Inventory var2) {
      switch ((2456 * 2457 & 1) != 0 ? 838621466 : -1260322111) {
         case -1260322111:
            switch (var1.removeOnClose() ? -1287864192 : -1166577357) {
               case -1287864192:
                  switch (var2.getViewers().isEmpty() ? -1809737584 : 1759004854) {
                     case -1809737584:
                        switch (this.menus.remove(var2, var1) ? 7568726 : -2068079863) {
                           case -2068079863:
                              break;
                           case 7568726:
                              var2.clear();
                              break;
                           default:
                              throw null;
                        }
                     case 1759004854:
                        break;
                     default:
                        throw null;
                  }
               case -1166577357:
                  return;
               default:
                  throw null;
            }
         case 838621466:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_18(MenuListener var0, Menu var1, Inventory var2) {
      return () -> this._native_api_17(var1, var2);
   }

   private static void _native_clinit_19() {
      _c_828748 = new String[6];
      _b_44a47b = new byte[6][];
      _str_chunk_0();
      _sec_452539();
   }

   private static void _jvm_bridge_20(Menu var0, Player var1) {
      ThemedMenuContent.render(var0, var1);
   }

   private static void _jvm_bridge_21(Player var0) {
      SharedClanMenuTheme.closed(var0);
   }

   private static Runnable _jvm_bridge_22(MenuListener var0, Menu var1, Inventory var2) {
      return _lambda_bridge_6(var0, var1, var2);
   }

   private static void _jvm_bridge_23(Menu var0, Player var1) {
      SharedClanMenuTheme.opened(var0, var1);
   }
}
