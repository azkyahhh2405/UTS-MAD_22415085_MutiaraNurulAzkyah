package com.example.mrpotattoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private CheckBox cbHat, cbEyebrows, cbNose, cbEars, cbArms, cbMouth, cbEyes, cbMustache, cbGlasses, cbShoes;
    private ImageView imgHat, imgEyebrows, imgNose, imgEars, imgArms, imgMouth, imgEyes, imgMustache, imgGlasses, imgShoes;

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

        // Hubungkan CheckBox
        cbHat = findViewById(R.id.cbHat);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbNose = findViewById(R.id.cbNose);
        cbEars = findViewById(R.id.cbEars);
        cbArms = findViewById(R.id.cbArms);
        cbMouth = findViewById(R.id.cbMouth);
        cbEyes = findViewById(R.id.cbEyes);
        cbMustache = findViewById(R.id.cbMustache);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbShoes = findViewById(R.id.cbShoes);

        // Hubungkan ImageView bagian tubuh
        imgHat = findViewById(R.id.imgHat);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgNose = findViewById(R.id.imgNose);
        imgEars = findViewById(R.id.imgEars);
        imgArms = findViewById(R.id.imgArms);
        imgMouth = findViewById(R.id.imgMouth);
        imgEyes = findViewById(R.id.imgEyes);
        imgMustache = findViewById(R.id.imgMustache);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgShoes = findViewById(R.id.imgShoes);

        // Pasang listener tiap checkbox
        bindCheckbox(cbHat, imgHat);
        bindCheckbox(cbEyebrows, imgEyebrows);
        bindCheckbox(cbNose, imgNose);
        bindCheckbox(cbEars, imgEars);
        bindCheckbox(cbArms, imgArms);
        bindCheckbox(cbMouth, imgMouth);
        bindCheckbox(cbEyes, imgEyes);
        bindCheckbox(cbMustache, imgMustache);
        bindCheckbox(cbGlasses, imgGlasses);
        bindCheckbox(cbShoes, imgShoes);

        // Tombol Tampilkan Semua & Sembunyikan Semua
        Button btnShowAll = findViewById(R.id.btnShowAll);
        Button btnHideAll = findViewById(R.id.btnHideAll);

        btnShowAll.setOnClickListener(v -> setAllChecked(true));
        btnHideAll.setOnClickListener(v -> setAllChecked(false));
    }

    private void bindCheckbox(CheckBox checkBox, ImageView imageView) {
        imageView.setVisibility(checkBox.isChecked() ? View.VISIBLE : View.GONE);
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) ->
                imageView.setVisibility(isChecked ? View.VISIBLE : View.GONE));
    }

    private void setAllChecked(boolean checked) {
        cbHat.setChecked(checked);
        cbEyebrows.setChecked(checked);
        cbNose.setChecked(checked);
        cbEars.setChecked(checked);
        cbArms.setChecked(checked);
        cbMouth.setChecked(checked);
        cbEyes.setChecked(checked);
        cbMustache.setChecked(checked);
        cbGlasses.setChecked(checked);
        cbShoes.setChecked(checked);
    }
}