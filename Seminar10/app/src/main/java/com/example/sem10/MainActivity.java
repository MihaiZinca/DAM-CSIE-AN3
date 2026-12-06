package com.example.sem10;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements SharedPreferences.OnSharedPreferenceChangeListener {

    TextView tv_s10,pb_tv;
    EditText et;
    ProgressBar pb;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_s10=findViewById(R.id.tvS10);
        pb_tv=findViewById(R.id.tvPb);
        et=findViewById(R.id.et);
        pb=findViewById(R.id.pb);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            pb.setMin(0);
        }
        pb.setMax(100);
        pb.setProgress(0);

        et.setVisibility(View.INVISIBLE);
        pb_tv.setText("%");


        sp=getSharedPreferences("APP_S_10",MODE_PRIVATE);

        sp.registerOnSharedPreferenceChangeListener(this);

    }

    @Override
    protected void onPause() {
        super.onPause();

        SharedPreferences.Editor editor=sp.edit();

        String nume=et.getText().toString().trim().isEmpty() ? "???" : et.getText().toString().trim();
        editor.putString("nume",nume);
        editor.apply();
    }

    @Override
    protected void onResume() {
        super.onResume();

        //invers fata de setProgressBar ca sa revina la starea initiala
        pb.setVisibility(View.VISIBLE);
        pb_tv.setVisibility(View.VISIBLE);
        tv_s10.setText("Seminar10");
        et.setVisibility(View.INVISIBLE);

        setProgressBarValue(0);
    }

    private void setProgressBarValue(int currentValue) {

        pb.setProgress(currentValue);

        Thread thread=new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                setProgressBarValue(currentValue+5);
                pb_tv.setText(currentValue+"%");
                Log.w("####",""+pb.getProgress());
            }
        });

        if(currentValue>100) {
            thread.interrupt();

            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    pb.setVisibility(View.INVISIBLE);
                    pb_tv.setVisibility(View.INVISIBLE);
                    tv_s10.setText("Salut!!");
                    et.setVisibility(View.VISIBLE);

                    String nume=sp.getString("nume","***");
                    et.setText(nume);
                }
            });
        }
        else
            thread.start();
    }

    @Override
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, @Nullable String key) {
        Log.i("###","Shared Preferences - tocmai ce s-a actualizat continutul!!!");
    }
}
