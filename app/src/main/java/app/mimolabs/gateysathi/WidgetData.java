package app.mimolabs.gateysathi;
import java.time.LocalDate;import java.time.format.DateTimeFormatter;import java.util.*;
public class WidgetData {
 static final int[][] BS={{31,31,32,31,31,31,30,29,30,29,30,30},{31,31,32,31,31,31,30,29,30,29,30,30},{31,31,32,31,31,30,30,29,30,30,30,30}};
 // 2082,2083,2084 fallback for widget display; full converter remains in app
 static final String[] MONTHS={"Baisakh","Jestha","Ashadh","Shrawan","Bhadra","Ashwin","Kartik","Mangsir","Poush","Magh","Falgun","Chaitra"};
 static final String[] MONTHS_NE={"बैशाख","जेठ","असार","श्रावण","भाद्र","आश्विन","कार्तिक","मंसिर","पौष","माघ","फाल्गुन","चैत्र"};
 static int[] todayBs(){LocalDate epoch=LocalDate.of(2025,4,14);long days=LocalDate.now().toEpochDay()-epoch.toEpochDay();int y=2082;while(days>=365){int total=0;for(int n:BS[y-2082])total+=n;if(days<total)break;days-=total;y++;if(y>2084){y=2084;break}}int m=1;while(m<=12&&days>=BS[y-2082][m-1]){days-=BS[y-2082][m-1];m++}return new int[]{y,m,(int)days+1};}
 static String todayLine(){int[] b=todayBs();return b[2]+" "+MONTHS[b[1]-1]+" "+b[0];}
 static String todayLineNe(){int[] b=todayBs();return nepali(b[2])+" "+MONTHS_NE[b[1]-1]+" "+nepali(b[0]);}
 static String adLine(){return LocalDate.now().format(DateTimeFormatter.ofPattern("EEE, d MMM yyyy"));}
 static String monthGrid(){int[] b=todayBs();StringBuilder s=new StringBuilder();s.append(MONTHS[b[1]-1]).append(" ").append(b[0]).append("\n");int total=BS[b[0]-2082][b[1]-1];for(int d=1;d<=total;d++){if(d==b[2])s.append("[").append(d).append("]");else s.append(d);s.append(d%7==0?"\n":"  ");}return s.toString();}
 static String surprise(){String[] quotes={"सानो प्रयास, ठूलो परिवर्तन।","आजको दिन राम्रो बनाऔं।","धैर्य नै सफलताको साथी हो।","मुस्कान नै सबैभन्दा राम्रो सुरुवात हो।","आफ्नो गते, आफ्नो साथी।","सानो कदम पनि अगाडि बढ्नु हो।","समयको सम्मान गरौं।"};int i=(int)(LocalDate.now().toEpochDay()%quotes.length);return quotes[i]+"\n"+todayLineNe();}
 static String nepali(int n){String[] d={"०","१","२","३","४","५","६","७","८","९"};String s=""+n,r="";for(char c:s.toCharArray())r+=d[c-'0'];return r;}
}
