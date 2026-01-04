package com.multisense.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    @ResponseBody
    public String handleError() {
        return "<h1>Something went wrong (404/500)</h1><p>We could not find the page you were looking for.</p><p>Links: <ul><li><a href='/'>Home</a></li><li><a href='/api/devices'>API Devices</a></li></ul></p>";
    }
}
