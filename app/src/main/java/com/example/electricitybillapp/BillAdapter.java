package com.example.electricitybillapp;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class BillAdapter extends ArrayAdapter<Bill> {

    Activity context;
    List<Bill> billList;

    public BillAdapter(Activity context, List<Bill> billList) {

        super(context, R.layout.list_item, billList);

        this.context = context;
        this.billList = billList;

    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        LayoutInflater inflater =
                context.getLayoutInflater();

        View listViewItem =
                inflater.inflate(
                        R.layout.list_item,
                        null,
                        true
                );

        TextView textMonth =
                listViewItem.findViewById(
                        R.id.textMonth
                );

        TextView textCost =
                listViewItem.findViewById(
                        R.id.textCost
                );

        Bill bill =
                billList.get(position);

        textMonth.setText(
                bill.getMonth()
        );

        textCost.setText(
                "RM " +
                        String.format(
                                "%.2f",
                                bill.getFinalCost()
                        )
        );

        return listViewItem;

    }

}