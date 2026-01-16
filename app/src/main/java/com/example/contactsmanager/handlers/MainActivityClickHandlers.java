package com.example.contactsmanager.handlers;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import com.example.contactsmanager.AddContactActivity;

public class MainActivityClickHandlers {
    Context context;
    public MainActivityClickHandlers(Context context) {
        this.context = context;
    }

    public void FABClicked(View view){
        Intent i = new Intent(context.getApplicationContext(), AddContactActivity.class);
        context.startActivity(i);
    }
}
