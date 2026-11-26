package behavorial.observer;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel implements IObservable{

    private String channelName;
    private String latestVideo;

    List<IObserver> subscriber;

    public YoutubeChannel(String channelName) {
        this.channelName = channelName;
        this.subscriber=new ArrayList<>();
    }




    @Override
    public void add(IObserver observer) {
        subscriber.add(observer);
    }

    @Override
    public void remove(IObserver observer) {
        subscriber.remove(observer);
    }

    @Override
    public void doNotify(String msg) {
        for(IObserver o:subscriber)
        {
            o.update(msg);
        }
    }

    public void uploadVideo(String videoName)
    {
        this.latestVideo=videoName;
        doNotify(channelName+": Latest video is uploaded "+latestVideo);
    }
}
