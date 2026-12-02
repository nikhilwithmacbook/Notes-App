package com.nikhil.notes;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class UpdateActivity extends AppCompatActivity {

    EditText edtTitle,edtDescription;
    Button buttonUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        getSupportActionBar().setTitle("Update");

        edtTitle = findViewById(R.id.editTitle);
        edtDescription = findViewById(R.id.editDescription);
        buttonUpdate = findViewById(R.id.btnAdd);

        edtTitle.setText(getIntent().getStringExtra("TITLE"));
        edtDescription.setText(getIntent().getStringExtra("DESCRIPTION"));

        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = edtTitle.getText().toString();
                String description = edtDescription.getText().toString();
                if (title.isEmpty() || description.isEmpty()){
                    Toast.makeText(UpdateActivity.this, "Please Fill all the Details !", Toast.LENGTH_SHORT).show();
                }
                else {
                    DatabaseHandler db = new DatabaseHandler(UpdateActivity.this);
                    int id = getIntent().getIntExtra("ID",0);
                    db.updateNotes(new NotesModel(id,
                            title,description));
                    startActivity(new Intent(UpdateActivity.this,MainActivity.class));
                }
            }
        });

    }
}