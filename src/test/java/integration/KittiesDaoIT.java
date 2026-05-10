package integration;

import DaoImpl.KittiesDaoImpl;
import Models.Kitties;
import Models.Breed;
import Models.Color;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.Date;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class KittiesDaoIT extends TestBase {
    private static KittiesDaoImpl kittiesDao;

    @BeforeAll
    public static void setUp() {
        kittiesDao = new KittiesDaoImpl(sessionFactory);
    }

    @Test
    public void testSaveGetAndDeleteKitty() {
        Kitties kitty = new Kitties("Fluffy", Date.valueOf(LocalDate.now()), Breed.BENGAL, Color.BLACK);
        Kitties saved = kittiesDao.save(kitty);
        assertNotNull(saved.getId(), "Kitty should have an ID after saving");

        Kitties found = kittiesDao.getById(saved.getId());
        assertEquals(saved.getName(), found.getName(), "Saved and retrieved kitty names should match");

        kittiesDao.deleteById(saved.getId());
        Kitties deleted = kittiesDao.getById(saved.getId());
        assertNull(deleted, "Kitty should be null after deletion");
    }

    @AfterAll
    public static void tearDown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
        if (postgres != null) {
            postgres.stop();
        }
    }
}