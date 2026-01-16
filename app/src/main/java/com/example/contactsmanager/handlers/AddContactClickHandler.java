package com.example.contactsmanager.handlers;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import com.example.contactsmanager.MainActivity;
import com.example.contactsmanager.models.Contact;
import com.example.contactsmanager.viewmodels.ContactViewModel;

public class AddContactClickHandler {
    Contact contact;
    Context context;
    ContactViewModel viewModel;

    public AddContactClickHandler(Contact contact, Context context, ContactViewModel viewModel) {
        this.contact = contact;
        this.context = context;
        this.viewModel = viewModel;
    }

    public void add(View view){
        if(contact.getName() == null || contact.getEmail() == null){
            Toast.makeText(context, "Preencha todos os dados", Toast.LENGTH_SHORT).show();
        }else {
            viewModel.add(contact);
            Intent i = new Intent(context.getApplicationContext(), MainActivity.class);
            context.startActivity(i);
        }
    }

}
