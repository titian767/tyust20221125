package cn.edu.tyust.tyust20221125.service;

import cn.edu.tyust.tyust20221125.entity.Ptype;
import cn.edu.tyust.tyust20221125.mappers.PtypeMapper;

import java.util.List;

public interface PtypeService {
    /**
     *
     * @param type
     * @return
     */
    public int addPtype(Ptype type);
    public List<Ptype> findAllProduct();
    public int removePtype(int id);
    public Ptype findByid(int id);
    public int modify(Ptype ptype);
}
