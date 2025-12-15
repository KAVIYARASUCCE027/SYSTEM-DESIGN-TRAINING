package LLD.PATTERN.ADAPTTER_PATTERN;

public class ThirdPartyEmailAPI {
    public void sendTo(String email, String body) {
        System.out.println("Third-party email sent: " + email);
    }
}
