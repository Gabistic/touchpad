/*
 * Copyright (c) 2019.
 *
 * Gabistic Premier
 */

package touchpad.activity;


import android.os.Bundle;
import android.widget.Toast;

import lombok.Getter;
import touchpad.tools.Variable;

@Getter
public class Activity extends android.app.Activity {

    private Ihm ihm;

    // Démarrage de l'activité
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Variable.getInstance().setContext(this);
        Variable.getInstance().setReceiver(new Receiver());


        ihm = new Ihm();
        ihm.initialisation();

        setContentView(ihm);
    }



    public void toast(Character character) {
        Toast.makeText(this, character.toString(), Toast.LENGTH_SHORT).show();
    }
}
