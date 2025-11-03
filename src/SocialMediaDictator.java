public class SocialMediaDictator extends Leader {
    String platform;

    public SocialMediaDictator(String name, String country, int yearsInPower, String platform) {
        super(name, country, yearsInPower);
        this.platform = platform;
    }

    @Override
    protected void giveSpeech() {
        System.out.println("Using " + platform + " to reach my followers and assert my power.");
    }
}
