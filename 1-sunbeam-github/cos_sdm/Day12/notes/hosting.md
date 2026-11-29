# Hosting the application in cloud

## signup with any cloud provider

- create a new account
  - https://portal.aws.amazon.com/billing/signup#/start
  - put details
  - add credit/debit card
  - will deduct Rs 2
- sign in your account

## create virtual machine in cloud

- change the region (zone) to North Virginia
- visit EC2 section
- launch a new instance

  - AMI: Ubuntu Server 20.04 LTS (HVM), SSD Volume Type
  - instance type : t2.micro
  - create a key-value pair for logging in
    - download the keypair (file.pem)

- if you are using windows
  - install https://cmder.net/

## setup the machine (ec2 instance)

- open the port 4500

  - add port settings in inbound rules section in security group

- change the persmissions of pem file

  - ```bash
      > chmod 400 <file.pem>
    ```

- login to the ec2 instance

  - ```bash
      > ssh -i <file.pem> ubuntu@<public ip>
    ```

- update the system

  - ```bash
      > sudo apt-get update
    ```

- install and configure mysql

  - ```bash
      > sudo apt-get install mysql-server
    ```

  - reset the root password

    - ```bash
      > sudo mysql
      ```

    - ```mysql

      mysql> ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY 'root';
      mysql> FLUSH PRIVILEGES;
      mysql> exit;

      ```

    - ```bash
        > mysql -u root -p
      ```

  - create the db schema
    - ```
        mysql> create database <dbname>
        mysql> use <dbname>;
        mysql> create table abc....
      ```

- install nodejs
  - ```bash
      > curl -fsSL https://deb.nodesource.com/setup_22.x | sudo -E bash -
      > sudo apt install -y nodejs
    ```

## copy the server code and start the server

- copy the server source code

  - archive the server directory (create a zip file from the server)
  - copy the zip file to the server

    - execute the following command on your machine
    - ```bash
        > scp -i <file.pem> server.zip ubuntu@<public ip>:~/
      ```

  - extract the zip file

    - execute the following commands on server (cloud machine)
    - ```bash
        > sudo apt-get install unzip
        > unzip server.zip
      ```

  - install node process manager

    - ```bash
        > sudo npm install -g pm2
      ```

  - start the server
    - ```bash
        > cd server
        > pm2 start server.js
      ```

## deploy react app

- build the react app

  ```bash
    > npm run build --product
  ```

- go inside the project > build directory
- archive the contents on build directory
- copy the Archive.zip file to server using scp command

- on the cloud machine

  - copy the Archive file to the /var/www/html

    ```bash
      > cd /var/www/html
      > sudo rm -rf *
      > sudo mv ~/Archive.zip .
      > sudo unzip Archive.zip
    ```
