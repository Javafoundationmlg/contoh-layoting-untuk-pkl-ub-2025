package com.javafoundation.myapplication.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;

import com.javafoundation.myapplication.R;
import com.javafoundation.myapplication.models.SlideModel;

import java.util.List;

public class SlideAdapter extends PagerAdapter {

    private Context context;
    private List<SlideModel> slideList;

    public SlideAdapter(Context context, List<SlideModel> slideList) {
        this.context = context;
        this.slideList = slideList;
    }

    @Override
    public int getCount() {
        return slideList.size(); // Jumlah slide berdasarkan ukuran daftar
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public Object instantiateItem(ViewGroup container, int position) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = inflater.inflate(R.layout.item_slide, container, false);

        ImageView slideImage = view.findViewById(R.id.slideImage);
        TextView slideTitle = view.findViewById(R.id.slideTitle);
        TextView slideDescription = view.findViewById(R.id.slideDescription);

        // Ambil data dari model dan tampilkan di slide
        SlideModel slide = slideList.get(position);
        slideImage.setImageResource(slide.getImageResource());
        slideTitle.setText(slide.getTitle());
        slideDescription.setText(slide.getDescription());

        container.addView(view);
        return view;
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }
}


