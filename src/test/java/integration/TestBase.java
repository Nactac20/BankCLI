package integration;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.testcontainers.containers.PostgreSQLContainer;
import java.io.IOException;
import java.net.Socket;

public abstract class TestBase {
    protected static SessionFactory sessionFactory;
    protected static PostgreSQLContainer<?> postgres;
    private static final boolean USE_DOCKER = Boolean.parseBoolean(
            System.getProperty("use.docker", "true"));

    static {
        try {
            Configuration config = new Configuration().configure();

            if (USE_DOCKER) {
                startPostgresContainer();
                overrideConfigForDocker(config);
                System.out.println("Using Docker Testcontainers");
            } else {
                if (!isLocalDbAvailable(config)) {
                    System.err.println("Local DB not available, falling back to Docker");
                    startPostgresContainer();
                    overrideConfigForDocker(config);
                } else {
                    System.out.println("Using local PostgreSQL");
                }
            }

            config.setProperty("hibernate.hbm2ddl.auto", "create-drop")
                    .addAnnotatedClass(Models.Kitties.class)
                    .addAnnotatedClass(Models.Owners.class)
                    .addAnnotatedClass(Models.Friendship.class);

            sessionFactory = config.buildSessionFactory();

        } catch (Exception e) {
            System.err.println("Failed to initialize TestBase: " + e.getMessage());
            throw new RuntimeException("TestBase initialization failed", e);
        }
    }

    private static void startPostgresContainer() {
        postgres = new PostgreSQLContainer<>("postgres:13-alpine")
                .withDatabaseName("fluffy_city")
                .withUsername("postgres")
                .withPassword("12345")
                .withExposedPorts(5432);
        postgres.start();
    }

    private static void overrideConfigForDocker(Configuration config) {
        config.setProperty("hibernate.connection.url", postgres.getJdbcUrl())
                .setProperty("hibernate.connection.username", postgres.getUsername())
                .setProperty("hibernate.connection.password", postgres.getPassword());
    }

    private static boolean isLocalDbAvailable(Configuration config) {
        String url = config.getProperty("hibernate.connection.url");
        String host = url.split(":")[2].substring(2); // localhost
        int port = Integer.parseInt(url.split(":")[3].split("/")[0]); // 6432

        try (Socket s = new Socket(host, port)) {
            return true;
        } catch (IOException e) {
            System.err.println("Cannot connect to local DB at " + host + ":" + port);
            return false;
        }
    }
}