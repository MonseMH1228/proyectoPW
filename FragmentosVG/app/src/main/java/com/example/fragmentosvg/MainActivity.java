package com.example.fragmentosvg;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {

    ListView listaPersonajes;

    String[] personajes = {
            "Pacman",
            "Megaman",
            "Alucard",
            "Marco"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        listaPersonajes =
                findViewById(R.id.listaPersonajes);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        personajes
                );

        listaPersonajes.setAdapter(adapter);

        reemplazarFragmento(new FragPacman());

        listaPersonajes.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {

                    @Override
                    public void onItemClick(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        switch (position) {

                            case 0:
                                reemplazarFragmento(
                                        new FragPacman()
                                );
                                break;

                            case 1:
                                reemplazarFragmento(
                                        new FragMegaman()
                                );
                                break;

                            case 2:
                                reemplazarFragmento(
                                        new FragAlucard()
                                );
                                break;

                            case 3:
                                reemplazarFragmento(
                                        new FragMarco()
                                );
                                break;
                        }
                    }
                });
    }

    private void reemplazarFragmento(
            Fragment fragmento) {

        FragmentManager manager =
                getSupportFragmentManager();

        FragmentTransaction transaction =
                manager.beginTransaction();

        transaction.replace(
                R.id.contenedorFragmentos,
                fragmento
        );

        transaction.commit();
    }
}