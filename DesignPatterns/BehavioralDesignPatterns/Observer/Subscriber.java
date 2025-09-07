public class Subscriber implements Observer {
    private String name;
    private Subject channel = new Channel();

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(){
        System.out.println("Hey "+name+"! New Video Uploaded");
    }

    @Override
    public void subscribeChanel(Subject ch){
        channel = ch;
    }

    @Override
    public String toString() {
        return "Subscriber [name=" + name + ", channel=" + channel + "]";
    }

    
}
