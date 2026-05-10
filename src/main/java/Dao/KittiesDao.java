package Dao;

import Models.Kitties;
import java.util.List;
import java.util.Set;

public interface KittiesDao {
    Kitties save(Kitties entity);
    void deleteById(long id);
    void deleteByEntity(Kitties entity);
    void deleteAll();
    Kitties update(Kitties entity);
    Kitties getById(long id);
    List<Kitties> getAll();

    List<Kitties> findByName(String name);
    List<Kitties> findByBreed(String breed);
    List<Kitties> findByColor(String color);
    Set<Kitties> findFriends(long kittiesId);
    List<Kitties> findByOwnerId(long ownerId);
}