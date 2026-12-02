package com.nikhil.notes;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        getSupportActionBar().setTitle("Add");

        EditText editTextTitle = findViewById(R.id.editTextTitle);
        EditText editTextDescription = findViewById(R.id.editTextDescription);
        Button ButtonAdd = findViewById(R.id.ButtonAdd);

        ButtonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Title = editTextTitle.getText().toString();
                String Description = editTextDescription.getText().toString();
                if (Title.isEmpty() || Description.isEmpty()){
                    Toast.makeText(AddActivity.this,
                            "Please Fill all the Details !",
                            Toast.LENGTH_SHORT).show();
                }
                else {
                    DatabaseHandler db = new DatabaseHandler(AddActivity.this);
                    db.addNotes(new NotesModel(Title,Description));
                    startActivity(new Intent(AddActivity.this,MainActivity.class));
                }
            }
        });

    }
}