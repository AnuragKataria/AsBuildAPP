package com.example.rbtapp.model;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.rbtapp.CableBlowing;
import com.example.rbtapp.Measurement;
import com.example.rbtapp.NetworkManager;
import com.example.rbtapp.NetworkTicketActivity;
import com.example.rbtapp.R;
import com.example.rbtapp.offlineNetworkManager;
import com.example.rbtapp.offlineNetworkTicketActivity;

import java.util.List;

public class ModuleAdapter extends RecyclerView.Adapter<ModuleAdapter.ViewHolder>{

    Context context;
    List<Module> list;
    String status;

    public ModuleAdapter(Context context, List<Module> list, String status){
        this.context = context;
        this.list = list;
        this.status = status;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_module,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder,int position){

        Module m = list.get(position);

        holder.title.setText(m.title);
        holder.desc.setText(m.desc);

        holder.itemView.setOnClickListener(v -> {

            if(m.getTitle().equals("Network Tickets")){

                if ("online".equals(status)) {
                    Intent intent = new Intent(context, NetworkTicketActivity.class);
                    context.startActivity(intent);
                }else{
                    Intent intent = new Intent(context, offlineNetworkTicketActivity.class);
                    context.startActivity(intent);
                }

            }else if(m.getTitle().equals("Measurement")){
                Intent intent = new Intent(context, Measurement.class);
                context.startActivity(intent);
            }else if(m.getTitle().equals("Cable Blowing")){
                Intent intent = new Intent(context, CableBlowing.class);
                context.startActivity(intent);
            }else if(m.getTitle().equals("Network Manager")){

                if ("online".equals(status)) {
                    Intent intent = new Intent(context, NetworkManager.class);
                    context.startActivity(intent);
                }else{
                    Intent intent = new Intent(context, offlineNetworkManager.class);
                    context.startActivity(intent);
                }
            }

        });
    }

    @Override
    public int getItemCount(){
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder{

        TextView title,desc;

        public ViewHolder(View itemView){
            super(itemView);

            title = itemView.findViewById(R.id.moduleTitle);
            desc = itemView.findViewById(R.id.moduleDesc);
        }
    }
}
