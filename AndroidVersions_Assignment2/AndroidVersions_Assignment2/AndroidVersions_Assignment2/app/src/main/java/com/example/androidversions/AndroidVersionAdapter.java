package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.AndroidVersionViewHolder> {
    private final List<AndroidVersion> androidVersions;

    public AndroidVersionAdapter(List<AndroidVersion> androidVersions) {
        this.androidVersions = androidVersions;
    }

    @NonNull
    @Override
    public AndroidVersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new AndroidVersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AndroidVersionViewHolder holder, int position) {
        AndroidVersion androidVersion = androidVersions.get(position);

        holder.logoImageView.setImageResource(androidVersion.imageResId);
        holder.codeNameTextView.setText(androidVersion.codeName);
        holder.versionTextView.setText(androidVersion.version);

        int backgroundColor = position % 2 == 0
                ? R.color.row_even
                : R.color.row_odd;
        holder.cardView.setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), backgroundColor)
        );

        holder.itemView.setOnClickListener(v -> Toast.makeText(
                v.getContext(),
                "You selected: " + androidVersion.codeName + " (" + androidVersion.version + ")",
                Toast.LENGTH_SHORT
        ).show());
    }

    @Override
    public int getItemCount() {
        return androidVersions.size();
    }

    public static class AndroidVersionViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView logoImageView;
        TextView codeNameTextView;
        TextView versionTextView;

        AndroidVersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.versionCardView);
            logoImageView = itemView.findViewById(R.id.logoImageView);
            codeNameTextView = itemView.findViewById(R.id.codeNameTextView);
            versionTextView = itemView.findViewById(R.id.versionTextView);
        }
    }
}
