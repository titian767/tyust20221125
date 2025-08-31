package cn.edu.tyust.tyust20221125.service;

import cn.edu.tyust.tyust20221125.entity.Ptype;
import cn.edu.tyust.tyust20221125.mappers.PtypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PtypeServiceImpl implements PtypeService {
    @Autowired
    PtypeMapper ptypeMapper;
    @Override
    public int addPtype(Ptype type) {
        return ptypeMapper.addType(type);
    }

    @Override
    public List<Ptype> findAllProduct() {
        return ptypeMapper.selectAllProduct();
    }

    @Override
    public int removePtype(int id) {
        return ptypeMapper.deletePtype(id);
    }

    @Override
    public Ptype findByid(int id) {
        return ptypeMapper.findByid(id);
    }

    @Override
    public int modify(Ptype ptype) {
        return ptypeMapper.modify(ptype);
    }
}
