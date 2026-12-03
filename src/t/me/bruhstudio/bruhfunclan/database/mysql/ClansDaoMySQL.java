package t.me.bruhstudio.bruhfunclan.database.mysql;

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
public interface ClansDaoMySQL extends ClansDao {
   @SqlQuery("SELECT c.clan_id, c.name, c.balance, c.exp, c.ally_damage, c.glow, c.color, (SELECT group_concat(DISTINCT home_name, ' ', home_location) from clan_homes where clan_id = c.clan_id) AS homes, (SELECT group_concat(DISTINCT member_id) from clan_members where clan_id = c.clan_id) AS members, (SELECT group_concat(DISTINCT slot, ' ', item) from clan_inventory where clan_id = c.clan_id) AS inventory FROM clans AS c WHERE c.clan_id = :ID")
   @RegisterConstructorMapper(ClanEntry.class)
   @Override
   ClanEntry getClan(@Bind("ID") String var1);

   @SqlQuery("SELECT clan_id FROM clans WHERE name = :ID")
   @Override
   String getClanOwnerByName(@Bind("ID") String var1);

   @SqlQuery("select exists(select * from clans where clan_id  = ?)")
   @Override
   boolean clanExists(String var1);

   @SqlUpdate("insert into clans (clan_id, name, balance, exp, ally_damage, glow, color) values(:ID, :name, 0, 0, 0, false, null) on duplicate key update clan_id = :ID")
   @Override
   void createClan(@Bind("ID") String var1, @Bind("name") String var2);

   @SqlUpdate("DELETE c, h, i FROM clans AS c LEFT JOIN clan_homes AS h ON c.clan_id = h.clan_id LEFT JOIN clan_inventory AS i ON c.clan_id = i.clan_id WHERE c.clan_id = :ID")
   @Override
   void deleteClan(@Bind("ID") String var1);

   @Override
   void deleteClanHomes(String var1);

   @Override
   void deleteClanInventory(String var1);

   @SqlUpdate("insert into clan_inventory values(:ID, :Slot, :Item) on duplicate key update item = :Item")
   @Override
   void setItem(@Bind("ID") String var1, @Bind("Slot") int var2, @Bind("Item") String var3);

   @SqlQuery("SET @row_number = 0; SELECT (@row_number := @row_number + 1) AS top, name, clan_id, exp FROM clans ORDER BY exp DESC")
   @RegisterConstructorMapper(TopEntry.class)
   @Override
   Collection<TopEntry> getTop();

   @SqlQuery("SET @row_number = 0; SELECT t.top, t.name, t.clan_id, t.exp FROM ( SELECT (@row_number := @row_number + 1) AS top, name, clan_id, exp FROM clans ORDER BY exp DESC) AS t WHERE t.clan_id = ?")
   @RegisterConstructorMapper(TopEntry.class)
   @Override
   TopEntry getTop(String var1);

   @SqlQuery("SET @row_number = 0; SELECT t.top, t.name, t.clan_id, t.exp FROM ( SELECT (@row_number := @row_number + 1) AS top, name, clan_id, exp FROM clans ORDER BY exp DESC) AS t WHERE t.top = ?")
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

   @SqlUpdate("SET SESSION group_concat_max_len = 1000000")
   @Override
   void updateConcatLength();

   @SqlUpdate("insert into clan_homes values(:CLAN_ID, :HOME_NAME, :LOCATION) on duplicate key update home_location = :LOCATION")
   @Override
   void addHome(@Bind("CLAN_ID") String var1, @Bind("HOME_NAME") String var2, @Bind("LOCATION") String var3);

   @SqlUpdate("delete from clan_homes where clan_id = :CLAN_ID and home_name = :HOME_NAME")
   @Override
   void delHome(@Bind("CLAN_ID") String var1, @Bind("HOME_NAME") String var2);

   @SqlQuery("select * from clan_members where member_id = ? limit 1")
   @RegisterConstructorMapper(PlayerEntry.class)
   @Override
   PlayerEntry getPlayer(String var1);

   @SqlUpdate("insert into clan_members(member_id, clan_id) values(:MEMBER_ID, :CLAN_ID) on duplicate key update clan_id = :CLAN_ID, check_balance = true, withdraw_money = false, deposit_money = true, invite_members = false, kick_members = false, toggle_pvp_mode = false, change_clan_name = false, add_home_point = false, remove_home_point = false, use_inventory = false, toggle_member_permission = false, change_prefix = false, available_homes = '', color = null, glow = true, prefix = null")
   @Override
   void updateClan(@Bind("MEMBER_ID") String var1, @Bind("CLAN_ID") String var2);

   @SqlUpdate("INSERT INTO clan_members (member_id, clan_id) VALUES (:ID, :ID) ON DUPLICATE KEY UPDATE clan_id = :ID")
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
