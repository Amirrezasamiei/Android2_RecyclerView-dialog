package com.example.myapplication22;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ItemAdapter extends RecyclerView.Adapter<ItemViewHolder> {

    private List<ItemModel> itemList;
    private Context context;

    public ItemAdapter(List<ItemModel> itemList, Context context) {
        this.itemList = itemList;
        this.context = context;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        ItemModel currentItem = itemList.get(position);
        holder.bind(currentItem);

        holder.itemView.setOnClickListener(v -> {
            showDialog(currentItem, position);
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    private void showDialog(ItemModel item, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(item.getTitle());
        builder.setMessage("توضیحات: " + item.getDescription());

        builder.setPositiveButton("حذف", (dialog, which) -> {
            itemList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, itemList.size());
        });

        builder.setNegativeButton("لغو", (dialog, which) -> {
            dialog.dismiss();
        });

        builder.show();
    }
}