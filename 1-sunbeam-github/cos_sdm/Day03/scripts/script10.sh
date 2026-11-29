#!/bin/bash

#------------------------------
# Aim - Take path from user and if it exists then check whether it is a regular file or directory
#-------------------------------


echo -n "Enter path :"
read path

if [ -e $path ]
then
	echo "$path exist"
	if [ -f $path ]
	then
		echo "it is a regular file"
	elif [ -d $path ]
	then
		echo "it is a directory"
	fi
else
	echo "$path doesn't exist"
fi




























