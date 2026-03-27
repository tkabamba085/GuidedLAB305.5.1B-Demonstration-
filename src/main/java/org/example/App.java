package org.example;

import org.example.model.Department;
import org.example.model.Teacher;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Locale;
import java.util.function.Consumer;

public class App {
    public static void main(String[] args) {
        String demoName = args.length == 0 ? "manyToOne" : args[0];

        switch (demoName.toLowerCase(Locale.ROOT)) {
            case "manytoone" -> manyToOne();
            case "onetomany" -> oneToMany();
            default -> {
                System.out.println("Unknown option: " + demoName);
                System.out.println("Use either: manyToOne or oneToMany");
            }
        }
    }

    public static void manyToOne() {
        runDemo("many-to-one", session -> {
            Department dept1 = new Department("IT");
            Department dept2 = new Department("HR");

            Teacher t1 = new Teacher("1000", "MHaseeb", dept1);
            Teacher t2 = new Teacher("2220", "Shahparan", dept1);
            Teacher t3 = new Teacher("3000", "James", dept1);
            Teacher t4 = new Teacher("40000", "Joseph", dept2);

            session.persist(dept1);
            session.persist(dept2);
            session.persist(t1);
            session.persist(t2);
            session.persist(t3);
            session.persist(t4);
        });
    }

    public static void oneToMany() {
        runDemo("one-to-many", session -> {
            Department department = new Department("Development");
            department.addTeacher(new Teacher("1000", "MHaseeb"));
            department.addTeacher(new Teacher("2220", "Shahparan"));
            department.addTeacher(new Teacher("3000", "James"));
            department.addTeacher(new Teacher("40000", "Joseph"));
            department.addTeacher(new Teacher("200", "Ali"));

            session.persist(department);
        });
    }

    private static void runDemo(String demoName, Consumer<Session> demoWork) {
        Transaction transaction = null;

        try (SessionFactory factory = new Configuration().configure().buildSessionFactory();
             Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            demoWork.accept(session);
            transaction.commit();
            System.out.println("Successfully ran the " + demoName + " demo.");
        } catch (Exception exception) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Unable to run the " + demoName + " demo.");
            System.err.println("Update src/main/resources/hibernate.cfg.xml with valid MySQL credentials before running.");
            exception.printStackTrace();
        }
    }
}

