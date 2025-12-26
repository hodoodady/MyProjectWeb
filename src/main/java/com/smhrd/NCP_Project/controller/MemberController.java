package com.smhrd.NCP_Project.controller;

import com.smhrd.NCP_Project.dto.MemberDTO;
import com.smhrd.NCP_Project.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;

@Controller
public class MemberController {

    @Autowired
    private MemberService service;

    @RequestMapping("/")
    public String main(Model model){
        ArrayList<MemberDTO> list = service.memberList();
        model.addAttribute("list", list);
        return "main";
    }

    @GetMapping("/delete")
    public String delete(int num){
        System.out.println("삭제할 번호 : " + num);
        service.memberDelete(num);
        return "redirect:/";
    }

    @GetMapping("/insert")
    public String insert(){
        return "insert";
    }

    @PostMapping("/insert")
    public String insert(MemberDTO dto){
        System.out.println(dto);
        service.memberInsert(dto);
        return "redirect:/";
    }

}
