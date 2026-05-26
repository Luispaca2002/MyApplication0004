package com.uteq.myapplication0004;

import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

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

        EditText txtlistados = findViewById(R.id.txtlista);

        RequestQueue queue = Volley.newRequestQueue(this);

        String url = "https://reqres.in/api/collections/alumnos/records";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {

                        StringBuilder texto = new StringBuilder();

                        JSONArray data = response.getJSONArray("data");

                        for (int i = 0; i < data.length(); i++) {

                            JSONObject objAlumno =
                                    data.getJSONObject(i).getJSONObject("data");

                            texto.append(i + 1)
                                    .append(".- ")
                                    .append(objAlumno.optString("nombres", ""))
                                    .append("\n");

                            texto.append("Paralelo: ")
                                    .append(objAlumno.optString("paralelo", ""))
                                    .append("\n");

                            texto.append("Periodo: ")
                                    .append(objAlumno.optString("periodoacademico", ""))
                                    .append("\n");

                            texto.append("Email: ")
                                    .append(objAlumno.optString("correo", ""))
                                    .append("\n\n");
                        }

                        txtlistados.setText(texto.toString());

                    } catch (Exception e) {

                        txtlistados.setText(
                                "Error procesando datos:\n" + e.getMessage()
                        );
                    }
                },

                error -> txtlistados.setText(
                        "Error API:\n" + error.getMessage()
                )

        ) {

            @Override
            public Map<String, String> getHeaders() {

                Map<String, String> headers = new HashMap<>();

                headers.put(
                        "x-api-key",
                        "pub_bf56644bb321c3b811fdd148594b6f596de208551a5d8fc67e5e632f08e013a1"
                );

                return headers;
            }
        };

        queue.add(request);
    }
}