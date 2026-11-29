# CI/CD

## how to make the latest version available in docker swarm

```bash

# stop the service (if it is already running)
> docker service rm mywebsite

# optionally remove the image (if not then the older image will become dangling)
> docker image rm amitksunbeam/mywebsite

# rebuild the image with the latest version of application
> docker image build -t amitksunbeam/mywebsite .

# login with docker hub
> docker login -u amitksunbeam

# push the image to docker hub
> docker image push amitksunbeam/mywebsite

# create the service with latest version
> docker service create --name mywebsite -p 8005:80 --replicas 5 amitksunbeam/mywebsite

```

# Jenkins

## installation

```bash

# update the apt cache
> sudo apt update

# install pre-requisites
sudo apt install fontconfig openjdk-21-jre

# test if java is installed
java -version

# download the apt key to add the apt repo
> sudo wget -O /etc/apt/keyrings/jenkins-keyring.asc \
  https://pkg.jenkins.io/debian-stable/jenkins.io-2023.key

# add the apt repo for jenkins
> echo "deb [signed-by=/etc/apt/keyrings/jenkins-keyring.asc]" \
  https://pkg.jenkins.io/debian-stable binary/ | sudo tee \
  /etc/apt/sources.list.d/jenkins.list > /dev/null

# update apt cache
sudo apt update

# install jenkins
sudo apt install jenkins

# check if jenkins is running
> sudo systemctl status jenkins

# start the jenkins service
> sudo systemctl start jenkins

# start the jenkins service after every boot
> sudo systemctl enable jenkins


```

## configuration

- visit localhost:8080
- select "suggested plugins"
- create the first user
- use localhost:8080 for accessing the jenkins dashboard
