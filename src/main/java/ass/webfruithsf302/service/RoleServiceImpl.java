package ass.webfruithsf302.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.RoleEntity;
import ass.webfruithsf302.repository.RoleRepository;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired private RoleRepository roleRepository;


    @Override
    public void addRole(RoleEntity role) {
        roleRepository.save(role);
    }
}
