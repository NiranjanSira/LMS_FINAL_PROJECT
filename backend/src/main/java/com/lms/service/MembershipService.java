package com.lms.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.repository.MembershipRepository;
import com.lms.model.Membership;
import java.util.List;

@Service
public class MembershipService {
    @Autowired
    private MembershipRepository repo;

    public List<Membership> getAll() { return repo.findAll(); }
    public Membership save(Membership m) { return repo.save(m); }
    public Membership get(Long id) { return repo.findById(id).orElse(null); }
}
