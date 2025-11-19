package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button button;
    EditText editText, editText2, editText3;
    ListView listViewWidok;
    ArrayList <Jedzenie> arrayListJedzenie = new ArrayList<>();
    ArrayAdapter <Jedzenie> arrayAdapterWidok;
    CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        editText = findViewById(R.id.editTextTextPersonName);
        editText2 = findViewById(R.id.editTextTextPersonName2);
        editText3 = findViewById(R.id.editTextTextPersonName3);
        listViewWidok = findViewById(R.id.ListViewWidok);
        checkBox = findViewById(R.id.checkBox123);

        arrayListJedzenie.add(new Jedzenie("chlep", 12, "pieczywo", true));
        arrayListJedzenie.add(new Jedzenie("mleko", 1, "mleczne", true));
        arrayListJedzenie.add(new Jedzenie("japko", 6, "owoce", false));

        arrayAdapterWidok = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, arrayListJedzenie);
        listViewWidok.setAdapter(arrayAdapterWidok);

        listViewWidok.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                view.setBackgroundColor(Color.BLUE);

                TextView textView = (TextView) view;

                if(textView.getPaintFlags() == Paint.STRIKE_THRU_TEXT_FLAG){
                    textView.setPaintFlags(Paint.ANTI_ALIAS_FLAG);
                }else
                {
                    textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                }
                Toast.makeText(MainActivity.this, arrayListJedzenie.get(i).toString(), Toast.LENGTH_SHORT).show();

            }
        });

        listViewWidok.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                arrayListJedzenie.remove(i);
                arrayAdapterWidok.notifyDataSetChanged();
                return false;
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nazwa = editText.getText().toString();
                int cena = Integer.parseInt(editText2.getText().toString());
                String kategoria = editText3.getText().toString();
                boolean czyDostepny;
                if(checkBox.isChecked() == true){
                    czyDostepny = true;
                }else{
                    czyDostepny = false;
                }
                arrayListJedzenie.add(new Jedzenie(nazwa, cena, kategoria, czyDostepny));
                arrayAdapterWidok.notifyDataSetChanged();
            }
        });

    }
}