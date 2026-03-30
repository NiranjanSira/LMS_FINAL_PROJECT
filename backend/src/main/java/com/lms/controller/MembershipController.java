package com.lms.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.service.MembershipService;
import com.lms.model.Membership;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@CrossOrigin
public class MembershipController {

    @Autowired
    private MembershipService service;

    @GetMapping
    public List<Membership> all() { return service.getAll(); }

    @PostMapping
    public Membership add(@RequestBody Membership m) { return service.save(m); }
}
