package com.hanma.fjd.service.impl;

import com.hanma.fjd.enums.ResultEnum;
import com.hanma.fjd.exception.SellException;
import com.hanma.fjd.form.UserForm;
import com.hanma.fjd.form.UserVo;
import com.hanma.fjd.pojo.User;
import com.hanma.fjd.repository.UserRepository;
import com.hanma.fjd.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Random;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repository;
    @Override
    public User save(User user) {
        return repository.save(user);
    }
    @Override
    public User findOne(Integer id){
        return repository.getById(id);
    }
    @Override
    public Page<User> findAll(Pageable pageable){
        return repository.findAll(pageable);
    }
    //注册用户
    @Override
    public  User userRegister(UserForm userForm){
        //判断密码是否一致
        if(!userForm.getPassword().equals(userForm.getRepassword())){
            log.error("【登录注册】参数不正确，userForm={}",userForm);
            throw new SellException(ResultEnum.USER_PASSWORD_DISCORDANT);
        }
        //查询用户是否注册
        User result = repository.findByUsername(userForm.getUsername());
        if(result !=null){
            log.error("【登录注册】该用户不存在：",userForm.getUsername());
            throw new SellException(ResultEnum.USER_EXISIT_NO);
        }
        //保存登录信息
        User user = new User();
        user.setUsername(userForm.getUsername());
        user.setPassword(DigestUtils.md5DigestAsHex(userForm.getPassword().getBytes()));//需要加密，这里使用MD5加密
        user.setNumbers(user.getNumbers());//设置编号
        user = repository.save(user);
        return user;
    }
    @Override
    public User checkLogin(String username, String password){
        //查询用户是否存在
        User user = repository.findByUsername(username);
        if(user==null){
            log.error("【用户登录】该用户不存在：username={}",username);
            throw new SellException(ResultEnum.USER_EXISIT_NO);
        }
        //判断密码是否正确
        String passwordMD5 = DigestUtils.md5DigestAsHex(password.getBytes());
        if(!user.getPassword().equals(passwordMD5)){
            log.error("【用户登录】密码不正确：username={}",password);
            throw new SellException(ResultEnum.USER_PASSWORD_EROR);
        }
        return user;
    }
    @Override
    public User saveUser(Integer id, UserVo userVo){
        //查询用户是否注册
        User user = repository.getById(id);
        if(user==null){
            log.error("【用户修改】该用户不存在：");
            throw new SellException(ResultEnum.USER_EXISIT_NO);
    }
        //查询是否是当前用户，防止越权
        if (!user.getUsername().equals(userVo.getUsername())) {
        log.error("【用户修改】该用户信息不匹配：");
        throw new SellException(ResultEnum.USER_REQUEST_ERROR);
        }
        //保存用户信息
        BeanUtils.copyProperties(userVo,user);
       user.setPassword(DigestUtils.md5DigestAsHex(userVo.getPassword().getBytes()));
       User result = repository.save(user);
       return  result;
    }
    //设置用户ID编号
    private synchronized String getNumbers(){
        Random random = new Random();
        Integer number =random.nextInt(900000)+100000;
        return String.valueOf(System.currentTimeMillis()).substring(0,6)+String.valueOf(number);
    }
}
