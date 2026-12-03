package t.me.bruhstudio.bruhfunclan.listener;

import com.jeff_media.armorequipevent.ArmorEquipEvent;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.BiConsumer;
import me.arial.api.clan.Clan;
import me.arial.api.clan.ClanManager;
import me.arial.api.player.ClanPlayer;
import me.arial.api.player.ClanPlayerManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunclan.clan.glow.GlowUpdater;
import t.me.bruhstudio.bruhfunclan.configuration.ClansConfig;
import t.me.bruhstudio.bruhfunclan.configuration.KillEntityExpConfig;
import t.me.bruhstudio.bruhfunclan.configuration.PlaceBreakBlockExpConfig;
import t.me.bruhstudio.bruhfunclan.fun.Fun;

public class GameListener implements Listener {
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
   private Plugin plugin;
   private ClanPlayerManager playerManager;
   private ClanManager clanManager;
   private List<String> blocksBlackListWorlds;
   private List<String> killEntityBlackListWorlds;
   private Map<Material, String> placeBlockExpMap;
   private Map<Material, String> breakBlockExpMap;
   private Map<EntityType, String> killEntityExp;
   private GlowUpdater glowUpdater;
   private ClansConfig clansConfig;
   private static String[] _c_d018a1;
   private static byte[][] _b_6e2481;

