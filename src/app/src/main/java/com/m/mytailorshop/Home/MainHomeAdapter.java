package com.m.mytailorshop.Home;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.m.mytailorshop.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Mubashir a on 8/1/2018.
 */

public class MainHomeAdapter extends RecyclerView.Adapter<MainHomeAdapter.ViewHolder> {
    private ItemClickListener mClickListener;
    private Context context;
    List<DashboardModel> mNamesList = new ArrayList<>();
    String name;
    int image;


    public MainHomeAdapter(Context context, List<DashboardModel> model) {
        this.context = context;
        this.mNamesList = model;
    }
    public void update(List<DashboardModel> list){
        this.mNamesList=list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_item_view, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, final int position) {
        TextView mName = holder.name;
        ImageView mImage = holder.image;


        name = mNamesList.get(position).getName();
        image = mNamesList.get(position).getImages();
        mImage.setImageResource(image);
        mName.setText(name);
    }

    @Override
    public int getItemCount() {
        return mNamesList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView name;
        ImageView image;
        LinearLayout linearLayout;

        public ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            name.setOnClickListener(this);
            image = itemView.findViewById(R.id.image);
            image.setOnClickListener(this);
            linearLayout = (LinearLayout) itemView.findViewById(R.id.main_container);
            linearLayout.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null)
                mClickListener.onItemClick(view, getAdapterPosition());
        }
    }


    // allows clicks events to be caught
    public void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    // parent activity will implement this method to respond to click events
    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }


}
