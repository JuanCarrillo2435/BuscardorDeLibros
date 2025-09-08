package com.example.buscarlibros;

import android.app.Application;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.buscarlibros.modelo.Libro;

import java.util.ArrayList;
import java.util.List;

public class LibroViewModel extends ViewModel {

    private MutableLiveData<List<Libro>> listaLibros = new MutableLiveData<>();

    public LibroViewModel() {
        List<Libro> libros = new ArrayList<>();
        libros.add(new Libro("El Quijote", "Miguel de Cervantes", "Satira", "Un clásico de la literatura española.",R.drawable.quijote));
        libros.add(new Libro("Moby Dick", "Herman Melville", "Aventura", "La historia del capitán Ahab y la gran ballena blanca.", R.drawable.moby));
        listaLibros.setValue(libros);
    }

    public LiveData<List<Libro>> getListaLibros() {
        return listaLibros;
    }

    public Libro buscarLibro(String titulo) {
        if (listaLibros.getValue() != null) {
            for (Libro libro : listaLibros.getValue()) {
                if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                    return libro;
                }
            }
        }
        return null;
    }


}
