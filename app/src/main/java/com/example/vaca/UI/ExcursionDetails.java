package com.example.vaca.UI;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.vaca.R;
import com.example.vaca.database.Repository;
import com.example.vaca.entities.Excursion;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ExcursionDetails extends AppCompatActivity {

    EditText editTitle;
    TextView editExcursionDate;
    Repository repository;

    int excursionID;
    int vacationID;

    Excursion currentExcursion;

    final Calendar myCalendarDate = Calendar.getInstance();
    DatePickerDialog.OnDateSetListener excursionDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_details);

        repository = new Repository(getApplication());

        // Get values passed in
        editTitle = findViewById(R.id.excursionTitle);
        editExcursionDate = findViewById(R.id.excursionDate);

        String title = getIntent().getStringExtra("title");
        excursionID = getIntent().getIntExtra("id", -1);
        vacationID = getIntent().getIntExtra("vacationID", -1);

        editTitle.setText(title);

        // Load existing excursion data if editing
        if (excursionID != -1) {
            for (Excursion e : repository.getmAllExcursions()) {
                if (e.getExcursionID() == excursionID) {
                    currentExcursion = e;
                    break;
                }
            }

            if (currentExcursion != null) {
                editTitle.setText(currentExcursion.getExcursionTitle());
                editExcursionDate.setText(currentExcursion.getExcursionDate());

                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy", Locale.US);
                    myCalendarDate.setTime(sdf.parse(currentExcursion.getExcursionDate()));
                } catch (Exception ignored) {}
            }
        }

        // Date picker behavior
        excursionDate = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                myCalendarDate.set(Calendar.YEAR, year);
                myCalendarDate.set(Calendar.MONTH, month);
                myCalendarDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                updateLabel();
            }
        };

        editExcursionDate.setOnClickListener(v -> {
            new DatePickerDialog(
                    ExcursionDetails.this,
                    excursionDate,
                    myCalendarDate.get(Calendar.YEAR),
                    myCalendarDate.get(Calendar.MONTH),
                    myCalendarDate.get(Calendar.DAY_OF_MONTH)
            ).show();
        });
    }

    private void updateLabel() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy", Locale.US);
        editExcursionDate.setText(sdf.format(myCalendarDate.getTime()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_excursion_details, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        // Save
        if (item.getItemId() == R.id.excursionsave) {

            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy", Locale.US);
            String dateString = sdf.format(myCalendarDate.getTime());

            Excursion excursion;

            if (excursionID == -1) {
                // Create new ID
                if (repository.getmAllExcursions().size() == 0)
                    excursionID = 1;
                else
                    excursionID = repository.getmAllExcursions()
                            .get(repository.getmAllExcursions().size() - 1)
                            .getExcursionID() + 1;

                excursion = new Excursion(
                        excursionID,
                        editTitle.getText().toString(),
                        vacationID,
                        dateString
                );

                repository.insert(excursion);

            } else {

                excursion = new Excursion(
                        excursionID,
                        editTitle.getText().toString(),
                        vacationID,
                        dateString
                );

                repository.update(excursion);
            }

            finish();
            return true;
        }

        // Delete
        if (item.getItemId() == R.id.excursiondelete) {

            for (Excursion e : repository.getmAllExcursions()) {
                if (e.getExcursionID() == excursionID) {
                    currentExcursion = e;
                    break;
                }
            }

            repository.delete(currentExcursion);
            Toast.makeText(this, currentExcursion.getExcursionTitle() + " was deleted", Toast.LENGTH_LONG).show();
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
