# Product CRUD (Spring Boot + Thymeleaf + PostgreSQL)

## 1. Create the database
    psql -U postgres -c "CREATE DATABASE productdb;"

## 2. Run the app (port 8080)
    # Optional: export DB_USER=postgres DB_PASSWORD=yourpassword
    mvn spring-boot:run

Open http://localhost:8080

## Pages (Thymeleaf, HTML)
| Method | URL                       | Action               |
|--------|---------------------------|----------------------|
| GET    | /products                 | List + add form      |
| GET    | /products/{id}/edit       | List + edit form     |
| POST   | /products                 | Create               |
| POST   | /products/{id}            | Update               |
| POST   | /products/{id}/delete     | Delete               |

## REST API (JSON, prefix /api)
| Method | URL                  | Action   |
|--------|----------------------|----------|
| GET    | /api/products        | List all |
| GET    | /api/products/{id}   | Get one  |
| POST   | /api/products        | Create   |
| PUT    | /api/products/{id}   | Update   |
| DELETE | /api/products/{id}   | Delete   |
