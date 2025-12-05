package com.example.bys;

import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class LoginService {
    @Value("${wechat.mini.secret}")
    private String secret;
    @Value("${wechat.mini.appid}")
    private String appid;
    @Value("${wechat.mini.code-url}")
    private String wxurl;

    @Autowired
    JwtUtil jwtUtil;

    public Result<String> login(LoginDTO loginDTO) {
        String code = loginDTO.getCode();
        System.out.println("UserCode: "+code);
        String requrl = String.format(
                "%s?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                wxurl,
                appid,
                secret,
                code
        );
        System.out.println("requrl: "+requrl);
        String res = WebClient
                .create()
                .get()
                .uri(requrl)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class)
                .block();
        JSONObject json = JSONObject.parseObject(res);
        System.out.println("json: "+json);
        System.out.println("openid: "+json.getString("openid"));
        Result<String> result = Result.success(jwtUtil.generateToken(json.getString("openid")));
        System.out.println(result);
        return result;
    }
}
