package ass.webfruithsf302.service;

import org.springframework.stereotype.Service;
import ass.webfruithsf302.entity.RoleEntity;

@Service
public interface RoleService {
    public void addRole(RoleEntity role);
}
