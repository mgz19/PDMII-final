package com.example.projetopdmii;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class QuizActivity extends AppCompatActivity implements View.OnClickListener {

    private DrawerLayout drawerLayout;
    private NavigationView navView;

    private TextView txtAcertos, txtErros, txtNumeroPergunta, txtPorcentagem, txtPergunta;
    private TextView txtOptionA, txtOptionB, txtOptionC, txtOptionD;
    private ProgressBar progressBarQuiz;
    private CardView cardOptionA, cardOptionB, cardOptionC, cardOptionD;
    private Button btnVerificar, btnProximo;

    private ArrayList<Pergunta> listaPerguntas;
    private int indiceAtual = 0;
    private int acertos = 0;
    private int erros = 0;
    private String respostaSelecionada = "";
    private boolean verificado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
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
            if (id == R.id.nav_quiz) {
                // already here
            } else if (id == R.id.nav_playlist) {
                startActivity(new Intent(this, Tela02.class));
            } else if (id == R.id.nav_exercicios) {
                startActivity(new Intent(this, Tela03.class));
            } else if (id == R.id.nav_sobre) {
                startActivity(new Intent(this, SobreActivity.class));
            } else if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity2.class));
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        txtAcertos = findViewById(R.id.txtAcertos);
        txtErros = findViewById(R.id.txtErros);
        txtNumeroPergunta = findViewById(R.id.txtNumeroPergunta);
        txtPorcentagem = findViewById(R.id.txtPorcentagem);
        progressBarQuiz = findViewById(R.id.progressBarQuiz);
        txtPergunta = findViewById(R.id.txtPergunta);

        txtOptionA = findViewById(R.id.txtOptionA);
        txtOptionB = findViewById(R.id.txtOptionB);
        txtOptionC = findViewById(R.id.txtOptionC);
        txtOptionD = findViewById(R.id.txtOptionD);

        cardOptionA = findViewById(R.id.cardOptionA);
        cardOptionB = findViewById(R.id.cardOptionB);
        cardOptionC = findViewById(R.id.cardOptionC);
        cardOptionD = findViewById(R.id.cardOptionD);

        btnVerificar = findViewById(R.id.btnVerificar);
        btnProximo = findViewById(R.id.btnProximo);

        btnVerificar.setOnClickListener(this);
        btnProximo.setOnClickListener(this);

        cardOptionA.setOnClickListener(v -> {
            if (!verificado) {
                respostaSelecionada = "A";
                destacarSelecao(cardOptionA);
            }
        });
        cardOptionB.setOnClickListener(v -> {
            if (!verificado) {
                respostaSelecionada = "B";
                destacarSelecao(cardOptionB);
            }
        });
        cardOptionC.setOnClickListener(v -> {
            if (!verificado) {
                respostaSelecionada = "C";
                destacarSelecao(cardOptionC);
            }
        });
        cardOptionD.setOnClickListener(v -> {
            if (!verificado) {
                respostaSelecionada = "D";
                destacarSelecao(cardOptionD);
            }
        });

        inicializarPerguntas();
        carregarPergunta();
    }

    private void destacarSelecao(CardView cardSelecionado) {
        int corPadrao = Color.parseColor("#FFFFFF");
        int corSelecionado = Color.parseColor("#E3F2FD"); // Azul claro seleção

        cardOptionA.setCardBackgroundColor(cardOptionA == cardSelecionado ? corSelecionado : corPadrao);
        cardOptionB.setCardBackgroundColor(cardOptionB == cardSelecionado ? corSelecionado : corPadrao);
        cardOptionC.setCardBackgroundColor(cardOptionC == cardSelecionado ? corSelecionado : corPadrao);
        cardOptionD.setCardBackgroundColor(cardOptionD == cardSelecionado ? corSelecionado : corPadrao);
    }

    private void inicializarPerguntas() {
        listaPerguntas = new ArrayList<>();
        listaPerguntas.add(new Pergunta("Qual componente do Android é usado para exibir um texto na tela?", "Button", "TextView", "ImageView", "SeekBar", "B"));
        listaPerguntas.add(new Pergunta("Qual linguagem de programação é oficialmente recomendada pelo Google para desenvolvimento Android moderno?", "Python", "C++", "Kotlin", "Ruby", "C"));
        listaPerguntas.add(new Pergunta("O que significa a sigla APK no desenvolvimento Android?", "Android Package Kit", "Application Program Key", "Android Process Kernel", "Automated Program Kit", "A"));
        listaPerguntas.add(new Pergunta("Qual arquivo em um projeto Android define os componentes, permissões e atividades?", "build.gradle", "AndroidManifest.xml", "strings.xml", "settings.gradle", "B"));
        listaPerguntas.add(new Pergunta("Qual layout do Android organiza os elementos de forma linear (vertical ou horizontal)?", "RelativeLayout", "ConstraintLayout", "LinearLayout", "FrameLayout", "C"));
        listaPerguntas.add(new Pergunta("Qual classe é utilizada para exibir listas rolando itens de forma eficiente no Android?", "ListView", "RecyclerView", "ScrollView", "GridView", "B"));
        listaPerguntas.add(new Pergunta("Qual método do ciclo de vida de uma Activity é chamado quando ela se torna visível?", "onCreate()", "onStart()", "onResume()", "onDestroy()", "B"));
        listaPerguntas.add(new Pergunta("Qual ferramenta de build é utilizada por padrão no Android Studio?", "Ant", "Maven", "Gradle", "Make", "C"));
        listaPerguntas.add(new Pergunta("Como se chama a ferramenta visual para criar interfaces declarativas no Android moderno?", "Jetpack Compose", "XML Layouts", "JavaFX", "Swing", "A"));
        listaPerguntas.add(new Pergunta("Qual método do ciclo de vida é chamado quando a Activity perde o foco e vai para segundo plano?", "onStop()", "onPause()", "onDestroy()", "onRestart()", "B"));
        listaPerguntas.add(new Pergunta("Qual intent é usado para iniciar componentes dentro do mesmo aplicativo?", "Explicit Intent", "Implicit Intent", "Broadcast Intent", "Pending Intent", "A"));
        listaPerguntas.add(new Pergunta("Qual componente gerencia navegação baseada em fragmentos e gráficos no Android?", "NavController", "FragmentManager", "IntentManager", "ActivityManager", "A"));
        listaPerguntas.add(new Pergunta("O que armazena dados chave-valor leves de forma persistente no Android?", "SQLite", "SharedPreferences / DataStore", "Room", "ContentProvider", "B"));
        listaPerguntas.add(new Pergunta("Qual biblioteca ORM oficial do Android facilita o acesso a bancos de dados SQLite?", "Realm", "Room", "Hibernate", "GreenDAO", "B"));
        listaPerguntas.add(new Pergunta("Qual classe é usada para reproduzir arquivos de áudio e vídeo no Android?", "SoundPlayer", "MediaPlayer", "AudioTrack", "VideoView", "B"));
        listaPerguntas.add(new Pergunta("Qual arquivo gerencia as dependências do projeto no Gradle moderno (Kotlin DSL)?", "build.gradle.kts", "pom.xml", "package.json", "manifest.json", "A"));
        listaPerguntas.add(new Pergunta("O que representa um Context no Android?", "A interface do usuário", "Uma referência ao ambiente global e estado da aplicação", "Um banco de dados", "Uma thread de rede", "B"));
        listaPerguntas.add(new Pergunta("Qual método é chamado ao destruir uma Activity para liberar recursos?", "onStop()", "onDestroy()", "onPause()", "onFinish()", "B"));
        listaPerguntas.add(new Pergunta("Qual classe gerencia operações assíncronas associadas ao escopo da UI no Android moderno?", "Thread", "Coroutines / Dispatchers", "Process", "Timer", "B"));
        listaPerguntas.add(new Pergunta("Qual o nome do emulador oficial embutido no Android Studio?", "AVD (Android Virtual Device)", "Genymotion", "BlueStacks", "NoxPlayer", "A"));
    }

    private void carregarPergunta() {
        if (indiceAtual < listaPerguntas.size()) {
            Pergunta p = listaPerguntas.get(indiceAtual);
            txtPergunta.setText(p.getPergunta());
            txtOptionA.setText(p.getOpcaoA());
            txtOptionB.setText(p.getOpcaoB());
            txtOptionC.setText(p.getOpcaoC());
            txtOptionD.setText(p.getOpcaoD());

            respostaSelecionada = "";
            resetarCoresCards();
            habilitarCards(true);
            verificado = false;

            int num = indiceAtual + 1;
            txtNumeroPergunta.setText("Pergunta " + num + "/" + listaPerguntas.size());
            int progresso = (num * 100) / listaPerguntas.size();
            progressBarQuiz.setProgress(progresso);
            txtPorcentagem.setText(progresso + "%");
        }
    }

    private void resetarCoresCards() {
        int corPadrao = Color.parseColor("#FFFFFF");
        cardOptionA.setCardBackgroundColor(corPadrao);
        cardOptionB.setCardBackgroundColor(corPadrao);
        cardOptionC.setCardBackgroundColor(corPadrao);
        cardOptionD.setCardBackgroundColor(corPadrao);
    }

    private void habilitarCards(boolean habilitar) {
        cardOptionA.setEnabled(habilitar);
        cardOptionB.setEnabled(habilitar);
        cardOptionC.setEnabled(habilitar);
        cardOptionD.setEnabled(habilitar);
    }

    @Override
    public void onClick(View view) {
        if (view == btnVerificar) {
            if (verificado) {
                Toast.makeText(this, "Esta pergunta já foi verificada. Clique em Próximo.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (respostaSelecionada.isEmpty()) {
                Toast.makeText(this, "Por favor, selecione uma opção.", Toast.LENGTH_SHORT).show();
                return;
            }

            CardView cardSelecionado;
            switch (respostaSelecionada) {
                case "A":
                    cardSelecionado = cardOptionA;
                    break;
                case "B":
                    cardSelecionado = cardOptionB;
                    break;
                case "C":
                    cardSelecionado = cardOptionC;
                    break;
                default:
                    cardSelecionado = cardOptionD;
                    break;
            }

            Pergunta p = listaPerguntas.get(indiceAtual);
            String gabarito = p.getGabarito();

            verificado = true;
            habilitarCards(false);

            if (respostaSelecionada.equals(gabarito)) {
                acertos++;
                cardSelecionado.setCardBackgroundColor(Color.parseColor("#C8E6C9")); // Verde claro sucesso
                Toast.makeText(this, "Resposta Correta!", Toast.LENGTH_SHORT).show();
            } else {
                erros++;
                cardSelecionado.setCardBackgroundColor(Color.parseColor("#FFCDD2")); // Vermelho claro erro
                highlightCorreta(gabarito);
                Toast.makeText(this, "Resposta Incorreta!", Toast.LENGTH_SHORT).show();
            }

            txtAcertos.setText("Acertos: " + acertos);
            txtErros.setText("Erros: " + erros);

        } else if (view == btnProximo) {
            if (!verificado) {
                Toast.makeText(this, "Por favor, clique em Verificar antes de ir para a próxima pergunta.", Toast.LENGTH_SHORT).show();
                return;
            }

            indiceAtual++;
            if (indiceAtual < listaPerguntas.size()) {
                carregarPergunta();
            } else {
                mostrarResultadoFinal();
            }
        }
    }

    private void highlightCorreta(String gabarito) {
        switch (gabarito) {
            case "A":
                cardOptionA.setCardBackgroundColor(Color.parseColor("#C8E6C9"));
                break;
            case "B":
                cardOptionB.setCardBackgroundColor(Color.parseColor("#C8E6C9"));
                break;
            case "C":
                cardOptionC.setCardBackgroundColor(Color.parseColor("#C8E6C9"));
                break;
            case "D":
                cardOptionD.setCardBackgroundColor(Color.parseColor("#C8E6C9"));
                break;
        }
    }

    private void mostrarResultadoFinal() {
        new AlertDialog.Builder(this)
                .setTitle("Fim do Quiz!")
                .setMessage("Você concluiu todas as perguntas.\n\nAcertos: " + acertos + "\nErros: " + erros + "\nPontuação final: " + (acertos * 5) + " pontos")
                .setPositiveButton("Reiniciar", (dialog, which) -> {
                    indiceAtual = 0;
                    acertos = 0;
                    erros = 0;
                    txtAcertos.setText("Acertos: 0");
                    txtErros.setText("Erros: 0");
                    carregarPergunta();
                })
                .setNegativeButton("Menu Principal", (dialog, which) -> finish())
                .setCancelable(false)
                .show();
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
