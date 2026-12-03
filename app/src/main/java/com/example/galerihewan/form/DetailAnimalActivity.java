package com.example.galerihewan.form;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.galerihewan.R;
import com.example.galerihewan.databinding.ActivityDetailAnimalBinding;
import com.example.galerihewan.model.Animal;

public class DetailAnimalActivity extends AppCompatActivity {

    public static final String EXTRA_ANIMAL = "extra_animal";


    private ActivityDetailAnimalBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailAnimalBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        Animal animal = getIntent().getParcelableExtra(EXTRA_ANIMAL);
        binding.imgCover.setImageResource(animal.getCover());
        binding.tvTitle.setText(animal.getTitle());
        binding.tvSynopsis.setText(animal.getSynopsis());

    }
}