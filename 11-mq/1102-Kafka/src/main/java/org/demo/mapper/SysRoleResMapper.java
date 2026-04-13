package org.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.demo.entity.SysRoleRes;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author YourName
 * @since 2026-03-29
 */
@Mapper
public interface SysRoleResMapper extends BaseMapper<SysRoleRes> {

    @Select({
            "<script>",
            "SELECT r.res_path FROM sys_resources r where r.res_id in (" ,
            " select rr.resid from sys_role_res rr where rr.rid in " ,
            "<foreach collection='rids' item='rid' open='(' separator=',' close=')'>",
            "#{rid}",
            "</foreach>",
            " ) ",
            "</script>"})
    List<String> getResByRIds(List<String> rids);

}
