package com.example.thecupcakefactory;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;

public class ManageProduct extends AppCompatActivity {

    EditText txtProID, txtProName, txtProPrice;

    Spinner spinner;
    ImageView productImage;
    byte[] imageArray;
    DB_Operations db;

    String catName;

    String arrCatname[];

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_product);

        txtProID = findViewById(R.id.txtManageProductID);
        txtProName = findViewById(R.id.txtManOrderID);
        txtProPrice = findViewById(R.id.txtManageProductPrice);
        productImage = findViewById(R.id.ManageProductImage);
        spinner = findViewById(R.id.spinnerManOrderStatus);
        db = new DB_Operations(this);

        try {
            String sql = "SELECT * FROM tblCategory";
            Cursor c = db.getReadableDatabase().rawQuery(sql, null);
            arrCatname = new String[c.getCount()];
            c.moveToFirst();

            for (int i = 0; i < arrCatname.length; i++) {
                arrCatname[i] = c.getString(1);
                c.moveToNext();
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,arrCatname);
            spinner.setAdapter(adapter);

        }catch (Exception ex){
            Log.e("ID","Error " + ex.getMessage());
        }

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                catName = adapterView.getItemAtPosition(i).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

    }

    public void getImage(View view){
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        intent.putExtra("aspectX",0);
        intent.putExtra("aspectY",0);
        intent.putExtra("outputX",125);
        intent.putExtra("outputY",125);
        intent.putExtra("crop","true");
        intent.putExtra("crop","true");
        intent.putExtra("return-data","true");
        startActivityForResult(Intent.createChooser(intent,"Select Product Image"),111);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==111){
            if(data != null){
                try{
                    Uri uri = data.getData();
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),uri);
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG,0,outputStream);
                    imageArray = outputStream.toByteArray();
                    productImage.setImageBitmap(bitmap);
                }catch (Exception ex){
                    Log.e("Error",ex.getMessage());
                }
            }
        }
    }

    public void insert(View view){
        try{

            Product product = new Product();
            product.setpID(txtProID.getText().toString());
            product.setpName(txtProName.getText().toString());
            product.setPrices(Double.parseDouble(txtProPrice.getText().toString()));
            product.setpCatname(catName);
            product.setImage(imageArray);

            db.insertProduct(product);
            Toast.makeText(this, "Product Inserted", Toast.LENGTH_SHORT).show();

        }catch (Exception ex){
            Log.e("Error",ex.getMessage());
        }
    }

    public void viewAll(View view){
        Intent intent = new Intent(this,ViewAllProductsMan.class);
        startActivity(intent);
    }

    public void delete(View view){
        try{
            if(db.deleteProduct(txtProID.getText().toString())>0){
                Toast.makeText(this, "Product Record Deleted!", Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this, "Product Not Deleted!", Toast.LENGTH_SHORT).show();
            }


        }catch (Exception ex){
            Log.e("Find", "ERROR " + ex.getMessage());
        }
    }

    public void updateProduct(View view){

        try{

            Product product = new Product();
            product.setpID(txtProID.getText().toString());
            product.setpName(txtProName.getText().toString());
            product.setPrices(Double.parseDouble(txtProPrice.getText().toString()));
            product.setpCatname(catName);
            product.setImage(imageArray);

            if(db.updateProduct(product)>0){
                Toast.makeText(this, "Product record updated!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error " + ex.getMessage());
        }

    }

    public void findProduct(View view){
        try {
            Product product = db.findProduct(txtProID.getText().toString());
            if(product != null){
                txtProName.setText(product.getpName());
                txtProPrice.setText(""+product.getPrices());
                Bitmap bitmap = BitmapFactory.decodeByteArray(product.getImage(),0,product.getImage().length);
                productImage.setImageBitmap(bitmap);

                ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,arrCatname);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);
                String pc = product.getpCatname().toString();

                if(pc != null){
                    int sprinnerPosition = adapter.getPosition(pc);
                    spinner.setSelection(sprinnerPosition);
                }
            }else{
                Toast.makeText(this, "User Record Not Found!", Toast.LENGTH_SHORT).show();
            }

        }catch (Exception ex){
            Log.e("Find","Error" + ex.getMessage());
        }
    }

    public void clear(View view){
        txtProPrice.setText(null);
        txtProName.setText(null);
        txtProID.setText(null);
        spinner.setAdapter(null);
        productImage.setImageBitmap(null);
    }
}