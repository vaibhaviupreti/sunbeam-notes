#!/bin/bash

#------------------------------
# Aim - print table of given number
#-------------------------------

# initialization
# while [ condition ]				# true - execute body
# do								# false - exit from the loop
#	body
#	modification
# done

# initialization
# until [ condition ]				# false - exeute body
# do								# true - exit from the loop
#	body
#	modification
# done

# for (( init ; cond ; mod ))
# do
#	...
# done

# for var in collection
# do
#	body
# done

echo -n "Enter number : "
read num

echo "Table of $num : "
i=1								# init
# while [ $i -lt 11 ]				# cond
# until [ $i -eq 11 ]				# cond
# do
#	echo `expr $i \* $num`		# body
#	i=`expr $i + 1`				# mod
# done


# for (( i = 1 ; i < 11 ; i++ ))
# for i in 1 2 3 4 5 6 7 8 9 10
for i in `seq 10`
do
	echo `expr $i \* $num`		# body
done






















