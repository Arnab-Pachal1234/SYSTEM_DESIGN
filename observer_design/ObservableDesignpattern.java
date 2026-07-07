import java.util.*;
class ObservableDesignpattern{
interface ISubscriber
{
 
 void update();   
}

interface Ichannel
{
    void subscribe(ISubscriber subscriber);
    void unsubscribe(ISubscriber subscriber);
    void mynotify();
    
}
class Subscriber implements ISubscriber
{
    String name;
    YtChannel ch;
    Subscriber(String name,YtChannel ch)
    {
        this.name = name;
        this.ch= ch;
    }
    public void update()
    {
        System.out.println("Hey "+name+ch.getVideoData());
    }
}



class YtChannel implements Ichannel
{
    private List<ISubscriber> oursuSubscribers;
    private String name;
    private String latestVideo;

    YtChannel(String name)
    {
        this.name = name;
        this.oursuSubscribers = new ArrayList<>();
        
    }
    public void subscribe(ISubscriber subscriber)
    {
        if(oursuSubscribers.contains(subscriber))
            {
                System.out.println("Subscriber already added");
                return ;
            }
            this.oursuSubscribers.add(subscriber);
         System.out.println("Subscriber added");
    }

     public void unsubscribe(ISubscriber subscriber)
    {
        if(oursuSubscribers.contains(subscriber))
            {
                oursuSubscribers.remove(subscriber);
                 System.out.println("Subscriber Removed");
            }
        else 
            {
                System.out.println("This is not a subscriber any more");
            }
       
    }
     public void mynotify()
    {
        for (ISubscriber s : oursuSubscribers)
            {
                s.update();
                System.out.println("Notified Subscriber");
            }
    }

    public void uploadVideo(String title)
    {
        latestVideo = title;
        System.out.println("Uploaded video "+title);
        mynotify();
    }

    public String getVideoData()
    {
        return "Checkout for new Video"+latestVideo;
    }
}

public static void main(String[] args) {
    ObservableDesignpattern mainclass = new ObservableDesignpattern();
    YtChannel ch = mainclass.new YtChannel("ArnabChannel");
    Subscriber sub1 = mainclass.new Subscriber("Arpan", ch);
    Subscriber sub2 = mainclass.new Subscriber("Mayank", ch);
    ch.subscribe(sub1);
    ch.subscribe(sub2);
    ch.uploadVideo("GFG POTD ");
    ch.unsubscribe(sub2);

    ch.uploadVideo("GFG POTD2");
}

}

/* here YTChannel breaks single responsibility principle
but it is fine 
*/ 