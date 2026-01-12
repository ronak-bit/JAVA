
import java.util.concurrent.TimeUnit;
 
 
 
public class Song {
 


 
    public static final String RESET = "\u001B[0m";
 
    public static final String RED = "\u001B[31m";
 
    public static final String CYAN = "\u001B[36m";
 
    public static final String MAGENTA = "\u001B[35m";
 
    public static final String BOLD = "\u001B[1m";
 
 
    public static void typeText(String text, double charDelay, String color) {
 
        for (char c : text.toCharArray()) {
 
            System.out.print(color + c + RESET);
 
            System.out.flush();
 
            try {
 
                TimeUnit.MILLISECONDS.sleep((long)(charDelay * 1000));
 
            } catch (InterruptedException e) {
 
                Thread.currentThread().interrupt();
 
            }
 
        }
 
        System.out.println();
 
    }
 
 
    public static void printLyrics() {
 
        String[] lyrics = {
 
            "Mein ab kyun hosh may aata nahi?",
 
            "Sukoon yeh dil kyun paata nahi?",
 
            "Kyun torrun khud se jo thay waaday",
 
            "Ke ab yeh ishq nibhaana nahi?",
 
            "Mein morrun tum se jo yeh chehra",
 
            "Dobara nazar milana nahi",
 
            "Yeh duniya jaanay mera dard",
 
            "Tujhe yeh nazar kyun aata nahi?"
 
        };
 
 
        // Estimated total intervals (typing + pause) between line starts (in seconds)
 
        double[] totalIntervals = {0.6, 0.8 , 1.7, 2.0, 2.5, 2.5, 1.9, 1.5};
 
 
        double charDelay = 0.067;
 
 
        System.out.println(BOLD + MAGENTA + "\nPAL PAL By Afusic ~~:\n" + RESET);
 
        try { TimeUnit.MILLISECONDS.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
 
 
        for (int i = 0; i < lyrics.length; i++) {
 
            String color = (i % 2 == 0) ? CYAN : CYAN;
 
 
            // Start time
 
            long start = System.currentTimeMillis();
 
 
            typeText(lyrics[i], charDelay, color);
 
 
            // time taken to type
 
            long elapsedMs = System.currentTimeMillis() - start;
 
            double elapsedSec = elapsedMs / 1000.0;
 
 
            // compute pause = totalInterval - elapsedSec
 
            double pause = totalIntervals[i] - elapsedSec;
 
            if (pause < 0) {
 
                pause = 0;  // don't do negative wait
 
            }
 
 
            try {
 
                TimeUnit.MILLISECONDS.sleep((long)(pause * 1000));
 
            } catch (InterruptedException e) {
 
                Thread.currentThread().interrupt();
 
            }
 
        }
 
 
        System.out.println();
 
        typeText(" Dm Me For Java Code... Ronak ~~~~ ", 0.07, MAGENTA);
 
        System.out.println(RESET);
 
    }
 
 
    public static void main(String[] args) {
 
        printLyrics();
 
    }
 
}


