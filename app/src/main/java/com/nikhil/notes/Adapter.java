package com.nikhil.notes;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder>{

    private Context context;
    private List<NotesModel> dataset;
    private DatabaseHandler databaseHandler;

    public static class ViewHolder extends RecyclerView.ViewHolder{
        CardView cardView;
        TextView txtTitle,txtDescription;
        Button btnDelete,btnUpdate;
        public ViewHolder(View v){
            super(v);
            cardView = v.findViewById(R.id.card);
            txtTitle = v.findViewById(R.id.txtTitle);
            txtDescription = v.findViewById(R.id.txtDescription);
            btnDelete = v.findViewById(R.id.btnDelete);
            btnUpdate = v.findViewById(R.id.btnUpdate);
        }
    }
    public Adapter(Context context, List<NotesModel> dataset){
        this.context = context;
        this.dataset = dataset;
        databaseHandler = new DatabaseHandler(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_notes_list,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.cardView.setAnimation(AnimationUtils.loadAnimation(context,R.anim.animation));
        NotesModel notesModel = dataset.get(holder.getAdapterPosition());
        String title = notesModel.getTitle();
        String description = notesModel.getDescription();
        holder.txtTitle.setText(title);
        holder.txtDescription.setText(description);
        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                databaseHandler.deleteNotes(notesModel.getId());
                dataset.remove(holder.getAdapterPosition());
                notifyItemRemoved(holder.getAdapterPosition());
            }
        });
        holder.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context,UpdateActivity.class);
                intent.putExtra("ID",notesModel.getId());
                intent.putExtra("TITLE",notesModel.getTitle());
                intent.putExtra("DESCRIPTION",notesModel.getDescription());
                context.startActivity(intent);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context,ViewNotesActivity.class);
                intent.putExtra("ID",notesModel.getId());
                intent.putExtra("TITLE",notesModel.getTitle());
                intent.putExtra("DESCRIPTION",notesModel.getDescription());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }
}
