package com.devashish.dynamic.multitenant.mastertenant.service;

import com.devashish.dynamic.multitenant.mastertenant.entity.MasterTenant;

/**
 * @author    devashish   
 */
public interface MasterTenantService {

    MasterTenant findByClientId(Integer clientId);
}
