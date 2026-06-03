package com.example.cofee_shop;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private ArrayList<Order> orderList;

    public OrderAdapter(ArrayList<Order> orderList) {
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);

        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {

        Order order = orderList.get(position);

        holder.customerName.setText("Customer: " + order.getCustomerName());
        holder.tableNumber.setText("Table: " + order.getTableNumber());
        holder.plates.setText("Plates: " + order.getPlates());

        StringBuilder foodsBuilder = new StringBuilder();

        if (order.getFoods() != null && !order.getFoods().isEmpty()) {

            for (String food : order.getFoods()) {
                foodsBuilder.append("• ").append(food).append("\n");
            }
        } else {
            foodsBuilder.append("No foods selected");
        }

        holder.foods.setText(foodsBuilder.toString());
    }

    @Override
    public int getItemCount() {
        return orderList != null ? orderList.size() : 0;
    }

    // VIEW HOLDER
    public static class OrderViewHolder extends RecyclerView.ViewHolder {

        TextView customerName;
        TextView tableNumber;
        TextView plates;
        TextView foods;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);

            customerName = itemView.findViewById(R.id.orderCustomer);
            tableNumber = itemView.findViewById(R.id.orderTable);
            plates = itemView.findViewById(R.id.orderPlates);
            foods = itemView.findViewById(R.id.orderFoods);
        }
    }
}