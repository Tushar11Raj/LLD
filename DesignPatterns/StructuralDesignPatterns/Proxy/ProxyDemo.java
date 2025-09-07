public class ProxyDemo {
    public static void main(String[] args) {
        Image image = new ProxyImage("test_image.jpg");
        // Image will be loaded from disk
        image.display();
        // Image will not be loaded from disk
        image.display();
    }

    // Subject
    interface Image {
        void display();
    }

    // RealSubject
    static class RealImage implements Image {
        private String fileName;

        public RealImage(String fileName) {
            this.fileName = fileName;
            loadFromDisk();
        }

        private void loadFromDisk() {
            System.out.println("Loading " + fileName);
        }

        @Override
        public void display() {
            System.out.println("Displaying " + fileName);
        }
    }

    // Proxy
    static class ProxyImage implements Image {
        private RealImage realImage;
        private String fileName;

        public ProxyImage(String fileName) {
            this.fileName = fileName;
        }

        @Override
        public void display() {
            if (realImage == null) {
                realImage = new RealImage(fileName);
            }
            realImage.display();
        }
    }
}
/*
Proxy Pattern:

The Proxy Pattern provides a surrogate or placeholder for another object to control access to it. It is used when you want to add an extra level of indirection to support distributed, controlled, or intelligent access.

In the example above:
- The `Image` interface defines the common operations.
- `RealImage` is the real object that does the actual work (loading and displaying the image).
- `ProxyImage` acts as a proxy to `RealImage`. It controls access to the real image and only loads it from disk when needed (lazy initialization).

This pattern is useful for:
- Lazy initialization (as shown here)
- Access control
- Logging, caching, etc.
*/
