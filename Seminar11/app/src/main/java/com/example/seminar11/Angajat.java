package com.example.seminar11;

import androidx.annotation.PluralsRes;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.util.Random;

@Entity(tableName = "ANGAJATI")
public class Angajat {

    @PrimaryKey
    int cod;
    @ColumnInfo(name="Nume")
    String nume;
    @ColumnInfo(name="Prenume")
    String prenume;
    String cnp;
    int varsta;
    @Ignore
    int salariu;

    public Angajat(int cod, String nume, String prenume, String cnp, int varsta, int salariu) {
        this.cod = cod;
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = cnp;
        this.varsta = varsta;
        this.salariu = salariu;
    }

    public Angajat() {
        Random rnd=new Random();
        this.cod=rnd.nextInt(100000);
        this.nume=MainActivity.Nume[rnd.nextInt(MainActivity.Nume.length)];
        this.prenume=MainActivity.Prenume[rnd.nextInt(MainActivity.Prenume.length)];
        this.cnp=rnd.nextInt(100000000)+"";
        this.varsta=rnd.nextInt(100);
        this.salariu=rnd.nextInt(100000000);
    }

    @Override
    public String toString() {
        return "Angajat{" +
                ", varsta=" + varsta +
                "cod=" + cod +
                ", nume='" + nume + '\'' +
                ", prenume='" + prenume + '\'' +
                ", cnp='" + cnp + '\'' +
                ", salariu=" + salariu +
                '}';
    }
}
