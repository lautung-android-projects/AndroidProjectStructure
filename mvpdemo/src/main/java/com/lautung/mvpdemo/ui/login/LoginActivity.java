package com.lautung.mvpdemo.ui.login;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.lautung.mvpdemo.MainActivity;
import com.lautung.mvpdemo.R;
import com.lautung.mvpdemo.base.BaseActivity;

public class LoginActivity extends BaseActivity<LoginContract.Presenter> implements LoginContract.View {

    EditText et_username;
    EditText et_password;

    @Override
    protected int layoutId() {
        return R.layout.activity_login;
    }

    @Override
    protected void bindViews() {
        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_password);
        findViewById(R.id.btn_login).setOnClickListener(this::onClick);
    }

    @Override
    protected void initData() {
         new LoginPresenter(this).start();
    }

    public void onClick(View v) {
        String username = et_username.getText().toString();
        String password = et_password.getText().toString();
        mPresenter.login(username,password);
    }



    @Override
    public void loginSuccess(String result) {
        Toast.makeText(mContext,result,Toast.LENGTH_SHORT).show();
        startActivity(new Intent(LoginActivity.this, MainActivity.class));
    }

    @Override
    public void setPresenter(LoginContract.Presenter presenter) {
        if(mPresenter ==null){
            mPresenter = presenter;
        }
    }
}
