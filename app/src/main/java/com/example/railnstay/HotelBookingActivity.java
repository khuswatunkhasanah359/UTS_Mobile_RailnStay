package com.example.railnstay;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class HotelBookingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel_booking);

        ImageView btnBack = findViewById(R.id.btnBack);
        Spinner spinnerHotel = findViewById(R.id.spinnerHotel);
        Spinner spinnerKamar = findViewById(R.id.spinnerKamar);
        Spinner spinnerMalam = findViewById(R.id.spinnerMalam);
        final EditText etCheckIn = findViewById(R.id.etCheckIn);
        Button btnBookHotel = findViewById(R.id.btnBookHotel);

        // Setup Spinners
        String[] hotels = new String[]{"Grand Rail Hotel", "Stay Inn", "Luxury Palace", "Budget Stay"};
        String[] roomTypes = new String[]{"Standard Room", "Deluxe Room", "Suite", "Family Room"};
        Integer[] nights = new Integer[]{1, 2, 3, 4, 5, 6, 7};

        setupSpinner(spinnerHotel, hotels);
        setupSpinner(spinnerKamar, roomTypes);
        setupSpinner(spinnerMalam, nights);

        if (btnBack != null) {
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });
        }

        if (etCheckIn != null) {
            etCheckIn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    final Calendar c = Calendar.getInstance();
                    int year = c.get(Calendar.YEAR);
                    int month = c.get(Calendar.MONTH);
                    int day = c.get(Calendar.DAY_OF_MONTH);

                    DatePickerDialog datePickerDialog = new DatePickerDialog(HotelBookingActivity.this,
                            new DatePickerDialog.OnDateSetListener() {
                                @Override
                                public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                    etCheckIn.setText(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year);
                                }
                            }, year, month, day);
                    datePickerDialog.show();
                }
            });
        }

        if (btnBookHotel != null) {
            btnBookHotel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(HotelBookingActivity.this, "Pesanan Hotel Berhasil!", Toast.LENGTH_LONG).show();
                    finish();
                }
            });
        }
    }

    private void setupSpinner(Spinner spinner, Object[] items) {
        ArrayAdapter<Object> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
}