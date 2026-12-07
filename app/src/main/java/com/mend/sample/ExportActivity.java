package com.mend.sample;

import android.app.Activity;
import android.os.Bundle;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ExportActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String exportName = getIntent().getStringExtra("exportName");
        loadExport(exportName);
    }

    private int loadExport(String exportName) {
        File exportsDir = new File(getExternalFilesDir(null), "exports");
        File export = new File(exportsDir, exportName);
        try (FileInputStream stream = new FileInputStream(export)) {
            return stream.available();
        } catch (IOException e) {
            return -1;
        }
    }
}
