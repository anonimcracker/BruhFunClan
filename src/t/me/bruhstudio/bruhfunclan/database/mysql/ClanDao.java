package t.me.bruhstudio.bruhfunclan.database.mysql;

import me.arial.argument.UUIDArgumentFactory;
import org.jdbi.v3.sqlobject.config.RegisterArgumentFactory;

@RegisterArgumentFactory(UUIDArgumentFactory.class)
public interface ClanDao {
}
