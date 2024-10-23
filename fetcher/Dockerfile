# Use an official Python runtime as a parent image
FROM python:3.9-slim

# Set the working directory in the container
WORKDIR /usr/app/

COPY . .

# Install all python dependencies
RUN pip install -r requirements.txt && apt-get -y install cron

COPY waterwize-cron /etc/cron.d/waterwize-cron

# Give execution rights on the cron job
RUN chmod 0644 /etc/cron.d/waterwize-cron

# Apply cron job
RUN crontab /etc/cron.d/waterwize-cron

# Create a log file to store the output from the cron job
RUN touch /var/log/cron.log

EXPOSE 8000

# Run the main script
CMD ["/bin/sh", "-c", "cron && python3 /usr/app/fetcher/main.py && tail -f /var/log/cron.log"]
