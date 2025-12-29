package com.example.finalapp.lib;

import android.content.Context;
import android.content.DialogInterface;

import com.example.finalapp.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

import androidx.appcompat.app.AlertDialog;

public class Utils {

    /**
     * Shows an Android (nicer) equivalent to JOptionPane
     *
     * @param context  Context from the calling activity
     * @param strTitle Title of the Dialog box
     * @param strMsg   Message (body) of the Dialog box
     */
    public static void showInfoDialog(Context context, String strTitle, String strMsg) {
        DialogInterface.OnClickListener listener = (dialog, which) -> dialog.dismiss();

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
        alertDialogBuilder.setTitle(strTitle);
        alertDialogBuilder.setIcon(R.mipmap.ic_launcher);
        alertDialogBuilder.setMessage(strMsg);
        alertDialogBuilder.setCancelable(true);
        alertDialogBuilder.setNeutralButton(context.getString(android.R.string.ok), listener);
        alertDialogBuilder.show();
    }

    /**
     * Converts a JSON string into an ArrayList of Integers
     *
     * @param gsonString JSON string representing the list
     * @return ArrayList of Integers
     */
    public static ArrayList<Integer> getNumberListFromJSONString(String gsonString) {
        if (gsonString == null || gsonString.isEmpty()) {
            return new ArrayList<>();
        }
        Type ArrayListIntegerType = new TypeToken<ArrayList<Integer>>() {}.getType();
        ArrayList<Integer> list = new Gson().fromJson(gsonString, ArrayListIntegerType);

        return (list == null) ? new ArrayList<>() : list;
    }

    /**
     * Converts an ArrayList of Integers into a JSON string
     *
     * @param numberList ArrayList of Integers
     * @return JSON string
     */
    public static String getJSONStringFromNumberList(ArrayList<Integer> numberList) {
        return new Gson().toJson(numberList);
    }
}