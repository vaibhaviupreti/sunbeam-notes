package com.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ems.dao.DepartmentDao;
import com.ems.entities.Department;
@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {
	//depcy
	@Autowired
	private DepartmentDao departmentDao;

	@Override
	public List<Department> getAllDepartments() {
		// TODO Auto-generated method stub
		return departmentDao.getAllDepartments();
	}

	@Override
	public Department getDepartmentDetails(Long deptId) {
		return departmentDao.getDeptDetails(deptId);
	}

	@Override
	public String updateDetails(Long deptId, String name, String location) {
		String mesg="Updating department failed !!!!!!!!!";
		Department department=getDepartmentDetails(deptId);
		if(department != null)
		{
			//department - persistent -> call setters
			department.setLocation(location);
			department.setName(name);
			mesg="Updated department details";
		}
		return mesg;
	} /*
	* After Service(Transactional) method rets
	* - no exc
	*  - Tx manager calls tx.commit
	*   - session.flush() -> dirty checking -> update 
	*   - session.close() -> L1 cache destroyed & cn rets to DBCP
	*  - run time exception
	*   - tx.rollback()
	*    - session.close() -> L1 cache destroyed & cn rets to DBCP
	*/
	
	
	

}
