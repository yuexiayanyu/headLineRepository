package com.shaoyan.controller;

import com.shaoyan.common.result.Result;
import com.shaoyan.common.utils.JwtHelper;
import com.shaoyan.domain.pojo.Headline;
import com.shaoyan.service.HeadlineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("headline")
@RestController
@CrossOrigin
public class HeadLineController {

    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private HeadlineService headlineService;
    /**
     */
    @PostMapping("publish")
    public Result publish(@RequestBody Headline headline, @RequestHeader String token){

        int userId = jwtHelper.getUserId(token).intValue();
        headline.setPublisher(userId);
        Result result = headlineService.publish(headline);
        return result;
    }

    @PostMapping("findHeadlineByHid")
    public Result findHeadlineByHid(Integer hid){
        Result result = headlineService.findHeadlineByHid(hid);
        return result;
    }

    @PostMapping("update")
    public Result update(@RequestBody Headline headline){
        Result result = headlineService.updateHeadLine(headline);
        return result;
    }

    @PostMapping("removeByHid")
    public Result removeById(Integer hid){
        headlineService.removeById(hid);
        return Result.ok(null);
    }
}
