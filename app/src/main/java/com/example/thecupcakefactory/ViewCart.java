package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class ViewCart extends AppCompatActivity {

    ArrayList<Cart> cartArrayList;

    DB_Operations db_operations;

    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_cart);

        ListView listView;
        listView = findViewById(R.id.lstViewAllSearchbarpro);

        db_operations = new DB_Operations(this);

        try{
            cartArrayList =db_operations.viewAllCat();
            if(cartArrayList.size()>0){
                CartAdapter cartAdapter = new CartAdapter(this,cartArrayList);
                listView.setAdapter(cartAdapter);
            }

        }catch (Exception ex){
            Toast.makeText(this, "Records Empty!", Toast.LENGTH_SHORT).show();
        }


        email = getIntent().getStringExtra("uName");



    }

    public void DeleteFromCart(View view){
        int index = (int)view.getTag();

        Cart cart = cartArrayList.get(index);

        int id = cart.getCartID();

        db_operations.deleteCart(id);
        Toast.makeText(this, "Product Deleted From The Cart!", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this,ViewCart.class);
        intent.putExtra("uName",email);
        startActivity(intent);
    }

    public void refresh(View view){
        Intent intent = new Intent(this,ViewCart.class);
        intent.putExtra("uName",email);
        startActivity(intent);
    }
    
    public void deleteRecords(View view){
        db_operations.cartClearAll();
        Toast.makeText(this, "Records Deleted!", Toast.LENGTH_SHORT).show();
    }

    public void purchase(View view){

        double total = 0;

        for(int i=0; i < cartArrayList.size(); i++){

            Cart cart = cartArrayList.get(i);
            total += cart.getpPrice();
        }
        
        Order order = new Order();
        order.setuEmail(email);
        order.setoPrice(total);
        
        db_operations.makeOrder(order);
        Toast.makeText(this, "Order Completed!", Toast.LENGTH_SHORT).show();
        
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this,MemberProducts.class);
        intent.putExtra("Useremail",email);
        startActivity(intent);
    }
}