package com.example.sem9;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //adaug
        setSupportActionBar(findViewById(R.id.toolbar));
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId()==R.id.optiune1) {
            //Toast.makeText(this, "Curs BNR selectata", Toast.LENGTH_SHORT).show();
            Network network=new Network(){
                @Override
                protected void onPostExecute(InputStream inputStream) {

                    TextView tv=(TextView)findViewById(R.id.md);
                    tv.setText(Network.rezultat);
                    super.onPostExecute(inputStream);
                }
            };

            try {
                network.execute(new URL("https://curs.bnr.ro/nbrfxrates.xml")); // asta si dupa impl try/catch prin beculet
                //adaugam in androidManifest permisiunea de internet
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
        if(item.getItemId()==R.id.optiune2)
        {
            Toast.makeText(this, "Sterge cotatii!!", Toast.LENGTH_SHORT).show();
        }
        return true;
        //return super.onOptionsItemSelected(item);
    }
}