package com.example.viewmodelexercicio1;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import androidx.lifecycle.ViewModel;

//usando o viewModel conseguimos ''guardar'' os dados durante a execução do programa
//então mesmo quando giramos a tela por exemplo, os dados continuam lá.
public class MeuViewModel extends ViewModel {
    private String nome = "Daniel";
    private String sobrenome = "Conrado";
    private int likes = 0;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public int getLikes() {
        return likes;
    }

    public void incrementarLike() {
        if (likes < 12) {
            likes++;
        }
    }
}
