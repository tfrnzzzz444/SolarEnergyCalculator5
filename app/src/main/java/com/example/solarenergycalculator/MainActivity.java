package com.example.solarenergycalculator;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;

    boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // CONNECT XML IDS
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        TextView tvSignup = findViewById(R.id.tvSignup);

        String text = "Don't have account? Sign Up";

        SpannableString ss = new SpannableString(text);

        ForegroundColorSpan orangeSpan =
                new ForegroundColorSpan(0xFFFF7A00);

// Dynamically find "Sign Up"
        int start = text.indexOf("Sign Up");
        int end = start + "Sign Up".length();

        ss.setSpan(
                orangeSpan,
                start,
                end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        tvSignup.setText(ss);

        // SHOW / HIDE PASSWORD
        etPassword.setOnTouchListener((v, event) -> {

            final int DRAWABLE_RIGHT = 2;

            if (event.getAction() == MotionEvent.ACTION_UP) {

                if (event.getRawX() >= (etPassword.getRight()
                        - etPassword.getCompoundDrawables()[DRAWABLE_RIGHT]
                        .getBounds().width())) {

                    if (isPasswordVisible) {

                        // HIDE PASSWORD
                        etPassword.setInputType(
                                InputType.TYPE_CLASS_TEXT |
                                        InputType.TYPE_TEXT_VARIATION_PASSWORD
                        );

                        etPassword.setCompoundDrawablesWithIntrinsicBounds(
                                android.R.drawable.ic_lock_lock,
                                0,
                                R.drawable.ic_eye_off,
                                0
                        );

                        isPasswordVisible = false;

                    } else {

                        // SHOW PASSWORD
                        etPassword.setInputType(
                                InputType.TYPE_CLASS_TEXT |
                                        InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                        );

                        etPassword.setCompoundDrawablesWithIntrinsicBounds(
                                android.R.drawable.ic_lock_lock,
                                0,
                                R.drawable.ic_eye,
                                0
                        );

                        isPasswordVisible = true;
                    }

                    // KEEP CURSOR AT END
                    etPassword.setSelection(etPassword.getText().length());

                    return true;
                }
            }

            return false;
        });
    }

    // LOGIN FUNCTION
    public void loginUser(View view) {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // EMAIL EMPTY
        if (email.isEmpty()) {

            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }

        // INVALID EMAIL FORMAT
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
                || !email.endsWith("@gmail.com")) {

            etEmail.setError("Enter a valid Gmail address");
            etEmail.requestFocus();
            return;
        }

        // PASSWORD EMPTY
        if (password.isEmpty()) {

            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }

        // PASSWORD LENGTH
        if (password.length() < 6) {

            etPassword.setError("Minimum 6 characters");
            etPassword.requestFocus();
            return;
        }

        // SUCCESS
        Intent intent = new Intent(MainActivity.this, LoadingActivity.class);
        startActivity(intent);
        finish();
    }
}