# docker

## installation

### linux

```bash

# ubuntu
# update apt repository
> sudo apt-get update

# install ca-certificates (Certificate Authority) and keys required to access the apt repository for docker
> sudo apt-get install ca-certificates curl
> sudo install -m 0755 -d /etc/apt/keyrings
> sudo curl -fsSL https://download.docker.com/linux/ubuntu/gpg -o /etc/apt/keyrings/docker.asc
> sudo chmod a+r /etc/apt/keyrings/docker.asc

# Add the repository to Apt sources
> echo \
  "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/ubuntu \
  $(. /etc/os-release && echo "${UBUNTU_CODENAME:-$VERSION_CODENAME}") stable" | \
  sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
> sudo apt-get update

# install docker community edition (docker-ce)
> sudo apt-get install docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin

```

### windows

- download and install windows docker desktop
- https://docs.docker.com/desktop/setup/install/windows-install/

### macOs

- download and install macOS docker desktop
- https://docs.docker.com/desktop/setup/install/mac-install/

## generic docker commands

```bash

# get list of an object
> docker <object> ls

# get details of selected object
> docker <object> inspect <object name or id>

# remove selected object
> docker <object> rm <object name or id>

```

## images

```bash

# get the list of images
> docker image ls

# download an image from docker image registry
# https://hub.docker.com
# > docker image pull <image name>
> docker image pull httpd
> docker image pull nginx
> docker image pull mysql
> docker image pull node
> docker image pull mongo

# get details of docker image
# > docker image inspect <image name>
> docker image inspect httpd

# remove the selected image
# > docker image rm <image name>
> docker image rm httpd

```

## containers

```bash

```

## volumes

```bash

```
