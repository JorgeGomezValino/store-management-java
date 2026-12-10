# Store Management System

**Java desktop application · Database systems · USC**

Academic store management project from the Computer Engineering degree at the Universidade de Santiago de Compostela. The application integrates a Swing desktop interface, application services and PostgreSQL persistence through JDBC.

## Features

- User registration, authentication and profile management.
- Product catalog organized into sections, stock information and reviews.
- Shopping cart, checkout and order management.
- Customer and administrator management, delivery coordination and invoice queries.
- Incident reporting and handling.
- SQL prepared statements, transaction handling and database-side password hashing with PostgreSQL `crypt`.

## Architecture

| Package | Responsibility |
| --- | --- |
| `gui` | Swing windows and NetBeans forms |
| `gui.ModelosTablas` | Table models |
| `aplicacion` | Application facade and management services |
| `aplicacion.TiposDatos` | Domain objects and user roles |
| `baseDatos` | JDBC connections, data access objects and database facade |

## Setup

1. Install JDK 17 or newer, PostgreSQL and a compatible PostgreSQL JDBC driver.
2. Save the JDBC driver as `postgresql.jar` at the repository root (the original NetBeans project expects this path).
3. Copy `baseDatos.properties.example` to `baseDatos.properties` and set your own local connection settings.
4. Restore the original database schema, functions, triggers and any required reference data. PostgreSQL's `pgcrypto` extension is required for password hashing. The original SQL schema was not present in the supplied project folder.
5. Open the project in NetBeans or compile with `javac -encoding UTF-8 -d build/classes $(find src -name '*.java')` from a Unix-like shell. Run `aplicacion.FachadaAplicacion` with the compiled classes and JDBC driver on the classpath.

## Verification and scope

All 62 Java source files compiled with JDK 21; only deprecation warnings were reported. Database integration and GUI execution have not been tested for this export. The original database credentials, compiled files, third-party driver and group report are excluded. This is an academic prototype, not a production-ready commerce system.

**Technologies:** Java · Swing · JDBC · PostgreSQL · SQL · NetBeans · DAO · Facade
