package LLD.PATTERN.PROXY_PATTERN.GOOD_CODE;

public class YoutubeVideo {
    private String url;
    public YoutubeVideo(String url){
        this.url=url;
        load();
    }
    public void load(){
        System.out.println("Started Loading the video from url: "+url);

    }
    public void play(){
        System.out.println("Playing video");
    }
}

