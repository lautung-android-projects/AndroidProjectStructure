package com.lautung.mvpdemo02.base;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.lautung.mvpdemo02.App;

public abstract class BaseActivity<P extends BasePresenter> extends AppCompatActivity{

    protected static final String TAG = BaseActivity.class.getSimpleName();

    protected App mApplication;
    protected P mPresenter;
    protected Context mContext;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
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
        if(mPresenter!=null){
            mPresenter.onDestory();
        }
        this.mPresenter = null;
        this.mApplication = null;
    }
    /** 子类在此完成 findViewById 与事件绑定。 */
    protected void bindViews() {}

    protected abstract int layoutId();

    protected abstract void initData();
}
