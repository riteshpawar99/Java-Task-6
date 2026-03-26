package com.example.shapes;

import com.example.utils.MathUtils;

public class Circle {
	int r = 1;
	
	public void areaCircle() {
		MathUtils mu=new MathUtils();
		double area= mu.pivl()*r*r;
		System.out.println(area);
	}
}