   public GameListener(
      Plugin var1, ClanPlayerManager var2, ClanManager var3, PlaceBreakBlockExpConfig var4, KillEntityExpConfig var5, GlowUpdater var6, ClansConfig var7
   ) {
      this.plugin = var1;
      this.playerManager = var2;
      this.clanManager = var3;
      this.blocksBlackListWorlds = var4.getBlackListWorlds();
      this.killEntityBlackListWorlds = var5.getBlackListWorlds();
      this.placeBlockExpMap = var4.getPlaceExpMap();
      this.breakBlockExpMap = var4.getBreakExpMap();
      this.killEntityExp = var5.getKillExpMap();
      this.glowUpdater = var6;
      this.clansConfig = var7;
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   public void reload(
      Plugin var1, ClanPlayerManager var2, ClanManager var3, PlaceBreakBlockExpConfig var4, KillEntityExpConfig var5, GlowUpdater var6, ClansConfig var7
   ) {
      this._native_api_23(var1, var2, var3, var4, var5, var6, var7);
   }

   @EventHandler
   public void onJoin(PlayerJoinEvent var1) {
      this._native_api_24(var1);
   }

   @EventHandler
   public void onArmorEquip(ArmorEquipEvent var1) {
      this._native_api_25(var1);
   }

   @EventHandler
   public void onTeleport(PlayerTeleportEvent var1) {
      this._native_api_26(var1);
   }

   @EventHandler
   public void onLeave(PlayerQuitEvent var1) {
      this._native_api_27(var1);
   }

   private void scheduleGlow(Player var1) {
      this._native_api_28(var1);
   }

   private void updateGlow(Player var1, ClanPlayer var2) {
      this._native_api_29(var1, var2);
   }

   @EventHandler
   public void onDamage(EntityDamageByEntityEvent var1) {
      this._native_api_30(var1);
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onEntityDeath(EntityDeathEvent var1) {
      this._native_api_31(var1);
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onBlockBreak(BlockBreakEvent var1) {
      this._native_api_32(var1);
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onBlockPlace(BlockPlaceEvent var1) {
      this._native_api_33(var1);
   }

   private int processString(String var1) {
      return this._native_api_34(var1);
   }

   private static BiConsumer _lambda_bridge_15(GameListener var0, Player var1) {
      switch ((8291 * 8292 & 1) != 0 ? -628120593 : -698665904) {
         case -698665904:
            return _jvm_bridge_37(var0, var1);
         case -628120593:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_16(GameListener var0, Player var1) {
      switch ((5199 * 5200 & 1) != 0 ? 1431908586 : 1803882755) {
         case 1431908586:
            throw null;
         case 1803882755:
            return _jvm_bridge_38(var0, var1);
         default:
            throw null;
      }
   }

   private static void _sec_deb53d() {
   }

   static {
      _native_clinit_39();
   }

   private static String _str_99a37(int var0, int var1) {
      String var2 = _c_d018a1[var0];
      switch (var2 != null ? -15727796 : -683671785) {
         case -683671785:
            byte[] var3 = _b_6e2481[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -92, -51, -68, 33, 103, 18, -87, -27, -3, -121, 15, 52, 105, -64, -86, 5, 4, 19, 89, -58, 116, -10, 3, 113, 61, 100, 102, -38, 47, -71, -56, -70
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 129014864 : 271610058) {
                  case 129014864:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-737893139) {
                        case -737893139:
                           continue;
                        default:
                           throw null;
                     }
                  case 271610058:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d018a1[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -15727796:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6e2481[0] = new byte[]{106, -62, -127, 120, -22, 8, -97, -80, 124, -45, 63, 108, -3, -34};
      _b_6e2481[1] = new byte[]{-42, -37, -89, -22, 13, 0, -26, 46, -113, -124, 5, -15, 7, -34, -79, -34, 56, 2, 87, 13, 4, -12, 30, -74};
      _b_6e2481[2] = new byte[]{10, -63, -10, 84, -118, 12, -11, -110, 14};
      _b_6e2481[3] = new byte[]{-109, -68, -40, -93, 31, 110, -50};
      _b_6e2481[4] = new byte[]{-4, 13, 91, 4, 43};
      _b_6e2481[5] = new byte[]{-69, -93, -123, 98, 120, 125};
   }

   private void _native_api_23(
      Plugin var1, ClanPlayerManager var2, ClanManager var3, PlaceBreakBlockExpConfig var4, KillEntityExpConfig var5, GlowUpdater var6, ClansConfig var7
   ) {
      switch ((2943 * 2944 & 1) != 0 ? -745281136 : 1999417283) {
         case -745281136:
            throw null;
         case 1999417283:
            this.plugin = var1;
            this.playerManager = var2;
            this.clanManager = var3;
            this.blocksBlackListWorlds = _jvm_bridge_40(var4);
            this.killEntityBlackListWorlds = _jvm_bridge_41(var5);
            this.placeBlockExpMap = _jvm_bridge_42(var4);
            this.breakBlockExpMap = _jvm_bridge_43(var4);
            this.killEntityExp = _jvm_bridge_44(var5);
            this.glowUpdater = var6;
            this.clansConfig = var7;
            return;
         default:
            throw null;
      }
   }

   private void _native_api_24(PlayerJoinEvent var1) {
      switch ((4053 * 4054 & 1) != 0 ? -1800424858 : -126525016) {
         case -1800424858:
            throw null;
         case -126525016:
            Player var2 = var1.getPlayer();
            switch (!this.playerManager.hasPlayer(var2) ? 1384537679 : 1698492114) {
               case 1384537679:
                  this.playerManager.register(var2, this.clanManager).whenComplete(_jvm_bridge_45(this, var2));
                  switch (-1227418757) {
                     case -1227418757:
                        return;
                     default:
                        throw null;
                  }
               case 1698492114:
                  _jvm_bridge_46(this, var2);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_25(ArmorEquipEvent var1) {
      switch ((1379 * 1380 & 1) != 0 ? 1040723673 : 1171398280) {
         case 1040723673:
            throw null;
         case 1171398280:
            Player var2 = _jvm_bridge_47(var1);
            ClanPlayer var3 = this.playerManager.getPlayer(var2);
            switch (var3 != null ? 1029215957 : -1940176043) {
               case 1029215957:
                  _jvm_bridge_48(this, var2);
               case -1940176043:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_26(PlayerTeleportEvent var1) {
      switch ((7080 * 7081 & 1) != 0 ? -1981994065 : -462537142) {
         case -1981994065:
            throw null;
         case -462537142:
            Player var2 = var1.getPlayer();
            ClanPlayer var3 = this.playerManager.getPlayer(var2);
            switch (var3 != null ? -598323578 : 1666326087) {
               case -598323578:
                  _jvm_bridge_49(this, var2);
               case 1666326087:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_27(PlayerQuitEvent var1) {
      switch ((6584 * 6585 & 1) != 0 ? -50994992 : -1424964299) {
         case -1424964299:
            Player var2 = var1.getPlayer();
            ClanPlayer var3 = this.playerManager.getPlayer(var2);
            switch (var3 != null ? 122020585 : -1097072169) {
               case 122020585:
                  switch (var3.hasClan() ? -301099080 : -52841844) {
                     case -301099080:
                        _jvm_bridge_50(this.glowUpdater, var2, var3.getClan());
                     case -52841844:
                        break;
                     default:
                        throw null;
                  }
               case -1097072169:
                  return;
               default:
                  throw null;
            }
         case -50994992:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28(Player var1) {
      switch ((6930 * 6931 & 1) != 0 ? -1244739875 : 1819657386) {
         case -1244739875:
            throw null;
         case 1819657386:
            switch (this.plugin.isEnabled() ? 1271219853 : 810481776) {
               case 1271219853:
                  Bukkit.getScheduler().runTaskLater(this.plugin, _jvm_bridge_51(this, var1), 1L);
               case 810481776:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_29(Player var1, ClanPlayer var2) {
      switch ((6919 * 6920 & 1) != 0 ? 828763408 : -744930472) {
         case -744930472:
            switch (var1.isOnline() ? 1703165681 : 1815831324) {
               case 1703165681:
                  switch (var2 != null ? -90259522 : 1117640668) {
                     case -90259522:
                        switch (var2.hasClan() ? -48245208 : -537685291) {
                           case -537685291:
                              break;
                           case -48245208:
                              _jvm_bridge_52(this.glowUpdater, var1, var2.getClan());
                              break;
                           default:
                              throw null;
                        }
                     case 1117640668:
                        break;
                     default:
                        throw null;
                  }
               case 1815831324:
                  return;
               default:
                  throw null;
            }
         case 828763408:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30(EntityDamageByEntityEvent var1) {
      switch ((1422 * 1423 & 1) != 0 ? -1001661933 : 1934662440) {
         case -1001661933:
            throw null;
         case 1934662440:
            switch (var1.getEntityType() == EntityType.PLAYER ? 1701366883 : -1133733916) {
               case 1701366883:
                  Player var2 = (Player)var1.getEntity();
                  ClanPlayer var3 = this.playerManager.getPlayer(var2);
                  switch (var3 != null ? 1448107968 : -621268380) {
                     case -621268380:
                        break;
                     case 1448107968:
                        switch (var3 != null ? 724632632 : -1420211614) {
                           case -1420211614:
                              return;
                           case 724632632:
                              switch (var3.hasClan() ? 1188736054 : 1948055667) {
                                 case 1188736054:
                                    switch (var1.getDamager().getType() == EntityType.PLAYER ? 559711454 : -1066432610) {
                                       case 559711454:
                                          Player var4 = (Player)var1.getDamager();
                                          ClanPlayer var5 = this.playerManager.getPlayer(var4);
                                          label138:
                                          switch (var5 != null ? -1002148948 : 470453070) {
                                             case -1002148948:
                                                switch (!var5.hasClan() ? 482863001 : 215794533) {
                                                   case 215794533:
                                                      switch (var5.getClan().equals(var3.getClan()) ? -1968341105 : 984428795) {
                                                         case -1968341105:
                                                            switch (!var3.getClan().isAllyDamage() ? -1314539548 : -1279452651) {
                                                               case -1314539548:
                                                                  var1.setCancelled(((-221437455 ^ -221437456) != 0));
                                                               case -1279452651:
                                                                  break label138;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 984428795:
                                                            break label138;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 482863001:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case 470453070:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case -1066432610:
                                          switch (var1.getDamager() instanceof Projectile ? 1721654576 : 2033084864) {
                                             case 1721654576:
                                                Projectile var7 = (Projectile)var1.getDamager();
                                                switch (var7.getShooter() != null ? -176819170 : 1955472075) {
                                                   case -176819170:
                                                      switch (!(var7.getShooter() instanceof Player) ? -666211980 : 425407295) {
                                                         case -666211980:
                                                            return;
                                                         case 425407295:
                                                            Player var8 = (Player)var7.getShooter();
                                                            ClanPlayer var6 = this.playerManager.getPlayer(var8);
                                                            switch (var6 != null ? 941265814 : -283388921) {
                                                               case -283388921:
                                                                  return;
                                                               case 941265814:
                                                                  switch (!var6.hasClan() ? 42000749 : -1496299249) {
                                                                     case -1496299249:
                                                                        switch (var6.getClan().equals(var3.getClan()) ? 1113908664 : -675543876) {
                                                                           case -675543876:
                                                                              return;
                                                                           case 1113908664:
                                                                              switch (!var3.getClan().isAllyDamage() ? -1417883051 : 482843140) {
                                                                                 case -1417883051:
                                                                                    var1.setCancelled(((-199804081 ^ -199804082) != 0));
                                                                                    return;
                                                                                 case 482843140:
                                                                                    return;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 42000749:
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
                                                   case 1955472075:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case 2033084864:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 1948055667:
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
               case -1133733916:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_31(EntityDeathEvent var1) {
      switch ((1374 * 1375 & 1) != 0 ? 1281358078 : -1373442848) {
         case -1373442848:
            LivingEntity var2 = var1.getEntity();
            switch (this.killEntityExp.containsKey(var1.getEntityType()) ? 1790366656 : -1363534258) {
               case 1790366656:
                  switch (!this.killEntityBlackListWorlds.contains(var2.getWorld().getName()) ? -2003469230 : 1490730807) {
                     case -2003469230:
                        EntityDamageEvent var3 = var2.getLastDamageCause();
                        switch (var3 != null ? -761855444 : -1469365377) {
                           case -1469365377:
                              break;
                           case -761855444:
                              switch (var3 instanceof EntityDamageByEntityEvent ? -2084903145 : 1605029197) {
                                 case -2084903145:
                                    Object var4 = ((EntityDamageByEntityEvent)var3).getDamager();
                                    switch (var4 != null ? 916399328 : -1027005740) {
                                       case -1027005740:
                                          return;
                                       case 916399328:
                                          switch (var4.getType() != EntityType.PLAYER ? 1195799079 : 1315409087) {
                                             case 1195799079:
                                                label153:
                                                switch (var4.getType() != EntityType.ARROW ? 1243279580 : -1717628505) {
                                                   case -1717628505:
                                                      Arrow var5 = (Arrow)var4;
                                                      switch (var5.getShooter() != null ? 225799655 : 214670867) {
                                                         case 214670867:
                                                            return;
                                                         case 225799655:
                                                            switch (!(var5.getShooter() instanceof Player) ? -168401610 : -1564738191) {
                                                               case -1564738191:
                                                                  var4 = (Player)var5.getShooter();
                                                                  break label153;
                                                               case -168401610:
                                                                  return;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1243279580:
                                                      return;
                                                   default:
                                                      throw null;
                                                }
                                             case 1315409087:
                                                Player var8 = (Player)var4;
                                                ClanPlayer var6 = this.playerManager.getPlayer(var8);
                                                switch (var6 != null ? 1891682761 : -1168702789) {
                                                   case -1168702789:
                                                      return;
                                                   case 1891682761:
                                                      switch (var6.hasClan() ? -952891707 : 687851591) {
                                                         case -952891707:
                                                            switch (var2.getType() == EntityType.PLAYER ? 478621116 : 1339547334) {
                                                               case 478621116:
                                                                  ClanPlayer var7 = this.playerManager.getPlayer(var2.getName());
                                                                  switch (var7 != null ? 1131195411 : 2056169205) {
                                                                     case 1131195411:
                                                                        switch (var7.hasClan() ? 682240702 : 956245300) {
                                                                           case 682240702:
                                                                              switch (var6.getClanId().equals(var7.getClanId()) ? 452234017 : 211837910) {
                                                                                 case 211837910:
                                                                                    break;
                                                                                 case 452234017:
                                                                                    return;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           case 956245300:
                                                                              break;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 2056169205:
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 1339547334:
                                                                  switch (_jvm_bridge_53(this.clansConfig) ? 1447136560 : 1221303031) {
                                                                     case 1221303031:
                                                                        return;
                                                                     case 1447136560:
                                                                        int var9 = _jvm_bridge_54(this, this.killEntityExp.get(var2.getType()));
                                                                        var6.getClan()
                                                                           .addExp((int)Math.round((double)var9 * _jvm_bridge_55(Fun.I, var6.getClan())));
                                                                        return;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 687851591:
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
                                 case 1605029197:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1490730807:
                        break;
                     default:
                        throw null;
                  }
               case -1363534258:
                  return;
               default:
                  throw null;
            }
         case 1281358078:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_32(BlockBreakEvent var1) {
      switch ((6902 * 6903 & 1) != 0 ? -496708737 : -1065453322) {
         case -1065453322:
            Player var2 = var1.getPlayer();
            ClanPlayer var3 = this.playerManager.getPlayer(var2);
            switch (var3 != null ? 120608247 : -1140668406) {
               case 120608247:
                  switch (var3.hasClan() ? 504711614 : -331043417) {
                     case -331043417:
                        break;
                     case 504711614:
                        switch (!this.blocksBlackListWorlds.contains(var1.getBlock().getWorld().getName()) ? -547137642 : -394744673) {
                           case -547137642:
                              switch (_jvm_bridge_56(this.clansConfig) ? -42591417 : -530912016) {
                                 case -530912016:
                                    return;
                                 case -42591417:
                                    int var4 = _jvm_bridge_57(
                                       this, this.breakBlockExpMap.getOrDefault(var1.getBlock().getType(), new String(new char[]{(char)('뎲' ^ '뎂')}))
                                    );
                                    var3.getClan().addExp((int)Math.round((double)var4 * _jvm_bridge_58(Fun.I, var3.getClan())));
                                    return;
                                 default:
                                    throw null;
                              }
                           case -394744673:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1140668406:
                  return;
               default:
                  throw null;
            }
         case -496708737:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_33(BlockPlaceEvent var1) {
      switch ((8627 * 8628 & 1) != 0 ? 1129037698 : -2102771638) {
         case -2102771638:
            Player var2 = var1.getPlayer();
            ClanPlayer var3 = this.playerManager.getPlayer(var2);
            switch (var3 != null ? 2134444499 : -1083404313) {
               case 2134444499:
                  switch (var3.hasClan() ? -519485613 : 152210270) {
                     case -519485613:
                        switch (!this.blocksBlackListWorlds.contains(var1.getBlock().getWorld().getName()) ? -1534412075 : -1663157609) {
                           case -1663157609:
                              break;
                           case -1534412075:
                              switch (_jvm_bridge_59(this.clansConfig) ? -1711817779 : 576550628) {
                                 case -1711817779:
                                    int var4 = _jvm_bridge_60(
                                       this, this.placeBlockExpMap.getOrDefault(var1.getBlock().getType(), new String(new char[]{(char)(25446 ^ 25430)}))
                                    );
                                    var3.getClan().addExp((int)Math.round((double)var4 * _jvm_bridge_61(Fun.I, var3.getClan())));
                                    return;
                                 case 576550628:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 152210270:
                        break;
                     default:
                        throw null;
                  }
               case -1083404313:
                  return;
               default:
                  throw null;
            }
         case 1129037698:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_34(String var1) {
      switch ((8202 * 8203 & 1) != 0 ? -1599495515 : -1947907199) {
         case -1947907199:
            switch (!var1.contains(new String(new char[]{(char)('\udb48' ^ '\udb65')})) ? -1806498923 : -1951077626) {
               case -1951077626:
                  String[] var2 = var1.split(new String(new char[]{(char)(6593 ^ 6636)}));
                  int var3 = Integer.parseInt(var2[-151467736 + 151467736]);
                  int var4 = Integer.parseInt(var2[-65296454 + 65296455]);
                  Random var5 = new Random();
                  return var5.nextInt(var4 - var3 + (157196601 ^ -157196600) + ((157196601 & -157196600) << 1)) + var3;
               case -1806498923:
                  return Integer.parseInt(var1);
               default:
                  throw null;
            }
         case -1599495515:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_35(Player var1) {
      switch ((9594 * 9595 & 1) != 0 ? -523747809 : 1674100099) {
         case -523747809:
            throw null;
         case 1674100099:
            switch (var1.isOnline() ? 1389942557 : -10934666) {
               case 1389942557:
                  _jvm_bridge_62(this, var1, this.playerManager.getPlayer(var1));
               case -10934666:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_36(Player var1, ClanPlayer var2, Throwable var3) {
      switch ((220 * 221 & 1) != 0 ? -1378718673 : -1440326226) {
         case -1440326226:
            switch (var3 == null ? -1235625814 : -1136353997) {
               case -1235625814:
                  switch (var2 != null ? 1991794436 : 1517576697) {
                     case 1517576697:
                        break;
                     case 1991794436:
                        switch (this.plugin.isEnabled() ? -1149124238 : 1967201439) {
                           case -1149124238:
                              _jvm_bridge_63(this, var1);
                              return;
                           case 1967201439:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1136353997:
                  return;
               default:
                  throw null;
            }
         case -1378718673:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_37(GameListener var0, Player var1) {
      return (var2, var3) -> this._native_api_36(var1, var2, var3);
   }

   private static Runnable _jvm_bridge_38(GameListener var0, Player var1) {
      return () -> this._native_api_35(var1);
   }

   private static void _native_clinit_39() {
      _c_d018a1 = new String[6];
      _b_6e2481 = new byte[6][];
      _str_chunk_0();
      _sec_deb53d();
   }

   private static List _jvm_bridge_40(PlaceBreakBlockExpConfig var0) {
      return var0.getBlackListWorlds();
   }

   private static List _jvm_bridge_41(KillEntityExpConfig var0) {
      return var0.getBlackListWorlds();
   }

   private static Map _jvm_bridge_42(PlaceBreakBlockExpConfig var0) {
      return var0.getPlaceExpMap();
   }

   private static Map _jvm_bridge_43(PlaceBreakBlockExpConfig var0) {
      return var0.getBreakExpMap();
   }

   private static Map _jvm_bridge_44(KillEntityExpConfig var0) {
      return var0.getKillExpMap();
   }

   private static BiConsumer _jvm_bridge_45(GameListener var0, Player var1) {
      return _lambda_bridge_15(var0, var1);
   }

   private static void _jvm_bridge_46(GameListener var0, Player var1) {
      var0.scheduleGlow(var1);
   }

   private static Player _jvm_bridge_47(ArmorEquipEvent var0) {
      return var0.getPlayer();
   }

   private static void _jvm_bridge_48(GameListener var0, Player var1) {
      var0.scheduleGlow(var1);
   }

   private static void _jvm_bridge_49(GameListener var0, Player var1) {
      var0.scheduleGlow(var1);
   }

   private static void _jvm_bridge_50(GlowUpdater var0, Player var1, Clan var2) {
      var0.dropPlayer(var1, var2);
   }

   private static Runnable _jvm_bridge_51(GameListener var0, Player var1) {
      return _lambda_bridge_16(var0, var1);
   }

   private static void _jvm_bridge_52(GlowUpdater var0, Player var1, Clan var2) {
      var0.freshPlayer(var1, var2);
   }

   private static boolean _jvm_bridge_53(ClansConfig var0) {
      return var0.isKillEntityExpEnabled();
   }

   private static int _jvm_bridge_54(GameListener var0, String var1) {
      return var0.processString(var1);
   }

   private static double _jvm_bridge_55(Fun var0, Clan var1) {
      return var0.expMultiplier(var1);
   }

   private static boolean _jvm_bridge_56(ClansConfig var0) {
      return var0.isBreakBlockExpEnabled();
   }

   private static int _jvm_bridge_57(GameListener var0, String var1) {
      return var0.processString(var1);
   }

   private static double _jvm_bridge_58(Fun var0, Clan var1) {
      return var0.expMultiplier(var1);
   }

   private static boolean _jvm_bridge_59(ClansConfig var0) {
      return var0.isPlaceBlockExpEnabled();
   }

   private static int _jvm_bridge_60(GameListener var0, String var1) {
      return var0.processString(var1);
   }

   private static double _jvm_bridge_61(Fun var0, Clan var1) {
      return var0.expMultiplier(var1);
   }

   private static void _jvm_bridge_62(GameListener var0, Player var1, ClanPlayer var2) {
      var0.updateGlow(var1, var2);
   }

   private static void _jvm_bridge_63(GameListener var0, Player var1) {
      var0.scheduleGlow(var1);
   }
}
