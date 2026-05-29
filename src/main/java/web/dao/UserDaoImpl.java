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
    public void update(Long id, User user) {
        User existingUser = entityManager.find(User.class, id);
        if (existingUser != null) {
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setEmail(user.getEmail());
            entityManager.merge(existingUser);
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

    // проверка на уникальность емейла
    @Override
    public boolean existsByEmail(String email) {
        Query query = entityManager.createQuery(
                "SELECT COUNT(u) FROM User u WHERE u.email = :email"
        );
        query.setParameter("email", email);
        Long count = (Long) query.getSingleResult();
        return count > 0;
    }

    //поиск по емейлу
    @SuppressWarnings("unchecked")
    @Override
    public User findByEmail(String email) {
        Query query = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.email = :email"
        );
        query.setParameter("email", email);
        return (User) query.getResultList().stream().findFirst().orElse(null);
    }

}
