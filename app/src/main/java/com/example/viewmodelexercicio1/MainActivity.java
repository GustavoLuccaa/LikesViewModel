package com.example.viewmodelexercicio1;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;

public class MainActivity extends AppCompatActivity {

    private EditText edtNome, edtSobrenome;
    private ImageView imgLike;
    private Button btnLike;
    private ProgressBar progressLikes;

    private MeuViewModel meuViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Chamando os componentes do viewModel
        edtNome = findViewById(R.id.edt_nome);
        edtSobrenome = findViewById(R.id.edt_sobrenome);
        imgLike = findViewById(R.id.img_like);
        btnLike = findViewById(R.id.btn_like);
        progressLikes = findViewById(R.id.progress_likes);


        meuViewModel = new ViewModelProvider(this).get(MeuViewModel.class);

        edtNome.setText(meuViewModel.getNome());
        edtSobrenome.setText(meuViewModel.getSobrenome());
        progressLikes.setProgress(meuViewModel.getLikes());
        atualizarImagem(meuViewModel.getLikes());

        edtNome.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                meuViewModel.setNome(edtNome.getText().toString());
            }
        });

        edtSobrenome.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                meuViewModel.setSobrenome(edtSobrenome.getText().toString());
            }
        });

        // Botão Like
        btnLike.setOnClickListener(v -> {
            meuViewModel.incrementarLike();
            progressLikes.setProgress(meuViewModel.getLikes());
            atualizarImagem(meuViewModel.getLikes());
        });
    }

    private void atualizarImagem(int likes) {
        if (likes < 4) {
            imgLike.setImageResource(R.drawable.like);
        } else if (likes <= 8) {
            imgLike.setImageResource(R.drawable.coracao);
        } else {
            imgLike.setImageResource(R.drawable.fire);
        }
    }
}
