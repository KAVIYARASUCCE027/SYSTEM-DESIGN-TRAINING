package LLD.PATTERN.PROXY_PATTERN.GOOD_CODE;

public class Main {
    public static void main(String[] args) {
        ProxyVideo video1 = new ProxyVideo("https://youtube.com/video1");
        ProxyVideo video2 = new ProxyVideo("https://youtube.com/video2");

        video1.play();
        video2.play();
    }
}
