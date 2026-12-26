package app.mimolabs.gateysathi;
import android.app.PendingIntent;import android.appwidget.*;import android.content.*;import android.widget.RemoteViews;
public class TodayWidgetProvider extends AppWidgetProvider {
 public void onUpdate(Context c,AppWidgetManager m,int[] ids){for(int id:ids)update(c,m,id);}
 static void update(Context c,AppWidgetManager m,int id){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget_today);String theme=c.getSharedPreferences("widgets",0).getString("theme_"+id,"transparent");int bg=theme.equals("dark")?R.drawable.widget_dark:theme.equals("white")?R.drawable.widget_white:R.drawable.widget_transparent;v.setInt(R.id.widgetRoot,"setBackgroundResource",bg);int color=theme.equals("dark")?0xFFFFFFFF:0xFF14231F;v.setTextColor(R.id.widgetTitle,color);v.setTextColor(R.id.widgetBody,color);v.setTextColor(R.id.widgetSub,color);
  v.setTextViewText(R.id.widgetTitle,WidgetData.todayLineNe());
  v.setTextViewText(R.id.widgetBody,WidgetData.todayLine());
  v.setTextViewText(R.id.widgetSub,WidgetData.adLine());
  Intent i=new Intent(c,MainActivity.class);PendingIntent p=PendingIntent.getActivity(c,id,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);v.setOnClickPendingIntent(R.id.widgetRoot,p);m.updateAppWidget(id,v);}
}
