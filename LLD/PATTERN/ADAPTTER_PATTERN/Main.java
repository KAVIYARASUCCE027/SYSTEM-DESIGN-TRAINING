package LLD.PATTERN.ADAPTTER_PATTERN;

public class Main {
    public static void main(String[] args) {
        ThirdPartyEmailAPI thirdParty = new ThirdPartyEmailAPI();
        EmailService email = new EmailServiceAdapter(thirdParty);
        email.sendEmail("kavi@gmail.com", "Hello from Adapter!");
    }
}
