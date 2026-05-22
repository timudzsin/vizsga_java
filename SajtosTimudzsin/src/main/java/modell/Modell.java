package modell;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Modell() {
    private List<char> szoveg;

    public Modell() {
        this.szoveg = Files.readAllLines(Path.of("szoveg.txt"));
    }
    public Modell(String fajlNev) {
        this.szoveg = Files.readAllLines(Path.of(fajlNev));
    }

    public int OBetukSzama() {
        int db = 0;
        for (int i = 0; i < szoveg.size(); i++) {
            if(szoveg.get(i) == 'o') {
                db++;
            }
        }
        return db;
    }

    public char LegritkabbBetu() {
        Map<char, Integer> statisztika = new HashMap<>();
        for(int i = 0; i < szoveg.size(); i++){
            if(statisztika.containsKey(szoveg.get(i)))
            {
                System.out.println("asd");
            }
            statisztika.put(szoveg.get(i), 1);
        }
        
        return 'k';
    }

    public List<char> Csere() {
        for (int i = 0; i < szoveg.size(); i++) {
            if(szoveg.get(i) == 'o') {
                szoveg.set(i, 'x');
            }
        }
        return szoveg;
    }

    public List<char> getSzoveg() {
        return szoveg;
    }
}