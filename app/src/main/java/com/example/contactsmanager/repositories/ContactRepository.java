package com.example.contactsmanager.repositories;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;

import com.example.contactsmanager.daos.ContactDAO;
import com.example.contactsmanager.infra.ContactDatabase;
import com.example.contactsmanager.models.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ContactRepository {

    private ContactDAO contactDAO;
    ExecutorService executor;
    Handler handler;
    public ContactRepository(Application application){
        ContactDatabase db = ContactDatabase.getInstance(application.getApplicationContext());
        this.contactDAO = db.getContactDAO();
        executor = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());
    }

    public void add(Contact contact){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                contactDAO.add(contact);
            }
        });

    }

    public void delete(Contact contact){
        executor.execute(new Runnable() {
            @Override
            public void run() {
                contactDAO.delete(contact);
            }
        });
    }

    public LiveData<List<Contact>> getAll() {
        return contactDAO.getAll();
    };
};
