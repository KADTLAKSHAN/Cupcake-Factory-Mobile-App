package com.example.thecupcakefactory;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import java.util.ArrayList;

public class ViewAllCatgories extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_all_catgories);

        DB_Operations db = new DB_Operations(this);

        ArrayList<Category> categoryArrayList = db.viewAllCategory();
        ArrayList<String> categoryList = new ArrayList<>();

        if(categoryArrayList != null){
            int count = categoryArrayList.size();
            String categories="";

            for(int i=0; i<count; i++){
                Category c = categoryArrayList.get(i);
                categories = "Category ID = "+c.getCatID() + "\n" + "Category Name = " +c.getCatName();
                categoryList.add(categories);
            }

            ListView listView;
            listView = findViewById(R.id.lstViewAllSearchbarpro);

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_expandable_list_item_1,categoryList);
            listView.setAdapter(adapter);
        }
    }
}