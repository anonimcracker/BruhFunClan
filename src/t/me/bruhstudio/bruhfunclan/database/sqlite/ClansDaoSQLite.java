package t.me.bruhstudio.bruhfunclan.database.sqlite;

import java.util.Collection;
import me.arial.argument.UUIDArgumentFactory;
import org.jdbi.v3.sqlobject.config.RegisterArgumentFactory;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.Define;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import t.me.bruhstudio.bruhfunclan.database.ClansDao;
import t.me.bruhstudio.bruhfunclan.database.entity.ClanEntry;
import t.me.bruhstudio.bruhfunclan.database.entity.PlayerEntry;
import t.me.bruhstudio.bruhfunclan.database.entity.TopEntry;

@RegisterArgumentFactory(UUIDArgumentFactory.class)
public interface ClansDaoSQLite extends ClansDao {
   @SqlQuery("SELECT c.clan_id, c.name, c.balance, c.exp, c.ally_damage, c.glow, c.color, (SELECT group_concat(DISTINCT home_name || ' ' || home_location) from clan_homes where clan_id = c.clan_id) AS homes, (SELECT group_concat(DISTINCT member_id) from clan_members where clan_id = c.clan_id) AS members, (SELECT group_concat(DISTINCT slot || ' ' || item) from clan_inventory where clan_id = c.clan_id) AS inventory FROM clans AS c WHERE c.clan_id = :ID")
   @RegisterConstructorMapper(ClanEntry.class)
   @Override
   ClanEntry getClan(@Bind("ID") String var1);

   @SqlQuery("SELECT clan_id FROM clans WHERE name = :ID")
   @Override
   String getClanOwnerByName(@Bind("ID") String var1);

   @SqlQuery("select exists(select * from clans where clan_id  = ?)")
   @Override
   boolean clanExists(String var1);

   @SqlUpdate("insert into clans (clan_id, name, balance, exp, ally_damage, glow, color) values(:ID, :name, 0, 0, 0, false, null) ON CONFLICT(clan_id) DO UPDATE SET clan_id = :ID")
   @Override
   void createClan(@Bind("ID") String var1, @Bind("name") String var2);

   @SqlUpdate("DELETE FROM clan_homes WHERE clan_id = :ID")
   @Override
   void deleteClanHomes(@Bind("ID") String var1);

   @SqlUpdate("DELETE FROM clan_inventory WHERE clan_id = :ID")
   @Override
   void deleteClanInventory(@Bind("ID") String var1);

   @SqlUpdate("DELETE FROM clans WHERE clan_id = :ID")
   @Override
   void deleteClan(@Bind("ID") String var1);

   @SqlUpdate("insert into clan_inventory values(:ID, :Slot, :Item) ON CONFLICT(clan_id, slot) DO UPDATE SET item = :Item")
   @Override
   void setItem(@Bind("ID") String var1, @Bind("Slot") int var2, @Bind("Item") String var3);

   @SqlQuery("select top, name, clan_id, exp from (select *, ROW_NUMBER() OVER(ORDER BY exp DESC) AS top from clans) where clan_id = ?")
   @RegisterConstructorMapper(TopEntry.class)
   @Override
   TopEntry getTop(String var1);

   @SqlQuery("select top, name, clan_id, exp from (select *, ROW_NUMBER() OVER(ORDER BY exp DESC) AS top from clans) where top = ?")
   @RegisterConstructorMapper(TopEntry.class)
   @Override
   TopEntry getTop(int var1);

   @SqlUpdate("update clans set name = :NAME where clan_id = :CLAN_ID")
   @Override
   void setName(@Bind("CLAN_ID") String var1, @Bind("NAME") String var2);

   @SqlUpdate("update clans set balance = :BALANCE where clan_id = :CLAN_ID")
   @Override
   void setBalance(@Bind("CLAN_ID") String var1, @Bind("BALANCE") long var2);

   @SqlUpdate("update clans set exp = :EXP where clan_id = :CLAN_ID")
   @Override
   void setExp(@Bind("CLAN_ID") String var1, @Bind("EXP") int var2);

