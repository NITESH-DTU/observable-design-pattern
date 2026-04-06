package implementation;
import java.util.ArrayList;
import java.util.List;

import Interfaces.*;
public class Channel implements Interfaces.ChannelInterface{
    private String name;
    private List<SubscriberInterface> subscribers ;
    public Channel(String name){
        this.name=name;
        subscribers = new ArrayList<SubscriberInterface>();
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    @Override
    public void add(SubscriberInterface sb,String nname){
        subscribers.add(sb);
        System.out.println(" Subscriber "+nname+" subscribed to the channel "+name);
    }
    @Override
    public void remove(SubscriberInterface sb,String nname){
        subscribers.remove(sb);
        System.out.println(" Subscriber "+nname+" has unsubscribed from the channel "+name);
    }
    @Override
    public void notifySubscribers(){
        for(int i=0;i<subscribers.size();i++){
            subscribers.get(i).update(this.getName());
        }
    }
    @Override
    public void videoUpload(){
        System.out.println(" A new video has been uploaded to the channel "+name);
        notifySubscribers();
    }
  


  
} 


