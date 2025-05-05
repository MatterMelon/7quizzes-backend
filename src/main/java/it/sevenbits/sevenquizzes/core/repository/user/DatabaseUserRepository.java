package it.sevenbits.sevenquizzes.core.repository.user;

import it.sevenbits.sevenquizzes.core.model.Room;
import it.sevenbits.sevenquizzes.core.model.User;
import it.sevenbits.sevenquizzes.core.repository.security.IPasswordEncoder;
import it.sevenbits.sevenquizzes.web.model.RegistrationBody;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.IncorrectResultSetColumnCountException;
import org.springframework.jdbc.core.JdbcOperations;

import java.util.*;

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
    public User findUserById(final String id) {
        Map<String, Object> rawUser;
        String sqlUser = "SELECT username, email, password FROM users u WHERE u.enabled = true AND u.id = ?";
        try {
            rawUser = jdbcOperations.queryForMap(sqlUser, id);
        } catch (IncorrectResultSetColumnCountException e) {
            return  null;
        }

        String sqlRoles = "SELECT user_id, role FROM user_roles WHERE user_id = ?";
        List<String> roles = new ArrayList<>();
        jdbcOperations.query(sqlRoles, resultSet -> {
            String role = resultSet.getString("role");
            roles.add(role);
        }, id);

        String username = String.valueOf(rawUser.get("username"));
        String email = String.valueOf(rawUser.get("email"));
        String password = String.valueOf(rawUser.get("password"));
        return new User(id, username, email, roles, password);
    }

    @Override
    public User findUserByEmail(final String email) {
        Map<String, Object> rawUser;
        String sqlUser = "SELECT username, password, email, id FROM users u WHERE u.enabled = true AND u.email = ?";
        try {
            rawUser = jdbcOperations.queryForMap(sqlUser, email);
        } catch (IncorrectResultSetColumnCountException | EmptyResultDataAccessException e) {
            return  null;
        }

        String id = String.valueOf(rawUser.get("id"));

        String sqlRoles = "SELECT user_id, role FROM user_roles WHERE user_id = ?";
        List<String> roles = new ArrayList<>();
        jdbcOperations.query(sqlRoles, resultSet -> {
            String role = resultSet.getString("role");
            roles.add(role);
        }, id);

        String username = String.valueOf(rawUser.get("username"));
        String password = String.valueOf(rawUser.get("password"));
        return new User(id, username, email, roles, password);
    }

    @Override
    public List<User> findAll() {
        HashMap<String, User> users = new HashMap<>();

        List<Map<String, Object>> rows = jdbcOperations.queryForList(
                "SELECT u.id AS user_id, u.username, u.email, ur.role " +
                        "FROM users u " +
                        "JOIN user_roles ur ON u.id = ur.user_id " +
                        "WHERE u.enabled = true"
        );

        for (Map<String, Object> row : rows) {
            String userId = String.valueOf(row.get("user_id"));
            String email = String.valueOf(row.get("email"));
            String username = String.valueOf(row.get("username"));
            String role = String.valueOf(row.get("role"));

            User user = users.computeIfAbsent(userId, id -> new User(userId, username, email, new ArrayList<>()));
            user.getRoles().add(role);
        }

        return new ArrayList<>(users.values());
    }

    @Override
    public User createUser(final String username, final String password, final String email) {
        String id = UUID.randomUUID().toString();
        String sql = "INSERT INTO users (username, password, enabled, email, id) VALUES (?, ?, ?, ?, ?)";
        jdbcOperations.update(sql, username, password, true, email, id);
        return new User(id, username, email, new ArrayList<>());
    }

    @Override
    public void assignRole(final String id, final String role) {
        String sql = "INSERT INTO user_roles (user_id, role) values (?, ?)";
        jdbcOperations.update(sql, id, role);
    }
}
