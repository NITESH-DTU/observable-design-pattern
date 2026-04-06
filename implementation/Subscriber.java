package implementation;
import java.util.ArrayList;
import java.util.List;
import Interfaces.ChannelInterface;
public class Subscriber implements Interfaces.SubscriberInterface{
    private String name;
    private List<ChannelInterface> channels;
    public Subscriber(String name){
        this.name = name;
        channels = new ArrayList<ChannelInterface>();
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    @Override
    public void update(String nname){
        System.out.println(" Subscriber "+name+" has received an update from the channel"+nname);
    }
    @Override
    public void SubscribeChannel(ChannelInterface ch){
        channels.add(ch);
        ch.add(this,name);
    }
    @Override
    public void UnsubscribeChannel(ChannelInterface ch){
        channels.remove(ch);
        ch.remove(this,name);
    }


}
