package cn.edu.tyust.tyust20221125.controller;

import cn.edu.tyust.tyust20221125.entity.Ptype;
import cn.edu.tyust.tyust20221125.service.PtypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
public class PtypeController {
    @Autowired
    PtypeService ptypeService;
    @RequestMapping("/addProduct")
    public String addProduct(Ptype ptype){
        int flag = ptypeService.addPtype(ptype);
        if(flag == 1){
            return "redirect:ok.html";
        }else {
            return "redirect:fail.html";
        }
    }
    @RequestMapping("/find")
    public String findAll(Model model){
        List<Ptype> plist = ptypeService.findAllProduct();
        model.addAttribute("plist",plist);
        return "show";
    }
    @RequestMapping("/deletePtype")
    public String deletePtype(int id){
        ptypeService.removePtype(id);
        return "redirect:find";
    }
    @RequestMapping("/findByid")
    public String findByid(int id,Model model){
        Ptype ptype = ptypeService.findByid(id);
        model.addAttribute("ptype",ptype);
        return "display";
    }
    @RequestMapping("/modify")
    public String modify(Ptype ptype){
        ptypeService.modify(ptype);
        return "redirect:find";
    }

}
