package t.me.bruhstudio.sqlopt;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Statement;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class SqlPragmaHelper {
   private static final Set<Connection> TUNED_CONNS = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private static final Set<String> WAL_URLS = ConcurrentHashMap.newKeySet();

   private SqlPragmaHelper() {
   }

   public static Connection tune(Connection var0) {
      if (var0 == null) {
         return null;
      } else if (TUNED_CONNS.contains(var0)) {
         return var0;
      } else {
         try {
            DatabaseMetaData var1 = var0.getMetaData();
            String var2 = var1 != null ? var1.getURL() : null;
            if (var2 != null && var2.startsWith("jdbc:sqlite:")) {
               try (Statement var3 = var0.createStatement()) {
                  if (WAL_URLS.add(var2)) {
                     try {
                        var3.execute("PRAGMA journal_mode=WAL;");
                     } catch (Throwable var13) {
                     }
                  }

                  try {
                     var3.execute("PRAGMA synchronous=NORMAL;");
                  } catch (Throwable var12) {
                  }

                  try {
                     var3.execute("PRAGMA temp_store=FILE;");
                  } catch (Throwable var11) {
                  }

                  try {
                     var3.execute("PRAGMA mmap_size=0;");
                  } catch (Throwable var10) {
                  }

                  try {
                     var3.execute("PRAGMA busy_timeout=5000;");
                  } catch (Throwable var9) {
                  }

                  try {
                     var3.execute("PRAGMA cache_size=-512;");
                  } catch (Throwable var8) {
                  }

                  try {
                     var3.execute("PRAGMA journal_size_limit=1048576;");
                  } catch (Throwable var7) {
                  }
               }
            }

            TUNED_CONNS.add(var0);
         } catch (Throwable var15) {
         }

         return var0;
      }
   }
}
