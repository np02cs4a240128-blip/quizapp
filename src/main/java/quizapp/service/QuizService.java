package quizapp.service;

import quizapp.model.Level;
import quizapp.model.QuizQuestion;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizService {

    private final SecureRandom rng = new SecureRandom();

    // Question banks (MUST have at least 5 per level)
    private final List<QuizQuestion> beginnerBank = List.of(
            new QuizQuestion("Which keyword is used to inherit a class in Java?",
                    new String[]{"implement", "inherits", "extends", "instanceof"}, 2),
            new QuizQuestion("Which is a valid Java entry point?",
                    new String[]{"public void Main()", "public static void main(String[] args)", "main()", "start()"}, 1),
            new QuizQuestion("Which type stores whole numbers?",
                    new String[]{"double", "String", "int", "boolean"}, 2),
            new QuizQuestion("Which symbol ends a Java statement?",
                    new String[]{":", ".", ";", ","}, 2),
            new QuizQuestion("Which keyword creates an object?",
                    new String[]{"class", "new", "this", "import"}, 1),
            new QuizQuestion("Which is NOT a loop in Java?",
                    new String[]{"for", "while", "repeat", "do-while"}, 2),
            new QuizQuestion("Which operator means AND?",
                    new String[]{"||", "&&", "==", "!"}, 1),
            new QuizQuestion("Which is used to store multiple values of same type?",
                    new String[]{"array", "method", "constructor", "package"}, 0)
    );

    private final List<QuizQuestion> intermediateBank = List.of(
            new QuizQuestion("Which collection does NOT allow duplicates?",
                    new String[]{"List", "Set", "ArrayList", "LinkedList"}, 1),
            new QuizQuestion("What is encapsulation mainly achieved using?",
                    new String[]{"private fields + getters/setters", "static methods", "packages", "comments"}, 0),
            new QuizQuestion("Which operator compares two values for equality?",
                    new String[]{"=", "==", "!=", "equals"}, 1),
            new QuizQuestion("What does JDBC stand for?",
                    new String[]{"Java Database Connection", "Java DataBase Connectivity", "Joint DB Control", "Java Driver Base Connection"}, 1),
            new QuizQuestion("Which exception is unchecked?",
                    new String[]{"IOException", "SQLException", "NullPointerException", "ClassNotFoundException"}, 2),
            new QuizQuestion("Which keyword prevents inheritance?",
                    new String[]{"final", "static", "private", "protected"}, 0),
            new QuizQuestion("What does polymorphism allow?",
                    new String[]{"One method name, different behavior", "Only private fields", "No inheritance", "Only arrays"}, 0),
            new QuizQuestion("Which is true about an interface?",
                    new String[]{"Can have constructors", "Can be instantiated", "Can be implemented by a class", "Must extend a class"}, 2)
    );

    private final List<QuizQuestion> advancedBank = List.of(
            new QuizQuestion("Which principle describes 'program to an interface, not an implementation'?",
                    new String[]{"Encapsulation", "Abstraction", "Coupling", "Cohesion"}, 1),
            new QuizQuestion("Which is the best description of cohesion?",
                    new String[]{"How strongly classes depend on each other", "How focused a class is on a single task",
                            "How many methods a class has", "How many packages exist"}, 1),
            new QuizQuestion("In JDBC, what is PreparedStatement mainly used for?",
                    new String[]{"GUI layout", "Prevent SQL injection + performance", "File I/O", "Threading"}, 1),
            new QuizQuestion("What happens if you don’t close JDBC resources?",
                    new String[]{"Nothing", "Memory/resource leaks", "Compilation error", "Auto-fix by JVM"}, 1),
            new QuizQuestion("What is overriding?",
                    new String[]{"Same method name, different parameters", "Subclass replaces superclass method implementation",
                            "Two classes share a field", "A loop inside a loop"}, 1),
            new QuizQuestion("Which keyword refers to the parent class?",
                    new String[]{"parent", "this", "super", "base"}, 2),
            new QuizQuestion("Which design choice best supports loose coupling?",
                    new String[]{"Use public fields", "Use interfaces", "Use many static methods", "Avoid constructors"}, 1),
            new QuizQuestion("Which is true about exceptions?",
                    new String[]{"Checked exceptions must be handled/declared", "Unchecked exceptions must be declared",
                            "SQLExceptions are unchecked", "All exceptions are compile-time"}, 0)
    );

    public List<QuizQuestion> getFiveQuestions(Level level) {
        List<QuizQuestion> bank = switch (level) {
            case BEGINNER -> beginnerBank;
            case INTERMEDIATE -> intermediateBank;
            case ADVANCED -> advancedBank;
        };

        if (bank.size() < 5) {
            throw new IllegalStateException("Question bank for " + level + " must contain at least 5 questions.");
        }

        ArrayList<QuizQuestion> copy = new ArrayList<>(bank);
        Collections.shuffle(copy, rng);
        return copy.subList(0, 5);
    }

    public int scoreAnswer(int selectedIndex, int correctIndex) {
        return (selectedIndex == correctIndex) ? 1 : 0;
    }
}