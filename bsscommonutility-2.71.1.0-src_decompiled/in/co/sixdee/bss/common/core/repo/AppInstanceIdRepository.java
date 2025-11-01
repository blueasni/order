/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package in.co.sixdee.bss.common.core.repo;

import in.co.sixdee.bss.common.core.domain.AppInstanceIdEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AppInstanceIdRepository
extends JpaRepository<AppInstanceIdEntity, Long> {
    @Query(value="select case when count(a)>0 then true else false end from AppInstanceIdEntity a where a.hostAddress=:hostAddress and a.app=:app")
    public boolean instanceExists(@Param(value="hostAddress") String var1, @Param(value="app") String var2);

    @Query(value="select instanceId from AppInstanceIdEntity where hostAddress=:hostAddress and app=:app")
    public Integer getInstanceId(@Param(value="hostAddress") String var1, @Param(value="app") String var2);

    @Query(value="select max(instanceId) from AppInstanceIdEntity where app=:app")
    public Integer getMaxInstanceIdByAppName(@Param(value="app") String var1);
}

