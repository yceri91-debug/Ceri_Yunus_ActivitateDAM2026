package com.example.seminar5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ListaActivity extends AppCompatActivity {

    private final ArrayList<Ceas> lista = new ArrayList<>();
    private CeasAdapter adapter;
    private CeasDAO dao;
    private int pozitieEditata = -1;


    private final ActivityResultLauncher<Intent> editareLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null
                        && pozitieEditata >= 0) {
                    Ceas modificat = result.getData().getParcelableExtra("ceas");
                    if (modificat != null) {
                        lista.set(pozitieEditata, modificat);
                        adapter.notifyDataSetChanged();
                    }
                }
                pozitieEditata = -1;
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        dao = AppDatabase.getInstance(this).ceasDao();


        lista.addAll(dao.getAll());

        ListView listView = findViewById(R.id.LV_ceasuri);
        adapter = new CeasAdapter(lista, this, R.layout.item_ceas);
        listView.setAdapter(adapter);


        listView.setOnItemClickListener((parent, view, position, id) -> {
            Ceas ceas = lista.get(position);

            EditText etPretNou = new EditText(this);
            etPretNou.setInputType(android.text.InputType.TYPE_CLASS_TEXT);
            etPretNou.setText(String.valueOf(ceas.getPret()));

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Modifica prețul pentru " + ceas.getMarca())
                    .setView(etPretNou)
                    .setPositiveButton("Salvează", (dialog, which) -> {
                        String text = etPretNou.getText().toString().trim().replace(',', '.');
                        if (text.isEmpty()) return;
                        ceas.setPret(Float.parseFloat(text));
                        dao.updateCeas(ceas);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Preț modificat", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Anulează", null)
                    .show();
        });


        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            dao.deleteCeas(lista.get(position));
            lista.remove(position);
            adapter.notifyDataSetChanged();
            return true;
        });

        EditText etMarca = findViewById(R.id.ET_marca_cautata);

        findViewById(R.id.BTN_toate).setOnClickListener(v -> reincarca(dao.getAll()));

        findViewById(R.id.BTN_cauta_marca).setOnClickListener(v -> {
            String marca = etMarca.getText().toString().trim();
            if (marca.isEmpty()) {
                Toast.makeText(this, "Scrie o marcă", Toast.LENGTH_SHORT).show();
                return;
            }
            reincarca(dao.getByMarca(marca));
        });

        findViewById(R.id.BTN_scumpe).setOnClickListener(v -> reincarca(dao.getScumpe(500f)));

        findViewById(R.id.BTN_numar).setOnClickListener(v ->
                Toast.makeText(this, "În bază: " + dao.count() + " ceasuri",
                        Toast.LENGTH_SHORT).show());

        findViewById(R.id.BTN_sterge_tot).setOnClickListener(v -> {
            dao.deleteAll();
            reincarca(new ArrayList<>());
        });
    }

    private void reincarca(List<Ceas> noua) {
        lista.clear();
        lista.addAll(noua);
        adapter.notifyDataSetChanged();
    }
}