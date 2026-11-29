package com.sunbeam.beans;

import com.sunbeam.daos.CandidateDao;
import com.sunbeam.daos.CandidateDaoImpl;
import com.sunbeam.daos.UserDao;
import com.sunbeam.daos.UserDaoImpl;
import com.sunbeam.pojos.User;

public class VoteBean {
	private int candidateId;
	private User user;
	private boolean status;
	public VoteBean() {
	}
	public int getCandidateId() {
		return candidateId;
	}
	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public boolean getStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public void registerVote() {
		// update user status in db
		if (user == null || user.isStatus()) {
			status = false;
			return;
		}
		
		try(UserDao userDao = new UserDaoImpl()) {
			userDao.update(user);
			user.setStatus(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// increment candidate votes
		try(CandidateDao candDao = new CandidateDaoImpl()) {
			int count = candDao.incrVote(candidateId); //1 row affected vote succeeded/failed on 0
			this.status = count == 1;// if count==1 - true //this status is checked in jsp to show success message
		} catch (Exception e) {
			status = false;
			e.printStackTrace();
		}
	}
}









