package com.example.galerihewan;

import android.content.res.TypedArray;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.galerihewan.adapter.ListAnimalAdapter;
import com.example.galerihewan.databinding.ActivityMainBinding;
import com.example.galerihewan.model.Animal;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Animal> list = new ArrayList<>();
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.rvAnimals.setHasFixedSize(true);
        list.addAll(getListAnimals());
        showRecyclerList();
    }

    public ArrayList<Animal>getListAnimals() {
        String[] dataTitle = getResources().getStringArray(R.array.data_title);
        String[] dataSynopsis = getResources().getStringArray(R.array.data_synopsis);
        TypedArray dataCover = getResources().obtainTypedArray(R.array.data_cover);

        ArrayList<Animal> listAnimal = new ArrayList<>();
        for (int i = 0; i < dataTitle.length; i++) {
            Animal animal = new Animal();
            animal.setTitle(dataTitle[i]);
            animal.setSynopsis(dataSynopsis[i]);
            animal.setCover(dataCover.getResourceId(i, -1));

            listAnimal.add(animal);
        }
        return listAnimal;
    }

    private void showRecyclerList() {
        binding.rvAnimals.setLayoutManager(new LinearLayoutManager(this));
        ListAnimalAdapter listAnimalAdapter = new ListAnimalAdapter(list);
        binding.rvAnimals.setAdapter(listAnimalAdapter);
    }
}