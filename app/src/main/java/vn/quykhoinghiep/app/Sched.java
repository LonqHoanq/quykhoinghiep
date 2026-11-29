package vn.quykhoinghiep.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import java.util.Calendar;

class Sched {
    static PendingIntent pi(Context c, int k) {
        Intent i = new Intent(c, AlarmReceiver.class);
        i.putExtra("k", k);
        return PendingIntent.getBroadcast(c, k, i,
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
    }

    static void apply(Context c) {
        try {
            SharedPreferences p = c.getSharedPreferences("q", 0);
            AlarmManager am = c.getSystemService(AlarmManager.class);
            for (int k = 0; k < 12; k++) am.cancel(pi(c, k));
            if (!p.getBoolean("on", false)) return;
            String[] ts = p.getString("times", "").split(",");
            for (int k = 0; k < ts.length && k < 12; k++) {
                String[] hm = ts[k].trim().split(":");
                if (hm.length != 2) continue;
                Calendar cal = Calendar.getInstance();
                cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(hm[0]));
                cal.set(Calendar.MINUTE, Integer.parseInt(hm[1]));
                cal.set(Calendar.SECOND, 0);
                cal.set(Calendar.MILLISECOND, 0);
                if (cal.getTimeInMillis() <= System.currentTimeMillis()) cal.add(Calendar.DAY_OF_YEAR, 1);
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi(c, k));
            }
        } catch (Exception e) {
            // bỏ qua
        }
    }
}
