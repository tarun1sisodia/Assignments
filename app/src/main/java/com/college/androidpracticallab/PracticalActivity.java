package com.college.androidpracticallab;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Simple, self-contained practical screens.
 * Each screen demonstrates the corresponding native Android API.
 */
public class PracticalActivity extends Activity implements SensorEventListener {
    public static final String EXTRA_NUMBER = "practical_number";
    private static final String ACTION_DEMO = "com.college.androidpracticallab.DEMO_MESSAGE";

    private int number;
    private LinearLayout content;
    private TextView output;
    private SensorManager sensorManager;
    private LocationManager locationManager;
    private BroadcastReceiver receiver;
    private boolean receiverRegistered;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        number = getIntent().getIntExtra(EXTRA_NUMBER, 1);
        buildShell();
        renderPractical();
        log("onCreate");
    }

    private void buildShell() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(247,249,253));
        root.setPadding(dp(18), dp(14), dp(18), dp(18));

        Button back = new Button(this);
        back.setText("← Back to practicals");
        back.setAllCaps(false);
        back.setOnClickListener(v -> finish());
        root.addView(back, new LinearLayout.LayoutParams(-1, dp(48)));

        TextView title = new TextView(this);
        title.setText(String.format(Locale.getDefault(), "Practical %02d", number));
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.rgb(22,39,68));
        title.setPadding(0, dp(12), 0, dp(4));
        root.addView(title);

        output = new TextView(this);
        output.setText("Try the controls below.");
        output.setTextSize(15);
        output.setTextColor(Color.rgb(60,70,85));
        output.setPadding(0, dp(8), 0, dp(12));
        root.addView(output);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
    }

    private void renderPractical() {
        switch (number) {
            case 1: gui(); break;
            case 2: layouts(); break;
            case 3: lifecycle(); break;
            case 4: explicitIntent(); break;
            case 5: calculator(); break;
            case 6: fragmentLifecycle(); break;
            case 7: implicitIntents(); break;
            case 8: broadcasts(); break;
            case 9: services(); break;
            case 10: graphics(); break;
            case 11: database(); break;
            case 12: accelerometer(); break;
            case 13: threading(); break;
            case 14: gps(); break;
            default: addText("Unknown practical.");
        }
    }

    private void gui() {
        addText("GUI components, fonts and colours");
        EditText name = edit("Enter your name");
        android.widget.CheckBox check = new android.widget.CheckBox(this);
        check.setText("I have completed this practical");
        content.addView(check);
        android.widget.RadioGroup group = new android.widget.RadioGroup(this);
        android.widget.RadioButton rb1 = new android.widget.RadioButton(this);
        rb1.setText("Java"); rb1.setId(View.generateViewId());
        android.widget.RadioButton rb2 = new android.widget.RadioButton(this);
        rb2.setText("XML"); rb2.setId(View.generateViewId());
        group.addView(rb1); group.addView(rb2); content.addView(group);
        Button show = button("Show selected values");
        show.setOnClickListener(v -> output.setText("Hello " + name.getText()
            + "\nCompleted: " + check.isChecked()
            + "\nSelected: " + (group.getCheckedRadioButtonId() == rb1.getId() ? "Java" :
            group.getCheckedRadioButtonId() == rb2.getId() ? "XML" : "None")));
        add(show);
        TextView sample = new TextView(this);
        sample.setText("Styled TextView — bold, 22sp, blue");
        sample.setTextSize(22); sample.setTypeface(null, Typeface.BOLD);
        sample.setTextColor(Color.BLUE); add(sample);
    }

    private void layouts() {
        addText("Layout managers and event listeners");
        addText("This screen uses a vertical LinearLayout. The buttons below demonstrate click listeners.");
        Button first = button("Change message");
        first.setOnClickListener(v -> output.setText("Button click listener executed."));
        add(first);
        Button second = button("Show current time");
        second.setOnClickListener(v -> output.setText("System time: " +
            java.text.DateFormat.getDateTimeInstance().format(new java.util.Date())));
        add(second);
        android.widget.GridLayout grid = new android.widget.GridLayout(this);
        grid.setColumnCount(2);
        for (int i=1;i<=4;i++) {
            Button b=button("Grid item "+i);
            b.setOnClickListener(v -> output.setText(((Button)v).getText()+" clicked"));
            grid.addView(b);
        }
        add(grid);
    }

    private void lifecycle() {
        addText("Open a dedicated Activity to observe real lifecycle callbacks on screen and in Logcat.");
        Button open=button("Open lifecycle demonstration"); add(open);
        open.setOnClickListener(v -> startActivity(new Intent(this, Practical3LifecycleActivity.class)));
    }

    private void explicitIntent() {
        addText("Pass a message to another Activity using an explicit Intent.");
        EditText message = edit("Message to pass");
        Button send = button("Open message screen");
        send.setOnClickListener(v -> {
            Intent intent = new Intent(this, MessageActivity.class);
            intent.putExtra("message", message.getText().toString());
            startActivity(intent);
        });
        add(send);
    }

    private void calculator() {
        addText("Enter two numbers and choose an operation.");
        EditText a = edit("First number");
        EditText b = edit("Second number");
        Button plus=button("Add  (+)"); add(plus);
        plus.setOnClickListener(v -> calculate(a,b,0));
        Button minus=button("Subtract  (−)"); add(minus);
        minus.setOnClickListener(v -> calculate(a,b,1));
        Button multiply=button("Multiply  (×)"); add(multiply);
        multiply.setOnClickListener(v -> calculate(a,b,2));
        Button divide=button("Divide  (÷)"); add(divide);
        divide.setOnClickListener(v -> calculate(a,b,3));
    }

    private void calculate(EditText a, EditText b, int op) {
        try {
            double x=Double.parseDouble(a.getText().toString().trim());
            double y=Double.parseDouble(b.getText().toString().trim());
            if(op==3 && y==0) { output.setText("Cannot divide by zero."); return; }
            double result=op==0?x+y:op==1?x-y:op==2?x*y:x/y;
            output.setText("Result: "+result);
        } catch(Exception e) { output.setText("Enter valid numbers in both fields."); }
    }

    private void fragmentLifecycle() {
        addText("Fragment lifecycle demonstration");
        addText("Press Add Fragment, then Remove Fragment. Lifecycle callbacks appear on screen and in Logcat.");
        Button addFragment = button("Add Fragment"); add(addFragment);
        Button removeFragment = button("Remove Fragment"); add(removeFragment);
        android.widget.FrameLayout frame = new android.widget.FrameLayout(this);
        frame.setId(View.generateViewId());
        add(frame, 220);
        addFragment.setOnClickListener(v -> {
            getFragmentManager().beginTransaction()
                .replace(frame.getId(), new DemoFragment()).commit();
        });
        removeFragment.setOnClickListener(v -> {
            android.app.Fragment fragment = getFragmentManager().findFragmentById(frame.getId());
            if (fragment != null) getFragmentManager().beginTransaction().remove(fragment).commit();
            else output.setText("No Fragment is currently attached.");
        });
    }

    private void implicitIntents() {
        addText("Launch another app using implicit intents.");
        Button web=button("Open Android Developers website"); add(web);
        web.setOnClickListener(v -> launch(new Intent(Intent.ACTION_VIEW, Uri.parse("https://developer.android.com"))));
        Button dial=button("Open phone dialer"); add(dial);
        dial.setOnClickListener(v -> launch(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:"))));
        Button share=button("Share a message"); add(share);
        share.setOnClickListener(v -> {
            Intent i=new Intent(Intent.ACTION_SEND); i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT,"Hello from Android Practical Lab");
            launch(Intent.createChooser(i,"Share using"));
        });
    }

    private void launch(Intent intent) {
        try { startActivity(intent); }
        catch(Exception e) { output.setText("No compatible application was found."); }
    }

    private void broadcasts() {
        addText("Register a BroadcastReceiver, then send a custom broadcast from this screen.");
        output.setText("Receiver is ready.");
        receiver = new BroadcastReceiver() {
            @Override public void onReceive(Context context, Intent intent) {
                output.setText("Broadcast received: " + intent.getStringExtra("message"));
            }
        };
        IntentFilter filter = new IntentFilter(ACTION_DEMO);
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(receiver, filter);
        }
        receiverRegistered = true;
        Button send=button("Send custom broadcast"); add(send);
        send.setOnClickListener(v -> {
            Intent i=new Intent(ACTION_DEMO);
            i.setPackage(getPackageName());
            i.putExtra("message","Hello! Custom broadcast received successfully.");
            sendBroadcast(i);
        });
    }

    private void services() {
        addText("Start and stop a simple Android Service.");
        Button start=button("Start Service"); add(start);
        Button stop=button("Stop Service"); add(stop);
        start.setOnClickListener(v -> {
            startService(new Intent(this, DemoService.class));
            output.setText("Service start requested. Check Logcat: DemoService.");
        });
        stop.setOnClickListener(v -> {
            stopService(new Intent(this, DemoService.class));
            output.setText("Service stop requested. Check Logcat: DemoService.");
        });
    }

    private void graphics() {
        addText("Custom View drawing with Canvas and Paint.");
        add(new ShapeView(this), 280);
    }

    private void database() {
        addText("SQLite database: insert, view and delete student records.");
        EditText roll=edit("Roll number");
        EditText name=edit("Student name");
        EditText course=edit("Course");
        StudentDb db=new StudentDb(this);
        Button save=button("Save student"); add(save);
        save.setOnClickListener(v -> {
            if(roll.length()==0 || name.length()==0 || course.length()==0) {
                output.setText("Fill all three fields."); return;
            }
            boolean inserted=db.insert(roll.getText().toString(),name.getText().toString(),course.getText().toString());
            output.setText(inserted?"Student saved in SQLite database.":"Roll number already exists.");
        });
        Button view=button("View all students"); add(view);
        view.setOnClickListener(v -> output.setText(db.getAll()));
        Button delete=button("Delete by roll number"); add(delete);
        delete.setOnClickListener(v -> output.setText(db.delete(roll.getText().toString())?
            "Student deleted.":"No student found with that roll number."));
    }

    private void accelerometer() {
        addText("Move your device to observe accelerometer X, Y and Z values.");
        sensorManager=(SensorManager)getSystemService(SENSOR_SERVICE);
        Sensor sensor=sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if(sensor==null) { output.setText("This device has no accelerometer."); return; }
        sensorManager.registerListener(this,sensor,SensorManager.SENSOR_DELAY_NORMAL);
        output.setText("Waiting for sensor readings…");
    }

    @Override public void onSensorChanged(SensorEvent event) {
        if(number==12 && event.sensor.getType()==Sensor.TYPE_ACCELEROMETER) {
            output.setText(String.format(Locale.getDefault(),
                "Accelerometer readings\nX: %.2f m/s²\nY: %.2f m/s²\nZ: %.2f m/s²",
                event.values[0],event.values[1],event.values[2]));
        }
    }
    @Override public void onAccuracyChanged(Sensor sensor,int accuracy) { }

    private void threading() {
        addText("Run a small task on a background thread without blocking the UI.");
        Button run=button("Start background task"); add(run);
        run.setOnClickListener(v -> {
            run.setEnabled(false);
            output.setText("Task started…");
            ExecutorService executor=Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                try { Thread.sleep(2500); }
                catch(InterruptedException e) { Thread.currentThread().interrupt(); }
                mainHandler.post(() -> {
                    output.setText("Background task finished. UI updated on the main thread.");
                    run.setEnabled(true);
                    executor.shutdown();
                });
            });
        });
    }

    private void gps() {
        addText("Read the device location using Android LocationManager and GPS.");
        Button locate=button("Get GPS location"); add(locate);
        locate.setOnClickListener(v -> getGpsLocation());
    }

    private void getGpsLocation() {
        if(Build.VERSION.SDK_INT>=23 &&
            checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED &&
            checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION)!=PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION},101);
            return;
        }
        try {
            locationManager=(LocationManager)getSystemService(LOCATION_SERVICE);
            if(!locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                output.setText("GPS is disabled. Enable Location in device settings.");
                return;
            }
            Location last=locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            if(last!=null) showLocation(last);
            LocationListener listener = new LocationListener() {
                @Override public void onLocationChanged(Location location) { showLocation(location); locationManager.removeUpdates(this); }
                @Override public void onProviderEnabled(String provider) { }
                @Override public void onProviderDisabled(String provider) { output.setText("GPS disabled."); }
            };
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,1000,0,listener,Looper.getMainLooper());
            output.setText("Waiting for GPS fix… Go outdoors if necessary.");
            mainHandler.postDelayed(() -> {
                try { locationManager.removeUpdates(listener); }
                catch(SecurityException ignored) { }
            },30000);
        } catch(SecurityException e) {
            output.setText("Location permission was not granted.");
        } catch(Exception e) {
            output.setText("Unable to get location: "+e.getMessage());
        }
    }

    private void showLocation(Location l) {
        output.setText(String.format(Locale.getDefault(),
            "Latitude: %.6f\nLongitude: %.6f\nAccuracy: %.1f metres",
            l.getLatitude(),l.getLongitude(),l.getAccuracy()));
    }

    @Override public void onRequestPermissionsResult(int requestCode,String[] permissions,int[] results) {
        super.onRequestPermissionsResult(requestCode,permissions,results);
        if(requestCode==101) {
            boolean granted=false;
            for(int r:results) if(r==PackageManager.PERMISSION_GRANTED) granted=true;
            if(granted) getGpsLocation(); else output.setText("Location permission denied.");
        }
    }

    private void addText(String text) {
        TextView t=new TextView(this); t.setText(text); t.setTextSize(16);
        t.setTextColor(Color.rgb(55,65,81)); t.setPadding(0,dp(8),0,dp(12)); add(t);
    }
    private EditText edit(String hint) {
        EditText e=new EditText(this); e.setSingleLine(true); e.setHint(hint);
        e.setTextSize(TypedValue.COMPLEX_UNIT_SP,16);
        add(e); return e;
    }
    private Button button(String text) {
        Button b=new Button(this); b.setText(text); b.setAllCaps(false); return b;
    }
    private void add(View v) { add(v,ViewGroup.LayoutParams.WRAP_CONTENT); }
    private void add(View v,int height) {
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,
            height==ViewGroup.LayoutParams.WRAP_CONTENT ? -2 : dp(height));
        lp.bottomMargin=dp(8); content.addView(v,lp);
    }
    private int dp(int n) { return (int)(n*getResources().getDisplayMetrics().density+0.5f); }
    private void log(String method) { android.util.Log.d("PracticalLifecycle",method); }

    @Override protected void onStart() { super.onStart(); log("onStart"); }
    @Override protected void onResume() { super.onResume(); log("onResume"); }
    @Override protected void onPause() { log("onPause"); super.onPause(); }
    @Override protected void onStop() { log("onStop"); super.onStop(); }
    @Override protected void onDestroy() {
        log("onDestroy");
        if(sensorManager!=null) sensorManager.unregisterListener(this);
        if(receiverRegistered) { unregisterReceiver(receiver); receiverRegistered=false; }
        super.onDestroy();
    }

    /** A custom View drawing four basic graphical primitives. */
    private static class ShapeView extends View {
        private final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
        ShapeView(Context c) { super(c); setBackgroundColor(Color.WHITE); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth();
            p.setStrokeWidth(7); p.setColor(Color.BLUE);
            c.drawLine(25,35,w-25,35,p);
            p.setColor(Color.rgb(35,150,95)); c.drawCircle(w/2,105,42,p);
            p.setColor(Color.rgb(240,165,35)); c.drawRect(35,175,w-35,245,p);
            p.setColor(Color.DKGRAY); p.setTextSize(22);
            c.drawText("Canvas: line • circle • rectangle • text",20,270,p);
        }
    }

    public static class DemoFragment extends android.app.Fragment {
        @Override public void onAttach(Context c) { super.onAttach(c); android.util.Log.d("FragmentLifecycle","onAttach"); }
        @Override public void onCreate(Bundle b) { super.onCreate(b); android.util.Log.d("FragmentLifecycle","onCreate"); }
        @Override public View onCreateView(android.view.LayoutInflater i,ViewGroup c,Bundle b) {
            android.util.Log.d("FragmentLifecycle","onCreateView");
            TextView t=new TextView(getActivity()); t.setText("Real Android Fragment is now visible."); t.setTextSize(18); t.setPadding(20,30,20,30); return t;
        }
        @Override public void onStart() { super.onStart(); android.util.Log.d("FragmentLifecycle","onStart"); }
        @Override public void onResume() { super.onResume(); android.util.Log.d("FragmentLifecycle","onResume"); }
        @Override public void onPause() { android.util.Log.d("FragmentLifecycle","onPause"); super.onPause(); }
        @Override public void onStop() { android.util.Log.d("FragmentLifecycle","onStop"); super.onStop(); }
        @Override public void onDestroyView() { android.util.Log.d("FragmentLifecycle","onDestroyView"); super.onDestroyView(); }
        @Override public void onDestroy() { android.util.Log.d("FragmentLifecycle","onDestroy"); super.onDestroy(); }
        @Override public void onDetach() { android.util.Log.d("FragmentLifecycle","onDetach"); super.onDetach(); }
    }

    public static class MessageActivity extends Activity {
        @Override protected void onCreate(Bundle b) {
            super.onCreate(b);
            TextView t=new TextView(this);
            t.setText("Message received through explicit Intent:\n\n"+
                getIntent().getStringExtra("message"));
            t.setTextSize(22); t.setPadding(24,24,24,24);
            setContentView(t);
        }
    }
}
