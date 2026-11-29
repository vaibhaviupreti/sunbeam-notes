#!/bin/bash

#------------------------------
# Aim - Take path from user and check whether it exist or not
#-------------------------------

# file conditionals
#	-e $path	:	true if path exist
#	-f $path	:	true if path is of regular file
#	-d $path	:	true if path is of directory
#	...
#	-r $file	:	true if file has read permissions
#	-w $file	:	true if file has write permissions
#	-x $file	:	true if file has execute permissions

echo -n "Enter path : "
read path

if [ -e $path ]
then
	echo "$path exist"
else
	echo "$path doesn't exist"
fi



























