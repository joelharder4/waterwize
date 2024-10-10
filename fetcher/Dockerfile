# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY . .

# Install FastAPI
RUN pip install -r requirements.txt

EXPOSE 8000

# Run fastapi instance on port 8000
CMD ["python3","main.py"]
