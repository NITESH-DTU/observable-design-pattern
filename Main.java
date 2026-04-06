import Interfaces.*;
import implementation.*;
public class Main {
    public static void main(String[] args) {
        ChannelInterface ch=new Channel("code_x");
        SubscriberInterface sb=new Subscriber("nitesh");
        sb.SubscribeChannel(ch);
        ch.videoUpload();
        sb.UnsubscribeChannel(ch);
        ch.videoUpload();
    }
    
}
