package com.example.notesapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText titleInput, contentInput;
    Button addButton;
    ListView listView;
    List<Note> notes;
    ArrayAdapter<String> adapter;
    NoteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        titleInput = findViewById(R.id.titleInput);
        contentInput = findViewById(R.id.contentInput);
        addButton = findViewById(R.id.addButton);
        listView = findViewById(R.id.listView);

        db = NoteDatabase.getInstance(this);
        notes = db.noteDao().getAllNotes();

        List<String> titles = new ArrayList<>();
        for (Note n : notes) titles.add(n.title);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles);
        listView.setAdapter(adapter);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String t = titleInput.getText().toString();
                String c = contentInput.getText().toString();
                if (!t.isEmpty() && !c.isEmpty()) {
                    Note note = new Note(t, c);
                    db.noteDao().insert(note);
                    notes.add(note);
                    adapter.add(t);
                    adapter.notifyDataSetChanged();
                    titleInput.setText("");
                    contentInput.setText("");
                }
            }
        });
    }
}
