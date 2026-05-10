package DaoImpl;

import Dao.OwnersDao;
import Models.Kitties;
import Models.Owners;
import Exceptions.DaoException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Set;

public class OwnersDaoImpl implements OwnersDao {
    private final SessionFactory sessionFactory;

    public OwnersDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Owners save(Owners entity) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to save owner", e);
        } finally {
            session.close();
        }
    }

    @Override
    public void deleteById(long id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Owners owner = session.get(Owners.class, id);
            if (owner != null) {
                session.remove(owner);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to delete owner by id", e);
        }
    }

    @Override
    public void deleteByEntity(Owners entity) {
        deleteById(entity.getId());
    }

    @Override
    public void deleteAll() {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.createNativeQuery("TRUNCATE TABLE owners RESTART IDENTITY CASCADE")
                    .executeUpdate();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to truncate owners table", e);
        }
    }

    @Override
    public Owners update(Owners entity) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Owners updated = (Owners) session.merge(entity);
            tx.commit();
            return updated;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new DaoException("Failed to update owner", e);
        }
    }

    @Override
    public Owners getById(long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Owners.class, id);
        } catch (Exception e) {
            throw new DaoException("Failed to get owner by id", e);
        }
    }

    @Override
    public List<Owners> getAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Owners", Owners.class).getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to get all owners", e);
        }
    }

    @Override
    public List<Owners> findByName(String name) {
        try (Session session = sessionFactory.openSession()) {
            Query<Owners> query = session.createQuery(
                    "FROM Owners WHERE name = :name", Owners.class);
            query.setParameter("name", name);
            return query.getResultList();
        } catch (Exception e) {
            throw new DaoException("Failed to find owners by name", e);
        }
    }

    @Override
    public Set<Kitties> findAllKittiesByOwnerId(long ownerId) {
        try (Session session = sessionFactory.openSession()) {
            Owners owner = session.get(Owners.class, ownerId);
            if (owner != null) {
                owner.getKitties().size();
                return owner.getKitties();
            }
            return java.util.Set.of();
        } catch (Exception e) {
            throw new DaoException("Failed to find owner's kitties", e);
        }
    }
}