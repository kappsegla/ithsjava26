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

    public Actor insert(Actor actor) {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();

            em.persist(actor);

            tx.commit();

            em.refresh(actor);

            return actor;
        }
    }

    public Actor update(Actor actor) {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();

            Actor managed = em.merge(actor);

            tx.commit();

            return actor;
        }
    }

    public Actor updateFirstName(int id, String newName) {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();

            Actor actor = em.find(Actor.class, id);
            if (actor != null)
                actor.setFirstName(newName);

            tx.commit();

            return actor;
        }
    }


}
