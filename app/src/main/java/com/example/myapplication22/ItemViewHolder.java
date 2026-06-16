package com.example.myapplication22;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ItemViewHolder extends RecyclerView.ViewHolder {
    TextView titleTextView;
    TextView descriptionTextView;

    public ItemViewHolder(@NonNull View itemView) {
        super(itemView);
        titleTextView = itemView.findViewById(R.id.item_title);
        descriptionTextView = itemView.findViewById(R.id.item_description);
    }

    public void bind(ItemModel item) {
        titleTextView.setText(item.getTitle());
        descriptionTextView.setText(item.getDescription());
    }
}
