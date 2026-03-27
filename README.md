# Guided LAB 305.5.1B - Hibernate Relationship Mapping Demo

This project demonstrates both Hibernate relationship types from the lab:

- `@ManyToOne` from `Teacher` to `Department`
- `@OneToMany` from `Department` to `Teacher`

This implementation keeps both annotations on the same relationship, which is a cleaner real-world mapping than maintaining two separate versions of the entities. Because of that, Hibernate stores the relationship with the `department_deptId` foreign key in the `Teacher` table instead of creating a separate join table for the one-to-many example.

## Project structure

- `src/main/java/org/example/App.java` - entry point with both demos
- `src/main/java/org/example/model/Department.java` - department entity
- `src/main/java/org/example/model/Teacher.java` - teacher entity
- `src/main/resources/hibernate.cfg.xml` - Hibernate configuration
- `src/test/java/org/example/model/RelationshipMappingTest.java` - DB-free tests

## Before running the app

Update the database credentials in `src/main/resources/hibernate.cfg.xml`:

- `connection.url`
- `connection.username`
- `connection.password`

The sample config targets a local MySQL database named `usersDb`.

## Run checks

```bash
mvn test
```

## Run the demos

Many-to-one example:

```bash
mvn exec:java -Dexec.mainClass=org.example.App -Dexec.args="manyToOne"
```

One-to-many example:

```bash
mvn exec:java -Dexec.mainClass=org.example.App -Dexec.args="oneToMany"
```

## Notes

- The code uses Java 17, which is a safer baseline than Java 25 for typical Hibernate classroom setups.
- The tests intentionally avoid opening a real database connection, so the project can be validated locally even before MySQL is configured.
- If you want to mirror the handout's unidirectional `@OneToMany` join-table version exactly, the entity mapping can be switched later, but this version still demonstrates both relationship annotations and persistence flow clearly.
