package database.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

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
        return inTransaction(em -> em.merge(actor));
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

    public void remove(int id) {
        inTransactionVoid(em -> {
            var actor = em.find(Actor.class, id);
            if (actor != null)
                em.remove(actor);
        });
    }

    public void inTransactionVoid(Consumer<EntityManager> work) {
        try (EntityManager em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                work.accept(em);

                tx.commit();
            } catch (Exception e) {
                if (!tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    public Actor inTransaction(Function<EntityManager, Actor> work) {
        try (EntityManager em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                Actor result = work.apply(em);

                tx.commit();
                return result;
            } catch (Exception e) {
                if (!tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }
}
