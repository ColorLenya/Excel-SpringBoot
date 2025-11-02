package com.trf.excel.controller;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.trf.excel.mapper.UserMapper;
import com.trf.excel.pojo.User;
import jakarta.annotation.Resource;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins ="*" )//跨域
public class UserController {

    @Autowired
    /*@Resource*/
    private UserMapper userMapper;



    /**
     * excel文件导入接口
     * @param file
     * @throws Exception
     */
    @PostMapping("/import")
    public void  imp(@RequestBody MultipartFile file)throws Exception{
        //1， inputStream流读取文件
        InputStream inputStream = file.getInputStream();

        //2,读取流中的数据
        ExcelReader reader = ExcelUtil.getReader(inputStream);

        //3.将读取到的数据填充为List<User>
        List<User> users = reader.readAll(User.class);

        for(User x:users){
            System.out.println(x.getUsername());
        }


        //4.将List导入至数据库/*究极大撒比，UserMapper是类，还.batchInsert呢，你能谁便修改定义吗
        // 只能修改实例啊*/
        userMapper.batchInsert(users);



    }

    /**
     * excel导出接口
     * @param response
     * @throws Exception
     */
    @GetMapping("/export")
    public void export(HttpServletResponse response)throws  Exception{
          //1 从数据库查询所有user数据
        ArrayList<User> users = userMapper.selectAll();
        //2 通过工具类将文件写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

         //自定以标题别名,演示一下
        //输出的时候将username换成用户名
        writer.addHeaderAlias("username","用户名");

        //一次写出到excel，使用默认方式强制输出标题
        writer.write(users,true);

        //设置浏览器响应格式，直接复制application/vnd.openxmlformats-officedocument.spreadsheetml.sheet
        response.setContentType("application/vnd.openxmlformats-officedocument."+
                "spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("用户信息","UTF-8");
        response.setHeader("Content-Disposition","attachment;filename="+fileName+".xlsx");

        //将writer中的数据刷新到流中
        ServletOutputStream outputStream = response.getOutputStream();
        writer.flush(outputStream,true);

        //关闭流
        outputStream.close();
        //关闭writer
        writer.close();



    }
}
