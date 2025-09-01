package com.example.easytravelapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class VPAdapter extends RecyclerView.Adapter<VPAdapter.VPViewHolder> {

    private Context context;
    private List<ViewPagerItem> viewPagerItemList;

    // Constructor: Any Activity can now use this Adapter
    public VPAdapter(Context context, List<ViewPagerItem> viewPagerItemList) {
        this.context = context;
        this.viewPagerItemList = viewPagerItemList;
    }

    @NonNull
    @Override
    public VPViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_banner, parent, false);
        return new VPViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VPViewHolder holder, int position) {
        ViewPagerItem item = viewPagerItemList.get(position);

        // Load image using Glide
        Glide.with(context)
                .load(item.getImage()) // Assuming ViewPagerItem has a getImage() method
                .placeholder(R.drawable.banner1)
                .into(holder.banner);

        // Set text description
        holder.name.setText(item.getDescription());
    }

    @Override
    public int getItemCount() {
        return viewPagerItemList != null ? viewPagerItemList.size() : 0;
    }

    // ViewHolder class
    public static class VPViewHolder extends RecyclerView.ViewHolder {
        ImageView banner;
        TextView name;

        public VPViewHolder(@NonNull View itemView) {
            super(itemView);
            banner = itemView.findViewById(R.id.custom_banner_image);
            name = itemView.findViewById(R.id.custom_banner_name);
        }
    }

    // Method to update data dynamically
    public void setData(List<ViewPagerItem> newList) {
        this.viewPagerItemList = newList;
        notifyDataSetChanged();
    }
}
