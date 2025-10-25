package com.fly_app.litman;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Date;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private EditText inputDate;
    private Spinner spinnerFormat;
    private AppCompatButton btnFormatDate, btnResetDateFix;
    private CardView resultCardDateFix;
    private TextView textResultDate;

    private String[] formatOptions = {
            "yyyy-MM-dd",
            "dd/MM/yyyy",
            "MMM dd, yyyy",
            "EEEE, MMM dd yyyy",
            "MM-dd-yyyy",
            "dd MMM yyyy"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputDate = findViewById(R.id.inputDate);
        spinnerFormat = findViewById(R.id.spinnerFormat);
        btnFormatDate = findViewById(R.id.btnFormatDate);
        btnResetDateFix = findViewById(R.id.btnResetDateFix);
        resultCardDateFix = findViewById(R.id.resultCardDateFix);
        textResultDate = findViewById(R.id.textResultDate);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, formatOptions);
        spinnerFormat.setAdapter(adapter);

        // Date picker for inputDate
        inputDate.setFocusable(false);
        inputDate.setClickable(true);
        inputDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            DatePickerDialog dpd = new DatePickerDialog(MainActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        String selectedDate = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                        inputDate.setText(selectedDate);
                    },
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );
            dpd.show();
        });

        btnFormatDate.setOnClickListener(v -> formatDate());
        btnResetDateFix.setOnClickListener(v -> resetAll());
    }

    private void formatDate() {
        String dateStr = inputDate.getText().toString().trim();
        String selectedFormat = spinnerFormat.getSelectedItem().toString();

        if (TextUtils.isEmpty(dateStr)) {
            inputDate.setError("Please select a date.");
            return;
        }

        Date date = parseDate(dateStr);
        if (date == null) {
            inputDate.setError("Invalid date format.");
            return;
        }

        SimpleDateFormat formatter = new SimpleDateFormat(selectedFormat, Locale.getDefault());
        String formattedDate = formatter.format(date);

        textResultDate.setText(formattedDate);
        resultCardDateFix.setVisibility(View.VISIBLE);
    }

    private Date parseDate(String input) {
        String[] inputFormats = {"yyyy-MM-dd", "dd/MM/yyyy"};
        for (String fmt : inputFormats) {
            try {
                return new SimpleDateFormat(fmt, Locale.getDefault()).parse(input);
            } catch (ParseException ignored) { }
        }
        return null;
    }

    private void resetAll() {
        inputDate.setText("");
        spinnerFormat.setSelection(0);
        resultCardDateFix.setVisibility(View.GONE);
        textResultDate.setText("");
        inputDate.setError(null);
    }
}