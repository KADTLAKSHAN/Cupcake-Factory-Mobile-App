package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class ViewAllProductsCusCategory extends AppCompatActivity {

    ArrayList<Product> productArrayList;

    DB_Operations db_operations;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_products_cus_category);

        ListView listView;
        listView = findViewById(R.id.lstViewAllSearchbarpro);
        db_operations = new DB_Operations(this);

        String cat = getIntent().getStringExtra("CatName");

        try{

            productArrayList = db_operations.viewAllCatProducts(cat);

            if(productArrayList.size()>0){
                ProductAdapter productAdapter = new ProductAdapter(this,productArrayList);
                listView.setAdapter(productAdapter);
            }

        }catch (Exception ex){
            Toast.makeText(this, "Records Empty!", Toast.LENGTH_SHORT).show();
        }


    }

    public void getSelectedProduct(View view){
        int index = (int)view.getTag();

        Cart c = new Cart();

        Product product = productArrayList.get(index);
        c.setpID(product.getpID());
        c.setpName(product.getpName());
        c.setpPrice(product.getPrices());

        db_operations.insertCart(c);
        Toast.makeText(this, "Product Inserted to The Cart!", Toast.LENGTH_SHORT).show();
    }
}