package com.example.contactsmanager;

import android.os.Bundle;

import com.example.contactsmanager.handlers.AddContactClickHandler;
import com.example.contactsmanager.models.Contact;
import com.example.contactsmanager.viewmodels.ContactViewModel;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.contactsmanager.databinding.ActivityAddContactBinding;

public class AddContactActivity extends AppCompatActivity {
    ContactViewModel viewModel;
    Contact contact;
    AddContactClickHandler clickHandler;
    private ActivityAddContactBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_add_contact);
        setContentView(binding.getRoot());
        contact = new Contact("", "");
        viewModel = new ViewModelProvider(this).get(ContactViewModel.class);
        clickHandler = new AddContactClickHandler(contact, this, viewModel);
        binding.setClickHandler(clickHandler);
        binding.setContact(contact);
    }
}