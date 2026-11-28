package com.college.androidpracticallab;

import android.Manifest;
import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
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
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

public class PracticalActivity extends Activity implements SensorEventListener {
    public static final String EXTRA_NUMBER = "practical_number";
    private static final String ACTION_MESSAGE = "com.college.androidpracticallab.DEMO_MESSAGE";
    private static final int LOCATION_PERMISSION = 10;

    private int number;
    private TextView output;
    private SensorManager sensorManager;
    private Sensor accelerometer;
    private LocationManager locationManager;
    private LocationListener locationListener;
    private BroadcastReceiver receiver;
    private StudentDb studentDb;
    private boolean receiverRegistered;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        number = getIntent().getIntExtra(EXTRA_NUMBER, 1);
        if (number < 1 || number > 14) {
            finish();
            return;
        }

        setContentView(R.layout.activity_practical);
        output = findViewById(R.id.output);
        ((TextView) findViewById(R.id.practical_title)).setText(
                "Practical " + number + ": " + titleFor(number));
        findViewById(R.id.back_button).setOnClickListener(view -> finish());

        int[] pages = {
                R.id.page_01, R.id.page_02, R.id.page_03, R.id.page_04,
                R.id.page_05, R.id.page_06, R.id.page_07, R.id.page_08,
                R.id.page_09, R.id.page_10, R.id.page_11, R.id.page_12,
                R.id.page_13, R.id.page_14
        };
        for (int i = 0; i < pages.length; i++) {
            findViewById(pages[i]).setVisibility(
                    i == number - 1 ? View.VISIBLE : View.GONE);
        }

