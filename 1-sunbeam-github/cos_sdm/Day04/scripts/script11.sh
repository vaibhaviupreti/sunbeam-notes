#!/bin/bash

#------------------------------
# Aim - Check given string is palindrome or not
#-------------------------------

# String conditionals
#	$str1 = $str2	:	true if str1 and str2 equal
#	$str1 != $str2	:	true if str1 and str2 are not equal
#	-z $str			:	true if str is empty
#	-n $str			:	true if str is not empty

echo -n "Enter string : "
read str

if [ -z $str ]
then
	echo "str is empty"
	exit
else
	echo "str is not empty"
fi

r_str=`echo $str | rev`

echo "String : $str"
echo "Reverse string : $r_str"

if [ $str = $r_str ]
then
	echo "$str is a palindrome"
else
	echo "$str is not a palindrome"
fi






# str1=sunbeam
# str2=karad

# str=$str1$str2
# echo "str = $str"

# echo "str:3 = ${str:3}"
# echo "str:3:4 = ${str:3:4}"

































