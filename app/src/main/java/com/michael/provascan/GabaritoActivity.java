package com.michael.provascan;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class GabaritoActivity extends AppCompatActivity {

    String[] respostas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_gabarito);
        Button botaoSalvar = findViewById(R.id.botaoSalvar);

        botaoSalvar.setOnClickListener(v-> {

            if(verificarResposta()){
                Toast.makeText(this, "Gabarito salvo com sucesso!", Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this, "Preencha todas as questões!", Toast.LENGTH_LONG).show();
            }

        });

        EditText quantidadeDeQuestoes = findViewById(R.id.quantidadeDeQuestoes);
        LinearLayout listaQuestoes = findViewById(R.id.listaQuestoes);

        quantidadeDeQuestoes.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s){
                String numeroDigitado = quantidadeDeQuestoes.getText().toString();
                if(numeroDigitado.isEmpty()){
                    listaQuestoes.removeAllViews();
                    respostas = null;
                    return;
                }
                int numero = Integer.parseInt(numeroDigitado);
                criarLinha(listaQuestoes, numero);
            }
        });



//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }

    private void criarLinha(LinearLayout lista, int quantidade){

        lista.removeAllViews();
        respostas = new String[quantidade];

        for(int i=1; i<=quantidade; i++) {

            View linha = getLayoutInflater().inflate(R.layout.item_questao, lista, false);
            TextView numero = linha.findViewById(R.id.numeroDaQuestao);
            numero.setText(String.valueOf(i));

            Button botaoA = linha.findViewById(R.id.alternativaA);
            Button botaoB = linha.findViewById(R.id.alternativaB);
            Button botaoC = linha.findViewById(R.id.alternativaC);
            Button botaoD = linha.findViewById(R.id.alternativaD);
            Button botaoE = linha.findViewById(R.id.alternativaE);


            Button[] botoes = { botaoA, botaoB, botaoC, botaoD, botaoE};

            final int indice = i -1;

            for(Button b : botoes){
                b.setOnClickListener(v->{
                    for(Button outros : botoes){
                        outros.setBackgroundResource(R.drawable.botao_alternativas);
                        outros.setTextColor(getResources().getColor(R.color.black));
                    }

                    b.setBackgroundResource(R.drawable.alternativa_selecionada);
                    b.setTextColor(getResources().getColor(R.color.white));
                    respostas[indice] = b.getText().toString();
                });
            }

            lista.addView(linha);
        }
    }

    private boolean verificarResposta(){

        if(respostas == null || respostas.length == 0){
            return false;
        }

        for(int i=0; i<respostas.length; i++){
            if(respostas[i] == null){
                return false;
            }
        }
        return true;
    }


}