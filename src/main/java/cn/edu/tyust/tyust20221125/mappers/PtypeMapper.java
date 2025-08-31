package cn.edu.tyust.tyust20221125.mappers;

import cn.edu.tyust.tyust20221125.entity.Ptype;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PtypeMapper {
    /**
     * 添加实物类别
     * @param type 实物类别对象
     * @return 如添加成功，返回1：否则返回0
     */
    public int addType(Ptype type);
    public List<Ptype> selectAllProduct();
    public int deletePtype(int id);
    public Ptype findByid(int id);
    public int modify(Ptype ptype);
}
