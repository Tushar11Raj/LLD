public class BookingApp {
    public static void main(String[] args) {
        BookingFacade bf = new BookingFacade();
        bf.book("Tushar", "tusharraj@wells.com");
    }
}
/*

Facade design pattern just creates a facade which has a function that does the work of using all other functions and getting work done instead 
of the client having to do the job. so basically the client can just call the face and say book ticket and the rest is facade's job.

*/