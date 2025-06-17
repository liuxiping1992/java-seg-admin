package com.seg.callMaterial.util;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

/**
 * TODO
 *
 * @className: TokenUtils
 * @author: Administrator
 * @date: 2022-12-23 14:22
 */
@Component
public class TokenUtils {


    @Resource
    //@Qualifier("redisTemplate")
    private RedisUtils redisUtils;


    @Value("${token.expire.seconds}")
    private Integer expireSeconds;


    public Integer getExpireTime() {
        return expireSeconds;
    }


    /**
     * 根据token获取redis数据
     **/
    public JSONObject getLoginUserByToken(String token) {
        Object object = redisUtils.get("token:" + token);
        if (object == null) {
            return null;
        }
        Integer expire = getExpireTime();
        redisUtils.expire("token:" + token, expire.longValue());
        return JSONUtil.parseObj(object, true, true);
    }


    public JSONObject getLoginUser() {
        try {
            HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
            String token = request.getHeader("token");
            if (!StringUtils.isEmpty(token)) {
                return this.getLoginUserByToken(token);
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public String getLoginUserId() {
        String lgUserId = null;
        JSONObject loginUserJObj = this.getLoginUser();
        if (loginUserJObj != null) {
            lgUserId = loginUserJObj.getByPath("systemUser.id", String.class);
        }
        return lgUserId;
    }


    public String getLoginUserName() {
        String lgUserName = "";
        JSONObject loginUserJObj = this.getLoginUser();
        if (loginUserJObj != null) {
            lgUserName = loginUserJObj.getByPath("systemUser.userFullName", String.class);
        }
        return lgUserName;
    }

    public String getLoginUserDeptName() {
        String lgUserDeptName = "";
        JSONObject loginUserJObj = this.getLoginUser();
        if (loginUserJObj != null) {
            lgUserDeptName = loginUserJObj.getByPath("systemUser.deptName", String.class);
        }
        return lgUserDeptName;
    }

    public String getLoginUserWithDeptName() {
        if (StringUtils.isEmpty(this.getLoginUserName())) {
            return "";
        }
        return StringUtils.isEmpty(this.getLoginUserDeptName()) ?
                this.getLoginUserName() : (this.getLoginUserName() + "/" + this.getLoginUserDeptName());
    }
}
