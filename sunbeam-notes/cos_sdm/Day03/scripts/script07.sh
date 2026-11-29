#!/bin/bash

#------------------------------
# Aim - Find maximum of two numbers
#-------------------------------

# Relational operators
#	-eq, -ne, -lt, -gt, -le, -ge

# Logical operators
#	-a, -o, !

# if [ condition ]
# then
#	...
# fi

# if [ condition ]
# then
#	...
# else
#	...
# fi

# if [ condition ]
# then
#	...
# elif [ condition ]
# then
#	...
# else
#	...
# fi

echo -n "Enter two numbers : "
read num1 num2

max=0

if [ $num1 -eq $num2 ]
then
	echo "num1 and num2 are equal"
	max=$num1
elif [ $num1 -gt $num2 ]
then
	max=$num1
	echo "num1 is maximum"
else
	max=$num2
	echo "num2 is maximum"
fi

echo "Maximum value = $max"
































