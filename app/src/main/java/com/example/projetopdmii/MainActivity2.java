package com.example.projetopdmii;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity2 extends AppCompatActivity implements View.OnClickListener {

    private DrawerLayout drawerLayout;
    private NavigationView navView;
    private Toolbar toolbar;

    private CardView cardQuiz, cardPlaylist, cardExercicios, cardSobre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navView = findViewById(R.id.nav_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                // already here
            } else if (id == R.id.nav_quiz) {
                startActivity(new Intent(this, QuizActivity.class));
            } else if (id == R.id.nav_playlist) {
                startActivity(new Intent(this, Tela02.class));
            } else if (id == R.id.nav_exercicios) {
                startActivity(new Intent(this, Tela03.class));
            } else if (id == R.id.nav_sobre) {
                startActivity(new Intent(this, SobreActivity.class));
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        cardQuiz = findViewById(R.id.cardQuiz);
        cardPlaylist = findViewById(R.id.cardPlaylist);
        cardExercicios = findViewById(R.id.cardExercicios);
        cardSobre = findViewById(R.id.cardSobre);

        if (cardQuiz != null) cardQuiz.setOnClickListener(this);
        if (cardPlaylist != null) cardPlaylist.setOnClickListener(this);
        if (cardExercicios != null) cardExercicios.setOnClickListener(this);
        if (cardSobre != null) cardSobre.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view == cardQuiz) {
            startActivity(new Intent(this, QuizActivity.class));
        } else if (view == cardPlaylist) {
            startActivity(new Intent(this, Tela02.class));
        } else if (view == cardExercicios) {
            startActivity(new Intent(this, Tela03.class));
        } else if (view == cardSobre) {
            startActivity(new Intent(this, SobreActivity.class));
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else {
                drawerLayout.openDrawer(GravityCompat.START);
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
