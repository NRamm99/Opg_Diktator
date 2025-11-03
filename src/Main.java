import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Leader> leaders = List.of(
                new PoliticalDictator("Augusto Ironhand", "Republic of Vardos", 22, "National Unity Party"),
                new MilitaryDictator("General Kora Vex", "Zerath Empire", 18, "Field Marshal"),
                new PoliticalDictator("Lucien Drax", "Federation of Oros", 14, "People’s Reform Front"),
                new MilitaryDictator("Commander Selvar Kane", "Iron Dominion", 27, "Supreme Commander"),
                new PoliticalDictator("Helena Voss", "Union of Meridia", 9, "Progress Alliance"),
                new SocialMediaDictator("Zara Byte", "Cybersia", 5, "InstaFace"));
        clearConsole();
        for (Leader leader : leaders) {
            leader.printDetails();
            leader.giveSpeech();
            if (leader instanceof PowerActions actions) {
                actions.implementPolicy();
                actions.repressOpposition();
                actions.holdParade();
                System.out.println("-----------------------\n");
            }
        }
    }

    private static void clearConsole() {
        for (int i = 0; i < 50; ++i)
            System.out.println();
    }
}
