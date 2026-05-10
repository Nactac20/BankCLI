package Main;

import Controllers.FriendshipController;
import Controllers.OwnersController;
import Controllers.KittiesController;
import Dao.FriendshipDao;
import Dao.OwnersDao;
import Dao.KittiesDao;
import DaoImpl.FriendshipDaoImpl;
import DaoImpl.OwnersDaoImpl;
import DaoImpl.KittiesDaoImpl;
import Models.*;
import org.hibernate.SessionFactory;
import Hibernate.HibernateSessionFactoryUtil;
import Services.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Owners class loader: " + Owners.class.getClassLoader());
        System.out.println("Owners class location: " + Owners.class.getProtectionDomain().getCodeSource().getLocation());
        System.out.println("Hibernate version: " + org.hibernate.Version.getVersionString());

        SessionFactory sessionFactory = HibernateSessionFactoryUtil.getSessionFactory();

        KittiesDao kittiesDao = new KittiesDaoImpl(sessionFactory);
        FriendshipDao friendshipDao = new FriendshipDaoImpl(sessionFactory);
        OwnersDao ownersDao = new OwnersDaoImpl(sessionFactory);

        KittiesService kittiesService = new KittiesService(kittiesDao);
        FriendshipService friendshipService = new FriendshipService(friendshipDao);
        OwnersService ownersService = new OwnersService(ownersDao);

        KittiesController kittiesController = new KittiesController();
        FriendshipController friendshipController = new FriendshipController();
        OwnersController ownersController = new OwnersController();


        Owners owner1;
        owner1 = ownersController.create("Иван Иванов",LocalDate.of(1999, 7, 10));
        System.out.println("Создан владелец с ID: " + owner1.getId());

        Owners owner2;
        owner2 = ownersController.create("Николай Иванов",LocalDate.of(1999, 7, 10));
        System.out.println("Создан владелец с ID: " + owner2.getId());

        Kitties kitty1 = kittiesController.create("Барс",
                Date.valueOf(LocalDate.of(2019, 7, 10)),
                Breed.SIAMESE, Color.WHITE);

        Kitties kitty2 = kittiesController.create("Мурзик",
                Date.valueOf(LocalDate.of(2019, 7, 10)),
                Breed.SIAMESE, Color.WHITE);


        kitty1.setOwner(owner1);
        System.out.println("Назначен владелец для котика: " + kitty1.getName());

        kitty2.setOwner(owner2);
        System.out.println("Назначен владелец для котика: " + kitty2.getName());

        Friendship friendship = new Friendship(kitty1, kitty2);
        friendship.setFriend(kitty2);

        System.out.println("Создана дружба между: " + kitty1.getName() + " и " + kitty2.getName());

        boolean areFriends = friendshipController.friendshipExists(kitty1.getId(), kitty2.getId());
        System.out.println("Являются ли друзьями: " + areFriends);

        List<Friendship> kitty1Friends = friendshipController.getAll();
        System.out.println("все друзья: " + kitty1Friends.size());

    }
}