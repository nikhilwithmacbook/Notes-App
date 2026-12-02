package com.nikhil.notes;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class ViewNotesActivity extends AppCompatActivity {

    TextToSpeech textToSpeech;
    DialogInterface di;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_notes);

        getSupportActionBar().setTitle(getIntent().getStringExtra("TITLE"));

        TextView txtTitle = findViewById(R.id.txtTitle);
        TextView txtDescription = findViewById(R.id.txtDescription);

        txtTitle.setText(getIntent().getStringExtra("TITLE"));
        txtDescription.setText(getIntent().getStringExtra("DESCRIPTION"));

        String Title = getIntent().getStringExtra("TITLE");
        String Description = getIntent().getStringExtra("DESCRIPTION");

        textToSpeech = new TextToSpeech(ViewNotesActivity.this, new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status != TextToSpeech.ERROR){
                    textToSpeech.setLanguage(Locale.UK);
                }
            }
        });

        TextView textTitle = findViewById(R.id.txtTitle);
        TextView textDescription = findViewById(R.id.txtDescription);

        textTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textToSpeech.speak(Title,TextToSpeech.QUEUE_FLUSH,null);
            }
        });

        textDescription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textToSpeech.speak(Description,TextToSpeech.QUEUE_FLUSH,null);
            }
        });

    }

    @Override
    protected void onDestroy() {
        textToSpeech.stop();
        super.onDestroy();
    }

    @Override
    protected void onPause() {
        textToSpeech.stop();
        super.onPause();
    }
}