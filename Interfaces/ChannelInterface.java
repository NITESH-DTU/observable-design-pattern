package Interfaces;
import implementation.*;
public interface ChannelInterface {
    void add(SubscriberInterface sb,String nname);
    void remove(SubscriberInterface sb,String nname);
    void notifySubscribers();
    void videoUpload();

}
