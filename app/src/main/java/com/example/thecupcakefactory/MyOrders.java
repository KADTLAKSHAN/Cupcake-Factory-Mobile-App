package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class MyOrders extends AppCompatActivity {

    String email="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        email=getIntent().getStringExtra("uName");

        DB_Operations db = new DB_Operations(this);

        ArrayList<Order> orderArrayList = db.viewAllMyOrders(email);
        ArrayList<String> orderList = new ArrayList<>();

        if(orderArrayList != null){
            int count = orderArrayList.size();
            String orders="";

            for(int i=0; i<count; i++){
                Order o = orderArrayList.get(i);
                orders = o.getoID() + "\n" + o.getuEmail()+"\n"+o.getoPrice()+"\n"+o.getStatus();
                orderList.add(orders);
            }

            ListView listView;
            listView = findViewById(R.id.lstViewAllSearchbarpro);

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_expandable_list_item_1,orderList);
            listView.setAdapter(adapter);
        }
    }
}