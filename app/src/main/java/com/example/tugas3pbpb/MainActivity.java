package com.example.tugas3pbpb;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnRefresh;

    ArrayList<String> dataCrypto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listCrypto);
        btnRefresh = findViewById(R.id.btnRefresh);

        dataCrypto = new ArrayList<>();

        ambilData();

        btnRefresh.setOnClickListener(v -> {
            ambilData();
        });
    }

    private void ambilData() {

        String url = "https://api.coinlore.net/api/tickers/";

        RequestQueue queue =
                Volley.newRequestQueue(this);

        JsonObjectRequest request =
                new JsonObjectRequest(
                        Request.Method.GET,
                        url,
                        null,

                        response -> {

                            try {

                                dataCrypto.clear();

                                JSONArray data =
                                        response.getJSONArray("data");

                                for(int i=0;i<10;i++){

                                    JSONObject obj =
                                            data.getJSONObject(i);

                                    String rank =
                                            obj.getString("rank");

                                    String name =
                                            obj.getString("name");

                                    String symbol =
                                            obj.getString("symbol");

                                    String price =
                                            obj.getString("price_usd");

                                    dataCrypto.add(
                                            "Rank : " + rank +
                                                    "\nNama : " + name +
                                                    "\nSymbol : " + symbol +
                                                    "\nHarga USD : " + price
                                    );
                                }

                                ArrayAdapter<String> adapter =
                                        new ArrayAdapter<>(
                                                MainActivity.this,
                                                android.R.layout.simple_list_item_1,
                                                dataCrypto
                                        );

                                listView.setAdapter(adapter);

                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        },

                        error -> error.printStackTrace()
                );

        queue.add(request);
    }
}