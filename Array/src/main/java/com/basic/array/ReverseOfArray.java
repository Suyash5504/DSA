package com.basic.array;

import java.util.ArrayList;
import java.util.List;

public class ReverseOfArray {
	
	static List reverse(int arr[]) {
		List list = new ArrayList();
		for(int i=0;i<(arr.length/2);i++) {
			arr[i]+=arr[arr.length-1-i];
			arr[arr.length-1-i]=arr[i]-arr[arr.length-1-i];
			arr[i]-=arr[arr.length-1-i];
		}
		for(int num:arr)
			list.add(num);
		return list;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4,5,6,7,8};
		System.out.println(reverse(arr));
	}

}
