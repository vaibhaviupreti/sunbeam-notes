# base image is node as this application requires the node executable
FROM node

# set a working directory
# src can be replaced with any other directory name
WORKDIR /src

# copy the code to the image
# first .: current (working) directory of local machine
# second .: current (working) directory of image -> /src (line number 6)
# copy everything from current directory of local machine
# to the current working directory of image (/src)
# COPY * /src
COPY . .

# install required node modules at the time of building image
RUN npm install

# expose the port on which the express application is listening
EXPOSE 4000

# run the server.js at the time of running the container(s)
CMD node server.js
