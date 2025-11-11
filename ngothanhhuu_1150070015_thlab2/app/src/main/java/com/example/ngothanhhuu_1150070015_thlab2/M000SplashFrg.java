package com.example.ngothanhhuu_1150070015_thlab2;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class M000SplashFrg extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.m000_frg_splash, container, false);

        new Handler().postDelayed(this::gotoM001Screen, 2000);
        return view;
    }

    private void gotoM001Screen() {
        ((MainActivity) getActivity()).gotoM001Screen();
    }

}
