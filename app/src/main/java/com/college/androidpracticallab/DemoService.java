package com.college.androidpracticallab;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

/** Minimal started Service lifecycle demonstration for Practical 9. */
public class DemoService extends Service {
    private static final String TAG = "DemoService";
    @Override public void onCreate() { super.onCreate(); Log.d(TAG,"onCreate"); }
    @Override public int onStartCommand(Intent intent,int flags,int startId) {
        Log.d(TAG,"onStartCommand");
        return START_NOT_STICKY;
    }
    @Override public void onDestroy() { Log.d(TAG,"onDestroy"); super.onDestroy(); }
    @Override public IBinder onBind(Intent intent) { return null; }
}
