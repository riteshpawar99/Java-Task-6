package com.example.access;

import com.example.access.PackagePrivateClass;
import com.example.access.PublicClass;

public class AccessTest {
	public static void main(String[] args) {
		PublicClass msg = new PublicClass();
		PackagePrivateClass prvtmsg = new PackagePrivateClass();
		
		msg.showPublicMessage();
	 prvtmsg.showPackagePrivateMessage();
		}

}