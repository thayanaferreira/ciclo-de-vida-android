package com.example.ciclodevidapos;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnAbrir2Tela;

    @Override
    //OnCreate é o meu primeiro metodo do ciclo de vida
    //quando clico em abr4ir o app
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnAbrir2Tela = (Button) findViewById(R.id.cmdAbrirSegundaTela);
        btnAbrir2Tela.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intencao = new Intent(MainActivity.this, SegundaActivity.class);
                startActivity(intencao);
            }
        });
        Log.i("Ciclo de vida Tela 1", "Método onCreate Ativado");
    }

    //quando ve a tela do app
    @Override
    protected void onStart() {
        super.onStart();
        Log.i("Ciclo de vida Tela 1", "Método onStar Ativado");
    }

    //onresume: quando interage com a tela
    @Override
    protected void onResume() {
        super.onResume();
        Log.i("Ciclo de vida Tela 1", "Método onResume Ativado");
    }

    //sarrastou pra cima par fechar ou trocar de tela
    @Override
    protected void onPause() {
        super.onPause();
        Log.i("Ciclo de vida Tela 1", "Método onPause Ativado");
    }

    //quando sai do campo de visão
    @Override
    protected void onStop() {
        super.onStop();
        Log.i("Ciclo de vida Tela 1", "Método onStop Ativado");
    }

    //??
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("Ciclo de vida Tela 1", "Método onRestart Ativado");
    }

    // quando trocamos de activity -de tela no mesmo app-, ao sair da acticity1 e entrar na activity2, a activity 1 não é destruida ainda,
    // mas ao clicar para voltamos para a activity 1, a activity 1 é destruida e recriada. Ou seja, para visualizarmos a activity 1 novamente, ela é destruida e recriada novamente.
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("Ciclo de vida Tela 1", "Método onDestroy Ativado");
    }
}


























