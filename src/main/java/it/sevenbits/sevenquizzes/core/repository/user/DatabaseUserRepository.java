package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.User;
import org.springframework.jdbc.IncorrectResultSetColumnCountException;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database user repository
 */
public class DatabaseUserRepository implements IDatabaseUserRepository {
    private final JdbcOperations jdbcOperations;
    /**
     * Default constructor
     * @param jdbcOperations jdbc operations
     */
    public DatabaseUserRepository(final JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }

    @Override
    public User findUserByUsername(final String username) {
        Map<String, Object> rawUser;
        String sqlUser = "SELECT username, password FROM users u WHERE u.enabled = true AND u.username = ?";
        try {
            rawUser = jdbcOperations.queryForMap(sqlUser, username);
        } catch (IncorrectResultSetColumnCountException e) {
            return  null;
        }

        String sqlRoles = "SELECT username, role FROM user_roles WHERE username = ?";
        List<String> roles = new ArrayList<>();
        jdbcOperations.query(sqlRoles, resultSet -> {
            String role = resultSet.getString("role");
            roles.add(role);
        }, username);

        String password = String.valueOf(rawUser.get("password"));
        return new User(username, roles, password);
    }

    @Override
    public List<User> findAll() {
        HashMap<String, User> users = new HashMap<>();

        for (Map<String, Object> row : jdbcOperations.queryForList(
                "SELECT username, role FROM user_roles a" +
                        " WHERE EXISTS" +
                        " (SELECT * FROM users u WHERE" +
                        " u.username = a.username AND u.enabled = true)")) {

            String username = String.valueOf(row.get("username"));
            String newRole = String.valueOf(row.get("role"));
            User user = users.computeIfAbsent(username, name -> new User(name, new ArrayList<>()));
            List<String> roles = user.getRoles();
            roles.add(newRole);
        }

        return new ArrayList<>(users.values());
    }
}
