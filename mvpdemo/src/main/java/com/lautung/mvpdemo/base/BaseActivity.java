package com.lautung.mvpdemo.base;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public abstract class BaseActivity<P extends BasePresenter> extends AppCompatActivity {

    protected static final String TAG = BaseActivity.class.getSimpleName();

    protected P mPresenter;
    protected Context mContext;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mContext = this;
        setContentView(layoutId());
        bindViews();

        initData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mPresenter != null) {
            mPresenter.onDestory();
        }
        this.mPresenter = null;
        this.mContext = null;
    }

    /** 子类在此完成 findViewById 与事件绑定。 */
    protected void bindViews() {}

    protected abstract int layoutId();

    protected abstract void initData();
}
