package Interfaces;
import implementation.*;
public interface SubscriberInterface {
    public void update(String nname);
    void SubscribeChannel(ChannelInterface ch);
    void UnsubscribeChannel(ChannelInterface ch);
}
