package com.example.baseadapterwith_viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.time.temporal.Temporal;

public class customAdapter extends BaseAdapter {

    private Context context;
    private String[] countries;

    public customAdapter(Context context, String[] countries) {
        this.context = context;
        this.countries = countries;
    }

    @Override
    public int getCount() {
        return countries.length;
    }

    @Override
    public Object getItem(int position) {
        return countries[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if(convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.list_items,parent,false);
            holder=new ViewHolder();
            holder.textView=convertView.findViewById(R.id.text);
            convertView.setTag(holder);
        }
        else{

            holder=(ViewHolder) convertView.getTag();



        }
        holder.textView.setText(countries[position]);
        return  convertView;
    }

    public  static class  ViewHolder{
        TextView textView;
    }
}
