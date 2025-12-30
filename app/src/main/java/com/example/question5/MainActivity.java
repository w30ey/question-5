package com.example.question5;

import android.os.Bundle;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Spinner spinner = findViewById(R.id.spinner);

        List<Country> countries = new ArrayList<>();
        countries.add(new Country("Ethiopia", R.drawable.flag_ethiopia));
        countries.add(new Country("Eritrea", R.drawable.flag_eritrea));
        countries.add(new Country("Egypt", R.drawable.flag_egypt));

        CountryAdapter adapter = new CountryAdapter(this, countries);
        spinner.setAdapter(adapter);
    }
}
