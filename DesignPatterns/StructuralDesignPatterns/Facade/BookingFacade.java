public class BookingFacade {
    public void book(String user, String userEmail){
        BookTicket b = new BookTicket();
        b.bookTicket(user);

        SendMail sm = new SendMail();
        sm.sendMail(userEmail);

        System.out.println("Facade Job DOne!");

    }
}
