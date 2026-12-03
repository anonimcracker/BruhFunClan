package t.me.bruhstudio.bruhfunclan.fun;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanSettings.ClanSetting;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.data.Ageable;
import org.bukkit.block.data.BlockData;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Trident;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockFertilizeEvent;
import org.bukkit.event.entity.EntityBreedEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityPlaceEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerFishEvent.State;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.projectiles.ProjectileSource;
import t.me.bruhstudio.bruhfunclan.ClansPlugin;
import t.me.bruhstudio.bruhfunclan.configuration.KillEntityExpConfig;
import t.me.bruhstudio.bruhfuncraftutil.api.CraftCompletedEvent;

public class FunQuests implements Listener {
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
   private final Fun fun;
   private Map<String, FunQuests.Def> errandPool = new LinkedHashMap<>();
   private Map<String, FunQuests.Def> challengePool = new LinkedHashMap<>();
   private Map<String, FunQuests.Def> legacyErrands = new LinkedHashMap<>();
   private Map<String, FunQuests.Def> legacyChallenges = new LinkedHashMap<>();
   private final Map<UUID, FunQuests.CraftBatch> pendingCrafts = new HashMap<>();
   private Map<String, FunQuests.MigrationRule> errandMigrations = Map.of();
   private Map<String, FunQuests.MigrationRule> challengeMigrations = Map.of();
   private static String[] _c_582f03;
   private static byte[][] _b_418e6b;

   public void reload() {
      this._native_api_60();
   }

   private Map<String, FunQuests.MigrationRule> migrationRules(String var1) {
      return this._native_api_61(var1);
   }

   private Map<String, FunQuests.Def> parse(String var1) {
      return this._native_api_62(var1);
   }

   private Set<Material> materials(Object var1) {
      return this._native_api_63(var1);
   }

   public FunQuests.Def errandDef(String var1) {
      return this._native_api_64(var1);
   }

   public FunQuests.Def challengeDef(String var1) {
      return this._native_api_65(var1);
   }

   public List<FunStore.Quest> errandsOf(Player var1) {
      return this._native_api_66(var1);
   }

   public FunStore.Challenge[] challengesOf(Clan var1) {
      return this._native_api_67(var1);
   }

   private boolean matches(FunQuests.Def var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7) {
      return this._native_api_68(var1, var2, var3, var4, var5, var6, var7);
   }

   private boolean weaponMatches(String var1, String var2) {
      return this._native_api_69(var1, var2);
   }

   private long convertedProgress(long var1, long var3, long var5) {
      return this._native_api_70(var1, var3, var5);
   }

   private void migrateErrand(String var1, String var2, int var3, FunStore.Quest var4) {
      this._native_api_71(var1, var2, var3, var4);
   }

   private void migrateChallenge(String var1, int var2, FunStore.Challenge var3) {
      this._native_api_72(var1, var2, var3);
   }

