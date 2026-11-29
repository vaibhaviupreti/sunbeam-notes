#!/bin/bash

#------------------------------
# Aim - Declare array and take values from user and find its sum 
#-------------------------------

declare -a arr

echo -n "Enter 5 elements : "
for (( i = 0 ; i < 5 ; i++ ))
do
	read arr[$i]
done

# print array

sum=0
for (( i = 0 ; i < 5 ; i++ ))
do
	sum=`expr $sum + ${arr[$i]}`
done

echo "sum of array elements : $sum"




























