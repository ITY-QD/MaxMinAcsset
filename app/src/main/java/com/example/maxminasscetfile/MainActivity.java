package com.example.maxminasscetfile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    Button btnOpenFile;
    TextView lblNoiDung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnOpenFile = findViewById(R.id.btnOpenFile);
        lblNoiDung = findViewById(R.id.lblNoiDung);

        // Khởi tạo sự kiện onclick cho button
        btnOpenFile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DocFile();
            }
        });
    }

    private void DocFile() {
        try {
            InputStream inputStream = getAssets().open("Number.txt");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            String line = reader.readLine();
            if (line != null) {
                String[] myArray = line.split("\\s+");

                int max = Integer.parseInt(myArray[0]);
                int min = Integer.parseInt(myArray[0]);
                int currentNumber = 0;

                for (String obj : myArray) {
                    currentNumber = Integer.parseInt(obj);
                    if (currentNumber > max) {
                        max = currentNumber;
                    }
                    if (currentNumber < min) {
                        min = currentNumber;
                    }
                }
                lblNoiDung.setText("Kết quả Max là " + max + "\nKết quả Min là " + min);





            }

            reader.close();
            inputStream.close();
        } catch (IOException e) {
            lblNoiDung.setText("Lỗi đọc file: " + e.getMessage());
        } catch (NumberFormatException e) {
            lblNoiDung.setText("Lỗi dữ liệu trong file!");
        }
    }
}
