package Dao;

import Models.Friendship;
import java.util.List;

public interface FriendshipDao {
    Friendship save(Friendship entity);
    void deleteById(long id);
    void deleteByEntity(Friendship entity);
    void deleteAll();
    Friendship update(Friendship entity);
    Friendship getById(long id);
    List<Friendship> getAll();

    void removeFriendship(long kittiesId, long friendId);
    boolean friendshipExists(long kittiesId, long friendId);
}