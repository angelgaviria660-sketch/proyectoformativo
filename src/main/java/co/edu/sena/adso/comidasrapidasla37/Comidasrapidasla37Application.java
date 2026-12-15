package co.edu.sena.adso.comidasrapidasla37;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(excludeName = {
    "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration",
    "org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration",
    "org.springframework.boot.flyway.autoconfigure.FlywayAutoConfiguration"
})
public class Comidasrapidasla37Application {
    public static void main(String[] args) {
        SpringApplication.run(Comidasrapidasla37Application.class, args);
    }
}