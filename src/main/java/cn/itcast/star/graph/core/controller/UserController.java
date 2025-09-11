package cn.itcast.star.graph.core.controller;


import cn.itcast.star.graph.core.dto.common.Result;
import cn.itcast.star.graph.core.dto.request.UserLoginReqDTO;
import cn.itcast.star.graph.core.dto.respone.UserLoginResDTO;
import cn.itcast.star.graph.core.service.UserService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/1.0/user")
public class UserController  {

    @Autowired
    private UserService userService;

    @PostMapping ("/login")
    public Result<UserLoginResDTO> login(@RequestBody @Validated UserLoginReqDTO userLoginReqDTO) throws BadRequestException {
        return Result.ok(userService.loginByPassword(userLoginReqDTO));
    }

}
