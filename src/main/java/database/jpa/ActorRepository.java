package database.jpa;

import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class ActorRepository {

    private EntityManagerFactory emf;

    public ActorRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Actor findById(int id) {
        try (var em = emf.createEntityManager()) {
            return em.find(Actor.class, id);
        }
    }

    public List<Actor> findAll(int limit) {
        try (var em = emf.createEntityManager()) {
            return em.createQuery("select a from Actor a",
                            Actor.class)
                    .setMaxResults(limit)
                    .getResultList();
        }
    }


}
