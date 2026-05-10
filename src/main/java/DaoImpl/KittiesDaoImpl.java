package DaoImpl;

import Dao.KittiesDao;
import Models.Breed;
import Models.Color;
import Models.Friendship;
import Models.Kitties;
import Exceptions.DaoException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Set;

public class KittiesDaoImpl implements KittiesDao {
    private final SessionFactory sessionFactory;

    public KittiesDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Kitties save(Kitties entity) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to save kitty", e);
        } finally {
            session.close();
        }
    }

    @Override
    public void deleteById(long id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Kitties kitty = session.get(Kitties.class, id);
            if (kitty != null) {
                session.remove(kitty);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to delete kitty by id", e);
        }
    }

    @Override
    public void deleteByEntity(Kitties entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.createNativeQuery("TRUNCATE TABLE kitties RESTART IDENTITY CASCADE")
                    .executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to truncate kitties table", e);
        }
    }

    @Override
    public Kitties update(Kitties entity) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Kitties updated = (Kitties) session.merge(entity);
            tx.commit();
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to update kitty", e);
        }
    }

    @Override
    public Kitties getById(long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Kitties.class, id);
        } catch (Exception e) {
            throw new DaoException("Failed to get kitty by id", e);
        }
    }

    @Override
    public List<Kitties> getAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Kitties", Kitties.class).getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to get all kitties", e);
        }
    }

    @Override
    public List<Kitties> findByName(String name) {
        try (Session session = sessionFactory.openSession()) {
            Query<Kitties> query = session.createQuery(
                    "FROM Kitties WHERE name = :name", Kitties.class);
            query.setParameter("name", name);
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to find kitties by name", e);
        }
    }

    @Override
    public List<Kitties> findByBreed(String breed) {
        try (Session session = sessionFactory.openSession()) {
            Query<Kitties> query = session.createQuery(
                    "FROM Kitties WHERE breed = :breed", Kitties.class);
            query.setParameter("breed", Breed.valueOf(breed.toUpperCase()));
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to find kitties by breed", e);
        }
    }

    @Override
    public List<Kitties> findByColor(String color) {
        try (Session session = sessionFactory.openSession()) {
            Query<Kitties> query = session.createQuery(
                    "FROM Kitties WHERE color = :color", Kitties.class);
            query.setParameter("color", Color.valueOf(color.toUpperCase()));
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to find kitties by color", e);
        }
    }

    @Override
    public Set<Kitties> findFriends(long kittiesId) {
        try (Session session = sessionFactory.openSession()) {
            Kitties kitty = session.get(Kitties.class, kittiesId);
            if (kitty != null) {
                // Initialize friends collection
                kitty.getFriendships().size();
                Set<Kitties> friends = new java.util.HashSet<>();
                for (Friendship friendship : kitty.getFriendships()) {
                    friends.add(friendship.getFriend());
                }
                return friends;
            }
            return java.util.Set.of();
        } catch (Exception e) {
            throw new DaoException("Failed to find kitty friends", e);
        }
    }

    @Override
    public List<Kitties> findByOwnerId(long ownerId) {
        try (Session session = sessionFactory.openSession()) {
            Query<Kitties> query = session.createQuery(
                    "FROM Kitties WHERE owner.id = :ownerId", Kitties.class);
            query.setParameter("ownerId", ownerId);
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to find kitties by owner", e);
        }
    }
}