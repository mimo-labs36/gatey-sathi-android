package app.mimolabs.gateysathi;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class WidgetData {
    static final int[][] BS = new int[][]{
        {31,31,32,31,31,31,30,29,30,29,30,30},
        {31,31,32,31,31,31,30,29,30,29,30,30},
        {31,31,32,31,31,30,30,29,30,30,30,30}
    };
    static final String[] MONTHS = new String[]{"Baisakh","Jestha","Ashadh","Shrawan","Bhadra","Ashwin","Kartik","Mangsir","Poush","Magh","Falgun","Chaitra"};
    static final String[] MONTHS_NE = new String[]{"\u092c\u0948\u0936\u093e\u0916","\u091c\u0947\u0920","\u0905\u0938\u093e\u0930","\u0936\u094d\u0930\u093e\u0935\u0923","\u092d\u093e\u0926\u094d\u0930","\u0906\u0936\u094d\u0935\u093f\u0928","\u0915\u093e\u0930\u094d\u0924\u093f\u0915","\u092e\u0902\u0938\u093f\u0930","\u092a\u094c\u0937","\u092e\u093e\u0918","\u092b\u093e\u0932\u094d\u0917\u0941\u0928","\u091a\u0948\u0924\u094d\u0930"};

    static int[] todayBs() {
        LocalDate epoch = LocalDate.of(2025, 4, 14);
        long days = LocalDate.now().toEpochDay() - epoch.toEpochDay();
        int y = 2082;
        while (y <= 2084) {
            int total = 0;
            for (int n : BS[y - 2082]) total += n;
            if (days < total) break;
            days -= total;
            y++;
        }
        if (y > 2084) y = 2084;
        int m = 1;
        while (m <= 12 && days >= BS[y - 2082][m - 1]) {
            days -= BS[y - 2082][m - 1];
            m++;
        }
        return new int[]{y, m, (int) days + 1};
    }

    static String todayLine() {
        int[] b = todayBs();
        return b[2] + " " + MONTHS[b[1] - 1] + " " + b[0];
    }

    static String todayLineNe() {
        int[] b = todayBs();
        return nepali(b[2]) + " " + MONTHS_NE[b[1] - 1] + " " + nepali(b[0]);
    }

    static String adLine() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("EEE, d MMM yyyy"));
    }

    static String monthGrid() {
        int[] b = todayBs();
        StringBuilder s = new StringBuilder();
        s.append(MONTHS[b[1] - 1]).append(" ").append(b[0]).append("\n");
        int total = BS[b[0] - 2082][b[1] - 1];
        for (int d = 1; d <= total; d++) {
            if (d == b[2]) s.append("[").append(d).append("]");
            else s.append(d);
            s.append(d % 7 == 0 ? "\n" : "  ");
        }
        return s.toString();
    }

    static String surprise() {
        String[] quotes = new String[]{
            "\u0938\u093e\u0928\u094b \u092a\u094d\u0930\u092f\u093e\u0938, \u0920\u0942\u0932\u094b \u092a\u0930\u093f\u0935\u0930\u094d\u0924\u0928\u0964",
            "\u0906\u091c\u0915\u094b \u0926\u093f\u0928 \u0930\u093e\u092e\u094d\u0930\u094b \u092c\u0928\u093e\u0914\u0902\u0964",
            "\u0927\u0948\u0930\u094d\u092f \u0928\u0948 \u0938\u092b\u0932\u0924\u093e\u0915\u094b \u0938\u093e\u0925\u0940 \u0939\u094b\u0964",
            "\u092e\u0941\u0938\u094d\u0915\u093e\u0928 \u0928\u0948 \u0938\u092c\u0948\u092d\u0928\u094d\u0926\u093e \u0930\u093e\u092e\u094d\u0930\u094b \u0938\u0941\u0930\u0941\u0935\u093e\u0924 \u0939\u094b\u0964",
            "\u0906\u092b\u094d\u0928\u094b \u0917\u0924\u0947, \u0906\u092b\u094d\u0928\u094b \u0938\u093e\u0925\u0940\u0964",
            "\u0938\u093e\u0928\u094b \u0915\u0926\u092e \u092a\u0928\u093f \u0905\u0917\u093e\u0921\u093f \u092c\u0922\u094d\u0928\u0941 \u0939\u094b\u0964",
            "\u0938\u092e\u092f\u0915\u094b \u0938\u092e\u094d\u092e\u093e\u0928 \u0917\u0930\u094c\u0902\u0964"
        };
        int i = (int) (LocalDate.now().toEpochDay() % quotes.length);
        return quotes[i] + "\n" + todayLineNe();
    }

    static String nepali(int n) {
        String[] d = new String[]{"\u0966","\u0967","\u0968","\u0969","\u096a","\u096b","\u096c","\u096d","\u096e","\u096f"};
        String s = "" + n;
        String r = "";
        for (char c : s.toCharArray()) r += d[c - '0'];
        return r;
    }
}
