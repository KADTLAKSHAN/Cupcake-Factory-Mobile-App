package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class ViewAllProductsMan extends AppCompatActivity {

    ArrayList<Product> productArrayList;
    DB_Operations db;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_products_man);

        ListView lstProduct;
        lstProduct = findViewById(R.id.lstViewAllSearchbarpro);
        db = new DB_Operations(this);

        try{

            productArrayList = db.viewAllProducts();

            if(productArrayList.size()>0){
                ProductAdapter productAdapter = new ProductAdapter(this,productArrayList);
                lstProduct.setAdapter(productAdapter);
            }

        }catch (Exception ex){
            Toast.makeText(this, "Records Empty!", Toast.LENGTH_SHORT).show();
        }



    }

    public void getSelectedProduct(View view){
        int index = (int)view.getTag();

        Product product = productArrayList.get(index);
        Toast.makeText(this, product.getpName() + "\n" + product.getPrices(), Toast.LENGTH_SHORT).show();
    }
}