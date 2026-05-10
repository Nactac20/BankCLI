package Services;

import Dao.KittiesDao;
import Models.Breed;
import Models.Color;
import Models.Kitties;
import Exceptions.ServiceException;

import java.sql.Date;
import java.util.List;
import java.util.Set;

public class KittiesService {
    private final KittiesDao kittiesDao;

    public Kitties create(String name, Date birthDate, Breed breed, Color color) {
        if (name == null || name.isBlank() || birthDate == null || breed == null || color == null) {
            throw new IllegalArgumentException("Kitties cannot be empty");
        }

        Kitties kitties = new Kitties(name, birthDate, breed, color);
        return kittiesDao.save(kitties);
    }

    public KittiesService(KittiesDao kittiesDao) {
        this.kittiesDao = kittiesDao;
    }

    public Kitties save(Kitties kitty) {
        try {
            return kittiesDao.save(kitty);
        } catch (Exception e) {
            throw new ServiceException("Failed to save kitty", e);
        }
    }

    public void deleteById(long id) {
        try {
            kittiesDao.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete kitty by id", e);
        }
    }

    public void delete(Kitties kitty) {
        try {
            kittiesDao.deleteByEntity(kitty);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete kitty", e);
        }
    }

    public void deleteAll() {
        try {
            kittiesDao.deleteAll();
        } catch (Exception e) {
            throw new ServiceException("Failed to delete all kitties", e);
        }
    }

    public Kitties update(Kitties kitty) {
        try {
            return kittiesDao.update(kitty);
        } catch (Exception e) {
            throw new ServiceException("Failed to update kitty", e);
        }
    }

    public Kitties getById(long id) {
        try {
            return kittiesDao.getById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to get kitty by id", e);
        }
    }

    public List<Kitties> getAll() {
        try {
            return kittiesDao.getAll();
        } catch (Exception e) {
            throw new ServiceException("Failed to get all kitties", e);
        }
    }

    public List<Kitties> findByName(String name) {
        try {
            return kittiesDao.findByName(name);
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitties by name", e);
        }
    }

    public List<Kitties> findByBreed(String breed) {
        try {
            return kittiesDao.findByBreed(breed);
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitties by breed", e);
        }
    }

    public List<Kitties> findByColor(String color) {
        try {
            return kittiesDao.findByColor(color);
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitties by color", e);
        }
    }

    public Set<Kitties> findFriends(long kittiesId) {
        try {
            return kittiesDao.findFriends(kittiesId);
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitty friends", e);
        }
    }

    public List<Kitties> findByOwnerId(long ownerId) {
        try {
            return kittiesDao.findByOwnerId(ownerId);
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitties by owner", e);
        }
    }
}