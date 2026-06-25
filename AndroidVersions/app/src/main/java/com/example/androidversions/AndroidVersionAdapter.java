package com.example.androidversions;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidversions.databinding.ItemAndroidVersionBinding;

import java.util.ArrayList;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {
    private Context context ;
    private ArrayList<AndroidVersion> versionList ;


    public AndroidVersionAdapter(ArrayList<AndroidVersion> versionList, Context context) {
        this.versionList = versionList;
        this.context = context;
    }



    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAndroidVersionBinding itemBinding = ItemAndroidVersionBinding
                .inflate(LayoutInflater.from(context),parent,false);
        return new VersionViewHolder(itemBinding);
    }


    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion currentVersion = versionList.get(position);

        holder.itemBinding.imgLogo.setImageResource(currentVersion.getImageResId());
        holder.itemBinding.txtCodeName.setText(currentVersion.getCodeName());
        holder.itemBinding.txtVersionNum.setText(currentVersion.getVersion());

        holder.itemView.setOnClickListener(v -> {
            String message = "You selected:"+currentVersion.getCodeName()+"("+currentVersion.getVersion()+")";
            Toast.makeText(context,message , Toast.LENGTH_SHORT).show();
        });

        if (position % 2 == 0){
            holder.itemBinding.cardView.setCardBackgroundColor(Color.parseColor("#E8F5E9"));
        }else {
            holder.itemBinding.cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
        }

    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }


    public static class VersionViewHolder extends RecyclerView.ViewHolder{
        private final ItemAndroidVersionBinding itemBinding ;
        public VersionViewHolder(@NonNull ItemAndroidVersionBinding itemBinding) {
            super(itemBinding.getRoot());

            this.itemBinding = itemBinding;
        }
    }
}
