package Controllers;

import Services.FriendshipService;
import DaoImpl.FriendshipDaoImpl;
import Hibernate.HibernateSessionFactoryUtil;
import Models.Friendship;
import Exceptions.ServiceException;
import java.util.List;

public class FriendshipController {
    private final FriendshipService friendshipService = new FriendshipService(
            new FriendshipDaoImpl(HibernateSessionFactoryUtil.getSessionFactory())
    );

    public Friendship create(Friendship friendship) {
        try {
            return friendshipService.save(friendship);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to create friendship", e);
        }
    }

    public Friendship getById(long id) {
        try {
            return friendshipService.getById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get friendship by id", e);
        }
    }

    public List<Friendship> getAll() {
        try {
            return friendshipService.getAll();
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to get all friendships", e);
        }
    }

    public void delete(long id) {
        try {
            friendshipService.deleteById(id);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to delete friendship", e);
        }
    }

    public void removeFriendship(long kittiesId, long friendId) {
        try {
            friendshipService.removeFriendship(kittiesId, friendId);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to remove friendship", e);
        }
    }

    public boolean friendshipExists(long kittiesId, long friendId) {
        try {
            return friendshipService.friendshipExists(kittiesId, friendId);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Failed to check friendship existence", e);
        }
    }
}