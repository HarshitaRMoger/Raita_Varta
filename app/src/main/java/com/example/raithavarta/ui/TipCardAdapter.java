package com.example.raithavarta.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.raithavarta.R;
import com.example.raithavarta.data.CropTip;

import java.util.ArrayList;
import java.util.List;

public class TipCardAdapter extends RecyclerView.Adapter<TipCardAdapter.TipViewHolder> {
    private final Context context;
    private final List<CropTip> tips = new ArrayList<>();

    public TipCardAdapter(Context context) {
        this.context = context;
    }

    public void submitTips(List<CropTip> newTips) {
        tips.clear();
        tips.addAll(newTips);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tip_card, parent, false);
        return new TipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        CropTip tip = tips.get(position);
        holder.cropName.setText(tip.crop + " • " + tip.district);
        holder.title.setText(tip.titleKannada);
        holder.action.setText(tip.actionKannada);
        holder.scienceNote.setText(tip.scienceNote);
        holder.storyTitle.setText(context.getString(R.string.success_story, tip.successFarmer));
        holder.storyBody.setText(tip.successStory);
        holder.urgentBadge.setVisibility(tip.urgent ? View.VISIBLE : View.GONE);

        int imageId = context.getResources().getIdentifier(
                tip.imageName,
                "drawable",
                context.getPackageName());
        Glide.with(context)
                .load(imageId)
                .centerCrop()
                .placeholder(R.drawable.crop_placeholder)
                .into(holder.cropImage);
    }

    @Override
    public int getItemCount() {
        return tips.size();
    }

    static class TipViewHolder extends RecyclerView.ViewHolder {
        final ImageView cropImage;
        final TextView cropName;
        final TextView urgentBadge;
        final TextView title;
        final TextView action;
        final TextView scienceNote;
        final TextView storyTitle;
        final TextView storyBody;

        TipViewHolder(@NonNull View itemView) {
            super(itemView);
            cropImage = itemView.findViewById(R.id.cropImage);
            cropName = itemView.findViewById(R.id.cropName);
            urgentBadge = itemView.findViewById(R.id.urgentBadge);
            title = itemView.findViewById(R.id.tipTitle);
            action = itemView.findViewById(R.id.tipAction);
            scienceNote = itemView.findViewById(R.id.scienceNote);
            storyTitle = itemView.findViewById(R.id.storyTitle);
            storyBody = itemView.findViewById(R.id.storyBody);
        }
    }
}
