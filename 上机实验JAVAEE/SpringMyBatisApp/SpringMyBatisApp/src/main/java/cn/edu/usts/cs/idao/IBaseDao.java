package cn.edu.usts.cs.idao;

import java.io.Serializable;
import java.util.List;

public interface IBaseDao<T,ID extends Serializable> {
    public int insert(T obj);		//添加(增)
	public int delete(ID obj);	//删除(删)
	public int update(T obj);	//修改(改)
	public T findById(ID id);			//根据主键查找(查)
	public List <T> findAll();		//查询所有数据
	public List <T> findAll(ID page, ID rows);	//分页查询
	public int count();				//查询数据总数
}
