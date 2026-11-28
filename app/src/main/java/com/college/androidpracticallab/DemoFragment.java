package com.college.androidpracticallab;

import android.app.Fragment;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class DemoFragment extends Fragment {
    @Override
    public View onCreateView(
            LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.d("FragmentLifecycle", "onCreateView");
        return inflater.inflate(R.layout.fragment_demo, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.d("FragmentLifecycle", "onStart");
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.d("FragmentLifecycle", "onResume");
    }

    @Override
    public void onPause() {
        Log.d("FragmentLifecycle", "onPause");
        super.onPause();
    }

    @Override
    public void onStop() {
        Log.d("FragmentLifecycle", "onStop");
        super.onStop();
    }

    @Override
    public void onDestroyView() {
        Log.d("FragmentLifecycle", "onDestroyView");
        super.onDestroyView();
    }
}
