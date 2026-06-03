package com.example.cofee_shop;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodViewHolder> {

    private ArrayList<Food> foodList;

    // Use Set for better performance & no duplicates
    private HashSet<String> selectedFoods = new HashSet<>();

    public FoodAdapter(ArrayList<Food> foodList) {
        this.foodList = foodList;
    }

    @NonNull
    @Override
    public FoodViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_food, parent, false);

        return new FoodViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FoodViewHolder holder, int position) {

        Food food = foodList.get(position);

        String foodName = food.getFoodName();

        holder.foodName.setText(foodName);

        // IMPORTANT: prevent recycle bug
        holder.foodCheckbox.setOnCheckedChangeListener(null);

        // restore state
        holder.foodCheckbox.setChecked(selectedFoods.contains(foodName));

        holder.foodCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {
                selectedFoods.add(foodName);
            } else {
                selectedFoods.remove(foodName);
            }
        });
    }

    @Override
    public int getItemCount() {
        return foodList.size();
    }

    // RETURN SELECTED ITEMS
    public ArrayList<String> getSelectedFoods() {
        return new ArrayList<>(selectedFoods);
    }

    // FULL RESET (IMPORTANT FOR YOUR FLOW)
    public void clearSelection() {
        selectedFoods.clear();
        notifyDataSetChanged();
    }

    static class FoodViewHolder extends RecyclerView.ViewHolder {

        TextView foodName;
        CheckBox foodCheckbox;

        public FoodViewHolder(@NonNull View itemView) {
            super(itemView);

            foodName = itemView.findViewById(R.id.foodName);
            foodCheckbox = itemView.findViewById(R.id.foodCheckbox);
        }
    }
}