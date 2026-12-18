package connection;

import java.sql.Connection;

/**
 * DBConnection
 */
public @interface DBConnection {

    Connection getConnection();

}
