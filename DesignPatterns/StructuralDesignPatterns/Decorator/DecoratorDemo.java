public class DecoratorDemo {
    public static void main(String[] args) {
        Beverage b = new WhippedCream( new SoyMilk(new Espresso()));
        System.out.println(b.cost());
    }
}

/*
 * 
 * When the decorators will have differnet features then this pattern is very useful for example in logger we can have different writers like file, database, console. Each can have a different class as a decorator which we can join to the stream class.
 * 
 From ChatGPT:
using the Decorator design pattern for implementing the Logger LLD (Low-Level Design) is a great idea, especially when you want to support multiple output streams like:

Console logging

File logging

Database logging

Any other future extensions (e.g., remote server, Elasticsearch, etc.)

🔧 Why Decorator Pattern Works Well Here:
Open/Closed Principle: You can extend logging behavior without modifying the core Logger class.

Flexible Composition: You can combine different logging outputs dynamically (e.g., log to both file and console).

Separation of Concerns: Each logger component handles only its specific logic (console/file/db), keeping code clean and manageable.


 * We can also say that decorator class has a component(here beverage) and is a componenent of same class.
 */
