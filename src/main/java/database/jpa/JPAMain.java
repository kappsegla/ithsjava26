package database.jpa;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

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
            var ar = new ActorRepository(emf);
            var actor = ar.findById(1);
            System.out.println("Actor with id: " + actor.getId() + " has name " +
                    actor.getFirstName() + " " + actor.getLastName());

            //Find many actors
            var actors = ar.findAll(10);

            actors.forEach(System.out::println);
        }
    }
}
