#!/bin/bash

#------------------------------
# Aim - Basic calculator
#-------------------------------

# case $choice in
#	1|3|one)
#		...
#		;;
#	2)
#		...
#		;;
#	*)
#		...
#		;;
# esac


echo -n "Enter two operands : "
read op1 op2

echo -e "1. Add\n2. Sub\n3. Mul\n4. Div"
echo -n "Enter your choice : "
read choice

case $choice in
	1)
		echo `expr $op1 + $op2`
		;;
	2)
		echo `expr $op1 - $op2`
		;;
	3)
		echo `expr $op1 \* $op2`
		;;
	4)
		echo `expr $op1 / $op2`
		;;
	*)
		echo `operation not permitted`
		;;
esac




























