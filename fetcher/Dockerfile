# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY . .

# Install FastAPI
RUN pip install -r requirements.txt

EXPOSE 8000

# Run fastapi instance on port 8000
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]
