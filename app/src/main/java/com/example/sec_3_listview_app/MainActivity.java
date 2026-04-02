package com.example.sec_3_listview_app;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.sec_3_listview_app.dataaccess.Car;
import com.example.sec_3_listview_app.dataaccess.CarDA;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lstStudents;
    private EditText edtSearch;

    private ArrayAdapter<Car> adapter;
    private ArrayList<Car> carList;
    private ArrayList<Car> filteredList;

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

        lstStudents = findViewById(R.id.lstStudents);
        edtSearch = findViewById(R.id.edtSearch);

        CarDA da = new CarDA();
        List<Car> cars = da.getCars();

        carList = new ArrayList<>(cars);
        filteredList = new ArrayList<>(cars);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, filteredList);
        lstStudents.setAdapter(adapter);

        lstStudents.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Car car = filteredList.get(position);

                String msg = car.getName() + " | " + car.getBrand() + " | " + car.getYear();
                Toast.makeText(MainActivity.this, msg, Toast.LENGTH_LONG).show();

            }
        });

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterCars(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
    }

    private void filterCars(String query) {
        filteredList.clear();

        if (query.isEmpty()) {
            filteredList.addAll(carList);
        } else {
            String searchText = query.toLowerCase();

            for (Car car : carList) {
                if (car.getName().toLowerCase().contains(searchText)
                        || car.getBrand().toLowerCase().contains(searchText)
                        || car.getYear().toLowerCase().contains(searchText)) {
                    filteredList.add(car);
                }
            }
        }

        adapter.notifyDataSetChanged();
    }
}