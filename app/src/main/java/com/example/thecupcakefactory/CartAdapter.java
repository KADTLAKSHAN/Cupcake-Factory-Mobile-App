package com.example.thecupcakefactory;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;

public class CartAdapter extends BaseAdapter {

    Context context;
    ArrayList<Cart> cartArrayList;
    TextView lblCartName, lblCartID, lblCartProID, lblCartPrice;
    Button btnRemove;


    public CartAdapter(Context context, ArrayList<Cart> carts){
        this.context = context;
        cartArrayList = carts;
    }

    @Override
    public int getCount() {
        return cartArrayList.size();
    }

    @Override
    public Object getItem(int i) {
        return cartArrayList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View viewCart = layoutInflater.inflate(R.layout.cart_view_layout,viewGroup,false);

        lblCartID = viewCart.findViewById(R.id.lblCartID);
        lblCartProID = viewCart.findViewById(R.id.lblCartProID);
        lblCartName = viewCart.findViewById(R.id.lblCartProName);
        lblCartPrice = viewCart.findViewById(R.id.lblCartProPrice);
        btnRemove = viewCart.findViewById(R.id.btnCartRemove);

        Cart cart = cartArrayList.get(i);
        lblCartID.setText(""+cart.getCartID());
        lblCartProID.setText(cart.getpID());
        lblCartName.setText(cart.getpName());
        lblCartPrice.setText(""+cart.getpPrice());

        btnRemove.setTag(i);

        return viewCart;
    }
}
