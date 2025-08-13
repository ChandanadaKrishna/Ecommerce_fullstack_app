package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Role {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer roleId;
	    
	    @Enumerated(EnumType.STRING)
		private ERole roleName;
	    
		public Integer getRoleId() {
			return roleId;
		}
		public void setRoleId(Integer roleId) {
			this.roleId = roleId;
		}
		public ERole getRoleName() {
			return roleName;
		}
		public void setRoleName(ERole roleName) {
			this.roleName = roleName;
		}
		
}
