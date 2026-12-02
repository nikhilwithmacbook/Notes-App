package com.nikhil.notes;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler extends SQLiteOpenHelper {

    public DatabaseHandler(Context context) {
        super(context, "notes.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE NOTES(ID INTEGER PRIMARY KEY AUTOINCREMENT,TITLE TEXT NOT NULL,DESCRIPTION TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS NOTES");
        onCreate(db);
    }

    public void addNotes(NotesModel notesModel){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("TITLE",notesModel.getTitle());
        contentValues.put("DESCRIPTION",notesModel.getDescription());
        db.insert("NOTES",null,contentValues);
        db.close();
    }

    public List<NotesModel> getList(){
        SQLiteDatabase db = this.getReadableDatabase();
        List<NotesModel> list = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM NOTES",null);
        if (cursor.moveToFirst()){
            do {
                int id = Integer.parseInt(cursor.getString(0));
                String title = cursor.getString(1);
                String description = cursor.getString(2);
                list.add(new NotesModel(id,title,description));
            }while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void deleteNotes(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("NOTES","ID = ? ",new String[]{String.valueOf(id)});
        db.close();
    }

    public void updateNotes(NotesModel notesModel){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("TITLE",notesModel.getTitle());
        contentValues.put("DESCRIPTION",notesModel.getDescription());
        db.update("NOTES",contentValues,"ID = ? ",new String[]{String.valueOf(notesModel.getId())});
        db.close();
    }


}
