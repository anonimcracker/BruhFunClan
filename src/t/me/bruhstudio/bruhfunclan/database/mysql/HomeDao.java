package t.me.bruhstudio.bruhfunclan.database.mysql;

import me.arial.argument.UUIDArgumentFactory;
import org.jdbi.v3.sqlobject.config.RegisterArgumentFactory;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

@RegisterArgumentFactory(UUIDArgumentFactory.class)
public interface HomeDao {
   @SqlUpdate("insert into clan_homes values(:CLAN_ID, :HOME_NAME, :LOCATION) on duplicate key update home_location = :LOCATION")
   void addHome(@Bind("CLAN_ID") String var1, @Bind("HOME_NAME") String var2, @Bind("LOCATION") String var3);

   @SqlUpdate("delete from clan_homes where clan_id = :CLAN_ID and home_name = :HOME_NAME")
   void delHome(@Bind("CLAN_ID") String var1, @Bind("HOME_NAME") String var2);
}
