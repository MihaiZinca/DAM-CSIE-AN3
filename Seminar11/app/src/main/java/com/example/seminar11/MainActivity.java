package com.example.seminar11;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    static String Nume[]={"Ionescu","Popescu","Georgescu","Marinescu","Stefanescu","Enescu"};
    static String Prenume[]={"Ana","Elena","Andrei","Ion","Maria","George","Alin","Mircea"};

    List<Angajat> listaAngajati=new ArrayList<>();
    ListView lista;

    AppDB db;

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

        lista=findViewById(R.id.LV);

        db= Room.databaseBuilder(getApplicationContext(),AppDB.class,"appdb.db")
                .allowMainThreadQueries()
                .build();
        UserDAO userDao=db.userDAO();

        listaAngajati.add(new Angajat(1,"Ion","Ion","123456",12,999));
        listaAngajati.add(new Angajat(2,"Popesc","Andrei","1235151456",23,333));
        listaAngajati.add(new Angajat());
        userDao.insertAll(listaAngajati);
        userDao.insert(new Angajat(3,"Georgescu","Mihai","12151533456",45,666));
        userDao.insert(new Angajat());

        listaAngajati=userDao.getAll();
        acutalizeazalista();

    }

    private void acutalizeazalista() {
        ListView lv=findViewById(R.id.LV);

        ArrayAdapter<Angajat>adaptor=new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,listaAngajati);
        lv.setAdapter(adaptor);
    }

    public void doAgeSort(View view) {
        UserDAO userDAO=db.userDAO();
        listaAngajati=userDAO.getAgeSorted();
        listaAngajati=userDAO.getAll();
        acutalizeazalista();
    }

    public void doCodSort(View view) {
        UserDAO userDAO=db.userDAO();
        listaAngajati=userDAO.getCodSorted();
        listaAngajati=userDAO.getAll();
        acutalizeazalista();
    }


    public void doAgeFilter(View view) {
        UserDAO userDAO=db.userDAO();
        listaAngajati=userDAO.getAgeFilter(50);
        acutalizeazalista();
    }

    public void doAddNew(View view) {
        UserDAO userDAO=db.userDAO();
        userDAO.insert(new Angajat());
        acutalizeazalista();
    }

    public void doDeleteAll(View view) {
        UserDAO userDAO=db.userDAO();
        userDAO.deleteAll();
        acutalizeazalista();
    }
}