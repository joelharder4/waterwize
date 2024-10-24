# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY . .

# Install all python dependencies
RUN pip install -r requirements.txt

EXPOSE 8000

# Run the main script
CMD ["python3", "-u", "main.py"]
