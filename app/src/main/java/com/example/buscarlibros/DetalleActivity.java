package com.example.buscarlibros;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.buscarlibros.databinding.ActivityDetalleBinding;


public class DetalleActivity extends AppCompatActivity {

    private ActivityDetalleBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String titulo = getIntent().getStringExtra("titulo");
        String autor = getIntent().getStringExtra("autor");
        String genero = getIntent().getStringExtra("genero");
        String descripcion = getIntent().getStringExtra("descripcion");
        int foto = getIntent().getIntExtra("imagen", 0);

        binding.tvTitulo.setText(titulo);
        binding.tvAutor.setText("Autor: " + autor);
        binding.tvGenero.setText("Género: " + genero);
        binding.tvDetalle.setText(descripcion);
        binding.ivFoto.setImageResource(foto);
    }
}