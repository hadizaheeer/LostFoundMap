package com.example.lostfoundmap;

import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class LostFoundAdapter extends RecyclerView.Adapter<LostFoundAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onClick(LostFoundItem item);
    }

    private final ArrayList<LostFoundItem> items;
    private final OnItemClickListener listener;

    public LostFoundAdapter(ArrayList<LostFoundItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtSubtitle;

        public ViewHolder(View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtItemTitle);
            txtSubtitle = itemView.findViewById(R.id.txtItemSubtitle);
        }
    }

    @NonNull
    @Override
    public LostFoundAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lost_found, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LostFoundAdapter.ViewHolder holder, int position) {
        LostFoundItem item = items.get(position);

        holder.txtTitle.setText(item.postType + ": " + item.name);
        holder.txtSubtitle.setText(item.category + " • " + item.locationName + "\nPosted: " + item.timestamp);

        holder.itemView.setOnClickListener(v -> listener.onClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}