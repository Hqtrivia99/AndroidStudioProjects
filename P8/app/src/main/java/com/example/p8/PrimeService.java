package com.example.p8;

import android.app.*;
import android.content.Context; import android.content.Intent; import android.os.*;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;


public class PrimeService extends Service {


    public static final int RESULT_PROGRESS = 1;

    public static final int RESULT_PRIME_FOUND = 2; public static final int RESULT_DONE = 3;
    public static final int RESULT_ERROR = 4;


    private static final String CHANNEL_ID = "prime_channel_id";


    @Override
    public void onCreate() { super.onCreate();
        createNotificationChannel();
    }


    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) {
            stopSelf(startId);
            return START_NOT_STICKY;
        }
        long lower = intent.getLongExtra("lower", 2);
        long upper = intent.getLongExtra("upper", 2);
        ResultReceiver receiver = intent.getParcelableExtra("receiver");


        new Thread(() -> { try {
            runPrimeSearch(lower, upper, receiver);
            postCompletionNotification(lower, upper);
        } catch (Exception e) { if (receiver != null) {
            Bundle b = new Bundle();

            b.putString("error", e.getMessage()); receiver.send(RESULT_ERROR, b);
        }
        } finally {
            stopSelf(startId);
        }
        }).start();


        return START_NOT_STICKY;
    }


    private void runPrimeSearch(long lower, long upper, ResultReceiver receiver)
    {
        int total = (int) Math.max(0, upper - lower + 1); int checked = 0;
        int found = 0;


        for (long n = lower; n <= upper; n++) { if (isPrime(n)) {
            found++;
            if (receiver != null) {
                Bundle primeBundle = new Bundle(); primeBundle.putInt("prime", (int) n);
                receiver.send(RESULT_PRIME_FOUND, primeBundle);
            }

        }
            checked++;
            if (receiver != null && checked % 200 == 0) { // throttle progress updates
                Bundle prog = new Bundle();
                prog.putInt("checked", checked); prog.putInt("total", total);
                receiver.send(RESULT_PROGRESS, prog);
            }
        }


        if (receiver != null) {
            Bundle done = new Bundle(); done.putInt("count", found);
            receiver.send(RESULT_DONE, done);
        }
    }


// Basic primality test (good enough for mid-sized ranges)
private boolean isPrime(long n) {
if (n < 2) return false;
if (n % 2 == 0) return n == 2; if (n % 3 == 0) return n == 3;
    long limit = (long) Math.sqrt(n); for (long i = 5; i <= limit; i += 6) {
        if (n % i == 0 || n % (i + 2) == 0) return false;

    }
return true;
}


private void postCompletionNotification(long lower, long upper) { Context ctx = this;

    Intent openAppIntent = new Intent(ctx, MainActivity.class); openAppIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
            Intent.FLAG_ACTIVITY_CLEAR_TASK);
    PendingIntent pendingIntent = PendingIntent.getActivity( ctx, 0, openAppIntent,
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.M
                    ? PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT
                    : PendingIntent.FLAG_UPDATE_CURRENT
    );


    Notification notification = new NotificationCompat.Builder(ctx, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Prime search finished")
            .setContentText("Completed for range " + lower + " to " + upper)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build();

    NotificationManagerCompat.from(ctx).notify((int) System.currentTimeMillis(), notification);
}


private void createNotificationChannel() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        String name = "Prime Notifications";
        String desc = "Notifies when prime search completes";
        int importance = NotificationManager.IMPORTANCE_DEFAULT;
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
        channel.setDescription(desc);
        NotificationManager nm = getSystemService(NotificationManager.class); if (nm != null) nm.createNotificationChannel(channel);
    }
}


@Override
public IBinder onBind(Intent intent) { return null; // Started service, not bound
}
}
