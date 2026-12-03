package t.me.bruhstudio.bruhfunclan.database;

import java.util.Collection;
import t.me.bruhstudio.bruhfunclan.database.entity.ClanEntry;
import t.me.bruhstudio.bruhfunclan.database.entity.PlayerEntry;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;

public interface ClansDao {
   DaoClass DAO_CLASS = new DaoClass();

   ClanEntry getClan(String var1);

   String getClanOwnerByName(String var1);

   boolean clanExists(String var1);

   void createClan(String var1, String var2);

   void deleteClan(String var1);

   void deleteClanInventory(String var1);

   void deleteClanHomes(String var1);

   void setItem(String var1, int var2, String var3);

   Collection<TopEntry> getTop();

   TopEntry getTop(String var1);

   TopEntry getTop(int var1);

   void setName(String var1, String var2);

   void setBalance(String var1, long var2);

   void setExp(String var1, int var2);

   void setAllyDamage(String var1, boolean var2);

   void updateGlow(String var1, boolean var2);

   void updateColor(String var1, String var2);

   Collection<String> getAllClanNames();

   void updateConcatLength();

   void addHome(String var1, String var2, String var3);

   void delHome(String var1, String var2);

   PlayerEntry getPlayer(String var1);

   void updateClan(String var1, String var2);

   void restoreOwnerMembership(String var1);

   void updatePermission(String var1, String var2, boolean var3);

   void updateAvailableHomes(String var1, String var2);

   void updatePlayerColor(String var1, String var2);

   String getColor(String var1);

   void updatePlayerGlow(String var1, boolean var2);

   boolean isGlow(String var1);

   void updatePrefix(String var1, String var2);

   String getPrefix(String var1);
}
