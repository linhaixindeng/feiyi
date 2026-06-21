package edu.ytu.houduan.mapper;

import edu.ytu.houduan.entity.HeritageCategory;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HeritageCategoryMapper {
    List<HeritageCategory> selectList();
}
