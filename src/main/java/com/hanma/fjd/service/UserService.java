package com.hanma.fjd.service;

import com.hanma.fjd.form.UserForm;
import com.hanma.fjd.form.UserVo;
import com.hanma.fjd.pojo.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User save(User user);
    User findOne(Integer id);
    Page<User> findAll(Pageable pageable);
    //注册用户
    User userRegister(UserForm userForm);
    //用户登录
    User checkLogin(String username, String password);
    //更新用户
    User saveUser(Integer id, UserVo userVo);
}
