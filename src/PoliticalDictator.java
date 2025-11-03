public class PoliticalDictator extends Leader implements PowerActions {
    String politicalParty;

    public PoliticalDictator(String name, String country, int yearsInPower, String politicalParty) {
        super(name, country, yearsInPower);
        this.politicalParty = politicalParty;
    }

    @Override
    public void implementPolicy() {
        System.out.println("Implementing policy through political channels.");
    }

    @Override
    public void repressOpposition() {
        System.out.println("Repressing opposition using political influence.");
    }

    @Override
    public void holdParade() {
        System.out.println("Holding a grand political rally.");
    }

    @Override
    protected void giveSpeech() {
        System.out.println("As a member of the " + politicalParty + ", I lead with vision and strategy.");
    }

}
