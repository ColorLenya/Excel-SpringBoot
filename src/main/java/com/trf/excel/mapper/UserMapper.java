package com.trf.excel.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.trf.excel.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.context.annotation.Bean;


import java.util.ArrayList;
import java.util.List;
@Mapper
public interface UserMapper extends BaseMapper {
    /**
     * mybatisplus重写了已经
     * 重写个蛋，你家能放回User对象啊
     * @return
     */
   ArrayList<User> selectAll();

    /**
     * 批量导入接口
     *
     * @param list
     */
     void batchInsert(List<User> list) ;



}
