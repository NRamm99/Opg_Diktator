public abstract class Leader {
    String name;
    String country;
    int yearsInPower;

    protected Leader(String name, String country, int yearsInPower) {
        this.name = name;
        this.country = country;
        this.yearsInPower = yearsInPower;

    }

    protected abstract void giveSpeech();

    protected void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("Country: " + country);
        System.out.println("Years in Power: " + yearsInPower);
    }
}
