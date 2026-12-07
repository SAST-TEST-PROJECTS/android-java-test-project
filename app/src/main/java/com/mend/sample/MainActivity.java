package com.mend.sample;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String fileName = intent.getStringExtra("fileName");
        String userId = intent.getStringExtra("userId");
        readNote(fileName);
        findUser(userId);
        readStoredAttachment();
    }

    private String readStoredAttachment() {
        SQLiteDatabase db = openOrCreateDatabase("attachments.db", MODE_PRIVATE, null);
        Cursor cursor = db.rawQuery("SELECT path FROM attachments LIMIT 1", null);
        String storedPath = cursor.moveToFirst() ? cursor.getString(0) : "";
        cursor.close();
        File attachment = new File(getFilesDir(), storedPath);
        try (BufferedReader reader = new BufferedReader(new FileReader(attachment))) {
            return reader.readLine();
        } catch (IOException e) {
            return "";
        }
    }

    private String readNote(String fileName) {
        File notesDir = new File(getFilesDir(), "notes");
        File note = new File(notesDir, fileName);
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(note))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
        } catch (IOException e) {
            return "";
        }
        return content.toString();
    }

    private String findUser(String userId) {
        SQLiteDatabase db = openOrCreateDatabase("users.db", MODE_PRIVATE, null);
        String query = "SELECT name FROM users WHERE id = '" + userId + "'";
        Cursor cursor = db.rawQuery(query, null);
        try {
            return cursor.moveToFirst() ? cursor.getString(0) : "";
        } finally {
            cursor.close();
        }
    }
}
