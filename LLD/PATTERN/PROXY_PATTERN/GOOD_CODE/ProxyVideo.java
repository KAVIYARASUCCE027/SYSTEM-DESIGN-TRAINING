package LLD.PATTERN.PROXY_PATTERN.GOOD_CODE;

public class ProxyVideo {
    private YoutubeVideo youtubeVideo;
    private String url;

    public ProxyVideo(String url){
        this.url = url;
    }

    public void play(){
        
        if(youtubeVideo == null){
            youtubeVideo = new YoutubeVideo(url);
        }
        
        youtubeVideo.play();
    }
}
