# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY requirements.txt .

# Install FastAPI
RUN pip install -r requirements.txt
# RUN pip install fastapi

# Copy the Python script file into the container
COPY main.py .

EXPOSE 8000

# Run fastapi instance on port 8000
#CMD ["fastapi", "run", "main.py", "--port", "8000"]
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]
