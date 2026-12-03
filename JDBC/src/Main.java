import Entity.Document;
import Entity.Dvd;

import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Document> documents = new ArrayList<>();

        documents.add(new Dvd("D01", "Atlantique", 2019, "Maty DIOP", 105));
        documents.add(new Dvd("D02", "Try", 2012, "Alain GOMIS", 130));

        int total = 0;
        for (Document doc : documents) {
            System.out.println(doc + " | Prix : " + doc.calculerPrix() + " F");
            total = total + doc.calculerPrix();
        }
        System.out.println("total : " + total + " F");
    }
}
