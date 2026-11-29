#!/bin/bash

#------------------------------
# Aim - Sort images and videos
#-------------------------------

# if [[ $op1 =~ pattern/regular expression ]]
	# true if pattren is matched with op1

for entry in `ls`
do
	if [[ $entry =~ \.png$ ]]
	then
		mv $entry d1
	elif [[ $entry =~ \.mp4$ ]]
	then
		mv $entry d2
	fi
done





























