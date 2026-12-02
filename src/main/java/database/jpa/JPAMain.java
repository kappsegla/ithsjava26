package database.jpa;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

public class JPAMain {

    static void main() {

        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Actor.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql","true")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));


        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {

            var ar = new ActorRepository(emf);

            //Update actor 203
            Actor actor203 = new Actor(203,"Donald", "Duck");
            ar.update(actor203);

            //Find one actor by id
            var actor = ar.findById(203);
            System.out.println("Actor with id: " + actor.getId() + " has name " +
                    actor.getFirstName() + " " + actor.getLastName() +
                    " " + actor.getLastUpdate());

            //Find many actors
            var actors = ar.findAll(10);
            actors.forEach(System.out::println);

            //Insert a new actor into the database
            var newActor = new Actor();
            newActor.setFirstName("Kalle");
            newActor.setLastName("Anka");

            var actor2 = ar.insert(newActor);
            System.out.println(actor2);



        }
    }
}
