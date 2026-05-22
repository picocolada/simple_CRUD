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
    public void delete(User user) {
        entityManager.remove(user);
    }

    //обновить данные пользователя
    @Override
    public void edit(User user) {
        entityManager.merge(user);
    }

    //вывести список пользователей
    @Override
    @SuppressWarnings("unchecked")
    public List<User> listUsers() {
        Query query= entityManager.createQuery("from User");
        return query.getResultList();
    }

}
