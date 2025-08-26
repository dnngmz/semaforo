package com.example.semaforo;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    View cirRojo, cirAmarillo, cirVerde;
    View cirRojo2, cirAmarillo2, cirVerde2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cirRojo = findViewById(R.id.cirRojo);
        cirAmarillo = findViewById(R.id.cirAmarillo);
        cirVerde = findViewById(R.id.cirVerde);

        cirRojo2 = findViewById(R.id.cirRojo2);
        cirAmarillo2 = findViewById(R.id.cirAmarillo2);
        cirVerde2 = findViewById(R.id.cirVerde2);

        while (true) {
            Thread thread = new Thread(new Runnable () {
                @Override
                public void run() {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            cirRojo.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.red))
                            );

                            cirAmarillo.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirVerde.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );
                        }
                    });
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    runOnUiThread(new Runnable () {
                        @Override
                        public void run () {
                            cirAmarillo.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.yellow))
                            );

                            cirRojo.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirVerde.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );
                        }
                    });
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    runOnUiThread(new Runnable () {
                        @Override
                        public void run () {
                            cirRojo.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirAmarillo.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirVerde.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.green))
                            );
                        }
                    });

                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            thread.start();

            Thread thread2 = new Thread(new Runnable () {
                @Override
                public void run() {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            cirRojo2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirAmarillo2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirVerde2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.green))
                            );
                        }
                    });
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    runOnUiThread(new Runnable () {
                        @Override
                        public void run () {
                            cirAmarillo2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirRojo2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.red))
                            );

                            cirVerde2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );
                        }
                    });
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    runOnUiThread(new Runnable () {
                        @Override
                        public void run () {
                            cirRojo2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );

                            cirAmarillo2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.yellow))
                            );

                            cirVerde2.setBackgroundTintList(
                                    ColorStateList.valueOf(ContextCompat.getColor(getApplicationContext(), R.color.black))
                            );
                        }
                    });

                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            thread2.start();
        }
    }
}