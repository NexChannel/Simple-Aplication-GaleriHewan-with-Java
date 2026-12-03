package com.example.galerihewan.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.galerihewan.databinding.ItemRowAnimalBinding;
import com.example.galerihewan.form.DetailAnimalActivity;
import com.example.galerihewan.model.Animal;

import java.util.ArrayList;

public class ListAnimalAdapter extends RecyclerView.Adapter<ListAnimalAdapter.ListViewHolder> {

    private ArrayList<Animal> listAnimal;

    private ItemRowAnimalBinding binding;


    public ListAnimalAdapter(ArrayList<Animal> list) {
        this.listAnimal = list;
    }


    @NonNull
    @Override
    public ListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        binding = ItemRowAnimalBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ListViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ListViewHolder holder, int position) {
        Animal animal = listAnimal.get(position);
        holder.binding.imgItemCover.setImageResource(animal.getCover());
        holder.binding.tvItemTitle.setText(animal.getTitle());
        holder.binding.tvItemSynopsis.setText(animal.getSynopsis());
    }

    @Override
    public int getItemCount() {
        return listAnimal.size();
    }

    public class ListViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ItemRowAnimalBinding binding;
        public ListViewHolder(ItemRowAnimalBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            int position = getAdapterPosition();
            Intent detailIntent = new Intent(itemView.getContext(), DetailAnimalActivity.class);
            detailIntent.putExtra(DetailAnimalActivity.EXTRA_ANIMAL,listAnimal.get(position));
            Toast.makeText(view.getContext(), "Berhasil",Toast.LENGTH_SHORT).show();
            itemView.getContext().startActivity(detailIntent);
        }
    }
}
