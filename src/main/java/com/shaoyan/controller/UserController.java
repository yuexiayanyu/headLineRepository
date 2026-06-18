package com.shaoyan.controller;

import com.alibaba.druid.util.StringUtils;
import com.shaoyan.common.result.Result;
import com.shaoyan.common.result.ResultCodeEnum;
import com.shaoyan.common.utils.JwtHelper;
import com.shaoyan.domain.pojo.Headline;
import com.shaoyan.domain.pojo.User;
import com.shaoyan.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user")
@CrossOrigin
public class UserController {


    @Autowired
    private UserService userService;
    @Autowired
    private JwtHelper jwtHelper;

    /**
     * 登录需求
     */
    @PostMapping("login")
    public Result login(@RequestBody User user){
        Result result = userService.login(user);
        System.out.println("result = " + result);
        return result;
    }

    @GetMapping("getUserInfo")
    public Result userInfo(@RequestHeader String token) {
        Result result = userService.getUserInfo(token);
        return result;
    }

    /**
     * 检查注册用户名
     * @param username
     * @return
     */
    @PostMapping("checkUserName")
    public Result checkUserName(String username){
        Result result = userService.checkUserName(username);
        return result;
    }

    /**
     * url地址：user/regist
     */

    @PostMapping("regist")
    public Result regist(@RequestBody User user){
        Result result = userService.regist(user);
        return result;
    }

    @GetMapping("checkLogin")
    public Result checkLogin(@RequestHeader String token){
        if (StringUtils.isEmpty(token) || jwtHelper.isExpiration(token)){
            //没有传或者过期 未登录
            return Result.build(null, ResultCodeEnum.NOTLOGIN);
        }

        return Result.ok(null);
    }

}
