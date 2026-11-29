#!/bin/bash

#------------------------------
# Aim - Count no of directories and files in current directory
#-------------------------------

f_count=0
d_count=0

for entry in `ls`
do
	if [ -f $entry ]
	then
		f_count=`expr $f_count + 1`
	elif [ -d $entry ]
	then
		d_count=`expr $d_count + 1`
	fi
done

echo "No of files : $f_count"
echo "No of directories : $d_count"






























