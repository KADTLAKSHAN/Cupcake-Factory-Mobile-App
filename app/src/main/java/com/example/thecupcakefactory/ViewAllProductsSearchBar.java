package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class ViewAllProductsSearchBar extends AppCompatActivity {

    DB_Operations db_operations;

    ArrayList<Product> productArrayList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_products_search_bar);


        ListView listView;
        listView = findViewById(R.id.lstViewAllSearchbarpro);

        db_operations = new DB_Operations(this);

        String searchproduct = getIntent().getStringExtra("searchvalue");

        try{

            productArrayList = db_operations.searchbarProducts(searchproduct);

            if(productArrayList.size()>0){
                ProductAdapter productAdapter = new ProductAdapter(this,productArrayList);
                listView.setAdapter(productAdapter);
            }

        }catch (Exception ex){
            Toast.makeText(this, "Records Empty!", Toast.LENGTH_SHORT).show();
        }

    }

}