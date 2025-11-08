package ass.webfruithsf302.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.repository.RoleRepository;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired private RoleRepository roleRepository;


    @Override
    public List<RoleEntity> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public void addRole(RoleEntity role) {
        roleRepository.save(role);
    }
}
