package com.lautung.mvpdemo02.ui.login;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.lautung.mvpdemo02.MainActivity;
import com.lautung.mvpdemo02.R;
import com.lautung.mvpdemo02.base.BaseFragment;

/**
 * view层负责界面控件的显示
 */
public class LoginFragment extends BaseFragment<LoginContract.Presenter> implements LoginContract.View {

        EditText et_username;
        EditText et_password;

    private LoginFragment() {
        // Required empty public constructor
    }
    @Override
    protected void bindViews(View rootView) {
        et_username = rootView.findViewById(R.id.et_username);
        et_password = rootView.findViewById(R.id.et_password);
        rootView.findViewById(R.id.btn_login).setOnClickListener(this::onClick);
    }

    @Override
    protected int layoutId() {
        return R.layout.fragment_login;
    }

    @Override
    protected void initData() {

    }

    protected static LoginFragment newInstance() {
        return new LoginFragment();
    }

        public void onClick(View v) {
        String username = et_username.getText().toString();
        String password = et_password.getText().toString();
        mPresenter.login(username, password);
    }

    @Override
    public void loginSuccess(String result) {
        Toast.makeText(mActivity, result, Toast.LENGTH_SHORT).show();
        startActivity(new Intent(mActivity, MainActivity.class));
    }

    @Override
    public void setPresenter(LoginContract.Presenter presenter) {
        if (mPresenter == null) {//P层与V层关联起来
            mPresenter = presenter;
        }
    }
}
