package Controllers;

import Services.OwnersService;
import Models.Kitties;
import Models.Owners;
import Exceptions.ServiceException;
import DaoImpl.OwnersDaoImpl;
import Hibernate.HibernateSessionFactoryUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class OwnersController {
    private final OwnersService ownersService = new OwnersService(
            new OwnersDaoImpl(HibernateSessionFactoryUtil.getSessionFactory())
    );

    public Owners create(String name, LocalDate date) {
        try {
            return ownersService.create(name, date);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to create owner", e);
        }
    }

    public Owners getById(long id) {
        try {
            return ownersService.getById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get owner by id", e);
        }
    }

    public List<Owners> getAll() {
        try {
            return ownersService.getAll();
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get all owners", e);
        }
    }

    public void delete(long id) {
        try {
            ownersService.deleteById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to delete owner", e);
        }
    }

    public Set<Kitties> getOwnerKitties(long ownerId) {
        try {
            return ownersService.findAllKittiesByOwnerId(ownerId);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get owner's kitties", e);
        }
    }

    public void addKittyToOwner(long ownerId, Kitties kitty) {
        try {
            Owners owner = ownersService.getById(ownerId);
            ownersService.addKittyToOwner(owner, kitty);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to add kitty to owner", e);
        }
    }
}