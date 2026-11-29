# git

## basic workflow

```bash

# initialize a repository
> git init

# get the status of the file(s)
> git status

# get short status of the file(s)
# ??: untracked file
#  A: file is present in working directory and will be added to the repository
# A : file is present in staging area and will be added to the repository
#  M: file is modified and present in working directory
# M : file is modified and present in staging area
> git status -s

# add the changes to staging area
# > git add <file name(s)>
> git add .

# commit the changes
# > git commit -m <commit message>

# get the difference between the current copy of the file with last copy
> git diff

# remove the current changes from a file by replacing the last status
# > git checkout <file name>

# remove the changes from staging area and move them to working directory
> git reset

# remove the changes permanently from staging area as well as the working directory
# note: execute this command on your own risk
> git reset --hard

```

## branching

```bash

# get the list of branches
> git branch

# create a new branch
# > git branch <new branch name>
> git branch login-feature

# switch to another branch
# > git checkout <branch name>
> git checkout login-feature

# create new branch and checkout in one command
# > git checkout -b <new branch name>

# branch merging
# first checkout the branch in which new branch needs to be merged
> git checkout main
# merge a brach
# > git merge <branch name>
> git merge login-feature

# delete a branch
# > git branch -d <branch name>
> git branch -d login-feature

```

## remote

```bash

# check which remote repository the current one is pointing to
> git remote -v

# refer the remote repository with local one
# > git remote add <remote repo alias> <remote repo url>
> git remote add origin https://github.com/pythoncpp/dac-karad-nov11.git

# push the local changes to the remote repository
# > git push <alias> <branch>
> git push origin main

# pull the changes made the remote repository to the local repository
# > git pull <alias> <branch>
> git pull origin main

```
