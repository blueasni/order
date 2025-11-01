/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.data.jpa.repository.Query
 *  org.springframework.data.repository.query.Param
 *  org.springframework.stereotype.Repository
 */
package in.co.sixdee.bss.common.cache.repo;

import in.co.sixdee.bss.common.cache.domain.CacheMetaDataConfigEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CacheTableRepository
extends JpaRepository<CacheMetaDataConfigEntity, Integer> {
    @Query(value="SELECT t from CacheMetaDataConfigEntity t where (t.instanceId =:instanceId or t.instanceId=null or t.instanceId='') and t.appName like %:appName%")
    public List<CacheMetaDataConfigEntity> getTableConfig(@Param(value="instanceId") String var1, @Param(value="appName") String var2);
}

