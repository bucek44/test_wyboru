package com.example.test_wyboru;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Pytanie> pytanieArrayList;
    private RadioGroup radioGroup;
    private TextView tresc;
    private RadioButton radioButtonA,radioButtonB,radioButtonC,radioButtonD;

    private RadioButton[] radioButtons;
    private Button nastepne;
    private int aktualnePytanie = 0;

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

        tresc = findViewById(R.id.text);
        radioGroup = findViewById(R.id.radioGrup);
        radioButtonA = findViewById(R.id.radioButtonA);
        radioButtonB = findViewById(R.id.radioButtonB);
        radioButtonC = findViewById(R.id.radioButtonC);
        radioButtonD = findViewById(R.id.radioButtonD);
        nastepne = findViewById(R.id.btnNastepne);


          radioButtons = new RadioButton[]{
                radioButtonA,
                radioButtonB,
                radioButtonC,
                radioButtonD
        };
        utworzPytanie();
        wypelnijWidokPytania(aktualnePytanie);

        nastepne.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (radioButtonA.isChecked()||
                                radioButtonB.isChecked()||
                                radioButtonC.isChecked()||
                                radioButtonD.isChecked()){
                            if (aktualnePytanie<pytanieArrayList.size()-1) {
                                aktualnePytanie++;
                                wypelnijWidokPytania(aktualnePytanie);
                            }

                        }
                    }
                }
        );


    }
    private void  utworzPytanie(){
        pytanieArrayList = new ArrayList<>();
        pytanieArrayList.add(
                new Pytanie("system Android powstał o oparciu:",
                        "System Windows",
                        "System Linux",
                        "Mac OS",
                        "sostał napisany od zera",
                        1
                )
        );

        pytanieArrayList.add(
                new Pytanie(
                        "Kolejne wersje systemu Android mają czesto:",
                        "warzywo",
                        "owoc",
                        "ciastko",
                        "torta",
                        1
                )
        );
        pytanieArrayList.add(
                new Pytanie(
                        " w jakim jezyku nie programuje aplikcjach mobilnych",
                        "w javie",
                        "w kotlinie",
                        "w javascript",
                        "w sql",
                        2
                )
        );




    }

    private void wypelnijWidokPytania(int ktorePytanie){
        Pytanie aktualnePytanie = pytanieArrayList.get(ktorePytanie);
        tresc.setText(aktualnePytanie.getTrescPytania());
        for (int i = 0; i <radioButtons.length; i ++){
            radioButtons[i].setText(aktualnePytanie.getOdpowiedzi()[i]);
        }
    }
}