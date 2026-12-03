package database.jpa;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;
import org.hibernate.cfg.AvailableSettings;

public class JPAMain {

    static void main() {

        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl(System.getenv("MYSQL_URL"));
        hikariConfig.setUsername(System.getenv("MYSQL_USER"));
        hikariConfig.setPassword(System.getenv("MYSQL_PASS"));

        hikariConfig.setMaximumPoolSize(10);
        hikariConfig.setMinimumIdle(2);

        HikariDataSource dataSource =
                new HikariDataSource(hikariConfig);

        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Actor.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql","true")
                .property(AvailableSettings.JAKARTA_NON_JTA_DATASOURCE, dataSource);
//                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
//                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
//                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));


        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {

            var ar = new ActorRepository(emf);

            //Update actor 203
            Actor actor203 = new Actor(203,"Donald", "Duck");
            var result = ar.update(actor203);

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