   @SqlUpdate("update clans set ally_damage = :ALLY_DAMAGE where clan_id = :CLAN_ID")
   @Override
   void setAllyDamage(@Bind("CLAN_ID") String var1, @Bind("ALLY_DAMAGE") boolean var2);

   @SqlUpdate("update clans set glow = :GLOW where clan_id = :CLAN_ID")
   @Override
   void updateGlow(@Bind("CLAN_ID") String var1, @Bind("GLOW") boolean var2);

   @SqlUpdate("update clans set color = :COLOR where clan_id = :CLAN_ID")
   @Override
   void updateColor(@Bind("CLAN_ID") String var1, @Bind("COLOR") String var2);

   @SqlQuery("select name from clans")
   @Override
   Collection<String> getAllClanNames();

   @SqlUpdate("SELECT 1")
   @Override
   void updateConcatLength();

   @SqlUpdate("INSERT OR REPLACE INTO clan_homes (clan_id, home_name, home_location) VALUES (:CLAN_ID, :HOME_NAME, :LOCATION)")
   @Override
   void addHome(@Bind("CLAN_ID") String var1, @Bind("HOME_NAME") String var2, @Bind("LOCATION") String var3);

   @SqlUpdate("delete from clan_homes where clan_id = :CLAN_ID and home_name = :HOME_NAME")
   @Override
   void delHome(@Bind("CLAN_ID") String var1, @Bind("HOME_NAME") String var2);

   @SqlQuery("select * from clan_members where member_id = ? limit 1")
   @RegisterConstructorMapper(PlayerEntry.class)
   @Override
   PlayerEntry getPlayer(String var1);

   @SqlUpdate("insert into clan_members(member_id, clan_id) values(:MEMBER_ID, :CLAN_ID) ON CONFLICT(member_id) DO UPDATE SET clan_id = :CLAN_ID, check_balance = true, withdraw_money = false, deposit_money = true, invite_members = false, kick_members = false, toggle_pvp_mode = false, change_clan_name = false, add_home_point = false, remove_home_point = false, use_inventory = false, toggle_member_permission = false, change_prefix = false, available_homes = '', color = null, glow = true, prefix = null")
   @Override
   void updateClan(@Bind("MEMBER_ID") String var1, @Bind("CLAN_ID") String var2);

   @SqlUpdate("INSERT INTO clan_members (member_id, clan_id) VALUES (:ID, :ID) ON CONFLICT(member_id) DO UPDATE SET clan_id = :ID")
   @Override
   void restoreOwnerMembership(@Bind("ID") String var1);

   @SqlUpdate("update clan_members set <PERMISSION> = :VALUE where member_id = :MEMBER_ID")
   @Override
   void updatePermission(@Bind("MEMBER_ID") String var1, @Define("PERMISSION") String var2, @Bind("VALUE") boolean var3);

   @SqlUpdate("update clan_members set available_homes = :HOMES where member_id = :MEMBER_ID")
   @Override
   void updateAvailableHomes(@Bind("MEMBER_ID") String var1, @Bind("HOMES") String var2);

   @SqlUpdate("update clan_members set color = :COLOR where member_id = :MEMBER_ID")
   @Override
   void updatePlayerColor(@Bind("MEMBER_ID") String var1, @Bind("COLOR") String var2);

   @SqlQuery("select color from clan_members where member_id = :MEMBER_ID")
   @Override
   String getColor(@Bind("MEMBER_ID") String var1);

   @SqlUpdate("update clan_members set glow = :GLOW where member_id = :MEMBER_ID")
   @Override
   void updatePlayerGlow(@Bind("MEMBER_ID") String var1, @Bind("GLOW") boolean var2);

   @SqlQuery("select glow from clan_members where member_id = :MEMBER_ID")
   @Override
   boolean isGlow(@Bind("MEMBER_ID") String var1);

   @SqlUpdate("update clan_members set prefix = :PREFIX where member_id = :MEMBER_ID")
   @Override
   void updatePrefix(@Bind("MEMBER_ID") String var1, @Bind("PREFIX") String var2);

   @SqlQuery("select prefix from clan_members where member_id = :MEMBER_ID")
   @Override
   String getPrefix(@Bind("MEMBER_ID") String var1);
}
