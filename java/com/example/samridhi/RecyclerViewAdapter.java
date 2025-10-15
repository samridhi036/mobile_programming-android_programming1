//package com.example.samridhi;
//
//import android.app.Activity;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.ArrayList;
//
//public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {
//
//    Activity context;
//    ArrayList<dataModel> data;
//    public RecyclerViewAdapter(Activity context, ArrayList<dataModel> data){
//        this.context=context;
//        this.data=data;
//    }
//
//    @NonNull
//    @Override
//    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        LayoutInflater layoutInflater=LayoutInflater.from(context);
//        View listItem= layoutInflater.inflate(R.layout.recycleritem,parent,false);
//        return new ViewHolder(listItem);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull RecyclerViewAdapter.ViewHolder holder, int position) {
//        final dataModel current= data.get(position);
//        holder.txtId.setText(String.valueOf(current.getId()));
//        holder.txtName.setText(current.getName());
//        holder.txtAddress.setText(current.getAddress());
//    }
//
//    @Override
//    public int getItemCount() {
//        return data.size();
//    }
//
//    public static class ViewHolder extends RecyclerView.ViewHolder{
//        TextView txtId, txtName, txtAddress;
//
//        public ViewHolder(@NonNull View itemView) {
//            super(itemView);
//
//            txtId= itemView.findViewById(R.id.id);
//            txtName= itemView.findViewById(R.id.name);
//            txtAddress= itemView.findViewById(R.id.address);
//        }
//    }
//}
