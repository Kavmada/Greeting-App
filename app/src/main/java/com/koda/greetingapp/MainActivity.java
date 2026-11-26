
package com.koda.greetingapp;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import android.content.Context;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;

public class MainActivity extends AppCompatActivity {

    // Declare UI components
    EditText etName;
    Button btnGreet;
    TextView tvGreeting;
    ScrollView scrollView;

    // Declare Lottie animation component
    LottieAnimationView fireworksAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable edge-to-edge display
        WindowCompat.enableEdgeToEdge(getWindow());

        // Load the XML layout
        setContentView(R.layout.activity_main);

        // Connect Java variables with XML components
        etName = findViewById(R.id.etName);
        btnGreet = findViewById(R.id.btnGreet);
        tvGreeting = findViewById(R.id.tvGreeting);
        scrollView = findViewById(R.id.scrollView);

        // Connect Lottie animation
        fireworksAnimation = findViewById(R.id.fireworksAnimation);

        // Handle system bars and keyboard spacing
        View mainView = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(
                mainView, (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    Insets keyboard = insets.getInsets(
                            WindowInsetsCompat.Type.ime()
                    );

                    // Use keyboard height when keyboard is open
                    int bottomInset = Math.max(
                            systemBars.bottom,
                            keyboard.bottom
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            bottomInset
                    );

                    // Automatically scroll to the name field
                    if (insets.isVisible(
                            WindowInsetsCompat.Type.ime())) {

                        scrollView.post(() ->
                                scrollView.smoothScrollTo(
                                        0,
                                        etName.getBottom()
                                )
                        );
                    }

                    return insets;
                }
        );


        // Handle button click
        btnGreet.setOnClickListener(v -> {

            // Get the entered full name
            String fullName = etName.getText().toString().trim();

            // Check whether the name is empty
            if (fullName.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        R.string.empty_name_error,
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                // Close the keyboard
                InputMethodManager imm =
                        (InputMethodManager) getSystemService(
                                Context.INPUT_METHOD_SERVICE
                        );

                imm.hideSoftInputFromWindow(
                        etName.getWindowToken(),
                        0
                );

                // Remove focus from the name field
                etName.clearFocus();

                // Extract the first name
                String firstName = fullName.split("\\s+")[0];

                // Display personalized greeting
                tvGreeting.setText(
                        "Hello, " + firstName +
                                "!\n💐 Have a beautiful day! 💐"
                );

                // Show and play fireworks
                fireworksAnimation.setVisibility(View.VISIBLE);
                fireworksAnimation.setProgress(0f);
                fireworksAnimation.setSpeed(0.75f);
                fireworksAnimation.playAnimation();
            }
        });

    }
}
