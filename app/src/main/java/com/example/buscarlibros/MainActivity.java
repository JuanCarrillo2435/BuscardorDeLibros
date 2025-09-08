package com.example.buscarlibros;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.buscarlibros.databinding.ActivityMainBinding;
import com.example.buscarlibros.modelo.Libro;



public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private LibroViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(LibroViewModel.class);

        binding.btnBuscar.setOnClickListener(v -> {
            String titulo = binding.etBuscar.getText().toString().trim();
            Libro libro = viewModel.buscarLibro(titulo);

            if (libro != null) {
                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
                intent.putExtra("titulo", libro.getTitulo());
                intent.putExtra("autor", libro.getAutor());
                intent.putExtra("genero", libro.getGenero());
                intent.putExtra("descripcion", libro.getDetalle());
                intent.putExtra("imagen", libro.getFoto());
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Libro no encontrado", Toast.LENGTH_SHORT).show();
            }
        });
    }
}