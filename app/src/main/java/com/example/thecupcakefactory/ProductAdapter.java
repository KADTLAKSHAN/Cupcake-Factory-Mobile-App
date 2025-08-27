package com.example.thecupcakefactory;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ProductAdapter extends BaseAdapter {

    Context context;
    ArrayList<Product> productArrayList;

    TextView lblProID, lblProName, lblProPrice, lblProCat;

    ImageView imgProduct;

    Button btnAddtocart;

    public ProductAdapter(Context context, ArrayList<Product> products){
        this.context = context;
        productArrayList = products;
    }

    @Override
    public int getCount() {
        return productArrayList.size();
    }

    @Override
    public Object getItem(int i) {
        return productArrayList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater)context.getSystemService(context.LAYOUT_INFLATER_SERVICE);

        View viewProduct = layoutInflater.inflate(R.layout.product_view_layout,viewGroup,false);

        lblProID = viewProduct.findViewById(R.id.lblProID);
        lblProName = viewProduct.findViewById(R.id.lblProName);
        lblProPrice = viewProduct.findViewById(R.id.lblProPrice);
        lblProCat = viewProduct.findViewById(R.id.lblProCatg);
        imgProduct = viewProduct.findViewById(R.id.imgProduct);
        btnAddtocart = viewProduct.findViewById(R.id.btnAddtoCart);

        Product product = productArrayList.get(i);

        lblProID.setText(product.getpID());
        lblProName.setText(product.getpName());
        lblProPrice.setText("Price = "+product.getPrices());
        lblProCat.setText("Category = "+product.getpCatname());
        Bitmap bitmap = BitmapFactory.decodeByteArray(product.getImage(),0,product.getImage().length);

        imgProduct.setImageBitmap(bitmap);
        btnAddtocart.setTag(i);

        return viewProduct;
    }
}
