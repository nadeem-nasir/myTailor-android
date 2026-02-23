package com.m.mytailorshop.general;

import android.content.Context;
import android.widget.EditText;

/**
 * Created by Mubashir a on 7/30/2018.
 */

public class Validation {
    EditText editText;

    public void validations(Context context ,String string) {
        if (editText.length() != 0) {
            string = editText.getText().toString().trim();
        }


    }


}
