public class MilitaryDictator extends Leader implements PowerActions {
    String militaryRank;

    public MilitaryDictator(String name, String country, int yearsInPower, String militaryRank) {
        super(name, country, yearsInPower);
        this.militaryRank = militaryRank;
    }

    @Override
    public void implementPolicy() {
        System.out.println("Implementing policy with military precision.");
    }

    @Override
    public void repressOpposition() {
        System.out.println("Repressing opposition using military force.");
    }

    @Override
    public void holdParade() {
        System.out.println("Holding a grand military parade.");
    }

    @Override
    protected void giveSpeech() {
        System.out.println("As a " + militaryRank + ", I lead with strength and discipline.");
    }

}
