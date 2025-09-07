
public interface Subject {

    void subscribe(Subscriber sub);

    void unsubscribe(Observer sub);

    void notifySubs();

    void upload(String title);

}