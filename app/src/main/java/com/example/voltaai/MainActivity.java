package com.example.voltaai;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        ImageView orb = findViewById(R.id.iconAi);
        ImageView logo = findViewById(R.id.logo);
        TextView legalNotice = findViewById(R.id.legalNotice);


        orb.animate()
                .translationX(-300)
                .translationY(270)
                .setDuration(1000)
                .setStartDelay(1000)
                .withEndAction(() -> {

                    orb.animate()
                            .translationY(-200)
                            .setDuration(1000)
                            .setStartDelay(1900)
                            .start();
                })
                .start();


        legalNotice.animate()
                .translationY(-1000)
                .setDuration(1000)
                .setStartDelay(1000)
//                .withEndAction(() -> {
//
//                    legalNotice.animate()
//                        .alpha(0f)
//                        .setDuration(1200)
//                        .setStartDelay(1400)
//                        .start();
//
//                })
                .start();

        logo.setAlpha(0f);
        logo.setTranslationY(275);

        AnimatorSet set = new AnimatorSet();

        ObjectAnimator fade =
                ObjectAnimator.ofFloat(
                        logo,
                        "alpha",
                        0f,
                        1f
                );


        set.setStartDelay(2000);
        set.playTogether(fade);
        set.setDuration(1200);
        set.start();


        logo.animate()
                .translationY(-200)
                .setStartDelay(3900)
                .setDuration(1000)
                .start();


    }
}