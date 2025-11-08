package ass.webfruithsf302.service;

import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.RoleEntity;

import java.util.List;

@Service
public interface RoleService {
    public List<RoleEntity> getAllRoles();
    public void addRole(RoleEntity role);
}
