package com.lautung.mvpdagger2demo01.base;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.lautung.mvpdagger2demo01.App;

import dagger.android.AndroidInjection;

public abstract class BaseActivity extends AppCompatActivity {

    protected static final String TAG = BaseActivity.class.getSimpleName();

    protected App mApplication;

    protected Context mContext;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        AndroidInjection.inject(this);
        super.onCreate(savedInstanceState);

        mApplication = (App) getApplication();
        mContext = this;

        setContentView(layoutId());
        bindViews();
        initData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.mApplication = null;
    }
    /** 子类在此完成 findViewById 与事件绑定。 */
    protected void bindViews() {}

    protected abstract int layoutId();

    protected abstract void initData();
}
