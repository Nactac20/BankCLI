package Services;

import Dao.FriendshipDao;
import Models.Friendship;
import Exceptions.ServiceException;
import java.util.List;

public class FriendshipService {
    private final FriendshipDao friendshipDao;

    public FriendshipService(FriendshipDao friendshipDao) {
        this.friendshipDao = friendshipDao;
    }

    public Friendship save(Friendship friendship) {
        try {
            return friendshipDao.save(friendship);
        } catch (Exception e) {
            throw new ServiceException("Failed to save friendship", e);
        }
    }

    public void deleteById(long id) {
        try {
            friendshipDao.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete friendship by id", e);
        }
    }

    public void delete(Friendship friendship) {
        try {
            friendshipDao.deleteByEntity(friendship);
        } catch (Exception e) {
            throw new ServiceException("Failed to delete friendship", e);
        }
    }

    public void deleteAll() {
        try {
            friendshipDao.deleteAll();
        } catch (Exception e) {
            throw new ServiceException("Failed to delete all friendships", e);
        }
    }

    public Friendship update(Friendship friendship) {
        try {
            return friendshipDao.update(friendship);
        } catch (Exception e) {
            throw new ServiceException("Failed to update friendship", e);
        }
    }

    public Friendship getById(long id) {
        try {
            return friendshipDao.getById(id);
        } catch (Exception e) {
            throw new ServiceException("Failed to get friendship by id", e);
        }
    }

    public List<Friendship> getAll() {
        try {
            return friendshipDao.getAll();
        } catch (Exception e) {
            throw new ServiceException("Failed to get all friendships", e);
        }
    }

    public void removeFriendship(long kittiesId, long friendId) {
        try {
            friendshipDao.removeFriendship(kittiesId, friendId);
        } catch (Exception e) {
            throw new ServiceException("Failed to remove friendship", e);
        }
    }

    public boolean friendshipExists(long kittiesId, long friendId) {
        try {
            return friendshipDao.friendshipExists(kittiesId, friendId);
        } catch (Exception e) {
            throw new ServiceException("Failed to check friendship existence", e);
        }
    }
}