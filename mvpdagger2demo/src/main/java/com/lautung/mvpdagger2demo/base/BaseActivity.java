package com.lautung.mvpdagger2demo.base;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.lautung.mvpdagger2demo.App;

import javax.inject.Inject;

public abstract class BaseActivity<P extends BasePresenter> extends AppCompatActivity {

    protected static final String TAG = BaseActivity.class.getSimpleName();

    protected App mApplication;

    @Inject// @Inject作用一: 用来标记需要依赖的变量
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
        if (mPresenter != null) {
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
