package com.adrian.apache.poi.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class MainController {
    private SpringTemplateEngine templateEngine;

    public MainController(SpringTemplateEngine templateEngine){
        this.templateEngine = templateEngine;
    }

    @GetMapping("/render")
    public ModelAndView showView(ModelAndView view, HttpServletRequest request
            , HttpServletResponse response){
        String viewName = "test";
        
        try{
            Context context = new Context();
            String htmlContent = templateEngine.process(viewName, context);
            TestConverter.generatePdfFromHtml(htmlContent, "test");
        }catch(Exception e){
            e.printStackTrace();
        }
        view.addObject("title", "From java");
        view.setViewName(viewName);
        return view;
    }
}
