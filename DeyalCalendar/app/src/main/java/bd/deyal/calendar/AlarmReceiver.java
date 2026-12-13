package bd.deyal.calendar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            String title = intent.getStringExtra("title");
            String body = intent.getStringExtra("body");
            if (title == null) title = "স্মরণ";
            if (body == null) body = "";
            Scheduler.notifyNow(context, intent.getIntExtra("id", 1), title, body);
        } catch (Exception e) {
            // কিছু না করে চুপ থাকা
        }
    }
}
