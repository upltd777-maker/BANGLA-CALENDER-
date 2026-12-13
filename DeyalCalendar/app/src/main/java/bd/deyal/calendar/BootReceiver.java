package bd.deyal.calendar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            Scheduler.restore(context);
        } catch (Exception e) {
            // কিছু না করে চুপ থাকা
        }
    }
}
