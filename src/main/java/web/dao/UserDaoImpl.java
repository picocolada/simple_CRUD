package web.dao;

import org.springframework.stereotype.Repository;
import web.model.User;

import javax.persistence.*;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao{

    @PersistenceContext
    private EntityManager entityManager;


    // добавить пользователя
    @Override
    public void add(User user) {
        entityManager.persist(user);
    }

    //удалить пользователя
    @Override
    public void delete(Long id) {
        User user = entityManager.find(User.class, id);
        if (user != null) {
            entityManager.remove(user);
        }
    }

    //обновить данные пользователя
    @Override
    public void update(Long id, String firstName, String lastName, String email) {
        User user = entityManager.find(User.class, id);
        if (user != null) {
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);
            entityManager.merge(user);
        }
    }

    //вывести список пользователей
    @Override
    @SuppressWarnings("unchecked")
    public List<User> listUsers() {
        Query query= entityManager.createQuery("from User");
        return query.getResultList();
    }

    @Override
    public User findById(Long id){
        return entityManager.find(User.class, id);
    }

}
