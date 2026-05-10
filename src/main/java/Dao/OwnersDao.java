package Dao;

import Models.Owners;
import Models.Kitties;
import java.util.List;
import java.util.Set;

public interface OwnersDao {
    Owners save(Owners entity);
    void deleteById(long id);
    void deleteByEntity(Owners entity);
    void deleteAll();
    Owners update(Owners entity);
    Owners getById(long id);
    List<Owners> getAll();

    List<Owners> findByName(String name);
    Set<Kitties> findAllKittiesByOwnerId(long ownerId);
}