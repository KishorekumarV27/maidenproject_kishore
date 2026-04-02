package com.example.maidenproject_kishore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.maidenproject_kishore.model.Department;
import com.example.maidenproject_kishore.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomepageController {

    @Autowired
    DepartmentRepository departmentRepository;

    @RequestMapping("/")
    public String dashboard(){
        return "index";
    }  //no .html when files are inside template as we have used thymeleaf

   /* @RequestMapping("/login")
    public String login(){
        return "login";
    }*/

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String loginSubmit(@RequestParam String username,
                              @RequestParam String password,
                              Model model) {

        if (username.equals("admin@ctleng.com") && password.equals("ctl")) {
            return "redirect:/department";  // ← add redirect:
        }else {
            model.addAttribute("error", "Invalid username or password!");
            return "login";  // wrong credentials → stay on login page
        }
    }

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login() {
        return "login";
    }

    @RequestMapping("/department")
    public String departments(Model model){
        List<Department> deptList = departmentRepository.findAll();
        model.addAttribute("department", deptList);
        return "department";
    }
}
