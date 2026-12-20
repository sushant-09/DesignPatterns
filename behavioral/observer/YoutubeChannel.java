package behavioral.observer;

import java.util.HashSet;
import java.util.Set;

public class YoutubeChannel {

    private final String name;

    public YoutubeChannel(String name){
        this.name = name;
    }

    private Set<Subscriber> subscribers = new HashSet<>(); //is list is used and a user subscibes twice, they will receive same notifications twice

    public void addSubscriber(Subscriber subscriber){
        subscribers.add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber){
        subscribers.remove(subscriber);
    }

    private void notifySubscribers(String video){
        for(Subscriber subscriber:Set.copyOf(subscribers)){ // to prevent concurrency errors arising due to a subscriber unsubscribing during this for loop execution
            subscriber.update(video);
        }
    }

    public void uploadVideo(String video){
        System.out.println(name + " uploaded a new video: \"" + video + "\"");
        notifySubscribers(video);
    }

}
