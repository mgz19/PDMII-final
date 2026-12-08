package com.example.projetopdmii;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;

public class Tela03 extends AppCompatActivity implements View.OnClickListener {

    @Override
    public void onClick(View view) {
        if(view == button){
            startActivity(new Intent(this, MainActivity2. class));
        }

    }


    private ViewPager2 viewPager;
    private ArrayList<Slide> lista;
    private TextView textoScroll;
    private Button button;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela03);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        textoScroll = findViewById(R.id.textView7);
        button = findViewById(R.id.button2);
        button.setOnClickListener(this);
        viewPager = findViewById(R.id.viewpager);
        lista = new ArrayList<Slide>();
        lista.add(new Slide("CrossOver", R.drawable.cross, "Exercicio realizado na polia de cima pra baixo, fortalecendo a regiao do peito."));
        lista.add(new Slide("Elevacao Lateral", R.drawable.elev, "Movimento lateral para o ombro, realizado com halteres."));
        lista.add(new Slide("Supino reto barra", R.drawable.supino, "Exercicio para o peito, com a barra, e eso para fortalecer o peitoal, dando aspecto de cheio nele."));
        lista.add(new Slide("Triceps corda", R.drawable.tricepsc, "Triceps corda na polia, realizada para o triceps, de maneira em que adiciona o peso e puxa a corda pra baixo."));
        lista.add(new Slide("Triceps frances", R.drawable.tricepsf, "O contrario do corda, realiza o movimento pra cima, fazendo com peso e fortalecendo tambem o triceps."));
        SlideAdapter adapter = new SlideAdapter(lista, textoScroll);
        viewPager.setAdapter(adapter);
    }




}