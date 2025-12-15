package LLD.PATTERN.ADAPTTER_PATTERN;

public class EmailServiceAdapter implements EmailService {

    private ThirdPartyEmailAPI api;

    public EmailServiceAdapter(ThirdPartyEmailAPI api) {
        this.api = api;
    }

    @Override
    public void sendEmail(String to, String message) {
        api.sendTo(to, message);
    }
}

