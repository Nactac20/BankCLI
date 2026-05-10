package Controllers;

import Models.Breed;
import Models.Color;
import Services.KittiesService;
import Models.Kitties;
import DaoImpl.KittiesDaoImpl;
import Hibernate.HibernateSessionFactoryUtil;
import Exceptions.ServiceException;

import java.sql.Date;
import java.util.List;
import java.util.Set;

public class KittiesController {
    private final KittiesService kittiesService = new KittiesService(
            new KittiesDaoImpl(HibernateSessionFactoryUtil.getSessionFactory())
    );

    public Kitties create(String name, Date birthDate, Breed breed, Color color) {
        try {
            return kittiesService.create(name, birthDate, breed, color);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to create kitty", e);
        }
    }

    public Kitties getById(long id) {
        try {
            return kittiesService.getById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get kitty by id", e);
        }
    }

    public List<Kitties> getAll() {
        try {
            return kittiesService.getAll();
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get all kitties", e);
        }
    }

    public void delete(long id) {
        try {
            kittiesService.deleteById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to delete kitty", e);
        }
    }

    public List<Kitties> findByName(String name) {
        try {
            return kittiesService.findByName(name);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitties by name", e);
        }
    }

    public Set<Kitties> findFriends(long kittiesId) {
        try {
            return kittiesService.findFriends(kittiesId);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to find kitty friends", e);
        }
    }

}