package com.example.bys;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 登录
 */
@Slf4j
@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private LoginService loginService;

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginDTO dto) {
        System.out.println(dto);
        return loginService.login(dto);
        /*
        // 生成Token
        String token = jwtUtil.generateToken(dto.getCode());
        System.out.println("1"+token);
        return Result.success(token);
         */
    }

    /**
     * token测试
     */
    @RequestMapping("/user/info")
    public Result<String> getUserInfo(HttpServletRequest request) {
        String Openid = request.getHeader("Authorization");

        return Result.success("当前登录openid：" + Openid );
    }
}
