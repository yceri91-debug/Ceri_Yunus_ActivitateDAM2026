package com.example.seminar5;

import androidx.room.Entity;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "ceasuri")
public class Ceas implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String marca;
    private String culoare;
    private float pret;


    public Ceas(String marca, String culoare, float pret) {
        this.marca = marca;
        this.culoare = culoare;
        this.pret = pret;
    }


    @Ignore
    protected Ceas(Parcel in) {
        id = in.readInt();
        marca = in.readString();
        culoare = in.readString();
        pret = in.readFloat();
    }

    public static final Creator<Ceas> CREATOR = new Creator<Ceas>() {
        @Override
        public Ceas createFromParcel(Parcel in) { return new Ceas(in); }

        @Override
        public Ceas[] newArray(int size) { return new Ceas[size]; }
    };

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getCuloare() { return culoare; }
    public void setCuloare(String culoare) { this.culoare = culoare; }
    public float getPret() { return pret; }
    public void setPret(float pret) { this.pret = pret; }

    @Override
    public String toString() {
        return "Marca: " + marca + ", Culoare: " + culoare + ", Preț: " + pret;
    }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(marca);
        dest.writeString(culoare);
        dest.writeFloat(pret);
    }
}