#!/bin/bash

#------------------------------
# Aim - Array
#-------------------------------


#	Array declaration
#		arr=(11 22 33 44 55)

#	${arr[*]} -> all array element
#	${#arr[*]} -> number of array element (length)

#	${arr[$i]}	->	ith index element of the array

#	${arr[*]:m}		-> elements from index m
#	${arr[*]:m:n}		-> n elements from index m

arr=(11 22 33 44 55)

echo "Array elements : ${arr[*]}"
echo "No of elements : ${#arr[*]}"

echo "0th index element : ${arr[0]}"
echo "1st index element : ${arr[1]}"
echo "2nd index element : ${arr[2]}"
echo "3rd index element : ${arr[3]}"
echo "4th index element : ${arr[4]}"

echo -n "Array (using while) : "
i=0
while [ $i -lt ${#arr[*]} ]
do
	echo -n " ${arr[$i]} "
	i=`expr $i + 1`
done
echo ""

echo -n "Array (for each) : "
for element in ${arr[*]}
do
	echo -n " $element "
done
echo ""

























