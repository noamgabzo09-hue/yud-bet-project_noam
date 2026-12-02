package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText firstName, lastName, email;
    RadioGroup classGroup;
    Spinner major;
    CheckBox notifications, terms;
    Button registerButton;
    TextView termsError, classError, majorError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firstName = findViewById(R.id.firstName);
        lastName = findViewById(R.id.lastName);
        email = findViewById(R.id.email);

        classGroup = findViewById(R.id.classGroup);
        major = findViewById(R.id.major);

        notifications = findViewById(R.id.notifications);
        terms = findViewById(R.id.terms);

        registerButton = findViewById(R.id.registerButton);

        termsError = findViewById(R.id.termsError);
        classError = findViewById(R.id.classError);
        majorError = findViewById(R.id.majorError);

        // הסרת הודעת שגיאה כשהמשתמש מתקן את הקלט
        classGroup.setOnCheckedChangeListener(
                (group, checkedId) -> classError.setVisibility(View.GONE));

        terms.setOnCheckedChangeListener((button, checked) -> {
            if (checked) {
                termsError.setVisibility(View.GONE);
            }
        });

        major.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view, int position, long id) {
                        if (position > 0) {
                            majorError.setVisibility(View.GONE);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        loadSavedData();

        registerButton.setOnClickListener(v -> register());
    }

    // ממלא את הטופס בנתונים האחרונים שנשמרו (אם יש)
    private void loadSavedData() {
        Student saved = StudentPrefs.load(this);

        if (saved == null) {
            return;
        }

        firstName.setText(saved.firstName);
        lastName.setText(saved.lastName);
        email.setText(saved.email);

        for (int i = 0; i < classGroup.getChildCount(); i++) {
            RadioButton radioButton = (RadioButton) classGroup.getChildAt(i);
            if (radioButton.getText().toString().equals(saved.studentClass)) {
                radioButton.setChecked(true);
                break;
            }
        }

        for (int i = 0; i < major.getAdapter().getCount(); i++) {
            if (major.getAdapter().getItem(i).toString().equals(saved.major)) {
                major.setSelection(i);
                break;
            }
        }

        notifications.setChecked(saved.notifications);
        terms.setChecked(saved.terms);
    }

    private void register() {

        firstName.setError(null);
        lastName.setError(null);
        email.setError(null);

        termsError.setVisibility(View.GONE);
        classError.setVisibility(View.GONE);
        majorError.setVisibility(View.GONE);

        boolean valid = true;

        String fName = firstName.getText().toString().trim();
        String lName = lastName.getText().toString().trim();
        String mail = email.getText().toString().trim();

        if (fName.isEmpty()) {
            firstName.setError(getString(R.string.error_first_name));
            valid = false;
        }

        if (lName.isEmpty()) {
            lastName.setError(getString(R.string.error_last_name));
            valid = false;
        }

        if (mail.isEmpty()
                || !Patterns.EMAIL_ADDRESS.matcher(mail).matches()) {
            email.setError(getString(R.string.error_email));
            valid = false;
        }

        int selectedId = classGroup.getCheckedRadioButtonId();
        String studentClass = "";

        if (selectedId == -1) {
            classError.setText(getString(R.string.error_class));
            classError.setVisibility(View.VISIBLE);
            valid = false;
        } else {
            RadioButton selectedClass = findViewById(selectedId);
            studentClass = selectedClass.getText().toString();
        }

        String selectedMajor = "";

        if (major.getSelectedItemPosition() == 0) {
            majorError.setText(getString(R.string.error_major));
            majorError.setVisibility(View.VISIBLE);
            valid = false;
        } else {
            selectedMajor = major.getSelectedItem().toString();
        }

        if (!terms.isChecked()) {
            termsError.setText(getString(R.string.error_terms));
            termsError.setVisibility(View.VISIBLE);
            valid = false;
        }

        if (!valid) {
            return;
        }

        Student student = new Student(
                fName,
                lName,
                mail,
                studentClass,
                selectedMajor,
                notifications.isChecked(),
                terms.isChecked());

        StudentPrefs.save(this, student);

        Intent intent = new Intent(this, DetailsActivity.class);
        student.putInto(intent);
        startActivity(intent);
    }
}
