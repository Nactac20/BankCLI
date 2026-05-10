package DaoImpl;

import Dao.FriendshipDao;
import Models.Friendship;
import Exceptions.DaoException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class FriendshipDaoImpl implements FriendshipDao {
    private final SessionFactory sessionFactory;

    public FriendshipDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Friendship save(Friendship entity) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to save friendship", e);
        }
    }

    @Override
    public void deleteById(long id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Friendship friendship = session.get(Friendship.class, id);
            if (friendship != null) {
                session.remove(friendship);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to delete friendship by id", e);
        }
    }

    @Override
    public void deleteByEntity(Friendship entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.createNativeQuery("TRUNCATE TABLE friendships RESTART IDENTITY CASCADE")
                    .executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to truncate friendships table", e);
        }
    }

    @Override
    public Friendship update(Friendship entity) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Friendship updated = (Friendship) session.merge(entity);
            tx.commit();
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to update friendship", e);
        }
    }

    @Override
    public Friendship getById(long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Friendship.class, id);
        } catch (Exception e) {
            throw new DaoException("Failed to get friendship by id", e);
        }
    }

    @Override
    public List<Friendship> getAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Friendship", Friendship.class).getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to get all friendships", e);
        }
    }

    @Override
    public void removeFriendship(long kittiesId, long friendId) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Query<?> query = session.createQuery(
                    "DELETE FROM Friendship WHERE " +
                            "(kitties.id = :kittiesId AND friend.id = :friendId) OR " +
                            "(kitties.id = :friendId AND friend.id = :kittiesId)");
            query.setParameter("kittiesId", kittiesId);
            query.setParameter("friendId", friendId);
            query.executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to remove friendship", e);
        }
    }

    @Override
    public boolean friendshipExists(long kittiesId, long friendId) {
        try (Session session = sessionFactory.openSession()) {
            Query<Long> query = session.createQuery(
                    "SELECT COUNT(f) FROM Friendship f WHERE " +
                            "(f.kitties.id = :kittiesId AND f.friend.id = :friendId) OR " +
                            "(f.kitties.id = :friendId AND f.friend.id = :kittiesId)",
                    Long.class);
            query.setParameter("kittiesId", kittiesId);
            query.setParameter("friendId", friendId);
            return query.uniqueResult() > 0;
        } catch (Exception e) {
            throw new DaoException("Failed to check friendship existence", e);
        }
    }
}