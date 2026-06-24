package com.quiz.JavaQuizApp.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.quiz.JavaQuizApp.entity.Question;
import com.quiz.JavaQuizApp.repository.QuestionRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(QuestionRepository repository) {

        return args -> {

            if(repository.count() == 0) {

                repository.save(createQuestion(
                        "What is JVM?",
                        "Java Virtual Machine",
                        "Java Variable Method",
                        "Java Vendor Machine",
                        "Java Version Manager",
                        "Java Virtual Machine",
                        "The Java Virtual Machine (JVM) executes Java bytecode and enables Java programs to run on any operating system without modification, providing platform independence.",
                        "Read about JVM architecture and Java execution.",
                        "Easy",
                        "Java"));

                repository.save(createQuestion(
                        "Which keyword is used for inheritance?",
                        "extends",
                        "implements",
                        "inherits",
                        "super",
                        "extends",
                        "The extends keyword is used to inherit properties and methods from a parent class. It helps achieve code reusability and establishes an IS-A relationship between parent and child classes.",
                        "Study inheritance in Java.",
                        "Easy",
                        "OOP"));

                repository.save(createQuestion(
                        "Which method is the entry point of Java?",
                        "main()",
                        "start()",
                        "run()",
                        "execute()",
                        "main()",
                        "The main() method is the entry point of every Java application. The JVM starts executing the program from this method.",
                        "Review Java program structure.",
                        "Easy",
                        "Java"));

                repository.save(createQuestion(
                        "Which collection does not allow duplicates?",
                        "List",
                        "ArrayList",
                        "Set",
                        "Vector",
                        "Set",
                        "A Set stores only unique elements. Duplicate values are automatically ignored, making it useful when uniqueness is required.",
                        "Study Java Collection Framework.",
                        "Easy",
                        "Collections"));

                repository.save(createQuestion(
                        "Which keyword creates objects?",
                        "new",
                        "class",
                        "this",
                        "object",
                        "new",
                        "The new keyword creates an object by allocating memory for it at runtime. It also invokes the constructor of the class.",
                        "Review object creation.",
                        "Easy",
                        "OOP"));

                repository.save(createQuestion(
                        "Which exception occurs during divide by zero?",
                        "ArithmeticException",
                        "IOException",
                        "SQLException",
                        "NullPointerException",
                        "ArithmeticException",
                        "ArithmeticException occurs when an illegal arithmetic operation is performed, such as dividing a number by zero.",
                        "Study exception handling.",
                        "Easy",
                        "Exception"));

                repository.save(createQuestion(
                        "Which collection is dynamic in size?",
                        "ArrayList",
                        "Array",
                        "String",
                        "HashMap",
                        "ArrayList",
                        "ArrayList is a dynamic array implementation in Java. Unlike arrays, its size can grow or shrink automatically.",
                        "Review ArrayList.",
                        "Easy",
                        "Collections"));

                repository.save(createQuestion(
                        "Which keyword prevents inheritance?",
                        "final",
                        "private",
                        "static",
                        "abstract",
                        "final",
                        "A class declared as final cannot be inherited. This prevents other classes from extending it.",
                        "Study final keyword.",
                        "Medium",
                        "OOP"));

                repository.save(createQuestion(
                        "Which package contains ArrayList?",
                        "java.util",
                        "java.lang",
                        "java.sql",
                        "java.io",
                        "java.util",
                        "The java.util package contains utility classes such as ArrayList, HashMap, HashSet, Scanner, and many collection framework classes.",
                        "Review Java packages.",
                        "Easy",
                        "Collections"));

                repository.save(createQuestion(
                        "What is method overloading?",
                        "Same method name with different parameters",
                        "Same method in child class",
                        "Calling many methods",
                        "None",
                        "Method overloading allows multiple methods to have the same name but different parameter lists. It improves readability and flexibility.",
                        "Overloading means same method name with different parameters.",
                        "Study polymorphism.",
                        "Medium",
                        "OOP"));

                // Questions 11-30

                repository.save(createQuestion("What is encapsulation?",
                        "Binding data and methods together",
                        "Inheritance",
                        "Polymorphism",
                        "Abstraction",
                        "Binding data and methods together",
                        "Encapsulation is the process of combining data and methods into a single unit and restricting direct access using access modifiers.",
                        "Study OOP concepts.",
                        "Medium","OOP"));

                repository.save(createQuestion("Which keyword is used for abstraction?",
                        "abstract","extends","implements","super",
                        "abstract",
                        "Abstraction hides implementation details and exposes only essential functionality to users. It can be achieved using abstract classes and interfaces.",
                        "Review abstraction.",
                        "Medium","OOP"));

                repository.save(createQuestion("Which interface is implemented by ArrayList?",
                        "List","Set","Map","Queue",
                        "List",
                        "ArrayList implements the List interface, which allows ordered collection storage and supports duplicate elements.",
                        "Study collection hierarchy.",
                        "Medium","Collections"));

                repository.save(createQuestion("Which class stores key-value pairs?",
                        "HashMap","ArrayList","Vector","Stack",
                        "HashMap",
                        "HashMap stores data as key-value pairs. Each key must be unique and is used to retrieve its corresponding value efficiently.",
                        "Review HashMap.",
                        "Easy","Collections"));

                repository.save(createQuestion("Which keyword refers current object?",
                        "this","super","self","current",
                        "this",
                        "The this keyword refers to the current object of a class and is used to access instance variables and methods.",
                        "Study this keyword.",
                        "Easy","Java"));

                repository.save(createQuestion("What is constructor?",
                        "Special method to initialize object",
                        "Normal method",
                        "Variable",
                        "Class",
                        "Special method to initialize object",
                        "A constructor is a special method that initializes objects when they are created. It has the same name as the class.",
                        "Review constructors.",
                        "Easy","OOP"));

                repository.save(createQuestion("Which collection follows FIFO?",
                        "Queue","Stack","Set","Map",
                        "Queue",
                        "Queue follows the FIFO (First In First Out) principle. The first element inserted is the first element removed.",
                        "Study Queue.",
                        "Medium","Collections"));

                repository.save(createQuestion("Which collection follows LIFO?",
                        "Stack","Queue","Set","Map",
                        "Stack",
                        "Stack follows the LIFO (Last In First Out) principle. The last element inserted is the first element removed.",
                        "Review Stack.",
                        "Medium","Collections"));

                repository.save(createQuestion("Which JDBC class creates connection?",
                        "DriverManager","Connection","Statement","ResultSet",
                        "DriverManager",
                        "DriverManager manages JDBC drivers and establishes connections between Java applications and databases.",
                        "Study JDBC.",
                        "Hard","JDBC"));

                repository.save(createQuestion("What does JPA stand for?",
                        "Java Persistence API",
                        "Java Program API",
                        "Java Platform Access",
                        "Java Persistence Access",
                        "Java Persistence API",
                        "JPA stands for Java Persistence API. It simplifies database operations by mapping Java objects to database tables.",
                        "Review JPA.",
                        "Medium","Spring"));

                repository.save(createQuestion("Which annotation marks an entity?",
                        "@Entity","@Table","@Column","@Id",
                        "@Entity",
                        "@Entity marks a Java class as a database entity and maps it to a table in the database.",
                        "Study Hibernate annotations.",
                        "Medium","Hibernate"));

                repository.save(createQuestion("Which annotation creates REST controller?",
                        "@RestController","@Controller","@Service","@Repository",
                        "@RestController",
                        "@RestController combines @Controller and @ResponseBody to create RESTful web services that return JSON responses.",
                        "Review Spring Boot.",
                        "Easy","Spring"));

                repository.save(createQuestion("Which annotation performs dependency injection?",
                        "@Autowired","@Bean","@Component","@Configuration",
                        "@Autowired",
                        "@Autowired automatically injects dependencies into Spring-managed beans, reducing manual object creation.",
                        "Study Spring DI.",
                        "Medium","Spring"));

                repository.save(createQuestion("Which SQL clause filters records?",
                        "WHERE","GROUP BY","ORDER BY","HAVING",
                        "WHERE",
                        "The WHERE clause filters records in SQL queries and returns only rows that satisfy a specified condition.",
                        "Study SQL.",
                        "Easy","SQL"));

                repository.save(createQuestion("Which SQL JOIN returns matching rows?",
                        "INNER JOIN","LEFT JOIN","RIGHT JOIN","FULL JOIN",
                        "INNER JOIN",
                        "INNER JOIN returns records that have matching values in both tables being joined.",
                        "Review joins.",
                        "Medium","SQL"));

                repository.save(createQuestion("What is a Primary Key?",
                        "Unique identifier",
                        "Foreign key",
                        "Index",
                        "Constraint",
                        "Unique identifier",
                        "A Primary Key uniquely identifies each row in a database table and cannot contain duplicate or null values.",
                        "Study database keys.",
                        "Easy","SQL"));

                repository.save(createQuestion("What is a Foreign Key?",
                        "References another table",
                        "Primary identifier",
                        "Unique key",
                        "Composite key",
                        "References another table",
                        "A Foreign Key establishes a relationship between two tables by referencing the Primary Key of another table.",
                        "Review relational databases.",
                        "Medium","SQL"));

                repository.save(createQuestion("Which Java feature was introduced in Java 8?",
                        "Lambda Expressions",
                        "Pointers",
                        "Macros",
                        "Operator Overloading",
                        "Lambda Expressions",
                        "Lambda expressions were introduced in Java 8 to provide a concise way of implementing functional interfaces.",
                        "Study Java 8 features.",
                        "Medium","Java"));

                repository.save(createQuestion("What is Garbage Collection?",
                        "Automatic memory cleanup",
                        "Data deletion",
                        "Compilation",
                        "Inheritance",
                        "Automatic memory cleanup",
                        "Garbage Collection automatically removes unused objects from memory, helping manage memory efficiently.",
                        "Review JVM memory.",
                        "Medium","Java"));

                repository.save(createQuestion("Which Spring module handles data access?",
                        "Spring Data JPA",
                        "Spring MVC",
                        "Spring Security",
                        "Spring Cloud",
                        "Spring Data JPA",
                        "Spring Data JPA simplifies database access by providing repository interfaces and reducing boilerplate JDBC code.",
                        "Study Spring ecosystem.",
                        "Medium","Spring"));

                System.out.println("30 Questions Loaded Successfully");
            }
        };
    }

    private Question createQuestion(
            String question,
            String optionA,
            String optionB,
            String optionC,
            String optionD,
            String correctAnswer,
            String correctExplanation,
            String wrongExplanation,
            String difficulty,
            String topic) {

        Question q = new Question();

        q.setQuestion(question);
        q.setOptionA(optionA);
        q.setOptionB(optionB);
        q.setOptionC(optionC);
        q.setOptionD(optionD);
        q.setCorrectAnswer(correctAnswer);
        q.setCorrectExplanation(correctExplanation);
        q.setWrongExplanation(wrongExplanation);
        q.setDifficulty(difficulty);
        q.setTopic(topic);

        return q;
    }
}