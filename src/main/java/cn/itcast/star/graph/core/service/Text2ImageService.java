package cn.itcast.star.graph.core.service;

import cn.itcast.star.graph.core.dto.request.Text2ImageReqDto;
import cn.itcast.star.graph.core.dto.respone.Text2ImageResDto;

public interface Text2ImageService {

    Text2ImageResDto propmt(Text2ImageReqDto text2ImageReqDto);
}
