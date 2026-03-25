package shtms.util;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility class for database connections using JNDI DataSource.
 */
public final class DatabaseUtil {
    private static final Logger LOGGER = Logger.getLogger(DatabaseUtil.class.getName());
    //private static final String JNDI_LOOKUP = "java:comp/env/jdbc/shtms";
    private static final String JNDI_LOOKUP = "jdbc/shtms"; // no java:comp/env prefix

    private DatabaseUtil() {}

    /**
     * Obtains a connection from the configured DataSource.
     *
     * @return Connection object
     * @throws SQLException if a database access error occurs
     * @throws NamingException if the JNDI name cannot be found
     */
    public static Connection getConnection() throws SQLException, NamingException {
        try {
            InitialContext ctx = new InitialContext();
            DataSource ds = (DataSource) ctx.lookup("java:comp/env/jdbc/shtms");
            return ds.getConnection();
        } catch (NamingException e) {
            LOGGER.log(Level.SEVERE, "JNDI DataSource lookup failed: " + JNDI_LOOKUP, e);
            throw e;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to obtain database connection", e);
            throw e;
        }
    }
}