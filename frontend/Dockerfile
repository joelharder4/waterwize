# Use an official Node.js runtime as a parent image
FROM node:20

# Set the working directory in the container
WORKDIR /usr/src/app

# Copy package.json and package-lock.json files to the container
COPY package*.json ./

# Install dependencies
RUN npm install

# Copy the rest of the application files to the container
COPY . .

# RUN apt-get update \
#     && apt-get -y install dos2unix \
#     && apt-get clean \
#     && find . -type f -exec dos2unix {} \;

# Expose the port the app runs on
EXPOSE 3000

# Define the command to run the app using react-scripts
CMD ["npm", "start"]
