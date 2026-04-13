package org.demo.controller.pagecontroller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 不要使用 @RestController 注解
 */
@Controller
public class PageController {


    @RequestMapping("/")
    public String index(ModelMap map) {
//        map.addAttribute("message", "ssss");
        return "hello";
    }
}
