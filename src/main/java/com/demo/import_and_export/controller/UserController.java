package com.demo.import_and_export.controller;

import com.alibaba.excel.EasyExcel;
import com.demo.import_and_export.entity.User;
import com.demo.import_and_export.service.UserService;
import com.demo.import_and_export.util.ExcelUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /** Excel 导入 */
    @PostMapping("/import")
    public String importExcel(@RequestParam("file") MultipartFile file) throws IOException {
        List<User> list = EasyExcel.read(file.getInputStream())
                .head(User.class)
                .sheet()
                .doReadSync();
        userService.importUsers(list);
        return "导入成功";
    }

    /** Excel 导出 */
    @GetMapping("/export")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<User> list = userService.exportUsers();
        ExcelUtils.export(response, list, User.class, "用户信息表");
    }
}
