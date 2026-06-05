import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Iterator;

// Lab 2 - Lists, Stacks, and Queues
// Jamal Helal
// Notes: The instructions are found in comments through the code starting with "Step n"
//        Please leave the comments and add your code just after the comment.
//        Use the examples in the book to complete the lab.

class Main {
  public static void main(String[] args) {
    Lab2 lab = new Lab2();

    // No code should be added to the main method. All of your code will go into the methods in Lab2.
    lab.linkedList();
    lab.queue();
    lab.stack();
  }
}

class Lab2 {

  public void linkedList() {
    // 1. Create a LinkedList<String> object called progLanguages
    LinkedList<String> progLanguages = new LinkedList<String>();

    // 2. Add elements to progLanguages: "Java", "Python", "JavaScript", "C++"
    progLanguages.add("Java");
    progLanguages.add("Python");
    progLanguages.add("JavaScript");
    progLanguages.add("C++");

    // 3. Remove the element "C++" from the list using .remove()
    progLanguages.remove("C++");

    // 4. Add an element "HTML" at index 2.
    progLanguages.add(2, "HTML");

    // 5. Iterate over progLanguages and output each element using Iterator
    Iterator<String> iterator = progLanguages.iterator();

    while (iterator.hasNext()) {
      System.out.println("Language: " + iterator.next());
    }

    System.out.println();
  }
  
  public void queue() {
    // 6. Create a Queue<String> called q
    Queue<String> q = new LinkedList<String>();

    // 7. Add 5 first names to q.
    q.add("Liam");
    q.add("Emma");
    q.add("Noah");
    q.add("Olivia");
    q.add("Sophia");

    // 8. Print full queue
    System.out.println("Queue right now: " + q);

    // 9. Remove the head of the queue
    String removedElement = q.remove();
    System.out.println("Removed from queue: " + removedElement);

    // 10. View the head of the queue using peek()
    System.out.println("Next up: " + q.peek());

    // 11. Print remaining elements
    for (String name : q) {
      System.out.println("Waiting: " + name);
    }

    System.out.println();
  }

  public void stack() {
    // 12. Create a Stack<String> called bookStack
    Stack<String> bookStack = new Stack<String>();

    // 13. Push books onto stack
    bookStack.push("Clean Code");
    bookStack.push("Design Patterns");
    bookStack.push("Pragmatic Programmer");

    // 14. pop() 1 book off the stack
    System.out.println("Popped book: " + bookStack.pop());

    // 15. Peek top book
    System.out.println("Top now: " + bookStack.peek());

    // 16. push() "Web DB Technologies"
    bookStack.push("Web DB Technologies");

    // 17. Peek again
    System.out.println("Top after push: " + bookStack.peek());

    // 18. Search for "Design Patterns"
    int position = bookStack.search("Design Patterns");
    System.out.println("Design Patterns position: " + position);

    // 19. Check if stack is empty
    System.out.println("Is stack empty? " + bookStack.empty());

    // 20. Print all books in stack
    System.out.println("Books in stack:");
    for (String book : bookStack) {
      System.out.println("- " + book);
    }
  }
}