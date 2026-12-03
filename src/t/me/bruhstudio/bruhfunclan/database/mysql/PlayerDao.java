package t.me.bruhstudio.bruhfunclan.database.mysql;

import me.arial.argument.UUIDArgumentFactory;
import org.jdbi.v3.sqlobject.config.RegisterArgumentFactory;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.Define;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import t.me.bruhstudio.bruhfunclan.database.entity.PlayerEntry;

@RegisterArgumentFactory(UUIDArgumentFactory.class)
public interface PlayerDao {
   @SqlQuery("select * from clan_members where member_id = ? limit 1")
   @RegisterConstructorMapper(PlayerEntry.class)
   PlayerEntry getPlayer(String var1);

   @SqlUpdate("insert into clan_members(member_id, clan_id) values(:MEMBER_ID, :CLAN_ID) on duplicate key update clan_id = :CLAN_ID, check_balance = true, withdraw_money = false, deposit_money = true, invite_members = false, kick_members = false, toggle_pvp_mode = false, change_clan_name = false, add_home_point = false, remove_home_point = false, use_inventory = false, toggle_member_permission = false, change_prefix = false, available_homes = '', color = null, glow = true, prefix = null")
   void updateClan(@Bind("MEMBER_ID") String var1, @Bind("CLAN_ID") String var2);

   @SqlUpdate("update clan_members set <PERMISSION> = :VALUE where member_id = :MEMBER_ID")
   void updatePermission(@Bind("MEMBER_ID") String var1, @Define("PERMISSION") String var2, @Bind("VALUE") boolean var3);

   @SqlUpdate("update clan_members set available_homes = :HOMES where member_id = :MEMBER_ID")
   void updateAvailableHomes(@Bind("MEMBER_ID") String var1, @Bind("HOMES") String var2);

   @SqlUpdate("update clan_members set color = :COLOR where member_id = :MEMBER_ID")
   void updateColor(@Bind("MEMBER_ID") String var1, @Bind("COLOR") String var2);

   @SqlQuery("select color from clan_members where member_id = :MEMBER_ID")
   String getColor(@Bind("MEMBER_ID") String var1);

   @SqlUpdate("update clan_members set glow = :GLOW where member_id = :MEMBER_ID")
   void updateGlow(@Bind("MEMBER_ID") String var1, @Bind("GLOW") boolean var2);

   @SqlQuery("select glow from clan_members where member_id = :MEMBER_ID")
   boolean isGlow(@Bind("MEMBER_ID") String var1);

   @SqlUpdate("update clan_members set prefix = :PREFIX where member_id = :MEMBER_ID")
   void updatePrefix(@Bind("MEMBER_ID") String var1, @Bind("PREFIX") String var2);

   @SqlQuery("select prefix from clan_members where member_id = :MEMBER_ID")
   String getPrefix(@Bind("MEMBER_ID") String var1);
}
