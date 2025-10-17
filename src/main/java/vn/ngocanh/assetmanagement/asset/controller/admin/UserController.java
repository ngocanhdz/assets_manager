package vn.ngocanh.assetmanagement.asset.controller.admin;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import vn.ngocanh.assetmanagement.asset.domain.Role;
import vn.ngocanh.assetmanagement.asset.domain.User;
import vn.ngocanh.assetmanagement.asset.service.UploadService;
import vn.ngocanh.assetmanagement.asset.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UserController {
    private final UserService userService;
    private final UploadService uploadService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder, UploadService uploadService) {
        this.userService = userService;
        this.uploadService = uploadService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/admin/user/create")
    public String getCreateUserPage(Model model) {
        model.addAttribute("newUser", new User());
        return "admin/user/create";
    }

    @PostMapping("/admin/user/create")
    public String postNewUser(@ModelAttribute("newUser") User newUser, @RequestParam("avatarFile") MultipartFile file) {
        String avatar = this.uploadService.handleUploadFile(file, "avatar");
        String password = this.passwordEncoder.encode(newUser.getPassword());
        // TODO: process POST request
        newUser.setAvatar(avatar);
        newUser.setPassword(password);
        newUser.setRole(this.userService.getRoleByRoleName(newUser.getRole().getName()));
        this.userService.handleSaveUser(newUser);
        return "redirect:/admin/user";
    }

    @GetMapping("/admin/user")
    public String getUserPage(Model model) {
        List<User> users = this.userService.getAllUser();
        model.addAttribute("users", users);

        return "admin/user/show";
    }

    @GetMapping("/admin/user/delete/{id}")
    public String getDeletePage(@PathVariable long id, Model model) {
        User oldUser = this.userService.getUserById(id);
        model.addAttribute("oldUser", oldUser);
        return "admin/user/delete";
    }

    @PostMapping("/admin/user/delete")
    public String DeleteUser(@ModelAttribute("oldUser") User user) {
        // TODO: process POST request
        this.userService.handleDeleteUser(user.getId());
        return "redirect:/admin/user";
    }

    @GetMapping("/admin/user/update/{id}")
    public String getUpdatePage(Model model, @PathVariable long id) {
        User user = this.userService.getUserById(id);
        model.addAttribute("currentUser", user);
        return "admin/user/update";
    }

    @PostMapping("/admin/user/update")
    public String postUpdateUser(@ModelAttribute("currentUser") User currentUser) {
        User user = this.userService.getUserById(currentUser.getId());
        // TODO: process POST request
        Role role = this.userService.getRoleByRoleName(currentUser.getRole().getName());
        user.setAddress(currentUser.getAddress());
        user.setFullName(currentUser.getFullName());
        user.setPhone(currentUser.getPhone());
        user.setRole(role);
        this.userService.handleSaveUser(user);
        return "redirect:/admin/user";
    }

    @GetMapping("/admin/user/{id}")
    public String getDetailUser(@PathVariable long id, Model model) {
        User user = this.userService.getUserById(id);
        model.addAttribute("user", user);
        return "admin/user/detail";
    }

}