        switch (number) {
            case 1: setupGui(); break;
            case 2: setupLayouts(); break;
            case 3: recordLifecycle("onCreate"); break;
            case 4: setupExplicitIntent(); break;
            case 5: setupCalculator(); break;
            case 6: setupFragment(); break;
            case 7: setupImplicitIntents(); break;
            case 8: setupBroadcast(); break;
            case 9: setupService(); break;
            case 11: setupDatabase(); break;
            case 12: setupAccelerometer(); break;
            case 13: setupThread(); break;
            case 14: setupLocation(); break;
            default: break;
        }
    }

    private String titleFor(int practical) {
        return getResources().getStringArray(R.array.practical_titles)[practical - 1];
    }

    private void setupGui() {
        EditText name = findViewById(R.id.name_input);
        android.widget.CheckBox completed = findViewById(R.id.completed_check);
        android.widget.RadioGroup language = findViewById(R.id.language_group);
        findViewById(R.id.show_values).setOnClickListener(view -> {
            int selectedId = language.getCheckedRadioButtonId();
            String selected = selectedId == R.id.java_radio ? "Java"
                    : selectedId == R.id.xml_radio ? "XML" : "None";
            output.setText("Name: " + name.getText().toString().trim()
                    + "\nCompleted: " + completed.isChecked()
                    + "\nSelected: " + selected);
        });
    }

    private void setupLayouts() {
        findViewById(R.id.change_message).setOnClickListener(
                view -> output.setText("Click listener ran."));
        findViewById(R.id.show_time).setOnClickListener(view ->
                output.setText(DateFormat.getDateTimeInstance().format(new Date())));
        int[] ids = {R.id.grid_one, R.id.grid_two, R.id.grid_three, R.id.grid_four};
        for (int id : ids) {
            Button button = findViewById(id);
            button.setOnClickListener(view ->
                    output.setText(button.getText().toString() + " clicked."));
        }
    }

    private void setupExplicitIntent() {
        EditText message = findViewById(R.id.message_input);
        findViewById(R.id.send_message).setOnClickListener(view -> {
            Intent intent = new Intent(this, MessageActivity.class);
            intent.putExtra("message", message.getText().toString());
            startActivity(intent);
        });
    }

    private void setupCalculator() {
        EditText first = findViewById(R.id.first_number);
        EditText second = findViewById(R.id.second_number);
        findViewById(R.id.add).setOnClickListener(view -> calculate(first, second, '+'));
        findViewById(R.id.subtract).setOnClickListener(view -> calculate(first, second, '-'));
        findViewById(R.id.multiply).setOnClickListener(view -> calculate(first, second, '*'));
        findViewById(R.id.divide).setOnClickListener(view -> calculate(first, second, '/'));
    }

    private void calculate(EditText first, EditText second, char operation) {
        try {
            double a = Double.parseDouble(first.getText().toString().trim());
            double b = Double.parseDouble(second.getText().toString().trim());
            if (operation == '/' && b == 0) {
                output.setText("Cannot divide by zero.");
                return;
            }

            double answer;
            switch (operation) {
                case '+': answer = a + b; break;
                case '-': answer = a - b; break;
                case '*': answer = a * b; break;
                default: answer = a / b;
            }
            output.setText("Result: " + answer);
        } catch (NumberFormatException exception) {
            output.setText("Enter a valid number in both fields.");
        }
    }

    private void setupFragment() {
        findViewById(R.id.add_fragment).setOnClickListener(view -> {
            Fragment fragment = getFragmentManager()
                    .findFragmentById(R.id.fragment_container);
            if (fragment == null) {
                getFragmentManager().beginTransaction()
                        .add(R.id.fragment_container, new DemoFragment()).commit();
            }
        });
        findViewById(R.id.remove_fragment).setOnClickListener(view -> {
            Fragment fragment = getFragmentManager()
                    .findFragmentById(R.id.fragment_container);
            if (fragment != null) {
                getFragmentManager().beginTransaction().remove(fragment).commit();
            }
        });
    }

    private void setupImplicitIntents() {
        findViewById(R.id.open_website).setOnClickListener(view ->
                openIntent(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://developer.android.com"))));
        findViewById(R.id.open_dialer).setOnClickListener(view ->
                openIntent(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:"))));
        findViewById(R.id.share_message).setOnClickListener(view -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, "Message from Android Practical Lab");
            openIntent(Intent.createChooser(share, "Share message"));
        });
    }

    private void openIntent(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException exception) {
            output.setText("No app on this device can open that action.");
        }
    }

    private void setupBroadcast() {
        receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                output.setText(intent.getStringExtra("message"));
            }
        };
        findViewById(R.id.send_broadcast).setOnClickListener(view -> {
            Intent message = new Intent(ACTION_MESSAGE);
            message.setPackage(getPackageName());
            message.putExtra("message", "The receiver got this broadcast.");
            sendBroadcast(message);
        });
    }

    private void setupService() {
        findViewById(R.id.start_service).setOnClickListener(view -> {
            startService(new Intent(this, DemoService.class));
            output.setText("Service started. Check Logcat: DemoService.");
        });
        findViewById(R.id.stop_service).setOnClickListener(view -> {
            stopService(new Intent(this, DemoService.class));
            output.setText("Service stopped. Check Logcat: DemoService.");
        });
    }

    private void setupDatabase() {
        EditText roll = findViewById(R.id.roll_input);
        EditText name = findViewById(R.id.student_name_input);
        EditText course = findViewById(R.id.course_input);
        studentDb = new StudentDb(this);

        findViewById(R.id.save_student).setOnClickListener(view -> {
            String rollNumber = roll.getText().toString().trim();
            String studentName = name.getText().toString().trim();
            String studentCourse = course.getText().toString().trim();
            if (rollNumber.isEmpty() || studentName.isEmpty() || studentCourse.isEmpty()) {
                output.setText("Fill in all three fields.");
                return;
            }
            boolean saved = studentDb.insert(rollNumber, studentName, studentCourse);
            output.setText(saved ? "Student saved." : "That roll number already exists.");
        });
        findViewById(R.id.update_student).setOnClickListener(view -> {
            String rollNumber = roll.getText().toString().trim();
            String studentName = name.getText().toString().trim();
            String studentCourse = course.getText().toString().trim();
            if (rollNumber.isEmpty() || studentName.isEmpty() || studentCourse.isEmpty()) {
                output.setText("Fill in all three fields.");
                return;
            }
            boolean updated = studentDb.update(rollNumber, studentName, studentCourse);
            output.setText(updated ? "Student updated." : "Roll number not found.");
        });
        findViewById(R.id.show_students).setOnClickListener(
                view -> output.setText(studentDb.getAll()));
        findViewById(R.id.delete_student).setOnClickListener(view -> {
            boolean deleted = studentDb.delete(roll.getText().toString().trim());
            output.setText(deleted ? "Student deleted." : "Roll number not found.");
        });
    }

    private void setupAccelerometer() {
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        output.setText(accelerometer == null
                ? "This device does not have an accelerometer."
                : "Move the phone to see X, Y and Z readings.");
    }

    private void setupThread() {
        Button run = findViewById(R.id.run_thread);
        run.setOnClickListener(view -> {
            run.setEnabled(false);
            output.setText("Working on a background thread...");
            new Thread(() -> {
                long total = 0;
                for (int i = 1; i <= 500000; i++) total += i;
                long answer = total;
                mainHandler.post(() -> {
                    output.setText("Task finished. Sum: " + answer);
                    run.setEnabled(true);
                });
            }, "practical-worker").start();
        });
    }

    private void setupLocation() {
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        findViewById(R.id.get_location).setOnClickListener(view -> getLocation());
    }

    private void getLocation() {
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION);
            return;
        }

        try {
            if (!locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                output.setText("Turn on Location in phone settings and try again.");
                return;
            }

            Location last = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            if (last != null) showLocation(last);
            else output.setText("Waiting for a GPS reading...");

            if (locationListener == null) {
                locationListener = new LocationListener() {
                    @Override
                    public void onLocationChanged(Location location) {
                        showLocation(location);
                        stopLocationUpdates();
                    }
                    @Override public void onProviderEnabled(String provider) { }
                    @Override public void onProviderDisabled(String provider) {
                        output.setText("GPS was disabled.");
                    }
                    @Override public void onStatusChanged(String provider, int status, Bundle extras) { }
                };
            }
            locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER, 1000, 0, locationListener);
        } catch (SecurityException exception) {
            output.setText("Location permission is required.");
        }
    }

    private void showLocation(Location location) {
        output.setText(String.format(Locale.getDefault(),
                "Latitude: %.6f\nLongitude: %.6f\nAccuracy: %.1f metres",
                location.getLatitude(), location.getLongitude(), location.getAccuracy()));
    }

    private void stopLocationUpdates() {
        if (locationManager != null && locationListener != null) {
            locationManager.removeUpdates(locationListener);
            locationListener = null;
        }
    }

    private void recordLifecycle(String event) {
        Log.d("ActivityLifecycle", event);
        output.append(event + "\n");
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (number == 3) recordLifecycle("onStart");
        if (number == 8 && receiver != null && !receiverRegistered) {
            IntentFilter filter = new IntentFilter(ACTION_MESSAGE);
            if (Build.VERSION.SDK_INT >= 33) {
                registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED);
            } else {
                registerReceiver(receiver, filter);
            }
            receiverRegistered = true;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (number == 3) recordLifecycle("onResume");
        if (number == 12 && accelerometer != null) {
            sensorManager.registerListener(
                    this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        if (number == 3) recordLifecycle("onPause");
        if (sensorManager != null) sensorManager.unregisterListener(this);
        stopLocationUpdates();
        super.onPause();
    }

    @Override
    protected void onStop() {
        if (number == 3) recordLifecycle("onStop");
        if (receiverRegistered) {
            unregisterReceiver(receiver);
            receiverRegistered = false;
        }
        super.onStop();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        if (number == 3) recordLifecycle("onRestart");
    }

    @Override
    protected void onDestroy() {
        if (number == 3) recordLifecycle("onDestroy");
        if (studentDb != null) studentDb.close();
        stopLocationUpdates();
        super.onDestroy();
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        output.setText(String.format(Locale.getDefault(),
                "X: %.2f m/s²\nY: %.2f m/s²\nZ: %.2f m/s²",
                event.values[0], event.values[1], event.values[2]));
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getLocation();
            } else {
                output.setText("Location permission was denied.");
            }
        }
    }
}
