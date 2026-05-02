# Spring Boot Book and Author Manager
## Project Submission Report

### 1. Approach Overview
The project is a Spring Boot application designed to manage Books and Authors. It follows the classic Model-View-Controller (MVC) architecture:
- **Model (Domain & Persistence):** Uses Spring Data JPA and Hibernate to map Java objects to relational database tables (H2 in-memory database).
- **View:** Utilizes JSP (JavaServer Pages) with JSTL for server-side rendering of dynamic HTML pages. Custom CSS is applied for a clean, responsive layout.
- **Controller:** Spring MVC controllers handle incoming HTTP requests, interact with the service layer, and return the appropriate views.
- **Service Layer:** Encapsulates the business logic, keeping the controllers thin and focused on routing.

### 2. Entity Relationship Design
The database consists of two primary entities:
- **`Author`**: Represents a book author. It has a One-To-Many relationship with `Book`, meaning an author can have multiple books.
- **`Book`**: Represents a book. It has a Many-To-One relationship with `Author`, linking each book to a specific author. The foreign key `author_id` is stored in the `book` table.

```mermaid
erDiagram
    AUTHOR {
        Long id PK
        String name
        String email
    }
    BOOK {
        Long id PK
        String title
        String isbn
        Long author_id FK
    }
    AUTHOR ||--o{ BOOK : writes
```

### 3. Implementation Details

#### Create Operation
- **Form**: The `add.jsp` view provides a form for adding a new book, populated with a dropdown of existing authors.
- **Controller**: The `@PostMapping("/books/add")` method handles form submissions, mapping the data to a `Book` object and saving it via the `BookService`.
- **Exception Handling**: Potential integrity violations are caught, and error messages are displayed using an `@ExceptionHandler` and Flash attributes.

#### Read Operation
- **View**: The `list.jsp` view displays all books in a formatted table.
- **Controller**: The `@GetMapping("/books")` fetches the list of books and attaches it to the model.
- **Custom Query**: The `BookRepository` uses an inner join query `@Query("SELECT b FROM Book b JOIN FETCH b.author")` to efficiently fetch books and their authors in a single query, preventing the N+1 select problem.

#### Update Operation
- **View**: The `update.jsp` view pre-fills the form with the details of the selected book.
- **Controller**: The `@GetMapping("/books/edit/{id}")` retrieves the book details, and the `@PostMapping("/books/update/{id}")` saves the modifications.

### 4. Challenges Faced and Solutions
- **JSP Configuration in Modern Spring Boot**: Spring Boot favors Thymeleaf over JSP. Configuring Tomcat Embed Jasper and ensuring the JSPs are resolved correctly from `src/main/webapp/WEB-INF/jsp` required proper dependency management and application properties configuration.
- **N+1 Query Issue**: Retrieving books and their corresponding authors using default lazy loading can lead to performance issues (N+1 queries). This was overcome by implementing a custom JPQL query with `JOIN FETCH` to retrieve the associated authors efficiently.
- **Dependencies Versioning**: Aligning the correct `spring-boot-starter-web` and `tomcat-embed-jasper` versions to work with Java 21 was solved by relying on the standard Spring Boot BOM.

### 5. GitHub URL
**[https://github.com/udaykiran1537/book-manager-spring-boot](https://github.com/udaykiran1537/book-manager-spring-boot)**
