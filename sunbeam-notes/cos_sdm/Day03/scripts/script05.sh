#!/bin/bash

#------------------------------
# Aim - Find area of rectangle
#-------------------------------

# command substitution
#	- result/output of a command is substituted at the place of command
#	- this is done by two methods
#		- method 1 : `command`
#		- method 2 : $(command)

echo -n "Enter length and bredth : "
read le br

area=`expr $le \* $br`

echo "Area of reactangle : $area"





























