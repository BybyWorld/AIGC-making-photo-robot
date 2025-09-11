package cn.itcast.star.graph.core.controller;

import cn.itcast.star.graph.core.dto.common.Result;
import cn.itcast.star.graph.core.dto.request.Text2ImageReqDto;
import cn.itcast.star.graph.core.dto.respone.Text2ImageResDto;
import cn.itcast.star.graph.core.service.Text2ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authed/1.0/t2i")
public class TextToImageController {

    @Autowired
    Text2ImageService text2ImageService;

    @PostMapping("/propmt")
    public Result<Text2ImageResDto> propmt(@RequestBody Text2ImageReqDto text2ImageReqDto){
        Text2ImageResDto text2ImageResDto = text2ImageService.propmt(text2ImageReqDto);
        return Result.ok(text2ImageResDto);
    }

}
