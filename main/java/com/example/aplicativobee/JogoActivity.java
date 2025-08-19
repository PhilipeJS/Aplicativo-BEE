package com.example.aplicativobee;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class JogoActivity extends AppCompatActivity {

    private GridLayout gridCartas;
    private TextView tvPontuacao, tvTimer, tvIdiomaDificuldade;
    private LinearLayout layoutVitoria;
    private Button btnNovoJogo;
    private Button btnTelaInicial;
    private Handler handler = new Handler();
    private Runnable timerRunnable;
    private int segundos = 0;
    private boolean timerAtivo = false;

    private int[] imagens;
    private int rowCount = 4;
    private int colCount = 5;
    private List<Integer> cartasEmbaralhadas;
    private ImageButton primeiraCarta, segundaCarta;
    private int primeiroIndice, segundoIndice;
    private int paresEncontrados = 0;
    private int pontuacao = 0;
    private String idiomaAtual;
    private String dificuldadeAtual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_jogo);
            android.util.Log.d("JogoActivity", "Layout carregado com sucesso");

            gridCartas = findViewById(R.id.gridCartas);
            tvPontuacao = findViewById(R.id.tvPontuacao);
            tvTimer = findViewById(R.id.tvTimer);
            tvIdiomaDificuldade = findViewById(R.id.tvIdiomaDificuldade);
            layoutVitoria = findViewById(R.id.layoutVitoria);
            btnNovoJogo = findViewById(R.id.btnNovoJogo);
            btnTelaInicial = findViewById(R.id.btnTelaInicial);

            Intent intent = getIntent();
            String dificuldade = intent.getStringExtra("dificuldade");
            String idioma = intent.getStringExtra("idioma");

            android.util.Log.d("JogoActivity", "Dificuldade: " + dificuldade + ", Idioma: " + idioma);

            if (dificuldade == null) dificuldade = "dificil";
            if (idioma == null) idioma = "portugues";

            idiomaAtual = idioma;
            dificuldadeAtual = dificuldade;

            // Ajusta cabeçalho
            String textoCabecalho = "Português";
            if (idioma.equals("ingles")) textoCabecalho = "Inglês";
            if (idioma.equals("espanhol")) textoCabecalho = "Espanhol";
            tvIdiomaDificuldade.setText(textoCabecalho + " - " + capitalize(dificuldade));

            // Define grid e imagens conforme dificuldade e idioma
            configurarJogo(idioma, dificuldade);

            gridCartas.setRowCount(rowCount);
            gridCartas.setColumnCount(colCount);

            iniciarJogo();

            btnNovoJogo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    layoutVitoria.setVisibility(View.GONE);
                    gridCartas.setVisibility(View.VISIBLE);
                    iniciarJogo();
                }
            });

            btnTelaInicial.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(JogoActivity.this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                }
            });
            
            android.util.Log.d("JogoActivity", "JogoActivity inicializada com sucesso");
            
        } catch (Exception e) {
            android.util.Log.e("JogoActivity", "Erro ao inicializar: " + e.getMessage());
            e.printStackTrace();
            // Em caso de erro, volta para a tela inicial
            Intent intent = new Intent(JogoActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }

    private void configurarJogo(String idioma, String dificuldade) {
        switch (idioma) {
            case "portugues":
                configurarPortugues(dificuldade);
                break;
            case "ingles":
                configurarIngles(dificuldade);
                break;
            case "espanhol":
                configurarEspanhol(dificuldade);
                break;
        }
    }

    private void configurarPortugues(String dificuldade) {
        switch (dificuldade) {
            case "facil":
                rowCount = 3;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.cachorrotxt,
                    R.drawable.gato, R.drawable.gatotxt,
                    R.drawable.casa, R.drawable.casatxt,
                    R.drawable.carro, R.drawable.carrotxt,
                    R.drawable.arvore, R.drawable.arvoretxt,
                    R.drawable.sol, R.drawable.soltxt
                };
                break;
            case "medio":
                rowCount = 4;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.cachorrotxt,
                    R.drawable.gato, R.drawable.gatotxt,
                    R.drawable.casa, R.drawable.casatxt,
                    R.drawable.carro, R.drawable.carrotxt,
                    R.drawable.arvore, R.drawable.arvoretxt,
                    R.drawable.sol, R.drawable.soltxt,
                    R.drawable.lua, R.drawable.luatxt,
                    R.drawable.estrela, R.drawable.estrelatxt
                };
                break;
            default: // dificil
                rowCount = 5;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.cachorrotxt,
                    R.drawable.gato, R.drawable.gatotxt,
                    R.drawable.casa, R.drawable.casatxt,
                    R.drawable.carro, R.drawable.carrotxt,
                    R.drawable.arvore, R.drawable.arvoretxt,
                    R.drawable.sol, R.drawable.soltxt,
                    R.drawable.lua, R.drawable.luatxt,
                    R.drawable.estrela, R.drawable.estrelatxt,
                    R.drawable.flor, R.drawable.flortxt,
                    R.drawable.livro, R.drawable.livrotxt
                };
                break;
        }
    }

    private void configurarIngles(String dificuldade) {
        switch (dificuldade) {
            case "facil":
                rowCount = 3;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.dogtxt,
                    R.drawable.gato, R.drawable.cattxt,
                    R.drawable.casa, R.drawable.housetxt,
                    R.drawable.gato, R.drawable.cartxt,
                    R.drawable.arvore, R.drawable.treetxt,
                    R.drawable.sol, R.drawable.suntxt
                };
                break;
            case "medio":
                rowCount = 4;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.dogtxt,
                    R.drawable.gato, R.drawable.cattxt,
                    R.drawable.casa, R.drawable.housetxt,
                    R.drawable.carro, R.drawable.cartxt,
                    R.drawable.arvore, R.drawable.treetxt,
                    R.drawable.sol, R.drawable.suntxt,
                    R.drawable.lua, R.drawable.moontxt,
                    R.drawable.estrela, R.drawable.startxt
                };
                break;
            default: // dificil
                rowCount = 5;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.dogtxt,
                    R.drawable.gato, R.drawable.cattxt,
                    R.drawable.casa, R.drawable.housetxt,
                    R.drawable.carro, R.drawable.cartxt,
                    R.drawable.arvore, R.drawable.treetxt,
                    R.drawable.sol, R.drawable.suntxt,
                    R.drawable.lua, R.drawable.moontxt,
                    R.drawable.estrela, R.drawable.startxt,
                    R.drawable.flor, R.drawable.flowertxt,
                    R.drawable.livro, R.drawable.booktxt
                };
                break;
        }
    }

    private void configurarEspanhol(String dificuldade) {
        switch (dificuldade) {
            case "facil":
                rowCount = 3;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.perrotxt,
                    R.drawable.gato, R.drawable.gatoestxt,
                    R.drawable.casa, R.drawable.casaestxt,
                    R.drawable.carro, R.drawable.cochetxt,
                    R.drawable.arvore, R.drawable.arboltxt,
                    R.drawable.sol, R.drawable.solestxt
                };
                break;
            case "medio":
                rowCount = 4;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.perrotxt,
                    R.drawable.gato, R.drawable.gatoestxt,
                    R.drawable.casa, R.drawable.casaestxt,
                    R.drawable.carro, R.drawable.cochetxt,
                    R.drawable.arvore, R.drawable.arboltxt,
                    R.drawable.sol, R.drawable.solestxt,
                    R.drawable.lua, R.drawable.lunatxt,
                    R.drawable.estrela, R.drawable.estrellatxt
                };
                break;
            default: // dificil
                rowCount = 5;
                colCount = 4;
                imagens = new int[] {
                    R.drawable.cachorro, R.drawable.perrotxt,
                    R.drawable.gato, R.drawable.gatoestxt,
                    R.drawable.casa, R.drawable.casaestxt,
                    R.drawable.carro, R.drawable.cochetxt,
                    R.drawable.arvore, R.drawable.arboltxt,
                    R.drawable.sol, R.drawable.solestxt,
                    R.drawable.lua, R.drawable.lunatxt,
                    R.drawable.estrela, R.drawable.estrellatxt,
                    R.drawable.flor, R.drawable.florestxt,
                    R.drawable.livro, R.drawable.librotxt
                };
                break;
        }
    }

    private void iniciarJogo() {
        paresEncontrados = 0;
        pontuacao = 0;
        tvPontuacao.setText("Pontuação: 00");
        // Timer
        segundos = 0;
        atualizarTimerTextView();
        iniciarTimer();

        cartasEmbaralhadas = new ArrayList<>();
        
        // Cria pares de imagem + imagem do texto
        for (int i = 0; i < imagens.length; i++) {
            cartasEmbaralhadas.add(imagens[i]);
        }
        
        // Embaralha as cartas
        Collections.shuffle(cartasEmbaralhadas);

        gridCartas.removeAllViews();
        primeiraCarta = null;
        segundaCarta = null;

        for (int i = 0; i < cartasEmbaralhadas.size(); i++) {
            // Cria um layout customizado para cada carta
            LinearLayout cartaLayout = new LinearLayout(this);
            cartaLayout.setOrientation(LinearLayout.VERTICAL);
            cartaLayout.setGravity(android.view.Gravity.CENTER);
            
            final ImageButton carta = new ImageButton(this);
            carta.setImageResource(R.drawable.bee_logo); // Abelha como verso da carta
            carta.setScaleType(ImageView.ScaleType.CENTER_CROP);
            carta.setBackgroundColor(0x00000000);
            
            cartaLayout.addView(carta);
            
            // Calcula o tamanho das cartas baseado na largura e altura da tela
            int larguraTela = getResources().getDisplayMetrics().widthPixels;
            int alturaTela = getResources().getDisplayMetrics().heightPixels;
            int padding = 32; // Padding total (16dp * 2)
            int margem = 8; // Margem entre cartas (4dp * 2)
            int larguraDisponivel = larguraTela - padding - (colCount * margem);
            // Considera o espaço ocupado pelo cabeçalho e outros elementos (ajuste se necessário)
            int alturaDisponivel = alturaTela - 300; // 300 é um valor aproximado
            int alturaDisponivelGrid = alturaDisponivel - padding - (rowCount * margem);
            int tamanhoCartaLargura = larguraDisponivel / colCount;
            int tamanhoCartaAltura = alturaDisponivelGrid / rowCount;
            int tamanhoCarta = Math.min(tamanhoCartaLargura, tamanhoCartaAltura);
            // Limita o tamanho máximo e mínimo
            if (tamanhoCarta > 160) tamanhoCarta = 160;
            if (tamanhoCarta < 60) tamanhoCarta = 60;
            
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = tamanhoCarta;
            params.height = tamanhoCarta;
            params.setMargins(4, 4, 4, 4); // Margem entre as cartas
            cartaLayout.setLayoutParams(params);
            
            // Adiciona bordas arredondadas
            cartaLayout.setClipToOutline(true);
            cartaLayout.setOutlineProvider(new android.view.ViewOutlineProvider() {
                @Override
                public void getOutline(View view, android.graphics.Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 16);
                }
            });
            
            final int indice = i;
            carta.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    virarCarta(carta, indice);
                }
            });
            gridCartas.addView(cartaLayout);
        }
    }

    private void virarCarta(ImageButton carta, int indice) {
        if (primeiraCarta != null && segundaCarta != null) return; // Aguarde virar as cartas

        // Revela a imagem
        carta.setImageResource(cartasEmbaralhadas.get(indice));
        carta.setScaleType(ImageView.ScaleType.CENTER_CROP);
        carta.setEnabled(false);

        if (primeiraCarta == null) {
            primeiraCarta = carta;
            primeiroIndice = indice;
        } else if (segundaCarta == null && carta != primeiraCarta) {
            segundaCarta = carta;
            segundoIndice = indice;

            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    checarPar();
                }
            }, 800);
        }
    }

    private void checarPar() {
        // Verifica se é um par válido (imagem + imagem do texto correspondente)
        boolean parValido = false;
        int img1 = cartasEmbaralhadas.get(primeiroIndice);
        int img2 = cartasEmbaralhadas.get(segundoIndice);

        // Um par é válido se a diferença entre os índices for 1 e ambos pertencem ao mesmo "par" (ex: cachorro e cachorrotxt)
        for (int i = 0; i < imagens.length; i += 2) {
            if ((img1 == imagens[i] && img2 == imagens[i+1]) || (img2 == imagens[i] && img1 == imagens[i+1])) {
                parValido = true;
                break;
            }
        }
        
        if (parValido) {
            paresEncontrados++;
            pontuacao += 10;
            if (paresEncontrados == imagens.length / 2) {
                mostrarVitoria();
            }
        } else {
            // Volta as cartas para o verso
            primeiraCarta.setImageResource(R.drawable.bee_logo);
            segundaCarta.setImageResource(R.drawable.bee_logo);
            primeiraCarta.setEnabled(true);
            segundaCarta.setEnabled(true);
            pontuacao -= 2;
        }
        tvPontuacao.setText("Pontuação: " + (pontuacao < 10 ? "0" : "") + pontuacao);
        primeiraCarta = null;
        segundaCarta = null;
    }

    private void iniciarTimer() {
        pararTimer();
        timerAtivo = true;
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                if (timerAtivo) {
                    segundos++;
                    atualizarTimerTextView();
                    handler.postDelayed(this, 1000);
                }
            }
        };
        handler.postDelayed(timerRunnable, 1000);
    }

    private void pararTimer() {
        timerAtivo = false;
        if (timerRunnable != null) {
            handler.removeCallbacks(timerRunnable);
        }
    }

    private void atualizarTimerTextView() {
        int min = segundos / 60;
        int seg = segundos % 60;
        String tempo = String.format("%02d:%02d", min, seg);
        tvTimer.setText(tempo);
    }

    private void mostrarVitoria() {
        pararTimer();
        gridCartas.setVisibility(View.GONE);
        layoutVitoria.setVisibility(View.VISIBLE);
    }

    private String capitalize(String s) {
        if (s == null || s.length() == 0) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        pararTimer();
    }
} 