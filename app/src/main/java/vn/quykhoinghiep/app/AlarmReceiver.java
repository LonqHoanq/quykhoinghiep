package vn.quykhoinghiep.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        SharedPreferences p = c.getSharedPreferences("q", 0);
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        if (p.getBoolean("on", false) && !today.equals(p.getString("paid", ""))) {
            Notifier.show(c, "Quỹ Khởi Nghiệp",
                    p.getString("user", "Bạn") + " ơi, hôm nay bạn chưa nộp quỹ 💰", 1);
        }
        Sched.apply(c);
    }
}