   public void progress(Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8) {
      this._native_api_73(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void progress(Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8, int var10) {
      this._native_api_74(var1, var2, var3, var4, var5, var6, var7, var8, var10);
   }

   private long addErrand(Player var1, Clan var2, int var3, FunStore.Quest var4, FunQuests.Def var5, long var6, String var8) {
      return this._native_api_75(var1, var2, var3, var4, var5, var6, var8);
   }

   private long addChallenge(Player var1, Clan var2, int var3, FunStore.Challenge var4, FunQuests.Def var5, long var6) {
      return this._native_api_76(var1, var2, var3, var4, var5, var6);
   }

   private void give(Player var1, List<ItemStack> var2) {
      this._native_api_77(var1, var2);
   }

   public void deliverErrand(Player var1, Clan var2, int var3, InventoryClickEvent var4) {
      this._native_api_78(var1, var2, var3, var4);
   }

   public void deliverChallenge(Player var1, Clan var2, int var3, InventoryClickEvent var4) {
      this._native_api_79(var1, var2, var3, var4);
   }

   private boolean plain(ItemStack var1) {
      return this._native_api_80(var1);
   }

   private boolean hasDeliveryInput(Player var1, FunQuests.Def var2, InventoryClickEvent var3) {
      return this._native_api_81(var1, var2, var3);
   }

   private long takeItems(Player var1, FunQuests.Def var2, long var3, InventoryClickEvent var5) {
      return this._native_api_82(var1, var2, var3, var5);
   }

   private String weaponKey(EntityDeathEvent var1, Player var2) {
      return this._native_api_83(var1, var2);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onShoot(EntityShootBowEvent var1) {
      this._native_api_84(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onDamage(EntityDamageByEntityEvent var1) {
      this._native_api_85(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onDeath(EntityDeathEvent var1) {
      this._native_api_86(var1);
   }

   @EventHandler(
      priority = EventPriority.LOWEST
   )
   public void onTotemDeath(PlayerDeathEvent var1) {
      this._native_api_87(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onFertilize(BlockFertilizeEvent var1) {
      this._native_api_88(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onBreak(BlockBreakEvent var1) {
      this._native_api_89(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onCraft(CraftItemEvent var1) {
      this._native_api_90(var1);
   }

   private long countCraftResult(Player var1, ItemStack var2) {
      return this._native_api_91(var1, var2);
   }

   private void finishCraft(Player var1) {
      this._native_api_92(var1);
   }

   public void flushPendingCrafts() {
      this._native_api_93();
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void beforeInventoryClick(InventoryClickEvent var1) {
      this._native_api_94(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onInventoryClose(InventoryCloseEvent var1) {
      this._native_api_95(var1);
   }

   @EventHandler(
      priority = EventPriority.LOWEST,
      ignoreCancelled = true
   )
   public void beforeInteraction(PlayerInteractEvent var1) {
      this._native_api_96(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onDrop(PlayerDropItemEvent var1) {
      this._native_api_97(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onQuit(PlayerQuitEvent var1) {
      this._native_api_98(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onBreed(EntityBreedEvent var1) {
      this._native_api_99(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onConsume(PlayerItemConsumeEvent var1) {
      this._native_api_100(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onEntityPlace(EntityPlaceEvent var1) {
      this._native_api_101(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.MONITOR
   )
   public void onFish(PlayerFishEvent var1) {
      this._native_api_102(var1);
   }

   public FunQuests(Fun var1) {
      this.fun = var1;
      this.reload();
      this.registerBruhFunCraftUtilListener();
   }

   private void registerBruhFunCraftUtilListener() {
      this._native_api_103();
   }

   private static Predicate _lambda_bridge_47() {
      return _jvm_bridge_106();
   }

   private static BiFunction _lambda_bridge_48() {
      return _jvm_bridge_107();
   }

   private static ToLongFunction _lambda_bridge_49() {
      return _jvm_bridge_108();
   }

   private static Runnable _lambda_bridge_50(FunQuests var0, Player var1, FunQuests.CraftBatch var2) {
      switch ((7932 * 7933 & 1) != 0 ? -50223141 : -1161681664) {
         case -1161681664:
            return _jvm_bridge_109(var0, var1, var2);
         case -50223141:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_4686c4() {
   }

   static {
      _native_clinit_110();
   }

   private static String _str_1459e7(int var0, int var1) {
      String var2 = _c_582f03[var0];
      switch (var2 != null ? -1155020473 : -988455963) {
         case -1155020473:
            return var2;
         case -988455963:
            byte[] var3 = _b_418e6b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -32,
               -26,
               45,
               -117,
               -62,
               49,
               52,
               -35,
               60,
               -78,
               98,
               -50,
               -77,
               -48,
               -74,
               30,
               6,
               -60,
               99,
               -92,
               -68,
               -24,
               89,
               -62,
               99,
               -122,
               -36,
               14,
               108,
               -41,
               121,
               119
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1986821978 : 1623773010) {
                  case -1986821978:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1591906555) {
                        case -1591906555:
                           continue;
                        default:
                           throw null;
                     }
                  case 1623773010:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_582f03[var0] = var7;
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
      _b_418e6b[0] = new byte[]{-86, 119, 13, -97, -121, -68, 93, -53, 114, 39, 73, -41, -16, 74, -106, 14, 83, 30, 84, -66, -11, 112};
      _b_418e6b[1] = new byte[]{-24, 82, 46, 1, -63, -109, 54};
      _b_418e6b[2] = new byte[]{-67, -17, 102, -82, -112, 53, 112, -13, 103, -96};
      _b_418e6b[3] = new byte[]{17, -4, -74};
      _b_418e6b[4] = new byte[]{59, -15, -45, -21, 3};
      _b_418e6b[5] = new byte[]{105, 12, 17, -118, 66, -60};
      _b_418e6b[6] = new byte[]{81, 11, 99, 24};
      _b_418e6b[7] = new byte[]{-53, 47, -122, -50, -32, -71, -124, -102, 18};
      _b_418e6b[8] = new byte[]{-4, -105, -126, 74};
      _b_418e6b[9] = new byte[]{38, -115, -20, 24, 21, 93, -28, 84};
      _b_418e6b[10] = new byte[]{-97, 123, 47, -92};
      _b_418e6b[11] = new byte[]{93};
      _b_418e6b[12] = new byte[]{69, -52, -98, -15};
      _b_418e6b[13] = new byte[]{39, -69, -54, -109};
      _b_418e6b[14] = new byte[]{95, 109, 17, 58};
   }

   private static void _str_chunk_1() {
      _b_418e6b[15] = new byte[]{-66, -36, 87, -36, -115, 30};
      _b_418e6b[16] = new byte[]{38, -5, 124, 109, 28, 39};
      _b_418e6b[17] = new byte[]{-56, 46, -96, 82, -19, -2, -88};
      _b_418e6b[18] = new byte[]{95, 104, -2, -107, 110, -66, -16};
      _b_418e6b[19] = new byte[]{-99, -100, 25, 109, -95, 74, 15, 100, 92, -49, 93, 118, -48};
      _b_418e6b[20] = new byte[]{-11, 118, 80, -50};
      _b_418e6b[21] = new byte[]{-100, 9, -91, 79, -81, -49, -70};
      _b_418e6b[22] = new byte[]{18, -60, -56, 10, 63, 30, -34, 87, -56, -117, -56, 81, 71, -22, 94, -110, -12, -21, -54, 33, 66, -41, -81, 92};
      _b_418e6b[23] = new byte[]{116, -41, -35, -124};
      _b_418e6b[24] = new byte[]{111, -73, 29, 106, 68};
      _b_418e6b[25] = new byte[]{-96, 94, 82, -37, -113, -101, 77};
      _b_418e6b[26] = new byte[]{90, -80, -118, -87, 111};
      _b_418e6b[27] = new byte[]{-53, -5, -2, 24, -5, 44, -7};
      _b_418e6b[28] = new byte[]{-126, -127, 52, -29, -74, 84, 38};
      _b_418e6b[29] = new byte[]{-127, -119, 124, 81, -74};
   }

   private static void _str_chunk_2() {
      _b_418e6b[30] = new byte[]{32, -1, -84, 55, 22, 57, -92, 103};
      _b_418e6b[31] = new byte[]{23, 89, -118};
      _b_418e6b[32] = new byte[]{13, -59, -53, 107, 63, 2, -46, 57};
      _b_418e6b[33] = new byte[]{-47, -2, 57, -13, -9, 46, 59, -66, 26, -70, 45, -65, -125, -50, -66, 120, 48, -128, 103, -40, -122, -10, 93};
      _b_418e6b[34] = new byte[]{14, 43, 65, -107, 40, -5, 67, -40, -59, 111, 85, -39, 92, 27, -58, 30, -17, 85, 9, -89, 64, 37, 37, -39, -118};
      _b_418e6b[35] = new byte[]{76, -76, -117, 55, 106, 100, -119, 122, -121, -16, -97, 123, 30, -124, 12, -68, -83, -54, -64, 2, 23, -91, -29, 99, -64};
      _b_418e6b[36] = new byte[]{12, -72, -44, -96, 37, 121, -52, -71, -48, -26, -103, -87, 72, -103, 74, 53, -3, -116};
      _b_418e6b[37] = new byte[]{104, 104, 28, 65, 65, -87, 90, 18, -66, 32, 68};
      _b_418e6b[38] = new byte[]{88, -76, 48, -5, 111, 125};
      _b_418e6b[39] = new byte[]{-80, -13, 105};
      _b_418e6b[40] = new byte[]{-116, -11, -78, 39, -91, 52, -12, 126, 80, -85, -5, 46, -42, -44, 45, -74, 99};
      _b_418e6b[41] = new byte[]{-33, -34, -3, -51, -3};
      _b_418e6b[42] = new byte[]{-48, -6, 30, 106, -23, 38, 3, 51, 25};
      _b_418e6b[43] = new byte[]{91, -119, 72, 12, 114, 72, 14, 84, -110, -54, 27};
      _b_418e6b[44] = new byte[]{-84, -39, -114, -69, -119, 21, -99, -73, 108, -127, -54, -2, -28, -88, 3, 40, 80, -13, -35, -124};
   }

   private static void _str_chunk_3() {
      _b_418e6b[45] = new byte[]{112, -103, -60, 93, 93, 67, -46, 0, -86, -42, -60, 17, 56, -73, 19, -42, -112, -92, -118, 108, 43};
      _b_418e6b[46] = new byte[]{109, -100, -3, -1, 64, 70, -21, -94, -73, -115, -73, -71, 51, -89};
      _b_418e6b[47] = new byte[]{21, 77, 55, -122, 48, -127, 36, -118, -43, 21, 115, -61, 93, 60, -68, 15, -6, 106, 102, -72, 79, 77, 85};
      _b_418e6b[48] = new byte[]{-33, 121, 109, 56, -14, -93, 123, 101, 5, 54, 109, 114, -121, 70, -27, -90, 63, 64, 111, 15, -113, 107, 25, 113};
      _b_418e6b[49] = new byte[]{-98, -43, -106, -40};
      _b_418e6b[50] = new byte[]{-54, -127, -33, 116, -25, 91, -55, 41, 16, -112, -110, 53, -101, -83, 66, -24, 60};
      _b_418e6b[51] = new byte[]{84, -21, 7, 9, 114, 49, 12};
      _b_418e6b[52] = new byte[]{-19, 17, 92, -68, -60, -48, 68, -90, 58, 88, 76, -15, -81, 48, -40, 59};
      _b_418e6b[53] = new byte[]{125, 69, 122, 86, 77, -110, 125, 12, -95};
      _b_418e6b[54] = new byte[]{127, -71, -74, -44, 82, 119};
      _b_418e6b[55] = new byte[]{
         -115,
         -82,
         -19,
         102,
         -11,
         53,
         -21,
         32,
         77,
         -89,
         -69,
         51,
         -50,
         -33,
         116,
         -72,
         125,
         -48,
         -69,
         68,
         -61,
         -5,
         -102,
         41,
         8,
         -127,
         23,
         -14,
         0,
         -59,
         -67,
         -109,
         -41,
         -31,
         -16,
         106,
         -11,
         20,
         -21,
         52,
         67,
         -96,
         -116,
         41,
         -57,
         -58,
         119,
         -13,
         107,
         -57,
         -86,
         105,
         -45,
         -21,
         -102,
         62
      };
      _b_418e6b[56] = new byte[]{106, 28, 47, 7, 11, -34, 61, 93, -7, 19, 109, 67, 99, 59};
      _b_418e6b[57] = new byte[]{-89, -101, 71, -83, -99, 72, 10, -5, 123, -38, 25, -26, -24, -91, -36, 40, 15, -66, 28, -126, -7, -127, 53, -24};
      _b_418e6b[58] = new byte[]{-61, 11, -119, 83, -94, -50, -122, 7, 66};
      _b_418e6b[59] = new byte[]{51, 3, -57, -19, 94, -39, -35};
   }

   private static void _str_chunk_4() {
      _b_418e6b[60] = new byte[]{113, 100, 9, -118, 71};
      _b_418e6b[61] = new byte[]{77, -114, -39, 37, 111, 88};
   }

   private void _native_api_60() {
      switch ((9188 * 9189 & 1) != 0 ? 522524987 : 271689662) {
         case 271689662:
            _jvm_bridge_111(this);
            this.errandPool = _jvm_bridge_112(
               this,
               new String(
                  new char[]{
                     (char)('解' ^ '覆'),
                     (char)('\uedc5' ^ '\uedb7'),
                     (char)(6694 ^ 6740),
                     (char)('췱' ^ '춐'),
                     (char)(28016 ^ 27934),
                     (char)(23332 ^ 23360),
                     (char)(4353 ^ 4466),
                     (char)('뙟' ^ '뙱'),
                     (char)('\ue34e' ^ '\ue33e'),
                     (char)(17032 ^ 17127),
                     (char)(27340 ^ 27299),
                     (char)(14673 ^ 14653)
                  }
               )
            );
            this.challengePool = _jvm_bridge_113(
               this,
               new String(
                  new char[]{
                     (char)('龀' ^ '鿣'),
                     (char)('퇒' ^ '톺'),
                     (char)(28592 ^ 28625),
                     (char)('ꬫ' ^ 'ꭇ'),
                     (char)(7483 ^ 7511),
                     (char)(16835 ^ 16806),
                     (char)(7442 ^ 7548),
                     (char)(6401 ^ 6502),
                     (char)(27922 ^ 28023),
                     (char)('\ud935' ^ '\ud946'),
                     (char)(28070 ^ 28040),
                     (char)('闦' ^ '閖'),
                     (char)('\uee2c' ^ '\uee43'),
                     (char)('\ue1e2' ^ '\ue18d'),
                     (char)(5212 ^ 5168)
                  }
               )
            );
            this.legacyErrands = _jvm_bridge_114(
               this,
               new String(
                  new char[]{
                     (char)(29224 ^ 29252),
                     (char)('菡' ^ '莄'),
                     (char)(5019 ^ 5116),
                     (char)('쥼' ^ '줝'),
                     (char)(15647 ^ 15740),
                     (char)(32455 ^ 32446),
                     (char)('뢠' ^ '뢎'),
                     (char)('ꢟ' ^ '꣺'),
                     (char)('阠' ^ '陒'),
                     (char)('첿' ^ '쳍'),
                     (char)('而' ^ '聭'),
                     (char)('홬' ^ '혂'),
                     (char)('휙' ^ '흽'),
                     (char)('蹷' ^ '踄'),
                     (char)(12748 ^ 12770),
                     (char)('ꉬ' ^ 'ꈜ'),
                     (char)(29898 ^ 29861),
                     (char)(6112 ^ 6031),
                     (char)(26782 ^ 26866)
                  }
               )
            );
            this.legacyChallenges = _jvm_bridge_115(this, _str_1459e7(0, 1967649830));
            this.errandMigrations = _jvm_bridge_116(this, _str_1459e7(1, -344865171));
            this.challengeMigrations = _jvm_bridge_117(this, _str_1459e7(2, 1227514174));
            return;
         case 522524987:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, FunQuests.MigrationRule> _native_api_61(String var1) {
      switch ((4976 * 4977 & 1) != 0 ? 78435936 : -465882373) {
         case -465882373:
            ConfigurationSection var2 = this.fun
               .cfg
               .getConfigurationSection(
                  new String(
                        new char[]{
                           (char)(4373 ^ 4452),
                           (char)('騼' ^ '驉'),
                           (char)(23929 ^ 23836),
                           (char)('즤' ^ '짗'),
                           (char)('銗' ^ '鋣'),
                           (char)('馳' ^ '馞'),
                           (char)(8991 ^ 9074),
                           (char)('섵' ^ '셜'),
                           (char)('슨' ^ '싏'),
                           (char)(11920 ^ 12002),
                           (char)('讻' ^ '诚'),
                           (char)('꼦' ^ '꽒'),
                           (char)(11345 ^ 11320),
                           (char)(11799 ^ 11896),
                           (char)(28481 ^ 28463),
                           (char)(32080 ^ 32126)
                        }
                     )
                     + var1
               );
            switch (var2 == null ? -1536051292 : 852504037) {
               case -1536051292:
                  return Map.of();
               case 852504037:
                  HashMap var3 = new HashMap();
                  Iterator var4 = var2.getKeys((((55612471 ^ -55612471) + ((55612471 & -55612471) << 1)) != 0)).iterator();

                  while (true) {
                     switch (var4.hasNext() ? -1943460819 : -1601107318) {
                        case -1943460819:
                           String var5 = (String)var4.next();
                           var3.put(
                              var5,
                              new FunQuests.MigrationRule(
                                 var2.getString(
                                    var5 + new String(new char[]{(char)(17920 ^ 17966), (char)('쎈' ^ '쏣'), (char)('늅' ^ '닠'), (char)(4620 ^ 4725)}), var5
                                 ),
                                 var2.getLong(
                                    var5
                                       + new String(
                                          new char[]{
                                             (char)('흄' ^ '흪'),
                                             (char)(12264 ^ 12184),
                                             (char)(12895 ^ 12845),
                                             (char)(5478 ^ 5385),
                                             (char)('\uee51' ^ '\uee36'),
                                             (char)(30116 ^ 30166),
                                             (char)(32403 ^ 32502),
                                             (char)('\ud908' ^ '\ud97b'),
                                             (char)(24866 ^ 24913),
                                             (char)('覘' ^ '覵'),
                                             (char)('묣' ^ '뭎'),
                                             (char)(9960 ^ 9885),
                                             (char)(23322 ^ 23414),
                                             (char)('讎' ^ '诺'),
                                             (char)('즄' ^ '짭'),
                                             (char)(22380 ^ 22300),
                                             (char)('\ue02f' ^ '\ue043'),
                                             (char)('\ud8a7' ^ '\ud8ce'),
                                             (char)(22461 ^ 22488),
                                             (char)('푶' ^ '퐄')
                                          }
                                       ),
                                    1L
                                 )
                              )
                           );
                           switch (-1408836845) {
                              case -1408836845:
                                 continue;
                              default:
                                 throw null;
                           }
                        case -1601107318:
                           return Map.copyOf(var3);
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case 78435936:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, FunQuests.Def> _native_api_62(String var1) {
      if ((246 * 247 & 1) != 0) {
         throw null;
      } else {
         LinkedHashMap var2 = new LinkedHashMap();

         for (Map var4 : this.fun.cfg.getMapList(var1)) {
            String var5 = String.valueOf(var4.get(_str_1459e7(3, -1344110694)));
            Set var6 = _jvm_bridge_118(this, var4.get(_str_1459e7(4, 228287410)));
            Set var7 = _jvm_bridge_119(this, var4.get(_str_1459e7(5, 1649641195)));
            if (_str_1459e7(6, -1072971778).equals(var4.get(_str_1459e7(7, 650421577)))) {
               Material[] var8 = Material.values();
               int var9 = var8.length;

               for (int var10 = (211613413 ^ -211613413) + ((211613413 & -211613413) << 1); var10 < var9; var10++) {
                  Material var11 = var8[var10];
                  if (var11.name().endsWith(_str_1459e7(8, -2063778237))) {
                     var7.add(var11);
                  }
               }
            }

            HashSet var17 = new HashSet();
            Object var18 = var4.get(_str_1459e7(9, -88799837));
            if (var18 instanceof List) {
               for (Object var21 : (List)var18) {
                  try {
                     var17.add(_jvm_bridge_120(String.valueOf(var21)));
                  } catch (IllegalArgumentException var16) {
                  }
               }
            }

            ArrayList var20 = new ArrayList();
            Object var22 = var4.get(_str_1459e7(10, 1533932051));
            if (var22 instanceof List) {
               for (Object var13 : (List)var22) {
                  String[] var14 = String.valueOf(var13).split(_str_1459e7(11, -1188692089));
                  Material var15 = Material.matchMaterial(var14[202723631 ^ 202723631]);
                  if (var15 != null) {
                     var20.add(
                        new ItemStack(
                           var15,
                           var14.length > -164792023 + 164792024
                              ? Integer.parseInt(var14[2021979684 ^ 2021979685])
                              : (71896362 ^ -71896361) + ((71896362 & -71896361) << 1)
                        )
                     );
                  }
               }
            }

            var2.put(
               var5,
               new FunQuests.Def(
                  var5,
                  String.valueOf(var4.get(_str_1459e7(12, 534662091))),
                  String.valueOf(var4.get(_str_1459e7(13, 2107057331))),
                  String.valueOf(var4.get(_str_1459e7(14, -766513445))),
                  ((Number)var4.get(_str_1459e7(15, 805853994))).longValue(),
                  var6,
                  var7,
                  var17,
                  var4.get(_str_1459e7(16, -1775208271)) == null ? null : String.valueOf(var4.get(_str_1459e7(16, -1775208271))),
                  Boolean.TRUE.equals(var4.get(_str_1459e7(17, -186079673))),
                  Boolean.TRUE.equals(var4.get(_str_1459e7(18, 1788994009))),
                  var20,
                  var4.get(_str_1459e7(19, -883289328)) instanceof Number var23 ? var23.intValue() : -223794826 + 223794826,
                  var4.get(_str_1459e7(20, 689110881)) == null
                     ? (
                        Boolean.TRUE.equals(var4.get(_str_1459e7(18, 1788994009))) && var7.stream().allMatch(_jvm_bridge_121())
                           ? _str_1459e7(21, -1882479060)
                           : null
                     )
                     : String.valueOf(var4.get(_str_1459e7(20, 689110881)))
               )
            );
         }

         return var2;
      }
   }

   private Set<Material> _native_api_63(Object var1) {
      switch ((412 * 413 & 1) != 0 ? 1078972531 : 937296839) {
         case 937296839:
            HashSet var2 = new HashSet();
            switch (var1 instanceof List ? 443726853 : -1848230072) {
               case -1848230072:
                  return var2;
               case 443726853:
                  Iterator var3 = ((List)var1).iterator();

                  while (true) {
                     switch (var3.hasNext() ? 733901187 : -1811883331) {
                        case -1811883331:
                           return var2;
                        case 733901187:
                           Object var4 = var3.next();
                           Material var5 = Material.matchMaterial(String.valueOf(var4));
                           switch (var5 != null ? 1320398004 : -829444603) {
                              case 1320398004:
                                 var2.add(var5);
                              case -829444603:
                                 switch (238622389) {
                                    case 238622389:
                                       continue;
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
               default:
                  throw null;
            }
         case 1078972531:
            throw null;
         default:
            throw null;
      }
   }

   private FunQuests.Def _native_api_64(String var1) {
      switch ((822 * 823 & 1) != 0 ? -1550819892 : -1136387007) {
         case -1550819892:
            throw null;
         case -1136387007:
            return switch (this.errandPool.containsKey(var1) ? -1740020439 : 624612207) {
               case -1740020439 -> {
                  yield this.errandPool.get(var1);
                  switch (600066764) {
                     case 600066764:
                     default:
                        throw null;
                  }
               }
               case 624612207 -> (FunQuests.Def)this.legacyErrands.get(var1);
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private FunQuests.Def _native_api_65(String var1) {
      switch ((5291 * 5292 & 1) != 0 ? -1518578506 : 954243568) {
         case -1518578506:
            throw null;
         case 954243568:
            return switch (this.challengePool.containsKey(var1) ? 481730183 : -53781652) {
               case -53781652 -> (FunQuests.Def)this.legacyChallenges.get(var1);
               case 481730183 -> {
                  yield this.challengePool.get(var1);
                  switch (-1523970905) {
                     case -1523970905:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private List<FunStore.Quest> _native_api_66(Player var1) {
      switch ((7409 * 7410 & 1) != 0 ? -565178803 : -1557420457) {
         case -1557420457:
            String var2 = _jvm_bridge_122(this.fun);
            List var3 = _jvm_bridge_123(this.fun.store, var1.getName(), var2);
            switch (var3 != null ? 1309411598 : -1036636151) {
               case 1309411598:
                  switch (!var3.isEmpty() ? -1072989447 : -96255991) {
                     case -1072989447:
                        int var8 = (218308330 ^ -218308330) + ((218308330 & -218308330) << 1);

                        while (true) {
                           switch (var8 < var3.size() ? 148635439 : -934203707) {
                              case -934203707:
                                 return var3;
                              case 148635439:
                                 _jvm_bridge_124(this, var1.getName(), var2, var8, (FunStore.Quest)var3.get(var8));
                                 var8++;
                                 switch (506385528) {
                                    case 506385528:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -96255991:
                        break;
                     default:
                        throw null;
                  }
               case -1036636151:
                  ArrayList var4 = new ArrayList<>(this.errandPool.values());
                  Collections.shuffle(var4);
                  ArrayList var5 = new ArrayList();
                  int var6 = (105194054 ^ -105194054) + ((105194054 & -105194054) << 1);

                  while (true) {
                     switch (var6
                           < Math.min(
                              this.fun
                                 .cfg
                                 .getInt(
                                    new String(
                                       new char[]{
                                          (char)('\ue112' ^ '\ue177'),
                                          (char)(28142 ^ 28060),
                                          (char)('퀡' ^ '큓'),
                                          (char)(14287 ^ 14254),
                                          (char)(25100 ^ 25186),
                                          (char)(14394 ^ 14430),
                                          (char)(26055 ^ 26036),
                                          (char)(18802 ^ 18780),
                                          (char)('겫' ^ '곈'),
                                          (char)('ꎟ' ^ 'ꏰ'),
                                          (char)(10691 ^ 10678),
                                          (char)(29349 ^ 29387),
                                          (char)(5812 ^ 5824)
                                       }
                                    )
                                 ),
                              var4.size()
                           )
                        ? 619899302
                        : -1642114534) {
                        case -1642114534:
                           _jvm_bridge_127(this.fun.store, var1.getName(), var2, var5);
                           return var5;
                        case 619899302:
                           FunStore.Quest var7 = new FunStore.Quest();
                           var7.key = _jvm_bridge_125((FunQuests.Def)var4.get(var6));
                           var7.target = _jvm_bridge_126((FunQuests.Def)var4.get(var6));
                           var5.add(var7);
                           var6++;
                           switch (-741082474) {
                              case -741082474:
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
         case -565178803:
            throw null;
         default:
            throw null;
      }
   }

   private FunStore.Challenge[] _native_api_67(Clan var1) {
      switch ((550 * 551 & 1) != 0 ? -367302896 : -1891148512) {
         case -1891148512:
            String var2 = var1.getOwner();
            int var3 = this.fun
               .cfg
               .getInt(
                  new String(
                     new char[]{
                        (char)('ꅣ' ^ 'ꄀ'),
                        (char)(24937 ^ 24833),
                        (char)(26575 ^ 26542),
                        (char)(19140 ^ 19112),
                        (char)(14804 ^ 14776),
                        (char)('ꉴ' ^ 'ꈑ'),
                        (char)(22019 ^ 22125),
                        (char)(16260 ^ 16355),
                        (char)(22053 ^ 22080),
                        (char)(31154 ^ 31169),
                        (char)(25809 ^ 25855),
                        (char)('霛' ^ '靸'),
                        (char)('謔' ^ '譻'),
                        (char)('ꦟ' ^ 'ꧪ'),
                        (char)(14619 ^ 14709),
                        (char)('픕' ^ '핡')
                     }
                  )
               );
            FunStore.Challenge[] var4 = _jvm_bridge_128(this.fun.store, var2);
            long var5 = this.fun.cfg.getLong(_str_1459e7(22, -310097263)) * (1590107924613565831L ^ 1590107924612965127L);
            long var7 = System.currentTimeMillis();
            int var9 = -259258049 + 259258049;

            while (true) {
               switch (var9 < var3 ? 1760442133 : -1123243076) {
                  case -1123243076:
                     return var4;
                  case 1760442133:
                     FunStore.Challenge var10000 = switch (var4 == null ? -225854230 : 1477306647) {
                        case -225854230 -> {
                           yield null;
                           switch (867016527) {
                              case 867016527:
                              default:
                                 throw null;
                           }
                        }
                        case 1477306647 -> var4[var9];
                        default -> throw null;
                     };

                     FunStore.Challenge var10 = var10000;
                     switch (var10 != null ? 1060650857 : 137655106) {
                        case 1060650857:
                           _jvm_bridge_129(this, var2, var9, var10);
                        case 137655106:
                           var4_1 = switch (var10 != null ? -886048499 : 234163985) {
                              case -886048499 -> {
                                 label161:
                                 switch (var10.doneAt > 0L ? 1837675001 : -1942289558) {
                                    case -1942289558:
                                    case 1837675001:
                                       switch (var7 - var10.doneAt >= var5 ? -1701505636 : 757434449) {
                                          case -1701505636:
                                             break label161;
                                          case 757434449:
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              }
                              case 234163985 -> {
                                 HashSet var11 = new HashSet();
                                 switch (var4 != null ? -363079232 : -311571491) {
                                    case -363079232:
                                       int var12 = (2892749 ^ -2892749) + ((2892749 & -2892749) << 1);

                                       label170:
                                       while (true) {
                                          switch (var12 < var3 ? 1921399323 : -449890023) {
                                             case -449890023:
                                                break label170;
                                             case 1921399323:
                                                switch (var4[var12] != null ? 924241908 : 600629886) {
                                                   case 924241908:
                                                      switch (var12 != var9 ? -276420257 : 705531051) {
                                                         case -276420257:
                                                            var11.add(var4[var12].key);
                                                         case 705531051:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 600629886:
                                                      var12++;
                                                      switch (971558437) {
                                                         case 971558437:
                                                            continue;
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
                                    case -311571491:
                                       ArrayList var15 = new ArrayList();
                                       Iterator var13 = this.challengePool.values().iterator();

                                       while (true) {
                                          switch (var13.hasNext() ? -843761916 : -28620188) {
                                             case -843761916:
                                                FunQuests.Def var17 = (FunQuests.Def)var13.next();
                                                switch (!var11.contains(_jvm_bridge_130(var17)) ? -946365066 : -826180995) {
                                                   case -946365066:
                                                      var15.add(var17);
                                                   case -826180995:
                                                      switch (-2012543965) {
                                                         case -2012543965:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case -28620188:
                                                switch (var15.isEmpty() ? 255767875 : -1949805185) {
                                                   case 255767875:
                                                      var15.addAll(this.challengePool.values());
                                                   case -1949805185:
                                                      switch (!var15.isEmpty() ? -457379110 : -2138231744) {
                                                         case -2138231744:
                                                         case -457379110:
                                                            FunQuests.Def var16 = (FunQuests.Def)var15.get(ThreadLocalRandom.current().nextInt(var15.size()));
                                                            FunStore.Challenge var14 = new FunStore.Challenge();
                                                            var14.key = _jvm_bridge_131(var16);
                                                            var14.target = _jvm_bridge_132(var16);
                                                            _jvm_bridge_133(this.fun.store, var2, var9, var14);
                                                            yield _jvm_bridge_134(this.fun.store, var2);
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
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           var9++;
                           switch (1982855283) {
                              case 1982855283:
                                 continue;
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
         case -367302896:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_68(FunQuests.Def var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7) {
      switch ((9507 * 9508 & 1) != 0 ? -1586456149 : 1344073160) {
         case -1586456149:
            throw null;
         case 1344073160:
            switch (!_jvm_bridge_135(var1).equals(var2) ? 712606827 : -1935697974) {
               case -1935697974:
                  int var9;
                  var9 = -165939585 + 165939584;
                  label207:
                  switch (var2.hashCode()) {
                     case -2026400507:
                        switch (var2.equals(_str_1459e7(27, -627091345)) ? 50134952 : 911960466) {
                           case 50134952:
                              var9 = -1579328275 ^ -1579328279;
                              switch (1439196027) {
                                 case 1439196027:
                                    break label207;
                                 default:
                                    throw null;
                              }
                           case 911960466:
                              break label207;
                           default:
                              throw null;
                        }
                     case 2306910:
                        switch (var2.equals(_str_1459e7(23, 1136425183)) ? -180901376 : -355010150) {
                           case -355010150:
                              break label207;
                           case -180901376:
                              var9 = (186622884 ^ -186622884) + ((186622884 & -186622884) << 1);
                              switch (1760430727) {
                                 case 1760430727:
                                    break label207;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 63463647:
                        switch (var2.equals(_str_1459e7(24, -1602944051)) ? 89825357 : 1104089664) {
                           case 89825357:
                              var9 = -253188515 + 253188516;
                              switch (729853030) {
                                 case 729853030:
                                    break label207;
                                 default:
                                    throw null;
                              }
                           case 1104089664:
                              break label207;
                           default:
                              throw null;
                        }
                     case 64383488:
                        switch (var2.equals(_str_1459e7(26, 1692796153)) ? -1265515113 : 521446779) {
                           case -1265515113:
                              var9 = (73883286 ^ -73883283) + ((73883286 & -73883283) << 1);
                              switch (-1710605420) {
                                 case -1710605420:
                                    break label207;
                                 default:
                                    throw null;
                              }
                           case 521446779:
                              break label207;
                           default:
                              throw null;
                        }
                     case 76210407:
                        switch (var2.equals(_str_1459e7(29, -1726995663)) ? 311146974 : 575534875) {
                           case 311146974:
                              var9 = (51578555 ^ -51578549) + ((51578555 & -51578549) << 1);
                           case 575534875:
                              break label207;
                           default:
                              throw null;
                        }
                     case 1415010121:
                        switch (var2.equals(_str_1459e7(25, 103676168)) ? 1246033592 : 1852132812) {
                           case 1246033592:
                              var9 = (81997244 ^ -81997242) + ((81997244 & -81997242) << 1);
                              switch (-1005611011) {
                                 case -1005611011:
                                    break label207;
                                 default:
                                    throw null;
                              }
                           case 1852132812:
                              break label207;
                           default:
                              throw null;
                        }
                     case 1669498844:
                        switch (var2.equals(_str_1459e7(28, 995567649)) ? -812577264 : 1003663293) {
                           case -812577264:
                              var9 = 1774040252 ^ 1774040249;
                              switch (2110073456) {
                                 case 2110073456:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1003663293:
                              break;
                           default:
                              throw null;
                        }
                  }

                  switch (var9) {
                     case 0:
                        switch (!_jvm_bridge_136(var1).isEmpty() ? 886298518 : -140687285) {
                           case 886298518:
                              switch (!_jvm_bridge_137(var1).contains(var4) ? -752507848 : 1248570262) {
                                 case -752507848:
                                    return ((236455681 ^ 236455681) != 0);
                                 case 1248570262:
                                    break;
                                 default:
                                    throw null;
                              }
                           case -140687285:
                              switch (_jvm_bridge_138(var1) != null ? 973182227 : 2082632680) {
                                 case 973182227:
                                    switch (!_jvm_bridge_140(this, _jvm_bridge_139(var1), var5) ? -1682813001 : 2084941881) {
                                       case -1682813001:
                                          return ((-179091648 + 179091648) != 0);
                                       case 2084941881:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 2082632680:
                                    switch (_jvm_bridge_141(var1) ? -24485747 : -601523123) {
                                       case -24485747:
                                          switch (!var6 ? 1435656783 : -140838332) {
                                             case -140838332:
                                                break;
                                             case 1435656783:
                                                return ((-108675687 + 108675687) != 0);
                                             default:
                                                throw null;
                                          }
                                       case -601523123:
                                          return ((-137520979 + 137520980) != 0);
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1:
                     case 2:
                        switch (!_jvm_bridge_142(var1).contains(var3) ? 651043432 : 711370140) {
                           case 651043432:
                              return (((50759646 ^ -50759646) + ((50759646 & -50759646) << 1)) != 0);
                           case 711370140:
                              switch (_str_1459e7(21, -1882479060).equals(_jvm_bridge_143(var1)) ? 1292478309 : -831192946) {
                                 case 1292478309:
                                    label235:
                                    switch (var5 != null ? -7577877 : 59783054) {
                                       case -7577877:
                                          switch (var5.endsWith(_str_1459e7(30, -3651169)) ? 221765635 : 1285610516) {
                                             case 221765635:
                                                break label235;
                                             case 1285610516:
                                                return ((1900364673 ^ 1900364673) != 0);
                                             default:
                                                throw null;
                                          }
                                       case 59783054:
                                          return ((1900364673 ^ 1900364673) != 0);
                                       default:
                                          throw null;
                                    }
                                 case -831192946:
                                    return ((switch (_jvm_bridge_144(var1) ? 1154789591 : 706972902) {
                                       case 1154789591 -> {
                                          switch (var7 ? -1771841839 : 334198569) {
                                             case -1771841839:
                                                break;
                                             case 334198569:
                                                yield -111836146 + 111836146;
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 706972902 -> {
                                          yield 1417365929 ^ 1417365928;
                                          switch (-859450671) {
                                             case -859450671:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    }) != 0);
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 3:
                     case 4:
                     case 5:
                     case 6:
                        return _jvm_bridge_145(var1).contains(var3);
                     default:
                        return ((-1437321199 ^ -1437321200) != 0);
                  }
               case 712606827:
                  return (((232710296 ^ -232710296) + ((232710296 & -232710296) << 1)) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_69(String var1, String var2) {
      switch ((2935 * 2936 & 1) != 0 ? -1412166967 : 1271658012) {
         case -1412166967:
            throw null;
         case 1271658012:
            switch (var2 == null ? 1146292453 : -1069482629) {
               case -1069482629:
                  int var4;
                  var4 = (102137030 ^ -102137031) + ((102137030 & -102137031) << 1);
                  label67:
                  switch (var1.hashCode()) {
                     case -1406552751:
                        switch (var1.equals(
                              new String(
                                 new char[]{
                                    (char)(12164 ^ 12230),
                                    (char)('눵' ^ '뉺'),
                                    (char)('蚔' ^ '蛃'),
                                    (char)(9870 ^ 9937),
                                    (char)(18852 ^ 18923),
                                    (char)('텮' ^ '턼'),
                                    (char)('\ue6e2' ^ '\ue6bd'),
                                    (char)('멎' ^ '먍'),
                                    (char)(9950 ^ 9868),
                                    (char)(20651 ^ 20708),
                                    (char)(7768 ^ 7691),
                                    (char)(7770 ^ 7689),
                                    (char)('\uea31' ^ '\uea73'),
                                    (char)('꼿' ^ '꽰'),
                                    (char)(7039 ^ 6952)
                                 }
                              )
                           )
                           ? 1564068581
                           : -538263279) {
                           case -538263279:
                              break label67;
                           case 1564068581:
                              var4 = -252916813 + 252916814;
                              break label67;
                           default:
                              throw null;
                        }
                     case 79322589:
                        label63:
                        switch (var1.equals(
                              new String(new char[]{(char)('얼' ^ '엯'), (char)('蕁' ^ '蔖'), (char)(24713 ^ 24774), (char)('뭏' ^ '묝'), (char)(20649 ^ 20717)})
                           )
                           ? 1442877113
                           : 40192398) {
                           case 40192398:
                              break;
                           case 1442877113:
                              var4 = -194842557 + 194842557;
                              switch (697357760) {
                                 case 697357760:
                                    break label63;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }
                  return ((switch (var4) {
                     case 0 -> {
                        yield var2.endsWith(
                           new String(
                              new char[]{
                                 (char)(15554 ^ 15517),
                                 (char)(9051 ^ 8968),
                                 (char)('잪' ^ '쟽'),
                                 (char)('\ue2ff' ^ '\ue2b0'),
                                 (char)(16072 ^ 16026),
                                 (char)(7856 ^ 7924)
                              }
                           )
                        );
                        switch (-1936787633) {
                           case -1936787633:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        switch (!var2.equals(_str_1459e7(31, 1576071349)) ? 670286933 : 434642272) {
                           case 670286933:
                              switch (var2.equals(_str_1459e7(32, -1280740946)) ? 260389306 : 1720143545) {
                                 case 260389306:
                                    break;
                                 case 1720143545:
                                    yield 1283509025 ^ 1283509025;
                                    switch (717504876) {
                                       case 717504876:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 434642272:
                              yield 855423119 ^ 855423118;
                              switch (423460151) {
                                 case 423460151:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     default -> var1.equals(var2);
                  }) != 0);
               case 1146292453:
                  return (((183564874 ^ -183564874) + ((183564874 & -183564874) << 1)) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private long _native_api_70(long var1, long var3, long var5) {
      switch ((9072 * 9073 & 1) != 0 ? 1916450199 : 1123175850) {
         case 1123175850:
            switch (var3 <= 0L ? -1180149033 : 2131744061) {
               case -1180149033:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('驽' ^ '騴'),
                           (char)('靿' ^ '霑'),
                           (char)('쐆' ^ '쑰'),
                           (char)('莎' ^ '華'),
                           (char)('뛑' ^ '뚽'),
                           (char)(8125 ^ 8148),
                           (char)('脱' ^ '腕'),
                           (char)(20030 ^ 19998),
                           (char)(11837 ^ 11852),
                           (char)(22630 ^ 22547),
                           (char)('붽' ^ '뷘'),
                           (char)(25041 ^ 24994),
                           (char)(18953 ^ 19069),
                           (char)('롟' ^ '롿'),
                           (char)('롇' ^ '렷'),
                           (char)('閰' ^ '闂'),
                           (char)(27250 ^ 27165),
                           (char)(22441 ^ 22478),
                           (char)(16603 ^ 16553),
                           (char)(16724 ^ 16689),
                           (char)('薴' ^ '藇'),
                           (char)('ꊫ' ^ 'ꋘ'),
                           (char)(14773 ^ 14741),
                           (char)('ꦹ' ^ '꧔'),
                           (char)('싷' ^ '슂'),
                           (char)(12968 ^ 12996),
                           (char)(16698 ^ 16718),
                           (char)(30282 ^ 30243),
                           (char)(15048 ^ 15032),
                           (char)('\ue770' ^ '\ue71c'),
                           (char)('듅' ^ '뒬'),
                           (char)(5416 ^ 5453),
                           (char)(17952 ^ 18002)
                        }
                     )
                  );
               case 2131744061:
                  return switch (var1 > (3857906853741250573L ^ 5365465183113525234L) / var3 ? -1915425974 : 342184941) {
                     case -1915425974 -> {
                        yield var5;
                        switch (-184632800) {
                           case -184632800:
                           default:
                              throw null;
                        }
                     }
                     case 342184941 -> Math.min(var5, Math.max(0L, var1) * var3);
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 1916450199:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_71(String var1, String var2, int var3, FunStore.Quest var4) {
      switch ((9662 * 9663 & 1) != 0 ? -1858275168 : 1158777194) {
         case -1858275168:
            throw null;
         case 1158777194:
            switch (!var4.migrationPending ? -432725458 : 1244944548) {
               case -432725458:
                  FunQuests.MigrationRule var5 = this.errandMigrations.get(var4.key);

                  String var6 = switch (var5 == null ? -219889017 : -1399045675) {
                     case -1399045675 -> _jvm_bridge_146(var5);
                     case -219889017 -> {
                        yield var4.key;
                        switch (1469359596) {
                           case 1469359596:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  FunQuests.Def var7 = this.errandPool.get(var6);
                  switch (var7 != null ? -1389345790 : 1999466195) {
                     case -1389345790:
                        long var8 = switch (var5 == null ? -1354356884 : 388569913) {
                           case -1354356884 -> {
                              yield 1L;
                              switch (1491794008) {
                                 case 1491794008:
                                 default:
                                    throw null;
                              }
                           }
                           case 388569913 -> _jvm_bridge_147(var5);
                           default -> throw null;
                        };
                        switch (var6.equals(var4.key) ? -90625122 : 1495644936) {
                           case -90625122:
                              switch (var4.target != _jvm_bridge_148(var7) ? -1425397000 : -490317300) {
                                 case -1425397000:
                                    break;
                                 case -490317300:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1495644936:
                              String var10 = var4.key;
                              long var11 = var4.target;
                              long var13 = var4.progress;
                              boolean var15 = var4.done;
                              var4.migrationPending = (((165640626 ^ -165640625) + ((165640626 & -165640625) << 1)) != 0);
                              var4.key = var6;
                              var4.target = _jvm_bridge_149(var7);

                              var4.progress = switch (var4.done ? -774082867 : 1145282466) {
                                 case -774082867 -> {
                                    yield var4.target;
                                    switch (481642910) {
                                       case 481642910:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1145282466 -> _jvm_bridge_150(this, var4.progress, var8, var4.target);
                                 default -> throw null;
                              };
                              _jvm_bridge_151(this.fun.store, var1, var2, var3, var10, var11, var13, var15, var4);
                              break;
                           default:
                              throw null;
                        }
                     case 1999466195:
                        break;
                     default:
                        throw null;
                  }
               case 1244944548:
                  break;
               default:
                  throw null;
            }

            return;
         default:
            throw null;
      }
   }

   private void _native_api_72(String var1, int var2, FunStore.Challenge var3) {
      switch ((2687 * 2688 & 1) != 0 ? 1066879747 : -1143220225) {
         case -1143220225:
            switch (!var3.migrationPending ? -925207864 : 1010367431) {
               case -925207864:
                  FunQuests.MigrationRule var4 = this.challengeMigrations.get(var3.key);

                  String var5 = switch (var4 == null ? -1996834739 : 899603385) {
                     case -1996834739 -> {
                        yield var3.key;
                        switch (1847539242) {
                           case 1847539242:
                           default:
                              throw null;
                        }
                     }
                     case 899603385 -> _jvm_bridge_152(var4);
                     default -> throw null;
                  };
                  FunQuests.Def var6 = this.challengePool.get(var5);
                  switch (var6 != null ? 1490540614 : 1336781015) {
                     case 1336781015:
                        break;
                     case 1490540614:
                        long var7 = switch (var4 == null ? -56782267 : 614422428) {
                           case -56782267 -> {
                              yield 1L;
                              switch (103359809) {
                                 case 103359809:
                                 default:
                                    throw null;
                              }
                           }
                           case 614422428 -> _jvm_bridge_153(var4);
                           default -> throw null;
                        };
                        switch (var5.equals(var3.key) ? 1818823912 : 144035876) {
                           case 1818823912:
                              switch (var3.target != _jvm_bridge_154(var6) ? -19622954 : -1277596884) {
                                 case -1277596884:
                                    return;
                                 case -19622954:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 144035876:
                              String var9 = var3.key;
                              long var10 = var3.target;
                              long var12 = var3.progress;
                              long var14 = var3.doneAt;
                              var3.migrationPending = ((-177460584 + 177460585) != 0);
                              var3.key = var5;
                              var3.target = _jvm_bridge_155(var6);

                              var3.progress = switch (var3.doneAt > 0L ? 1537971272 : -872155552) {
                                 case -872155552 -> _jvm_bridge_156(this, var3.progress, var7, var3.target);
                                 case 1537971272 -> {
                                    yield var3.target;
                                    switch (1958939351) {
                                       case 1958939351:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };
                              _jvm_bridge_157(this.fun.store, var1, var2, var9, var10, var12, var14, var3);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1010367431:
                  break;
               default:
                  throw null;
            }

            return;
         case 1066879747:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_73(Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8) {
      switch ((9993 * 9994 & 1) != 0 ? 1511592306 : 1190150706) {
         case 1190150706:
            _jvm_bridge_158(this, var1, var2, var3, var4, var5, var6, var7, var8, -1457122185 ^ -1457122185);
            return;
         case 1511592306:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_74(Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8, int var10) {
      switch ((2257 * 2258 & 1) != 0 ? -2102510140 : 470276113) {
         case -2102510140:
            throw null;
         case 470276113:
            switch (var8 > 0L ? -616649218 : -1938541503) {
               case -1938541503:
                  return;
               case -616649218:
                  switch (var1.getGameMode() != GameMode.CREATIVE ? -1722281803 : -2079814896) {
                     case -2079814896:
                        return;
                     case -1722281803:
                        switch (var1.getGameMode() != GameMode.SPECTATOR ? 1943396346 : 1598460998) {
                           case 1598460998:
                              return;
                           case 1943396346:
                              ClanPlayer var11 = _jvm_bridge_159(this.fun.plugin).getPlayer(var1);
                              switch (var11 != null ? 461428063 : 422689990) {
                                 case 422689990:
                                    return;
                                 case 461428063:
                                    switch (var11.hasClan() ? 11518193 : -544563104) {
                                       case -544563104:
                                          return;
                                       case 11518193:
                                          Clan var12 = var11.getClan();
                                          String var13 = _jvm_bridge_160(this.fun);
                                          List var14 = _jvm_bridge_161(this, var1);
                                          int var15 = -136927652 + 136927652;

                                          while (true) {
                                             switch (var15 < var14.size() ? 861537042 : 1263848132) {
                                                case 861537042:
                                                   FunStore.Quest var20 = (FunStore.Quest)var14.get(var15);
                                                   FunQuests.Def var21 = _jvm_bridge_162(this, var20.key);
                                                   switch (!var20.done ? -1152570278 : 1004371010) {
                                                      case -1152570278:
                                                         label174:
                                                         switch (!var20.migrationPending ? 834521466 : -383693156) {
                                                            case -383693156:
                                                               break;
                                                            case 834521466:
                                                               switch (var21 != null ? -637347639 : 116958452) {
                                                                  case -637347639:
                                                                     switch (var10 >= _jvm_bridge_163(var21) ? 737427125 : -674142564) {
                                                                        case -674142564:
                                                                           break label174;
                                                                        case 737427125:
                                                                           switch (!_jvm_bridge_164(var21)
                                                                                 .equals(
                                                                                    new String(
                                                                                       new char[]{
                                                                                          (char)(29040 ^ 28980),
                                                                                          (char)(31210 ^ 31151),
                                                                                          (char)(20942 ^ 20866),
                                                                                          (char)('뛑' ^ '뚘'),
                                                                                          (char)(6392 ^ 6318),
                                                                                          (char)(7912 ^ 7853),
                                                                                          (char)(27760 ^ 27682)
                                                                                       }
                                                                                    )
                                                                                 )
                                                                              ? -1355916018
                                                                              : -1874480460) {
                                                                              case -1874480460:
                                                                                 break label174;
                                                                              case -1355916018:
                                                                                 switch (_jvm_bridge_165(this, var21, var2, var3, var4, var5, var6, var7)
                                                                                    ? 1671731055
                                                                                    : 967683792) {
                                                                                    case 967683792:
                                                                                       break label174;
                                                                                    case 1671731055:
                                                                                       _jvm_bridge_166(this, var1, var12, var15, var20, var21, var8, var13);
                                                                                       break label174;
                                                                                    default:
                                                                                       throw null;
                                                                                 }
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case 116958452:
                                                                     break label174;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1004371010:
                                                         var15++;
                                                         switch (-574292032) {
                                                            case -574292032:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 1263848132:
                                                   FunStore.Challenge[] var19 = _jvm_bridge_167(this, var12);
                                                   switch (var19 != null ? -1398373525 : -1223616668) {
                                                      case -1398373525:
                                                         int var16 = -85180522 + 85180522;

                                                         while (true) {
                                                            switch (var16
                                                                  < this.fun
                                                                     .cfg
                                                                     .getInt(
                                                                        new String(
                                                                           new char[]{
                                                                              (char)(12979 ^ 13008),
                                                                              (char)('\ue7b5' ^ '\ue7dd'),
                                                                              (char)(16349 ^ 16316),
                                                                              (char)('롏' ^ '렣'),
                                                                              (char)(29049 ^ 28949),
                                                                              (char)('ꏯ' ^ 'ꎊ'),
                                                                              (char)(8361 ^ 8391),
                                                                              (char)('譔' ^ '謳'),
                                                                              (char)(12467 ^ 12502),
                                                                              (char)('셈' ^ '섻'),
                                                                              (char)(17563 ^ 17589),
                                                                              (char)('\ueed0' ^ '\ueeb3'),
                                                                              (char)(31536 ^ 31583),
                                                                              (char)('顱' ^ '頄'),
                                                                              (char)('\ue811' ^ '\ue87f'),
                                                                              (char)(11414 ^ 11490)
                                                                           }
                                                                        )
                                                                     )
                                                               ? -2100557568
                                                               : -1997177221) {
                                                               case -2100557568:
                                                                  FunStore.Challenge var17 = var19[var16];
                                                                  switch (var17 != null ? -2120666115 : 42830168) {
                                                                     case -2120666115:
                                                                        switch (var17.doneAt <= 0L ? -1052236355 : 276420727) {
                                                                           case -1052236355:
                                                                              switch (!var17.migrationPending ? 47395243 : 473058598) {
                                                                                 case 47395243:
                                                                                    FunQuests.Def var18 = _jvm_bridge_168(this, var17.key);
                                                                                    switch (var18 != null ? -333605088 : 524163565) {
                                                                                       case -333605088:
                                                                                          label135:
                                                                                          switch (var10 >= _jvm_bridge_169(var18) ? 2053358015 : 400047571) {
                                                                                             case 400047571:
                                                                                                break;
                                                                                             case 2053358015:
                                                                                                switch (!_jvm_bridge_170(var18)
                                                                                                      .equals(_str_1459e7(27, -627091345))
                                                                                                   ? 1104247150
                                                                                                   : -1668457303) {
                                                                                                   case -1668457303:
                                                                                                      break label135;
                                                                                                   case 1104247150:
                                                                                                      switch (_jvm_bridge_171(
                                                                                                            this, var18, var2, var3, var4, var5, var6, var7
                                                                                                         )
                                                                                                         ? 1163851936
                                                                                                         : -2131745551) {
                                                                                                         case -2131745551:
                                                                                                            break label135;
                                                                                                         case 1163851936:
                                                                                                            _jvm_bridge_172(
                                                                                                               this, var1, var12, var16, var17, var18, var8
                                                                                                            );
                                                                                                            break label135;
                                                                                                         default:
                                                                                                            throw null;
                                                                                                      }
                                                                                                   default:
                                                                                                      throw null;
                                                                                                }
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       case 524163565:
                                                                                          break;
                                                                                       default:
                                                                                          throw null;
                                                                                    }
                                                                                 case 473058598:
                                                                                    break;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           case 276420727:
                                                                              break;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 42830168:
                                                                        var16++;
                                                                        switch (-610506152) {
                                                                           case -610506152:
                                                                              continue;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case -1997177221:
                                                                  return;
                                                               default:
                                                                  throw null;
                                                            }
                                                         }
                                                      case -1223616668:
                                                         return;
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

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private long _native_api_75(Player var1, Clan var2, int var3, FunStore.Quest var4, FunQuests.Def var5, long var6, String var8) {
      switch ((3819 * 3820 & 1) != 0 ? 1947649093 : 1947320882) {
         case 1947320882:
            long var9;
            var9 = Math.min(var6, var4.target - var4.progress);
            var4.progress += var9;
            label112:
            switch (var4.progress >= var4.target ? -144881687 : -681205307) {
               case -681205307:
                  break;
               case -144881687:
                  Object var10000_1 = var0_2.fun;
                  int var10002_1 = switch (var1.isPermissionSet(_str_1459e7(33, 274819667)) ? -2031095020 : 1279863465) {
                     case -2031095020 -> {
                        switch (var1.hasPermission(_str_1459e7(33, 274819667)) ? -1524278308 : -1844289998) {
                           case -1844289998:
                              break;
                           case -1524278308:
                              yield -261921097 + 261921397;
                              switch (498549891) {
                                 case 498549891:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case 1279863465 -> {
                        switch (var1.isPermissionSet(_str_1459e7(34, 1981398924)) ? -1511668413 : -1319429552) {
                           case -1511668413:
                              switch (var1.hasPermission(_str_1459e7(34, 1981398924)) ? 1284128050 : -1108845858) {
                                 case -1108845858:
                                    break;
                                 case 1284128050:
                                    yield (46534913 ^ -46534663) + ((46534913 & -46534663) << 1);
                                    switch (-1907550627) {
                                       case -1907550627:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -1319429552:
                              switch (var1.isPermissionSet(_str_1459e7(35, -724361010)) ? 876074165 : 1461362836) {
                                 case 876074165:
                                    switch (var1.hasPermission(_str_1459e7(35, -724361010)) ? -471533326 : -287657440) {
                                       case -471533326:
                                          yield (115369187 ^ -115368962) + ((115369187 & -115368962) << 1);
                                          switch (-1794347425) {
                                             case -1794347425:
                                             default:
                                                throw null;
                                          }
                                       case -287657440:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 1461362836:
                                    yield this.fun.cfg.getInt(_str_1459e7(36, 1250634889));
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };

                  int var11 = _jvm_bridge_173((Fun)var10000, var2, var10002);
                  var4.done = ((-104020643 + 104020644) != 0);
                  Fun var14 = this.fun;
                  String var17 = _str_1459e7(37, -1421607699);
                  Object[] var10003 = new Object[(184146783 ^ -184146777) + ((184146783 & -184146777) << 1)];
                  var10003[(70213244 ^ -70213244) + ((70213244 & -70213244) << 1)] = _str_1459e7(38, 159137480);
                  var10003[-18489528 + 18489529] = var1.getName();
                  var10003[-111831347 + 111831349] = _str_1459e7(12, 534662091);
                  var10003[(246075076 ^ -246075073) + ((246075076 & -246075073) << 1)] = _jvm_bridge_174(var5);
                  var10003[-1293772073 ^ -1293772077] = _str_1459e7(39, 1865706805);
                  var10003[-101597749 + 101597754] = var11;
                  _jvm_bridge_175(var14, var1, var17, var10003);
                  ClanSetting var12 = _jvm_bridge_176(this.fun, Math.addExact(var2.getExp(), var11));
                  ClanSetting var13 = _jvm_bridge_177(this.fun, var12);
                  switch (var13 != null ? -44626649 : 116026218) {
                     case -44626649:
                        var14 = this.fun;
                        var17 = _str_1459e7(40, -840081143);
                        var10003 = new Object[-174650783 + 174650787];
                        var10003[1232887575 ^ 1232887575] = _str_1459e7(41, 598105427);
                        var10003[-199831161 + 199831162] = _jvm_bridge_178(var13);
                        var10003[(208790614 ^ -208790612) + ((208790614 & -208790612) << 1)] = _str_1459e7(42, -2141292222);
                        var10003[-79770897 + 79770900] = Math.max(1723781001 ^ 1723781001, _jvm_bridge_179(var13) - Math.addExact(var2.getExp(), var11));
                        _jvm_bridge_180(var14, var1, var17, var10003);
                     case 116026218:
                        _jvm_bridge_181(this.fun, var1, _str_1459e7(43, -434692642), new Object[(32566460 ^ -32566460) + ((32566460 & -32566460) << 1)]);
                        var2.addExp(var11);
                        _jvm_bridge_183(this, var1, _jvm_bridge_182(var5));
                        FunStore var16 = this.fun.store;
                        String var10001 = var2.getOwner();
                        Fun var19 = this.fun;
                        String var21 = this.fun.cfg.getString(_str_1459e7(44, 1154504228));
                        Object[] var10004 = new Object[(23930375 ^ -23930371) + ((23930375 & -23930371) << 1)];
                        var10004[-248956553 + 248956553] = _str_1459e7(38, 159137480);
                        var10004[(74972920 ^ -74972919) + ((74972920 & -74972919) << 1)] = var1.getName();
                        var10004[-22092774 + 22092776] = _str_1459e7(12, 534662091);
                        var10004[-153661749 + 153661752] = _jvm_bridge_184(var5);
                        _jvm_bridge_186(var16, var10001, _jvm_bridge_185(var19, var21, var10004));
                        break label112;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            _jvm_bridge_187(this.fun.store, var1.getName(), var8, var3, var4);
            return var9;
         case 1947649093:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_76(Player var1, Clan var2, int var3, FunStore.Challenge var4, FunQuests.Def var5, long var6) {
      switch ((8446 * 8447 & 1) != 0 ? 342608829 : -1308632649) {
         case -1308632649:
            long var8;
            var8 = Math.min(var6, var4.target - var4.progress);
            var4.progress += var8;
            var4.contrib.merge(var1.getName(), var8, _jvm_bridge_188());
            label105:
            switch (var4.progress >= var4.target ? -859239329 : -1721034308) {
               case -1721034308:
                  break;
               case -859239329:
                  int var10 = _jvm_bridge_189(this.fun, var2, this.fun.cfg.getInt(_str_1459e7(45, -1165486093)));
                  var4.doneAt = System.currentTimeMillis();
                  var4.completedBy = var1.getName();
                  Iterator var11 = var2.getOnlineMembers().iterator();

                  while (true) {
                     switch (var11.hasNext() ? -1728691138 : 183356985) {
                        case -1728691138:
                           Player var12 = (Player)var11.next();
                           Fun var22 = this.fun;
                           String var25 = _str_1459e7(46, 414257902);
                           Object[] var27 = new Object[-47658221 + 47658227];
                           var27[-8483659 + 8483659] = _str_1459e7(38, 159137480);
                           var27[-982223706 ^ -982223705] = var1.getName();
                           var27[1914059061 ^ 1914059063] = _str_1459e7(12, 534662091);
                           var27[(58439937 ^ -58439934) + ((58439937 & -58439934) << 1)] = _jvm_bridge_190(var5);
                           var27[(148538113 ^ -148538109) + ((148538113 & -148538109) << 1)] = _str_1459e7(39, 1865706805);
                           var27[(90848237 ^ -90848232) + ((90848237 & -90848232) << 1)] = var10;
                           _jvm_bridge_191(var22, var12, var25, var27);
                           switch (-1448705836) {
                              case -1448705836:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 183356985:
                           var2.addExp(var10);
                           _jvm_bridge_193(this, var1, _jvm_bridge_192(var5));
                           FunStore var10000 = this.fun.store;
                           String var10001 = var2.getOwner();
                           Fun var10002 = this.fun;
                           String var10003 = this.fun.cfg.getString(_str_1459e7(47, 2036974237));
                           Object[] var10004 = new Object[1254269691 ^ 1254269689];
                           var10004[-120477663 + 120477663] = _str_1459e7(12, 534662091);
                           var10004[-149862161 + 149862162] = _jvm_bridge_194(var5);
                           _jvm_bridge_196(var10000, var10001, _jvm_bridge_195(var10002, var10003, var10004));
                           long var20 = this.fun.cfg.getLong(_str_1459e7(48, -551422116));
                           long var13 = var4.contrib.values().stream().mapToLong(_jvm_bridge_197()).sum();
                           switch (var13 > 0L ? 1233872687 : -866301653) {
                              case -866301653:
                                 break label105;
                              case 1233872687:
                                 switch (var20 > 0L ? -1017977107 : -1005455351) {
                                    case -1017977107:
                                       Iterator var15 = var4.contrib.entrySet().iterator();

                                       while (true) {
                                          switch (var15.hasNext() ? 1612512429 : 1767441442) {
                                             case 1612512429:
                                                Entry var16 = (Entry)var15.next();
                                                long var17 = Math.round((double)var20 * (double)((Long)var16.getValue()).longValue() / (double)var13);
                                                switch (var17 > 0L ? 1508160384 : 817856186) {
                                                   case 1508160384:
                                                      OfflinePlayer var19 = Bukkit.getOfflinePlayer((String)var16.getKey());
                                                      switch (_jvm_bridge_198(var19.getUniqueId(), var17, _str_1459e7(49, 1037721373))
                                                         ? -138731315
                                                         : 1423139535) {
                                                         case -138731315:
                                                            switch (var19.getPlayer() != null ? -1521906143 : -35142851) {
                                                               case -1521906143:
                                                                  Fun var21 = this.fun;
                                                                  Player var23 = var19.getPlayer();
                                                                  String var24 = _str_1459e7(50, -1819078839);
                                                                  Object[] var26 = new Object[1096879933 ^ 1096879935];
                                                                  var26[(227528115 ^ -227528115) + ((227528115 & -227528115) << 1)] = _str_1459e7(
                                                                     51, -263494185
                                                                  );
                                                                  var26[-259127 + 259128] = var17;
                                                                  _jvm_bridge_199(var21, var23, var24, var26);
                                                               case -35142851:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1423139535:
                                                            break;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 817856186:
                                                      switch (-2083801234) {
                                                         case -2083801234:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      throw null;
                                                }
                                             case 1767441442:
                                                break label105;
                                             default:
                                                throw null;
                                          }
                                       }
                                    case -1005455351:
                                       break label105;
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
               default:
                  throw null;
            }

            _jvm_bridge_200(this.fun.store, var2.getOwner(), var3, var4, var1.getName());
            return var8;
         case 342608829:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_77(Player var1, List<ItemStack> var2) {
      Iterator var3 = switch ((8239 * 8240 & 1) != 0 ? 787271485 : -1819162947) {
         case -1819162947 -> var2.iterator();
         case 787271485 -> throw null;
         default -> throw null;
      };

      label44:
      while (true) {
         switch (var3.hasNext() ? 381707690 : -1261838263) {
            case -1261838263:
               return;
            case 381707690:
               ItemStack var4 = (ItemStack)var3.next();
               PlayerInventory var10000 = var1.getInventory();
               ItemStack[] var10001 = new ItemStack[(84655622 ^ -84655621) + ((84655622 & -84655621) << 1)];
               var10001[(51333212 ^ -51333212) + ((51333212 & -51333212) << 1)] = var4.clone();
               Iterator var5 = var10000.addItem(var10001).values().iterator();

               while (true) {
                  switch (var5.hasNext() ? -1634464623 : -486237971) {
                     case -1634464623:
                        ItemStack var6 = (ItemStack)var5.next();
                        var1.getWorld().dropItemNaturally(var1.getLocation(), var6);
                        switch (-400294809) {
                           case -400294809:
                              continue;
                           default:
                              throw null;
                        }
                     case -486237971:
                        switch (875146226) {
                           case 875146226:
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
   }

   private void _native_api_78(Player var1, Clan var2, int var3, InventoryClickEvent var4) {
      switch ((2634 * 2635 & 1) != 0 ? 926414137 : 1353913577) {
         case 926414137:
            throw null;
         case 1353913577:
            List var5 = _jvm_bridge_201(this, var1);
            FunStore.Quest var6 = (FunStore.Quest)var5.get(var3);
            FunQuests.Def var7 = _jvm_bridge_202(this, var6.key);
            switch (!var6.done ? -88500975 : -587205366) {
               case -88500975:
                  switch (!var6.migrationPending ? 1667711020 : -696550240) {
                     case -696550240:
                        break;
                     case 1667711020:
                        switch (var7 != null ? -302584682 : 855975255) {
                           case -302584682:
                              switch (_jvm_bridge_203(var7)
                                    .equals(
                                       new String(
                                          new char[]{
                                             (char)('찙' ^ '챝'),
                                             (char)(19845 ^ 19904),
                                             (char)('뮌' ^ '므'),
                                             (char)('쭩' ^ '쬠'),
                                             (char)(11297 ^ 11383),
                                             (char)(10929 ^ 10996),
                                             (char)('툐' ^ '퉂')
                                          }
                                       )
                                    )
                                 ? -571408527
                                 : 24204110) {
                                 case -571408527:
                                    switch (var6.progress >= var6.target ? 872687798 : 1292129852) {
                                       case 872687798:
                                          switch (_jvm_bridge_204(this, var1, var7, var4) ? -1705526839 : 59189055) {
                                             case -1705526839:
                                                _jvm_bridge_206(this, var1, var2, var3, var6, var7, 0L, _jvm_bridge_205(this.fun));
                                                switch (1642014405) {
                                                   case 1642014405:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case 59189055:
                                                _jvm_bridge_207(
                                                   this.fun,
                                                   var1,
                                                   new String(
                                                      new char[]{
                                                         (char)(14060 ^ 13961),
                                                         (char)(22288 ^ 22370),
                                                         (char)(26631 ^ 26741),
                                                         (char)('\udbeb' ^ '\udb8a'),
                                                         (char)(16654 ^ 16736),
                                                         (char)(20250 ^ 20350),
                                                         (char)(5994 ^ 5913),
                                                         (char)(23258 ^ 23287),
                                                         (char)(31136 ^ 31182),
                                                         (char)('麷' ^ '默'),
                                                         (char)(12515 ^ 12494),
                                                         (char)('趓' ^ '跺'),
                                                         (char)('黇' ^ '麳'),
                                                         (char)(25118 ^ 25211),
                                                         (char)('鞌' ^ '韡'),
                                                         (char)('ꂲ' ^ 'ꃁ')
                                                      }
                                                   ),
                                                   new Object[-138441228 + 138441228]
                                                );
                                                switch (1949584403) {
                                                   case 1949584403:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 1292129852:
                                          long var8 = _jvm_bridge_208(this, var1, var7, var6.target - var6.progress, var4);
                                          switch (var8 <= 0L ? -614604056 : -1214845075) {
                                             case -1214845075:
                                                _jvm_bridge_211(this, var1, var2, var3, var6, var7, var8, _jvm_bridge_210(this.fun));
                                                Fun var10000 = this.fun;
                                                String var10002 = _str_1459e7(53, -1271150855);
                                                Object[] var10003 = new Object[-431351991 ^ -431351989];
                                                var10003[-199201597 + 199201597] = _str_1459e7(54, 720646910);
                                                var10003[455432700 ^ 455432701] = var8;
                                                _jvm_bridge_212(var10000, var1, var10002, var10003);
                                                return;
                                             case -614604056:
                                                _jvm_bridge_209(this.fun, var1, _str_1459e7(52, 1443071336), new Object[-187572435 + 187572435]);
                                                switch (-2095326266) {
                                                   case -2095326266:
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
                                 case 24204110:
                                    return;
                                 default:
                                    throw null;
                              }
                           case 855975255:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -587205366:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_79(Player var1, Clan var2, int var3, InventoryClickEvent var4) {
      switch ((2091 * 2092 & 1) != 0 ? 1793332515 : 1255760858) {
         case 1255760858:
            FunStore.Challenge[] var5 = _jvm_bridge_213(this, var2);
            FunStore.Challenge var6 = var5[var3];
            FunQuests.Def var7 = _jvm_bridge_214(this, var6.key);
            switch (var6.doneAt <= 0L ? 1013925083 : -1545842984) {
               case 1013925083:
                  switch (!var6.migrationPending ? -651418559 : 631251195) {
                     case -651418559:
                        switch (var7 != null ? 1426765208 : -1668731565) {
                           case -1668731565:
                              break;
                           case 1426765208:
                              switch (_jvm_bridge_215(var7)
                                    .equals(
                                       new String(
                                          new char[]{
                                             (char)(28332 ^ 28392),
                                             (char)('쫶' ^ '쪳'),
                                             (char)('퐘' ^ '푔'),
                                             (char)(10185 ^ 10112),
                                             (char)(29789 ^ 29707),
                                             (char)('뿂' ^ '뾇'),
                                             (char)(17331 ^ 17377)
                                          }
                                       )
                                    )
                                 ? -1099287385
                                 : 439028520) {
                                 case -1099287385:
                                    switch (var6.progress >= var6.target ? 168545631 : -116901314) {
                                       case -116901314:
                                          long var8 = _jvm_bridge_219(this, var1, var7, var6.target - var6.progress, var4);
                                          switch (var8 <= 0L ? 1988208697 : -1154611808) {
                                             case -1154611808:
                                                _jvm_bridge_221(this, var1, var2, var3, var6, var7, var8);
                                                Fun var10000 = this.fun;
                                                String var10002 = _str_1459e7(53, -1271150855);
                                                Object[] var10003 = new Object[(54078915 ^ -54078913) + ((54078915 & -54078913) << 1)];
                                                var10003[-154512204 ^ -154512204] = _str_1459e7(54, 720646910);
                                                var10003[1003113310 ^ 1003113311] = var8;
                                                _jvm_bridge_222(var10000, var1, var10002, var10003);
                                                return;
                                             case 1988208697:
                                                _jvm_bridge_220(this.fun, var1, _str_1459e7(52, 1443071336), new Object[1845187972 ^ 1845187972]);
                                                switch (-112396059) {
                                                   case -112396059:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 168545631:
                                          switch (_jvm_bridge_216(this, var1, var7, var4) ? -1829808771 : -1038614167) {
                                             case -1829808771:
                                                _jvm_bridge_217(this, var1, var2, var3, var6, var7, 0L);
                                                switch (1181304525) {
                                                   case 1181304525:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case -1038614167:
                                                _jvm_bridge_218(
                                                   this.fun,
                                                   var1,
                                                   new String(
                                                      new char[]{
                                                         (char)(31283 ^ 31318),
                                                         (char)(31313 ^ 31267),
                                                         (char)('긅' ^ '깷'),
                                                         (char)(15003 ^ 15098),
                                                         (char)(7491 ^ 7469),
                                                         (char)(11531 ^ 11631),
                                                         (char)('빳' ^ '븀'),
                                                         (char)('蝞' ^ '蝳'),
                                                         (char)(20446 ^ 20400),
                                                         (char)(26552 ^ 26583),
                                                         (char)('\uebcf' ^ '\uebe2'),
                                                         (char)('ꆟ' ^ 'ꇶ'),
                                                         (char)('\ue992' ^ '\ue9e6'),
                                                         (char)('贑' ^ '赴'),
                                                         (char)('\ue790' ^ '\ue7fd'),
                                                         (char)(4422 ^ 4405)
                                                      }
                                                   ),
                                                   new Object[(126319533 ^ -126319533) + ((126319533 & -126319533) << 1)]
                                                );
                                                switch (-143622093) {
                                                   case -143622093:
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
                                 case 439028520:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 631251195:
                        break;
                     default:
                        throw null;
                  }
               case -1545842984:
                  return;
               default:
                  throw null;
            }
         case 1793332515:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_80(ItemStack var1) {
      switch ((3466 * 3467 & 1) != 0 ? -1332789384 : -325893952) {
         case -1332789384:
            throw null;
         case -325893952:
            switch (var1 != null ? 737082422 : -1292410364) {
               case -1292410364:
                  return ((-199612475 + 199612475) != 0);
               case 737082422:
                  switch (var1.hasItemMeta() ? 579191580 : 78251924) {
                     case 579191580:
                        label53:
                        switch (!var1.getItemMeta().hasDisplayName() ? -547551147 : 205353964) {
                           case -547551147:
                              switch (!var1.getItemMeta().hasEnchants() ? -1859737262 : 444787528) {
                                 case -1859737262:
                                    break label53;
                                 case 444787528:
                                    return ((-199612475 + 199612475) != 0);
                                 default:
                                    throw null;
                              }
                           case 205353964:
                              return ((-199612475 + 199612475) != 0);
                           default:
                              throw null;
                        }
                     case 78251924:
                        int var10000 = -256848357 + 256848358;
                        switch (-110989013) {
                           case -110989013:
                              return (boolean)var10000;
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

   private boolean _native_api_81(Player var1, FunQuests.Def var2, InventoryClickEvent var3) {
      switch ((6737 * 6738 & 1) != 0 ? 1998789185 : 1536559897) {
         case 1536559897:
            ItemStack var4 = var3.getCursor();
            switch (var4 != null ? 181854353 : 197350581) {
               case 181854353:
                  switch (!var4.getType().isAir() ? -45841037 : 877580677) {
                     case -45841037:
                        return ((switch (_jvm_bridge_223(var2).contains(var4.getType()) ? -511575086 : -45680882) {
                           case -511575086 -> {
                              switch (_jvm_bridge_224(this, var4) ? 182797876 : -1198597236) {
                                 case -1198597236:
                                    break;
                                 case 182797876:
                                    yield -208397544 + 208397545;
                                    switch (2080307735) {
                                       case 2080307735:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                           case -45680882 -> -250286890 + 250286890;
                           default -> throw null;
                        }) != 0);
                     case 877580677:
                        break;
                     default:
                        throw null;
                  }
               case 197350581:
                  ItemStack[] var5 = var1.getInventory().getStorageContents();
                  int var6 = var5.length;
                  int var7 = 136359262 ^ 136359262;

                  while (true) {
                     switch (var7 < var6 ? 1962482163 : -848125936) {
                        case -848125936:
                           return ((861172808 ^ 861172808) != 0);
                        case 1962482163:
                           ItemStack var8 = var5[var7];
                           switch (var8 != null ? -2120648455 : -1362156886) {
                              case -2120648455:
                                 switch (_jvm_bridge_225(var2).contains(var8.getType()) ? -1248192747 : -1219658659) {
                                    case -1248192747:
                                       switch (_jvm_bridge_226(this, var8) ? -1591254039 : -1352580742) {
                                          case -1591254039:
                                             return ((-78009183 + 78009184) != 0);
                                          case -1352580742:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -1219658659:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -1362156886:
                                 var7++;
                                 switch (-1249359493) {
                                    case -1249359493:
                                       continue;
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
               default:
                  throw null;
            }
         case 1998789185:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_82(Player var1, FunQuests.Def var2, long var3, InventoryClickEvent var5) {
      switch ((815 * 816 & 1) != 0 ? -77452739 : -712613308) {
         case -712613308:
            long var6 = 0L;
            ItemStack var8 = var5.getCursor();
            switch (var8 != null ? 1783737596 : -636726591) {
               case 1783737596:
                  switch (var8.getType() == Material.AIR ? -1221479429 : 726408376) {
                     case -1221479429:
                        break;
                     case 726408376:
                        switch (_jvm_bridge_229(var2).contains(var8.getType()) ? -1517137319 : 1387571828) {
                           case -1517137319:
                              switch (_jvm_bridge_230(this, var8) ? -1219141398 : 846250207) {
                                 case -1219141398:
                                    int var9 = (int)Math.min((long)var8.getAmount(), var3);
                                    var8.setAmount(var8.getAmount() - var9);

                                    var5.getView().setCursor(switch (var8.getAmount() <= 0 ? 1586167558 : 1436206541) {
                                       case 1436206541 -> var8;
                                       case 1586167558 -> {
                                          yield null;
                                          switch (890018557) {
                                             case 890018557:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    });
                                    return (long)var9;
                                 case 846250207:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1387571828:
                              return 0L;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -636726591:
                  ItemStack[] var13 = var1.getInventory().getStorageContents();
                  int var10 = -5411360 + 5411360;

                  while (true) {
                     switch (var10 < var13.length ? -352412803 : -1620650886) {
                        case -352412803:
                           switch (var6 < var3 ? 146352378 : -1358996360) {
                              case -1358996360:
                                 break;
                              case 146352378:
                                 ItemStack var11 = var13[var10];
                                 switch (var11 != null ? 1020097691 : -2005610113) {
                                    case 1020097691:
                                       label102:
                                       switch (_jvm_bridge_227(var2).contains(var11.getType()) ? -1495876887 : -1605764474) {
                                          case -1605764474:
                                             break;
                                          case -1495876887:
                                             switch (_jvm_bridge_228(this, var11) ? 1147006153 : -103352133) {
                                                case -103352133:
                                                   break label102;
                                                case 1147006153:
                                                   int var12 = (int)Math.min((long)var11.getAmount(), var3 - var6);
                                                   var6 += (long)var12;
                                                   switch (var12 >= var11.getAmount() ? 1379743055 : -1558008907) {
                                                      case -1558008907:
                                                         var11.setAmount(var11.getAmount() - var12);
                                                         break label102;
                                                      case 1379743055:
                                                         var13[var10] = null;
                                                         switch (23897761) {
                                                            case 23897761:
                                                               break label102;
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
                                    case -2005610113:
                                       var10++;
                                       switch (-1588869577) {
                                          case -1588869577:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -1620650886:
                           var1.getInventory().setStorageContents(var13);
                           return var6;
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case -77452739:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_83(EntityDeathEvent var1, Player var2) {
      switch ((4318 * 4319 & 1) != 0 ? -811445644 : 756301853) {
         case -811445644:
            throw null;
         case 756301853:
            EntityDamageEvent var4 = var1.getEntity().getLastDamageCause();
            switch (var4 instanceof EntityDamageByEntityEvent ? 551621334 : -1466688062) {
               case -1466688062:
                  return var2.getInventory().getItemInMainHand().getType().name();
               case 551621334:
                  EntityDamageByEntityEvent var3 = (EntityDamageByEntityEvent)var4;
                  switch (var3.getDamager() instanceof Projectile ? -801385186 : -1194088064) {
                     case -801385186:
                        Iterator var6 = var3.getDamager()
                           .getMetadata(
                              new String(
                                 new char[]{
                                    (char)(4542 ^ 4568),
                                    (char)('방' ^ '뱊'),
                                    (char)('츔' ^ '칋'),
                                    (char)('짨' ^ '즛'),
                                    (char)(9484 ^ 9572),
                                    (char)('쬛' ^ '쭴'),
                                    (char)(16075 ^ 16036),
                                    (char)('픳' ^ '핇'),
                                    (char)('텉' ^ '턖'),
                                    (char)(18606 ^ 18649),
                                    (char)(9672 ^ 9645),
                                    (char)(15018 ^ 15051),
                                    (char)(21037 ^ 21085),
                                    (char)('ꎘ' ^ 'ꏷ'),
                                    (char)('釣' ^ '醍')
                                 }
                              )
                           )
                           .iterator();

                        label74:
                        while (true) {
                           switch (var6.hasNext() ? 2002725193 : -130502516) {
                              case -130502516:
                                 break label74;
                              case 2002725193:
                                 MetadataValue var5 = (MetadataValue)var6.next();
                                 switch (var5.getOwningPlugin() == this.fun.plugin ? -586100910 : 1419223860) {
                                    case -586100910:
                                       return var5.asString();
                                    case 1419223860:
                                       switch (538219699) {
                                          case 538219699:
                                             continue;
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
                     case -1194088064:
                        switch (var3.getDamager() instanceof Trident ? -1375040895 : -417194940) {
                           case -1375040895:
                              return new String(
                                 new char[]{
                                    (char)(9660 ^ 9704),
                                    (char)('\ue3d5' ^ '\ue387'),
                                    (char)('铙' ^ '钐'),
                                    (char)('\ue912' ^ '\ue956'),
                                    (char)('럎' ^ '랋'),
                                    (char)('푂' ^ '퐌'),
                                    (char)('쇠' ^ '솴')
                                 }
                              );
                           case -417194940:
                              switch (var3.getDamager() instanceof AbstractArrow ? 1679584521 : 496518351) {
                                 case 496518351:
                                    return var2.getInventory().getItemInMainHand().getType().name();
                                 case 1679584521:
                                    return new String(new char[]{(char)('넶' ^ '녴'), (char)(14952 ^ 14887), (char)(23597 ^ 23674)});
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

   private void _native_api_84(EntityShootBowEvent var1) {
      switch ((8850 * 8851 & 1) != 0 ? -676384799 : 886731406) {
         case -676384799:
            throw null;
         case 886731406:
            switch (var1.getEntity() instanceof Player ? -1194126789 : 1146902344) {
               case -1194126789:
                  switch (var1.getBow() != null ? 1022352077 : -324196158) {
                     case -324196158:
                        break;
                     case 1022352077:
                        var1.getProjectile()
                           .setMetadata(
                              new String(
                                 new char[]{
                                    (char)('\udf75' ^ '\udf13'),
                                    (char)(17123 ^ 17024),
                                    (char)('\ud9da' ^ '\ud985'),
                                    (char)('뻼' ^ '뺏'),
                                    (char)('훊' ^ '횢'),
                                    (char)('\ue745' ^ '\ue72a'),
                                    (char)(14858 ^ 14949),
                                    (char)('욼' ^ '웈'),
                                    (char)('걵' ^ '갪'),
                                    (char)('蘓' ^ '虤'),
                                    (char)('鳠' ^ '鲅'),
                                    (char)('跽' ^ '趜'),
                                    (char)(8181 ^ 8069),
                                    (char)('\udf14' ^ '\udf7b'),
                                    (char)(16678 ^ 16712)
                                 }
                              ),
                              new FixedMetadataValue(this.fun.plugin, var1.getBow().getType().name())
                           );
                        break;
                     default:
                        throw null;
                  }
               case 1146902344:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_85(EntityDamageByEntityEvent var1) {
      switch ((7903 * 7904 & 1) != 0 ? -1413045848 : 851618271) {
         case -1413045848:
            throw null;
         case 851618271:
            Entity var3 = var1.getEntity();
            switch (var3 instanceof LivingEntity ? 1674005821 : -517740354) {
               case 1674005821:
                  LivingEntity var2 = (LivingEntity)var3;
                  switch (!(var2 instanceof Player) ? -1751576443 : -1048141092) {
                     case -1751576443:
                        var3 = var1.getDamager();
                        switch (var3 instanceof Projectile ? -406481695 : 885734002) {
                           case -406481695:
                              ProjectileSource var4 = ((Projectile)var3).getShooter();
                              switch (var4 instanceof Entity ? -1745400279 : 511017298) {
                                 case -1745400279:
                                    var3 = (Entity)var4;
                                 case 511017298:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 885734002:
                              switch (var3 instanceof Player ? -2136742748 : -1418770034) {
                                 case -2136742748:
                                    switch (var2.getHealth() >= var2.getMaxHealth() * 0.99 ? 69442743 : -256454004) {
                                       case -256454004:
                                          return;
                                       case 69442743:
                                          switch (var1.getFinalDamage() >= var2.getHealth() ? -2021938817 : 2091264807) {
                                             case -2021938817:
                                                var2.setMetadata(
                                                   new String(
                                                      new char[]{
                                                         (char)(14658 ^ 14628),
                                                         (char)(18204 ^ 18303),
                                                         (char)(7280 ^ 7215),
                                                         (char)('셷' ^ '섘'),
                                                         (char)(25484 ^ 25570),
                                                         (char)('\uebc6' ^ '\ueba3'),
                                                         (char)(31947 ^ 31907),
                                                         (char)('쎫' ^ '쏂'),
                                                         (char)(11724 ^ 11704)
                                                      }
                                                   ),
                                                   new FixedMetadataValue(this.fun.plugin, Boolean.valueOf(((-894726047 ^ -894726048) != 0)))
                                                );
                                                return;
                                             case 2091264807:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case -1418770034:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1048141092:
                        break;
                     default:
                        throw null;
                  }
               case -517740354:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_86(EntityDeathEvent var1) {
      switch ((1563 * 1564 & 1) != 0 ? 222342627 : 92337183) {
         case 92337183:
            switch (!(var1.getEntity() instanceof Player) ? -139442093 : -2083023476) {
               case -139442093:
                  Player var2 = var1.getEntity().getKiller();
                  switch (var2 != null ? 390150392 : 1964294700) {
                     case 390150392:
                        boolean var3 = var1.getEntity()
                           .hasMetadata(
                              new String(
                                 new char[]{
                                    (char)(6394 ^ 6300),
                                    (char)('鴬' ^ '鵏'),
                                    (char)(15365 ^ 15450),
                                    (char)('ꏁ' ^ 'ꎮ'),
                                    (char)('駾' ^ '馐'),
                                    (char)('숸' ^ '쉝'),
                                    (char)(32327 ^ 32303),
                                    (char)('\uda01' ^ '\uda68'),
                                    (char)(19030 ^ 18978)
                                 }
                              )
                           );
                        ItemStack var4 = var2.getInventory().getItemInMainHand();

                        int var5 = switch (var4.getType()
                              .name()
                              .endsWith(
                                 new String(
                                    new char[]{
                                       (char)(4271 ^ 4336),
                                       (char)('銿' ^ '鋬'),
                                       (char)(28884 ^ 28803),
                                       (char)(7494 ^ 7433),
                                       (char)('춗' ^ '췅'),
                                       (char)(14193 ^ 14133)
                                    }
                                 )
                              )
                           ? -1842970676
                           : 135676324) {
                           case -1842970676 -> {
                              yield var4.getEnchantmentLevel(Enchantment.SHARPNESS);
                              switch (-1527481066) {
                                 case -1527481066:
                                 default:
                                    throw null;
                              }
                           }
                           case 135676324 -> -1646163106 ^ -1646163106;
                           default -> throw null;
                        };
                        _jvm_bridge_232(
                           this,
                           var2,
                           new String(new char[]{(char)(12975 ^ 13028), (char)('쥻' ^ '줲'), (char)(15800 ^ 15860), (char)('꼵' ^ '꽹')}),
                           null,
                           var1.getEntityType(),
                           _jvm_bridge_231(this, var1, var2),
                           var3,
                           (((202890693 ^ -202890693) + ((202890693 & -202890693) << 1)) != 0),
                           1L,
                           var5
                        );
                     case 1964294700:
                        break;
                     default:
                        throw null;
                  }
               case -2083023476:
                  return;
               default:
                  throw null;
            }
         case 222342627:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_87(PlayerDeathEvent var1) {
      switch ((7324 * 7325 & 1) != 0 ? 142167624 : 1140683179) {
         case 142167624:
            throw null;
         case 1140683179:
            Player var2 = var1.getEntity();
            Player var3 = var2.getKiller();
            switch (var3 != null ? -1442376432 : 1909030568) {
               case -1442376432:
                  switch (var3 != var2 ? 1783343304 : 778227916) {
                     case 778227916:
                        break;
                     case 1783343304:
                        switch (var2.getGameMode() != GameMode.CREATIVE ? -862725299 : -249266643) {
                           case -862725299:
                              switch (var2.getGameMode() == GameMode.SPECTATOR ? -1027366659 : -109763193) {
                                 case -1027366659:
                                    return;
                                 case -109763193:
                                    int var4 = (139808987 ^ -139808987) + ((139808987 & -139808987) << 1);
                                    ItemStack[] var5 = var2.getInventory().getContents();
                                    int var6 = var5.length;
                                    int var7 = (79819100 ^ -79819100) + ((79819100 & -79819100) << 1);

                                    while (true) {
                                       label100:
                                       switch (var7 < var6 ? -1412736359 : -1659073990) {
                                          case -1659073990:
                                             break;
                                          case -1412736359:
                                             ItemStack var8 = var5[var7];
                                             switch (var8 != null ? 1036285957 : 1258925372) {
                                                case 1036285957:
                                                   label93:
                                                   switch (var8.getType() == Material.TOTEM_OF_UNDYING ? 955403236 : -594555701) {
                                                      case -594555701:
                                                         break;
                                                      case 955403236:
                                                         switch (var8.getAmount() <= 0 ? 235363007 : -1687265222) {
                                                            case -1687265222:
                                                               var4 = -62818472 + 62818473;
                                                               switch (-1088809473) {
                                                                  case -1088809473:
                                                                     break label100;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 235363007:
                                                               switch (-928722917) {
                                                                  case -928722917:
                                                                     break label93;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 1258925372:
                                                   var7++;
                                                   switch (803998080) {
                                                      case 803998080:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }

                                       switch (var4 != 0 ? 2120290352 : 219452822) {
                                          case 2120290352:
                                             _jvm_bridge_233(
                                                this,
                                                var3,
                                                new String(
                                                   new char[]{
                                                      (char)(28776 ^ 28732),
                                                      (char)('넉' ^ '녆'),
                                                      (char)('\udcc4' ^ '\udc90'),
                                                      (char)(28571 ^ 28638),
                                                      (char)('컕' ^ '캘'),
                                                      (char)('\uec24' ^ '\uec7b'),
                                                      (char)('눍' ^ '뉆'),
                                                      (char)('蚴' ^ '蛽'),
                                                      (char)(11539 ^ 11615),
                                                      (char)('낟' ^ '냓')
                                                   }
                                                ),
                                                null,
                                                EntityType.PLAYER,
                                                null,
                                                (((39867554 ^ -39867554) + ((39867554 & -39867554) << 1)) != 0),
                                                ((-48149670 + 48149670) != 0),
                                                1L
                                             );
                                          case 219452822:
                                             return;
                                          default:
                                             throw null;
                                       }
                                    }
                                 default:
                                    throw null;
                              }
                           case -249266643:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1909030568:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_88(BlockFertilizeEvent var1) {
      switch ((5794 * 5795 & 1) != 0 ? -929517018 : -1764987073) {
         case -1764987073:
            switch (var1.getPlayer() != null ? -416720843 : -751682261) {
               case -416720843:
                  _jvm_bridge_234(
                     this,
                     var1.getPlayer(),
                     new String(
                        new char[]{
                           (char)('\ud840' ^ '\ud802'),
                           (char)('폣' ^ '펬'),
                           (char)(13994 ^ 14052),
                           (char)(13377 ^ 13316),
                           (char)('\ue087' ^ '\ue0ca'),
                           (char)(11174 ^ 11235),
                           (char)(8556 ^ 8493),
                           (char)('\uea0f' ^ '\uea43')
                        }
                     ),
                     null,
                     null,
                     null,
                     ((-303346392 ^ -303346392) != 0),
                     ((-173675105 + 173675105) != 0),
                     1L
                  );
               case -751682261:
                  return;
               default:
                  throw null;
            }
         case -929517018:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_89(BlockBreakEvent var1) {
      switch ((3543 * 3544 & 1) != 0 ? 1887457304 : 44164348) {
         case 44164348:
            _jvm_bridge_235(this, var1.getPlayer());
            ItemStack var2 = var1.getPlayer().getInventory().getItemInMainHand();

            int var3 = switch (var2 != null ? 1443138485 : 1593114904) {
               case 1443138485 -> {
                  switch (var2.containsEnchantment(Enchantment.FORTUNE) ? 938581134 : -1480834603) {
                     case -1480834603:
                        break;
                     case 938581134:
                        yield (180877144 ^ -180877143) + ((180877144 & -180877143) << 1);
                        switch (997374501) {
                           case 997374501:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 1593114904 -> (233677448 ^ -233677448) + ((233677448 & -233677448) << 1);
               default -> throw null;
            };

            String var4 = switch (var2 == null ? -196109132 : -319768263) {
               case -319768263 -> var2.getType().name();
               case -196109132 -> {
                  yield null;
                  switch (-1345475894) {
                     case -1345475894:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            _jvm_bridge_236(
               this,
               var1.getPlayer(),
               new String(new char[]{(char)('餣' ^ '饡'), (char)('ꍊ' ^ 'ꌘ'), (char)(15852 ^ 15785), (char)(10912 ^ 10977), (char)('頃' ^ '顈')}),
               var1.getBlock().getType(),
               null,
               var4,
               ((-222800860 + 222800860) != 0),
               (boolean)var3,
               1L
            );
            BlockData var6 = var1.getBlock().getBlockData();
            switch (var6 instanceof Ageable ? -1101321761 : -963985309) {
               case -1101321761:
                  Ageable var5 = (Ageable)var6;
                  switch (var5.getAge() == var5.getMaximumAge() ? -1273376118 : 1460147638) {
                     case -1273376118:
                        _jvm_bridge_237(
                           this,
                           var1.getPlayer(),
                           new String(
                              new char[]{
                                 (char)(9912 ^ 9968),
                                 (char)(20545 ^ 20480),
                                 (char)('ꔷ' ^ 'ꕥ'),
                                 (char)('谛' ^ '豍'),
                                 (char)('괷' ^ '굲'),
                                 (char)('똩' ^ '뙺'),
                                 (char)('\ude05' ^ '\ude51')
                              }
                           ),
                           var1.getBlock().getType(),
                           null,
                           var4,
                           (((60138249 ^ -60138249) + ((60138249 & -60138249) << 1)) != 0),
                           (boolean)var3,
                           1L
                        );
                     case 1460147638:
                        break;
                     default:
                        throw null;
                  }
               case -963985309:
                  return;
               default:
                  throw null;
            }
         case 1887457304:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_90(CraftItemEvent var1) {
      switch ((513 * 514 & 1) != 0 ? 1900620428 : -963326276) {
         case -963326276:
            HumanEntity var3 = var1.getWhoClicked();
            switch (var3 instanceof Player ? 642053943 : -61769321) {
               case -61769321:
                  return;
               case 642053943:
                  Player var2 = (Player)var3;
                  switch (var1.getRecipe() != null ? -137838854 : 971214742) {
                     case -137838854:
                        _jvm_bridge_238(this, var2);
                        ItemStack var11 = var1.getRecipe().getResult();
                        long var4 = (long)var11.getAmount();
                        switch (var1.isShiftClick() ? -409182360 : -273621083) {
                           case -409182360:
                              int var6 = 1492644173 ^ 654839474;
                              ItemStack[] var7 = var1.getInventory().getMatrix();
                              int var8 = var7.length;
                              int var9 = (120127951 ^ -120127951) + ((120127951 & -120127951) << 1);

                              label82:
                              while (true) {
                                 switch (var9 < var8 ? 136233057 : -1053227435) {
                                    case -1053227435:
                                       switch (var6 != (1031984423 ^ 1115499224) ? -1309623470 : -1225087235) {
                                          case -1309623470:
                                             var4 = (long)var6 * (long)var11.getAmount();
                                          case -1225087235:
                                             break label82;
                                          default:
                                             throw null;
                                       }
                                    case 136233057:
                                       ItemStack var10 = var7[var9];
                                       switch (var10 != null ? 448937174 : -293208175) {
                                          case 448937174:
                                             var6 = switch (var10.getType() != Material.AIR ? -449803748 : -724229194) {
                                                case -724229194 -> {
                                                }
                                                case -449803748 -> Math.min(var6, var10.getAmount());
                                                default -> throw null;
                                             };
                                          case -293208175:
                                             var9++;
                                             switch (-924263501) {
                                                case -924263501:
                                                   continue;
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
                           case -273621083:
                              FunQuests.CraftBatch var12 = new FunQuests.CraftBatch(var11.clone(), _jvm_bridge_239(this, var2, var11), var4);
                              this.pendingCrafts.put(var2.getUniqueId(), var12);
                              Bukkit.getScheduler().runTask(this.fun.plugin, _jvm_bridge_240(this, var2, var12));
                              return;
                           default:
                              throw null;
                        }
                     case 971214742:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1900620428:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_91(Player var1, ItemStack var2) {
      switch ((5930 * 5931 & 1) != 0 ? 1661668560 : -218076877) {
         case -218076877:
            long var3 = 0L;
            ItemStack[] var5 = var1.getInventory().getContents();
            int var6 = var5.length;
            int var7 = (20319072 ^ -20319072) + ((20319072 & -20319072) << 1);

            while (true) {
               switch (var7 < var6 ? 1241356365 : 1583208817) {
                  case 1241356365:
                     ItemStack var8 = var5[var7];
                     switch (var8 != null ? 1606976266 : -1228036) {
                        case 1606976266:
                           switch (var8.isSimilar(var2) ? -950724335 : 2095962877) {
                              case -950724335:
                                 var3 += (long)var8.getAmount();
                              case 2095962877:
                                 break;
                              default:
                                 throw null;
                           }
                        case -1228036:
                           var7++;
                           switch (-1770202214) {
                              case -1770202214:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1583208817:
                     ItemStack var9 = var1.getItemOnCursor();
                     switch (var9.isSimilar(var2) ? 1423722025 : -1379621082) {
                        case 1423722025:
                           var3 += (long)var9.getAmount();
                        case -1379621082:
                           return var3;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1661668560:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_92(Player var1) {
      switch ((4329 * 4330 & 1) != 0 ? 1495866887 : -1666623233) {
         case -1666623233:
            FunQuests.CraftBatch var2 = this.pendingCrafts.remove(var1.getUniqueId());
            switch (var2 != null ? 149836698 : 1562731931) {
               case 149836698:
                  long var3 = Math.min(var2.maximum, Math.max(0L, _jvm_bridge_241(this, var1, var2.result) + var2.dropped - var2.before));
                  _jvm_bridge_242(
                     this,
                     var1,
                     new String(new char[]{(char)('\udd94' ^ '\uddd7'), (char)('꿼' ^ '꾮'), (char)(9657 ^ 9720), (char)(29726 ^ 29784), (char)(29773 ^ 29721)}),
                     var2.result.getType(),
                     null,
                     null,
                     ((-92874183 + 92874183) != 0),
                     ((1610505315 ^ 1610505315) != 0),
                     var3
                  );
               case 1562731931:
                  return;
               default:
                  throw null;
            }
         case 1495866887:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_93() {
      switch ((4605 * 4606 & 1) != 0 ? -1693829550 : -1455220400) {
         case -1693829550:
            throw null;
         case -1455220400:
            Iterator var1 = new ArrayList<>(this.pendingCrafts.keySet()).iterator();

            while (true) {
               switch (var1.hasNext() ? 46399517 : -412592506) {
                  case -412592506:
                     return;
                  case 46399517:
                     UUID var2 = (UUID)var1.next();
                     Player var3 = Bukkit.getPlayer(var2);
                     label37:
                     switch (var3 != null ? -1379193573 : 124227955) {
                        case -1379193573:
                           _jvm_bridge_243(this, var3);
                           switch (-530822520) {
                              case -530822520:
                                 break label37;
                              default:
                                 throw null;
                           }
                        case 124227955:
                           this.pendingCrafts.remove(var2);
                           break;
                        default:
                           throw null;
                     }

                     switch (-237813343) {
                        case -237813343:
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

   private void _native_api_94(InventoryClickEvent var1) {
      switch ((2877 * 2878 & 1) != 0 ? -923983827 : -1911223074) {
         case -1911223074:
            switch (!(var1 instanceof CraftItemEvent) ? 1531950282 : 1165476986) {
               case 1531950282:
                  HumanEntity var3 = var1.getWhoClicked();
                  switch (var3 instanceof Player ? 1912809520 : -1298587103) {
                     case -1298587103:
                        break;
                     case 1912809520:
                        Player var2 = (Player)var3;
                        _jvm_bridge_244(this, var2);
                        break;
                     default:
                        throw null;
                  }
               case 1165476986:
                  return;
               default:
                  throw null;
            }
         case -923983827:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_95(InventoryCloseEvent var1) {
      switch ((102 * 103 & 1) != 0 ? 1328654449 : 3406979) {
         case 3406979:
            HumanEntity var3 = var1.getPlayer();
            switch (var3 instanceof Player ? -1777050897 : -564533012) {
               case -1777050897:
                  Player var2 = (Player)var3;
                  _jvm_bridge_245(this, var2);
               case -564533012:
                  return;
               default:
                  throw null;
            }
         case 1328654449:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_96(PlayerInteractEvent var1) {
      switch ((4818 * 4819 & 1) != 0 ? -704598631 : -563032298) {
         case -704598631:
            throw null;
         case -563032298:
            _jvm_bridge_246(this, var1.getPlayer());
            return;
         default:
            throw null;
      }
   }

   private void _native_api_97(PlayerDropItemEvent var1) {
      switch ((5676 * 5677 & 1) != 0 ? 932930108 : 635448221) {
         case 635448221:
            FunQuests.CraftBatch var2 = this.pendingCrafts.get(var1.getPlayer().getUniqueId());
            switch (var2 != null ? -1315855218 : 568934220) {
               case -1315855218:
                  switch (var1.getItemDrop().getItemStack().isSimilar(var2.result) ? -2030996442 : 1438279739) {
                     case -2030996442:
                        var2.dropped = var2.dropped + (long)var1.getItemDrop().getItemStack().getAmount();
                     case 1438279739:
                        break;
                     default:
                        throw null;
                  }
               case 568934220:
                  return;
               default:
                  throw null;
            }
         case 932930108:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_98(PlayerQuitEvent var1) {
      switch ((1946 * 1947 & 1) != 0 ? 1479954417 : 377557112) {
         case 377557112:
            _jvm_bridge_247(this, var1.getPlayer());
            return;
         case 1479954417:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_99(EntityBreedEvent var1) {
      switch ((1829 * 1830 & 1) != 0 ? 1934826061 : -1873256341) {
         case -1873256341:
            LivingEntity var3 = var1.getBreeder();
            switch (var3 instanceof Player ? 291020102 : -518316813) {
               case 291020102:
                  Player var2 = (Player)var3;
                  _jvm_bridge_248(
                     this,
                     var2,
                     new String(new char[]{(char)(13739 ^ 13801), (char)(29218 ^ 29296), (char)(24794 ^ 24735), (char)(12392 ^ 12333), (char)(5105 ^ 5045)}),
                     null,
                     null,
                     null,
                     (((163656855 ^ -163656855) + ((163656855 & -163656855) << 1)) != 0),
                     (((266372993 ^ -266372993) + ((266372993 & -266372993) << 1)) != 0),
                     1L
                  );
               case -518316813:
                  return;
               default:
                  throw null;
            }
         case 1934826061:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_100(PlayerItemConsumeEvent var1) {
      switch ((3700 * 3701 & 1) != 0 ? 66397405 : -153610053) {
         case -153610053:
            _jvm_bridge_249(this, var1.getPlayer());
            _jvm_bridge_250(
               this,
               var1.getPlayer(),
               new String(
                  new char[]{
                     (char)('꿪' ^ '꾩'),
                     (char)('됢' ^ '둭'),
                     (char)('ꉙ' ^ 'ꈗ'),
                     (char)(11498 ^ 11449),
                     (char)('鷛' ^ '鶎'),
                     (char)(31290 ^ 31351),
                     (char)('脓' ^ '腖')
                  }
               ),
               var1.getItem().getType(),
               null,
               null,
               (((235808743 ^ -235808743) + ((235808743 & -235808743) << 1)) != 0),
               ((-1966126075 ^ -1966126075) != 0),
               1L
            );
            return;
         case 66397405:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_101(EntityPlaceEvent var1) {
      switch ((1013 * 1014 & 1) != 0 ? 776006663 : 1651077475) {
         case 776006663:
            throw null;
         case 1651077475:
            Player var2 = var1.getPlayer();
            switch (var2 != null ? -1001058343 : 974688328) {
               case -1001058343:
                  switch (var1.getEntity() instanceof EnderCrystal ? -2099896301 : 139094337) {
                     case -2099896301:
                        _jvm_bridge_251(this, var2);
                        _jvm_bridge_252(
                           this,
                           var2,
                           new String(new char[]{(char)(19327 ^ 19247), (char)('뛍' ^ '뚁'), (char)('냱' ^ '낰'), (char)(24986 ^ 25049), (char)(16526 ^ 16587)}),
                           Material.END_CRYSTAL,
                           null,
                           null,
                           ((-8390373 + 8390373) != 0),
                           ((171346971 ^ 171346971) != 0),
                           1L
                        );
                     case 139094337:
                        break;
                     default:
                        throw null;
                  }
               case 974688328:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_102(PlayerFishEvent var1) {
      switch ((3003 * 3004 & 1) != 0 ? 1670741226 : -1998258762) {
         case -1998258762:
            switch (var1.getState() == State.CAUGHT_FISH ? -1996869231 : -1910315446) {
               case -1996869231:
                  _jvm_bridge_253(
                     this,
                     var1.getPlayer(),
                     new String(new char[]{(char)('諵' ^ '誳'), (char)(31316 ^ 31261), (char)('춲' ^ '췡'), (char)('ꧦ' ^ 'ꦮ')}),
                     null,
                     null,
                     null,
                     ((-161445973 + 161445973) != 0),
                     (((89497982 ^ -89497982) + ((89497982 & -89497982) << 1)) != 0),
                     1L
                  );
               case -1910315446:
                  return;
               default:
                  throw null;
            }
         case 1670741226:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_103() {
      if ((8602 * 8603 & 1) != 0) {
         throw null;
      } else {
         PluginManager var1 = Bukkit.getPluginManager();
         Plugin var2 = var1.getPlugin(
            new String(
               new char[]{
                  (char)('\udb27' ^ '\udb65'),
                  (char)('괡' ^ '굓'),
                  (char)(21168 ^ 21189),
                  (char)('ꊃ' ^ 'ꋫ'),
                  (char)('뤨' ^ '륮'),
                  (char)('쉾' ^ '숋'),
                  (char)(24570 ^ 24468),
                  (char)(13625 ^ 13690),
                  (char)('\uea56' ^ '\uea24'),
                  (char)('\ue91a' ^ '\ue97b'),
                  (char)('貞' ^ '賸'),
                  (char)(26373 ^ 26481),
                  (char)('\uee9a' ^ '\ueecf'),
                  (char)('\ue612' ^ '\ue666'),
                  (char)(31519 ^ 31606),
                  (char)('껆' ^ '꺪')
               }
            )
         );
         if (var2 != null && var2.isEnabled()) {
            try {
               Class.forName(_str_1459e7(55, -2001902055), ((-210446936 + 210446936) != 0), var2.getClass().getClassLoader());
            } catch (ClassNotFoundException var4) {
               return;
            }

            var1.registerEvents(new FunQuests.BruhFunCraftUtilListener(this), this.fun.plugin);
         }
      }
   }

   private void _native_api_104(Player var1, FunQuests.CraftBatch var2) {
      switch ((2634 * 2635 & 1) != 0 ? 234201481 : 1050635622) {
         case 234201481:
            throw null;
         case 1050635622:
            switch (this.pendingCrafts.get(var1.getUniqueId()) == var2 ? 394531686 : -1916875043) {
               case 394531686:
                  _jvm_bridge_254(this, var1);
               case -1916875043:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_105(Material var0) {
      switch ((2192 * 2193 & 1) != 0 ? -308913993 : 2061052016) {
         case -308913993:
            throw null;
         case 2061052016:
            return ((switch (!var0.name()
                  .endsWith(new String(new char[]{(char)(5876 ^ 5803), (char)(32635 ^ 32564), (char)(9477 ^ 9559), (char)(31314 ^ 31255)}))
               ? -1081757420
               : 582478673) {
               case -1081757420 -> {
                  switch (var0 != Material.STONE ? -2001021232 : -1087494872) {
                     case -2001021232:
                        switch (var0 == Material.DEEPSLATE ? 330492539 : 131641231) {
                           case 131641231:
                              yield 2085935174 ^ 2085935174;
                           case 330492539:
                              break;
                           default:
                              throw null;
                        }
                     case -1087494872:
                        break;
                     default:
                        throw null;
                  }
               }
               case 582478673 -> {
                  yield -25869870 + 25869871;
                  switch (-443521661) {
                     case -443521661:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_106() {
      return var0 -> _native_api_105(var0);
   }

   private static BiFunction _jvm_bridge_107() {
      return Long::sum;
   }

   private static ToLongFunction _jvm_bridge_108() {
      return Long::longValue;
   }

   private static Runnable _jvm_bridge_109(FunQuests var0, Player var1, FunQuests.CraftBatch var2) {
      return () -> this._native_api_104(var1, var2);
   }

   private static void _native_clinit_110() {
      _c_582f03 = new String[62];
      _b_418e6b = new byte[62][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_4686c4();
   }

   private static void _jvm_bridge_111(FunQuests var0) {
      var0.flushPendingCrafts();
   }

   private static Map _jvm_bridge_112(FunQuests var0, String var1) {
      return var0.parse(var1);
   }

   private static Map _jvm_bridge_113(FunQuests var0, String var1) {
      return var0.parse(var1);
   }

   private static Map _jvm_bridge_114(FunQuests var0, String var1) {
      return var0.parse(var1);
   }

   private static Map _jvm_bridge_115(FunQuests var0, String var1) {
      return var0.parse(var1);
   }

   private static Map _jvm_bridge_116(FunQuests var0, String var1) {
      return var0.migrationRules(var1);
   }

   private static Map _jvm_bridge_117(FunQuests var0, String var1) {
      return var0.migrationRules(var1);
   }

   private static Set _jvm_bridge_118(FunQuests var0, Object var1) {
      return var0.materials(var1);
   }

   private static Set _jvm_bridge_119(FunQuests var0, Object var1) {
      return var0.materials(var1);
   }

   private static EntityType _jvm_bridge_120(String var0) {
      return KillEntityExpConfig.resolveEntityType(var0);
   }

   private static Predicate _jvm_bridge_121() {
      return _lambda_bridge_47();
   }

   private static String _jvm_bridge_122(Fun var0) {
      return var0.weekKey();
   }

   private static List _jvm_bridge_123(FunStore var0, String var1, String var2) {
      return var0.errands(var1, var2);
   }

   private static void _jvm_bridge_124(FunQuests var0, String var1, String var2, int var3, FunStore.Quest var4) {
      var0.migrateErrand(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_125(FunQuests.Def var0) {
      return var0.key();
   }

   private static long _jvm_bridge_126(FunQuests.Def var0) {
      return var0.target();
   }

   private static void _jvm_bridge_127(FunStore var0, String var1, String var2, List var3) {
      var0.putErrands(var1, var2, var3);
   }

   private static FunStore.Challenge[] _jvm_bridge_128(FunStore var0, String var1) {
      return var0.challenges(var1);
   }

   private static void _jvm_bridge_129(FunQuests var0, String var1, int var2, FunStore.Challenge var3) {
      var0.migrateChallenge(var1, var2, var3);
   }

   private static String _jvm_bridge_130(FunQuests.Def var0) {
      return var0.key();
   }

   private static String _jvm_bridge_131(FunQuests.Def var0) {
      return var0.key();
   }

   private static long _jvm_bridge_132(FunQuests.Def var0) {
      return var0.target();
   }

   private static void _jvm_bridge_133(FunStore var0, String var1, int var2, FunStore.Challenge var3) {
      var0.putChallenge(var1, var2, var3);
   }

   private static FunStore.Challenge[] _jvm_bridge_134(FunStore var0, String var1) {
      return var0.challenges(var1);
   }

   private static String _jvm_bridge_135(FunQuests.Def var0) {
      return var0.type();
   }

   private static Set _jvm_bridge_136(FunQuests.Def var0) {
      return var0.entities();
   }

   private static Set _jvm_bridge_137(FunQuests.Def var0) {
      return var0.entities();
   }

   private static String _jvm_bridge_138(FunQuests.Def var0) {
      return var0.weapon();
   }

   private static String _jvm_bridge_139(FunQuests.Def var0) {
      return var0.weapon();
   }

   private static boolean _jvm_bridge_140(FunQuests var0, String var1, String var2) {
      return var0.weaponMatches(var1, var2);
   }

   private static boolean _jvm_bridge_141(FunQuests.Def var0) {
      return var0.oneHit();
   }

   private static Set _jvm_bridge_142(FunQuests.Def var0) {
      return var0.blocks();
   }

   private static String _jvm_bridge_143(FunQuests.Def var0) {
      return var0.tool();
   }

   private static boolean _jvm_bridge_144(FunQuests.Def var0) {
      return var0.fortune();
   }

   private static Set _jvm_bridge_145(FunQuests.Def var0) {
      return var0.items();
   }

   private static String _jvm_bridge_146(FunQuests.MigrationRule var0) {
      return var0.key();
   }

   private static long _jvm_bridge_147(FunQuests.MigrationRule var0) {
      return var0.multiplier();
   }

   private static long _jvm_bridge_148(FunQuests.Def var0) {
      return var0.target();
   }

   private static long _jvm_bridge_149(FunQuests.Def var0) {
      return var0.target();
   }

   private static long _jvm_bridge_150(FunQuests var0, long var1, long var3, long var5) {
      return var0.convertedProgress(var1, var3, var5);
   }

   private static void _jvm_bridge_151(FunStore var0, String var1, String var2, int var3, String var4, long var5, long var7, boolean var9, FunStore.Quest var10) {
      var0.migrateErrand(var1, var2, var3, var4, var5, var7, var9, var10);
   }

   private static String _jvm_bridge_152(FunQuests.MigrationRule var0) {
      return var0.key();
   }

   private static long _jvm_bridge_153(FunQuests.MigrationRule var0) {
      return var0.multiplier();
   }

   private static long _jvm_bridge_154(FunQuests.Def var0) {
      return var0.target();
   }

   private static long _jvm_bridge_155(FunQuests.Def var0) {
      return var0.target();
   }

   private static long _jvm_bridge_156(FunQuests var0, long var1, long var3, long var5) {
      return var0.convertedProgress(var1, var3, var5);
   }

   private static void _jvm_bridge_157(FunStore var0, String var1, int var2, String var3, long var4, long var6, long var8, FunStore.Challenge var10) {
      var0.migrateChallenge(var1, var2, var3, var4, var6, var8, var10);
   }

   private static void _jvm_bridge_158(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8, int var10
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8, var10);
   }

   private static ClanPlayerManager _jvm_bridge_159(ClansPlugin var0) {
      return var0.playerManager();
   }

   private static String _jvm_bridge_160(Fun var0) {
      return var0.weekKey();
   }

   private static List _jvm_bridge_161(FunQuests var0, Player var1) {
      return var0.errandsOf(var1);
   }

   private static FunQuests.Def _jvm_bridge_162(FunQuests var0, String var1) {
      return var0.errandDef(var1);
   }

   private static int _jvm_bridge_163(FunQuests.Def var0) {
      return var0.minSharpness();
   }

   private static String _jvm_bridge_164(FunQuests.Def var0) {
      return var0.type();
   }

   private static boolean _jvm_bridge_165(
      FunQuests var0, FunQuests.Def var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7
   ) {
      return var0.matches(var1, var2, var3, var4, var5, var6, var7);
   }

   private static long _jvm_bridge_166(FunQuests var0, Player var1, Clan var2, int var3, FunStore.Quest var4, FunQuests.Def var5, long var6, String var8) {
      return var0.addErrand(var1, var2, var3, var4, var5, var6, var8);
   }

   private static FunStore.Challenge[] _jvm_bridge_167(FunQuests var0, Clan var1) {
      return var0.challengesOf(var1);
   }

   private static FunQuests.Def _jvm_bridge_168(FunQuests var0, String var1) {
      return var0.challengeDef(var1);
   }

   private static int _jvm_bridge_169(FunQuests.Def var0) {
      return var0.minSharpness();
   }

   private static String _jvm_bridge_170(FunQuests.Def var0) {
      return var0.type();
   }

   private static boolean _jvm_bridge_171(
      FunQuests var0, FunQuests.Def var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7
   ) {
      return var0.matches(var1, var2, var3, var4, var5, var6, var7);
   }

   private static long _jvm_bridge_172(FunQuests var0, Player var1, Clan var2, int var3, FunStore.Challenge var4, FunQuests.Def var5, long var6) {
      return var0.addChallenge(var1, var2, var3, var4, var5, var6);
   }

   private static int _jvm_bridge_173(Fun var0, Clan var1, int var2) {
      return QuestExperience.reward(var0, var1, var2);
   }

   private static String _jvm_bridge_174(FunQuests.Def var0) {
      return var0.name();
   }

   private static void _jvm_bridge_175(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static ClanSetting _jvm_bridge_176(Fun var0, int var1) {
      return var0.levelByExp(var1);
   }

   private static ClanSetting _jvm_bridge_177(Fun var0, ClanSetting var1) {
      return var0.nextLevel(var1);
   }

   private static int _jvm_bridge_178(ClanSetting var0) {
      return var0.lvl();
   }

   private static int _jvm_bridge_179(ClanSetting var0) {
      return var0.exp();
   }

   private static void _jvm_bridge_180(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_181(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static List _jvm_bridge_182(FunQuests.Def var0) {
      return var0.loot();
   }

   private static void _jvm_bridge_183(FunQuests var0, Player var1, List var2) {
      var0.give(var1, var2);
   }

   private static String _jvm_bridge_184(FunQuests.Def var0) {
      return var0.name();
   }

   private static String _jvm_bridge_185(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_186(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static void _jvm_bridge_187(FunStore var0, String var1, String var2, int var3, FunStore.Quest var4) {
      var0.saveErrand(var1, var2, var3, var4);
   }

   private static BiFunction _jvm_bridge_188() {
      return _lambda_bridge_48();
   }

   private static int _jvm_bridge_189(Fun var0, Clan var1, int var2) {
      return QuestExperience.reward(var0, var1, var2);
   }

   private static String _jvm_bridge_190(FunQuests.Def var0) {
      return var0.name();
   }

   private static void _jvm_bridge_191(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static List _jvm_bridge_192(FunQuests.Def var0) {
      return var0.loot();
   }

   private static void _jvm_bridge_193(FunQuests var0, Player var1, List var2) {
      var0.give(var1, var2);
   }

   private static String _jvm_bridge_194(FunQuests.Def var0) {
      return var0.name();
   }

   private static String _jvm_bridge_195(Fun var0, String var1, Object[] var2) {
      return var0.subst(var1, var2);
   }

   private static void _jvm_bridge_196(FunStore var0, String var1, String var2) {
      var0.addHistory(var1, var2);
   }

   private static ToLongFunction _jvm_bridge_197() {
      return _lambda_bridge_49();
   }

   private static boolean _jvm_bridge_198(UUID var0, long var1, String var3) {
      return ChargesBridge.give(var0, var1, var3);
   }

   private static void _jvm_bridge_199(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static void _jvm_bridge_200(FunStore var0, String var1, int var2, FunStore.Challenge var3, String var4) {
      var0.saveChallenge(var1, var2, var3, var4);
   }

   private static List _jvm_bridge_201(FunQuests var0, Player var1) {
      return var0.errandsOf(var1);
   }

   private static FunQuests.Def _jvm_bridge_202(FunQuests var0, String var1) {
      return var0.errandDef(var1);
   }

   private static String _jvm_bridge_203(FunQuests.Def var0) {
      return var0.type();
   }

   private static boolean _jvm_bridge_204(FunQuests var0, Player var1, FunQuests.Def var2, InventoryClickEvent var3) {
      return var0.hasDeliveryInput(var1, var2, var3);
   }

   private static String _jvm_bridge_205(Fun var0) {
      return var0.weekKey();
   }

   private static long _jvm_bridge_206(FunQuests var0, Player var1, Clan var2, int var3, FunStore.Quest var4, FunQuests.Def var5, long var6, String var8) {
      return var0.addErrand(var1, var2, var3, var4, var5, var6, var8);
   }

   private static void _jvm_bridge_207(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static long _jvm_bridge_208(FunQuests var0, Player var1, FunQuests.Def var2, long var3, InventoryClickEvent var5) {
      return var0.takeItems(var1, var2, var3, var5);
   }

   private static void _jvm_bridge_209(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static String _jvm_bridge_210(Fun var0) {
      return var0.weekKey();
   }

   private static long _jvm_bridge_211(FunQuests var0, Player var1, Clan var2, int var3, FunStore.Quest var4, FunQuests.Def var5, long var6, String var8) {
      return var0.addErrand(var1, var2, var3, var4, var5, var6, var8);
   }

   private static void _jvm_bridge_212(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static FunStore.Challenge[] _jvm_bridge_213(FunQuests var0, Clan var1) {
      return var0.challengesOf(var1);
   }

   private static FunQuests.Def _jvm_bridge_214(FunQuests var0, String var1) {
      return var0.challengeDef(var1);
   }

   private static String _jvm_bridge_215(FunQuests.Def var0) {
      return var0.type();
   }

   private static boolean _jvm_bridge_216(FunQuests var0, Player var1, FunQuests.Def var2, InventoryClickEvent var3) {
      return var0.hasDeliveryInput(var1, var2, var3);
   }

   private static long _jvm_bridge_217(FunQuests var0, Player var1, Clan var2, int var3, FunStore.Challenge var4, FunQuests.Def var5, long var6) {
      return var0.addChallenge(var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_218(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static long _jvm_bridge_219(FunQuests var0, Player var1, FunQuests.Def var2, long var3, InventoryClickEvent var5) {
      return var0.takeItems(var1, var2, var3, var5);
   }

   private static void _jvm_bridge_220(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static long _jvm_bridge_221(FunQuests var0, Player var1, Clan var2, int var3, FunStore.Challenge var4, FunQuests.Def var5, long var6) {
      return var0.addChallenge(var1, var2, var3, var4, var5, var6);
   }

   private static void _jvm_bridge_222(Fun var0, CommandSender var1, String var2, Object[] var3) {
      var0.send(var1, var2, var3);
   }

   private static Set _jvm_bridge_223(FunQuests.Def var0) {
      return var0.items();
   }

   private static boolean _jvm_bridge_224(FunQuests var0, ItemStack var1) {
      return var0.plain(var1);
   }

   private static Set _jvm_bridge_225(FunQuests.Def var0) {
      return var0.items();
   }

   private static boolean _jvm_bridge_226(FunQuests var0, ItemStack var1) {
      return var0.plain(var1);
   }

   private static Set _jvm_bridge_227(FunQuests.Def var0) {
      return var0.items();
   }

   private static boolean _jvm_bridge_228(FunQuests var0, ItemStack var1) {
      return var0.plain(var1);
   }

   private static Set _jvm_bridge_229(FunQuests.Def var0) {
      return var0.items();
   }

   private static boolean _jvm_bridge_230(FunQuests var0, ItemStack var1) {
      return var0.plain(var1);
   }

   private static String _jvm_bridge_231(FunQuests var0, EntityDeathEvent var1, Player var2) {
      return var0.weaponKey(var1, var2);
   }

   private static void _jvm_bridge_232(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8, int var10
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8, var10);
   }

   private static void _jvm_bridge_233(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_234(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_235(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_236(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_237(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_238(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static long _jvm_bridge_239(FunQuests var0, Player var1, ItemStack var2) {
      return var0.countCraftResult(var1, var2);
   }

   private static Runnable _jvm_bridge_240(FunQuests var0, Player var1, FunQuests.CraftBatch var2) {
      return _lambda_bridge_50(var0, var1, var2);
   }

   private static long _jvm_bridge_241(FunQuests var0, Player var1, ItemStack var2) {
      return var0.countCraftResult(var1, var2);
   }

   private static void _jvm_bridge_242(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_243(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_244(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_245(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_246(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_247(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_248(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_249(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_250(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_251(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static void _jvm_bridge_252(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_253(
      FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
   ) {
      var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static void _jvm_bridge_254(FunQuests var0, Player var1) {
      var0.finishCraft(var1);
   }

   private static final class BruhFunCraftUtilListener implements Listener {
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
      private final FunQuests quests;
      private static String[] _c_aaf125;
      private static byte[][] _b_dc81e1;

      BruhFunCraftUtilListener(FunQuests var1) {
         this.quests = var1;
      }

      @EventHandler(
         priority = EventPriority.MONITOR
      )
      public void onCompleted(CraftCompletedEvent var1) {
         this._native_api_8(var1);
      }

      private static void _sec_8de7dd() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_e3fe47(int var0, int var1) {
         String var2 = _c_aaf125[var0];
         switch (var2 != null ? -527165345 : -983726567) {
            case -983726567:
               byte[] var3 = _b_dc81e1[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -37,
                  120,
                  -104,
                  56,
                  48,
                  64,
                  100,
                  116,
                  30,
                  24,
                  62,
                  123,
                  -63,
                  -74,
                  -97,
                  83,
                  125,
                  71,
                  37,
                  -18,
                  -42,
                  11,
                  8,
                  -114,
                  -83,
                  112,
                  83,
                  125,
                  -18,
                  -86,
                  80,
                  21
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -975809288 : -1383935413) {
                     case -1383935413:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_aaf125[var0] = var7;
                        return var7;
                     case -975809288:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-781609186) {
                           case -781609186:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case -527165345:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_dc81e1[0] = new byte[]{-59, -24, 56, 125, 109, -59, -49, 61, 79, -45, -109, 63, -123, 55};
         _b_dc81e1[1] = new byte[]{-63, 78, 28, -17, 50, 114, -76, -93, 4, 59, -85, -94, -57, -120, 27, -108, 41, 118, -76, 57, -50, 41, -118, 85};
         _b_dc81e1[2] = new byte[]{10, -50, 67, 81, -94, -28, -87, 31, -110};
         _b_dc81e1[3] = new byte[]{50, -32, -99, -89, -106, -43, 98};
         _b_dc81e1[4] = new byte[]{-110, -110, -31, 1, 109};
         _b_dc81e1[5] = new byte[]{-92, 117, 62, 103, 79, 76};
      }

      private void _native_api_8(CraftCompletedEvent var1) {
         switch ((3314 * 3315 & 1) != 0 ? 977386092 : -1266415847) {
            case -1266415847:
               switch (_jvm_bridge_10(var1) == Material.TNT ? 423804361 : -266395271) {
                  case 423804361:
                     _jvm_bridge_13(
                        this.quests,
                        _jvm_bridge_11(var1),
                        new String(new char[]{(char)(19863 ^ 19924), (char)('덁' ^ '댓'), (char)(30543 ^ 30478), (char)('\ue539' ^ '\ue57f'), (char)('贕' ^ '赁')}),
                        Material.TNT,
                        null,
                        null,
                        ((-111945366 + 111945366) != 0),
                        ((989315137 ^ 989315137) != 0),
                        (long)_jvm_bridge_12(var1)
                     );
                  case -266395271:
                     return;
                  default:
                     throw null;
               }
            case 977386092:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_aaf125 = new String[6];
         _b_dc81e1 = new byte[6][];
         _str_chunk_0();
         _sec_8de7dd();
      }

      private static Material _jvm_bridge_10(CraftCompletedEvent var0) {
         return var0.getMaterial();
      }

      private static Player _jvm_bridge_11(CraftCompletedEvent var0) {
         return var0.getPlayer();
      }

      private static int _jvm_bridge_12(CraftCompletedEvent var0) {
         return var0.getAmount();
      }

      private static void _jvm_bridge_13(
         FunQuests var0, Player var1, String var2, Material var3, EntityType var4, String var5, boolean var6, boolean var7, long var8
      ) {
         var0.progress(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   private static final class CraftBatch {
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
      final ItemStack result;
      final long before;
      final long maximum;
      long dropped;
      private static String[] _c_bf1ac5;
      private static byte[][] _b_c0023c;

      CraftBatch(ItemStack var1, long var2, long var4) {
         this.result = var1;
         this.before = var2;
         this.maximum = var4;
      }

      private static void _sec_ec1c6a() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_e0e745(int var0, int var1) {
         String var2 = _c_bf1ac5[var0];
         switch (var2 != null ? -637082382 : -523632232) {
            case -637082382:
               return var2;
            case -523632232:
               byte[] var3 = _b_c0023c[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -120,
                  -49,
                  90,
                  12,
                  -34,
                  -55,
                  87,
                  -69,
                  24,
                  -75,
                  -35,
                  -91,
                  -92,
                  114,
                  -37,
                  55,
                  60,
                  -54,
                  61,
                  104,
                  100,
                  -22,
                  -16,
                  -1,
                  119,
                  -23,
                  75,
                  -74,
                  -124,
                  28,
                  18,
                  122
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1861534282 : 335128771) {
                     case -1861534282:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-240586420) {
                           case -240586420:
                              continue;
                           default:
                              throw null;
                        }
                     case 335128771:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_bf1ac5[var0] = var7;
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
         _b_c0023c[0] = new byte[]{39, 10, 114, 14, 50, 25, 116, -75, -8, 43, -8, -90, 81, -90};
         _b_c0023c[1] = new byte[]{50, 2, 86, -100, 124, 0, 15, 43, -94, 109, -64, 59, 2, -73, -41, -73, -56, 0, 36, -8, -36, 51, -6, 99};
         _b_c0023c[2] = new byte[]{-47, -30, 10, 34, -60, -10, 17, -105, 28};
         _b_c0023c[3] = new byte[]{-120, 126, -41, -44, -111, 117, -39};
         _b_c0023c[4] = new byte[]{6, 52, -86, 114, 68};
         _b_c0023c[5] = new byte[]{63, 125, 116, 20, 105, 122};
      }

      private static void _native_clinit_5() {
         _c_bf1ac5 = new String[6];
         _b_c0023c = new byte[6][];
         _str_chunk_0();
         _sec_ec1c6a();
      }
   }

   public static record Def(
      String key,
      String name,
      String type,
      String desc,
      long target,
      Set<Material> items,
      Set<Material> blocks,
      Set<EntityType> entities,
      String weapon,
      boolean oneHit,
      boolean fortune,
      List<ItemStack> loot,
      int minSharpness,
      String tool
   ) {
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
      private static String[] _c_84f61;
      private static byte[][] _b_7b7fb1;

      @Override
      public final String toString() {
         return this._native_api_22();
      }

      @Override
      public final int hashCode() {
         return this._native_api_23();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_24(var1);
      }

      public String key() {
         return this._native_api_25();
      }

      public String name() {
         return this._native_api_26();
      }

      public String type() {
         return this._native_api_27();
      }

      public String desc() {
         return this._native_api_28();
      }

      public long target() {
         return this._native_api_29();
      }

      public Set<Material> items() {
         return this._native_api_30();
      }

      public Set<Material> blocks() {
         return this._native_api_31();
      }

      public Set<EntityType> entities() {
         return this._native_api_32();
      }

      public String weapon() {
         return this._native_api_33();
      }

      public boolean oneHit() {
         return this._native_api_34();
      }

      public boolean fortune() {
         return this._native_api_35();
      }

      public List<ItemStack> loot() {
         return this._native_api_36();
      }

      public int minSharpness() {
         return this._native_api_37();
      }

      public String tool() {
         return this._native_api_38();
      }

      private static void _sec_3a983e() {
      }

      static {
         _native_clinit_39();
      }

      private static String _str_cc4b01(int var0, int var1) {
         String var2 = _c_84f61[var0];
         switch (var2 != null ? -258621349 : -2063662421) {
            case -2063662421:
               byte[] var3 = _b_7b7fb1[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -88,
                  101,
                  33,
                  29,
                  68,
                  112,
                  73,
                  -83,
                  -21,
                  49,
                  -94,
                  -125,
                  -78,
                  81,
                  -50,
                  -8,
                  71,
                  122,
                  -126,
                  -108,
                  56,
                  -122,
                  -105,
                  -106,
                  71,
                  108,
                  -63,
                  49,
                  -25,
                  32,
                  30,
                  18
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 341086716 : 1587086652) {
                     case 341086716:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (584910055) {
                           case 584910055:
                              continue;
                           default:
                              throw null;
                        }
                     case 1587086652:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_84f61[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -258621349:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_7b7fb1[0] = new byte[]{105, 103, -126, 21, -58, 103, -31, -87, 101, 104, 12, -118, 41, 66};
         _b_7b7fb1[1] = new byte[]{98, 123, -96, -121, -106, 106, -100, 55, 33, 58, 50, 23, 100, 71, 79, 114, -61, 99, 22, 14, -16, -116, 16, 0};
         _b_7b7fb1[2] = new byte[]{111, 0, -3, 57, -64, 7, -125, -117, 113};
         _b_7b7fb1[3] = new byte[]{-65, 102, 35, -49, 28, 126, 72};
         _b_7b7fb1[4] = new byte[]{114, -79, 92, 105, -118};
         _b_7b7fb1[5] = new byte[]{87, -87, -125, 15, -69, -67};
      }

      private String _native_api_22() {
         switch ((1536 * 1537 & 1) != 0 ? 1704588467 : 1540232387) {
            case 1540232387:
               return _jvm_bridge_40(this);
            case 1704588467:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_23() {
         switch ((6483 * 6484 & 1) != 0 ? 1809833029 : 798404065) {
            case 798404065:
               return _jvm_bridge_41(this);
            case 1809833029:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_24(Object var1) {
         switch ((2369 * 2370 & 1) != 0 ? 1436908440 : -1794300984) {
            case -1794300984:
               return _jvm_bridge_42(this, var1);
            case 1436908440:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_25() {
         switch ((4536 * 4537 & 1) != 0 ? 1871457698 : 1469281175) {
            case 1469281175:
               return this.key;
            case 1871457698:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_26() {
         switch ((6491 * 6492 & 1) != 0 ? -1603516874 : -846385653) {
            case -1603516874:
               throw null;
            case -846385653:
               return this.name;
            default:
               throw null;
         }
      }

      private String _native_api_27() {
         switch ((8687 * 8688 & 1) != 0 ? 1772941248 : 215531049) {
            case 215531049:
               return this.type;
            case 1772941248:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_28() {
         switch ((1184 * 1185 & 1) != 0 ? -1865522424 : 717548606) {
            case -1865522424:
               throw null;
            case 717548606:
               return this.desc;
            default:
               throw null;
         }
      }

      private long _native_api_29() {
         switch ((603 * 604 & 1) != 0 ? -826502440 : -113182861) {
            case -826502440:
               throw null;
            case -113182861:
               return this.target;
            default:
               throw null;
         }
      }

      private Set<Material> _native_api_30() {
         switch ((2873 * 2874 & 1) != 0 ? 613981713 : -2058634816) {
            case -2058634816:
               return this.items;
            case 613981713:
               throw null;
            default:
               throw null;
         }
      }

      private Set<Material> _native_api_31() {
         switch ((7823 * 7824 & 1) != 0 ? -1161771730 : 1159281439) {
            case -1161771730:
               throw null;
            case 1159281439:
               return this.blocks;
            default:
               throw null;
         }
      }

      private Set<EntityType> _native_api_32() {
         switch ((7493 * 7494 & 1) != 0 ? -944657888 : 1701812497) {
            case -944657888:
               throw null;
            case 1701812497:
               return this.entities;
            default:
               throw null;
         }
      }

      private String _native_api_33() {
         switch ((1258 * 1259 & 1) != 0 ? 1368918029 : -83413424) {
            case -83413424:
               return this.weapon;
            case 1368918029:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_34() {
         switch ((6870 * 6871 & 1) != 0 ? -432669344 : 223196899) {
            case -432669344:
               throw null;
            case 223196899:
               return this.oneHit;
            default:
               throw null;
         }
      }

      private boolean _native_api_35() {
         switch ((4950 * 4951 & 1) != 0 ? -2139435530 : 2079886816) {
            case -2139435530:
               throw null;
            case 2079886816:
               return this.fortune;
            default:
               throw null;
         }
      }

      private List<ItemStack> _native_api_36() {
         switch ((5668 * 5669 & 1) != 0 ? -1190170667 : 826172671) {
            case -1190170667:
               throw null;
            case 826172671:
               return this.loot;
            default:
               throw null;
         }
      }

      private int _native_api_37() {
         switch ((46 * 47 & 1) != 0 ? 1732647017 : -399107241) {
            case -399107241:
               return this.minSharpness;
            case 1732647017:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_38() {
         switch ((9616 * 9617 & 1) != 0 ? -207696393 : -1232661615) {
            case -1232661615:
               return this.tool;
            case -207696393:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_39() {
         _c_84f61 = new String[6];
         _b_7b7fb1 = new byte[6][];
         _str_chunk_0();
         _sec_3a983e();
      }

      private static String _jvm_bridge_40(FunQuests.Def var0) {
         return ("FunQuests.Def[key=" + (var0).key() + ", name=" + (var0).name() + ", type=" + (var0).type() + ", desc=" + (var0).desc() + ", target=" + (var0).target() + ", items=" + (var0).items() + ", blocks=" + (var0).blocks() + ", entities=" + (var0).entities() + ", weapon=" + (var0).weapon() + ", oneHit=" + (var0).oneHit() + ", fortune=" + (var0).fortune() + ", loot=" + (var0).loot() + ", minSharpness=" + (var0).minSharpness() + ", tool=" + (var0).tool() + "]");
      }

      private static int _jvm_bridge_41(FunQuests.Def var0) {
         return java.util.Objects.hash((var0).key(), (var0).name(), (var0).type(), (var0).desc(), (var0).target(), (var0).items(), (var0).blocks(), (var0).entities(), (var0).weapon(), (var0).oneHit(), (var0).fortune(), (var0).loot(), (var0).minSharpness(), (var0).tool());
      }

      private static boolean _jvm_bridge_42(FunQuests.Def var0, Object var1) {
         return ((var1) instanceof FunQuests.Def _o && java.util.Objects.equals((var0).key(), _o.key()) && java.util.Objects.equals((var0).name(), _o.name()) && java.util.Objects.equals((var0).type(), _o.type()) && java.util.Objects.equals((var0).desc(), _o.desc()) && java.util.Objects.equals((var0).target(), _o.target()) && java.util.Objects.equals((var0).items(), _o.items()) && java.util.Objects.equals((var0).blocks(), _o.blocks()) && java.util.Objects.equals((var0).entities(), _o.entities()) && java.util.Objects.equals((var0).weapon(), _o.weapon()) && java.util.Objects.equals((var0).oneHit(), _o.oneHit()) && java.util.Objects.equals((var0).fortune(), _o.fortune()) && java.util.Objects.equals((var0).loot(), _o.loot()) && java.util.Objects.equals((var0).minSharpness(), _o.minSharpness()) && java.util.Objects.equals((var0).tool(), _o.tool()));
      }
   }

   private static record MigrationRule(String key, long multiplier) {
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
      private static String[] _c_223c26;
      private static byte[][] _b_ee90ee;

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

      public String key() {
         return this._native_api_13();
      }

      public long multiplier() {
         return this._native_api_14();
      }

      private static void _sec_7808c8() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_511c42(int var0, int var1) {
         String var2 = _c_223c26[var0];
         switch (var2 != null ? -518568261 : 24272465) {
            case -518568261:
               return var2;
            case 24272465:
               byte[] var3 = _b_ee90ee[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  103,
                  -96,
                  -44,
                  -82,
                  -9,
                  116,
                  94,
                  -93,
                  1,
                  -119,
                  -52,
                  35,
                  76,
                  37,
                  104,
                  -122,
                  -83,
                  -60,
                  94,
                  66,
                  -1,
                  -16,
                  -115,
                  -128,
                  50,
                  93,
                  66,
                  54,
                  60,
                  34,
                  -1,
                  -21
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1777855673 : 838020272) {
                     case 838020272:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_223c26[var0] = var7;
                        return var7;
                     case 1777855673:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-396006898) {
                           case -396006898:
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
         _b_ee90ee[0] = new byte[]{-20, -19, -71, -3, 63, 44, 56, -4, -59, -97, -84, 113, -99, 121};
         _b_ee90ee[1] = new byte[]{-88, 86, -99, 111, 32, -122, 67, 98, -50, 106, -108, -20, -97, -37, 33, 87, 44, 53, 2, -125, 50, 18, -62, 77};
         _b_ee90ee[2] = new byte[]{-39, 69, -61, -47, 10, -125, 95, -34, -30};
         _b_ee90ee[3] = new byte[]{-77, -52, 29, 39, 108, 21, -108};
         _b_ee90ee[4] = new byte[]{-118, 121, 111, -127, 14};
         _b_ee90ee[5] = new byte[]{123, -29, -128, -25, -21, 54};
      }

      private String _native_api_10() {
         switch ((1943 * 1944 & 1) != 0 ? 680851139 : -1442190462) {
            case -1442190462:
               return _jvm_bridge_16(this);
            case 680851139:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((5994 * 5995 & 1) != 0 ? -1985050276 : -1364140067) {
            case -1985050276:
               throw null;
            case -1364140067:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((8572 * 8573 & 1) != 0 ? -1270473588 : -1103005122) {
            case -1270473588:
               throw null;
            case -1103005122:
               return _jvm_bridge_18(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_13() {
         switch ((9767 * 9768 & 1) != 0 ? 337061642 : 1088995358) {
            case 337061642:
               throw null;
            case 1088995358:
               return this.key;
            default:
               throw null;
         }
      }

      private long _native_api_14() {
         switch ((3502 * 3503 & 1) != 0 ? 1370512947 : 962245809) {
            case 962245809:
               return this.multiplier;
            case 1370512947:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_223c26 = new String[6];
         _b_ee90ee = new byte[6][];
         _str_chunk_0();
         _sec_7808c8();
      }

      private static String _jvm_bridge_16(FunQuests.MigrationRule var0) {
         return ("FunQuests.MigrationRule[key=" + (var0).key() + ", multiplier=" + (var0).multiplier() + "]");
      }

      private static int _jvm_bridge_17(FunQuests.MigrationRule var0) {
         return java.util.Objects.hash((var0).key(), (var0).multiplier());
      }

      private static boolean _jvm_bridge_18(FunQuests.MigrationRule var0, Object var1) {
         return ((var1) instanceof FunQuests.MigrationRule _o && java.util.Objects.equals((var0).key(), _o.key()) && java.util.Objects.equals((var0).multiplier(), _o.multiplier()));
      }
   }
}
