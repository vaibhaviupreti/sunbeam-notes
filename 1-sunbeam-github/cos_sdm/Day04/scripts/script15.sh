#!/bin/bash

#------------------------------
# Aim - Function
#-------------------------------

# Function declaration/definition
#	method 1:
#		function <function name>
#		{
#			body
#		}
#	method 2:
#		<function name>()
#		{
#			body
#		}

function print_msg
{
	echo "inside function()"
}

function print
{
	# function parameters will be accessed like $1, $2, $3 ...
	echo "parameter : $1"
}

addition()
{
	# $1 - op1
	# $2 - op2
	sum=`expr $1 + $2`
	echo $sum
}

echo "inside main script"
print_msg
echo "after function call"

print 10
print A
print 3.142
print sunbeam

res=`addition 10 20`
echo "result = $res"


























