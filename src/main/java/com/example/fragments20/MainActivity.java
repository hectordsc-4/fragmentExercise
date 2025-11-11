package com.example.fragments20;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private Button btnFirst, btnSecond;
    private TextView textFragmentName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnFirst = findViewById(R.id.btnFirst);
        btnSecond = findViewById(R.id.btnSecond);
        textFragmentName = findViewById(R.id.textFragmentName);

        // Cargar el primer fragmento al iniciar sin animación
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, new FirstFragment())
                .commit();
        textFragmentName.setText("Estás en: First Fragment");

        btnFirst.setOnClickListener(v -> {
            replaceFragment(new FirstFragment(), "First Fragment", true);
        });

        btnSecond.setOnClickListener(v -> {
            replaceFragment(new SecondFragment(), "Second Fragment", false);
        });
    }

    private void replaceFragment(Fragment fragment, String fragmentName, boolean leftToRight) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Animaciones según dirección
        if (leftToRight) {
            transaction.setCustomAnimations(
                    R.anim.slide_in_left, R.anim.slide_out_right,
                    R.anim.slide_in_right, R.anim.slide_out_left // animaciones para volver con back
            );
        } else {
            transaction.setCustomAnimations(
                    R.anim.slide_in_right, R.anim.slide_out_left,
                    R.anim.slide_in_left, R.anim.slide_out_right // animaciones para volver con back
            );
        }

        transaction.replace(R.id.fragmentContainer, fragment);
        // Agregar al back stack para poder volver
        transaction.addToBackStack(fragmentName);
        transaction.commit();

        textFragmentName.setText("Estás en: " + fragmentName);
    }

    // Actualizar el texto cuando se pulse "atrás"
    @Override
    public void onBackPressed() {
        FragmentManager fm = getSupportFragmentManager();
        if (fm.getBackStackEntryCount() > 0) {
            fm.popBackStack();
            // Actualizar el texto del fragmento actual
            fm.addOnBackStackChangedListener(() -> {
                Fragment current = fm.findFragmentById(R.id.fragmentContainer);
                if (current instanceof FirstFragment) {
                    textFragmentName.setText("Estás en: First Fragment");
                } else if (current instanceof SecondFragment) {
                    textFragmentName.setText("Estás en: Second Fragment");
                }
            });
        } else {
            super.onBackPressed(); // Salir de la app si no hay más fragmentos
        }
    }
}


