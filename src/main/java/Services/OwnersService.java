package Services;

import Dao.OwnersDao;
import Models.Kitties;
import Models.Owners;
import Exceptions.ServiceException;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class OwnersService {
    private final OwnersDao ownersDao;

    public OwnersService(OwnersDao ownersDao) {
        this.ownersDao = ownersDao;
    }

    public Owners create(String name, LocalDate date) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be empty");
        }

        Owners owner = new Owners(name, date);
        return ownersDao.save(owner);
    }

    public Owners save(Owners owner) {
        try {
            return ownersDao.save(owner);
        } catch (Exception e) {
            throw new ServiceException("Failed to save owner", e);
        }
    }

    public void deleteById(long id) {
        try {
            ownersDao.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete owner by id", e);
        }
    }

    public void delete(Owners owner) {
        try {
            ownersDao.deleteByEntity(owner);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete owner", e);
        }
    }

    public void deleteAll() {
        try {
            ownersDao.deleteAll();
        } catch (Exception e) {
            throw new ServiceException("Failed to delete all owners", e);
        }
    }

    public Owners update(Owners owner) {
        try {
            return ownersDao.update(owner);
        } catch (Exception e) {
            throw new ServiceException("Failed to update owner", e);
        }
    }

    public Owners getById(long id) {
        try {
            return ownersDao.getById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to get owner by id", e);
        }
    }

    public List<Owners> getAll() {
        try {
            return ownersDao.getAll();
        } catch (Exception e) {
            throw new ServiceException("Failed to get all owners", e);
        }
    }

    public List<Owners> findByName(String name) {
        try {
            return ownersDao.findByName(name);
        } catch (Exception e) {
            throw new ServiceException("Failed to find owners by name", e);
        }
    }

    public Set<Kitties> findAllKittiesByOwnerId(long ownerId) {
        try {
            return ownersDao.findAllKittiesByOwnerId(ownerId);
        } catch (Exception e) {
            throw new ServiceException("Failed to find owner's kitties", e);
        }
    }

    public void addKittyToOwner(Owners owner, Kitties kitty) {
        try {
            owner.addKitty(kitty);
            ownersDao.update(owner);
        } catch (Exception e) {
            throw new ServiceException("Failed to add kitty to owner", e);
        }
    }

    public void removeKittyFromOwner(Owners owner, Kitties kitty) {
        try {
            owner.removeKitty(kitty);
            ownersDao.update(owner);
        } catch (Exception e) {
            throw new ServiceException("Failed to remove kitty from owner", e);
        }
    }
}