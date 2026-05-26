package com.uteq.myapplication0004;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class MainActivity2supa extends AppCompatActivity {

    TextView txtlistados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main_activity2supa);

        txtlistados = findViewById(R.id.txtLista2);

        RequestQueue queue = Volley.newRequestQueue(this);

        String url = "https://sdscawojrexupdakopvx.supabase.co/rest/v1/Alumnos";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    try {

                        StringBuilder texto = new StringBuilder();

                        for (int i = 0; i < response.length(); i++) {

                            JSONObject jsonAlumno = response.getJSONObject(i);

                            texto.append(
                                    jsonAlumno.optString("No.", String.valueOf(i + 1))
                            ).append(".- ");

                            texto.append(
                                    jsonAlumno.optString(
                                            "APELLIDOS Y NOMBRES",
                                            "Sin nombre"
                                    )
                            ).append("\n");

                            texto.append("Cédula: ")
                                    .append(
                                            jsonAlumno.optString(
                                                    "CÉDULA",
                                                    "N/A"
                                            )
                                    ).append("\n");

                            texto.append("Email: ")
                                    .append(
                                            jsonAlumno.optString(
                                                    "CORREO INSTITUCIONAL",
                                                    "N/A"
                                            )
                                    ).append("\n\n");
                        }

                        txtlistados.setText(texto.toString());

                    } catch (Exception e) {

                        txtlistados.setText(
                                "Error procesando datos:\n" + e.getMessage()
                        );
                    }
                },

                error -> txtlistados.setText(
                        "Error API:\n" + error.toString()
                )

        ) {

            @Override
            public Map<String, String> getHeaders() {

                Map<String, String> headers = new HashMap<>();

                headers.put(
                        "apikey",
                        "TU_API_KEY"
                );

                headers.put(
                        "Authorization",
                        "Bearer TU_API_KEY"
                );

                return headers;
            }
        };

        queue.add(request);
    }
}