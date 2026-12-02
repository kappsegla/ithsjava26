package database.jpa;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

public class JPAMain {

    static void main() {

        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Actor.class)
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));


        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {

            //Find one actor by id
            var actor = em.find(Actor.class, 1);
            System.out.println("Actor with id: " + actor.getId() + " has name " +
                    actor.getFirstName() + " " + actor.getLastName());

            //Find many actors, query is defined using JPQL
            var actors = em.createQuery("select a from Actor a", Actor.class)
                    .setMaxResults(10)
                    .getResultList();

            actors.forEach(System.out::println);
        }
    }
}
